package tz;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.Arrays;
import tz.AbstractC40398j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40399k {

    /* renamed from: a */
    public int f147214a;

    /* renamed from: b */
    public AbstractC40398j f147215b;

    /* renamed from: c */
    public AbstractC40398j f147216c;

    /* renamed from: d */
    public Interpolator f147217d;

    /* renamed from: e */
    public ArrayList<AbstractC40398j> f147218e;

    /* renamed from: f */
    public InterfaceC40404p f147219f;

    /* renamed from: c */
    public static C40399k m164097c(float... fArr) {
        int length = fArr.length;
        AbstractC40398j.a[] aVarArr = new AbstractC40398j.a[Math.max(length, 2)];
        if (length == 1) {
            aVarArr[0] = (AbstractC40398j.a) AbstractC40398j.m164077g(0.0f);
            aVarArr[1] = (AbstractC40398j.a) AbstractC40398j.m164078j(1.0f, fArr[0]);
        } else {
            aVarArr[0] = (AbstractC40398j.a) AbstractC40398j.m164078j(0.0f, fArr[0]);
            for (int i11 = 1; i11 < length; i11++) {
                aVarArr[i11] = (AbstractC40398j.a) AbstractC40398j.m164078j(i11 / (length - 1), fArr[i11]);
            }
        }
        return new C40395g(aVarArr);
    }

    /* renamed from: d */
    public static C40399k m164098d(int... iArr) {
        int length = iArr.length;
        AbstractC40398j.b[] bVarArr = new AbstractC40398j.b[Math.max(length, 2)];
        if (length == 1) {
            bVarArr[0] = (AbstractC40398j.b) AbstractC40398j.m164079k(0.0f);
            bVarArr[1] = (AbstractC40398j.b) AbstractC40398j.m164080l(1.0f, iArr[0]);
        } else {
            bVarArr[0] = (AbstractC40398j.b) AbstractC40398j.m164080l(0.0f, iArr[0]);
            for (int i11 = 1; i11 < length; i11++) {
                bVarArr[i11] = (AbstractC40398j.b) AbstractC40398j.m164080l(i11 / (length - 1), iArr[i11]);
            }
        }
        return new C40397i(bVarArr);
    }

    /* renamed from: e */
    public static C40399k m164099e(AbstractC40398j... abstractC40398jArr) {
        int length = abstractC40398jArr.length;
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        for (AbstractC40398j abstractC40398j : abstractC40398jArr) {
            if (abstractC40398j instanceof AbstractC40398j.a) {
                z11 = true;
            } else if (abstractC40398j instanceof AbstractC40398j.b) {
                z12 = true;
            } else {
                z13 = true;
            }
        }
        if (z11 && !z12 && !z13) {
            AbstractC40398j.a[] aVarArr = new AbstractC40398j.a[length];
            while (i11 < length) {
                aVarArr[i11] = (AbstractC40398j.a) abstractC40398jArr[i11];
                i11++;
            }
            return new C40395g(aVarArr);
        }
        if (!z12 || z11 || z13) {
            return new C40399k(abstractC40398jArr);
        }
        AbstractC40398j.b[] bVarArr = new AbstractC40398j.b[length];
        while (i11 < length) {
            bVarArr[i11] = (AbstractC40398j.b) abstractC40398jArr[i11];
            i11++;
        }
        return new C40397i(bVarArr);
    }

    /* renamed from: f */
    public static C40399k m164100f(Object... objArr) {
        int length = objArr.length;
        AbstractC40398j.c[] cVarArr = new AbstractC40398j.c[Math.max(length, 2)];
        if (length == 1) {
            cVarArr[0] = (AbstractC40398j.c) AbstractC40398j.m164081m(0.0f);
            cVarArr[1] = (AbstractC40398j.c) AbstractC40398j.m164082n(1.0f, objArr[0]);
        } else {
            cVarArr[0] = (AbstractC40398j.c) AbstractC40398j.m164082n(0.0f, objArr[0]);
            for (int i11 = 1; i11 < length; i11++) {
                cVarArr[i11] = (AbstractC40398j.c) AbstractC40398j.m164082n(i11 / (length - 1), objArr[i11]);
            }
        }
        return new C40399k(cVarArr);
    }

    @Override // 
    /* renamed from: a */
    public C40399k clone() {
        ArrayList<AbstractC40398j> arrayList = this.f147218e;
        int size = arrayList.size();
        AbstractC40398j[] abstractC40398jArr = new AbstractC40398j[size];
        for (int i11 = 0; i11 < size; i11++) {
            abstractC40398jArr[i11] = arrayList.get(i11).clone();
        }
        return new C40399k(abstractC40398jArr);
    }

    /* renamed from: b */
    public Object mo164071b(float f11) {
        int i11 = this.f147214a;
        if (i11 == 2) {
            Interpolator interpolator = this.f147217d;
            if (interpolator != null) {
                f11 = interpolator.getInterpolation(f11);
            }
            return this.f147219f.evaluate(f11, this.f147215b.mo164087e(), this.f147216c.mo164087e());
        }
        int i12 = 1;
        if (f11 <= 0.0f) {
            AbstractC40398j abstractC40398j = this.f147218e.get(1);
            Interpolator interpolatorM164085c = abstractC40398j.m164085c();
            if (interpolatorM164085c != null) {
                f11 = interpolatorM164085c.getInterpolation(f11);
            }
            float fM164084b = this.f147215b.m164084b();
            return this.f147219f.evaluate((f11 - fM164084b) / (abstractC40398j.m164084b() - fM164084b), this.f147215b.mo164087e(), abstractC40398j.mo164087e());
        }
        if (f11 >= 1.0f) {
            AbstractC40398j abstractC40398j2 = this.f147218e.get(i11 - 2);
            Interpolator interpolatorM164085c2 = this.f147216c.m164085c();
            if (interpolatorM164085c2 != null) {
                f11 = interpolatorM164085c2.getInterpolation(f11);
            }
            float fM164084b2 = abstractC40398j2.m164084b();
            return this.f147219f.evaluate((f11 - fM164084b2) / (this.f147216c.m164084b() - fM164084b2), abstractC40398j2.mo164087e(), this.f147216c.mo164087e());
        }
        AbstractC40398j abstractC40398j3 = this.f147215b;
        while (i12 < this.f147214a) {
            AbstractC40398j abstractC40398j4 = this.f147218e.get(i12);
            if (f11 < abstractC40398j4.m164084b()) {
                Interpolator interpolatorM164085c3 = abstractC40398j4.m164085c();
                if (interpolatorM164085c3 != null) {
                    f11 = interpolatorM164085c3.getInterpolation(f11);
                }
                float fM164084b3 = abstractC40398j3.m164084b();
                return this.f147219f.evaluate((f11 - fM164084b3) / (abstractC40398j4.m164084b() - fM164084b3), abstractC40398j3.mo164087e(), abstractC40398j4.mo164087e());
            }
            i12++;
            abstractC40398j3 = abstractC40398j4;
        }
        return this.f147216c.mo164087e();
    }

    /* renamed from: g */
    public void m164101g(InterfaceC40404p interfaceC40404p) {
        this.f147219f = interfaceC40404p;
    }

    public String toString() {
        String str = " ";
        for (int i11 = 0; i11 < this.f147214a; i11++) {
            str = str + this.f147218e.get(i11).mo164087e() + "  ";
        }
        return str;
    }

    public C40399k(AbstractC40398j... abstractC40398jArr) {
        this.f147214a = abstractC40398jArr.length;
        ArrayList<AbstractC40398j> arrayList = new ArrayList<>();
        this.f147218e = arrayList;
        arrayList.addAll(Arrays.asList(abstractC40398jArr));
        this.f147215b = this.f147218e.get(0);
        AbstractC40398j abstractC40398j = this.f147218e.get(this.f147214a - 1);
        this.f147216c = abstractC40398j;
        this.f147217d = abstractC40398j.m164085c();
    }
}
