package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.chaoxing.aivoiceui.p209ui.chat.adapter.widget.AiMessageView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.mobile.C8207R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class RobotAnswerMessageView extends TextMessageView {

    /* renamed from: l */
    public AiMessageView f34252l;

    public RobotAnswerMessageView(Context context) {
        super(context);
    }

    public RobotAnswerMessageView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.chat.widget.TextMessageView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34252l = (AiMessageView) findViewById(C8207R.id.view_ai_message);
        C6514d.m23592a(getContext(), 12.0f);
        C6784m.m24779o(this.f34290a, false);
    }
}
