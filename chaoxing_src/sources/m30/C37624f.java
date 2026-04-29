package m30;

import androidx.annotation.FloatRange;
import androidx.annotation.IntRange;
import com.yanzhenjie.recyclerview.SwipeMenuLayout;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: m30.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37624f {

    /* renamed from: d */
    public static final int f138661d = 0;

    /* renamed from: e */
    public static final int f138662e = 1;

    /* renamed from: a */
    public SwipeMenuLayout f138663a;

    /* renamed from: b */
    public int f138664b = 0;

    /* renamed from: c */
    public List<C37627i> f138665c = new ArrayList(2);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: m30.f$a */
    public @interface a {
    }

    /* renamed from: a */
    public void m154641a(C37627i c37627i) {
        this.f138665c.add(c37627i);
    }

    /* renamed from: b */
    public List<C37627i> m154642b() {
        return this.f138665c;
    }

    /* renamed from: c */
    public int m154643c() {
        return this.f138664b;
    }

    /* renamed from: d */
    public boolean m154644d() {
        return !this.f138665c.isEmpty();
    }

    /* renamed from: e */
    public void m154645e(C37627i c37627i) {
        this.f138665c.remove(c37627i);
    }

    /* renamed from: f */
    public void m154646f(@FloatRange(from = 0.1d, m969to = 1.0d) float f11) {
        this.f138663a.setOpenPercent(f11);
    }

    /* renamed from: g */
    public void m154647g(int i11) {
        this.f138664b = i11;
    }

    /* renamed from: h */
    public void m154648h(@IntRange(from = 1) int i11) {
        this.f138663a.setScrollerDuration(i11);
    }

    public C37624f(SwipeMenuLayout swipeMenuLayout) {
        this.f138663a = swipeMenuLayout;
    }
}
