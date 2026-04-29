package com.chaoxing.input.ime.candidate;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import cd.InterfaceC3182a;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.C7636j;
import com.chaoxing.input.ime.candidate.adapter.CandidateAdapter;
import com.chaoxing.input.ime.widget.AutoLoadRecyclerView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.osfans.trime.core.CandidateData;
import com.osfans.trime.core.Rime;
import java.util.ArrayList;
import java.util.List;
import p1152zc.C41923d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CandidateView extends RelativeLayout implements View.OnClickListener, AutoLoadRecyclerView.InterfaceC7633b {

    /* renamed from: a */
    public ImageView f24599a;

    /* renamed from: b */
    public AutoLoadRecyclerView f24600b;

    /* renamed from: c */
    public CandidateAdapter f24601c;

    /* renamed from: d */
    public int f24602d;

    /* renamed from: e */
    public boolean f24603e;

    /* renamed from: f */
    public final List<Rime.RimeCandidate> f24604f;

    /* renamed from: g */
    public InterfaceC3182a f24605g;

    public CandidateView(Context context) {
        this(context, null);
    }

    public CandidateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.input.ime.widget.AutoLoadRecyclerView.InterfaceC7633b
    /* renamed from: b */
    public void mo28665b() {
        post(new Runnable() { // from class: cd.c
            @Override // java.lang.Runnable
            public final void run() {
                C7636j.m28743l().mo28746a(93, 0);
            }
        });
    }

    /* renamed from: c */
    public void m28678c() {
        setVisibility(8);
    }

    public CandidateData getCurrentCandidateData() {
        CandidateData candidateData = new CandidateData();
        candidateData.setPageNo(this.f24602d);
        candidateData.setNumCandidates(this.f24604f.size());
        candidateData.setLastPage(this.f24603e);
        candidateData.setCandidates(this.f24604f);
        return candidateData;
    }

    public void setCandidateCallback(InterfaceC3182a interfaceC3182a) {
        this.f24605g = interfaceC3182a;
        this.f24601c.m28682o(interfaceC3182a);
    }

    public CandidateView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24604f = new ArrayList();
        m28679d();
    }

    /* renamed from: d */
    public final void m28679d() {
        View.inflate(getContext(), C7611R.layout.cinput_view_candidate, this);
        ImageView imageView = (ImageView) findViewById(C7611R.id.iv_right);
        this.f24599a = imageView;
        imageView.setImageDrawable(C41923d.m169614b("ic_arrow_right.png"));
        AutoLoadRecyclerView autoLoadRecyclerView = (AutoLoadRecyclerView) findViewById(C7611R.id.rv_candidate);
        this.f24600b = autoLoadRecyclerView;
        autoLoadRecyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        CandidateAdapter candidateAdapter = new CandidateAdapter(this.f24604f);
        this.f24601c = candidateAdapter;
        this.f24600b.setAdapter(candidateAdapter);
        this.f24600b.setOnLoadMoreListener(this);
        this.f24599a.setOnClickListener(this);
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: e */
    public void m28680e(CandidateData candidateData) {
        if (candidateData.getPageNo() == 0) {
            this.f24604f.clear();
        }
        if (candidateData.getCandidates() != null && (candidateData.getPageNo() == 0 || candidateData.getPageNo() > this.f24602d)) {
            this.f24604f.addAll(candidateData.getCandidates());
        }
        this.f24602d = candidateData.getPageNo();
        this.f24603e = candidateData.isLastPage();
        this.f24601c.notifyDataSetChanged();
        int i11 = 0;
        if (candidateData.getPageNo() == 0) {
            this.f24600b.scrollToPosition(0);
        }
        this.f24600b.m28725e(this.f24603e);
        if (candidateData.getNumCandidates() <= 0) {
            i11 = 8;
        }
        setVisibility(i11);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC3182a interfaceC3182a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f24599a && (interfaceC3182a = this.f24605g) != null) {
            interfaceC3182a.mo5466f();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
