package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Invitation implements Parcelable {
    public static final Parcelable.Creator<Invitation> CREATOR = new C8475a();
    private String content;
    private Creater creater;
    private ReplyTo replyTo;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.Invitation$a */
    public class C8475a implements Parcelable.Creator<Invitation> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Invitation createFromParcel(Parcel parcel) {
            return new Invitation(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Invitation[] newArray(int i11) {
            return new Invitation[i11];
        }
    }

    public Invitation() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Invitation(Parcel source) {
        this.creater = (Creater) source.readParcelable(Creater.class.getClassLoader());
        this.content = source.readString();
    }

    public String getContent() {
        return this.content;
    }

    public Creater getCreater() {
        return this.creater;
    }

    public ReplyTo getReplyTo() {
        return this.replyTo;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public void setCreater(Creater creater) {
        this.creater = creater;
    }

    public void setReplyTo(ReplyTo replyTo) {
        this.replyTo = replyTo;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flag) {
        dest.writeParcelable(this.creater, flag);
        dest.writeString(this.content);
    }
}
