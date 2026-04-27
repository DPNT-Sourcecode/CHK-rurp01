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

        for(char sku: skus.toCharArray()){
            if(sku == 'A'){
                countA++;
            }else if(sku == 'B'){
                countB++;
            }else if(sku == 'C'){
                countC++;
            }else if(sku == 'D'){
                countD++;
            }else {
                return -1;
            }
        }

        int total = 0;

        total += (countA / 3) * 130 + (countA % 3) * 50;
        total += (countB / 2) * 45 + (countB % 2) * 30;
        total += countC * 20;
        total += countD * 15;

        return total;
    }
}

