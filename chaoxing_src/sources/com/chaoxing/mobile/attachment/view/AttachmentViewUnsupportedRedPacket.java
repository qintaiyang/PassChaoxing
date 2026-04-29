package com.chaoxing.mobile.attachment.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.mobile.attachment.C8279R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AttachmentViewUnsupportedRedPacket extends AttachmentView {

    /* renamed from: m */
    public TextView f27472m;

    public AttachmentViewUnsupportedRedPacket(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return null;
    }

    public AttachmentViewUnsupportedRedPacket(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AttachmentViewUnsupportedRedPacket(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_unsupported_red_packet, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(C8279R.id.tv_message);
        this.f27472m = textView;
        textView.setTextColor(-6710887);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setStyle(int i11) {
        super.setStyle(i11);
        if (i11 == 1) {
            this.f27472m.setTextColor(-13421773);
        }
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
    }
}
