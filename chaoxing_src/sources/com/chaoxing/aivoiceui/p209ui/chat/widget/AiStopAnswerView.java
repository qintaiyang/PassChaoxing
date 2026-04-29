package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiStopAnswerView extends FrameLayout {

    /* renamed from: a */
    public InterfaceC6098a f18506a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aivoiceui.ui.chat.widget.AiStopAnswerView$a */
    public interface InterfaceC6098a {
        /* renamed from: a */
        void m21623a(int i11);
    }

    public AiStopAnswerView(@NonNull Context context) {
        this(context, null);
    }

    public AiStopAnswerView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setOnVisibilityChangeListener(InterfaceC6098a interfaceC6098a) {
        this.f18506a = interfaceC6098a;
    }

    public AiStopAnswerView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        View.inflate(getContext(), C5947R.layout.cxai_view_stop_answer, this);
    }

    @Override // android.view.View
    public void setVisibility(int i11) {
        int visibility = getVisibility();
        super.setVisibility(i11);
        InterfaceC6098a interfaceC6098a = this.f18506a;
        if (interfaceC6098a != null && visibility != i11) {
            interfaceC6098a.m21623a(i11);
        }
    }
}
