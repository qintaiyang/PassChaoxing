package com.chaoxing.aivoiceui.p209ui.chat.adapter.answer;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.persistent.message.model.AiErrorMessage;
import com.chaoxing.aivoiceui.C5947R;
import p762m7.InterfaceC37685f;
import p978u5.AbstractC40454m;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAnswerErrorView extends FrameLayout implements InterfaceC6036p {

    /* renamed from: a */
    public TextView f17894a;

    public AiAnswerErrorView(@NonNull Context context) {
        this(context, null);
    }

    public AiAnswerErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: c */
    public void mo20920c(AbstractC40454m abstractC40454m, InterfaceC37685f interfaceC37685f) {
        AiErrorMessage aiErrorMessage = (AiErrorMessage) abstractC40454m;
        if (TextUtils.isEmpty(aiErrorMessage.m19435w0())) {
            this.f17894a.setTextColor(-7696231);
            this.f17894a.setTextSize(2, 13.0f);
        } else {
            this.f17894a.setTextColor(-14999770);
            this.f17894a.setTextSize(2, 15.0f);
        }
        this.f17894a.setText(aiErrorMessage.m19436x0());
    }

    public AiAnswerErrorView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m20933a();
    }

    /* renamed from: a */
    private void m20933a() {
        this.f17894a = (TextView) View.inflate(getContext(), C5947R.layout.cxai_view_chat_answer_error, this).findViewById(C5947R.id.tv_content);
    }

    @Override // p804o7.InterfaceC38109a
    /* renamed from: f */
    public void mo20921f() {
    }
}
