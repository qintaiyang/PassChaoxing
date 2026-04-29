package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.util.ByteUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDHeartRateRecord implements Parcelable {
    public static final Parcelable.Creator<LDHeartRateRecord> CREATOR = new Parcelable.Creator<LDHeartRateRecord>() { // from class: com.landicorp.android.band.bean.LDHeartRateRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDHeartRateRecord createFromParcel(Parcel parcel) {
            return new LDHeartRateRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDHeartRateRecord[] newArray(int i11) {
            return new LDHeartRateRecord[i11];
        }
    };
    private int heartRate;
    private String time;

    public LDHeartRateRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public LDHeartRateRecord(Parcel parcel) {
        this.time = parcel.readString();
        this.heartRate = parcel.readInt();
    }

    public int getHeartRate() {
        return this.heartRate;
    }

    public String getTime() {
        return this.time;
    }

    public void setHeartRate(int i11) {
        this.heartRate = i11;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "LDHeartRateRecord{time='" + this.time + "', heartRate=" + this.heartRate + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.time);
        parcel.writeInt(this.heartRate);
    }

    public static ArrayList<LDHeartRateRecord> generateRecordsFromLandiBytes(byte[] bArr) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ArrayList<LDHeartRateRecord> arrayList = new ArrayList<>();
        while (byteBufferWrap.hasRemaining()) {
            byte[] bArr2 = new byte[7];
            byte[] bArr3 = new byte[2];
            byteBufferWrap.get(bArr2);
            byteBufferWrap.get(bArr3);
            String strByteArray2HexString = ByteUtils.byteArray2HexString(bArr2);
            String strByteArray2HexString2 = ByteUtils.byteArray2HexString(bArr3);
            LDHeartRateRecord lDHeartRateRecord = new LDHeartRateRecord();
            lDHeartRateRecord.setTime(strByteArray2HexString);
            lDHeartRateRecord.setHeartRate(Integer.parseInt(strByteArray2HexString2));
            arrayList.add(lDHeartRateRecord);
        }
        return arrayList;
    }
}
