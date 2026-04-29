package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ClientInfoBean implements Parcelable {
    public static final Parcelable.Creator<ClientInfoBean> CREATOR = new C8573a();
    private int apiVersion;
    private String clientVersion;
    private String device;

    /* renamed from: id */
    private String f28151id;
    private String insertTime;
    private String puid;
    private String updateTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.ClientInfoBean$a */
    public class C8573a implements Parcelable.Creator<ClientInfoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public ClientInfoBean createFromParcel(Parcel in2) {
            return new ClientInfoBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ClientInfoBean[] newArray(int size) {
            return new ClientInfoBean[size];
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getApiVersion() {
        return this.apiVersion;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    public String getDevice() {
        return this.device;
    }

    public String getId() {
        return this.f28151id;
    }

    public String getInsertTime() {
        return this.insertTime;
    }

    public String getPuid() {
        return this.puid;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setApiVersion(int apiVersion) {
        this.apiVersion = apiVersion;
    }

    public void setClientVersion(String clientVersion) {
        this.clientVersion = clientVersion;
    }

    public void setDevice(String device) {
        this.device = device;
    }

    public void setId(String id2) {
        this.f28151id = id2;
    }

    public void setInsertTime(String insertTime) {
        this.insertTime = insertTime;
    }

    public void setPuid(String puid) {
        this.puid = puid;
    }

    public void setUpdateTime(String updateTime) {
        this.updateTime = updateTime;
    }

    public String toString() {
        return "ClientInfoBean{apiVersion=" + this.apiVersion + ", clientVersion='" + this.clientVersion + "', device='" + this.device + "', id='" + this.f28151id + "', insertTime='" + this.insertTime + "', puid='" + this.puid + "', updateTime='" + this.updateTime + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeInt(this.apiVersion);
        dest.writeString(this.clientVersion);
        dest.writeString(this.device);
        dest.writeString(this.f28151id);
        dest.writeString(this.insertTime);
        dest.writeString(this.puid);
        dest.writeString(this.updateTime);
    }

    public ClientInfoBean(Parcel in2) {
        this.apiVersion = in2.readInt();
        this.clientVersion = in2.readString();
        this.device = in2.readString();
        this.f28151id = in2.readString();
        this.insertTime = in2.readString();
        this.puid = in2.readString();
        this.updateTime = in2.readString();
    }
}
