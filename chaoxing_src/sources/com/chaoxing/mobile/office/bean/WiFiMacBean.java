package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiMacBean implements Parcelable {
    public static final Parcelable.Creator<WiFiMacBean> CREATOR = new C19982a();
    private String mac;
    private String wifi;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.WiFiMacBean$a */
    public class C19982a implements Parcelable.Creator<WiFiMacBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WiFiMacBean createFromParcel(Parcel in2) {
            return new WiFiMacBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiMacBean[] newArray(int size) {
            return new WiFiMacBean[size];
        }
    }

    public WiFiMacBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WiFiMacBean(Parcel in2) {
        this.wifi = in2.readString();
        this.mac = in2.readString();
    }

    public String getMac() {
        return this.mac;
    }

    public String getWifi() {
        return this.wifi;
    }

    public String getWifiMacAddressString() {
        return (C26117w.m106865q(this.mac) || !this.mac.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) ? (C26117w.m106865q(this.mac) || !this.mac.contains(Constants.COLON_SEPARATOR)) ? this.mac : this.mac.replaceAll(Constants.COLON_SEPARATOR, "") : this.mac.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
    }

    public void setMac(String mac) {
        this.mac = mac;
    }

    public void setWifi(String wifi) {
        this.wifi = wifi;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.wifi);
        parcel.writeString(this.mac);
    }
}
