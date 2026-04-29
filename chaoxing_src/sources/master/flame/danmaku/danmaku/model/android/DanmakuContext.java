package master.flame.danmaku.danmaku.model.android;

import android.graphics.Typeface;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import l70.AbstractC37391a;
import l70.AbstractC37392b;
import l70.C37393c;
import l70.C37400j;
import l70.InterfaceC37403m;
import m70.C37689a;
import m70.C37690b;
import master.flame.danmaku.controller.C37705b;
import master.flame.danmaku.danmaku.model.android.AbstractC37715b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class DanmakuContext implements Cloneable {

    /* renamed from: C */
    public InterfaceC37403m.a f138986C;

    /* renamed from: m */
    public AbstractC37391a f139000m;

    /* renamed from: q */
    public List<WeakReference<InterfaceC37713a>> f139004q;

    /* renamed from: u */
    public AbstractC37715b f139008u;

    /* renamed from: v */
    public boolean f139009v;

    /* renamed from: w */
    public boolean f139010w;

    /* renamed from: a */
    public Typeface f138988a = null;

    /* renamed from: b */
    public int f138989b = C37393c.f137971a;

    /* renamed from: c */
    public float f138990c = 1.0f;

    /* renamed from: d */
    public int f138991d = 0;

    /* renamed from: e */
    public boolean f138992e = true;

    /* renamed from: f */
    public boolean f138993f = true;

    /* renamed from: g */
    public boolean f138994g = true;

    /* renamed from: h */
    public boolean f138995h = true;

    /* renamed from: i */
    public boolean f138996i = true;

    /* renamed from: j */
    public List<Integer> f138997j = new ArrayList();

    /* renamed from: k */
    public int f138998k = -1;

    /* renamed from: l */
    public float f138999l = 1.0f;

    /* renamed from: n */
    public List<Integer> f139001n = new ArrayList();

    /* renamed from: o */
    public List<Integer> f139002o = new ArrayList();

    /* renamed from: p */
    public List<String> f139003p = new ArrayList();

    /* renamed from: r */
    public boolean f139005r = false;

    /* renamed from: s */
    public boolean f139006s = false;

    /* renamed from: t */
    public boolean f139007t = false;

    /* renamed from: x */
    public AbstractC37392b f139011x = new C37714a();

    /* renamed from: y */
    public C37400j f139012y = new C37400j();

    /* renamed from: z */
    public C37705b f139013z = new C37705b();

    /* renamed from: A */
    public C37690b f138984A = C37690b.m154789a();

    /* renamed from: B */
    public C37689a f138985B = C37689a.f138786n;

    /* renamed from: D */
    public byte f138987D = 0;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum DanmakuConfigTag {
        FT_DANMAKU_VISIBILITY,
        FB_DANMAKU_VISIBILITY,
        L2R_DANMAKU_VISIBILITY,
        R2L_DANMAKU_VISIBILIY,
        SPECIAL_DANMAKU_VISIBILITY,
        TYPEFACE,
        TRANSPARENCY,
        SCALE_TEXTSIZE,
        MAXIMUM_NUMS_IN_SCREEN,
        DANMAKU_STYLE,
        DANMAKU_BOLD,
        COLOR_VALUE_WHITE_LIST,
        USER_ID_BLACK_LIST,
        USER_HASH_BLACK_LIST,
        SCROLL_SPEED_FACTOR,
        BLOCK_GUEST_DANMAKU,
        DUPLICATE_MERGING_ENABLED,
        MAXIMUN_LINES,
        OVERLAPPING_ENABLE,
        ALIGN_BOTTOM,
        DANMAKU_MARGIN,
        DANMAKU_SYNC;

        public boolean isVisibilityRelatedTag() {
            return equals(FT_DANMAKU_VISIBILITY) || equals(FB_DANMAKU_VISIBILITY) || equals(L2R_DANMAKU_VISIBILITY) || equals(R2L_DANMAKU_VISIBILIY) || equals(SPECIAL_DANMAKU_VISIBILITY) || equals(COLOR_VALUE_WHITE_LIST) || equals(USER_ID_BLACK_LIST);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: master.flame.danmaku.danmaku.model.android.DanmakuContext$a */
    public interface InterfaceC37713a {
        /* renamed from: a */
        boolean mo154999a(DanmakuContext danmakuContext, DanmakuConfigTag danmakuConfigTag, Object... objArr);
    }

    /* renamed from: N */
    public DanmakuContext m155039N(boolean z11) {
        m155037L(z11, 4);
        m155041P(C37705b.f138905p, this.f138997j);
        this.f139012y.m153663c();
        if (this.f138993f != z11) {
            this.f138993f = z11;
            m155076v(DanmakuConfigTag.FB_DANMAKU_VISIBILITY, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: O */
    public DanmakuContext m155040O(boolean z11) {
        m155037L(z11, 5);
        m155041P(C37705b.f138905p, this.f138997j);
        this.f139012y.m153663c();
        if (this.f138992e != z11) {
            this.f138992e = z11;
            m155076v(DanmakuConfigTag.FT_DANMAKU_VISIBILITY, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: P */
    public final <T> void m155041P(String str, T t11) {
        m155042Q(str, t11, true);
    }

    /* renamed from: R */
    public DanmakuContext m155043R(boolean z11) {
        m155037L(z11, 6);
        m155041P(C37705b.f138905p, this.f138997j);
        this.f139012y.m153663c();
        if (this.f138994g != z11) {
            this.f138994g = z11;
            m155076v(DanmakuConfigTag.L2R_DANMAKU_VISIBILITY, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: T */
    public DanmakuContext m155045T(Map<Integer, Integer> map) {
        this.f139009v = map != null;
        if (map == null) {
            this.f139013z.m154953m(C37705b.f138913x, false);
        } else {
            m155042Q(C37705b.f138913x, map, false);
        }
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.MAXIMUN_LINES, map);
        return this;
    }

    /* renamed from: W */
    public DanmakuContext m155048W(boolean z11) {
        m155037L(z11, 1);
        m155041P(C37705b.f138905p, this.f138997j);
        this.f139012y.m153663c();
        if (this.f138995h != z11) {
            this.f138995h = z11;
            m155076v(DanmakuConfigTag.R2L_DANMAKU_VISIBILIY, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: Z */
    public DanmakuContext m155051Z(boolean z11) {
        m155037L(z11, 7);
        m155041P(C37705b.f138905p, this.f138997j);
        this.f139012y.m153663c();
        if (this.f138996i != z11) {
            this.f138996i = z11;
            m155076v(DanmakuConfigTag.SPECIAL_DANMAKU_VISIBILITY, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: w */
    public DanmakuContext m155077w(Map<Integer, Boolean> map) {
        this.f139010w = map != null;
        if (map == null) {
            this.f139013z.m154953m(C37705b.f138914y, false);
        } else {
            m155042Q(C37705b.f138914y, map, false);
        }
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.OVERLAPPING_ENABLE, map);
        return this;
    }

    /* renamed from: e */
    public static DanmakuContext m155025e() {
        return new DanmakuContext();
    }

    /* renamed from: A */
    public DanmakuContext m155026A(Integer... numArr) {
        if (numArr != null && numArr.length != 0) {
            for (Integer num : numArr) {
                this.f139002o.remove(num);
            }
            m155041P(C37705b.f138909t, this.f139002o);
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f139002o);
        }
        return this;
    }

    /* renamed from: B */
    public DanmakuContext m155027B() {
        this.f139011x = new C37714a();
        this.f139012y = new C37400j();
        this.f139013z.m154941a();
        this.f138984A = C37690b.m154789a();
        return this;
    }

    /* renamed from: C */
    public void m155028C(InterfaceC37403m.a aVar) {
        this.f138986C = aVar;
    }

    /* renamed from: D */
    public DanmakuContext m155029D(AbstractC37715b abstractC37715b, AbstractC37715b.a aVar) {
        this.f139008u = abstractC37715b;
        if (abstractC37715b != null) {
            abstractC37715b.m155122h(aVar);
            this.f139011x.mo153617y(this.f139008u);
        }
        return this;
    }

    /* renamed from: E */
    public DanmakuContext m155030E(C37689a c37689a) {
        this.f138985B = c37689a;
        return this;
    }

    /* renamed from: F */
    public DanmakuContext m155031F(Integer... numArr) {
        this.f139001n.clear();
        if (numArr == null || numArr.length == 0) {
            this.f139013z.m154952l(C37705b.f138908s);
        } else {
            Collections.addAll(this.f139001n, numArr);
            m155041P(C37705b.f138908s, this.f139001n);
        }
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.COLOR_VALUE_WHITE_LIST, this.f139001n);
        return this;
    }

    /* renamed from: G */
    public DanmakuContext m155032G(boolean z11) {
        this.f139011x.mo153609A(z11);
        m155076v(DanmakuConfigTag.DANMAKU_BOLD, Boolean.valueOf(z11));
        return this;
    }

    /* renamed from: H */
    public DanmakuContext m155033H(int i11) {
        if (this.f138991d != i11) {
            this.f138991d = i11;
            this.f139011x.mo153693i(i11);
            this.f139012y.m153663c();
            this.f139012y.m153668h();
            m155076v(DanmakuConfigTag.DANMAKU_MARGIN, Integer.valueOf(i11));
        }
        return this;
    }

    /* renamed from: I */
    public DanmakuContext m155034I(int i11, float... fArr) {
        this.f139011x.mo153686b(i11, fArr);
        m155076v(DanmakuConfigTag.DANMAKU_STYLE, Integer.valueOf(i11), fArr);
        return this;
    }

    /* renamed from: J */
    public DanmakuContext m155035J(AbstractC37391a abstractC37391a) {
        this.f139000m = abstractC37391a;
        return this;
    }

    /* renamed from: K */
    public DanmakuContext m155036K(float f11) {
        int i11 = (int) (C37393c.f137971a * f11);
        if (i11 != this.f138989b) {
            this.f138989b = i11;
            this.f139011x.mo153611C(i11);
            m155076v(DanmakuConfigTag.TRANSPARENCY, Float.valueOf(f11));
        }
        return this;
    }

    /* renamed from: L */
    public final void m155037L(boolean z11, int i11) {
        if (z11) {
            this.f138997j.remove(Integer.valueOf(i11));
        } else {
            if (this.f138997j.contains(Integer.valueOf(i11))) {
                return;
            }
            this.f138997j.add(Integer.valueOf(i11));
        }
    }

    /* renamed from: M */
    public DanmakuContext m155038M(boolean z11) {
        if (this.f139006s != z11) {
            this.f139006s = z11;
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.DUPLICATE_MERGING_ENABLED, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: Q */
    public final <T> void m155042Q(String str, T t11, boolean z11) {
        this.f139013z.m154945e(str, z11).mo154956b(t11);
    }

    /* renamed from: S */
    public DanmakuContext m155044S(int i11) {
        this.f139011x.mo153703s(i11);
        return this;
    }

    /* renamed from: U */
    public DanmakuContext m155046U(int i11) {
        this.f138998k = i11;
        if (i11 == 0) {
            this.f139013z.m154952l(C37705b.f138906q);
            this.f139013z.m154952l(C37705b.f138907r);
            m155076v(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i11));
            return this;
        }
        if (i11 == -1) {
            this.f139013z.m154952l(C37705b.f138906q);
            this.f139013z.m154946f(C37705b.f138907r);
            m155076v(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i11));
            return this;
        }
        m155041P(C37705b.f138906q, Integer.valueOf(i11));
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.MAXIMUM_NUMS_IN_SCREEN, Integer.valueOf(i11));
        return this;
    }

    /* renamed from: X */
    public DanmakuContext m155049X(float f11) {
        if (this.f138990c != f11) {
            this.f138990c = f11;
            this.f139011x.mo153613u();
            this.f139011x.mo153610B(f11);
            this.f139012y.m153665e();
            this.f139012y.m153668h();
            m155076v(DanmakuConfigTag.SCALE_TEXTSIZE, Float.valueOf(f11));
        }
        return this;
    }

    /* renamed from: Y */
    public DanmakuContext m155050Y(float f11) {
        if (this.f138999l != f11) {
            this.f138999l = f11;
            this.f138984A.m154800l(f11);
            this.f139012y.m153665e();
            this.f139012y.m153668h();
            m155076v(DanmakuConfigTag.SCROLL_SPEED_FACTOR, Float.valueOf(f11));
        }
        return this;
    }

    /* renamed from: a */
    public DanmakuContext m155052a(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            Collections.addAll(this.f139003p, strArr);
            m155041P(C37705b.f138910u, this.f139003p);
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f139003p);
        }
        return this;
    }

    /* renamed from: a0 */
    public DanmakuContext m155053a0(Typeface typeface) {
        if (this.f138988a != typeface) {
            this.f138988a = typeface;
            this.f139011x.mo153613u();
            this.f139011x.mo153612D(typeface);
            m155076v(DanmakuConfigTag.TYPEFACE, new Object[0]);
        }
        return this;
    }

    /* renamed from: b */
    public DanmakuContext m155054b(Integer... numArr) {
        if (numArr != null && numArr.length != 0) {
            Collections.addAll(this.f139002o, numArr);
            m155041P(C37705b.f138909t, this.f139002o);
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f139002o);
        }
        return this;
    }

    /* renamed from: b0 */
    public DanmakuContext m155055b0(String... strArr) {
        this.f139003p.clear();
        if (strArr == null || strArr.length == 0) {
            this.f139013z.m154952l(C37705b.f138910u);
        } else {
            Collections.addAll(this.f139003p, strArr);
            m155041P(C37705b.f138910u, this.f139003p);
        }
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f139003p);
        return this;
    }

    /* renamed from: c */
    public DanmakuContext m155056c(boolean z11) {
        if (this.f139007t != z11) {
            this.f139007t = z11;
            m155076v(DanmakuConfigTag.ALIGN_BOTTOM, Boolean.valueOf(z11));
            this.f139012y.m153668h();
        }
        return this;
    }

    /* renamed from: c0 */
    public DanmakuContext m155057c0(Integer... numArr) {
        this.f139002o.clear();
        if (numArr == null || numArr.length == 0) {
            this.f139013z.m154952l(C37705b.f138909t);
        } else {
            Collections.addAll(this.f139002o, numArr);
            m155041P(C37705b.f138909t, this.f139002o);
        }
        this.f139012y.m153663c();
        m155076v(DanmakuConfigTag.USER_ID_BLACK_LIST, this.f139002o);
        return this;
    }

    /* renamed from: d */
    public DanmakuContext m155058d(boolean z11) {
        if (this.f139005r != z11) {
            this.f139005r = z11;
            if (z11) {
                m155041P(C37705b.f138911v, Boolean.valueOf(z11));
            } else {
                this.f139013z.m154952l(C37705b.f138911v);
            }
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.BLOCK_GUEST_DANMAKU, Boolean.valueOf(z11));
        }
        return this;
    }

    /* renamed from: d0 */
    public void m155059d0() {
        List<WeakReference<InterfaceC37713a>> list = this.f139004q;
        if (list != null) {
            list.clear();
            this.f139004q = null;
        }
    }

    /* renamed from: e0 */
    public void m155060e0(InterfaceC37713a interfaceC37713a) {
        List<WeakReference<InterfaceC37713a>> list;
        if (interfaceC37713a == null || (list = this.f139004q) == null) {
            return;
        }
        Iterator<WeakReference<InterfaceC37713a>> it = list.iterator();
        while (it.hasNext()) {
            if (interfaceC37713a.equals(it.next().get())) {
                this.f139004q.remove(interfaceC37713a);
                return;
            }
        }
    }

    /* renamed from: f */
    public InterfaceC37403m.a m155061f() {
        return this.f138986C;
    }

    /* renamed from: f0 */
    public DanmakuContext m155062f0(C37705b.a aVar) {
        this.f139013z.m154954n(aVar);
        this.f139012y.m153663c();
        return this;
    }

    /* renamed from: g */
    public List<Integer> m155063g() {
        return this.f139001n;
    }

    /* renamed from: j */
    public AbstractC37392b m155064j() {
        return this.f139011x;
    }

    /* renamed from: k */
    public boolean m155065k() {
        return this.f138993f;
    }

    /* renamed from: l */
    public boolean m155066l() {
        return this.f138992e;
    }

    /* renamed from: m */
    public boolean m155067m() {
        return this.f138994g;
    }

    /* renamed from: n */
    public boolean m155068n() {
        return this.f138995h;
    }

    /* renamed from: o */
    public boolean m155069o() {
        return this.f138996i;
    }

    /* renamed from: p */
    public List<String> m155070p() {
        return this.f139003p;
    }

    /* renamed from: q */
    public List<Integer> m155071q() {
        return this.f139002o;
    }

    /* renamed from: r */
    public boolean m155072r() {
        return this.f139007t;
    }

    /* renamed from: s */
    public boolean m155073s() {
        return this.f139006s;
    }

    /* renamed from: t */
    public boolean m155074t() {
        return this.f139009v;
    }

    /* renamed from: u */
    public boolean m155075u() {
        return this.f139010w;
    }

    /* renamed from: v */
    public final void m155076v(DanmakuConfigTag danmakuConfigTag, Object... objArr) {
        List<WeakReference<InterfaceC37713a>> list = this.f139004q;
        if (list != null) {
            Iterator<WeakReference<InterfaceC37713a>> it = list.iterator();
            while (it.hasNext()) {
                InterfaceC37713a interfaceC37713a = it.next().get();
                if (interfaceC37713a != null) {
                    interfaceC37713a.mo154999a(this, danmakuConfigTag, objArr);
                }
            }
        }
    }

    /* renamed from: x */
    public void m155078x(InterfaceC37713a interfaceC37713a) {
        if (interfaceC37713a == null || this.f139004q == null) {
            this.f139004q = Collections.synchronizedList(new ArrayList());
        }
        Iterator<WeakReference<InterfaceC37713a>> it = this.f139004q.iterator();
        while (it.hasNext()) {
            if (interfaceC37713a.equals(it.next().get())) {
                return;
            }
        }
        this.f139004q.add(new WeakReference<>(interfaceC37713a));
    }

    /* renamed from: y */
    public DanmakuContext m155079y(C37705b.a aVar) {
        this.f139013z.m154948h(aVar);
        this.f139012y.m153663c();
        return this;
    }

    /* renamed from: z */
    public DanmakuContext m155080z(String... strArr) {
        if (strArr != null && strArr.length != 0) {
            for (String str : strArr) {
                this.f139003p.remove(str);
            }
            m155041P(C37705b.f138910u, this.f139003p);
            this.f139012y.m153663c();
            m155076v(DanmakuConfigTag.USER_HASH_BLACK_LIST, this.f139003p);
        }
        return this;
    }

    @Deprecated
    /* renamed from: V */
    public DanmakuContext m155047V(Map<Integer, Boolean> map) {
        return m155077w(map);
    }

    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
}
