package com.bigkoo.pickerview.view;

import android.graphics.Typeface;
import android.view.View;
import com.bigkoo.pickerview.C4868R;
import com.contrarywind.view.WheelView;
import java.util.List;
import p181d3.C5695a;
import p215g3.InterfaceC5895d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4872d<T> {

    /* renamed from: a */
    public View f13838a;

    /* renamed from: b */
    public WheelView f13839b;

    /* renamed from: c */
    public WheelView f13840c;

    /* renamed from: d */
    public WheelView f13841d;

    /* renamed from: e */
    public List<T> f13842e;

    /* renamed from: f */
    public List<List<T>> f13843f;

    /* renamed from: g */
    public List<List<List<T>>> f13844g;

    /* renamed from: h */
    public boolean f13845h = true;

    /* renamed from: i */
    public boolean f13846i;

    /* renamed from: j */
    public bv.b f13847j;

    /* renamed from: k */
    public bv.b f13848k;

    /* renamed from: l */
    public InterfaceC5895d f13849l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$a */
    public class a implements bv.b {
        public a() {
        }

        /* renamed from: a */
        public void m13992a(int i9) {
            int currentItem;
            if (C4872d.this.f13843f == null) {
                if (C4872d.this.f13849l != null) {
                    C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), 0, 0);
                    return;
                }
                return;
            }
            if (C4872d.this.f13846i) {
                currentItem = 0;
            } else {
                currentItem = C4872d.this.f13840c.getCurrentItem();
                if (currentItem >= ((List) C4872d.this.f13843f.get(i9)).size() - 1) {
                    currentItem = ((List) C4872d.this.f13843f.get(i9)).size() - 1;
                }
            }
            C4872d.this.f13840c.setAdapter(new C5695a((List) C4872d.this.f13843f.get(i9)));
            C4872d.this.f13840c.setCurrentItem(currentItem);
            if (C4872d.this.f13844g != null) {
                C4872d.this.f13848k.a(currentItem);
            } else if (C4872d.this.f13849l != null) {
                C4872d.this.f13849l.m19901a(i9, currentItem, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$b */
    public class b implements bv.b {
        public b() {
        }

        /* renamed from: a */
        public void m13993a(int i9) {
            int size = 0;
            if (C4872d.this.f13844g == null) {
                if (C4872d.this.f13849l != null) {
                    C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), i9, 0);
                    return;
                }
                return;
            }
            int currentItem = C4872d.this.f13839b.getCurrentItem();
            if (currentItem >= C4872d.this.f13844g.size() - 1) {
                currentItem = C4872d.this.f13844g.size() - 1;
            }
            if (i9 >= ((List) C4872d.this.f13843f.get(currentItem)).size() - 1) {
                i9 = ((List) C4872d.this.f13843f.get(currentItem)).size() - 1;
            }
            if (!C4872d.this.f13846i) {
                size = C4872d.this.f13841d.getCurrentItem() >= ((List) ((List) C4872d.this.f13844g.get(currentItem)).get(i9)).size() + (-1) ? ((List) ((List) C4872d.this.f13844g.get(currentItem)).get(i9)).size() - 1 : C4872d.this.f13841d.getCurrentItem();
            }
            C4872d.this.f13841d.setAdapter(new C5695a((List) ((List) C4872d.this.f13844g.get(C4872d.this.f13839b.getCurrentItem())).get(i9)));
            C4872d.this.f13841d.setCurrentItem(size);
            if (C4872d.this.f13849l != null) {
                C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), i9, size);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$c */
    public class c implements bv.b {
        public c() {
        }

        /* renamed from: a */
        public void m13994a(int i9) {
            C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), C4872d.this.f13840c.getCurrentItem(), i9);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$d */
    public class d implements bv.b {
        public d() {
        }

        /* renamed from: a */
        public void m13995a(int i9) {
            C4872d.this.f13849l.m19901a(i9, C4872d.this.f13840c.getCurrentItem(), C4872d.this.f13841d.getCurrentItem());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$e */
    public class e implements bv.b {
        public e() {
        }

        /* renamed from: a */
        public void m13996a(int i9) {
            C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), i9, C4872d.this.f13841d.getCurrentItem());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$f */
    public class f implements bv.b {
        public f() {
        }

        /* renamed from: a */
        public void m13997a(int i9) {
            C4872d.this.f13849l.m19901a(C4872d.this.f13839b.getCurrentItem(), C4872d.this.f13840c.getCurrentItem(), i9);
        }
    }

    /* renamed from: i */
    public int[] m13974i() {
        int[] iArr = new int[3];
        iArr[0] = this.f13839b.getCurrentItem();
        List<List<T>> list = this.f13843f;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f13840c.getCurrentItem();
        } else {
            iArr[1] = this.f13840c.getCurrentItem() > this.f13843f.get(iArr[0]).size() - 1 ? 0 : this.f13840c.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f13844g;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f13841d.getCurrentItem();
            return iArr;
        }
        iArr[2] = this.f13841d.getCurrentItem() <= this.f13844g.get(iArr[0]).get(iArr[1]).size() - 1 ? this.f13841d.getCurrentItem() : 0;
        return iArr;
    }

    /* renamed from: A */
    public void m13968A(int i9) {
        this.f13839b.setTextColorCenter(i9);
        this.f13840c.setTextColorCenter(i9);
        this.f13841d.setTextColorCenter(i9);
    }

    /* renamed from: B */
    public void m13969B(int i9) {
        this.f13839b.setTextColorOut(i9);
        this.f13840c.setTextColorOut(i9);
        this.f13841d.setTextColorOut(i9);
    }

    /* renamed from: C */
    public void m13970C(int i9) {
        float f10 = i9;
        this.f13839b.setTextSize(f10);
        this.f13840c.setTextSize(f10);
        this.f13841d.setTextSize(f10);
    }

    /* renamed from: D */
    public void m13971D(int i9, int i10, int i11) {
        this.f13839b.setTextXOffset(i9);
        this.f13840c.setTextXOffset(i10);
        this.f13841d.setTextXOffset(i11);
    }

    /* renamed from: E */
    public void m13972E(Typeface typeface) {
        this.f13839b.setTypeface(typeface);
        this.f13840c.setTypeface(typeface);
        this.f13841d.setTypeface(typeface);
    }

    /* renamed from: F */
    public void m13973F(View view) {
        this.f13838a = view;
    }

    /* renamed from: j */
    public View m13975j() {
        return this.f13838a;
    }

    /* renamed from: k */
    public void m13976k(boolean z9) {
        this.f13839b.i(z9);
        this.f13840c.i(z9);
        this.f13841d.i(z9);
    }

    /* renamed from: l */
    public final void m13977l(int i9, int i10, int i11) {
        if (this.f13842e != null) {
            this.f13839b.setCurrentItem(i9);
        }
        List<List<T>> list = this.f13843f;
        if (list != null) {
            this.f13840c.setAdapter(new C5695a(list.get(i9)));
            this.f13840c.setCurrentItem(i10);
        }
        List<List<List<T>>> list2 = this.f13844g;
        if (list2 != null) {
            this.f13841d.setAdapter(new C5695a(list2.get(i9).get(i10)));
            this.f13841d.setCurrentItem(i11);
        }
    }

    /* renamed from: m */
    public void m13978m(boolean z9) {
        this.f13839b.setAlphaGradient(z9);
        this.f13840c.setAlphaGradient(z9);
        this.f13841d.setAlphaGradient(z9);
    }

    /* renamed from: n */
    public void m13979n(int i9, int i10, int i11) {
        if (this.f13845h) {
            m13977l(i9, i10, i11);
            return;
        }
        this.f13839b.setCurrentItem(i9);
        this.f13840c.setCurrentItem(i10);
        this.f13841d.setCurrentItem(i11);
    }

    /* renamed from: o */
    public void m13980o(boolean z9) {
        this.f13839b.setCyclic(z9);
        this.f13840c.setCyclic(z9);
        this.f13841d.setCyclic(z9);
    }

    /* renamed from: p */
    public void m13981p(boolean z9, boolean z10, boolean z11) {
        this.f13839b.setCyclic(z9);
        this.f13840c.setCyclic(z10);
        this.f13841d.setCyclic(z11);
    }

    /* renamed from: q */
    public void m13982q(int i9) {
        this.f13839b.setDividerColor(i9);
        this.f13840c.setDividerColor(i9);
        this.f13841d.setDividerColor(i9);
    }

    /* renamed from: r */
    public void m13983r(WheelView.DividerType dividerType) {
        this.f13839b.setDividerType(dividerType);
        this.f13840c.setDividerType(dividerType);
        this.f13841d.setDividerType(dividerType);
    }

    /* renamed from: s */
    public void m13984s(int i9) {
        this.f13839b.setItemsVisibleCount(i9);
        this.f13840c.setItemsVisibleCount(i9);
        this.f13841d.setItemsVisibleCount(i9);
    }

    /* renamed from: t */
    public void m13985t(String str, String str2, String str3) {
        if (str != null) {
            this.f13839b.setLabel(str);
        }
        if (str2 != null) {
            this.f13840c.setLabel(str2);
        }
        if (str3 != null) {
            this.f13841d.setLabel(str3);
        }
    }

    /* renamed from: v */
    public void m13987v(float f10) {
        this.f13839b.setLineSpacingMultiplier(f10);
        this.f13840c.setLineSpacingMultiplier(f10);
        this.f13841d.setLineSpacingMultiplier(f10);
    }

    /* renamed from: w */
    public void m13988w(boolean z9) {
        this.f13845h = z9;
    }

    /* renamed from: x */
    public void m13989x(List<T> list, List<T> list2, List<T> list3) {
        this.f13839b.setAdapter(new C5695a(list));
        this.f13839b.setCurrentItem(0);
        if (list2 != null) {
            this.f13840c.setAdapter(new C5695a(list2));
        }
        WheelView wheelView = this.f13840c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        if (list3 != null) {
            this.f13841d.setAdapter(new C5695a(list3));
        }
        WheelView wheelView2 = this.f13841d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f13839b.setIsOptions(true);
        this.f13840c.setIsOptions(true);
        this.f13841d.setIsOptions(true);
        if (this.f13849l != null) {
            this.f13839b.setOnItemSelectedListener(new d());
        }
        if (list2 == null) {
            this.f13840c.setVisibility(8);
        } else {
            this.f13840c.setVisibility(0);
            if (this.f13849l != null) {
                this.f13840c.setOnItemSelectedListener(new e());
            }
        }
        if (list3 == null) {
            this.f13841d.setVisibility(8);
            return;
        }
        this.f13841d.setVisibility(0);
        if (this.f13849l != null) {
            this.f13841d.setOnItemSelectedListener(new f());
        }
    }

    /* renamed from: y */
    public void m13990y(InterfaceC5895d interfaceC5895d) {
        this.f13849l = interfaceC5895d;
    }

    /* renamed from: z */
    public void m13991z(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f13842e = list;
        this.f13843f = list2;
        this.f13844g = list3;
        this.f13839b.setAdapter(new C5695a(list));
        this.f13839b.setCurrentItem(0);
        List<List<T>> list4 = this.f13843f;
        if (list4 != null) {
            this.f13840c.setAdapter(new C5695a(list4.get(0)));
        }
        WheelView wheelView = this.f13840c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f13844g;
        if (list5 != null) {
            this.f13841d.setAdapter(new C5695a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f13841d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f13839b.setIsOptions(true);
        this.f13840c.setIsOptions(true);
        this.f13841d.setIsOptions(true);
        if (this.f13843f == null) {
            this.f13840c.setVisibility(8);
        } else {
            this.f13840c.setVisibility(0);
        }
        if (this.f13844g == null) {
            this.f13841d.setVisibility(8);
        } else {
            this.f13841d.setVisibility(0);
        }
        this.f13847j = new a();
        this.f13848k = new b();
        if (list != null && this.f13845h) {
            this.f13839b.setOnItemSelectedListener(this.f13847j);
        }
        if (list2 != null && this.f13845h) {
            this.f13840c.setOnItemSelectedListener(this.f13848k);
        }
        if (list3 == null || !this.f13845h || this.f13849l == null) {
            return;
        }
        this.f13841d.setOnItemSelectedListener(new c());
    }

    public C4872d(View view, boolean z9) {
        this.f13846i = z9;
        this.f13838a = view;
        this.f13839b = view.findViewById(C4868R.id.options1);
        this.f13840c = view.findViewById(C4868R.id.options2);
        this.f13841d = view.findViewById(C4868R.id.options3);
    }

    /* renamed from: u */
    public final void m13986u() {
    }
}
