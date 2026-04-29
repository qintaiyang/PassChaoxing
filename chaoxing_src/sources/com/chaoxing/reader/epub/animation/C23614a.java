package com.chaoxing.reader.epub.animation;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import com.chaoxing.reader.epub.animation.PageAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.animation.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23614a extends AbstractC23615b {

    /* renamed from: A */
    public final Rect f87893A;

    /* renamed from: B */
    public final GradientDrawable f87894B;

    /* renamed from: C */
    public boolean f87895C;

    /* renamed from: z */
    public final Rect f87896z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.animation.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87897a;

        static {
            int[] iArr = new int[PageAnimation.Direction.values().length];
            f87897a = iArr;
            try {
                iArr[PageAnimation.Direction.NEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: n */
    public void mo95386n(Canvas canvas) {
        if (a.f87897a[this.f87878d.ordinal()] != 1) {
            Rect rect = this.f87896z;
            float f11 = this.f87884j;
            float f12 = this.f87888n;
            rect.left = (int) (f11 - f12);
            this.f87893A.right = (int) f12;
            canvas.drawBitmap(this.f87898r, 0.0f, 0.0f, (Paint) null);
            canvas.drawBitmap(this.f87899s, this.f87896z, this.f87893A, (Paint) null);
            m95388p((int) this.f87888n, canvas);
            return;
        }
        int i11 = this.f87884j;
        int i12 = (int) ((i11 - this.f87886l) + this.f87888n);
        if (i12 > i11) {
            i12 = i11;
        }
        this.f87896z.left = i11 - i12;
        this.f87893A.right = i12;
        canvas.drawBitmap(this.f87899s, 0.0f, 0.0f, (Paint) null);
        canvas.drawBitmap(this.f87898r, this.f87896z, this.f87893A, (Paint) null);
        m95388p(i12, canvas);
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: o */
    public void mo95387o(Canvas canvas) {
        if (this.f87900t) {
            this.f87899s = this.f87898r.copy(Bitmap.Config.ARGB_8888, true);
            canvas.drawBitmap(this.f87898r, 0.0f, 0.0f, (Paint) null);
        } else {
            if (this.f87895C) {
                return;
            }
            canvas.drawBitmap(this.f87899s, 0.0f, 0.0f, (Paint) null);
        }
    }

    /* renamed from: p */
    public void m95388p(int left, Canvas canvas) {
        this.f87894B.setBounds(left, 0, left + 30, this.f87881g);
        this.f87894B.draw(canvas);
    }

    /* renamed from: q */
    public void m95389q(boolean mFirstDraw) {
        this.f87895C = mFirstDraw;
    }

    public C23614a(int w11, int h11, View view, PageAnimation.InterfaceC23613a listener, boolean firstDraw) {
        super(w11, h11, view, listener);
        this.f87896z = new Rect(0, 0, this.f87884j, this.f87885k);
        this.f87893A = new Rect(0, 0, this.f87884j, this.f87885k);
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, new int[]{1711276032, 0});
        this.f87894B = gradientDrawable;
        gradientDrawable.setGradientType(0);
        this.f87895C = firstDraw;
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: l */
    public void mo95383l() {
        float f11;
        int i11;
        float f12;
        super.mo95383l();
        if (a.f87897a[this.f87878d.ordinal()] != 1) {
            if (this.f87900t) {
                f11 = this.f87888n;
            } else {
                f12 = this.f87884j - this.f87888n;
                i11 = (int) f12;
                int i12 = i11;
                this.f87876b.startScroll((int) this.f87888n, 0, i12, 0, (Math.abs(i12) * 280) / this.f87884j);
            }
        } else {
            if (this.f87900t) {
                int i13 = this.f87884j;
                int i14 = (int) ((i13 - this.f87886l) + this.f87888n);
                if (i14 > i13) {
                    i14 = i13;
                }
                i11 = i13 - i14;
                int i122 = i11;
                this.f87876b.startScroll((int) this.f87888n, 0, i122, 0, (Math.abs(i122) * 280) / this.f87884j);
            }
            f11 = this.f87888n + (this.f87884j - this.f87886l);
        }
        f12 = -f11;
        i11 = (int) f12;
        int i1222 = i11;
        this.f87876b.startScroll((int) this.f87888n, 0, i1222, 0, (Math.abs(i1222) * 280) / this.f87884j);
    }
}
