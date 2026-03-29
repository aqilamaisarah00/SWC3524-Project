# Marketing Campaign Optimization (MCOP)
This project implements several algorithmic techniques to solve the Marketing Campaign Optimization Problem (MCOP), which is similar to the 
Travelling Salesman Problem (TSP).
The program finds the optimal route for visiting multiple locations while minimizing total cost.

## Algorithms Used
- Divide and Conquer

## Data Structures
- Min Heap
- Max Heap
- Splay Tree

## HOW TO RUN

1. Open the project in any Java IDE (VS Code, IntelliJ, Eclipse)
2. Run the file:

   UPTMMarketingOptimization.java

3. The output will display:
   - MCOP route and cost
   - Splay Tree demonstration
   - Min Heap and Max Heap demonstration


## SAMPLE OUTPUT

--- MCOP RESULTS ---
Divide & Conquer Route: UPTM -> City B -> City D -> City C -> UPTM | Total Cost: 88

--- SPLAY TREE DEMO ---
First search (10): true
Root after first search: 10
Second search (10): true
Root after second search: 10

--- MIN HEAP DEMO ---
Min Heap: [3, 5, 15, 10]
Removed: 3
After removal: [5, 10, 15]

--- MAX HEAP DEMO ---
Max Heap: [15, 3, 10]
Removed: 15
After removal: [10, 3]


## Notes
- All algorithms are implemented in a single file: UPTMMarketingOptimization.java
- The program uses Java's PriorityQueue for heap implementation
- Splay Tree is implemented with basic splaying operations for demonstration purposes
- Output may vary slightly in route order, but total cost remains optimal

## by: Nur Aqila Maisarah
