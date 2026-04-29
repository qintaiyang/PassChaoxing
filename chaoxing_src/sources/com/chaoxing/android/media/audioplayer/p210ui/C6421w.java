package com.chaoxing.android.media.audioplayer.p210ui;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.media.audioplayer.ui.w */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6421w {
    /* renamed from: a */
    public static String m23313a(long j11) {
        long hours = TimeUnit.MILLISECONDS.toHours(j11);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(hours > 0 ? "H:mm:ss" : "m:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0:00"));
        String str = simpleDateFormat.format(new Date(j11));
        if (hours < 24) {
            return str;
        }
        return hours + str.substring(str.indexOf(58));
    }

    /* renamed from: b */
    public static String[] m23314b(long j11, long j12) {
        long j13 = j11 + 999;
        long j14 = j12 + 999;
        String[] strArr = new String[2];
        if (j13 < 1000 && j14 < 1000) {
            strArr[0] = "0:00";
            strArr[1] = "0:00";
            return strArr;
        }
        long jMax = Math.max(j13, j14);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        long hours = timeUnit.toHours(jMax);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(hours >= 10 ? "HH:mm:ss" : hours > 0 ? "H:mm:ss" : timeUnit.toMinutes(jMax - TimeUnit.HOURS.toMillis(hours)) >= 10 ? "mm:ss" : "m:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT+0:00"));
        String str = simpleDateFormat.format(new Date(j13));
        if (hours >= 24) {
            str = hours + str.substring(str.indexOf(58));
        }
        String str2 = simpleDateFormat.format(new Date(j14));
        long hours2 = timeUnit.toHours(j14);
        if (hours2 >= 24) {
            str2 = hours2 + str2.substring(str2.indexOf(58));
        }
        strArr[0] = str;
        strArr[1] = str2;
        return strArr;
    }
}
