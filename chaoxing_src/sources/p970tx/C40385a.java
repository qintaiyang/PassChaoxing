package p970tx;

import com.google.zxing.ChecksumException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: tx.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C40385a {

    /* renamed from: a */
    public final C40386b f147143a = C40386b.f147144f;

    /* renamed from: a */
    public int m164001a(int[] iArr, int i11, int[] iArr2) throws ChecksumException {
        C40387c c40387c = new C40387c(this.f147143a, iArr);
        int[] iArr3 = new int[i11];
        boolean z11 = false;
        for (int i12 = i11; i12 > 0; i12--) {
            int iM164016b = c40387c.m164016b(this.f147143a.m164007c(i12));
            iArr3[i11 - i12] = iM164016b;
            if (iM164016b != 0) {
                z11 = true;
            }
        }
        if (!z11) {
            return 0;
        }
        C40387c c40387cM164008d = this.f147143a.m164008d();
        if (iArr2 != null) {
            for (int i13 : iArr2) {
                int iM164007c = this.f147143a.m164007c((iArr.length - 1) - i13);
                C40386b c40386b = this.f147143a;
                c40387cM164008d = c40387cM164008d.m164022h(new C40387c(c40386b, new int[]{c40386b.m164014j(0, iM164007c), 1}));
            }
        }
        C40387c[] c40387cArrM164004d = m164004d(this.f147143a.m164006b(i11, 1), new C40387c(this.f147143a, iArr3), i11);
        C40387c c40387c2 = c40387cArrM164004d[0];
        C40387c c40387c3 = c40387cArrM164004d[1];
        int[] iArrM164002b = m164002b(c40387c2);
        int[] iArrM164003c = m164003c(c40387c3, c40387c2, iArrM164002b);
        for (int i14 = 0; i14 < iArrM164002b.length; i14++) {
            int length = (iArr.length - 1) - this.f147143a.m164012h(iArrM164002b[i14]);
            if (length < 0) {
                throw ChecksumException.getChecksumInstance();
            }
            iArr[length] = this.f147143a.m164014j(iArr[length], iArrM164003c[i14]);
        }
        return iArrM164002b.length;
    }

    /* renamed from: b */
    public final int[] m164002b(C40387c c40387c) throws ChecksumException {
        int iM164019e = c40387c.m164019e();
        int[] iArr = new int[iM164019e];
        int i11 = 0;
        for (int i12 = 1; i12 < this.f147143a.m164009e() && i11 < iM164019e; i12++) {
            if (c40387c.m164016b(i12) == 0) {
                iArr[i11] = this.f147143a.m164011g(i12);
                i11++;
            }
        }
        if (i11 == iM164019e) {
            return iArr;
        }
        throw ChecksumException.getChecksumInstance();
    }

    /* renamed from: c */
    public final int[] m164003c(C40387c c40387c, C40387c c40387c2, int[] iArr) {
        int iM164019e = c40387c2.m164019e();
        if (iM164019e < 1) {
            return new int[0];
        }
        int[] iArr2 = new int[iM164019e];
        for (int i11 = 1; i11 <= iM164019e; i11++) {
            iArr2[iM164019e - i11] = this.f147143a.m164013i(i11, c40387c2.m164017c(i11));
        }
        C40387c c40387c3 = new C40387c(this.f147143a, iArr2);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        for (int i12 = 0; i12 < length; i12++) {
            int iM164011g = this.f147143a.m164011g(iArr[i12]);
            iArr3[i12] = this.f147143a.m164013i(this.f147143a.m164014j(0, c40387c.m164016b(iM164011g)), this.f147143a.m164011g(c40387c3.m164016b(iM164011g)));
        }
        return iArr3;
    }

    /* renamed from: d */
    public final C40387c[] m164004d(C40387c c40387c, C40387c c40387c2, int i11) throws ChecksumException {
        if (c40387c.m164019e() < c40387c2.m164019e()) {
            c40387c2 = c40387c;
            c40387c = c40387c2;
        }
        C40387c c40387cM164010f = this.f147143a.m164010f();
        C40387c c40387cM164008d = this.f147143a.m164008d();
        while (true) {
            C40387c c40387c3 = c40387c2;
            c40387c2 = c40387c;
            c40387c = c40387c3;
            C40387c c40387c4 = c40387cM164008d;
            C40387c c40387c5 = c40387cM164010f;
            c40387cM164010f = c40387c4;
            if (c40387c.m164019e() >= i11 / 2) {
                if (!c40387c.m164020f()) {
                    C40387c c40387cM164010f2 = this.f147143a.m164010f();
                    int iM164011g = this.f147143a.m164011g(c40387c.m164017c(c40387c.m164019e()));
                    while (c40387c2.m164019e() >= c40387c.m164019e() && !c40387c2.m164020f()) {
                        int iM164019e = c40387c2.m164019e() - c40387c.m164019e();
                        int iM164013i = this.f147143a.m164013i(c40387c2.m164017c(c40387c2.m164019e()), iM164011g);
                        c40387cM164010f2 = c40387cM164010f2.m164015a(this.f147143a.m164006b(iM164019e, iM164013i));
                        c40387c2 = c40387c2.m164025k(c40387c.m164023i(iM164019e, iM164013i));
                    }
                    c40387cM164008d = c40387cM164010f2.m164022h(c40387cM164010f).m164025k(c40387c5).m164024j();
                } else {
                    throw ChecksumException.getChecksumInstance();
                }
            } else {
                int iM164017c = c40387cM164010f.m164017c(0);
                if (iM164017c != 0) {
                    int iM164011g2 = this.f147143a.m164011g(iM164017c);
                    return new C40387c[]{c40387cM164010f.m164021g(iM164011g2), c40387c.m164021g(iM164011g2)};
                }
                throw ChecksumException.getChecksumInstance();
            }
        }
    }
}
