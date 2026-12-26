const API_BASE_URL = "http://localhost:8080/api/pathfinding";

export const findPath = async(request) => {
    const response = await fetch(`${API_BASE_URL}/find`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(request)
    });

    const data = await response.json();

    if(!response.ok){
        throw new Error(data.message || "Pathfinding request failed");
    }

    return data;
}

export const compareAlgorithms = async(request) => {
    const response = await fetch(`${API_BASE_URL}/compare`,{
        method: "POST",
        headers:{
            "Content-Type": "application/json"
        },
        body: JSON.stringify(request)
    });

    const data = await response.json();

    if(!response.ok){
        throw new Error(data.message || "Algorithm comparison failed");
    }

    return data;
}