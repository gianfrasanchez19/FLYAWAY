package com.flyaway.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import java.util.List;

@Getter
@AllArgsConstructor
public class NewFlightManyResponseDTO {
    private List<String> ids;
}
