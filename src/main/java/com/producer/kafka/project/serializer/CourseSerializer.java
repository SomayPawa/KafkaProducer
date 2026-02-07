package com.producer.kafka.project.serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.producer.kafka.project.model.Course;
import org.apache.kafka.common.serialization.Serializer;

import java.util.Map;

public class CourseSerializer implements Serializer<Course> {
    @Override
    public void configure(Map<String, ?> configs, boolean isKey) {
    }
    public CourseSerializer() {
    }

    @Override
    public byte[] serialize(String arg0, Course arg1) {
        byte[] retVal = null;
        ObjectMapper objectMapper = new ObjectMapper();
        try{
            retVal = objectMapper.writeValueAsString(arg1).getBytes();
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }

        return retVal;
    }

    @Override
    public void close(){}
}
