package tz;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import tz.AbstractC40398j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.i */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40397i extends C40399k {

    /* renamed from: g */
    public int f147203g;

    /* renamed from: h */
    public int f147204h;

    /* renamed from: i */
    public int f147205i;

    /* renamed from: j */
    public boolean f147206j;

    @Override // tz.C40399k
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public C40397i clone() {
        ArrayList<AbstractC40398j> arrayList = this.f147218e;
        int size = arrayList.size();
        AbstractC40398j.b[] bVarArr = new AbstractC40398j.b[size];
        for (int i11 = 0; i11 < size; i11++) {
            bVarArr[i11] = (AbstractC40398j.b) arrayList.get(i11).clone();
        }
        return new C40397i(bVarArr);
    }

    /* renamed from: i */
    public int m164076i(float f11) {
        int iM164095s;
        int i11;
        int iM164095s2;
        int iM164095s3;
        float f12;
        int i12 = this.f147214a;
        if (i12 != 2) {
            if (f11 <= 0.0f) {
                AbstractC40398j.b bVar = (AbstractC40398j.b) this.f147218e.get(0);
                AbstractC40398j.b bVar2 = (AbstractC40398j.b) this.f147218e.get(1);
                iM164095s2 = bVar.m164095s();
                iM164095s3 = bVar2.m164095s();
                float fM164084b = bVar.m164084b();
                float fM164084b2 = bVar2.m164084b();
                Interpolator interpolatorM164085c = bVar2.m164085c();
                if (interpolatorM164085c != null) {
                    f11 = interpolatorM164085c.getInterpolation(f11);
                }
                f12 = (f11 - fM164084b) / (fM164084b2 - fM164084b);
                InterfaceC40404p interfaceC40404p = this.f147219f;
                if (interfaceC40404p != null) {
                    return ((Number) interfaceC40404p.evaluate(f12, Integer.valueOf(iM164095s2), Integer.valueOf(iM164095s3))).intValue();
                }
            } else if (f11 >= 1.0f) {
                AbstractC40398j.b bVar3 = (AbstractC40398j.b) this.f147218e.get(i12 - 2);
                AbstractC40398j.b bVar4 = (AbstractC40398j.b) this.f147218e.get(this.f147214a - 1);
                iM164095s2 = bVar3.m164095s();
                iM164095s3 = bVar4.m164095s();
                float fM164084b3 = bVar3.m164084b();
                float fM164084b4 = bVar4.m164084b();
                Interpolator interpolatorM164085c2 = bVar4.m164085c();
                if (interpolatorM164085c2 != null) {
                    f11 = interpolatorM164085c2.getInterpolation(f11);
                }
                f12 = (f11 - fM164084b3) / (fM164084b4 - fM164084b3);
                InterfaceC40404p interfaceC40404p2 = this.f147219f;
                if (interfaceC40404p2 != null) {
                    return ((Number) interfaceC40404p2.evaluate(f12, Integer.valueOf(iM164095s2), Integer.valueOf(iM164095s3))).intValue();
                }
            } else {
                AbstractC40398j.b bVar5 = (AbstractC40398j.b) this.f147218e.get(0);
                int i13 = 1;
                while (true) {
                    int i14 = this.f147214a;
                    if (i13 >= i14) {
                        return ((Number) this.f147218e.get(i14 - 1).mo164087e()).intValue();
                    }
                    AbstractC40398j.b bVar6 = (AbstractC40398j.b) this.f147218e.get(i13);
                    if (f11 < bVar6.m164084b()) {
                        Interpolator interpolatorM164085c3 = bVar6.m164085c();
                        if (interpolatorM164085c3 != null) {
                            f11 = interpolatorM164085c3.getInterpolation(f11);
                        }
                        f11 = (f11 - bVar5.m164084b()) / (bVar6.m164084b() - bVar5.m164084b());
                        iM164095s = bVar5.m164095s();
                        int iM164095s4 = bVar6.m164095s();
                        InterfaceC40404p interfaceC40404p3 = this.f147219f;
                        if (interfaceC40404p3 != null) {
                            return ((Number) interfaceC40404p3.evaluate(f11, Integer.valueOf(iM164095s), Integer.valueOf(iM164095s4))).intValue();
                        }
                        i11 = iM164095s4 - iM164095s;
                    } else {
                        i13++;
                        bVar5 = bVar6;
                    }
                }
            }
            return iM164095s2 + ((int) (f12 * (iM164095s3 - iM164095s2)));
        }
        if (this.f147206j) {
            this.f147206j = false;
            this.f147203g = ((AbstractC40398j.b) this.f147218e.get(0)).m164095s();
            int iM164095s5 = ((AbstractC40398j.b) this.f147218e.get(1)).m164095s();
            this.f147204h = iM164095s5;
            this.f147205i = iM164095s5 - this.f147203g;
        }
        Interpolator interpolator = this.f147217d;
        if (interpolator != null) {
            f11 = interpolator.getInterpolation(f11);
        }
        InterfaceC40404p interfaceC40404p4 = this.f147219f;
        if (interfaceC40404p4 != null) {
            return ((Number) interfaceC40404p4.evaluate(f11, Integer.valueOf(this.f147203g), Integer.valueOf(this.f147204h))).intValue();
        }
        iM164095s = this.f147203g;
        i11 = this.f147205i;
        return iM164095s + ((int) (f11 * i11));
    }

    public C40397i(AbstractC40398j.b... bVarArr) {
        super(bVarArr);
        this.f147206j = true;
    }

    @Override // tz.C40399k
    /* renamed from: b */
    public Object mo164071b(float f11) {
        return Integer.valueOf(m164076i(f11));
    }
}
