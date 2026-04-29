package com.airbnb.lottie.model.content;

import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import java.util.List;
import p1140z.C41816u;
import p1140z.InterfaceC41798c;
import p500d0.C32329a;
import p500d0.C32330b;
import p500d0.C32332d;
import p531e0.InterfaceC32672c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class ShapeStroke implements InterfaceC32672c {

    /* renamed from: a */
    public final String f7072a;

    /* renamed from: b */
    @Nullable
    public final C32330b f7073b;

    /* renamed from: c */
    public final List<C32330b> f7074c;

    /* renamed from: d */
    public final C32329a f7075d;

    /* renamed from: e */
    public final C32332d f7076e;

    /* renamed from: f */
    public final C32330b f7077f;

    /* renamed from: g */
    public final LineCapType f7078g;

    /* renamed from: h */
    public final LineJoinType f7079h;

    /* renamed from: i */
    public final float f7080i;

    /* renamed from: j */
    public final boolean f7081j;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineCapType {
        BUTT,
        ROUND,
        UNKNOWN;

        public Paint.Cap toPaintCap() {
            int i11 = C3683a.f7082a[ordinal()];
            return i11 != 1 ? i11 != 2 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LineJoinType {
        MITER,
        ROUND,
        BEVEL;

        public Paint.Join toPaintJoin() {
            int i11 = C3683a.f7083b[ordinal()];
            if (i11 == 1) {
                return Paint.Join.BEVEL;
            }
            if (i11 == 2) {
                return Paint.Join.MITER;
            }
            if (i11 != 3) {
                return null;
            }
            return Paint.Join.ROUND;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.airbnb.lottie.model.content.ShapeStroke$a */
    public static /* synthetic */ class C3683a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f7082a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f7083b;

        static {
            int[] iArr = new int[LineJoinType.values().length];
            f7083b = iArr;
            try {
                iArr[LineJoinType.BEVEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7083b[LineJoinType.MITER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7083b[LineJoinType.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[LineCapType.values().length];
            f7082a = iArr2;
            try {
                iArr2[LineCapType.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f7082a[LineCapType.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7082a[LineCapType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    @Override // p531e0.InterfaceC32672c
    /* renamed from: a */
    public InterfaceC41798c mo9411a(LottieDrawable lottieDrawable, AbstractC3685a abstractC3685a) {
        return new C41816u(lottieDrawable, abstractC3685a, this);
    }

    /* renamed from: b */
    public LineCapType m9426b() {
        return this.f7078g;
    }

    /* renamed from: c */
    public C32329a m9427c() {
        return this.f7075d;
    }

    /* renamed from: d */
    public C32330b m9428d() {
        return this.f7073b;
    }

    /* renamed from: e */
    public LineJoinType m9429e() {
        return this.f7079h;
    }

    /* renamed from: f */
    public List<C32330b> m9430f() {
        return this.f7074c;
    }

    /* renamed from: g */
    public float m9431g() {
        return this.f7080i;
    }

    /* renamed from: h */
    public String m9432h() {
        return this.f7072a;
    }

    /* renamed from: i */
    public C32332d m9433i() {
        return this.f7076e;
    }

    /* renamed from: j */
    public C32330b m9434j() {
        return this.f7077f;
    }

    /* renamed from: k */
    public boolean m9435k() {
        return this.f7081j;
    }

    public ShapeStroke(String str, @Nullable C32330b c32330b, List<C32330b> list, C32329a c32329a, C32332d c32332d, C32330b c32330b2, LineCapType lineCapType, LineJoinType lineJoinType, float f11, boolean z11) {
        this.f7072a = str;
        this.f7073b = c32330b;
        this.f7074c = list;
        this.f7075d = c32329a;
        this.f7076e = c32332d;
        this.f7077f = c32330b2;
        this.f7078g = lineCapType;
        this.f7079h = lineJoinType;
        this.f7080i = f11;
        this.f7081j = z11;
    }
}
