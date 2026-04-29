package com.tencent.open.utils;

import android.content.Context;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.tencent.open.utils.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C30420h {

    /* renamed from: a */
    private static Context f115805a;

    /* renamed from: a */
    public static Context m123213a() {
        Context context = f115805a;
        if (context == null) {
            return null;
        }
        return context;
    }

    /* renamed from: d */
    public static File m123218d() {
        return m123214a((String) null);
    }

    /* renamed from: a */
    public static void m123215a(Context context) {
        f115805a = context;
    }

    /* renamed from: a */
    public static File m123214a(String str) {
        return C30426n.m123315h(m123213a(), str);
    }

    /* renamed from: b */
    public static String m123216b() {
        if (m123213a() == null) {
            return "";
        }
        return m123213a().getPackageName();
    }

    /* renamed from: c */
    public static File m123217c() {
        Context contextM123213a = m123213a();
        if (contextM123213a != null) {
            return contextM123213a.getCacheDir();
        }
        return null;
    }
}
