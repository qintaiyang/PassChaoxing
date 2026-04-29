package com.chaoxing.mobile.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationAvatar extends GroupAvatar {

    /* renamed from: v */
    public static final int f33849v = 11;

    public ConversationAvatar(Context context) {
        super(context);
    }

    public ConversationAvatar(Context context, AttributeSet attrs) {
        super(context, attrs);
    }

    @Override // com.chaoxing.mobile.group.p230ui.GroupAvatar
    /* renamed from: e */
    public void mo38551e(int shape) {
        if (shape == 11) {
            this.f51573a.setVisibility(8);
            setBackgroundColor(-1);
            this.f51575c.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        } else {
            this.f51573a.setVisibility(0);
            this.f51575c.setScaleType(ImageView.ScaleType.CENTER_CROP);
            super.mo38551e(shape);
        }
    }

    public ConversationAvatar(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }
}
