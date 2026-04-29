package com.chaoxing.mobile.attention.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Creater implements Parcelable {
    public static final Parcelable.Creator<Creater> CREATOR = new C8473a();
    private int uid;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attention.model.Creater$a */
    public class C8473a implements Parcelable.Creator<Creater> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Creater createFromParcel(Parcel parcel) {
            return new Creater(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Creater[] newArray(int i11) {
            return new Creater[i11];
        }
    }

    public Creater() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Creater(Parcel source) {
        this.uid = source.readInt();
        this.uname = source.readString();
    }

    public int getUid() {
        return this.uid;
    }

    public String getUname() {
        return this.uname;
    }

    public void setUid(int uid) {
        this.uid = uid;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i11) {
        dest.writeInt(this.uid);
        dest.writeString(this.uname);
    }
}
