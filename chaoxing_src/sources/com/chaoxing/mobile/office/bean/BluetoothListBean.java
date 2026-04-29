package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BluetoothListBean implements Parcelable {
    public static final Parcelable.Creator<BluetoothListBean> CREATOR = new C19937a();
    private List<BluetoothInfoBean> list;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.BluetoothListBean$a */
    public class C19937a implements Parcelable.Creator<BluetoothListBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothListBean createFromParcel(Parcel in2) {
            return new BluetoothListBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothListBean[] newArray(int size) {
            return new BluetoothListBean[size];
        }
    }

    public BluetoothListBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothListBean(Parcel in2) {
        this.list = in2.createTypedArrayList(BluetoothInfoBean.CREATOR);
    }

    public List<BluetoothInfoBean> getList() {
        return this.list;
    }

    public void setList(List<BluetoothInfoBean> list) {
        this.list = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeTypedList(this.list);
    }
}
