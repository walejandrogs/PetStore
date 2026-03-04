package io.petstore.swagger.models.pet;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor

public class PostPetModel {
    @JsonProperty("id")
    public Long id;

    @JsonProperty("category")
    public Category category;

    @JsonProperty("name")
    public String name;

    @JsonProperty("photoUrls")
    public List<String> photoUrls;

    @JsonProperty("tags")
    public List<Tag> tags;

    @JsonProperty("status")
    public String status;
}
