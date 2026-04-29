package com.chaoxing.mobile.rklive;

import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.rklive.t1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21754t1 {
    /* renamed from: a */
    public static String m86083a(long millis) {
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        return String.format("%02d:%02d", Long.valueOf(timeUnit.toMinutes(millis)), Long.valueOf(timeUnit.toSeconds(millis) - TimeUnit.MINUTES.toSeconds(timeUnit.toMinutes(millis))));
    }

    /* renamed from: b */
    public static String m86084b(long number) {
        if (number >= 10) {
            return String.valueOf(number);
        }
        return "0" + number;
    }

    /* renamed from: c */
    public static String m86085c(long oriTime) {
        long j11 = oriTime / 1000;
        return m86084b(j11 / 60) + Constants.COLON_SEPARATOR + m86084b(j11 % 60);
    }
}
