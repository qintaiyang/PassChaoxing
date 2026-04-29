package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AoiInfo implements Parcelable {
    public static final Parcelable.Creator<AoiInfo> CREATOR = new C4895a();

    /* renamed from: a */
    private String f13422a;

    /* renamed from: b */
    private String f13423b;

    /* renamed from: c */
    private String f13424c;

    /* renamed from: d */
    private AoiType f13425d;

    /* renamed from: e */
    private int f13426e;

    /* renamed from: f */
    private int f13427f;

    /* renamed from: g */
    private int f13428g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AoiType {
        AOI_TYPE_UNKNOWN(0),
        AOI_TYPE_AIRPORT(1),
        AOI_TYPE_RAILWAT_STATION(2),
        AOI_TYPE_SHOPPINGMALL(3),
        AOI_TYPE_GAS_STATION(4),
        AOI_TYPE_SCHOOL(5),
        AOI_TYPE_HOSPITAL(6),
        AOI_TYPE_RESIDENTIAL_DISTRICT(7),
        AOI_TYPE_SCENIC_AREA(8),
        AOI_TYPE_PARK(9),
        AOI_TYPE_FREEWAY_SERVICE(10),
        AOI_TYPE_WATER(11);


        /* renamed from: b */
        private final int f13430b;

        public static AoiType valueOf(int i11) {
            switch (i11) {
                case 1:
                    return AOI_TYPE_AIRPORT;
                case 2:
                    return AOI_TYPE_RAILWAT_STATION;
                case 3:
                    return AOI_TYPE_SHOPPINGMALL;
                case 4:
                    return AOI_TYPE_GAS_STATION;
                case 5:
                    return AOI_TYPE_SCHOOL;
                case 6:
                    return AOI_TYPE_HOSPITAL;
                case 7:
                    return AOI_TYPE_RESIDENTIAL_DISTRICT;
                case 8:
                    return AOI_TYPE_SCENIC_AREA;
                case 9:
                    return AOI_TYPE_PARK;
                case 10:
                    return AOI_TYPE_FREEWAY_SERVICE;
                case 11:
                    return AOI_TYPE_WATER;
                default:
                    return AOI_TYPE_UNKNOWN;
            }
        }

        public int toInt() {
            return this.f13430b;
        }

        AoiType(int i11) {
            this.f13430b = i11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.AoiInfo$a */
    public static class C4895a implements Parcelable.Creator<AoiInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiInfo createFromParcel(Parcel parcel) {
            return new AoiInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AoiInfo[] newArray(int i11) {
            return new AoiInfo[i11];
        }
    }

    public AoiInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AoiInfo(Parcel parcel) {
        this.f13424c = parcel.readString();
        this.f13423b = parcel.readString();
    }

    public String getAoiName() {
        return this.f13423b;
    }

    public AoiType getAoiType() {
        return this.f13425d;
    }

    public int getNearestDistance() {
        return this.f13426e;
    }

    public int getOrder() {
        return this.f13427f;
    }

    public String getPolygon() {
        return this.f13424c;
    }

    public int getRelation() {
        return this.f13428g;
    }

    public String getUid() {
        return this.f13422a;
    }

    public void setAoiName(String str) {
        this.f13423b = str;
    }

    public void setAoiType(AoiType aoiType) {
        this.f13425d = aoiType;
    }

    public void setNearestDistance(int i11) {
        this.f13426e = i11;
    }

    public void setOrder(int i11) {
        this.f13427f = i11;
    }

    public void setPolygon(String str) {
        this.f13424c = str;
    }

    public void setRelation(int i11) {
        this.f13428g = i11;
    }

    public void setUid(String str) {
        this.f13422a = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("AoiInfo: \n");
        stringBuffer.append("; uid = ");
        stringBuffer.append(this.f13422a);
        stringBuffer.append("; polygon = ");
        stringBuffer.append(this.f13424c);
        stringBuffer.append("; aoiName = ");
        stringBuffer.append(this.f13423b);
        stringBuffer.append("; aoiType = ");
        stringBuffer.append(this.f13425d);
        stringBuffer.append("; nearestDistance= ");
        stringBuffer.append(this.f13426e);
        stringBuffer.append("; order= ");
        stringBuffer.append(this.f13427f);
        stringBuffer.append("; relation= ");
        stringBuffer.append(this.f13428g);
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13422a);
        parcel.writeString(this.f13424c);
        parcel.writeString(this.f13423b);
        parcel.writeInt(this.f13425d.ordinal());
        parcel.writeInt(this.f13426e);
        parcel.writeInt(this.f13427f);
        parcel.writeInt(this.f13428g);
    }
}
