package com.huawei.hms.scankit.p319p;

import p501d1.InterfaceC32369r;
import p732l3.C37313d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.n */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27703n implements InterfaceC27781v2 {
    /* renamed from: a */
    public int m111704a() {
        return 5;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27781v2
    /* renamed from: a */
    public void mo111070a(C27808y2 c27808y2) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (true) {
            if (!c27808y2.m112412i()) {
                break;
            }
            sb2.append(c27808y2.m112406c());
            c27808y2.f104938f++;
            if (C27608d4.m111220a(c27808y2.m112408d(), c27808y2.f104938f, m111704a()) != m111704a()) {
                c27808y2.m112405b(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iM112398a = c27808y2.m112398a() + length + 1;
        c27808y2.m112407c(iM112398a);
        boolean z11 = c27808y2.m112411g().m111245a() - iM112398a > 0;
        if (c27808y2.m112412i() || z11) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: " + length);
                }
                sb2.setCharAt(0, (char) ((length / 250) + C37313d.f137844j));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i11 = 0; i11 < length2; i11++) {
            c27808y2.m112399a(m111703a(sb2.charAt(i11), c27808y2.m112398a() + 1));
        }
    }

    /* renamed from: a */
    private static char m111703a(char c11, int i11) {
        int i12 = c11 + ((i11 * InterfaceC32369r.f125137C0) % 255) + 1;
        return i12 <= 255 ? (char) i12 : (char) (i12 - 256);
    }
}
