package com.chaoxing.mobile.settings.about.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class VersionInfo implements Parcelable {
    public static final Parcelable.Creator<VersionInfo> CREATOR = new C21974a();
    private ApkInfo apkInfo;
    private ApkInfoPart apkInfo_part;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.settings.about.model.VersionInfo$a */
    public class C21974a implements Parcelable.Creator<VersionInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public VersionInfo createFromParcel(Parcel in2) {
            return new VersionInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public VersionInfo[] newArray(int size) {
            return new VersionInfo[size];
        }
    }

    public VersionInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public VersionInfo(Parcel in2) {
        this.apkInfo_part = (ApkInfoPart) in2.readParcelable(ApkInfoPart.class.getClassLoader());
        this.apkInfo = (ApkInfo) in2.readParcelable(ApkInfo.class.getClassLoader());
    }

    public ApkInfo getApkInfo() {
        return this.apkInfo;
    }

    public ApkInfoPart getApkInfo_part() {
        return this.apkInfo_part;
    }

    public void setApkInfo(ApkInfo apkInfo) {
        this.apkInfo = apkInfo;
    }

    public void setApkInfo_part(ApkInfoPart apkInfo_part) {
        this.apkInfo_part = apkInfo_part;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.apkInfo_part, flags);
        dest.writeParcelable(this.apkInfo, flags);
    }
}
