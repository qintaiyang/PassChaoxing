package com.airbnb.lottie.model.layer;

import androidx.annotation.Nullable;
import com.airbnb.lottie.C3677k;
import com.airbnb.lottie.model.content.Mask;
import java.util.List;
import java.util.Locale;
import p500d0.C32330b;
import p500d0.C32338j;
import p500d0.C32339k;
import p500d0.C32340l;
import p531e0.C32670a;
import p531e0.InterfaceC32672c;
import p610h0.C33478j;
import p669j0.C34998a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class Layer {

    /* renamed from: a */
    public final List<InterfaceC32672c> f7103a;

    /* renamed from: b */
    public final C3677k f7104b;

    /* renamed from: c */
    public final String f7105c;

    /* renamed from: d */
    public final long f7106d;

    /* renamed from: e */
    public final LayerType f7107e;

    /* renamed from: f */
    public final long f7108f;

    /* renamed from: g */
    @Nullable
    public final String f7109g;

    /* renamed from: h */
    public final List<Mask> f7110h;

    /* renamed from: i */
    public final C32340l f7111i;

    /* renamed from: j */
    public final int f7112j;

    /* renamed from: k */
    public final int f7113k;

    /* renamed from: l */
    public final int f7114l;

    /* renamed from: m */
    public final float f7115m;

    /* renamed from: n */
    public final float f7116n;

    /* renamed from: o */
    public final int f7117o;

    /* renamed from: p */
    public final int f7118p;

    /* renamed from: q */
    @Nullable
    public final C32338j f7119q;

    /* renamed from: r */
    @Nullable
    public final C32339k f7120r;

    /* renamed from: s */
    @Nullable
    public final C32330b f7121s;

    /* renamed from: t */
    public final List<C34998a<Float>> f7122t;

    /* renamed from: u */
    public final MatteType f7123u;

    /* renamed from: v */
    public final boolean f7124v;

    /* renamed from: w */
    @Nullable
    public final C32670a f7125w;

    /* renamed from: x */
    @Nullable
    public final C33478j f7126x;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum LayerType {
        PRE_COMP,
        SOLID,
        IMAGE,
        NULL,
        SHAPE,
        TEXT,
        UNKNOWN
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum MatteType {
        NONE,
        ADD,
        INVERT,
        LUMA,
        LUMA_INVERTED,
        UNKNOWN
    }

    public Layer(List<InterfaceC32672c> list, C3677k c3677k, String str, long j11, LayerType layerType, long j12, @Nullable String str2, List<Mask> list2, C32340l c32340l, int i11, int i12, int i13, float f11, float f12, int i14, int i15, @Nullable C32338j c32338j, @Nullable C32339k c32339k, List<C34998a<Float>> list3, MatteType matteType, @Nullable C32330b c32330b, boolean z11, @Nullable C32670a c32670a, @Nullable C33478j c33478j) {
        this.f7103a = list;
        this.f7104b = c3677k;
        this.f7105c = str;
        this.f7106d = j11;
        this.f7107e = layerType;
        this.f7108f = j12;
        this.f7109g = str2;
        this.f7110h = list2;
        this.f7111i = c32340l;
        this.f7112j = i11;
        this.f7113k = i12;
        this.f7114l = i13;
        this.f7115m = f11;
        this.f7116n = f12;
        this.f7117o = i14;
        this.f7118p = i15;
        this.f7119q = c32338j;
        this.f7120r = c32339k;
        this.f7122t = list3;
        this.f7123u = matteType;
        this.f7121s = c32330b;
        this.f7124v = z11;
        this.f7125w = c32670a;
        this.f7126x = c33478j;
    }

    @Nullable
    /* renamed from: a */
    public C32670a m9455a() {
        return this.f7125w;
    }

    /* renamed from: b */
    public C3677k m9456b() {
        return this.f7104b;
    }

    @Nullable
    /* renamed from: c */
    public C33478j m9457c() {
        return this.f7126x;
    }

    /* renamed from: d */
    public long m9458d() {
        return this.f7106d;
    }

    /* renamed from: e */
    public List<C34998a<Float>> m9459e() {
        return this.f7122t;
    }

    /* renamed from: f */
    public LayerType m9460f() {
        return this.f7107e;
    }

    /* renamed from: g */
    public List<Mask> m9461g() {
        return this.f7110h;
    }

    /* renamed from: h */
    public MatteType m9462h() {
        return this.f7123u;
    }

    /* renamed from: i */
    public String m9463i() {
        return this.f7105c;
    }

    /* renamed from: j */
    public long m9464j() {
        return this.f7108f;
    }

    /* renamed from: k */
    public int m9465k() {
        return this.f7118p;
    }

    /* renamed from: l */
    public int m9466l() {
        return this.f7117o;
    }

    @Nullable
    /* renamed from: m */
    public String m9467m() {
        return this.f7109g;
    }

    /* renamed from: n */
    public List<InterfaceC32672c> m9468n() {
        return this.f7103a;
    }

    /* renamed from: o */
    public int m9469o() {
        return this.f7114l;
    }

    /* renamed from: p */
    public int m9470p() {
        return this.f7113k;
    }

    /* renamed from: q */
    public int m9471q() {
        return this.f7112j;
    }

    /* renamed from: r */
    public float m9472r() {
        return this.f7116n / this.f7104b.m9372e();
    }

    @Nullable
    /* renamed from: s */
    public C32338j m9473s() {
        return this.f7119q;
    }

    @Nullable
    /* renamed from: t */
    public C32339k m9474t() {
        return this.f7120r;
    }

    public String toString() {
        return m9479y("");
    }

    @Nullable
    /* renamed from: u */
    public C32330b m9475u() {
        return this.f7121s;
    }

    /* renamed from: v */
    public float m9476v() {
        return this.f7115m;
    }

    /* renamed from: w */
    public C32340l m9477w() {
        return this.f7111i;
    }

    /* renamed from: x */
    public boolean m9478x() {
        return this.f7124v;
    }

    /* renamed from: y */
    public String m9479y(String str) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(m9463i());
        sb2.append("\n");
        Layer layerM9391x = this.f7104b.m9391x(m9464j());
        if (layerM9391x != null) {
            sb2.append("\t\tParents: ");
            sb2.append(layerM9391x.m9463i());
            Layer layerM9391x2 = this.f7104b.m9391x(layerM9391x.m9464j());
            while (layerM9391x2 != null) {
                sb2.append("->");
                sb2.append(layerM9391x2.m9463i());
                layerM9391x2 = this.f7104b.m9391x(layerM9391x2.m9464j());
            }
            sb2.append(str);
            sb2.append("\n");
        }
        if (!m9461g().isEmpty()) {
            sb2.append(str);
            sb2.append("\tMasks: ");
            sb2.append(m9461g().size());
            sb2.append("\n");
        }
        if (m9471q() != 0 && m9470p() != 0) {
            sb2.append(str);
            sb2.append("\tBackground: ");
            sb2.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(m9471q()), Integer.valueOf(m9470p()), Integer.valueOf(m9469o())));
        }
        if (!this.f7103a.isEmpty()) {
            sb2.append(str);
            sb2.append("\tShapes:\n");
            for (InterfaceC32672c interfaceC32672c : this.f7103a) {
                sb2.append(str);
                sb2.append("\t\t");
                sb2.append(interfaceC32672c);
                sb2.append("\n");
            }
        }
        return sb2.toString();
    }
}
