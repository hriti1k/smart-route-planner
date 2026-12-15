import java.util.*;
public class RoutePlanner {
 record Edge(int to,int cost){}
 record State(int node,long distance){}
 static List<Integer> route(List<List<Edge>> g,int start,int end){
  long[] d=new long[g.size()]; Arrays.fill(d,Long.MAX_VALUE);
  int[] prev=new int[g.size()]; Arrays.fill(prev,-1);
  PriorityQueue<State> q=new PriorityQueue<>(Comparator.comparingLong(State::distance));
  d[start]=0;q.add(new State(start,0));
  while(!q.isEmpty()){
   State s=q.remove(); if(s.distance()!=d[s.node()])continue;
   for(Edge e:g.get(s.node())){if(e.cost()<0)throw new IllegalArgumentException("Negative cost");
    long next=s.distance()+e.cost();if(next<d[e.to()]){d[e.to()]=next;prev[e.to()]=s.node();q.add(new State(e.to(),next));}}
  }
  if(d[end]==Long.MAX_VALUE)return List.of();
  List<Integer> path=new ArrayList<>();for(int v=end;v!=-1;v=prev[v])path.add(v);Collections.reverse(path);return path;
 }
 public static void main(String[] args){
  List<List<Edge>> g=List.of(List.of(new Edge(1,9),new Edge(2,2)),List.of(),List.of(new Edge(1,3)),List.of());
  if(!route(g,0,1).equals(List.of(0,2,1))||!route(g,0,3).isEmpty()||!route(g,0,0).equals(List.of(0)))throw new AssertionError();
  System.out.println("Cheapest route: "+route(g,0,1));
 }
}
