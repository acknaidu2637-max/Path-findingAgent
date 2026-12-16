package com.pathfinderApplication.PathFinderApplication.dto;

import java.util.List;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PathfindingRequest {
	@Min(1)
	private int rows;
	@Min(1)
	private int cols;
	@NotNull
	@Valid
	private CellDTO start;
	@NotNull
	@Valid
	private CellDTO destination;
	@NotNull
	private List<@Valid CellDTO> obstacles;
	
	@NotBlank
	private String algorithm;
}
