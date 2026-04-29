package com.huawei.hms.p317ml.scan;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class HmsScanResult implements Parcelable {
    public static final Parcelable.Creator<HmsScanResult> CREATOR = new Parcelable.Creator<HmsScanResult>() { // from class: com.huawei.hms.ml.scan.HmsScanResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HmsScanResult createFromParcel(Parcel parcel) {
            return new HmsScanResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HmsScanResult[] newArray(int i11) {
            return new HmsScanResult[i11];
        }
    };
    public static final int SCAN_NEED_ZOOM = 4098;
    public static final int SCAN_OVEREXPOSED = 4099;
    public static final int SCAN_PARSE_FAILED = 4097;
    public static final int SCAN_UNDEREXPOSED = 4100;
    private HmsScan[] hmsScans;
    private int state;

    public HmsScanResult(int i11, HmsScan[] hmsScanArr) {
        this.state = i11;
        this.hmsScans = hmsScanArr;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public HmsScan[] getHmsScans() {
        return this.hmsScans;
    }

    public int getState() {
        return this.state;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.state);
        parcel.writeTypedArray(this.hmsScans, i11);
    }

    public HmsScanResult(Parcel parcel) {
        this.state = parcel.readInt();
        this.hmsScans = (HmsScan[]) parcel.createTypedArray(HmsScan.CREATOR);
    }
}
