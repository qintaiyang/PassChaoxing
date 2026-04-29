package com.chaoxing.mobile.group;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicNote implements Parcelable {
    public static final Parcelable.Creator<DynamicNote> CREATOR = new C13503a();
    private String cid;
    private String content;
    private int createrId;
    private String createrName;
    private List<String> imgs;
    private String notebookCid;
    private int notebookId;
    private String notebookName;
    private int openedState;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.DynamicNote$a */
    public class C13503a implements Parcelable.Creator<DynamicNote> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DynamicNote createFromParcel(Parcel in2) {
            return new DynamicNote(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DynamicNote[] newArray(int size) {
            return new DynamicNote[size];
        }
    }

    public DynamicNote() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DynamicNote(Parcel in2) {
        this.createrId = in2.readInt();
        this.createrName = in2.readString();
        this.cid = in2.readString();
        this.title = in2.readString();
        this.content = in2.readString();
        this.imgs = in2.createStringArrayList();
        this.notebookCid = in2.readString();
        this.notebookId = in2.readInt();
        this.notebookName = in2.readString();
        this.openedState = in2.readInt();
    }

    public String getCid() {
        return this.cid;
    }

    public String getContent() {
        return this.content;
    }

    public int getCreaterId() {
        return this.createrId;
    }

    public String getCreaterName() {
        return this.createrName;
    }

    public List<String> getImgs() {
        return this.imgs;
    }

    public String getNotebookCid() {
        return this.notebookCid;
    }

    public int getNotebookId() {
        return this.notebookId;
    }

    public String getNotebookName() {
        return this.notebookName;
    }

    public int getOpenedState() {
        return this.openedState;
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

    public void setCreaterId(int createrId) {
        this.createrId = createrId;
    }

    public void setCreaterName(String createrName) {
        this.createrName = createrName;
    }

    public void setImgs(List<String> imgs) {
        this.imgs = imgs;
    }

    public void setNotebookCid(String notebookCid) {
        this.notebookCid = notebookCid;
    }

    public void setNotebookId(int notebookId) {
        this.notebookId = notebookId;
    }

    public void setNotebookName(String notebookName) {
        this.notebookName = notebookName;
    }

    public void setOpenedState(int openedState) {
        this.openedState = openedState;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.createrId);
        parcel.writeString(this.createrName);
        parcel.writeString(this.cid);
        parcel.writeString(this.title);
        parcel.writeString(this.content);
        parcel.writeStringList(this.imgs);
        parcel.writeString(this.notebookCid);
        parcel.writeInt(this.notebookId);
        parcel.writeString(this.notebookName);
        parcel.writeInt(this.openedState);
    }
}
