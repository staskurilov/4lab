package org.example;

public class QuadraticEquation {
    private final double a;
    private final double b;
    private final double c;

    public QuadraticEquation(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    public Double[] solution() {
        double D = b * b - 4 * a * c;

        if (D > 0) {
            double x1 = (-b + Math.sqrt(D)) / (2 * a);
            double x2 = (-b - Math.sqrt(D)) / (2 * a);
            // Сортируем по убыванию (больший первый), как требует тест
            if (x1 > x2) {
                return new Double[]{x1, x2};
            } else {
                return new Double[]{x2, x1};
            }
        }
        if (Math.abs(D) < 1e-10) {
            double x = -b / (2 * a);
            return new Double[]{x};  // Возвращаем один корень, а не два одинаковых
        }
        return new Double[]{};
    }
}