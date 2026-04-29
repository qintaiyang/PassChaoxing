package p800o3;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import p058c4.C3114l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C38083l {

    /* renamed from: e */
    public static final String f140630e = "MemorySizeCalculator";

    /* renamed from: f */
    @VisibleForTesting
    public static final int f140631f = 4;

    /* renamed from: g */
    public static final int f140632g = 2;

    /* renamed from: a */
    public final int f140633a;

    /* renamed from: b */
    public final int f140634b;

    /* renamed from: c */
    public final Context f140635c;

    /* renamed from: d */
    public final int f140636d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$a */
    public static final class a {

        /* renamed from: i */
        @VisibleForTesting
        public static final int f140637i = 2;

        /* renamed from: j */
        public static final int f140638j;

        /* renamed from: k */
        public static final float f140639k = 0.4f;

        /* renamed from: l */
        public static final float f140640l = 0.33f;

        /* renamed from: m */
        public static final int f140641m = 4194304;

        /* renamed from: a */
        public final Context f140642a;

        /* renamed from: b */
        public ActivityManager f140643b;

        /* renamed from: c */
        public c f140644c;

        /* renamed from: e */
        public float f140646e;

        /* renamed from: d */
        public float f140645d = 2.0f;

        /* renamed from: f */
        public float f140647f = 0.4f;

        /* renamed from: g */
        public float f140648g = 0.33f;

        /* renamed from: h */
        public int f140649h = 4194304;

        /* renamed from: d */
        public a m156805d(float f11) {
            C3114l.m5079a(f11 >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f140646e = f11;
            return this;
        }

        /* renamed from: e */
        public a m156806e(float f11) {
            C3114l.m5079a(f11 >= 0.0f && f11 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f140648g = f11;
            return this;
        }

        /* renamed from: f */
        public a m156807f(float f11) {
            C3114l.m5079a(f11 >= 0.0f && f11 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f140647f = f11;
            return this;
        }

        /* renamed from: g */
        public a m156808g(float f11) {
            C3114l.m5079a(f11 >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f140645d = f11;
            return this;
        }

        static {
            f140638j = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        /* renamed from: a */
        public C38083l m156802a() {
            return new C38083l(this);
        }

        @VisibleForTesting
        /* renamed from: b */
        public a m156803b(ActivityManager activityManager) {
            this.f140643b = activityManager;
            return this;
        }

        /* renamed from: c */
        public a m156804c(int i11) {
            this.f140649h = i11;
            return this;
        }

        @VisibleForTesting
        /* renamed from: h */
        public a m156809h(c cVar) {
            this.f140644c = cVar;
            return this;
        }

        public a(Context context) {
            this.f140646e = f140638j;
            this.f140642a = context;
            this.f140643b = (ActivityManager) context.getSystemService("activity");
            this.f140644c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && C38083l.m156797e(this.f140643b)) {
                this.f140646e = 0.0f;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$b */
    public static final class b implements c {

        /* renamed from: a */
        public final DisplayMetrics f140650a;

        @Override // p800o3.C38083l.c
        /* renamed from: a */
        public int mo156810a() {
            return this.f140650a.heightPixels;
        }

        @Override // p800o3.C38083l.c
        /* renamed from: b */
        public int mo156811b() {
            return this.f140650a.widthPixels;
        }

        public b(DisplayMetrics displayMetrics) {
            this.f140650a = displayMetrics;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$c */
    public interface c {
        /* renamed from: a */
        int mo156810a();

        /* renamed from: b */
        int mo156811b();
    }

    /* renamed from: a */
    public int m156798a() {
        return this.f140636d;
    }

    /* renamed from: b */
    public int m156799b() {
        return this.f140633a;
    }

    /* renamed from: d */
    public int m156800d() {
        return this.f140634b;
    }

    /* renamed from: f */
    public final String m156801f(int i11) {
        return Formatter.formatFileSize(this.f140635c, i11);
    }

    public C38083l(a aVar) {
        int i11;
        boolean z11;
        this.f140635c = aVar.f140642a;
        if (m156797e(aVar.f140643b)) {
            i11 = aVar.f140649h / 2;
        } else {
            i11 = aVar.f140649h;
        }
        this.f140636d = i11;
        int iM156796c = m156796c(aVar.f140643b, aVar.f140647f, aVar.f140648g);
        float fMo156811b = aVar.f140644c.mo156811b() * aVar.f140644c.mo156810a() * 4;
        int iRound = Math.round(aVar.f140646e * fMo156811b);
        int iRound2 = Math.round(fMo156811b * aVar.f140645d);
        int i12 = iM156796c - i11;
        int i13 = iRound2 + iRound;
        if (i13 <= i12) {
            this.f140634b = iRound2;
            this.f140633a = iRound;
        } else {
            float f11 = i12;
            float f12 = aVar.f140646e;
            float f13 = aVar.f140645d;
            float f14 = f11 / (f12 + f13);
            this.f140634b = Math.round(f13 * f14);
            this.f140633a = Math.round(f14 * aVar.f140646e);
        }
        if (Log.isLoggable(f140630e, 3)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Calculation complete, Calculated memory cache size: ");
            sb2.append(m156801f(this.f140634b));
            sb2.append(", pool size: ");
            sb2.append(m156801f(this.f140633a));
            sb2.append(", byte array size: ");
            sb2.append(m156801f(i11));
            sb2.append(", memory class limited? ");
            if (i13 > iM156796c) {
                z11 = true;
            } else {
                z11 = false;
            }
            sb2.append(z11);
            sb2.append(", max size: ");
            sb2.append(m156801f(iM156796c));
            sb2.append(", memoryClass: ");
            sb2.append(aVar.f140643b.getMemoryClass());
            sb2.append(", isLowMemoryDevice: ");
            sb2.append(m156797e(aVar.f140643b));
            Log.d(f140630e, sb2.toString());
        }
    }

    /* renamed from: c */
    public static int m156796c(ActivityManager activityManager, float f11, float f12) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (m156797e(activityManager)) {
            f11 = f12;
        }
        return Math.round(memoryClass * f11);
    }

    @TargetApi(19)
    /* renamed from: e */
    public static boolean m156797e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
