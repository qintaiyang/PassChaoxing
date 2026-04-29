package com.chaoxing.mobile;

import android.os.SystemClock;
import com.chaoxing.android.log.C6335d;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C16351k {

    /* renamed from: a */
    public static final String f58397a = "LogTimer";

    /* renamed from: b */
    public static Map<String, Long> f58398b = new HashMap();

    /* renamed from: c */
    public static Map<String, Long> f58399c = new HashMap();

    /* renamed from: d */
    public static Map<String, Integer> f58400d = new HashMap();

    /* renamed from: a */
    public static void m63140a(String tag) {
        f58398b.remove(tag);
        f58399c.remove(tag);
        f58400d.remove(tag);
    }

    /* renamed from: c */
    public static void m63142c(String tag, String step) {
        String str;
        Integer num = f58400d.get(tag);
        if (num == null || num.intValue() <= 1) {
            str = "";
        } else {
            str = "[" + num + "]";
        }
        Long l11 = f58399c.get(tag);
        if (l11 == null) {
            l11 = 0L;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - l11.longValue();
        C6335d.m22919d().mo22905d(f58397a, tag + ": " + step + " (time" + str + ": " + jElapsedRealtime + ")");
        f58400d.remove(tag);
    }

    /* renamed from: d */
    public static void m63143d(String tag) {
        Long l11 = f58398b.get(tag);
        if (l11 == null) {
            l11 = 0L;
        }
        C6335d.m22919d().mo22905d(f58397a, tag + ": total time: " + (SystemClock.elapsedRealtime() - l11.longValue()));
        m63140a(tag);
    }

    /* renamed from: b */
    public static void m63141b(String tag, String step) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l11 = f58398b.get(tag);
        if (l11 == null || l11.longValue() == 0) {
            f58398b.put(tag, Long.valueOf(jElapsedRealtime));
        }
        C6335d.m22919d().mo22905d(f58397a, tag + ": " + step);
        Integer num = f58400d.get(tag);
        if (num == null) {
            num = 0;
        }
        int iIntValue = num.intValue() + 1;
        Integer numValueOf = Integer.valueOf(iIntValue);
        if (iIntValue <= 1) {
            f58399c.put(tag, Long.valueOf(jElapsedRealtime));
        }
        f58400d.put(tag, numValueOf);
    }
}
