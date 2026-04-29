package com.chaoxing.input.ime.symbol;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.ime.symbol.CategoryAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gd.C33335b;
import gd.C33336c;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CategoryAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<C33335b> f24644a = new ArrayList();

    /* renamed from: b */
    public InterfaceC7628b f24645b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.symbol.CategoryAdapter$b */
    public interface InterfaceC7628b {
        /* renamed from: b */
        void mo28696b(C33335b c33335b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.symbol.CategoryAdapter$a */
    public static class C7627a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f24646a;

        public C7627a(@NonNull View view) {
            super(view);
            this.f24646a = (TextView) view.findViewById(C7611R.id.tv_symbol_category);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24644a.size();
    }

    /* renamed from: o */
    public final void m28709o(C7627a c7627a, final C33335b c33335b, int i11) {
        c7627a.f24646a.setTextColor(c33335b.m135128e() ? -15042049 : -7169882);
        c7627a.f24646a.setText(c33335b.f127846b);
        c7627a.f24646a.setOnClickListener(new View.OnClickListener() { // from class: hd.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CategoryAdapter.m28708n(this.f128446a, c33335b, view);
            }
        });
    }

    /* renamed from: p */
    public void m28710p(C33336c c33336c) {
        List<C33335b> list;
        this.f24644a.clear();
        if (c33336c != null && (list = c33336c.f127867f) != null) {
            this.f24644a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m28711q(InterfaceC7628b interfaceC7628b) {
        this.f24645b = interfaceC7628b;
    }

    /* renamed from: n */
    public static /* synthetic */ void m28708n(CategoryAdapter categoryAdapter, C33335b c33335b, View view) {
        boolean z11;
        categoryAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (c33335b.m135128e()) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        for (C33335b c33335b2 : categoryAdapter.f24644a) {
            if (c33335b2 == c33335b) {
                z11 = true;
            } else {
                z11 = false;
            }
            c33335b2.m135130g(z11);
        }
        InterfaceC7628b interfaceC7628b = categoryAdapter.f24645b;
        if (interfaceC7628b != null) {
            interfaceC7628b.mo28696b(c33335b);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C33335b c33335b = this.f24644a.get(i11);
        if (viewHolder instanceof C7627a) {
            m28709o((C7627a) viewHolder, c33335b, i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C7611R.layout.cinput_item_keyboard_symbol_category, viewGroup, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, viewGroup.getMeasuredHeight() / 5));
        return new C7627a(viewInflate);
    }
}
