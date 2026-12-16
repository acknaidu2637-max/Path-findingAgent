package com.pathfinderApplication.PathFinderApplication.test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.pathfinderApplication.PathFinderApplication.algorithm.AStarAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.BFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.DFSAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.GreedyBestFirstAlgorithm;
import com.pathfinderApplication.PathFinderApplication.algorithm.PathfindingAlgorithm;
import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

public class PathfindingTest {
	private Grid grid;
	private Cell start;
	private Cell end;
	private BFSAlgorithm bfs;
	private DFSAlgorithm dfs;
	private AStarAlgorithm aStar;
	private GreedyBestFirstAlgorithm greedy;
	
	@BeforeEach
	void setUp() {
		grid = new Grid(5,5);
		
		start = new Cell(0,0);
		
		end = new Cell(4,4);
		
		grid.addObstacle(new Cell(1,1));
		grid.addObstacle(new Cell(1,2));
		grid.addObstacle(new Cell(2,3));
		grid.addObstacle(new Cell(3,0));
		grid.addObstacle(new Cell(3,1));
		grid.addObstacle(new Cell(3,3));
		
		bfs = new BFSAlgorithm();
		dfs = new DFSAlgorithm();
		aStar = new AStarAlgorithm();
		greedy = new GreedyBestFirstAlgorithm();
	}
	
	
	@Test
	void testBFS() {
		SearchResult result = bfs.findPath(grid, start, end);
		
		assertTrue(result.isPathFound());
		assertValidPath(result);
		printPath(result);
	}
	
	@Test
	void testDFS() {
		SearchResult result = dfs.findPath(grid, start, end);
		
		assertTrue(result.isPathFound());
		assertValidPath(result);
		printPath(result);
	}
	
	@Test
	void testAStar() {
		SearchResult result = aStar.findPath(grid,start,end);
		
		assertTrue(result.isPathFound());
		
		assertValidPath(result);
		
		printPath(result);
	}
	
	@Test
	void testGreedy() {
		SearchResult result = greedy.findPath(grid, start, end);
		
		assertTrue(result.isPathFound());
		assertValidPath(result);
		printPath(result);
	}
	
	@Test
	void testNoPathExists() {
		Grid blockedGrid = new Grid(3,3);
		
		blockedGrid.addObstacle(new Cell(1,0));
		blockedGrid.addObstacle(new Cell(1,1));
		blockedGrid.addObstacle(new Cell(1,2));
		
		Cell source = new Cell(0,0);
		Cell destination = new Cell(2,2);
		
		List<PathfindingAlgorithm> algorithms = List.of(bfs,dfs,aStar,greedy);
		
		for(PathfindingAlgorithm algorithm : algorithms) {
			SearchResult result = algorithm.findPath(blockedGrid, source, destination);
			
			assertFalse(result.isPathFound());
			assertTrue(result.getPath().isEmpty());
		}
	}
	
	@Test
	void testStartEqualsEnd() {
		Cell sameCell = new Cell(2,2);
		
		List<PathfindingAlgorithm> algorithms = List.of(bfs,dfs,aStar,greedy);
		
		for(PathfindingAlgorithm algorithm : algorithms) {
			SearchResult result = algorithm.findPath(grid, sameCell, sameCell);
			
			
			assertTrue(result.isPathFound());
			assertEquals(1,result.getPath().size());
			assertEquals(sameCell,result.getPath().get(0));
		}
	}
	
	private void assertValidPath(SearchResult result) {
		List<Cell> path = result.getPath();
		
		assertFalse(path.isEmpty());
		
		assertEquals(start,path.get(0));
		assertEquals(end,path.get(path.size() - 1));
		
		for(int i = 0;i < path.size();i++) {
			Cell current = path.get(i);
			
			assertTrue(grid.isInside(current));
			assertFalse(grid.isBlocked(current));
			
			if(i > 0) {
				
				Cell previous = path.get(i - 1);
				
				int distance = Math.abs(current.getRow() - previous.getRow()) + Math.abs(current.getCol() - previous.getCol());
				
				assertEquals(1,distance);
			}
		}
	}
	
	private void printPath(SearchResult result) {
		System.out.println("Algorithm: " + result.getAlgorithm());
		System.out.println("Path found: " + result.isPathFound());
		System.out.println("Path: " + result.getPath());
		System.out.println("Nodes explored: " + result.getNodesExplored());
		System.out.println("Execution time: " + result.getExecutionTimeNanos() + " ns");
	}
}
