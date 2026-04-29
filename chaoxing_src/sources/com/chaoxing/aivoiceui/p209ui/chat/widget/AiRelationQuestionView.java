package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.aicommon.utils.C5659d;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRelationQuestionView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f18495a;

    /* renamed from: b */
    public ImageView f18496b;

    /* renamed from: c */
    public LinearLayout f18497c;

    /* renamed from: d */
    public int f18498d;

    /* renamed from: e */
    public List<AiRelationQuestion> f18499e;

    /* renamed from: f */
    public InterfaceC6097a f18500f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiRelationQuestionView$a */
    public interface InterfaceC6097a {
        /* renamed from: a */
        void mo21617a(AiRelationQuestion aiRelationQuestion);
    }

    public AiRelationQuestionView(Context context) {
        this(context, null);
    }

    public AiRelationQuestionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m21613b(int i11) {
        List<AiRelationQuestion> list = this.f18499e;
        if (list == null || i11 >= list.size()) {
            return;
        }
        AiRelationQuestion aiRelationQuestion = this.f18499e.get(i11);
        InterfaceC6097a interfaceC6097a = this.f18500f;
        if (interfaceC6097a != null) {
            interfaceC6097a.mo21617a(aiRelationQuestion);
        }
    }

    /* renamed from: c */
    public void m21614c() {
        this.f18495a.setVisibility(8);
        setVisibility(8);
    }

    /* renamed from: e */
    public void m21616e() {
        this.f18495a.setVisibility(0);
        this.f18497c.setVisibility(8);
        setVisibility(0);
    }

    public void setCallback(InterfaceC6097a interfaceC6097a) {
        this.f18500f = interfaceC6097a;
    }

    public void setData(List<AiRelationQuestion> list) {
        this.f18495a.setVisibility(8);
        this.f18499e = list;
        if (list == null || list.isEmpty()) {
            setVisibility(8);
            return;
        }
        this.f18497c.removeAllViews();
        int i11 = 0;
        while (i11 < this.f18499e.size()) {
            TextView textViewM21612a = m21612a(i11 > 0 ? this.f18498d : 0);
            textViewM21612a.setText(this.f18499e.get(i11).getTitle());
            textViewM21612a.setOnClickListener(this);
            i11++;
        }
        this.f18497c.setVisibility(0);
        setVisibility(0);
    }

    public AiRelationQuestionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f18498d = 0;
        m21615d();
        this.f18498d = (int) C5659d.m18810a(context, 6.0f);
    }

    /* renamed from: a */
    public final TextView m21612a(int i11) {
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C5947R.layout.cxai_view_item_search_recommend, (ViewGroup) this, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = i11;
        this.f18497c.addView(textView, layoutParams);
        return textView;
    }

    /* renamed from: d */
    public final void m21615d() {
        View.inflate(getContext(), C5947R.layout.cxai_view_search_recommend, this);
        this.f18495a = findViewById(C5947R.id.rl_loading);
        this.f18496b = (ImageView) findViewById(C5947R.id.iv_loading);
        this.f18497c = (LinearLayout) findViewById(C5947R.id.ll_content);
        ComponentCallbacks2C5403c.m17354E(getContext()).mo17595w().mo17512p(Integer.valueOf(C5947R.drawable.cxai_gif_loading_new)).m17547m1(this.f18496b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int childCount = this.f18497c.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (view == this.f18497c.getChildAt(i11)) {
                m21613b(i11);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
