package p001a0;

import android.graphics.Color;
import android.graphics.Paint;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.AbstractC3685a;
import p001a0.AbstractC0000a;
import p610h0.C33478j;
import p669j0.C34999b;
import p669j0.C35007j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: a0.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes11.dex */
public class C0002c implements AbstractC0000a.b {

    /* renamed from: h */
    public static final double f32h = 0.017453292519943295d;

    /* renamed from: a */
    public final AbstractC0000a.b f33a;

    /* renamed from: b */
    public final AbstractC0000a<Integer, Integer> f34b;

    /* renamed from: c */
    public final AbstractC0000a<Float, Float> f35c;

    /* renamed from: d */
    public final AbstractC0000a<Float, Float> f36d;

    /* renamed from: e */
    public final AbstractC0000a<Float, Float> f37e;

    /* renamed from: f */
    public final AbstractC0000a<Float, Float> f38f;

    /* renamed from: g */
    public boolean f39g = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: a0.c$a */
    public class a extends C35007j<Float> {

        /* renamed from: d */
        public final /* synthetic */ C35007j f40d;

        public a(C35007j c35007j) {
            this.f40d = c35007j;
        }

        @Override // p669j0.C35007j
        @Nullable
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Float mo47a(C34999b<Float> c34999b) {
            Float f11 = (Float) this.f40d.mo47a(c34999b);
            if (f11 == null) {
                return null;
            }
            return Float.valueOf(f11.floatValue() * 2.55f);
        }
    }

    @Override // p001a0.AbstractC0000a.b
    /* renamed from: e */
    public void mo31e() {
        this.f39g = true;
        this.f33a.mo31e();
    }

    /* renamed from: a */
    public void m41a(Paint paint) {
        if (this.f39g) {
            this.f39g = false;
            double dFloatValue = this.f36d.mo24h().floatValue() * 0.017453292519943295d;
            float fFloatValue = this.f37e.mo24h().floatValue();
            float fSin = ((float) Math.sin(dFloatValue)) * fFloatValue;
            float fCos = ((float) Math.cos(dFloatValue + 3.141592653589793d)) * fFloatValue;
            int iIntValue = this.f34b.mo24h().intValue();
            paint.setShadowLayer(this.f38f.mo24h().floatValue(), fSin, fCos, Color.argb(Math.round(this.f35c.mo24h().floatValue()), Color.red(iIntValue), Color.green(iIntValue), Color.blue(iIntValue)));
        }
    }

    /* renamed from: b */
    public void m42b(@Nullable C35007j<Integer> c35007j) {
        this.f34b.m30n(c35007j);
    }

    /* renamed from: c */
    public void m43c(@Nullable C35007j<Float> c35007j) {
        this.f36d.m30n(c35007j);
    }

    /* renamed from: d */
    public void m44d(@Nullable C35007j<Float> c35007j) {
        this.f37e.m30n(c35007j);
    }

    /* renamed from: f */
    public void m45f(@Nullable C35007j<Float> c35007j) {
        if (c35007j == null) {
            this.f35c.m30n(null);
        } else {
            this.f35c.m30n(new a(c35007j));
        }
    }

    /* renamed from: g */
    public void m46g(@Nullable C35007j<Float> c35007j) {
        this.f38f.m30n(c35007j);
    }

    public C0002c(AbstractC0000a.b bVar, AbstractC3685a abstractC3685a, C33478j c33478j) {
        this.f33a = bVar;
        AbstractC0000a<Integer, Integer> abstractC0000aMo131785a = c33478j.m135603a().mo131785a();
        this.f34b = abstractC0000aMo131785a;
        abstractC0000aMo131785a.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a);
        AbstractC0000a<Float, Float> abstractC0000aMo131785a2 = c33478j.m135606d().mo131785a();
        this.f35c = abstractC0000aMo131785a2;
        abstractC0000aMo131785a2.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a2);
        AbstractC0000a<Float, Float> abstractC0000aMo131785a3 = c33478j.m135604b().mo131785a();
        this.f36d = abstractC0000aMo131785a3;
        abstractC0000aMo131785a3.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a3);
        AbstractC0000a<Float, Float> abstractC0000aMo131785a4 = c33478j.m135605c().mo131785a();
        this.f37e = abstractC0000aMo131785a4;
        abstractC0000aMo131785a4.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a4);
        AbstractC0000a<Float, Float> abstractC0000aMo131785a5 = c33478j.m135607e().mo131785a();
        this.f38f = abstractC0000aMo131785a5;
        abstractC0000aMo131785a5.m17a(this);
        abstractC3685a.m9498i(abstractC0000aMo131785a5);
    }
}
