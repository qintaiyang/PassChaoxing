package com.huawei.hms.scankit.p319p;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.scankit.p.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class C27604d0 implements InterfaceC27781v2 {
    /* renamed from: b */
    public static void m111197b(C27808y2 c27808y2, StringBuilder sb2) {
        c27808y2.m112403a(m111196a(sb2, 0));
        sb2.delete(0, 3);
    }

    /* renamed from: a */
    public int mo111198a() {
        return 1;
    }

    @Override // com.huawei.hms.scankit.p319p.InterfaceC27781v2
    /* renamed from: a */
    public void mo111070a(C27808y2 c27808y2) {
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            if (!c27808y2.m112412i()) {
                break;
            }
            char cM112406c = c27808y2.m112406c();
            c27808y2.f104938f++;
            int iMo111199a = mo111199a(cM112406c, sb2);
            int iM112398a = c27808y2.m112398a() + ((sb2.length() / 3) * 2);
            c27808y2.m112407c(iM112398a);
            int iM111245a = c27808y2.m112411g().m111245a() - iM112398a;
            if (!c27808y2.m112412i()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && (iM111245a < 2 || iM111245a > 2)) {
                    iMo111199a = m111195a(c27808y2, sb2, sb3, iMo111199a);
                }
                while (sb2.length() % 3 == 1 && ((iMo111199a <= 3 && iM111245a != 1) || iMo111199a > 3)) {
                    iMo111199a = m111195a(c27808y2, sb2, sb3, iMo111199a);
                }
            } else if (sb2.length() % 3 == 0 && C27608d4.m111220a(c27808y2.m112408d(), c27808y2.f104938f, mo111198a()) != mo111198a()) {
                c27808y2.m112405b(0);
                break;
            }
        }
        mo111200a(c27808y2, sb2);
    }

    /* renamed from: a */
    private int m111195a(C27808y2 c27808y2, StringBuilder sb2, StringBuilder sb3, int i11) {
        int length = sb2.length();
        sb2.delete(length - i11, length);
        c27808y2.f104938f--;
        int iMo111199a = mo111199a(c27808y2.m112406c(), sb3);
        c27808y2.m112414k();
        return iMo111199a;
    }

    /* renamed from: a */
    public void mo111200a(C27808y2 c27808y2, StringBuilder sb2) {
        int length = (sb2.length() / 3) * 2;
        int length2 = sb2.length() % 3;
        int iM112398a = c27808y2.m112398a() + length;
        c27808y2.m112407c(iM112398a);
        int iM111245a = c27808y2.m112411g().m111245a() - iM112398a;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                m111197b(c27808y2, sb2);
            }
            if (c27808y2.m112412i()) {
                c27808y2.m112399a((char) 254);
            }
        } else if (iM111245a == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                m111197b(c27808y2, sb2);
            }
            if (c27808y2.m112412i()) {
                c27808y2.m112399a((char) 254);
            }
            c27808y2.f104938f--;
        } else if (length2 == 0) {
            while (sb2.length() >= 3) {
                m111197b(c27808y2, sb2);
            }
            if (iM111245a > 0 || c27808y2.m112412i()) {
                c27808y2.m112399a((char) 254);
            }
        } else {
            try {
                throw new IllegalStateException("Unexpected case. Please report!");
            } catch (Exception unused) {
                C27718o4.m111792b("exception", "Exception");
            }
        }
        c27808y2.m112405b(0);
    }

    /* renamed from: a */
    public int mo111199a(char c11, StringBuilder sb2) {
        if (c11 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c11 >= '0' && c11 <= '9') {
            sb2.append((char) (c11 - ','));
            return 1;
        }
        if (c11 >= 'A' && c11 <= 'Z') {
            sb2.append((char) (c11 - '3'));
            return 1;
        }
        if (c11 < ' ') {
            sb2.append((char) 0);
            sb2.append(c11);
            return 2;
        }
        if (c11 >= '!' && c11 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - '!'));
            return 2;
        }
        if (c11 >= ':' && c11 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - '+'));
            return 2;
        }
        if (c11 >= '[' && c11 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c11 - 'E'));
            return 2;
        }
        if (c11 >= '`' && c11 <= 127) {
            sb2.append((char) 2);
            sb2.append((char) (c11 - '`'));
            return 2;
        }
        sb2.append("\u0001\u001e");
        return mo111199a((char) (c11 - 128), sb2) + 2;
    }

    /* renamed from: a */
    private static String m111196a(CharSequence charSequence, int i11) {
        int iCharAt = (charSequence.charAt(i11) * 1600) + (charSequence.charAt(i11 + 1) * '(') + charSequence.charAt(i11 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / 256), (char) (iCharAt % 256)});
    }
}
