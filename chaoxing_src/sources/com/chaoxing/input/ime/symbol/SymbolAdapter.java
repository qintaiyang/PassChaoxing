package com.chaoxing.input.ime.symbol;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.ime.symbol.SymbolAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gd.C33335b;
import java.util.ArrayList;
import java.util.List;
import p1067wz.C41253b;
import p682jd.C35138d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SymbolAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<C41253b> f24650a = new ArrayList();

    /* renamed from: b */
    public boolean f24651b;

    /* renamed from: c */
    public InterfaceC7630a f24652c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.symbol.SymbolAdapter$a */
    public interface InterfaceC7630a {
        /* renamed from: a */
        void mo28695a(C41253b c41253b);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.symbol.SymbolAdapter$b */
    public static class C7631b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f24653a;

        public C7631b(@NonNull View view) {
            super(view);
            this.f24653a = (TextView) view.findViewById(C7611R.id.tv_symbol_key);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24650a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24651b ? 1 : 0;
    }

    /* renamed from: o */
    public final void m28717o(C7631b c7631b, final C41253b c41253b, int i11) {
        c7631b.f24653a.setText(c41253b.m166891w());
        c7631b.f24653a.setBackground(C35138d.m139334e(0.0f).m139339c(-1, -4998713));
        c7631b.f24653a.setOnClickListener(new View.OnClickListener() { // from class: hd.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SymbolAdapter.m28716n(this.f128450a, c41253b, view);
            }
        });
    }

    /* renamed from: p */
    public void m28718p(C33335b c33335b) {
        List<C41253b> list;
        this.f24650a.clear();
        if (c33335b != null && (list = c33335b.f127852h) != null) {
            this.f24650a.addAll(list);
        }
        notifyDataSetChanged();
    }

    /* renamed from: q */
    public void m28719q(InterfaceC7630a interfaceC7630a) {
        this.f24652c = interfaceC7630a;
    }

    /* renamed from: r */
    public void m28720r(boolean z11) {
        this.f24651b = z11;
    }

    /* renamed from: n */
    public static /* synthetic */ void m28716n(SymbolAdapter symbolAdapter, C41253b c41253b, View view) {
        symbolAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC7630a interfaceC7630a = symbolAdapter.f24652c;
        if (interfaceC7630a != null) {
            interfaceC7630a.mo28695a(c41253b);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        C41253b c41253b = this.f24650a.get(i11);
        if (viewHolder instanceof C7631b) {
            m28717o((C7631b) viewHolder, c41253b, i11);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C7611R.layout.cinput_item_keyboard_symbol_key, viewGroup, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, viewGroup.getMeasuredHeight() / 4));
        return new C7631b(viewInflate);
    }
}
