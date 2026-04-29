package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ReplyTo implements Parcelable {
    public static final Parcelable.Creator<ReplyTo> CREATOR = new C8477a();
    private String content;
    private String pic;
    private int uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.ReplyTo$a */
    public class C8477a implements Parcelable.Creator<ReplyTo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyTo createFromParcel(Parcel in2) {
            return new ReplyTo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyTo[] newArray(int size) {
            return new ReplyTo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getContent() {
        return this.content;
    }

    public String getPic() {
        return this.pic;
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setPic(String pic) {
        this.pic = pic;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.content);
        dest.writeString(this.pic);
        dest.writeInt(this.uid);
        dest.writeString(this.uname);
    }

    public ReplyTo(Parcel in2) {
        this.content = in2.readString();
        this.pic = in2.readString();
        this.uid = in2.readInt();
        this.uname = in2.readString();
    }
}
