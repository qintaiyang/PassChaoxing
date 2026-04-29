package com.chaoxing.aivoiceui.p209ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import com.chaoxing.aivoiceui.C5947R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToolbar extends RelativeLayout implements View.OnClickListener {

    /* renamed from: a */
    public View f18830a;

    /* renamed from: b */
    public TextView f18831b;

    /* renamed from: c */
    public TextView f18832c;

    /* renamed from: d */
    public TextView f18833d;

    /* renamed from: e */
    public InterfaceC6143a f18834e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.view.AiToolbar$a */
    public interface InterfaceC6143a {
        /* renamed from: a */
        void mo22104a(AiToolbar aiToolbar, View view);
    }

    public AiToolbar(Context context) {
        this(context, null);
    }

    public AiToolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Deprecated
    public View getBackView() {
        return this.f18831b;
    }

    public View getLeftView() {
        return this.f18831b;
    }

    public TextView getRightView() {
        return this.f18832c;
    }

    public View getTagView() {
        return this.f18830a;
    }

    public TextView getTitleView() {
        return this.f18833d;
    }

    public void setCallback(InterfaceC6143a interfaceC6143a) {
        this.f18834e = interfaceC6143a;
    }

    public void setLeftImage(@DrawableRes int i11) {
        this.f18831b.setText("");
        this.f18831b.setCompoundDrawablesRelativeWithIntrinsicBounds(i11, 0, 0, 0);
    }

    public void setLeftText(@StringRes int i11) {
        this.f18831b.setText(i11);
        this.f18831b.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }

    public void setRightText(@StringRes int i11) {
        this.f18832c.setText(i11);
        this.f18832c.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, 0, 0);
    }

    public void setTitle(String str) {
        this.f18833d.setText(str);
    }

    public AiToolbar(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m22103a();
    }

    /* renamed from: a */
    public final void m22103a() {
        View.inflate(getContext(), C5947R.layout.cxai_view_toolbar, this);
        this.f18830a = findViewById(C5947R.id.view_tag);
        this.f18831b = (TextView) findViewById(C5947R.id.tv_left);
        this.f18833d = (TextView) findViewById(C5947R.id.tv_title);
        TextView textView = (TextView) findViewById(C5947R.id.tv_right);
        this.f18832c = textView;
        textView.setOnClickListener(this);
        this.f18831b.setOnClickListener(this);
        this.f18831b.setCompoundDrawablesRelativeWithIntrinsicBounds(C5947R.drawable.cxai_ic_back, 0, 0, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        InterfaceC6143a interfaceC6143a = this.f18834e;
        if (interfaceC6143a != null) {
            interfaceC6143a.mo22104a(this, view);
        }
        NBSActionInstrumentation.onClickEventExit();
    }
}
