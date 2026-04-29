package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import com.alibaba.android.arouter.utils.C3209b;
import java.io.File;
import p212g0.C5884b;
import p212g0.C5888f;
import p212g0.C5889g;
import p212g0.InterfaceC5886d;
import p212g0.InterfaceC5887e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3140e {

    /* renamed from: a */
    public static boolean f5256a = false;

    /* renamed from: b */
    public static final String f5257b = "LOTTIE";

    /* renamed from: c */
    public static final int f5258c = 20;

    /* renamed from: d */
    public static boolean f5259d;

    /* renamed from: e */
    public static String[] f5260e;

    /* renamed from: f */
    public static long[] f5261f;

    /* renamed from: g */
    public static int f5262g;

    /* renamed from: h */
    public static int f5263h;

    /* renamed from: i */
    public static InterfaceC5887e f5264i;

    /* renamed from: j */
    public static InterfaceC5886d f5265j;

    /* renamed from: k */
    public static volatile C5889g f5266k;

    /* renamed from: l */
    public static volatile C5888f f5267l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.e$a */
    public class a implements InterfaceC5886d {

        /* renamed from: a */
        public final /* synthetic */ Context f5268a;

        public a(Context context) {
            this.f5268a = context;
        }

        @Override // p212g0.InterfaceC5886d
        @NonNull
        public File getCacheDir() {
            return new File(this.f5268a.getCacheDir(), "lottie_network_cache");
        }
    }

    /* renamed from: a */
    public static void m6071a(String str) {
        if (f5259d) {
            int i9 = f5262g;
            if (i9 == 20) {
                f5263h++;
                return;
            }
            f5260e[i9] = str;
            f5261f[i9] = System.nanoTime();
            TraceCompat.beginSection(str);
            f5262g++;
        }
    }

    /* renamed from: b */
    public static float m6072b(String str) {
        int i9 = f5263h;
        if (i9 > 0) {
            f5263h = i9 - 1;
            return 0.0f;
        }
        if (!f5259d) {
            return 0.0f;
        }
        int i10 = f5262g - 1;
        f5262g = i10;
        if (i10 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f5260e[i10])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f5261f[f5262g]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f5260e[f5262g] + C3209b.f5673h);
    }

    @NonNull
    /* renamed from: d */
    public static C5889g m6074d(@NonNull Context context) {
        C5889g c5889g;
        C5889g c5889g2 = f5266k;
        if (c5889g2 != null) {
            return c5889g2;
        }
        synchronized (C5889g.class) {
            try {
                c5889g = f5266k;
                if (c5889g == null) {
                    C5888f c5888fM6073c = m6073c(context);
                    InterfaceC5887e c5884b = f5264i;
                    if (c5884b == null) {
                        c5884b = new C5884b();
                    }
                    c5889g = new C5889g(c5888fM6073c, c5884b);
                    f5266k = c5889g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c5889g;
    }

    /* renamed from: e */
    public static void m6075e(InterfaceC5886d interfaceC5886d) {
        f5265j = interfaceC5886d;
    }

    /* renamed from: f */
    public static void m6076f(InterfaceC5887e interfaceC5887e) {
        f5264i = interfaceC5887e;
    }

    /* renamed from: g */
    public static void m6077g(boolean z9) {
        if (f5259d == z9) {
            return;
        }
        f5259d = z9;
        if (z9) {
            f5260e = new String[20];
            f5261f = new long[20];
        }
    }

    @NonNull
    /* renamed from: c */
    public static C5888f m6073c(@NonNull Context context) {
        C5888f c5888f;
        Context applicationContext = context.getApplicationContext();
        C5888f c5888f2 = f5267l;
        if (c5888f2 == null) {
            synchronized (C5888f.class) {
                try {
                    c5888f = f5267l;
                    if (c5888f == null) {
                        InterfaceC5886d aVar = f5265j;
                        if (aVar == null) {
                            aVar = new a(applicationContext);
                        }
                        c5888f = new C5888f(aVar);
                        f5267l = c5888f;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return c5888f;
        }
        return c5888f2;
    }
}
