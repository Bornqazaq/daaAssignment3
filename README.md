# Assignment 3 — Minimum Spanning Tree (MST)

**Course:** Design and Analysis of Algorithms (DAA)  
**Student:** Nurbek Yerbulekov  
**Topic:** Optimization of a City Transportation Network using MST (Prim’s and Kruskal’s Algorithms)

---

## 📘 Project Description
This project implements two algorithms — **Prim’s** and **Kruskal’s** — to find the **Minimum Spanning Tree (MST)** of a weighted undirected graph.  
The goal is to connect all vertices (city districts) with the minimum total cost.

The program:
- Reads graph data from a JSON file (`input.json`),
- Builds MST using both algorithms,
- Records results into `output.json` for comparison.

---

## ⚙️ Technologies Used
- **Language:** Java 17
- **Build Tool:** Maven
- **Libraries:** Gson 2.11.0 (for JSON parsing)

---

## 🧩 How to Run
1. Open the project in IntelliJ IDEA.
2. Make sure Maven dependencies are loaded (`Reload All Maven Projects`).
3. Place `input.json` in `src/main/resources/`.
4. Run the `Main` class.
5. After successful execution, check `output.json` in the project root.

---

## 🧮 Example Output
```
Results written to output.json
```

The file will contain:
```json
{
  "results": [
    {
      "graph_id": 1,
      "input_stats": {"vertices": 5, "edges": 7},
      "prim": {"total_cost": 16, "operations_count": 5, "execution_time_ms": 3.08},
      "kruskal": {"total_cost": 16, "operations_count": 18, "execution_time_ms": 0.18}
    }
  ]
}
```

---

## 🧠 Comparison Summary

| Graph ID | Vertices | Edges | Prim Cost | Kruskal Cost | Prim Ops | Kruskal Ops | Prim Time (ms) | Kruskal Time (ms) |
|-----------|-----------|--------|------------|---------------|------------|----------------|-------------------|
| 1 | 5 | 7 | 16 | 16 | 5 | 18 | 3.08 | 0.18 |
| 2 | 4 | 5 | 6 | 6 | 3 | 9 | 0.02 | 0.01 |

---

## 🧾 Conclusion
Both algorithms produce identical MST costs, confirming correctness.
- **Kruskal** is faster on small/sparse graphs due to simple edge sorting.
- **Prim** performs better on dense graphs.  
