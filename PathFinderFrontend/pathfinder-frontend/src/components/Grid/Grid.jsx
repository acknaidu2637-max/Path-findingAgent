
import Cell from '../Cell/Cell';
import "./Grid.css"

function Grid({rows,cols,
    start,setStart,
    destination,setDestination,
    obstacles,setObstacles,
    path,setPath,
    selectionMode,
    agentPosition,setAgentPosition,
    comparisonResults,setComparisonResults,
     }) {

    const algorithmColors = {
        BFS: "#3b82f6",
        DFS: "#f97316",
        "A*": "#22c55e",
        Greedy: "#a855f7"
    };
    const handleCellClick = (row, col) => {
        const clickedCell = {row,col};
        const isBlocked = obstacles.some(cell => cell.row === row && cell.col === col);

        if(selectionMode === "AGENT"){
            if(isBlocked || (destination.row === row && destination.col === col))
                return;

            setStart(clickedCell);
            setAgentPosition(clickedCell);
        }
        else if(selectionMode === "DESTINATION"){
            if(isBlocked || (start.row === row && start.col === col))
                return;

            setDestination(clickedCell);
        }
        else if(selectionMode === "OBSTACLE"){
            if((start.row === row && start.col === col) || (destination.row === row && destination.col === col))
                return;

            if(isBlocked){
                setObstacles(previous => previous.filter(cell => !(cell.row === row && cell.col === col)));
            }
            else{
                setObstacles(previous => [...previous, clickedCell]);
            }
        }

        setPath([]);
        setComparisonResults([]);
    };

    const renderGrid = () => {
        const grid = [];

        for(let row = 0;row < rows;row++){
            const currentRow = [];

            for(let col = 0;col < cols;col++){
                const isStart = agentPosition.row === row && agentPosition.col === col;

                const isDestination = destination.row === row && destination.col === col;

                const isObstacle = obstacles.some(cell => cell.row === row && cell.col === col);

                const isPath = path.some(cell => cell.row === row && cell.col === col);

                const cellPathColors = comparisonResults.filter(result => result.pathFound && result.path.some(cell => cell.row === row && cell.col === col))
                                        .map(result => algorithmColors[result.algorithm])
                                        .filter(Boolean);
                

                const comparisonBackground = cellPathColors.length === 1?cellPathColors[0]: cellPathColors.length > 1?`conic-gradient(${cellPathColors.map((color,index) =>
                    `${color} ${index * 100 / cellPathColors.length}% ${(index + 1)*100/cellPathColors.length}%`).join(", "
                )})`:undefined;
                currentRow.push(
                    <Cell key={`${row}-${col}`}
                          row={row}
                          col={col} 
                          isStart={isStart} 
                          isDestination={isDestination} 
                          isObstacle={isObstacle} 
                          isPath={isPath}
                          comparisonBackground={comparisonBackground}
                    onClick={() => handleCellClick(row,col)}/>
                );
            }

            grid.push(
                <div className="grid-row" key={row}>
                    {currentRow}
                </div>
            );
        }

        return grid;
    };
  return (
    <div className="grid-container">
        {renderGrid()}
    </div>
  )
}

export default Grid