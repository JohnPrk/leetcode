import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // 숫자의 값과 그 인덱스를 저장할 해시맵 생성
        Map<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            // target을 만들기 위해 필요한 나머지 값(complement) 계산
            int complement = target - nums[i];
            
            // 이미 맵에 그 나머지 값이 존재한다면, 정답을 찾은 것!
            if (map.containsKey(complement)) {
                return new int[] { map.get(complement), i };
            }
            
            // 현재 숫자와 인덱스를 맵에 저장
            map.put(nums[i], i);
        }
        
        // 문제 조건상 반드시 답이 존재하므로 이 코드는 실행되지 않겠지만, 
        // 문법적 완성을 위해 빈 배열을 반환하거나 예외를 던집니다.
        throw new IllegalArgumentException("No two sum solution");
    }
}
