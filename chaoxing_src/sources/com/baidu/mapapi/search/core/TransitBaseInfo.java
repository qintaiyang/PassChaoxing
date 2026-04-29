package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class TransitBaseInfo implements Parcelable {
    public static final Parcelable.Creator<TransitBaseInfo> CREATOR = new C4911a();

    /* renamed from: a */
    private String f13493a;

    /* renamed from: b */
    private String f13494b;

    /* renamed from: c */
    private String f13495c;

    /* renamed from: d */
    private String f13496d;

    /* renamed from: e */
    private String f13497e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.TransitBaseInfo$a */
    public static class C4911a implements Parcelable.Creator<TransitBaseInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo createFromParcel(Parcel parcel) {
            return new TransitBaseInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TransitBaseInfo[] newArray(int i11) {
            return new TransitBaseInfo[i11];
        }
    }

    public TransitBaseInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public TransitBaseInfo(Parcel parcel) {
        this.f13493a = parcel.readString();
        this.f13494b = parcel.readString();
        this.f13495c = parcel.readString();
        this.f13496d = parcel.readString();
        this.f13497e = parcel.readString();
    }

    public String getArriveStation() {
        return this.f13495c;
    }

    public String getArriveTime() {
        return this.f13497e;
    }

    public String getDepartureStation() {
        return this.f13494b;
    }

    public String getDepartureTime() {
        return this.f13496d;
    }

    public String getName() {
        return this.f13493a;
    }

    public void setArriveStation(String str) {
        this.f13495c = str;
    }

    public void setArriveTime(String str) {
        this.f13497e = str;
    }

    public void setDepartureStation(String str) {
        this.f13494b = str;
    }

    public void setDepartureTime(String str) {
        this.f13496d = str;
    }

    public void setName(String str) {
        this.f13493a = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13493a);
        parcel.writeString(this.f13494b);
        parcel.writeString(this.f13495c);
        parcel.writeString(this.f13496d);
        parcel.writeString(this.f13497e);
    }
}
