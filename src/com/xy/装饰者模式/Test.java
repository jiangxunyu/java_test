package com.xy.装饰者模式;

public class Test {
    public static void main(String[] args) {
        Document document = new Document();
        Doc2003 doc2003 = new 装饰者模式.DocAdapter(new 装饰者模式.Doc2007());
        document.view(doc2003);
    }
}
