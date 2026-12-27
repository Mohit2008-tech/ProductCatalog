package com.dev.ProductCatalog.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class GroqPitchResponseDto {

    private List<Choices> choices;
}
