package 模板模式;

public class Test {
    public static void main(String[] args) {
        CaffeineBeverage caffeineBeverage = new Coffee();
        caffeineBeverage.prepareRecipe();

        System.out.println("============================");
        caffeineBeverage = new Tea();
        caffeineBeverage.prepareRecipe();
    }
}
