package com.alibaba.fastjson2;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZonedDateTime;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.q2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3382q2 extends JSONWriter {

    /* renamed from: o */
    public final JSONWriter f6221o;

    /* renamed from: p */
    public int f6222p;

    /* renamed from: q */
    public int f6223q;

    public C3382q2(JSONWriter jSONWriter) {
        super(jSONWriter.f5967a, jSONWriter.f5968b);
        this.f6221o = jSONWriter;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo6938A1(int i9, int i10, int i11) {
        this.f6221o.mo6938A1(i9, i10, i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo6940B1(int i9, int i10, int i11) {
        this.f6221o.mo6940B1(i9, i10, i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo6942C1(BigDecimal bigDecimal) {
        this.f6221o.mo6942C1(bigDecimal);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo6943D(Charset charset) {
        return this.f6221o.mo6943D(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo6947E1(double d10) {
        this.f6221o.mo6947E1(d10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo6955I1(float f10) {
        this.f6221o.mo6955I1(f10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo6958K1(byte[] bArr) {
        this.f6221o.mo6958K1(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: N1 */
    public void mo6961N1(short[] sArr) {
        this.f6221o.mo6961N1(sArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo6962O1(int i9) {
        this.f6221o.mo6962O1(i9);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo6964Q1(long j9) {
        this.f6221o.mo6964Q1(j9);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo6967T1(LocalDate localDate) {
        this.f6221o.mo6967T1(localDate);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo6968U1(LocalDateTime localDateTime) {
        this.f6221o.mo6968U1(localDateTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo6969V1(LocalTime localTime) {
        this.f6221o.mo6969V1(localTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Z1 */
    public void mo6976Z1(String str) {
        JSONWriter jSONWriter = this.f6221o;
        if (jSONWriter.f5971e) {
            jSONWriter.f5971e = false;
        } else {
            mo7045w1();
        }
        this.f6221o.mo7023p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: a2 */
    public void mo6979a2(Object obj) {
        JSONWriter jSONWriter = this.f6221o;
        if (jSONWriter.f5971e) {
            jSONWriter.f5971e = false;
        } else {
            mo7045w1();
        }
        this.f6221o.mo7009l1(obj);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo6982b2(byte[] bArr) {
        JSONWriter jSONWriter = this.f6221o;
        if (jSONWriter.f5971e) {
            jSONWriter.f5971e = false;
        } else {
            mo7045w1();
        }
        this.f6221o.mo7010l2(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: c2 */
    public void mo6985c2(byte[] bArr, int i9, int i10) {
        this.f6221o.mo6985c2(bArr, i9, i10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo6986d1() {
        this.f5972f++;
        mo7006k1('[');
        this.f6222p++;
        mo7006k1('\n');
        for (int i9 = 0; i9 < this.f6222p; i9++) {
            mo7006k1('\t');
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo6989e2(char[] cArr) {
        JSONWriter jSONWriter = this.f6221o;
        if (jSONWriter.f5971e) {
            jSONWriter.f5971e = false;
        } else {
            mo7045w1();
        }
        this.f6221o.mo7013m2(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo6992f2(char[] cArr, int i9, int i10) {
        this.f6221o.mo6992f2(cArr, i9, i10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo6994g1() {
        this.f5972f++;
        this.f6221o.f5971e = true;
        this.f5971e = true;
        mo7006k1('{');
        this.f6222p++;
        mo7006k1('\n');
        for (int i9 = 0; i9 < this.f6222p; i9++) {
            mo7006k1('\t');
        }
        this.f6223q = this.f6221o.f5973g;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo6996h() {
        this.f5972f++;
        this.f6222p--;
        mo7006k1('\n');
        for (int i9 = 0; i9 < this.f6222p; i9++) {
            mo7006k1('\t');
        }
        mo7006k1(']');
        this.f6221o.f5971e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo6999i() {
        this.f5972f--;
        this.f6222p--;
        mo7006k1('\n');
        for (int i9 = 0; i9 < this.f6222p; i9++) {
            mo7006k1('\t');
        }
        mo7006k1('}');
        this.f6221o.f5971e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo7003j(OutputStream outputStream) throws IOException {
        return this.f6221o.mo7003j(outputStream);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo7005j2(char c10) {
        this.f6221o.mo7005j2(c10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo7006k1(char c10) {
        this.f6221o.mo7006k1(c10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo7007k2(String str) {
        this.f6221o.mo7007k2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo7010l2(byte[] bArr) {
        this.f6221o.mo7010l2(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m2 */
    public void mo7013m2(char[] cArr) {
        this.f6221o.mo7013m2(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo7015n1(byte[] bArr) {
        this.f6221o.mo7015n1(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo7016n2(String str) {
        this.f6221o.mo7016n2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo7020p(OutputStream outputStream, Charset charset) throws IOException {
        return this.f6221o.mo7020p(outputStream, charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo7022p1(BigInteger bigInteger, long j9) {
        this.f6221o.mo7022p1(bigInteger, j9);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo7023p2(String str) {
        this.f6221o.mo7023p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q */
    public void mo7024q(Writer writer) throws IOException {
        this.f6221o.mo7024q(writer);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo7030r2(char[] cArr, int i9, int i10, boolean z9) {
        this.f6221o.mo7030r2(cArr, i9, i10, z9);
    }

    public String toString() {
        return this.f6221o.toString();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo7038u1(char c10) {
        this.f6221o.mo7038u1(c10);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo7039u2(int i9, int i10, int i11) {
        this.f6221o.mo7039u2(i9, i10, i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo7040v() {
        return this.f6221o.mo7040v();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo7042v1() {
        this.f6221o.mo7042v1();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo7045w1() {
        mo7006k1(',');
        mo7006k1('\n');
        for (int i9 = 0; i9 < this.f6222p; i9++) {
            mo7006k1('\t');
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo7048x1(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f6221o.mo7048x1(i9, i10, i11, i12, i13, i14);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x2 */
    public void mo7049x2(UUID uuid) {
        this.f6221o.mo7049x2(uuid);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo7051y1(int i9, int i10, int i11, int i12, int i13, int i14) {
        this.f6221o.mo7051y1(i9, i10, i11, i12, i13, i14);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo7052y2(ZonedDateTime zonedDateTime) {
        this.f6221o.mo7052y2(zonedDateTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    public void mo7054z1(int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, boolean z9) {
        this.f6221o.mo7054z1(i9, i10, i11, i12, i13, i14, i15, i16, z9);
    }
}
