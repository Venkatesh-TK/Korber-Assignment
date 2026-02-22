package com.demo.inventory.controller;

import com.demo.inventory.service.InventoryService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InventoryController.class)
class InventoryControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InventoryService inventoryService;

    @Test
    void getInventoryShouldReturn200() throws Exception {

        when(inventoryService.getInventoryBatch(1001L))
                .thenReturn(List.of());

        mockMvc.perform(get("/inventory/1001"))
                .andExpect(status().isOk());
    }

    @Test
    void reserveShouldReturn200() throws Exception {

        when(inventoryService.reserve(1001L,2))
                .thenReturn(List.of(1L));

        mockMvc.perform(post("/inventory/update")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("""
                        {
                           "productId":1001,
                           "quantity":2
                        }
                        """))
                .andExpect(status().isOk());
    }
}