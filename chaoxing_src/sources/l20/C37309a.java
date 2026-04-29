package l20;

import android.animation.ValueAnimator;
import android.graphics.PointF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.FrameLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.core.view.NestedScrollingChild;
import androidx.core.view.NestedScrollingParent;
import androidx.viewpager.widget.ViewPager;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32698b;
import e20.InterfaceC32702f;
import i20.InterfaceC33808a;
import i20.InterfaceC33818k;
import j20.C35033a;
import java.util.LinkedList;
import k20.C35244a;
import k20.InterpolatorC35245b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l20.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C37309a implements InterfaceC32698b, InterfaceC33808a, ValueAnimator.AnimatorUpdateListener {

    /* renamed from: a */
    public View f137795a;

    /* renamed from: b */
    public View f137796b;

    /* renamed from: c */
    public View f137797c;

    /* renamed from: d */
    public View f137798d;

    /* renamed from: e */
    public View f137799e;

    /* renamed from: f */
    public int f137800f = 0;

    /* renamed from: g */
    public boolean f137801g = true;

    /* renamed from: h */
    public boolean f137802h = true;

    /* renamed from: i */
    public C35033a f137803i = new C35033a();

    @Override // e20.InterfaceC32698b
    /* renamed from: f */
    public void mo133007f(int i11, int i12, int i13) {
        boolean z11;
        View viewFindViewById;
        View viewFindViewById2;
        boolean z12 = true;
        if (i12 == -1 || (viewFindViewById2 = this.f137796b.findViewById(i12)) == null) {
            z11 = false;
        } else if (i11 > 0) {
            viewFindViewById2.setTranslationY(i11);
            z11 = true;
        } else {
            if (viewFindViewById2.getTranslationY() > 0.0f) {
                viewFindViewById2.setTranslationY(0.0f);
            }
            z11 = false;
        }
        if (i13 == -1 || (viewFindViewById = this.f137796b.findViewById(i13)) == null) {
            z12 = z11;
        } else if (i11 < 0) {
            viewFindViewById.setTranslationY(i11);
        } else {
            if (viewFindViewById.getTranslationY() < 0.0f) {
                viewFindViewById.setTranslationY(0.0f);
            }
            z12 = z11;
        }
        if (z12) {
            this.f137796b.setTranslationY(0.0f);
        } else {
            this.f137796b.setTranslationY(i11);
        }
        View view = this.f137798d;
        if (view != null) {
            view.setTranslationY(Math.max(0, i11));
        }
        View view2 = this.f137799e;
        if (view2 != null) {
            view2.setTranslationY(Math.min(0, i11));
        }
    }

    @Override // i20.InterfaceC33808a
    /* renamed from: a */
    public void mo136840a(boolean z11, boolean z12) {
        this.f137801g = z11;
        this.f137802h = z12;
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: b */
    public void mo133003b(boolean z11) {
        this.f137803i.f132497c = z11;
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: c */
    public void mo133004c(InterfaceC33818k interfaceC33818k) {
        if (interfaceC33818k instanceof C35033a) {
            this.f137803i = (C35033a) interfaceC33818k;
        } else {
            this.f137803i.f132496b = interfaceC33818k;
        }
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: d */
    public void mo133005d(MotionEvent motionEvent) {
        PointF pointF = new PointF(motionEvent.getX(), motionEvent.getY());
        pointF.offset(-this.f137795a.getLeft(), -this.f137795a.getTop());
        View view = this.f137797c;
        View view2 = this.f137795a;
        if (view != view2) {
            this.f137797c = m153509l(view2, pointF, view);
        }
        if (this.f137797c == this.f137795a) {
            this.f137803i.f132495a = null;
        } else {
            this.f137803i.f132495a = pointF;
        }
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: e */
    public ValueAnimator.AnimatorUpdateListener mo133006e(int i11) {
        View view = this.f137797c;
        if (view == null || i11 == 0) {
            return null;
        }
        if ((i11 >= 0 || !view.canScrollVertically(1)) && (i11 <= 0 || !this.f137797c.canScrollVertically(-1))) {
            return null;
        }
        this.f137800f = i11;
        return this;
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: g */
    public void mo133008g(InterfaceC32702f interfaceC32702f, View view, View view2) {
        m153508k(this.f137795a, interfaceC32702f);
        if (view == null && view2 == null) {
            return;
        }
        this.f137798d = view;
        this.f137799e = view2;
        FrameLayout frameLayout = new FrameLayout(this.f137795a.getContext());
        int iIndexOfChild = interfaceC32702f.mo121902c().getLayout().indexOfChild(this.f137795a);
        interfaceC32702f.mo121902c().getLayout().removeView(this.f137795a);
        frameLayout.addView(this.f137795a, 0, new ViewGroup.LayoutParams(-1, -1));
        interfaceC32702f.mo121902c().getLayout().addView(frameLayout, iIndexOfChild, this.f137795a.getLayoutParams());
        this.f137795a = frameLayout;
        if (view != null) {
            view.setTag(C30134R.id.srl_tag, "fixed-top");
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            ViewGroup viewGroup = (ViewGroup) view.getParent();
            int iIndexOfChild2 = viewGroup.indexOfChild(view);
            viewGroup.removeView(view);
            layoutParams.height = InterpolatorC35245b.m140262h(view);
            viewGroup.addView(new Space(this.f137795a.getContext()), iIndexOfChild2, layoutParams);
            frameLayout.addView(view, 1, layoutParams);
        }
        if (view2 != null) {
            view2.setTag(C30134R.id.srl_tag, "fixed-bottom");
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            ViewGroup viewGroup2 = (ViewGroup) view2.getParent();
            int iIndexOfChild3 = viewGroup2.indexOfChild(view2);
            viewGroup2.removeView(view2);
            FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(layoutParams2);
            layoutParams2.height = InterpolatorC35245b.m140262h(view2);
            viewGroup2.addView(new Space(this.f137795a.getContext()), iIndexOfChild3, layoutParams2);
            layoutParams3.gravity = 80;
            frameLayout.addView(view2, 1, layoutParams3);
        }
    }

    @Override // e20.InterfaceC32698b
    @NonNull
    public View getView() {
        return this.f137795a;
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: h */
    public boolean mo133009h() {
        return this.f137802h && this.f137803i.mo136853a(this.f137795a);
    }

    @Override // e20.InterfaceC32698b
    @NonNull
    /* renamed from: i */
    public View mo133010i() {
        return this.f137797c;
    }

    @Override // e20.InterfaceC32698b
    /* renamed from: j */
    public boolean mo133011j() {
        return this.f137801g && this.f137803i.mo136854b(this.f137795a);
    }

    /* renamed from: k */
    public void m153508k(View view, InterfaceC32702f interfaceC32702f) {
        boolean zIsInEditMode = this.f137795a.isInEditMode();
        View view2 = null;
        while (true) {
            if (view2 != null && (!(view2 instanceof NestedScrollingParent) || (view2 instanceof NestedScrollingChild))) {
                break;
            }
            view = m153510m(view, view2 == null);
            if (view == view2) {
                break;
            }
            if (!zIsInEditMode) {
                C35244a.m140254a(view, interfaceC32702f, this);
            }
            view2 = view;
        }
        if (view2 != null) {
            this.f137797c = view2;
        }
    }

    /* renamed from: l */
    public View m153509l(View view, PointF pointF, View view2) {
        if ((view instanceof ViewGroup) && pointF != null) {
            ViewGroup viewGroup = (ViewGroup) view;
            PointF pointF2 = new PointF();
            for (int childCount = viewGroup.getChildCount(); childCount > 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount - 1);
                if (InterpolatorC35245b.m140261g(viewGroup, childAt, pointF.x, pointF.y, pointF2)) {
                    if (!(childAt instanceof ViewPager) && InterpolatorC35245b.m140259e(childAt)) {
                        return childAt;
                    }
                    pointF.offset(pointF2.x, pointF2.y);
                    View viewM153509l = m153509l(childAt, pointF, view2);
                    pointF.offset(-pointF2.x, -pointF2.y);
                    return viewM153509l;
                }
            }
        }
        return view2;
    }

    /* renamed from: m */
    public View m153510m(View view, boolean z11) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(view);
        View view2 = null;
        while (linkedList.size() > 0 && view2 == null) {
            View view3 = (View) linkedList.poll();
            if (view3 != null) {
                if ((z11 || view3 != view) && InterpolatorC35245b.m140259e(view3)) {
                    view2 = view3;
                } else if (view3 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) view3;
                    for (int i11 = 0; i11 < viewGroup.getChildCount(); i11++) {
                        linkedList.add(viewGroup.getChildAt(i11));
                    }
                }
            }
        }
        return view2 == null ? view : view2;
    }

    public C37309a(@NonNull View view) {
        this.f137797c = view;
        this.f137796b = view;
        this.f137795a = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        try {
            float scaleY = (iIntValue - this.f137800f) * this.f137797c.getScaleY();
            View view = this.f137797c;
            if (view instanceof AbsListView) {
                InterpolatorC35245b.m140264j((AbsListView) view, (int) scaleY);
            } else {
                view.scrollBy(0, (int) scaleY);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        this.f137800f = iIntValue;
    }
}
