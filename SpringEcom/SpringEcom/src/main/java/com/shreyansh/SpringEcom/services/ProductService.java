package com.shreyansh.SpringEcom.services;

import com.shreyansh.SpringEcom.models.Product;
import com.shreyansh.SpringEcom.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService
{
    @Autowired
    private ProductRepo repo;
    public List<Product> getProducts()
    {
        return repo.findAll();
    }
    public Product getProductById(int id)
    {
        return repo.findById(id).orElse(null);
    }
    public Product addProduct(Product product, MultipartFile image) throws IOException {
        //Here we have to first set merge the product and the image:
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return repo.save(product);
    }
    public Product updateProduct(int productId, Product product, MultipartFile image) throws IOException {
        product.setId(productId); // ✅ overwrite whatever id came in body
        product.setImageName(image.getOriginalFilename());
        product.setImageType(image.getContentType());
        product.setImageData(image.getBytes());
        return repo.save(product);
    }
    public void deleteProduct(int productId)
    {
        repo.deleteById(productId);
    }
    public List<Product>searchProducts(String keyword)
    {
        return repo.searchProducts(keyword);
    }
}
