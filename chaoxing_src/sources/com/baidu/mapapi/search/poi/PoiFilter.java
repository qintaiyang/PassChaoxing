package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class PoiFilter implements Parcelable {

    /* renamed from: b */
    private String f13540b;

    /* renamed from: c */
    private String f13541c;

    /* renamed from: d */
    private String f13542d;

    /* renamed from: e */
    private String f13543e;

    /* renamed from: f */
    private String f13544f;

    /* renamed from: a */
    private static Map<SortName, String> f13539a = new HashMap();
    public static final Parcelable.Creator<PoiFilter> CREATOR = new C4923a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Builder {

        /* renamed from: a */
        private String f13545a;

        /* renamed from: b */
        private String f13546b;

        /* renamed from: c */
        private String f13547c;

        /* renamed from: d */
        private String f13548d;

        /* renamed from: e */
        private String f13549e;

        public PoiFilter build() {
            return new PoiFilter(this.f13545a, this.f13546b, this.f13547c, this.f13549e, this.f13548d);
        }

        public Builder industryType(IndustryType industryType) {
            int i11 = C4924b.f13554a[industryType.ordinal()];
            if (i11 == 1) {
                this.f13545a = "hotel";
                return this;
            }
            if (i11 == 2) {
                this.f13545a = "cater";
                return this;
            }
            if (i11 != 3) {
                this.f13545a = "";
                return this;
            }
            this.f13545a = "life";
            return this;
        }

        public Builder isDiscount(boolean z11) {
            if (z11) {
                this.f13549e = "1";
                return this;
            }
            this.f13549e = "0";
            return this;
        }

        public Builder isGroupon(boolean z11) {
            if (z11) {
                this.f13548d = "1";
                return this;
            }
            this.f13548d = "0";
            return this;
        }

        public Builder sortName(SortName sortName) {
            if (!TextUtils.isEmpty(this.f13545a) && sortName != null) {
                this.f13546b = (String) PoiFilter.f13539a.get(sortName);
            }
            return this;
        }

        public Builder sortRule(int i11) {
            this.f13547c = i11 + "";
            return this;
        }

        public Builder() {
            PoiFilter.f13539a.put(SortName.HotelSortName.DEFAULT, "default");
            PoiFilter.f13539a.put(SortName.HotelSortName.HOTEL_LEVEL, "level");
            PoiFilter.f13539a.put(SortName.HotelSortName.HOTEL_PRICE, "price");
            PoiFilter.f13539a.put(SortName.HotelSortName.HOTEL_DISTANCE, "distance");
            PoiFilter.f13539a.put(SortName.HotelSortName.HOTEL_HEALTH_SCORE, "health_score");
            PoiFilter.f13539a.put(SortName.HotelSortName.HOTEL_TOTAL_SCORE, "total_score");
            PoiFilter.f13539a.put(SortName.CaterSortName.DEFAULT, "default");
            PoiFilter.f13539a.put(SortName.CaterSortName.CATER_DISTANCE, "distance");
            PoiFilter.f13539a.put(SortName.CaterSortName.CATER_PRICE, "price");
            PoiFilter.f13539a.put(SortName.CaterSortName.CATER_OVERALL_RATING, "overall_rating");
            PoiFilter.f13539a.put(SortName.CaterSortName.CATER_SERVICE_RATING, "service_rating");
            PoiFilter.f13539a.put(SortName.CaterSortName.CATER_TASTE_RATING, "taste_rating");
            PoiFilter.f13539a.put(SortName.LifeSortName.DEFAULT, "default");
            PoiFilter.f13539a.put(SortName.LifeSortName.PRICE, "price");
            PoiFilter.f13539a.put(SortName.LifeSortName.LIFE_COMMENT_RATING, "comment_num");
            PoiFilter.f13539a.put(SortName.LifeSortName.LIFE_OVERALL_RATING, "overall_rating");
            PoiFilter.f13539a.put(SortName.LifeSortName.DISTANCE, "distance");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum IndustryType {
        HOTEL,
        CATER,
        LIFE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface SortName {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum CaterSortName implements SortName {
            DEFAULT,
            CATER_PRICE,
            CATER_DISTANCE,
            CATER_TASTE_RATING,
            CATER_OVERALL_RATING,
            CATER_SERVICE_RATING
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum HotelSortName implements SortName {
            DEFAULT,
            HOTEL_PRICE,
            HOTEL_DISTANCE,
            HOTEL_TOTAL_SCORE,
            HOTEL_LEVEL,
            HOTEL_HEALTH_SCORE
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum LifeSortName implements SortName {
            DEFAULT,
            PRICE,
            DISTANCE,
            LIFE_OVERALL_RATING,
            LIFE_COMMENT_RATING
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.poi.PoiFilter$a */
    public static class C4923a implements Parcelable.Creator<PoiFilter> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter createFromParcel(Parcel parcel) {
            return new PoiFilter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter[] newArray(int i11) {
            return new PoiFilter[i11];
        }
    }

    public PoiFilter(String str, String str2, String str3, String str4, String str5) {
        this.f13540b = str;
        this.f13541c = str2;
        this.f13542d = str3;
        this.f13544f = str4;
        this.f13543e = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapapi.search.poi.PoiFilter$b */
    public static /* synthetic */ class C4924b {

        /* renamed from: a */
        static final /* synthetic */ int[] f13554a;

        static {
            int[] iArr = new int[IndustryType.values().length];
            f13554a = iArr;
            try {
                iArr[IndustryType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13554a[IndustryType.CATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13554a[IndustryType.LIFE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        if (!TextUtils.isEmpty(this.f13540b)) {
            sb2.append("industry_type:");
            sb2.append(this.f13540b);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f13541c)) {
            sb2.append("sort_name:");
            sb2.append(this.f13541c);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f13542d)) {
            sb2.append("sort_rule:");
            sb2.append(this.f13542d);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f13544f)) {
            sb2.append("discount:");
            sb2.append(this.f13544f);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(this.f13543e)) {
            sb2.append("groupon:");
            sb2.append(this.f13543e);
            sb2.append("|");
        }
        if (!TextUtils.isEmpty(sb2.toString())) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeString(this.f13540b);
        parcel.writeString(this.f13541c);
        parcel.writeString(this.f13542d);
        parcel.writeString(this.f13544f);
        parcel.writeString(this.f13543e);
    }

    public PoiFilter(Parcel parcel) {
        this.f13540b = "";
        this.f13541c = "";
        this.f13542d = "";
        this.f13543e = "";
        this.f13544f = "";
        this.f13540b = parcel.readString();
        this.f13541c = parcel.readString();
        this.f13542d = parcel.readString();
        this.f13544f = parcel.readString();
        this.f13543e = parcel.readString();
    }
}
