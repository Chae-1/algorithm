# Java 25 새로운 기능 예제 모음

Java 25 (2025년 9월 출시, LTS 버전)의 주요 새 기능을 학습하기 위한 예제 코드입니다.

## 📚 공식 문서
- [OpenJDK JDK 25 Project](https://openjdk.org/projects/jdk/25/)
- [Oracle JDK 25 Release Notes](https://www.oracle.com/java/technologies/javase/25-relnote-issues.html)

## 🎯 주요 기능 (Finalized)

### 1. JEP 506: Scoped Values
**파일**: `ScopedValuesDemo.java`

Thread-local 변수의 개선된 대안으로, 불변 데이터를 메서드 호출 체인에서 안전하게 공유할 수 있습니다.

**장점**:
- 불변성 보장
- 명확한 범위 설정
- ThreadLocal보다 효율적인 성능
- 매개변수 전달 없이 깔끔한 코드

```java
private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();

ScopedValue.where(USER_ID, "user123").run(() -> {
    String userId = USER_ID.get(); // "user123"
    processRequest();
});
```

### 2. JEP 513: Flexible Constructor Bodies
**파일**: `FlexibleConstructorDemo.java`

생성자에서 `super()` 호출 전에 검증 및 계산 로직을 실행할 수 있습니다.

**장점**:
- 부모 생성자에 전달하기 전에 매개변수 검증 가능
- 복잡한 계산을 먼저 수행 후 결과를 부모에 전달
- 더 안전하고 유연한 객체 초기화

```java
public Rectangle(double width, double height) {
    // 검증
    if (width <= 0 || height <= 0) {
        throw new IllegalArgumentException("Invalid dimensions");
    }

    // 계산
    double area = width * height;

    // 부모 생성자 호출
    super(area);

    this.width = width;
    this.height = height;
}
```

### 3. JEP 512: Compact Source Files and Instance Main Methods
**파일**: `SimplifiedMain.java`

간소화된 메인 메서드로 Java 학습 및 스크립팅이 더 쉬워졌습니다.

**기존 방식**:
```java
public class Hello {
    public static void main(String[] args) {
        System.out.println("Hello");
    }
}
```

**새로운 방식**:
```java
void main() {
    System.out.println("Hello");
}
```

### 4. JEP 511: Module Import Declarations

모듈의 모든 패키지를 한 번에 import할 수 있습니다.

```java
import module java.base;

// 이제 java.base 모듈의 모든 패키지 사용 가능
```

### 5. JEP 510: Key Derivation Function API

암호화 키 유도 함수를 위한 표준 API가 추가되었습니다.

- PBKDF2
- HKDF
- Argon2

### 6. JEP 519: Compact Object Headers

객체 헤더 크기를 64비트로 줄여 메모리 효율성을 개선했습니다.

### 7. JEP 521: Generational Shenandoah

세대별 Shenandoah GC로 낮은 지연 시간과 향상된 처리량을 제공합니다.

**사용 방법**:
```bash
java -XX:+UseShenandoahGC -XX:ShenandoahGCMode=generational MyApp
```

## 🔬 Preview 기능

### 8. JEP 507: Primitive Types in Patterns
**파일**: `PrimitivePatternsDemo.java`

패턴 매칭에서 primitive 타입을 직접 사용할 수 있습니다.

```java
switch (obj) {
    case int i when i > 0 -> System.out.println("Positive: " + i);
    case double d -> System.out.println("Double: " + d);
    case long l -> System.out.println("Long: " + l);
    default -> System.out.println("Other");
}

if (obj instanceof int i) {
    System.out.println("Integer: " + i);
}
```

### 9. JEP 502: Stable Values

지연 초기화되는 불변 값으로, 한 번만 계산되고 이후 재사용됩니다.

```java
private static final StableValue<ExpensiveObject> CACHED =
    StableValue.of(() -> new ExpensiveObject());

ExpensiveObject obj = CACHED.get(); // 처음에만 초기화
```

### 10. JEP 505: Structured Concurrency (5th Preview)

구조화된 동시성 프로그래밍을 지원합니다.

## 🚀 실행 방법

### 요구사항
- Java 25 설치
- Preview 기능을 사용하려면 `--enable-preview` 플래그 필요

### 컴파일 및 실행

**일반 기능**:
```bash
javac ScopedValuesDemo.java
java ScopedValuesDemo

javac FlexibleConstructorDemo.java
java FlexibleConstructorDemo
```

**Preview 기능**:
```bash
javac --enable-preview --release 25 PrimitivePatternsDemo.java
java --enable-preview PrimitivePatternsDemo

javac --enable-preview --release 25 SimplifiedMain.java
java --enable-preview SimplifiedMain
```

## 📋 파일 목록

1. `Java25Features.java` - 모든 기능의 종합 예제
2. `ScopedValuesDemo.java` - Scoped Values 상세 예제
3. `FlexibleConstructorDemo.java` - Flexible Constructor Bodies 예제
4. `PrimitivePatternsDemo.java` - Primitive 패턴 매칭 예제
5. `SimplifiedMain.java` - 간소화된 메인 메서드 예제

## 🔗 추가 리소스

- [JEP 506: Scoped Values](https://openjdk.org/jeps/506)
- [JEP 513: Flexible Constructor Bodies](https://openjdk.org/jeps/513)
- [JEP 512: Compact Source Files](https://openjdk.org/jeps/512)
- [JEP 507: Primitive Types in Patterns](https://openjdk.org/jeps/507)
- [JEP 502: Stable Values](https://openjdk.org/jeps/502)

## 💡 주요 개선사항

### 개발자 생산성
- 간소화된 메인 메서드로 빠른 프로토타이핑
- Flexible constructors로 더 안전한 객체 초기화
- 모듈 import로 간결한 코드

### 성능
- Compact object headers로 메모리 절약
- Generational Shenandoah GC로 낮은 지연 시간
- Scoped values로 효율적인 컨텍스트 전달

### 타입 안전성
- Primitive 패턴 매칭으로 타입 안전성 향상
- 컴파일 타임 검증 강화

---

**Java 25는 LTS(Long-Term Support) 릴리즈**로, 안정적인 프로덕션 사용에 적합합니다.
