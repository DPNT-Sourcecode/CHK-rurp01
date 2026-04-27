package io.accelerate.solutions.CHK;

public class CheckoutSolution {
    public Integer checkout(String skus) {
        if(skus == null){
            return -1;
        }

        int countA = 0;
        int countB = 0;
        int countC = 0;
        int countD = 0;
        int countE = 0;
        int countF = 0;

        for(char sku: skus.toCharArray()){
            if(sku == 'A'){
                countA++;
            }else if(sku == 'B'){
                countB++;
            }else if(sku == 'C'){
                countC++;
            }else if(sku == 'D') {
                countD++;
            }else if(sku == 'E') {
                countE++;
            }else if(sku == 'F') {
                countF++;
            }else {
                return -1;
            }
        }

        // 2 E get one B free
        int freeB = countE / 2;
        countB = Math.max(0, countB - freeB);

        int total = 0;

        // A: favor bigger offer first
        total += (countA / 5) * 200;
        countA = countA % 5;

        total += (countA / 3) * 130;
        countA = countA % 3;

        total += countA * 50;

        // B
        total += (countB / 2) * 45;
        countB = countB % 2;

        total += countB * 30;

        // C, D, E
        total += countC * 20;
        total += countD * 15;
        total += countE * 40;

        // F (3 for price of 2)
        total += (countF / 3) * 20;
        countF = countF % 3;
        total += countF * 10;

        return total;
    }
}


