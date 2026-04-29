package com.chaoxing.imageeditlibrary.watermark.p214ui.sticker;

import com.chaoxing.imageeditlibrary.watermark.bean.WatermarkFont;
import p607gx.C33440k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class StickerConfig {

    /* renamed from: r */
    public static final int f24417r = 15;

    /* renamed from: s */
    public static final float f24418s = 0.15f;

    /* renamed from: t */
    public static final int f24419t = 50;

    /* renamed from: u */
    public static final float f24420u = 1.0f;

    /* renamed from: v */
    public static final int f24421v = 140;

    /* renamed from: w */
    public static final float f24422w = 15.0f;

    /* renamed from: x */
    public static final float f24423x = 10.0f;

    /* renamed from: y */
    public static final int f24424y = 40;

    /* renamed from: z */
    public static final int f24425z = 40;

    /* renamed from: a */
    public boolean f24426a;

    /* renamed from: b */
    public int f24427b;

    /* renamed from: c */
    public int f24428c;

    /* renamed from: e */
    public int f24430e;

    /* renamed from: f */
    public int f24431f;

    /* renamed from: g */
    public int f24432g;

    /* renamed from: j */
    public WatermarkFont f24435j;

    /* renamed from: n */
    public boolean f24439n;

    /* renamed from: o */
    public boolean f24440o;

    /* renamed from: p */
    public boolean f24441p;

    /* renamed from: d */
    public float f24429d = 1.0f;

    /* renamed from: h */
    public Position f24433h = Position.RightTop;

    /* renamed from: i */
    public PosMode f24434i = PosMode.P9;

    /* renamed from: k */
    public String f24436k = "#999999";

    /* renamed from: l */
    public int f24437l = 34;

    /* renamed from: m */
    public int f24438m = 50;

    /* renamed from: q */
    public FormatMode f24442q = FormatMode.horizontal;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum FormatMode {
        horizontal,
        oblique
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Position {
        LeftTop("LT"),
        LeftBottom(C33440k.f128140r),
        RightTop("RT"),
        RightBottom("RB"),
        Top("TOP"),
        Bottom("BOTTOM"),
        Left("LEFT"),
        Right("RIGHT"),
        Center("CENTER");

        String pos;

        public String value() {
            return this.pos;
        }

        Position(String str) {
            this.pos = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum PosMode {
        P0(0),
        P5(5),
        P9(9);

        public int num;

        PosMode(int i11) {
            this.num = i11;
        }
    }

    /* renamed from: A */
    public void m28491A(PosMode posMode) {
        this.f24434i = posMode;
    }

    /* renamed from: B */
    public void m28492B(Position position) {
        this.f24433h = position;
    }

    /* renamed from: C */
    public void m28493C(boolean z11) {
        this.f24441p = z11;
    }

    /* renamed from: D */
    public void m28494D(boolean z11) {
        this.f24439n = z11;
    }

    /* renamed from: E */
    public void m28495E(int i11) {
        this.f24432g = i11;
    }

    /* renamed from: F */
    public void m28496F(int i11) {
        this.f24431f = i11;
    }

    /* renamed from: G */
    public void m28497G(boolean z11) {
        this.f24440o = z11;
    }

    /* renamed from: a */
    public int m28498a() {
        return this.f24438m;
    }

    /* renamed from: b */
    public WatermarkFont m28499b() {
        return this.f24435j;
    }

    /* renamed from: c */
    public String m28500c() {
        return this.f24436k;
    }

    /* renamed from: d */
    public int m28501d() {
        return this.f24437l;
    }

    /* renamed from: e */
    public FormatMode m28502e() {
        return this.f24442q;
    }

    /* renamed from: f */
    public int m28503f() {
        return this.f24430e;
    }

    /* renamed from: g */
    public int m28504g() {
        return this.f24428c;
    }

    /* renamed from: h */
    public float m28505h() {
        return this.f24429d;
    }

    /* renamed from: i */
    public int m28506i() {
        return this.f24427b;
    }

    /* renamed from: j */
    public PosMode m28507j() {
        return this.f24434i;
    }

    /* renamed from: k */
    public Position m28508k() {
        return this.f24433h;
    }

    /* renamed from: l */
    public int m28509l() {
        return this.f24432g;
    }

    /* renamed from: m */
    public int m28510m() {
        return this.f24431f;
    }

    /* renamed from: n */
    public boolean m28511n() {
        return this.f24426a;
    }

    /* renamed from: o */
    public boolean m28512o() {
        return this.f24441p;
    }

    /* renamed from: p */
    public boolean m28513p() {
        return this.f24439n;
    }

    /* renamed from: q */
    public boolean m28514q() {
        return this.f24440o;
    }

    /* renamed from: r */
    public void m28515r(int i11) {
        this.f24438m = i11;
    }

    /* renamed from: s */
    public void m28516s(WatermarkFont watermarkFont) {
        this.f24435j = watermarkFont;
    }

    /* renamed from: t */
    public void m28517t(String str) {
        this.f24436k = str;
    }

    /* renamed from: u */
    public void m28518u(int i11) {
        this.f24437l = i11;
    }

    /* renamed from: v */
    public void m28519v(FormatMode formatMode) {
        this.f24442q = formatMode;
    }

    /* renamed from: w */
    public void m28520w(int i11) {
        this.f24430e = i11;
    }

    /* renamed from: x */
    public void m28521x(int i11) {
        this.f24428c = i11;
    }

    /* renamed from: y */
    public void m28522y(float f11) {
        this.f24429d = f11;
    }

    /* renamed from: z */
    public void m28523z(int i11) {
        this.f24427b = i11;
    }

    public StickerConfig(boolean z11) {
        this.f24426a = z11;
    }
}
