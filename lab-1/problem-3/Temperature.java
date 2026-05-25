public class Temperature {
    private double temperature; 
    private char scale;         

    public Temperature() {
        this.temperature = 0;
        this.scale = 'C';
    }

    public Temperature(double temperature) {
        this.temperature = temperature;
        this.scale = 'C';
    }

    public Temperature(char scale) {
        this.temperature = 0;
        this.scale = scale;
    }

    public Temperature(double temperature, char scale) {
        this.temperature = temperature;
        this.scale = scale;
    }

    public double getTemperatureC() {
        if (scale == 'C' || scale == 'c') {
            return temperature;
        } else { 
            return (temperature - 32) * 5 / 9;
        }
    }

    public double getTemperatureF() {
        if (scale == 'F' || scale == 'f') {
            return temperature;
        } else { 
            return (temperature * 9 / 5) + 32;
        }
    }

    public char getScale() {
        return scale;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void setScale(char scale) {
        this.scale = scale;
    }

    public void setTemperatureAndScale(double temperature, char scale) {
        this.temperature = temperature;
        this.scale = scale;
    }

    @Override
    public String toString() {
        return "Temperature: " + temperature + " " + scale;
    }

    public static void main(String[] args) {
        Temperature t1 = new Temperature();
        Temperature t2 = new Temperature(100);
        Temperature t3 = new Temperature('F');
        Temperature t4 = new Temperature(212, 'F');

        System.out.println("t1: " + t1 + " | C: " + t1.getTemperatureC() + " | F: " + t1.getTemperatureF());
        System.out.println("t2: " + t2 + " | C: " + t2.getTemperatureC() + " | F: " + t2.getTemperatureF());
        System.out.println("t3: " + t3 + " | C: " + t3.getTemperatureC() + " | F: " + t3.getTemperatureF());
        System.out.println("t4: " + t4 + " | C: " + t4.getTemperatureC() + " | F: " + t4.getTemperatureF());
    }
}