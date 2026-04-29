package com.xiaomi.push;

import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.C31965dp;
import com.xiaomi.push.service.C32156aj;
import com.xiaomi.push.service.C32164ar;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.er */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31994er {

    /* renamed from: a */
    int f122633a;

    /* renamed from: a */
    private C31965dp.a f122634a;

    /* renamed from: a */
    String f122635a;

    /* renamed from: a */
    private short f122636a;

    /* renamed from: b */
    private final long f122637b;

    /* renamed from: b */
    private byte[] f122638b;

    /* renamed from: b */
    private static String f122632b = C32027fx.m129781a(5) + Constants.ACCEPT_TIME_SEPARATOR_SERVER;

    /* renamed from: a */
    private static long f122630a = 0;

    /* renamed from: a */
    private static final byte[] f122631a = new byte[0];

    public C31994er() {
        this.f122636a = (short) 2;
        this.f122638b = f122631a;
        this.f122635a = null;
        this.f122637b = System.currentTimeMillis();
        this.f122634a = new C31965dp.a();
        this.f122633a = 1;
    }

    /* renamed from: a */
    public long m129565a() {
        return this.f122637b;
    }

    /* renamed from: b */
    public String m129581b() {
        return this.f122634a.m129237d();
    }

    /* renamed from: c */
    public String m129587c() {
        return this.f122634a.m129245f();
    }

    /* renamed from: d */
    public static synchronized String m129563d() {
        StringBuilder sb2;
        sb2 = new StringBuilder();
        sb2.append(f122632b);
        long j11 = f122630a;
        f122630a = 1 + j11;
        sb2.append(Long.toString(j11));
        return sb2.toString();
    }

    /* renamed from: a */
    public void m129573a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("command should not be empty");
        }
        this.f122634a.m129231c(str);
        this.f122634a.m129215a();
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f122634a.m129236d(str2);
    }

    /* renamed from: b */
    public int m129579b() {
        return this.f122634a.m129243f();
    }

    /* renamed from: c */
    public void m129588c(long j11) {
        this.f122634a.m129230c(j11);
    }

    /* renamed from: e */
    public String m129590e() {
        String strM129241e = this.f122634a.m129241e();
        if ("ID_NOT_AVAILABLE".equals(strM129241e)) {
            return null;
        }
        if (this.f122634a.m129247g()) {
            return strM129241e;
        }
        String strM129563d = m129563d();
        this.f122634a.m129240e(strM129563d);
        return strM129563d;
    }

    /* renamed from: f */
    public String m129591f() {
        return this.f122635a;
    }

    /* renamed from: g */
    public String m129592g() {
        if (!this.f122634a.m129226b()) {
            return null;
        }
        return Long.toString(this.f122634a.m129214a()) + "@" + this.f122634a.m129219a() + "/" + this.f122634a.m129225b();
    }

    public String toString() {
        return "Blob [chid=" + m129564a() + "; Id=" + C32156aj.m130824a(m129590e()) + "; cmd=" + m129566a() + "; type=" + ((int) m129568a()) + "; from=" + m129592g() + " ]";
    }

    /* renamed from: b */
    public boolean m129584b() {
        return this.f122634a.m129252l();
    }

    /* renamed from: c */
    public long m129586c() {
        return this.f122634a.m129214a();
    }

    /* renamed from: b */
    public void m129582b(long j11) {
        this.f122634a.m129223b(j11);
    }

    /* renamed from: c */
    public void m129589c(String str) throws NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        int iIndexOf = str.indexOf("@");
        try {
            long j11 = Long.parseLong(str.substring(0, iIndexOf));
            int iIndexOf2 = str.indexOf("/", iIndexOf);
            String strSubstring = str.substring(iIndexOf + 1, iIndexOf2);
            String strSubstring2 = str.substring(iIndexOf2 + 1);
            this.f122634a.m129217a(j11);
            this.f122634a.m129218a(strSubstring);
            this.f122634a.m129224b(strSubstring2);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("Blob parse user err " + e11.getMessage());
        }
    }

    /* renamed from: b */
    public long m129580b() {
        return this.f122634a.m129221b();
    }

    /* renamed from: b */
    public void m129583b(String str) {
        this.f122635a = str;
    }

    public C31994er(C31965dp.a aVar, short s11, byte[] bArr) {
        this.f122636a = (short) 2;
        this.f122638b = f122631a;
        this.f122635a = null;
        this.f122637b = System.currentTimeMillis();
        this.f122634a = aVar;
        this.f122636a = s11;
        this.f122638b = bArr;
        this.f122633a = 2;
    }

    /* renamed from: a */
    public String m129566a() {
        return this.f122634a.m129232c();
    }

    /* renamed from: a */
    public void m129569a(int i11) {
        this.f122634a.m129216a(i11);
    }

    /* renamed from: a */
    public int m129564a() {
        return this.f122634a.m129227c();
    }

    /* renamed from: a */
    public void m129572a(String str) {
        this.f122634a.m129240e(str);
    }

    /* renamed from: a */
    public void m129570a(long j11) {
        this.f122634a.m129217a(j11);
    }

    /* renamed from: a */
    public boolean m129576a() {
        return this.f122634a.m129250j();
    }

    /* renamed from: a */
    public void m129571a(long j11, String str, String str2) {
        if (j11 != 0) {
            this.f122634a.m129217a(j11);
        }
        if (!TextUtils.isEmpty(str)) {
            this.f122634a.m129218a(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        this.f122634a.m129224b(str2);
    }

    /* renamed from: c */
    public int mo129585c() {
        return this.f122634a.mo129203b() + 8 + this.f122638b.length;
    }

    /* renamed from: a */
    public void m129575a(byte[] bArr, String str) {
        if (!TextUtils.isEmpty(str)) {
            this.f122634a.m129229c(1);
            this.f122638b = C32164ar.m130878a(C32164ar.m130876a(str, m129590e()), bArr);
        } else {
            this.f122634a.m129229c(0);
            this.f122638b = bArr;
        }
    }

    /* renamed from: a */
    public byte[] m129577a() {
        return C31995es.m129593a(this, this.f122638b);
    }

    /* renamed from: a */
    public byte[] m129578a(String str) {
        if (this.f122634a.m129239e() == 1) {
            return C31995es.m129593a(this, C32164ar.m130878a(C32164ar.m130876a(str, m129590e()), this.f122638b));
        }
        if (this.f122634a.m129239e() == 0) {
            return C31995es.m129593a(this, this.f122638b);
        }
        AbstractC31818b.m128227a("unknow cipher = " + this.f122634a.m129239e());
        return C31995es.m129593a(this, this.f122638b);
    }

    @Deprecated
    /* renamed from: a */
    public static C31994er m129561a(AbstractC32018fo abstractC32018fo, String str) throws NumberFormatException {
        int i11;
        C31994er c31994er = new C31994er();
        try {
            i11 = Integer.parseInt(abstractC32018fo.m129746k());
        } catch (Exception e11) {
            AbstractC31818b.m128227a("Blob parse chid err " + e11.getMessage());
            i11 = 1;
        }
        c31994er.m129569a(i11);
        c31994er.m129572a(abstractC32018fo.m129745j());
        c31994er.m129589c(abstractC32018fo.m129750m());
        c31994er.m129583b(abstractC32018fo.m129752n());
        c31994er.m129573a("XMLMSG", (String) null);
        try {
            c31994er.m129575a(abstractC32018fo.mo129710a().getBytes("utf8"), str);
            if (TextUtils.isEmpty(str)) {
                c31994er.m129574a((short) 3);
            } else {
                c31994er.m129574a((short) 2);
                c31994er.m129573a("SECMSG", (String) null);
            }
        } catch (UnsupportedEncodingException e12) {
            AbstractC31818b.m128227a("Blob setPayload err： " + e12.getMessage());
        }
        return c31994er;
    }

    /* renamed from: a */
    public ByteBuffer mo129567a(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            byteBuffer = ByteBuffer.allocate(mo129585c());
        }
        byteBuffer.putShort(this.f122636a);
        byteBuffer.putShort((short) this.f122634a.mo129195a());
        byteBuffer.putInt(this.f122638b.length);
        int iPosition = byteBuffer.position();
        this.f122634a.m129469a(byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, this.f122634a.mo129195a());
        byteBuffer.position(iPosition + this.f122634a.mo129195a());
        byteBuffer.put(this.f122638b);
        return byteBuffer;
    }

    /* renamed from: a */
    public static C31994er m129562a(ByteBuffer byteBuffer) throws IOException {
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            short s11 = byteBufferSlice.getShort(0);
            short s12 = byteBufferSlice.getShort(2);
            int i11 = byteBufferSlice.getInt(4);
            C31965dp.a aVar = new C31965dp.a();
            aVar.m129468a(byteBufferSlice.array(), byteBufferSlice.arrayOffset() + 8, (int) s12);
            byte[] bArr = new byte[i11];
            byteBufferSlice.position(s12 + 8);
            byteBufferSlice.get(bArr, 0, i11);
            return new C31994er(aVar, s11, bArr);
        } catch (Exception e11) {
            AbstractC31818b.m128227a("read Blob err :" + e11.getMessage());
            throw new IOException("Malformed Input");
        }
    }

    /* renamed from: a */
    public short m129568a() {
        return this.f122636a;
    }

    /* renamed from: a */
    public void m129574a(short s11) {
        this.f122636a = s11;
    }
}
