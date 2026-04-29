package com.chaoxing.mobile.util;

import android.content.Context;
import com.chaoxing.mobile.mobileoa.approval.C17202j;
import com.fanzhou.C25727R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import l30.C37317b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.util.o0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22785o0 {
    /* renamed from: a */
    public static String m91434a(long time) {
        String string = new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(time)).toString();
        int i11 = Calendar.getInstance().get(1);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        sb2.append(i11);
        return string.startsWith(sb2.toString()) ? new SimpleDateFormat("MM-dd HH:mm").format(new Date(time)).toString() : string;
    }

    /* renamed from: b */
    public static String m91435b(long lastUpdateTime) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        if (i11 == calendar.get(1)) {
            return new SimpleDateFormat("MM-dd HH:mm").format(new Date(lastUpdateTime)).toString();
        }
        return new SimpleDateFormat("yyyy-MM-dd HH:mm").format(new Date(lastUpdateTime)).toString();
    }

    /* renamed from: c */
    public static String m91436c(long lastUpdateTime, Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis() - lastUpdateTime;
        if (jCurrentTimeMillis < m91439f()) {
            return context.getString(C25727R.string.pcenter_replyme_Justnow);
        }
        if (jCurrentTimeMillis < m91438e()) {
            return (jCurrentTimeMillis / m91439f()) + context.getString(C25727R.string.pcenter_replyme_minutesago);
        }
        if (jCurrentTimeMillis < m91437d()) {
            return (jCurrentTimeMillis / m91438e()) + context.getString(C25727R.string.pcenter_replyme_hoursago);
        }
        if (jCurrentTimeMillis < m91440g()) {
            return context.getString(C25727R.string.pcenter_replyme_yestoday);
        }
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTimeInMillis(lastUpdateTime);
        if (i11 == calendar.get(1)) {
            return new SimpleDateFormat(C17202j.f61500e).format(new Date(lastUpdateTime)).toString();
        }
        return new SimpleDateFormat(C37317b.f137893b).format(new Date(lastUpdateTime)).toString();
    }

    /* renamed from: d */
    public static long m91437d() {
        return m91438e() * 24;
    }

    /* renamed from: e */
    public static long m91438e() {
        return m91439f() * 60;
    }

    /* renamed from: f */
    public static long m91439f() {
        return 60000L;
    }

    /* renamed from: g */
    public static long m91440g() {
        return m91437d() * 2;
    }
}
