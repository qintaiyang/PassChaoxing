package com.chaoxing.mobile.chat.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.chat.widget.C10256w;
import p1101xw.InterfaceC41491c;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DeviceInfo implements Parcelable {
    public static final Parcelable.Creator<DeviceInfo> CREATOR = new C8578a();

    @InterfaceC41491c("appName")
    public String appName;

    @InterfaceC41491c("appid")
    public int appid;

    @InterfaceC41491c("deviceId")
    public String deviceId;

    @InterfaceC41491c(C10256w.f34820B)
    public String deviceName;

    /* renamed from: ip */
    @InterfaceC41491c(IjkMediaPlayer.OnNativeInvokeListener.ARG_IP)
    public String f28156ip;

    @InterfaceC41491c("lastActiveTime")
    public long lastActiveTime;

    @InterfaceC41491c("loginNum")
    public int loginNum;

    @InterfaceC41491c("loginTime")
    public long loginTime;

    /* renamed from: os */
    @InterfaceC41491c("os")
    public String f28157os;

    @InterfaceC41491c("product")
    public String product;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.bean.DeviceInfo$a */
    public class C8578a implements Parcelable.Creator<DeviceInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DeviceInfo createFromParcel(Parcel in2) {
            return new DeviceInfo(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DeviceInfo[] newArray(int size) {
            return new DeviceInfo[size];
        }
    }

    public DeviceInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeviceInfo(Parcel in2) {
        this.appid = in2.readInt();
        this.appName = in2.readString();
        this.deviceId = in2.readString();
        this.deviceName = in2.readString();
        this.f28157os = in2.readString();
        this.f28156ip = in2.readString();
        this.loginTime = in2.readLong();
        this.lastActiveTime = in2.readLong();
        this.loginNum = in2.readInt();
        this.product = in2.readString();
    }

    public String toString() {
        return "DeviceInfo{appid=" + this.appid + "appName=" + this.appName + ", deviceId='" + this.deviceId + "', deviceName='" + this.deviceName + "', os='" + this.f28157os + "', ip='" + this.f28156ip + "', loginTime=" + this.loginTime + ", lastActiveTime=" + this.lastActiveTime + ", loginNum=" + this.loginNum + ", product='" + this.product + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.appid);
        parcel.writeString(this.appName);
        parcel.writeString(this.deviceId);
        parcel.writeString(this.deviceName);
        parcel.writeString(this.f28157os);
        parcel.writeString(this.f28156ip);
        parcel.writeLong(this.loginTime);
        parcel.writeLong(this.lastActiveTime);
        parcel.writeInt(this.loginNum);
        parcel.writeString(this.product);
    }
}
