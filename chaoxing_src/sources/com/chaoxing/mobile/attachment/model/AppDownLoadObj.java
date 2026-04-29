package com.chaoxing.mobile.attachment.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AppDownLoadObj implements Parcelable {
    public static final int APP_TYPE_DEBUG = 0;
    public static final int APP_TYPE_REL = 1;
    public static final Parcelable.Creator<AppDownLoadObj> CREATOR = new C8298a();
    private String appIcon;
    private String appTitle;
    private int appType;
    private String description;
    private String downloadUrl;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.attachment.model.AppDownLoadObj$a */
    public class C8298a implements Parcelable.Creator<AppDownLoadObj> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppDownLoadObj createFromParcel(Parcel parcel) {
            return new AppDownLoadObj(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppDownLoadObj[] newArray(int i11) {
            return new AppDownLoadObj[i11];
        }
    }

    public AppDownLoadObj() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AppDownLoadObj(Parcel parcel) {
        this.appTitle = parcel.readString();
        this.downloadUrl = parcel.readString();
        this.appIcon = parcel.readString();
        this.appType = parcel.readInt();
        this.description = parcel.readString();
    }

    public String getAppIcon() {
        return this.appIcon;
    }

    public String getAppTitle() {
        return this.appTitle;
    }

    public int getAppType() {
        return this.appType;
    }

    public String getDescription() {
        return this.description;
    }

    public String getDownloadUrl() {
        return this.downloadUrl;
    }

    public void setAppIcon(String str) {
        this.appIcon = str;
    }

    public void setAppTitle(String str) {
        this.appTitle = str;
    }

    public void setAppType(int i11) {
        this.appType = i11;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setDownloadUrl(String str) {
        this.downloadUrl = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.appTitle);
        parcel.writeString(this.downloadUrl);
        parcel.writeString(this.appIcon);
        parcel.writeInt(this.appType);
        parcel.writeString(this.description);
    }
}
