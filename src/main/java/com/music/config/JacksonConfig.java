package com.music.config;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer;
import com.fasterxml.jackson.databind.module.SimpleModule;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.converter.json.Jackson2ObjectMapperBuilder;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Configuration
public class JacksonConfig {

    private static final String DATE_TIME_PATTERN = "yyyy-MM-dd HH:mm:ss";

    @Bean
    public Jackson2ObjectMapperBuilder jackson2ObjectMapperBuilder() {
        Jackson2ObjectMapperBuilder builder = new Jackson2ObjectMapperBuilder();

        // 自定义模块：处理所有字符串类型的空值和空白
        SimpleModule module = new SimpleModule();
        module.addDeserializer(String.class, new StdScalarDeserializer<String>(String.class) {
            @Override
            public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
                String value = p.getValueAsString();
                // 空字符串、全空格字符串 都转为 null
                if (value == null || value.trim().isEmpty()) {
                    return null;
                }
                return value;
            }
        });

        // ========== 2. 新增：Java 8 时间类型序列化支持 ==========
        JavaTimeModule javaTimeModule = new JavaTimeModule();
        // 配置 LocalDateTime 序列化（Java对象 → JSON字符串）
        javaTimeModule.addSerializer(LocalDateTime.class,
                new LocalDateTimeSerializer(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN)));
        // 配置 LocalDateTime 反序列化（JSON字符串 → Java对象）
        javaTimeModule.addDeserializer(LocalDateTime.class,
                new LocalDateTimeDeserializer(DateTimeFormatter.ofPattern(DATE_TIME_PATTERN)));

        // ========== 3. 注册所有模块 ==========
        builder.modulesToInstall(module, javaTimeModule);

        // ========== 4. 全局特性配置 ==========
        // 开启：空字符串转为对象类型的 null（对 Integer、Long 等生效）
        builder.featuresToEnable(DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT);
        // 关闭：将日期序列化为时间戳数组（必须关闭，否则LocalDateTime会变成[2026,6,2,10,30,0]）
        builder.featuresToDisable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
        // 开启：忽略JSON中存在但Java对象中不存在的字段（提高接口兼容性）
        builder.featuresToEnable(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES);

        return builder;
    }

        /*builder.modules(module);
        // 开启：空字符串转为对象类型的 null（对 Integer、Long 等生效）
        builder.featuresToEnable(com.fasterxml.jackson.databind.DeserializationFeature.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT);

        return builder;*/

}
