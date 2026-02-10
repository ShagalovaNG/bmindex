public class Main {
    public static void main(String[] args) {
        BmiService service = new BmiService();
        int bodyMassIndex = service.calculate(1.87, 98);
        System.out.println(bodyMassIndex);
    }
}