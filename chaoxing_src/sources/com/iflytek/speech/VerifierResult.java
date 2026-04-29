package com.iflytek.speech;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class VerifierResult implements Parcelable {
    public static final Parcelable.Creator<VerifierResult> CREATOR = new Parcelable.Creator<VerifierResult>() { // from class: com.iflytek.speech.VerifierResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerifierResult createFromParcel(Parcel parcel) {
            return new VerifierResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public VerifierResult[] newArray(int i11) {
            return new VerifierResult[i11];
        }
    };
    private String json;
    public String sst;
    public boolean ret = false;
    public String dcs = "";
    public String vid = "";
    public int suc = 0;
    public int rgn = 0;
    public String trs = "";
    public String source = "";

    public VerifierResult(Parcel parcel) {
        this.json = "";
        this.json = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getResultString() {
        return this.json;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.json);
    }

    public VerifierResult(String str) {
        this.json = "";
        if (str != null) {
            this.json = str;
        }
    }
}
