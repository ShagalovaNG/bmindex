public class BmiService {
    public int calculate(double heightInMetre, double weightInKilogram) {
        double index = weightInKilogram / (heightInMetre * heightInMetre);
        int bmi = (int) index;
        return bmi;
    }
}
