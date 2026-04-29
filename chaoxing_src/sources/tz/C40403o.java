package tz;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tz.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C40403o extends C40405q {

    /* renamed from: N */
    public a f147262N;

    /* renamed from: O */
    public long f147263O = -1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: tz.o$a */
    public interface a {
        /* renamed from: a */
        void m164187a(C40403o c40403o, long j11, long j12);
    }

    @Override // tz.C40405q
    /* renamed from: G */
    public boolean mo164185G(long j11) {
        if (this.f147290i == 0) {
            this.f147290i = 1;
            long j12 = this.f147284c;
            if (j12 < 0) {
                this.f147283b = j11;
            } else {
                this.f147283b = j11 - j12;
                this.f147284c = -1L;
            }
        }
        a aVar = this.f147262N;
        if (aVar == null) {
            return false;
        }
        long j13 = j11 - this.f147283b;
        long j14 = this.f147263O;
        long j15 = j14 >= 0 ? j11 - j14 : 0L;
        this.f147263O = j11;
        aVar.m164187a(this, j13, j15);
        return false;
    }

    /* renamed from: p0 */
    public void m164186p0(a aVar) {
        this.f147262N = aVar;
    }

    @Override // tz.C40405q
    /* renamed from: V */
    public void mo164113V() {
    }

    @Override // tz.C40405q
    /* renamed from: F */
    public void mo164111F(float f11) {
    }
}
