package com.chaoxing.aivoiceui.p176ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.chaoxing.aivoiceui.C5421R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolbar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f17103a;

    /* renamed from: b */
    public TextView f17104b;

    /* renamed from: c */
    public TextView f17105c;

    /* renamed from: d */
    public TextView f17106d;

    /* renamed from: e */
    public InterfaceC5617a f17107e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiToolbar$a */
    public interface InterfaceC5617a {
        /* renamed from: a */
        void mo18865a(AiToolbar aiToolbar, View view);
    }

    public AiToolbar(Context context) {
        this(context, null);
    }

    public AiToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public View getBackView() {
        return this.f17104b;
    }

    public View getLeftView() {
        return this.f17104b;
    }

    public TextView getRightView() {
        return this.f17105c;
    }

    public View getTagView() {
        return this.f17103a;
    }

    public TextView getTitleView() {
        return this.f17106d;
    }

    public void setCallback(InterfaceC5617a interfaceC5617a) {
        this.f17107e = interfaceC5617a;
    }

    public void setLeftImage(@DrawableRes int i9) {
        this.f17104b.setText("");
        this.f17104b.setCompoundDrawablesRelativeWithIntrinsicBounds(i9, 0, 0, 0);
    }

    public void setLeftText(@StringRes int i9) {
        this.f17104b.setText(i9);
        this.f17104b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }

    public void setRightText(@StringRes int i9) {
        this.f17105c.setText(i9);
        this.f17105c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }

    public void setTitle(String str) {
        this.f17106d.setText(str);
    }

    public AiToolbar(Context context, AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18864a();
    }

    /* renamed from: a */
    public final void m18864a() {
        View.inflate(getContext(), C5421R.layout.cxai_view_toolbar, this);
        this.f17103a = findViewById(C5421R.id.view_tag);
        this.f17104b = (TextView) findViewById(C5421R.id.tv_left);
        this.f17106d = (TextView) findViewById(C5421R.id.tv_title);
        TextView textView = (TextView) findViewById(C5421R.id.tv_right);
        this.f17105c = textView;
        textView.setOnClickListener(this);
        this.f17104b.setOnClickListener(this);
        this.f17104b.setCompoundDrawablesRelativeWithIntrinsicBounds(C5421R.drawable.cxai_ic_back, 0, 0, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC5617a interfaceC5617a = this.f17107e;
        if (interfaceC5617a != null) {
            interfaceC5617a.mo18865a(this, view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
