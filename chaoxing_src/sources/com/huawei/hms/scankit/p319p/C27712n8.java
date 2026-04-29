package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n8 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27712n8 extends C27604d0 {
    @Override // com.huawei.hms.scankit.p319p.C27604d0
    /* renamed from: a */
    public int mo111198a() {
        return 3;
    }

    @Override // com.huawei.hms.scankit.p319p.C27604d0, com.huawei.hms.scankit.p319p.InterfaceC27781v2
    /* renamed from: a */
    public void mo111070a(C27808y2 c27808y2) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c27808y2.m112412i()) {
                break;
            }
            char cM112406c = c27808y2.m112406c();
            c27808y2.f104938f++;
            mo111199a(cM112406c, sb2);
            if (sb2.length() % 3 == 0) {
                C27604d0.m111197b(c27808y2, sb2);
                if (C27608d4.m111220a(c27808y2.m112408d(), c27808y2.f104938f, mo111198a()) != mo111198a()) {
                    c27808y2.m112405b(0);
                    break;
                }
            }
        }
        mo111200a(c27808y2, sb2);
    }

    @Override // com.huawei.hms.scankit.p319p.C27604d0
    /* renamed from: a */
    public int mo111199a(char c11, StringBuilder sb2) {
        if (c11 == '\r') {
            sb2.append((char) 0);
        } else if (c11 == ' ') {
            sb2.append((char) 3);
        } else if (c11 == '*') {
            sb2.append((char) 1);
        } else if (c11 == '>') {
            sb2.append((char) 2);
        } else if (c11 >= '0' && c11 <= '9') {
            sb2.append((char) (c11 - ','));
        } else if (c11 >= 'A' && c11 <= 'Z') {
            sb2.append((char) (c11 - '3'));
        } else {
            C27608d4.m111224a(c11);
        }
        return 1;
    }

    @Override // com.huawei.hms.scankit.p319p.C27604d0
    /* renamed from: a */
    public void mo111200a(C27808y2 c27808y2, StringBuilder sb2) {
        c27808y2.m112415l();
        int iM111245a = c27808y2.m112411g().m111245a() - c27808y2.m112398a();
        c27808y2.f104938f -= sb2.length();
        if (c27808y2.m112410f() > 1 || iM111245a > 1 || c27808y2.m112410f() != iM111245a) {
            c27808y2.m112399a((char) 254);
        }
        if (c27808y2.m112409e() < 0) {
            c27808y2.m112405b(0);
        }
    }
}
