package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgHref implements Parcelable {
    public static final Parcelable.Creator<MsgHref> CREATOR = new C8598a();
    private String href;
    private String key;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.MsgHref$a */
    public class C8598a implements Parcelable.Creator<MsgHref> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsgHref createFromParcel(Parcel source) {
            return new MsgHref(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsgHref[] newArray(int size) {
            return new MsgHref[size];
        }
    }

    public MsgHref() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public MsgHref(Parcel in2) {
        this.href = in2.readString();
        this.key = in2.readString();
        this.type = in2.readInt();
    }

    public String getHref() {
        return this.href;
    }

    public String getKey() {
        return this.key;
    }

    public int getType() {
        return this.type;
    }

    public void setHref(String pHref) {
        this.href = pHref;
    }

    public void setKey(String pKey) {
        this.key = pKey;
    }

    public void setType(int pType) {
        this.type = pType;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.href);
        dest.writeString(this.key);
        dest.writeInt(this.type);
    }

    public void readFromParcel(Parcel source) {
        this.href = source.readString();
        this.key = source.readString();
        this.type = source.readInt();
    }
}
