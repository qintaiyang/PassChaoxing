package p1079xa;

import android.view.animation.Interpolator;
import java.util.ArrayList;
import java.util.List;
import p1079xa.AbstractC41344a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: xa.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C41345b extends AbstractC41344a {

    /* renamed from: o */
    public static final int f150261o = 8;

    /* renamed from: p */
    public static final int f150262p = 16;

    /* renamed from: q */
    public static final int f150263q = 32;

    /* renamed from: k */
    public int f150264k = 0;

    /* renamed from: l */
    public ArrayList<AbstractC41344a> f150265l = new ArrayList<>();

    /* renamed from: m */
    public long f150266m;

    /* renamed from: n */
    public long[] f150267n;

    /* renamed from: A */
    public final void m167375A() {
        this.f150255e = 0L;
        this.f150257g = 0L;
    }

    /* renamed from: B */
    public void m167376B() {
        long[] jArr = this.f150267n;
        if (jArr == null) {
            return;
        }
        ArrayList<AbstractC41344a> arrayList = this.f150265l;
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.get(i11).mo167371u(jArr[i11]);
        }
    }

    /* renamed from: C */
    public final void m167377C(int mask, boolean value) {
        if (value) {
            this.f150264k = mask | this.f150264k;
        } else {
            this.f150264k = (~mask) & this.f150264k;
        }
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: g */
    public long mo167357g() {
        ArrayList<AbstractC41344a> arrayList = this.f150265l;
        int size = arrayList.size();
        if ((this.f150264k & 32) == 32) {
            return this.f150257g;
        }
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, arrayList.get(i11).mo167357g());
        }
        return jMax;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: j */
    public long mo167360j() {
        int size = this.f150265l.size();
        ArrayList<AbstractC41344a> arrayList = this.f150265l;
        long jMin = Long.MAX_VALUE;
        for (int i11 = 0; i11 < size; i11++) {
            jMin = Math.min(jMin, arrayList.get(i11).mo167360j());
        }
        return jMin;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: k */
    public boolean mo167361k(long currentTime, C41349f shape) {
        int size = this.f150265l.size();
        ArrayList<AbstractC41344a> arrayList = this.f150265l;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = true;
        for (int i11 = size - 1; i11 >= 0; i11--) {
            AbstractC41344a abstractC41344a = arrayList.get(i11);
            z12 = abstractC41344a.mo167361k(currentTime, shape) || z12;
            z11 = z11 || abstractC41344a.m167363m();
            z13 = abstractC41344a.m167362l() && z13;
        }
        if (z11 && !this.f150259i) {
            AbstractC41344a.a aVar = this.f150252b;
            if (aVar != null) {
                aVar.mo24889b(this);
            }
            this.f150259i = true;
        }
        if (z13 != this.f150258h) {
            AbstractC41344a.a aVar2 = this.f150252b;
            if (aVar2 != null) {
                aVar2.mo24888a(this);
            }
            this.f150258h = z13;
        }
        return z12;
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: n */
    public void mo167364n(C41349f shape) {
        ArrayList<AbstractC41344a> arrayList;
        super.mo167364n(shape);
        int i11 = this.f150264k;
        int i12 = 0;
        boolean z11 = (i11 & 32) == 32;
        boolean z12 = (i11 & 16) == 16;
        boolean z13 = (i11 & 8) == 8;
        if (z12) {
            m167355e();
        }
        ArrayList<AbstractC41344a> arrayList2 = this.f150265l;
        int size = arrayList2.size();
        long j11 = this.f150257g;
        Interpolator interpolator = this.f150251a;
        long j12 = this.f150256f;
        long[] jArr = this.f150267n;
        if (z13) {
            if (jArr == null || jArr.length != size) {
                jArr = new long[size];
                this.f150267n = jArr;
            }
        } else if (jArr != null) {
            jArr = null;
            this.f150267n = null;
        }
        while (i12 < size) {
            AbstractC41344a abstractC41344a = arrayList2.get(i12);
            if (z11) {
                abstractC41344a.mo167368r(j11);
            }
            if (z12) {
                abstractC41344a.m167369s(interpolator);
            }
            if (z13) {
                long jM167359i = abstractC41344a.m167359i();
                arrayList = arrayList2;
                abstractC41344a.mo167371u(jM167359i + j12);
                jArr[i12] = jM167359i;
            } else {
                arrayList = arrayList2;
            }
            abstractC41344a.mo167364n(shape);
            i12++;
            arrayList2 = arrayList;
        }
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: r */
    public void mo167368r(long durationMillis) {
        this.f150264k |= 32;
        super.mo167368r(durationMillis);
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: u */
    public void mo167371u(long startOffset) {
        this.f150264k |= 8;
        super.mo167371u(startOffset);
    }

    /* renamed from: y */
    public void m167378y(AbstractC41344a a11) {
        this.f150265l.add(a11);
        if (this.f150265l.size() == 1) {
            long jM167359i = a11.m167359i() + a11.mo167357g();
            this.f150257g = jM167359i;
            this.f150266m = this.f150256f + jM167359i;
        } else {
            long jMax = Math.max(this.f150266m, a11.m167359i() + a11.mo167357g());
            this.f150266m = jMax;
            this.f150257g = jMax - this.f150256f;
        }
    }

    /* renamed from: z */
    public List<AbstractC41344a> m167379z() {
        return this.f150265l;
    }

    public C41345b(boolean shareInterpolator) {
        m167377C(16, shareInterpolator);
        m167375A();
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: p */
    public void mo167366p() {
        super.mo167366p();
        m167376B();
    }

    @Override // p1079xa.AbstractC41344a
    /* renamed from: v */
    public void mo167372v(long startTimeMillis) {
        super.mo167372v(startTimeMillis);
        int size = this.f150265l.size();
        ArrayList<AbstractC41344a> arrayList = this.f150265l;
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.get(i11).mo167372v(startTimeMillis);
        }
    }
}
