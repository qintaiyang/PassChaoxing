package com.bigkoo.pickerview.view;

import android.graphics.Typeface;
import android.view.View;
import bv.InterfaceC3027b;
import com.bigkoo.pickerview.C5394R;
import com.contrarywind.view.WheelView;
import java.util.List;
import p503d3.C32380a;
import p595g3.InterfaceC33226d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5398d<T> {

    /* renamed from: a */
    public View f15565a;

    /* renamed from: b */
    public WheelView f15566b;

    /* renamed from: c */
    public WheelView f15567c;

    /* renamed from: d */
    public WheelView f15568d;

    /* renamed from: e */
    public List<T> f15569e;

    /* renamed from: f */
    public List<List<T>> f15570f;

    /* renamed from: g */
    public List<List<List<T>>> f15571g;

    /* renamed from: h */
    public boolean f15572h = true;

    /* renamed from: i */
    public boolean f15573i;

    /* renamed from: j */
    public InterfaceC3027b f15574j;

    /* renamed from: k */
    public InterfaceC3027b f15575k;

    /* renamed from: l */
    public InterfaceC33226d f15576l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$a */
    public class a implements InterfaceC3027b {
        public a() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int currentItem;
            if (C5398d.this.f15570f == null) {
                if (C5398d.this.f15576l != null) {
                    C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), 0, 0);
                    return;
                }
                return;
            }
            if (C5398d.this.f15573i) {
                currentItem = 0;
            } else {
                currentItem = C5398d.this.f15567c.getCurrentItem();
                if (currentItem >= ((List) C5398d.this.f15570f.get(i11)).size() - 1) {
                    currentItem = ((List) C5398d.this.f15570f.get(i11)).size() - 1;
                }
            }
            C5398d.this.f15567c.setAdapter(new C32380a((List) C5398d.this.f15570f.get(i11)));
            C5398d.this.f15567c.setCurrentItem(currentItem);
            if (C5398d.this.f15571g != null) {
                C5398d.this.f15575k.mo4681a(currentItem);
            } else if (C5398d.this.f15576l != null) {
                C5398d.this.f15576l.m134912a(i11, currentItem, 0);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$b */
    public class b implements InterfaceC3027b {
        public b() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int size = 0;
            if (C5398d.this.f15571g == null) {
                if (C5398d.this.f15576l != null) {
                    C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), i11, 0);
                    return;
                }
                return;
            }
            int currentItem = C5398d.this.f15566b.getCurrentItem();
            if (currentItem >= C5398d.this.f15571g.size() - 1) {
                currentItem = C5398d.this.f15571g.size() - 1;
            }
            if (i11 >= ((List) C5398d.this.f15570f.get(currentItem)).size() - 1) {
                i11 = ((List) C5398d.this.f15570f.get(currentItem)).size() - 1;
            }
            if (!C5398d.this.f15573i) {
                size = C5398d.this.f15568d.getCurrentItem() >= ((List) ((List) C5398d.this.f15571g.get(currentItem)).get(i11)).size() + (-1) ? ((List) ((List) C5398d.this.f15571g.get(currentItem)).get(i11)).size() - 1 : C5398d.this.f15568d.getCurrentItem();
            }
            C5398d.this.f15568d.setAdapter(new C32380a((List) ((List) C5398d.this.f15571g.get(C5398d.this.f15566b.getCurrentItem())).get(i11)));
            C5398d.this.f15568d.setCurrentItem(size);
            if (C5398d.this.f15576l != null) {
                C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), i11, size);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$c */
    public class c implements InterfaceC3027b {
        public c() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), C5398d.this.f15567c.getCurrentItem(), i11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$d */
    public class d implements InterfaceC3027b {
        public d() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            C5398d.this.f15576l.m134912a(i11, C5398d.this.f15567c.getCurrentItem(), C5398d.this.f15568d.getCurrentItem());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$e */
    public class e implements InterfaceC3027b {
        public e() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), i11, C5398d.this.f15568d.getCurrentItem());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.d$f */
    public class f implements InterfaceC3027b {
        public f() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            C5398d.this.f15576l.m134912a(C5398d.this.f15566b.getCurrentItem(), C5398d.this.f15567c.getCurrentItem(), i11);
        }
    }

    /* renamed from: i */
    public int[] m17255i() {
        int[] iArr = new int[3];
        iArr[0] = this.f15566b.getCurrentItem();
        List<List<T>> list = this.f15570f;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f15567c.getCurrentItem();
        } else {
            iArr[1] = this.f15567c.getCurrentItem() > this.f15570f.get(iArr[0]).size() - 1 ? 0 : this.f15567c.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f15571g;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f15568d.getCurrentItem();
            return iArr;
        }
        iArr[2] = this.f15568d.getCurrentItem() <= this.f15571g.get(iArr[0]).get(iArr[1]).size() - 1 ? this.f15568d.getCurrentItem() : 0;
        return iArr;
    }

    /* renamed from: A */
    public void m17249A(int i11) {
        this.f15566b.setTextColorCenter(i11);
        this.f15567c.setTextColorCenter(i11);
        this.f15568d.setTextColorCenter(i11);
    }

    /* renamed from: B */
    public void m17250B(int i11) {
        this.f15566b.setTextColorOut(i11);
        this.f15567c.setTextColorOut(i11);
        this.f15568d.setTextColorOut(i11);
    }

    /* renamed from: C */
    public void m17251C(int i11) {
        float f11 = i11;
        this.f15566b.setTextSize(f11);
        this.f15567c.setTextSize(f11);
        this.f15568d.setTextSize(f11);
    }

    /* renamed from: D */
    public void m17252D(int i11, int i12, int i13) {
        this.f15566b.setTextXOffset(i11);
        this.f15567c.setTextXOffset(i12);
        this.f15568d.setTextXOffset(i13);
    }

    /* renamed from: E */
    public void m17253E(Typeface typeface) {
        this.f15566b.setTypeface(typeface);
        this.f15567c.setTypeface(typeface);
        this.f15568d.setTypeface(typeface);
    }

    /* renamed from: F */
    public void m17254F(View view) {
        this.f15565a = view;
    }

    /* renamed from: j */
    public View m17256j() {
        return this.f15565a;
    }

    /* renamed from: k */
    public void m17257k(boolean z11) {
        this.f15566b.m103461i(z11);
        this.f15567c.m103461i(z11);
        this.f15568d.m103461i(z11);
    }

    /* renamed from: l */
    public final void m17258l(int i11, int i12, int i13) {
        if (this.f15569e != null) {
            this.f15566b.setCurrentItem(i11);
        }
        List<List<T>> list = this.f15570f;
        if (list != null) {
            this.f15567c.setAdapter(new C32380a(list.get(i11)));
            this.f15567c.setCurrentItem(i12);
        }
        List<List<List<T>>> list2 = this.f15571g;
        if (list2 != null) {
            this.f15568d.setAdapter(new C32380a(list2.get(i11).get(i12)));
            this.f15568d.setCurrentItem(i13);
        }
    }

    /* renamed from: m */
    public void m17259m(boolean z11) {
        this.f15566b.setAlphaGradient(z11);
        this.f15567c.setAlphaGradient(z11);
        this.f15568d.setAlphaGradient(z11);
    }

    /* renamed from: n */
    public void m17260n(int i11, int i12, int i13) {
        if (this.f15572h) {
            m17258l(i11, i12, i13);
            return;
        }
        this.f15566b.setCurrentItem(i11);
        this.f15567c.setCurrentItem(i12);
        this.f15568d.setCurrentItem(i13);
    }

    /* renamed from: o */
    public void m17261o(boolean z11) {
        this.f15566b.setCyclic(z11);
        this.f15567c.setCyclic(z11);
        this.f15568d.setCyclic(z11);
    }

    /* renamed from: p */
    public void m17262p(boolean z11, boolean z12, boolean z13) {
        this.f15566b.setCyclic(z11);
        this.f15567c.setCyclic(z12);
        this.f15568d.setCyclic(z13);
    }

    /* renamed from: q */
    public void m17263q(int i11) {
        this.f15566b.setDividerColor(i11);
        this.f15567c.setDividerColor(i11);
        this.f15568d.setDividerColor(i11);
    }

    /* renamed from: r */
    public void m17264r(WheelView.DividerType dividerType) {
        this.f15566b.setDividerType(dividerType);
        this.f15567c.setDividerType(dividerType);
        this.f15568d.setDividerType(dividerType);
    }

    /* renamed from: s */
    public void m17265s(int i11) {
        this.f15566b.setItemsVisibleCount(i11);
        this.f15567c.setItemsVisibleCount(i11);
        this.f15568d.setItemsVisibleCount(i11);
    }

    /* renamed from: t */
    public void m17266t(String str, String str2, String str3) {
        if (str != null) {
            this.f15566b.setLabel(str);
        }
        if (str2 != null) {
            this.f15567c.setLabel(str2);
        }
        if (str3 != null) {
            this.f15568d.setLabel(str3);
        }
    }

    /* renamed from: v */
    public void m17268v(float f11) {
        this.f15566b.setLineSpacingMultiplier(f11);
        this.f15567c.setLineSpacingMultiplier(f11);
        this.f15568d.setLineSpacingMultiplier(f11);
    }

    /* renamed from: w */
    public void m17269w(boolean z11) {
        this.f15572h = z11;
    }

    /* renamed from: x */
    public void m17270x(List<T> list, List<T> list2, List<T> list3) {
        this.f15566b.setAdapter(new C32380a(list));
        this.f15566b.setCurrentItem(0);
        if (list2 != null) {
            this.f15567c.setAdapter(new C32380a(list2));
        }
        WheelView wheelView = this.f15567c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        if (list3 != null) {
            this.f15568d.setAdapter(new C32380a(list3));
        }
        WheelView wheelView2 = this.f15568d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f15566b.setIsOptions(true);
        this.f15567c.setIsOptions(true);
        this.f15568d.setIsOptions(true);
        if (this.f15576l != null) {
            this.f15566b.setOnItemSelectedListener(new d());
        }
        if (list2 == null) {
            this.f15567c.setVisibility(8);
        } else {
            this.f15567c.setVisibility(0);
            if (this.f15576l != null) {
                this.f15567c.setOnItemSelectedListener(new e());
            }
        }
        if (list3 == null) {
            this.f15568d.setVisibility(8);
            return;
        }
        this.f15568d.setVisibility(0);
        if (this.f15576l != null) {
            this.f15568d.setOnItemSelectedListener(new f());
        }
    }

    /* renamed from: y */
    public void m17271y(InterfaceC33226d interfaceC33226d) {
        this.f15576l = interfaceC33226d;
    }

    /* renamed from: z */
    public void m17272z(List<T> list, List<List<T>> list2, List<List<List<T>>> list3) {
        this.f15569e = list;
        this.f15570f = list2;
        this.f15571g = list3;
        this.f15566b.setAdapter(new C32380a(list));
        this.f15566b.setCurrentItem(0);
        List<List<T>> list4 = this.f15570f;
        if (list4 != null) {
            this.f15567c.setAdapter(new C32380a(list4.get(0)));
        }
        WheelView wheelView = this.f15567c;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        List<List<List<T>>> list5 = this.f15571g;
        if (list5 != null) {
            this.f15568d.setAdapter(new C32380a(list5.get(0).get(0)));
        }
        WheelView wheelView2 = this.f15568d;
        wheelView2.setCurrentItem(wheelView2.getCurrentItem());
        this.f15566b.setIsOptions(true);
        this.f15567c.setIsOptions(true);
        this.f15568d.setIsOptions(true);
        if (this.f15570f == null) {
            this.f15567c.setVisibility(8);
        } else {
            this.f15567c.setVisibility(0);
        }
        if (this.f15571g == null) {
            this.f15568d.setVisibility(8);
        } else {
            this.f15568d.setVisibility(0);
        }
        this.f15574j = new a();
        this.f15575k = new b();
        if (list != null && this.f15572h) {
            this.f15566b.setOnItemSelectedListener(this.f15574j);
        }
        if (list2 != null && this.f15572h) {
            this.f15567c.setOnItemSelectedListener(this.f15575k);
        }
        if (list3 == null || !this.f15572h || this.f15576l == null) {
            return;
        }
        this.f15568d.setOnItemSelectedListener(new c());
    }

    public C5398d(View view, boolean z11) {
        this.f15573i = z11;
        this.f15565a = view;
        this.f15566b = (WheelView) view.findViewById(C5394R.id.options1);
        this.f15567c = (WheelView) view.findViewById(C5394R.id.options2);
        this.f15568d = (WheelView) view.findViewById(C5394R.id.options3);
    }

    /* renamed from: u */
    public final void m17267u() {
    }
}
