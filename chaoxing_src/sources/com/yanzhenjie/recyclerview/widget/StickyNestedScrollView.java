package com.yanzhenjie.recyclerview.widget;

import android.R;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class StickyNestedScrollView extends NestedScrollView {

    /* renamed from: m */
    public static final String f124486m = "sticky";

    /* renamed from: n */
    public static final String f124487n = "-nonconstant";

    /* renamed from: o */
    public static final String f124488o = "-hastransparency";

    /* renamed from: p */
    public static final int f124489p = 10;

    /* renamed from: a */
    public ArrayList<View> f124490a;

    /* renamed from: b */
    public View f124491b;

    /* renamed from: c */
    public float f124492c;

    /* renamed from: d */
    public final Runnable f124493d;

    /* renamed from: e */
    public int f124494e;

    /* renamed from: f */
    public boolean f124495f;

    /* renamed from: g */
    public boolean f124496g;

    /* renamed from: h */
    public boolean f124497h;

    /* renamed from: i */
    public int f124498i;

    /* renamed from: j */
    public Drawable f124499j;

    /* renamed from: k */
    public boolean f124500k;

    /* renamed from: l */
    public List<InterfaceC32262b> f124501l;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView$a */
    public class RunnableC32261a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC32261a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (StickyNestedScrollView.this.f124491b != null) {
                StickyNestedScrollView stickyNestedScrollView = StickyNestedScrollView.this;
                int iM131500l = stickyNestedScrollView.m131500l(stickyNestedScrollView.f124491b);
                StickyNestedScrollView stickyNestedScrollView2 = StickyNestedScrollView.this;
                int iM131499k = stickyNestedScrollView2.m131499k(stickyNestedScrollView2.f124491b);
                StickyNestedScrollView stickyNestedScrollView3 = StickyNestedScrollView.this;
                StickyNestedScrollView.this.invalidate(iM131500l, iM131499k, stickyNestedScrollView3.m131501m(stickyNestedScrollView3.f124491b), (int) (StickyNestedScrollView.this.getScrollY() + StickyNestedScrollView.this.f124491b.getHeight() + StickyNestedScrollView.this.f124492c));
            }
            StickyNestedScrollView.this.postDelayed(this, 16L);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yanzhenjie.recyclerview.widget.StickyNestedScrollView$b */
    public interface InterfaceC32262b {
        /* renamed from: a */
        void m131512a(View view);

        /* renamed from: b */
        void m131513b(View view);
    }

    public StickyNestedScrollView(Context context) {
        this(context, null);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view) {
        super.addView(view);
        m131498j(view);
    }

    /* renamed from: p */
    public final void m131504p(View view) {
        view.setAlpha(0.0f);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.scrollViewStyle);
    }

    /* renamed from: f */
    public void m131494f(InterfaceC32262b interfaceC32262b) {
        if (this.f124501l == null) {
            this.f124501l = new ArrayList();
        }
        this.f124501l.add(interfaceC32262b);
    }

    /* renamed from: g */
    public void m131495g() {
        List<InterfaceC32262b> list = this.f124501l;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: i */
    public final void m131497i() {
        float fMin;
        Iterator<View> it = this.f124490a.iterator();
        View view = null;
        View view2 = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            View next = it.next();
            int iM131503o = (m131503o(next) - getScrollY()) + (this.f124496g ? 0 : getPaddingTop());
            if (iM131503o <= 0) {
                if (view != null) {
                    if (iM131503o > (m131503o(view) - getScrollY()) + (this.f124496g ? 0 : getPaddingTop())) {
                    }
                }
                view = next;
            } else {
                if (view2 != null) {
                    if (iM131503o < (m131503o(view2) - getScrollY()) + (this.f124496g ? 0 : getPaddingTop())) {
                    }
                }
                view2 = next;
            }
        }
        if (view == null) {
            if (this.f124491b != null) {
                List<InterfaceC32262b> list = this.f124501l;
                if (list != null) {
                    Iterator<InterfaceC32262b> it2 = list.iterator();
                    while (it2.hasNext()) {
                        it2.next().m131512a(this.f124491b);
                    }
                }
                m131511w();
                return;
            }
            return;
        }
        if (view2 == null) {
            fMin = 0.0f;
        } else {
            fMin = Math.min(0, ((m131503o(view2) - getScrollY()) + (this.f124496g ? 0 : getPaddingTop())) - view.getHeight());
        }
        this.f124492c = fMin;
        View view3 = this.f124491b;
        if (view != view3) {
            if (view3 != null) {
                List<InterfaceC32262b> list2 = this.f124501l;
                if (list2 != null) {
                    Iterator<InterfaceC32262b> it3 = list2.iterator();
                    while (it3.hasNext()) {
                        it3.next().m131512a(this.f124491b);
                    }
                }
                m131511w();
            }
            this.f124494e = m131500l(view);
            m131510v(view);
            List<InterfaceC32262b> list3 = this.f124501l;
            if (list3 != null) {
                Iterator<InterfaceC32262b> it4 = list3.iterator();
                while (it4.hasNext()) {
                    it4.next().m131513b(this.f124491b);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f124493d);
        super.onDetachedFromWindow();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f124495f) {
            motionEvent.offsetLocation(0.0f, (getScrollY() + this.f124492c) - m131503o(this.f124491b));
        }
        if (motionEvent.getAction() == 0) {
            this.f124500k = false;
        }
        if (this.f124500k) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            motionEventObtain.setAction(0);
            super.onTouchEvent(motionEventObtain);
            this.f124500k = false;
        }
        if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            this.f124500k = true;
        }
        return super.onTouchEvent(motionEvent);
    }

    /* renamed from: q */
    public final void m131505q() {
        if (this.f124491b != null) {
            m131511w();
        }
        this.f124490a.clear();
        m131498j(getChildAt(0));
        m131497i();
        invalidate();
    }

    /* renamed from: s */
    public void m131507s(InterfaceC32262b interfaceC32262b) {
        List<InterfaceC32262b> list = this.f124501l;
        if (list != null) {
            list.remove(interfaceC32262b);
        }
    }

    public void setShadowDrawable(Drawable drawable) {
        this.f124499j = drawable;
    }

    public void setShadowHeight(int i11) {
        this.f124498i = i11;
    }

    /* renamed from: t */
    public void m131508t() {
        this.f124490a = new ArrayList<>();
    }

    /* renamed from: u */
    public final void m131509u(View view) {
        view.setAlpha(1.0f);
    }

    /* renamed from: v */
    public final void m131510v(View view) {
        this.f124491b = view;
        if (view != null) {
            if (m131502n(view).contains(f124488o)) {
                m131504p(this.f124491b);
            }
            if (m131502n(this.f124491b).contains(f124487n)) {
                post(this.f124493d);
            }
        }
    }

    /* renamed from: w */
    public final void m131511w() {
        if (m131502n(this.f124491b).contains(f124488o)) {
            m131509u(this.f124491b);
        }
        this.f124491b = null;
        removeCallbacks(this.f124493d);
    }

    public StickyNestedScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f124493d = new RunnableC32261a();
        this.f124498i = 10;
        this.f124500k = true;
        m131508t();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i11) {
        super.addView(view, i11);
        m131498j(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        int paddingTop;
        float f11;
        float f12;
        super.dispatchDraw(canvas);
        if (this.f124491b != null) {
            canvas.save();
            float paddingLeft = getPaddingLeft() + this.f124494e;
            float scrollY = getScrollY() + this.f124492c;
            if (this.f124496g) {
                paddingTop = getPaddingTop();
            } else {
                paddingTop = 0;
            }
            canvas.translate(paddingLeft, scrollY + paddingTop);
            if (this.f124496g) {
                f11 = -this.f124492c;
            } else {
                f11 = 0.0f;
            }
            canvas.clipRect(0.0f, f11, getWidth() - this.f124494e, this.f124491b.getHeight() + this.f124498i + 1);
            if (this.f124499j != null) {
                this.f124499j.setBounds(0, this.f124491b.getHeight(), this.f124491b.getWidth(), this.f124491b.getHeight() + this.f124498i);
                this.f124499j.draw(canvas);
            }
            if (this.f124496g) {
                f12 = -this.f124492c;
            } else {
                f12 = 0.0f;
            }
            canvas.clipRect(0.0f, f12, getWidth(), this.f124491b.getHeight());
            if (m131502n(this.f124491b).contains(f124488o)) {
                m131509u(this.f124491b);
                this.f124491b.draw(canvas);
                m131504p(this.f124491b);
            } else {
                this.f124491b.draw(canvas);
            }
            canvas.restore();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean z11;
        boolean z12 = true;
        if (motionEvent.getAction() == 0) {
            this.f124495f = true;
        }
        if (this.f124495f) {
            if (this.f124491b != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            this.f124495f = z11;
            if (z11) {
                if (motionEvent.getY() > this.f124491b.getHeight() + this.f124492c || motionEvent.getX() < m131500l(this.f124491b) || motionEvent.getX() > m131501m(this.f124491b)) {
                    z12 = false;
                }
                this.f124495f = z12;
            }
        } else if (this.f124491b == null) {
            this.f124495f = false;
        }
        if (this.f124495f) {
            motionEvent.offsetLocation(0.0f, ((getScrollY() + this.f124492c) - m131503o(this.f124491b)) * (-1.0f));
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: h */
    public final boolean m131496h(View view) {
        if (m131502n(view).contains(f124486m)) {
            this.f124490a.add(view);
            return true;
        }
        return false;
    }

    /* renamed from: j */
    public final void m131498j(View view) {
        if (!m131496h(view) && (view instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                m131498j(viewGroup.getChildAt(i11));
            }
        }
    }

    /* renamed from: k */
    public final int m131499k(View view) {
        int bottom = view.getBottom();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            bottom += view.getBottom();
        }
        return bottom;
    }

    /* renamed from: l */
    public final int m131500l(View view) {
        int left = view.getLeft();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            left += view.getLeft();
        }
        return left;
    }

    /* renamed from: m */
    public final int m131501m(View view) {
        int right = view.getRight();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            right += view.getRight();
        }
        return right;
    }

    /* renamed from: n */
    public final String m131502n(View view) {
        return String.valueOf(view.getTag());
    }

    /* renamed from: o */
    public final int m131503o(View view) {
        int top2 = view.getTop();
        while (view.getParent() != null && view.getParent() != getChildAt(0)) {
            view = (View) view.getParent();
            top2 += view.getTop();
        }
        return top2;
    }

    @Override // androidx.core.widget.NestedScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        super.onLayout(z11, i11, i12, i13, i14);
        if (!this.f124497h) {
            this.f124496g = true;
        }
        m131505q();
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
    public void onScrollChanged(int i11, int i12, int i13, int i14) {
        super.onScrollChanged(i11, i12, i13, i14);
        m131497i();
    }

    /* renamed from: r */
    public void m131506r() {
        m131505q();
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z11) {
        super.setClipToPadding(z11);
        this.f124496g = z11;
        this.f124497h = true;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, i11, layoutParams);
        m131498j(view);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, int i12) {
        super.addView(view, i11, i12);
        m131498j(view);
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup, android.view.ViewManager
    public void addView(View view, ViewGroup.LayoutParams layoutParams) {
        super.addView(view, layoutParams);
        m131498j(view);
    }
}
