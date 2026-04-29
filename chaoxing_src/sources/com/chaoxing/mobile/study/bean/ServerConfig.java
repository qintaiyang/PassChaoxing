package com.chaoxing.mobile.study.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ServerConfig implements Parcelable {
    public static final Parcelable.Creator<ServerConfig> CREATOR = new C22111a();
    private ServiceAppConfig appconfig;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.bean.ServerConfig$a */
    public class C22111a implements Parcelable.Creator<ServerConfig> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ServerConfig createFromParcel(Parcel source) {
            return new ServerConfig(source);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ServerConfig[] newArray(int size) {
            return new ServerConfig[size];
        }
    }

    public ServerConfig() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ServerConfig(Parcel in2) {
        this.appconfig = (ServiceAppConfig) in2.readParcelable(ServiceAppConfig.class.getClassLoader());
    }

    public ServiceAppConfig getAppconfig() {
        return this.appconfig;
    }

    public void setAppconfig(ServiceAppConfig appconfig) {
        this.appconfig = appconfig;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeParcelable(this.appconfig, flags);
    }
}
