package com.vivo.push.util;

import android.os.Build;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.util.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31795n {

    /* renamed from: f */
    private static Method f121675f;

    /* renamed from: a */
    public static final boolean f121670a = C31782ag.m128060b("ro.vivo.product.overseas", "no").equals("yes");

    /* renamed from: b */
    public static final boolean f121671b = m128111b("rom_1.0");

    /* renamed from: c */
    public static final boolean f121672c = m128111b("rom_2.0");

    /* renamed from: d */
    public static final boolean f121673d = m128111b("rom_2.5");

    /* renamed from: e */
    public static final boolean f121674e = m128111b("rom_3.0");

    /* renamed from: g */
    private static String f121676g = null;

    /* renamed from: h */
    private static String f121677h = null;

    /* renamed from: a */
    public static String m128109a(String str, String str2) {
        String str3;
        try {
            str3 = (String) Class.forName("android.os.SystemProperties").getMethod(C40592d.f148095f, String.class).invoke(null, str);
        } catch (Exception e11) {
            e11.printStackTrace();
            str3 = str2;
        }
        return (str3 == null || str3.length() == 0) ? str2 : str3;
    }

    /* renamed from: b */
    private static boolean m128111b(String str) {
        String strM128060b = C31782ag.m128060b("ro.vivo.rom", "");
        String strM128060b2 = C31782ag.m128060b("ro.vivo.rom.version", "");
        C31802u.m128151d("Device", "ro.vivo.rom = " + strM128060b + " ; ro.vivo.rom.version = " + strM128060b2);
        if (strM128060b == null || !strM128060b.contains(str)) {
            return strM128060b2 != null && strM128060b2.contains(str);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0090 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0092 A[Catch: all -> 0x0057, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0008, B:8:0x000c, B:12:0x0059, B:13:0x0062, B:17:0x0092), top: B:27:0x0003, inners: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static synchronized String m128107a() {
        String strM128108a;
        if (f121676g == null && f121677h == null) {
            try {
                Method declaredMethod = Class.forName("android.os.SystemProperties").getDeclaredMethod(C40592d.f148095f, String.class, String.class);
                f121675f = declaredMethod;
                declaredMethod.setAccessible(true);
                f121676g = (String) f121675f.invoke(null, "ro.vivo.rom", "@><@");
                f121677h = (String) f121675f.invoke(null, "ro.vivo.rom.version", "@><@");
            } catch (Exception unused) {
                C31802u.m128143b("Device", "getRomCode error");
            }
            C31802u.m128151d("Device", "sRomProperty1 : " + f121676g + " ; sRomProperty2 : " + f121677h);
            strM128108a = m128108a(f121676g);
            if (TextUtils.isEmpty(strM128108a)) {
            }
        } else {
            C31802u.m128151d("Device", "sRomProperty1 : " + f121676g + " ; sRomProperty2 : " + f121677h);
            strM128108a = m128108a(f121676g);
            if (TextUtils.isEmpty(strM128108a)) {
                return strM128108a;
            }
            String strM128108a2 = m128108a(f121677h);
            if (TextUtils.isEmpty(strM128108a2)) {
                return null;
            }
            return strM128108a2;
        }
    }

    /* renamed from: b */
    public static boolean m128110b() {
        String str = Build.MANUFACTURER;
        if (TextUtils.isEmpty(str)) {
            C31802u.m128151d("Device", "Build.MANUFACTURER is null");
            return false;
        }
        C31802u.m128151d("Device", "Build.MANUFACTURER is " + str);
        return str.toLowerCase().contains("bbk") || str.toLowerCase().startsWith("vivo");
    }

    /* renamed from: a */
    private static String m128108a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Matcher matcher = Pattern.compile("rom_([\\d]*).?([\\d]*)", 2).matcher(str);
        if (!matcher.find()) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(matcher.group(1));
        sb2.append(TextUtils.isEmpty(matcher.group(2)) ? "0" : matcher.group(2).substring(0, 1));
        return sb2.toString();
    }
}
