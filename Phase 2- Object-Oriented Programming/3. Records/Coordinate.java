public record Coordinate(double latitude, double longitude) {
    public Coordinate {
    if (latitude < -90 || latitude > 90) {
        throw new IllegalArgumentException("Latitude must be between -90 and 90 degrees.");
    }
    if (longitude < -180 || longitude > 180) {
        throw new IllegalArgumentException("Longitude must be between -180 and 180 degrees.");
    }}
    public double distanceTo(Coordinate other){
        double latDiff = this.latitude-other.latitude;
        double lonDiff = this.longitude-other.longitude;
        return Math.sqrt(latDiff * latDiff + lonDiff * lonDiff);
    }
    public String toGpsString(){
        return String.format("Latitude: %.6f, Longitude: %.6f", latitude, longitude);
    }
    public static void main(String[] args) {
        Coordinate NYC = new Coordinate(40.7128, -74.0060); 
        Coordinate LA = new Coordinate(34.0522, -118.2437); 

        System.out.println(NYC.toGpsString());
        System.out.println(LA.toGpsString());
        System.out.println("Distance between coordinates: " + NYC.distanceTo(LA));
    }
}