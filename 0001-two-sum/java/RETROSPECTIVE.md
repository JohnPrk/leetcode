# 풀이 회고

## 핵심 아이디어

배열을 한 번 순회하면서, 현재 숫자와 짝을 이루어 `target`을 만들 수 있는 **보완값(complement)** 이 이미 등장했는지를 해시 맵으로 O(1)에 확인합니다. 짝을 찾기 전에 현재 값을 먼저 저장하지 않고 나중에 저장함으로써, 같은 인덱스를 두 번 사용하는 경우를 자연스럽게 방지합니다. 즉, "앞에서 봤던 숫자 중에 나의 짝이 있는가?"를 매 단계마다 묻는 구조입니다.

## 사용된 자료구조 / 알고리즘

- 해시 맵 (Hash Map) — 값 → 인덱스 매핑, O(1) 조회
- 단일 순회 (Single Pass) — 배열을 한 번만 순회하여 탐색과 저장을 동시에 수행

## 복잡도 분석

- **시간 복잡도**: O(n)
  - 배열을 최대 한 번 순회하며, 각 단계에서 해시 맵 조회/삽입이 평균 O(1)이므로 전체 O(n)
- **공간 복잡도**: O(n)
  - 최악의 경우 배열의 모든 원소를 해시 맵에 저장해야 하므로 O(n)의 추가 공간 필요

## 개선된 코드

```java
import java.util.HashMap;
import java.util.Map;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        // 지금까지 순회한 숫자의 값과 인덱스를 기록하는 해시 맵
        // key: 숫자 값, value: 해당 숫자의 인덱스
        Map<Integer, Integer> visitedNumToIndex = new HashMap<>();

        for (int currentIndex = 0; currentIndex < nums.length; currentIndex++) {
            int currentNum = nums[currentIndex];

            // target을 만들기 위해 현재 숫자와 짝을 이루어야 할 보완값 계산
            int complementNum = target - currentNum;

            // 보완값이 이전 순회에서 이미 등장했다면 정답 쌍을 찾은 것
            if (visitedNumToIndex.containsKey(complementNum)) {
                int complementIndex = visitedNumToIndex.get(complementNum);
                return new int[] { complementIndex, currentIndex };
            }

            // 현재 숫자를 맵에 기록 (이후 순회에서 다른 숫자의 보완값으로 활용)
            visitedNumToIndex.put(currentNum, currentIndex);
        }

        // 문제 조건상 유효한 정답이 반드시 존재하므로 이 지점은 도달하지 않음
        throw new IllegalArgumentException("유효한 Two Sum 쌍이 존재하지 않습니다.");
    }
}
```

## 다른 접근

**1. 브루트 포스 이중 반복문 (Brute Force) — O(n²) / O(1)**
모든 숫자 쌍 `(i, j)`를 이중 반복문으로 검사하여 합이 `target`이 되는 쌍을 찾습니다. 추가 공간이 전혀 필요 없다는 장점이 있지만, 시간 복잡도가 O(n²)으로 입력이 클수록 느려집니다. 공간이 극히 제한된 환경에서만 고려할 만한 선택입니다.

**2. 정렬 + 투 포인터 (Sort + Two Pointer) — O(n log n) / O(n)**
배열을 `(값, 원본 인덱스)` 쌍으로 복사한 뒤 값 기준으로 정렬하고, 양 끝에서 포인터를 좁혀가며 합을 확인합니다. 정렬에 O(n log n)이 소요되어 해시 맵 풀이보다 느리고, 원본 인덱스를 보존하기 위한 추가 배열도 필요합니다. 다만 해시 충돌이 없어 최악의 경우에도 안정적인 성능을 보장합니다.

## 비슷한 문제

- LeetCode 167번 · Two Sum II - Input Array Is Sorted
- LeetCode 15번 · 3Sum
- LeetCode 560번 · Subarray Sum Equals K