package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeFolderOperInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeFolderOperInfo> CREATOR = new C19034a();
    private String folderName;

    /* renamed from: id */
    private int f69649id;
    private long insert_time;
    private int order;
    private int pid;
    private int status;

    /* renamed from: top, reason: collision with root package name */
    private int f152690top;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeFolderOperInfo$a */
    public class C19034a implements Parcelable.Creator<NoticeFolderOperInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeFolderOperInfo createFromParcel(Parcel source) {
            return new NoticeFolderOperInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeFolderOperInfo[] newArray(int size) {
            return new NoticeFolderOperInfo[size];
        }
    }

    public NoticeFolderOperInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeFolderOperInfo(Parcel in2) {
        this.f69649id = in2.readInt();
        this.status = in2.readInt();
        this.insert_time = in2.readLong();
        this.pid = in2.readInt();
        this.folderName = in2.readString();
        this.f152690top = in2.readInt();
        this.order = in2.readInt();
    }

    public String getFolderName() {
        return this.folderName;
    }

    public int getId() {
        return this.f69649id;
    }

    public long getInsert_time() {
        return this.insert_time;
    }

    public int getOrder() {
        return this.order;
    }

    public int getPid() {
        return this.pid;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTop() {
        return this.f152690top;
    }

    public void setFolderName(String folderName) {
        this.folderName = folderName;
    }

    public void setId(int id2) {
        this.f69649id = id2;
    }

    public void setInsert_time(long insert_time) {
        this.insert_time = insert_time;
    }

    public void setOrder(int order) {
        this.order = order;
    }

    public void setPid(int pid) {
        this.pid = pid;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTop(int top2) {
        this.f152690top = top2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f69649id);
        dest.writeInt(this.status);
        dest.writeLong(this.insert_time);
        dest.writeInt(this.pid);
        dest.writeString(this.folderName);
        dest.writeInt(this.f152690top);
        dest.writeInt(this.order);
    }
}
