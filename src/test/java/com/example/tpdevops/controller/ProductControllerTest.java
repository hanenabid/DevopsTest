package com.example.tpdevops.controller;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import com.example.tpdevops.entity.Product;
import com.example.tpdevops.service.ProductService;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

  @Autowired
  private MockMvc mockMvc;

  @MockBean
  private ProductService service;

  @Autowired
  private ObjectMapper objectMapper;

  @Test
  void testCreate() throws Exception {
    Product p = new Product("Laptop", "Dell", 2500);
    Mockito.when(service.save(Mockito.any(Product.class))).thenReturn(p);

    mockMvc
      .perform(
        post("/api/products")
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(p))
      )
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.name").value("Laptop"))
      .andExpect(jsonPath("$.brand").value("Dell"))
      .andExpect(jsonPath("$.price").value(2500));
  }

  @Test
  void testGetAll() throws Exception {
    List<Product> products = List.of(new Product("Laptop", "Dell", 2500));
    Mockito.when(service.findAll()).thenReturn(products);

    mockMvc
      .perform(get("/api/products"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.length()").value(1))
      .andExpect(jsonPath("$[0].name").value("Laptop"));
  }

  @Test
  void testGetById() throws Exception {
    Product p = new Product("Laptop", "Dell", 2500);
    Mockito.when(service.findById(1L)).thenReturn(p);

    mockMvc
      .perform(get("/api/products/1"))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.name").value("Laptop"));
  }

  @Test
  void testUpdate() throws Exception {
    Product updated = new Product("Gaming Laptop", "Dell", 3000);
    Mockito
      .when(service.update(Mockito.eq(1L), Mockito.any(Product.class)))
      .thenReturn(updated);

    mockMvc
      .perform(
        put("/api/products/1")
          .contentType(MediaType.APPLICATION_JSON)
          .content(objectMapper.writeValueAsString(updated))
      )
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.name").value("Gaming Laptop"))
      .andExpect(jsonPath("$.price").value(3000));
  }

  @Test
  void testDelete() throws Exception {
    // Produit trouvé
    Mockito.when(service.delete(1L)).thenReturn(true);

    mockMvc.perform(delete("/api/products/1")).andExpect(status().isOk());

    // Produit non trouvé
    Mockito.when(service.delete(99L)).thenReturn(false);

    mockMvc
      .perform(delete("/api/products/99"))
      .andExpect(status().isNotFound());
  }
}
