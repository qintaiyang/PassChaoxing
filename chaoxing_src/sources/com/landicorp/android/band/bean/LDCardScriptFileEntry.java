package com.landicorp.android.band.bean;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LDCardScriptFileEntry implements Parcelable {
    public static final Parcelable.Creator<LDCardScriptFileEntry> CREATOR = new Parcelable.Creator<LDCardScriptFileEntry>() { // from class: com.landicorp.android.band.bean.LDCardScriptFileEntry.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCardScriptFileEntry createFromParcel(Parcel parcel) {
            return new LDCardScriptFileEntry(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public LDCardScriptFileEntry[] newArray(int i11) {
            return new LDCardScriptFileEntry[i11];
        }
    };
    private final String TAG = getClass().getSimpleName();
    private byte[] mAidScriptContent;
    private byte[] mAidStartContent;

    public LDCardScriptFileEntry() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getAidScriptContent() {
        return this.mAidScriptContent;
    }

    public byte[] getAidStartContent() {
        return this.mAidStartContent;
    }

    public void setAidScriptContent(byte[] bArr) {
        this.mAidScriptContent = bArr;
    }

    public void setAidStartContent(byte[] bArr) {
        this.mAidStartContent = bArr;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeByteArray(this.mAidStartContent);
        parcel.writeByteArray(this.mAidScriptContent);
    }

    public LDCardScriptFileEntry(Parcel parcel) {
        this.mAidStartContent = parcel.createByteArray();
        this.mAidScriptContent = parcel.createByteArray();
    }
}
