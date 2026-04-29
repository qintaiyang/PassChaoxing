package com.chaoxing.mobile.fanya.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class Config implements Parcelable {
    public static final Parcelable.Creator<Config> CREATOR = new C12283a();
    private int index;
    private String key;
    private String title;
    private int value;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.model.Config$a */
    public class C12283a implements Parcelable.Creator<Config> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Config createFromParcel(Parcel source) {
            return new Config(source);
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
        this.title = in2.readString();
        this.value = in2.readInt();
        this.key = in2.readString();
        this.index = in2.readInt();
    }

    public int getIndex() {
        return this.index;
    }

    public String getKey() {
        return this.key;
    }

    public String getTitle() {
        return this.title;
    }

    public int getValue() {
        return this.value;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public void setKey(String key) {
        this.key = key;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setValue(int value) {
        this.value = value;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeInt(this.value);
        dest.writeString(this.key);
        dest.writeInt(this.index);
    }
}
