package com.shreyansh.SpringAiCode.controllers;

import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.vectorstore.SimpleVectorStore;
//import org.springframework.ai.vectorstore.pgvector.PgVectorStore;
import org.springframework.ai.vectorstore.redis.RedisVectorStore;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
//import org.springframework.jdbc.core.JdbcTemplate;
import redis.clients.jedis.JedisPooled;
import redis.clients.jedis.RedisClient;

//@Configuration
//public class AppConfig
//{
//    @Bean
//   public VectorStore vectorStore(@Qualifier("openAiEmbeddingModel") EmbeddingModel embeddingModel)
//   {
//       return SimpleVectorStore.builder(embeddingModel).build();
//   }
//}


//Implementing Pg Vector Store:
//@Configuration
//public class AppConfig
//{
//    @Bean
//   public VectorStore vectorStore(JdbcTemplate jdbcTemplate,@Qualifier("openAiEmbeddingModel") EmbeddingModel embeddingModel)
//   {
//       return PgVectorStore.builder(jdbcTemplate,embeddingModel).dimensions(1536).build();
//   }
//}

//Implementing Pg Vector Store:
//@Configuration
//public class AppConfig
//{
//    @Bean
//    public VectorStore vectorStore(JdbcTemplate jdbcTemplate,@Qualifier("openAiEmbeddingModel") EmbeddingModel embeddingModel)
//    {
//        return PgVectorStore.builder(jdbcTemplate,embeddingModel).dimensions(1536).build();
//    }
//}


//Redis VectorStore Implementation:
@Configuration
public class AppConfig {

    @Bean
    public RedisClient redisClient() {
        return RedisClient.create("redis://localhost:6379");
    }

    @Bean
    public VectorStore vectorStore(RedisClient redisClient, @Qualifier("openAiEmbeddingModel") EmbeddingModel embeddingModel) {
        return RedisVectorStore.builder(redisClient, embeddingModel)
                .indexName("product-index")
                .initializeSchema(true)
                .build();
    }


}