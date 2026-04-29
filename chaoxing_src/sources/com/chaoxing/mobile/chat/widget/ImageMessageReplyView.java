package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.chaoxing.android.util.C6514d;
import com.hyphenate.chat.EMMessage;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImageMessageReplyView extends ImageMessageView {
    public ImageMessageReplyView(Context context) {
        super(context);
    }

    public ImageMessageReplyView(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.chat.widget.ImageMessageView
    /* renamed from: k */
    public boolean mo38775k(EMMessage emMessage, String url, String path) {
        boolean zMo38775k = super.mo38775k(emMessage, url, path);
        setClickable(false);
        return zMo38775k;
    }

    @Override // com.chaoxing.mobile.chat.widget.ImageMessageView
    /* renamed from: m */
    public boolean mo38776m(EMMessage emMessage) {
        boolean zMo38776m = super.mo38776m(emMessage);
        setClickable(false);
        return zMo38776m;
    }

    @Override // com.chaoxing.mobile.chat.widget.ImageMessageView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.f34163i = (int) C6514d.m23592a(getContext(), 100.0f);
        this.f34157c.setVisibility(8);
        this.f34158d.setVisibility(8);
    }
}
