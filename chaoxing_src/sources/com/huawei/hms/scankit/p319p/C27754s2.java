package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
final class C27754s2 implements InterfaceC27781v2 {
    /* renamed from: a */
    public int m112003a() {
        return 4;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27781v2
    /* renamed from: a */
    public void mo111070a(C27808y2 c27808y2) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c27808y2.m112412i()) {
                break;
            }
            m112001a(c27808y2.m112406c(), sb2);
            c27808y2.f104938f++;
            if (sb2.length() >= 4) {
                c27808y2.m112403a(m112000a(sb2, 0));
                sb2.delete(0, 4);
                if (C27608d4.m111220a(c27808y2.m112408d(), c27808y2.f104938f, m112003a()) != m112003a()) {
                    c27808y2.m112405b(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        m112002a(c27808y2, sb2);
    }

    /* renamed from: a */
    private static void m112002a(C27808y2 c27808y2, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                return;
            }
            boolean z11 = true;
            if (length == 1) {
                c27808y2.m112415l();
                int iM111245a = c27808y2.m112411g().m111245a() - c27808y2.m112398a();
                int iM112410f = c27808y2.m112410f();
                if (iM112410f > iM111245a) {
                    c27808y2.m112407c(c27808y2.m112398a() + 1);
                    iM111245a = c27808y2.m112411g().m111245a() - c27808y2.m112398a();
                }
                if (iM112410f <= iM111245a && iM111245a <= 2) {
                    return;
                }
            }
            if (length <= 4) {
                int i11 = length - 1;
                String strM112000a = m112000a(charSequence, 0);
                if (c27808y2.m112412i() || i11 > 2) {
                    z11 = false;
                }
                if (i11 <= 2) {
                    c27808y2.m112407c(c27808y2.m112398a() + i11);
                    if (c27808y2.m112411g().m111245a() - c27808y2.m112398a() >= 3) {
                        c27808y2.m112407c(c27808y2.m112398a() + strM112000a.length());
                        z11 = false;
                    }
                }
                if (z11) {
                    c27808y2.m112414k();
                    c27808y2.f104938f -= i11;
                } else {
                    c27808y2.m112403a(strM112000a);
                }
                return;
            }
            throw new IllegalStateException("Count must not exceed 4");
        } finally {
            c27808y2.m112405b(0);
        }
    }

    /* renamed from: a */
    private static void m112001a(char c11, StringBuilder sb2) {
        if (c11 >= ' ' && c11 <= '?') {
            sb2.append(c11);
        } else if (c11 >= '@' && c11 <= '^') {
            sb2.append((char) (c11 - '@'));
        } else {
            C27608d4.m111224a(c11);
        }
    }

    /* renamed from: a */
    private static String m112000a(CharSequence charSequence, int i11) {
        int length = charSequence.length() - i11;
        if (length != 0) {
            int iCharAt = (charSequence.charAt(i11) << 18) + ((length >= 2 ? charSequence.charAt(i11 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i11 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i11 + 3) : (char) 0);
            char c11 = (char) ((iCharAt >> 16) & 255);
            char c12 = (char) ((iCharAt >> 8) & 255);
            char c13 = (char) (iCharAt & 255);
            StringBuilder sb2 = new StringBuilder(3);
            sb2.append(c11);
            if (length >= 2) {
                sb2.append(c12);
            }
            if (length >= 3) {
                sb2.append(c13);
            }
            return sb2.toString();
        }
        throw new IllegalStateException("StringBuilder must not be empty");
    }
}
