Given the root of a binary tree, return the preorder traversal of its nodes' values.

 

Example 1:

Input: root = [1,null,2,3]

Output: [1,2,3]


## 접근법

- 단순하게 preorder로 트리를 순회하면 된다.
- 여기서 방문한 트리의 노드가 null일때만 주의하자.
- null일 때 return함으로써 재귀흐름을 끊는다.

