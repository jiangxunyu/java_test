import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

/**
 * @author jxy
 * @date 2021/6/15
 * @Description
 */
public class 下划线转大写 {
    public static void main(String[] args) {
        String s = "policy_no_ha_ti\n" +
                "insurance_code_num\n" +
                "receipt_title_n_bb_c\n" +
                "receipt_type_ehe\n" +
                "receipt_kind_kk_ll_ii";
        下划线转大写 x = new 下划线转大写();
        List list = x.change(s);
        list.forEach(x1-> System.out.println(x1));
    }
    public List change(String str){
        String[] s = str.split("\n");
        Stream<String> stream = Arrays.stream(s);
        ArrayList<String> list = new ArrayList<>();
        stream.forEach(s1 -> chang_(list,s1));
        return list;
    }
    public void chang_(List list, String str){
        String str1 = str;
        StringBuilder builder = new StringBuilder(str);
        ArrayList<Integer> list1 = new ArrayList<>();
        int a = str.indexOf("_");//*第一个出现的索引位置
        while (a != -1) {
            list1.add(a);
            a = str.indexOf("_", a + 1);//*从这个索引往后开始第一个出现的位置
        }
        list1.stream().forEach(x -> {
            String s = String.valueOf(str1.charAt(x + 1)).toUpperCase();
            builder.replace(x+1,x+2,s);
        });
        str = builder.toString().replace("_","");
        list.add(str);
    }
}
