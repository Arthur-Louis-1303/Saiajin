package com.exemplo.tarefas;

import com.exemplo.tarefas.model.Tarefa;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class TarefaControllerTest {

    @Autowired MockMvc mvc;
    @Autowired ObjectMapper mapper;

    private String json(Tarefa t) throws Exception {
        return mapper.writeValueAsString(t);
    }

    @Test
    void fluxoCompleto() throws Exception {
        String resposta = mvc.perform(post("/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new Tarefa("Estudar Spring", "Ver JPA", 3))))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.concluida").value(false))
                .andReturn().getResponse().getContentAsString();

        long id = mapper.readTree(resposta).get("id").asLong();

        mvc.perform(get("/tarefas")).andExpect(status().isOk());
        mvc.perform(get("/tarefas/" + id)).andExpect(jsonPath("$.titulo").value("Estudar Spring"));
        mvc.perform(put("/tarefas/" + id + "/concluir")).andExpect(jsonPath("$.concluida").value(true));
        mvc.perform(delete("/tarefas/" + id)).andExpect(status().isNoContent());
        mvc.perform(get("/tarefas/" + id)).andExpect(status().isNotFound());
    }

    @Test
    void prioridadeInvalidaRetorna400() throws Exception {
        mvc.perform(post("/tarefas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json(new Tarefa("X", "Y", 9))))
                .andExpect(status().isBadRequest());
    }
}
