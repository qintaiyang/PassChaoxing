package com.chaoxing.android.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CxToastView extends ToastView {

    /* renamed from: a */
    public TextView f20039a;

    public CxToastView(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.android.widget.ToastView
    public void setText(int i11) {
        this.f20039a.setText(i11);
    }

    public CxToastView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.android.widget.ToastView
    @Nullable
    public CharSequence getText() {
        return this.f20039a.getText();
    }

    @Override // com.chaoxing.android.widget.ToastView
    public void setText(@NonNull CharSequence charSequence) {
        this.f20039a.setText(charSequence);
    }

    public CxToastView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    public void m23601a() {
        View.inflate(getContext(), C6517R.layout.cx_widget_view_toast, this);
        this.f20039a = (TextView) findViewById(C6517R.id.cx_widget_toast_text_view);
    }

    public CxToastView(Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        m23601a();
    }
}
