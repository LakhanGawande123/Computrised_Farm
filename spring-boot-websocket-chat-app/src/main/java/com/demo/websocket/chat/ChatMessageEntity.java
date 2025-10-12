//package com.demo.websocket.chat;
//
//import jakarta.persistence.*;
//import lombok.*;
//
//import java.time.LocalDateTime;
//
//@Entity
//@Table(name = "chat_messages")
//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
//public class ChatMessageEntity {
//    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    private Long id;
//
//    private String sender;
//    private String recipient;
//    private String content;
//    private String roomId;
//    private LocalDateTime timestamp;
//
//    @Enumerated(EnumType.STRING)
//    private MessageType type;
//}
