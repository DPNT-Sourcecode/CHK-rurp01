package io.accelerate.solutions.CHK;

public class CheckoutSolution {
    public Integer checkout(String skus) {
        if(skus == null){
            return -1;
        }

        int[] count = new int[26];

        for(char sku: skus.toCharArray()){
            if(sku < 'A' || sku > 'Z')
                return -1;
            count[sku - 'A']++;
        }

        count['B' - 'A'] = Math.max(0, count['B' - 'A'] - count['E' - 'A'] / 2);
        count['M' - 'A'] = Math.max(0, count['M' - 'A'] - count['N' - 'A'] / 3);
        count['Q' - 'A'] = Math.max(0, count['Q' - 'A'] - count['R' - 'A'] / 3);
        count['U' - 'A'] -= count['U' - 'A'] / 4;

        int total = 0;

        // Group offer: any 3 of S, T, X, Y, Z for 45
        int groupCount = count['S' - 'A'] + count['T' - 'A'] + count['X' - 'A'] + count['Y' - 'A'] + count['Z' - 'A'];
        int groupOffers = groupCount / 3;

        total += groupOffers * 45;

        int toRemove = groupOffers * 3;
        toRemove = removeGroupItems(count, 'Z', toRemove);
        toRemove = removeGroupItems(count, 'S', toRemove);
        toRemove = removeGroupItems(count, 'T', toRemove);
        toRemove = removeGroupItems(count, 'Y', toRemove);
        removeGroupItems(count, 'X', toRemove);

        // A
        int a = count['A' - 'A'];
        total += (a / 5) * 200;
        a %= 5;
        total += (a / 3) * 130;
        a %= 3;
        total += a * 50;

        // B
        int b = count['B' - 'A'];
        total += (b / 2) * 45;
        b %= 2;
        total += b * 30;

        // C
        total += count['C' - 'A'] * 20;

        // D
        total += count['D' - 'A'] * 15;

        // E
        total += count['E' - 'A'] * 40;

        // F
        int f = count['F' - 'A'];
        total += (f / 3) * 20;
        f %= 3;
        total += f * 10;

        // G
        total += count['G' - 'A'] * 20;

        // H
        int h = count['H' - 'A'];
        total += (h / 10) * 80;
        h %= 10;
        total += (h /5) * 45;
        h %= 5;
        total += h * 10;

        // I
        total += count['I' - 'A'] * 35;

        // J
        total += count['J' - 'A'] * 60;

        // K
        int k = count['K' - 'A'];
        total += (k / 2) * 120;
        k %= 2;
        total += k * 70;

        // L
        total += count['L' - 'A'] * 90;

        // M
        total += count['M' - 'A'] * 15;

        // N
        total += count['N' - 'A'] * 40;

        // O
        total += count['O' - 'A'] * 10;

        // P
        int p = count['P' - 'A'];
        total += (p / 5) * 200;
        p %= 5;
        total += p * 50;

        // Q
        int q = count['Q' - 'A'];
        total += (q / 3) * 80;
        q %= 3;
        total += q * 30;

        // R
        total += count['R' - 'A'] * 50;

        // S
        total += count['S' - 'A'] * 20;

        // T
        total += count['T' - 'A'] * 20;

        // U
        total += count['U' - 'A'] * 40;

        // V
        int v = count['V' - 'A'];
        total += (v / 3) * 130;
        v %= 3;
        total += (v / 2) * 90;
        v %= 2;
        total += v * 50;

        // W
        total += count['W' - 'A'] * 20;

        // X
        total += count['X' - 'A'] * 17;

        // Y
        total += count['Y' - 'A'] * 20;

        // Z
        total += count['Z' - 'A'] * 21;

        return total;
    }

    private int removeGroupItems(int[] count, char item, int toRemove){
        int index = item - 'A';
        int removed = Math.min(count[index], toRemove);
        count[index] -= removed;
        return toRemove - removed;
    }
}




