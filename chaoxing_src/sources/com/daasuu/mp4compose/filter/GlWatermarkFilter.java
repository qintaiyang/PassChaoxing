package com.daasuu.mp4compose.filter;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class GlWatermarkFilter extends AbstractC25437z {

    /* renamed from: w */
    public Bitmap f96800w;

    /* renamed from: x */
    public Position f96801x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Position {
        LEFT_TOP,
        LEFT_BOTTOM,
        RIGHT_TOP,
        RIGHT_BOTTOM
    }

    public GlWatermarkFilter(Bitmap bitmap) {
        this.f96801x = Position.LEFT_TOP;
        this.f96800w = bitmap;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.daasuu.mp4compose.filter.GlWatermarkFilter$a */
    public static /* synthetic */ class C25394a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f96802a;

        static {
            int[] iArr = new int[Position.values().length];
            f96802a = iArr;
            try {
                iArr[Position.LEFT_TOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f96802a[Position.LEFT_BOTTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f96802a[Position.RIGHT_TOP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f96802a[Position.RIGHT_BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // com.daasuu.mp4compose.filter.AbstractC25437z
    /* renamed from: m */
    public void mo103901m(Canvas canvas) {
        Bitmap bitmap = this.f96800w;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        int i11 = C25394a.f96802a[this.f96801x.ordinal()];
        if (i11 == 1) {
            canvas.drawBitmap(this.f96800w, 0.0f, 0.0f, (Paint) null);
            return;
        }
        if (i11 == 2) {
            canvas.drawBitmap(this.f96800w, 0.0f, canvas.getHeight() - this.f96800w.getHeight(), (Paint) null);
        } else if (i11 == 3) {
            canvas.drawBitmap(this.f96800w, canvas.getWidth() - this.f96800w.getWidth(), 0.0f, (Paint) null);
        } else {
            if (i11 != 4) {
                return;
            }
            canvas.drawBitmap(this.f96800w, canvas.getWidth() - this.f96800w.getWidth(), canvas.getHeight() - this.f96800w.getHeight(), (Paint) null);
        }
    }

    public GlWatermarkFilter(Bitmap bitmap, Position position) {
        Position position2 = Position.LEFT_TOP;
        this.f96800w = bitmap;
        this.f96801x = position;
    }
}
