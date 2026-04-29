package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.fanzhou.util.C26117w;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class BluetoothInfoBean implements Parcelable {
    public static final Parcelable.Creator<BluetoothInfoBean> CREATOR = new C19936a();
    private String bluetoothMac;
    private String bluetoothName;
    private int deptId;

    /* renamed from: id */
    private int f73497id;
    private boolean select;
    private String uname;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.BluetoothInfoBean$a */
    public class C19936a implements Parcelable.Creator<BluetoothInfoBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothInfoBean createFromParcel(Parcel in2) {
            return new BluetoothInfoBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothInfoBean[] newArray(int size) {
            return new BluetoothInfoBean[size];
        }
    }

    public BluetoothInfoBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothInfoBean(Parcel in2) {
        this.bluetoothName = in2.readString();
        this.bluetoothMac = in2.readString();
        this.f73497id = in2.readInt();
        this.deptId = in2.readInt();
        this.select = in2.readByte() != 0;
        this.uname = in2.readString();
    }

    public String getBluetoothMac() {
        return this.bluetoothMac;
    }

    public String getBluetoothMacAddressString() {
        return (C26117w.m106865q(this.bluetoothMac) || !this.bluetoothMac.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) ? (C26117w.m106865q(this.bluetoothMac) || !this.bluetoothMac.contains(Constants.COLON_SEPARATOR)) ? this.bluetoothMac : this.bluetoothMac.replaceAll(Constants.COLON_SEPARATOR, "").toLowerCase() : this.bluetoothMac.replaceAll(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "").toLowerCase();
    }

    public String getBluetoothName() {
        return this.bluetoothName;
    }

    public int getDeptId() {
        return this.deptId;
    }

    public int getId() {
        return this.f73497id;
    }

    public String getUname() {
        return this.uname;
    }

    public boolean isSelect() {
        return this.select;
    }

    public void setBluetoothMac(String bluetoothMac) {
        this.bluetoothMac = bluetoothMac;
    }

    public void setBluetoothName(String bluetoothName) {
        this.bluetoothName = bluetoothName;
    }

    public void setDeptId(int deptId) {
        this.deptId = deptId;
    }

    public void setId(int id2) {
        this.f73497id = id2;
    }

    public void setSelect(boolean select) {
        this.select = select;
    }

    public void setUname(String uname) {
        this.uname = uname;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.bluetoothName);
        parcel.writeString(this.bluetoothMac);
        parcel.writeInt(this.f73497id);
        parcel.writeInt(this.deptId);
        parcel.writeByte(this.select ? (byte) 1 : (byte) 0);
        parcel.writeString(this.uname);
    }
}
