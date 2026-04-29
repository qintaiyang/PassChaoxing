package com.chaoxing.input.ime.candidate;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import cd.InterfaceC3182a;
import com.chaoxing.input.C7611R;
import com.chaoxing.input.C7636j;
import com.chaoxing.input.ime.candidate.adapter.CandidateDetailAdapter;
import com.chaoxing.input.ime.widget.AutoLoadRecyclerView;
import com.chaoxing.input.ime.widget.GridItemDecoration;
import com.chaoxing.input.ime.widget.KeyButton;
import com.chaoxing.input.ime.widget.OverlayView;
import com.chaoxing.input.ime.widget.RimeInputLayout;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.osfans.trime.core.CandidateData;
import com.osfans.trime.core.Rime;
import com.osfans.trime.ime.enums.Keycode;
import gd.C33334a;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p1067wz.C41252a;
import p1067wz.C41253b;
import p1104xz.C41497a;
import p682jd.C35136b;
import p682jd.C35137c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CandidateDetailView extends ViewGroup implements View.OnClickListener, AutoLoadRecyclerView.InterfaceC7633b {

    /* renamed from: a */
    public RelativeLayout f24581a;

    /* renamed from: b */
    public OverlayView f24582b;

    /* renamed from: c */
    public AutoLoadRecyclerView f24583c;

    /* renamed from: d */
    public CandidateDetailAdapter f24584d;

    /* renamed from: e */
    public KeyButton f24585e;

    /* renamed from: f */
    public KeyButton f24586f;

    /* renamed from: g */
    public KeyButton f24587g;

    /* renamed from: h */
    public KeyButton f24588h;

    /* renamed from: i */
    public KeyButton f24589i;

    /* renamed from: j */
    public C33334a f24590j;

    /* renamed from: k */
    public int f24591k;

    /* renamed from: l */
    public final List<Rime.RimeCandidate> f24592l;

    /* renamed from: m */
    public boolean f24593m;

    /* renamed from: n */
    public int f24594n;

    /* renamed from: o */
    public KeyButton f24595o;

    /* renamed from: p */
    public InterfaceC3182a f24596p;

    /* renamed from: q */
    public final GridLayoutManager.SpanSizeLookup f24597q;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.input.ime.candidate.CandidateDetailView$a */
    public class C7621a extends GridLayoutManager.SpanSizeLookup {
        public C7621a() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        public int getSpanSize(int i11) {
            return CandidateDetailView.this.f24584d.m28685o(i11);
        }
    }

    public CandidateDetailView(Context context) {
        this(context, null);
    }

    /* renamed from: h */
    public final boolean m28670h(C41253b c41253b) {
        if (c41253b != null && c41253b.m166867b() != null) {
            C41252a c41252aM166867b = c41253b.m166867b();
            if (c41252aM166867b.m166823c() == Keycode.Mode_switch.ordinal() && "_candidate_switch".equals(c41252aM166867b.m166833n())) {
                return true;
            }
        }
        return false;
    }

    public CandidateDetailView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private void setFuncButtons(C33334a c33334a) throws IOException {
        if (c33334a.f127844h == null) {
            return;
        }
        for (int i11 = 0; i11 < c33334a.f127844h.size(); i11++) {
            C41253b c41253b = c33334a.f127844h.get(i11);
            KeyButton keyButtonM28666d = m28666d(i11);
            if (m28670h(c41253b)) {
                this.f24595o = keyButtonM28666d;
            }
            keyButtonM28666d.m28728c(c33334a.f127844h.get(i11), c33334a.f127843g);
        }
    }

    @Override // com.chaoxing.input.ime.widget.AutoLoadRecyclerView.InterfaceC7633b
    /* renamed from: b */
    public void mo28665b() {
        post(new Runnable() { // from class: cd.b
            @Override // java.lang.Runnable
            public final void run() {
                C7636j.m28743l().mo28746a(93, 0);
            }
        });
    }

    /* renamed from: d */
    public final KeyButton m28666d(int i11) {
        return i11 == 0 ? this.f24585e : i11 == 1 ? this.f24586f : i11 == 2 ? this.f24587g : i11 == 3 ? this.f24588h : this.f24589i;
    }

    /* renamed from: e */
    public void m28667e() {
        setVisibility(8);
        this.f24594n = 0;
        setSwitchState(0);
    }

    /* renamed from: j */
    public final void m28672j() {
        this.f24583c.smoothScrollBy(0, this.f24583c.getMeasuredHeight());
    }

    /* renamed from: k */
    public final void m28673k() {
        this.f24583c.smoothScrollBy(0, -this.f24583c.getMeasuredHeight());
    }

    /* renamed from: l */
    public void m28674l() {
        boolean z11 = !this.f24593m;
        this.f24593m = z11;
        this.f24584d.m28687q(z11);
    }

    /* renamed from: m */
    public final void m28675m() {
        C33334a c33334a = this.f24590j;
        if (c33334a != null) {
            this.f24582b.setRadius(c33334a.f127840d);
            this.f24582b.setColor(this.f24590j.f127842f);
            this.f24582b.m28731a();
            this.f24583c.setBackgroundColor(this.f24590j.f127841e);
            setBackgroundColor(this.f24590j.f127842f);
        }
    }

    @SuppressLint({"NotifyDataSetChanged"})
    /* renamed from: n */
    public void m28676n(CandidateData candidateData) throws IOException {
        if (this.f24590j == null) {
            m28668f();
        }
        if (candidateData.getPageNo() == 0) {
            this.f24592l.clear();
        }
        if (candidateData.getCandidates() != null && (candidateData.getPageNo() == 0 || candidateData.getPageNo() > this.f24591k)) {
            this.f24592l.addAll(candidateData.getCandidates());
        }
        this.f24591k = candidateData.getPageNo();
        this.f24584d.notifyDataSetChanged();
        if (candidateData.getPageNo() == 0) {
            this.f24583c.scrollToPosition(0);
        }
        this.f24583c.m28725e(candidateData.isLastPage());
        setVisibility(candidateData.getNumCandidates() <= 0 ? 8 : 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        C33334a c33334a = this.f24590j;
        int iM135120c = c33334a != null ? c33334a.m135120c() : 0;
        C33334a c33334a2 = this.f24590j;
        int iM135122e = c33334a2 != null ? c33334a2.m135122e() : 0;
        C33334a c33334a3 = this.f24590j;
        int iM135121d = c33334a3 != null ? c33334a3.m135121d() : 0;
        C33334a c33334a4 = this.f24590j;
        int iM135119b = c33334a4 != null ? c33334a4.m135119b() : 0;
        C33334a c33334a5 = this.f24590j;
        int iM135123f = c33334a5 != null ? c33334a5.m135123f() : 0;
        C33334a c33334a6 = this.f24590j;
        float f11 = c33334a6 != null ? c33334a6.f127843g : 0.0f;
        for (int i15 = 0; i15 < getChildCount(); i15++) {
            View childAt = getChildAt(i15);
            if (childAt == this.f24581a) {
                int i16 = i11 + iM135120c;
                childAt.layout(i16, i12 + iM135122e, childAt.getMeasuredWidth() + i16, i14 - iM135119b);
            } else if (childAt instanceof KeyButton) {
                int measuredWidth = (int) (((i13 - iM135121d) - childAt.getMeasuredWidth()) + f11);
                int measuredHeight = (int) ((iM135122e + ((i15 - 1) * ((childAt.getMeasuredHeight() + iM135123f) - f11))) - (i15 * f11));
                childAt.layout(measuredWidth, measuredHeight, childAt.getMeasuredWidth() + measuredWidth, childAt.getMeasuredHeight() + measuredHeight);
            }
        }
    }

    public void setCandidateCallback(InterfaceC3182a interfaceC3182a) {
        this.f24596p = interfaceC3182a;
        this.f24584d.m28686p(interfaceC3182a);
    }

    public CandidateDetailView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f24592l = new ArrayList();
        this.f24597q = new C7621a();
        setClickable(true);
        m28669g();
    }

    private void setSwitchState(int i11) {
        int i12;
        int i13 = Rime.get_query_mode();
        boolean z11 = false;
        if (i13 != i11) {
            if (i13 == 0) {
                i12 = 1;
            } else {
                i12 = 0;
            }
            Rime.set_query_mode(i12);
            Rime.getContexts();
            C7636j.m28743l().m28765y();
        }
        KeyButton keyButton = this.f24595o;
        if (keyButton != null) {
            String strM166833n = keyButton.getKey().m166867b().m166833n();
            if (i11 == 1) {
                z11 = true;
            }
            Rime.setOption(strM166833n, z11);
            this.f24595o.m28729d();
        }
    }

    /* renamed from: f */
    public final void m28668f() throws IOException {
        C33334a c33334aM167911a = C41497a.m167911a(getContext());
        if (c33334aM167911a != null) {
            this.f24590j = c33334aM167911a;
            this.f24595o = null;
            m28675m();
            setFuncButtons(c33334aM167911a);
        }
    }

    /* renamed from: g */
    public final void m28669g() {
        View.inflate(getContext(), C7611R.layout.cinput_view_candidate_detail, this);
        this.f24581a = (RelativeLayout) findViewById(C7611R.id.rl_candidate_container);
        this.f24582b = (OverlayView) findViewById(C7611R.id.overlay_candidate);
        this.f24583c = (AutoLoadRecyclerView) findViewById(C7611R.id.rv_candidate_detail);
        this.f24585e = (KeyButton) findViewById(C7611R.id.f24570kb);
        this.f24586f = (KeyButton) findViewById(C7611R.id.kb2);
        this.f24587g = (KeyButton) findViewById(C7611R.id.kb3);
        this.f24588h = (KeyButton) findViewById(C7611R.id.kb4);
        this.f24589i = (KeyButton) findViewById(C7611R.id.kb5);
        this.f24583c.addItemDecoration(new GridItemDecoration("#e5e5e5", C35137c.m139326a(getContext(), 0.5f)));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(getContext(), 4);
        gridLayoutManager.setSpanSizeLookup(this.f24597q);
        this.f24583c.setLayoutManager(gridLayoutManager);
        CandidateDetailAdapter candidateDetailAdapter = new CandidateDetailAdapter(this.f24592l);
        this.f24584d = candidateDetailAdapter;
        this.f24583c.setAdapter(candidateDetailAdapter);
        this.f24583c.setOnLoadMoreListener(this);
        this.f24585e.setOnClickListener(this);
        this.f24586f.setOnClickListener(this);
        this.f24587g.setOnClickListener(this);
        this.f24588h.setOnClickListener(this);
        this.f24589i.setOnClickListener(this);
    }

    /* renamed from: i */
    public final void m28671i(View view, C41253b c41253b) {
        C41252a c41252aM166867b = c41253b.m166867b();
        if (c41252aM166867b != null) {
            if (c41252aM166867b.m166823c() == Keycode.Eisu_toggle.ordinal()) {
                m28667e();
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Page_Down.ordinal()) {
                m28672j();
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Page_Up.ordinal()) {
                m28673k();
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.BackSpace.ordinal()) {
                InterfaceC3182a interfaceC3182a = this.f24596p;
                if (interfaceC3182a != null) {
                    interfaceC3182a.mo5464c(c41252aM166867b);
                    return;
                }
                return;
            }
            if (c41252aM166867b.m166823c() == Keycode.Mode_switch.ordinal()) {
                int i11 = 1;
                if (this.f24594n == 1) {
                    i11 = 0;
                }
                this.f24594n = i11;
                setSwitchState(i11);
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        C41253b key;
        NBSActionInstrumentation.onClickEventEnter(view);
        if ((view instanceof KeyButton) && (key = ((KeyButton) view).getKey()) != null) {
            m28671i(view, key);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        int size = View.MeasureSpec.getSize(i11);
        int iM139316c = C35136b.m139316c(RimeInputLayout.f24680o, 0);
        C33334a c33334a = this.f24590j;
        if (c33334a != null) {
            int iM135120c = c33334a.m135120c();
            int iM135122e = this.f24590j.m135122e();
            int iM135121d = this.f24590j.m135121d();
            int iM135119b = this.f24590j.m135119b();
            C33334a c33334a2 = this.f24590j;
            float f11 = c33334a2.f127843g;
            int i13 = (iM139316c - iM135122e) - iM135119b;
            float fM135118a = ((size - iM135120c) - iM135121d) - c33334a2.m135118a();
            C33334a c33334a3 = this.f24590j;
            float f12 = c33334a3.f127839c;
            float f13 = fM135118a / (f12 + 4.0f);
            int i14 = (int) (4.0f * f13);
            int i15 = (int) (f13 * f12);
            int iM135123f = (i13 - (c33334a3.m135123f() * 4)) / 5;
            for (int i16 = 0; i16 < getChildCount(); i16++) {
                View childAt = getChildAt(i16);
                if (childAt == this.f24581a) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i14, 1073741824), View.MeasureSpec.makeMeasureSpec(i13, 1073741824));
                } else if (childAt instanceof KeyButton) {
                    float f14 = 2.0f * f11;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec((int) (i15 + f14), 1073741824), View.MeasureSpec.makeMeasureSpec((int) (iM135123f + f14), 1073741824));
                }
            }
        }
        setMeasuredDimension(size, iM139316c);
    }
}
