package org.nosulkora.designPatterns.generatingPatterns.prototype;

public class Article implements Copyable{
    private  int id;
    private String articleName;
    private String articlePreview;

    public Article(int id, String articleName, String articlePreview) {
        this.id = id;
        this.articleName = articleName;
        this.articlePreview = articlePreview;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getArticleName() {
        return articleName;
    }

    public void setArticleName(String articleName) {
        this.articleName = articleName;
    }

    public String getArticlePreview() {
        return articlePreview;
    }

    public void setArticlePreview(String articlePreview) {
        this.articlePreview = articlePreview;
    }

    @Override
    public Object copy() {
        Article article = new Article(id, articleName, articlePreview);
        return article;
    }

    @Override
    public String toString() {
        return "Article{" +
                "id=" + id +
                ", articleName='" + articleName + '\'' +
                ", articlePreview='" + articlePreview + '\'' +
                '}';
    }
}
