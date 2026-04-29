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
public class AttachmentViewUnsupportedType extends AttachmentView {

    /* renamed from: m */
    public TextView f27473m;

    public AttachmentViewUnsupportedType(@NonNull Context context) {
        this(context, null);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public View getAttTitleView() {
        return null;
    }

    public AttachmentViewUnsupportedType(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    /* renamed from: h */
    public void mo31886h() {
        this.f27473m.setText("当前版本不支持该类型，\n请升级客户端");
    }

    public void setMessage(String str) {
        this.f27473m.setText(str);
    }

    public AttachmentViewUnsupportedType(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        LayoutInflater.from(context).inflate(C8279R.layout.lib_attachment_view_unsupported_type, (ViewGroup) this, true);
        this.f27473m = (TextView) findViewById(C8279R.id.tv_message);
    }

    @Override // com.chaoxing.mobile.attachment.view.AttachmentView
    public void setAttBackground(Drawable drawable) {
        setBackground(drawable);
    }
}
