package com.munozpuente.crm;

import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;
import tools.jackson.databind.ObjectMapper;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class ActividadTests {
    private MockMvc mvc;

    @BeforeEach
    void preparar(@Autowired WebApplicationContext contexto) {
        mvc = MockMvcBuilders.webAppContextSetup(contexto).build();
    }

    private int crear(String ruta, String json) throws Exception {
        String respuesta = mvc.perform(post(ruta).contentType("application/json").content(json))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return new ObjectMapper().readTree(respuesta).get("id").asInt();
    }

    @ParameterizedTest
    @ValueSource(strings = {"/api/negocios", "/api/tareas", "/api/notas"})
    void crud(String ruta) throws Exception {
        int id = crear(ruta, "{}");
        String uno = ruta + "/" + id;
        mvc.perform(get(ruta)).andExpect(jsonPath("$[0].id").value(id));
        mvc.perform(put(uno).contentType("application/json").content("{}")).andExpect(status().isOk());
        mvc.perform(get(uno)).andExpect(jsonPath("$.id").value(id));
        mvc.perform(delete(uno)).andExpect(status().isNoContent());
        mvc.perform(get(uno)).andExpect(status().isNotFound());
    }

    @Test
    void moverNegocio() throws Exception {
        int id = crear("/api/negocios", "{\"nombre\":\"Venta\"}");
        String ruta = "/api/negocios/" + id + "/etapa/";
        mvc.perform(patch(ruta + "INVALIDA")).andExpect(status().isBadRequest());
        mvc.perform(patch(ruta + "GANADO")).andExpect(status().isOk());
        mvc.perform(get("/api/negocios/etapa/GANADO")).andExpect(jsonPath("$[0].id").value(id));
        mvc.perform(get("/api/negocios/pipeline")).andExpect(jsonPath("$.GANADO").value(1))
                .andExpect(jsonPath("$.CALIFICACION").value(0));
    }

    @Test
    void vencidas() throws Exception {
        int usuario = crear("/api/usuarios", "{}");
        LocalDate hoy = LocalDate.now();
        String tarea = """
                {"fechaVencimiento":"%s","estado":"%s","asignadoA":{"id":%d}}
                """;
        int id = crear("/api/tareas", tarea.formatted(hoy.minusDays(1), "EN_PROGRESO", usuario));
        crear("/api/tareas", tarea.formatted(hoy.minusDays(1), "COMPLETADA", usuario));
        crear("/api/tareas", tarea.formatted(hoy, "PENDIENTE", usuario));
        crear("/api/tareas", "{}");
        mvc.perform(get("/api/tareas/usuario/" + usuario)).andExpect(jsonPath("$.length()").value(3));
        mvc.perform(get("/api/tareas/vencidas")).andExpect(jsonPath("$.length()").value(1))
                .andExpect(jsonPath("$[0].id").value(id));
    }

    @Test
    void historial() throws Exception {
        int contacto = crear("/api/contactos", "{}");
        int negocio = crear("/api/negocios", "{}");
        int a = crear("/api/notas", "{\"contacto\":{\"id\":" + contacto + "}}");
        int b = crear("/api/notas", "{\"negocio\":{\"id\":" + negocio + "}}");
        mvc.perform(get("/api/notas/contacto/" + contacto)).andExpect(jsonPath("$[0].id").value(a));
        mvc.perform(get("/api/notas/negocio/" + negocio)).andExpect(jsonPath("$[0].id").value(b));
    }
}
