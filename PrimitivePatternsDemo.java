// JEP 507: Primitive Types in Patterns, instanceof, and switch (Preview)
// primitive 타입을 패턴 매칭에서 직접 사용

class PrimitivePatternsDemo {

    // 다양한 숫자 타입 처리
    public static String formatNumber(Object value) {
        return switch (value) {
            case int i when i == 0 -> "Zero";
            case int i when i > 0 && i < 10 -> "Small positive: " + i;
            case int i when i >= 10 && i < 100 -> "Medium positive: " + i;
            case int i when i >= 100 -> "Large positive: " + i;
            case int i -> "Negative: " + i;

            case long l when l > Integer.MAX_VALUE ->
                "Large long: " + l + " (exceeds int range)";
            case long l -> "Long: " + l;

            case double d when d == 0.0 -> "Zero (double)";
            case double d when Double.isNaN(d) -> "Not a Number";
            case double d when Double.isInfinite(d) -> "Infinity";
            case double d -> String.format("Double: %.2f", d);

            case float f -> String.format("Float: %.2f", f);

            case byte b -> "Byte: " + b;
            case short s -> "Short: " + s;

            case null -> "Null value";
            default -> "Unknown type: " + value.getClass().getName();
        };
    }

    // instanceof와 primitive 타입
    public static void analyzeValue(Object obj) {
        // ✨ Java 25: primitive 타입에 instanceof 사용 가능
        if (obj instanceof int i) {
            System.out.println("Integer detected: " + i);
            if (i % 2 == 0) {
                System.out.println("  → Even number");
            } else {
                System.out.println("  → Odd number");
            }
        } else if (obj instanceof double d) {
            System.out.println("Double detected: " + d);
            System.out.println("  → Rounded: " + Math.round(d));
        } else if (obj instanceof long l) {
            System.out.println("Long detected: " + l);
            System.out.println("  → In hex: 0x" + Long.toHexString(l));
        } else if (obj instanceof boolean b) {
            System.out.println("Boolean detected: " + b);
            System.out.println("  → Negated: " + !b);
        } else {
            System.out.println("Other type: " + obj);
        }
    }

    // 타입 변환 및 계산
    public static double toDouble(Object value) {
        return switch (value) {
            case int i -> (double) i;
            case long l -> (double) l;
            case float f -> (double) f;
            case double d -> d;
            case String s -> Double.parseDouble(s);
            case null -> 0.0;
            default -> throw new IllegalArgumentException(
                "Cannot convert to double: " + value
            );
        };
    }

    // 범위 검사
    public static String checkRange(Object value) {
        return switch (value) {
            case int i when i >= 0 && i <= 100 -> "In range [0-100]";
            case int i when i > 100 -> "Above 100";
            case int i -> "Below 0";

            case double d when d >= 0.0 && d <= 1.0 -> "Normalized [0.0-1.0]";
            case double d when d > 1.0 -> "Above normalized range";
            case double d -> "Below normalized range";

            default -> "Not a number";
        };
    }

    public static void main(String[] args) {
        System.out.println("=== Primitive Types in Patterns Demo ===\n");

        // 테스트 1: formatNumber
        System.out.println("--- Format Number ---");
        Object[] testValues = {
            0, 5, 42, 150, -10,
            9876543210L,
            3.14159, 0.0, Double.NaN, Double.POSITIVE_INFINITY,
            2.5f, (byte) 127, (short) 1000, null
        };

        for (Object value : testValues) {
            System.out.println(formatNumber(value));
        }

        // 테스트 2: analyzeValue
        System.out.println("\n--- Analyze Value ---");
        analyzeValue(42);
        System.out.println();
        analyzeValue(3.14);
        System.out.println();
        analyzeValue(123456789L);
        System.out.println();
        analyzeValue(true);
        System.out.println();

        // 테스트 3: toDouble
        System.out.println("--- To Double ---");
        System.out.println("int 42 → " + toDouble(42));
        System.out.println("long 100L → " + toDouble(100L));
        System.out.println("float 3.14f → " + toDouble(3.14f));
        System.out.println("String \"2.718\" → " + toDouble("2.718"));
        System.out.println();

        // 테스트 4: checkRange
        System.out.println("--- Check Range ---");
        System.out.println("50: " + checkRange(50));
        System.out.println("150: " + checkRange(150));
        System.out.println("-20: " + checkRange(-20));
        System.out.println("0.5: " + checkRange(0.5));
        System.out.println("1.5: " + checkRange(1.5));
    }
}
