package h30;

import android.graphics.Point;
import androidx.recyclerview.widget.RecyclerView;
import com.xiaofeng.flowlayoutmanager.Alignment;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: h30.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C33537c {

    /* renamed from: a */
    public RecyclerView.LayoutManager f128359a;

    /* renamed from: b */
    public RecyclerView f128360b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: h30.c$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f128361a;

        static {
            int[] iArr = new int[Alignment.values().length];
            f128361a = iArr;
            try {
                iArr[Alignment.RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f128361a[Alignment.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* renamed from: b */
    public static boolean m135748b(C33535a c33535a) {
        return c33535a.f128356b > 0;
    }

    /* renamed from: f */
    public static boolean m135749f(int i11, int i12, int i13, int i14, C33536b c33536b) {
        if (m135748b(c33536b.f128357a) && c33536b.f128358b == c33536b.f128357a.f128356b) {
            return true;
        }
        return a.f128361a[c33536b.f128357a.f128355a.ordinal()] != 1 ? i11 + i12 > i14 : i11 - i12 < i13;
    }

    /* renamed from: a */
    public int m135750a() {
        return this.f128359a.getHeight() - this.f128359a.getPaddingBottom();
    }

    /* renamed from: c */
    public Point m135751c(C33536b c33536b) {
        return a.f128361a[c33536b.f128357a.f128355a.ordinal()] != 1 ? new Point(m135752d(), m135754g()) : new Point(m135753e(), m135754g());
    }

    /* renamed from: d */
    public int m135752d() {
        return this.f128360b.getPaddingLeft();
    }

    /* renamed from: e */
    public int m135753e() {
        return this.f128359a.getWidth() - this.f128359a.getPaddingRight();
    }

    /* renamed from: g */
    public int m135754g() {
        return this.f128359a.getPaddingTop();
    }

    public C33537c(RecyclerView.LayoutManager layoutManager, RecyclerView recyclerView) {
        this.f128359a = layoutManager;
        this.f128360b = recyclerView;
    }

    /* renamed from: h */
    public int m135755h() {
        return m135753e() - m135752d();
    }
}
