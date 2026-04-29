package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class WiFiListBean implements Parcelable {
    public static final Parcelable.Creator<WiFiListBean> CREATOR = new C19981a();
    private List<WiFiBean> wifiList;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.WiFiListBean$a */
    public class C19981a implements Parcelable.Creator<WiFiListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WiFiListBean createFromParcel(Parcel in2) {
            return new WiFiListBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WiFiListBean[] newArray(int size) {
            return new WiFiListBean[size];
        }
    }

    public WiFiListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public WiFiListBean(Parcel in2) {
        this.wifiList = in2.createTypedArrayList(WiFiBean.CREATOR);
    }

    public List<WiFiBean> getWifiList() {
        return this.wifiList;
    }

    public void setWifiList(List<WiFiBean> wifiList) {
        this.wifiList = wifiList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.wifiList);
    }
}
