package com.umeng.crash;

import android.app.Application;
import android.content.Context;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.crash.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C30976f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.crash.f$a */
    public interface a {
        /* renamed from: a */
        void mo126513a(String str, OutputStream outputStream) throws IOException;

        /* renamed from: a */
        void mo126514a(String str, String str2);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.crash.f$b */
    public static class b {

        /* renamed from: a */
        a f119536a;

        /* renamed from: b */
        boolean f119537b;

        /* renamed from: c */
        boolean f119538c;

        /* renamed from: d */
        boolean f119539d;

        /* renamed from: e */
        boolean f119540e;

        /* renamed from: g */
        boolean f119542g;

        /* renamed from: h */
        boolean f119543h;

        /* renamed from: j */
        boolean f119545j;

        /* renamed from: l */
        boolean f119547l;

        /* renamed from: m */
        boolean f119548m;

        /* renamed from: q */
        boolean f119552q;

        /* renamed from: f */
        boolean f119541f = true;

        /* renamed from: i */
        boolean f119544i = true;

        /* renamed from: k */
        boolean f119546k = true;

        /* renamed from: n */
        boolean f119549n = true;

        /* renamed from: o */
        boolean f119550o = true;

        /* renamed from: p */
        boolean f119551p = true;
    }

    /* renamed from: a */
    public static synchronized int m126525a(Context context, b bVar) {
        if (context == null) {
            return -1;
        }
        try {
            C30971a.m126515a().f119503a = bVar;
            if (bVar.f119537b || bVar.f119542g || bVar.f119547l) {
                if (context instanceof Application) {
                    ((Application) context).registerActivityLifecycleCallbacks(C30975e.m126523a());
                }
            }
            if (bVar.f119537b) {
                C30974d c30974dM126522a = C30974d.m126522a();
                c30974dM126522a.f119528a = bVar;
                c30974dM126522a.f119529b = Thread.getDefaultUncaughtExceptionHandler();
                try {
                    Thread.setDefaultUncaughtExceptionHandler(c30974dM126522a);
                } catch (Throwable th2) {
                    UCrash.m126512a().mo126527a("UCrash.Java", "setDefaultUncaughtExceptionHandler failed", th2);
                }
            }
            return (bVar.f119542g || bVar.f119547l) ? C30979i.m126531a().m126535a(bVar) : 0;
        } finally {
        }
    }
}
