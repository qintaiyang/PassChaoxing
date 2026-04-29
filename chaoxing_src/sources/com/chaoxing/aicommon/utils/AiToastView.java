package com.chaoxing.aicommon.utils;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoicecore.C5946R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiToastView extends ToastView {

    /* renamed from: a */
    public TextView f16822a;

    public AiToastView(Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.aicommon.utils.ToastView
    public void setText(int resId) {
        this.f16822a.setText(resId);
    }

    public AiToastView(Context context, @Nullable AttributeSet attrs) {
        this(context, attrs, 0);
    }

    @Override // com.chaoxing.aicommon.utils.ToastView
    @Nullable
    public CharSequence getText() {
        return this.f16822a.getText();
    }

    @Override // com.chaoxing.aicommon.utils.ToastView
    public void setText(@NonNull CharSequence text) {
        this.f16822a.setText(text);
    }

    public AiToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        this(context, attrs, defStyleAttr, 0);
    }

    /* renamed from: a */
    public void m18798a() {
        View.inflate(getContext(), C5946R.layout.cxai_widget_view_toast, this);
        this.f16822a = (TextView) findViewById(C5946R.id.ai_widget_toast_text_view);
    }

    public AiToastView(Context context, @Nullable AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        m18798a();
    }
}
