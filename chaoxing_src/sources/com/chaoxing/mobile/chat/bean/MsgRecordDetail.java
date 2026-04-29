package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgRecordDetail implements Parcelable, Comparable<MsgRecordDetail> {
    public static final Parcelable.Creator<MsgRecordDetail> CREATOR = new C8601a();
    private String content;
    private String from;

    /* renamed from: id */
    private String f28165id;
    private long lastMsgTime;
    private String name;
    private String pic;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MsgRecordDetail$a */
    public class C8601a implements Parcelable.Creator<MsgRecordDetail> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsgRecordDetail createFromParcel(Parcel in2) {
            return new MsgRecordDetail(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsgRecordDetail[] newArray(int size) {
            return new MsgRecordDetail[size];
        }
    }

    public MsgRecordDetail() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MsgRecordDetail(Parcel in2) {
        this.f28165id = in2.readString();
        this.content = in2.readString();
        this.lastMsgTime = in2.readLong();
        this.name = in2.readString();
        this.pic = in2.readString();
        this.from = in2.readString();
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull MsgRecordDetail detail) {
        long j11 = this.lastMsgTime;
        long j12 = detail.lastMsgTime;
        if (j11 == j12) {
            return 0;
        }
        return j11 < j12 ? 1 : -1;
    }

    public String getContent() {
        return this.content;
    }

    public String getFrom() {
        return this.from;
    }

    public String getId() {
        return this.f28165id;
    }

    public long getLastMsgTime() {
        return this.lastMsgTime;
    }

    public String getName() {
        return this.name;
    }

    public String getPic() {
        return this.pic;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setFrom(String from) {
        this.from = from;
    }

    public void setId(String id2) {
        this.f28165id = id2;
    }

    public void setLastMsgTime(long lastMsgTime) {
        this.lastMsgTime = lastMsgTime;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f28165id);
        dest.writeString(this.content);
        dest.writeLong(this.lastMsgTime);
        dest.writeString(this.name);
        dest.writeString(this.pic);
        dest.writeString(this.from);
    }
}
