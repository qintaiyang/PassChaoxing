package com.chaoxing.aivoiceui.p209ui.chat.refsource;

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
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.List;
import m30.InterfaceC37621c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class RefSourceView extends LinearLayout implements View.OnClickListener, InterfaceC37621c {

    /* renamed from: a */
    public View f18318a;

    /* renamed from: b */
    public TextView f18319b;

    /* renamed from: c */
    public ImageView f18320c;

    /* renamed from: d */
    public View f18321d;

    /* renamed from: e */
    public RefSourceAdapter f18322e;

    /* renamed from: f */
    public List<AiSearchTextResult> f18323f;

    /* renamed from: g */
    public InterfaceC6071a f18324g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.refsource.RefSourceView$a */
    public interface InterfaceC6071a {
        /* renamed from: a */
        void mo21024a();

        /* renamed from: b */
        void mo21025b(AiSearchTextResult aiSearchTextResult, int i11);
    }

    public RefSourceView(Context context) {
        this(context, null);
    }

    public RefSourceView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: d */
    private void m21415d() {
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C5947R.id.rv_ref);
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(getContext()));
        swipeRecyclerView.setOnItemClickListener(this);
        RefSourceAdapter refSourceAdapter = new RefSourceAdapter();
        this.f18322e = refSourceAdapter;
        swipeRecyclerView.setAdapter(refSourceAdapter);
    }

    @Override // m30.InterfaceC37621c
    /* renamed from: a */
    public void mo20919a(View view, int i11) {
        AiSearchTextResult aiSearchTextResultM21401n = this.f18322e.m21401n(i11);
        InterfaceC6071a interfaceC6071a = this.f18324g;
        if (interfaceC6071a != null) {
            interfaceC6071a.mo21025b(aiSearchTextResultM21401n, i11);
        }
    }

    /* renamed from: c */
    public void m21416c(String str, List<AiSearchTextResult> list, boolean z11) {
        this.f18323f = list;
        if (TextUtils.isEmpty(str)) {
            this.f18319b.setText(String.format(getContext().getString(C5947R.string.cxai_search_from), Integer.valueOf(list.size())));
        } else {
            this.f18319b.setText(str);
        }
        setExpandState(z11);
    }

    public void setCallback(InterfaceC6071a interfaceC6071a) {
        this.f18324g = interfaceC6071a;
    }

    public void setExpandState(boolean z11) {
        this.f18320c.setImageResource(z11 ? C5947R.drawable.cxai_icon_export : C5947R.drawable.cxai_icon_retract);
        this.f18322e.m21402o(z11 ? this.f18323f : null);
        this.f18321d.setVisibility(z11 ? 0 : 8);
    }

    public RefSourceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        setOrientation(1);
        m21414b();
        m21415d();
    }

    /* renamed from: b */
    private void m21414b() {
        View.inflate(getContext(), C5947R.layout.cxai_view_ref_source, this);
        this.f18318a = findViewById(C5947R.id.ll_expand);
        this.f18320c = (ImageView) findViewById(C5947R.id.iv_expand);
        this.f18319b = (TextView) findViewById(C5947R.id.tv_title);
        this.f18321d = findViewById(C5947R.id.ll_list_container);
        this.f18318a.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        InterfaceC6071a interfaceC6071a;
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f18318a && (interfaceC6071a = this.f18324g) != null) {
            interfaceC6071a.mo21024a();
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
