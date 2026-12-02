import java.util.*;
class Edge{
	int src;
	int dest;
	Edge(int s , int d){
		this.src = s;
		this.dest = d;

	}
}
	class Graph{
		void createGraph(ArrayList <Edge> graph[]){
			for(int i = 0; i<graph.length; i++){
				graph[i] = new ArrayList<Edge>();
			}
			graph[0].add(new Edge(0,2)); 

			graph[1].add(new Edge(1,2));
			graph[1].add(new Edge(1,3));

			graph[2].add(new Edge(2,0));
			graph[2].add(new Edge(2,1));
			graph[2].add(new Edge(2,3));
		}
	}

class Main{
	public static void main(String arg[]){
			int v =4;
		ArrayList<Edge> graph[] = new ArrayList[v];

		Graph g = new Graph();
		g.createGraph(graph); 
		// print neighbour 2
		for(int i =0; i<graph[0].size(); i++){
			Edge e = graph[0].get(i);
			System.out.print(e.dest + " ");
		}

	}
}