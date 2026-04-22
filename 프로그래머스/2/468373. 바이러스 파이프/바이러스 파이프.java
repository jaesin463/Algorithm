import java.util.*;
// 최대 k번 열고 닫을 수 있다.
// 또한, 그 다음 파이프를 여는 경우의 수는 열었던 파이프를 제외한다면 2 종류만 남는다.
// 최초에는 3개의 경우의 수를 가진다.
// 종합하면 총 3 * 2^9 = 1,536개의 경우의 수를 가지게 된다.
// 즉, DFS와 같은 방법도 큰 문제가 없을 것으로 보인다.
// 또한 A, B, C의 순서와 B, A, C의 순서는 각기 다른 결과를 보여준다.
// 즉, 비트마스킹을 활용한 DP에는 맞지 않다.
// 그냥 DP를 사용 할 수 있는가?
// 경우의 수가 많지 않다는 점을 고려하면 큰 이득이 없고, 메모미제이션 할 기준이 명확하지 않다.
// 감염되어 있는 노드에 대한 배열과, 트리 구조에 대한 배열, 깊이, 열린 파이프 종류를 통해 DFS를 할 수 있다.
// 양방향 이어야 하는가?
// 항상 루트 노드부터 시작한다는 점이 보장되지 않는다.
// infection에 해당하는 노드부터 감염되므로 양방향 설정이 필요하다.
class Solution {
    class Pipe {
        int type, next;
        
        public Pipe(int next, int type) {
            this.type = type;
            this.next = next;
        }
    }
    
    int max = 0;
    
    public void infectionDfs(int depth, List<Integer> virus, List<List<Pipe>> pipes, int prevType, int n, int k) {
        if(depth == k || virus.size() == n) {
            max = Math.max(max, virus.size());
            return;
        }
        
        if(prevType != 1) {
            List<Integer> newVirus = spread(virus, pipes, 1);
            infectionDfs(depth + 1, virus, pipes, 1, n, k);
            cure(virus, newVirus);
        }
        if(prevType != 2) {
            List<Integer> newVirus = spread(virus, pipes, 2);
            infectionDfs(depth + 1, virus, pipes, 2, n, k);
            cure(virus, newVirus);
        }
        if(prevType != 3) {
            List<Integer> newVirus = spread(virus, pipes, 3);
            infectionDfs(depth + 1, virus, pipes, 3, n, k);
            cure(virus, newVirus);
        }
    }
    
    public List<Integer> spread(List<Integer> virus, List<List<Pipe>> pipes, int type) {
        List<Integer> newVirus = new ArrayList<>();
                
        for(Integer v : virus) {
            List<Pipe> pipe = pipes.get(v);
            Queue<Pipe> q = new LinkedList<>();
            
            for(Pipe nxtPipe : pipe) {
                if(nxtPipe.type == type && !virus.contains(nxtPipe.next) && !newVirus.contains(nxtPipe.next))
                    q.offer(nxtPipe);
            }
            
            while(!q.isEmpty()) {
                Pipe curPipe = q.poll();
                newVirus.add(curPipe.next);
                    
                for(Pipe nxtPipe : pipes.get(curPipe.next)) {
                    if(nxtPipe.type == type && !virus.contains(nxtPipe.next) && !newVirus.contains(nxtPipe.next))
                        q.offer(nxtPipe);
                }
            }
        }
        
        for(Integer v : newVirus) {
            virus.add(v);
        }
        
        return newVirus;
    }
    
    public void cure(List<Integer> virus, List<Integer> targets) {
        for(Integer t : targets) {
            virus.remove(t);
        }
    }
    
    public int solution(int n, int infection, int[][] edges, int k) {
        List<Integer> virus = new ArrayList<>();
        List<List<Pipe>> pipes = new ArrayList<>();
        for(int i = 0; i <= n; i++) {
            pipes.add(new ArrayList<>());
        }
        
        virus.add(infection);
        
        for(int[] edge : edges) {
            int from = edge[0];
            int to = edge[1];
            int type = edge[2];
            
            pipes.get(from).add(new Pipe(to, type));
            pipes.get(to).add(new Pipe(from, type));
        }
        
        infectionDfs(0, virus, pipes, 0, n, k);
        
        return max;
    }
}