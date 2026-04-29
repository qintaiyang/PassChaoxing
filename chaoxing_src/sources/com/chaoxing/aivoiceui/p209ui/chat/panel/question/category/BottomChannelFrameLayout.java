package com.chaoxing.aivoiceui.p209ui.chat.panel.question.category;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.aicore.platform.star.multimodal.AiChannelVisible;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class BottomChannelFrameLayout extends FrameLayout {

    /* renamed from: a */
    public boolean f18179a;

    public BottomChannelFrameLayout(@NonNull Context context) {
        super(context);
    }

    public BottomChannelFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: b */
    public final void m21222b() {
        if (this.f18179a) {
            animate().cancel();
            if (getVisibility() != 0) {
                setVisibility(4);
            } else {
                setAlpha(1.0f);
                animate().alpha(0.0f).setDuration(400L).withEndAction(new Runnable() { // from class: t7.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f146512a.setVisibility(4);
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    public final void m21223c() {
        if (this.f18179a) {
            setVisibility(4);
        }
    }

    /* renamed from: e */
    public void m21225e(AiChannelVisible aiChannelVisible) {
        if (aiChannelVisible == AiChannelVisible.gone) {
            setVisibility(8);
            return;
        }
        if (aiChannelVisible == AiChannelVisible.no_anim_invisible) {
            m21223c();
            return;
        }
        if (aiChannelVisible == AiChannelVisible.anim_invisible) {
            m21222b();
        } else if (aiChannelVisible == AiChannelVisible.show) {
            m21226f();
        } else if (aiChannelVisible == AiChannelVisible.anim_show) {
            m21227g();
        }
    }

    /* renamed from: f */
    public final void m21226f() {
        if (this.f18179a) {
            setVisibility(0);
        }
    }

    /* renamed from: g */
    public final void m21227g() {
        if (this.f18179a) {
            animate().cancel();
            if (getVisibility() == 0) {
                setAlpha(1.0f);
                setVisibility(0);
            } else {
                setAlpha(0.0f);
                animate().alpha(1.0f).setDuration(400L).start();
                setVisibility(0);
            }
        }
    }

    public void setEnableVisible(boolean z11) {
        this.f18179a = z11;
    }

    public BottomChannelFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }

    /* renamed from: d */
    public boolean m21224d() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        animate().cancel();
    }
}
