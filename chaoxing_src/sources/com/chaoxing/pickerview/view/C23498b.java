package com.chaoxing.pickerview.view;

import android.graphics.Typeface;
import android.view.View;
import com.chaoxing.pickerview.lib.WheelView;
import com.fanzhou.C25727R;
import iq.C34949a;
import java.util.List;
import p691jq.InterfaceC35181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.view.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23498b<T> {

    /* renamed from: a */
    public View f87204a;

    /* renamed from: b */
    public WheelView f87205b;

    /* renamed from: c */
    public WheelView f87206c;

    /* renamed from: d */
    public WheelView f87207d;

    /* renamed from: e */
    public List<T> f87208e;

    /* renamed from: f */
    public List<List<T>> f87209f;

    /* renamed from: g */
    public List<T> f87210g;

    /* renamed from: h */
    public List<List<List<T>>> f87211h;

    /* renamed from: i */
    public List<T> f87212i;

    /* renamed from: j */
    public boolean f87213j;

    /* renamed from: k */
    public InterfaceC35181c f87214k;

    /* renamed from: l */
    public InterfaceC35181c f87215l;

    /* renamed from: m */
    public int f87216m;

    /* renamed from: n */
    public int f87217n;

    /* renamed from: o */
    public int f87218o;

    /* renamed from: p */
    public WheelView.DividerType f87219p;

    /* renamed from: q */
    public float f87220q = 1.6f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.b$a */
    public class a implements InterfaceC35181c {
        public a() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            int currentItem;
            if (C23498b.this.f87209f != null) {
                currentItem = C23498b.this.f87206c.getCurrentItem();
                if (currentItem >= ((List) C23498b.this.f87209f.get(index)).size() - 1) {
                    currentItem = ((List) C23498b.this.f87209f.get(index)).size() - 1;
                }
                C23498b.this.f87206c.setAdapter(new C34949a((List) C23498b.this.f87209f.get(index)));
                C23498b.this.f87206c.setCurrentItem(currentItem);
            } else {
                currentItem = 0;
            }
            if (C23498b.this.f87211h != null) {
                C23498b.this.f87215l.mo51030a(currentItem);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.b$b */
    public class b implements InterfaceC35181c {
        public b() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (C23498b.this.f87211h != null) {
                int currentItem = C23498b.this.f87205b.getCurrentItem();
                if (currentItem >= C23498b.this.f87211h.size() - 1) {
                    currentItem = C23498b.this.f87211h.size() - 1;
                }
                if (index >= ((List) C23498b.this.f87209f.get(currentItem)).size() - 1) {
                    index = ((List) C23498b.this.f87209f.get(currentItem)).size() - 1;
                }
                int currentItem2 = C23498b.this.f87207d.getCurrentItem();
                if (index == -1) {
                    index = 0;
                }
                if (currentItem2 >= ((List) ((List) C23498b.this.f87211h.get(currentItem)).get(index)).size() - 1) {
                    currentItem2 = ((List) ((List) C23498b.this.f87211h.get(currentItem)).get(index)).size() - 1;
                }
                C23498b.this.f87207d.setAdapter(new C34949a((List) ((List) C23498b.this.f87211h.get(C23498b.this.f87205b.getCurrentItem())).get(index)));
                C23498b.this.f87207d.setCurrentItem(currentItem2);
            }
        }
    }

    /* renamed from: g */
    public int[] m94455g() {
        int[] iArr = new int[3];
        iArr[0] = this.f87205b.getCurrentItem();
        List<List<T>> list = this.f87209f;
        if (list == null || list.size() <= 0) {
            iArr[1] = this.f87206c.getCurrentItem();
        } else {
            iArr[1] = this.f87206c.getCurrentItem() > this.f87209f.get(iArr[0]).size() - 1 ? 0 : this.f87206c.getCurrentItem();
        }
        List<List<List<T>>> list2 = this.f87211h;
        if (list2 == null || list2.size() <= 0) {
            iArr[2] = this.f87207d.getCurrentItem();
            return iArr;
        }
        if (iArr[0] == -1 || iArr[1] == -1) {
            iArr[2] = this.f87207d.getCurrentItem();
            return iArr;
        }
        iArr[2] = this.f87207d.getCurrentItem() <= this.f87211h.get(iArr[0]).get(iArr[1]).size() - 1 ? this.f87207d.getCurrentItem() : 0;
        return iArr;
    }

    /* renamed from: A */
    public void m94452A(int textSize) {
        float f11 = textSize;
        this.f87205b.setTextSize(f11);
        this.f87206c.setTextSize(f11);
        this.f87207d.setTextSize(f11);
    }

    /* renamed from: B */
    public void m94453B(Typeface font) {
        this.f87205b.setTypeface(font);
        this.f87206c.setTypeface(font);
        this.f87207d.setTypeface(font);
    }

    /* renamed from: C */
    public void m94454C(View view) {
        this.f87204a = view;
    }

    /* renamed from: h */
    public View m94456h() {
        return this.f87204a;
    }

    /* renamed from: i */
    public void m94457i(Boolean isCenterLabel) {
        this.f87205b.m94415g(isCenterLabel);
        this.f87206c.m94415g(isCenterLabel);
        this.f87207d.m94415g(isCenterLabel);
    }

    /* renamed from: j */
    public final void m94458j(int opt1Select, int opt2Select, int opt3Select) {
        List<List<T>> list = this.f87209f;
        if (list != null) {
            this.f87206c.setAdapter(new C34949a(list.get(opt1Select)));
            this.f87206c.setCurrentItem(opt2Select);
        }
        List<List<List<T>>> list2 = this.f87211h;
        if (list2 != null) {
            this.f87207d.setAdapter(new C34949a(list2.get(opt1Select).get(opt2Select)));
            this.f87207d.setCurrentItem(opt3Select);
        }
    }

    /* renamed from: k */
    public void m94459k(int option1, int option2, int option3) {
        if (this.f87213j) {
            m94458j(option1, option2, option3);
        }
        this.f87205b.setCurrentItem(option1);
        this.f87206c.setCurrentItem(option2);
        this.f87207d.setCurrentItem(option3);
    }

    /* renamed from: l */
    public void m94460l(boolean cyclic) {
        this.f87205b.setCyclic(cyclic);
        this.f87206c.setCyclic(cyclic);
        this.f87207d.setCyclic(cyclic);
    }

    /* renamed from: m */
    public void m94461m(boolean cyclic1, boolean cyclic2, boolean cyclic3) {
        this.f87205b.setCyclic(cyclic1);
        this.f87206c.setCyclic(cyclic2);
        this.f87207d.setCyclic(cyclic3);
    }

    /* renamed from: n */
    public final void m94462n() {
        this.f87205b.setDividerColor(this.f87218o);
        this.f87206c.setDividerColor(this.f87218o);
        this.f87207d.setDividerColor(this.f87218o);
    }

    /* renamed from: o */
    public void m94463o(int dividerColor) {
        this.f87218o = dividerColor;
        m94462n();
    }

    /* renamed from: p */
    public final void m94464p() {
        this.f87205b.setDividerType(this.f87219p);
        this.f87206c.setDividerType(this.f87219p);
        this.f87207d.setDividerType(this.f87219p);
    }

    /* renamed from: q */
    public void m94465q(WheelView.DividerType dividerType) {
        this.f87219p = dividerType;
        m94464p();
    }

    /* renamed from: r */
    public void m94466r(String label1, String label2, String label3) {
        if (label1 != null) {
            this.f87205b.setLabel(label1);
        }
        if (label2 != null) {
            this.f87206c.setLabel(label2);
        }
        if (label3 != null) {
            this.f87207d.setLabel(label3);
        }
    }

    /* renamed from: s */
    public final void m94467s() {
        this.f87205b.setLineSpacingMultiplier(this.f87220q);
        this.f87206c.setLineSpacingMultiplier(this.f87220q);
        this.f87207d.setLineSpacingMultiplier(this.f87220q);
    }

    /* renamed from: t */
    public void m94468t(float lineSpacingMultiplier) {
        this.f87220q = lineSpacingMultiplier;
        m94467s();
    }

    /* renamed from: u */
    public void m94469u(List<T> options1Items, List<T> options2Items, List<T> options3Items) {
        this.f87208e = options1Items;
        this.f87210g = options2Items;
        this.f87212i = options3Items;
        int i11 = options3Items == null ? 8 : 4;
        if (options2Items == null) {
            i11 = 12;
        }
        this.f87205b.setAdapter(new C34949a(options1Items, i11));
        this.f87205b.setCurrentItem(0);
        List<T> list = this.f87210g;
        if (list != null) {
            this.f87206c.setAdapter(new C34949a(list));
        }
        this.f87206c.setCurrentItem(this.f87205b.getCurrentItem());
        List<T> list2 = this.f87212i;
        if (list2 != null) {
            this.f87207d.setAdapter(new C34949a(list2));
        }
        WheelView wheelView = this.f87207d;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        this.f87205b.setIsOptions(true);
        this.f87206c.setIsOptions(true);
        this.f87207d.setIsOptions(true);
        if (this.f87210g == null) {
            this.f87206c.setVisibility(8);
        }
        if (this.f87212i == null) {
            this.f87207d.setVisibility(8);
        }
    }

    /* renamed from: v */
    public void m94470v(List<T> options1Items, List<List<T>> options2Items, List<List<List<T>>> options3Items) {
        this.f87208e = options1Items;
        this.f87209f = options2Items;
        this.f87211h = options3Items;
        int i11 = options3Items == null ? 8 : 4;
        if (options2Items == null) {
            i11 = 12;
        }
        this.f87205b.setAdapter(new C34949a(options1Items, i11));
        this.f87205b.setCurrentItem(0);
        List<List<T>> list = this.f87209f;
        if (list != null) {
            this.f87206c.setAdapter(new C34949a(list.get(0)));
        }
        this.f87206c.setCurrentItem(this.f87205b.getCurrentItem());
        List<List<List<T>>> list2 = this.f87211h;
        if (list2 != null) {
            this.f87207d.setAdapter(new C34949a(list2.get(0).get(0)));
        }
        WheelView wheelView = this.f87207d;
        wheelView.setCurrentItem(wheelView.getCurrentItem());
        this.f87205b.setIsOptions(true);
        this.f87206c.setIsOptions(true);
        this.f87207d.setIsOptions(true);
        if (this.f87209f == null) {
            this.f87206c.setVisibility(8);
        }
        if (this.f87211h == null) {
            this.f87207d.setVisibility(8);
        }
        this.f87214k = new a();
        this.f87215l = new b();
        if (options2Items != null && this.f87213j) {
            this.f87205b.setOnItemSelectedListener(this.f87214k);
        }
        if (options3Items == null || !this.f87213j) {
            return;
        }
        this.f87206c.setOnItemSelectedListener(this.f87215l);
    }

    /* renamed from: w */
    public final void m94471w() {
        this.f87205b.setTextColorCenter(this.f87217n);
        this.f87206c.setTextColorCenter(this.f87217n);
        this.f87207d.setTextColorCenter(this.f87217n);
    }

    /* renamed from: x */
    public void m94472x(int textColorCenter) {
        this.f87217n = textColorCenter;
        m94471w();
    }

    /* renamed from: y */
    public final void m94473y() {
        this.f87205b.setTextColorOut(this.f87216m);
        this.f87206c.setTextColorOut(this.f87216m);
        this.f87207d.setTextColorOut(this.f87216m);
    }

    /* renamed from: z */
    public void m94474z(int textColorOut) {
        this.f87216m = textColorOut;
        m94473y();
    }

    public C23498b(View view, Boolean linkage) {
        this.f87213j = linkage.booleanValue();
        this.f87204a = view;
        this.f87205b = (WheelView) view.findViewById(C25727R.id.options1);
        this.f87206c = (WheelView) view.findViewById(C25727R.id.options2);
        this.f87207d = (WheelView) view.findViewById(C25727R.id.options3);
    }
}
