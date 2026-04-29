package com.chaoxing.mobile.push.p245po;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AppAlert implements Parcelable {
    public static final Parcelable.Creator<AppAlert> CREATOR = new C20725a();
    private AppAlertInfo alert;
    private AppAlertData data;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.po.AppAlert$a */
    public class C20725a implements Parcelable.Creator<AppAlert> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppAlert createFromParcel(Parcel source) {
            return new AppAlert(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppAlert[] newArray(int size) {
            return new AppAlert[size];
        }
    }

    public AppAlert() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AppAlert(Parcel in2) {
        this.alert = (AppAlertInfo) in2.readParcelable(AppAlertInfo.class.getClassLoader());
        this.data = (AppAlertData) in2.readParcelable(AppAlertData.class.getClassLoader());
        this.type = in2.readInt();
    }

    public AppAlertInfo getAlert() {
        return this.alert;
    }

    public AppAlertData getData() {
        return this.data;
    }

    public int getType() {
        return this.type;
    }

    public void setAlert(AppAlertInfo alert) {
        this.alert = alert;
    }

    public void setData(AppAlertData data) {
        this.data = data;
    }

    public void setType(int type) {
        this.type = type;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.alert, flags);
        dest.writeParcelable(this.data, flags);
        dest.writeInt(this.type);
    }
}
