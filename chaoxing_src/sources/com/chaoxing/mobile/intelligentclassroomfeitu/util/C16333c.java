package com.chaoxing.mobile.intelligentclassroomfeitu.util;

import android.content.Context;
import android.location.LocationManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.intelligentclassroomfeitu.util.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C16333c {
    /* renamed from: a */
    public static boolean m63104a(Context context) {
        LocationManager locationManager = (LocationManager) context.getSystemService("location");
        if (locationManager != null) {
            return locationManager.isProviderEnabled("gps");
        }
        return false;
    }

    public C16333c() {
        throw new UnsupportedOperationException();
    }
}
