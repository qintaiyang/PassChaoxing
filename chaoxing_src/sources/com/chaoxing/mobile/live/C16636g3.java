package com.chaoxing.mobile.live;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.live.g3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C16636g3 {
    /* renamed from: b */
    public static String[] m64674b(String... timeArr) {
        String[] strArr = new String[timeArr.length];
        for (int i11 = 0; i11 < timeArr.length; i11++) {
            strArr[i11] = timeArr[i11];
        }
        for (String str : timeArr) {
            if (str.indexOf("00:") != 0) {
                return strArr;
            }
        }
        for (int i12 = 0; i12 < timeArr.length; i12++) {
            strArr[i12] = m64676d(timeArr[i12]);
        }
        return strArr;
    }

    /* renamed from: c */
    public static String m64675c(long millis) {
        return String.valueOf(millis / 1000.0d);
    }

    /* renamed from: a */
    public static String m64673a(long millis) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format("%02d:%02d", Long.valueOf(timeUnit.toMinutes(millis)), Long.valueOf(timeUnit.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(millis))));
    }

    /* renamed from: d */
    public static String m64676d(String timeStr) {
        return timeStr.replaceFirst("00:", "");
    }
}
