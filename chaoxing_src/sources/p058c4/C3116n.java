package p058c4;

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
import kotlin.text.C36673i;
import p849p3.InterfaceC38888l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: c4.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3116n {

    /* renamed from: a */
    public static final int f3695a = 31;

    /* renamed from: b */
    public static final int f3696b = 17;

    /* renamed from: c */
    public static final char[] f3697c = C36673i.f136455a.toCharArray();

    /* renamed from: d */
    public static final char[] f3698d = new char[64];

    /* renamed from: e */
    @Nullable
    public static volatile Handler f3699e;

    @NonNull
    /* renamed from: e */
    public static String m5088e(@NonNull byte[] bArr, @NonNull char[] cArr) {
        for (int i11 = 0; i11 < bArr.length; i11++) {
            byte b11 = bArr[i11];
            int i12 = i11 * 2;
            char[] cArr2 = f3697c;
            cArr[i12] = cArr2[(b11 & 255) >>> 4];
            cArr[i12 + 1] = cArr2[b11 & 15];
        }
        return new String(cArr);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: c4.n$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3700a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f3700a = iArr;
            try {
                iArr[Bitmap.Config.ALPHA_8.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3700a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3700a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f3700a[Bitmap.Config.RGBA_F16.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f3700a[Bitmap.Config.ARGB_8888.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: c */
    public static boolean m5086c(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj instanceof InterfaceC38888l ? ((InterfaceC38888l) obj).m158800a(obj2) : obj.equals(obj2);
    }

    /* renamed from: d */
    public static boolean m5087d(@Nullable Object obj, @Nullable Object obj2) {
        return obj == null ? obj2 == null : obj.equals(obj2);
    }

    @NonNull
    /* renamed from: f */
    public static <T> Queue<T> m5089f(int i11) {
        return new ArrayDeque(i11);
    }

    /* renamed from: g */
    public static int m5090g(int i11, int i12, @Nullable Bitmap.Config config) {
        return i11 * i12 * m5092i(config);
    }

    /* renamed from: i */
    public static int m5092i(@Nullable Bitmap.Config config) {
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        int i11 = a.f3700a[config.ordinal()];
        int i12 = 1;
        if (i11 != 1) {
            i12 = 2;
            if (i11 != 2 && i11 != 3) {
                return i11 != 4 ? 4 : 8;
            }
        }
        return i12;
    }

    @NonNull
    /* renamed from: k */
    public static <T> List<T> m5094k(@NonNull Collection<T> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        for (T t11 : collection) {
            if (t11 != null) {
                arrayList.add(t11);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public static Handler m5095l() {
        if (f3699e == null) {
            synchronized (C3116n.class) {
                try {
                    if (f3699e == null) {
                        f3699e = new Handler(Looper.getMainLooper());
                    }
                } finally {
                }
            }
        }
        return f3699e;
    }

    /* renamed from: m */
    public static int m5096m(float f11) {
        return m5097n(f11, 17);
    }

    /* renamed from: o */
    public static int m5098o(int i11) {
        return m5099p(i11, 17);
    }

    /* renamed from: p */
    public static int m5099p(int i11, int i12) {
        return (i12 * 31) + i11;
    }

    /* renamed from: q */
    public static int m5100q(@Nullable Object obj, int i11) {
        return m5099p(obj == null ? 0 : obj.hashCode(), i11);
    }

    /* renamed from: r */
    public static int m5101r(boolean z11) {
        return m5102s(z11, 17);
    }

    /* renamed from: v */
    public static boolean m5105v(int i11) {
        return i11 > 0 || i11 == Integer.MIN_VALUE;
    }

    @NonNull
    /* renamed from: z */
    public static String m5109z(@NonNull byte[] bArr) {
        String strM5088e;
        char[] cArr = f3698d;
        synchronized (cArr) {
            strM5088e = m5088e(bArr, cArr);
        }
        return strM5088e;
    }

    /* renamed from: a */
    public static void m5084a() {
        if (m5103t()) {
        } else {
            throw new IllegalArgumentException("You must call this method on a background thread");
        }
    }

    /* renamed from: b */
    public static void m5085b() {
        if (m5104u()) {
        } else {
            throw new IllegalArgumentException("You must call this method on the main thread");
        }
    }

    @TargetApi(19)
    /* renamed from: h */
    public static int m5091h(@NonNull Bitmap bitmap) {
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
    public static int m5093j(@NonNull Bitmap bitmap) {
        return m5091h(bitmap);
    }

    /* renamed from: n */
    public static int m5097n(float f11, int i11) {
        return m5099p(Float.floatToIntBits(f11), i11);
    }

    /* renamed from: s */
    public static int m5102s(boolean z11, int i11) {
        return m5099p(z11 ? 1 : 0, i11);
    }

    /* renamed from: t */
    public static boolean m5103t() {
        return !m5104u();
    }

    /* renamed from: u */
    public static boolean m5104u() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return true;
        }
        return false;
    }

    /* renamed from: w */
    public static boolean m5106w(int i11, int i12) {
        if (m5105v(i11) && m5105v(i12)) {
            return true;
        }
        return false;
    }

    /* renamed from: x */
    public static void m5107x(Runnable runnable) {
        m5095l().post(runnable);
    }

    /* renamed from: y */
    public static void m5108y(Runnable runnable) {
        m5095l().removeCallbacks(runnable);
    }
}
