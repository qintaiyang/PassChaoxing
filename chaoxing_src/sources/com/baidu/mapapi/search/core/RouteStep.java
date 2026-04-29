package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RouteStep implements Parcelable {
    public static final Parcelable.Creator<RouteStep> CREATOR = new C4908a();

    /* renamed from: a */
    int f13482a;

    /* renamed from: b */
    int f13483b;

    /* renamed from: c */
    String f13484c;
    protected List<LatLng> mWayPoints;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.RouteStep$a */
    public static class C4908a implements Parcelable.Creator<RouteStep> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep createFromParcel(Parcel parcel) {
            return new RouteStep(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteStep[] newArray(int i11) {
            return new RouteStep[i11];
        }
    }

    public RouteStep() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteStep(Parcel parcel) {
        this.f13482a = parcel.readInt();
        this.f13483b = parcel.readInt();
        this.f13484c = parcel.readString();
        ArrayList arrayList = new ArrayList();
        this.mWayPoints = arrayList;
        parcel.readList(arrayList, LatLng.class.getClassLoader());
        if (this.mWayPoints.size() == 0) {
            this.mWayPoints = null;
        }
    }

    public int getDistance() {
        return this.f13482a;
    }

    public int getDuration() {
        return this.f13483b;
    }

    public String getName() {
        return this.f13484c;
    }

    public List<LatLng> getWayPoints() {
        return this.mWayPoints;
    }

    public void setDistance(int i11) {
        this.f13482a = i11;
    }

    public void setDuration(int i11) {
        this.f13483b = i11;
    }

    public void setName(String str) {
        this.f13484c = str;
    }

    public void setWayPoints(List<LatLng> list) {
        this.mWayPoints = list;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f13482a);
        parcel.writeInt(this.f13483b);
        parcel.writeString(this.f13484c);
        parcel.writeList(this.mWayPoints);
    }
}
