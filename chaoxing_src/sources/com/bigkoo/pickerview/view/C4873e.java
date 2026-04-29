package com.bigkoo.pickerview.view;

import android.view.View;
import com.baidu.geofence.GeoFence;
import com.bigkoo.pickerview.C4868R;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.contrarywind.view.WheelView;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import p181d3.C5695a;
import p181d3.C5696b;
import p215g3.InterfaceC5893b;
import p225h3.C5979a;
import p225h3.C5980b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bigkoo.pickerview.view.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4873e {

    /* renamed from: t */
    public static DateFormat f13856t = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: u */
    public static final int f13857u = 1900;

    /* renamed from: v */
    public static final int f13858v = 2100;

    /* renamed from: w */
    public static final int f13859w = 1;

    /* renamed from: x */
    public static final int f13860x = 12;

    /* renamed from: y */
    public static final int f13861y = 1;

    /* renamed from: z */
    public static final int f13862z = 31;

    /* renamed from: a */
    public View f13863a;

    /* renamed from: b */
    public WheelView f13864b;

    /* renamed from: c */
    public WheelView f13865c;

    /* renamed from: d */
    public WheelView f13866d;

    /* renamed from: e */
    public WheelView f13867e;

    /* renamed from: f */
    public WheelView f13868f;

    /* renamed from: g */
    public WheelView f13869g;

    /* renamed from: h */
    public int f13870h;

    /* renamed from: i */
    public boolean[] f13871i;

    /* renamed from: p */
    public int f13878p;

    /* renamed from: q */
    public int f13879q;

    /* renamed from: s */
    public InterfaceC5893b f13881s;

    /* renamed from: j */
    public int f13872j = 1900;

    /* renamed from: k */
    public int f13873k = 2100;

    /* renamed from: l */
    public int f13874l = 1;

    /* renamed from: m */
    public int f13875m = 12;

    /* renamed from: n */
    public int f13876n = 1;

    /* renamed from: o */
    public int f13877o = 31;

    /* renamed from: r */
    public boolean f13880r = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$a */
    public class a implements bv.b {
        public a() {
        }

        /* renamed from: a */
        public void m14040a(int i9) {
            int iM20118n;
            int i10 = i9 + C4873e.this.f13872j;
            C4873e.this.f13865c.setAdapter(new C5695a(C5979a.m20113i(i10)));
            if (C5979a.m20117m(i10) == 0 || C4873e.this.f13865c.getCurrentItem() <= C5979a.m20117m(i10) - 1) {
                C4873e.this.f13865c.setCurrentItem(C4873e.this.f13865c.getCurrentItem());
            } else {
                C4873e.this.f13865c.setCurrentItem(C4873e.this.f13865c.getCurrentItem() + 1);
            }
            int currentItem = C4873e.this.f13866d.getCurrentItem();
            if (C5979a.m20117m(i10) == 0 || C4873e.this.f13865c.getCurrentItem() <= C5979a.m20117m(i10) - 1) {
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20118n(i10, C4873e.this.f13865c.getCurrentItem() + 1))));
                iM20118n = C5979a.m20118n(i10, C4873e.this.f13865c.getCurrentItem() + 1);
            } else if (C4873e.this.f13865c.getCurrentItem() == C5979a.m20117m(i10) + 1) {
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20116l(i10))));
                iM20118n = C5979a.m20116l(i10);
            } else {
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20118n(i10, C4873e.this.f13865c.getCurrentItem()))));
                iM20118n = C5979a.m20118n(i10, C4873e.this.f13865c.getCurrentItem());
            }
            int i11 = iM20118n - 1;
            if (currentItem > i11) {
                C4873e.this.f13866d.setCurrentItem(i11);
            }
            if (C4873e.this.f13881s != null) {
                C4873e.this.f13881s.mo13959a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$b */
    public class b implements bv.b {
        public b() {
        }

        /* renamed from: a */
        public void m14041a(int i9) {
            int iM20118n;
            int currentItem = C4873e.this.f13864b.getCurrentItem() + C4873e.this.f13872j;
            int currentItem2 = C4873e.this.f13866d.getCurrentItem();
            if (C5979a.m20117m(currentItem) == 0 || i9 <= C5979a.m20117m(currentItem) - 1) {
                int i10 = i9 + 1;
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20118n(currentItem, i10))));
                iM20118n = C5979a.m20118n(currentItem, i10);
            } else if (C4873e.this.f13865c.getCurrentItem() == C5979a.m20117m(currentItem) + 1) {
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20116l(currentItem))));
                iM20118n = C5979a.m20116l(currentItem);
            } else {
                C4873e.this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20118n(currentItem, i9))));
                iM20118n = C5979a.m20118n(currentItem, i9);
            }
            int i11 = iM20118n - 1;
            if (currentItem2 > i11) {
                C4873e.this.f13866d.setCurrentItem(i11);
            }
            if (C4873e.this.f13881s != null) {
                C4873e.this.f13881s.mo13959a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$c */
    public class c implements bv.b {

        /* renamed from: a */
        public final /* synthetic */ List f13884a;

        /* renamed from: b */
        public final /* synthetic */ List f13885b;

        public c(List list, List list2) {
            this.f13884a = list;
            this.f13885b = list2;
        }

        /* renamed from: a */
        public void m14042a(int i9) {
            int i10 = i9 + C4873e.this.f13872j;
            C4873e.this.f13878p = i10;
            int currentItem = C4873e.this.f13865c.getCurrentItem();
            if (C4873e.this.f13872j == C4873e.this.f13873k) {
                C4873e.this.f13865c.setAdapter(new C5696b(C4873e.this.f13874l, C4873e.this.f13875m));
                if (currentItem > C4873e.this.f13865c.getAdapter().a() - 1) {
                    currentItem = C4873e.this.f13865c.getAdapter().a() - 1;
                    C4873e.this.f13865c.setCurrentItem(currentItem);
                }
                int i11 = currentItem + C4873e.this.f13874l;
                if (C4873e.this.f13874l == C4873e.this.f13875m) {
                    C4873e c4873e = C4873e.this;
                    c4873e.m14020J(i10, i11, c4873e.f13876n, C4873e.this.f13877o, this.f13884a, this.f13885b);
                } else if (i11 == C4873e.this.f13874l) {
                    C4873e c4873e2 = C4873e.this;
                    c4873e2.m14020J(i10, i11, c4873e2.f13876n, 31, this.f13884a, this.f13885b);
                } else if (i11 == C4873e.this.f13875m) {
                    C4873e c4873e3 = C4873e.this;
                    c4873e3.m14020J(i10, i11, 1, c4873e3.f13877o, this.f13884a, this.f13885b);
                } else {
                    C4873e.this.m14020J(i10, i11, 1, 31, this.f13884a, this.f13885b);
                }
            } else if (i10 == C4873e.this.f13872j) {
                C4873e.this.f13865c.setAdapter(new C5696b(C4873e.this.f13874l, 12));
                if (currentItem > C4873e.this.f13865c.getAdapter().a() - 1) {
                    currentItem = C4873e.this.f13865c.getAdapter().a() - 1;
                    C4873e.this.f13865c.setCurrentItem(currentItem);
                }
                int i12 = currentItem + C4873e.this.f13874l;
                if (i12 == C4873e.this.f13874l) {
                    C4873e c4873e4 = C4873e.this;
                    c4873e4.m14020J(i10, i12, c4873e4.f13876n, 31, this.f13884a, this.f13885b);
                } else {
                    C4873e.this.m14020J(i10, i12, 1, 31, this.f13884a, this.f13885b);
                }
            } else if (i10 == C4873e.this.f13873k) {
                C4873e.this.f13865c.setAdapter(new C5696b(1, C4873e.this.f13875m));
                if (currentItem > C4873e.this.f13865c.getAdapter().a() - 1) {
                    currentItem = C4873e.this.f13865c.getAdapter().a() - 1;
                    C4873e.this.f13865c.setCurrentItem(currentItem);
                }
                int i13 = 1 + currentItem;
                if (i13 == C4873e.this.f13875m) {
                    C4873e c4873e5 = C4873e.this;
                    c4873e5.m14020J(i10, i13, 1, c4873e5.f13877o, this.f13884a, this.f13885b);
                } else {
                    C4873e.this.m14020J(i10, i13, 1, 31, this.f13884a, this.f13885b);
                }
            } else {
                C4873e.this.f13865c.setAdapter(new C5696b(1, 12));
                C4873e c4873e6 = C4873e.this;
                c4873e6.m14020J(i10, 1 + c4873e6.f13865c.getCurrentItem(), 1, 31, this.f13884a, this.f13885b);
            }
            if (C4873e.this.f13881s != null) {
                C4873e.this.f13881s.mo13959a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$d */
    public class d implements bv.b {

        /* renamed from: a */
        public final /* synthetic */ List f13887a;

        /* renamed from: b */
        public final /* synthetic */ List f13888b;

        public d(List list, List list2) {
            this.f13887a = list;
            this.f13888b = list2;
        }

        /* renamed from: a */
        public void m14043a(int i9) {
            int i10 = i9 + 1;
            if (C4873e.this.f13872j == C4873e.this.f13873k) {
                int i11 = (i10 + C4873e.this.f13874l) - 1;
                if (C4873e.this.f13874l == C4873e.this.f13875m) {
                    C4873e c4873e = C4873e.this;
                    c4873e.m14020J(c4873e.f13878p, i11, C4873e.this.f13876n, C4873e.this.f13877o, this.f13887a, this.f13888b);
                } else if (C4873e.this.f13874l == i11) {
                    C4873e c4873e2 = C4873e.this;
                    c4873e2.m14020J(c4873e2.f13878p, i11, C4873e.this.f13876n, 31, this.f13887a, this.f13888b);
                } else if (C4873e.this.f13875m == i11) {
                    C4873e c4873e3 = C4873e.this;
                    c4873e3.m14020J(c4873e3.f13878p, i11, 1, C4873e.this.f13877o, this.f13887a, this.f13888b);
                } else {
                    C4873e c4873e4 = C4873e.this;
                    c4873e4.m14020J(c4873e4.f13878p, i11, 1, 31, this.f13887a, this.f13888b);
                }
            } else if (C4873e.this.f13878p == C4873e.this.f13872j) {
                int i12 = (i10 + C4873e.this.f13874l) - 1;
                if (i12 == C4873e.this.f13874l) {
                    C4873e c4873e5 = C4873e.this;
                    c4873e5.m14020J(c4873e5.f13878p, i12, C4873e.this.f13876n, 31, this.f13887a, this.f13888b);
                } else {
                    C4873e c4873e6 = C4873e.this;
                    c4873e6.m14020J(c4873e6.f13878p, i12, 1, 31, this.f13887a, this.f13888b);
                }
            } else if (C4873e.this.f13878p != C4873e.this.f13873k) {
                C4873e c4873e7 = C4873e.this;
                c4873e7.m14020J(c4873e7.f13878p, i10, 1, 31, this.f13887a, this.f13888b);
            } else if (i10 == C4873e.this.f13875m) {
                C4873e c4873e8 = C4873e.this;
                c4873e8.m14020J(c4873e8.f13878p, C4873e.this.f13865c.getCurrentItem() + 1, 1, C4873e.this.f13877o, this.f13887a, this.f13888b);
            } else {
                C4873e c4873e9 = C4873e.this;
                c4873e9.m14020J(c4873e9.f13878p, C4873e.this.f13865c.getCurrentItem() + 1, 1, 31, this.f13887a, this.f13888b);
            }
            if (C4873e.this.f13881s != null) {
                C4873e.this.f13881s.mo13959a();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bigkoo.pickerview.view.e$e */
    public class e implements bv.b {
        public e() {
        }

        /* renamed from: a */
        public void m14044a(int i9) {
            C4873e.this.f13881s.mo13959a();
        }
    }

    /* renamed from: G */
    public void m14017G(int i9, int i10, int i11) {
        m14018H(i9, i10, i11, 0, 0, 0);
    }

    /* renamed from: I */
    public void m14019I(Calendar calendar, Calendar calendar2) {
        if (calendar == null && calendar2 != null) {
            int i9 = calendar2.get(1);
            int i10 = calendar2.get(2) + 1;
            int i11 = calendar2.get(5);
            int i12 = this.f13872j;
            if (i9 > i12) {
                this.f13873k = i9;
                this.f13875m = i10;
                this.f13877o = i11;
                return;
            } else {
                if (i9 == i12) {
                    int i13 = this.f13874l;
                    if (i10 > i13) {
                        this.f13873k = i9;
                        this.f13875m = i10;
                        this.f13877o = i11;
                        return;
                    } else {
                        if (i10 != i13 || i11 <= this.f13876n) {
                            return;
                        }
                        this.f13873k = i9;
                        this.f13875m = i10;
                        this.f13877o = i11;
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
            this.f13872j = calendar.get(1);
            this.f13873k = calendar2.get(1);
            this.f13874l = calendar.get(2) + 1;
            this.f13875m = calendar2.get(2) + 1;
            this.f13876n = calendar.get(5);
            this.f13877o = calendar2.get(5);
            return;
        }
        int i14 = calendar.get(1);
        int i15 = calendar.get(2) + 1;
        int i16 = calendar.get(5);
        int i17 = this.f13873k;
        if (i14 < i17) {
            this.f13874l = i15;
            this.f13876n = i16;
            this.f13872j = i14;
        } else if (i14 == i17) {
            int i18 = this.f13875m;
            if (i15 < i18) {
                this.f13874l = i15;
                this.f13876n = i16;
                this.f13872j = i14;
            } else {
                if (i15 != i18 || i16 >= this.f13877o) {
                    return;
                }
                this.f13874l = i15;
                this.f13876n = i16;
                this.f13872j = i14;
            }
        }
    }

    /* renamed from: A */
    public void m14011A(int i9) {
        this.f13873k = i9;
    }

    /* renamed from: B */
    public void m14012B(int i9) {
        this.f13866d.setItemsVisibleCount(i9);
        this.f13865c.setItemsVisibleCount(i9);
        this.f13864b.setItemsVisibleCount(i9);
        this.f13867e.setItemsVisibleCount(i9);
        this.f13868f.setItemsVisibleCount(i9);
        this.f13869g.setItemsVisibleCount(i9);
    }

    /* renamed from: C */
    public void m14013C(String str, String str2, String str3, String str4, String str5, String str6) {
        if (this.f13880r) {
            return;
        }
        if (str != null) {
            this.f13864b.setLabel(str);
        } else {
            this.f13864b.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_year));
        }
        if (str2 != null) {
            this.f13865c.setLabel(str2);
        } else {
            this.f13865c.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_month));
        }
        if (str3 != null) {
            this.f13866d.setLabel(str3);
        } else {
            this.f13866d.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_day));
        }
        if (str4 != null) {
            this.f13867e.setLabel(str4);
        } else {
            this.f13867e.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_hours));
        }
        if (str5 != null) {
            this.f13868f.setLabel(str5);
        } else {
            this.f13868f.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_minutes));
        }
        if (str6 != null) {
            this.f13869g.setLabel(str6);
        } else {
            this.f13869g.setLabel(this.f13863a.getContext().getString(C4868R.string.pickerview_seconds));
        }
    }

    /* renamed from: D */
    public void m14014D(float f10) {
        this.f13866d.setLineSpacingMultiplier(f10);
        this.f13865c.setLineSpacingMultiplier(f10);
        this.f13864b.setLineSpacingMultiplier(f10);
        this.f13867e.setLineSpacingMultiplier(f10);
        this.f13868f.setLineSpacingMultiplier(f10);
        this.f13869g.setLineSpacingMultiplier(f10);
    }

    /* renamed from: E */
    public final void m14015E(int i9, int i10, int i11, boolean z9, int i12, int i13, int i14) {
        WheelView wheelViewFindViewById = this.f13863a.findViewById(C4868R.id.year);
        this.f13864b = wheelViewFindViewById;
        wheelViewFindViewById.setAdapter(new C5695a(C5979a.m20114j(this.f13872j, this.f13873k)));
        this.f13864b.setLabel("");
        this.f13864b.setCurrentItem(i9 - this.f13872j);
        this.f13864b.setGravity(this.f13870h);
        WheelView wheelViewFindViewById2 = this.f13863a.findViewById(C4868R.id.month);
        this.f13865c = wheelViewFindViewById2;
        wheelViewFindViewById2.setAdapter(new C5695a(C5979a.m20113i(i9)));
        this.f13865c.setLabel("");
        int iM20117m = C5979a.m20117m(i9);
        if (iM20117m == 0 || (i10 <= iM20117m - 1 && !z9)) {
            this.f13865c.setCurrentItem(i10);
        } else {
            this.f13865c.setCurrentItem(i10 + 1);
        }
        this.f13865c.setGravity(this.f13870h);
        this.f13866d = this.f13863a.findViewById(C4868R.id.day);
        if (C5979a.m20117m(i9) == 0) {
            this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20118n(i9, i10))));
        } else {
            this.f13866d.setAdapter(new C5695a(C5979a.m20111g(C5979a.m20116l(i9))));
        }
        this.f13866d.setLabel("");
        this.f13866d.setCurrentItem(i11 - 1);
        this.f13866d.setGravity(this.f13870h);
        WheelView wheelViewFindViewById3 = this.f13863a.findViewById(C4868R.id.hour);
        this.f13867e = wheelViewFindViewById3;
        wheelViewFindViewById3.setAdapter(new C5696b(0, 23));
        this.f13867e.setCurrentItem(i12);
        this.f13867e.setGravity(this.f13870h);
        WheelView wheelViewFindViewById4 = this.f13863a.findViewById(C4868R.id.min);
        this.f13868f = wheelViewFindViewById4;
        wheelViewFindViewById4.setAdapter(new C5696b(0, 59));
        this.f13868f.setCurrentItem(i13);
        this.f13868f.setGravity(this.f13870h);
        WheelView wheelViewFindViewById5 = this.f13863a.findViewById(C4868R.id.second);
        this.f13869g = wheelViewFindViewById5;
        wheelViewFindViewById5.setAdapter(new C5696b(0, 59));
        this.f13869g.setCurrentItem(i13);
        this.f13869g.setGravity(this.f13870h);
        this.f13864b.setOnItemSelectedListener(new a());
        this.f13865c.setOnItemSelectedListener(new b());
        m14035v(this.f13866d);
        m14035v(this.f13867e);
        m14035v(this.f13868f);
        m14035v(this.f13869g);
        boolean[] zArr = this.f13871i;
        if (zArr.length != 6) {
            throw new RuntimeException("type[] length is not 6");
        }
        this.f13864b.setVisibility(zArr[0] ? 0 : 8);
        this.f13865c.setVisibility(this.f13871i[1] ? 0 : 8);
        this.f13866d.setVisibility(this.f13871i[2] ? 0 : 8);
        this.f13867e.setVisibility(this.f13871i[3] ? 0 : 8);
        this.f13868f.setVisibility(this.f13871i[4] ? 0 : 8);
        this.f13869g.setVisibility(this.f13871i[5] ? 0 : 8);
        m14036w();
    }

    /* renamed from: F */
    public void m14016F(boolean z9) {
        this.f13880r = z9;
    }

    /* renamed from: H */
    public void m14018H(int i9, int i10, int i11, int i12, int i13, int i14) {
        if (!this.f13880r) {
            m14022L(i9, i10, i11, i12, i13, i14);
        } else {
            int[] iArrM20128i = C5980b.m20128i(i9, i10 + 1, i11);
            m14015E(iArrM20128i[0], iArrM20128i[1] - 1, iArrM20128i[2], iArrM20128i[3] == 1, i12, i13, i14);
        }
    }

    /* renamed from: J */
    public final void m14020J(int i9, int i10, int i11, int i12, List<String> list, List<String> list2) {
        int currentItem = this.f13866d.getCurrentItem();
        if (list.contains(String.valueOf(i10))) {
            if (i12 > 31) {
                i12 = 31;
            }
            this.f13866d.setAdapter(new C5696b(i11, i12));
        } else if (list2.contains(String.valueOf(i10))) {
            if (i12 > 30) {
                i12 = 30;
            }
            this.f13866d.setAdapter(new C5696b(i11, i12));
        } else if ((i9 % 4 != 0 || i9 % 100 == 0) && i9 % 400 != 0) {
            if (i12 > 28) {
                i12 = 28;
            }
            this.f13866d.setAdapter(new C5696b(i11, i12));
        } else {
            if (i12 > 29) {
                i12 = 29;
            }
            this.f13866d.setAdapter(new C5696b(i11, i12));
        }
        if (currentItem > this.f13866d.getAdapter().a() - 1) {
            this.f13866d.setCurrentItem(this.f13866d.getAdapter().a() - 1);
        }
    }

    /* renamed from: K */
    public void m14021K(InterfaceC5893b interfaceC5893b) {
        this.f13881s = interfaceC5893b;
    }

    /* renamed from: L */
    public final void m14022L(int i9, int i10, int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        String[] strArr = {"1", "3", GeoFence.BUNDLE_KEY_FENCE, "7", "8", "10", AiChannelData.channel_text_to_image};
        String[] strArr2 = {GeoFence.BUNDLE_KEY_LOCERRORCODE, AiChannelData.channel_writing, AiChannelData.channel_translation, "11"};
        List listAsList = Arrays.asList(strArr);
        List listAsList2 = Arrays.asList(strArr2);
        this.f13878p = i9;
        WheelView wheelViewFindViewById = this.f13863a.findViewById(C4868R.id.year);
        this.f13864b = wheelViewFindViewById;
        wheelViewFindViewById.setAdapter(new C5696b(this.f13872j, this.f13873k));
        this.f13864b.setCurrentItem(i9 - this.f13872j);
        this.f13864b.setGravity(this.f13870h);
        WheelView wheelViewFindViewById2 = this.f13863a.findViewById(C4868R.id.month);
        this.f13865c = wheelViewFindViewById2;
        int i17 = this.f13872j;
        int i18 = this.f13873k;
        if (i17 == i18) {
            wheelViewFindViewById2.setAdapter(new C5696b(this.f13874l, this.f13875m));
            this.f13865c.setCurrentItem((i10 + 1) - this.f13874l);
        } else if (i9 == i17) {
            wheelViewFindViewById2.setAdapter(new C5696b(this.f13874l, 12));
            this.f13865c.setCurrentItem((i10 + 1) - this.f13874l);
        } else if (i9 == i18) {
            wheelViewFindViewById2.setAdapter(new C5696b(1, this.f13875m));
            this.f13865c.setCurrentItem(i10);
        } else {
            wheelViewFindViewById2.setAdapter(new C5696b(1, 12));
            this.f13865c.setCurrentItem(i10);
        }
        this.f13865c.setGravity(this.f13870h);
        this.f13866d = this.f13863a.findViewById(C4868R.id.day);
        boolean z9 = (i9 % 4 == 0 && i9 % 100 != 0) || i9 % 400 == 0;
        int i19 = this.f13872j;
        int i20 = this.f13873k;
        if (i19 == i20 && this.f13874l == this.f13875m) {
            int i21 = i10 + 1;
            if (listAsList.contains(String.valueOf(i21))) {
                if (this.f13877o > 31) {
                    this.f13877o = 31;
                }
                this.f13866d.setAdapter(new C5696b(this.f13876n, this.f13877o));
            } else if (listAsList2.contains(String.valueOf(i21))) {
                if (this.f13877o > 30) {
                    this.f13877o = 30;
                }
                this.f13866d.setAdapter(new C5696b(this.f13876n, this.f13877o));
            } else if (z9) {
                if (this.f13877o > 29) {
                    this.f13877o = 29;
                }
                this.f13866d.setAdapter(new C5696b(this.f13876n, this.f13877o));
            } else {
                if (this.f13877o > 28) {
                    this.f13877o = 28;
                }
                this.f13866d.setAdapter(new C5696b(this.f13876n, this.f13877o));
            }
            this.f13866d.setCurrentItem(i11 - this.f13876n);
        } else if (i9 == i19 && (i16 = i10 + 1) == this.f13874l) {
            if (listAsList.contains(String.valueOf(i16))) {
                this.f13866d.setAdapter(new C5696b(this.f13876n, 31));
            } else if (listAsList2.contains(String.valueOf(i16))) {
                this.f13866d.setAdapter(new C5696b(this.f13876n, 30));
            } else {
                this.f13866d.setAdapter(new C5696b(this.f13876n, z9 ? 29 : 28));
            }
            this.f13866d.setCurrentItem(i11 - this.f13876n);
        } else if (i9 == i20 && (i15 = i10 + 1) == this.f13875m) {
            if (listAsList.contains(String.valueOf(i15))) {
                if (this.f13877o > 31) {
                    this.f13877o = 31;
                }
                this.f13866d.setAdapter(new C5696b(1, this.f13877o));
            } else if (listAsList2.contains(String.valueOf(i15))) {
                if (this.f13877o > 30) {
                    this.f13877o = 30;
                }
                this.f13866d.setAdapter(new C5696b(1, this.f13877o));
            } else if (z9) {
                if (this.f13877o > 29) {
                    this.f13877o = 29;
                }
                this.f13866d.setAdapter(new C5696b(1, this.f13877o));
            } else {
                if (this.f13877o > 28) {
                    this.f13877o = 28;
                }
                this.f13866d.setAdapter(new C5696b(1, this.f13877o));
            }
            this.f13866d.setCurrentItem(i11 - 1);
        } else {
            int i22 = i10 + 1;
            if (listAsList.contains(String.valueOf(i22))) {
                this.f13866d.setAdapter(new C5696b(1, 31));
            } else if (listAsList2.contains(String.valueOf(i22))) {
                this.f13866d.setAdapter(new C5696b(1, 30));
            } else {
                this.f13866d.setAdapter(new C5696b(this.f13876n, z9 ? 29 : 28));
            }
            this.f13866d.setCurrentItem(i11 - 1);
        }
        this.f13866d.setGravity(this.f13870h);
        WheelView wheelViewFindViewById3 = this.f13863a.findViewById(C4868R.id.hour);
        this.f13867e = wheelViewFindViewById3;
        wheelViewFindViewById3.setAdapter(new C5696b(0, 23));
        this.f13867e.setCurrentItem(i12);
        this.f13867e.setGravity(this.f13870h);
        WheelView wheelViewFindViewById4 = this.f13863a.findViewById(C4868R.id.min);
        this.f13868f = wheelViewFindViewById4;
        wheelViewFindViewById4.setAdapter(new C5696b(0, 59));
        this.f13868f.setCurrentItem(i13);
        this.f13868f.setGravity(this.f13870h);
        WheelView wheelViewFindViewById5 = this.f13863a.findViewById(C4868R.id.second);
        this.f13869g = wheelViewFindViewById5;
        wheelViewFindViewById5.setAdapter(new C5696b(0, 59));
        this.f13869g.setCurrentItem(i14);
        this.f13869g.setGravity(this.f13870h);
        this.f13864b.setOnItemSelectedListener(new c(listAsList, listAsList2));
        this.f13865c.setOnItemSelectedListener(new d(listAsList, listAsList2));
        m14035v(this.f13866d);
        m14035v(this.f13867e);
        m14035v(this.f13868f);
        m14035v(this.f13869g);
        boolean[] zArr = this.f13871i;
        if (zArr.length != 6) {
            throw new IllegalArgumentException("type[] length is not 6");
        }
        this.f13864b.setVisibility(zArr[0] ? 0 : 8);
        this.f13865c.setVisibility(this.f13871i[1] ? 0 : 8);
        this.f13866d.setVisibility(this.f13871i[2] ? 0 : 8);
        this.f13867e.setVisibility(this.f13871i[3] ? 0 : 8);
        this.f13868f.setVisibility(this.f13871i[4] ? 0 : 8);
        this.f13869g.setVisibility(this.f13871i[5] ? 0 : 8);
        m14036w();
    }

    /* renamed from: M */
    public void m14023M(int i9) {
        this.f13872j = i9;
    }

    /* renamed from: N */
    public void m14024N(int i9) {
        this.f13866d.setTextColorCenter(i9);
        this.f13865c.setTextColorCenter(i9);
        this.f13864b.setTextColorCenter(i9);
        this.f13867e.setTextColorCenter(i9);
        this.f13868f.setTextColorCenter(i9);
        this.f13869g.setTextColorCenter(i9);
    }

    /* renamed from: O */
    public void m14025O(int i9) {
        this.f13866d.setTextColorOut(i9);
        this.f13865c.setTextColorOut(i9);
        this.f13864b.setTextColorOut(i9);
        this.f13867e.setTextColorOut(i9);
        this.f13868f.setTextColorOut(i9);
        this.f13869g.setTextColorOut(i9);
    }

    /* renamed from: P */
    public void m14026P(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f13864b.setTextXOffset(i9);
        this.f13865c.setTextXOffset(i10);
        this.f13866d.setTextXOffset(i11);
        this.f13867e.setTextXOffset(i12);
        this.f13868f.setTextXOffset(i13);
        this.f13869g.setTextXOffset(i14);
    }

    /* renamed from: n */
    public int m14027n() {
        return this.f13873k;
    }

    /* renamed from: o */
    public final String m14028o() {
        int currentItem;
        boolean z9;
        StringBuilder sb = new StringBuilder();
        int currentItem2 = this.f13864b.getCurrentItem() + this.f13872j;
        if (C5979a.m20117m(currentItem2) == 0 || (this.f13865c.getCurrentItem() + 1) - C5979a.m20117m(currentItem2) <= 0) {
            int currentItem3 = this.f13865c.getCurrentItem();
            currentItem = currentItem3 + 1;
            z9 = false;
            int[] iArrM20126g = C5980b.m20126g(currentItem2, currentItem, this.f13866d.getCurrentItem() + 1, z9);
            sb.append(iArrM20126g[0]);
            sb.append("-");
            sb.append(iArrM20126g[1]);
            sb.append("-");
            sb.append(iArrM20126g[2]);
            sb.append(" ");
            sb.append(this.f13867e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13868f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13869g.getCurrentItem());
            return sb.toString();
        }
        if ((this.f13865c.getCurrentItem() + 1) - C5979a.m20117m(currentItem2) == 1) {
            currentItem = this.f13865c.getCurrentItem();
            z9 = true;
            int[] iArrM20126g2 = C5980b.m20126g(currentItem2, currentItem, this.f13866d.getCurrentItem() + 1, z9);
            sb.append(iArrM20126g2[0]);
            sb.append("-");
            sb.append(iArrM20126g2[1]);
            sb.append("-");
            sb.append(iArrM20126g2[2]);
            sb.append(" ");
            sb.append(this.f13867e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13868f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13869g.getCurrentItem());
            return sb.toString();
        }
        currentItem = this.f13865c.getCurrentItem();
        z9 = false;
        int[] iArrM20126g22 = C5980b.m20126g(currentItem2, currentItem, this.f13866d.getCurrentItem() + 1, z9);
        sb.append(iArrM20126g22[0]);
        sb.append("-");
        sb.append(iArrM20126g22[1]);
        sb.append("-");
        sb.append(iArrM20126g22[2]);
        sb.append(" ");
        sb.append(this.f13867e.getCurrentItem());
        sb.append(":");
        sb.append(this.f13868f.getCurrentItem());
        sb.append(":");
        sb.append(this.f13869g.getCurrentItem());
        return sb.toString();
    }

    /* renamed from: p */
    public int m14029p() {
        return this.f13872j;
    }

    /* renamed from: q */
    public String m14030q() {
        if (this.f13880r) {
            return m14028o();
        }
        StringBuilder sb = new StringBuilder();
        if (this.f13878p == this.f13872j) {
            int currentItem = this.f13865c.getCurrentItem();
            int i9 = this.f13874l;
            if (currentItem + i9 == i9) {
                sb.append(this.f13864b.getCurrentItem() + this.f13872j);
                sb.append("-");
                sb.append(this.f13865c.getCurrentItem() + this.f13874l);
                sb.append("-");
                sb.append(this.f13866d.getCurrentItem() + this.f13876n);
                sb.append(" ");
                sb.append(this.f13867e.getCurrentItem());
                sb.append(":");
                sb.append(this.f13868f.getCurrentItem());
                sb.append(":");
                sb.append(this.f13869g.getCurrentItem());
            } else {
                sb.append(this.f13864b.getCurrentItem() + this.f13872j);
                sb.append("-");
                sb.append(this.f13865c.getCurrentItem() + this.f13874l);
                sb.append("-");
                sb.append(this.f13866d.getCurrentItem() + 1);
                sb.append(" ");
                sb.append(this.f13867e.getCurrentItem());
                sb.append(":");
                sb.append(this.f13868f.getCurrentItem());
                sb.append(":");
                sb.append(this.f13869g.getCurrentItem());
            }
        } else {
            sb.append(this.f13864b.getCurrentItem() + this.f13872j);
            sb.append("-");
            sb.append(this.f13865c.getCurrentItem() + 1);
            sb.append("-");
            sb.append(this.f13866d.getCurrentItem() + 1);
            sb.append(" ");
            sb.append(this.f13867e.getCurrentItem());
            sb.append(":");
            sb.append(this.f13868f.getCurrentItem());
            sb.append(":");
            sb.append(this.f13869g.getCurrentItem());
        }
        return sb.toString();
    }

    /* renamed from: r */
    public View m14031r() {
        return this.f13863a;
    }

    /* renamed from: s */
    public void m14032s(boolean z9) {
        this.f13866d.i(z9);
        this.f13865c.i(z9);
        this.f13864b.i(z9);
        this.f13867e.i(z9);
        this.f13868f.i(z9);
        this.f13869g.i(z9);
    }

    /* renamed from: t */
    public boolean m14033t() {
        return this.f13880r;
    }

    /* renamed from: u */
    public void m14034u(boolean z9) {
        this.f13866d.setAlphaGradient(z9);
        this.f13865c.setAlphaGradient(z9);
        this.f13864b.setAlphaGradient(z9);
        this.f13867e.setAlphaGradient(z9);
        this.f13868f.setAlphaGradient(z9);
        this.f13869g.setAlphaGradient(z9);
    }

    /* renamed from: v */
    public final void m14035v(WheelView wheelView) {
        if (this.f13881s != null) {
            wheelView.setOnItemSelectedListener(new e());
        }
    }

    /* renamed from: w */
    public final void m14036w() {
        this.f13866d.setTextSize(this.f13879q);
        this.f13865c.setTextSize(this.f13879q);
        this.f13864b.setTextSize(this.f13879q);
        this.f13867e.setTextSize(this.f13879q);
        this.f13868f.setTextSize(this.f13879q);
        this.f13869g.setTextSize(this.f13879q);
    }

    /* renamed from: x */
    public void m14037x(boolean z9) {
        this.f13864b.setCyclic(z9);
        this.f13865c.setCyclic(z9);
        this.f13866d.setCyclic(z9);
        this.f13867e.setCyclic(z9);
        this.f13868f.setCyclic(z9);
        this.f13869g.setCyclic(z9);
    }

    /* renamed from: y */
    public void m14038y(int i9) {
        this.f13866d.setDividerColor(i9);
        this.f13865c.setDividerColor(i9);
        this.f13864b.setDividerColor(i9);
        this.f13867e.setDividerColor(i9);
        this.f13868f.setDividerColor(i9);
        this.f13869g.setDividerColor(i9);
    }

    /* renamed from: z */
    public void m14039z(WheelView.DividerType dividerType) {
        this.f13866d.setDividerType(dividerType);
        this.f13865c.setDividerType(dividerType);
        this.f13864b.setDividerType(dividerType);
        this.f13867e.setDividerType(dividerType);
        this.f13868f.setDividerType(dividerType);
        this.f13869g.setDividerType(dividerType);
    }

    public C4873e(View view, boolean[] zArr, int i9, int i10) {
        this.f13863a = view;
        this.f13871i = zArr;
        this.f13870h = i9;
        this.f13879q = i10;
    }
}
