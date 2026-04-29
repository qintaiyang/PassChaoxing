package p265l3;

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
public class C6125d {

    /* renamed from: e */
    public static final String f18966e = "GifHeaderParser";

    /* renamed from: f */
    public static final int f18967f = 255;

    /* renamed from: g */
    public static final int f18968g = 44;

    /* renamed from: h */
    public static final int f18969h = 33;

    /* renamed from: i */
    public static final int f18970i = 59;

    /* renamed from: j */
    public static final int f18971j = 249;

    /* renamed from: k */
    public static final int f18972k = 255;

    /* renamed from: l */
    public static final int f18973l = 254;

    /* renamed from: m */
    public static final int f18974m = 1;

    /* renamed from: n */
    public static final int f18975n = 28;

    /* renamed from: o */
    public static final int f18976o = 2;

    /* renamed from: p */
    public static final int f18977p = 1;

    /* renamed from: q */
    public static final int f18978q = 128;

    /* renamed from: r */
    public static final int f18979r = 64;

    /* renamed from: s */
    public static final int f18980s = 7;

    /* renamed from: t */
    public static final int f18981t = 128;

    /* renamed from: u */
    public static final int f18982u = 7;

    /* renamed from: v */
    public static final int f18983v = 2;

    /* renamed from: w */
    public static final int f18984w = 10;

    /* renamed from: x */
    public static final int f18985x = 256;

    /* renamed from: b */
    public ByteBuffer f18987b;

    /* renamed from: c */
    public C6124c f18988c;

    /* renamed from: a */
    public final byte[] f18986a = new byte[256];

    /* renamed from: d */
    public int f18989d = 0;

    /* renamed from: a */
    public void m20566a() {
        this.f18987b = null;
        this.f18988c = null;
    }

    /* renamed from: j */
    public final void m20575j(int i9) {
        boolean z9 = false;
        while (!z9 && !m20567b() && this.f18988c.f18955c <= i9) {
            int iM20570e = m20570e();
            if (iM20570e == 33) {
                int iM20570e2 = m20570e();
                if (iM20570e2 == 1) {
                    m20584s();
                } else if (iM20570e2 == 249) {
                    this.f18988c.f18956d = new C6123b();
                    m20576k();
                } else if (iM20570e2 == 254) {
                    m20584s();
                } else if (iM20570e2 != 255) {
                    m20584s();
                } else {
                    m20572g();
                    StringBuilder sb = new StringBuilder();
                    for (int i10 = 0; i10 < 11; i10++) {
                        sb.append((char) this.f18986a[i10]);
                    }
                    if (sb.toString().equals("NETSCAPE2.0")) {
                        m20579n();
                    } else {
                        m20584s();
                    }
                }
            } else if (iM20570e == 44) {
                C6124c c6124c = this.f18988c;
                if (c6124c.f18956d == null) {
                    c6124c.f18956d = new C6123b();
                }
                m20571f();
            } else if (iM20570e != 59) {
                this.f18988c.f18954b = 1;
            } else {
                z9 = true;
            }
        }
    }

    /* renamed from: p */
    public final void m20581p() {
        this.f18987b = null;
        Arrays.fill(this.f18986a, (byte) 0);
        this.f18988c = new C6124c();
        this.f18989d = 0;
    }

    /* renamed from: b */
    public final boolean m20567b() {
        return this.f18988c.f18954b != 0;
    }

    @NonNull
    /* renamed from: d */
    public C6124c m20569d() {
        if (this.f18987b == null) {
            throw new IllegalStateException("You must call setData() before parseHeader()");
        }
        if (m20567b()) {
            return this.f18988c;
        }
        m20577l();
        if (!m20567b()) {
            m20574i();
            C6124c c6124c = this.f18988c;
            if (c6124c.f18955c < 0) {
                c6124c.f18954b = 1;
            }
        }
        return this.f18988c;
    }

    /* renamed from: e */
    public final int m20570e() {
        try {
            return this.f18987b.get() & 255;
        } catch (Exception unused) {
            this.f18988c.f18954b = 1;
            return 0;
        }
    }

    /* renamed from: f */
    public final void m20571f() {
        this.f18988c.f18956d.f18940a = m20580o();
        this.f18988c.f18956d.f18941b = m20580o();
        this.f18988c.f18956d.f18942c = m20580o();
        this.f18988c.f18956d.f18943d = m20580o();
        int iM20570e = m20570e();
        boolean z9 = (iM20570e & 128) != 0;
        int iPow = (int) Math.pow(2.0d, (iM20570e & 7) + 1);
        C6123b c6123b = this.f18988c.f18956d;
        c6123b.f18944e = (iM20570e & 64) != 0;
        if (z9) {
            c6123b.f18950k = m20573h(iPow);
        } else {
            c6123b.f18950k = null;
        }
        this.f18988c.f18956d.f18949j = this.f18987b.position();
        m20585t();
        if (m20567b()) {
            return;
        }
        C6124c c6124c = this.f18988c;
        c6124c.f18955c++;
        c6124c.f18957e.add(c6124c.f18956d);
    }

    @Nullable
    /* renamed from: h */
    public final int[] m20573h(int i9) {
        byte[] bArr = new byte[i9 * 3];
        int[] iArr = null;
        try {
            this.f18987b.get(bArr);
            iArr = new int[256];
            int i10 = 0;
            int i11 = 0;
            while (i10 < i9) {
                int i12 = bArr[i11] & 255;
                int i13 = i11 + 2;
                int i14 = bArr[i11 + 1] & 255;
                i11 += 3;
                int i15 = i10 + 1;
                iArr[i10] = (i14 << 8) | (i12 << 16) | (-16777216) | (bArr[i13] & 255);
                i10 = i15;
            }
            return iArr;
        } catch (BufferUnderflowException e10) {
            if (Log.isLoggable(f18966e, 3)) {
                Log.d(f18966e, "Format Error Reading Color Table", e10);
            }
            this.f18988c.f18954b = 1;
            return iArr;
        }
    }

    /* renamed from: l */
    public final void m20577l() {
        StringBuilder sb = new StringBuilder();
        for (int i9 = 0; i9 < 6; i9++) {
            sb.append((char) m20570e());
        }
        if (!sb.toString().startsWith("GIF")) {
            this.f18988c.f18954b = 1;
            return;
        }
        m20578m();
        if (!this.f18988c.f18960h || m20567b()) {
            return;
        }
        C6124c c6124c = this.f18988c;
        c6124c.f18953a = m20573h(c6124c.f18961i);
        C6124c c6124c2 = this.f18988c;
        c6124c2.f18964l = c6124c2.f18953a[c6124c2.f18962j];
    }

    /* renamed from: m */
    public final void m20578m() {
        this.f18988c.f18958f = m20580o();
        this.f18988c.f18959g = m20580o();
        int iM20570e = m20570e();
        C6124c c6124c = this.f18988c;
        c6124c.f18960h = (iM20570e & 128) != 0;
        c6124c.f18961i = (int) Math.pow(2.0d, (iM20570e & 7) + 1);
        this.f18988c.f18962j = m20570e();
        this.f18988c.f18963k = m20570e();
    }

    /* renamed from: o */
    public final int m20580o() {
        return this.f18987b.getShort();
    }

    /* renamed from: r */
    public C6125d m20583r(@Nullable byte[] bArr) {
        if (bArr != null) {
            m20582q(ByteBuffer.wrap(bArr));
            return this;
        }
        this.f18987b = null;
        this.f18988c.f18954b = 2;
        return this;
    }

    /* renamed from: c */
    public boolean m20568c() {
        m20577l();
        if (!m20567b()) {
            m20575j(2);
        }
        if (this.f18988c.f18955c > 1) {
            return true;
        }
        return false;
    }

    /* renamed from: g */
    public final void m20572g() {
        int iM20570e = m20570e();
        this.f18989d = iM20570e;
        if (iM20570e > 0) {
            int i9 = 0;
            int i10 = 0;
            while (true) {
                try {
                    i10 = this.f18989d;
                    if (i9 < i10) {
                        i10 -= i9;
                        this.f18987b.get(this.f18986a, i9, i10);
                        i9 += i10;
                    } else {
                        return;
                    }
                } catch (Exception e10) {
                    if (Log.isLoggable(f18966e, 3)) {
                        Log.d(f18966e, "Error Reading Block n: " + i9 + " count: " + i10 + " blockSize: " + this.f18989d, e10);
                    }
                    this.f18988c.f18954b = 1;
                    return;
                }
            }
        }
    }

    /* renamed from: i */
    public final void m20574i() {
        m20575j(Integer.MAX_VALUE);
    }

    /* renamed from: k */
    public final void m20576k() {
        m20570e();
        int iM20570e = m20570e();
        C6123b c6123b = this.f18988c.f18956d;
        int i9 = (iM20570e & 28) >> 2;
        c6123b.f18946g = i9;
        boolean z9 = true;
        if (i9 == 0) {
            c6123b.f18946g = 1;
        }
        if ((iM20570e & 1) == 0) {
            z9 = false;
        }
        c6123b.f18945f = z9;
        int iM20580o = m20580o();
        if (iM20580o < 2) {
            iM20580o = 10;
        }
        C6123b c6123b2 = this.f18988c.f18956d;
        c6123b2.f18948i = iM20580o * 10;
        c6123b2.f18947h = m20570e();
        m20570e();
    }

    /* renamed from: n */
    public final void m20579n() {
        do {
            m20572g();
            byte[] bArr = this.f18986a;
            if (bArr[0] == 1) {
                this.f18988c.f18965m = ((bArr[2] & 255) << 8) | (bArr[1] & 255);
            }
            if (this.f18989d <= 0) {
                return;
            }
        } while (!m20567b());
    }

    /* renamed from: q */
    public C6125d m20582q(@NonNull ByteBuffer byteBuffer) {
        m20581p();
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        this.f18987b = byteBufferAsReadOnlyBuffer;
        byteBufferAsReadOnlyBuffer.position(0);
        this.f18987b.order(ByteOrder.LITTLE_ENDIAN);
        return this;
    }

    /* renamed from: s */
    public final void m20584s() {
        int iM20570e;
        do {
            iM20570e = m20570e();
            this.f18987b.position(Math.min(this.f18987b.position() + iM20570e, this.f18987b.limit()));
        } while (iM20570e > 0);
    }

    /* renamed from: t */
    public final void m20585t() {
        m20570e();
        m20584s();
    }
}
