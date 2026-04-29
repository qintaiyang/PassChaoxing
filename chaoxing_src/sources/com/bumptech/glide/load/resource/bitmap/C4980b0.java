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
import p028c4.C2671n;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.resource.bitmap.b0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4980b0 {

    /* renamed from: g */
    public static final String f14483g = "HardwareConfig";

    /* renamed from: h */
    public static final boolean f14484h;

    /* renamed from: i */
    public static final boolean f14485i;

    /* renamed from: j */
    @VisibleForTesting
    public static final int f14486j = 128;

    /* renamed from: k */
    public static final int f14487k = 0;

    /* renamed from: l */
    public static final File f14488l;

    /* renamed from: m */
    public static final int f14489m = 50;

    /* renamed from: n */
    public static final int f14490n = 700;

    /* renamed from: o */
    public static final int f14491o = 20000;

    /* renamed from: p */
    public static final int f14492p = -1;

    /* renamed from: q */
    public static volatile C4980b0 f14493q;

    /* renamed from: r */
    public static volatile int f14494r;

    /* renamed from: b */
    public final int f14496b;

    /* renamed from: c */
    public final int f14497c;

    /* renamed from: d */
    @GuardedBy("this")
    public int f14498d;

    /* renamed from: e */
    @GuardedBy("this")
    public boolean f14499e = true;

    /* renamed from: f */
    public final AtomicBoolean f14500f = new AtomicBoolean(false);

    /* renamed from: a */
    public final boolean f14495a = m14699h();

    /* renamed from: f */
    public final synchronized boolean m14706f() {
        try {
            boolean z9 = true;
            int i9 = this.f14498d + 1;
            this.f14498d = i9;
            if (i9 >= 50) {
                this.f14498d = 0;
                int length = f14488l.list().length;
                long jM14705e = m14705e();
                if (length >= jM14705e) {
                    z9 = false;
                }
                this.f14499e = z9;
                if (!z9 && Log.isLoggable(C5013v.f14566f, 5)) {
                    Log.w(C5013v.f14566f, "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + jM14705e);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.f14499e;
    }

    /* renamed from: g */
    public boolean m14707g(int i9, int i10, boolean z9, boolean z10) {
        if (!z9) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed by caller");
            }
            return false;
        }
        if (!this.f14495a) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed by device model");
            }
            return false;
        }
        if (!f14485i) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed by sdk");
            }
            return false;
        }
        if (m14703b()) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed by app state");
            }
            return false;
        }
        if (z10) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed because exif orientation is required");
            }
            return false;
        }
        int i11 = this.f14497c;
        if (i9 < i11) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed because width is too small");
            }
            return false;
        }
        if (i10 < i11) {
            if (Log.isLoggable(f14483g, 2)) {
                Log.v(f14483g, "Hardware config disallowed because height is too small");
            }
            return false;
        }
        if (m14706f()) {
            return true;
        }
        if (Log.isLoggable(f14483g, 2)) {
            Log.v(f14483g, "Hardware config disallowed because there are insufficient FDs");
        }
        return false;
    }

    static {
        int i9 = Build.VERSION.SDK_INT;
        f14484h = i9 < 29;
        f14485i = i9 >= 26;
        f14488l = new File("/proc/self/fd");
        f14494r = -1;
    }

    /* renamed from: d */
    public static C4980b0 m14698d() {
        if (f14493q == null) {
            synchronized (C4980b0.class) {
                try {
                    if (f14493q == null) {
                        f14493q = new C4980b0();
                    }
                } finally {
                }
            }
        }
        return f14493q;
    }

    /* renamed from: i */
    public static boolean m14700i() {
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
    public static boolean m14701j() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    /* renamed from: b */
    public final boolean m14703b() {
        return f14484h && !this.f14500f.get();
    }

    /* renamed from: e */
    public final int m14705e() {
        return f14494r != -1 ? f14494r : this.f14496b;
    }

    @VisibleForTesting
    public C4980b0() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f14496b = 20000;
            this.f14497c = 0;
        } else {
            this.f14496b = 700;
            this.f14497c = 128;
        }
    }

    /* renamed from: h */
    public static boolean m14699h() {
        if (!m14700i() && !m14701j()) {
            return true;
        }
        return false;
    }

    /* renamed from: a */
    public boolean m14702a() {
        C2671n.m2154b();
        return !this.f14500f.get();
    }

    /* renamed from: c */
    public void m14704c() {
        C2671n.m2154b();
        this.f14500f.set(false);
    }

    @TargetApi(26)
    /* renamed from: k */
    public boolean m14708k(int i9, int i10, BitmapFactory.Options options, boolean z9, boolean z10) {
        boolean zM14707g = m14707g(i9, i10, z9, z10);
        if (zM14707g) {
            options.inPreferredConfig = Bitmap.Config.HARDWARE;
            options.inMutable = false;
        }
        return zM14707g;
    }

    /* renamed from: l */
    public void m14709l() {
        C2671n.m2154b();
        this.f14500f.set(true);
    }
}
