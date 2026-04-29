package com.chaoxing.aivoiceui.p176ui.chat.refsource;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.chaoxing.aicore.data.AiSearchTextResult;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceView extends LinearLayout implements View.OnClickListener, c {

    /* renamed from: a */
    public View f16591a;

    /* renamed from: b */
    public TextView f16592b;

    /* renamed from: c */
    public ImageView f16593c;

    /* renamed from: d */
    public View f16594d;

    /* renamed from: e */
    public RefSourceAdapter f16595e;

    /* renamed from: f */
    public List<AiSearchTextResult> f16596f;

    /* renamed from: g */
    public InterfaceC5545a f16597g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceView$a */
    public interface InterfaceC5545a {
        /* renamed from: a */
        void mo17772a();

        /* renamed from: b */
        void mo17773b(AiSearchTextResult aiSearchTextResult, int i9);
    }

    public RefSourceView(Context context) {
        this(context, null);
    }

    public RefSourceView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m18165d() {
        SwipeRecyclerView swipeRecyclerViewFindViewById = findViewById(C5421R.id.rv_ref);
        swipeRecyclerViewFindViewById.setLayoutManager(new LinearLayoutManager(getContext()));
        swipeRecyclerViewFindViewById.setOnItemClickListener(this);
        RefSourceAdapter refSourceAdapter = new RefSourceAdapter();
        this.f16595e = refSourceAdapter;
        swipeRecyclerViewFindViewById.setAdapter(refSourceAdapter);
    }

    /* renamed from: a */
    public void m18166a(View view, int i9) {
        AiSearchTextResult aiSearchTextResultM18151n = this.f16595e.m18151n(i9);
        InterfaceC5545a interfaceC5545a = this.f16597g;
        if (interfaceC5545a != null) {
            interfaceC5545a.mo17773b(aiSearchTextResultM18151n, i9);
        }
    }

    /* renamed from: c */
    public void m18167c(String str, List<AiSearchTextResult> list, boolean z9) {
        this.f16596f = list;
        if (TextUtils.isEmpty(str)) {
            this.f16592b.setText(String.format(getContext().getString(C5421R.string.cxai_search_from), Integer.valueOf(list.size())));
        } else {
            this.f16592b.setText(str);
        }
        setExpandState(z9);
    }

    public void setCallback(InterfaceC5545a interfaceC5545a) {
        this.f16597g = interfaceC5545a;
    }

    public void setExpandState(boolean z9) {
        this.f16593c.setImageResource(z9 ? C5421R.drawable.cxai_icon_export : C5421R.drawable.cxai_icon_retract);
        this.f16595e.m18152o(z9 ? this.f16596f : null);
        this.f16594d.setVisibility(z9 ? 0 : 8);
    }

    public RefSourceView(Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        setOrientation(1);
        m18164b();
        m18165d();
    }

    /* renamed from: b */
    private void m18164b() {
        View.inflate(getContext(), C5421R.layout.cxai_view_ref_source, this);
        this.f16591a = findViewById(C5421R.id.ll_expand);
        this.f16593c = (ImageView) findViewById(C5421R.id.iv_expand);
        this.f16592b = (TextView) findViewById(C5421R.id.tv_title);
        this.f16594d = findViewById(C5421R.id.ll_list_container);
        this.f16591a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC5545a interfaceC5545a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f16591a && (interfaceC5545a = this.f16597g) != null) {
            interfaceC5545a.mo17772a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
