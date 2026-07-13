package com.suzuki.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;

@Data
public class RegisterDTO {

    @JsonProperty("userName")
    private String name;
    private String email;
}
