
import "./Cell.css";

function Cell({row,
               col,
               isStart,
               isDestination,
               isObstacle,
               isPath,
               comparisonBackground,
               onClick}) {

    let cellClass = "cell";
    let content = "";

    if(isStart){
        cellClass += " start-cell";
        content = "🤖";
    }
    else if(isDestination){
        cellClass += " destination-cell";
        content = "🎯";
    }
    else if(isObstacle){
        cellClass += " obstacle-cell";
    }
    else if(comparisonBackground){
        cellClass += " comparison-cell";
    }
    else if(isPath){
        cellClass += " path-cell";
    }

    const cellStyle = comparisonBackground && !isStart && !isDestination && !isObstacle?
    { background: comparisonBackground}:{};
  return (
    <div className={cellClass}
         style={cellStyle}
         onClick={onClick}
          title={`Row: ${row}, Column: ${col}`}>
        {content}
    </div>
  );
}

export default Cell