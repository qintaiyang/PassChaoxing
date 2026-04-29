package com.chaychan.adapter;

import android.util.SparseArray;
import android.view.View;
import androidx.annotation.Nullable;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.BaseViewHolder;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;
import p1099xu.AbstractC41484a;
import p1099xu.C41487d;
import p673j4.AbstractC35038a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public abstract class MultipleItemRvAdapter<T, V extends BaseViewHolder> extends BaseQuickAdapter<T, V> {

    /* renamed from: V */
    public SparseArray<AbstractC41484a> f95651V;

    /* renamed from: W */
    public C41487d f95652W;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaychan.adapter.MultipleItemRvAdapter$a */
    public class C25194a extends AbstractC35038a<T> {
        public C25194a() {
        }

        @Override // p673j4.AbstractC35038a
        /* renamed from: d */
        public int mo102894d(T t11) {
            return MultipleItemRvAdapter.this.mo60376Y1(t11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaychan.adapter.MultipleItemRvAdapter$b */
    public class ViewOnClickListenerC25195b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC41484a f95654a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f95655b;

        /* renamed from: c */
        public final /* synthetic */ Object f95656c;

        /* renamed from: d */
        public final /* synthetic */ int f95657d;

        public ViewOnClickListenerC25195b(AbstractC41484a abstractC41484a, BaseViewHolder baseViewHolder, Object obj, int i11) {
            this.f95654a = abstractC41484a;
            this.f95655b = baseViewHolder;
            this.f95656c = obj;
            this.f95657d = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            this.f95654a.m167897c(this.f95655b, this.f95656c, this.f95657d);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaychan.adapter.MultipleItemRvAdapter$c */
    public class ViewOnLongClickListenerC25196c implements View.OnLongClickListener {

        /* renamed from: a */
        public final /* synthetic */ AbstractC41484a f95659a;

        /* renamed from: b */
        public final /* synthetic */ BaseViewHolder f95660b;

        /* renamed from: c */
        public final /* synthetic */ Object f95661c;

        /* renamed from: d */
        public final /* synthetic */ int f95662d;

        public ViewOnLongClickListenerC25196c(AbstractC41484a abstractC41484a, BaseViewHolder baseViewHolder, Object obj, int i11) {
            this.f95659a = abstractC41484a;
            this.f95660b = baseViewHolder;
            this.f95661c = obj;
            this.f95662d = i11;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NBSActionInstrumentation.onLongClickEventEnter(view);
            boolean zM167898d = this.f95659a.m167898d(this.f95660b, this.f95661c, this.f95662d);
            NBSActionInstrumentation.onLongClickEventExit();
            return zM167898d;
        }
    }

    /* renamed from: Y1 */
    public abstract int mo60376Y1(T t11);

    /* renamed from: Z1 */
    public abstract void mo60377Z1();

    /* renamed from: X1 */
    public void m102893X1() {
        this.f95652W = new C41487d();
        m18525D1(new C25194a());
        mo60377Z1();
        this.f95651V = this.f95652W.m167899a();
        for (int i11 = 0; i11 < this.f95651V.size(); i11++) {
            int iKeyAt = this.f95651V.keyAt(i11);
            AbstractC41484a abstractC41484a = this.f95651V.get(iKeyAt);
            abstractC41484a.f150821b = this.f16714A;
            m18623t0().m139067f(iKeyAt, abstractC41484a.mo54678b());
        }
    }

    public MultipleItemRvAdapter(@Nullable List<T> list) {
        super(list);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: N */
    public void mo18553N(V v11, T t11) {
        AbstractC41484a abstractC41484a = this.f95651V.get(v11.getItemViewType());
        abstractC41484a.f150820a = v11.itemView.getContext();
        int layoutPosition = v11.getLayoutPosition() - m18604k0();
        abstractC41484a.mo54677a(v11, t11, layoutPosition);
        m102892W1(v11, t11, layoutPosition, abstractC41484a);
    }

    /* renamed from: W1 */
    public final void m102892W1(V v11, T t11, int i11, AbstractC41484a abstractC41484a) {
        V v12;
        T t12;
        int i12;
        AbstractC41484a abstractC41484a2;
        BaseQuickAdapter.InterfaceC5635k interfaceC5635kM18632w0 = m18632w0();
        BaseQuickAdapter.InterfaceC5636l interfaceC5636lM18635x0 = m18635x0();
        if (interfaceC5635kM18632w0 == null || interfaceC5636lM18635x0 == null) {
            View view = v11.itemView;
            if (interfaceC5635kM18632w0 == null) {
                v12 = v11;
                t12 = t11;
                i12 = i11;
                abstractC41484a2 = abstractC41484a;
                view.setOnClickListener(new ViewOnClickListenerC25195b(abstractC41484a2, v12, t12, i12));
            } else {
                v12 = v11;
                t12 = t11;
                i12 = i11;
                abstractC41484a2 = abstractC41484a;
            }
            if (interfaceC5636lM18635x0 == null) {
                int i13 = i12;
                T t13 = t12;
                view.setOnLongClickListener(new ViewOnLongClickListenerC25196c(abstractC41484a2, v12, t13, i13));
            }
        }
    }
}
