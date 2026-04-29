package com.huawei.hms.scankit.p319p;

import com.google.zxing.datamatrix.encoder.C26974j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27583b implements InterfaceC27781v2 {
    /* renamed from: a */
    public int m111069a() {
        return 0;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27781v2
    /* renamed from: a */
    public void mo111070a(C27808y2 c27808y2) {
        if (C27608d4.m111219a(c27808y2.m112408d(), c27808y2.f104938f) >= 2) {
            c27808y2.m112399a(m111068a(c27808y2.m112408d().charAt(c27808y2.f104938f), c27808y2.m112408d().charAt(c27808y2.f104938f + 1)));
            c27808y2.f104938f += 2;
            return;
        }
        char cM112406c = c27808y2.m112406c();
        int iM111220a = C27608d4.m111220a(c27808y2.m112408d(), c27808y2.f104938f, m111069a());
        if (iM111220a == m111069a()) {
            if (!C27608d4.m111226c(cM112406c)) {
                c27808y2.m112399a((char) (cM112406c + 1));
                c27808y2.f104938f++;
                return;
            } else {
                c27808y2.m112399a(C26974j.f101575d);
                c27808y2.m112399a((char) (cM112406c - 127));
                c27808y2.f104938f++;
                return;
            }
        }
        if (iM111220a == 1) {
            c27808y2.m112399a(C26974j.f101573b);
            c27808y2.m112405b(1);
            return;
        }
        if (iM111220a == 2) {
            c27808y2.m112399a(C26974j.f101579h);
            c27808y2.m112405b(2);
            return;
        }
        if (iM111220a == 3) {
            c27808y2.m112399a(C26974j.f101578g);
            c27808y2.m112405b(3);
            return;
        }
        if (iM111220a == 4) {
            c27808y2.m112399a(C26974j.f101580i);
            c27808y2.m112405b(4);
        } else if (iM111220a == 5) {
            c27808y2.m112399a(C26974j.f101574c);
            c27808y2.m112405b(5);
        } else {
            throw new IllegalStateException("Illegal mode: " + iM111220a);
        }
    }

    /* renamed from: a */
    private static char m111068a(char c11, char c12) {
        if (C27608d4.m111225b(c11) && C27608d4.m111225b(c12)) {
            return (char) (((c11 - '0') * 10) + (c12 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c11 + c12);
    }
}
