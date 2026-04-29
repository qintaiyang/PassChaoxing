package com.baidu.mapapi.map;

import android.graphics.Point;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.map.C5000q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BaiduMapOptions implements Parcelable {
    public static final Parcelable.Creator<BaiduMapOptions> CREATOR = new C4848a();

    /* renamed from: a */
    MapStatus f12528a;

    /* renamed from: b */
    boolean f12529b;

    /* renamed from: c */
    int f12530c;

    /* renamed from: d */
    boolean f12531d;

    /* renamed from: e */
    boolean f12532e;

    /* renamed from: f */
    boolean f12533f;

    /* renamed from: g */
    boolean f12534g;

    /* renamed from: h */
    boolean f12535h;

    /* renamed from: i */
    boolean f12536i;

    /* renamed from: j */
    LogoPosition f12537j;

    /* renamed from: k */
    Point f12538k;

    /* renamed from: l */
    Point f12539l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.map.BaiduMapOptions$a */
    public static class C4848a implements Parcelable.Creator<BaiduMapOptions> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaiduMapOptions createFromParcel(Parcel parcel) {
            return new BaiduMapOptions(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BaiduMapOptions[] newArray(int i11) {
            return new BaiduMapOptions[i11];
        }
    }

    public BaiduMapOptions() {
        this.f12528a = new MapStatus(0.0f, new LatLng(39.914935d, 116.403119d), 0.0f, 12.0f, null, null);
        this.f12529b = false;
        this.f12530c = 1;
        this.f12531d = true;
        this.f12532e = true;
        this.f12533f = true;
        this.f12534g = true;
        this.f12535h = true;
        this.f12536i = true;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: a */
    public C5000q m14336a() {
        return new C5000q().m15104a(this.f12528a.m14402a()).m15105a(this.f12529b).m15103a(this.f12530c).m15107c(this.f12531d).m15108d(this.f12532e).m15106b(this.f12533f).m15109e(this.f12534g);
    }

    public BaiduMapOptions compassEnabled(boolean z11) {
        this.f12529b = z11;
        return this;
    }

    public BaiduMapOptions logoPosition(LogoPosition logoPosition) {
        this.f12537j = logoPosition;
        return this;
    }

    public BaiduMapOptions mapStatus(MapStatus mapStatus) {
        if (mapStatus != null) {
            this.f12528a = mapStatus;
        }
        return this;
    }

    public BaiduMapOptions mapType(int i11) {
        this.f12530c = i11;
        return this;
    }

    public BaiduMapOptions overlookingGesturesEnabled(boolean z11) {
        this.f12533f = z11;
        return this;
    }

    public BaiduMapOptions rotateGesturesEnabled(boolean z11) {
        this.f12531d = z11;
        return this;
    }

    public BaiduMapOptions scaleControlEnabled(boolean z11) {
        this.f12536i = z11;
        return this;
    }

    public BaiduMapOptions scaleControlPosition(Point point) {
        this.f12538k = point;
        return this;
    }

    public BaiduMapOptions scrollGesturesEnabled(boolean z11) {
        this.f12532e = z11;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeParcelable(this.f12528a, i11);
        parcel.writeByte(this.f12529b ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f12530c);
        parcel.writeByte(this.f12531d ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12532e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12533f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12534g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12535h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f12536i ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f12538k, i11);
        parcel.writeParcelable(this.f12539l, i11);
    }

    public BaiduMapOptions zoomControlsEnabled(boolean z11) {
        this.f12535h = z11;
        return this;
    }

    public BaiduMapOptions zoomControlsPosition(Point point) {
        this.f12539l = point;
        return this;
    }

    public BaiduMapOptions zoomGesturesEnabled(boolean z11) {
        this.f12534g = z11;
        return this;
    }

    public BaiduMapOptions(Parcel parcel) {
        this.f12528a = new MapStatus(0.0f, new LatLng(39.914935d, 116.403119d), 0.0f, 12.0f, null, null);
        this.f12529b = false;
        this.f12530c = 1;
        this.f12531d = true;
        this.f12532e = true;
        this.f12533f = true;
        this.f12534g = true;
        this.f12535h = true;
        this.f12536i = true;
        this.f12528a = (MapStatus) parcel.readParcelable(MapStatus.class.getClassLoader());
        this.f12529b = parcel.readByte() != 0;
        this.f12530c = parcel.readInt();
        this.f12531d = parcel.readByte() != 0;
        this.f12532e = parcel.readByte() != 0;
        this.f12533f = parcel.readByte() != 0;
        this.f12534g = parcel.readByte() != 0;
        this.f12535h = parcel.readByte() != 0;
        this.f12536i = parcel.readByte() != 0;
        this.f12538k = (Point) parcel.readParcelable(Point.class.getClassLoader());
        this.f12539l = (Point) parcel.readParcelable(Point.class.getClassLoader());
    }
}
