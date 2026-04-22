package 装饰者模式;

import com.xy.装饰者模式.Doc2003;

public class DocAdapter extends Doc2003 {

    private 装饰者模式.Doc2007 doc2007;

    public DocAdapter(装饰者模式.Doc2007 doc2007){
        this.doc2007 = doc2007;
    }

    @Override
    public void show() {
        System.out.println("适配器：这里省略了适配到2007的一堆适配逻辑...");
        doc2007.show();
    }
}
