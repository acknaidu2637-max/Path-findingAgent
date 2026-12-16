package com.pathfinderApplication.PathFinderApplication.algorithm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

import org.springframework.stereotype.Component;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

@Component
public class AStarAlgorithm implements PathfindingAlgorithm{
	 
	public SearchResult findPath(Grid grid,Cell start,Cell end) {
		long startTime = System.nanoTime();
		
		PriorityQueue<QueueEntry> openSet = new PriorityQueue<>(Comparator.comparingInt(entry -> entry.fScore));
		
		Set<Cell> closedSet = new HashSet<>();
		Map<Cell,Cell> parentMap = new HashMap<>();
		Map<Cell,Integer> gScore = new HashMap<>();
		
		List<Cell> path = new ArrayList<>();
		int nodesExplored = 0;
		
		if(grid == null || start == null || end == null || !grid.isInside(start) || !grid.isInside(end) || grid.isBlocked(start) || grid.isBlocked(end)) {
			long executionTime = System.nanoTime() - startTime;
			
			return new SearchResult(path,false,nodesExplored,executionTime,"A*");
		}
		
		gScore.put(start,0);
		
		openSet.offer(new QueueEntry(start,0,heuristic(start,end)));
		
		boolean pathFound = false;
		
		while(!openSet.isEmpty()) {
			QueueEntry entry = openSet.poll();
			Cell current = entry.cell;
			
			if(entry.gScore != gScore.getOrDefault(current, Integer.MAX_VALUE)) {
				continue;
			}
			
			if(closedSet.contains(current)) {
				continue;
			}
			
			closedSet.add(current);
			nodesExplored++;
			
			if(current.equals(end)) {
				pathFound = true;
				break;
			}
			
			
			for(Cell neighbor : grid.getNeighbors(current)) {
				if(closedSet.contains(neighbor)) {
					continue;
				}
				
				int tentativeGScore = entry.gScore + 1;
				
				if(tentativeGScore < gScore.getOrDefault(neighbor, Integer.MAX_VALUE)) {
					parentMap.put(neighbor, current);
					gScore.put(neighbor, tentativeGScore);
					
					int fScore = tentativeGScore + heuristic(neighbor,end);
					
					openSet.offer(new QueueEntry(neighbor,tentativeGScore,fScore));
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
		
		return new SearchResult(path,pathFound,nodesExplored,executionTime,"A*");
	}
	
	private int heuristic(Cell current, Cell end) {
		return Math.abs(current.getRow() - end.getRow()) + Math.abs(current.getCol() - end.getCol());
	}
	
	private static class QueueEntry{
		private final Cell cell;
		private final int gScore;
		private final int fScore;
		
		private QueueEntry(Cell cell,int gScore,int fScore) {
			this.cell = cell;
			this.gScore = gScore;
			this.fScore = fScore;
		}
	}
}
