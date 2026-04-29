package com.chaoxing.beacon;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class BluetoothSignEntity implements Parcelable {
    public static final Parcelable.Creator<BluetoothSignEntity> CREATOR = new C6524a();
    private List<BluetoothDevices> data;
    private int type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.beacon.BluetoothSignEntity$a */
    public class C6524a implements Parcelable.Creator<BluetoothSignEntity> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BluetoothSignEntity createFromParcel(Parcel parcel) {
            return new BluetoothSignEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public BluetoothSignEntity[] newArray(int i11) {
            return new BluetoothSignEntity[i11];
        }
    }

    private BluetoothSignEntity() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BluetoothSignEntity(Parcel parcel) {
        this.type = parcel.readInt();
        this.data = parcel.createTypedArrayList(BluetoothDevices.CREATOR);
    }

    public List<BluetoothDevices> getData() {
        if (this.data == null) {
            this.data = new ArrayList();
        }
        return this.data;
    }

    public int getType() {
        return this.type;
    }

    public void setData(List<BluetoothDevices> list) {
        this.data = list;
    }

    public void setType(int i11) {
        this.type = i11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.type);
        parcel.writeTypedList(this.data);
    }
}
