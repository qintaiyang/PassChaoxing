package p529dy;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: dy.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C32666a extends StateListDrawable {

    /* renamed from: b */
    public static final int[] f126141b = new int[0];

    /* renamed from: c */
    public static final int[] f126142c = {16842919};

    /* renamed from: d */
    public static final int[] f126143d = {16842912};

    /* renamed from: e */
    public static final int[] f126144e = {-16842910};

    /* renamed from: f */
    public static final int[] f126145f = {R.attr.state_focused};

    /* renamed from: g */
    public static final int[] f126146g = {R.attr.state_selected};

    /* renamed from: a */
    public final HashMap<int[], Drawable> f126147a = new HashMap<>();

    /* renamed from: a */
    public Drawable m132823a() {
        return this.f126147a.get(f126143d);
    }

    /* renamed from: b */
    public Drawable m132824b() {
        return this.f126147a.get(f126141b);
    }

    /* renamed from: c */
    public Drawable m132825c() {
        return this.f126147a.get(f126144e);
    }

    /* renamed from: d */
    public Drawable m132826d() {
        return this.f126147a.get(f126145f);
    }

    /* renamed from: e */
    public Drawable m132827e() {
        return this.f126147a.get(f126142c);
    }

    /* renamed from: f */
    public Drawable m132828f() {
        return this.f126147a.get(f126146g);
    }

    /* renamed from: g */
    public void m132829g(Drawable drawable) {
        addState(f126143d, drawable);
    }

    /* renamed from: h */
    public void m132830h(Drawable drawable) {
        addState(f126141b, drawable);
    }

    /* renamed from: i */
    public void m132831i(Drawable drawable) {
        addState(f126144e, drawable);
    }

    /* renamed from: j */
    public void m132832j(Drawable drawable) {
        addState(f126145f, drawable);
    }

    /* renamed from: k */
    public void m132833k(Drawable drawable) {
        addState(f126142c, drawable);
    }

    /* renamed from: l */
    public void m132834l(Drawable drawable) {
        addState(f126146g, drawable);
    }

    @Override // android.graphics.drawable.StateListDrawable
    public void addState(int[] iArr, Drawable drawable) {
        super.addState(iArr, drawable);
        if (drawable == null) {
            return;
        }
        this.f126147a.put(iArr, drawable);
    }
}
