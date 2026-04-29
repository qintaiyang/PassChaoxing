package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RawRes;
import androidx.annotation.WorkerThread;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.alibaba.android.arouter.utils.C3208a;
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
import org.json.JSONObject;
import p024c0.C2640f;
import p222h0.C5973w;
import p232i0.C6002f;
import p232i0.C6006j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.airbnb.lottie.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3192x {

    /* renamed from: a */
    public static final Map<String, C3189v0<C3152k>> f5598a = new HashMap();

    /* renamed from: b */
    public static final byte[] f5599b = {80, 75, 3, 4};

    @WorkerThread
    /* renamed from: u */
    public static C3185t0<C3152k> m6336u(InputStream inputStream, @Nullable String str) {
        return m6337v(inputStream, str, true);
    }

    @WorkerThread
    /* renamed from: x */
    public static C3185t0<C3152k> m6339x(JsonReader jsonReader, @Nullable String str) {
        return m6340y(jsonReader, str, true);
    }

    @WorkerThread
    /* renamed from: A */
    public static C3185t0<C3152k> m6299A(String str, @Nullable String str2) {
        return m6339x(JsonReader.m6239i0(okio.s0.e(okio.s0.u(new ByteArrayInputStream(str.getBytes())))), str2);
    }

    /* renamed from: D */
    public static C3189v0<C3152k> m6302D(Context context, @RawRes final int i9, @Nullable final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return m6327l(str, new Callable() { // from class: com.airbnb.lottie.m
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6316a(weakReference, applicationContext, i9, str);
            }
        });
    }

    /* renamed from: G */
    public static C3189v0<C3152k> m6305G(Context context, String str) {
        return m6306H(context, str, "url_" + str);
    }

    /* renamed from: H */
    public static C3189v0<C3152k> m6306H(final Context context, final String str, @Nullable final String str2) {
        return m6327l(str2, new Callable() { // from class: com.airbnb.lottie.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6318c(context, str, str2);
            }
        });
    }

    /* renamed from: K */
    public static C3189v0<C3152k> m6309K(final ZipInputStream zipInputStream, @Nullable final String str) {
        return m6327l(str, new Callable() { // from class: com.airbnb.lottie.n
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6310L(zipInputStream, str);
            }
        });
    }

    @WorkerThread
    /* renamed from: M */
    public static C3185t0<C3152k> m6311M(ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        HashMap map = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            C3152k c3152kM6287b = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    c3152kM6287b = m6340y(JsonReader.m6239i0(okio.s0.e(okio.s0.u(zipInputStream))), null, false).m6287b();
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    map.put(name.split("/")[r1.length - 1], NBSBitmapFactoryInstrumentation.decodeStream(zipInputStream));
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (c3152kM6287b == null) {
                return new C3185t0<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                C3165o0 c3165o0M6329n = m6329n(c3152kM6287b, (String) entry.getKey());
                if (c3165o0M6329n != null) {
                    c3165o0M6329n.m6237h(C6006j.m20251m((Bitmap) entry.getValue(), c3165o0M6329n.m6235f(), c3165o0M6329n.m6233d()));
                }
            }
            for (Map.Entry<String, C3165o0> entry2 : c3152kM6287b.m6088j().entrySet()) {
                if (entry2.getValue().m6230a() == null) {
                    return new C3185t0<>((Throwable) new IllegalStateException("There is no image for " + entry2.getValue().m6232c()));
                }
            }
            if (str != null) {
                C2640f.m2050c().m2053d(str, c3152kM6287b);
            }
            return new C3185t0<>(c3152kM6287b);
        } catch (IOException e10) {
            return new C3185t0<>((Throwable) e10);
        }
    }

    /* renamed from: P */
    public static String m6314P(Context context, @RawRes int i9) {
        StringBuilder sb = new StringBuilder();
        sb.append("rawRes");
        sb.append(m6312N(context) ? "_night_" : "_day_");
        sb.append(i9);
        return sb.toString();
    }

    /* renamed from: d */
    public static /* synthetic */ void m6319d(String str, AtomicBoolean atomicBoolean, Throwable th) {
        f5598a.remove(str);
        atomicBoolean.set(true);
    }

    /* renamed from: i */
    public static /* synthetic */ void m6324i(String str, AtomicBoolean atomicBoolean, C3152k c3152k) {
        f5598a.remove(str);
        atomicBoolean.set(true);
    }

    /* renamed from: j */
    public static /* synthetic */ C3185t0 m6325j(C3152k c3152k) {
        return new C3185t0(c3152k);
    }

    /* renamed from: l */
    public static C3189v0<C3152k> m6327l(@Nullable final String str, Callable<C3185t0<C3152k>> callable) {
        final C3152k c3152kM2052b = str == null ? null : C2640f.m2050c().m2052b(str);
        if (c3152kM2052b != null) {
            return new C3189v0<>(new Callable() { // from class: com.airbnb.lottie.u
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C3192x.m6325j(c3152kM2052b);
                }
            });
        }
        if (str != null) {
            Map<String, C3189v0<C3152k>> map = f5598a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        C3189v0<C3152k> c3189v0 = new C3189v0<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            c3189v0.m6291d(new InterfaceC3167p0() { // from class: com.airbnb.lottie.v
                @Override // com.airbnb.lottie.InterfaceC3167p0
                public final void onResult(Object obj) {
                    C3192x.m6324i(str, atomicBoolean, (C3152k) obj);
                }
            });
            c3189v0.m6290c(new InterfaceC3167p0() { // from class: com.airbnb.lottie.w
                @Override // com.airbnb.lottie.InterfaceC3167p0
                public final void onResult(Object obj) {
                    C3192x.m6319d(str, atomicBoolean, (Throwable) obj);
                }
            });
            if (!atomicBoolean.get()) {
                f5598a.put(str, c3189v0);
            }
        }
        return c3189v0;
    }

    /* renamed from: m */
    public static void m6328m(Context context) {
        f5598a.clear();
        C2640f.m2050c().m2051a();
        C3140e.m6073c(context).m19877a();
    }

    /* renamed from: o */
    public static C3189v0<C3152k> m6330o(Context context, String str) {
        return m6331p(context, str, "asset_" + str);
    }

    @WorkerThread
    /* renamed from: q */
    public static C3185t0<C3152k> m6332q(Context context, String str) {
        return m6333r(context, str, "asset_" + str);
    }

    @WorkerThread
    /* renamed from: r */
    public static C3185t0<C3152k> m6333r(Context context, String str, @Nullable String str2) {
        try {
            if (!str.endsWith(C3208a.f5660b) && !str.endsWith(".lottie")) {
                return m6336u(context.getAssets().open(str), str2);
            }
            return m6310L(new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e10) {
            return new C3185t0<>((Throwable) e10);
        }
    }

    @Deprecated
    /* renamed from: s */
    public static C3189v0<C3152k> m6334s(final JSONObject jSONObject, @Nullable final String str) {
        return m6327l(str, new Callable() { // from class: com.airbnb.lottie.p
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6300B(jSONObject, str);
            }
        });
    }

    /* renamed from: t */
    public static C3189v0<C3152k> m6335t(final InputStream inputStream, @Nullable final String str) {
        return m6327l(str, new Callable() { // from class: com.airbnb.lottie.o
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6336u(inputStream, str);
            }
        });
    }

    /* renamed from: w */
    public static C3189v0<C3152k> m6338w(final JsonReader jsonReader, @Nullable final String str) {
        return m6327l(str, new Callable() { // from class: com.airbnb.lottie.s
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6339x(jsonReader, str);
            }
        });
    }

    /* renamed from: z */
    public static C3189v0<C3152k> m6341z(final String str, @Nullable final String str2) {
        return m6327l(str2, new Callable() { // from class: com.airbnb.lottie.q
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6299A(str, str2);
            }
        });
    }

    @WorkerThread
    @Deprecated
    /* renamed from: B */
    public static C3185t0<C3152k> m6300B(JSONObject jSONObject, @Nullable String str) {
        return m6299A(jSONObject.toString(), str);
    }

    /* renamed from: C */
    public static C3189v0<C3152k> m6301C(Context context, @RawRes int i9) {
        return m6302D(context, i9, m6314P(context, i9));
    }

    @WorkerThread
    /* renamed from: E */
    public static C3185t0<C3152k> m6303E(Context context, @RawRes int i9) {
        return m6304F(context, i9, m6314P(context, i9));
    }

    @WorkerThread
    /* renamed from: F */
    public static C3185t0<C3152k> m6304F(Context context, @RawRes int i9, @Nullable String str) {
        try {
            BufferedSource bufferedSourceE = okio.s0.e(okio.s0.u(context.getResources().openRawResource(i9)));
            if (m6313O(bufferedSourceE).booleanValue()) {
                return m6310L(new ZipInputStream(bufferedSourceE.inputStream()), str);
            }
            return m6336u(bufferedSourceE.inputStream(), str);
        } catch (Resources.NotFoundException e10) {
            return new C3185t0<>((Throwable) e10);
        }
    }

    @WorkerThread
    /* renamed from: I */
    public static C3185t0<C3152k> m6307I(Context context, String str) {
        return m6308J(context, str, str);
    }

    @WorkerThread
    /* renamed from: J */
    public static C3185t0<C3152k> m6308J(Context context, String str, @Nullable String str2) {
        C3185t0<C3152k> c3185t0M19885c = C3140e.m6074d(context).m19885c(str, str2);
        if (str2 != null && c3185t0M19885c.m6287b() != null) {
            C2640f.m2050c().m2053d(str2, c3185t0M19885c.m6287b());
        }
        return c3185t0M19885c;
    }

    @WorkerThread
    /* renamed from: L */
    public static C3185t0<C3152k> m6310L(ZipInputStream zipInputStream, @Nullable String str) throws IOException {
        try {
            return m6311M(zipInputStream, str);
        } finally {
            C6006j.m20241c(zipInputStream);
        }
    }

    /* renamed from: N */
    public static boolean m6312N(Context context) {
        if ((context.getResources().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    /* renamed from: O */
    public static Boolean m6313O(BufferedSource bufferedSource) {
        try {
            BufferedSource bufferedSourcePeek = bufferedSource.peek();
            for (byte b2 : f5599b) {
                if (bufferedSourcePeek.readByte() != b2) {
                    return Boolean.FALSE;
                }
            }
            bufferedSourcePeek.close();
            return Boolean.TRUE;
        } catch (Exception e10) {
            C6002f.m20197c("Failed to check zip file header", e10);
            return Boolean.FALSE;
        } catch (NoSuchMethodError unused) {
            return Boolean.FALSE;
        }
    }

    /* renamed from: Q */
    public static void m6315Q(int i9) {
        C2640f.m2050c().m2054e(i9);
    }

    /* renamed from: a */
    public static /* synthetic */ C3185t0 m6316a(WeakReference weakReference, Context context, int i9, String str) {
        Context context2 = (Context) weakReference.get();
        if (context2 != null) {
            context = context2;
        }
        return m6304F(context, i9, str);
    }

    /* renamed from: c */
    public static /* synthetic */ C3185t0 m6318c(Context context, String str, String str2) {
        C3185t0<C3152k> c3185t0M19885c = C3140e.m6074d(context).m19885c(str, str2);
        if (str2 != null && c3185t0M19885c.m6287b() != null) {
            C2640f.m2050c().m2053d(str2, c3185t0M19885c.m6287b());
        }
        return c3185t0M19885c;
    }

    @Nullable
    /* renamed from: n */
    public static C3165o0 m6329n(C3152k c3152k, String str) {
        for (C3165o0 c3165o0 : c3152k.m6088j().values()) {
            if (c3165o0.m6232c().equals(str)) {
                return c3165o0;
            }
        }
        return null;
    }

    /* renamed from: p */
    public static C3189v0<C3152k> m6331p(Context context, final String str, @Nullable final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return m6327l(str2, new Callable() { // from class: com.airbnb.lottie.t
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C3192x.m6333r(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    /* renamed from: v */
    public static C3185t0<C3152k> m6337v(InputStream inputStream, @Nullable String str, boolean z9) throws IOException {
        try {
            return m6339x(JsonReader.m6239i0(okio.s0.e(okio.s0.u(inputStream))), str);
        } finally {
            if (z9) {
                C6006j.m20241c(inputStream);
            }
        }
    }

    /* renamed from: y */
    public static C3185t0<C3152k> m6340y(JsonReader jsonReader, @Nullable String str, boolean z9) throws IOException {
        try {
            try {
                C3152k c3152kM20091a = C5973w.m20091a(jsonReader);
                if (str != null) {
                    C2640f.m2050c().m2053d(str, c3152kM20091a);
                }
                C3185t0<C3152k> c3185t0 = new C3185t0<>(c3152kM20091a);
                if (z9) {
                    C6006j.m20241c(jsonReader);
                }
                return c3185t0;
            } catch (Exception e10) {
                C3185t0<C3152k> c3185t02 = new C3185t0<>(e10);
                if (z9) {
                    C6006j.m20241c(jsonReader);
                }
                return c3185t02;
            }
        } catch (Throwable th) {
            if (z9) {
                C6006j.m20241c(jsonReader);
            }
            throw th;
        }
    }
}
