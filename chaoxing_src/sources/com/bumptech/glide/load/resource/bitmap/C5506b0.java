package com.bumptech.glide.load.resource.bitmap;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.GuardedBy;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import p058c4.C3116n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C5506b0 {

    /* renamed from: g */
    public static final String f16210g = "HardwareConfig";

    /* renamed from: h */
    public static final boolean f16211h;

    /* renamed from: i */
    public static final boolean f16212i;

    /* renamed from: j */
    @VisibleForTesting
    public static final int f16213j = 128;

    /* renamed from: k */
    public static final int f16214k = 0;

    /* renamed from: l */
    public static final File f16215l;

    /* renamed from: m */
    public static final int f16216m = 50;

    /* renamed from: n */
    public static final int f16217n = 700;

    /* renamed from: o */
    public static final int f16218o = 20000;

    /* renamed from: p */
    public static final int f16219p = -1;

    /* renamed from: q */
    public static volatile C5506b0 f16220q;

    /* renamed from: r */
    public static volatile int f16221r;

    /* renamed from: b */
    public final int f16223b;

    /* renamed from: c */
    public final int f16224c;

    /* renamed from: d */
    @GuardedBy("this")
    public int f16225d;

    /* renamed from: e */
    @GuardedBy("this")
    public boolean f16226e = true;

    /* renamed from: f */
    public final AtomicBoolean f16227f = new AtomicBoolean(false);

    /* renamed from: a */
    public final boolean f16222a = m17969h();

    /* renamed from: f */
    public final synchronized boolean m17976f() {
        try {
            boolean z11 = true;
            int i11 = this.f16225d + 1;
            this.f16225d = i11;
            if (i11 >= 50) {
                this.f16225d = 0;
                int length = f16215l.list().length;
                long jM17975e = m17975e();
                if (length >= jM17975e) {
                    z11 = false;
                }
                this.f16226e = z11;
                if (!z11 && Log.isLoggable(C5539v.f16293f, 5)) {
                    Log.w(C5539v.f16293f, "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM17975e);
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return this.f16226e;
    }

    /* renamed from: g */
    public boolean m17977g(int i11, int i12, boolean z11, boolean z12) {
        if (!z11) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f16222a) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f16212i) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m17973b()) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z12) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i13 = this.f16224c;
        if (i11 < i13) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i12 < i13) {
            if (Log.isLoggable(f16210g, 2)) {
                Log.v(f16210g, "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (m17976f()) {
            return true;
        }
        if (Log.isLoggable(f16210g, 2)) {
            Log.v(f16210g, "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    static {
        int i11 = Build.VERSION.SDK_INT;
        f16211h = i11 < 29;
        f16212i = i11 >= 26;
        f16215l = new File("/proc/self/fd");
        f16221r = -1;
    }

    /* renamed from: d */
    public static C5506b0 m17968d() {
        if (f16220q == null) {
            synchronized (C5506b0.class) {
                try {
                    if (f16220q == null) {
                        f16220q = new C5506b0();
                    }
                } finally {
                }
            }
        }
        return f16220q;
    }

    /* renamed from: i */
    public static boolean m17970i() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        Iterator it = Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play").iterator();
        while (it.hasNext()) {
            if (Build.MODEL.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public static boolean m17971j() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: b */
    public final boolean m17973b() {
        return f16211h && !this.f16227f.get();
    }

    /* renamed from: e */
    public final int m17975e() {
        return f16221r != -1 ? f16221r : this.f16223b;
    }

    @VisibleForTesting
    public C5506b0() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f16223b = 20000;
            this.f16224c = 0;
        } else {
            this.f16223b = 700;
            this.f16224c = 128;
        }
    }

    /* renamed from: h */
    public static boolean m17969h() {
        if (!m17970i() && !m17971j()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m17972a() {
        C3116n.m5085b();
        return !this.f16227f.get();
    }

    /* renamed from: c */
    public void m17974c() {
        C3116n.m5085b();
        this.f16227f.set(false);
    }

    @TargetApi(26)
    /* renamed from: k */
    public boolean m17978k(int i11, int i12, BitmapFactory.Options options, boolean z11, boolean z12) {
        boolean zM17977g = m17977g(i11, i12, z11, z12);
        if (zM17977g) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM17977g;
    }

    /* renamed from: l */
    public void m17979l() {
        C3116n.m5085b();
        this.f16227f.set(true);
    }
}
