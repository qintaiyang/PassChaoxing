package f00;

import android.util.Pair;
import android.view.View;
import androidx.annotation.NonNull;
import com.p434rd.animation.type.AnimationType;
import com.p434rd.draw.data.Orientation;
import g00.C33204a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: f00.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C32939c {
    /* renamed from: a */
    public Pair<Integer, Integer> m133972a(@NonNull C33204a c33204a, int i11, int i12) {
        int i13;
        int i14;
        int mode = View.MeasureSpec.getMode(i11);
        int size = View.MeasureSpec.getSize(i11);
        int mode2 = View.MeasureSpec.getMode(i12);
        int size2 = View.MeasureSpec.getSize(i12);
        int iM134873c = c33204a.m134873c();
        int iM134883m = c33204a.m134883m();
        int iM134889s = c33204a.m134889s();
        int iM134878h = c33204a.m134878h();
        int iM134880j = c33204a.m134880j();
        int iM134882l = c33204a.m134882l();
        int iM134881k = c33204a.m134881k();
        int iM134879i = c33204a.m134879i();
        int i15 = iM134883m * 2;
        Orientation orientationM134877g = c33204a.m134877g();
        if (iM134873c != 0) {
            i14 = (i15 * iM134873c) + (iM134889s * 2 * iM134873c) + (iM134878h * (iM134873c - 1));
            i13 = i15 + iM134889s;
            if (orientationM134877g != Orientation.HORIZONTAL) {
                i14 = i13;
                i13 = i14;
            }
        } else {
            i13 = 0;
            i14 = 0;
        }
        if (c33204a.m134871b() == AnimationType.DROP) {
            if (orientationM134877g == Orientation.HORIZONTAL) {
                i13 *= 2;
            } else {
                i14 *= 2;
            }
        }
        Orientation orientation = Orientation.HORIZONTAL;
        int i16 = i14 + iM134880j + iM134881k;
        int i17 = i13 + iM134882l + iM134879i;
        if (mode != 1073741824) {
            size = mode == Integer.MIN_VALUE ? Math.min(i16, size) : i16;
        }
        if (mode2 != 1073741824) {
            size2 = mode2 == Integer.MIN_VALUE ? Math.min(i17, size2) : i17;
        }
        if (size < 0) {
            size = 0;
        }
        int i18 = size2 >= 0 ? size2 : 0;
        c33204a.m134872b0(size);
        c33204a.m134850H(i18);
        return new Pair<>(Integer.valueOf(size), Integer.valueOf(i18));
    }
}
