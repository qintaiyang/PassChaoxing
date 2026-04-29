package com.scwang.smart.refresh.header;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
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
public class PhoenixHeader extends SimpleComponent implements InterfaceC32700d {

    /* renamed from: q */
    public static final int f114162q = 1000;

    /* renamed from: r */
    public static final float f114163r = 1.2f;

    /* renamed from: s */
    public static final Interpolator f114164s = new LinearInterpolator();

    /* renamed from: t */
    public static String[] f114165t = {"M2,415a35 35,0,0,1,50 -40a50 50,0,0,1,40 -40a40 40,0,0,1,72 -18a30,30,0,0,1,26,-3a30,30,0,0,1,38,-15a40,40,0,0,1,75,-6a40,40,0,0,1,40,20a30,30,0,0,1,20,5a40,40,0,0,1,55,0a30,30,0,0,1,12,-2a35,35,0,0,1,67,5a50,50,0,0,1,50,20L1400,300a40,40,0,0,1,45,20a20,20,0,0,1,15,2a30,30,0,0,1,50,-2a20,20,0,0,1,20,-7a30,30,0,0,1,40,-17a40,40,0,0,1,75,5a30,30,0,0,1,40,15a20,20,0,0,1,22,3a40,40,0,0,1,72,15a55,55,0,0,1,40,45a32,32,0,0,1,50,35", "M2,415a35 35,0,0,1,50 -30a50 50,0,0,1,40 -40a40 40,0,0,1,72 -18a30,30,0,0,1,26,-3a30,30,0,0,1,38,-15a40,40,0,0,1,75,-6a40,40,0,0,1,40,20a30,30,0,0,1,20,5a40,40,0,0,1,55,0a30,30,0,0,1,12,-2a35,35,0,0,1,67,5a50,50,0,0,1,50,20L1400,307a40,40,0,0,1,45,20a20,20,0,0,1,15,2a30,30,0,0,1,50,-2a20,20,0,0,1,20,-7a30,30,0,0,1,40,-17a40,40,0,0,1,75,5a30,30,0,0,1,40,15a20,20,0,0,1,22,3a40,40,0,0,1,72,15a55,55,0,0,1,40,45a32,32,0,0,1,50,28", "M2,415a35 35,0,0,1,50 -20a50 50,0,0,1,40 -40a40 40,0,0,1,72 -18a30,30,0,0,1,26,-3a30,30,0,0,1,38,-15a40,40,0,0,1,75,-6a40,40,0,0,1,40,20a30,30,0,0,1,20,5a40,40,0,0,1,55,0a30,30,0,0,1,12,-2a35,35,0,0,1,67,5a50,50,0,0,1,50,20L1400,317a40,40,0,0,1,45,20a20,20,0,0,1,15,2a30,30,0,0,1,50,-2a20,20,0,0,1,20,-7a30,30,0,0,1,40,-17a40,40,0,0,1,75,5a30,30,0,0,1,40,15a20,20,0,0,1,22,3a40,40,0,0,1,72,15a55,55,0,0,1,40,45a32,32,0,0,1,50,18", "M 520,270h250v-30h110v170h-360zM1285,240l55,-50l60,50v170h-115z", "M515,265h250v-30h120v180h-370M525,275v130h240v-130zM525,290h240v10h-240zM775,245v160h100v-160zM590,300h3v50h-3zM605,335h55v3h-55zM675,335h10v3h-10zM700,335h50v3h-50zM525,385h80v3h-80zM630,385h135v3h-135zM605,370h3v35h-3zM625,370h3v35h-3zM545,270h2v20h-2zM565,270h2v20h-2zM585,270h2v20h-2zM605,270h2v20h-2zM625,270h2v20h-2zM645,270h2v20h-2zM665,270h2v20h-2zM685,270h2v20h-2zM705,270h2v20h-2zM725,270h2v20h-2zM745,270h2v20h-2zM770,270h110v2h-110zM770,280h110v2h-110zM805,240h2v40h-2zM840,240h2v40h-2zM785,240h2v30h-2zM795,240h2v30h-2zM815,240h2v30h-2zM827,240h2v30h-2zM851,240h2v30h-2zM862,240h2v30h-2zM795,290h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM837,290h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM795,340h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM837,340h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM1280,240l60,-55l65,55v175h-125zM1300,235h85l-45,-38zM1290,245v160h105v-160zM1290,270h105v3h-105zM1290,280h105v3h-105zM1310,305h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM1355,305h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM1355,350h20v30h3v7h-26v-7h3m3,0h14v-15h-14m0,-3h14v-7h-14zM1305,350h30v60h-30m5,-55v60h20v-60m-15,20h3v3h-3m-5,10h20v3h-20m0,5h20v3h-20z", "M495,375q4,-30 30,-30h238v30", "M500,370q3,-14 17,-17h245v17", "M1045,205h100v-65h120v65h25v210h-245z", "M1045,205h100v-65h120v65h25v210h-245zM1055,215v190h225v-190zM1155,150v55h100v-55zM1055,232h225v8h-225zM1055,375h225v10h-225zM1055,260h225v4h-225zM1055,285h225v4h-225zM1055,310h225v4h-225zM1055,332h225v4h-225zM1055,355h225v4h-225zM1075,225h4v150h-4zM1100,225h4v150h-4zM1125,225h4v150h-4zM1150,225h4v150h-4zM1175,225h4v150h-4zM1200,225h4v150h-4zM1225,225h4v150h-4zM1250,225h4v150h-4zM1180,195a 25 25 ,0,0,1, 50 0v10h-50m10,0h30v-10a15 15,0,0,0 -30,0zM1150,160h105v5h-105z", "M875,40h180v375h-180zM915,0h105v50h-105z", "M925,5h10v35h-10zM940,5h10v35h-10zM955,5h10v35h-10zM970,5h10v35h-10zM985,5h10v35h-10zM1000,5h10v35h-10zM885,50h160v355h-160z", "M900,70h5v320h-5zM1025,70h5v320h-5zM915,75h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,75h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,75h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,110h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,110h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,110h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,145h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,145h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,145h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,180h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,180h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,180h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,215h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,215h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,215h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,250h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,250h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,250h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,285h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,285h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,285h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,320h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,320h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,320h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM915,355h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM952,355h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15zM990,355h25v25h-25v-25m5,4v9h15v-9h-5m -10,12.5v5h15v-5h-15z"};

    /* renamed from: u */
    public static int[] f114166u = {-9987949, -6761776, -9849937, -857120, -8097671, -13238272, -4827575, -5265781, -12369085, -13942201, -8016706, -16777216};

    /* renamed from: v */
    public static int[] f114167v = {-13062719, -1996488705};

    /* renamed from: w */
    public static String[] f114168w = {"M0,0L1600,0L1600,1040L0,1040z", "M437 373C395 373 366 405 361 433C341 433 317 449 313 472C292 469 255 478 255 520L0 520L0 524C0 524 174 524 261 524C259 486 289 474 318 479C321 458 337 440 365 438C374 405 399 378 441 378C476 378 513 405 517 448C553 450 567 475 570 497C581 501 587 509 588 524C637 523 735 524 735 524L735 520L593 520C592 509 589 500 575 493C572 470 555 445 522 444C517 402 478 372 442 373C440 373 439 373 437 373zM1208 392L1208 401L1241 401L1241 392L1208 392zM1280 392L1280 400L1428 400L1428 392L1280 392zM1118 475C1097 475 1077 485 1063 509C1041 491 1012 508 1012 535C988 547 988 576 988 576L852 576L852 580L992 580C992 580 991 550 1016 538C1015 511 1046 496 1065 518C1098 451 1178 484 1178 538C1207 553 1204 580 1204 580L1600 580L1600 576L1208 576C1208 576 1208 545 1184 535C1182 499 1150 474 1118 475zM184 608L184 612L328 612L328 608L184 608zM904 636L904 640L1016 640L1016 636L904 636zM1200 651L1200 656L1352 656L1352 651L1200 651zM412 656L412 664L564 664L564 656L412 656z"};

    /* renamed from: x */
    public static int[] f114169x = {-67096, -793188};

    /* renamed from: y */
    public static String[] f114170y = {"M75 125a50 50 0 0 1 100 0a50 50 0 0 1 -100 0zM10 130a5 5 0 0 1 0 -10h40a5 5 0 0 1 0 10zM200 130a5 5 0 0 1 0 -10h40a5 5 0 0 1 0 10zM120 10a5 5 0 0 1 10 0v40a5 5 0 0 1 -10 0zM120 200a5 5 0 0 1 10 0v40a5 5 0 0 1 -10 0zM23 72A5 5 0 0 1 28 63L63 84A5 5 0 0 1 58 92zM187 167A5 5 0 0 1 192 158L227 178A5 5 0 0 1 222 187zM63 28A5 5 0 0 1 72 23L92 58A5 5 0 0 1 83 63zM158 193A5 5 0 0 1 167 188L187 222A5 5 0 0 1 178 227zM72 227A5 5 0 0 1 63 222L83 187A5 5 0 0 1 92 193zM167 63A5 5 0 0 1 158 58L178 23A5 5 0 0 1 187 28zM28 187A5 5 0 0 1 23 178L58 158A5 5 0 0 1 63 167zM193 92A5 5 0 0 1 187 83L222 63A5 5 0 0 1 227 72z", "M85,125 a40,40,0,0,1,80,0 a40,40,0,0,1,-80,0"};

    /* renamed from: d */
    public Drawable f114171d;

    /* renamed from: e */
    public Drawable f114172e;

    /* renamed from: f */
    public Drawable f114173f;

    /* renamed from: g */
    public Matrix f114174g;

    /* renamed from: h */
    public float f114175h;

    /* renamed from: i */
    public float f114176i;

    /* renamed from: j */
    public int f114177j;

    /* renamed from: k */
    public int f114178k;

    /* renamed from: l */
    public int f114179l;

    /* renamed from: m */
    public int f114180m;

    /* renamed from: n */
    public boolean f114181n;

    /* renamed from: o */
    public Animation f114182o;

    /* renamed from: p */
    public InterfaceC32702f f114183p;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.scwang.smart.refresh.header.PhoenixHeader$a */
    public class C30099a extends Animation {
        public C30099a() {
        }

        @Override // android.view.animation.Animation
        public void applyTransformation(float f11, Transformation transformation) {
            PhoenixHeader phoenixHeader = PhoenixHeader.this;
            phoenixHeader.f114176i = f11;
            phoenixHeader.invalidate();
        }
    }

    public PhoenixHeader(Context context) {
        this(context, null);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: c */
    public void mo121649c(@NonNull InterfaceC32703g interfaceC32703g, int i11, int i12) {
        this.f114181n = true;
        startAnimation(this.f114182o);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: i */
    public int mo121651i(@NonNull InterfaceC32703g interfaceC32703g, boolean z11) {
        this.f114181n = false;
        clearAnimation();
        return 0;
    }

    public PhoenixHeader(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.f114174g = new Matrix();
        this.f114180m = InterpolatorC35245b.m140257c(40.0f);
        this.f114179l = f114167v[0];
        setMinimumHeight(InterpolatorC35245b.m140257c(100.0f));
        this.f114531b = C32953b.f126974f;
        C30099a c30099a = new C30099a();
        this.f114182o = c30099a;
        c30099a.setRepeatCount(-1);
        this.f114182o.setRepeatMode(1);
        this.f114182o.setInterpolator(f114164s);
        this.f114182o.setDuration(1000L);
        int i11 = Resources.getSystem().getDisplayMetrics().widthPixels;
        C41104b c41104b = new C41104b();
        c41104b.m166194f(f114166u);
        if (!c41104b.m166195g(f114165t)) {
            c41104b.m166191c(1, 0, 1870, 416);
        }
        this.f114173f = c41104b;
        Rect bounds = c41104b.getBounds();
        this.f114173f.setBounds(0, 0, i11, (bounds.height() * i11) / bounds.width());
        C41104b c41104b2 = new C41104b();
        c41104b2.m166194f(f114167v);
        if (!c41104b2.m166195g(f114168w)) {
            c41104b2.m166191c(0, 0, 1600, 1040);
        }
        this.f114172e = c41104b2;
        Rect bounds2 = c41104b2.getBounds();
        this.f114172e.setBounds(0, 0, i11, (bounds2.height() * i11) / bounds2.width());
        C41104b c41104b3 = new C41104b();
        c41104b3.m166194f(f114169x);
        if (!c41104b3.m166195g(f114170y)) {
            c41104b3.m166191c(5, 5, 240, 240);
        }
        this.f114171d = c41104b3;
        int i12 = this.f114180m;
        c41104b3.setBounds(0, 0, i12, i12);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C30134R.styleable.PhoenixHeader);
        int color = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.PhoenixHeader_srlPrimaryColor, 0);
        int color2 = typedArrayObtainStyledAttributes.getColor(C30134R.styleable.PhoenixHeader_srlAccentColor, 0);
        color = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.PhoenixHeader_phPrimaryColor) ? typedArrayObtainStyledAttributes.getColor(C30134R.styleable.PhoenixHeader_phPrimaryColor, 0) : color;
        color2 = typedArrayObtainStyledAttributes.hasValue(C30134R.styleable.PhoenixHeader_phAccentColor) ? typedArrayObtainStyledAttributes.getColor(C30134R.styleable.PhoenixHeader_phAccentColor, 0) : color2;
        if (color != 0) {
            this.f114179l = color;
            if (color2 != 0) {
                c41104b2.m166194f(color, color2);
            } else {
                c41104b2.m166194f(color);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    /* renamed from: b */
    public void m121748b(Canvas canvas, int i11, int i12) {
        Matrix matrix = this.f114174g;
        matrix.reset();
        float fWidth = (i11 * 1.0f) / this.f114172e.getBounds().width();
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(0.0f, (i12 / 2.0f) - (this.f114172e.getBounds().height() / 2.0f));
        matrix.postScale(fWidth, fWidth);
        this.f114172e.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: d */
    public void mo121650d(@NonNull InterfaceC32702f interfaceC32702f, int i11, int i12) {
        this.f114183p = interfaceC32702f;
        interfaceC32702f.mo121913n(this, this.f114179l);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    /* renamed from: j */
    public void mo121674j(boolean z11, float f11, int i11, int i12, int i13) {
        this.f114177j = i11;
        this.f114178k = i12;
        float f12 = (i11 * 1.0f) / i12;
        this.f114175h = f12;
        this.f114176i = f12;
        invalidate();
    }

    /* renamed from: l */
    public void m121749l(Canvas canvas, int i11) {
        Matrix matrix = this.f114174g;
        matrix.reset();
        int i12 = this.f114178k;
        float f11 = this.f114180m / 2.0f;
        float f12 = (i11 * 0.3f) + f11;
        float fMin = (i12 * 0.1f) + ((i12 / 2.0f) * (1.0f - Math.min(this.f114175h, 1.0f)));
        float fWidth = (this.f114180m * 1.0f) / this.f114171d.getBounds().width();
        float f13 = this.f114175h;
        if (f13 > 1.0f) {
            fWidth *= 1.0f - ((f13 - 1.0f) * 0.5f);
            f11 *= 1.0f - ((f13 - 1.0f) * 0.5f);
        }
        matrix.preScale(fWidth, fWidth);
        boolean z11 = this.f114181n;
        matrix.postRotate((z11 ? -360 : 360) * this.f114176i * (z11 ? 1.0f : 1.2f), f11, f11);
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(f12, fMin);
        canvas.concat(matrix);
        this.f114171d.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    /* renamed from: m */
    public void m121750m(Canvas canvas, int i11, int i12) {
        this.f114174g.reset();
        int iWidth = this.f114173f.getBounds().width();
        int iHeight = this.f114173f.getBounds().height();
        float f11 = i11;
        float f12 = (f11 * 1.0f) / iWidth;
        float fMax = (Math.max(this.f114175h - 1.0f, 0.0f) * 0.3f) + 1.0f;
        float f13 = (f11 / 2.0f) - (((int) (f11 * fMax)) / 2.0f);
        float f14 = this.f114178k * 0.1f * this.f114175h;
        float f15 = fMax * f12;
        float f16 = iHeight * f15;
        float f17 = i12;
        if (f14 + f16 < f17) {
            f14 = f17 - f16;
        }
        int saveCount = canvas.getSaveCount();
        canvas.save();
        canvas.translate(f13, f14);
        canvas.scale(f15, f15);
        this.f114173f.draw(canvas);
        canvas.restoreToCount(saveCount);
    }

    @Override // com.scwang.smart.refresh.layout.simple.SimpleComponent, e20.InterfaceC32697a
    @Deprecated
    public void setPrimaryColors(@ColorInt int... iArr) {
        Drawable drawable = this.f114172e;
        if (drawable instanceof C41104b) {
            if (iArr.length > 1) {
                this.f114179l = iArr[0];
                ((C41104b) drawable).m166194f(iArr);
            } else if (iArr.length > 0) {
                int i11 = iArr[0];
                this.f114179l = i11;
                ((C41104b) drawable).m166194f(i11, f114167v[1]);
            }
            InterfaceC32702f interfaceC32702f = this.f114183p;
            if (interfaceC32702f != null) {
                interfaceC32702f.mo121913n(this, this.f114179l);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        boolean z11;
        int width = getWidth();
        int i11 = this.f114177j;
        InterfaceC32702f interfaceC32702f = this.f114183p;
        if (interfaceC32702f != null && equals(interfaceC32702f.mo121902c().getRefreshFooter())) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            canvas.save();
            canvas.translate(0.0f, getHeight() - this.f114177j);
        }
        m121748b(canvas, width, i11);
        m121749l(canvas, width);
        m121750m(canvas, width, i11);
        if (z11) {
            canvas.restore();
        }
        super.dispatchDraw(canvas);
    }
}
