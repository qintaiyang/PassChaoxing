package com.baidu.location.p138e;

import android.database.Cursor;
import android.database.MatrixCursor;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.p139f.C4717a;
import com.baidu.location.p139f.C4768f;
import com.baidu.location.p139f.C4776k;
import com.baidu.location.p143h.C4797b;
import com.baidu.location.p143h.C4806i;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p951t.C40111a;

/* renamed from: com.baidu.location.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4713e {

    /* renamed from: a */
    private static final String[] f11349a = {"CoorType", "Time", "LocType", "Longitude", "Latitude", "Radius", "NetworkLocationType", "Country", "CountryCode", "Province", "City", "CityCode", "District", "Street", "StreetNumber", "PoiList", "LocationDescription"};

    /* renamed from: com.baidu.location.e.e$a */
    public static final class a {

        /* renamed from: a */
        final String f11350a;

        /* renamed from: b */
        final String f11351b;

        /* renamed from: c */
        final boolean f11352c;

        /* renamed from: d */
        final boolean f11353d;

        /* renamed from: e */
        final boolean f11354e;

        /* renamed from: f */
        final int f11355f;

        /* renamed from: g */
        final BDLocation f11356g;

        /* renamed from: h */
        final boolean f11357h;

        /* renamed from: i */
        final LinkedHashMap<String, Integer> f11358i;

        public a(String[] strArr) {
            boolean z11;
            String str;
            String[] strArr2;
            String[] strArr3 = strArr;
            int iIntValue = 8;
            if (strArr3 == null) {
                this.f11350a = null;
                this.f11351b = null;
                this.f11358i = null;
                this.f11352c = false;
                this.f11353d = false;
                this.f11354e = false;
                this.f11356g = null;
                this.f11357h = false;
                this.f11355f = 8;
                return;
            }
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
            String str2 = null;
            String strSubstring = null;
            BDLocation bDLocation = null;
            int i11 = 0;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            while (i11 < strArr3.length) {
                try {
                    if (strArr3[i11].equals("-loc")) {
                        try {
                            str2 = strArr3[i11 + 1];
                            String[] strArrSplit = str2.split("&");
                            int i12 = 0;
                            while (i12 < strArrSplit.length) {
                                if (strArrSplit[i12].startsWith("cl=")) {
                                    strSubstring = strArrSplit[i12].substring(3);
                                } else {
                                    if (strArrSplit[i12].startsWith("wf=")) {
                                        String[] strArrSplit2 = strArrSplit[i12].substring(3).split("\\|");
                                        strArr2 = strArrSplit;
                                        int i13 = 0;
                                        while (i13 < strArrSplit2.length) {
                                            String[] strArrSplit3 = strArrSplit2[i13].split(";");
                                            String[] strArr4 = strArrSplit2;
                                            if (strArrSplit3.length >= 2) {
                                                linkedHashMap.put(strArrSplit3[0], Integer.valueOf(strArrSplit3[1]));
                                            }
                                            i13++;
                                            strArrSplit2 = strArr4;
                                        }
                                    }
                                    i12++;
                                    strArrSplit = strArr2;
                                }
                                strArr2 = strArrSplit;
                                i12++;
                                strArrSplit = strArr2;
                            }
                            i11 += 2;
                            strArr3 = strArr;
                        } catch (Exception unused) {
                            str = str2;
                            z11 = false;
                            this.f11350a = str;
                            this.f11351b = strSubstring;
                            this.f11358i = linkedHashMap;
                            this.f11352c = z11;
                            this.f11353d = z13;
                            this.f11354e = z14;
                            this.f11355f = iIntValue;
                            this.f11356g = bDLocation;
                            this.f11357h = z15;
                        }
                    } else {
                        if (strArr[i11].equals("-com")) {
                            String[] strArrSplit4 = strArr[i11 + 1].split(";");
                            if (strArrSplit4.length > 0) {
                                BDLocation bDLocation2 = new BDLocation();
                                try {
                                    bDLocation2.setLatitude(Double.valueOf(strArrSplit4[0]).doubleValue());
                                    bDLocation2.setLongitude(Double.valueOf(strArrSplit4[1]).doubleValue());
                                    bDLocation2.setLocType(Integer.valueOf(strArrSplit4[2]).intValue());
                                    bDLocation2.setNetworkLocationType(strArrSplit4[3]);
                                    bDLocation = bDLocation2;
                                } catch (Exception unused2) {
                                    bDLocation = bDLocation2;
                                    str = str2;
                                    z11 = false;
                                    this.f11350a = str;
                                    this.f11351b = strSubstring;
                                    this.f11358i = linkedHashMap;
                                    this.f11352c = z11;
                                    this.f11353d = z13;
                                    this.f11354e = z14;
                                    this.f11355f = iIntValue;
                                    this.f11356g = bDLocation;
                                    this.f11357h = z15;
                                }
                            } else {
                                continue;
                            }
                        } else if (strArr[i11].equals("-log")) {
                            if (strArr[i11 + 1].equals(C40111a.f146200j)) {
                                z12 = true;
                            }
                        } else if (strArr[i11].equals("-rgc")) {
                            if (strArr[i11 + 1].equals(C40111a.f146200j)) {
                                z14 = true;
                            }
                        } else if (strArr[i11].equals("-poi")) {
                            if (strArr[i11 + 1].equals(C40111a.f146200j)) {
                                z13 = true;
                            }
                        } else if (strArr[i11].equals("-minap")) {
                            try {
                                iIntValue = Integer.valueOf(strArr[i11 + 1]).intValue();
                            } catch (Exception unused3) {
                            }
                        } else if (strArr[i11].equals("-des") && strArr[i11 + 1].equals(C40111a.f146200j)) {
                            z15 = true;
                        }
                        i11 += 2;
                        strArr3 = strArr;
                    }
                } catch (Exception unused4) {
                }
                this.f11350a = str;
                this.f11351b = strSubstring;
                this.f11358i = linkedHashMap;
                this.f11352c = z11;
                this.f11353d = z13;
                this.f11354e = z14;
                this.f11355f = iIntValue;
                this.f11356g = bDLocation;
                this.f11357h = z15;
            }
            str = !z12 ? null : str2;
            z11 = true;
            this.f11350a = str;
            this.f11351b = strSubstring;
            this.f11358i = linkedHashMap;
            this.f11352c = z11;
            this.f11353d = z13;
            this.f11354e = z14;
            this.f11355f = iIntValue;
            this.f11356g = bDLocation;
            this.f11357h = z15;
        }
    }

    /* renamed from: a */
    public static Cursor m13441a(BDLocation bDLocation) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()));
        String[] strArr = f11349a;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        Object[] objArr = new Object[strArr.length];
        objArr[matrixCursor.getColumnIndex("CoorType")] = "gcj02";
        objArr[matrixCursor.getColumnIndex("Time")] = str9;
        objArr[matrixCursor.getColumnIndex("LocType")] = Integer.valueOf(bDLocation.getLocType());
        objArr[matrixCursor.getColumnIndex("Longitude")] = Double.valueOf(bDLocation.getLongitude());
        objArr[matrixCursor.getColumnIndex("Latitude")] = Double.valueOf(bDLocation.getLatitude());
        objArr[matrixCursor.getColumnIndex("Radius")] = Float.valueOf(bDLocation.getRadius());
        objArr[matrixCursor.getColumnIndex("NetworkLocationType")] = bDLocation.getNetworkLocationType();
        Address address = bDLocation.getAddress();
        if (address != null) {
            str2 = address.country;
            str3 = address.countryCode;
            str4 = address.province;
            str5 = address.city;
            str6 = address.cityCode;
            str7 = address.district;
            str8 = address.street;
            str = address.streetNumber;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        objArr[matrixCursor.getColumnIndex("Country")] = str2;
        objArr[matrixCursor.getColumnIndex("CountryCode")] = str3;
        objArr[matrixCursor.getColumnIndex("Province")] = str4;
        objArr[matrixCursor.getColumnIndex("City")] = str5;
        objArr[matrixCursor.getColumnIndex("CityCode")] = str6;
        objArr[matrixCursor.getColumnIndex("District")] = str7;
        objArr[matrixCursor.getColumnIndex("Street")] = str8;
        objArr[matrixCursor.getColumnIndex("StreetNumber")] = str;
        List<Poi> poiList = bDLocation.getPoiList();
        if (poiList == null) {
            objArr[matrixCursor.getColumnIndex("PoiList")] = null;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i11 = 0; i11 < poiList.size(); i11++) {
                Poi poi = poiList.get(i11);
                stringBuffer.append(poi.getId());
                stringBuffer.append(";");
                stringBuffer.append(poi.getName());
                stringBuffer.append(";");
                stringBuffer.append(poi.getRank());
                stringBuffer.append(";|");
            }
            objArr[matrixCursor.getColumnIndex("PoiList")] = stringBuffer.toString();
        }
        objArr[matrixCursor.getColumnIndex("LocationDescription")] = bDLocation.getLocationDescribe();
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x01c6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static BDLocation m13442a(Cursor cursor) {
        ArrayList arrayList;
        BDLocation bDLocation = new BDLocation();
        if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
            bDLocation.setLocType(67);
            return bDLocation;
        }
        int i11 = cursor.getColumnIndex("LocType") != -1 ? cursor.getInt(cursor.getColumnIndex("LocType")) : 0;
        double d11 = cursor.getColumnIndex("Latitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Latitude")) : 0.0d;
        double d12 = cursor.getColumnIndex("Longitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Longitude")) : 0.0d;
        String string = cursor.getColumnIndex("CoorType") != -1 ? cursor.getString(cursor.getColumnIndex("CoorType")) : null;
        String string2 = cursor.getColumnIndex("NetworkLocationType") != -1 ? cursor.getString(cursor.getColumnIndex("NetworkLocationType")) : null;
        float f11 = cursor.getColumnIndex("Radius") != -1 ? cursor.getFloat(cursor.getColumnIndex("Radius")) : 0.0f;
        String string3 = cursor.getColumnIndex("Time") != -1 ? cursor.getString(cursor.getColumnIndex("Time")) : null;
        String string4 = cursor.getColumnIndex("Country") != -1 ? cursor.getString(cursor.getColumnIndex("Country")) : null;
        String string5 = cursor.getColumnIndex("CountryCode") != -1 ? cursor.getString(cursor.getColumnIndex("CountryCode")) : null;
        String string6 = cursor.getColumnIndex("Province") != -1 ? cursor.getString(cursor.getColumnIndex("Province")) : null;
        String str = string2;
        String string7 = cursor.getColumnIndex("City") != -1 ? cursor.getString(cursor.getColumnIndex("City")) : null;
        double d13 = d12;
        String string8 = cursor.getColumnIndex("CityCode") != -1 ? cursor.getString(cursor.getColumnIndex("CityCode")) : null;
        double d14 = d11;
        Address addressBuild = new Address.Builder().country(string4).countryCode(string5).province(string6).city(string7).cityCode(string8).district(cursor.getColumnIndex("District") != -1 ? cursor.getString(cursor.getColumnIndex("District")) : null).street(cursor.getColumnIndex("Street") != -1 ? cursor.getString(cursor.getColumnIndex("Street")) : null).streetNumber(cursor.getColumnIndex("StreetNumber") != -1 ? cursor.getString(cursor.getColumnIndex("StreetNumber")) : null).build();
        if (cursor.getColumnIndex("PoiList") != -1) {
            arrayList = new ArrayList();
            String string9 = cursor.getString(cursor.getColumnIndex("PoiList"));
            if (string9 != null) {
                try {
                    for (String str2 : string9.split("\\|")) {
                        String[] strArrSplit = str2.split(";");
                        if (strArrSplit.length >= 3) {
                            arrayList.add(new Poi(strArrSplit[0], strArrSplit[1], Double.valueOf(strArrSplit[2]).doubleValue(), "", ""));
                        }
                    }
                } catch (Exception unused) {
                    if (arrayList.size() == 0) {
                    }
                } finally {
                    arrayList.size();
                }
                if (arrayList.size() == 0) {
                    arrayList = null;
                }
            } else if (arrayList.size() == 0) {
            }
        }
        String string10 = cursor.getColumnIndex("LocationDescription") != -1 ? cursor.getString(cursor.getColumnIndex("LocationDescription")) : null;
        bDLocation.setTime(string3);
        bDLocation.setRadius(f11);
        bDLocation.setLocType(i11);
        bDLocation.setCoorType(string);
        bDLocation.setLatitude(d14);
        bDLocation.setLongitude(d13);
        bDLocation.setNetworkLocationType(str);
        bDLocation.setAddr(addressBuild);
        bDLocation.setPoiList(arrayList);
        bDLocation.setLocationDescribe(string10);
        return bDLocation;
    }

    /* renamed from: a */
    public static String m13443a(BDLocation bDLocation, int i11) {
        if (bDLocation == null || bDLocation.getLocType() == 67) {
            return String.format(Locale.CHINA, "&ofl=%s|%d", "1", Integer.valueOf(i11));
        }
        String str = String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf(i11), Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius()));
        if (bDLocation.getAddress() != null) {
            str = str + "&ofaddr=" + bDLocation.getAddress().address;
        }
        if (bDLocation.getPoiList() != null && bDLocation.getPoiList().size() > 0) {
            Poi poi = bDLocation.getPoiList().get(0);
            str = str + String.format(Locale.US, "&ofpoi=%s|%s", poi.getId(), poi.getName());
        }
        if (C4797b.f11690e == null) {
            return str;
        }
        return str + String.format(Locale.US, "&pack=%s&sdk=%.3f", C4797b.f11690e, Float.valueOf(9.571f));
    }

    /* renamed from: a */
    public static String m13444a(BDLocation bDLocation, BDLocation bDLocation2, a aVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bDLocation2 == null ? "&ofcl=0" : String.format(Locale.US, "&ofcl=1|%f|%f|%d", Double.valueOf(bDLocation2.getLongitude()), Double.valueOf(bDLocation2.getLatitude()), Integer.valueOf((int) bDLocation2.getRadius())));
        stringBuffer.append(bDLocation == null ? "&ofwf=0" : String.format(Locale.US, "&ofwf=1|%f|%f|%d", Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius())));
        stringBuffer.append((aVar == null || !aVar.f11354e) ? "&rgcn=0" : "&rgcn=1");
        stringBuffer.append((aVar == null || !aVar.f11353d) ? "&poin=0" : "&poin=1");
        stringBuffer.append((aVar == null || !aVar.f11357h) ? "&desc=0" : "&desc=1");
        if (aVar != null) {
            stringBuffer.append(String.format(Locale.US, "&aps=%d", Integer.valueOf(aVar.f11355f)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String[] m13445a(C4717a c4717a, C4776k c4776k, BDLocation bDLocation, String str, boolean z11, int i11) {
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (c4717a != null) {
            stringBuffer.append(C4768f.m13694a().m13724b(c4717a));
        }
        if (c4776k != null) {
            stringBuffer.append(C4768f.m13694a().m13714a(30, false, c4776k, C4806i.f11876ay));
        }
        if (stringBuffer.length() > 0) {
            if (str != null) {
                stringBuffer.append(str);
            }
            arrayList.add("-loc");
            arrayList.add(stringBuffer.toString());
        }
        if (bDLocation != null) {
            String str2 = String.format(Locale.US, "%f;%f;%d;%s", Double.valueOf(bDLocation.getLatitude()), Double.valueOf(bDLocation.getLongitude()), Integer.valueOf(bDLocation.getLocType()), bDLocation.getNetworkLocationType());
            arrayList.add("-com");
            arrayList.add(str2);
        }
        if (z11) {
            arrayList.add("-log");
            arrayList.add(C40111a.f146200j);
        }
        if (C4806i.f11885e.equals("all")) {
            arrayList.add("-rgc");
            arrayList.add(C40111a.f146200j);
        }
        if (C4806i.f11889i) {
            arrayList.add("-poi");
            arrayList.add(C40111a.f146200j);
        }
        if (C4806i.f11887g) {
            arrayList.add("-des");
            arrayList.add(C40111a.f146200j);
        }
        arrayList.add("-minap");
        arrayList.add(Integer.toString(i11));
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
