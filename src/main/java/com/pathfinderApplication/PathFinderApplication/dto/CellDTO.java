package com.pathfinderApplication.PathFinderApplication.dto;

import jakarta.validation.constraints.Min;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class CellDTO {
	@Min(0)
	private int row;
	@Min(0)
	private int col;
	
}
