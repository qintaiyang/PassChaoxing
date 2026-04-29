package com.baidu.mapsdkplatform.comapi.util;

import com.baidu.mapapi.model.LatLng;
import com.baidu.mapsdkplatform.comjni.tools.JNITools;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class CoordTrans {
    public static LatLng baiduToGcj(LatLng latLng) {
        double[] dArrBaiduToGcj;
        if (latLng == null || (dArrBaiduToGcj = JNITools.baiduToGcj(latLng.latitude, latLng.longitude)) == null) {
            return null;
        }
        return new LatLng(dArrBaiduToGcj[0], dArrBaiduToGcj[1]);
    }

    public static LatLng gcjToBaidu(LatLng latLng) {
        double[] dArrGcjToBaidu;
        if (latLng == null || (dArrGcjToBaidu = JNITools.gcjToBaidu(latLng.latitude, latLng.longitude)) == null) {
            return null;
        }
        return new LatLng(dArrGcjToBaidu[0], dArrGcjToBaidu[1]);
    }

    public static LatLng wgsToBaidu(LatLng latLng) {
        double[] dArrWgsToBaidu;
        if (latLng == null || (dArrWgsToBaidu = JNITools.wgsToBaidu(latLng.latitude, latLng.longitude)) == null) {
            return null;
        }
        return new LatLng(dArrWgsToBaidu[0], dArrWgsToBaidu[1]);
    }
}
