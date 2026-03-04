package io.petstore.swagger.models.pet;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonProperty;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class Tag {
    @JsonProperty("id")
    public Integer id;
    @JsonProperty("name")
    public String name;
}
