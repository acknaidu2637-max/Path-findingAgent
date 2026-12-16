package com.pathfinderApplication.PathFinderApplication.algorithm;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

@Component
public class DFSAlgorithm implements PathfindingAlgorithm	{
	
	public SearchResult findPath(Grid grid,Cell start,Cell end) {
		long startTime = System.nanoTime();
		
		Deque<Cell> stack = new ArrayDeque<>();
		Set<Cell> visited = new HashSet<>();
		Map<Cell,Cell> parentMap = new HashMap<>();
		List<Cell> path = new ArrayList<>();
		
		int nodesExplored = 0;
		
		if(grid == null || start == null || end == null ||  !grid.isInside(start) || !grid.isInside(end) || grid.isBlocked(start) || grid.isBlocked(end)) {
			long executionTIme = System.nanoTime() - startTime;
			
			return new SearchResult(path,false,nodesExplored,executionTIme,"DFS");
		}
		
		stack.push(start);
		visited.add(start);
		
		boolean pathFound = false;
		
		while(!stack.isEmpty()) {
			Cell current = stack.pop();
			nodesExplored++;
			
			if(current.equals(end)) {
				pathFound = true;
				break;
			}
			
			for(Cell neighbor : grid.getNeighbors(current)) {
				if(!visited.contains(neighbor)) {
					
					visited.add(neighbor);
					parentMap.put(neighbor, current);
					
					stack.push(neighbor);
				}
			}
		}
		
		if(pathFound) {
			Cell current = end;
			
			while(current != null) {
				path.add(current);
				current = parentMap.get(current);
			}
			
			Collections.reverse(path);
		}
		
		long executionTime = System.nanoTime() - startTime;
		
		return new SearchResult(path,pathFound,nodesExplored,executionTime,"DFS");
	}
}
