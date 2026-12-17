package com.pathfinderApplication.PathFinderApplication.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class GridAnalysisDTO {
	private int totalCells;
	private int blockedCells;
	private int freeCells;
	private double obstacleDensity;
	private int manhattanDistance;
	private double freeCellDensity;
	
}
