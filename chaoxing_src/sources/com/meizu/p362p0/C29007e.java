package com.meizu.p362p0;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.view.Display;
import android.view.WindowManager;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.p0.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C29007e {

    /* renamed from: a */
    private static final String f109136a = "e";

    /* renamed from: a */
    public static long m116090a(String str) {
        long j11;
        long j12 = 0;
        int i11 = 0;
        while (i11 < str.length()) {
            char cCharAt = str.charAt(i11);
            if (cCharAt <= 127) {
                j11 = 1;
            } else if (cCharAt <= 2047) {
                j11 = 2;
            } else {
                if (cCharAt >= 55296 && cCharAt <= 57343) {
                    j12 += 4;
                    i11++;
                } else if (cCharAt < 65535) {
                    j11 = 3;
                } else {
                    j12 += 4;
                }
                i11++;
            }
            j12 += j11;
            i11++;
        }
        return j12;
    }

    @TargetApi(19)
    /* renamed from: b */
    public static Point m116096b(Context context) throws NoSuchMethodException, SecurityException {
        Point point = new Point();
        Display defaultDisplay = null;
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager == null) {
                return null;
            }
            defaultDisplay = windowManager.getDefaultDisplay();
            Display.class.getMethod("getSize", Point.class);
            defaultDisplay.getSize(point);
            return point;
        } catch (Exception unused) {
            String str = f109136a;
            C29005c.m116085b(str, "Display.getSize isn't available on older devices.", new Object[0]);
            if (defaultDisplay != null) {
                point.x = defaultDisplay.getWidth();
                point.y = defaultDisplay.getHeight();
            } else {
                C29005c.m116085b(str, "error get display", new Object[0]);
            }
            return point;
        }
    }

    /* renamed from: c */
    public static String m116098c(Context context) {
        return null;
    }

    /* renamed from: d */
    public static boolean m116099d(Context context) {
        try {
            String str = f109136a;
            C29005c.m116086c(str, "Checking tracker internet connectivity.", new Object[0]);
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return false;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            boolean z11 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
            C29005c.m116084a(str, "Tracker connection online: %s", Boolean.valueOf(z11));
            return z11;
        } catch (Exception e11) {
            C29005c.m116085b(f109136a, "Security exception checking connection: %s", e11.toString());
            return true;
        }
    }

    /* renamed from: a */
    private static Object m116091a(Object obj) {
        return obj;
    }

    /* renamed from: b */
    public static String m116097b() {
        return Long.toString(System.currentTimeMillis());
    }

    /* renamed from: a */
    public static String m116092a() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: a */
    public static String m116093a(Context context) {
        return null;
    }

    /* renamed from: a */
    public static JSONObject m116094a(Map map) {
        return new JSONObject(map);
    }

    /* renamed from: a */
    public static boolean m116095a(long j11, long j12, long j13) {
        return j11 > j12 - j13;
    }
}
