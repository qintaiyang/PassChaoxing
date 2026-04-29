package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Note implements Parcelable {
    public static final Parcelable.Creator<Note> CREATOR = new C8476a();
    private String cid;
    private String content;
    private long createTime;
    private Creater creater;
    private String notebookCid;
    private int notebookId;
    private int rootId;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.Note$a */
    public class C8476a implements Parcelable.Creator<Note> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Note createFromParcel(Parcel in2) {
            return new Note(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Note[] newArray(int size) {
            return new Note[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public long getCreateTime() {
        return this.createTime;
    }

    public Creater getCreater() {
        return this.creater;
    }

    public String getNotebookCid() {
        return this.notebookCid;
    }

    public int getNotebookId() {
        return this.notebookId;
    }

    public int getRootId() {
        return this.rootId;
    }

    public String getTitle() {
        return this.title;
    }

    public void setCid(String cid) {
        this.cid = cid;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreateTime(long createTime) {
        this.createTime = createTime;
    }

    public void setCreater(Creater creater) {
        this.creater = creater;
    }

    public void setNotebookCid(String notebookCid) {
        this.notebookCid = notebookCid;
    }

    public void setNotebookId(int notebookId) {
        this.notebookId = notebookId;
    }

    public void setRootId(int rootId) {
        this.rootId = rootId;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.cid);
        dest.writeString(this.content);
        dest.writeLong(this.createTime);
        dest.writeString(this.notebookCid);
        dest.writeInt(this.notebookId);
        dest.writeString(this.title);
        dest.writeInt(this.rootId);
    }

    public Note(Parcel in2) {
        this.cid = in2.readString();
        this.content = in2.readString();
        this.createTime = in2.readLong();
        this.notebookCid = in2.readString();
        this.notebookId = in2.readInt();
        this.title = in2.readString();
        this.rootId = in2.readInt();
    }
}
