package p732l3;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: l3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C37313d {

    /* renamed from: e */
    public static final String f137839e = "GifHeaderParser";

    /* renamed from: f */
    public static final int f137840f = 255;

    /* renamed from: g */
    public static final int f137841g = 44;

    /* renamed from: h */
    public static final int f137842h = 33;

    /* renamed from: i */
    public static final int f137843i = 59;

    /* renamed from: j */
    public static final int f137844j = 249;

    /* renamed from: k */
    public static final int f137845k = 255;

    /* renamed from: l */
    public static final int f137846l = 254;

    /* renamed from: m */
    public static final int f137847m = 1;

    /* renamed from: n */
    public static final int f137848n = 28;

    /* renamed from: o */
    public static final int f137849o = 2;

    /* renamed from: p */
    public static final int f137850p = 1;

    /* renamed from: q */
    public static final int f137851q = 128;

    /* renamed from: r */
    public static final int f137852r = 64;

    /* renamed from: s */
    public static final int f137853s = 7;

    /* renamed from: t */
    public static final int f137854t = 128;

    /* renamed from: u */
    public static final int f137855u = 7;

    /* renamed from: v */
    public static final int f137856v = 2;

    /* renamed from: w */
    public static final int f137857w = 10;

    /* renamed from: x */
    public static final int f137858x = 256;

    /* renamed from: b */
    public ByteBuffer f137860b;

    /* renamed from: c */
    public C37312c f137861c;

    /* renamed from: a */
    public final byte[] f137859a = new byte[256];

    /* renamed from: d */
    public int f137862d = 0;

    /* renamed from: a */
    public void m153535a() {
        this.f137860b = null;
        this.f137861c = null;
    }

    /* renamed from: j */
    public final void m153544j(int i11) {
        boolean z11 = false;
        while (!z11 && !m153536b() && this.f137861c.f137828c <= i11) {
            int iM153539e = m153539e();
            if (iM153539e == 33) {
                int iM153539e2 = m153539e();
                if (iM153539e2 == 1) {
                    m153553s();
                } else if (iM153539e2 == 249) {
                    this.f137861c.f137829d = new C37311b();
                    m153545k();
                } else if (iM153539e2 == 254) {
                    m153553s();
                } else if (iM153539e2 != 255) {
                    m153553s();
                } else {
                    m153541g();
                    StringBuilder sb2 = new StringBuilder();
                    for (int i12 = 0; i12 < 11; i12++) {
                        sb2.append((char) this.f137859a[i12]);
                    }
                    if (sb2.toString().equals("NETSCAPE2.0")) {
                        m153548n();
                    } else {
                        m153553s();
                    }
                }
            } else if (iM153539e == 44) {
                C37312c c37312c = this.f137861c;
                if (c37312c.f137829d == null) {
                    c37312c.f137829d = new C37311b();
                }
                m153540f();
            } else if (iM153539e != 59) {
                this.f137861c.f137827b = 1;
            } else {
                z11 = true;
            }
        }
    }

    /* renamed from: p */
    public final void m153550p() {
        this.f137860b = null;
        Arrays.fill(this.f137859a, (byte) 0);
        this.f137861c = new C37312c();
        this.f137862d = 0;
    }

    /* renamed from: b */
    public final boolean m153536b() {
        return this.f137861c.f137827b != 0;
    }

    @NonNull
    /* renamed from: d */
    public C37312c m153538d() {
        if (this.f137860b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m153536b()) {
            return this.f137861c;
        }
        m153546l();
        if (!m153536b()) {
            m153543i();
            C37312c c37312c = this.f137861c;
            if (c37312c.f137828c < 0) {
                c37312c.f137827b = 1;
            }
        }
        return this.f137861c;
    }

    /* renamed from: e */
    public final int m153539e() {
        try {
            return this.f137860b.get() & 255;
        } catch (Exception unused) {
            this.f137861c.f137827b = 1;
            return 0;
        }
    }

    /* renamed from: f */
    public final void m153540f() {
        this.f137861c.f137829d.f137813a = m153549o();
        this.f137861c.f137829d.f137814b = m153549o();
        this.f137861c.f137829d.f137815c = m153549o();
        this.f137861c.f137829d.f137816d = m153549o();
        int iM153539e = m153539e();
        boolean z11 = (iM153539e & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM153539e & 7) + 1);
        C37311b c37311b = this.f137861c.f137829d;
        c37311b.f137817e = (iM153539e & 64) != 0;
        if (z11) {
            c37311b.f137823k = m153542h(iPow);
        } else {
            c37311b.f137823k = null;
        }
        this.f137861c.f137829d.f137822j = this.f137860b.position();
        m153554t();
        if (m153536b()) {
            return;
        }
        C37312c c37312c = this.f137861c;
        c37312c.f137828c++;
        c37312c.f137830e.add(c37312c.f137829d);
    }

    @Nullable
    /* renamed from: h */
    public final int[] m153542h(int i11) {
        byte[] bArr = new byte[i11 * 3];
        int[] iArr = null;
        try {
            this.f137860b.get(bArr);
            iArr = new int[256];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i11) {
                int i14 = bArr[i13] & 255;
                int i15 = i13 + 2;
                int i16 = bArr[i13 + 1] & 255;
                i13 += 3;
                int i17 = i12 + 1;
                iArr[i12] = (i16 << 8) | (i14 << 16) | (-16777216) | (bArr[i15] & 255);
                i12 = i17;
            }
            return iArr;
        } catch (BufferUnderflowException e11) {
            if (Log.isLoggable(f137839e, 3)) {
                Log.d(f137839e, "Format Error Reading Color Table", e11);
            }
            this.f137861c.f137827b = 1;
            return iArr;
        }
    }

    /* renamed from: l */
    public final void m153546l() {
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < 6; i11++) {
            sb2.append((char) m153539e());
        }
        if (!sb2.toString().startsWith("GIF")) {
            this.f137861c.f137827b = 1;
            return;
        }
        m153547m();
        if (!this.f137861c.f137833h || m153536b()) {
            return;
        }
        C37312c c37312c = this.f137861c;
        c37312c.f137826a = m153542h(c37312c.f137834i);
        C37312c c37312c2 = this.f137861c;
        c37312c2.f137837l = c37312c2.f137826a[c37312c2.f137835j];
    }

    /* renamed from: m */
    public final void m153547m() {
        this.f137861c.f137831f = m153549o();
        this.f137861c.f137832g = m153549o();
        int iM153539e = m153539e();
        C37312c c37312c = this.f137861c;
        c37312c.f137833h = (iM153539e & 128) != 0;
        c37312c.f137834i = (int) Math.pow(2.0d, (iM153539e & 7) + 1);
        this.f137861c.f137835j = m153539e();
        this.f137861c.f137836k = m153539e();
    }

    /* renamed from: o */
    public final int m153549o() {
        return this.f137860b.getShort();
    }

    /* renamed from: r */
    public C37313d m153552r(@Nullable byte[] bArr) {
        if (bArr != null) {
            m153551q(ByteBuffer.wrap(bArr));
            return this;
        }
        this.f137860b = null;
        this.f137861c.f137827b = 2;
        return this;
    }

    /* renamed from: c */
    public boolean m153537c() {
        m153546l();
        if (!m153536b()) {
            m153544j(2);
        }
        if (this.f137861c.f137828c > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final void m153541g() {
        int iM153539e = m153539e();
        this.f137862d = iM153539e;
        if (iM153539e > 0) {
            int i11 = 0;
            int i12 = 0;
            while (true) {
                try {
                    i12 = this.f137862d;
                    if (i11 < i12) {
                        i12 -= i11;
                        this.f137860b.get(this.f137859a, i11, i12);
                        i11 += i12;
                    } else {
                        return;
                    }
                } catch (Exception e11) {
                    if (Log.isLoggable(f137839e, 3)) {
                        Log.d(f137839e, "Error Reading Block n: " + i11 + " count: " + i12 + " blockSize: " + this.f137862d, e11);
                    }
                    this.f137861c.f137827b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    public final void m153543i() {
        m153544j(Integer.MAX_VALUE);
    }

    /* renamed from: k */
    public final void m153545k() {
        m153539e();
        int iM153539e = m153539e();
        C37311b c37311b = this.f137861c.f137829d;
        int i11 = (iM153539e & 28) >> 2;
        c37311b.f137819g = i11;
        boolean z11 = true;
        if (i11 == 0) {
            c37311b.f137819g = 1;
        }
        if ((iM153539e & 1) == 0) {
            z11 = false;
        }
        c37311b.f137818f = z11;
        int iM153549o = m153549o();
        if (iM153549o < 2) {
            iM153549o = 10;
        }
        C37311b c37311b2 = this.f137861c.f137829d;
        c37311b2.f137821i = iM153549o * 10;
        c37311b2.f137820h = m153539e();
        m153539e();
    }

    /* renamed from: n */
    public final void m153548n() {
        do {
            m153541g();
            byte[] bArr = this.f137859a;
            if (bArr[0] == 1) {
                this.f137861c.f137838m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f137862d <= 0) {
                return;
            }
        } while (!m153536b());
    }

    /* renamed from: q */
    public C37313d m153551q(@NonNull ByteBuffer byteBuffer) {
        m153550p();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f137860b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f137860b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: s */
    public final void m153553s() {
        int iM153539e;
        do {
            iM153539e = m153539e();
            this.f137860b.position(Math.min(this.f137860b.position() + iM153539e, this.f137860b.limit()));
        } while (iM153539e > 0);
    }

    /* renamed from: t */
    public final void m153554t() {
        m153539e();
        m153553s();
    }
}
