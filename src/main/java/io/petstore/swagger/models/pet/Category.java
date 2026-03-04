package io.petstore.swagger.models.pet;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Category {
    @JsonProperty("id")
    public Integer id;
    @JsonProperty("name")
    public String name;
}
