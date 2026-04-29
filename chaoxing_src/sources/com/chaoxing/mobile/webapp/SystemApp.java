package com.chaoxing.mobile.webapp;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SystemApp implements Parcelable {
    public static final Parcelable.Creator<SystemApp> CREATOR = new C22871a();
    private AppType appType;
    private int icon;
    private String title;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AppType {
        SYSTEM_APP_OFFICE,
        SYSTEM_APP_EMAIL,
        SYSTEM_APP_CALCULATOR,
        SYSTEM_APP_BROWSER,
        SYSTEM_APP_RECORD,
        SYSTEM_APP_GALLERY,
        SYSTEM_APP_CAMERA,
        SYSTEM_APP_SETTING
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.webapp.SystemApp$a */
    public class C22871a implements Parcelable.Creator<SystemApp> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public SystemApp createFromParcel(Parcel source) {
            return new SystemApp(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public SystemApp[] newArray(int size) {
            return new SystemApp[size];
        }
    }

    public SystemApp(String title, int icon, AppType appType) {
        this.title = title;
        this.icon = icon;
        this.appType = appType;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AppType getAppType() {
        return this.appType;
    }

    public int getIcon() {
        return this.icon;
    }

    public String getTitle() {
        return this.title;
    }

    public void setAppType(AppType appType) {
        this.appType = appType;
    }

    public void setIcon(int icon) {
        this.icon = icon;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.title);
        dest.writeInt(this.icon);
        AppType appType = this.appType;
        dest.writeInt(appType == null ? -1 : appType.ordinal());
    }

    public SystemApp(Parcel in2) {
        this.title = in2.readString();
        this.icon = in2.readInt();
        int i11 = in2.readInt();
        this.appType = i11 == -1 ? null : AppType.values()[i11];
    }
}
