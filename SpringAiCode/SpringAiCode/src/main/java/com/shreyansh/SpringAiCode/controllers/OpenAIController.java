package com.shreyansh.SpringAiCode.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.client.advisor.MessageChatMemoryAdvisor;
import org.springframework.ai.chat.memory.ChatMemory;
import org.springframework.ai.chat.memory.MessageWindowChatMemory;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.ai.document.Document;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.SimpleVectorStore;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.ai.chat.client.advisor.vectorstor.QuestionAnswerAdvisor;


import java.util.List;
import java.util.Map;

@RestController
public class OpenAIController
{
    //Asking Questions to OpenAIModel via Insomnia:
    private OpenAiChatModel chatModel;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatModel=chatModel;
//    }
//    @GetMapping("/api/{message}")
//    public String getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        String response=chatModel.call(message);
//        return response;
//    }

    //Working with ChatClient:
//    private ChatClient chatClient;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient= ChatClient.create(chatModel);
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        String response=chatClient.prompt(message).call().content();
//        return ResponseEntity.ok(response);
//    }

    //Working with ChatResponse and MetaData:
//    private ChatClient chatClient;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient= ChatClient.create(chatModel);
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        ChatResponse chatResponse=chatClient.prompt(message).call().chatResponse();
//        System.out.println(chatResponse.getMetadata().getModel());
//        String response=chatResponse.getResult().getOutput().getText();
//        return ResponseEntity.ok(response);
//    }

    //Working with ChatClient Builder:
//    private ChatClient chatClient;
//    public OpenAIController(ChatClient.Builder builder)
//    {
//        this.chatClient= builder.build();
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        ChatResponse chatResponse=chatClient.prompt(message).call().chatResponse();
//        System.out.println(chatResponse.getMetadata().getModel());
//        String response=chatResponse.getResult().getOutput().getText();
//        return ResponseEntity.ok(response);
//    }

    //Spring AI Memory Advisor:
//    private ChatClient chatClient;
//    ChatMemory chatMemory= MessageWindowChatMemory.builder().build();
//    public OpenAIController(ChatClient.Builder builder)
//    {
//        this.chatClient= builder
//                                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
//                                    .build();
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        ChatResponse chatResponse=chatClient.prompt(message).call().chatResponse();
//        System.out.println(chatResponse.getMetadata().getModel());
//        String response=chatResponse.getResult().getOutput().getText();
//        return ResponseEntity.ok(response);
//    }

    //Connecting Spring AI with Ollama:
    //we are creating a new controller Ollama Controller:
//    private ChatClient chatClient;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient=ChatClient.create(chatModel);
//    }
//    ChatMemory chatMemory= MessageWindowChatMemory.builder().build();
//    public OpenAIController(ChatClient.Builder builder)
//    {
//        this.chatClient= builder
//                                .defaultAdvisors(MessageChatMemoryAdvisor.builder(chatMemory).build())
//                                    .build();
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        ChatResponse chatResponse=chatClient.prompt(message).call().chatResponse();
//        System.out.println(chatResponse.getMetadata().getModel());
//        String response=chatResponse.getResult().getOutput().getText();
//        return ResponseEntity.ok(response);
//    }


    //Implementing Prompt Template:
    //Now,we will send a request from Insomnia regarding movie recommendations:
//    private ChatClient chatClient;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient=ChatClient.create(chatModel);
//    }
//    @GetMapping("/api/{message}")
//    public ResponseEntity<String> getAnswer(@PathVariable String message)
//    {
//        //return "Hello World"+message;
//        ChatResponse chatResponse=chatClient.prompt(message).call().chatResponse();
//        System.out.println(chatResponse.getMetadata().getModel());
//        String response=chatResponse.getResult().getOutput().getText();
//        return ResponseEntity.ok(response);
//    }
//    @PostMapping("/api/recommend")
//    public String recommend(@RequestParam String type,@RequestParam String year,@RequestParam String lang)
//    {
//        String tempt= """
//                      I want to watch a {type} movie tonight with good rating,
//                      looking for movies around this year {year}.
//                      The language I am looking for is {lang}.
//                      Suggest one specific movie and tell me the cast and length of the movie.
//
//                      Response format should be:
//                      1.Movie Name
//                      2.Basic Plot
//                      3.cast
//                      4.length
//                      5.imdb rating
//                      """;
//        PromptTemplate template=new PromptTemplate(tempt);
//        Prompt prompt=template.create(Map.of("type" ,type,"year",year,"lang",lang));
//        String response=chatClient.prompt(prompt).call().content();
//        return response;
//    }


    //Embedding Using Spring AI:
//    private ChatClient chatClient;
//    @Autowired
//    @Qualifier("openAiEmbeddingModel")
//    private EmbeddingModel embeddingModel;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient=ChatClient.create(chatModel);
//    }
//    @PostMapping("/api/embedding")
//    public float[] embeddings(@RequestParam String text)
//    {
//        return embeddingModel.embed(text);
//    }

    //Cosine Similarity Implementation:
//    private ChatClient chatClient;
//    @Autowired
//    @Qualifier("openAiEmbeddingModel")
//    private EmbeddingModel embeddingModel;
//    public OpenAIController(OpenAiChatModel chatModel)
//    {
//        this.chatClient=ChatClient.create(chatModel);
//    }
//    @PostMapping("/api/embedding")
//    public float[] embeddings(@RequestParam String text)
//    {
//        return embeddingModel.embed(text);
//    }
//    @PostMapping("/api/similarity")
//    public double getSimilarity(@RequestParam String text1,@RequestParam String text2)
//    {
//        float[] embedding1=embeddingModel.embed(text1);
//        float[] embedding2=embeddingModel.embed(text2);
//        double dot=0;
//        double norm1=0;
//        double norm2=0;
//        for(int i=0; i<embedding1.length; i++)
//        {
//           dot=dot+embedding1[i]*embedding2[i];
//           norm1=norm1+Math.pow(embedding1[i],2);
//           norm2=norm2+Math.pow(embedding2[i],2);
//        }
//        return dot/Math.sqrt(norm1)*Math.sqrt(norm2);
//    }

    //Simple Vector Store:
    @Autowired
    private VectorStore vectorStore;
    private ChatClient chatClient;
    @Autowired
    @Qualifier("openAiEmbeddingModel")
    private EmbeddingModel embeddingModel;
    public OpenAIController(OpenAiChatModel chatModel)
    {
        this.chatClient=ChatClient.create(chatModel);
    }
    @PostMapping("/api/embedding")
    public float[] embeddings(@RequestParam String text)
    {
        return embeddingModel.embed(text);
    }
    @PostMapping("/api/similarity")
    public double getSimilarity(@RequestParam String text1,@RequestParam String text2)
    {
        float[] embedding1=embeddingModel.embed(text1);
        float[] embedding2=embeddingModel.embed(text2);
        double dot=0;
        double norm1=0;
        double norm2=0;
        for(int i=0; i<embedding1.length; i++)
        {
            dot=dot+embedding1[i]*embedding2[i];
            norm1=norm1+Math.pow(embedding1[i],2);
            norm2=norm2+Math.pow(embedding2[i],2);
        }
        return dot/Math.sqrt(norm1)*Math.sqrt(norm2);
    }
    @PostMapping("/api/product")
    public List<Document> getProducts(@RequestParam String text)
    {
//          return vectorStore.similaritySearch(text);
          return vectorStore.similaritySearch(SearchRequest.builder().query(text).topK(5).build());
    }


    //RAG Implementation:
    @PostMapping("/api/ask")
    public String getAnswerUsingRag(@RequestParam String query) {
        return chatClient
                .prompt(query)
                .advisors(QuestionAnswerAdvisor.builder(vectorStore).build())
                .call()
                .content();

    }

}
