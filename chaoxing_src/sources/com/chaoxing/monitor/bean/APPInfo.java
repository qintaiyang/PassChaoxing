package com.chaoxing.monitor.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class APPInfo implements Parcelable {
    public static final Parcelable.Creator<APPInfo> CREATOR = new C23425a();
    public String appVersion;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.monitor.bean.APPInfo$a */
    public class C23425a implements Parcelable.Creator<APPInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public APPInfo createFromParcel(Parcel source) {
            return new APPInfo(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public APPInfo[] newArray(int size) {
            return new APPInfo[size];
        }
    }

    public APPInfo(String appVersion) {
        this.appVersion = appVersion;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAppVersion() {
        return this.appVersion;
    }

    public void setAppVersion(String appVersion) {
        this.appVersion = appVersion;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.appVersion);
    }

    public APPInfo() {
    }

    public void readFromParcel(Parcel source) {
        this.appVersion = source.readString();
    }

    public APPInfo(Parcel in2) {
        this.appVersion = in2.readString();
    }
}
