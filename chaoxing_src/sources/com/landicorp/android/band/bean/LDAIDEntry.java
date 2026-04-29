package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.landicorp.android.band.interfaces.LDTransferProtocol;
import com.landicorp.util.ByteUtils;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDAIDEntry implements LDTransferProtocol, Parcelable {
    public static final Parcelable.Creator<LDAIDEntry> CREATOR = new Parcelable.Creator<LDAIDEntry>() { // from class: com.landicorp.android.band.bean.LDAIDEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDAIDEntry createFromParcel(Parcel parcel) {
            return new LDAIDEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDAIDEntry[] newArray(int i11) {
            return new LDAIDEntry[i11];
        }
    };
    private String mAID;

    public LDAIDEntry(String str) {
        this.mAID = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAID() {
        return this.mAID;
    }

    public void setAID(String str) {
        this.mAID = str;
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public byte[] toLandiBytes() {
        byte[] bArrHex2byte = ByteUtils.hex2byte(this.mAID);
        byte length = (byte) bArrHex2byte.length;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 1);
        byteBufferAllocate.put(length);
        byteBufferAllocate.put(bArrHex2byte);
        return byteBufferAllocate.array();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.mAID);
    }

    public LDAIDEntry(Parcel parcel) {
        this.mAID = parcel.readString();
    }

    @Override // com.landicorp.android.band.interfaces.LDTransferProtocol
    public void generateFromLandiBytes(byte[] bArr) throws Exception {
    }
}
