package com.chaoxing.document;

import java.io.Serializable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BookNote implements Serializable {
    private int bContentId;
    private int bOffset;
    private String bookId;
    private int color;
    private long date;
    private int eContentId;
    private int eOffset;
    private int fileId;
    private String note;
    private int pageNo;
    private long time;
    private int type;

    public String getBookId() {
        return this.bookId;
    }

    public int getColor() {
        return this.color;
    }

    public long getDate() {
        return this.date;
    }

    public int getFileId() {
        return this.fileId;
    }

    public String getNote() {
        return this.note;
    }

    public int getPageNo() {
        return this.pageNo;
    }

    public long getTime() {
        return this.time;
    }

    public int getType() {
        return this.type;
    }

    public int getbContentId() {
        return this.bContentId;
    }

    public int getbOffset() {
        return this.bOffset;
    }

    public int geteContentId() {
        return this.eContentId;
    }

    public int geteOffset() {
        return this.eOffset;
    }

    public void setBookId(String bookId) {
        this.bookId = bookId;
    }

    public void setColor(int color) {
        this.color = color;
    }

    public void setDate(long date) {
        this.date = date;
    }

    public void setFileId(int fileId) {
        this.fileId = fileId;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public void setTime(long time) {
        this.time = time;
    }

    public void setType(int type) {
        this.type = type;
    }

    public void setbContentId(int bContentId) {
        this.bContentId = bContentId;
    }

    public void setbOffset(int bOffset) {
        this.bOffset = bOffset;
    }

    public void seteContentId(int eContentId) {
        this.eContentId = eContentId;
    }

    public void seteOffset(int eOffset) {
        this.eOffset = eOffset;
    }
}
