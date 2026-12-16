package com.pathfinderApplication.PathFinderApplication.model;

import java.util.Objects;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Cell {
	private int row;
	private int col;
	
	@Override
	public boolean equals(Object obj) {
		if(this == obj)
			return true;
		if(obj == null || getClass() != obj.getClass())
			return false;
		Cell cell = (Cell) obj;
		return row == cell.row && col == cell.col;
	}
	
	@Override
	public int hashCode() {
		return Objects.hash(row,col);
	}
}
