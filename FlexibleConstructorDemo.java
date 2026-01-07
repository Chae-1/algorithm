// JEP 513: Flexible Constructor Bodies
// super() 호출 전에 검증 및 계산 로직 실행 가능

class FlexibleConstructorDemo {

    static class User {
        protected final String username;
        protected final long registrationTime;

        public User(String username, long registrationTime) {
            this.username = username;
            this.registrationTime = registrationTime;
        }
    }

    static class PremiumUser extends User {
        private final String normalizedUsername;
        private final String tier;

        public PremiumUser(String rawUsername, String tier) {
            // ✨ Java 25: super() 호출 전에 로직 실행 가능!

            // 1. 입력 검증
            if (rawUsername == null || rawUsername.isBlank()) {
                throw new IllegalArgumentException("Username cannot be empty");
            }
            if (tier == null || (!tier.equals("GOLD") && !tier.equals("PLATINUM"))) {
                throw new IllegalArgumentException("Invalid tier: " + tier);
            }

            // 2. 데이터 변환 및 정규화
            String normalized = rawUsername.trim().toLowerCase();

            // 3. 현재 시간 계산
            long currentTime = System.currentTimeMillis();

            // 4. 부모 생성자에 계산된 값 전달
            super(normalized, currentTime);

            // 5. 필드 초기화
            this.normalizedUsername = normalized;
            this.tier = tier;

            // 6. 추가 초기화 로직
            System.out.println("Created premium user: " + normalized + " (Tier: " + tier + ")");
        }

        public void displayInfo() {
            System.out.println("Username: " + username);
            System.out.println("Normalized: " + normalizedUsername);
            System.out.println("Tier: " + tier);
            System.out.println("Registered at: " + registrationTime);
        }
    }

    static class Coordinate {
        protected final double distance;

        public Coordinate(double distance) {
            this.distance = distance;
        }
    }

    static class Point2D extends Coordinate {
        private final double x;
        private final double y;

        public Point2D(double x, double y) {
            // 원점으로부터의 거리 계산
            double calculatedDistance = Math.sqrt(x * x + y * y);

            // 계산된 거리를 부모 생성자에 전달
            super(calculatedDistance);

            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return String.format("Point2D(%.2f, %.2f) - Distance from origin: %.2f",
                               x, y, distance);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Flexible Constructor Bodies Demo ===\n");

        // 예제 1: Premium User
        try {
            PremiumUser user1 = new PremiumUser("  JohnDoe  ", "GOLD");
            user1.displayInfo();
            System.out.println();

            PremiumUser user2 = new PremiumUser("  Alice_123  ", "PLATINUM");
            user2.displayInfo();
            System.out.println();
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }

        // 예제 2: Point2D
        Point2D point1 = new Point2D(3.0, 4.0);
        Point2D point2 = new Point2D(5.0, 12.0);

        System.out.println(point1);
        System.out.println(point2);

        // 잘못된 입력 테스트
        System.out.println("\n=== Testing validation ===");
        try {
            new PremiumUser("", "GOLD");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }

        try {
            new PremiumUser("ValidUser", "SILVER");
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected error: " + e.getMessage());
        }
    }
}
