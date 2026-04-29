package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDConsumeRecord implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDConsumeRecord> CREATOR = new Parcelable.Creator<LDConsumeRecord>() { // from class: com.landicorp.android.band.bean.LDConsumeRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDConsumeRecord createFromParcel(Parcel parcel) {
            return new LDConsumeRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDConsumeRecord[] newArray(int i11) {
            return new LDConsumeRecord[i11];
        }
    };
    private byte mAidLength;
    private byte[] mAidName;
    private byte[] mRecord;
    private byte mRecordLength;

    public LDConsumeRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return null;
    }

    public LDConsumeRecord(Parcel parcel) {
        this.mAidLength = parcel.readByte();
        this.mAidName = parcel.createByteArray();
        this.mRecordLength = parcel.readByte();
        this.mRecord = parcel.createByteArray();
    }

    public static List<LDConsumeRecordLKLDecorator> combineLDConsumeRecords(List<LDConsumeRecord> list) {
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        Iterator<LDConsumeRecord> it = list.iterator();
        while (it.hasNext()) {
            byte[] aidName = it.next().getAidName();
            int i11 = 0;
            while (true) {
                if (i11 >= arrayList.size()) {
                    arrayList.add(aidName);
                    break;
                }
                if (Arrays.equals(aidName, (byte[]) arrayList.get(i11))) {
                    break;
                }
                i11++;
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            byte[] bArr = (byte[]) it2.next();
            ArrayList arrayList3 = new ArrayList();
            for (LDConsumeRecord lDConsumeRecord : list) {
                if (Arrays.equals(lDConsumeRecord.getAidName(), bArr)) {
                    arrayList3.add(lDConsumeRecord.getRecord());
                }
            }
            arrayList2.add(new LDConsumeRecordLKLDecorator(bArr, arrayList3));
        }
        return arrayList2;
    }

    public byte getAidLength() {
        return this.mAidLength;
    }

    public byte[] getAidName() {
        return this.mAidName;
    }

    public byte[] getRecord() {
        return this.mRecord;
    }

    public byte getRecordLength() {
        return this.mRecordLength;
    }

    public void setAidLength(byte b11) {
        this.mAidLength = b11;
    }

    public void setAidName(byte[] bArr) {
        this.mAidName = bArr;
    }

    public void setRecord(byte[] bArr) {
        this.mRecord = bArr;
    }

    public void setRecordLength(byte b11) {
        this.mRecordLength = b11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByte(this.mAidLength);
        parcel.writeByteArray(this.mAidName);
        parcel.writeByte(this.mRecordLength);
        parcel.writeByteArray(this.mRecord);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static List<LDConsumeRecord> generateRecordsFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        ArrayList arrayList = new ArrayList();
        while (byteBufferWrap.hasRemaining()) {
            int i11 = byteBufferWrap.get();
            byte[] bArr2 = new byte[i11];
            byteBufferWrap.get(bArr2);
            int i12 = byteBufferWrap.get();
            byte[] bArr3 = new byte[i12];
            byteBufferWrap.get(bArr3);
            LDConsumeRecord lDConsumeRecord = new LDConsumeRecord();
            lDConsumeRecord.setAidLength(i11);
            lDConsumeRecord.setAidName(bArr2);
            lDConsumeRecord.setRecordLength(i12);
            lDConsumeRecord.setRecord(bArr3);
            arrayList.add(lDConsumeRecord);
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        int i11 = byteBufferWrap.get();
        byte[] bArr2 = new byte[i11];
        byteBufferWrap.get(bArr2);
        int i12 = byteBufferWrap.get();
        byte[] bArr3 = new byte[i12];
        byteBufferWrap.get(bArr3);
        this.mAidLength = i11;
        this.mAidName = bArr2;
        this.mRecordLength = i12;
        this.mRecord = bArr3;
    }
}
