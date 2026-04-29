package com.chaoxing.libspeechrecognizer;

import io.noties.markwon.ext.latex.C34207e;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.libspeechrecognizer.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8187k {

    /* renamed from: b */
    public int f26629b;

    /* renamed from: e */
    public int f26632e;

    /* renamed from: f */
    public short f26633f;

    /* renamed from: g */
    public short f26634g;

    /* renamed from: h */
    public int f26635h;

    /* renamed from: i */
    public int f26636i;

    /* renamed from: j */
    public short f26637j;

    /* renamed from: k */
    public short f26638k;

    /* renamed from: m */
    public int f26640m;

    /* renamed from: a */
    public final char[] f26628a = {'R', 'I', 'F', 'F'};

    /* renamed from: c */
    public char[] f26630c = {'W', 'A', 'V', 'E'};

    /* renamed from: d */
    public char[] f26631d = {'f', 'm', 't', C34207e.f129636e};

    /* renamed from: l */
    public char[] f26639l = {'d', 'a', 't', 'a'};

    /* renamed from: a */
    public final void m31390a(ByteArrayOutputStream byteArrayOutputStream, char[] cArr) {
        for (char c11 : cArr) {
            byteArrayOutputStream.write(c11);
        }
    }

    /* renamed from: b */
    public final void m31391b(ByteArrayOutputStream byteArrayOutputStream, int i11) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i11 << 24) >> 24), (byte) ((i11 << 16) >> 24), (byte) ((i11 << 8) >> 24), (byte) (i11 >> 24)});
    }

    /* renamed from: c */
    public final void m31392c(ByteArrayOutputStream byteArrayOutputStream, int i11) throws IOException {
        byteArrayOutputStream.write(new byte[]{(byte) ((i11 << 24) >> 24), (byte) ((i11 << 16) >> 24)});
    }

    /* renamed from: d */
    public byte[] m31393d() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m31390a(byteArrayOutputStream, this.f26628a);
        m31391b(byteArrayOutputStream, this.f26629b);
        m31390a(byteArrayOutputStream, this.f26630c);
        m31390a(byteArrayOutputStream, this.f26631d);
        m31391b(byteArrayOutputStream, this.f26632e);
        m31392c(byteArrayOutputStream, this.f26633f);
        m31392c(byteArrayOutputStream, this.f26634g);
        m31391b(byteArrayOutputStream, this.f26635h);
        m31391b(byteArrayOutputStream, this.f26636i);
        m31392c(byteArrayOutputStream, this.f26637j);
        m31392c(byteArrayOutputStream, this.f26638k);
        m31390a(byteArrayOutputStream, this.f26639l);
        m31391b(byteArrayOutputStream, this.f26640m);
        byteArrayOutputStream.flush();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.close();
        return byteArray;
    }
}
