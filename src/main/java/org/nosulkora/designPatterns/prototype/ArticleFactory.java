package org.nosulkora.designPatterns.prototype;

public class ArticleFactory {
    Article article;

    public ArticleFactory(Article article) {
        this.article = article;
    }

    public void setArticle(Article article) {
        this.article = article;
    }

    Article cloneArticle() {
        return (Article) article.copy();
    }
}
