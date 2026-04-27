package io.accelerate.solutions.CHK;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CheckoutSolutionTest {
    private CheckoutSolution checkout;

    @BeforeEach
    public void setUp() {
        checkout = new CheckoutSolution();
    }

    @Test
    public void shouldReturnZeroForEmptyBasket() {
        assertThat(checkout.checkout(""), equalTo(0));
    }

    @Test
    public void shouldCalculateSingleItems() {
        assertThat(checkout.checkout("A"), equalTo(50));
        assertThat(checkout.checkout("B"), equalTo(30));
        assertThat(checkout.checkout("C"), equalTo(20));
        assertThat(checkout.checkout("D"), equalTo(15));
    }

    @Test
    public void shouldApplyOfferForA() {
        assertThat(checkout.checkout("AAA"), equalTo(130));
        assertThat(checkout.checkout("AAAA"), equalTo(180));
    }

    @Test
    public void shouldApplyOfferForB() {
        assertThat(checkout.checkout("BB"), equalTo(45));
        assertThat(checkout.checkout("BBB"), equalTo(75));
    }

    @Test
    public void shouldReturnMinusOneForInvalidInput() {
        assertThat(checkout.checkout("E"), equalTo(-1));
        assertThat(checkout.checkout("ABX"), equalTo(-1));
        assertThat(checkout.checkout(null), equalTo(-1));
    }
}

