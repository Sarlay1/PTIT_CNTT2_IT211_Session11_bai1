package com.example.session11_bai1.logistics;

import com.example.session11_bai1.logistic.ShippingFeeCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

public class ShippingFeeCalculatorTest {

    private final ShippingFeeCalculator calculator =
            new ShippingFeeCalculator();

    @Test
    @DisplayName("<=1kg và <10km")
    void testCase1() {

        double result =
                calculator.calculateFee(1, 5);

        assertThat(result)
                .isEqualTo(50000);
    }

    @Test
    @DisplayName(">1kg số nguyên và 10-50km")
    void testCase2() {

        double result =
                calculator.calculateFee(3, 20);

        assertThat(result)
                .isEqualTo(170000);
    }

    @Test
    @DisplayName("Số lẻ và >50km")
    void testCase3() {

        double result =
                calculator.calculateFee(1.5, 60);

        assertThat(result)
                .isEqualTo(300000);
    }

    @Test
    @DisplayName("Đúng 10km")
    void testCase4() {

        double result =
                calculator.calculateFee(1, 10);

        assertThat(result)
                .isEqualTo(100000);
    }

    @Test
    @DisplayName("Đúng 50km")
    void testCase5() {

        double result =
                calculator.calculateFee(2.3, 50);

        assertThat(result)
                .isEqualTo(270000);
    }

    @Test
    @DisplayName("Weight <=0")
    void testInvalidWeight() {

        assertThatThrownBy(() ->
                calculator.calculateFee(0, 10))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }

    @Test
    @DisplayName("Distance <=0")
    void testInvalidDistance() {

        assertThatThrownBy(() ->
                calculator.calculateFee(1, -5))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Weight and distance must be positive");
    }
}