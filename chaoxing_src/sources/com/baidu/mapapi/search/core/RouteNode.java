package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RouteNode implements Parcelable {
    public static final Parcelable.Creator<RouteNode> CREATOR = new C4907a();

    /* renamed from: a */
    private String f13479a;

    /* renamed from: b */
    private LatLng f13480b;

    /* renamed from: c */
    private String f13481c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.RouteNode$a */
    public static class C4907a implements Parcelable.Creator<RouteNode> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode createFromParcel(Parcel parcel) {
            return new RouteNode(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public RouteNode[] newArray(int i11) {
            return new RouteNode[i11];
        }
    }

    public RouteNode() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RouteNode(Parcel parcel) {
        this.f13479a = parcel.readString();
        this.f13480b = (LatLng) parcel.readValue(LatLng.class.getClassLoader());
        this.f13481c = parcel.readString();
    }

    public static RouteNode location(LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setLocation(latLng);
        return routeNode;
    }

    public static RouteNode titleAndLocation(String str, LatLng latLng) {
        RouteNode routeNode = new RouteNode();
        routeNode.setTitle(str);
        routeNode.setLocation(latLng);
        return routeNode;
    }

    public LatLng getLocation() {
        return this.f13480b;
    }

    public String getTitle() {
        return this.f13479a;
    }

    public String getUid() {
        return this.f13481c;
    }

    public void setLocation(LatLng latLng) {
        this.f13480b = latLng;
    }

    public void setTitle(String str) {
        this.f13479a = str;
    }

    public void setUid(String str) {
        this.f13481c = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13479a);
        parcel.writeValue(this.f13480b);
        parcel.writeString(this.f13481c);
    }
}
