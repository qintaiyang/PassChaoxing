package k00;

import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p434rd.animation.type.AnimationType;
import com.p434rd.draw.data.Orientation;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: k00.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C35237a {
    /* renamed from: a */
    public static int m140234a(@Nullable C33204a c33204a, int i11) {
        if (c33204a == null) {
            return 0;
        }
        return c33204a.m134877g() == Orientation.HORIZONTAL ? m140240g(c33204a, i11) : m140241h(c33204a, i11);
    }

    /* renamed from: d */
    public static int m140237d(@Nullable C33204a c33204a, float f11, float f12) {
        if (c33204a == null) {
            return -1;
        }
        if (c33204a.m134877g() != Orientation.HORIZONTAL) {
            f12 = f11;
            f11 = f12;
        }
        return m140235b(c33204a, f11, f12);
    }

    /* renamed from: g */
    public static int m140240g(@Nullable C33204a c33204a, int i11) {
        if (c33204a == null) {
            return 0;
        }
        return (c33204a.m134877g() == Orientation.HORIZONTAL ? m140236c(c33204a, i11) : m140239f(c33204a)) + c33204a.m134880j();
    }

    /* renamed from: h */
    public static int m140241h(@Nullable C33204a c33204a, int i11) {
        if (c33204a == null) {
            return 0;
        }
        return (c33204a.m134877g() == Orientation.HORIZONTAL ? m140239f(c33204a) : m140236c(c33204a, i11)) + c33204a.m134882l();
    }

    /* renamed from: b */
    public static int m140235b(@NonNull C33204a c33204a, float f11, float f12) {
        int iM134892v;
        int i11;
        boolean z11;
        int iM134873c = c33204a.m134873c();
        int iM134883m = c33204a.m134883m();
        int iM134889s = c33204a.m134889s();
        int iM134878h = c33204a.m134878h();
        if (c33204a.m134877g() == Orientation.HORIZONTAL) {
            iM134892v = c33204a.m134874d();
        } else {
            iM134892v = c33204a.m134892v();
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < iM134873c) {
            if (i12 > 0) {
                i11 = iM134878h;
            } else {
                i11 = iM134878h / 2;
            }
            int i14 = (iM134883m * 2) + (iM134889s / 2) + i11 + i13;
            boolean z12 = true;
            if (f11 >= i13 && f11 <= i14) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (f12 < 0.0f || f12 > iM134892v) {
                z12 = false;
            }
            if (z11 && z12) {
                return i12;
            }
            i12++;
            i13 = i14;
        }
        return -1;
    }

    /* renamed from: c */
    public static int m140236c(@NonNull C33204a c33204a, int i11) {
        int iM134873c = c33204a.m134873c();
        int iM134883m = c33204a.m134883m();
        int iM134889s = c33204a.m134889s();
        int iM134878h = c33204a.m134878h();
        int i12 = 0;
        for (int i13 = 0; i13 < iM134873c; i13++) {
            int i14 = iM134889s / 2;
            int i15 = i12 + iM134883m + i14;
            if (i11 == i13) {
                return i15;
            }
            i12 = i15 + iM134883m + iM134878h + i14;
        }
        if (c33204a.m134871b() == AnimationType.DROP) {
            return i12 + (iM134883m * 2);
        }
        return i12;
    }

    /* renamed from: e */
    public static Pair<Integer, Float> m140238e(@NonNull C33204a c33204a, int i11, float f11, boolean z11) {
        boolean z12;
        int iM134873c = c33204a.m134873c();
        int iM134887q = c33204a.m134887q();
        if (z11) {
            i11 = (iM134873c - 1) - i11;
        }
        boolean z13 = false;
        if (i11 < 0) {
            i11 = 0;
        } else {
            int i12 = iM134873c - 1;
            if (i11 > i12) {
                i11 = i12;
            }
        }
        if (i11 > iM134887q) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (!z11 ? i11 + 1 < iM134887q : i11 - 1 < iM134887q) {
            z13 = true;
        }
        if (z12 || z13) {
            c33204a.m134865W(i11);
            iM134887q = i11;
        }
        float f12 = 1.0f;
        if (iM134887q == i11 && f11 != 0.0f) {
            if (z11) {
                i11--;
            } else {
                i11++;
            }
        } else {
            f11 = 1.0f - f11;
        }
        if (f11 <= 1.0f) {
            if (f11 < 0.0f) {
                f12 = 0.0f;
            } else {
                f12 = f11;
            }
        }
        return new Pair<>(Integer.valueOf(i11), Float.valueOf(f12));
    }

    /* renamed from: f */
    public static int m140239f(@NonNull C33204a c33204a) {
        int iM134883m = c33204a.m134883m();
        if (c33204a.m134871b() == AnimationType.DROP) {
            return iM134883m * 3;
        }
        return iM134883m;
    }
}
