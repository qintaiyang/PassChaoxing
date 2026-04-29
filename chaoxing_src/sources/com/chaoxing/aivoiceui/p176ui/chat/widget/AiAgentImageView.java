package com.chaoxing.aivoiceui.p176ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5133d;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentImageView extends ShapeableImageView {

    /* renamed from: a */
    public int f16714a;

    /* renamed from: b */
    public int f16715b;

    public AiAgentImageView(@NonNull Context context) {
        this(context, null);
    }

    public AiAgentImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m18320c(int i9, int i10) {
        if (i9 <= 0) {
            i9 = this.f16715b;
        }
        if (i10 <= 0) {
            i10 = this.f16715b;
        }
        int iMin = Math.min(i9, i10);
        int i11 = this.f16715b;
        if (iMin < i11) {
            if (i9 == iMin) {
                i10 = Math.min((int) (((i10 * 1.0f) / i9) * i11), this.f16714a);
                i9 = i11;
            } else {
                i9 = Math.min((int) (((i9 * 1.0f) / i10) * i11), this.f16714a);
                i10 = i11;
            }
        }
        int iMax = Math.max(i9, i10);
        int i12 = this.f16714a;
        if (iMax > i12) {
            if (i9 > i10) {
                i10 = Math.max(this.f16715b, (int) (((i10 * 1.0f) / i9) * i12));
                i9 = i12;
            } else {
                i9 = Math.max(this.f16715b, (int) (((i9 * 1.0f) / i10) * i12));
                i10 = i12;
            }
        }
        m18319b(i9, i10);
    }

    public AiAgentImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
        m18318a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    private void m18318a() {
        this.f16714a = (int) C5133d.m15540a(getContext(), 200.0f);
        this.f16715b = (int) C5133d.m15540a(getContext(), 90.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m18319b(int i9, int i10) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i9;
        layoutParams.height = i10;
        setLayoutParams(layoutParams);
    }
}
