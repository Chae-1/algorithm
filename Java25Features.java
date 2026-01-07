// Java 25 새로운 기능 예제 코드 모음
// OpenJDK 공식 문서 기반 (https://openjdk.org/projects/jdk/25/)

import java.util.concurrent.StructuredTaskScope;

// ============================================
// 1. JEP 506: Scoped Values (Finalized)
// - Thread-local 변수의 개선된 대안
// - 불변 데이터를 메서드 호출 체인에서 공유
// ============================================
class ScopedValuesExample {
    // Scoped Value 선언
    private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    private static final ScopedValue<String> TRANSACTION_ID = ScopedValue.newInstance();

    public static void main(String[] args) {
        // Scoped Value 사용 - 특정 범위에서만 값이 유효
        ScopedValue.where(USER_ID, "user123")
                   .where(TRANSACTION_ID, "txn-456")
                   .run(() -> {
                       processRequest();
                   });
    }

    private static void processRequest() {
        String userId = USER_ID.get();
        String txnId = TRANSACTION_ID.get();
        System.out.println("Processing request for user: " + userId + ", transaction: " + txnId);

        // 중첩된 메서드 호출에서도 접근 가능
        validateUser();
        logActivity();
    }

    private static void validateUser() {
        // 매개변수 전달 없이 Scoped Value에 접근
        String userId = USER_ID.get();
        System.out.println("Validating user: " + userId);
    }

    private static void logActivity() {
        System.out.println("Logging activity for: " + USER_ID.get() + " in " + TRANSACTION_ID.get());
    }
}


// ============================================
// 2. JEP 513: Flexible Constructor Bodies (Finalized)
// - 생성자에서 super() 호출 전에 로직 실행 가능
// - 데이터 검증 및 계산을 더 유연하게 처리
// ============================================
class FlexibleConstructorExample {

    static class Shape {
        protected final double area;

        public Shape(double area) {
            this.area = area;
        }
    }

    static class Rectangle extends Shape {
        private final double width;
        private final double height;

        public Rectangle(double width, double height) {
            // Java 25 이전: super() 호출 전에 로직 실행 불가
            // Java 25: super() 호출 전에 검증 및 계산 가능!

            // 1. 매개변수 검증
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Width and height must be positive");
            }

            // 2. 값 계산
            double calculatedArea = width * height;

            // 3. 계산된 값을 부모 생성자에 전달
            super(calculatedArea);

            // 4. 필드 초기화
            this.width = width;
            this.height = height;
        }

        @Override
        public String toString() {
            return String.format("Rectangle[width=%.2f, height=%.2f, area=%.2f]",
                               width, height, area);
        }
    }

    static class Circle extends Shape {
        private final double radius;

        public Circle(double radius) {
            // 반지름 검증
            if (radius <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }

            // 원의 넓이 계산
            double calculatedArea = Math.PI * radius * radius;

            // 계산된 값으로 부모 생성자 호출
            super(calculatedArea);

            this.radius = radius;
        }

        @Override
        public String toString() {
            return String.format("Circle[radius=%.2f, area=%.2f]", radius, area);
        }
    }

    public static void main(String[] args) {
        Rectangle rect = new Rectangle(5.0, 3.0);
        Circle circle = new Circle(4.0);

        System.out.println(rect);
        System.out.println(circle);
    }
}


// ============================================
// 3. JEP 512: Compact Source Files and Instance Main Methods (Finalized)
// - 간소화된 메인 메서드
// - 클래스 선언 없이 코드 작성 가능
// ============================================

// 전통적인 방식:
// public class HelloWorld {
//     public static void main(String[] args) {
//         System.out.println("Hello, World!");
//     }
// }

// Java 25 새로운 방식 (별도 파일로 작성 권장):
// void main() {
//     System.out.println("Hello, World!");
// }

class InstanceMainExample {
    private String greeting = "Hello from instance main!";

    // Instance main method - static 키워드 없이 사용 가능
    void main() {
        // 인스턴스 필드에 직접 접근 가능
        System.out.println(greeting);
        greet("Java 25");
    }

    private void greet(String name) {
        System.out.println("Welcome to " + name);
    }
}


// ============================================
// 4. JEP 511: Module Import Declarations (Finalized)
// - 모듈의 모든 패키지를 한 번에 import
// ============================================

// 전통적인 방식:
// import java.util.List;
// import java.util.ArrayList;
// import java.util.Map;
// import java.util.HashMap;

// Java 25 새로운 방식:
// import module java.base;  // java.base 모듈의 모든 패키지를 import

class ModuleImportExample {
    public static void main(String[] args) {
        // 모듈 import를 사용하면 개별 import 없이 사용 가능
        var list = new java.util.ArrayList<String>();
        list.add("Java");
        list.add("25");
        System.out.println("List: " + list);
    }
}


// ============================================
// 5. JEP 507: Primitive Types in Patterns (Preview)
// - 패턴 매칭에서 primitive 타입 사용 가능
// ============================================
class PrimitivePatternExample {

    public static void main(String[] args) {
        processNumber(42);
        processNumber(42L);
        processNumber(42.0);
        processNumber("42");
    }

    public static void processNumber(Object obj) {
        // Java 25: primitive 타입을 패턴 매칭에서 직접 사용
        switch (obj) {
            case int i when i > 0 ->
                System.out.println("Positive integer: " + i);
            case int i when i < 0 ->
                System.out.println("Negative integer: " + i);
            case int i ->
                System.out.println("Zero");
            case long l ->
                System.out.println("Long value: " + l);
            case double d ->
                System.out.println("Double value: " + d);
            case String s ->
                System.out.println("String value: " + s);
            default ->
                System.out.println("Unknown type");
        }
    }

    // instanceof와 primitive 타입
    public static void checkType(Object obj) {
        if (obj instanceof int i) {
            System.out.println("Integer value: " + i);
        } else if (obj instanceof double d) {
            System.out.println("Double value: " + d);
        }
    }
}


// ============================================
// 6. JEP 502: Stable Values (Preview)
// - 지연 초기화되는 불변 값
// - 한 번만 계산되고 이후 재사용
// ============================================
class StableValuesExample {

    // 주의: StableValue는 Preview 기능이므로 실제 API는 변경될 수 있음
    // private static final StableValue<ExpensiveObject> CACHED_VALUE =
    //     StableValue.of(() -> new ExpensiveObject());

    static class ExpensiveObject {
        private final String data;

        public ExpensiveObject() {
            // 비용이 큰 초기화 작업 시뮬레이션
            System.out.println("Creating expensive object...");
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            this.data = "Expensive Data";
        }

        public String getData() {
            return data;
        }
    }

    public static void main(String[] args) {
        System.out.println("Program started");

        // 실제 사용 예시 (개념적):
        // StableValue는 처음 접근할 때만 초기화되고
        // 이후에는 캐시된 값을 반환
        // ExpensiveObject obj = CACHED_VALUE.get();

        System.out.println("Stable Values는 지연 초기화와 불변성을 제공합니다");
    }
}


// ============================================
// 7. JEP 510: Key Derivation Function API (Finalized)
// - 암호화 키 유도 함수 표준 API
// ============================================
class KeyDerivationExample {

    public static void main(String[] args) {
        System.out.println("Key Derivation Function API 사용 예제");

        // KDF를 사용한 비밀번호 기반 키 생성
        // 실제 사용 예시:
        // KDF kdf = KDF.getInstance("PBKDF2WithHmacSHA256");
        // KDFParameters params = KDFParameters.ofPBKDF2(
        //     password.toCharArray(),
        //     salt,
        //     iterations,
        //     keyLength
        // );
        // byte[] derivedKey = kdf.deriveKey(params);

        System.out.println("PBKDF2, HKDF, Argon2 등의 KDF 알고리즘을 표준 API로 사용 가능");
    }
}


// ============================================
// 8. JEP 521: Generational Shenandoah (Finalized)
// - 세대별 Shenandoah GC
// - 사용 방법: JVM 옵션으로 활성화
// ============================================
class GenerationalShenandoahExample {

    public static void main(String[] args) {
        System.out.println("Generational Shenandoah GC");
        System.out.println("JVM 옵션: -XX:+UseShenandoahGC -XX:ShenandoahGCMode=generational");
        System.out.println("낮은 지연 시간과 향상된 처리량 제공");

        // 메모리 집약적인 작업 시뮬레이션
        for (int i = 0; i < 1000; i++) {
            var list = new java.util.ArrayList<String>();
            for (int j = 0; j < 1000; j++) {
                list.add("Object " + j);
            }
        }

        System.out.println("GC 테스트 완료");
    }
}
