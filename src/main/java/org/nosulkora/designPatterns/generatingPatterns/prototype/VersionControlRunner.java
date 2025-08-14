package org.nosulkora.designPatterns.generatingPatterns.prototype;

public class VersionControlRunner {
    public static void main(String[] args) {
        Article master = new Article(1, "End of war?", "Alaskan BBQ Negotiations");

        System.out.println(master);

        ArticleFactory factory = new ArticleFactory(master);
        Article cloneMaster = factory.cloneArticle();
        System.out.println(cloneMaster);
    }
}
