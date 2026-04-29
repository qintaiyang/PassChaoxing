package com.chaoxing.core.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import com.fanzhou.C25727R;
import java.nio.FloatBuffer;
import javax.microedition.khronos.opengles.GL10;
import p1079xa.AbstractC41344a;
import p1079xa.AbstractC41353j;
import p1079xa.C41347d;
import p1079xa.C41349f;
import p1079xa.C41350g;
import p1079xa.C41352i;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SliderViewSwitcher extends GLViewSwitcher {

    /* renamed from: u */
    public float f21192u;

    /* renamed from: v */
    public int f21193v;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.SliderViewSwitcher$a */
    public class C6812a extends C41350g {

        /* renamed from: F */
        public static final float f21194F = 0.5f;

        /* renamed from: G */
        public static final float f21195G = 0.5f;

        /* renamed from: H */
        public static final float f21196H = 0.02f;

        /* renamed from: B */
        public FloatBuffer[] f21197B;

        /* renamed from: C */
        public FloatBuffer f21198C;

        /* renamed from: D */
        public C41352i f21199D;

        @Override // p1079xa.C41350g
        /* renamed from: W */
        public void mo24949W(GL10 gl2, int index, C41349f shape) {
            FloatBuffer[] floatBufferArr;
            if (index != 0 && index != 1) {
                if (index != 2) {
                    return;
                }
                gl2.glEnableClientState(32886);
                gl2.glColorPointer(4, 5126, 0, this.f21198C);
                shape.m167414h(gl2);
                gl2.glDisableClientState(32886);
                return;
            }
            C41352i c41352i = this.f21199D;
            if (c41352i == null || !c41352i.mo167382a() || (floatBufferArr = this.f21197B) == null || floatBufferArr[index] == null) {
                shape.m167414h(gl2);
                return;
            }
            gl2.glEnable(3553);
            gl2.glBindTexture(3553, m167418m(index));
            gl2.glEnableClientState(32888);
            gl2.glTexCoordPointer(2, 5126, 0, this.f21197B[index]);
            shape.m167414h(gl2);
            gl2.glDisableClientState(32888);
            gl2.glDisable(3553);
        }

        public C6812a() {
            C41347d c41347d = new C41347d(0.5f, 0.5f);
            c41347d.m167408O(-0.52f, 0.0f, 0.0f);
            m167433T(c41347d);
            C41347d c41347d2 = new C41347d(0.5f, 0.5f);
            c41347d2.m167408O(0.52f, 0.0f, 0.0f);
            m167433T(c41347d2);
            m167433T(new C41347d(0.02f, 0.5f));
            this.f21198C = C41349f.m167389Q(new float[]{0.46f, 0.3f, 0.18f, 1.0f, 0.62f, 0.4f, 0.24f, 1.0f, 0.46f, 0.3f, 0.18f, 1.0f, 0.62f, 0.4f, 0.24f, 1.0f});
            C41352i c41352i = new C41352i(2);
            this.f21199D = c41352i;
            m167403I(c41352i);
            m167408O(0.52f, 0.0f, 0.0f);
        }

        @Override // p1079xa.C41350g, p1079xa.C41349f
        /* renamed from: B */
        public void mo24909B(int width, int height) {
            super.mo24909B(width, height);
            float fM167448e = width / AbstractC41353j.m167448e(width);
            float fM167448e2 = height / AbstractC41353j.m167448e(height);
            float[] fArr = {fM167448e, 0.0f, 0.0f, 0.0f, 0.0f, fM167448e2, fM167448e, fM167448e2};
            FloatBuffer[] floatBufferArr = new FloatBuffer[2];
            this.f21197B = floatBufferArr;
            floatBufferArr[0] = C41349f.m167389Q(fArr);
            this.f21197B[1] = C41349f.m167389Q(fArr);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.widget.SliderViewSwitcher$b */
    public class C6813b extends AbstractC41344a {

        /* renamed from: m */
        public static final float f21201m = 0.52f;

        /* renamed from: k */
        public boolean f21202k;

        public C6813b(boolean n11) {
            this.f21202k = n11;
        }

        @Override // p1079xa.AbstractC41344a
        /* renamed from: a */
        public void mo24915a(float interpolatedTime, C41349f target) {
            if (this.f21202k) {
                target.f150283b = 0.52f - (1.04f * interpolatedTime);
                double d11 = interpolatedTime * 3.141592653589793d;
                target.f150285d = (-SliderViewSwitcher.this.f21192u) * ((float) Math.sin(d11));
                target.f150287f = (-SliderViewSwitcher.this.f21193v) * ((float) Math.sin(d11));
                return;
            }
            target.f150283b = (1.04f * interpolatedTime) - 0.52f;
            double d12 = interpolatedTime * 3.141592653589793d;
            target.f150285d = (-SliderViewSwitcher.this.f21192u) * ((float) Math.sin(d12));
            target.f150287f = SliderViewSwitcher.this.f21193v * ((float) Math.sin(d12));
        }
    }

    public SliderViewSwitcher(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.f21192u = 0.3f;
        this.f21193v = 15;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C25727R.styleable.SliderViewSwitcher, defStyle, 0);
        this.f21192u = typedArrayObtainStyledAttributes.getFloat(C25727R.styleable.SliderViewSwitcher_animZ, 0.3f);
        this.f21193v = typedArrayObtainStyledAttributes.getInt(C25727R.styleable.SliderViewSwitcher_animAngle, 15);
        typedArrayObtainStyledAttributes.recycle();
        m24903t(0.0f, 0.0f, -1.208f);
    }

    @Override // com.chaoxing.core.widget.GLViewSwitcher
    /* renamed from: g */
    public void mo24890g(Bitmap[] bitmap, boolean next) {
        if (next) {
            return;
        }
        Bitmap bitmap2 = bitmap[0];
        bitmap[0] = bitmap[1];
        bitmap[1] = bitmap2;
    }

    @Override // com.chaoxing.core.widget.GLViewSwitcher
    /* renamed from: j */
    public C41349f mo24893j() {
        return new C6812a();
    }

    @Override // com.chaoxing.core.widget.GLViewSwitcher
    /* renamed from: k */
    public AbstractC41344a mo24894k() {
        return new C6813b(true);
    }

    @Override // com.chaoxing.core.widget.GLViewSwitcher
    /* renamed from: l */
    public AbstractC41344a mo24895l() {
        return new C6813b(false);
    }

    public SliderViewSwitcher(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public SliderViewSwitcher(Context context) {
        super(context, null);
        this.f21192u = 0.3f;
        this.f21193v = 15;
    }
}
