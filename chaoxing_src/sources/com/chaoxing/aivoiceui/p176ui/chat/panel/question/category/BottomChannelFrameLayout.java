package com.chaoxing.aivoiceui.p176ui.chat.panel.question.category;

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
    public boolean f16452a;

    public BottomChannelFrameLayout(@NonNull Context context) {
        super(context);
    }

    public BottomChannelFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* renamed from: b */
    public final void m17971b() {
        if (this.f16452a) {
            animate().cancel();
            if (getVisibility() != 0) {
                setVisibility(4);
            } else {
                setAlpha(1.0f);
                animate().alpha(0.0f).setDuration(400L).withEndAction(new Runnable() { // from class: t7.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f22821a.setVisibility(4);
                    }
                }).start();
            }
        }
    }

    /* renamed from: c */
    public final void m17972c() {
        if (this.f16452a) {
            setVisibility(4);
        }
    }

    /* renamed from: e */
    public void m17974e(AiChannelVisible aiChannelVisible) {
        if (aiChannelVisible == AiChannelVisible.gone) {
            setVisibility(8);
            return;
        }
        if (aiChannelVisible == AiChannelVisible.no_anim_invisible) {
            m17972c();
            return;
        }
        if (aiChannelVisible == AiChannelVisible.anim_invisible) {
            m17971b();
        } else if (aiChannelVisible == AiChannelVisible.show) {
            m17975f();
        } else if (aiChannelVisible == AiChannelVisible.anim_show) {
            m17976g();
        }
    }

    /* renamed from: f */
    public final void m17975f() {
        if (this.f16452a) {
            setVisibility(0);
        }
    }

    /* renamed from: g */
    public final void m17976g() {
        if (this.f16452a) {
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

    public void setEnableVisible(boolean z9) {
        this.f16452a = z9;
    }

    public BottomChannelFrameLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i9) {
        super(context, attributeSet, i9);
    }

    /* renamed from: d */
    public boolean m17973d() {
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
