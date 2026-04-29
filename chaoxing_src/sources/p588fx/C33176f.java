package p588fx;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import p637hx.C33701a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: fx.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C33176f {

    /* renamed from: f */
    public static final C33176f f127547f = new C33176f(AbstractC33177g.f127553b, 0, 0, 0);

    /* renamed from: a */
    public final int f127548a;

    /* renamed from: b */
    public final AbstractC33177g f127549b;

    /* renamed from: c */
    public final int f127550c;

    /* renamed from: d */
    public final int f127551d;

    /* renamed from: e */
    public final int f127552e;

    /* renamed from: b */
    public C33176f m134810b(int i11) {
        AbstractC33177g abstractC33177gM134820a;
        AbstractC33177g abstractC33177g = m134818k(4, 0).f127549b;
        int length = 3;
        if (i11 < 0) {
            abstractC33177gM134820a = abstractC33177g.m134820a(0, 3);
        } else {
            if (i11 > 999999) {
                throw new IllegalArgumentException("ECI code must be between 0 and 999999");
            }
            byte[] bytes = Integer.toString(i11).getBytes(StandardCharsets.ISO_8859_1);
            AbstractC33177g abstractC33177gM134820a2 = abstractC33177g.m134820a(bytes.length, 3);
            for (byte b11 : bytes) {
                abstractC33177gM134820a2 = abstractC33177gM134820a2.m134820a(b11 + ISO7816.INS_WRITE_RECORD, 4);
            }
            length = 3 + (bytes.length * 4);
            abstractC33177gM134820a = abstractC33177gM134820a2;
        }
        return new C33176f(abstractC33177gM134820a, this.f127548a, 0, this.f127551d + length);
    }

    /* renamed from: c */
    public static int m134808c(int i11) {
        if (i11 > 62) {
            return 21;
        }
        if (i11 > 31) {
            return 20;
        }
        return i11 > 0 ? 10 : 0;
    }

    /* renamed from: a */
    public C33176f m134809a(int i11) {
        AbstractC33177g abstractC33177gM134820a = this.f127549b;
        int i12 = this.f127548a;
        int i13 = this.f127551d;
        if (i12 == 4 || i12 == 2) {
            int i14 = C33174d.f127539i[i12][0];
            int i15 = 65535 & i14;
            int i16 = i14 >> 16;
            abstractC33177gM134820a = abstractC33177gM134820a.m134820a(i15, i16);
            i13 += i16;
            i12 = 0;
        }
        int i17 = this.f127550c;
        C33176f c33176f = new C33176f(abstractC33177gM134820a, i12, i17 + 1, i13 + ((i17 == 0 || i17 == 31) ? 18 : i17 == 62 ? 9 : 8));
        return c33176f.f127550c == 2078 ? c33176f.m134811d(i11 + 1) : c33176f;
    }

    /* renamed from: d */
    public C33176f m134811d(int i11) {
        int i12 = this.f127550c;
        return i12 == 0 ? this : new C33176f(this.f127549b.m134821b(i11 - i12, i12), this.f127548a, 0, this.f127551d);
    }

    /* renamed from: e */
    public int m134812e() {
        return this.f127550c;
    }

    /* renamed from: f */
    public int m134813f() {
        return this.f127551d;
    }

    /* renamed from: g */
    public int m134814g() {
        return this.f127548a;
    }

    /* renamed from: h */
    public AbstractC33177g m134815h() {
        return this.f127549b;
    }

    /* renamed from: i */
    public boolean m134816i(C33176f c33176f) {
        int i11 = this.f127551d + (C33174d.f127539i[this.f127548a][c33176f.f127548a] >> 16);
        int i12 = this.f127550c;
        int i13 = c33176f.f127550c;
        if (i12 < i13) {
            i11 += c33176f.f127552e - this.f127552e;
        } else if (i12 > i13 && i13 > 0) {
            i11 += 10;
        }
        return i11 <= c33176f.f127551d;
    }

    /* renamed from: j */
    public C33176f m134817j(int i11, int i12) {
        int i13 = this.f127551d;
        AbstractC33177g abstractC33177gM134820a = this.f127549b;
        int i14 = this.f127548a;
        if (i11 != i14) {
            int i15 = C33174d.f127539i[i14][i11];
            int i16 = 65535 & i15;
            int i17 = i15 >> 16;
            abstractC33177gM134820a = abstractC33177gM134820a.m134820a(i16, i17);
            i13 += i17;
        }
        int i18 = i11 == 2 ? 4 : 5;
        return new C33176f(abstractC33177gM134820a.m134820a(i12, i18), i11, 0, i13 + i18);
    }

    /* renamed from: k */
    public C33176f m134818k(int i11, int i12) {
        AbstractC33177g abstractC33177g = this.f127549b;
        int i13 = this.f127548a;
        int i14 = i13 == 2 ? 4 : 5;
        return new C33176f(abstractC33177g.m134820a(C33174d.f127541k[i13][i11], i14).m134820a(i12, 5), this.f127548a, 0, this.f127551d + i14 + 5);
    }

    /* renamed from: l */
    public C33701a m134819l(byte[] bArr) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC33177g abstractC33177gM134822d = m134811d(bArr.length).f127549b; abstractC33177gM134822d != null; abstractC33177gM134822d = abstractC33177gM134822d.m134822d()) {
            arrayList.add(abstractC33177gM134822d);
        }
        C33701a c33701a = new C33701a();
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((AbstractC33177g) arrayList.get(size)).mo134786c(c33701a, bArr);
        }
        return c33701a;
    }

    public String toString() {
        return String.format("%s bits=%d bytes=%d", C33174d.f127533c[this.f127548a], Integer.valueOf(this.f127551d), Integer.valueOf(this.f127550c));
    }

    public C33176f(AbstractC33177g abstractC33177g, int i11, int i12, int i13) {
        this.f127549b = abstractC33177g;
        this.f127548a = i11;
        this.f127550c = i12;
        this.f127551d = i13;
        this.f127552e = m134808c(i12);
    }
}
