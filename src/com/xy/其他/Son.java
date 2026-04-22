public class Son extends Parent{

    @Override
    String override(String a){
        return a;
    }

    String override(Integer a){
        System.out.println("1");
        return "a";
    };
}
