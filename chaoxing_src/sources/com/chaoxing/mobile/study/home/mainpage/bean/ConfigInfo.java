package com.chaoxing.mobile.study.home.mainpage.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ConfigInfo implements Parcelable {
    public static final Parcelable.Creator<ConfigInfo> CREATOR = new C22240a();
    private String position;
    private float ratio;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.bean.ConfigInfo$a */
    public class C22240a implements Parcelable.Creator<ConfigInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ConfigInfo createFromParcel(Parcel in2) {
            return new ConfigInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ConfigInfo[] newArray(int size) {
            return new ConfigInfo[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getPosition() {
        return this.position;
    }

    public float getRatio() {
        return this.ratio;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setRatio(float ratio) {
        this.ratio = ratio;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.position);
        dest.writeFloat(this.ratio);
    }

    public ConfigInfo(Parcel in2) {
        this.position = "RIGHT";
        this.position = in2.readString();
        this.ratio = in2.readFloat();
    }
}
