package com.baidu.mapsdkplatform.comapi.map;

import android.text.TextUtils;
import android.util.Log;
import com.baidu.mapapi.model.CoordUtil;
import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comapi.util.AlgorithmUtil;
import com.baidu.mapsdkplatform.comapi.util.SyncSysInfo;
import com.baidu.mapsdkplatform.comjni.tools.JNITools;
import com.baidu.platform.comapi.basestruct.GeoPoint;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4477t {
    /* renamed from: a */
    private ArrayList<LatLng> m11831a(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList<LatLng> arrayList = new ArrayList<>();
        for (String str2 : str.split("\\|")) {
            String[] strArrSplit = str2.split(",");
            String str3 = strArrSplit[0];
            String str4 = strArrSplit[1];
            try {
                arrayList.add(new LatLng(Integer.parseInt(str3) / 1000000.0f, Integer.parseInt(str4) / 1000000.0f));
            } catch (NumberFormatException e10) {
                e10.printStackTrace();
                return null;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private byte[] m11834f(String str) {
        if (str == null || str.length() < 2) {
            return new byte[0];
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            bArr[i9] = (byte) (Integer.parseInt(str.substring(i10, i10 + 2), 16) & 255);
        }
        return bArr;
    }

    /* renamed from: c */
    private String m11833c(String str) {
        String authToken = SyncSysInfo.getAuthToken();
        if (TextUtils.isEmpty(authToken)) {
            return null;
        }
        String aESSaltKey = JNITools.getAESSaltKey(authToken);
        String aESViKey = JNITools.getAESViKey(authToken);
        if (!TextUtils.isEmpty(aESSaltKey) && !TextUtils.isEmpty(aESViKey) && !TextUtils.isEmpty(str)) {
            try {
                return new String(AlgorithmUtil.getDecryptInfo(aESViKey, aESSaltKey, m11835g(str))).trim();
            } catch (Exception unused) {
                Log.e("PrismBuildingInfo", "getBuildingGeom Decrypt failed");
            }
        }
        return null;
    }

    /* renamed from: g */
    private byte[] m11835g(String str) throws NumberFormatException {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i9 = 0; i9 < length; i9++) {
            int i10 = i9 * 2;
            int i11 = i10 + 1;
            bArr[i9] = (byte) ((Integer.parseInt(str.substring(i10, i11), 16) * 16) + Integer.parseInt(str.substring(i11, i10 + 2), 16));
        }
        return bArr;
    }

    /* renamed from: b */
    public ArrayList<LatLng> m11836b(String str) throws NumberFormatException {
        String strM11833c = m11833c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM11833c)) {
            for (String str2 : strM11833c.split("\\|")) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    try {
                        arrayList.add(CoordUtil.mc2llDirect(new GeoPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(str3))));
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public ArrayList<LatLng> m11837d(String str) throws NumberFormatException {
        String strM11833c = m11833c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM11833c)) {
            for (String str2 : strM11833c.split(C6273f.f19308b)) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    try {
                        arrayList.add(new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(str3)));
                    } catch (NumberFormatException e10) {
                        e10.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public ArrayList<LatLng> m11838e(String str) throws NumberFormatException {
        ArrayList<LatLng> arrayListM11831a = m11831a(new String(JNITools.decryptPNKD(m11834f(str)), StandardCharsets.UTF_8));
        if (arrayListM11831a == null) {
            return null;
        }
        return m11832a(arrayListM11831a);
    }

    /* renamed from: a */
    private ArrayList<LatLng> m11832a(List<LatLng> list) {
        ArrayList<LatLng> arrayList = new ArrayList<>();
        arrayList.add(0, list.get(0));
        int size = list.size();
        for (int i9 = 1; i9 < size; i9++) {
            int i10 = i9 - 1;
            arrayList.add(new LatLng(arrayList.get(i10).latitude + list.get(i9).latitude, arrayList.get(i10).longitude + list.get(i9).longitude));
        }
        return arrayList;
    }
}
