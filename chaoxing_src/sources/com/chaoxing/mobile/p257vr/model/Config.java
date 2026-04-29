package com.chaoxing.mobile.p257vr.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class Config implements Parcelable {
    public static final Parcelable.Creator<Config> CREATOR = new C22836a();

    /* renamed from: id */
    private int f84341id;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.vr.model.Config$a */
    public class C22836a implements Parcelable.Creator<Config> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Config createFromParcel(Parcel in2) {
            return new Config(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Config[] newArray(int size) {
            return new Config[size];
        }
    }

    public Config() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Config(Parcel in2) {
        this.url = in2.readString();
        this.f84341id = in2.readInt();
    }

    public int getId() {
        return this.f84341id;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(int id2) {
        this.f84341id = id2;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.url);
        dest.writeInt(this.f84341id);
    }
}
