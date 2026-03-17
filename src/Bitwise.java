public class Bitwise {

    /**
     * Perform AND operation between two numbers
     */
    // AND
    public int logicalAND(int a, int b) {
        return a & b;
    }

    // OR
    public int logicalOR(int a, int b) {
        return a | b;
    }

    // XOR
    public int XOR(int a, int b) {
        return a ^ b;
    }

    // NOT
    public int bitwiseInversion(int a) {
        return ~a;
    }

    // Left Shift
    public int leftShift(int a, int n) {
        return a << n;
    }

    // Right Shift
    public int rightShift(int a, int n) {
        return a >> n;
    }
}
