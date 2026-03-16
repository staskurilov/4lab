package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class QuadraticEquationTest {
    QuadraticEquation quadraticEquation1 = new QuadraticEquation(1, -2, 1);
    QuadraticEquation quadraticEquation2 = new QuadraticEquation(1, 2, 0);
    QuadraticEquation quadraticEquation3 = new QuadraticEquation(1, 2, 20);

    @Test
    public void Test1() {
        Double[] roots = quadraticEquation1.solution();
        assertEquals(1, roots.length);
        assertEquals(1, roots[0], 0.000000000000001);
    }

    @Test
    public void Test2() {
        Double[] roots = quadraticEquation2.solution();
        assertEquals(2, roots.length);

        // Проверяем, что корни содержат 0 и -2 (порядок не важен)
        boolean hasZero = false;
        boolean hasMinusTwo = false;

        for (Double root : roots) {
            if (Math.abs(root - 0) < 0.000000000000001) hasZero = true;
            if (Math.abs(root + 2) < 0.000000000000001) hasMinusTwo = true;
        }

        assertTrue(hasZero && hasMinusTwo);
    }

    @Test
    public void Test3() {
        assertEquals(0, quadraticEquation3.solution().length);
    }
}