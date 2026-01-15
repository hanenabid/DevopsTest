package com.example.tpdevops.service;

import com.example.tpdevops.entity.Product;
import com.example.tpdevops.repository.ProductRepository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

  private final ProductRepository repository;

  public ProductService(ProductRepository repository) {
    this.repository = repository;
  }

  // Crée un produit
  public Product save(Product product) {
    return repository.save(product);
  }

  // Liste tous les produits
  public List<Product> findAll() {
    return repository.findAll();
  }

  // Cherche un produit par ID, retourne null si non trouvé
  public Product findById(Long id) {
    Optional<Product> product = repository.findById(id);
    return product.orElse(null);
  }

  // Met à jour un produit par ID, retourne null si non trouvé
  public Product update(Long id, Product product) {
    Product existing = findById(id);
    if (existing != null) {
      existing.setName(product.getName());
      existing.setBrand(product.getBrand()); // ajout brand
      existing.setPrice(product.getPrice());
      return repository.save(existing);
    }
    return null;
  }

  // Supprime un produit, retourne true si supprimé, false sinon
  public boolean delete(Long id) {
    Product existing = findById(id);
    if (existing != null) {
      repository.deleteById(id);
      return true;
    }
    return false;
  }
}
