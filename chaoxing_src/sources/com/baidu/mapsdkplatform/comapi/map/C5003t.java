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

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mapsdkplatform.comapi.map.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5003t {
    /* renamed from: a */
    private ArrayList<LatLng> m15112a(String str) throws NumberFormatException {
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
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return arrayList;
    }

    /* renamed from: f */
    private byte[] m15115f(String str) {
        if (str == null || str.length() < 2) {
            return new byte[0];
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr[i11] = (byte) (Integer.parseInt(str.substring(i12, i12 + 2), 16) & 255);
        }
        return bArr;
    }

    /* renamed from: c */
    private String m15114c(String str) {
        String authToken = SyncSysInfo.getAuthToken();
        if (TextUtils.isEmpty(authToken)) {
            return null;
        }
        String aESSaltKey = JNITools.getAESSaltKey(authToken);
        String aESViKey = JNITools.getAESViKey(authToken);
        if (!TextUtils.isEmpty(aESSaltKey) && !TextUtils.isEmpty(aESViKey) && !TextUtils.isEmpty(str)) {
            try {
                return new String(AlgorithmUtil.getDecryptInfo(aESViKey, aESSaltKey, m15116g(str))).trim();
            } catch (Exception unused) {
                Log.e("PrismBuildingInfo", "getBuildingGeom Decrypt failed");
            }
        }
        return null;
    }

    /* renamed from: g */
    private byte[] m15116g(String str) throws NumberFormatException {
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            int i13 = i12 + 1;
            bArr[i11] = (byte) ((Integer.parseInt(str.substring(i12, i13), 16) * 16) + Integer.parseInt(str.substring(i13, i12 + 2), 16));
        }
        return bArr;
    }

    /* renamed from: b */
    public ArrayList<LatLng> m15117b(String str) throws NumberFormatException {
        String strM15114c = m15114c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM15114c)) {
            for (String str2 : strM15114c.split("\\|")) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    try {
                        arrayList.add(CoordUtil.mc2llDirect(new GeoPoint(Double.parseDouble(strArrSplit[1]), Double.parseDouble(str3))));
                    } catch (NumberFormatException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public ArrayList<LatLng> m15118d(String str) throws NumberFormatException {
        String strM15114c = m15114c(str);
        ArrayList<LatLng> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(strM15114c)) {
            for (String str2 : strM15114c.split(";")) {
                String[] strArrSplit = str2.split(",");
                if (strArrSplit.length == 2) {
                    String str3 = strArrSplit[0];
                    try {
                        arrayList.add(new LatLng(Double.parseDouble(strArrSplit[1]), Double.parseDouble(str3)));
                    } catch (NumberFormatException e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public ArrayList<LatLng> m15119e(String str) throws NumberFormatException {
        ArrayList<LatLng> arrayListM15112a = m15112a(new String(JNITools.decryptPNKD(m15115f(str)), StandardCharsets.UTF_8));
        if (arrayListM15112a == null) {
            return null;
        }
        return m15113a(arrayListM15112a);
    }

    /* renamed from: a */
    private ArrayList<LatLng> m15113a(List<LatLng> list) {
        ArrayList<LatLng> arrayList = new ArrayList<>();
        arrayList.add(0, list.get(0));
        int size = list.size();
        for (int i11 = 1; i11 < size; i11++) {
            int i12 = i11 - 1;
            arrayList.add(new LatLng(arrayList.get(i12).latitude + list.get(i11).latitude, arrayList.get(i12).longitude + list.get(i11).longitude));
        }
        return arrayList;
    }
}
