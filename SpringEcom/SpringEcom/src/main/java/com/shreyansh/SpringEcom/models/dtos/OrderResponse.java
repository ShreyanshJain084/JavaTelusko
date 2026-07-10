package com.shreyansh.SpringEcom.models.dtos;

import java.time.LocalDate;
import java.util.List;

public record OrderResponse(
        String orderId,
        String customerName,
        String email,
        String status,
        LocalDate orderDate,
        List<OrderItemResponse> items
) {
}
//NOTES:
//Does record have default constructors?
//
//        11:58 PM
//No, Records Do NOT Have Default No-Arg Constructors
//What Records Have
//        java
//public record ProductDTO(int id, String name, BigDecimal price) {
//}
//Java automatically generates:
//
//        ✅ Canonical constructor (all fields)
//✅ Getters (id(), name(), price())
//        ✅ equals(), hashCode(), toString()
//❌ No no-arg constructor
//❌ No setters (records are immutable)
//Proof
//        java
//// ✅ Works — canonical constructor
//ProductDTO dto = new ProductDTO(1, "Laptop", new BigDecimal("2399.99"));
//
//// ❌ FAILS — no no-arg constructor exists
//ProductDTO dto = new ProductDTO();
//This is Why Records Can't Be JPA Entities
//java
//// ❌ FAILS — JPA requires a no-arg constructor
//@Entity
//public record Product(int id, String name) { }
//JPA/Hibernate needs a no-arg constructor to:
//
//Create an empty object first
//Then populate fields one by one after fetching from DB
//Records are immutable and have no no-arg constructor — so JPA can't work with them.
//
//Record vs Class vs Lombok
//Feature	Plain Class	Lombok @Data	Record
//No-arg constructor	❌ Manual	✅ @NoArgsConstructor	❌ No
//All-arg constructor	❌ Manual	✅ @AllArgsConstructor	✅ Yes (canonical)
//Getters	❌ Manual	✅ Yes (getName())	✅ Yes (name())
//Setters	❌ Manual	✅ Yes	❌ No (immutable)
//Can be @Entity	✅ Yes	✅ Yes	❌ No
//Can be DTO	✅ Yes	✅ Yes	✅ Yes (ideal for DTOs)
//Bottom Line
//Records only have a canonical constructor (all fields) — no no-arg constructor, no setters. This makes them perfect for immutable DTOs but incompatible with JPA entities.
//
//
//
//
//
//
//
//Claude is AI and can make mistakes. Please dou
