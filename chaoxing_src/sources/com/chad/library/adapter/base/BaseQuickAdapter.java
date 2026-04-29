package com.chad.library.adapter.base;

import android.animation.Animator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.IdRes;
import androidx.annotation.IntRange;
import androidx.annotation.LayoutRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.chad.library.adapter.base.BaseViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import p596g4.C33231a;
import p596g4.C33233c;
import p596g4.C33234d;
import p596g4.C33235e;
import p596g4.C33236f;
import p596g4.InterfaceC33232b;
import p614h4.InterfaceC33539b;
import p645i4.AbstractC33827a;
import p645i4.C33828b;
import p673j4.AbstractC35038a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public abstract class BaseQuickAdapter<T, K extends BaseViewHolder> extends RecyclerView.Adapter<K> {

    /* renamed from: L */
    public static final int f16704L = 1;

    /* renamed from: M */
    public static final int f16705M = 2;

    /* renamed from: N */
    public static final int f16706N = 3;

    /* renamed from: O */
    public static final int f16707O = 4;

    /* renamed from: P */
    public static final int f16708P = 5;

    /* renamed from: Q */
    public static final String f16709Q = "BaseQuickAdapter";

    /* renamed from: R */
    public static final int f16710R = 273;

    /* renamed from: S */
    public static final int f16711S = 546;

    /* renamed from: T */
    public static final int f16712T = 819;

    /* renamed from: U */
    public static final int f16713U = 1365;

    /* renamed from: A */
    public List<T> f16714A;

    /* renamed from: B */
    public RecyclerView f16715B;

    /* renamed from: C */
    public boolean f16716C;

    /* renamed from: D */
    public boolean f16717D;

    /* renamed from: E */
    public InterfaceC5639o f16718E;

    /* renamed from: F */
    public int f16719F;

    /* renamed from: G */
    public boolean f16720G;

    /* renamed from: H */
    public boolean f16721H;

    /* renamed from: I */
    public InterfaceC5638n f16722I;

    /* renamed from: J */
    public AbstractC35038a<T> f16723J;

    /* renamed from: K */
    public int f16724K;

    /* renamed from: a */
    public boolean f16725a;

    /* renamed from: b */
    public boolean f16726b;

    /* renamed from: c */
    public boolean f16727c;

    /* renamed from: d */
    public AbstractC33827a f16728d;

    /* renamed from: e */
    public InterfaceC5637m f16729e;

    /* renamed from: f */
    public boolean f16730f;

    /* renamed from: g */
    public InterfaceC5635k f16731g;

    /* renamed from: h */
    public InterfaceC5636l f16732h;

    /* renamed from: i */
    public InterfaceC5633i f16733i;

    /* renamed from: j */
    public InterfaceC5634j f16734j;

    /* renamed from: k */
    public boolean f16735k;

    /* renamed from: l */
    public boolean f16736l;

    /* renamed from: m */
    public Interpolator f16737m;

    /* renamed from: n */
    public int f16738n;

    /* renamed from: o */
    public int f16739o;

    /* renamed from: p */
    public InterfaceC33232b f16740p;

    /* renamed from: q */
    public InterfaceC33232b f16741q;

    /* renamed from: r */
    public LinearLayout f16742r;

    /* renamed from: s */
    public LinearLayout f16743s;

    /* renamed from: t */
    public FrameLayout f16744t;

    /* renamed from: u */
    public boolean f16745u;

    /* renamed from: v */
    public boolean f16746v;

    /* renamed from: w */
    public boolean f16747w;

    /* renamed from: x */
    public Context f16748x;

    /* renamed from: y */
    public int f16749y;

    /* renamed from: z */
    public LayoutInflater f16750z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$a */
    public class RunnableC5625a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ LinearLayoutManager val$linearLayoutManager;

        public RunnableC5625a(LinearLayoutManager linearLayoutManager) {
            this.val$linearLayoutManager = linearLayoutManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$linearLayoutManager.findLastCompletelyVisibleItemPosition() + 1 != BaseQuickAdapter.this.getItemCount()) {
                BaseQuickAdapter.this.m18616q1(true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$b */
    public class RunnableC5626b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ StaggeredGridLayoutManager val$staggeredGridLayoutManager;

        public RunnableC5626b(StaggeredGridLayoutManager staggeredGridLayoutManager) {
            this.val$staggeredGridLayoutManager = staggeredGridLayoutManager;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            int[] iArr = new int[this.val$staggeredGridLayoutManager.getSpanCount()];
            this.val$staggeredGridLayoutManager.findLastCompletelyVisibleItemPositions(iArr);
            if (BaseQuickAdapter.this.m18515A0(iArr) + 1 != BaseQuickAdapter.this.getItemCount()) {
                BaseQuickAdapter.this.m18616q1(true);
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$c */
    public class ViewOnClickListenerC5627c implements View.OnClickListener {
        public ViewOnClickListenerC5627c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (BaseQuickAdapter.this.f16728d.m136881e() == 3) {
                BaseQuickAdapter.this.m18569S0();
            }
            if (BaseQuickAdapter.this.f16730f && BaseQuickAdapter.this.f16728d.m136881e() == 4) {
                BaseQuickAdapter.this.m18569S0();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$d */
    public class C5628d extends GridLayoutManager.SpanSizeLookup {

        /* renamed from: a */
        public final /* synthetic */ GridLayoutManager f16752a;

        public C5628d(GridLayoutManager gridLayoutManager) {
            this.f16752a = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            int itemViewType = BaseQuickAdapter.this.getItemViewType(i11);
            if (itemViewType == 273 && BaseQuickAdapter.this.m18539I0()) {
                return 1;
            }
            if (itemViewType == 819 && BaseQuickAdapter.this.m18536H0()) {
                return 1;
            }
            if (BaseQuickAdapter.this.f16722I != null) {
                return BaseQuickAdapter.this.mo18533G0(itemViewType) ? this.f16752a.getSpanCount() : BaseQuickAdapter.this.f16722I.m18648a(this.f16752a, i11 - BaseQuickAdapter.this.m18604k0());
            }
            if (BaseQuickAdapter.this.mo18533G0(itemViewType)) {
                return this.f16752a.getSpanCount();
            }
            return 1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$e */
    public class ViewOnClickListenerC5629e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ BaseViewHolder f16754a;

        public ViewOnClickListenerC5629e(BaseViewHolder baseViewHolder) {
            this.f16754a = baseViewHolder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            BaseQuickAdapter.this.m18540I1(view, this.f16754a.getLayoutPosition() - BaseQuickAdapter.this.m18604k0());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$f */
    public class ViewOnLongClickListenerC5630f implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ BaseViewHolder f16756a;

        public ViewOnLongClickListenerC5630f(BaseViewHolder baseViewHolder) {
            this.f16756a = baseViewHolder;
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            boolean zM18546K1 = BaseQuickAdapter.this.m18546K1(view, this.f16756a.getLayoutPosition() - BaseQuickAdapter.this.m18604k0());
            NBSActionInstrumentation.onLongClickEventExit();
            return zM18546K1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$g */
    public class RunnableC5631g implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC5631g() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            BaseQuickAdapter.this.f16729e.mo18647m0();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$h */
    public @interface InterfaceC5632h {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$i */
    public interface InterfaceC5633i {
        /* renamed from: a */
        void m18643a(BaseQuickAdapter baseQuickAdapter, View view, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$j */
    public interface InterfaceC5634j {
        /* renamed from: a */
        boolean m18644a(BaseQuickAdapter baseQuickAdapter, View view, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$k */
    public interface InterfaceC5635k {
        /* renamed from: a */
        void mo18645a(BaseQuickAdapter baseQuickAdapter, View view, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$l */
    public interface InterfaceC5636l {
        /* renamed from: a */
        boolean mo18646a(BaseQuickAdapter baseQuickAdapter, View view, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$m */
    public interface InterfaceC5637m {
        /* renamed from: m0 */
        void mo18647m0();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$n */
    public interface InterfaceC5638n {
        /* renamed from: a */
        int m18648a(GridLayoutManager gridLayoutManager, int i11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chad.library.adapter.base.BaseQuickAdapter$o */
    public interface InterfaceC5639o {
        /* renamed from: a */
        void m18649a();
    }

    public BaseQuickAdapter(@LayoutRes int i11, @Nullable List<T> list) {
        this.f16725a = false;
        this.f16726b = false;
        this.f16727c = false;
        this.f16728d = new C33828b();
        this.f16730f = false;
        this.f16735k = true;
        this.f16736l = false;
        this.f16737m = new LinearInterpolator();
        this.f16738n = 300;
        this.f16739o = -1;
        this.f16741q = new C33231a();
        this.f16745u = true;
        this.f16719F = 1;
        this.f16724K = 1;
        this.f16714A = list == null ? new ArrayList<>() : list;
        if (i11 != 0) {
            this.f16749y = i11;
        }
    }

    /* renamed from: A0 */
    public final int m18515A0(int[] iArr) {
        int i11 = -1;
        if (iArr != null && iArr.length != 0) {
            for (int i12 : iArr) {
                if (i12 > i11) {
                    i11 = i12;
                }
            }
        }
        return i11;
    }

    /* renamed from: B */
    public int m18517B(View view) {
        return m18520C(view, -1);
    }

    /* renamed from: C */
    public int m18520C(View view, int i11) {
        return m18523D(view, i11, 1);
    }

    @Nullable
    /* renamed from: C0 */
    public View m18521C0(RecyclerView recyclerView, int i11, @IdRes int i12) {
        BaseViewHolder baseViewHolder;
        if (recyclerView == null || (baseViewHolder = (BaseViewHolder) recyclerView.findViewHolderForLayoutPosition(i11)) == null) {
            return null;
        }
        return baseViewHolder.m18688t(i12);
    }

    /* renamed from: D0 */
    public final boolean m18524D0(InterfaceC33539b interfaceC33539b) {
        List<T> listMo135756a;
        return (interfaceC33539b == null || (listMo135756a = interfaceC33539b.mo135756a()) == null || listMo135756a.size() <= 0) ? false : true;
    }

    /* renamed from: J */
    public int m18541J(@IntRange(from = 0) int i11) {
        return m18547L(i11, true, true);
    }

    /* renamed from: K */
    public int m18544K(@IntRange(from = 0) int i11, boolean z11) {
        return m18547L(i11, z11, true);
    }

    /* renamed from: N */
    public abstract void mo18553N(K k11, T t11);

    /* renamed from: O1 */
    public void m18558O1(int i11) {
        if (i11 > 1) {
            this.f16724K = i11;
        }
    }

    /* renamed from: P0 */
    public void m18560P0() {
        m18563Q0(false);
    }

    /* renamed from: S */
    public void m18568S(RecyclerView recyclerView) {
        RecyclerView.LayoutManager layoutManager;
        m18616q1(false);
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null) {
            return;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            recyclerView.postDelayed(new RunnableC5625a((LinearLayoutManager) layoutManager), 50L);
        } else if (layoutManager instanceof StaggeredGridLayoutManager) {
            recyclerView.postDelayed(new RunnableC5626b((StaggeredGridLayoutManager) layoutManager), 50L);
        }
    }

    /* renamed from: U */
    public int m18573U(@IntRange(from = 0) int i11) {
        return m18578W(i11, true, true);
    }

    /* renamed from: V */
    public int m18575V(@IntRange(from = 0) int i11, boolean z11) {
        return m18578W(i11, z11, true);
    }

    /* renamed from: X */
    public int m18580X(int i11, boolean z11) {
        return m18582Y(i11, true, !z11);
    }

    /* renamed from: X0 */
    public void m18581X0() {
        this.f16736l = true;
    }

    /* renamed from: Y0 */
    public void m18583Y0(int i11) {
        this.f16736l = true;
        this.f16740p = null;
        if (i11 == 1) {
            this.f16741q = new C33231a();
            return;
        }
        if (i11 == 2) {
            this.f16741q = new C33233c();
            return;
        }
        if (i11 == 3) {
            this.f16741q = new C33234d();
        } else if (i11 == 4) {
            this.f16741q = new C33235e();
        } else {
            if (i11 != 5) {
                return;
            }
            this.f16741q = new C33236f();
        }
    }

    /* renamed from: Z0 */
    public void m18585Z0(InterfaceC33232b interfaceC33232b) {
        this.f16736l = true;
        this.f16740p = interfaceC33232b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    /* renamed from: r1 */
    public int m18618r1(View view) {
        return m18624t1(view, 0, 1);
    }

    /* renamed from: s1 */
    public int m18621s1(View view, int i11) {
        return m18624t1(view, i11, 1);
    }

    /* renamed from: w1 */
    public void m18633w1(boolean z11) {
        m18636x1(z11, false);
    }

    /* renamed from: y */
    public int m18637y(View view) {
        return m18514A(view, -1, 1);
    }

    /* renamed from: y1 */
    public int m18639y1(View view) {
        return m18516A1(view, 0, 1);
    }

    /* renamed from: z */
    public int m18640z(View view, int i11) {
        return m18514A(view, i11, 1);
    }

    /* renamed from: z1 */
    public int m18642z1(View view, int i11) {
        return m18516A1(view, i11, 1);
    }

    /* renamed from: o0 */
    private int m18510o0(T t11) {
        List<T> list;
        if (t11 == null || (list = this.f16714A) == null || list.isEmpty()) {
            return -1;
        }
        return this.f16714A.indexOf(t11);
    }

    /* renamed from: A */
    public int m18514A(View view, int i11, int i12) {
        int iM18598h0;
        if (this.f16743s == null) {
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            this.f16743s = linearLayout;
            if (i12 == 1) {
                linearLayout.setOrientation(1);
                this.f16743s.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            } else {
                linearLayout.setOrientation(0);
                this.f16743s.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
            }
        }
        int childCount = this.f16743s.getChildCount();
        if (i11 < 0 || i11 > childCount) {
            i11 = childCount;
        }
        this.f16743s.addView(view, i11);
        if (this.f16743s.getChildCount() == 1 && (iM18598h0 = m18598h0()) != -1) {
            notifyItemInserted(iM18598h0);
        }
        return i11;
    }

    /* renamed from: A1 */
    public int m18516A1(View view, int i11, int i12) {
        LinearLayout linearLayout = this.f16742r;
        if (linearLayout == null || linearLayout.getChildCount() <= i11) {
            return m18523D(view, i11, i12);
        }
        this.f16742r.removeViewAt(i11);
        this.f16742r.addView(view, i11);
        return i11;
    }

    /* renamed from: B1 */
    public void m18519B1(boolean z11) {
        this.f16720G = z11;
    }

    /* renamed from: C1 */
    public void m18522C1(AbstractC33827a abstractC33827a) {
        this.f16728d = abstractC33827a;
    }

    /* renamed from: D */
    public int m18523D(View view, int i11, int i12) {
        int iM18606l0;
        if (this.f16742r == null) {
            LinearLayout linearLayout = new LinearLayout(view.getContext());
            this.f16742r = linearLayout;
            if (i12 == 1) {
                linearLayout.setOrientation(1);
                this.f16742r.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            } else {
                linearLayout.setOrientation(0);
                this.f16742r.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
            }
        }
        int childCount = this.f16742r.getChildCount();
        if (i11 < 0 || i11 > childCount) {
            i11 = childCount;
        }
        this.f16742r.addView(view, i11);
        if (this.f16742r.getChildCount() == 1 && (iM18606l0 = m18606l0()) != -1) {
            notifyItemInserted(iM18606l0);
        }
        return i11;
    }

    /* renamed from: D1 */
    public void m18525D1(AbstractC35038a<T> abstractC35038a) {
        this.f16723J = abstractC35038a;
    }

    /* renamed from: E0 */
    public boolean m18527E0(T t11) {
        return t11 != null && (t11 instanceof InterfaceC33539b);
    }

    /* renamed from: E1 */
    public void m18528E1(@Nullable List<T> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f16714A = list;
        if (this.f16729e != null) {
            this.f16725a = true;
            this.f16726b = true;
            this.f16727c = false;
            this.f16728d.m136885j(1);
        }
        this.f16739o = -1;
        notifyDataSetChanged();
    }

    /* renamed from: F0 */
    public void m18530F0(boolean z11) {
        this.f16735k = z11;
    }

    /* renamed from: F1 */
    public void m18531F1(int i11) {
        this.f16739o = i11;
    }

    /* renamed from: G0 */
    public boolean mo18533G0(int i11) {
        return i11 == 1365 || i11 == 273 || i11 == 819 || i11 == 546;
    }

    /* renamed from: G1 */
    public void m18534G1(InterfaceC5633i interfaceC5633i) {
        this.f16733i = interfaceC5633i;
    }

    /* renamed from: H */
    public final void m18535H(BaseViewHolder baseViewHolder) {
        View view;
        if (baseViewHolder == null || (view = baseViewHolder.itemView) == null) {
            return;
        }
        if (m18632w0() != null) {
            view.setOnClickListener(new ViewOnClickListenerC5629e(baseViewHolder));
        }
        if (m18635x0() != null) {
            view.setOnLongClickListener(new ViewOnLongClickListenerC5630f(baseViewHolder));
        }
    }

    /* renamed from: H0 */
    public boolean m18536H0() {
        return this.f16721H;
    }

    /* renamed from: H1 */
    public void m18537H1(InterfaceC5634j interfaceC5634j) {
        this.f16734j = interfaceC5634j;
    }

    /* renamed from: I0 */
    public boolean m18539I0() {
        return this.f16720G;
    }

    /* renamed from: J0 */
    public boolean m18542J0() {
        return this.f16726b;
    }

    /* renamed from: J1 */
    public void m18543J1(@Nullable InterfaceC5635k interfaceC5635k) {
        this.f16731g = interfaceC5635k;
    }

    /* renamed from: K0 */
    public boolean m18545K0() {
        return this.f16727c;
    }

    /* renamed from: L0 */
    public boolean m18548L0() {
        return this.f16716C;
    }

    /* renamed from: L1 */
    public void m18549L1(InterfaceC5636l interfaceC5636l) {
        this.f16732h = interfaceC5636l;
    }

    /* renamed from: M */
    public final void m18550M(int i11) {
        List<T> list = this.f16714A;
        if ((list == null ? 0 : list.size()) == i11) {
            notifyDataSetChanged();
        }
    }

    /* renamed from: M0 */
    public boolean m18551M0() {
        return this.f16717D;
    }

    /* renamed from: N0 */
    public void m18554N0(boolean z11) {
        this.f16745u = z11;
    }

    /* renamed from: P1 */
    public final void m18561P1(RecyclerView recyclerView) {
        this.f16715B = recyclerView;
    }

    /* renamed from: Q1 */
    public void m18564Q1(InterfaceC5638n interfaceC5638n) {
        this.f16722I = interfaceC5638n;
    }

    /* renamed from: R1 */
    public void m18567R1(int i11) {
        this.f16719F = i11;
    }

    /* renamed from: S0 */
    public void m18569S0() {
        if (this.f16728d.m136881e() == 2) {
            return;
        }
        this.f16728d.m136885j(1);
        notifyItemChanged(m18617r0());
    }

    /* renamed from: S1 */
    public void m18570S1(boolean z11) {
        this.f16716C = z11;
    }

    /* renamed from: T */
    public void m18571T(boolean z11) {
        this.f16730f = z11;
    }

    /* renamed from: T1 */
    public void m18572T1(InterfaceC5639o interfaceC5639o) {
        this.f16718E = interfaceC5639o;
    }

    /* renamed from: U0 */
    public K mo18500U0(ViewGroup viewGroup, int i11) {
        int iM139066e = this.f16749y;
        AbstractC35038a<T> abstractC35038a = this.f16723J;
        if (abstractC35038a != null) {
            iM139066e = abstractC35038a.m139066e(i11);
        }
        return (K) m18559P(viewGroup, iM139066e);
    }

    /* renamed from: U1 */
    public void m18574U1(boolean z11) {
        this.f16717D = z11;
    }

    /* renamed from: V1 */
    public void m18577V1(Animator animator, int i11) {
        animator.setDuration(this.f16738n).start();
        animator.setInterpolator(this.f16737m);
    }

    /* renamed from: Z */
    public void m18584Z() {
        for (int size = (this.f16714A.size() - 1) + m18604k0(); size >= m18604k0(); size--) {
            m18582Y(size, false, false);
        }
    }

    @NonNull
    /* renamed from: a0 */
    public List<T> m18586a0() {
        return this.f16714A;
    }

    /* renamed from: a1 */
    public final void m18587a1(InterfaceC5637m interfaceC5637m) {
        this.f16729e = interfaceC5637m;
        this.f16725a = true;
        this.f16726b = true;
        this.f16727c = false;
    }

    /* renamed from: b0 */
    public int mo18506b0(int i11) {
        AbstractC35038a<T> abstractC35038a = this.f16723J;
        return abstractC35038a != null ? abstractC35038a.m139065c(this.f16714A, i11) : super.getItemViewType(i11);
    }

    /* renamed from: c0 */
    public View m18589c0() {
        return this.f16744t;
    }

    /* renamed from: d0 */
    public int m18591d0() {
        FrameLayout frameLayout = this.f16744t;
        return (frameLayout == null || frameLayout.getChildCount() == 0 || !this.f16745u || this.f16714A.size() != 0) ? 0 : 1;
    }

    /* renamed from: e1 */
    public void mo18507e1(@IntRange(from = 0) int i11) {
        this.f16714A.remove(i11);
        int iM18604k0 = i11 + m18604k0();
        notifyItemRemoved(iM18604k0);
        m18550M(0);
        notifyItemRangeChanged(iM18604k0, this.f16714A.size() - iM18604k0);
    }

    /* renamed from: f0 */
    public LinearLayout m18594f0() {
        return this.f16743s;
    }

    /* renamed from: g0 */
    public int m18596g0() {
        LinearLayout linearLayout = this.f16743s;
        return (linearLayout == null || linearLayout.getChildCount() == 0) ? 0 : 1;
    }

    @Nullable
    public T getItem(@IntRange(from = 0) int i11) {
        if (i11 < 0 || i11 >= this.f16714A.size()) {
            return null;
        }
        return this.f16714A.get(i11);
    }

    /* renamed from: j0 */
    public LinearLayout m18602j0() {
        return this.f16742r;
    }

    /* renamed from: j1 */
    public void m18603j1(@NonNull Collection<? extends T> collection) {
        List<T> list = this.f16714A;
        if (collection != list) {
            list.clear();
            this.f16714A.addAll(collection);
        }
        notifyDataSetChanged();
    }

    /* renamed from: k0 */
    public int m18604k0() {
        LinearLayout linearLayout = this.f16742r;
        return (linearLayout == null || linearLayout.getChildCount() == 0) ? 0 : 1;
    }

    /* renamed from: l1 */
    public void m18607l1(@IntRange(from = 0) int i11, @NonNull T t11) {
        this.f16714A.set(i11, t11);
        notifyItemChanged(i11 + m18604k0());
    }

    /* renamed from: m1 */
    public void m18609m1(int i11) {
        this.f16738n = i11;
    }

    /* renamed from: p0 */
    public View m18613p0(@LayoutRes int i11, ViewGroup viewGroup) {
        return this.f16750z.inflate(i11, viewGroup, false);
    }

    /* renamed from: p1 */
    public void m18614p1(View view) {
        boolean z11;
        if (this.f16744t == null) {
            this.f16744t = new FrameLayout(view.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams.width = layoutParams2.width;
                layoutParams.height = layoutParams2.height;
            }
            this.f16744t.setLayoutParams(layoutParams);
            z11 = true;
        } else {
            z11 = false;
        }
        this.f16744t.removeAllViews();
        this.f16744t.addView(view);
        this.f16745u = true;
        if (z11 && m18591d0() == 1) {
            notifyItemInserted((!this.f16746v || m18604k0() == 0) ? 0 : 1);
        }
    }

    /* renamed from: q0 */
    public int m18615q0() {
        if (this.f16729e == null || !this.f16726b) {
            return 0;
        }
        return ((this.f16725a || !this.f16728d.m136883h()) && this.f16714A.size() != 0) ? 1 : 0;
    }

    /* renamed from: s0 */
    public final K m18620s0(ViewGroup viewGroup) {
        K k11 = (K) m18556O(m18613p0(this.f16728d.mo74628b(), viewGroup));
        k11.itemView.setOnClickListener(new ViewOnClickListenerC5627c());
        return k11;
    }

    /* renamed from: t */
    public final void m18622t(RecyclerView.ViewHolder viewHolder) {
        if (this.f16736l) {
            if (!this.f16735k || viewHolder.getLayoutPosition() > this.f16739o) {
                InterfaceC33232b interfaceC33232b = this.f16740p;
                if (interfaceC33232b == null) {
                    interfaceC33232b = this.f16741q;
                }
                for (Animator animator : interfaceC33232b.mo134916a(viewHolder.itemView)) {
                    m18577V1(animator, viewHolder.getLayoutPosition());
                }
                this.f16739o = viewHolder.getLayoutPosition();
            }
        }
    }

    /* renamed from: t0 */
    public AbstractC35038a<T> m18623t0() {
        return this.f16723J;
    }

    /* renamed from: t1 */
    public int m18624t1(View view, int i11, int i12) {
        LinearLayout linearLayout = this.f16743s;
        if (linearLayout == null || linearLayout.getChildCount() <= i11) {
            return m18514A(view, i11, i12);
        }
        this.f16743s.removeViewAt(i11);
        this.f16743s.addView(view, i11);
        return i11;
    }

    /* renamed from: u */
    public void m18625u(@IntRange(from = 0) int i11, @NonNull T t11) {
        this.f16714A.add(i11, t11);
        notifyItemInserted(i11 + m18604k0());
        m18550M(1);
    }

    @Nullable
    /* renamed from: u0 */
    public final InterfaceC5633i m18626u0() {
        return this.f16733i;
    }

    /* renamed from: u1 */
    public void m18627u1(boolean z11) {
        this.f16721H = z11;
    }

    /* renamed from: v */
    public void m18628v(@IntRange(from = 0) int i11, @NonNull Collection<? extends T> collection) {
        this.f16714A.addAll(i11, collection);
        notifyItemRangeInserted(i11 + m18604k0(), collection.size());
        m18550M(collection.size());
    }

    @Nullable
    /* renamed from: v0 */
    public final InterfaceC5634j m18629v0() {
        return this.f16734j;
    }

    /* renamed from: v1 */
    public void m18630v1(RecyclerView.ViewHolder viewHolder) {
        if (viewHolder.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) viewHolder.itemView.getLayoutParams()).setFullSpan(true);
        }
    }

    /* renamed from: w */
    public void m18631w(@NonNull T t11) {
        this.f16714A.add(t11);
        notifyItemInserted(this.f16714A.size() + m18604k0());
        m18550M(1);
    }

    /* renamed from: w0 */
    public final InterfaceC5635k m18632w0() {
        return this.f16731g;
    }

    /* renamed from: x */
    public void m18634x(@NonNull Collection<? extends T> collection) {
        this.f16714A.addAll(collection);
        notifyItemRangeInserted((this.f16714A.size() - collection.size()) + m18604k0(), collection.size());
        m18550M(collection.size());
    }

    /* renamed from: x0 */
    public final InterfaceC5636l m18635x0() {
        return this.f16732h;
    }

    /* renamed from: x1 */
    public void m18636x1(boolean z11, boolean z12) {
        this.f16746v = z11;
        this.f16747w = z12;
    }

    /* renamed from: z0 */
    public RecyclerView m18641z0() {
        return this.f16715B;
    }

    @Nullable
    /* renamed from: B0 */
    public View m18518B0(int i11, @IdRes int i12) {
        m18538I();
        return m18521C0(m18641z0(), i11, i12);
    }

    /* renamed from: E */
    public final void m18526E(int i11) {
        if (m18615q0() != 0 && i11 >= getItemCount() - this.f16724K && this.f16728d.m136881e() == 1) {
            this.f16728d.m136885j(2);
            if (!this.f16727c) {
                this.f16727c = true;
                if (m18641z0() != null) {
                    m18641z0().post(new RunnableC5631g());
                } else {
                    this.f16729e.mo18647m0();
                }
            }
        }
    }

    /* renamed from: F */
    public final void m18529F(int i11) {
        InterfaceC5639o interfaceC5639o;
        if (m18548L0() && !m18551M0() && i11 <= this.f16719F && (interfaceC5639o = this.f16718E) != null) {
            interfaceC5639o.m18649a();
        }
    }

    /* renamed from: G */
    public void m18532G(RecyclerView recyclerView) {
        if (m18641z0() == null) {
            m18561P1(recyclerView);
            m18641z0().setAdapter(this);
            return;
        }
        throw new RuntimeException("Don't bind twice");
    }

    /* renamed from: I */
    public final void m18538I() {
        if (m18641z0() != null) {
        } else {
            throw new RuntimeException("please bind recyclerView first!");
        }
    }

    /* renamed from: I1 */
    public void m18540I1(View view, int i11) {
        m18632w0().mo18645a(this, view, i11);
    }

    /* renamed from: K1 */
    public boolean m18546K1(View view, int i11) {
        return m18635x0().mo18646a(this, view, i11);
    }

    /* renamed from: L */
    public int m18547L(@IntRange(from = 0) int i11, boolean z11, boolean z12) {
        int iM18604k0 = i11 - m18604k0();
        InterfaceC33539b interfaceC33539bM18593e0 = m18593e0(iM18604k0);
        if (interfaceC33539bM18593e0 == null) {
            return 0;
        }
        int iM18588b1 = m18588b1(iM18604k0);
        interfaceC33539bM18593e0.setExpanded(false);
        int iM18604k02 = iM18604k0 + m18604k0();
        if (z12) {
            if (z11) {
                notifyItemChanged(iM18604k02);
                notifyItemRangeRemoved(iM18604k02 + 1, iM18588b1);
                return iM18588b1;
            }
            notifyDataSetChanged();
        }
        return iM18588b1;
    }

    @Deprecated
    /* renamed from: M1 */
    public void m18552M1(InterfaceC5637m interfaceC5637m) {
        m18587a1(interfaceC5637m);
    }

    /* renamed from: N1 */
    public void m18555N1(InterfaceC5637m interfaceC5637m, RecyclerView recyclerView) {
        m18587a1(interfaceC5637m);
        if (m18641z0() == null) {
            m18561P1(recyclerView);
        }
    }

    /* renamed from: O */
    public K m18556O(View view) {
        K k11;
        Class clsM18610n0 = null;
        for (Class<?> superclass = getClass(); clsM18610n0 == null && superclass != null; superclass = superclass.getSuperclass()) {
            clsM18610n0 = m18610n0(superclass);
        }
        if (clsM18610n0 == null) {
            k11 = (K) new BaseViewHolder(view);
        } else {
            k11 = (K) m18562Q(clsM18610n0, view);
        }
        return k11 != null ? k11 : (K) new BaseViewHolder(view);
    }

    /* renamed from: O0 */
    public void m18557O0() {
        if (m18615q0() == 0) {
            return;
        }
        this.f16727c = false;
        this.f16725a = true;
        this.f16728d.m136885j(1);
        notifyItemChanged(m18617r0());
    }

    /* renamed from: P */
    public K m18559P(ViewGroup viewGroup, int i11) {
        return (K) m18556O(m18613p0(i11, viewGroup));
    }

    /* renamed from: Q */
    public final K m18562Q(Class cls, View view) throws NoSuchMethodException, SecurityException {
        try {
            if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
                Constructor<T> declaredConstructor = cls.getDeclaredConstructor(getClass(), View.class);
                declaredConstructor.setAccessible(true);
                return (K) declaredConstructor.newInstance(this, view);
            }
            Constructor<T> declaredConstructor2 = cls.getDeclaredConstructor(View.class);
            declaredConstructor2.setAccessible(true);
            return (K) declaredConstructor2.newInstance(view);
        } catch (IllegalAccessException e11) {
            e11.printStackTrace();
            return null;
        } catch (InstantiationException e12) {
            e12.printStackTrace();
            return null;
        } catch (NoSuchMethodException e13) {
            e13.printStackTrace();
            return null;
        } catch (InvocationTargetException e14) {
            e14.printStackTrace();
            return null;
        }
    }

    /* renamed from: Q0 */
    public void m18563Q0(boolean z11) {
        if (m18615q0() == 0) {
            return;
        }
        this.f16727c = false;
        this.f16725a = false;
        this.f16728d.m136884i(z11);
        if (z11) {
            notifyItemRemoved(m18617r0());
        } else {
            this.f16728d.m136885j(4);
            notifyItemChanged(m18617r0());
        }
    }

    /* renamed from: R */
    public void m18565R() {
        m18538I();
        m18568S(m18641z0());
    }

    /* renamed from: R0 */
    public void m18566R0() {
        if (m18615q0() == 0) {
            return;
        }
        this.f16727c = false;
        this.f16728d.m136885j(3);
        notifyItemChanged(m18617r0());
    }

    /* renamed from: T0 */
    public void mo18479T0(K k11, int i11) {
        m18529F(i11);
        m18526E(i11);
        int itemViewType = k11.getItemViewType();
        if (itemViewType != 0) {
            if (itemViewType != 273) {
                if (itemViewType != 546) {
                    if (itemViewType != 819 && itemViewType != 1365) {
                        mo18553N(k11, getItem(i11 - m18604k0()));
                        return;
                    }
                    return;
                }
                this.f16728d.mo74627a(k11);
                return;
            }
            return;
        }
        mo18553N(k11, getItem(i11 - m18604k0()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: V0, reason: merged with bridge method [inline-methods] */
    public K onCreateViewHolder(ViewGroup viewGroup, int i11) {
        K k11;
        Context context = viewGroup.getContext();
        this.f16748x = context;
        this.f16750z = LayoutInflater.from(context);
        if (i11 != 273) {
            if (i11 != 546) {
                if (i11 != 819) {
                    if (i11 != 1365) {
                        k11 = (K) mo18500U0(viewGroup, i11);
                        m18535H(k11);
                    } else {
                        k11 = (K) m18556O(this.f16744t);
                    }
                } else {
                    k11 = (K) m18556O(this.f16743s);
                }
            } else {
                k11 = (K) m18620s0(viewGroup);
            }
        } else {
            k11 = (K) m18556O(this.f16742r);
        }
        k11.m18691w(this);
        return k11;
    }

    /* renamed from: W */
    public int m18578W(@IntRange(from = 0) int i11, boolean z11, boolean z12) {
        int iM18604k0 = i11 - m18604k0();
        InterfaceC33539b interfaceC33539bM18593e0 = m18593e0(iM18604k0);
        int iM18590c1 = 0;
        if (interfaceC33539bM18593e0 == null) {
            return 0;
        }
        if (!m18524D0(interfaceC33539bM18593e0)) {
            interfaceC33539bM18593e0.setExpanded(true);
            notifyItemChanged(iM18604k0);
            return 0;
        }
        if (!interfaceC33539bM18593e0.isExpanded()) {
            List<T> listMo135756a = interfaceC33539bM18593e0.mo135756a();
            int i12 = iM18604k0 + 1;
            this.f16714A.addAll(i12, listMo135756a);
            iM18590c1 = m18590c1(i12, listMo135756a);
            interfaceC33539bM18593e0.setExpanded(true);
        }
        int iM18604k02 = iM18604k0 + m18604k0();
        if (z12) {
            if (z11) {
                notifyItemChanged(iM18604k02);
                notifyItemRangeInserted(iM18604k02 + 1, iM18590c1);
                return iM18590c1;
            }
            notifyDataSetChanged();
        }
        return iM18590c1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: W0, reason: merged with bridge method [inline-methods] */
    public void onViewAttachedToWindow(K k11) {
        super.onViewAttachedToWindow(k11);
        int itemViewType = k11.getItemViewType();
        if (itemViewType != 1365 && itemViewType != 273 && itemViewType != 819 && itemViewType != 546) {
            m18622t(k11);
        } else {
            m18630v1(k11);
        }
    }

    /* renamed from: Y */
    public int m18582Y(int i11, boolean z11, boolean z12) {
        T item;
        T item2;
        int iM18604k0 = i11 - m18604k0();
        int i12 = iM18604k0 + 1;
        if (i12 < this.f16714A.size()) {
            item = getItem(i12);
        } else {
            item = null;
        }
        InterfaceC33539b interfaceC33539bM18593e0 = m18593e0(iM18604k0);
        if (interfaceC33539bM18593e0 == null) {
            return 0;
        }
        if (!m18524D0(interfaceC33539bM18593e0)) {
            interfaceC33539bM18593e0.setExpanded(true);
            notifyItemChanged(iM18604k0);
            return 0;
        }
        int iM18578W = m18578W(m18604k0() + iM18604k0, false, false);
        while (i12 < this.f16714A.size() && (item2 = getItem(i12)) != item) {
            if (m18527E0(item2)) {
                iM18578W += m18578W(m18604k0() + i12, false, false);
            }
            i12++;
        }
        if (z12) {
            if (z11) {
                notifyItemRangeInserted(iM18604k0 + m18604k0() + 1, iM18578W);
                return iM18578W;
            }
            notifyDataSetChanged();
        }
        return iM18578W;
    }

    /* renamed from: b1 */
    public final int m18588b1(@IntRange(from = 0) int i11) {
        T item = getItem(i11);
        int iM18588b1 = 0;
        if (!m18527E0(item)) {
            return 0;
        }
        InterfaceC33539b interfaceC33539b = (InterfaceC33539b) item;
        if (interfaceC33539b.isExpanded()) {
            List<T> listMo135756a = interfaceC33539b.mo135756a();
            if (listMo135756a == null) {
                return 0;
            }
            for (int size = listMo135756a.size() - 1; size >= 0; size--) {
                T t11 = listMo135756a.get(size);
                int iM18510o0 = m18510o0(t11);
                if (iM18510o0 >= 0) {
                    if (t11 instanceof InterfaceC33539b) {
                        iM18588b1 += m18588b1(iM18510o0);
                    }
                    this.f16714A.remove(iM18510o0);
                    iM18588b1++;
                }
            }
        }
        return iM18588b1;
    }

    /* renamed from: c1 */
    public final int m18590c1(int i11, @NonNull List list) {
        int size = list.size();
        int size2 = (i11 + list.size()) - 1;
        int size3 = list.size() - 1;
        while (size3 >= 0) {
            if (list.get(size3) instanceof InterfaceC33539b) {
                InterfaceC33539b interfaceC33539b = (InterfaceC33539b) list.get(size3);
                if (interfaceC33539b.isExpanded() && m18524D0(interfaceC33539b)) {
                    List<T> listMo135756a = interfaceC33539b.mo135756a();
                    int i12 = size2 + 1;
                    this.f16714A.addAll(i12, listMo135756a);
                    size += m18590c1(i12, listMo135756a);
                }
            }
            size3--;
            size2--;
        }
        return size;
    }

    /* renamed from: d1 */
    public final void m18592d1(int i11) {
        notifyItemChanged(i11 + m18604k0());
    }

    /* renamed from: e0 */
    public final InterfaceC33539b m18593e0(int i11) {
        T item = getItem(i11);
        if (m18527E0(item)) {
            return (InterfaceC33539b) item;
        }
        return null;
    }

    /* renamed from: f1 */
    public void m18595f1() {
        if (m18596g0() != 0) {
            this.f16743s.removeAllViews();
            int iM18598h0 = m18598h0();
            if (iM18598h0 != -1) {
                notifyItemRemoved(iM18598h0);
            }
        }
    }

    /* renamed from: g1 */
    public void m18597g1() {
        if (m18604k0() != 0) {
            this.f16742r.removeAllViews();
            int iM18606l0 = m18606l0();
            if (iM18606l0 != -1) {
                notifyItemRemoved(iM18606l0);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i11;
        if (m18591d0() == 1) {
            if (this.f16746v && m18604k0() != 0) {
                i11 = 2;
            } else {
                i11 = 1;
            }
            if (this.f16747w && m18596g0() != 0) {
                return i11 + 1;
            }
            return i11;
        }
        return m18604k0() + this.f16714A.size() + m18596g0() + m18615q0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        boolean z11;
        if (m18591d0() == 1) {
            if (this.f16746v && m18604k0() != 0) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return f16712T;
                    }
                    return f16713U;
                }
                if (!z11) {
                    return f16712T;
                }
                return f16713U;
            }
            if (z11) {
                return 273;
            }
            return f16713U;
        }
        int iM18604k0 = m18604k0();
        if (i11 < iM18604k0) {
            return 273;
        }
        int i12 = i11 - iM18604k0;
        int size = this.f16714A.size();
        if (i12 < size) {
            return mo18506b0(i12);
        }
        if (i12 - size < m18596g0()) {
            return f16712T;
        }
        return f16711S;
    }

    /* renamed from: h0 */
    public final int m18598h0() {
        int i11 = 1;
        if (m18591d0() == 1) {
            if (this.f16746v && m18604k0() != 0) {
                i11 = 2;
            }
            if (this.f16747w) {
                return i11;
            }
            return -1;
        }
        return m18604k0() + this.f16714A.size();
    }

    /* renamed from: h1 */
    public void m18599h1(View view) {
        int iM18598h0;
        if (m18596g0() != 0) {
            this.f16743s.removeView(view);
            if (this.f16743s.getChildCount() == 0 && (iM18598h0 = m18598h0()) != -1) {
                notifyItemRemoved(iM18598h0);
            }
        }
    }

    @Deprecated
    /* renamed from: i0 */
    public int m18600i0() {
        return m18596g0();
    }

    /* renamed from: i1 */
    public void m18601i1(View view) {
        int iM18606l0;
        if (m18604k0() != 0) {
            this.f16742r.removeView(view);
            if (this.f16742r.getChildCount() == 0 && (iM18606l0 = m18606l0()) != -1) {
                notifyItemRemoved(iM18606l0);
            }
        }
    }

    @Deprecated
    /* renamed from: k1 */
    public void m18605k1(int i11) {
        m18558O1(i11);
    }

    /* renamed from: l0 */
    public final int m18606l0() {
        if (m18591d0() != 1 || this.f16746v) {
            return 0;
        }
        return -1;
    }

    @Deprecated
    /* renamed from: m0 */
    public int m18608m0() {
        return m18604k0();
    }

    /* renamed from: n0 */
    public final Class m18610n0(Class cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            for (Type type : ((ParameterizedType) genericSuperclass).getActualTypeArguments()) {
                if (type instanceof Class) {
                    Class cls2 = (Class) type;
                    if (BaseViewHolder.class.isAssignableFrom(cls2)) {
                        return cls2;
                    }
                } else if (type instanceof ParameterizedType) {
                    Type rawType = ((ParameterizedType) type).getRawType();
                    if (rawType instanceof Class) {
                        Class cls3 = (Class) rawType;
                        if (BaseViewHolder.class.isAssignableFrom(cls3)) {
                            return cls3;
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            return null;
        }
        return null;
    }

    @Deprecated
    /* renamed from: n1 */
    public void m18611n1(int i11) {
        m18538I();
        m18612o1(i11, m18641z0());
    }

    /* renamed from: o1 */
    public void m18612o1(int i11, ViewGroup viewGroup) {
        m18614p1(LayoutInflater.from(viewGroup.getContext()).inflate(i11, viewGroup, false));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager instanceof GridLayoutManager) {
            GridLayoutManager gridLayoutManager = (GridLayoutManager) layoutManager;
            gridLayoutManager.setSpanSizeLookup(new C5628d(gridLayoutManager));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public /* bridge */ /* synthetic */ void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        mo18479T0((BaseViewHolder) viewHolder, i11);
    }

    /* renamed from: q1 */
    public void m18616q1(boolean z11) {
        int iM18615q0 = m18615q0();
        this.f16726b = z11;
        int iM18615q02 = m18615q0();
        if (iM18615q0 == 1) {
            if (iM18615q02 == 0) {
                notifyItemRemoved(m18617r0());
            }
        } else if (iM18615q02 == 1) {
            this.f16728d.m136885j(1);
            notifyItemInserted(m18617r0());
        }
    }

    /* renamed from: r0 */
    public int m18617r0() {
        return m18604k0() + this.f16714A.size() + m18596g0();
    }

    @Deprecated
    /* renamed from: s */
    public void m18619s(@IntRange(from = 0) int i11, @NonNull T t11) {
        m18625u(i11, t11);
    }

    /* renamed from: y0 */
    public int m18638y0(@NonNull T t11) {
        int level;
        int iM18510o0 = m18510o0(t11);
        if (iM18510o0 == -1) {
            return -1;
        }
        if (t11 instanceof InterfaceC33539b) {
            level = ((InterfaceC33539b) t11).getLevel();
        } else {
            level = Integer.MAX_VALUE;
        }
        if (level == 0) {
            return iM18510o0;
        }
        if (level == -1) {
            return -1;
        }
        while (iM18510o0 >= 0) {
            T t12 = this.f16714A.get(iM18510o0);
            if (t12 instanceof InterfaceC33539b) {
                InterfaceC33539b interfaceC33539b = (InterfaceC33539b) t12;
                if (interfaceC33539b.getLevel() >= 0 && interfaceC33539b.getLevel() < level) {
                    return iM18510o0;
                }
            }
            iM18510o0--;
        }
        return -1;
    }

    public BaseQuickAdapter(@Nullable List<T> list) {
        this(0, list);
    }

    public BaseQuickAdapter(@LayoutRes int i11) {
        this(i11, null);
    }
}
