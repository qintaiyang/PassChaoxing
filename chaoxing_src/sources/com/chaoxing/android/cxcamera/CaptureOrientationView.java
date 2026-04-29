package com.chaoxing.android.cxcamera;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Property;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.View;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CaptureOrientationView extends AppCompatImageView {

    /* renamed from: a */
    public final OrientationEventListener f19028a;

    /* renamed from: b */
    public boolean f19029b;

    /* renamed from: c */
    public int f19030c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.android.cxcamera.CaptureOrientationView$a */
    public class C6186a extends OrientationEventListener {
        public C6186a(Context context) {
            super(context);
        }

        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i11) {
            int i12 = (i11 < 45 || i11 >= 135) ? (i11 < 135 || i11 >= 225) ? (i11 < 225 || i11 >= 315) ? 0 : 90 : 180 : 270;
            if (CaptureOrientationView.this.f19030c == i12) {
                return;
            }
            CaptureOrientationView.this.f19030c = i12;
            if (CaptureOrientationView.this.f19029b) {
                CaptureOrientationView.this.setPictureRotation(i12);
            }
        }
    }

    public CaptureOrientationView(@NonNull Context context) {
        this(context, null);
    }

    public CaptureOrientationView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    private int getScreenOrientation() {
        Display display = Build.VERSION.SDK_INT >= 30 ? getContext().getDisplay() : ((WindowManager) getContext().getSystemService("window")).getDefaultDisplay();
        if (display == null) {
            return 0;
        }
        int rotation = display.getRotation();
        if (rotation == 1) {
            return 90;
        }
        if (rotation == 2) {
            return 180;
        }
        return rotation == 3 ? 270 : 0;
    }

    public void setRotatable(boolean z11) {
        this.f19029b = z11;
        setPictureRotation(z11 ? this.f19030c : getScreenOrientation());
    }

    public CaptureOrientationView(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f19029b = true;
        this.f19030c = -1;
        C6186a c6186a = new C6186a(context);
        this.f19028a = c6186a;
        c6186a.enable();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPictureRotation(int i11) {
        float rotation = getRotation();
        float fAbs = Math.abs(i11 - getScreenOrientation());
        if (rotation != fAbs && fAbs - rotation > 180.0f) {
            fAbs = -90.0f;
        }
        if (fAbs != rotation) {
            ObjectAnimator.ofFloat(this, (Property<CaptureOrientationView, Float>) View.ROTATION, rotation, fAbs).start();
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f19028a.disable();
    }
}
