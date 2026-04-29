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
import com.chaoxing.input.ime.candidate.adapter.CandidateDetailAdapter;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.osfans.trime.core.Rime;
import java.util.List;
import p682jd.C35138d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CandidateDetailAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public List<Rime.RimeCandidate> f24612a;

    /* renamed from: b */
    public boolean f24613b;

    /* renamed from: c */
    public InterfaceC3182a f24614c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.candidate.adapter.CandidateDetailAdapter$a */
    public static class C7624a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f24615a;

        /* renamed from: j */
        public void m28688j(Rime.RimeCandidate rimeCandidate) {
            this.f24615a.setText(rimeCandidate.text);
        }

        public C7624a(@NonNull View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(C7611R.id.tv_candidate);
            this.f24615a = textView;
            textView.setBackground(C35138d.m139334e(0.0f).m139339c(-1, -7169882));
        }
    }

    /* renamed from: o */
    public int m28685o(int i11) {
        int length;
        if (i11 < 0 || i11 >= this.f24612a.size() || (length = this.f24612a.get(i11).text.length()) <= 2) {
            return 1;
        }
        return length <= 6 ? 2 : 4;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<Rime.RimeCandidate> list = this.f24612a;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i11) {
        return this.f24613b ? 1 : 0;
    }

    /* renamed from: p */
    public void m28686p(InterfaceC3182a interfaceC3182a) {
        this.f24614c = interfaceC3182a;
    }

    /* renamed from: q */
    public void m28687q(boolean z11) {
        this.f24613b = z11;
    }

    public CandidateDetailAdapter(List<Rime.RimeCandidate> list) {
        this.f24612a = list;
    }

    /* renamed from: n */
    public static /* synthetic */ void m28684n(CandidateDetailAdapter candidateDetailAdapter, Rime.RimeCandidate rimeCandidate, int i11, View view) {
        candidateDetailAdapter.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC3182a interfaceC3182a = candidateDetailAdapter.f24614c;
        if (interfaceC3182a != null) {
            interfaceC3182a.mo5465d(rimeCandidate, i11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder viewHolder, @SuppressLint({"RecyclerView"}) final int i11) {
        NBSActionInstrumentation.setRowTagForList(viewHolder, i11);
        if (viewHolder instanceof C7624a) {
            final Rime.RimeCandidate rimeCandidate = this.f24612a.get(i11);
            C7624a c7624a = (C7624a) viewHolder;
            c7624a.m28688j(rimeCandidate);
            c7624a.f24615a.setOnClickListener(new View.OnClickListener() { // from class: dd.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CandidateDetailAdapter.m28684n(this.f125844a, rimeCandidate, i11, view);
                }
            });
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup viewGroup, int i11) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(C7611R.layout.cinput_item_candidate_detail, viewGroup, false);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, viewGroup.getMeasuredHeight() / 5));
        return new C7624a(viewInflate);
    }
}
