package com.chaoxing.mobile.group.zhi.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ReplyCountHeader implements Parcelable {
    public static final Parcelable.Creator<ReplyCountHeader> CREATOR = new C16058a();
    private String replyCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.zhi.bean.ReplyCountHeader$a */
    public class C16058a implements Parcelable.Creator<ReplyCountHeader> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ReplyCountHeader createFromParcel(Parcel source) {
            return new ReplyCountHeader(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ReplyCountHeader[] newArray(int size) {
            return new ReplyCountHeader[size];
        }
    }

    public ReplyCountHeader() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReplyCountHeader(Parcel in2) {
        this.replyCount = in2.readString();
    }

    public String getReplyCount() {
        return this.replyCount;
    }

    public void setReplyCount(String replyCount) {
        this.replyCount = replyCount;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.replyCount);
    }

    public void readFromParcel(Parcel source) {
        this.replyCount = source.readString();
    }
}
