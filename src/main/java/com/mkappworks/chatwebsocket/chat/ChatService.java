package com.mkappworks.chatwebsocket.chat;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.listener.ChannelTopic;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
@RequiredArgsConstructor
@Slf4j
public class ChatService {
    private final RedisTemplate<String, Object> redisTemplate;
    private final ChannelTopic channelTopic;

    // Send a message to the clients
    public ChatMessage sendChatMessage(ChatMessage chatMessage) {
        chatMessage.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        redisTemplate.convertAndSend(channelTopic.getTopic(), chatMessage);

        return chatMessage;
    }

    // Add users to the application
    public ChatMessage addUser(ChatMessage chatMessage) {
        chatMessage.setMessageType(MessageType.JOIN);
        chatMessage.setMessage(chatMessage.getUserName() + " has joined the chat");
        chatMessage.setTimestamp(LocalDateTime.now().format(DateTimeFormatter.ISO_LOCAL_DATE_TIME));

        log.info("User joined: {}", chatMessage.getUserName());

        redisTemplate.convertAndSend(channelTopic.getTopic(), chatMessage);

        return chatMessage;
    }
}
