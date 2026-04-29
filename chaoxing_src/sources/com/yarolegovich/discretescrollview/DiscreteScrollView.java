package com.yarolegovich.discretescrollview;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;
import com.toofifi.mobile.C30454R;
import com.yarolegovich.discretescrollview.C32278a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p30.InterfaceC38901a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DiscreteScrollView extends RecyclerView {

    /* renamed from: e */
    public static final int f124508e;

    /* renamed from: a */
    public C32278a f124509a;

    /* renamed from: b */
    public List<InterfaceC32276c> f124510b;

    /* renamed from: c */
    public List<InterfaceC32275b> f124511c;

    /* renamed from: d */
    public boolean f124512d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DiscreteScrollView$b */
    public interface InterfaceC32275b<T extends RecyclerView.ViewHolder> {
        /* renamed from: a */
        void m131543a(@Nullable T t11, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DiscreteScrollView$c */
    public interface InterfaceC32276c<T extends RecyclerView.ViewHolder> {
        /* renamed from: a */
        void m131544a(@NonNull T t11, int i11);

        /* renamed from: b */
        void m131545b(@NonNull T t11, int i11);

        /* renamed from: c */
        void m131546c(float f11, int i11, int i12, @Nullable T t11, @Nullable T t12);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.yarolegovich.discretescrollview.DiscreteScrollView$d */
    public class C32277d implements C32278a.c {
        public C32277d() {
        }
    }

    public DiscreteScrollView(Context context) {
        super(context);
        m131542d(null);
    }

    public void setClampTransformProgressAfter(@IntRange(from = 1) int i11) {
        if (i11 <= 1) {
            throw new IllegalArgumentException("must be >= 1");
        }
        this.f124509a.m131561J(i11);
    }

    static {
        DSVOrientation dSVOrientation = DSVOrientation.HORIZONTAL;
        f124508e = 0;
    }

    public DiscreteScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m131542d(attributeSet);
    }

    /* renamed from: e */
    public static void m131534e(DiscreteScrollView discreteScrollView) {
        if (discreteScrollView.f124511c.isEmpty()) {
            return;
        }
        int i11 = discreteScrollView.f124509a.f124525k;
        RecyclerView.ViewHolder viewHolderM131541a = discreteScrollView.m131541a(i11);
        Iterator<InterfaceC32275b> it = discreteScrollView.f124511c.iterator();
        while (it.hasNext()) {
            it.next().m131543a(viewHolderM131541a, i11);
        }
    }

    /* renamed from: f */
    public static void m131535f(DiscreteScrollView discreteScrollView, float f11, int i11, int i12, RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2) {
        Iterator<InterfaceC32276c> it = discreteScrollView.f124510b.iterator();
        while (it.hasNext()) {
            it.next().m131546c(f11, i11, i12, viewHolder, viewHolder2);
        }
    }

    /* renamed from: g */
    public static void m131536g(DiscreteScrollView discreteScrollView, RecyclerView.ViewHolder viewHolder, int i11) {
        Iterator<InterfaceC32276c> it = discreteScrollView.f124510b.iterator();
        while (it.hasNext()) {
            it.next().m131544a(viewHolder, i11);
        }
    }

    /* renamed from: j */
    public static void m131539j(DiscreteScrollView discreteScrollView, RecyclerView.ViewHolder viewHolder, int i11) {
        Iterator<InterfaceC32276c> it = discreteScrollView.f124510b.iterator();
        while (it.hasNext()) {
            it.next().m131545b(viewHolder, i11);
        }
    }

    /* renamed from: k */
    public static void m131540k(DiscreteScrollView discreteScrollView, RecyclerView.ViewHolder viewHolder, int i11) {
        Iterator<InterfaceC32275b> it = discreteScrollView.f124511c.iterator();
        while (it.hasNext()) {
            it.next().m131543a(viewHolder, i11);
        }
    }

    @Nullable
    /* renamed from: a */
    public RecyclerView.ViewHolder m131541a(int i11) {
        View viewFindViewByPosition = this.f124509a.findViewByPosition(i11);
        if (viewFindViewByPosition != null) {
            return getChildViewHolder(viewFindViewByPosition);
        }
        return null;
    }

    /* renamed from: d */
    public final void m131542d(AttributeSet attributeSet) {
        this.f124510b = new ArrayList();
        this.f124511c = new ArrayList();
        int i11 = f124508e;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, C30454R.styleable.DiscreteScrollView);
            i11 = typedArrayObtainStyledAttributes.getInt(C30454R.styleable.DiscreteScrollView_dsv_orientation, i11);
            typedArrayObtainStyledAttributes.recycle();
        }
        this.f124512d = getOverScrollMode() != 2;
        C32278a c32278a = new C32278a(getContext(), new C32277d(), DSVOrientation.values()[i11]);
        this.f124509a = c32278a;
        setLayoutManager(c32278a);
    }

    public int getCurrentItem() {
        return this.f124509a.f124525k;
    }

    public void setItemTransformer(InterfaceC38901a interfaceC38901a) {
        this.f124509a.m131552A(interfaceC38901a);
    }

    public void setItemTransitionTimeMillis(@IntRange(from = 10) int i11) {
        this.f124509a.m131560I(i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public void setLayoutManager(RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof C32278a) {
            super.setLayoutManager(layoutManager);
        }
    }

    public void setOffscreenItems(int i11) {
        this.f124509a.m131568u(i11);
    }

    public void setOrientation(DSVOrientation dSVOrientation) {
        this.f124509a.m131573z(dSVOrientation);
    }

    public void setOverScrollEnabled(boolean z11) {
        this.f124512d = z11;
        setOverScrollMode(2);
    }

    public void setSlideOnFling(boolean z11) {
        this.f124509a.m131553B(z11);
    }

    public void setSlideOnFlingThreshold(int i11) {
        this.f124509a.m131558G(i11);
    }

    public DiscreteScrollView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m131542d(attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView
    public boolean fling(int i11, int i12) {
        boolean zFling = super.fling(i11, i12);
        if (zFling) {
            this.f124509a.m131569v(i11, i12);
            return zFling;
        }
        this.f124509a.m131557F();
        return zFling;
    }
}
