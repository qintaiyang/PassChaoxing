package tz;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import tz.AbstractC40398j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40395g extends C40399k {

    /* renamed from: g */
    public float f147199g;

    /* renamed from: h */
    public float f147200h;

    /* renamed from: i */
    public float f147201i;

    /* renamed from: j */
    public boolean f147202j;

    @Override // tz.C40399k
    /* renamed from: h, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public C40395g clone() {
        ArrayList<AbstractC40398j> arrayList = this.f147218e;
        int size = arrayList.size();
        AbstractC40398j.a[] aVarArr = new AbstractC40398j.a[size];
        for (int i11 = 0; i11 < size; i11++) {
            aVarArr[i11] = (AbstractC40398j.a) arrayList.get(i11).clone();
        }
        return new C40395g(aVarArr);
    }

    /* renamed from: i */
    public float m164073i(float f11) {
        float fM164093s;
        float f12;
        float fM164093s2;
        float fM164093s3;
        float f13;
        int i11 = this.f147214a;
        if (i11 != 2) {
            if (f11 <= 0.0f) {
                AbstractC40398j.a aVar = (AbstractC40398j.a) this.f147218e.get(0);
                AbstractC40398j.a aVar2 = (AbstractC40398j.a) this.f147218e.get(1);
                fM164093s2 = aVar.m164093s();
                fM164093s3 = aVar2.m164093s();
                float fM164084b = aVar.m164084b();
                float fM164084b2 = aVar2.m164084b();
                Interpolator interpolatorM164085c = aVar2.m164085c();
                if (interpolatorM164085c != null) {
                    f11 = interpolatorM164085c.getInterpolation(f11);
                }
                f13 = (f11 - fM164084b) / (fM164084b2 - fM164084b);
                InterfaceC40404p interfaceC40404p = this.f147219f;
                if (interfaceC40404p != null) {
                    return ((Number) interfaceC40404p.evaluate(f13, Float.valueOf(fM164093s2), Float.valueOf(fM164093s3))).floatValue();
                }
            } else if (f11 >= 1.0f) {
                AbstractC40398j.a aVar3 = (AbstractC40398j.a) this.f147218e.get(i11 - 2);
                AbstractC40398j.a aVar4 = (AbstractC40398j.a) this.f147218e.get(this.f147214a - 1);
                fM164093s2 = aVar3.m164093s();
                fM164093s3 = aVar4.m164093s();
                float fM164084b3 = aVar3.m164084b();
                float fM164084b4 = aVar4.m164084b();
                Interpolator interpolatorM164085c2 = aVar4.m164085c();
                if (interpolatorM164085c2 != null) {
                    f11 = interpolatorM164085c2.getInterpolation(f11);
                }
                f13 = (f11 - fM164084b3) / (fM164084b4 - fM164084b3);
                InterfaceC40404p interfaceC40404p2 = this.f147219f;
                if (interfaceC40404p2 != null) {
                    return ((Number) interfaceC40404p2.evaluate(f13, Float.valueOf(fM164093s2), Float.valueOf(fM164093s3))).floatValue();
                }
            } else {
                AbstractC40398j.a aVar5 = (AbstractC40398j.a) this.f147218e.get(0);
                int i12 = 1;
                while (true) {
                    int i13 = this.f147214a;
                    if (i12 >= i13) {
                        return ((Number) this.f147218e.get(i13 - 1).mo164087e()).floatValue();
                    }
                    AbstractC40398j.a aVar6 = (AbstractC40398j.a) this.f147218e.get(i12);
                    if (f11 < aVar6.m164084b()) {
                        Interpolator interpolatorM164085c3 = aVar6.m164085c();
                        if (interpolatorM164085c3 != null) {
                            f11 = interpolatorM164085c3.getInterpolation(f11);
                        }
                        f11 = (f11 - aVar5.m164084b()) / (aVar6.m164084b() - aVar5.m164084b());
                        fM164093s = aVar5.m164093s();
                        float fM164093s4 = aVar6.m164093s();
                        InterfaceC40404p interfaceC40404p3 = this.f147219f;
                        if (interfaceC40404p3 != null) {
                            return ((Number) interfaceC40404p3.evaluate(f11, Float.valueOf(fM164093s), Float.valueOf(fM164093s4))).floatValue();
                        }
                        f12 = fM164093s4 - fM164093s;
                    } else {
                        i12++;
                        aVar5 = aVar6;
                    }
                }
            }
            return fM164093s2 + (f13 * (fM164093s3 - fM164093s2));
        }
        if (this.f147202j) {
            this.f147202j = false;
            this.f147199g = ((AbstractC40398j.a) this.f147218e.get(0)).m164093s();
            float fM164093s5 = ((AbstractC40398j.a) this.f147218e.get(1)).m164093s();
            this.f147200h = fM164093s5;
            this.f147201i = fM164093s5 - this.f147199g;
        }
        Interpolator interpolator = this.f147217d;
        if (interpolator != null) {
            f11 = interpolator.getInterpolation(f11);
        }
        InterfaceC40404p interfaceC40404p4 = this.f147219f;
        if (interfaceC40404p4 != null) {
            return ((Number) interfaceC40404p4.evaluate(f11, Float.valueOf(this.f147199g), Float.valueOf(this.f147200h))).floatValue();
        }
        fM164093s = this.f147199g;
        f12 = this.f147201i;
        return fM164093s + (f11 * f12);
    }

    public C40395g(AbstractC40398j.a... aVarArr) {
        super(aVarArr);
        this.f147202j = true;
    }

    @Override // tz.C40399k
    /* renamed from: b */
    public Object mo164071b(float f11) {
        return Float.valueOf(m164073i(f11));
    }
}
