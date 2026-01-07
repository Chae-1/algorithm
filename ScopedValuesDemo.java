// JEP 506: Scoped Values (Finalized)
// Thread-local 변수의 개선된 대안

import java.time.Instant;
import java.util.concurrent.Executors;

class ScopedValuesDemo {

    // Scoped Values 선언
    private static final ScopedValue<String> REQUEST_ID = ScopedValue.newInstance();
    private static final ScopedValue<String> USER_ID = ScopedValue.newInstance();
    private static final ScopedValue<Instant> REQUEST_TIME = ScopedValue.newInstance();

    // 서비스 레이어
    static class UserService {
        public void processUserRequest() {
            // 매개변수 전달 없이 Scoped Value에 직접 접근
            String requestId = REQUEST_ID.get();
            String userId = USER_ID.get();

            System.out.println("[UserService] Processing request " + requestId +
                             " for user " + userId);

            // 다른 서비스 호출
            var orderService = new OrderService();
            orderService.createOrder("ITEM-001", 2);
        }
    }

    static class OrderService {
        public void createOrder(String itemId, int quantity) {
            String requestId = REQUEST_ID.get();
            String userId = USER_ID.get();

            System.out.println("[OrderService] Creating order for user " + userId +
                             " (Request: " + requestId + ")");
            System.out.println("  Item: " + itemId + ", Quantity: " + quantity);

            // 로깅
            logOrder(itemId, quantity);
        }

        private void logOrder(String itemId, int quantity) {
            String requestId = REQUEST_ID.get();
            String userId = USER_ID.get();
            Instant time = REQUEST_TIME.get();

            System.out.println("[Logger] Order logged - Request: " + requestId +
                             ", User: " + userId + ", Time: " + time +
                             ", Item: " + itemId + ", Qty: " + quantity);
        }
    }

    // 웹 요청 시뮬레이션
    static class WebRequest {
        private final String requestId;
        private final String userId;

        public WebRequest(String requestId, String userId) {
            this.requestId = requestId;
            this.userId = userId;
        }

        public void handle() {
            // Scoped Value 설정 - 이 블록 내에서만 유효
            ScopedValue.where(REQUEST_ID, requestId)
                       .where(USER_ID, userId)
                       .where(REQUEST_TIME, Instant.now())
                       .run(() -> {
                           System.out.println("\n=== Handling request " + requestId + " ===");

                           // 서비스 호출 - 매개변수로 requestId, userId 전달 불필요
                           var userService = new UserService();
                           userService.processUserRequest();
                       });
        }
    }

    // 병렬 처리 예제
    static void handleMultipleRequests() {
        System.out.println("\n=== Handling Multiple Concurrent Requests ===\n");

        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            // 여러 요청을 동시에 처리
            executor.submit(() -> new WebRequest("REQ-001", "user-alice").handle());
            executor.submit(() -> new WebRequest("REQ-002", "user-bob").handle());
            executor.submit(() -> new WebRequest("REQ-003", "user-charlie").handle());
        }

        // Virtual thread executor가 자동으로 종료될 때까지 대기
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    // Scoped Value의 범위 테스트
    static void demonstrateScope() {
        System.out.println("\n=== Demonstrating Scoped Value Scope ===\n");

        // 외부 범위에서는 값이 없음
        try {
            String value = REQUEST_ID.get();
            System.out.println("This shouldn't print: " + value);
        } catch (NoSuchElementException e) {
            System.out.println("✓ Outside scope: No value bound to REQUEST_ID");
        }

        // Scoped Value 설정
        ScopedValue.where(REQUEST_ID, "OUTER-REQ").run(() -> {
            System.out.println("Outer scope - REQUEST_ID: " + REQUEST_ID.get());

            // 중첩된 범위
            ScopedValue.where(REQUEST_ID, "INNER-REQ").run(() -> {
                System.out.println("  Inner scope - REQUEST_ID: " + REQUEST_ID.get());
            });

            // 외부 범위의 값이 복원됨
            System.out.println("Back to outer scope - REQUEST_ID: " + REQUEST_ID.get());
        });

        // 다시 범위를 벗어남
        try {
            String value = REQUEST_ID.get();
            System.out.println("This shouldn't print: " + value);
        } catch (NoSuchElementException e) {
            System.out.println("✓ Outside scope again: No value bound to REQUEST_ID");
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Scoped Values Demo ===");

        // 단일 요청 처리
        WebRequest request1 = new WebRequest("REQ-100", "user-john");
        request1.handle();

        WebRequest request2 = new WebRequest("REQ-101", "user-jane");
        request2.handle();

        // 병렬 요청 처리
        handleMultipleRequests();

        // 범위 데모
        demonstrateScope();

        System.out.println("\n=== Demo Complete ===");
        System.out.println("\nScoped Values의 장점:");
        System.out.println("• 불변성: 값이 변경되지 않음");
        System.out.println("• 명확한 범위: 블록을 벗어나면 자동으로 정리됨");
        System.out.println("• 성능: ThreadLocal보다 효율적");
        System.out.println("• 가독성: 매개변수 전달 없이 깔끔한 코드");
    }
}
