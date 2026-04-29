package com.chaoxing.study.account.model;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MsInfo implements Parcelable {
    public static final Parcelable.Creator<MsInfo> CREATOR = new C24090a();
    private long wfwfid;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.account.model.MsInfo$a */
    public class C24090a implements Parcelable.Creator<MsInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public MsInfo createFromParcel(Parcel parcel) {
            return new MsInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public MsInfo[] newArray(int i11) {
            return new MsInfo[i11];
        }
    }

    public MsInfo() {
        this.wfwfid = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public long getWfwfid() {
        return this.wfwfid;
    }

    public void setWfwfid(long j11) {
        this.wfwfid = j11;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeLong(this.wfwfid);
    }

    public MsInfo(Parcel parcel) {
        this.wfwfid = -1L;
        this.wfwfid = parcel.readLong();
    }
}
