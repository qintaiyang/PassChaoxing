package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Proportion implements Parcelable {
    public static final Parcelable.Creator<Proportion> CREATOR = new C12295a();
    private String key;
    private String value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.Proportion$a */
    public class C12295a implements Parcelable.Creator<Proportion> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Proportion createFromParcel(Parcel source) {
            return new Proportion(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Proportion[] newArray(int size) {
            return new Proportion[size];
        }
    }

    public Proportion() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Proportion(Parcel in2) {
        this.value = in2.readString();
        this.key = in2.readString();
    }

    public String getKey() {
        return this.key;
    }

    public String getValue() {
        return this.value;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setValue(String value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.value);
        dest.writeString(this.key);
    }
}
