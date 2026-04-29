package net.lucode.hackware.magicindicator.buildins.commonnavigator;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import f80.C32992c;
import g80.InterfaceC33284a;
import i80.AbstractC33877a;
import i80.InterfaceC33878b;
import i80.InterfaceC33879c;
import i80.InterfaceC33880d;
import j80.C35089a;
import java.util.ArrayList;
import java.util.List;
import net.lucode.hackware.magicindicator.C37939R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CommonNavigator extends FrameLayout implements InterfaceC33284a, C32992c.a {

    /* renamed from: a */
    public HorizontalScrollView f140092a;

    /* renamed from: b */
    public LinearLayout f140093b;

    /* renamed from: c */
    public LinearLayout f140094c;

    /* renamed from: d */
    public InterfaceC33879c f140095d;

    /* renamed from: e */
    public AbstractC33877a f140096e;

    /* renamed from: f */
    public C32992c f140097f;

    /* renamed from: g */
    public boolean f140098g;

    /* renamed from: h */
    public boolean f140099h;

    /* renamed from: i */
    public float f140100i;

    /* renamed from: j */
    public boolean f140101j;

    /* renamed from: k */
    public boolean f140102k;

    /* renamed from: l */
    public int f140103l;

    /* renamed from: m */
    public int f140104m;

    /* renamed from: n */
    public boolean f140105n;

    /* renamed from: o */
    public boolean f140106o;

    /* renamed from: p */
    public boolean f140107p;

    /* renamed from: q */
    public List<C35089a> f140108q;

    /* renamed from: r */
    public DataSetObserver f140109r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: net.lucode.hackware.magicindicator.buildins.commonnavigator.CommonNavigator$a */
    public class C37941a extends DataSetObserver {
        public C37941a() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            CommonNavigator.this.f140097f.m134092m(CommonNavigator.this.f140096e.mo21812a());
            CommonNavigator.this.m156252k();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }
    }

    @Override // f80.C32992c.a
    /* renamed from: a */
    public void mo134093a(int i11, int i12, float f11, boolean z11) {
        LinearLayout linearLayout = this.f140093b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof InterfaceC33880d) {
            ((InterfaceC33880d) childAt).mo27499a(i11, i12, f11, z11);
        }
    }

    @Override // f80.C32992c.a
    /* renamed from: b */
    public void mo134094b(int i11, int i12) {
        LinearLayout linearLayout = this.f140093b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof InterfaceC33880d) {
            ((InterfaceC33880d) childAt).mo79948b(i11, i12);
        }
    }

    @Override // f80.C32992c.a
    /* renamed from: c */
    public void mo134095c(int i11, int i12) {
        LinearLayout linearLayout = this.f140093b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof InterfaceC33880d) {
            ((InterfaceC33880d) childAt).mo79949c(i11, i12);
        }
        if (this.f140098g || this.f140102k || this.f140092a == null || this.f140108q.size() <= 0) {
            return;
        }
        C35089a c35089a = this.f140108q.get(Math.min(this.f140108q.size() - 1, i11));
        if (this.f140099h) {
            float fM139153d = c35089a.m139153d() - (this.f140092a.getWidth() * this.f140100i);
            if (this.f140101j) {
                this.f140092a.smoothScrollTo((int) fM139153d, 0);
                return;
            } else {
                this.f140092a.scrollTo((int) fM139153d, 0);
                return;
            }
        }
        int scrollX = this.f140092a.getScrollX();
        int i13 = c35089a.f132583a;
        if (scrollX > i13) {
            if (this.f140101j) {
                this.f140092a.smoothScrollTo(i13, 0);
                return;
            } else {
                this.f140092a.scrollTo(i13, 0);
                return;
            }
        }
        int scrollX2 = this.f140092a.getScrollX() + getWidth();
        int i14 = c35089a.f132585c;
        if (scrollX2 < i14) {
            if (this.f140101j) {
                this.f140092a.smoothScrollTo(i14 - getWidth(), 0);
            } else {
                this.f140092a.scrollTo(i14 - getWidth(), 0);
            }
        }
    }

    @Override // f80.C32992c.a
    /* renamed from: d */
    public void mo134096d(int i11, int i12, float f11, boolean z11) {
        LinearLayout linearLayout = this.f140093b;
        if (linearLayout == null) {
            return;
        }
        KeyEvent.Callback childAt = linearLayout.getChildAt(i11);
        if (childAt instanceof InterfaceC33880d) {
            ((InterfaceC33880d) childAt).mo27500d(i11, i12, f11, z11);
        }
    }

    public AbstractC33877a getAdapter() {
        return this.f140096e;
    }

    public int getLeftPadding() {
        return this.f140104m;
    }

    public InterfaceC33879c getPagerIndicator() {
        return this.f140095d;
    }

    public int getRightPadding() {
        return this.f140103l;
    }

    public float getScrollPivotX() {
        return this.f140100i;
    }

    public LinearLayout getTitleContainer() {
        return this.f140093b;
    }

    /* renamed from: j */
    public InterfaceC33880d m156251j(int i11) {
        LinearLayout linearLayout = this.f140093b;
        if (linearLayout == null) {
            return null;
        }
        return (InterfaceC33880d) linearLayout.getChildAt(i11);
    }

    /* renamed from: l */
    public final void m156253l() {
        LinearLayout.LayoutParams layoutParams;
        int iM134086g = this.f140097f.m134086g();
        for (int i11 = 0; i11 < iM134086g; i11++) {
            Object objMo21814c = this.f140096e.mo21814c(getContext(), i11);
            if (objMo21814c instanceof View) {
                View view = (View) objMo21814c;
                if (this.f140098g) {
                    layoutParams = new LinearLayout.LayoutParams(0, -1);
                    layoutParams.weight = this.f140096e.m136929d(getContext(), i11);
                } else {
                    layoutParams = new LinearLayout.LayoutParams(-2, -1);
                }
                this.f140093b.addView(view, layoutParams);
            }
        }
        AbstractC33877a abstractC33877a = this.f140096e;
        if (abstractC33877a != null) {
            InterfaceC33879c interfaceC33879cMo21813b = abstractC33877a.mo21813b(getContext());
            this.f140095d = interfaceC33879cMo21813b;
            if (interfaceC33879cMo21813b instanceof View) {
                this.f140094c.addView((View) this.f140095d, new FrameLayout.LayoutParams(-1, -1));
            }
        }
    }

    /* renamed from: m */
    public boolean m156254m() {
        return this.f140098g;
    }

    /* renamed from: n */
    public boolean m156255n() {
        return this.f140099h;
    }

    @Override // g80.InterfaceC33284a
    public void notifyDataSetChanged() {
        AbstractC33877a abstractC33877a = this.f140096e;
        if (abstractC33877a != null) {
            abstractC33877a.m136930e();
        }
    }

    /* renamed from: o */
    public boolean m156256o() {
        return this.f140102k;
    }

    @Override // g80.InterfaceC33284a
    public void onPageScrollStateChanged(int i11) {
        if (this.f140096e != null) {
            this.f140097f.m134087h(i11);
            InterfaceC33879c interfaceC33879c = this.f140095d;
            if (interfaceC33879c != null) {
                interfaceC33879c.onPageScrollStateChanged(i11);
            }
        }
    }

    @Override // g80.InterfaceC33284a
    public void onPageScrolled(int i11, float f11, int i12) {
        if (this.f140096e != null) {
            this.f140097f.m134088i(i11, f11, i12);
            InterfaceC33879c interfaceC33879c = this.f140095d;
            if (interfaceC33879c != null) {
                interfaceC33879c.onPageScrolled(i11, f11, i12);
            }
            if (this.f140092a == null || this.f140108q.size() <= 0 || i11 < 0 || i11 >= this.f140108q.size() || !this.f140102k) {
                return;
            }
            int iMin = Math.min(this.f140108q.size() - 1, i11);
            int iMin2 = Math.min(this.f140108q.size() - 1, i11 + 1);
            C35089a c35089a = this.f140108q.get(iMin);
            C35089a c35089a2 = this.f140108q.get(iMin2);
            float fM139153d = c35089a.m139153d() - (this.f140092a.getWidth() * this.f140100i);
            this.f140092a.scrollTo((int) (fM139153d + (((c35089a2.m139153d() - (this.f140092a.getWidth() * this.f140100i)) - fM139153d) * f11)), 0);
        }
    }

    @Override // g80.InterfaceC33284a
    public void onPageSelected(int i11) {
        if (this.f140096e != null) {
            this.f140097f.m134089j(i11);
            InterfaceC33879c interfaceC33879c = this.f140095d;
            if (interfaceC33879c != null) {
                interfaceC33879c.onPageSelected(i11);
            }
        }
    }

    /* renamed from: p */
    public boolean m156257p() {
        return this.f140105n;
    }

    /* renamed from: q */
    public boolean m156258q() {
        return this.f140107p;
    }

    /* renamed from: r */
    public boolean m156259r() {
        return this.f140106o;
    }

    /* renamed from: s */
    public boolean m156260s() {
        return this.f140101j;
    }

    public void setAdapter(AbstractC33877a abstractC33877a) {
        AbstractC33877a abstractC33877a2 = this.f140096e;
        if (abstractC33877a2 == abstractC33877a) {
            return;
        }
        if (abstractC33877a2 != null) {
            abstractC33877a2.m136933h(this.f140109r);
        }
        this.f140096e = abstractC33877a;
        if (abstractC33877a == null) {
            this.f140097f.m134092m(0);
            m156252k();
            return;
        }
        abstractC33877a.m136932g(this.f140109r);
        this.f140097f.m134092m(this.f140096e.mo21812a());
        if (this.f140093b != null) {
            this.f140096e.m136930e();
        }
    }

    public void setAdjustMode(boolean z11) {
        this.f140098g = z11;
    }

    public void setEnablePivotScroll(boolean z11) {
        this.f140099h = z11;
    }

    public void setFollowTouch(boolean z11) {
        this.f140102k = z11;
    }

    public void setIndicatorOnTop(boolean z11) {
        this.f140105n = z11;
    }

    public void setLeftPadding(int i11) {
        this.f140104m = i11;
    }

    public void setReselectWhenLayout(boolean z11) {
        this.f140107p = z11;
    }

    public void setRightPadding(int i11) {
        this.f140103l = i11;
    }

    public void setScrollPivotX(float f11) {
        this.f140100i = f11;
    }

    public void setSkimOver(boolean z11) {
        this.f140106o = z11;
        this.f140097f.m134091l(z11);
    }

    public void setSmoothScroll(boolean z11) {
        this.f140101j = z11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: t */
    public final void m156261t() {
        this.f140108q.clear();
        int iM134086g = this.f140097f.m134086g();
        for (int i11 = 0; i11 < iM134086g; i11++) {
            C35089a c35089a = new C35089a();
            View childAt = this.f140093b.getChildAt(i11);
            if (childAt != 0) {
                c35089a.f132583a = childAt.getLeft();
                c35089a.f132584b = childAt.getTop();
                c35089a.f132585c = childAt.getRight();
                int bottom = childAt.getBottom();
                c35089a.f132586d = bottom;
                if (childAt instanceof InterfaceC33878b) {
                    InterfaceC33878b interfaceC33878b = (InterfaceC33878b) childAt;
                    c35089a.f132587e = interfaceC33878b.getContentLeft();
                    c35089a.f132588f = interfaceC33878b.getContentTop();
                    c35089a.f132589g = interfaceC33878b.getContentRight();
                    c35089a.f132590h = interfaceC33878b.getContentBottom();
                } else {
                    c35089a.f132587e = c35089a.f132583a;
                    c35089a.f132588f = c35089a.f132584b;
                    c35089a.f132589g = c35089a.f132585c;
                    c35089a.f132590h = bottom;
                }
            }
            this.f140108q.add(c35089a);
        }
    }

    public CommonNavigator(Context context) {
        super(context);
        this.f140100i = 0.5f;
        this.f140101j = true;
        this.f140102k = true;
        this.f140107p = true;
        this.f140108q = new ArrayList();
        this.f140109r = new C37941a();
        C32992c c32992c = new C32992c();
        this.f140097f = c32992c;
        c32992c.m134090k(this);
    }

    @Override // g80.InterfaceC33284a
    /* renamed from: e */
    public void mo135068e() {
        m156252k();
    }

    /* renamed from: k */
    public final void m156252k() {
        View viewInflate;
        removeAllViews();
        if (this.f140098g) {
            viewInflate = LayoutInflater.from(getContext()).inflate(C37939R.layout.pager_navigator_layout_no_scroll, this);
        } else {
            viewInflate = LayoutInflater.from(getContext()).inflate(C37939R.layout.pager_navigator_layout, this);
        }
        this.f140092a = (HorizontalScrollView) viewInflate.findViewById(C37939R.id.scroll_view);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(C37939R.id.title_container);
        this.f140093b = linearLayout;
        linearLayout.setPadding(this.f140104m, 0, this.f140103l, 0);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(C37939R.id.indicator_container);
        this.f140094c = linearLayout2;
        if (this.f140105n) {
            linearLayout2.getParent().bringChildToFront(this.f140094c);
        }
        m156253l();
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (this.f140096e != null) {
            m156261t();
            InterfaceC33879c interfaceC33879c = this.f140095d;
            if (interfaceC33879c != null) {
                interfaceC33879c.mo61881a(this.f140108q);
            }
            if (this.f140107p && this.f140097f.m134085f() == 0) {
                onPageSelected(this.f140097f.m134084e());
                onPageScrolled(this.f140097f.m134084e(), 0.0f, 0);
            }
        }
    }

    @Override // g80.InterfaceC33284a
    /* renamed from: f */
    public void mo135069f() {
    }
}
