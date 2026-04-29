package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import okio.BufferedSource;
import okio.C38239s0;
import org.json.JSONObject;
import p054c0.C3045f;
import p610h0.C33497w;
import p641i0.C33735f;
import p641i0.C33739j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.airbnb.lottie.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3717x {

    /* renamed from: a */
    public static final Map<String, C3714v0<C3677k>> f7325a = new HashMap();

    /* renamed from: b */
    public static final byte[] f7326b = {80, 75, 3, 4};

    @WorkerThread
    /* renamed from: u */
    public static C3710t0<C3677k> m9624u(InputStream inputStream, @Nullable String str) {
        return m9625v(inputStream, str, true);
    }

    @WorkerThread
    /* renamed from: x */
    public static C3710t0<C3677k> m9627x(JsonReader jsonReader, @Nullable String str) {
        return m9628y(jsonReader, str, true);
    }

    @WorkerThread
    /* renamed from: A */
    public static C3710t0<C3677k> m9587A(String str, @Nullable String str2) {
        return m9627x(JsonReader.m9527i0(C38239s0.m157770e(C38239s0.m157786u(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    /* renamed from: D */
    public static C3714v0<C3677k> m9590D(Context context, @RawRes final int i11, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m9615l(str, new Callable() { // from class: com.airbnb.lottie.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9604a(weakReference, applicationContext, i11, str);
            }
        });
    }

    /* renamed from: G */
    public static C3714v0<C3677k> m9593G(Context context, String str) {
        return m9594H(context, str, "url_" + str);
    }

    /* renamed from: H */
    public static C3714v0<C3677k> m9594H(final Context context, final String str, @Nullable final String str2) {
        return m9615l(str2, new Callable() { // from class: com.airbnb.lottie.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9606c(context, str, str2);
            }
        });
    }

    /* renamed from: K */
    public static C3714v0<C3677k> m9597K(final ZipInputStream zipInputStream, @Nullable final String str) {
        return m9615l(str, new Callable() { // from class: com.airbnb.lottie.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9598L(zipInputStream, str);
            }
        });
    }

    @WorkerThread
    /* renamed from: M */
    public static C3710t0<C3677k> m9599M(ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C3677k c3677kM9575b = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    c3677kM9575b = m9628y(JsonReader.m9527i0(C38239s0.m157770e(C38239s0.m157786u(zipInputStream))), null, false).m9575b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(C19747o.f72588d) || name.contains(".jpeg")) {
                    map.put(name.split("/")[r1.length - 1], NBSBitmapFactoryInstrumentation.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c3677kM9575b == null) {
                return new C3710t0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C3690o0 c3690o0M9617n = m9617n(c3677kM9575b, (String) entry.getKey());
                if (c3690o0M9617n != null) {
                    c3690o0M9617n.m9525h(C33739j.m136680m((Bitmap) entry.getValue(), c3690o0M9617n.m9523f(), c3690o0M9617n.m9521d()));
                }
            }
            for (Map.Entry<String, C3690o0> entry2 : c3677kM9575b.m9377j().entrySet()) {
                if (entry2.getValue().m9518a() == null) {
                    return new C3710t0<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().m9520c()));
                }
            }
            if (str != null) {
                C3045f.m4854c().m4857d(str, c3677kM9575b);
            }
            return new C3710t0<>(c3677kM9575b);
        } catch (IOException e11) {
            return new C3710t0<>((Throwable) e11);
        }
    }

    /* renamed from: P */
    public static String m9602P(Context context, @RawRes int i11) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("rawRes");
        sb2.append(m9600N(context) ? "_night_" : "_day_");
        sb2.append(i11);
        return sb2.toString();
    }

    /* renamed from: d */
    public static /* synthetic */ void m9607d(String str, AtomicBoolean atomicBoolean, Throwable th2) {
        f7325a.remove(str);
        atomicBoolean.set(true);
    }

    /* renamed from: i */
    public static /* synthetic */ void m9612i(String str, AtomicBoolean atomicBoolean, C3677k c3677k) {
        f7325a.remove(str);
        atomicBoolean.set(true);
    }

    /* renamed from: j */
    public static /* synthetic */ C3710t0 m9613j(C3677k c3677k) {
        return new C3710t0(c3677k);
    }

    /* renamed from: l */
    public static C3714v0<C3677k> m9615l(@Nullable final String str, Callable<C3710t0<C3677k>> callable) {
        final C3677k c3677kM4856b = str == null ? null : C3045f.m4854c().m4856b(str);
        if (c3677kM4856b != null) {
            return new C3714v0<>(new Callable() { // from class: com.airbnb.lottie.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C3717x.m9613j(c3677kM4856b);
                }
            });
        }
        if (str != null) {
            Map<String, C3714v0<C3677k>> map = f7325a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C3714v0<C3677k> c3714v0 = new C3714v0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c3714v0.m9579d(new InterfaceC3692p0() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.InterfaceC3692p0
                public final void onResult(Object obj) {
                    C3717x.m9612i(str, atomicBoolean, (C3677k) obj);
                }
            });
            c3714v0.m9578c(new InterfaceC3692p0() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.InterfaceC3692p0
                public final void onResult(Object obj) {
                    C3717x.m9607d(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f7325a.put(str, c3714v0);
            }
        }
        return c3714v0;
    }

    /* renamed from: m */
    public static void m9616m(Context context) {
        f7325a.clear();
        C3045f.m4854c().m4855a();
        C3665e.m9362c(context).m134831a();
    }

    /* renamed from: o */
    public static C3714v0<C3677k> m9618o(Context context, String str) {
        return m9619p(context, str, "asset_" + str);
    }

    @WorkerThread
    /* renamed from: q */
    public static C3710t0<C3677k> m9620q(Context context, String str) {
        return m9621r(context, str, "asset_" + str);
    }

    @WorkerThread
    /* renamed from: r */
    public static C3710t0<C3677k> m9621r(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return m9624u(context.getAssets().open(str), str2);
            }
            return m9598L(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e11) {
            return new C3710t0<>((Throwable) e11);
        }
    }

    @Deprecated
    /* renamed from: s */
    public static C3714v0<C3677k> m9622s(final JSONObject jSONObject, @Nullable final String str) {
        return m9615l(str, new Callable() { // from class: com.airbnb.lottie.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9588B(jSONObject, str);
            }
        });
    }

    /* renamed from: t */
    public static C3714v0<C3677k> m9623t(final InputStream inputStream, @Nullable final String str) {
        return m9615l(str, new Callable() { // from class: com.airbnb.lottie.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9624u(inputStream, str);
            }
        });
    }

    /* renamed from: w */
    public static C3714v0<C3677k> m9626w(final JsonReader jsonReader, @Nullable final String str) {
        return m9615l(str, new Callable() { // from class: com.airbnb.lottie.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9627x(jsonReader, str);
            }
        });
    }

    /* renamed from: z */
    public static C3714v0<C3677k> m9629z(final String str, @Nullable final String str2) {
        return m9615l(str2, new Callable() { // from class: com.airbnb.lottie.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9587A(str, str2);
            }
        });
    }

    @WorkerThread
    @Deprecated
    /* renamed from: B */
    public static C3710t0<C3677k> m9588B(JSONObject jSONObject, @Nullable String str) {
        return m9587A(jSONObject.toString(), str);
    }

    /* renamed from: C */
    public static C3714v0<C3677k> m9589C(Context context, @RawRes int i11) {
        return m9590D(context, i11, m9602P(context, i11));
    }

    @WorkerThread
    /* renamed from: E */
    public static C3710t0<C3677k> m9591E(Context context, @RawRes int i11) {
        return m9592F(context, i11, m9602P(context, i11));
    }

    @WorkerThread
    /* renamed from: F */
    public static C3710t0<C3677k> m9592F(Context context, @RawRes int i11, @Nullable String str) {
        try {
            BufferedSource bufferedSourceM157770e = C38239s0.m157770e(C38239s0.m157786u(context.getResources().openRawResource(i11)));
            if (m9601O(bufferedSourceM157770e).booleanValue()) {
                return m9598L(new ZipInputStream(bufferedSourceM157770e.inputStream()), str);
            }
            return m9624u(bufferedSourceM157770e.inputStream(), str);
        } catch (Resources.NotFoundException e11) {
            return new C3710t0<>((Throwable) e11);
        }
    }

    @WorkerThread
    /* renamed from: I */
    public static C3710t0<C3677k> m9595I(Context context, String str) {
        return m9596J(context, str, str);
    }

    @WorkerThread
    /* renamed from: J */
    public static C3710t0<C3677k> m9596J(Context context, String str, @Nullable String str2) {
        C3710t0<C3677k> c3710t0M134839c = C3665e.m9363d(context).m134839c(str, str2);
        if (str2 != null && c3710t0M134839c.m9575b() != null) {
            C3045f.m4854c().m4857d(str2, c3710t0M134839c.m9575b());
        }
        return c3710t0M134839c;
    }

    @WorkerThread
    /* renamed from: L */
    public static C3710t0<C3677k> m9598L(ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        try {
            return m9599M(zipInputStream, str);
        } finally {
            C33739j.m136670c(zipInputStream);
        }
    }

    /* renamed from: N */
    public static boolean m9600N(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    /* renamed from: O */
    public static Boolean m9601O(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b11 : f7326b) {
                if (bufferedSourcePeek.readByte() != b11) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e11) {
            C33735f.m136626c("Failed to check zip file header", e11);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: Q */
    public static void m9603Q(int i11) {
        C3045f.m4854c().m4858e(i11);
    }

    /* renamed from: a */
    public static /* synthetic */ C3710t0 m9604a(WeakReference weakReference, Context context, int i11, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m9592F(context, i11, str);
    }

    /* renamed from: c */
    public static /* synthetic */ C3710t0 m9606c(Context context, String str, String str2) {
        C3710t0<C3677k> c3710t0M134839c = C3665e.m9363d(context).m134839c(str, str2);
        if (str2 != null && c3710t0M134839c.m9575b() != null) {
            C3045f.m4854c().m4857d(str2, c3710t0M134839c.m9575b());
        }
        return c3710t0M134839c;
    }

    @Nullable
    /* renamed from: n */
    public static C3690o0 m9617n(C3677k c3677k, String str) {
        for (C3690o0 c3690o0 : c3677k.m9377j().values()) {
            if (c3690o0.m9520c().equals(str)) {
                return c3690o0;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static C3714v0<C3677k> m9619p(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m9615l(str2, new Callable() { // from class: com.airbnb.lottie.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3717x.m9621r(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* renamed from: v */
    public static C3710t0<C3677k> m9625v(InputStream inputStream, @Nullable String str, boolean z11) throws IOException {
        try {
            return m9627x(JsonReader.m9527i0(C38239s0.m157770e(C38239s0.m157786u(inputStream))), str);
        } finally {
            if (z11) {
                C33739j.m136670c(inputStream);
            }
        }
    }

    /* renamed from: y */
    public static C3710t0<C3677k> m9628y(JsonReader jsonReader, @Nullable String str, boolean z11) throws IOException {
        try {
            try {
                C3677k c3677kM135644a = C33497w.m135644a(jsonReader);
                if (str != null) {
                    C3045f.m4854c().m4857d(str, c3677kM135644a);
                }
                C3710t0<C3677k> c3710t0 = new C3710t0<>(c3677kM135644a);
                if (z11) {
                    C33739j.m136670c(jsonReader);
                }
                return c3710t0;
            } catch (Exception e11) {
                C3710t0<C3677k> c3710t02 = new C3710t0<>(e11);
                if (z11) {
                    C33739j.m136670c(jsonReader);
                }
                return c3710t02;
            }
        } catch (Throwable th2) {
            if (z11) {
                C33739j.m136670c(jsonReader);
            }
            throw th2;
        }
    }
}
