# [Silver I] 아침 태권도 - 29197 

[문제 링크](https://acmicpc.net/problem/29197) 

### 성능 요약

메모리: 81508 KB, 시간: 648 ms, 언어: Java 8, 점수: 100점

### 분류

자료 구조, 유클리드 호제법, 기하학, 해시를 사용한 집합과 맵, 수학, 정수론, 집합과 맵

### 제출 일자

2023년 08월 18일 20:23:24

### 문제 설명

<p>KSA의 1학년 학생들은 매일 아침 졸업을 하기 위해 아침 태권도를 해야 한다.</p>

<p>태권도장은 2차원 좌표평면으로 표현할 수 있고, 이때 사범님은 원점에 앉아있다. $N$명의 1학년 학생들은 $1$번부터 $N$번까지의 번호로 구분되며, $i$번 학생의 위치는 $(X_i, Y_i)$이다. 태권도 사범님은 $i$번 학생이 다른 학생에게 가려지지 않는 경우에만 볼 수 있다. 즉, 원점과 $(X_i, Y_i)$를 이어 선분을 만들었을 때, 선분 위에 위치한 다른 학생이 아무도 없을 때 사범님은 $i$번 학생을 볼 수 있다.</p>

<p>1학년 학생들은 너무 공부를 많이 하여 매우 졸리기 때문에, 사범님에게 보이는 학생들만 태권도를 열심히 한다. 학생들의 위치 정보가 주어졌을 때, 태권도를 열심히 하는 학생들은 몇 명인지 구하시오.</p>

### 입력 

 <p>첫 번째 줄에 정수 $N$이 주어진다.</p>

<p>$i + 1$번째 줄에 두 정수 $X_i, Y_i$가 공백으로 구분되어 주어진다. $(1 \leq i \leq N)$</p>

### 출력 

 <p>태권도를 열심히 하는 학생들은 몇 명인지 출력한다.</p>

### 서브태스크

<div class="table-responsive"><table class="table table-bordered td-middle subtask-table" style="width: 100%;"><thead><tr><th style="width: 5%;">번호</th><th style="width: 5%;">배점</th><th style="width: 90%;">제한</th></tr></thead><tbody><tr data-subtask-id="1"><td>1</td><td>10</td><td class="subtask-body"><p>$0 &lt; X_i, Y_i \leq 50$ $(1 \le i \le N)$</p>
</td></tr><tr data-subtask-id="2"><td>2</td><td>30</td><td class="subtask-body"><p>$N \le 3000$</p>
</td></tr><tr data-subtask-id="3"><td>3</td><td>60</td><td class="subtask-body"><p>추가 제약 조건 없음</p>
</td></tr></tbody></table></div>

