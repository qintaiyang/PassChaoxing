package com.chaoxing.input.ime.symbol;

import android.annotation.SuppressLint;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.input.ime.symbol.NumberSymbolAdapter;
import com.chaoxing.input.ime.widget.KeyButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import gd.C33335b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p1067wz.C41253b;
import p1067wz.InterfaceC41255d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class NumberSymbolAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public final List<C41253b> f24647a = new ArrayList();

    /* renamed from: b */
    public boolean f24648b;

    /* renamed from: c */
    public InterfaceC41255d f24649c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.symbol.NumberSymbolAdapter$a */
    public static class C7629a extends RecyclerView.ViewHolder {
        public C7629a(@NonNull View view) {
            super(view);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f24647a.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24648b ? 1 : 0;
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: o */
    public void m28713o(C33335b c33335b) {
        List<C41253b> list;
        this.f24647a.clear();
        if (c33335b != null && (list = c33335b.f127852h) != null) {
            this.f24647a.addAll(list);
        }
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        KeyButton keyButton = new KeyButton(viewGroup.getContext());
        keyButton.setLayoutParams(new ViewGroup.LayoutParams(-1, (int) Math.ceil(viewGroup.getMeasuredHeight() / 4.0f)));
        return new C7629a(keyButton);
    }

    /* renamed from: p */
    public void m28714p(InterfaceC41255d interfaceC41255d) {
        this.f24649c = interfaceC41255d;
    }

    /* renamed from: q */
    public void m28715q(boolean z11) {
        this.f24648b = z11;
    }

    /* renamed from: n */
    public static /* synthetic */ void m28712n(NumberSymbolAdapter numberSymbolAdapter, C41253b c41253b, View view) {
        numberSymbolAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC41255d interfaceC41255d = numberSymbolAdapter.f24649c;
        if (interfaceC41255d != null) {
            interfaceC41255d.mo28747e(c41253b.m166867b());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, int i11) throws IOException {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C7629a) {
            final C41253b c41253b = this.f24647a.get(i11);
            c41253b.m166864Z(0.0f);
            KeyButton keyButton = (KeyButton) viewHolder.itemView;
            keyButton.m28728c(c41253b, 0.0f);
            keyButton.setOnClickListener(new View.OnClickListener() { // from class: hd.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NumberSymbolAdapter.m28712n(this.f128448a, c41253b, view);
                }
            });
        }
    }
}
