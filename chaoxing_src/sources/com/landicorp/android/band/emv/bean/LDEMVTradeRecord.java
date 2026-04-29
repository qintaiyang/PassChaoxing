package com.landicorp.android.band.emv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.util.ByteUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDEMVTradeRecord implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDEMVTradeRecord> CREATOR = new Parcelable.Creator<LDEMVTradeRecord>() { // from class: com.landicorp.android.band.emv.bean.LDEMVTradeRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDEMVTradeRecord createFromParcel(Parcel parcel) {
            return new LDEMVTradeRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDEMVTradeRecord[] newArray(int i11) {
            return new LDEMVTradeRecord[i11];
        }
    };
    private byte[] mATC;
    private String mAuthAmount;
    private String mCountryCode;
    private String mCurrencyCode;
    private String mDate;
    private String mMerchantName;
    private String mOtherAmount;
    private String mTime;
    private byte mType;

    public LDEMVTradeRecord() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        return new byte[0];
    }

    public LDEMVTradeRecord(Parcel parcel) {
        this.mDate = parcel.readString();
        this.mTime = parcel.readString();
        this.mAuthAmount = parcel.readString();
        this.mOtherAmount = parcel.readString();
        this.mCountryCode = parcel.readString();
        this.mCurrencyCode = parcel.readString();
        this.mMerchantName = parcel.readString();
        this.mType = parcel.readByte();
        this.mATC = parcel.createByteArray();
    }

    public static List<LDEMVTradeRecord> generateCandidateAIDsFromLandiBytes(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        while (byteBufferWrap.hasRemaining()) {
            byte[] bArr2 = new byte[45];
            byteBufferWrap.get(bArr2);
            byteBufferWrap.get();
            LDEMVTradeRecord lDEMVTradeRecord = new LDEMVTradeRecord();
            try {
                lDEMVTradeRecord.generateFromLandiBytes(bArr2);
                arrayList.add(lDEMVTradeRecord);
            } catch (Exception unused) {
                return null;
            }
        }
        return arrayList;
    }

    public byte[] getATC() {
        return this.mATC;
    }

    public String getAuthAmount() {
        return this.mAuthAmount;
    }

    public String getCountryCode() {
        return this.mCountryCode;
    }

    public String getCurrencyCode() {
        return this.mCurrencyCode;
    }

    public String getDate() {
        return this.mDate;
    }

    public String getMerchantName() {
        return this.mMerchantName;
    }

    public String getOtherAmount() {
        return this.mOtherAmount;
    }

    public String getTime() {
        return this.mTime;
    }

    public byte getType() {
        return this.mType;
    }

    public void setATC(byte[] bArr) {
        this.mATC = bArr;
    }

    public void setAuthAmount(String str) {
        this.mAuthAmount = str;
    }

    public void setCountryCode(String str) {
        this.mCountryCode = str;
    }

    public void setCurrencyCode(String str) {
        this.mCurrencyCode = str;
    }

    public void setDate(String str) {
        this.mDate = str;
    }

    public void setMerchantName(String str) {
        this.mMerchantName = str;
    }

    public void setOtherAmount(String str) {
        this.mOtherAmount = str;
    }

    public void setTime(String str) {
        this.mTime = str;
    }

    public void setType(byte b11) {
        this.mType = b11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mDate);
        parcel.writeString(this.mTime);
        parcel.writeString(this.mAuthAmount);
        parcel.writeString(this.mOtherAmount);
        parcel.writeString(this.mCountryCode);
        parcel.writeString(this.mCurrencyCode);
        parcel.writeString(this.mMerchantName);
        parcel.writeByte(this.mType);
        parcel.writeByteArray(this.mATC);
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byte[] bArr2 = new byte[3];
        byteBufferWrap.get(bArr2);
        byte[] bArr3 = new byte[3];
        byteBufferWrap.get(bArr3);
        byte[] bArr4 = new byte[6];
        byteBufferWrap.get(bArr4);
        byte[] bArr5 = new byte[6];
        byteBufferWrap.get(bArr5);
        byte[] bArr6 = new byte[2];
        byteBufferWrap.get(bArr6);
        byte[] bArr7 = new byte[2];
        byteBufferWrap.get(bArr7);
        byte[] bArr8 = new byte[20];
        byteBufferWrap.get(bArr8);
        byte b11 = byteBufferWrap.get();
        byte[] bArr9 = new byte[2];
        byteBufferWrap.get(bArr9);
        this.mDate = ByteUtils.byteArray2HexString(bArr2);
        this.mTime = ByteUtils.byteArray2HexString(bArr3);
        this.mAuthAmount = ByteUtils.byteArray2HexString(bArr4);
        this.mOtherAmount = ByteUtils.byteArray2HexString(bArr5);
        this.mCountryCode = ByteUtils.byteArray2HexString(bArr6);
        this.mCurrencyCode = ByteUtils.byteArray2HexString(bArr7);
        this.mMerchantName = new String(bArr8, "GBK");
        this.mType = b11;
        this.mATC = bArr9;
    }
}
