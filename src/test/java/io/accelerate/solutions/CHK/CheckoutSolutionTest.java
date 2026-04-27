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
        assertThat(checkout.checkout("E"), equalTo(40));
        assertThat(checkout.checkout("F"), equalTo(10));
        assertThat(checkout.checkout("G"), equalTo(20));
        assertThat(checkout.checkout("H"), equalTo(10));
        assertThat(checkout.checkout("I"), equalTo(35));
        assertThat(checkout.checkout("J"), equalTo(60));
        assertThat(checkout.checkout("K"), equalTo(70));
        assertThat(checkout.checkout("L"), equalTo(90));
        assertThat(checkout.checkout("M"), equalTo(15));
        assertThat(checkout.checkout("N"), equalTo(40));
        assertThat(checkout.checkout("O"), equalTo(10));
        assertThat(checkout.checkout("P"), equalTo(50));
        assertThat(checkout.checkout("Q"), equalTo(30));
        assertThat(checkout.checkout("R"), equalTo(50));
        assertThat(checkout.checkout("S"), equalTo(20));
        assertThat(checkout.checkout("T"), equalTo(20));
        assertThat(checkout.checkout("U"), equalTo(40));
        assertThat(checkout.checkout("V"), equalTo(50));
        assertThat(checkout.checkout("W"), equalTo(20));
        assertThat(checkout.checkout("X"), equalTo(17));
        assertThat(checkout.checkout("Y"), equalTo(20));
        assertThat(checkout.checkout("Z"), equalTo(21));
    }

    @Test
    public void shouldApplyOfferForA() {
        assertThat(checkout.checkout("AAA"), equalTo(130));
        assertThat(checkout.checkout("AAAA"), equalTo(180));
        assertThat(checkout.checkout("AAAAA"), equalTo(200));
        assertThat(checkout.checkout("AAAAAA"), equalTo(250));
        assertThat(checkout.checkout("AAAAAAAA"), equalTo(330));
    }

    @Test
    public void shouldApplyOfferForB() {
        assertThat(checkout.checkout("BB"), equalTo(45));
        assertThat(checkout.checkout("BBB"), equalTo(75));
    }

    @Test
    public void shouldReturnMinusOneForInvalidInput() {
        assertThat(checkout.checkout(null), equalTo(-1));
    }

    @Test
    public void shouldCalculateMultipleItemsWithoutOffer() {
        assertThat(checkout.checkout("ABCD"), equalTo(115));
        assertThat(checkout.checkout("ABCDE"), equalTo(155));
    }

    @Test
    public void shouldApplyOfferForEGettingBFree() {
        assertThat(checkout.checkout("EEB"), equalTo(80)); // 2 E get 1 B free
        assertThat(checkout.checkout("EEEB"), equalTo(120)); // 3 E get 1 B free
        assertThat(checkout.checkout("EEEEBB"), equalTo(160)); // 4 E get 2 B free
        assertThat(checkout.checkout("EEEBB"), equalTo(150)); // 3 E get 1 B free, 1 B
    }

    @Test
    public void shouldCalculateItemF() {
        assertThat(checkout.checkout("F"), equalTo(10));
        assertThat(checkout.checkout("FF"), equalTo(20));
    }

    @Test
    public void shouldApplyOfferForF() {
        assertThat(checkout.checkout("FFF"), equalTo(20)); // 3 for price of 2
        assertThat(checkout.checkout("FFFF"), equalTo(30)); // 3 for price of 2 + 1 F
        assertThat(checkout.checkout("FFFFFF"), equalTo(40)); // 6 for price of 4
    }

    @Test
    public void shouldCalculateBasketWithFAndOtherOffers() {
        assertThat(checkout.checkout("AAABBFFF"), equalTo(195));
    }

    @Test
    public void shouldCalculateMixedBasket() {
        assertThat(checkout.checkout("AAABBEFF"), equalTo(235)); // 3 A, 2 B (1 free), 2 F (1 free)
    }

    @Test
    public void shouldPrioritizeExpensiveItemsGroupDiscount() {
        assertThat(checkout.checkout("SSSZ"), equalTo(65)); // 3 for 45 + 1 Z for 21
        assertThat(checkout.checkout("STXYZ"), equalTo(82)); // 3 for 45 + 1 X for 17
        assertThat(checkout.checkout("SSSTTT"), equalTo(90)); // 6 for 90 (2 groups of 3)
    }
}

