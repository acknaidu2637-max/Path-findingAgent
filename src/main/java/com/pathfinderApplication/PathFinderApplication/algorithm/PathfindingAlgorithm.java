package com.pathfinderApplication.PathFinderApplication.algorithm;

import com.pathfinderApplication.PathFinderApplication.model.Cell;
import com.pathfinderApplication.PathFinderApplication.model.Grid;
import com.pathfinderApplication.PathFinderApplication.model.SearchResult;

public interface PathfindingAlgorithm {
	SearchResult findPath(Grid grid,Cell start,Cell end);
}
