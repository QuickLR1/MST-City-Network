# 🚦 City Transportation Network Optimization (Minimum Spanning Tree)

This project implements **Prim’s** and **Kruskal’s** algorithms to optimize a city's transportation network by constructing the **Minimum Spanning Tree (MST)** with the lowest possible road construction cost.

## 📌 Project Overview

The city is modeled as a **weighted undirected graph**, where:
- **Vertices** = City districts
- **Edges** = Possible roads
- **Weight** = Construction cost of a road

The goal is to connect all districts with minimum total construction cost, ensuring full connectivity.

Both **Prim’s** and **Kruskal’s** algorithms are implemented to compute MSTs, and their performance is compared based on:
- Execution time
- Number of operations
- Total MST cost
- Edges selected


## 🧠 Algorithms Implemented

| Algorithm | Data Structures Used | Complexity | Best for |
|-----------|-----------------------|-------------|-----------|
| **Prim’s MST** | Priority Queue (Min-Heap) | O((V + E) log V) | Dense graphs |
| **Kruskal’s MST** | Union-Find + Edge Sorting | O(E log E) | Sparse graphs |


## 📂 Project Structure

```
📦 MST-City-Network
├─ 📂 src
│  ├─ 📂 main
│  │  ├─ 📂 java/app     # Java source code
│  │  └─ 📂 resources     # Input JSON file
├─ 📂 output               # Generated output JSON with results
├─ Assignment_3_MST_Report.md   # Full analytical report with visuals
├─ README.md
├─ .gitignore
└─ pom.xml                 # Maven dependencies
```

## 📥 Input Format (JSON)

Example `ass_3_input.json`:

```json
{
  "graphs": [
    {
      "id": 1,
      "nodes": ["A", "B", "C", "D", "E"],
      "edges": [
        {"from": "A", "to": "B", "weight": 4},
        {"from": "A", "to": "C", "weight": 3},
        {"from": "B", "to": "C", "weight": 2},
        {"from": "B", "to": "D", "weight": 5},
        {"from": "C", "to": "D", "weight": 7},
        {"from": "C", "to": "E", "weight": 8},
        {"from": "D", "to": "E", "weight": 6}
      ]
    }
  ]
}
```

## 📤 Output Format (JSON)

Generated file: `/output/ass_3_output.json`

Contains:
- MST edges
- Total cost
- Execution time
- Operations count
- Input graph statistics


## ▶️ How to Run the Project

### **1️⃣ Build the project**
```bash
mvn clean package
```

### **2️⃣ Run the program**
```bash
java -cp target/*:target/dependency/* app.Main
```

### **3️⃣ Input & Output**
| File | Path |
|-------|------------------------------|
| Input JSON | `src/main/resources/ass_3_input.json` |
| Output JSON | `output/ass_3_output.json` |


## 📊 Results Summary

Both algorithms produce the **same MST total cost**, but performance varies depending on graph density.

Kruskal may work faster on **sparse graphs**, while Prim performs better on **dense graphs**.


## 🧪 Future Improvements
- Add support for larger datasets and auto-generation of test graphs
- Visualize MST using GUI
- Add benchmarking with multiple runs & averaging execution time


## ✍️ Author

**Isain Bexultan SE-2402**


## ✅ Status
✔️ Fully implemented  
✔️ Tested on multiple graphs  
✔️ Ready for submission and GitHub  

---

If you like this project, ⭐ **star the repository** to show support!
