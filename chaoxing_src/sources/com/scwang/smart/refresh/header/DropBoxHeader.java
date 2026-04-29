package com.scwang.smart.refresh.header;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.AccelerateInterpolator;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.graphics.ColorUtils;
import com.scwang.smart.refresh.layout.constant.RefreshState;
import com.scwang.smart.refresh.layout.simple.SimpleComponent;
import com.scwang.smartrefresh.layout.C30134R;
import e20.InterfaceC32700d;
import e20.InterfaceC32702f;
import e20.InterfaceC32703g;
import f20.C32953b;
import k20.InterpolatorC35245b;
import w10.C41104b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class DropBoxHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: u */
    public static String[] f114048u = {"M3 2h18v20h-18z", "m4 1c-1 0 -2 1 -2 2v18c0 1 1 2 2 2h16c1 0 2 -1 2 -2v-18c0 -1 -1 -2 -2 -2h-16zM3.5 3h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 3h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM3.5 6h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 6h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM3.5 9h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 9h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM3.5 12h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 12h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM3.5 15h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 15h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM3.5 18h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5zM19.5 18h1c0 0 .5 0 .5 .5v1c0 0 0 .5 -.5 .5h-1c-0 0 -.5 0 -.5 -.5v-1c0 0 0 -.5 .5 -.5z"};

    /* renamed from: v */
    public static int[] f114049v = {-1249039, -245496};

    /* renamed from: w */
    public static String[] f114050w = {"M49,16.5l-14,-14l-27,0l0,53l41,0z", "m16,23.5h25c0.55,0 1,-.45 1,-1 0,-.55 -.45,-1 -1,-1L16,21.5c-.55,0 -1,.45 -1,1 0,.55 .45,1 1,1z", "m16,15.5h10c0.55,0 1,-.45 1,-1 0,-.55 -.45,-1 -1,-1L16,13.5c-.55,0 -1,.45 -1,1 0,.55 .45,1 1,1z", "M41,29.5L16,29.5c-.55,0 -1,.45 -1,1 0,.55 .45,1 1,1h25c0.55,0 1,-.45 1,-1 0,-.55 -.45,-1 -1,-1z", "M41,37.5L16,37.5c-.55,0 -1,.45 -1,1 0,.55 .45,1 1,1h25c0.55,0 1,-.45 1,-1 0,-.55 -.45,-1 -1,-1z", "M41,45.5L16,45.5c-.55,0 -1,.45 -1,1 0,.55 .45,1 1,1h25c0.55,0 1,-.45 1,-1 0,-.55 -.45,-1 -1,-1z", "M49,16.5l-14,-14l0,14z"};

    /* renamed from: x */
    public static int[] f114051x = {-76695, -2773417};

    /* renamed from: y */
    public static String[] f114052y = {"M6,2.1L6,11.3C5.4,11.3 4.8,11.4 4.2,11.6C2.6,12.3 1.6,13.7 2.1,14.8C2.6,15.9 4.2,16.2 5.8,15.6C7.1,15.1 7.8,14.1 7.9,13.2L7.9,4.3L15,3L15,9.4C14.4,9.3 13.7,9.4 13,9.7C11.4,10.3 10.5,11.7 11,12.8C11.4,13.9 13.1,14.3 14.7,13.6C15.9,13.1 16.8,12.2 16.9,11.3L16.9,0L6,2.1L6,2.1Z"};

    /* renamed from: z */
    public static int[] f114053z = {-6760607};

    /* renamed from: d */
    public Path f114054d;

    /* renamed from: e */
    public Paint f114055e;

    /* renamed from: f */
    public C30093e f114056f;

    /* renamed from: g */
    public int f114057g;

    /* renamed from: h */
    public int f114058h;

    /* renamed from: i */
    public int f114059i;

    /* renamed from: j */
    public int f114060j;

    /* renamed from: k */
    public boolean f114061k;

    /* renamed from: l */
    public Drawable f114062l;

    /* renamed from: m */
    public Drawable f114063m;

    /* renamed from: n */
    public Drawable f114064n;

    /* renamed from: o */
    public float f114065o;

    /* renamed from: p */
    public float f114066p;

    /* renamed from: q */
    public ValueAnimator f114067q;

    /* renamed from: r */
    public ValueAnimator f114068r;

    /* renamed from: s */
    public RefreshState f114069s;

    /* renamed from: t */
    public InterfaceC32702f f114070t;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.DropBoxHeader$a */
    public class C30089a implements ValueAnimator.AnimatorUpdateListener {
        public C30089a() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DropBoxHeader dropBoxHeader = DropBoxHeader.this;
            dropBoxHeader.f114066p = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            dropBoxHeader.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.DropBoxHeader$b */
    public class C30090b extends AnimatorListenerAdapter {
        public C30090b() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            DropBoxHeader dropBoxHeader = DropBoxHeader.this;
            if (dropBoxHeader.f114069s != RefreshState.Refreshing) {
                dropBoxHeader.f114065o = 0.0f;
                return;
            }
            ValueAnimator valueAnimator = dropBoxHeader.f114068r;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.DropBoxHeader$c */
    public class C30091c implements ValueAnimator.AnimatorUpdateListener {
        public C30091c() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DropBoxHeader dropBoxHeader = DropBoxHeader.this;
            float f11 = dropBoxHeader.f114065o;
            if (f11 < 1.0f || f11 >= 3.0f) {
                dropBoxHeader.f114065o = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            } else if (f11 < 2.0f) {
                dropBoxHeader.f114065o = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 1.0f;
            } else if (f11 < 3.0f) {
                dropBoxHeader.f114065o = ((Float) valueAnimator.getAnimatedValue()).floatValue() + 2.0f;
                DropBoxHeader dropBoxHeader2 = DropBoxHeader.this;
                if (dropBoxHeader2.f114065o == 3.0f) {
                    dropBoxHeader2.f114061k = true;
                }
            }
            DropBoxHeader.this.invalidate();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.DropBoxHeader$d */
    public class C30092d extends AnimatorListenerAdapter {
        public C30092d() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ValueAnimator valueAnimator = DropBoxHeader.this.f114067q;
            if (valueAnimator != null) {
                valueAnimator.start();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.DropBoxHeader$e */
    public static class C30093e {

        /* renamed from: a */
        public int f114075a;

        /* renamed from: b */
        public int f114076b;

        /* renamed from: c */
        public int f114077c;

        /* renamed from: d */
        public int f114078d;

        /* renamed from: e */
        public int f114079e;

        /* renamed from: f */
        public int f114080f;

        /* renamed from: g */
        public int f114081g;

        /* renamed from: h */
        public int f114082h;

        /* renamed from: i */
        public int f114083i;

        /* renamed from: a */
        public C30093e m121718a(int i11, int i12, int i13, int i14) {
            this.f114083i = i13;
            int i15 = i11 / 2;
            this.f114075a = i15;
            int i16 = i12 - i14;
            this.f114077c = i16;
            this.f114078d = i16 - (i13 * 2);
            int iSin = i15 - ((int) (i13 * Math.sin(1.0471975511965976d)));
            this.f114079e = iSin;
            int i17 = i13 / 2;
            this.f114080f = this.f114078d + i17;
            int i18 = this.f114077c;
            this.f114081g = i18 - i17;
            this.f114082h = i11 - iSin;
            this.f114076b = i18 - i13;
            return this;
        }
    }

    public DropBoxHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f114065o = 0.0f;
        return 0;
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        if (iArr.length > 0) {
            int i11 = iArr[0];
            this.f114060j = i11;
            InterfaceC32702f interfaceC32702f = this.f114070t;
            if (interfaceC32702f != null) {
                interfaceC32702f.mo121913n(this, i11);
            }
            if (iArr.length > 1) {
                this.f114058h = iArr[1];
            }
        }
    }

    public DropBoxHeader(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114054d = new Path();
        this.f114055e = new Paint();
        this.f114056f = new C30093e();
        this.f114055e.setAntiAlias(true);
        this.f114058h = -9524737;
        this.f114060j = -14141883;
        setMinimumHeight(InterpolatorC35245b.m140257c(150.0f));
        this.f114531b = C32953b.f126974f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.DropBoxHeader);
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_dhDrawable1)) {
            this.f114062l = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_dhDrawable1);
        } else if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_srlDrawable1)) {
            this.f114062l = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_srlDrawable1);
        } else {
            C41104b c41104b = new C41104b();
            c41104b.m166194f(f114049v);
            if (!c41104b.m166195g(f114048u)) {
                c41104b.m166191c(2, 1, 20, 22);
            }
            this.f114062l = c41104b;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_dhDrawable2)) {
            this.f114063m = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_dhDrawable2);
        } else if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_srlDrawable2)) {
            this.f114063m = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_srlDrawable2);
        } else {
            C41104b c41104b2 = new C41104b();
            c41104b2.m166194f(f114051x);
            if (!c41104b2.m166195g(f114050w)) {
                c41104b2.m166191c(8, 3, 41, 53);
            }
            this.f114063m = c41104b2;
        }
        if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_dhDrawable3)) {
            this.f114064n = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_dhDrawable3);
        } else if (typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.DropBoxHeader_srlDrawable3)) {
            this.f114064n = typedArrayObtainStyledAttributes.getDrawable(C30134R.styleable.DropBoxHeader_srlDrawable3);
        } else {
            C41104b c41104b3 = new C41104b();
            c41104b3.m166194f(f114053z);
            if (!c41104b3.m166195g(f114052y)) {
                c41104b3.m166191c(2, 0, 15, 16);
            }
            this.f114064n = c41104b3;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @NonNull
    /* renamed from: b */
    public C30093e m121713b(int i11, int i12, int i13) {
        return this.f114056f.m121718a(i11, i12, i13, i13 / 2);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114070t = interfaceC32702f;
        this.f114059i = i11;
        interfaceC32702f.mo121913n(this, this.f114060j);
        int iM121717o = m121717o();
        this.f114062l.setBounds(0, 0, iM121717o, iM121717o);
        this.f114063m.setBounds(0, 0, iM121717o, iM121717o);
        this.f114064n.setBounds(0, 0, iM121717o, iM121717o);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, i20.InterfaceC33817j
    /* renamed from: h */
    public void mo121672h(@NonNull InterfaceC32703g interfaceC32703g, @NonNull RefreshState refreshState, @NonNull RefreshState refreshState2) {
        this.f114069s = refreshState2;
        if (refreshState2 == RefreshState.None) {
            this.f114061k = false;
        }
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f114057g = i11;
        if (!z11 || this.f114069s != RefreshState.Refreshing) {
            this.f114066p = (Math.max(0, i11 - i12) * 1.0f) / i13;
        }
        invalidate();
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: k */
    public void mo121652k(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        ValueAnimator valueAnimator = this.f114068r;
        if (valueAnimator != null) {
            valueAnimator.start();
        }
    }

    @NonNull
    /* renamed from: l */
    public Path m121714l(C30093e c30093e) {
        this.f114054d.reset();
        this.f114054d.moveTo(c30093e.f114079e, c30093e.f114081g);
        this.f114054d.lineTo(c30093e.f114075a, c30093e.f114077c);
        this.f114054d.lineTo(c30093e.f114082h, c30093e.f114081g);
        Path path = this.f114054d;
        int i11 = c30093e.f114082h;
        path.quadTo(i11 + ((c30093e.f114083i / 2.0f) * this.f114066p), c30093e.f114076b, i11, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, c30093e.f114078d);
        this.f114054d.lineTo(c30093e.f114079e, c30093e.f114080f);
        Path path2 = this.f114054d;
        int i12 = c30093e.f114079e;
        path2.quadTo(i12 - ((c30093e.f114083i / 2.0f) * this.f114066p), c30093e.f114076b, i12, c30093e.f114081g);
        this.f114054d.close();
        return this.f114054d;
    }

    @NonNull
    /* renamed from: m */
    public Path m121715m(C30093e c30093e) {
        this.f114054d.reset();
        double d11 = this.f114066p * 1.2566370614359172d;
        float f11 = ((c30093e.f114075a - c30093e.f114079e) * 4) / 5;
        double d12 = 1.0471975511965976d - (d11 / 2.0d);
        float fSin = ((float) Math.sin(d12)) * f11;
        float fCos = ((float) Math.cos(d12)) * f11;
        this.f114054d.moveTo(c30093e.f114079e, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, c30093e.f114078d);
        this.f114054d.lineTo(c30093e.f114075a - fSin, c30093e.f114078d - fCos);
        this.f114054d.lineTo(c30093e.f114079e - fSin, c30093e.f114080f - fCos);
        this.f114054d.close();
        double d13 = d11 + 1.0471975511965976d;
        float fSin2 = ((float) Math.sin(d13)) * f11;
        float fCos2 = ((float) Math.cos(d13)) * f11;
        this.f114054d.moveTo(c30093e.f114079e, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, (c30093e.f114077c + c30093e.f114078d) / 2.0f);
        this.f114054d.lineTo(c30093e.f114075a - fSin2, ((c30093e.f114077c + c30093e.f114078d) / 2.0f) + fCos2);
        this.f114054d.lineTo(c30093e.f114079e - fSin2, c30093e.f114080f + fCos2);
        this.f114054d.close();
        float fSin3 = ((float) Math.sin(d12)) * f11;
        float fCos3 = ((float) Math.cos(d12)) * f11;
        this.f114054d.moveTo(c30093e.f114082h, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, c30093e.f114078d);
        this.f114054d.lineTo(c30093e.f114075a + fSin3, c30093e.f114078d - fCos3);
        this.f114054d.lineTo(c30093e.f114082h + fSin3, c30093e.f114080f - fCos3);
        this.f114054d.close();
        float fSin4 = ((float) Math.sin(d13)) * f11;
        float fCos4 = f11 * ((float) Math.cos(d13));
        this.f114054d.moveTo(c30093e.f114082h, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, (c30093e.f114077c + c30093e.f114078d) / 2.0f);
        this.f114054d.lineTo(c30093e.f114075a + fSin4, ((c30093e.f114077c + c30093e.f114078d) / 2.0f) + fCos4);
        this.f114054d.lineTo(c30093e.f114082h + fSin4, c30093e.f114080f + fCos4);
        this.f114054d.close();
        return this.f114054d;
    }

    @NonNull
    /* renamed from: n */
    public Path m121716n(C30093e c30093e, int i11) {
        this.f114054d.reset();
        this.f114054d.lineTo(0.0f, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114079e, c30093e.f114080f);
        this.f114054d.lineTo(c30093e.f114075a, c30093e.f114076b);
        this.f114054d.lineTo(c30093e.f114082h, c30093e.f114080f);
        float f11 = i11;
        this.f114054d.lineTo(f11, c30093e.f114080f);
        this.f114054d.lineTo(f11, 0.0f);
        this.f114054d.close();
        return this.f114054d;
    }

    /* renamed from: o */
    public int m121717o() {
        return this.f114059i / 5;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z11;
        int width = getWidth();
        int i11 = this.f114057g;
        int iM121717o = m121717o();
        InterfaceC32702f interfaceC32702f = this.f114070t;
        if (interfaceC32702f != null && equals(interfaceC32702f.mo121902c().getRefreshFooter())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            canvas.save();
            canvas.translate(0.0f, getHeight() - this.f114057g);
        }
        C30093e c30093eM121713b = m121713b(width, i11, iM121717o);
        this.f114055e.setColor(ColorUtils.setAlphaComponent(this.f114058h, 150));
        canvas.drawPath(m121714l(c30093eM121713b), this.f114055e);
        this.f114055e.setColor(this.f114058h);
        canvas.drawPath(m121715m(c30093eM121713b), this.f114055e);
        if (isInEditMode()) {
            this.f114065o = 2.5f;
        }
        if (this.f114065o > 0.0f) {
            canvas.clipPath(m121716n(c30093eM121713b, width));
            float fMin = Math.min(this.f114065o, 1.0f);
            Rect bounds = this.f114062l.getBounds();
            int i12 = width / 2;
            bounds.offsetTo(i12 - (bounds.width() / 2), ((int) (((c30093eM121713b.f114076b - (bounds.height() / 2)) + bounds.height()) * fMin)) - bounds.height());
            this.f114062l.draw(canvas);
            float fMin2 = Math.min(Math.max(this.f114065o - 1.0f, 0.0f), 1.0f);
            Rect bounds2 = this.f114063m.getBounds();
            bounds2.offsetTo(i12 - (bounds2.width() / 2), ((int) (((c30093eM121713b.f114076b - (bounds2.height() / 2)) + bounds2.height()) * fMin2)) - bounds2.height());
            this.f114063m.draw(canvas);
            float fMin3 = Math.min(Math.max(this.f114065o - 2.0f, 0.0f), 1.0f);
            Rect bounds3 = this.f114064n.getBounds();
            bounds3.offsetTo(i12 - (bounds3.width() / 2), ((int) (((c30093eM121713b.f114076b - (bounds3.height() / 2)) + bounds3.height()) * fMin3)) - bounds3.height());
            this.f114064n.draw(canvas);
            if (this.f114061k) {
                bounds.offsetTo(i12 - (bounds.width() / 2), c30093eM121713b.f114076b - (bounds.height() / 2));
                this.f114062l.draw(canvas);
                bounds2.offsetTo(i12 - (bounds2.width() / 2), c30093eM121713b.f114076b - (bounds2.height() / 2));
                this.f114063m.draw(canvas);
                bounds3.offsetTo(i12 - (bounds3.width() / 2), c30093eM121713b.f114076b - (bounds3.height() / 2));
                this.f114064n.draw(canvas);
            }
        }
        if (z11) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        AccelerateInterpolator accelerateInterpolator = new AccelerateInterpolator();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f, 0.0f);
        this.f114067q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(accelerateInterpolator);
        this.f114067q.setDuration(300L);
        this.f114067q.addUpdateListener(new C30089a());
        this.f114067q.addListener(new C30090b());
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f114068r = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.setInterpolator(accelerateInterpolator);
        this.f114068r.setDuration(300L);
        this.f114068r.addUpdateListener(new C30091c());
        this.f114068r.addListener(new C30092d());
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.f114067q;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.f114067q.removeAllListeners();
            this.f114067q = null;
        }
        ValueAnimator valueAnimator2 = this.f114068r;
        if (valueAnimator2 != null) {
            valueAnimator2.removeAllUpdateListeners();
            this.f114068r.removeAllListeners();
            this.f114068r = null;
        }
    }
}
