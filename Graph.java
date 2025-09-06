import java.util.*;
import java.util.LinkedList;

public class Graph {
    Map<Integer, List<Integer>> adjacencyList;
    public Graph(){
       adjacencyList=new HashMap<>();
    }

    public void addVertex(int vertex){
          adjacencyList.putIfAbsent(vertex, new ArrayList<>());
    }

    public void addEdge(int vertex1, int vertex2){
        adjacencyList.putIfAbsent(vertex1, new ArrayList<>());  //1
        adjacencyList.putIfAbsent(vertex2, new ArrayList<>());  //2
        adjacencyList.get(vertex1).add(vertex2);     //1-->2
        adjacencyList.get(vertex2).add(vertex1);         //2-->1
    }

    public void bfs(int start){
        Set<Integer> visited=new HashSet();                        //1--2--3 //2--1--4 //3--1 //4--6--2 //6-4
        Queue<Integer> queue = new LinkedList<>();                 //1,2,4,6,3   //1,2,3,4,6
        visited.add(start);
        queue.add(start);
        System.out.println("Breadth-First Search starting from node " + start + ":");

        while (!queue.isEmpty()){
        int node=queue.poll();
        System.out.println(node+ " ");

        for (Integer neighbor: adjacencyList.get(node)) {
        if(!visited.contains(neighbor)){
            visited.add(neighbor);
            queue.add(neighbor);
        }
        }
        }
        System.out.println();
    }

    public void dfs(int start){
        Set<Integer> visited=new HashSet<>();
        dfsUtil(start, visited);
    }

    public void dfsUtil(int v, Set<Integer> visited){      //1--2--3 //2--1--4 //3--1 //4--6--2 //6-4
        visited.add(v);                                    //1,2,4,6,3
        System.out.println(v + " ");
        for (Integer neighbor: adjacencyList.getOrDefault(v, new ArrayList<>())){
            if(!visited.contains(neighbor)){
                dfsUtil(neighbor, visited);
            }
        }
    }

    public void connected_components(){
        boolean[] visited = new boolean[adjacencyList.size()];
        int componentCount=0;
        for(int i = 0; i < adjacencyList.size(); ++i){
            if(!visited[i]){   //1, 2, 3, 4
                dfs(i);
                    componentCount++;
                    System.out.println("Component: " + componentCount + " found");
            }
        }
        System.out.println("Total Connected Components: " + componentCount);

    }

    public void printGraph(){
        for(Integer vertex : adjacencyList.keySet()){
            System.out.println("Vertex " + vertex);
            for(Integer neighbor: adjacencyList.get(vertex)){
                System.out.println(neighbor + " ");
            }
            System.out.println();
        }
    }

    public void removeEdge(int vert1, int vert2){
        boolean result1=false;
        boolean result2=false;
        for(Integer vertex: adjacencyList.keySet()){
        if(vert1==vertex){
            result1=true;
            for(Integer value: adjacencyList.get(vertex)){
                 if(vert2==value){
                     result2=true;
                     adjacencyList.get(vertex).remove(value);
                     adjacencyList.get(value).remove(vertex);
                     System.out.println("The vertex has been removed successfully!");
                     break;
                 }
                 else{
                     result2=false;
                 }
            }
            break;
        }
        else {
            result1=false;
        }
        }
        if(result1==false) {
            System.out.println("Vertex not found");
        }
        if(result1==true && result2==false){
            System.out.println("The edge not found");
        }
    }

    public void treeOrGraph(int start){}
    public void ifEdgeExists(int vert1, int vert2){
        boolean result1=false;
        for(Integer vertex: adjacencyList.keySet()){
              if(vertex==vert1){
                  result1=true;
                  int count=0;
                  for (Integer edge: adjacencyList.get(vertex)){
                      if(edge==vert2){
                          System.out.println("The edge exists at: "+ count);
                          result1=true;
                          break;
                      }
                      else{
                          result1=false;
                      }
                      ++count;
                  }
              }
        }
        if(result1==false){
            System.out.println("The edge doesn't exists");
        }
    }

}
