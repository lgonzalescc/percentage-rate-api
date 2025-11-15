package com.spring.challenge.mapper;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.spring.challenge.dto.HistoryDto;
import com.spring.challenge.model.History;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.Map;

@SuppressWarnings("unchecked")
@Mapper(componentModel = "spring")
public interface HistoryMapper {

    @Mapping(target = "params", expression = "java(parseJson(history.getParams()))")
    @Mapping(target = "response", expression = "java(parseJson(history.getResponse()))")
    HistoryDto toDto(History history);

    default Map<String,Object> parseJson(String json) {
        if (json == null) return null;
        try {
            return new ObjectMapper().readValue(json, Map.class);
        } catch (Exception e) {
            return null;
        }
    }
}
