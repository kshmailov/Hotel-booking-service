package com.example.springboot_final_project_hotel.configuration;

import com.example.springboot_final_project_hotel.kafka.event.RoomBookedEvent;
import com.example.springboot_final_project_hotel.kafka.event.UserRegisteredEvent;
import org.apache.kafka.clients.consumer.ConsumerConfig;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.common.serialization.StringDeserializer;
import org.apache.kafka.common.serialization.StringSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.env.Environment;
import org.springframework.kafka.config.ConcurrentKafkaListenerContainerFactory;
import org.springframework.kafka.core.*;
import org.springframework.kafka.support.serializer.JsonDeserializer;
import org.springframework.kafka.support.serializer.JsonSerializer;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Configuration
public class KafkaConfig {

    private static String required(Environment env, String key) {
        return Objects.requireNonNull(env.getProperty(key), () -> "Missing required property: " + key);
    }

    private static String optional(Environment env, String key, String defaultValue) {
        String v = env.getProperty(key);
        return (v == null || v.isBlank()) ? defaultValue : v;
    }

    @Bean
    public ProducerFactory<String, Object> producerFactory(Environment env) {
        String bootstrap = required(env, "spring.kafka.bootstrap-servers");

        Map<String, Object> props = new HashMap<>();
        props.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap);
        props.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class);
        props.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, JsonSerializer.class);

        props.put(JsonSerializer.ADD_TYPE_INFO_HEADERS, false);

        return new DefaultKafkaProducerFactory<>(props);
    }

    @Bean
    public KafkaTemplate<String, Object> kafkaTemplate(ProducerFactory<String, Object> pf) {
        return new KafkaTemplate<>(pf);
    }

    @Bean
    public ConsumerFactory<String, UserRegisteredEvent> userRegisteredConsumerFactory(Environment env) {
        return buildConsumerFactory(env, UserRegisteredEvent.class);
    }

    @Bean
    public ConsumerFactory<String, RoomBookedEvent> roomBookedConsumerFactory(Environment env) {
        return buildConsumerFactory(env, RoomBookedEvent.class);
    }

    private <T> ConsumerFactory<String, T> buildConsumerFactory(Environment env, Class<T> valueClass) {
        String bootstrap = required(env, "spring.kafka.bootstrap-servers");
        String groupId = required(env, "spring.kafka.consumer.group-id");
        String autoOffsetReset = optional(env, "spring.kafka.consumer.auto-offset-reset", "earliest");

        JsonDeserializer<T> deserializer = new JsonDeserializer<>(valueClass);
        deserializer.addTrustedPackages("*");
        deserializer.setUseTypeHeaders(false);

        Map<String, Object> props = new HashMap<>();
        props.put(ConsumerConfig.BOOTSTRAP_SERVERS_CONFIG, bootstrap);
        props.put(ConsumerConfig.GROUP_ID_CONFIG, groupId);
        props.put(ConsumerConfig.AUTO_OFFSET_RESET_CONFIG, autoOffsetReset);

        return new DefaultKafkaConsumerFactory<>(props, new StringDeserializer(), deserializer);
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, UserRegisteredEvent> userRegisteredKafkaListenerFactory(
            ConsumerFactory<String, UserRegisteredEvent> cf
    ) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, UserRegisteredEvent>();
        factory.setConsumerFactory(cf);
        return factory;
    }

    @Bean
    public ConcurrentKafkaListenerContainerFactory<String, RoomBookedEvent> roomBookedKafkaListenerFactory(
            ConsumerFactory<String, RoomBookedEvent> cf
    ) {
        var factory = new ConcurrentKafkaListenerContainerFactory<String, RoomBookedEvent>();
        factory.setConsumerFactory(cf);
        return factory;
    }
}
