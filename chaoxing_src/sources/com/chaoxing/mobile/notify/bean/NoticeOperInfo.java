package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticeOperInfo implements Parcelable {
    public static final Parcelable.Creator<NoticeOperInfo> CREATOR = new C19035a();
    private long foldId;
    private int foldTag;
    private int folderId;

    /* renamed from: id */
    private int f69650id;
    private String idCode;
    private long insert_time;
    private int isread;
    private int redDot;
    private int sendTag;
    private int status;

    /* renamed from: top, reason: collision with root package name */
    private int f152691top;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticeOperInfo$a */
    public class C19035a implements Parcelable.Creator<NoticeOperInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticeOperInfo createFromParcel(Parcel source) {
            return new NoticeOperInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticeOperInfo[] newArray(int size) {
            return new NoticeOperInfo[size];
        }
    }

    public NoticeOperInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticeOperInfo(Parcel in2) {
        this.f69650id = in2.readInt();
        this.status = in2.readInt();
        this.insert_time = in2.readLong();
        this.idCode = in2.readString();
        this.f152691top = in2.readInt();
        this.isread = in2.readInt();
        this.folderId = in2.readInt();
        this.sendTag = in2.readInt();
        this.redDot = in2.readInt();
        this.foldId = in2.readLong();
        this.foldTag = in2.readInt();
    }

    public long getFoldId() {
        return this.foldId;
    }

    public int getFoldTag() {
        return this.foldTag;
    }

    public int getFolderId() {
        return this.folderId;
    }

    public int getId() {
        return this.f69650id;
    }

    public String getIdCode() {
        return this.idCode;
    }

    public long getInsert_time() {
        return this.insert_time;
    }

    public int getIsread() {
        return this.isread;
    }

    public int getRedDot() {
        return this.redDot;
    }

    public int getSendTag() {
        return this.sendTag;
    }

    public int getStatus() {
        return this.status;
    }

    public int getTop() {
        return this.f152691top;
    }

    public void setFoldId(long foldId) {
        this.foldId = foldId;
    }

    public void setFoldTag(int foldTag) {
        this.foldTag = foldTag;
    }

    public void setFolderId(int folderId) {
        this.folderId = folderId;
    }

    public void setId(int id2) {
        this.f69650id = id2;
    }

    public void setIdCode(String idCode) {
        this.idCode = idCode;
    }

    public void setInsert_time(long insert_time) {
        this.insert_time = insert_time;
    }

    public void setIsread(int isread) {
        this.isread = isread;
    }

    public void setRedDot(int redDot) {
        this.redDot = redDot;
    }

    public void setSendTag(int sendTag) {
        this.sendTag = sendTag;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public void setTop(int top2) {
        this.f152691top = top2;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.f69650id);
        dest.writeInt(this.status);
        dest.writeLong(this.insert_time);
        dest.writeString(this.idCode);
        dest.writeInt(this.f152691top);
        dest.writeInt(this.isread);
        dest.writeInt(this.folderId);
        dest.writeInt(this.sendTag);
        dest.writeInt(this.redDot);
        dest.writeLong(this.foldId);
        dest.writeInt(this.foldTag);
    }
}
