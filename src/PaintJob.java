public class PaintJob {
    public static void main(String[] args) {
        System.out.println(getBucketCount(-3.4, 2.1, 1.5, 2)); // -1
        System.out.println(getBucketCount(3.4, 2.1, 1.5, 2)); // 3
        System.out.println(getBucketCount(2.75, 3.25, 2.5, 1 )); // 3
    }
    public static int getBucketCount(double width, double height, double areaPerBucket, int extraBuckets)
    {
        if (width <= 0 || height <= 0 || areaPerBucket <= 0 || extraBuckets < 0) return -1;

        double areaToPaint = width * height;
        double coveredByExtras = extraBuckets * areaPerBucket;
        double remainingArea = Math.max(0.0, areaToPaint - coveredByExtras);
        return (int) Math.ceil(remainingArea / areaPerBucket);

    }

    public static int getBucketCount(double width,double height, double areaPerBucket)
    {
        return (int) getBucketCount(width, height, areaPerBucket, 0);
    }

    public static int getBucketCount(double area, double areaPerBucket){
        if (area <= 0 || areaPerBucket <= 0) return -1 ;
        return (int) Math.ceil(area / areaPerBucket);
    }
}
