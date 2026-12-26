
import { useRef, useState } from 'react';
import Grid from './components/Grid/Grid';
import { findPath, compareAlgorithms } from './services/pathfindingService';
import './App.css';

const algorithmNames = {
    BFS: "BFS",
    DFS: "DFS",
    "A*": "A*",
    Greedy: "Greedy"
};


const getBestAlgorithm = (results) => {
    const successful = results.filter(result => result.pathFound);

    if (successful.length === 0) {
        return null;
    }

    // Find the shortest path discovered by any algorithm.
    const shortestLength = Math.min(
        ...successful.map(result => result.pathLength)
    );

    // BFS and A* guarantee shortest paths in our
    // unweighted grid with the current implementations.
    const optimalCandidates = successful.filter(result =>
        ["BFS", "A*"].includes(result.algorithm) &&
        result.pathLength === shortestLength
    );

    if (optimalCandidates.length === 0) {
        return null;
    }

    // Prefer fewer explored nodes, then lower execution time.
    optimalCandidates.sort((a, b) =>
        a.nodesExplored - b.nodesExplored ||
        a.executionTimeNanos - b.executionTimeNanos
    );

    const best = optimalCandidates[0];

    const bfs = successful.find(r => r.algorithm === "BFS");
    const astar = successful.find(r => r.algorithm === "A*");
    const greedy = successful.find(r => r.algorithm === "Greedy");

    let reason = `${best.algorithm} found an optimal shortest path of ${best.pathLength} cells.`;

    if (bfs && astar) {
        const other = best.algorithm === "A*" ? bfs : astar;

        const reduction = other.nodesExplored > 0
            ? ((other.nodesExplored - best.nodesExplored) /
                other.nodesExplored * 100).toFixed(1)
            : 0;

        if (other.nodesExplored > best.nodesExplored) {
            reason += ` It explored ${best.nodesExplored} nodes, ${reduction}% fewer than ${other.algorithm}.`;
        } else if (other.nodesExplored === best.nodesExplored) {
            reason += ` It explored the same number of nodes as ${other.algorithm}.`;
        }
    }

    if (greedy && greedy.pathLength > shortestLength) {
        reason += ` Greedy explored only ${greedy.nodesExplored} nodes, but produced a longer path of ${greedy.pathLength} cells.`;
    }

    reason += " Therefore, it is the recommended balance of path optimality and search efficiency for this grid.";

    return {
        ...best,
        reason
    };
};


function App() {
    const [rows, setRows] = useState(20);
    const [cols, setCols] = useState(20);

    const [start, setStart] = useState({ row: 0, col: 0 });
    const [destination, setDestination] = useState({
        row: 19,
        col: 19
    });

    const [obstacles, setObstacles] = useState([]);
    const [path, setPath] = useState([]);
    const [algorithm, setAlgorithm] = useState("BFS");

    const [comparisonResults, setComparisonResults] = useState([]);
    const [comparisonReport, setComparisonReport] = useState(null);

    const [selectionMode, setSetSelectionMode] = useState("OBSTACLE");
    const [explored, setExplored] = useState([]);

    const [animatedPath, setAnimatedPath] = useState([]);
    const [agentPosition, setAgentPosition] = useState(start);

    const [statusMessage, setStatusMessage] = useState("");
    const [statusType, setStatusType] = useState("");

    const comparisonTimers = useRef([]);

    const clearComparisonAnimation = () => {
        comparisonTimers.current.forEach(timer => clearTimeout(timer));
        comparisonTimers.current = [];
    };

    const clearPreviousResults = () => {
        clearComparisonAnimation();
        setComparisonResults([]);
        setComparisonReport(null);
        setAnimatedPath([]);
        setStatusMessage("");
        setStatusType("");
    };

    const clearGrid = () => {
        clearPreviousResults();
        setObstacles([]);
        setPath([]);
        setExplored([]);
        setAgentPosition(start);
    };

    const animateComparison = (results) => {
        clearComparisonAnimation();

        setComparisonResults(results.map(result => ({
            ...result,
            path: []
        })));

        results.forEach(result => {
            if (!result.pathFound) return;

            result.path.forEach((cell, index) => {
                const timer = setTimeout(() => {
                    setComparisonResults(previous =>
                        previous.map(item =>
                            item.algorithm === result.algorithm
                                ? {
                                    ...item,
                                    path: result.path.slice(0, index + 1)
                                }
                                : item
                        )
                    );
                }, index * 100);

                comparisonTimers.current.push(timer);
            });
        });
    };

    const animatePath = (path) => {
        setAnimatedPath([]);
        setAgentPosition(start);

        path.forEach((cell, index) => {
            setTimeout(() => {
                setAnimatedPath(previous => [...previous, cell]);
                setAgentPosition(cell);
            }, index * 200);
        });
    };

    const handleGridSizeChange = (newRows, newCols) => {
        if (newRows < 2 || newCols < 2) return;

        clearPreviousResults();

        setRows(newRows);
        setCols(newCols);

        setStart({ row: 0, col: 0 });
        setDestination({
            row: newRows - 1,
            col: newCols - 1
        });

        setObstacles([]);
        setPath([]);
        setExplored([]);
        setAgentPosition({ row: 0, col: 0 });
    };

    const handleFindPath = async () => {
        clearPreviousResults();

        setAgentPosition(start);

        try {
            const request = {
                rows,
                cols,
                start,
                destination,
                obstacles,
                algorithm
            };

            const result = await findPath(request);

            if (!result.pathFound) {
                setStatusType("error");
                setStatusMessage(
                    "No path found! Try removing obstacles or changing the destination."
                );
                return;
            }

            setStatusMessage("");
            animatePath(result.path);

        } catch (error) {
            console.error("Pathfinding error:", error);
            setStatusType("error");
            setStatusMessage(error.message);
        }
    };

    const handleCompare = async () => {
        clearPreviousResults();
        setAgentPosition(start);

        try {
            const request = {
                rows,
                cols,
                start,
                destination,
                obstacles,
                algorithm
            };

            const result = await compareAlgorithms(request);

            setComparisonReport({
                ...result,
                bestAlgorithm: getBestAlgorithm(result.results)
            });

            animateComparison(result.results);

            if (!result.results.some(item => item.pathFound)) {
                setStatusType("error");
                setStatusMessage("No algorithm could find a valid path.");
            }

        } catch (error) {
            console.error("Comparison failed:", error);
            setStatusType("error");
            setStatusMessage(error.message);
        }
    };

    return (
        <div className="app">

            <header className="app-header">
                <h1>Pathfinding Visualizer</h1>
                <p>Explore, visualize and compare pathfinding algorithms.</p>
            </header>

            <section className="controls-panel">

                <div className="grid-settings">
                    <label>
                        Rows
                        <input
                            type="number"
                            min="2"
                            value={rows}
                            onChange={e =>
                                handleGridSizeChange(Number(e.target.value), cols)
                            }
                        />
                    </label>

                    <label>
                        Columns
                        <input
                            type="number"
                            min="2"
                            value={cols}
                            onChange={e =>
                                handleGridSizeChange(rows, Number(e.target.value))
                            }
                        />
                    </label>

                    <label>
                        Algorithm
                        <select
                            value={algorithm}
                            onChange={e => setAlgorithm(e.target.value)}
                        >
                            <option value="BFS">BFS</option>
                            <option value="DFS">DFS</option>
                            <option value="ASTAR">A*</option>
                            <option value="GREEDY">Greedy</option>
                            <option value="AUTO">AUTO</option>
                        </select>
                    </label>
                </div>

                <div className="action-buttons">
                    <button onClick={clearGrid}>Clear Obstacles</button>

                    <button onClick={() => setSetSelectionMode("AGENT")}>
                        Select Agent
                    </button>

                    <button onClick={() => setSetSelectionMode("DESTINATION")}>
                        Select Destination
                    </button>

                    <button onClick={() => setSetSelectionMode("OBSTACLE")}>
                        Add/Remove Obstacles
                    </button>

                    <button className="primary-button" onClick={handleFindPath}>
                        Find Path
                    </button>

                    <button className="compare-button" onClick={handleCompare}>
                        Compare Algorithms
                    </button>
                </div>
            </section>

            {statusMessage && (
                <div className={`status-message ${statusType}`}>
                    {statusMessage}
                </div>
            )}

            <section className="visualization-panel">

                {comparisonResults.length > 0 && (
                    <div className="comparison-legend">
                        <div><span className="legend-color bfs-color"></span>BFS</div>
                        <div><span className="legend-color dfs-color"></span>DFS</div>
                        <div><span className="legend-color astar-color"></span>A*</div>
                        <div><span className="legend-color greedy-color"></span>Greedy</div>
                    </div>
                )}

                <Grid
                    rows={rows}
                    cols={cols}
                    start={start}
                    setStart={setStart}
                    destination={destination}
                    setDestination={setDestination}
                    obstacles={obstacles}
                    setObstacles={setObstacles}
                    path={animatedPath}
                    setPath={setPath}
                    selectionMode={selectionMode}
                    agentPosition={agentPosition}
                    setAgentPosition={setAgentPosition}
                    comparisonResults={comparisonResults}
                    setComparisonResults={setComparisonResults}
                />

            </section>

            {comparisonReport && (
                <section className="results-panel">

                    <h2>Algorithm Comparison Results</h2>

                    <div className="summary-cards">
                        <div className="summary-card">
                            <span>Fastest Execution</span>
                            <strong>{comparisonReport.fastestAlgorithm || "N/A"}</strong>
                        </div>

                        <div className="summary-card">
                            <span>Fewest Nodes Explored</span>
                            <strong>{comparisonReport.leastExploredAlgorithm || "N/A"}</strong>
                        </div>

                        <div className="summary-card best-card">
                            <span>Best Balanced Choice</span>
                            <strong>
                                {comparisonReport.bestAlgorithm?.algorithm || "N/A"}
                            </strong>
                        </div>
                    </div>

                    {comparisonReport.bestAlgorithm && (
                        <div className="recommendation">
                            <h3>Why is this algorithm recommended?</h3>
                            <p>{comparisonReport.bestAlgorithm.reason}</p>
                        </div>
                    )}

                    <div className="table-container">
                        <table>
                            <thead>
                                <tr>
                                    <th>Algorithm</th>
                                    <th>Path Length</th>
                                    <th>Nodes Explored</th>
                                    <th>Execution Time (ms)</th>
                                </tr>
                            </thead>

                            <tbody>
                                {comparisonReport.results.map(result => (
                                    <tr key={result.algorithm}>
                                        <td>{algorithmNames[result.algorithm] || result.algorithm}</td>
                                        <td>{result.pathFound ? result.pathLength : "No path"}</td>
                                        <td>{result.nodesExplored}</td>
                                        <td>
                                            {(result.executionTimeNanos / 1000000).toFixed(3)}
                                        </td>
                                    </tr>
                                ))}
                            </tbody>
                        </table>
                    </div>

                </section>
            )}

        </div>
    );
}

export default App;
