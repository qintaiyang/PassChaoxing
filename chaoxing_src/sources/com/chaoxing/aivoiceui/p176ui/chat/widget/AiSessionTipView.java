package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiSessionTipView extends RelativeLayout {

    /* renamed from: a */
    public TextView f16778a;

    public AiSessionTipView(@NonNull Context context) {
        this(context, null);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setTipContent(String str) {
        this.f16778a.setText(str);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        this(context, attributeSet, i9, 0);
    }

    /* renamed from: a */
    public final void m18373a() {
        View.inflate(getContext(), C5421R.layout.cxai_view_session_tip, this);
        this.f16778a = (TextView) findViewById(C5421R.id.tv_tip);
    }

    public AiSessionTipView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9, int i10) {
        super(context, attributeSet, i9, i10);
        m18373a();
    }
}
