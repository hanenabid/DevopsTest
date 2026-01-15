package com.example.tpdevops.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import com.example.tpdevops.entity.Product;
import com.example.tpdevops.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ProductServiceTest {

  private ProductRepository repository;
  private ProductService service;

  @BeforeEach
  void setUp() {
    repository = mock(ProductRepository.class);
    service = new ProductService(repository);
  }

  @Test
  void testSaveProduct() {
    Product p = new Product("Laptop", "Dell", 2500);
    when(repository.save(p)).thenReturn(p);

    Product result = service.save(p);
    assertNotNull(result);
    assertEquals("Laptop", result.getName());
    assertEquals("Dell", result.getBrand());
    assertEquals(2500, result.getPrice());
  }

  @Test
  void testFindAll() {
    when(repository.findAll())
      .thenReturn(List.of(new Product("Laptop", "Dell", 2500)));
    List<Product> products = service.findAll();
    assertEquals(1, products.size());
  }

  @Test
  void testFindById_Found() {
    Product p = new Product("Laptop", "Dell", 2500);
    when(repository.findById(1L)).thenReturn(Optional.of(p));
    Product result = service.findById(1L);
    assertNotNull(result);
    assertEquals("Laptop", result.getName());
  }

  @Test
  void testFindById_NotFound() {
    when(repository.findById(99L)).thenReturn(Optional.empty());
    Product result = service.findById(99L);
    assertNull(result);
  }

  @Test
  void testUpdate_Found() {
    Product existing = new Product("Laptop", "Dell", 2500);
    when(repository.findById(1L)).thenReturn(Optional.of(existing));
    when(repository.save(existing)).thenReturn(existing);

    Product updated = new Product("Gaming Laptop", "HP", 3000);
    Product result = service.update(1L, updated);

    assertNotNull(result);
    assertEquals("Gaming Laptop", result.getName());
    assertEquals("HP", result.getBrand());
    assertEquals(3000, result.getPrice());
  }

  @Test
  void testUpdate_NotFound() {
    when(repository.findById(99L)).thenReturn(Optional.empty());
    Product updated = new Product("Gaming Laptop", "HP", 3000);
    Product result = service.update(99L, updated);
    assertNull(result);
  }

  @Test
  void testDelete_Found() {
    Product existing = new Product("Laptop", "Dell", 2500);
    when(repository.findById(1L)).thenReturn(Optional.of(existing));
    doNothing().when(repository).deleteById(1L);

    boolean deleted = service.delete(1L);
    assertTrue(deleted);
    verify(repository, times(1)).deleteById(1L);
  }

  @Test
  void testDelete_NotFound() {
    when(repository.findById(99L)).thenReturn(Optional.empty());
    boolean deleted = service.delete(99L);
    assertFalse(deleted);
    verify(repository, never()).deleteById(99L);
  }
}
