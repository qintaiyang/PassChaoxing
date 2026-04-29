package com.chaoxing.mobile.notify.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoticePraiseOperInfo implements Parcelable {
    public static final Parcelable.Creator<NoticePraiseOperInfo> CREATOR = new C19037a();
    private long insert_time;
    private String isPraise;
    private int noticeId;
    private long replyId;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.bean.NoticePraiseOperInfo$a */
    public class C19037a implements Parcelable.Creator<NoticePraiseOperInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public NoticePraiseOperInfo createFromParcel(Parcel source) {
            return new NoticePraiseOperInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public NoticePraiseOperInfo[] newArray(int size) {
            return new NoticePraiseOperInfo[size];
        }
    }

    public NoticePraiseOperInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public NoticePraiseOperInfo(Parcel in2) {
        this.insert_time = in2.readLong();
        this.type = in2.readInt();
        this.noticeId = in2.readInt();
        this.replyId = in2.readLong();
        this.isPraise = in2.readString();
    }

    public long getInsert_time() {
        return this.insert_time;
    }

    public String getIsPraise() {
        return this.isPraise;
    }

    public int getNoticeId() {
        return this.noticeId;
    }

    public long getReplyId() {
        return this.replyId;
    }

    public int getType() {
        return this.type;
    }

    public void setInsert_time(long insert_time) {
        this.insert_time = insert_time;
    }

    public void setIsPraise(String isPraise) {
        this.isPraise = isPraise;
    }

    public void setNoticeId(int noticeId) {
        this.noticeId = noticeId;
    }

    public void setReplyId(long replyId) {
        this.replyId = replyId;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(this.insert_time);
        dest.writeInt(this.type);
        dest.writeInt(this.noticeId);
        dest.writeLong(this.replyId);
        dest.writeString(this.isPraise);
    }
}
