package com.baidu.mapapi.search.core;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.mapapi.model.LatLng;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PoiDetailInfo implements Parcelable {
    public static final Parcelable.Creator<PoiDetailInfo> CREATOR = new C4902a();

    /* renamed from: a */
    private String f13447a;

    /* renamed from: b */
    private LatLng f13448b;

    /* renamed from: c */
    private String f13449c;
    public int checkinNum;
    public int commentNum;

    /* renamed from: d */
    private String f13450d;
    public String detailUrl;
    public int discountNum;
    public int distance;

    /* renamed from: e */
    private String f13451e;
    public double environmentRating;

    /* renamed from: f */
    private String f13452f;
    public double facilityRating;
    public int favoriteNum;

    /* renamed from: g */
    private int f13453g;
    public int grouponNum;

    /* renamed from: h */
    private String f13454h;
    public double hygieneRating;

    /* renamed from: i */
    private String f13455i;
    public int imageNum;

    /* renamed from: j */
    private String f13456j;

    /* renamed from: k */
    private int f13457k;

    /* renamed from: l */
    private List<PoiChildrenInfo> f13458l;
    public LatLng naviLocation;
    public double overallRating;
    public double price;
    public double serviceRating;
    public String shopHours;
    public String tag;
    public double tasteRating;
    public double technologyRating;
    public String type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.core.PoiDetailInfo$a */
    public static class C4902a implements Parcelable.Creator<PoiDetailInfo> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailInfo createFromParcel(Parcel parcel) {
            return new PoiDetailInfo(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiDetailInfo[] newArray(int i11) {
            return new PoiDetailInfo[i11];
        }
    }

    public PoiDetailInfo() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PoiDetailInfo(Parcel parcel) {
        this.f13447a = parcel.readString();
        this.f13448b = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.f13449c = parcel.readString();
        this.f13450d = parcel.readString();
        this.f13451e = parcel.readString();
        this.f13452f = parcel.readString();
        this.f13454h = parcel.readString();
        this.f13455i = parcel.readString();
        this.f13456j = parcel.readString();
        this.f13457k = parcel.readInt();
        this.distance = parcel.readInt();
        this.type = parcel.readString();
        this.tag = parcel.readString();
        this.naviLocation = (LatLng) parcel.readParcelable(LatLng.class.getClassLoader());
        this.detailUrl = parcel.readString();
        this.price = parcel.readDouble();
        this.shopHours = parcel.readString();
        this.overallRating = parcel.readDouble();
        this.tasteRating = parcel.readDouble();
        this.serviceRating = parcel.readDouble();
        this.environmentRating = parcel.readDouble();
        this.facilityRating = parcel.readDouble();
        this.hygieneRating = parcel.readDouble();
        this.technologyRating = parcel.readDouble();
        this.imageNum = parcel.readInt();
        this.grouponNum = parcel.readInt();
        this.discountNum = parcel.readInt();
        this.commentNum = parcel.readInt();
        this.favoriteNum = parcel.readInt();
        this.checkinNum = parcel.readInt();
        this.f13458l = parcel.createTypedArrayList(PoiChildrenInfo.CREATOR);
    }

    public int getAdCode() {
        return this.f13453g;
    }

    public String getAddress() {
        return this.f13449c;
    }

    public String getArea() {
        return this.f13452f;
    }

    public int getCheckinNum() {
        return this.checkinNum;
    }

    public String getCity() {
        return this.f13451e;
    }

    public int getCommentNum() {
        return this.commentNum;
    }

    public int getDetail() {
        return this.f13457k;
    }

    public String getDetailUrl() {
        return this.detailUrl;
    }

    public int getDiscountNum() {
        return this.discountNum;
    }

    public int getDistance() {
        return this.distance;
    }

    public double getEnvironmentRating() {
        return this.environmentRating;
    }

    public double getFacilityRating() {
        return this.facilityRating;
    }

    public int getFavoriteNum() {
        return this.favoriteNum;
    }

    public int getGrouponNum() {
        return this.grouponNum;
    }

    public double getHygieneRating() {
        return this.hygieneRating;
    }

    public int getImageNum() {
        return this.imageNum;
    }

    public LatLng getLocation() {
        return this.f13448b;
    }

    public String getName() {
        return this.f13447a;
    }

    public LatLng getNaviLocation() {
        return this.naviLocation;
    }

    public double getOverallRating() {
        return this.overallRating;
    }

    public List<PoiChildrenInfo> getPoiChildrenInfoList() {
        return this.f13458l;
    }

    public double getPrice() {
        return this.price;
    }

    public String getProvince() {
        return this.f13450d;
    }

    public double getServiceRating() {
        return this.serviceRating;
    }

    public String getShopHours() {
        return this.shopHours;
    }

    public String getStreetId() {
        return this.f13456j;
    }

    public String getTag() {
        return this.tag;
    }

    public double getTasteRating() {
        return this.tasteRating;
    }

    public double getTechnologyRating() {
        return this.technologyRating;
    }

    public String getTelephone() {
        return this.f13454h;
    }

    public String getType() {
        return this.type;
    }

    public String getUid() {
        return this.f13455i;
    }

    public void setAdCode(int i11) {
        this.f13453g = i11;
    }

    public void setAddress(String str) {
        this.f13449c = str;
    }

    public void setArea(String str) {
        this.f13452f = str;
    }

    public void setCheckinNum(int i11) {
        this.checkinNum = i11;
    }

    public void setCity(String str) {
        this.f13451e = str;
    }

    public void setCommentNum(int i11) {
        this.commentNum = i11;
    }

    public void setDetailUrl(String str) {
        this.detailUrl = str;
    }

    public void setDiscountNum(int i11) {
        this.discountNum = i11;
    }

    public void setDistance(int i11) {
        this.distance = i11;
    }

    public void setEnvironmentRating(double d11) {
        this.environmentRating = d11;
    }

    public void setFacilityRating(double d11) {
        this.facilityRating = d11;
    }

    public void setFavoriteNum(int i11) {
        this.favoriteNum = i11;
    }

    public void setGrouponNum(int i11) {
        this.grouponNum = i11;
    }

    public void setHygieneRating(double d11) {
        this.hygieneRating = d11;
    }

    public void setImageNum(int i11) {
        this.imageNum = i11;
    }

    public void setLocation(LatLng latLng) {
        this.f13448b = latLng;
    }

    public void setName(String str) {
        this.f13447a = str;
    }

    public void setNaviLocation(LatLng latLng) {
        this.naviLocation = latLng;
    }

    public void setOverallRating(double d11) {
        this.overallRating = d11;
    }

    public void setPoiChildrenInfoList(List<PoiChildrenInfo> list) {
        this.f13458l = list;
    }

    public void setPrice(double d11) {
        this.price = d11;
    }

    public void setProvince(String str) {
        this.f13450d = str;
    }

    public void setServiceRating(double d11) {
        this.serviceRating = d11;
    }

    public void setShopHours(String str) {
        this.shopHours = str;
    }

    public void setStreetId(String str) {
        this.f13456j = str;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public void setTasteRating(double d11) {
        this.tasteRating = d11;
    }

    public void setTechnologyRating(double d11) {
        this.technologyRating = d11;
    }

    public void setTelephone(String str) {
        this.f13454h = str;
    }

    public void setType(String str) {
        this.type = str;
    }

    public void setUid(String str) {
        this.f13455i = str;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("PoiDetailInfo: ");
        stringBuffer.append("name = ");
        stringBuffer.append(this.f13447a);
        stringBuffer.append("; location = ");
        LatLng latLng = this.f13448b;
        if (latLng != null) {
            stringBuffer.append(latLng.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; address = ");
        stringBuffer.append(this.f13449c);
        stringBuffer.append("; province = ");
        stringBuffer.append(this.f13450d);
        stringBuffer.append("; city = ");
        stringBuffer.append(this.f13451e);
        stringBuffer.append("; area = ");
        stringBuffer.append(this.f13452f);
        stringBuffer.append("; telephone = ");
        stringBuffer.append(this.f13454h);
        stringBuffer.append("; uid = ");
        stringBuffer.append(this.f13455i);
        stringBuffer.append("; detail = ");
        stringBuffer.append(this.f13457k);
        stringBuffer.append("; distance = ");
        stringBuffer.append(this.distance);
        stringBuffer.append("; type = ");
        stringBuffer.append(this.type);
        stringBuffer.append("; tag = ");
        stringBuffer.append(this.tag);
        stringBuffer.append("; naviLocation = ");
        LatLng latLng2 = this.naviLocation;
        if (latLng2 != null) {
            stringBuffer.append(latLng2.toString());
        } else {
            stringBuffer.append("null");
        }
        stringBuffer.append("; detailUrl = ");
        stringBuffer.append(this.detailUrl);
        stringBuffer.append("; price = ");
        stringBuffer.append(this.price);
        stringBuffer.append("; shopHours = ");
        stringBuffer.append(this.shopHours);
        stringBuffer.append("; overallRating = ");
        stringBuffer.append(this.overallRating);
        stringBuffer.append("; tasteRating = ");
        stringBuffer.append(this.tasteRating);
        stringBuffer.append("; serviceRating = ");
        stringBuffer.append(this.serviceRating);
        stringBuffer.append("; environmentRating = ");
        stringBuffer.append(this.environmentRating);
        stringBuffer.append("; facilityRating = ");
        stringBuffer.append(this.facilityRating);
        stringBuffer.append("; hygieneRating = ");
        stringBuffer.append(this.hygieneRating);
        stringBuffer.append("; technologyRating = ");
        stringBuffer.append(this.technologyRating);
        stringBuffer.append("; imageNum = ");
        stringBuffer.append(this.imageNum);
        stringBuffer.append("; grouponNum = ");
        stringBuffer.append(this.grouponNum);
        stringBuffer.append("; discountNum = ");
        stringBuffer.append(this.discountNum);
        stringBuffer.append("; commentNum = ");
        stringBuffer.append(this.commentNum);
        stringBuffer.append("; favoriteNum = ");
        stringBuffer.append(this.favoriteNum);
        stringBuffer.append("; checkinNum = ");
        stringBuffer.append(this.checkinNum);
        List<PoiChildrenInfo> list = this.f13458l;
        if (list != null && !list.isEmpty()) {
            for (int i11 = 0; i11 < this.f13458l.size(); i11++) {
                stringBuffer.append("; The ");
                stringBuffer.append(i11);
                stringBuffer.append(" poiChildrenInfo is: ");
                PoiChildrenInfo poiChildrenInfo = this.f13458l.get(i11);
                if (poiChildrenInfo != null) {
                    stringBuffer.append(poiChildrenInfo.toString());
                } else {
                    stringBuffer.append("null");
                }
            }
        }
        return stringBuffer.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13447a);
        parcel.writeParcelable(this.f13448b, i11);
        parcel.writeString(this.f13449c);
        parcel.writeString(this.f13450d);
        parcel.writeString(this.f13451e);
        parcel.writeString(this.f13452f);
        parcel.writeString(this.f13454h);
        parcel.writeString(this.f13455i);
        parcel.writeString(this.f13456j);
        parcel.writeInt(this.f13457k);
        parcel.writeInt(this.distance);
        parcel.writeString(this.type);
        parcel.writeString(this.tag);
        parcel.writeParcelable(this.naviLocation, i11);
        parcel.writeString(this.detailUrl);
        parcel.writeDouble(this.price);
        parcel.writeString(this.shopHours);
        parcel.writeDouble(this.overallRating);
        parcel.writeDouble(this.tasteRating);
        parcel.writeDouble(this.serviceRating);
        parcel.writeDouble(this.environmentRating);
        parcel.writeDouble(this.facilityRating);
        parcel.writeDouble(this.hygieneRating);
        parcel.writeDouble(this.technologyRating);
        parcel.writeInt(this.imageNum);
        parcel.writeInt(this.grouponNum);
        parcel.writeInt(this.discountNum);
        parcel.writeInt(this.commentNum);
        parcel.writeInt(this.favoriteNum);
        parcel.writeInt(this.checkinNum);
        parcel.writeTypedList(this.f13458l);
    }

    public void setDetail(String str) {
        try {
            this.f13457k = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            this.f13457k = 0;
        }
    }
}
