package com.chaoxing.mobile.chat.widget.textview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.mobile.C8207R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelectTextPopAdapter extends RecyclerView.Adapter<C10243a> {

    /* renamed from: a */
    public Context f34681a;

    /* renamed from: b */
    public List<String> f34682b;

    /* renamed from: c */
    public boolean f34683c;

    /* renamed from: d */
    public InterfaceC10244b f34684d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.SelectTextPopAdapter$a */
    public class C10243a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LinearLayout f34685a;

        /* renamed from: b */
        public TextView f34686b;

        public C10243a(View itemView) {
            super(itemView);
            this.f34685a = (LinearLayout) itemView.findViewById(C8207R.id.ll_pop_item);
            this.f34686b = (TextView) itemView.findViewById(C8207R.id.tv_pop_func);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.widget.textview.SelectTextPopAdapter$b */
    public interface InterfaceC10244b {
        /* renamed from: a */
        void mo39086a(int position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<String> list = this.f34682b;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @SuppressLint({"SetTextI18n"})
    /* renamed from: o */
    public void m39080o(@NonNull C10243a holder, final int position) {
        String str = this.f34682b.get(position);
        if (this.f34683c) {
            ViewGroup.LayoutParams layoutParams = holder.f34686b.getLayoutParams();
            layoutParams.width = -2;
            holder.f34686b.setLayoutParams(layoutParams);
            holder.f34686b.setPadding(C10249e.m39105O(8.0f), 0, C10249e.m39105O(8.0f), 0);
        }
        holder.f34686b.setText(str);
        holder.f34685a.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.mobile.chat.widget.textview.g
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SelectTextPopAdapter.m39079n(this.f34780a, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public C10243a onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C10243a(LayoutInflater.from(this.f34681a).inflate(C8207R.layout.item_select_text_pop, parent, false));
    }

    /* renamed from: q */
    public void m39082q(boolean itemWrapContent) {
        this.f34683c = itemWrapContent;
    }

    /* renamed from: r */
    public void m39083r(InterfaceC10244b l11) {
        this.f34684d = l11;
    }

    public SelectTextPopAdapter(Context mContext, List<String> list) {
        this.f34681a = mContext;
        this.f34682b = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m39079n(SelectTextPopAdapter selectTextPopAdapter, int i11, View view) {
        selectTextPopAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        selectTextPopAdapter.f34684d.mo39086a(i11);
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @SuppressLint({"SetTextI18n"})
    public /* bridge */ /* synthetic */ void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        m39080o((C10243a) holder, position);
    }
}
