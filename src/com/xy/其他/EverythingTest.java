import java.io.File;
import java.util.Scanner;

/**
 * @author jxy
 * @date 2021/8/16
 * @Description
 */
public class EverythingTest {
    public static void main(String[] args) {
        System.out.println("*********************");
        System.out.println("Welcome To Everything");
        System.out.println("*********************");

        System.out.println("请输入要查找的文件名：");
        Scanner scanner = new Scanner(System.in);
        String fileName = scanner.next();

        System.out.println("文件名称\t文件路径\t文件大小\t文件最后修改时间");
        File[] files = File.listRoots();//系统盘
        for (File file : files) {
            find(file,fileName);
        }
        System.out.println("查找完成");

    }

    private static void find(File file, String fileName) {
        if (file!=null){
            if (file.isDirectory()){
                File[] files = file.listFiles();
                if (files!=null){
                    for (File file1 : files) {
                        if (file1.isDirectory()){
                            find(file1,fileName);
                        }else {
                            if (file1.getName().contains(fileName)){
                                System.out.println("找到一个文件："+file1.getAbsolutePath());
                            }
                        }
                    }
                }
            }else {
                if (file.getName().contains(fileName)){
                    System.out.println("找到一个文件："+file.getAbsolutePath());
                }
            }
        }
    }


}
