// JEP 512: Compact Source Files and Instance Main Methods
// Java 25에서는 간소화된 메인 메서드 사용 가능

// 기존 방식 불필요:
// public class SimplifiedMain {
//     public static void main(String[] args) { ... }
// }

// 새로운 방식: 인스턴스 메서드로 main 정의
void main() {
    System.out.println("=== Java 25 Simplified Main Method ===");
    System.out.println("더 이상 'public static void main(String[] args)' 불필요!");
    System.out.println("클래스 선언도 선택사항!");

    // 인스턴스 필드 사용 가능
    var numbers = java.util.List.of(1, 2, 3, 4, 5);
    System.out.println("Numbers: " + numbers);

    // 인스턴스 메서드 호출 가능
    printSum(numbers);
}

void printSum(java.util.List<Integer> numbers) {
    int sum = numbers.stream().mapToInt(Integer::intValue).sum();
    System.out.println("Sum: " + sum);
}
