import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author jxy
 * @date 2021/7/16
 * @Description
 */
public class 字母转大小写 {

    public static String changUpper(String str){
        String[] split = str.split(",");
        List<String> list = Arrays.asList(split);
        list = list.stream().map(s->s.toUpperCase()).collect(Collectors.toList());
        String upperStr = list.stream().collect(Collectors.joining(","));
        return upperStr;
    }

    public static void main(String[] args) {
        String s = changUpper("aa_bb,cc_d,d_d_e,ff_gg_d");
        System.out.println(s);
    }
}
