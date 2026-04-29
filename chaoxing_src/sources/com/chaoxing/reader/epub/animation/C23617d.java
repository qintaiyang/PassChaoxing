package com.chaoxing.reader.epub.animation;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import com.chaoxing.reader.epub.animation.PageAnimation;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.epub.animation.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23617d extends AbstractC23615b {

    /* renamed from: A */
    public final Rect f87937A;

    /* renamed from: B */
    public final Rect f87938B;

    /* renamed from: C */
    public final Rect f87939C;

    /* renamed from: D */
    public boolean f87940D;

    /* renamed from: z */
    public final Rect f87941z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.epub.animation.d$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f87942a;

        static {
            int[] iArr = new int[PageAnimation.Direction.values().length];
            f87942a = iArr;
            try {
                iArr[PageAnimation.Direction.NEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: n */
    public void mo95386n(Canvas canvas) {
        if (a.f87942a[this.f87878d.ordinal()] == 1) {
            int i11 = this.f87880f;
            int i12 = (int) ((i11 - this.f87886l) + this.f87888n);
            if (i12 > i11) {
                i12 = i11;
            }
            this.f87941z.left = i11 - i12;
            this.f87937A.right = i12;
            Rect rect = this.f87938B;
            rect.right = i11 - i12;
            Rect rect2 = this.f87939C;
            rect2.left = i12;
            canvas.drawBitmap(this.f87899s, rect, rect2, (Paint) null);
            canvas.drawBitmap(this.f87898r, this.f87941z, this.f87937A, (Paint) null);
            return;
        }
        float f11 = this.f87888n;
        int i13 = (int) (f11 - this.f87886l);
        if (i13 < 0) {
            this.f87886l = f11;
            i13 = 0;
        }
        Rect rect3 = this.f87941z;
        int i14 = this.f87880f;
        rect3.left = i14 - i13;
        this.f87937A.right = i13;
        Rect rect4 = this.f87938B;
        rect4.right = i14 - i13;
        Rect rect5 = this.f87939C;
        rect5.left = i13;
        canvas.drawBitmap(this.f87898r, rect4, rect5, (Paint) null);
        canvas.drawBitmap(this.f87899s, this.f87941z, this.f87937A, (Paint) null);
    }

    @Override // com.chaoxing.reader.epub.animation.AbstractC23615b
    /* renamed from: o */
    public void mo95387o(Canvas canvas) {
        if (this.f87900t) {
            canvas.drawBitmap(this.f87898r, 0.0f, 0.0f, (Paint) null);
        } else {
            if (this.f87940D) {
                return;
            }
            canvas.drawBitmap(this.f87899s, 0.0f, 0.0f, (Paint) null);
        }
    }

    /* renamed from: p */
    public void m95401p(boolean mFirstDraw) {
        this.f87940D = mFirstDraw;
    }

    public C23617d(int w11, int h11, View view, PageAnimation.InterfaceC23613a listener, boolean firstDraw) {
        super(w11, h11, view, listener);
        this.f87941z = new Rect(0, 0, this.f87884j, this.f87885k);
        this.f87937A = new Rect(0, 0, this.f87884j, this.f87885k);
        this.f87938B = new Rect(0, 0, this.f87884j, this.f87885k);
        this.f87939C = new Rect(0, 0, this.f87884j, this.f87885k);
        this.f87940D = firstDraw;
    }

    @Override // com.chaoxing.reader.epub.animation.PageAnimation
    /* renamed from: l */
    public void mo95383l() {
        float fAbs;
        int i11;
        float f11;
        super.mo95383l();
        if (a.f87942a[this.f87878d.ordinal()] != 1) {
            if (this.f87900t) {
                fAbs = Math.abs(this.f87888n - this.f87886l);
            } else {
                f11 = this.f87880f - (this.f87888n - this.f87886l);
                i11 = (int) f11;
                int i12 = i11;
                this.f87876b.startScroll((int) this.f87888n, 0, i12, 0, (Math.abs(i12) * 280) / this.f87880f);
            }
        } else {
            if (this.f87900t) {
                int i13 = this.f87880f;
                int i14 = (int) ((i13 - this.f87886l) + this.f87888n);
                if (i14 > i13) {
                    i14 = i13;
                }
                i11 = i13 - i14;
                int i122 = i11;
                this.f87876b.startScroll((int) this.f87888n, 0, i122, 0, (Math.abs(i122) * 280) / this.f87880f);
            }
            fAbs = this.f87888n + (this.f87880f - this.f87886l);
        }
        f11 = -fAbs;
        i11 = (int) f11;
        int i1222 = i11;
        this.f87876b.startScroll((int) this.f87888n, 0, i1222, 0, (Math.abs(i1222) * 280) / this.f87880f);
    }
}
