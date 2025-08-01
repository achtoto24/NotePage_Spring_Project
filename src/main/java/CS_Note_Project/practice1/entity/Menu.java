package CS_Note_Project.practice1.entity;

public class Menu {

    private int idx;
    private String memID;
    private String keyword;
    private String def;
    private String content;
    private String indate;

    public Menu() {}

    public Menu(int idx, String memID, String keyword, String def, String content, String indate) {
        this.idx = idx;
        this.memID = memID;
        this.keyword = keyword;
        this.def = def;
        this.content = content;
        this.indate = indate;
    }

    public String getMemID() {
        return memID;
    }

    public void setMemID(String memID) {
        this.memID = memID;
    }

    public int getIdx() {
        return idx;
    }

    public void setIdx(int idx) {
        this.idx = idx;
    }

    public String getKeyword() {
        return keyword;
    }

    public void setKeyword(String keyword) {
        this.keyword = keyword;
    }

    public String getDef() {
        return def;
    }

    public void setDef(String def) {
        this.def = def;
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getIndate() {
        return indate;
    }

    public void setIndate(String indate) {
        this.indate = indate;
    }

}
