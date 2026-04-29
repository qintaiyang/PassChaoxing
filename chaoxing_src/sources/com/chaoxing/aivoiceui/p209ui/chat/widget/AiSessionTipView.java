package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSessionTipView extends RelativeLayout {

    /* renamed from: a */
    public TextView f18505a;

    public AiSessionTipView(@NonNull Context context) {
        this(context, null);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTipContent(String str) {
        this.f18505a.setText(str);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        this(context, attributeSet, i11, 0);
    }

    /* renamed from: a */
    public final void m21622a() {
        View.inflate(getContext(), C5947R.layout.cxai_view_session_tip, this);
        this.f18505a = (TextView) findViewById(C5947R.id.tv_tip);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        m21622a();
    }
}
