package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import com.chaoxing.aivoiceui.C5421R;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class DoubleDotLoading extends AppCompatImageView {

    /* renamed from: a */
    public AnimationDrawable f16791a;

    public DoubleDotLoading(@NonNull Context context) {
        this(context, null);
    }

    public DoubleDotLoading(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: b */
    private void m18381b() {
        setImageResource(C5421R.drawable.cxai_loading_double_dot);
        this.f16791a = (AnimationDrawable) getDrawable();
    }

    /* renamed from: a */
    public void m18382a() {
        if (!this.f16791a.isRunning()) {
            this.f16791a.stop();
        }
        setVisibility(8);
    }

    /* renamed from: c */
    public void m18383c() {
        if (!this.f16791a.isRunning()) {
            this.f16791a.start();
        }
        setVisibility(0);
    }

    public DoubleDotLoading(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18381b();
    }
}
