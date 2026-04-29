package com.baidu.location.p105e;

import android.database.Cursor;
import android.database.MatrixCursor;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.p106f.C4191a;
import com.baidu.location.p106f.C4242f;
import com.baidu.location.p106f.C4250k;
import com.baidu.location.p110h.C4271b;
import com.baidu.location.p110h.C4280i;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import p284n2.C6273f;
import p347t.C7227a;

/* renamed from: com.baidu.location.e.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
final class C4187e {

    /* renamed from: a */
    private static final String[] f9622a = {"CoorType", "Time", "LocType", "Longitude", "Latitude", "Radius", "NetworkLocationType", "Country", "CountryCode", "Province", "City", "CityCode", "District", "Street", "StreetNumber", "PoiList", "LocationDescription"};

    /* renamed from: com.baidu.location.e.e$a */
    public static final class a {

        /* renamed from: a */
        final String f9623a;

        /* renamed from: b */
        final String f9624b;

        /* renamed from: c */
        final boolean f9625c;

        /* renamed from: d */
        final boolean f9626d;

        /* renamed from: e */
        final boolean f9627e;

        /* renamed from: f */
        final int f9628f;

        /* renamed from: g */
        final BDLocation f9629g;

        /* renamed from: h */
        final boolean f9630h;

        /* renamed from: i */
        final LinkedHashMap<String, Integer> f9631i;

        public a(String[] strArr) {
            boolean z9;
            String str;
            String[] strArr2;
            String[] strArr3 = strArr;
            int iIntValue = 8;
            if (strArr3 == null) {
                this.f9623a = null;
                this.f9624b = null;
                this.f9631i = null;
                this.f9625c = false;
                this.f9626d = false;
                this.f9627e = false;
                this.f9629g = null;
                this.f9630h = false;
                this.f9628f = 8;
                return;
            }
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
            String str2 = null;
            String strSubstring = null;
            BDLocation bDLocation = null;
            int i9 = 0;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            while (i9 < strArr3.length) {
                try {
                    if (strArr3[i9].equals("-loc")) {
                        try {
                            str2 = strArr3[i9 + 1];
                            String[] strArrSplit = str2.split("&");
                            int i10 = 0;
                            while (i10 < strArrSplit.length) {
                                if (strArrSplit[i10].startsWith("cl=")) {
                                    strSubstring = strArrSplit[i10].substring(3);
                                } else {
                                    if (strArrSplit[i10].startsWith("wf=")) {
                                        String[] strArrSplit2 = strArrSplit[i10].substring(3).split("\\|");
                                        strArr2 = strArrSplit;
                                        int i11 = 0;
                                        while (i11 < strArrSplit2.length) {
                                            String[] strArrSplit3 = strArrSplit2[i11].split(C6273f.f19308b);
                                            String[] strArr4 = strArrSplit2;
                                            if (strArrSplit3.length >= 2) {
                                                linkedHashMap.put(strArrSplit3[0], Integer.valueOf(strArrSplit3[1]));
                                            }
                                            i11++;
                                            strArrSplit2 = strArr4;
                                        }
                                    }
                                    i10++;
                                    strArrSplit = strArr2;
                                }
                                strArr2 = strArrSplit;
                                i10++;
                                strArrSplit = strArr2;
                            }
                            i9 += 2;
                            strArr3 = strArr;
                        } catch (Exception unused) {
                            str = str2;
                            z9 = false;
                            this.f9623a = str;
                            this.f9624b = strSubstring;
                            this.f9631i = linkedHashMap;
                            this.f9625c = z9;
                            this.f9626d = z11;
                            this.f9627e = z12;
                            this.f9628f = iIntValue;
                            this.f9629g = bDLocation;
                            this.f9630h = z13;
                        }
                    } else {
                        if (strArr[i9].equals("-com")) {
                            String[] strArrSplit4 = strArr[i9 + 1].split(C6273f.f19308b);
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
                                    z9 = false;
                                    this.f9623a = str;
                                    this.f9624b = strSubstring;
                                    this.f9631i = linkedHashMap;
                                    this.f9625c = z9;
                                    this.f9626d = z11;
                                    this.f9627e = z12;
                                    this.f9628f = iIntValue;
                                    this.f9629g = bDLocation;
                                    this.f9630h = z13;
                                }
                            } else {
                                continue;
                            }
                        } else if (strArr[i9].equals("-log")) {
                            if (strArr[i9 + 1].equals(C7227a.f22670j)) {
                                z10 = true;
                            }
                        } else if (strArr[i9].equals("-rgc")) {
                            if (strArr[i9 + 1].equals(C7227a.f22670j)) {
                                z12 = true;
                            }
                        } else if (strArr[i9].equals("-poi")) {
                            if (strArr[i9 + 1].equals(C7227a.f22670j)) {
                                z11 = true;
                            }
                        } else if (strArr[i9].equals("-minap")) {
                            try {
                                iIntValue = Integer.valueOf(strArr[i9 + 1]).intValue();
                            } catch (Exception unused3) {
                            }
                        } else if (strArr[i9].equals("-des") && strArr[i9 + 1].equals(C7227a.f22670j)) {
                            z13 = true;
                        }
                        i9 += 2;
                        strArr3 = strArr;
                    }
                } catch (Exception unused4) {
                }
                this.f9623a = str;
                this.f9624b = strSubstring;
                this.f9631i = linkedHashMap;
                this.f9625c = z9;
                this.f9626d = z11;
                this.f9627e = z12;
                this.f9628f = iIntValue;
                this.f9629g = bDLocation;
                this.f9630h = z13;
            }
            str = !z10 ? null : str2;
            z9 = true;
            this.f9623a = str;
            this.f9624b = strSubstring;
            this.f9631i = linkedHashMap;
            this.f9625c = z9;
            this.f9626d = z11;
            this.f9627e = z12;
            this.f9628f = iIntValue;
            this.f9629g = bDLocation;
            this.f9630h = z13;
        }
    }

    /* renamed from: a */
    public static Cursor m10160a(BDLocation bDLocation) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()));
        String[] strArr = f9622a;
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
            for (int i9 = 0; i9 < poiList.size(); i9++) {
                Poi poi = poiList.get(i9);
                stringBuffer.append(poi.getId());
                stringBuffer.append(C6273f.f19308b);
                stringBuffer.append(poi.getName());
                stringBuffer.append(C6273f.f19308b);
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
    public static BDLocation m10161a(Cursor cursor) {
        ArrayList arrayList;
        BDLocation bDLocation = new BDLocation();
        if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
            bDLocation.setLocType(67);
            return bDLocation;
        }
        int i9 = cursor.getColumnIndex("LocType") != -1 ? cursor.getInt(cursor.getColumnIndex("LocType")) : 0;
        double d10 = cursor.getColumnIndex("Latitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Latitude")) : 0.0d;
        double d11 = cursor.getColumnIndex("Longitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Longitude")) : 0.0d;
        String string = cursor.getColumnIndex("CoorType") != -1 ? cursor.getString(cursor.getColumnIndex("CoorType")) : null;
        String string2 = cursor.getColumnIndex("NetworkLocationType") != -1 ? cursor.getString(cursor.getColumnIndex("NetworkLocationType")) : null;
        float f10 = cursor.getColumnIndex("Radius") != -1 ? cursor.getFloat(cursor.getColumnIndex("Radius")) : 0.0f;
        String string3 = cursor.getColumnIndex("Time") != -1 ? cursor.getString(cursor.getColumnIndex("Time")) : null;
        String string4 = cursor.getColumnIndex("Country") != -1 ? cursor.getString(cursor.getColumnIndex("Country")) : null;
        String string5 = cursor.getColumnIndex("CountryCode") != -1 ? cursor.getString(cursor.getColumnIndex("CountryCode")) : null;
        String string6 = cursor.getColumnIndex("Province") != -1 ? cursor.getString(cursor.getColumnIndex("Province")) : null;
        String str = string2;
        String string7 = cursor.getColumnIndex("City") != -1 ? cursor.getString(cursor.getColumnIndex("City")) : null;
        double d12 = d11;
        String string8 = cursor.getColumnIndex("CityCode") != -1 ? cursor.getString(cursor.getColumnIndex("CityCode")) : null;
        double d13 = d10;
        Address addressBuild = new Address.Builder().country(string4).countryCode(string5).province(string6).city(string7).cityCode(string8).district(cursor.getColumnIndex("District") != -1 ? cursor.getString(cursor.getColumnIndex("District")) : null).street(cursor.getColumnIndex("Street") != -1 ? cursor.getString(cursor.getColumnIndex("Street")) : null).streetNumber(cursor.getColumnIndex("StreetNumber") != -1 ? cursor.getString(cursor.getColumnIndex("StreetNumber")) : null).build();
        if (cursor.getColumnIndex("PoiList") != -1) {
            arrayList = new ArrayList();
            String string9 = cursor.getString(cursor.getColumnIndex("PoiList"));
            if (string9 != null) {
                try {
                    for (String str2 : string9.split("\\|")) {
                        String[] strArrSplit = str2.split(C6273f.f19308b);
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
        bDLocation.setRadius(f10);
        bDLocation.setLocType(i9);
        bDLocation.setCoorType(string);
        bDLocation.setLatitude(d13);
        bDLocation.setLongitude(d12);
        bDLocation.setNetworkLocationType(str);
        bDLocation.setAddr(addressBuild);
        bDLocation.setPoiList(arrayList);
        bDLocation.setLocationDescribe(string10);
        return bDLocation;
    }

    /* renamed from: a */
    public static String m10162a(BDLocation bDLocation, int i9) {
        if (bDLocation == null || bDLocation.getLocType() == 67) {
            return String.format(Locale.CHINA, "&ofl=%s|%d", "1", Integer.valueOf(i9));
        }
        String str = String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf(i9), Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius()));
        if (bDLocation.getAddress() != null) {
            str = str + "&ofaddr=" + bDLocation.getAddress().address;
        }
        if (bDLocation.getPoiList() != null && bDLocation.getPoiList().size() > 0) {
            Poi poi = bDLocation.getPoiList().get(0);
            str = str + String.format(Locale.US, "&ofpoi=%s|%s", poi.getId(), poi.getName());
        }
        if (C4271b.f9963e == null) {
            return str;
        }
        return str + String.format(Locale.US, "&pack=%s&sdk=%.3f", C4271b.f9963e, Float.valueOf(9.571f));
    }

    /* renamed from: a */
    public static String m10163a(BDLocation bDLocation, BDLocation bDLocation2, a aVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bDLocation2 == null ? "&ofcl=0" : String.format(Locale.US, "&ofcl=1|%f|%f|%d", Double.valueOf(bDLocation2.getLongitude()), Double.valueOf(bDLocation2.getLatitude()), Integer.valueOf((int) bDLocation2.getRadius())));
        stringBuffer.append(bDLocation == null ? "&ofwf=0" : String.format(Locale.US, "&ofwf=1|%f|%f|%d", Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius())));
        stringBuffer.append((aVar == null || !aVar.f9627e) ? "&rgcn=0" : "&rgcn=1");
        stringBuffer.append((aVar == null || !aVar.f9626d) ? "&poin=0" : "&poin=1");
        stringBuffer.append((aVar == null || !aVar.f9630h) ? "&desc=0" : "&desc=1");
        if (aVar != null) {
            stringBuffer.append(String.format(Locale.US, "&aps=%d", Integer.valueOf(aVar.f9628f)));
        }
        return stringBuffer.toString();
    }

    /* renamed from: a */
    public static String[] m10164a(C4191a c4191a, C4250k c4250k, BDLocation bDLocation, String str, boolean z9, int i9) {
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (c4191a != null) {
            stringBuffer.append(C4242f.m10413a().m10443b(c4191a));
        }
        if (c4250k != null) {
            stringBuffer.append(C4242f.m10413a().m10433a(30, false, c4250k, C4280i.f10149ay));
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
        if (z9) {
            arrayList.add("-log");
            arrayList.add(C7227a.f22670j);
        }
        if (C4280i.f10158e.equals("all")) {
            arrayList.add("-rgc");
            arrayList.add(C7227a.f22670j);
        }
        if (C4280i.f10162i) {
            arrayList.add("-poi");
            arrayList.add(C7227a.f22670j);
        }
        if (C4280i.f10160g) {
            arrayList.add("-des");
            arrayList.add(C7227a.f22670j);
        }
        arrayList.add("-minap");
        arrayList.add(Integer.toString(i9));
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
