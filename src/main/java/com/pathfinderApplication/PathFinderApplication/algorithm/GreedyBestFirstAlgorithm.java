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
public class GreedyBestFirstAlgorithm implements PathfindingAlgorithm{
	
	public SearchResult findPath(Grid grid, Cell start, Cell end) {

        long startTime = System.nanoTime();

        PriorityQueue<QueueEntry> openSet =
                new PriorityQueue<>(
                        Comparator.comparingInt(entry -> entry.hScore)
                );

        Set<Cell> visited = new HashSet<>();
        Map<Cell, Cell> parentMap = new HashMap<>();

        List<Cell> path = new ArrayList<>();
        int nodesExplored = 0;

        if (grid == null || start == null || end == null
                || !grid.isInside(start) || !grid.isInside(end)
                || grid.isBlocked(start) || grid.isBlocked(end)) {

            long executionTime = System.nanoTime() - startTime;

            return new SearchResult(
                    path, false, nodesExplored, executionTime, "Greedy"
            );
        }

        visited.add(start);

        openSet.offer(
                new QueueEntry(start, heuristic(start, end))
        );

        boolean pathFound = false;

        while (!openSet.isEmpty()) {

            QueueEntry entry = openSet.poll();
            Cell current = entry.cell;

            nodesExplored++;

            if (current.equals(end)) {
                pathFound = true;
                break;
            }

            for (Cell neighbor : grid.getNeighbors(current)) {

                if (!visited.contains(neighbor)) {

                    visited.add(neighbor);
                    parentMap.put(neighbor, current);

                    openSet.offer(
                            new QueueEntry(
                                    neighbor, heuristic(neighbor, end)
                            )
                    );
                }
            }
        }

        if (pathFound) {

            Cell current = end;

            while (current != null) {
                path.add(current);
                current = parentMap.get(current);
            }

            Collections.reverse(path);
        }

        long executionTime = System.nanoTime() - startTime;

        return new SearchResult(
                path, pathFound, nodesExplored, executionTime, "Greedy"
        );
    }

    // Manhattan distance heuristic
    private int heuristic(Cell current, Cell end) {

        return Math.abs(current.getRow() - end.getRow())
                + Math.abs(current.getCol() - end.getCol());
    }

    private static class QueueEntry {

        private final Cell cell;
        private final int hScore;

        private QueueEntry(Cell cell, int hScore) {
            this.cell = cell;
            this.hScore = hScore;
        }
    }
}
