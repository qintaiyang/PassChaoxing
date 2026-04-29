package eightbitlab.com.blurview;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import r30.C39405g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class BlurTarget extends FrameLayout {

    /* renamed from: b */
    public static final boolean f126489b;

    /* renamed from: a */
    public RenderNode f126490a;

    public BlurTarget(@NonNull Context context) {
        super(context);
        if (f126489b) {
            this.f126490a = C39405g.m160198a("BlurViewHost node");
        }
    }

    static {
        f126489b = Build.VERSION.SDK_INT >= 31;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(@NonNull Canvas canvas) {
        if (!f126489b || !canvas.isHardwareAccelerated()) {
            super.dispatchDraw(canvas);
            return;
        }
        this.f126490a.setPosition(0, 0, getWidth(), getHeight());
        super.dispatchDraw(this.f126490a.beginRecording());
        this.f126490a.endRecording();
        canvas.drawRenderNode(this.f126490a);
    }

    public BlurTarget(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        if (f126489b) {
            this.f126490a = C39405g.m160198a("BlurViewHost node");
        }
    }

    public BlurTarget(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        if (f126489b) {
            this.f126490a = C39405g.m160198a("BlurViewHost node");
        }
    }

    @RequiresApi(api = 21)
    public BlurTarget(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11, int i12) {
        super(context, attributeSet, i11, i12);
        if (f126489b) {
            this.f126490a = C39405g.m160198a("BlurViewHost node");
        }
    }
}
