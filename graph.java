import java.util.*;
class edge{
	int src;
	int dest;
	edge(int s , int d){
		this.src = s;
		this.dest = d;
	}
}
	class Graph{
		void createGraph(ArrayList<edge> graph[]){
			for(int i =0; i<graph.length;i++){
				graph[i]  = new ArrayList<edge>();
			}
			graph[0].add(new edge(0,2));

			graph[1].add(new edge(1,2));
			graph[1].add(new edge(1,3));
			
			graph[2].add(new edge(2,0));
			graph[2].add(new edge(2,1));
			graph[2].add(new edge(2,3));

			graph[3].add(new edge(3,1));
			graph[3].add(new edge(3,2));
		}
	}

class Main{
	public static void main(String arg[]){
		int v =4;
		ArrayList<edge> graph[] = new ArrayList[v];

		Graph g = new Graph();
		g.createGraph(graph); 
		// print neighbour 2
		for(int i =0; i<graph[2].size(); i++){
			edge e = graph[2].get(i);
			System.out.print(e.dest + " ");
		}
	}
}