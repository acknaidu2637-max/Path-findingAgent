package com.pathfinderApplication.PathFinderApplication.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

@Component
public class BFSAlgorithm implements PathfindingAlgorithm{
	
	public SearchResult findPath(Grid grid,Cell start,Cell end) {
		long startTime = System.nanoTime();
		Queue<Cell> queue = new LinkedList<>();
		Set<Cell> visited = new HashSet<>();
		
		Map<Cell, Cell> parentMap = new HashMap<>();
		
		List<Cell> path = new ArrayList<>();
		
		int nodesExplored = 0;
		
		if(grid == null || start == null || end == null || !grid.isInside(start) || !grid.isInside(end) || grid.isBlocked(start) || grid.isBlocked(end)) {
			long executionTime = System.nanoTime() - startTime;
			
			return new SearchResult(path,false,nodesExplored,executionTime,"BFS");
		}
		
		queue.offer(start);
		visited.add(start);
		
		boolean pathFound = false;
		
		while(!queue.isEmpty()) {
			Cell current = queue.poll();
			
			nodesExplored++;
			
			if(current.equals(end)) {
				pathFound = true;
				break;
			}
			
			for(Cell neighbor : grid.getNeighbors(current)) {
				
				if(!visited.contains(neighbor)) {
					visited.add(neighbor);
					parentMap.put(neighbor, current);
					queue.offer(neighbor);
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
		
		return new SearchResult(path,pathFound,nodesExplored,executionTime,"BFS");
	}
}
