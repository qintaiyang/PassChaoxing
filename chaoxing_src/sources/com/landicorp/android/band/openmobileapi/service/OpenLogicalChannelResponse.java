package com.landicorp.android.band.openmobileapi.service;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class OpenLogicalChannelResponse implements Parcelable {
    public static final Parcelable.Creator<OpenLogicalChannelResponse> CREATOR = new Parcelable.Creator<OpenLogicalChannelResponse>() { // from class: com.landicorp.android.band.openmobileapi.service.OpenLogicalChannelResponse.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OpenLogicalChannelResponse createFromParcel(Parcel parcel) {
            return new OpenLogicalChannelResponse(parcel, (OpenLogicalChannelResponse) null);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OpenLogicalChannelResponse[] newArray(int i11) {
            return new OpenLogicalChannelResponse[i11];
        }
    };
    private int mChannelNumber;
    private byte[] mSelectResponse;

    public OpenLogicalChannelResponse(int i11, byte[] bArr) {
        this.mChannelNumber = i11;
        this.mSelectResponse = bArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getChannel() {
        return this.mChannelNumber;
    }

    public byte[] getSelectResponse() {
        return this.mSelectResponse;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.mChannelNumber);
        parcel.writeByteArray(this.mSelectResponse);
    }

    private OpenLogicalChannelResponse(Parcel parcel) {
        this.mChannelNumber = parcel.readInt();
        this.mSelectResponse = parcel.createByteArray();
    }

    public /* synthetic */ OpenLogicalChannelResponse(Parcel parcel, OpenLogicalChannelResponse openLogicalChannelResponse) {
        this(parcel);
    }
}
