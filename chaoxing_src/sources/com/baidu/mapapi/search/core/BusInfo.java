package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BusInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<BusInfo> CREATOR = new C4897a();

    /* renamed from: f */
    private int f13431f;

    /* renamed from: g */
    private int f13432g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.BusInfo$a */
    public static class C4897a implements Parcelable.Creator<BusInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusInfo createFromParcel(Parcel parcel) {
            return new BusInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BusInfo[] newArray(int i11) {
            return new BusInfo[i11];
        }
    }

    public BusInfo() {
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public BusInfo(Parcel parcel) {
        super(parcel);
        this.f13431f = parcel.readInt();
        this.f13432g = parcel.readInt();
    }

    public int getStopNum() {
        return this.f13432g;
    }

    public int getType() {
        return this.f13431f;
    }

    public void setStopNum(int i11) {
        this.f13432g = i11;
    }

    public void setType(int i11) {
        this.f13431f = i11;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeInt(this.f13431f);
        parcel.writeInt(this.f13432g);
    }
}
