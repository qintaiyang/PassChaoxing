package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bumptech.glide.ComponentCallbacks2C4877c;
import com.chaoxing.aicommon.utils.C5133d;
import com.chaoxing.aicore.data.AiRelationQuestion;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiRelationQuestionView extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f16768a;

    /* renamed from: b */
    public ImageView f16769b;

    /* renamed from: c */
    public LinearLayout f16770c;

    /* renamed from: d */
    public int f16771d;

    /* renamed from: e */
    public List<AiRelationQuestion> f16772e;

    /* renamed from: f */
    public InterfaceC5571a f16773f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiRelationQuestionView$a */
    public interface InterfaceC5571a {
        /* renamed from: a */
        void mo18368a(AiRelationQuestion aiRelationQuestion);
    }

    public AiRelationQuestionView(Context context) {
        this(context, null);
    }

    public AiRelationQuestionView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    public final void m18364b(int i9) {
        List<AiRelationQuestion> list = this.f16772e;
        if (list == null || i9 >= list.size()) {
            return;
        }
        AiRelationQuestion aiRelationQuestion = this.f16772e.get(i9);
        InterfaceC5571a interfaceC5571a = this.f16773f;
        if (interfaceC5571a != null) {
            interfaceC5571a.mo18368a(aiRelationQuestion);
        }
    }

    /* renamed from: c */
    public void m18365c() {
        this.f16768a.setVisibility(8);
        setVisibility(8);
    }

    /* renamed from: e */
    public void m18367e() {
        this.f16768a.setVisibility(0);
        this.f16770c.setVisibility(8);
        setVisibility(0);
    }

    public void setCallback(InterfaceC5571a interfaceC5571a) {
        this.f16773f = interfaceC5571a;
    }

    public void setData(List<AiRelationQuestion> list) {
        this.f16768a.setVisibility(8);
        this.f16772e = list;
        if (list == null || list.isEmpty()) {
            setVisibility(8);
            return;
        }
        this.f16770c.removeAllViews();
        int i9 = 0;
        while (i9 < this.f16772e.size()) {
            TextView textViewM18363a = m18363a(i9 > 0 ? this.f16771d : 0);
            textViewM18363a.setText(this.f16772e.get(i9).getTitle());
            textViewM18363a.setOnClickListener(this);
            i9++;
        }
        this.f16770c.setVisibility(0);
        setVisibility(0);
    }

    public AiRelationQuestionView(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        this.f16771d = 0;
        m18366d();
        this.f16771d = (int) C5133d.m15540a(context, 6.0f);
    }

    /* renamed from: a */
    public final TextView m18363a(int i9) {
        TextView textView = (TextView) LayoutInflater.from(getContext()).inflate(C5421R.layout.cxai_view_item_search_recommend, (ViewGroup) this, false);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = i9;
        this.f16770c.addView(textView, layoutParams);
        return textView;
    }

    /* renamed from: d */
    public final void m18366d() {
        View.inflate(getContext(), C5421R.layout.cxai_view_search_recommend, this);
        this.f16768a = findViewById(C5421R.id.rl_loading);
        this.f16769b = (ImageView) findViewById(C5421R.id.iv_loading);
        this.f16770c = (LinearLayout) findViewById(C5421R.id.ll_content);
        ComponentCallbacks2C4877c.m14084E(getContext()).m14325w().mo14242p(Integer.valueOf(C5421R.drawable.cxai_gif_loading_new)).m14277m1(this.f16769b);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        int childCount = this.f16770c.getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            if (view == this.f16770c.getChildAt(i9)) {
                m18364b(i9);
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
