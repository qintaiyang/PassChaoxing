package com.chaoxing.aivoiceui.p209ui.chat.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicommon.utils.C5659d;
import com.google.android.material.imageview.ShapeableImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiAgentImageView extends ShapeableImageView {

    /* renamed from: a */
    public int f18441a;

    /* renamed from: b */
    public int f18442b;

    public AiAgentImageView(@NonNull Context context) {
        this(context, null);
    }

    public AiAgentImageView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: c */
    public void m21569c(int i11, int i12) {
        if (i11 <= 0) {
            i11 = this.f18442b;
        }
        if (i12 <= 0) {
            i12 = this.f18442b;
        }
        int iMin = Math.min(i11, i12);
        int i13 = this.f18442b;
        if (iMin < i13) {
            if (i11 == iMin) {
                i12 = Math.min((int) (((i12 * 1.0f) / i11) * i13), this.f18441a);
                i11 = i13;
            } else {
                i11 = Math.min((int) (((i11 * 1.0f) / i12) * i13), this.f18441a);
                i12 = i13;
            }
        }
        int iMax = Math.max(i11, i12);
        int i14 = this.f18441a;
        if (iMax > i14) {
            if (i11 > i12) {
                i12 = Math.max(this.f18442b, (int) (((i12 * 1.0f) / i11) * i14));
                i11 = i14;
            } else {
                i11 = Math.max(this.f18442b, (int) (((i11 * 1.0f) / i12) * i14));
                i12 = i14;
            }
        }
        m21568b(i11, i12);
    }

    public AiAgentImageView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        m21567a();
    }

    /* renamed from: a */
    private void m21567a() {
        this.f18441a = (int) C5659d.m18810a(getContext(), 200.0f);
        this.f18442b = (int) C5659d.m18810a(getContext(), 90.0f);
    }

    /* renamed from: b */
    public final void m21568b(int i11, int i12) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.width = i11;
        layoutParams.height = i12;
        setLayoutParams(layoutParams);
    }
}
