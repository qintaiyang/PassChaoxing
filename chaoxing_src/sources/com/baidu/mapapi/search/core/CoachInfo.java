package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoachInfo extends TransitBaseInfo {
    public static final Parcelable.Creator<CoachInfo> CREATOR = new C4899a();

    /* renamed from: f */
    private double f13433f;

    /* renamed from: g */
    private String f13434g;

    /* renamed from: h */
    private String f13435h;

    /* renamed from: i */
    private String f13436i;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.CoachInfo$a */
    public static class C4899a implements Parcelable.Creator<CoachInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoachInfo createFromParcel(Parcel parcel) {
            return new CoachInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CoachInfo[] newArray(int i11) {
            return new CoachInfo[i11];
        }
    }

    public CoachInfo() {
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public CoachInfo(Parcel parcel) {
        super(parcel);
        this.f13433f = parcel.readDouble();
        this.f13434g = parcel.readString();
        this.f13435h = parcel.readString();
        this.f13436i = parcel.readString();
    }

    public String getBooking() {
        return this.f13434g;
    }

    public double getPrice() {
        return this.f13433f;
    }

    public String getProviderName() {
        return this.f13435h;
    }

    public String getProviderUrl() {
        return this.f13436i;
    }

    public void setBooking(String str) {
        this.f13434g = str;
    }

    public void setPrice(double d11) {
        this.f13433f = d11;
    }

    public void setProviderName(String str) {
        this.f13435h = str;
    }

    public void setProviderUrl(String str) {
        this.f13436i = str;
    }

    @Override // com.baidu.mapapi.search.core.TransitBaseInfo, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        super.writeToParcel(parcel, i11);
        parcel.writeDouble(this.f13433f);
        parcel.writeString(this.f13434g);
        parcel.writeString(this.f13435h);
        parcel.writeString(this.f13436i);
    }
}
