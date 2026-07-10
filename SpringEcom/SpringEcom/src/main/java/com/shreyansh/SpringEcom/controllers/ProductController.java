package com.shreyansh.SpringEcom.controllers;

import com.shreyansh.SpringEcom.models.Product;
import com.shreyansh.SpringEcom.services.ProductService;
import jakarta.persistence.Lob;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("api")
@CrossOrigin//This Annotation is used because our frontend and backend both are running on the different ports and by default the Spring is secured and it does not allow any request from any other port and therefore we have to give the permission
public class ProductController
{
//    @Autowired
//    private ProductService service;
//    @GetMapping("products")
//    public List<Product> getProducts()
//    {
//        return service.getProducts();
//    }
    //Now,we want to send the Status as well from the server side and for that we have to use @ResponseBody Annotation:
    //SEE THE SS
    //We can return the HTTP Status with the help of this Annotation
    @Autowired
    private ProductService service;
    @GetMapping("products")
    public ResponseEntity<List<Product>> getProducts()
    {
        return new ResponseEntity<>(service.getProducts(),HttpStatus.OK);
    }
    @GetMapping("product/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable("id") int id)
    {
        Product product=service.getProductById(id);
        if(product!=null)
        {
            return new ResponseEntity<>(product,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
    //Now,suppose the Client(Admin) wants to add a new Product and for that we have to create a Controller:
    //but wait the Added Product will also have image,how will the Client(Admin) be able to send the image to the backend?
    //So,firstly we will have some more fields in the Product Entity:
//    private String imageName;
//    private String imageType;
//    @Lob
//    private byte[] imageData;
    //Now,how are we going to send the image?
    //There are two ways to send the image from the Client to the server:
    //1)Convert the image in the text format and send it to the server and the server will decode it(using the 64 base encoder)
    //2)Send the JSON and the image separately and then the server will be able to accept them separately
    //And here we are using the 2nd Approach:
    @PostMapping("product")
    public ResponseEntity<?>addProduct(@RequestPart Product product, @RequestPart MultipartFile imageFile)//If we are sending some data/JSON from the client to the server then we can directly acceptit here with the help of @RequestBody
    {
        try{
            Product savedProduct=service.addProduct(product,imageFile);
            return new ResponseEntity<>(savedProduct,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    //Now,to test with the help of the POSTMAN,you need to send the data from the data-form tab:product->application/json,imageFile->auto

    //GETTING IMAGE ON THE UI:
    @GetMapping("product/{productId}/image")
    public ResponseEntity<byte[]>getImageByProductId(@PathVariable("productId") int productId)
    {
       Product product=service.getProductById(productId);
       if(product!=null)
       {
           return new ResponseEntity<>(product.getImageData(),HttpStatus.OK);
       }
       return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //UPDATING THE PRODUCT:
    @PutMapping("product/{productId}")
    public ResponseEntity<String> updateProduct(@PathVariable int productId,
                                                @RequestPart Product product,
                                                @RequestPart MultipartFile imageFile) {
        Product existing = service.getProductById(productId);
        if (existing == null) {
            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
        }
        try {
            service.updateProduct(productId, product, imageFile); // ✅ pass URL id
            return new ResponseEntity<>("UPDATED", HttpStatus.OK);
        } catch (Exception e) {
            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }

    //DELETING THE PRODUCT:
    @DeleteMapping("product/{productId}")
    public ResponseEntity<String>deleteProduct(@PathVariable int productId)
    {
        Product product=service.getProductById(productId);
        if(product!=null)
        {
            service.deleteProduct(productId);
            return new ResponseEntity<>("DELETED",HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //SEARCHING(Filter) Controller:
    @GetMapping("product/search")
    public ResponseEntity<List<Product>>searchProducts(@RequestParam String keyword)
    {
        List<Product>prods=service.searchProducts(keyword);
        return new ResponseEntity<>(prods,HttpStatus.OK);
    }

    //NOW WE ARE MOVING TOWARDS OUR NEXT PROJECT (ORDER PROJECT) WHICH IS IMPLEMENTED IN THIS PROJECT ONLY:
    //First we will create the DTOs:

    //NOTES:
    //JPA/Hibernate's save() behavior depends entirely on the entity's ID:
    //Condition Behavior:
    //id is 0 / null-> INSERT — treated as new entity
    //id matches an existing record->UPDATE — merges with existing record

    //Q.Suppose I want to add a new Product
    //In that case should I pass the productId in the body or it will be auto assigned?
    //ANS->
    //It Will Be Auto-Assigned
    //You should not pass id in the body when adding a new product. JPA/Hibernate will automatically assign it.
    //This works because of the @GeneratedValue annotation on your Product entity (which you likely have):
    //@Entity
    //public class Product {
    //    @Id
    //    @GeneratedValue(strategy = GenerationType.IDENTITY) // ← Auto-increments ID
    //    private int id;
    //    ...
    //}
    //What Happens in Each Case
    //Case 1 — No ID in body (Correct way)
    //json
    //{
    //    "name": "PAPAJAIn",
    //    "price": 2399.99,
    //    "category": "Electronics"
    //}
    //JPA sees id = 0 (default for int) → treats it as new → INSERT → DB auto-assigns ID (e.g., 4)
    //Case 2 — ID passed in body (Problematic ⚠️)
    //json
    //{
    //    "id": 99,
    //    "name": "PAPAJAIn",
    //    "price": 2399.99
    //}
    //If ID 99 doesn't exist → JPA may throw an error or insert with ID 99 depending on your DB
    //If ID 99 already exists → JPA will UPDATE that record instead of inserting a new one — dangerous!
    //Bottom Line
    //Scenario	Pass ID in body?
    //POST — Add new product->No, let DB auto-assign
    //PUT — Update existing product->Yes, or rely on URL path variable
    //Simply send your POST request without the id field and the database will handle it automatically.


    //---------------------------VERY VERY IMPORTANT CONVERSATION-------------------------------------
    //Q.Now,Suppose I want to update the product
    //Should I pass productId in the URL?
    //    Should I pass productId in the body?
    //    Should the both ids be same or different?
    //    What will happen in each case?
    //    Explain in detail

    //    ANS->
    //    Show less
    //    Analyzing Your Current Code
    //    Let me trace exactly what your current code does:

    //    java
    // Controller
    //    @PutMapping("product/{productId}")
    //    public ResponseEntity<String> updateProduct(@PathVariable int productId,
    //                                                @RequestPart Product product,
    //                                                @RequestPart MultipartFile imageFile) {
    //        Product updatedProduct = service.updateProduct(product, imageFile); // productId is NEVER used
    //    }
    //
    //    // Service
    //    public Product updateProduct(Product product, MultipartFile image) throws IOException {
    //        product.setImageName(...);
    //        product.setImageType(...);
    //        product.setImageData(...);
    //        return repo.save(product); // saves based on whatever ID is in the body
    //    }
    //    The URL's productId is completely ignored. Only the body's id controls which product gets updated.
    //
    //    All Possible Cases
    //    Case 1 — ID in URL only, no ID in body
    //    URL:  PUT /api/product/3
    //    Body: { "name": "PAPAJAIn", "price": 2399.99, ... }  // no id field
    //    product.id defaults to 0 (since int primitive default is 0)
    //    repo.save() sees id = 0 → treats it as new entity → INSERT
    //    ❌ A brand new product is created instead of updating product 3
    //    URL's productId = 3 is completely ignored
    //    Case 2 — ID in body only, no meaningful URL ID
    //    URL:  PUT /api/product/999   // any random number
    //    Body: { "id": 3, "name": "PAPAJAIn", "price": 2399.99, ... }
    //    repo.save() sees id = 3 → finds existing record → UPDATE product 3
    //    ✅ Update works, but only by coincidence
    //    ❌ URL's productId = 999 is completely ignored — misleading and dangerous
    //    Case 3 — Same ID in both URL and body (your current working scenario)
    //    URL:  PUT /api/product/3
    //    Body: { "id": 3, "name": "PAPAJAIn", "price": 2399.99, ... }
    //    repo.save() sees id = 3 → finds existing record → UPDATE product 3
    //    ✅ Works correctly but only by coincidence
    //    URL's productId is still ignored — it just happens to match
    //    Case 4 — Different IDs in URL and body
    //    URL:  PUT /api/product/5
    //    Body: { "id": 3, "name": "PAPAJAIn", "price": 2399.99, ... }
    //    repo.save() sees id = 3 → UPDATE product 3
    //    ❌ Product 5 is untouched — not what the URL implied
    //    ❌ No error thrown — silent wrong behavior
    //    Summary Table
    //    URL ID	Body ID	Result
    //    3	❌ none	❌ New product INSERT (id=0)
    //    999	3	✅ Updates product 3 (URL ignored)
    //        3	3	✅ Updates product 3 (works by coincidence)
    //        5	3	❌ Updates product 3 silently (wrong!)
    //    The Right Approach
    //    You should pass ID in the URL and use it in the service — this is the standard REST convention:
    //
    //    java
    //// Controller — pass productId to service
    //    @PutMapping("product/{productId}")
    //    public ResponseEntity<String> updateProduct(@PathVariable int productId,
    //                                                @RequestPart Product product,
    //                                                @RequestPart MultipartFile imageFile) {
    //        Product existing = service.getProductById(productId);
    //        if (existing == null) {
    //            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
    //        }
    //        try {
    //            service.updateProduct(productId, product, imageFile); // ✅ pass URL id
    //            return new ResponseEntity<>("UPDATED", HttpStatus.OK);
    //        } catch (Exception e) {
    //            return new ResponseEntity<>(e.getMessage(), HttpStatus.BAD_REQUEST);
    //        }
    //    }
    //
    // Service — URL id always wins
    //public Product updateProduct(int productId, Product product, MultipartFile image) throws IOException {
    //        product.setId(productId); // ✅ overwrite whatever id came in body
    //        product.setImageName(image.getOriginalFilename());
    //        product.setImageType(image.getContentType());
    //        product.setImageData(image.getBytes());
    //        return repo.save(product);
    //}
    //Then you only need the ID in the URL — the body ID becomes irrelevant:
    //
    //URL:  PUT /api/product/3
    //Body: { "name": "PAPAJAIn", "price": 2399.99, ... }  // no id needed
    //And one more thing
    //Like is it necessary to pass the id in the url in my incorrect approach?
    //
    //        6:45 PM
    //No, It's Not Necessary in Your Current Code
    //Since your productId from the URL is completely ignored, you could literally pass anything in the URL and it wouldn't matter:
    //
    //PUT /api/product/999    ✅ Works (if body has correct id)
    //PUT /api/product/0      ✅ Works (if body has correct id)
    //PUT /api/product/abc    ❌ Fails — type mismatch, int can't parse "abc"
    //PUT /api/product/3      ✅ Works (if body has correct id)
    //The only thing that would break it is passing a non-integer value since your @PathVariable is typed as int:
    //
    //java
    //@PutMapping("product/{productId}")
    //public ResponseEntity<String> updateProduct(@PathVariable int productId, ...) // ← expects int
    //But Then Why Does the URL Even Exist?
    //In your current code, the URL {productId} serves zero functional purpose — it's just there because:
    //
    //It follows REST naming conventions (PUT /product/{id})
    //Spring requires the {productId} placeholder to be in the URL since @PathVariable is declared
    //If you remove {productId} from the URL but keep @PathVariable, Spring will throw MissingPathVariableException — which is exactly the error you resolved at the very start of this conversation!
    //So ironically, that error exists because the URL id is declared but not functionally used in your logic.




}
