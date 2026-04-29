package com.chaoxing.mobile.office.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class CommonFieldsBean implements Parcelable {
    public static final Parcelable.Creator<CommonFieldsBean> CREATOR = new C19939a();
    private BluetoothInfoBean bluetoothInfo;
    private int errorCode;
    private int result;
    private int verifyResult;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.office.bean.CommonFieldsBean$a */
    public class C19939a implements Parcelable.Creator<CommonFieldsBean> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CommonFieldsBean createFromParcel(Parcel in2) {
            return new CommonFieldsBean(in2);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CommonFieldsBean[] newArray(int size) {
            return new CommonFieldsBean[size];
        }
    }

    public CommonFieldsBean() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CommonFieldsBean(Parcel in2) {
        this.result = in2.readInt();
        this.verifyResult = in2.readInt();
        this.errorCode = in2.readInt();
        this.bluetoothInfo = (BluetoothInfoBean) in2.readParcelable(BluetoothInfoBean.class.getClassLoader());
    }

    public BluetoothInfoBean getBluetoothInfo() {
        return this.bluetoothInfo;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    public int getResult() {
        return this.result;
    }

    public int getVerifyResult() {
        return this.verifyResult;
    }

    public void setBluetoothInfo(BluetoothInfoBean bluetoothInfo) {
        this.bluetoothInfo = bluetoothInfo;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setResult(int result) {
        this.result = result;
    }

    public void setVerifyResult(int verifyResult) {
        this.verifyResult = verifyResult;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i11) {
        parcel.writeInt(this.result);
        parcel.writeInt(this.verifyResult);
        parcel.writeInt(this.errorCode);
        parcel.writeParcelable(this.bluetoothInfo, i11);
    }
}
