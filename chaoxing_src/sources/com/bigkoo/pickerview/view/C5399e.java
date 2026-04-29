package com.bigkoo.pickerview.view;

import android.view.View;
import bv.InterfaceC3027b;
import com.bigkoo.pickerview.C5394R;
import com.contrarywind.view.WheelView;
import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import p503d3.C32380a;
import p503d3.C32381b;
import p595g3.InterfaceC33224b;
import p613h3.C33532a;
import p613h3.C33533b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5399e {

    /* renamed from: t */
    public static DateFormat f15583t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: u */
    public static final int f15584u = 1900;

    /* renamed from: v */
    public static final int f15585v = 2100;

    /* renamed from: w */
    public static final int f15586w = 1;

    /* renamed from: x */
    public static final int f15587x = 12;

    /* renamed from: y */
    public static final int f15588y = 1;

    /* renamed from: z */
    public static final int f15589z = 31;

    /* renamed from: a */
    public View f15590a;

    /* renamed from: b */
    public WheelView f15591b;

    /* renamed from: c */
    public WheelView f15592c;

    /* renamed from: d */
    public WheelView f15593d;

    /* renamed from: e */
    public WheelView f15594e;

    /* renamed from: f */
    public WheelView f15595f;

    /* renamed from: g */
    public WheelView f15596g;

    /* renamed from: h */
    public int f15597h;

    /* renamed from: i */
    public boolean[] f15598i;

    /* renamed from: p */
    public int f15605p;

    /* renamed from: q */
    public int f15606q;

    /* renamed from: s */
    public InterfaceC33224b f15608s;

    /* renamed from: j */
    public int f15599j = 1900;

    /* renamed from: k */
    public int f15600k = 2100;

    /* renamed from: l */
    public int f15601l = 1;

    /* renamed from: m */
    public int f15602m = 12;

    /* renamed from: n */
    public int f15603n = 1;

    /* renamed from: o */
    public int f15604o = 31;

    /* renamed from: r */
    public boolean f15607r = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$a */
    public class a implements InterfaceC3027b {
        public a() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int iM135732n;
            int i12 = i11 + C5399e.this.f15599j;
            C5399e.this.f15592c.setAdapter(new C32380a(C33532a.m135727i(i12)));
            if (C33532a.m135731m(i12) == 0 || C5399e.this.f15592c.getCurrentItem() <= C33532a.m135731m(i12) - 1) {
                C5399e.this.f15592c.setCurrentItem(C5399e.this.f15592c.getCurrentItem());
            } else {
                C5399e.this.f15592c.setCurrentItem(C5399e.this.f15592c.getCurrentItem() + 1);
            }
            int currentItem = C5399e.this.f15593d.getCurrentItem();
            if (C33532a.m135731m(i12) == 0 || C5399e.this.f15592c.getCurrentItem() <= C33532a.m135731m(i12) - 1) {
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135732n(i12, C5399e.this.f15592c.getCurrentItem() + 1))));
                iM135732n = C33532a.m135732n(i12, C5399e.this.f15592c.getCurrentItem() + 1);
            } else if (C5399e.this.f15592c.getCurrentItem() == C33532a.m135731m(i12) + 1) {
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135730l(i12))));
                iM135732n = C33532a.m135730l(i12);
            } else {
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135732n(i12, C5399e.this.f15592c.getCurrentItem()))));
                iM135732n = C33532a.m135732n(i12, C5399e.this.f15592c.getCurrentItem());
            }
            int i13 = iM135732n - 1;
            if (currentItem > i13) {
                C5399e.this.f15593d.setCurrentItem(i13);
            }
            if (C5399e.this.f15608s != null) {
                C5399e.this.f15608s.mo17240a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$b */
    public class b implements InterfaceC3027b {
        public b() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int iM135732n;
            int currentItem = C5399e.this.f15591b.getCurrentItem() + C5399e.this.f15599j;
            int currentItem2 = C5399e.this.f15593d.getCurrentItem();
            if (C33532a.m135731m(currentItem) == 0 || i11 <= C33532a.m135731m(currentItem) - 1) {
                int i12 = i11 + 1;
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135732n(currentItem, i12))));
                iM135732n = C33532a.m135732n(currentItem, i12);
            } else if (C5399e.this.f15592c.getCurrentItem() == C33532a.m135731m(currentItem) + 1) {
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135730l(currentItem))));
                iM135732n = C33532a.m135730l(currentItem);
            } else {
                C5399e.this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135732n(currentItem, i11))));
                iM135732n = C33532a.m135732n(currentItem, i11);
            }
            int i13 = iM135732n - 1;
            if (currentItem2 > i13) {
                C5399e.this.f15593d.setCurrentItem(i13);
            }
            if (C5399e.this.f15608s != null) {
                C5399e.this.f15608s.mo17240a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$c */
    public class c implements InterfaceC3027b {

        /* renamed from: a */
        public final /* synthetic */ List f15611a;

        /* renamed from: b */
        public final /* synthetic */ List f15612b;

        public c(List list, List list2) {
            this.f15611a = list;
            this.f15612b = list2;
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int i12 = i11 + C5399e.this.f15599j;
            C5399e.this.f15605p = i12;
            int currentItem = C5399e.this.f15592c.getCurrentItem();
            if (C5399e.this.f15599j == C5399e.this.f15600k) {
                C5399e.this.f15592c.setAdapter(new C32381b(C5399e.this.f15601l, C5399e.this.f15602m));
                if (currentItem > C5399e.this.f15592c.getAdapter().mo131939a() - 1) {
                    currentItem = C5399e.this.f15592c.getAdapter().mo131939a() - 1;
                    C5399e.this.f15592c.setCurrentItem(currentItem);
                }
                int i13 = currentItem + C5399e.this.f15601l;
                if (C5399e.this.f15601l == C5399e.this.f15602m) {
                    C5399e c5399e = C5399e.this;
                    c5399e.m17295J(i12, i13, c5399e.f15603n, C5399e.this.f15604o, this.f15611a, this.f15612b);
                } else if (i13 == C5399e.this.f15601l) {
                    C5399e c5399e2 = C5399e.this;
                    c5399e2.m17295J(i12, i13, c5399e2.f15603n, 31, this.f15611a, this.f15612b);
                } else if (i13 == C5399e.this.f15602m) {
                    C5399e c5399e3 = C5399e.this;
                    c5399e3.m17295J(i12, i13, 1, c5399e3.f15604o, this.f15611a, this.f15612b);
                } else {
                    C5399e.this.m17295J(i12, i13, 1, 31, this.f15611a, this.f15612b);
                }
            } else if (i12 == C5399e.this.f15599j) {
                C5399e.this.f15592c.setAdapter(new C32381b(C5399e.this.f15601l, 12));
                if (currentItem > C5399e.this.f15592c.getAdapter().mo131939a() - 1) {
                    currentItem = C5399e.this.f15592c.getAdapter().mo131939a() - 1;
                    C5399e.this.f15592c.setCurrentItem(currentItem);
                }
                int i14 = currentItem + C5399e.this.f15601l;
                if (i14 == C5399e.this.f15601l) {
                    C5399e c5399e4 = C5399e.this;
                    c5399e4.m17295J(i12, i14, c5399e4.f15603n, 31, this.f15611a, this.f15612b);
                } else {
                    C5399e.this.m17295J(i12, i14, 1, 31, this.f15611a, this.f15612b);
                }
            } else if (i12 == C5399e.this.f15600k) {
                C5399e.this.f15592c.setAdapter(new C32381b(1, C5399e.this.f15602m));
                if (currentItem > C5399e.this.f15592c.getAdapter().mo131939a() - 1) {
                    currentItem = C5399e.this.f15592c.getAdapter().mo131939a() - 1;
                    C5399e.this.f15592c.setCurrentItem(currentItem);
                }
                int i15 = 1 + currentItem;
                if (i15 == C5399e.this.f15602m) {
                    C5399e c5399e5 = C5399e.this;
                    c5399e5.m17295J(i12, i15, 1, c5399e5.f15604o, this.f15611a, this.f15612b);
                } else {
                    C5399e.this.m17295J(i12, i15, 1, 31, this.f15611a, this.f15612b);
                }
            } else {
                C5399e.this.f15592c.setAdapter(new C32381b(1, 12));
                C5399e c5399e6 = C5399e.this;
                c5399e6.m17295J(i12, 1 + c5399e6.f15592c.getCurrentItem(), 1, 31, this.f15611a, this.f15612b);
            }
            if (C5399e.this.f15608s != null) {
                C5399e.this.f15608s.mo17240a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$d */
    public class d implements InterfaceC3027b {

        /* renamed from: a */
        public final /* synthetic */ List f15614a;

        /* renamed from: b */
        public final /* synthetic */ List f15615b;

        public d(List list, List list2) {
            this.f15614a = list;
            this.f15615b = list2;
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            int i12 = i11 + 1;
            if (C5399e.this.f15599j == C5399e.this.f15600k) {
                int i13 = (i12 + C5399e.this.f15601l) - 1;
                if (C5399e.this.f15601l == C5399e.this.f15602m) {
                    C5399e c5399e = C5399e.this;
                    c5399e.m17295J(c5399e.f15605p, i13, C5399e.this.f15603n, C5399e.this.f15604o, this.f15614a, this.f15615b);
                } else if (C5399e.this.f15601l == i13) {
                    C5399e c5399e2 = C5399e.this;
                    c5399e2.m17295J(c5399e2.f15605p, i13, C5399e.this.f15603n, 31, this.f15614a, this.f15615b);
                } else if (C5399e.this.f15602m == i13) {
                    C5399e c5399e3 = C5399e.this;
                    c5399e3.m17295J(c5399e3.f15605p, i13, 1, C5399e.this.f15604o, this.f15614a, this.f15615b);
                } else {
                    C5399e c5399e4 = C5399e.this;
                    c5399e4.m17295J(c5399e4.f15605p, i13, 1, 31, this.f15614a, this.f15615b);
                }
            } else if (C5399e.this.f15605p == C5399e.this.f15599j) {
                int i14 = (i12 + C5399e.this.f15601l) - 1;
                if (i14 == C5399e.this.f15601l) {
                    C5399e c5399e5 = C5399e.this;
                    c5399e5.m17295J(c5399e5.f15605p, i14, C5399e.this.f15603n, 31, this.f15614a, this.f15615b);
                } else {
                    C5399e c5399e6 = C5399e.this;
                    c5399e6.m17295J(c5399e6.f15605p, i14, 1, 31, this.f15614a, this.f15615b);
                }
            } else if (C5399e.this.f15605p != C5399e.this.f15600k) {
                C5399e c5399e7 = C5399e.this;
                c5399e7.m17295J(c5399e7.f15605p, i12, 1, 31, this.f15614a, this.f15615b);
            } else if (i12 == C5399e.this.f15602m) {
                C5399e c5399e8 = C5399e.this;
                c5399e8.m17295J(c5399e8.f15605p, C5399e.this.f15592c.getCurrentItem() + 1, 1, C5399e.this.f15604o, this.f15614a, this.f15615b);
            } else {
                C5399e c5399e9 = C5399e.this;
                c5399e9.m17295J(c5399e9.f15605p, C5399e.this.f15592c.getCurrentItem() + 1, 1, 31, this.f15614a, this.f15615b);
            }
            if (C5399e.this.f15608s != null) {
                C5399e.this.f15608s.mo17240a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$e */
    public class e implements InterfaceC3027b {
        public e() {
        }

        @Override // bv.InterfaceC3027b
        /* renamed from: a */
        public void mo4681a(int i11) {
            C5399e.this.f15608s.mo17240a();
        }
    }

    /* renamed from: G */
    public void m17292G(int i11, int i12, int i13) {
        m17293H(i11, i12, i13, 0, 0, 0);
    }

    /* renamed from: I */
    public void m17294I(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i11 = calendar2.get(1);
            int i12 = calendar2.get(2) + 1;
            int i13 = calendar2.get(5);
            int i14 = this.f15599j;
            if (i11 > i14) {
                this.f15600k = i11;
                this.f15602m = i12;
                this.f15604o = i13;
                return;
            } else {
                if (i11 == i14) {
                    int i15 = this.f15601l;
                    if (i12 > i15) {
                        this.f15600k = i11;
                        this.f15602m = i12;
                        this.f15604o = i13;
                        return;
                    } else {
                        if (i12 != i15 || i13 <= this.f15603n) {
                            return;
                        }
                        this.f15600k = i11;
                        this.f15602m = i12;
                        this.f15604o = i13;
                        return;
                    }
                }
                return;
            }
        }
        if (calendar == null || calendar2 != null) {
            if (calendar == null || calendar2 == null) {
                return;
            }
            this.f15599j = calendar.get(1);
            this.f15600k = calendar2.get(1);
            this.f15601l = calendar.get(2) + 1;
            this.f15602m = calendar2.get(2) + 1;
            this.f15603n = calendar.get(5);
            this.f15604o = calendar2.get(5);
            return;
        }
        int i16 = calendar.get(1);
        int i17 = calendar.get(2) + 1;
        int i18 = calendar.get(5);
        int i19 = this.f15600k;
        if (i16 < i19) {
            this.f15601l = i17;
            this.f15603n = i18;
            this.f15599j = i16;
        } else if (i16 == i19) {
            int i21 = this.f15602m;
            if (i17 < i21) {
                this.f15601l = i17;
                this.f15603n = i18;
                this.f15599j = i16;
            } else {
                if (i17 != i21 || i18 >= this.f15604o) {
                    return;
                }
                this.f15601l = i17;
                this.f15603n = i18;
                this.f15599j = i16;
            }
        }
    }

    /* renamed from: A */
    public void m17286A(int i11) {
        this.f15600k = i11;
    }

    /* renamed from: B */
    public void m17287B(int i11) {
        this.f15593d.setItemsVisibleCount(i11);
        this.f15592c.setItemsVisibleCount(i11);
        this.f15591b.setItemsVisibleCount(i11);
        this.f15594e.setItemsVisibleCount(i11);
        this.f15595f.setItemsVisibleCount(i11);
        this.f15596g.setItemsVisibleCount(i11);
    }

    /* renamed from: C */
    public void m17288C(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.f15607r) {
            return;
        }
        if (str != null) {
            this.f15591b.setLabel(str);
        } else {
            this.f15591b.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_year));
        }
        if (str2 != null) {
            this.f15592c.setLabel(str2);
        } else {
            this.f15592c.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_month));
        }
        if (str3 != null) {
            this.f15593d.setLabel(str3);
        } else {
            this.f15593d.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_day));
        }
        if (str4 != null) {
            this.f15594e.setLabel(str4);
        } else {
            this.f15594e.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_hours));
        }
        if (str5 != null) {
            this.f15595f.setLabel(str5);
        } else {
            this.f15595f.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_minutes));
        }
        if (str6 != null) {
            this.f15596g.setLabel(str6);
        } else {
            this.f15596g.setLabel(this.f15590a.getContext().getString(C5394R.string.pickerview_seconds));
        }
    }

    /* renamed from: D */
    public void m17289D(float f11) {
        this.f15593d.setLineSpacingMultiplier(f11);
        this.f15592c.setLineSpacingMultiplier(f11);
        this.f15591b.setLineSpacingMultiplier(f11);
        this.f15594e.setLineSpacingMultiplier(f11);
        this.f15595f.setLineSpacingMultiplier(f11);
        this.f15596g.setLineSpacingMultiplier(f11);
    }

    /* renamed from: E */
    public final void m17290E(int i11, int i12, int i13, boolean z11, int i14, int i15, int i16) {
        WheelView wheelView = (WheelView) this.f15590a.findViewById(C5394R.id.year);
        this.f15591b = wheelView;
        wheelView.setAdapter(new C32380a(C33532a.m135728j(this.f15599j, this.f15600k)));
        this.f15591b.setLabel("");
        this.f15591b.setCurrentItem(i11 - this.f15599j);
        this.f15591b.setGravity(this.f15597h);
        WheelView wheelView2 = (WheelView) this.f15590a.findViewById(C5394R.id.month);
        this.f15592c = wheelView2;
        wheelView2.setAdapter(new C32380a(C33532a.m135727i(i11)));
        this.f15592c.setLabel("");
        int iM135731m = C33532a.m135731m(i11);
        if (iM135731m == 0 || (i12 <= iM135731m - 1 && !z11)) {
            this.f15592c.setCurrentItem(i12);
        } else {
            this.f15592c.setCurrentItem(i12 + 1);
        }
        this.f15592c.setGravity(this.f15597h);
        this.f15593d = (WheelView) this.f15590a.findViewById(C5394R.id.day);
        if (C33532a.m135731m(i11) == 0) {
            this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135732n(i11, i12))));
        } else {
            this.f15593d.setAdapter(new C32380a(C33532a.m135725g(C33532a.m135730l(i11))));
        }
        this.f15593d.setLabel("");
        this.f15593d.setCurrentItem(i13 - 1);
        this.f15593d.setGravity(this.f15597h);
        WheelView wheelView3 = (WheelView) this.f15590a.findViewById(C5394R.id.hour);
        this.f15594e = wheelView3;
        wheelView3.setAdapter(new C32381b(0, 23));
        this.f15594e.setCurrentItem(i14);
        this.f15594e.setGravity(this.f15597h);
        WheelView wheelView4 = (WheelView) this.f15590a.findViewById(C5394R.id.min);
        this.f15595f = wheelView4;
        wheelView4.setAdapter(new C32381b(0, 59));
        this.f15595f.setCurrentItem(i15);
        this.f15595f.setGravity(this.f15597h);
        WheelView wheelView5 = (WheelView) this.f15590a.findViewById(C5394R.id.second);
        this.f15596g = wheelView5;
        wheelView5.setAdapter(new C32381b(0, 59));
        this.f15596g.setCurrentItem(i15);
        this.f15596g.setGravity(this.f15597h);
        this.f15591b.setOnItemSelectedListener(new a());
        this.f15592c.setOnItemSelectedListener(new b());
        m17310v(this.f15593d);
        m17310v(this.f15594e);
        m17310v(this.f15595f);
        m17310v(this.f15596g);
        boolean[] zArr = this.f15598i;
        if (zArr.length != 6) {
            throw new RuntimeException("type[] length is not 6");
        }
        this.f15591b.setVisibility(zArr[0] ? 0 : 8);
        this.f15592c.setVisibility(this.f15598i[1] ? 0 : 8);
        this.f15593d.setVisibility(this.f15598i[2] ? 0 : 8);
        this.f15594e.setVisibility(this.f15598i[3] ? 0 : 8);
        this.f15595f.setVisibility(this.f15598i[4] ? 0 : 8);
        this.f15596g.setVisibility(this.f15598i[5] ? 0 : 8);
        m17311w();
    }

    /* renamed from: F */
    public void m17291F(boolean z11) {
        this.f15607r = z11;
    }

    /* renamed from: H */
    public void m17293H(int i11, int i12, int i13, int i14, int i15, int i16) {
        if (!this.f15607r) {
            m17297L(i11, i12, i13, i14, i15, i16);
        } else {
            int[] iArrM135742i = C33533b.m135742i(i11, i12 + 1, i13);
            m17290E(iArrM135742i[0], iArrM135742i[1] - 1, iArrM135742i[2], iArrM135742i[3] == 1, i14, i15, i16);
        }
    }

    /* renamed from: J */
    public final void m17295J(int i11, int i12, int i13, int i14, List<String> list, List<String> list2) {
        int currentItem = this.f15593d.getCurrentItem();
        if (list.contains(String.valueOf(i12))) {
            if (i14 > 31) {
                i14 = 31;
            }
            this.f15593d.setAdapter(new C32381b(i13, i14));
        } else if (list2.contains(String.valueOf(i12))) {
            if (i14 > 30) {
                i14 = 30;
            }
            this.f15593d.setAdapter(new C32381b(i13, i14));
        } else if ((i11 % 4 != 0 || i11 % 100 == 0) && i11 % 400 != 0) {
            if (i14 > 28) {
                i14 = 28;
            }
            this.f15593d.setAdapter(new C32381b(i13, i14));
        } else {
            if (i14 > 29) {
                i14 = 29;
            }
            this.f15593d.setAdapter(new C32381b(i13, i14));
        }
        if (currentItem > this.f15593d.getAdapter().mo131939a() - 1) {
            this.f15593d.setCurrentItem(this.f15593d.getAdapter().mo131939a() - 1);
        }
    }

    /* renamed from: K */
    public void m17296K(InterfaceC33224b interfaceC33224b) {
        this.f15608s = interfaceC33224b;
    }

    /* renamed from: L */
    public final void m17297L(int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        int i18;
        List listAsList = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
        List listAsList2 = Arrays.asList("4", "6", "9", "11");
        this.f15605p = i11;
        WheelView wheelView = (WheelView) this.f15590a.findViewById(C5394R.id.year);
        this.f15591b = wheelView;
        wheelView.setAdapter(new C32381b(this.f15599j, this.f15600k));
        this.f15591b.setCurrentItem(i11 - this.f15599j);
        this.f15591b.setGravity(this.f15597h);
        WheelView wheelView2 = (WheelView) this.f15590a.findViewById(C5394R.id.month);
        this.f15592c = wheelView2;
        int i19 = this.f15599j;
        int i21 = this.f15600k;
        if (i19 == i21) {
            wheelView2.setAdapter(new C32381b(this.f15601l, this.f15602m));
            this.f15592c.setCurrentItem((i12 + 1) - this.f15601l);
        } else if (i11 == i19) {
            wheelView2.setAdapter(new C32381b(this.f15601l, 12));
            this.f15592c.setCurrentItem((i12 + 1) - this.f15601l);
        } else if (i11 == i21) {
            wheelView2.setAdapter(new C32381b(1, this.f15602m));
            this.f15592c.setCurrentItem(i12);
        } else {
            wheelView2.setAdapter(new C32381b(1, 12));
            this.f15592c.setCurrentItem(i12);
        }
        this.f15592c.setGravity(this.f15597h);
        this.f15593d = (WheelView) this.f15590a.findViewById(C5394R.id.day);
        boolean z11 = (i11 % 4 == 0 && i11 % 100 != 0) || i11 % 400 == 0;
        int i22 = this.f15599j;
        int i23 = this.f15600k;
        if (i22 == i23 && this.f15601l == this.f15602m) {
            int i24 = i12 + 1;
            if (listAsList.contains(String.valueOf(i24))) {
                if (this.f15604o > 31) {
                    this.f15604o = 31;
                }
                this.f15593d.setAdapter(new C32381b(this.f15603n, this.f15604o));
            } else if (listAsList2.contains(String.valueOf(i24))) {
                if (this.f15604o > 30) {
                    this.f15604o = 30;
                }
                this.f15593d.setAdapter(new C32381b(this.f15603n, this.f15604o));
            } else if (z11) {
                if (this.f15604o > 29) {
                    this.f15604o = 29;
                }
                this.f15593d.setAdapter(new C32381b(this.f15603n, this.f15604o));
            } else {
                if (this.f15604o > 28) {
                    this.f15604o = 28;
                }
                this.f15593d.setAdapter(new C32381b(this.f15603n, this.f15604o));
            }
            this.f15593d.setCurrentItem(i13 - this.f15603n);
        } else if (i11 == i22 && (i18 = i12 + 1) == this.f15601l) {
            if (listAsList.contains(String.valueOf(i18))) {
                this.f15593d.setAdapter(new C32381b(this.f15603n, 31));
            } else if (listAsList2.contains(String.valueOf(i18))) {
                this.f15593d.setAdapter(new C32381b(this.f15603n, 30));
            } else {
                this.f15593d.setAdapter(new C32381b(this.f15603n, z11 ? 29 : 28));
            }
            this.f15593d.setCurrentItem(i13 - this.f15603n);
        } else if (i11 == i23 && (i17 = i12 + 1) == this.f15602m) {
            if (listAsList.contains(String.valueOf(i17))) {
                if (this.f15604o > 31) {
                    this.f15604o = 31;
                }
                this.f15593d.setAdapter(new C32381b(1, this.f15604o));
            } else if (listAsList2.contains(String.valueOf(i17))) {
                if (this.f15604o > 30) {
                    this.f15604o = 30;
                }
                this.f15593d.setAdapter(new C32381b(1, this.f15604o));
            } else if (z11) {
                if (this.f15604o > 29) {
                    this.f15604o = 29;
                }
                this.f15593d.setAdapter(new C32381b(1, this.f15604o));
            } else {
                if (this.f15604o > 28) {
                    this.f15604o = 28;
                }
                this.f15593d.setAdapter(new C32381b(1, this.f15604o));
            }
            this.f15593d.setCurrentItem(i13 - 1);
        } else {
            int i25 = i12 + 1;
            if (listAsList.contains(String.valueOf(i25))) {
                this.f15593d.setAdapter(new C32381b(1, 31));
            } else if (listAsList2.contains(String.valueOf(i25))) {
                this.f15593d.setAdapter(new C32381b(1, 30));
            } else {
                this.f15593d.setAdapter(new C32381b(this.f15603n, z11 ? 29 : 28));
            }
            this.f15593d.setCurrentItem(i13 - 1);
        }
        this.f15593d.setGravity(this.f15597h);
        WheelView wheelView3 = (WheelView) this.f15590a.findViewById(C5394R.id.hour);
        this.f15594e = wheelView3;
        wheelView3.setAdapter(new C32381b(0, 23));
        this.f15594e.setCurrentItem(i14);
        this.f15594e.setGravity(this.f15597h);
        WheelView wheelView4 = (WheelView) this.f15590a.findViewById(C5394R.id.min);
        this.f15595f = wheelView4;
        wheelView4.setAdapter(new C32381b(0, 59));
        this.f15595f.setCurrentItem(i15);
        this.f15595f.setGravity(this.f15597h);
        WheelView wheelView5 = (WheelView) this.f15590a.findViewById(C5394R.id.second);
        this.f15596g = wheelView5;
        wheelView5.setAdapter(new C32381b(0, 59));
        this.f15596g.setCurrentItem(i16);
        this.f15596g.setGravity(this.f15597h);
        this.f15591b.setOnItemSelectedListener(new c(listAsList, listAsList2));
        this.f15592c.setOnItemSelectedListener(new d(listAsList, listAsList2));
        m17310v(this.f15593d);
        m17310v(this.f15594e);
        m17310v(this.f15595f);
        m17310v(this.f15596g);
        boolean[] zArr = this.f15598i;
        if (zArr.length != 6) {
            throw new IllegalArgumentException("type[] length is not 6");
        }
        this.f15591b.setVisibility(zArr[0] ? 0 : 8);
        this.f15592c.setVisibility(this.f15598i[1] ? 0 : 8);
        this.f15593d.setVisibility(this.f15598i[2] ? 0 : 8);
        this.f15594e.setVisibility(this.f15598i[3] ? 0 : 8);
        this.f15595f.setVisibility(this.f15598i[4] ? 0 : 8);
        this.f15596g.setVisibility(this.f15598i[5] ? 0 : 8);
        m17311w();
    }

    /* renamed from: M */
    public void m17298M(int i11) {
        this.f15599j = i11;
    }

    /* renamed from: N */
    public void m17299N(int i11) {
        this.f15593d.setTextColorCenter(i11);
        this.f15592c.setTextColorCenter(i11);
        this.f15591b.setTextColorCenter(i11);
        this.f15594e.setTextColorCenter(i11);
        this.f15595f.setTextColorCenter(i11);
        this.f15596g.setTextColorCenter(i11);
    }

    /* renamed from: O */
    public void m17300O(int i11) {
        this.f15593d.setTextColorOut(i11);
        this.f15592c.setTextColorOut(i11);
        this.f15591b.setTextColorOut(i11);
        this.f15594e.setTextColorOut(i11);
        this.f15595f.setTextColorOut(i11);
        this.f15596g.setTextColorOut(i11);
    }

    /* renamed from: P */
    public void m17301P(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f15591b.setTextXOffset(i11);
        this.f15592c.setTextXOffset(i12);
        this.f15593d.setTextXOffset(i13);
        this.f15594e.setTextXOffset(i14);
        this.f15595f.setTextXOffset(i15);
        this.f15596g.setTextXOffset(i16);
    }

    /* renamed from: n */
    public int m17302n() {
        return this.f15600k;
    }

    /* renamed from: o */
    public final String m17303o() {
        int currentItem;
        boolean z11;
        StringBuilder sb2 = new StringBuilder();
        int currentItem2 = this.f15591b.getCurrentItem() + this.f15599j;
        if (C33532a.m135731m(currentItem2) == 0 || (this.f15592c.getCurrentItem() + 1) - C33532a.m135731m(currentItem2) <= 0) {
            int currentItem3 = this.f15592c.getCurrentItem();
            currentItem = currentItem3 + 1;
            z11 = false;
            int[] iArrM135740g = C33533b.m135740g(currentItem2, currentItem, this.f15593d.getCurrentItem() + 1, z11);
            sb2.append(iArrM135740g[0]);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(iArrM135740g[1]);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(iArrM135740g[2]);
            sb2.append(" ");
            sb2.append(this.f15594e.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15595f.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15596g.getCurrentItem());
            return sb2.toString();
        }
        if ((this.f15592c.getCurrentItem() + 1) - C33532a.m135731m(currentItem2) == 1) {
            currentItem = this.f15592c.getCurrentItem();
            z11 = true;
            int[] iArrM135740g2 = C33533b.m135740g(currentItem2, currentItem, this.f15593d.getCurrentItem() + 1, z11);
            sb2.append(iArrM135740g2[0]);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(iArrM135740g2[1]);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(iArrM135740g2[2]);
            sb2.append(" ");
            sb2.append(this.f15594e.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15595f.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15596g.getCurrentItem());
            return sb2.toString();
        }
        currentItem = this.f15592c.getCurrentItem();
        z11 = false;
        int[] iArrM135740g22 = C33533b.m135740g(currentItem2, currentItem, this.f15593d.getCurrentItem() + 1, z11);
        sb2.append(iArrM135740g22[0]);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(iArrM135740g22[1]);
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb2.append(iArrM135740g22[2]);
        sb2.append(" ");
        sb2.append(this.f15594e.getCurrentItem());
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(this.f15595f.getCurrentItem());
        sb2.append(Constants.COLON_SEPARATOR);
        sb2.append(this.f15596g.getCurrentItem());
        return sb2.toString();
    }

    /* renamed from: p */
    public int m17304p() {
        return this.f15599j;
    }

    /* renamed from: q */
    public String m17305q() {
        if (this.f15607r) {
            return m17303o();
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f15605p == this.f15599j) {
            int currentItem = this.f15592c.getCurrentItem();
            int i11 = this.f15601l;
            if (currentItem + i11 == i11) {
                sb2.append(this.f15591b.getCurrentItem() + this.f15599j);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(this.f15592c.getCurrentItem() + this.f15601l);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(this.f15593d.getCurrentItem() + this.f15603n);
                sb2.append(" ");
                sb2.append(this.f15594e.getCurrentItem());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(this.f15595f.getCurrentItem());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(this.f15596g.getCurrentItem());
            } else {
                sb2.append(this.f15591b.getCurrentItem() + this.f15599j);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(this.f15592c.getCurrentItem() + this.f15601l);
                sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                sb2.append(this.f15593d.getCurrentItem() + 1);
                sb2.append(" ");
                sb2.append(this.f15594e.getCurrentItem());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(this.f15595f.getCurrentItem());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(this.f15596g.getCurrentItem());
            }
        } else {
            sb2.append(this.f15591b.getCurrentItem() + this.f15599j);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(this.f15592c.getCurrentItem() + 1);
            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            sb2.append(this.f15593d.getCurrentItem() + 1);
            sb2.append(" ");
            sb2.append(this.f15594e.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15595f.getCurrentItem());
            sb2.append(Constants.COLON_SEPARATOR);
            sb2.append(this.f15596g.getCurrentItem());
        }
        return sb2.toString();
    }

    /* renamed from: r */
    public View m17306r() {
        return this.f15590a;
    }

    /* renamed from: s */
    public void m17307s(boolean z11) {
        this.f15593d.m103461i(z11);
        this.f15592c.m103461i(z11);
        this.f15591b.m103461i(z11);
        this.f15594e.m103461i(z11);
        this.f15595f.m103461i(z11);
        this.f15596g.m103461i(z11);
    }

    /* renamed from: t */
    public boolean m17308t() {
        return this.f15607r;
    }

    /* renamed from: u */
    public void m17309u(boolean z11) {
        this.f15593d.setAlphaGradient(z11);
        this.f15592c.setAlphaGradient(z11);
        this.f15591b.setAlphaGradient(z11);
        this.f15594e.setAlphaGradient(z11);
        this.f15595f.setAlphaGradient(z11);
        this.f15596g.setAlphaGradient(z11);
    }

    /* renamed from: v */
    public final void m17310v(WheelView wheelView) {
        if (this.f15608s != null) {
            wheelView.setOnItemSelectedListener(new e());
        }
    }

    /* renamed from: w */
    public final void m17311w() {
        this.f15593d.setTextSize(this.f15606q);
        this.f15592c.setTextSize(this.f15606q);
        this.f15591b.setTextSize(this.f15606q);
        this.f15594e.setTextSize(this.f15606q);
        this.f15595f.setTextSize(this.f15606q);
        this.f15596g.setTextSize(this.f15606q);
    }

    /* renamed from: x */
    public void m17312x(boolean z11) {
        this.f15591b.setCyclic(z11);
        this.f15592c.setCyclic(z11);
        this.f15593d.setCyclic(z11);
        this.f15594e.setCyclic(z11);
        this.f15595f.setCyclic(z11);
        this.f15596g.setCyclic(z11);
    }

    /* renamed from: y */
    public void m17313y(int i11) {
        this.f15593d.setDividerColor(i11);
        this.f15592c.setDividerColor(i11);
        this.f15591b.setDividerColor(i11);
        this.f15594e.setDividerColor(i11);
        this.f15595f.setDividerColor(i11);
        this.f15596g.setDividerColor(i11);
    }

    /* renamed from: z */
    public void m17314z(WheelView.DividerType dividerType) {
        this.f15593d.setDividerType(dividerType);
        this.f15592c.setDividerType(dividerType);
        this.f15591b.setDividerType(dividerType);
        this.f15594e.setDividerType(dividerType);
        this.f15595f.setDividerType(dividerType);
        this.f15596g.setDividerType(dividerType);
    }

    public C5399e(View view, boolean[] zArr, int i11, int i12) {
        this.f15590a = view;
        this.f15598i = zArr;
        this.f15597h = i11;
        this.f15606q = i12;
    }
}
