package com.chaoxing.input.ime.candidate.adapter;

import android.annotation.SuppressLint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import cd.InterfaceC3182a;
import com.chaoxing.input.C7611R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.osfans.trime.core.Rime;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CandidateAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<Rime.RimeCandidate> f24606a;

    /* renamed from: b */
    public InterfaceC3182a f24607b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.input.ime.candidate.adapter.CandidateAdapter$a */
    public class ViewOnClickListenerC7622a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Rime.RimeCandidate f24608a;

        /* renamed from: b */
        public final /* synthetic */ int f24609b;

        public ViewOnClickListenerC7622a(Rime.RimeCandidate rimeCandidate, int i11) {
            this.f24608a = rimeCandidate;
            this.f24609b = i11;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CandidateAdapter.this.f24607b != null) {
                CandidateAdapter.this.f24607b.mo5465d(this.f24608a, this.f24609b);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.candidate.adapter.CandidateAdapter$b */
    public static class C7623b extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f24611a;

        /* renamed from: j */
        public void m28683j(Rime.RimeCandidate rimeCandidate) {
            this.f24611a.setText(rimeCandidate.text);
        }

        public C7623b(@NonNull View view) {
            super(view);
            this.f24611a = (TextView) view.findViewById(C7611R.id.tv_candidate);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Rime.RimeCandidate> list = this.f24606a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    /* renamed from: o */
    public void m28682o(InterfaceC3182a interfaceC3182a) {
        this.f24607b = interfaceC3182a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        return new C7623b(LayoutInflater.from(viewGroup.getContext()).inflate(C7611R.layout.cinput_item_candidate, viewGroup, false));
    }

    public CandidateAdapter(List<Rime.RimeCandidate> list) {
        this.f24606a = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C7623b) {
            Rime.RimeCandidate rimeCandidate = this.f24606a.get(i11);
            C7623b c7623b = (C7623b) viewHolder;
            c7623b.m28683j(rimeCandidate);
            c7623b.f24611a.setOnClickListener(new ViewOnClickListenerC7622a(rimeCandidate, i11));
        }
    }
}
