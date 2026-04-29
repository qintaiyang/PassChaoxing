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
public final class C3908q2 extends JSONWriter {

    /* renamed from: o */
    public final JSONWriter f7948o;

    /* renamed from: p */
    public int f7949p;

    /* renamed from: q */
    public int f7950q;

    public C3908q2(JSONWriter jSONWriter) {
        super(jSONWriter.f7694a, jSONWriter.f7695b);
        this.f7948o = jSONWriter;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: A1 */
    public void mo10220A1(int i11, int i12, int i13) {
        this.f7948o.mo10220A1(i11, i12, i13);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: B1 */
    public void mo10222B1(int i11, int i12, int i13) {
        this.f7948o.mo10222B1(i11, i12, i13);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: C1 */
    public void mo10224C1(BigDecimal bigDecimal) {
        this.f7948o.mo10224C1(bigDecimal);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: D */
    public byte[] mo10225D(Charset charset) {
        return this.f7948o.mo10225D(charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: E1 */
    public void mo10229E1(double d11) {
        this.f7948o.mo10229E1(d11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: I1 */
    public void mo10237I1(float f11) {
        this.f7948o.mo10237I1(f11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: K1 */
    public void mo10240K1(byte[] bArr) {
        this.f7948o.mo10240K1(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: N1 */
    public void mo10243N1(short[] sArr) {
        this.f7948o.mo10243N1(sArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: O1 */
    public void mo10244O1(int i11) {
        this.f7948o.mo10244O1(i11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Q1 */
    public void mo10246Q1(long j11) {
        this.f7948o.mo10246Q1(j11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: T1 */
    public void mo10249T1(LocalDate localDate) {
        this.f7948o.mo10249T1(localDate);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: U1 */
    public void mo10250U1(LocalDateTime localDateTime) {
        this.f7948o.mo10250U1(localDateTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: V1 */
    public void mo10251V1(LocalTime localTime) {
        this.f7948o.mo10251V1(localTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: Z1 */
    public void mo10258Z1(String str) {
        JSONWriter jSONWriter = this.f7948o;
        if (jSONWriter.f7698e) {
            jSONWriter.f7698e = false;
        } else {
            mo10327w1();
        }
        this.f7948o.mo10305p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: a2 */
    public void mo10261a2(Object obj) {
        JSONWriter jSONWriter = this.f7948o;
        if (jSONWriter.f7698e) {
            jSONWriter.f7698e = false;
        } else {
            mo10327w1();
        }
        this.f7948o.mo10291l1(obj);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: b2 */
    public void mo10264b2(byte[] bArr) {
        JSONWriter jSONWriter = this.f7948o;
        if (jSONWriter.f7698e) {
            jSONWriter.f7698e = false;
        } else {
            mo10327w1();
        }
        this.f7948o.mo10292l2(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: c2 */
    public void mo10267c2(byte[] bArr, int i11, int i12) {
        this.f7948o.mo10267c2(bArr, i11, i12);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: d1 */
    public void mo10268d1() {
        this.f7699f++;
        mo10288k1('[');
        this.f7949p++;
        mo10288k1('\n');
        for (int i11 = 0; i11 < this.f7949p; i11++) {
            mo10288k1('\t');
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: e2 */
    public void mo10271e2(char[] cArr) {
        JSONWriter jSONWriter = this.f7948o;
        if (jSONWriter.f7698e) {
            jSONWriter.f7698e = false;
        } else {
            mo10327w1();
        }
        this.f7948o.mo10295m2(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: f2 */
    public void mo10274f2(char[] cArr, int i11, int i12) {
        this.f7948o.mo10274f2(cArr, i11, i12);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: g1 */
    public void mo10276g1() {
        this.f7699f++;
        this.f7948o.f7698e = true;
        this.f7698e = true;
        mo10288k1('{');
        this.f7949p++;
        mo10288k1('\n');
        for (int i11 = 0; i11 < this.f7949p; i11++) {
            mo10288k1('\t');
        }
        this.f7950q = this.f7948o.f7700g;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: h */
    public void mo10278h() {
        this.f7699f++;
        this.f7949p--;
        mo10288k1('\n');
        for (int i11 = 0; i11 < this.f7949p; i11++) {
            mo10288k1('\t');
        }
        mo10288k1(']');
        this.f7948o.f7698e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: i */
    public void mo10281i() {
        this.f7699f--;
        this.f7949p--;
        mo10288k1('\n');
        for (int i11 = 0; i11 < this.f7949p; i11++) {
            mo10288k1('\t');
        }
        mo10288k1('}');
        this.f7948o.f7698e = false;
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j */
    public int mo10285j(OutputStream outputStream) throws IOException {
        return this.f7948o.mo10285j(outputStream);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: j2 */
    public void mo10287j2(char c11) {
        this.f7948o.mo10287j2(c11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k1 */
    public void mo10288k1(char c11) {
        this.f7948o.mo10288k1(c11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: k2 */
    public void mo10289k2(String str) {
        this.f7948o.mo10289k2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: l2 */
    public void mo10292l2(byte[] bArr) {
        this.f7948o.mo10292l2(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: m2 */
    public void mo10295m2(char[] cArr) {
        this.f7948o.mo10295m2(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n1 */
    public void mo10297n1(byte[] bArr) {
        this.f7948o.mo10297n1(bArr);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: n2 */
    public void mo10298n2(String str) {
        this.f7948o.mo10298n2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p */
    public int mo10302p(OutputStream outputStream, Charset charset) throws IOException {
        return this.f7948o.mo10302p(outputStream, charset);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p1 */
    public void mo10304p1(BigInteger bigInteger, long j11) {
        this.f7948o.mo10304p1(bigInteger, j11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: p2 */
    public void mo10305p2(String str) {
        this.f7948o.mo10305p2(str);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: q */
    public void mo10306q(Writer writer) throws IOException {
        this.f7948o.mo10306q(writer);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: r2 */
    public void mo10312r2(char[] cArr, int i11, int i12, boolean z11) {
        this.f7948o.mo10312r2(cArr, i11, i12, z11);
    }

    public String toString() {
        return this.f7948o.toString();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u1 */
    public void mo10320u1(char c11) {
        this.f7948o.mo10320u1(c11);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: u2 */
    public void mo10321u2(int i11, int i12, int i13) {
        this.f7948o.mo10321u2(i11, i12, i13);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v */
    public byte[] mo10322v() {
        return this.f7948o.mo10322v();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: v1 */
    public void mo10324v1() {
        this.f7948o.mo10324v1();
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: w1 */
    public void mo10327w1() {
        mo10288k1(',');
        mo10288k1('\n');
        for (int i11 = 0; i11 < this.f7949p; i11++) {
            mo10288k1('\t');
        }
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x1 */
    public void mo10330x1(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f7948o.mo10330x1(i11, i12, i13, i14, i15, i16);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: x2 */
    public void mo10331x2(UUID uuid) {
        this.f7948o.mo10331x2(uuid);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y1 */
    public void mo10333y1(int i11, int i12, int i13, int i14, int i15, int i16) {
        this.f7948o.mo10333y1(i11, i12, i13, i14, i15, i16);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: y2 */
    public void mo10334y2(ZonedDateTime zonedDateTime) {
        this.f7948o.mo10334y2(zonedDateTime);
    }

    @Override // com.alibaba.fastjson2.JSONWriter
    /* renamed from: z1 */
    public void mo10336z1(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18, boolean z11) {
        this.f7948o.mo10336z1(i11, i12, i13, i14, i15, i16, i17, i18, z11);
    }
}
