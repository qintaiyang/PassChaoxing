package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.location.Address;
import com.baidu.location.p143h.C4806i;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.mobile.login.C16774n;
import com.umeng.analytics.pro.C30777bt;
import com.umeng.analytics.pro.C30836f;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new Parcelable.Creator<BDLocation>() { // from class: com.baidu.location.BDLocation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation createFromParcel(Parcel parcel) {
            return new BDLocation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation[] newArray(int i11) {
            return new BDLocation[i11];
        }
    };
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_LANE_HD_LOCATION = 603;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckFlowError = 506;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;

    /* renamed from: A */
    private String f10358A;

    /* renamed from: B */
    private String f10359B;

    /* renamed from: C */
    private double f10360C;

    /* renamed from: D */
    private boolean f10361D;

    /* renamed from: E */
    private int f10362E;

    /* renamed from: F */
    private int f10363F;

    /* renamed from: G */
    private String f10364G;

    /* renamed from: H */
    private int f10365H;

    /* renamed from: I */
    private String f10366I;

    /* renamed from: J */
    private int f10367J;

    /* renamed from: K */
    private int f10368K;

    /* renamed from: L */
    private int f10369L;

    /* renamed from: M */
    private int f10370M;

    /* renamed from: N */
    private String f10371N;

    /* renamed from: O */
    private String f10372O;

    /* renamed from: P */
    private String f10373P;

    /* renamed from: Q */
    private int f10374Q;

    /* renamed from: R */
    private List<Poi> f10375R;

    /* renamed from: S */
    private String f10376S;

    /* renamed from: T */
    private String f10377T;

    /* renamed from: U */
    private String f10378U;

    /* renamed from: V */
    private Bundle f10379V;

    /* renamed from: W */
    private int f10380W;

    /* renamed from: X */
    private int f10381X;

    /* renamed from: Y */
    private long f10382Y;

    /* renamed from: Z */
    private String f10383Z;

    /* renamed from: a */
    private int f10384a;

    /* renamed from: aa */
    private String f10385aa;

    /* renamed from: ab */
    private double f10386ab;

    /* renamed from: ac */
    private double f10387ac;

    /* renamed from: ad */
    private boolean f10388ad;

    /* renamed from: ae */
    private PoiRegion f10389ae;

    /* renamed from: af */
    private float f10390af;

    /* renamed from: ag */
    private double f10391ag;

    /* renamed from: ah */
    private int f10392ah;

    /* renamed from: ai */
    private int f10393ai;

    /* renamed from: aj */
    private BDLocation f10394aj;

    /* renamed from: ak */
    private Bundle f10395ak;

    /* renamed from: al */
    private String f10396al;

    /* renamed from: am */
    private long f10397am;

    /* renamed from: b */
    private String f10398b;

    /* renamed from: c */
    private double f10399c;

    /* renamed from: d */
    private double f10400d;

    /* renamed from: e */
    private boolean f10401e;

    /* renamed from: f */
    private double f10402f;

    /* renamed from: g */
    private boolean f10403g;

    /* renamed from: h */
    private float f10404h;

    /* renamed from: i */
    private boolean f10405i;

    /* renamed from: j */
    private float f10406j;

    /* renamed from: k */
    private String f10407k;

    /* renamed from: l */
    private float f10408l;

    /* renamed from: m */
    private int f10409m;

    /* renamed from: n */
    private float f10410n;

    /* renamed from: o */
    private boolean f10411o;

    /* renamed from: p */
    private int f10412p;

    /* renamed from: q */
    private float f10413q;

    /* renamed from: r */
    private String f10414r;

    /* renamed from: s */
    private boolean f10415s;

    /* renamed from: t */
    private String f10416t;

    /* renamed from: u */
    private String f10417u;

    /* renamed from: v */
    private String f10418v;

    /* renamed from: w */
    private String f10419w;

    /* renamed from: x */
    private boolean f10420x;

    /* renamed from: y */
    private Address f10421y;

    /* renamed from: z */
    private String f10422z;

    public BDLocation() {
        this.f10384a = 0;
        this.f10398b = null;
        this.f10399c = Double.MIN_VALUE;
        this.f10400d = Double.MIN_VALUE;
        this.f10401e = false;
        this.f10402f = Double.MIN_VALUE;
        this.f10403g = false;
        this.f10404h = 0.0f;
        this.f10405i = false;
        this.f10406j = 0.0f;
        this.f10408l = 0.0f;
        this.f10409m = -1;
        this.f10410n = 0.0f;
        this.f10411o = false;
        this.f10412p = -1;
        this.f10413q = -1.0f;
        this.f10414r = null;
        this.f10415s = false;
        this.f10416t = null;
        this.f10417u = null;
        this.f10418v = null;
        this.f10419w = null;
        this.f10420x = false;
        this.f10421y = new Address.Builder().build();
        this.f10422z = null;
        this.f10358A = null;
        this.f10359B = null;
        this.f10361D = false;
        this.f10362E = 0;
        this.f10363F = 1;
        this.f10364G = null;
        this.f10366I = "";
        this.f10367J = -1;
        this.f10368K = 0;
        this.f10369L = 2;
        this.f10370M = 0;
        this.f10371N = null;
        this.f10372O = null;
        this.f10373P = null;
        this.f10374Q = -1;
        this.f10375R = null;
        this.f10376S = null;
        this.f10377T = null;
        this.f10378U = null;
        this.f10379V = new Bundle();
        this.f10380W = 0;
        this.f10381X = 0;
        this.f10382Y = 0L;
        this.f10383Z = null;
        this.f10385aa = null;
        this.f10386ab = Double.MIN_VALUE;
        this.f10387ac = Double.MIN_VALUE;
        this.f10388ad = false;
        this.f10389ae = null;
        this.f10390af = -1.0f;
        this.f10391ag = -1.0d;
        this.f10392ah = 0;
        this.f10393ai = -1;
        this.f10395ak = null;
        this.f10396al = null;
        this.f10397am = -1L;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getSatelliteNumber() {
        this.f10411o = true;
        return this.f10412p;
    }

    public void setRoadLocString(float f11, float f12, String str, String str2) {
        String str3;
        String str4 = ((double) f11) > 0.001d ? String.format("%.2f", Float.valueOf(f11)) : "";
        String str5 = ((double) f12) > 0.001d ? String.format("%.2f", Float.valueOf(f12)) : "";
        String str6 = this.f10383Z;
        if (str6 != null) {
            Locale locale = Locale.US;
            str3 = String.format(locale, "%s|%s,%s", str6, str4, str5);
            String str7 = this.f10385aa;
            if (str7 != null) {
                str3 = String.format(locale, "%s|%s", str3, str7);
            }
        } else {
            str3 = null;
        }
        if (str == null) {
            str = str3;
        } else if (str3 != null) {
            str = String.format(Locale.US, "%s|%s", str3, str);
        }
        if (str2 == null) {
            str2 = str;
        } else if (str != null) {
            str2 = String.format(Locale.US, "%s|%s", str, str2);
        }
        this.f10378U = str2;
    }

    private BDLocation(Parcel parcel) {
        this.f10384a = 0;
        this.f10398b = null;
        this.f10399c = Double.MIN_VALUE;
        this.f10400d = Double.MIN_VALUE;
        this.f10401e = false;
        this.f10402f = Double.MIN_VALUE;
        this.f10403g = false;
        this.f10404h = 0.0f;
        this.f10405i = false;
        this.f10406j = 0.0f;
        this.f10408l = 0.0f;
        this.f10409m = -1;
        this.f10410n = 0.0f;
        this.f10411o = false;
        this.f10412p = -1;
        this.f10413q = -1.0f;
        this.f10414r = null;
        this.f10415s = false;
        this.f10416t = null;
        this.f10417u = null;
        this.f10418v = null;
        this.f10419w = null;
        this.f10420x = false;
        this.f10421y = new Address.Builder().build();
        this.f10422z = null;
        this.f10358A = null;
        this.f10359B = null;
        this.f10361D = false;
        this.f10362E = 0;
        this.f10363F = 1;
        this.f10364G = null;
        this.f10366I = "";
        this.f10367J = -1;
        this.f10368K = 0;
        this.f10369L = 2;
        this.f10370M = 0;
        this.f10371N = null;
        this.f10372O = null;
        this.f10373P = null;
        this.f10374Q = -1;
        this.f10375R = null;
        this.f10376S = null;
        this.f10377T = null;
        this.f10378U = null;
        this.f10379V = new Bundle();
        this.f10380W = 0;
        this.f10381X = 0;
        this.f10382Y = 0L;
        this.f10383Z = null;
        this.f10385aa = null;
        this.f10386ab = Double.MIN_VALUE;
        this.f10387ac = Double.MIN_VALUE;
        this.f10388ad = false;
        this.f10389ae = null;
        this.f10390af = -1.0f;
        this.f10391ag = -1.0d;
        this.f10392ah = 0;
        this.f10393ai = -1;
        this.f10395ak = null;
        this.f10396al = null;
        this.f10397am = -1L;
        this.f10384a = parcel.readInt();
        this.f10398b = parcel.readString();
        this.f10397am = parcel.readLong();
        this.f10399c = parcel.readDouble();
        this.f10400d = parcel.readDouble();
        this.f10402f = parcel.readDouble();
        this.f10404h = parcel.readFloat();
        this.f10406j = parcel.readFloat();
        this.f10407k = parcel.readString();
        this.f10408l = parcel.readFloat();
        this.f10409m = parcel.readInt();
        this.f10410n = parcel.readFloat();
        this.f10412p = parcel.readInt();
        this.f10413q = parcel.readFloat();
        this.f10422z = parcel.readString();
        this.f10362E = parcel.readInt();
        this.f10358A = parcel.readString();
        this.f10359B = parcel.readString();
        this.f10360C = parcel.readDouble();
        this.f10364G = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        this.f10421y = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.f10365H = parcel.readInt();
        this.f10366I = parcel.readString();
        this.f10417u = parcel.readString();
        this.f10418v = parcel.readString();
        this.f10419w = parcel.readString();
        this.f10363F = parcel.readInt();
        this.f10376S = parcel.readString();
        this.f10367J = parcel.readInt();
        this.f10368K = parcel.readInt();
        this.f10369L = parcel.readInt();
        this.f10370M = parcel.readInt();
        this.f10371N = parcel.readString();
        this.f10372O = parcel.readString();
        this.f10373P = parcel.readString();
        this.f10374Q = parcel.readInt();
        this.f10380W = parcel.readInt();
        this.f10377T = parcel.readString();
        this.f10381X = parcel.readInt();
        this.f10378U = parcel.readString();
        this.f10383Z = parcel.readString();
        this.f10385aa = parcel.readString();
        this.f10382Y = parcel.readLong();
        this.f10386ab = parcel.readDouble();
        this.f10387ac = parcel.readDouble();
        this.f10390af = parcel.readFloat();
        this.f10391ag = parcel.readDouble();
        this.f10392ah = parcel.readInt();
        this.f10393ai = parcel.readInt();
        this.f10414r = parcel.readString();
        this.f10396al = parcel.readString();
        try {
            this.f10394aj = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e11) {
            this.f10394aj = null;
            e11.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.f10401e = zArr[0];
            this.f10403g = zArr[1];
            this.f10405i = zArr[2];
            this.f10411o = zArr[3];
            this.f10415s = zArr[4];
            this.f10420x = zArr[5];
            this.f10361D = zArr[6];
            this.f10388ad = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e12) {
            e12.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.f10375R = null;
        } else {
            this.f10375R = arrayList;
        }
        try {
            this.f10379V = parcel.readBundle();
        } catch (Exception e13) {
            e13.printStackTrace();
            this.f10379V = new Bundle();
        }
        try {
            this.f10395ak = parcel.readBundle();
        } catch (Exception e14) {
            e14.printStackTrace();
            this.f10395ak = new Bundle();
        }
        try {
            this.f10389ae = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e15) {
            this.f10389ae = null;
            e15.printStackTrace();
        }
    }

    public double getAcc() {
        return this.f10360C;
    }

    public String getAdCode() {
        return this.f10421y.adcode;
    }

    public String getAddrStr() {
        return this.f10421y.address;
    }

    public Address getAddress() {
        return this.f10421y;
    }

    public double getAltitude() {
        return this.f10402f;
    }

    public String getBuildingID() {
        return this.f10358A;
    }

    public String getBuildingName() {
        return this.f10359B;
    }

    public String getCity() {
        return this.f10421y.city;
    }

    public String getCityCode() {
        return this.f10421y.cityCode;
    }

    public String getCoorType() {
        return this.f10414r;
    }

    public String getCountry() {
        return this.f10421y.country;
    }

    public String getCountryCode() {
        return this.f10421y.countryCode;
    }

    public long getDelayTime() {
        return this.f10382Y;
    }

    @Deprecated
    public float getDerect() {
        return this.f10413q;
    }

    public float getDirection() {
        return this.f10413q;
    }

    public double getDisToRealLocation() {
        return this.f10391ag;
    }

    public String getDistrict() {
        return this.f10421y.district;
    }

    public Bundle getExtraInfo() {
        return this.f10395ak;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.f10379V;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.f10422z;
    }

    public double[] getFusionLocInfo(String str) {
        return this.f10379V.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.f10380W;
    }

    public float getGnssBiasProb() {
        return this.f10390af;
    }

    public int getGnssCheckStatus() {
        return this.f10381X;
    }

    public String getGnssProvider() {
        return this.f10396al;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.f10380W;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.f10390af;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.f10381X;
    }

    public int getInOutStatus() {
        return this.f10374Q;
    }

    public int getIndoorLocationSource() {
        return this.f10370M;
    }

    public int getIndoorLocationSurpport() {
        return this.f10368K;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.f10372O;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.f10371N;
    }

    public int getIndoorNetworkState() {
        return this.f10369L;
    }

    public String getIndoorSurpportPolygon() {
        return this.f10373P;
    }

    public double getLatitude() {
        return this.f10399c;
    }

    public int getLocType() {
        return this.f10384a;
    }

    public String getLocTypeDescription() {
        return this.f10376S;
    }

    public String getLocationDescribe() {
        return this.f10417u;
    }

    public String getLocationID() {
        return this.f10377T;
    }

    public int getLocationWhere() {
        return this.f10363F;
    }

    public double getLongitude() {
        return this.f10400d;
    }

    public int getMockGnssProbability() {
        return this.f10393ai;
    }

    public int getMockGnssStrategy() {
        return this.f10392ah;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.f10393ai;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.f10392ah;
    }

    public String getNetworkLocationType() {
        return this.f10364G;
    }

    public double getNrlLat() {
        return this.f10386ab;
    }

    public double getNrlLon() {
        return this.f10387ac;
    }

    public String getNrlResult() {
        return this.f10383Z;
    }

    @Deprecated
    public int getOperators() {
        return this.f10365H;
    }

    public List<Poi> getPoiList() {
        return this.f10375R;
    }

    public PoiRegion getPoiRegion() {
        return this.f10389ae;
    }

    public String getProvince() {
        return this.f10421y.province;
    }

    public float getRadius() {
        return this.f10406j;
    }

    public String getRetFields(String str) {
        return this.f10379V.getString(str);
    }

    public String getRoadLocString() {
        return this.f10378U;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.f10417u;
    }

    public float getSpeed() {
        return this.f10404h;
    }

    public String getStreet() {
        return this.f10421y.street;
    }

    public String getStreetNumber() {
        return this.f10421y.streetNumber;
    }

    public String getTime() {
        return this.f10398b;
    }

    public long getTimeStamp() {
        return this.f10397am;
    }

    public String getTown() {
        return this.f10421y.town;
    }

    public String getTraffic() {
        return this.f10407k;
    }

    public float getTrafficConfidence() {
        return this.f10408l;
    }

    public float getTrafficSkipProb() {
        return this.f10410n;
    }

    public int getUserIndoorState() {
        return this.f10367J;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.f10379V;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.f10379V.getString("vdr");
    }

    public String getViaductResult() {
        return this.f10385aa;
    }

    public boolean hasAddr() {
        return this.f10415s;
    }

    public boolean hasAltitude() {
        return this.f10401e;
    }

    public boolean hasRadius() {
        return this.f10405i;
    }

    public boolean hasSateNumber() {
        return this.f10411o;
    }

    public boolean hasSpeed() {
        return this.f10403g;
    }

    public boolean isCellChangeFlag() {
        return this.f10420x;
    }

    public boolean isInIndoorPark() {
        return this.f10388ad;
    }

    public boolean isIndoorLocMode() {
        return this.f10361D;
    }

    public boolean isNrlAvailable() {
        return (this.f10387ac == Double.MIN_VALUE || this.f10386ab == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.f10362E;
    }

    public int isTrafficStation() {
        return this.f10409m;
    }

    public void setAcc(double d11) {
        this.f10360C = d11;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.f10421y = address;
            this.f10415s = true;
        }
    }

    public void setAddrStr(String str) {
        this.f10416t = str;
        this.f10415s = str != null;
    }

    public void setBuildingID(String str) {
        this.f10358A = str;
    }

    public void setBuildingName(String str) {
        this.f10359B = str;
    }

    public void setCoorType(String str) {
        this.f10414r = str;
    }

    public void setDelayTime(long j11) {
        this.f10382Y = j11;
    }

    public void setDirection(float f11) {
        this.f10413q = f11;
    }

    public void setDisToRealLocation(double d11) {
        this.f10391ag = d11;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.f10379V == null) {
            this.f10379V = new Bundle();
        }
        this.f10379V.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.f10395ak = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.f10422z = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.f10379V == null) {
            this.f10379V = new Bundle();
        }
        this.f10379V.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i11) {
        this.f10380W = i11;
    }

    public void setGnssBiasProb(float f11) {
        this.f10390af = f11;
    }

    public void setGnssCheckStatus(int i11) {
        this.f10381X = i11;
    }

    public void setGnssProvider(String str) {
        this.f10396al = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i11) {
        this.f10380W = i11;
    }

    @Deprecated
    public void setGpsBiasProb(float f11) {
        this.f10390af = f11;
    }

    @Deprecated
    public void setGpsCheckStatus(int i11) {
        this.f10381X = i11;
    }

    public void setInOutStatus(int i11) {
        this.f10374Q = i11;
    }

    public void setIndoorLocMode(boolean z11) {
        this.f10361D = z11;
    }

    public void setIndoorLocationSource(int i11) {
        this.f10370M = i11;
    }

    public void setIndoorLocationSurpport(int i11) {
        this.f10368K = i11;
    }

    public void setIndoorNetworkState(int i11) {
        this.f10369L = i11;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.f10373P = str;
    }

    public void setIsInIndoorPark(boolean z11) {
        this.f10388ad = z11;
    }

    public void setIsTrafficStation(int i11) {
        this.f10409m = i11;
    }

    public void setLatitude(double d11) {
        this.f10399c = d11;
    }

    public void setLocType(int i11) {
        this.f10384a = i11;
        if (i11 == 66) {
            setLocTypeDescription("Offline location successful!");
            return;
        }
        if (i11 != 67) {
            if (i11 == 167) {
                setLocTypeDescription("NetWork location failed because baidu location service can not caculate the location!");
                return;
            }
            if (i11 == 505) {
                setLocTypeDescription("NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !");
                return;
            }
            switch (i11) {
                case 61:
                    setLocTypeDescription("GPS location successful!");
                    setUserIndoorState(0);
                    setGnssProvider("system");
                    break;
                case 62:
                    setLocTypeDescription("Location failed beacuse we can not get any loc information!");
                    break;
                case 63:
                    break;
                default:
                    switch (i11) {
                        case 69:
                            setLocTypeDescription("Location failed because the location service switch is not on");
                            break;
                        case 70:
                            setLocTypeDescription("Location failed because the location permission is not enabled");
                            break;
                        case 71:
                            setLocTypeDescription("Location failed because the location service switch is not on and the location permission is not enabled");
                            break;
                        default:
                            switch (i11) {
                                case 160:
                                    setLocTypeDescription("Coarse location successful");
                                    break;
                                case 161:
                                    setLocTypeDescription("NetWork location successful!");
                                    break;
                                case 162:
                                    setLocTypeDescription("NetWork location failed because baidu location service can not decrypt the request query, please check the so file !");
                                    break;
                                default:
                                    setLocTypeDescription("UnKnown!");
                                    break;
                            }
                    }
            }
            return;
        }
        setLocTypeDescription("Offline location failed, please check the net (wifi/cell)!");
    }

    public void setLocTypeDescription(String str) {
        this.f10376S = str;
    }

    public void setLocationDescribe(String str) {
        this.f10417u = str;
    }

    public void setLocationID(String str) {
        this.f10377T = str;
    }

    public void setLocationWhere(int i11) {
        this.f10363F = i11;
    }

    public void setLongitude(double d11) {
        this.f10400d = d11;
    }

    public void setMockGnssProbability(int i11) {
        this.f10393ai = i11;
    }

    public void setMockGnssStrategy(int i11) {
        this.f10392ah = i11;
    }

    @Deprecated
    public void setMockGpsProbability(int i11) {
        this.f10393ai = i11;
    }

    @Deprecated
    public void setMockGpsStrategy(int i11) {
        this.f10392ah = i11;
    }

    public void setNetworkLocationType(String str) {
        this.f10364G = str;
    }

    public void setNrlData(String str) {
        this.f10383Z = str;
    }

    public void setOperators(int i11) {
        this.f10365H = i11;
    }

    public void setParkAvailable(int i11) {
        this.f10362E = i11;
    }

    public void setPoiList(List<Poi> list) {
        this.f10375R = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.f10389ae = poiRegion;
    }

    public void setRadius(float f11) {
        this.f10406j = f11;
        this.f10405i = true;
    }

    public void setRetFields(String str, String str2) {
        if (this.f10379V == null) {
            this.f10379V = new Bundle();
        }
        this.f10379V.putString(str, str2);
    }

    public void setSatelliteNumber(int i11) {
        this.f10412p = i11;
    }

    public void setSpeed(float f11) {
        this.f10404h = f11;
        this.f10403g = true;
    }

    public void setTime(String str) {
        this.f10398b = str;
        setLocationID(C4806i.m13872a(str));
    }

    public void setTimeStamp(long j11) {
        this.f10397am = j11;
    }

    public void setTraffic(String str) {
        this.f10407k = str;
    }

    public void setTrafficConfidence(float f11) {
        this.f10408l = f11;
    }

    public void setTrafficSkipProb(float f11) {
        this.f10410n = f11;
    }

    public void setUserIndoorState(int i11) {
        this.f10367J = i11;
    }

    public void setVdrJsonValue(String str) {
        try {
            if (this.f10379V == null) {
                this.f10379V = new Bundle();
            }
            this.f10379V.putString("vdr", str);
        } catch (Exception unused) {
        }
    }

    public void setViaductData(String str) {
        this.f10385aa = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&altitude=" + getAltitude() + "&speed=" + getSpeed() + "&time=" + getTimeStamp() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        parcel.writeInt(this.f10384a);
        parcel.writeString(this.f10398b);
        parcel.writeLong(this.f10397am);
        parcel.writeDouble(this.f10399c);
        parcel.writeDouble(this.f10400d);
        parcel.writeDouble(this.f10402f);
        parcel.writeFloat(this.f10404h);
        parcel.writeFloat(this.f10406j);
        parcel.writeString(this.f10407k);
        parcel.writeFloat(this.f10408l);
        parcel.writeInt(this.f10409m);
        parcel.writeFloat(this.f10410n);
        parcel.writeInt(this.f10412p);
        parcel.writeFloat(this.f10413q);
        parcel.writeString(this.f10422z);
        parcel.writeInt(this.f10362E);
        parcel.writeString(this.f10358A);
        parcel.writeString(this.f10359B);
        parcel.writeDouble(this.f10360C);
        parcel.writeString(this.f10364G);
        parcel.writeString(this.f10421y.province);
        parcel.writeString(this.f10421y.city);
        parcel.writeString(this.f10421y.district);
        parcel.writeString(this.f10421y.street);
        parcel.writeString(this.f10421y.streetNumber);
        parcel.writeString(this.f10421y.cityCode);
        parcel.writeString(this.f10421y.address);
        parcel.writeString(this.f10421y.country);
        parcel.writeString(this.f10421y.countryCode);
        parcel.writeString(this.f10421y.adcode);
        parcel.writeString(this.f10421y.town);
        parcel.writeInt(this.f10365H);
        parcel.writeString(this.f10366I);
        parcel.writeString(this.f10417u);
        parcel.writeString(this.f10418v);
        parcel.writeString(this.f10419w);
        parcel.writeInt(this.f10363F);
        parcel.writeString(this.f10376S);
        parcel.writeInt(this.f10367J);
        parcel.writeInt(this.f10368K);
        parcel.writeInt(this.f10369L);
        parcel.writeInt(this.f10370M);
        parcel.writeString(this.f10371N);
        parcel.writeString(this.f10372O);
        parcel.writeString(this.f10373P);
        parcel.writeInt(this.f10374Q);
        parcel.writeInt(this.f10380W);
        parcel.writeString(this.f10377T);
        parcel.writeInt(this.f10381X);
        parcel.writeString(this.f10378U);
        parcel.writeString(this.f10383Z);
        parcel.writeString(this.f10385aa);
        parcel.writeLong(this.f10382Y);
        parcel.writeDouble(this.f10386ab);
        parcel.writeDouble(this.f10387ac);
        parcel.writeFloat(this.f10390af);
        parcel.writeDouble(this.f10391ag);
        parcel.writeInt(this.f10392ah);
        parcel.writeInt(this.f10393ai);
        parcel.writeString(this.f10414r);
        parcel.writeString(this.f10396al);
        parcel.writeParcelable(this.f10394aj, i11);
        parcel.writeBooleanArray(new boolean[]{this.f10401e, this.f10403g, this.f10405i, this.f10411o, this.f10415s, this.f10420x, this.f10361D, this.f10388ad});
        parcel.writeList(this.f10375R);
        parcel.writeBundle(this.f10379V);
        parcel.writeBundle(this.f10395ak);
        parcel.writeParcelable(this.f10389ae, i11);
    }

    /* renamed from: a */
    private void m12759a(Boolean bool) {
        this.f10420x = bool.booleanValue();
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.f10394aj;
        }
        return null;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.f10394aj = bDLocation;
        }
    }

    public BDLocation(BDLocation bDLocation) {
        this.f10384a = 0;
        ArrayList arrayList = null;
        this.f10398b = null;
        this.f10399c = Double.MIN_VALUE;
        this.f10400d = Double.MIN_VALUE;
        this.f10401e = false;
        this.f10402f = Double.MIN_VALUE;
        this.f10403g = false;
        this.f10404h = 0.0f;
        this.f10405i = false;
        this.f10406j = 0.0f;
        this.f10408l = 0.0f;
        this.f10409m = -1;
        this.f10410n = 0.0f;
        this.f10411o = false;
        this.f10412p = -1;
        this.f10413q = -1.0f;
        this.f10414r = null;
        this.f10415s = false;
        this.f10416t = null;
        this.f10417u = null;
        this.f10418v = null;
        this.f10419w = null;
        this.f10420x = false;
        this.f10421y = new Address.Builder().build();
        this.f10422z = null;
        this.f10358A = null;
        this.f10359B = null;
        this.f10361D = false;
        this.f10362E = 0;
        this.f10363F = 1;
        this.f10364G = null;
        this.f10366I = "";
        this.f10367J = -1;
        this.f10368K = 0;
        this.f10369L = 2;
        this.f10370M = 0;
        this.f10371N = null;
        this.f10372O = null;
        this.f10373P = null;
        this.f10374Q = -1;
        this.f10375R = null;
        this.f10376S = null;
        this.f10377T = null;
        this.f10378U = null;
        this.f10379V = new Bundle();
        this.f10380W = 0;
        this.f10381X = 0;
        this.f10382Y = 0L;
        this.f10383Z = null;
        this.f10385aa = null;
        this.f10386ab = Double.MIN_VALUE;
        this.f10387ac = Double.MIN_VALUE;
        this.f10388ad = false;
        this.f10389ae = null;
        this.f10390af = -1.0f;
        this.f10391ag = -1.0d;
        this.f10392ah = 0;
        this.f10393ai = -1;
        this.f10395ak = null;
        this.f10396al = null;
        this.f10397am = -1L;
        this.f10384a = bDLocation.f10384a;
        this.f10398b = bDLocation.f10398b;
        this.f10397am = bDLocation.f10397am;
        this.f10399c = bDLocation.f10399c;
        this.f10400d = bDLocation.f10400d;
        this.f10401e = bDLocation.f10401e;
        this.f10402f = bDLocation.f10402f;
        this.f10403g = bDLocation.f10403g;
        this.f10404h = bDLocation.f10404h;
        this.f10405i = bDLocation.f10405i;
        this.f10406j = bDLocation.f10406j;
        this.f10407k = bDLocation.f10407k;
        this.f10408l = bDLocation.f10408l;
        this.f10409m = bDLocation.f10409m;
        this.f10410n = bDLocation.f10410n;
        this.f10411o = bDLocation.f10411o;
        this.f10412p = bDLocation.f10412p;
        this.f10413q = bDLocation.f10413q;
        this.f10414r = bDLocation.f10414r;
        this.f10415s = bDLocation.f10415s;
        this.f10416t = bDLocation.f10416t;
        this.f10420x = bDLocation.f10420x;
        this.f10421y = new Address.Builder().country(bDLocation.f10421y.country).countryCode(bDLocation.f10421y.countryCode).province(bDLocation.f10421y.province).city(bDLocation.f10421y.city).cityCode(bDLocation.f10421y.cityCode).district(bDLocation.f10421y.district).street(bDLocation.f10421y.street).streetNumber(bDLocation.f10421y.streetNumber).adcode(bDLocation.f10421y.adcode).town(bDLocation.f10421y.town).build();
        this.f10422z = bDLocation.f10422z;
        this.f10358A = bDLocation.f10358A;
        this.f10359B = bDLocation.f10359B;
        this.f10360C = bDLocation.f10360C;
        this.f10363F = bDLocation.f10363F;
        this.f10362E = bDLocation.f10362E;
        this.f10361D = bDLocation.f10361D;
        this.f10364G = bDLocation.f10364G;
        this.f10365H = bDLocation.f10365H;
        this.f10366I = bDLocation.f10366I;
        this.f10417u = bDLocation.f10417u;
        this.f10418v = bDLocation.f10418v;
        this.f10419w = bDLocation.f10419w;
        this.f10367J = bDLocation.f10367J;
        this.f10368K = bDLocation.f10368K;
        this.f10369L = bDLocation.f10368K;
        this.f10370M = bDLocation.f10370M;
        this.f10371N = bDLocation.f10371N;
        this.f10372O = bDLocation.f10372O;
        this.f10373P = bDLocation.f10373P;
        this.f10374Q = bDLocation.f10374Q;
        this.f10380W = bDLocation.f10380W;
        this.f10378U = bDLocation.f10378U;
        this.f10383Z = bDLocation.f10383Z;
        this.f10385aa = bDLocation.f10385aa;
        this.f10386ab = bDLocation.f10386ab;
        this.f10387ac = bDLocation.f10387ac;
        this.f10382Y = bDLocation.f10382Y;
        this.f10391ag = bDLocation.f10391ag;
        this.f10392ah = bDLocation.f10392ah;
        this.f10393ai = bDLocation.f10393ai;
        this.f10394aj = bDLocation.f10394aj;
        this.f10377T = bDLocation.f10377T;
        if (bDLocation.f10375R != null) {
            arrayList = new ArrayList();
            for (int i11 = 0; i11 < bDLocation.f10375R.size(); i11++) {
                Poi poi = bDLocation.f10375R.get(i11);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.f10375R = arrayList;
        this.f10376S = bDLocation.f10376S;
        this.f10379V = bDLocation.f10379V;
        this.f10381X = bDLocation.f10381X;
        this.f10388ad = bDLocation.f10388ad;
        this.f10389ae = bDLocation.f10389ae;
        this.f10390af = bDLocation.f10390af;
        this.f10395ak = bDLocation.f10395ak;
        this.f10396al = bDLocation.f10396al;
    }

    /* JADX WARN: Removed duplicated region for block: B:224:0x04f7 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0530  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0549 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0564 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0585 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:244:0x05a0 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x05bb A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05d6 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x05e8 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:309:0x0701 A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x070c A[Catch: Error -> 0x0158, Exception -> 0x015b, TRY_LEAVE, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0716 A[Catch: Error -> 0x0158, Exception -> 0x0726, TryCatch #11 {Error -> 0x0158, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:19:0x0165, B:20:0x016c, B:22:0x0172, B:23:0x017e, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:102:0x0363, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:266:0x0616, B:268:0x0626, B:270:0x0637, B:275:0x0642, B:276:0x0645, B:278:0x064e, B:279:0x0660, B:281:0x0669, B:282:0x0672, B:284:0x067b, B:285:0x0684, B:287:0x068d, B:288:0x0697, B:290:0x06a0, B:292:0x06b2, B:294:0x06bd, B:296:0x06c1, B:298:0x06d1, B:300:0x06da, B:302:0x06e7, B:303:0x06eb, B:304:0x06f0, B:307:0x06f8, B:309:0x0701, B:311:0x0710, B:313:0x0716, B:314:0x0722, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:148:0x0457, B:150:0x0462, B:162:0x0477, B:168:0x0481, B:176:0x048c, B:184:0x0497, B:192:0x04a1, B:200:0x04ae, B:208:0x04bd, B:216:0x04ce, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0722 A[Catch: Error -> 0x0158, Exception -> 0x0726, TRY_LEAVE, TryCatch #11 {Error -> 0x0158, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:19:0x0165, B:20:0x016c, B:22:0x0172, B:23:0x017e, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:102:0x0363, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:266:0x0616, B:268:0x0626, B:270:0x0637, B:275:0x0642, B:276:0x0645, B:278:0x064e, B:279:0x0660, B:281:0x0669, B:282:0x0672, B:284:0x067b, B:285:0x0684, B:287:0x068d, B:288:0x0697, B:290:0x06a0, B:292:0x06b2, B:294:0x06bd, B:296:0x06c1, B:298:0x06d1, B:300:0x06da, B:302:0x06e7, B:303:0x06eb, B:304:0x06f0, B:307:0x06f8, B:309:0x0701, B:311:0x0710, B:313:0x0716, B:314:0x0722, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:148:0x0457, B:150:0x0462, B:162:0x0477, B:168:0x0481, B:176:0x048c, B:184:0x0497, B:192:0x04a1, B:200:0x04ae, B:208:0x04bd, B:216:0x04ce, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:317:0x072a A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:318:0x072e A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:321:0x073a A[Catch: Error -> 0x0158, Exception -> 0x015b, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:324:0x074c A[Catch: Error -> 0x0158, Exception -> 0x015b, TRY_LEAVE, TryCatch #9 {Exception -> 0x015b, blocks: (B:7:0x00b5, B:10:0x00f7, B:12:0x0150, B:17:0x015f, B:24:0x0182, B:26:0x0186, B:27:0x018b, B:30:0x0194, B:32:0x01c3, B:33:0x01ca, B:35:0x01d3, B:36:0x01e1, B:38:0x01ea, B:39:0x01f4, B:41:0x01fd, B:42:0x020b, B:45:0x0217, B:47:0x0227, B:49:0x0234, B:50:0x0237, B:51:0x0239, B:53:0x0242, B:54:0x0256, B:56:0x025c, B:58:0x027e, B:60:0x028a, B:62:0x0290, B:64:0x0299, B:65:0x02a6, B:66:0x02a8, B:68:0x02b1, B:70:0x02be, B:71:0x02c0, B:73:0x02c9, B:75:0x02d9, B:77:0x02e5, B:79:0x02ee, B:81:0x02fa, B:83:0x0303, B:85:0x030f, B:87:0x0318, B:89:0x0324, B:91:0x032d, B:93:0x0339, B:94:0x0342, B:96:0x034b, B:98:0x0358, B:99:0x035a, B:106:0x036e, B:108:0x0377, B:110:0x0380, B:112:0x0389, B:114:0x0392, B:116:0x039b, B:118:0x03a4, B:120:0x03ad, B:122:0x03b6, B:124:0x03bf, B:127:0x03cb, B:129:0x03d4, B:131:0x03e0, B:133:0x03e9, B:135:0x03f5, B:137:0x03fe, B:139:0x040a, B:141:0x0413, B:142:0x041a, B:144:0x0423, B:224:0x04f7, B:227:0x0540, B:229:0x0549, B:231:0x0558, B:232:0x055b, B:234:0x0564, B:236:0x0571, B:237:0x057c, B:239:0x0585, B:241:0x0594, B:242:0x0597, B:244:0x05a0, B:246:0x05af, B:247:0x05b2, B:249:0x05bb, B:251:0x05ca, B:252:0x05cd, B:254:0x05d6, B:255:0x05df, B:257:0x05e8, B:262:0x05ff, B:260:0x05f6, B:263:0x0603, B:264:0x060d, B:307:0x06f8, B:309:0x0701, B:315:0x0726, B:317:0x072a, B:319:0x0731, B:321:0x073a, B:322:0x0743, B:324:0x074c, B:338:0x0783, B:339:0x0786, B:348:0x07bd, B:318:0x072e, B:310:0x070c, B:306:0x06f5, B:222:0x04e6, B:226:0x0533, B:356:0x07d1, B:357:0x07d6), top: B:384:0x00b5 }] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x077f A[Catch: all -> 0x0782, TRY_LEAVE, TryCatch #1 {all -> 0x0782, blocks: (B:327:0x0757, B:329:0x075d, B:331:0x0763, B:333:0x0767, B:335:0x077f), top: B:369:0x0757 }] */
    /* JADX WARN: Removed duplicated region for block: B:381:0x0616 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:392:0x078f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:408:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public BDLocation(String str) throws JSONException, NumberFormatException {
        ?? r22;
        JSONObject jSONObject;
        boolean z11;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String string;
        String str12;
        String str13;
        boolean z12;
        String str14;
        String str15;
        String string2;
        String str16;
        String string3;
        String str17;
        String[] strArrSplit;
        int iIntValue;
        this.f10384a = 0;
        this.f10398b = null;
        this.f10399c = Double.MIN_VALUE;
        this.f10400d = Double.MIN_VALUE;
        this.f10401e = false;
        this.f10402f = Double.MIN_VALUE;
        this.f10403g = false;
        this.f10404h = 0.0f;
        this.f10405i = false;
        this.f10406j = 0.0f;
        this.f10408l = 0.0f;
        this.f10409m = -1;
        this.f10410n = 0.0f;
        this.f10411o = false;
        this.f10412p = -1;
        this.f10413q = -1.0f;
        this.f10414r = null;
        this.f10415s = false;
        this.f10416t = null;
        this.f10417u = null;
        this.f10418v = null;
        this.f10419w = null;
        this.f10420x = false;
        this.f10421y = new Address.Builder().build();
        this.f10422z = null;
        this.f10358A = null;
        this.f10359B = null;
        this.f10361D = false;
        this.f10362E = 0;
        this.f10363F = 1;
        this.f10364G = null;
        this.f10366I = "";
        this.f10367J = -1;
        this.f10368K = 0;
        this.f10369L = 2;
        this.f10370M = 0;
        this.f10371N = null;
        this.f10372O = null;
        this.f10373P = null;
        this.f10374Q = -1;
        this.f10375R = null;
        this.f10376S = null;
        this.f10377T = null;
        this.f10378U = null;
        this.f10379V = new Bundle();
        this.f10380W = 0;
        this.f10381X = 0;
        this.f10382Y = 0L;
        this.f10383Z = null;
        this.f10385aa = null;
        this.f10386ab = Double.MIN_VALUE;
        this.f10387ac = Double.MIN_VALUE;
        this.f10388ad = false;
        this.f10389ae = null;
        this.f10390af = -1.0f;
        this.f10391ag = -1.0d;
        this.f10392ah = 0;
        this.f10393ai = -1;
        this.f10395ak = null;
        this.f10396al = null;
        this.f10397am = -1L;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject jSONObject3 = jSONObject2.getJSONObject("result");
                int i11 = Integer.parseInt(jSONObject3.getString("error"));
                setLocType(i11);
                setTime(jSONObject3.getString("time"));
                if (i11 == 61) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject("content");
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("point");
                    setLatitude(Double.parseDouble(jSONObject5.getString("y")));
                    setLongitude(Double.parseDouble(jSONObject5.getString("x")));
                    setRadius(Float.parseFloat(jSONObject4.getString("radius")));
                    setSpeed(Float.parseFloat(jSONObject4.getString("s")));
                    setDirection(Float.parseFloat(jSONObject4.getString("d")));
                    setSatelliteNumber(Integer.parseInt(jSONObject4.getString(C16774n.f59671j)));
                    if (jSONObject4.has("is_mock")) {
                        setMockGpsStrategy(jSONObject4.getInt("is_mock"));
                    }
                    if (jSONObject4.has("h")) {
                        try {
                            setAltitude(jSONObject4.getDouble("h"));
                        } catch (Exception unused) {
                        }
                    }
                    try {
                        if (jSONObject4.has("in_cn")) {
                            setLocationWhere(Integer.parseInt(jSONObject4.getString("in_cn")));
                        } else {
                            setLocationWhere(1);
                        }
                    } catch (Exception unused2) {
                    }
                    if (this.f10363F == 0) {
                        setCoorType("wgs84");
                        return;
                    }
                } else {
                    if (i11 == 161) {
                        JSONObject jSONObject6 = jSONObject2.getJSONObject("content");
                        JSONObject jSONObject7 = jSONObject6.getJSONObject("point");
                        setLatitude(Double.parseDouble(jSONObject7.getString("y")));
                        setLongitude(Double.parseDouble(jSONObject7.getString("x")));
                        setRadius(Float.parseFloat(jSONObject6.getString("radius")));
                        if (jSONObject6.has(C30836f.f118313F)) {
                            setTraffic(jSONObject6.getString(C30836f.f118313F));
                        }
                        if (jSONObject6.has("traffic_prop")) {
                            setTrafficConfidence(Float.parseFloat(jSONObject6.optString("traffic_prop")));
                        }
                        if (jSONObject6.has("is_station")) {
                            setIsTrafficStation(jSONObject6.optInt("is_station"));
                        }
                        if (jSONObject6.has("traffic_skip_prop")) {
                            setTrafficSkipProb(Float.parseFloat(jSONObject6.optString("traffic_skip_prop")));
                        }
                        if (jSONObject6.has("sema")) {
                            JSONObject jSONObject8 = jSONObject6.getJSONObject("sema");
                            if (jSONObject8.has("aptag")) {
                                String string4 = jSONObject8.getString("aptag");
                                if (!TextUtils.isEmpty(string4)) {
                                    this.f10417u = string4;
                                } else {
                                    this.f10417u = "";
                                }
                            }
                            if (jSONObject8.has("aptagd")) {
                                JSONArray jSONArray = jSONObject8.getJSONObject("aptagd").getJSONArray("pois");
                                ArrayList arrayList = new ArrayList();
                                for (int i12 = 0; i12 < jSONArray.length(); i12++) {
                                    JSONObject jSONObject9 = jSONArray.getJSONObject(i12);
                                    arrayList.add(new Poi(jSONObject9.getString("pid"), jSONObject9.getString("pname"), jSONObject9.getDouble("pr"), jSONObject9.has("tags") ? jSONObject9.getString("tags") : "", jSONObject9.has("addr") ? jSONObject9.getString("addr") : ""));
                                }
                                this.f10375R = arrayList;
                            }
                            if (jSONObject8.has("poiregion")) {
                                String string5 = jSONObject8.getString("poiregion");
                                if (!TextUtils.isEmpty(string5)) {
                                    this.f10418v = string5;
                                }
                            }
                            if (jSONObject8.has("poi_regions")) {
                                JSONObject jSONObject10 = jSONObject8.getJSONObject("poi_regions");
                                this.f10389ae = new PoiRegion(jSONObject10.has("direction_desc") ? jSONObject10.getString("direction_desc") : "", jSONObject10.has("name") ? jSONObject10.getString("name") : "", jSONObject10.has("tag") ? jSONObject10.getString("tag") : "", jSONObject10.has("uid") ? jSONObject10.getString("uid") : "", jSONObject10.has(MapBundleKey.MapObjKey.OBJ_BID) ? jSONObject10.getString(MapBundleKey.MapObjKey.OBJ_BID) : "");
                            }
                            if (jSONObject8.has("regular")) {
                                String string6 = jSONObject8.getString("regular");
                                if (!TextUtils.isEmpty(string6)) {
                                    this.f10419w = string6;
                                }
                            }
                        }
                        if (jSONObject6.has("addr")) {
                            try {
                                jSONObject = jSONObject6.getJSONObject("addr");
                                z11 = true;
                            } catch (Exception unused3) {
                                jSONObject = null;
                                z11 = false;
                            }
                            if (jSONObject != null) {
                                String string7 = jSONObject.has("city") ? jSONObject.getString("city") : "";
                                String string8 = jSONObject.has("city_code") ? jSONObject.getString("city_code") : "";
                                string = jSONObject.has(C30777bt.f117938O) ? jSONObject.getString(C30777bt.f117938O) : "";
                                String string9 = jSONObject.has("country_code") ? jSONObject.getString("country_code") : "";
                                String string10 = jSONObject.has("province") ? jSONObject.getString("province") : "";
                                String str18 = string7;
                                String string11 = jSONObject.has("district") ? jSONObject.getString("district") : "";
                                String string12 = jSONObject.has("street") ? jSONObject.getString("street") : "";
                                String string13 = jSONObject.has("street_number") ? jSONObject.getString("street_number") : "";
                                String string14 = jSONObject.has("adcode") ? jSONObject.getString("adcode") : "";
                                if (jSONObject.has("town")) {
                                    string2 = jSONObject.getString("town");
                                    str12 = string9;
                                    str5 = string11;
                                    str15 = "x";
                                    String str19 = string12;
                                    z12 = z11;
                                    str2 = string10;
                                    str7 = string8;
                                    str3 = str19;
                                    str10 = str18;
                                    str11 = "y";
                                    str13 = string14;
                                    str6 = string13;
                                    if (z12) {
                                        str16 = ",";
                                        this.f10421y = new Address.Builder().country(string).countryCode(str12).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str13).town(string2).build();
                                        this.f10415s = true;
                                    } else {
                                        str16 = ",";
                                    }
                                } else {
                                    String str20 = string12;
                                    z12 = z11;
                                    str2 = string10;
                                    str7 = string8;
                                    str3 = str20;
                                    str10 = str18;
                                    str12 = string9;
                                    str11 = "y";
                                    str13 = string14;
                                    str5 = string11;
                                    str6 = string13;
                                    str15 = "x";
                                    string2 = null;
                                    if (z12) {
                                    }
                                }
                            } else {
                                try {
                                    String[] strArrSplit2 = jSONObject6.getString("addr").split(",");
                                    int length = strArrSplit2.length;
                                    str2 = length > 0 ? strArrSplit2[0] : null;
                                    if (length > 1) {
                                        try {
                                            str4 = strArrSplit2[1];
                                        } catch (Exception e11) {
                                            e = e11;
                                            str3 = null;
                                            str4 = null;
                                            str5 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str4 = null;
                                    }
                                    if (length > 2) {
                                        try {
                                            str5 = strArrSplit2[2];
                                        } catch (Exception e12) {
                                            e = e12;
                                            str3 = null;
                                            str5 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str5 = null;
                                    }
                                    if (length > 3) {
                                        try {
                                            str3 = strArrSplit2[3];
                                        } catch (Exception e13) {
                                            e = e13;
                                            str3 = null;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                                str17 = str16;
                                                try {
                                                    if (string3.contains(str17)) {
                                                        iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
                                                        Integer.valueOf(strArrSplit[1]).getClass();
                                                        if (iIntValue > 0) {
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th2.printStackTrace();
                                                }
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str3 = null;
                                    }
                                    if (length > 4) {
                                        try {
                                            str6 = strArrSplit2[4];
                                        } catch (Exception e14) {
                                            e = e14;
                                            str6 = null;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str6 = null;
                                    }
                                    if (length > 5) {
                                        try {
                                            str7 = strArrSplit2[5];
                                        } catch (Exception e15) {
                                            e = e15;
                                            str7 = null;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str7 = null;
                                    }
                                    String str21 = str2;
                                    if (length > 6) {
                                        try {
                                            str8 = strArrSplit2[6];
                                        } catch (Exception e16) {
                                            e = e16;
                                            str2 = str21;
                                            str8 = null;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str8 = null;
                                    }
                                    if (length > 7) {
                                        try {
                                            str9 = strArrSplit2[7];
                                        } catch (Exception e17) {
                                            e = e17;
                                            str2 = str21;
                                            str9 = null;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str9 = null;
                                    }
                                    if (length > 8) {
                                        try {
                                            str14 = strArrSplit2[8];
                                        } catch (Exception e18) {
                                            e = e18;
                                            str2 = str21;
                                            e.printStackTrace();
                                            str10 = str4;
                                            str11 = "y";
                                            string = str8;
                                            str12 = str9;
                                            str13 = null;
                                            z12 = false;
                                            str15 = "x";
                                            string2 = null;
                                            if (z12) {
                                            }
                                            if (jSONObject6.has("floor")) {
                                            }
                                            if (jSONObject6.has("indoor")) {
                                            }
                                            if (jSONObject6.has("loctp")) {
                                            }
                                            if (jSONObject6.has("bldgid")) {
                                            }
                                            if (jSONObject6.has("bldg")) {
                                            }
                                            if (jSONObject6.has("acc")) {
                                            }
                                            if (jSONObject6.has("ibav")) {
                                            }
                                            if (jSONObject6.has("indoorflags")) {
                                            }
                                            if (jSONObject6.has("gpscs")) {
                                            }
                                            if (jSONObject6.has("in_cn")) {
                                            }
                                            if (this.f10363F == 0) {
                                            }
                                            if (jSONObject6.has("navi")) {
                                            }
                                            if (jSONObject6.has("navi_client")) {
                                            }
                                            if (jSONObject6.has("nrl_point")) {
                                            }
                                        }
                                    } else {
                                        str14 = null;
                                    }
                                    str2 = str21;
                                    str10 = str4;
                                    str11 = "y";
                                    string = str8;
                                    str13 = str14;
                                    str15 = "x";
                                    str12 = str9;
                                    string2 = null;
                                    z12 = true;
                                } catch (Exception e19) {
                                    e = e19;
                                    str2 = null;
                                }
                                if (z12) {
                                }
                            }
                        } else {
                            str16 = ",";
                            str11 = "y";
                            str15 = "x";
                            this.f10415s = false;
                            setAddrStr(null);
                        }
                        if (jSONObject6.has("floor")) {
                            String string15 = jSONObject6.getString("floor");
                            this.f10422z = string15;
                            if (TextUtils.isEmpty(string15)) {
                                this.f10422z = null;
                            }
                        }
                        if (jSONObject6.has("indoor")) {
                            String string16 = jSONObject6.getString("indoor");
                            if (!TextUtils.isEmpty(string16)) {
                                setUserIndoorState(Integer.valueOf(string16).intValue());
                            }
                        }
                        if (jSONObject6.has("loctp")) {
                            String string17 = jSONObject6.getString("loctp");
                            this.f10364G = string17;
                            if (TextUtils.isEmpty(string17)) {
                                this.f10364G = null;
                            }
                        }
                        if (jSONObject6.has("bldgid")) {
                            String string18 = jSONObject6.getString("bldgid");
                            this.f10358A = string18;
                            if (TextUtils.isEmpty(string18)) {
                                this.f10358A = null;
                            }
                        }
                        if (jSONObject6.has("bldg")) {
                            String string19 = jSONObject6.getString("bldg");
                            this.f10359B = string19;
                            if (TextUtils.isEmpty(string19)) {
                                this.f10359B = null;
                            }
                        }
                        if (jSONObject6.has("acc")) {
                            this.f10360C = jSONObject6.getDouble("acc");
                        }
                        if (jSONObject6.has("ibav")) {
                            String string20 = jSONObject6.getString("ibav");
                            if (!TextUtils.isEmpty(string20) && !string20.equals("0")) {
                                this.f10362E = Integer.valueOf(string20).intValue();
                            } else {
                                this.f10362E = 0;
                            }
                        }
                        if (jSONObject6.has("indoorflags")) {
                            try {
                                JSONObject jSONObject11 = jSONObject6.getJSONObject("indoorflags");
                                if (jSONObject11.has("area")) {
                                    int iIntValue2 = Integer.valueOf(jSONObject11.getString("area")).intValue();
                                    if (iIntValue2 == 0) {
                                        setIndoorLocationSurpport(2);
                                    } else if (iIntValue2 == 1) {
                                        setIndoorLocationSurpport(1);
                                    }
                                }
                                if (jSONObject11.has("support")) {
                                    setIndoorLocationSource(Integer.valueOf(jSONObject11.getString("support")).intValue());
                                }
                                if (jSONObject11.has("inbldg")) {
                                    this.f10371N = jSONObject11.getString("inbldg");
                                }
                                if (jSONObject11.has("inbldgid")) {
                                    this.f10372O = jSONObject11.getString("inbldgid");
                                }
                                if (jSONObject11.has("polygon")) {
                                    setIndoorSurpportPolygon(jSONObject11.getString("polygon"));
                                }
                                if (jSONObject11.has("ret_fields")) {
                                    try {
                                        for (String str22 : jSONObject11.getString("ret_fields").split("\\|")) {
                                            String[] strArrSplit3 = str22.split("=");
                                            if (strArrSplit3 != null && strArrSplit3.length >= 2) {
                                                this.f10379V.putString(strArrSplit3[0], strArrSplit3[1]);
                                            }
                                        }
                                    } catch (Exception unused4) {
                                    }
                                }
                                if (jSONObject11.has("inout_ble")) {
                                    int iOptInt = jSONObject11.optInt("inout_ble");
                                    setInOutStatus(iOptInt);
                                    if (iOptInt == 1) {
                                        setIsInIndoorPark(true);
                                    } else {
                                        setIsInIndoorPark(false);
                                    }
                                } else {
                                    setInOutStatus(-1);
                                }
                            } catch (Exception e21) {
                                e21.printStackTrace();
                            }
                        }
                        if (jSONObject6.has("gpscs")) {
                            setGpsCheckStatus(jSONObject6.getInt("gpscs"));
                        } else {
                            setGpsCheckStatus(0);
                        }
                        try {
                            if (jSONObject6.has("in_cn")) {
                                setLocationWhere(Integer.parseInt(jSONObject6.getString("in_cn")));
                            } else {
                                setLocationWhere(1);
                            }
                        } catch (Exception unused5) {
                        }
                        if (this.f10363F == 0) {
                            setCoorType("wgs84");
                        } else {
                            setCoorType("gcj02");
                        }
                        if (jSONObject6.has("navi")) {
                            this.f10383Z = jSONObject6.getString("navi");
                        }
                        if (jSONObject6.has("navi_client") && (string3 = jSONObject6.getString("navi_client")) != null) {
                            str17 = str16;
                            if (string3.contains(str17) && (strArrSplit = string3.split(str17)) != null && strArrSplit.length >= 2) {
                                iIntValue = Integer.valueOf(strArrSplit[0]).intValue();
                                Integer.valueOf(strArrSplit[1]).getClass();
                                if (iIntValue > 0) {
                                    this.f10388ad = true;
                                }
                            }
                        }
                        if (jSONObject6.has("nrl_point")) {
                            try {
                                JSONObject jSONObject12 = jSONObject6.getJSONObject("nrl_point");
                                String str23 = str15;
                                if (jSONObject12.has(str23)) {
                                    String str24 = str11;
                                    if (jSONObject12.has(str24)) {
                                        this.f10386ab = Double.parseDouble(jSONObject12.getString(str24));
                                        this.f10387ac = Double.parseDouble(jSONObject12.getString(str23));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            } catch (Throwable unused6) {
                                this.f10386ab = Double.MIN_VALUE;
                                this.f10387ac = Double.MIN_VALUE;
                                return;
                            }
                        }
                        return;
                    }
                    if (i11 != 66 && i11 != 68) {
                        if (i11 == 167) {
                            setLocationWhere(2);
                            return;
                        }
                        return;
                    }
                    JSONObject jSONObject13 = jSONObject2.getJSONObject("content");
                    JSONObject jSONObject14 = jSONObject13.getJSONObject("point");
                    setLatitude(Double.parseDouble(jSONObject14.getString("y")));
                    setLongitude(Double.parseDouble(jSONObject14.getString("x")));
                    setRadius(Float.parseFloat(jSONObject13.getString("radius")));
                    m12759a(Boolean.valueOf(Boolean.parseBoolean(jSONObject13.getString("isCellChanged"))));
                }
                setCoorType("gcj02");
            } catch (Exception e22) {
                r22 = 0;
                e22.printStackTrace();
                this.f10384a = r22;
                this.f10415s = r22;
            }
        } catch (Error e23) {
            e23.printStackTrace();
            r22 = 0;
            this.f10384a = r22;
            this.f10415s = r22;
        }
    }

    public void setAltitude(double d11) {
        if (d11 < 9999.0d) {
            this.f10402f = d11;
            this.f10401e = true;
        }
    }
}
