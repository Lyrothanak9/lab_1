public class Trigonometry {
    public float sin(float radian) {
        return (float) Math.sin(radian);
    }

    public float sind(int degree) {
        return  (float) Math.sin(Math.toDegrees(degree));
    }

    public float cos(float radian) {
        return (float) Math.cos(radian);
    }

    public float cosd(int degree) {
        return (float) Math.cos(Math.toDegrees(degree));
    }

    public float tan(float radian) {
        return (float) Math.tan(radian);
    }

    public float tand(int degree) {
        return (float) Math.tan(Math.toRadians(degree));
    }

    public long square2(long x) {
        return x * x;
    }

    public double square2(double x) {
        return x * x;
    }

    public long square3(long x) {
        return x * x * x;
    }

    public double square3(double x) {
        return x * x * x;
    }

    public double degree2Radian(int degree) {
        return Math.toRadians(degree);
    }

    public int radian2Degree(double radian) {
        return (int) Math.toDegrees(radian);
    }
}
