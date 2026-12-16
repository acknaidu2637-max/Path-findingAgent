package com.pathfinderApplication.PathFinderApplication.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import lombok.Getter;


@Getter
public class SearchResult {
	private List<Cell> path;
	private boolean pathFound;
	private int nodesExplored;
	private long executionTimeNanos;
	private String algorithm;
	
	public SearchResult(List<Cell> path,boolean pathFound,int nodesExplored,long executionTimeNanos,String algorithm) {
		this.path = (path == null)?new ArrayList<>(): new ArrayList<>(path);
		this.pathFound = pathFound;
		this.nodesExplored = nodesExplored;
		this.executionTimeNanos = executionTimeNanos;
		this.algorithm=algorithm;
	}
	
	public List<Cell> getPath(){
		return Collections.unmodifiableList(path);
	}
}
