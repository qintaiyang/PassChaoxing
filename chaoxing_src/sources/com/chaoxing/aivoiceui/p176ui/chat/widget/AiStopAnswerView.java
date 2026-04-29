package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiStopAnswerView extends FrameLayout {

    /* renamed from: a */
    public InterfaceC5572a f16779a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiStopAnswerView$a */
    public interface InterfaceC5572a {
        /* renamed from: a */
        void m18374a(int i9);
    }

    public AiStopAnswerView(@NonNull Context context) {
        this(context, null);
    }

    public AiStopAnswerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnVisibilityChangeListener(InterfaceC5572a interfaceC5572a) {
        this.f16779a = interfaceC5572a;
    }

    public AiStopAnswerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        View.inflate(getContext(), C5421R.layout.cxai_view_stop_answer, this);
    }

    @Override // android.view.View
    public void setVisibility(int i9) {
        int visibility = getVisibility();
        super.setVisibility(i9);
        InterfaceC5572a interfaceC5572a = this.f16779a;
        if (interfaceC5572a != null && visibility != i9) {
            interfaceC5572a.m18374a(i9);
        }
    }
}
