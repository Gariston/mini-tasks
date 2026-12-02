package com.example.minitasks.web;

import com.example.minitasks.web.dto.CreateTaskDTO;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void pingV1ShouldReturnPong() throws Exception {
        mockMvc.perform(get("/v1/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("pong"));
    }

    @Test
    void createAndListTasksV1() throws Exception {
        CreateTaskDTO dto = new CreateTaskDTO("Preparar entrega DWES");

        mockMvc.perform(post("/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.title").value("Preparar entrega DWES"))
                .andExpect(jsonPath("$.done").value(false));

        mockMvc.perform(get("/v1/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].title", hasItem("Preparar entrega DWES")));
    }

    @Test
    void shouldCreateTaskAndGetByIdV1() throws Exception {
        CreateTaskDTO dto = new CreateTaskDTO("Estudiar Spring Boot");

        var response = mockMvc.perform(post("/v1/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andReturn();

        JsonNode body = objectMapper.readTree(response.getResponse().getContentAsString());
        String taskId = body.get("id").asText();

        mockMvc.perform(get("/v1/tasks/" + taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(taskId))
                .andExpect(jsonPath("$.title").value("Estudiar Spring Boot"))
                .andExpect(jsonPath("$.done").value(false));
    }

    @Test
    void shouldReturn404WithoutBodyWhenTaskDoesNotExistV1() throws Exception {
        mockMvc.perform(get("/v1/tasks/id-no-existente"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }

    @Test
    void shouldCreateListAndGetByIdV2WithLocation() throws Exception {
        CreateTaskDTO dto = new CreateTaskDTO("Contrato V2");

        var response = mockMvc.perform(post("/v2/tasks")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(dto)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.title").value("Contrato V2"))
                .andExpect(jsonPath("$.done").value(false))
                .andReturn();

        JsonNode body = objectMapper.readTree(response.getResponse().getContentAsString());
        String taskId = body.get("id").asText();

        String location = response.getResponse().getHeader("Location");
        org.assertj.core.api.Assertions.assertThat(location).endsWith("/v2/tasks/" + taskId);

        mockMvc.perform(get("/v2/tasks"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[*].title", hasItem("Contrato V2")));

        mockMvc.perform(get("/v2/tasks/" + taskId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(taskId))
                .andExpect(jsonPath("$.title").value("Contrato V2"))
                .andExpect(jsonPath("$.done").value(false));
    }

    @Test
    void shouldReturn404WithoutBodyWhenTaskDoesNotExistV2() throws Exception {
        mockMvc.perform(get("/v2/tasks/id-no-existente"))
                .andExpect(status().isNotFound())
                .andExpect(content().string(""));
    }
}
