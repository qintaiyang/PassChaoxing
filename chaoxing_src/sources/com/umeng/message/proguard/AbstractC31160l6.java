package com.umeng.message.proguard;

import android.os.Build;
import android.text.TextUtils;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.l6 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class AbstractC31160l6 {

    /* renamed from: a */
    public static String f120065a;

    /* renamed from: b */
    public static String f120066b;

    /* renamed from: c */
    public static String f120067c;

    /* renamed from: a */
    public static String m126772a(String str) {
        try {
            return (String) AbstractC31217q8.m126801a("android.os.SystemProperties", C40592d.f148095f, new Class[]{String.class}, new Object[]{str});
        } catch (Throwable unused) {
            return "";
        }
    }

    /* renamed from: b */
    public static String m126773b() {
        String str = f120065a;
        if (str != null) {
            return str;
        }
        if (!"vivo".equalsIgnoreCase(m126771a())) {
            f120065a = "";
            return "";
        }
        String strM126772a = m126772a("ro.vivo.os.build.display.id");
        f120065a = strM126772a;
        if (!TextUtils.isEmpty(strM126772a)) {
            return f120065a;
        }
        String strM126772a2 = m126772a("ro.iqoo.os.build.display.id");
        f120065a = strM126772a2;
        if (!TextUtils.isEmpty(strM126772a2)) {
            return f120065a;
        }
        f120065a = "";
        return "";
    }

    /* renamed from: a */
    public static String m126771a() {
        if (TextUtils.isEmpty(f120067c)) {
            String str = Build.BRAND;
            f120067c = str;
            if (TextUtils.isEmpty(str)) {
                f120067c = Build.MANUFACTURER;
            }
        }
        return f120067c;
    }
}
