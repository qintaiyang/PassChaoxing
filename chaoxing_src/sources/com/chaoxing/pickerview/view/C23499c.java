package com.chaoxing.pickerview.view;

import android.view.View;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.lib.WheelView;
import com.fanzhou.C25727R;
import com.xiaomi.mipush.sdk.Constants;
import iq.C34950b;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Calendar;
import java.util.List;
import p691jq.InterfaceC35181c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.pickerview.view.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23499c {

    /* renamed from: A */
    public static final int f87223A = 1;

    /* renamed from: B */
    public static final int f87224B = 12;

    /* renamed from: C */
    public static final int f87225C = 1;

    /* renamed from: D */
    public static final int f87226D = 31;

    /* renamed from: x */
    public static DateFormat f87227x = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");

    /* renamed from: y */
    public static final int f87228y = 1900;

    /* renamed from: z */
    public static final int f87229z = 2100;

    /* renamed from: a */
    public View f87230a;

    /* renamed from: b */
    public WheelView f87231b;

    /* renamed from: c */
    public WheelView f87232c;

    /* renamed from: d */
    public WheelView f87233d;

    /* renamed from: e */
    public WheelView f87234e;

    /* renamed from: f */
    public WheelView f87235f;

    /* renamed from: g */
    public WheelView f87236g;

    /* renamed from: h */
    public int f87237h;

    /* renamed from: i */
    public TimePickerView.Type f87238i;

    /* renamed from: j */
    public int f87239j;

    /* renamed from: k */
    public int f87240k;

    /* renamed from: l */
    public int f87241l;

    /* renamed from: m */
    public int f87242m;

    /* renamed from: n */
    public int f87243n;

    /* renamed from: o */
    public int f87244o;

    /* renamed from: p */
    public int f87245p;

    /* renamed from: q */
    public int f87246q;

    /* renamed from: r */
    public int f87247r;

    /* renamed from: s */
    public int f87248s;

    /* renamed from: t */
    public int f87249t;

    /* renamed from: u */
    public float f87250u;

    /* renamed from: v */
    public WheelView.DividerType f87251v;

    /* renamed from: w */
    public e f87252w;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.c$a */
    public class a implements InterfaceC35181c {

        /* renamed from: a */
        public final /* synthetic */ List f87253a;

        /* renamed from: b */
        public final /* synthetic */ List f87254b;

        public a(final List val$list_big, final List val$list_little) {
            this.f87253a = val$list_big;
            this.f87254b = val$list_little;
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            int i11 = index + C23499c.this.f87239j;
            C23499c.this.f87245p = i11;
            if (C23499c.this.f87252w != null) {
                C23499c.this.f87252w.mo56617b(i11);
            }
            int currentItem = C23499c.this.f87232c.getCurrentItem();
            if (C23499c.this.f87239j == C23499c.this.f87240k) {
                C23499c.this.f87232c.setAdapter(new C34950b(C23499c.this.f87241l, C23499c.this.f87242m));
                if (currentItem > C23499c.this.f87232c.getAdapter().mo138817a() - 1) {
                    currentItem = C23499c.this.f87232c.getAdapter().mo138817a() - 1;
                    C23499c.this.f87232c.setCurrentItem(currentItem);
                }
                int i12 = currentItem + C23499c.this.f87241l;
                if (C23499c.this.f87241l == C23499c.this.f87242m) {
                    C23499c c23499c = C23499c.this;
                    c23499c.m94491F(i11, i12, c23499c.f87243n, C23499c.this.f87244o, this.f87253a, this.f87254b);
                    return;
                } else if (i12 != C23499c.this.f87241l) {
                    C23499c.this.m94491F(i11, i12, 1, 31, this.f87253a, this.f87254b);
                    return;
                } else {
                    C23499c c23499c2 = C23499c.this;
                    c23499c2.m94491F(i11, i12, c23499c2.f87243n, 31, this.f87253a, this.f87254b);
                    return;
                }
            }
            if (i11 == C23499c.this.f87239j) {
                C23499c.this.f87232c.setAdapter(new C34950b(C23499c.this.f87241l, 12));
                if (currentItem > C23499c.this.f87232c.getAdapter().mo138817a() - 1) {
                    currentItem = C23499c.this.f87232c.getAdapter().mo138817a() - 1;
                    C23499c.this.f87232c.setCurrentItem(currentItem);
                }
                int i13 = currentItem + C23499c.this.f87241l;
                if (i13 != C23499c.this.f87241l) {
                    C23499c.this.m94491F(i11, i13, 1, 31, this.f87253a, this.f87254b);
                    return;
                } else {
                    C23499c c23499c3 = C23499c.this;
                    c23499c3.m94491F(i11, i13, c23499c3.f87243n, 31, this.f87253a, this.f87254b);
                    return;
                }
            }
            if (i11 != C23499c.this.f87240k) {
                C23499c.this.f87232c.setAdapter(new C34950b(1, 12));
                C23499c c23499c4 = C23499c.this;
                c23499c4.m94491F(i11, 1 + c23499c4.f87232c.getCurrentItem(), 1, 31, this.f87253a, this.f87254b);
                return;
            }
            C23499c.this.f87232c.setAdapter(new C34950b(1, C23499c.this.f87242m));
            if (currentItem > C23499c.this.f87232c.getAdapter().mo138817a() - 1) {
                currentItem = C23499c.this.f87232c.getAdapter().mo138817a() - 1;
                C23499c.this.f87232c.setCurrentItem(currentItem);
            }
            int i14 = 1 + currentItem;
            if (i14 != C23499c.this.f87242m) {
                C23499c.this.m94491F(i11, i14, 1, 31, this.f87253a, this.f87254b);
            } else {
                C23499c c23499c5 = C23499c.this;
                c23499c5.m94491F(i11, i14, 1, c23499c5.f87244o, this.f87253a, this.f87254b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.c$b */
    public class b implements InterfaceC35181c {

        /* renamed from: a */
        public final /* synthetic */ List f87256a;

        /* renamed from: b */
        public final /* synthetic */ List f87257b;

        public b(final List val$list_big, final List val$list_little) {
            this.f87256a = val$list_big;
            this.f87257b = val$list_little;
        }

        /* JADX WARN: Removed duplicated region for block: B:30:0x0147  */
        /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo51030a(int index) {
            int i11;
            int i12 = index + 1;
            if (C23499c.this.f87239j == C23499c.this.f87240k) {
                i11 = (i12 + C23499c.this.f87241l) - 1;
                if (C23499c.this.f87241l == C23499c.this.f87242m) {
                    C23499c c23499c = C23499c.this;
                    c23499c.m94491F(c23499c.f87245p, i11, C23499c.this.f87243n, C23499c.this.f87244o, this.f87256a, this.f87257b);
                } else if (C23499c.this.f87241l == i11) {
                    C23499c c23499c2 = C23499c.this;
                    c23499c2.m94491F(c23499c2.f87245p, i11, C23499c.this.f87243n, 31, this.f87256a, this.f87257b);
                } else if (C23499c.this.f87242m == i11) {
                    C23499c c23499c3 = C23499c.this;
                    c23499c3.m94491F(c23499c3.f87245p, i11, 1, C23499c.this.f87244o, this.f87256a, this.f87257b);
                } else {
                    C23499c c23499c4 = C23499c.this;
                    c23499c4.m94491F(c23499c4.f87245p, i11, 1, 31, this.f87256a, this.f87257b);
                }
            } else {
                if (C23499c.this.f87245p != C23499c.this.f87239j) {
                    if (C23499c.this.f87245p != C23499c.this.f87240k) {
                        C23499c c23499c5 = C23499c.this;
                        c23499c5.m94491F(c23499c5.f87245p, i12, 1, 31, this.f87256a, this.f87257b);
                    } else if (i12 == C23499c.this.f87242m) {
                        C23499c c23499c6 = C23499c.this;
                        c23499c6.m94491F(c23499c6.f87245p, C23499c.this.f87232c.getCurrentItem() + 1, 1, C23499c.this.f87244o, this.f87256a, this.f87257b);
                    } else {
                        C23499c c23499c7 = C23499c.this;
                        c23499c7.m94491F(c23499c7.f87245p, C23499c.this.f87232c.getCurrentItem() + 1, 1, 31, this.f87256a, this.f87257b);
                    }
                    if (C23499c.this.f87252w == null) {
                        C23499c.this.f87252w.mo56616a(i12);
                        return;
                    }
                    return;
                }
                i11 = (i12 + C23499c.this.f87241l) - 1;
                if (i11 == C23499c.this.f87241l) {
                    C23499c c23499c8 = C23499c.this;
                    c23499c8.m94491F(c23499c8.f87245p, i11, C23499c.this.f87243n, 31, this.f87256a, this.f87257b);
                } else {
                    C23499c c23499c9 = C23499c.this;
                    c23499c9.m94491F(c23499c9.f87245p, i11, 1, 31, this.f87256a, this.f87257b);
                }
            }
            i12 = i11;
            if (C23499c.this.f87252w == null) {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.c$c */
    public class c implements InterfaceC35181c {
        public c() {
        }

        @Override // p691jq.InterfaceC35181c
        /* renamed from: a */
        public void mo51030a(int index) {
            if (C23499c.this.f87252w != null) {
                C23499c.this.f87252w.mo56618c(index + 1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.c$e */
    public interface e {
        /* renamed from: a */
        void mo56616a(int month);

        /* renamed from: b */
        void mo56617b(int year);

        /* renamed from: c */
        void mo56618c(int day);
    }

    public C23499c(View view) {
        this.f87239j = 1900;
        this.f87240k = 2100;
        this.f87241l = 1;
        this.f87242m = 12;
        this.f87243n = 1;
        this.f87244o = 31;
        this.f87246q = 18;
        this.f87250u = 1.6f;
        this.f87230a = view;
        this.f87238i = TimePickerView.Type.ALL;
        m94497L(view);
    }

    /* renamed from: C */
    public void m94488C(int year, int month, int day) {
        m94489D(year, month, day, 0, 0, 0);
    }

    /* renamed from: E */
    public void m94490E(Calendar startDate, Calendar endDate) {
        if (startDate == null && endDate != null) {
            int i11 = endDate.get(1);
            int i12 = endDate.get(2) + 1;
            int i13 = endDate.get(5);
            int i14 = this.f87239j;
            if (i11 > i14) {
                this.f87240k = i11;
                this.f87242m = i12;
                this.f87244o = i13;
                return;
            } else {
                if (i11 == i14) {
                    int i15 = this.f87241l;
                    if (i12 > i15) {
                        this.f87240k = i11;
                        this.f87242m = i12;
                        this.f87244o = i13;
                        return;
                    } else {
                        if (i12 != i15 || i12 <= this.f87243n) {
                            return;
                        }
                        this.f87240k = i11;
                        this.f87242m = i12;
                        this.f87244o = i13;
                        return;
                    }
                }
                return;
            }
        }
        if (startDate == null || endDate != null) {
            if (startDate == null || endDate == null) {
                return;
            }
            this.f87239j = startDate.get(1);
            this.f87240k = endDate.get(1);
            this.f87241l = startDate.get(2) + 1;
            this.f87242m = endDate.get(2) + 1;
            this.f87243n = startDate.get(5);
            this.f87244o = endDate.get(5);
            return;
        }
        int i16 = startDate.get(1);
        int i17 = startDate.get(2) + 1;
        int i18 = startDate.get(5);
        int i19 = this.f87240k;
        if (i16 < i19) {
            this.f87241l = i17;
            this.f87243n = i18;
            this.f87239j = i16;
        } else if (i16 == i19) {
            int i21 = this.f87242m;
            if (i17 < i21) {
                this.f87241l = i17;
                this.f87243n = i18;
                this.f87239j = i16;
            } else {
                if (i17 != i21 || i18 >= this.f87244o) {
                    return;
                }
                this.f87241l = i17;
                this.f87243n = i18;
                this.f87239j = i16;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.pickerview.view.c$d */
    public static /* synthetic */ class d {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87260a;

        static {
            int[] iArr = new int[TimePickerView.Type.values().length];
            f87260a = iArr;
            try {
                iArr[TimePickerView.Type.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f87260a[TimePickerView.Type.YEAR_MONTH_DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f87260a[TimePickerView.Type.HOURS_MINS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f87260a[TimePickerView.Type.MONTH_DAY_HOUR_MIN.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f87260a[TimePickerView.Type.YEAR_MONTH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f87260a[TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f87260a[TimePickerView.Type.YEAR.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* renamed from: A */
    public void m94486A(float lineSpacingMultiplier) {
        this.f87250u = lineSpacingMultiplier;
        m94512z();
    }

    /* renamed from: B */
    public void m94487B(e onScrollIdleSelectDateListener) {
        this.f87252w = onScrollIdleSelectDateListener;
    }

    /* renamed from: D */
    public void m94489D(int year, final int month, int day, int h11, int m11, int s11) {
        int i11;
        int i12;
        List listAsList = Arrays.asList("1", "3", "5", "7", "8", "10", "12");
        List listAsList2 = Arrays.asList("4", "6", "9", "11");
        this.f87245p = year;
        WheelView wheelView = (WheelView) this.f87230a.findViewById(C25727R.id.year);
        this.f87231b = wheelView;
        wheelView.setAdapter(new C34950b(this.f87239j, this.f87240k));
        this.f87231b.setCurrentItem(year - this.f87239j);
        this.f87231b.setGravity(this.f87237h);
        WheelView wheelView2 = (WheelView) this.f87230a.findViewById(C25727R.id.month);
        this.f87232c = wheelView2;
        int i13 = this.f87239j;
        int i14 = this.f87240k;
        if (i13 == i14) {
            wheelView2.setAdapter(new C34950b(this.f87241l, this.f87242m));
            this.f87232c.setCurrentItem((month + 1) - this.f87241l);
        } else if (year == i13) {
            wheelView2.setAdapter(new C34950b(this.f87241l, 12));
            this.f87232c.setCurrentItem((month + 1) - this.f87241l);
        } else if (year == i14) {
            wheelView2.setAdapter(new C34950b(1, this.f87242m));
            this.f87232c.setCurrentItem(month);
        } else {
            wheelView2.setAdapter(new C34950b(1, 12));
            this.f87232c.setCurrentItem(month);
        }
        this.f87232c.setGravity(this.f87237h);
        this.f87233d = (WheelView) this.f87230a.findViewById(C25727R.id.day);
        int i15 = this.f87239j;
        int i16 = this.f87240k;
        if (i15 == i16 && this.f87241l == this.f87242m) {
            int i17 = month + 1;
            if (listAsList.contains(String.valueOf(i17))) {
                if (this.f87244o > 31) {
                    this.f87244o = 31;
                }
                this.f87233d.setAdapter(new C34950b(this.f87243n, this.f87244o));
            } else if (listAsList2.contains(String.valueOf(i17))) {
                if (this.f87244o > 30) {
                    this.f87244o = 30;
                }
                this.f87233d.setAdapter(new C34950b(this.f87243n, this.f87244o));
            } else if ((year % 4 != 0 || year % 100 == 0) && year % 400 != 0) {
                if (this.f87244o > 28) {
                    this.f87244o = 28;
                }
                this.f87233d.setAdapter(new C34950b(this.f87243n, this.f87244o));
            } else {
                if (this.f87244o > 29) {
                    this.f87244o = 29;
                }
                this.f87233d.setAdapter(new C34950b(this.f87243n, this.f87244o));
            }
            this.f87233d.setCurrentItem(day - this.f87243n);
        } else if (year == i15 && (i12 = month + 1) == this.f87241l) {
            if (listAsList.contains(String.valueOf(i12))) {
                this.f87233d.setAdapter(new C34950b(this.f87243n, 31));
            } else if (listAsList2.contains(String.valueOf(i12))) {
                this.f87233d.setAdapter(new C34950b(this.f87243n, 30));
            } else if ((year % 4 != 0 || year % 100 == 0) && year % 400 != 0) {
                this.f87233d.setAdapter(new C34950b(this.f87243n, 28));
            } else {
                this.f87233d.setAdapter(new C34950b(this.f87243n, 29));
            }
            this.f87233d.setCurrentItem(day - this.f87243n);
        } else if (year == i16 && (i11 = month + 1) == this.f87242m) {
            if (listAsList.contains(String.valueOf(i11))) {
                if (this.f87244o > 31) {
                    this.f87244o = 31;
                }
                this.f87233d.setAdapter(new C34950b(1, this.f87244o));
            } else if (listAsList2.contains(String.valueOf(i11))) {
                if (this.f87244o > 30) {
                    this.f87244o = 30;
                }
                this.f87233d.setAdapter(new C34950b(1, this.f87244o));
            } else if ((year % 4 != 0 || year % 100 == 0) && year % 400 != 0) {
                if (this.f87244o > 28) {
                    this.f87244o = 28;
                }
                this.f87233d.setAdapter(new C34950b(1, this.f87244o));
            } else {
                if (this.f87244o > 29) {
                    this.f87244o = 29;
                }
                this.f87233d.setAdapter(new C34950b(1, this.f87244o));
            }
            this.f87233d.setCurrentItem(day - 1);
        } else {
            int i18 = month + 1;
            if (listAsList.contains(String.valueOf(i18))) {
                this.f87233d.setAdapter(new C34950b(1, 31));
            } else if (listAsList2.contains(String.valueOf(i18))) {
                this.f87233d.setAdapter(new C34950b(1, 30));
            } else if ((year % 4 != 0 || year % 100 == 0) && year % 400 != 0) {
                this.f87233d.setAdapter(new C34950b(1, 28));
            } else {
                this.f87233d.setAdapter(new C34950b(1, 29));
            }
            this.f87233d.setCurrentItem(day - 1);
        }
        this.f87233d.setGravity(this.f87237h);
        WheelView wheelView3 = (WheelView) this.f87230a.findViewById(C25727R.id.hour);
        this.f87234e = wheelView3;
        wheelView3.setAdapter(new C34950b(0, 23));
        this.f87234e.setCurrentItem(h11);
        this.f87234e.setGravity(this.f87237h);
        WheelView wheelView4 = (WheelView) this.f87230a.findViewById(C25727R.id.min);
        this.f87235f = wheelView4;
        wheelView4.setAdapter(new C34950b(0, 59));
        this.f87235f.setCurrentItem(m11);
        this.f87235f.setGravity(this.f87237h);
        WheelView wheelView5 = (WheelView) this.f87230a.findViewById(C25727R.id.second);
        this.f87236g = wheelView5;
        wheelView5.setAdapter(new C34950b(0, 59));
        this.f87236g.setCurrentItem(s11);
        this.f87236g.setGravity(this.f87237h);
        a aVar = new a(listAsList, listAsList2);
        b bVar = new b(listAsList, listAsList2);
        this.f87231b.setOnItemSelectedListener(aVar);
        this.f87232c.setOnItemSelectedListener(bVar);
        this.f87233d.setOnItemSelectedListener(new c());
        switch (d.f87260a[this.f87238i.ordinal()]) {
            case 2:
                this.f87234e.setVisibility(8);
                this.f87235f.setVisibility(8);
                this.f87236g.setVisibility(8);
                break;
            case 3:
                this.f87231b.setVisibility(8);
                this.f87232c.setVisibility(8);
                this.f87233d.setVisibility(8);
                this.f87236g.setVisibility(8);
                break;
            case 4:
                this.f87231b.setVisibility(8);
                this.f87236g.setVisibility(8);
                break;
            case 5:
                this.f87233d.setVisibility(8);
                this.f87234e.setVisibility(8);
                this.f87235f.setVisibility(8);
                this.f87236g.setVisibility(8);
                break;
            case 6:
                this.f87236g.setVisibility(8);
                break;
            case 7:
                this.f87232c.setVisibility(8);
                this.f87233d.setVisibility(8);
                this.f87234e.setVisibility(8);
                this.f87235f.setVisibility(8);
                this.f87236g.setVisibility(8);
                break;
        }
        m94504r();
    }

    /* renamed from: F */
    public final void m94491F(int year_num, int monthNum, int startD, int endD, List<String> list_big, List<String> list_little) {
        int currentItem = this.f87233d.getCurrentItem();
        if (list_big.contains(String.valueOf(monthNum))) {
            if (endD > 31) {
                endD = 31;
            }
            this.f87233d.setAdapter(new C34950b(startD, endD));
        } else if (list_little.contains(String.valueOf(monthNum))) {
            if (endD > 30) {
                endD = 30;
            }
            this.f87233d.setAdapter(new C34950b(startD, endD));
        } else if ((year_num % 4 != 0 || year_num % 100 == 0) && year_num % 400 != 0) {
            if (endD > 28) {
                endD = 28;
            }
            this.f87233d.setAdapter(new C34950b(startD, endD));
        } else {
            if (endD > 29) {
                endD = 29;
            }
            this.f87233d.setAdapter(new C34950b(startD, endD));
        }
        if (currentItem > this.f87233d.getAdapter().mo138817a() - 1) {
            this.f87233d.setCurrentItem(this.f87233d.getAdapter().mo138817a() - 1);
        }
    }

    /* renamed from: G */
    public void m94492G(int startYear) {
        this.f87239j = startYear;
    }

    /* renamed from: H */
    public final void m94493H() {
        this.f87233d.setTextColorCenter(this.f87248s);
        this.f87232c.setTextColorCenter(this.f87248s);
        this.f87231b.setTextColorCenter(this.f87248s);
        this.f87234e.setTextColorCenter(this.f87248s);
        this.f87235f.setTextColorCenter(this.f87248s);
        this.f87236g.setTextColorCenter(this.f87248s);
    }

    /* renamed from: I */
    public void m94494I(int textColorCenter) {
        this.f87248s = textColorCenter;
        m94493H();
    }

    /* renamed from: J */
    public final void m94495J() {
        this.f87233d.setTextColorOut(this.f87247r);
        this.f87232c.setTextColorOut(this.f87247r);
        this.f87231b.setTextColorOut(this.f87247r);
        this.f87234e.setTextColorOut(this.f87247r);
        this.f87235f.setTextColorOut(this.f87247r);
        this.f87236g.setTextColorOut(this.f87247r);
    }

    /* renamed from: K */
    public void m94496K(int textColorOut) {
        this.f87247r = textColorOut;
        m94495J();
    }

    /* renamed from: L */
    public void m94497L(View view) {
        this.f87230a = view;
    }

    /* renamed from: l */
    public int m94498l() {
        return this.f87232c.getCurrentItem() + 1;
    }

    /* renamed from: m */
    public int m94499m() {
        return this.f87240k;
    }

    /* renamed from: n */
    public int m94500n() {
        return this.f87239j;
    }

    /* renamed from: o */
    public String m94501o() {
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f87245p == this.f87239j) {
            int currentItem = this.f87232c.getCurrentItem();
            int i11 = this.f87241l;
            if (currentItem + i11 == i11) {
                stringBuffer.append(this.f87231b.getCurrentItem() + this.f87239j);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.f87232c.getCurrentItem() + this.f87241l);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.f87233d.getCurrentItem() + this.f87243n);
                stringBuffer.append(" ");
                stringBuffer.append(this.f87234e.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.f87235f.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.f87236g.getCurrentItem());
            } else {
                stringBuffer.append(this.f87231b.getCurrentItem() + this.f87239j);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.f87232c.getCurrentItem() + this.f87241l);
                stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                stringBuffer.append(this.f87233d.getCurrentItem() + 1);
                stringBuffer.append(" ");
                stringBuffer.append(this.f87234e.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.f87235f.getCurrentItem());
                stringBuffer.append(Constants.COLON_SEPARATOR);
                stringBuffer.append(this.f87236g.getCurrentItem());
            }
        } else {
            stringBuffer.append(this.f87231b.getCurrentItem() + this.f87239j);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            stringBuffer.append(this.f87232c.getCurrentItem() + 1);
            stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            stringBuffer.append(this.f87233d.getCurrentItem() + 1);
            stringBuffer.append(" ");
            stringBuffer.append(this.f87234e.getCurrentItem());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(this.f87235f.getCurrentItem());
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(this.f87236g.getCurrentItem());
        }
        return stringBuffer.toString();
    }

    /* renamed from: p */
    public View m94502p() {
        return this.f87230a;
    }

    /* renamed from: q */
    public void m94503q(Boolean isCenterLabel) {
        this.f87233d.m94415g(isCenterLabel);
        this.f87232c.m94415g(isCenterLabel);
        this.f87231b.m94415g(isCenterLabel);
        this.f87234e.m94415g(isCenterLabel);
        this.f87235f.m94415g(isCenterLabel);
        this.f87236g.m94415g(isCenterLabel);
    }

    /* renamed from: r */
    public final void m94504r() {
        this.f87233d.setTextSize(this.f87246q);
        this.f87232c.setTextSize(this.f87246q);
        this.f87231b.setTextSize(this.f87246q);
        this.f87234e.setTextSize(this.f87246q);
        this.f87235f.setTextSize(this.f87246q);
        this.f87236g.setTextSize(this.f87246q);
    }

    /* renamed from: s */
    public void m94505s(boolean cyclic) {
        this.f87231b.setCyclic(cyclic);
        this.f87232c.setCyclic(cyclic);
        this.f87233d.setCyclic(cyclic);
        this.f87234e.setCyclic(cyclic);
        this.f87235f.setCyclic(cyclic);
        this.f87236g.setCyclic(cyclic);
    }

    /* renamed from: t */
    public final void m94506t() {
        this.f87233d.setDividerColor(this.f87249t);
        this.f87232c.setDividerColor(this.f87249t);
        this.f87231b.setDividerColor(this.f87249t);
        this.f87234e.setDividerColor(this.f87249t);
        this.f87235f.setDividerColor(this.f87249t);
        this.f87236g.setDividerColor(this.f87249t);
    }

    /* renamed from: u */
    public void m94507u(int dividerColor) {
        this.f87249t = dividerColor;
        m94506t();
    }

    /* renamed from: v */
    public final void m94508v() {
        this.f87233d.setDividerType(this.f87251v);
        this.f87232c.setDividerType(this.f87251v);
        this.f87231b.setDividerType(this.f87251v);
        this.f87234e.setDividerType(this.f87251v);
        this.f87235f.setDividerType(this.f87251v);
        this.f87236g.setDividerType(this.f87251v);
    }

    /* renamed from: w */
    public void m94509w(WheelView.DividerType dividerType) {
        this.f87251v = dividerType;
        m94508v();
    }

    /* renamed from: x */
    public void m94510x(int endYear) {
        this.f87240k = endYear;
    }

    /* renamed from: y */
    public void m94511y(String label_year, String label_month, String label_day, String label_hours, String label_mins, String label_seconds) {
        if (label_year != null) {
            this.f87231b.setLabel(label_year);
        } else {
            this.f87231b.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_year));
        }
        if (label_month != null) {
            this.f87232c.setLabel(label_month);
        } else {
            this.f87232c.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_month));
        }
        if (label_day != null) {
            this.f87233d.setLabel(label_day);
        } else {
            this.f87233d.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_day));
        }
        if (label_hours != null) {
            this.f87234e.setLabel(label_hours);
        } else {
            this.f87234e.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_hours));
        }
        if (label_mins != null) {
            this.f87235f.setLabel(label_mins);
        } else {
            this.f87235f.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_minutes));
        }
        if (label_seconds != null) {
            this.f87236g.setLabel(label_seconds);
        } else {
            this.f87236g.setLabel(this.f87230a.getContext().getString(C25727R.string.pickerview_seconds));
        }
    }

    /* renamed from: z */
    public final void m94512z() {
        this.f87233d.setLineSpacingMultiplier(this.f87250u);
        this.f87232c.setLineSpacingMultiplier(this.f87250u);
        this.f87231b.setLineSpacingMultiplier(this.f87250u);
        this.f87234e.setLineSpacingMultiplier(this.f87250u);
        this.f87235f.setLineSpacingMultiplier(this.f87250u);
        this.f87236g.setLineSpacingMultiplier(this.f87250u);
    }

    public C23499c(View view, TimePickerView.Type type, int gravity, int textSize) {
        this.f87239j = 1900;
        this.f87240k = 2100;
        this.f87241l = 1;
        this.f87242m = 12;
        this.f87243n = 1;
        this.f87244o = 31;
        this.f87250u = 1.6f;
        this.f87230a = view;
        this.f87238i = type;
        this.f87237h = gravity;
        this.f87246q = textSize;
        m94497L(view);
    }
}
