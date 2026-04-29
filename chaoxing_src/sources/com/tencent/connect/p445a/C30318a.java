package com.tencent.connect.p445a;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.connect.auth.QQToken;
import com.tencent.open.log.SLog;
import com.tencent.open.p451b.C30393e;
import com.tencent.open.utils.C30422j;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.connect.a.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30318a {

    /* renamed from: a */
    private static Class<?> f115367a;

    /* renamed from: b */
    private static Class<?> f115368b;

    /* renamed from: c */
    private static Method f115369c;

    /* renamed from: d */
    private static Method f115370d;

    /* renamed from: e */
    private static Method f115371e;

    /* renamed from: f */
    private static Method f115372f;

    /* renamed from: g */
    private static boolean f115373g;

    /* renamed from: a */
    public static boolean m122766a(Context context, QQToken qQToken) {
        return C30422j.m123224a(context, qQToken.getAppId()).m123234b("Common_ta_enable");
    }

    /* renamed from: c */
    public static void m122768c(Context context, QQToken qQToken) throws IllegalAccessException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        String str = "Aqc" + qQToken.getAppId();
        try {
            f115367a = Class.forName("com.tencent.stat.StatConfig");
            Class<?> cls = Class.forName("com.tencent.stat.StatService");
            f115368b = cls;
            f115369c = cls.getMethod("reportQQ", Context.class, String.class);
            f115370d = f115368b.getMethod("trackCustomEvent", Context.class, String.class, String[].class);
            Class<?> cls2 = f115368b;
            Class<?> cls3 = Integer.TYPE;
            f115371e = cls2.getMethod("commitEvents", Context.class, cls3);
            Class<?> cls4 = f115367a;
            Class<?> cls5 = Boolean.TYPE;
            f115372f = cls4.getMethod("setEnableStatService", cls5);
            m122767b(context, qQToken);
            f115367a.getMethod("setAutoExceptionCaught", cls5).invoke(f115367a, Boolean.FALSE);
            f115367a.getMethod("setEnableSmartReporting", cls5).invoke(f115367a, Boolean.TRUE);
            f115367a.getMethod("setSendPeriodMinutes", cls3).invoke(f115367a, 1440);
            Class<?> cls6 = Class.forName("com.tencent.stat.StatReportStrategy");
            f115367a.getMethod("setStatSendStrategy", cls6).invoke(f115367a, cls6.getField("PERIOD").get(null));
            f115368b.getMethod("startStatService", Context.class, String.class, String.class).invoke(f115368b, context, str, Class.forName("com.tencent.stat.common.StatConstants").getField("VERSION").get(null));
            f115373g = true;
        } catch (Exception e11) {
            SLog.m123116e("OpenConfig", "start4QQConnect exception: " + e11.toString());
        }
    }

    /* renamed from: a */
    public static void m122765a(Context context, QQToken qQToken, String str, String... strArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (f115373g) {
            m122767b(context, qQToken);
            try {
                f115370d.invoke(f115368b, context, str, strArr);
            } catch (Exception e11) {
                SLog.m123116e("OpenConfig", "trackCustomEvent exception: " + e11.toString());
            }
        }
    }

    /* renamed from: b */
    public static void m122767b(Context context, QQToken qQToken) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            if (m122766a(context, qQToken)) {
                f115372f.invoke(f115367a, Boolean.TRUE);
            } else {
                f115372f.invoke(f115367a, Boolean.FALSE);
            }
        } catch (Exception e11) {
            SLog.m123116e("OpenConfig", "checkStatStatus exception: " + e11.toString());
        }
    }

    /* renamed from: d */
    public static void m122769d(Context context, QQToken qQToken) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (!TextUtils.isEmpty(qQToken.getOpenId())) {
            C30393e.m123074a().m123077a(qQToken.getOpenId(), qQToken.getAppId(), "2", "1", "11", "0", "0", "0");
        }
        if (f115373g) {
            m122767b(context, qQToken);
            if (qQToken.getOpenId() != null) {
                try {
                    f115369c.invoke(f115368b, context, qQToken.getOpenId());
                } catch (Exception e11) {
                    SLog.m123116e("OpenConfig", "reportQQ exception: " + e11.toString());
                }
            }
        }
    }
}
