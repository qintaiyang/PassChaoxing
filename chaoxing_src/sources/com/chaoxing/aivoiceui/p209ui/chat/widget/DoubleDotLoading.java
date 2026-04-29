package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.aivoiceui.C5947R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DoubleDotLoading extends AppCompatImageView {

    /* renamed from: a */
    public AnimationDrawable f18518a;

    public DoubleDotLoading(@NonNull Context context) {
        this(context, null);
    }

    public DoubleDotLoading(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    private void m21630b() {
        setImageResource(C5947R.drawable.cxai_loading_double_dot);
        this.f18518a = (AnimationDrawable) getDrawable();
    }

    /* renamed from: a */
    public void m21631a() {
        if (!this.f18518a.isRunning()) {
            this.f18518a.stop();
        }
        setVisibility(8);
    }

    /* renamed from: c */
    public void m21632c() {
        if (!this.f18518a.isRunning()) {
            this.f18518a.start();
        }
        setVisibility(0);
    }

    public DoubleDotLoading(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21630b();
    }
}
