package p295o3;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.text.format.Formatter;
import android.util.DisplayMetrics;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import p028c4.C2669l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: o3.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6326l {

    /* renamed from: e */
    public static final String f19509e = "MemorySizeCalculator";

    /* renamed from: f */
    @VisibleForTesting
    public static final int f19510f = 4;

    /* renamed from: g */
    public static final int f19511g = 2;

    /* renamed from: a */
    public final int f19512a;

    /* renamed from: b */
    public final int f19513b;

    /* renamed from: c */
    public final Context f19514c;

    /* renamed from: d */
    public final int f19515d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$a */
    public static final class a {

        /* renamed from: i */
        @VisibleForTesting
        public static final int f19516i = 2;

        /* renamed from: j */
        public static final int f19517j;

        /* renamed from: k */
        public static final float f19518k = 0.4f;

        /* renamed from: l */
        public static final float f19519l = 0.33f;

        /* renamed from: m */
        public static final int f19520m = 4194304;

        /* renamed from: a */
        public final Context f19521a;

        /* renamed from: b */
        public ActivityManager f19522b;

        /* renamed from: c */
        public c f19523c;

        /* renamed from: e */
        public float f19525e;

        /* renamed from: d */
        public float f19524d = 2.0f;

        /* renamed from: f */
        public float f19526f = 0.4f;

        /* renamed from: g */
        public float f19527g = 0.33f;

        /* renamed from: h */
        public int f19528h = 4194304;

        /* renamed from: d */
        public a m21102d(float f10) {
            C2669l.m2148a(f10 >= 0.0f, "Bitmap pool screens must be greater than or equal to 0");
            this.f19525e = f10;
            return this;
        }

        /* renamed from: e */
        public a m21103e(float f10) {
            C2669l.m2148a(f10 >= 0.0f && f10 <= 1.0f, "Low memory max size multiplier must be between 0 and 1");
            this.f19527g = f10;
            return this;
        }

        /* renamed from: f */
        public a m21104f(float f10) {
            C2669l.m2148a(f10 >= 0.0f && f10 <= 1.0f, "Size multiplier must be between 0 and 1");
            this.f19526f = f10;
            return this;
        }

        /* renamed from: g */
        public a m21105g(float f10) {
            C2669l.m2148a(f10 >= 0.0f, "Memory cache screens must be greater than or equal to 0");
            this.f19524d = f10;
            return this;
        }

        static {
            f19517j = Build.VERSION.SDK_INT < 26 ? 4 : 1;
        }

        /* renamed from: a */
        public C6326l m21099a() {
            return new C6326l(this);
        }

        @VisibleForTesting
        /* renamed from: b */
        public a m21100b(ActivityManager activityManager) {
            this.f19522b = activityManager;
            return this;
        }

        /* renamed from: c */
        public a m21101c(int i9) {
            this.f19528h = i9;
            return this;
        }

        @VisibleForTesting
        /* renamed from: h */
        public a m21106h(c cVar) {
            this.f19523c = cVar;
            return this;
        }

        public a(Context context) {
            this.f19525e = f19517j;
            this.f19521a = context;
            this.f19522b = (ActivityManager) context.getSystemService("activity");
            this.f19523c = new b(context.getResources().getDisplayMetrics());
            if (Build.VERSION.SDK_INT >= 26 && C6326l.m21094e(this.f19522b)) {
                this.f19525e = 0.0f;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$b */
    public static final class b implements c {

        /* renamed from: a */
        public final DisplayMetrics f19529a;

        @Override // p295o3.C6326l.c
        /* renamed from: a */
        public int mo21107a() {
            return this.f19529a.heightPixels;
        }

        @Override // p295o3.C6326l.c
        /* renamed from: b */
        public int mo21108b() {
            return this.f19529a.widthPixels;
        }

        public b(DisplayMetrics displayMetrics) {
            this.f19529a = displayMetrics;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: o3.l$c */
    public interface c {
        /* renamed from: a */
        int mo21107a();

        /* renamed from: b */
        int mo21108b();
    }

    /* renamed from: a */
    public int m21095a() {
        return this.f19515d;
    }

    /* renamed from: b */
    public int m21096b() {
        return this.f19512a;
    }

    /* renamed from: d */
    public int m21097d() {
        return this.f19513b;
    }

    /* renamed from: f */
    public final String m21098f(int i9) {
        return Formatter.formatFileSize(this.f19514c, i9);
    }

    public C6326l(a aVar) {
        int i9;
        boolean z9;
        this.f19514c = aVar.f19521a;
        if (m21094e(aVar.f19522b)) {
            i9 = aVar.f19528h / 2;
        } else {
            i9 = aVar.f19528h;
        }
        this.f19515d = i9;
        int iM21093c = m21093c(aVar.f19522b, aVar.f19526f, aVar.f19527g);
        float fMo21108b = aVar.f19523c.mo21108b() * aVar.f19523c.mo21107a() * 4;
        int iRound = Math.round(aVar.f19525e * fMo21108b);
        int iRound2 = Math.round(fMo21108b * aVar.f19524d);
        int i10 = iM21093c - i9;
        int i11 = iRound2 + iRound;
        if (i11 <= i10) {
            this.f19513b = iRound2;
            this.f19512a = iRound;
        } else {
            float f10 = i10;
            float f11 = aVar.f19525e;
            float f12 = aVar.f19524d;
            float f13 = f10 / (f11 + f12);
            this.f19513b = Math.round(f12 * f13);
            this.f19512a = Math.round(f13 * aVar.f19525e);
        }
        if (Log.isLoggable(f19509e, 3)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Calculation complete, Calculated memory cache size: ");
            sb.append(m21098f(this.f19513b));
            sb.append(", pool size: ");
            sb.append(m21098f(this.f19512a));
            sb.append(", byte array size: ");
            sb.append(m21098f(i9));
            sb.append(", memory class limited? ");
            if (i11 > iM21093c) {
                z9 = true;
            } else {
                z9 = false;
            }
            sb.append(z9);
            sb.append(", max size: ");
            sb.append(m21098f(iM21093c));
            sb.append(", memoryClass: ");
            sb.append(aVar.f19522b.getMemoryClass());
            sb.append(", isLowMemoryDevice: ");
            sb.append(m21094e(aVar.f19522b));
            Log.d(f19509e, sb.toString());
        }
    }

    /* renamed from: c */
    public static int m21093c(ActivityManager activityManager, float f10, float f11) {
        float memoryClass = activityManager.getMemoryClass() * 1048576;
        if (m21094e(activityManager)) {
            f10 = f11;
        }
        return Math.round(memoryClass * f10);
    }

    @TargetApi(19)
    /* renamed from: e */
    public static boolean m21094e(ActivityManager activityManager) {
        return activityManager.isLowRamDevice();
    }
}
