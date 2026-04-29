package p028c4;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Queue;
import p310p3.InterfaceC6597l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C2671n {

    /* renamed from: a */
    public static final int f2204a = 31;

    /* renamed from: b */
    public static final int f2205b = 17;

    /* renamed from: c */
    public static final char[] f2206c = "0123456789abcdef".toCharArray();

    /* renamed from: d */
    public static final char[] f2207d = new char[64];

    /* renamed from: e */
    @Nullable
    public static volatile Handler f2208e;

    @NonNull
    /* renamed from: e */
    public static String m2157e(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i9 = 0; i9 < bArr.length; i9++) {
            byte b2 = bArr[i9];
            int i10 = i9 * 2;
            char[] cArr2 = f2206c;
            cArr[i10] = cArr2[(b2 & 255) >>> 4];
            cArr[i10 + 1] = cArr2[b2 & 15];
        }
        return new String(cArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2209a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f2209a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2209a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2209a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f2209a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f2209a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: c */
    public static boolean m2155c(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj instanceof InterfaceC6597l ? ((InterfaceC6597l) obj).m21694a(obj2) : obj.equals(obj2);
    }

    /* renamed from: d */
    public static boolean m2156d(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @NonNull
    /* renamed from: f */
    public static <T> Queue<T> m2158f(int i9) {
        return new ArrayDeque(i9);
    }

    /* renamed from: g */
    public static int m2159g(int i9, int i10, @Nullable Bitmap.Config config) {
        return i9 * i10 * m2161i(config);
    }

    /* renamed from: i */
    public static int m2161i(@Nullable Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i9 = a.f2209a[config.ordinal()];
        int i10 = 1;
        if (i9 != 1) {
            i10 = 2;
            if (i9 != 2 && i9 != 3) {
                return i9 != 4 ? 4 : 8;
            }
        }
        return i10;
    }

    @NonNull
    /* renamed from: k */
    public static <T> List<T> m2163k(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t9 : collection) {
            if (t9 != null) {
                arrayList.add(t9);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static Handler m2164l() {
        if (f2208e == null) {
            synchronized (C2671n.class) {
                try {
                    if (f2208e == null) {
                        f2208e = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f2208e;
    }

    /* renamed from: m */
    public static int m2165m(float f10) {
        return m2166n(f10, 17);
    }

    /* renamed from: o */
    public static int m2167o(int i9) {
        return m2168p(i9, 17);
    }

    /* renamed from: p */
    public static int m2168p(int i9, int i10) {
        return (i10 * 31) + i9;
    }

    /* renamed from: q */
    public static int m2169q(@Nullable Object obj, int i9) {
        return m2168p(obj == null ? 0 : obj.hashCode(), i9);
    }

    /* renamed from: r */
    public static int m2170r(boolean z9) {
        return m2171s(z9, 17);
    }

    /* renamed from: v */
    public static boolean m2174v(int i9) {
        return i9 > 0 || i9 == Integer.MIN_VALUE;
    }

    @NonNull
    /* renamed from: z */
    public static String m2178z(@NonNull byte[] bArr) {
        String strM2157e;
        char[] cArr = f2207d;
        synchronized (cArr) {
            strM2157e = m2157e(bArr, cArr);
        }
        return strM2157e;
    }

    /* renamed from: a */
    public static void m2153a() {
        if (m2172t()) {
        } else {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: b */
    public static void m2154b() {
        if (m2173u()) {
        } else {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    public static int m2160h(@NonNull Bitmap bitmap) {
        if (!bitmap.isRecycled()) {
            try {
                return bitmap.getAllocationByteCount();
            } catch (NullPointerException unused) {
                return bitmap.getHeight() * bitmap.getRowBytes();
            }
        }
        throw new IllegalStateException("Cannot obtain size for recycled Bitmap: " + bitmap + "[" + bitmap.getWidth() + "x" + bitmap.getHeight() + "] " + bitmap.getConfig());
    }

    @Deprecated
    /* renamed from: j */
    public static int m2162j(@NonNull Bitmap bitmap) {
        return m2160h(bitmap);
    }

    /* renamed from: n */
    public static int m2166n(float f10, int i9) {
        return m2168p(Float.floatToIntBits(f10), i9);
    }

    /* renamed from: s */
    public static int m2171s(boolean z9, int i9) {
        return m2168p(z9 ? 1 : 0, i9);
    }

    /* renamed from: t */
    public static boolean m2172t() {
        return !m2173u();
    }

    /* renamed from: u */
    public static boolean m2173u() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public static boolean m2175w(int i9, int i10) {
        if (m2174v(i9) && m2174v(i10)) {
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public static void m2176x(Runnable runnable) {
        m2164l().post(runnable);
    }

    /* renamed from: y */
    public static void m2177y(Runnable runnable) {
        m2164l().removeCallbacks(runnable);
    }
}
