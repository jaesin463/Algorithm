import java.util.*;

class Solution {
    // 메모이제이션을 위한 맵: (현재 분배도 + "_" + 남은 dist_limit) -> 최대 리프 노드 수
    private Map<String, Integer> memo = new HashMap<>();
    private int splitLimit;

    public int solution(int dist_limit, int split_limit) {
        this.splitLimit = split_limit;
        memo.clear();
        
        // 초기 상태: 루트 직후 노드 1개, 분배도 1, 가용 분배 노드 dist_limit
        return solve(1, 1, dist_limit);
    }

    /**
     * @param nodeCount  현재 층에 존재하는 총 노드 수
     * @param currentDist 현재 층 노드들의 분배도
     * @param remDist    남은 분배 노드 가용량
     */
    private int solve(int nodeCount, int currentDist, int remDist) {
        // 1. 더 이상 분배할 수 없는 경우
        // 분배 노드를 다 썼거나, 다음 분배를 하기 위한 split_limit이 초과될 때
        if (remDist <= 0 || currentDist * 2 > splitLimit) {
            return nodeCount;
        }

        // 2. 메모이제이션 확인
        // 구조상 currentDist와 remDist가 같으면 nodeCount의 비중이 결정되므로 이를 키로 활용
        String key = currentDist + "_" + remDist;
        if (memo.containsKey(key)) {
            return memo.get(key);
        }

        // 3. 현재 층에서 분배 노드로 사용할 개수 결정
        int numDistNodes = Math.min(nodeCount, remDist);
        int leafNodesInThisLayer = nodeCount - numDistNodes;

        // 4. 자식 수를 2개로 할 경우 vs 3개로 할 경우 탐색
        int res = 0;

        // CASE A: 자식 노드를 2개씩 가질 때
        if (currentDist * 2 <= splitLimit) {
            res = Math.max(res, leafNodesInThisLayer + solve(numDistNodes * 2, currentDist * 2, remDist - numDistNodes));
        }

        // CASE B: 자식 노드를 3개씩 가질 때
        if (currentDist * 3 <= splitLimit) {
            res = Math.max(res, leafNodesInThisLayer + solve(numDistNodes * 3, currentDist * 3, remDist - numDistNodes));
        }
        
        // 만약 2개, 3개 모두 분배도를 초과한다면 현재 노드들이 모두 리프가 됨
        if (res == 0) res = nodeCount;

        memo.put(key, res);
        return res;
    }
}