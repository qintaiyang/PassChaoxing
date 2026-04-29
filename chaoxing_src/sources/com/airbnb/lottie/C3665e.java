package com.airbnb.lottie;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.core.os.TraceCompat;
import com.alibaba.android.arouter.utils.C3734b;
import java.io.File;
import p592g0.C33198b;
import p592g0.C33202f;
import p592g0.C33203g;
import p592g0.InterfaceC33200d;
import p592g0.InterfaceC33201e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* renamed from: com.airbnb.lottie.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3665e {

    /* renamed from: a */
    public static boolean f6983a = false;

    /* renamed from: b */
    public static final String f6984b = "LOTTIE";

    /* renamed from: c */
    public static final int f6985c = 20;

    /* renamed from: d */
    public static boolean f6986d;

    /* renamed from: e */
    public static String[] f6987e;

    /* renamed from: f */
    public static long[] f6988f;

    /* renamed from: g */
    public static int f6989g;

    /* renamed from: h */
    public static int f6990h;

    /* renamed from: i */
    public static InterfaceC33201e f6991i;

    /* renamed from: j */
    public static InterfaceC33200d f6992j;

    /* renamed from: k */
    public static volatile C33203g f6993k;

    /* renamed from: l */
    public static volatile C33202f f6994l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.e$a */
    public class a implements InterfaceC33200d {

        /* renamed from: a */
        public final /* synthetic */ Context f6995a;

        public a(Context context) {
            this.f6995a = context;
        }

        @Override // p592g0.InterfaceC33200d
        @NonNull
        public File getCacheDir() {
            return new File(this.f6995a.getCacheDir(), "lottie_network_cache");
        }
    }

    /* renamed from: a */
    public static void m9360a(String str) {
        if (f6986d) {
            int i11 = f6989g;
            if (i11 == 20) {
                f6990h++;
                return;
            }
            f6987e[i11] = str;
            f6988f[i11] = System.nanoTime();
            TraceCompat.beginSection(str);
            f6989g++;
        }
    }

    /* renamed from: b */
    public static float m9361b(String str) {
        int i11 = f6990h;
        if (i11 > 0) {
            f6990h = i11 - 1;
            return 0.0f;
        }
        if (!f6986d) {
            return 0.0f;
        }
        int i12 = f6989g - 1;
        f6989g = i12;
        if (i12 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        }
        if (str.equals(f6987e[i12])) {
            TraceCompat.endSection();
            return (System.nanoTime() - f6988f[f6989g]) / 1000000.0f;
        }
        throw new IllegalStateException("Unbalanced trace call " + str + ". Expected " + f6987e[f6989g] + C3734b.f7400h);
    }

    @NonNull
    /* renamed from: d */
    public static C33203g m9363d(@NonNull Context context) {
        C33203g c33203g;
        C33203g c33203g2 = f6993k;
        if (c33203g2 != null) {
            return c33203g2;
        }
        synchronized (C33203g.class) {
            try {
                c33203g = f6993k;
                if (c33203g == null) {
                    C33202f c33202fM9362c = m9362c(context);
                    InterfaceC33201e c33198b = f6991i;
                    if (c33198b == null) {
                        c33198b = new C33198b();
                    }
                    c33203g = new C33203g(c33202fM9362c, c33198b);
                    f6993k = c33203g;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c33203g;
    }

    /* renamed from: e */
    public static void m9364e(InterfaceC33200d interfaceC33200d) {
        f6992j = interfaceC33200d;
    }

    /* renamed from: f */
    public static void m9365f(InterfaceC33201e interfaceC33201e) {
        f6991i = interfaceC33201e;
    }

    /* renamed from: g */
    public static void m9366g(boolean z11) {
        if (f6986d == z11) {
            return;
        }
        f6986d = z11;
        if (z11) {
            f6987e = new String[20];
            f6988f = new long[20];
        }
    }

    @NonNull
    /* renamed from: c */
    public static C33202f m9362c(@NonNull Context context) {
        C33202f c33202f;
        Context applicationContext = context.getApplicationContext();
        C33202f c33202f2 = f6994l;
        if (c33202f2 == null) {
            synchronized (C33202f.class) {
                try {
                    c33202f = f6994l;
                    if (c33202f == null) {
                        InterfaceC33200d aVar = f6992j;
                        if (aVar == null) {
                            aVar = new a(applicationContext);
                        }
                        c33202f = new C33202f(aVar);
                        f6994l = c33202f;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return c33202f;
        }
        return c33202f2;
    }
}
