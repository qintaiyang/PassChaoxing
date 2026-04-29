package com.chaoxing.mobile.push.p245po;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class AppAlertData implements Parcelable {
    public static final Parcelable.Creator<AppAlertData> CREATOR = new C20726a();

    /* renamed from: id */
    private String f76129id;
    private int toolbarType;
    private String url;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.push.po.AppAlertData$a */
    public class C20726a implements Parcelable.Creator<AppAlertData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AppAlertData createFromParcel(Parcel source) {
            return new AppAlertData(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public AppAlertData[] newArray(int size) {
            return new AppAlertData[size];
        }
    }

    public AppAlertData() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AppAlertData(Parcel in2) {
        this.f76129id = in2.readString();
        this.url = in2.readString();
        this.toolbarType = in2.readInt();
    }

    public String getId() {
        return this.f76129id;
    }

    public int getToolbarType() {
        return this.toolbarType;
    }

    public String getUrl() {
        return this.url;
    }

    public void setId(String id2) {
        this.f76129id = id2;
    }

    public void setToolbarType(int toolbarType) {
        this.toolbarType = toolbarType;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeString(this.f76129id);
        dest.writeString(this.url);
        dest.writeInt(this.toolbarType);
    }
}
