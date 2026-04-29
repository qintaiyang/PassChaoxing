package com.chaoxing.aivoiceui.p176ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aivoiceui.C5421R;
import p279m7.InterfaceC6246f;
import p363u5.AbstractC7384m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerErrorView extends FrameLayout implements InterfaceC5510p {

    /* renamed from: a */
    public TextView f16167a;

    public AiAnswerErrorView(@NonNull Context context) {
        this(context, null);
    }

    public AiAnswerErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: c */
    public void mo17661c(AbstractC7384m abstractC7384m, InterfaceC6246f interfaceC6246f) {
        AiErrorMessage aiErrorMessage = (AiErrorMessage) abstractC7384m;
        if (TextUtils.isEmpty(aiErrorMessage.m16175w0())) {
            this.f16167a.setTextColor(-7696231);
            this.f16167a.setTextSize(2, 13.0f);
        } else {
            this.f16167a.setTextColor(-14999770);
            this.f16167a.setTextSize(2, 15.0f);
        }
        this.f16167a.setText(aiErrorMessage.m16176x0());
    }

    public AiAnswerErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m17674a();
    }

    /* renamed from: a */
    private void m17674a() {
        this.f16167a = (TextView) View.inflate(getContext(), C5421R.layout.cxai_view_chat_answer_error, this).findViewById(C5421R.id.tv_content);
    }

    @Override // p299o7.InterfaceC6340a
    /* renamed from: f */
    public void mo17662f() {
    }
}
