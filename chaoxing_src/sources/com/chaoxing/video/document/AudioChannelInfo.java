package com.chaoxing.video.document;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AudioChannelInfo implements Serializable {
    private static final long serialVersionUID = 1;
    private String author;
    private String cataid;
    private String describe;
    private String dxid;
    private String inserttime;
    private int itemCount;
    private String jsonStr;
    private String name;

    public String getAuthor() {
        return this.author;
    }

    public String getCataid() {
        return this.cataid;
    }

    public String getDescribe() {
        return this.describe;
    }

    public String getDxid() {
        return this.dxid;
    }

    public String getInserttime() {
        return this.inserttime;
    }

    public int getItemCount() {
        return this.itemCount;
    }

    public String getJsonStr() {
        return this.jsonStr;
    }

    public String getName() {
        return this.name;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void setCataid(String cataid) {
        this.cataid = cataid;
    }

    public void setDescribe(String describe) {
        this.describe = describe;
    }

    public void setDxid(String dxid) {
        this.dxid = dxid;
    }

    public void setInserttime(String inserttime) {
        this.inserttime = inserttime;
    }

    public void setItemCount(int itemCount) {
        this.itemCount = itemCount;
    }

    public void setJsonStr(String jsonStr) {
        this.jsonStr = jsonStr;
    }

    public void setName(String name) {
        this.name = name;
    }
}
