package com.flyaway.dto;

import com.flyaway.entity.Flight;
import lombok.Getter;
import lombok.Setter;
import java.util.List;

@Getter
@Setter
public class NewFlightManyRequestDTO {
    private List<Flight> inputs;
}
