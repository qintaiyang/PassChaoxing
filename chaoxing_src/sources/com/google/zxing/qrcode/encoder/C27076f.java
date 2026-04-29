package com.google.zxing.qrcode.encoder;

import com.google.zxing.qrcode.decoder.C27061g;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.zxing.qrcode.encoder.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C27076f {

    /* renamed from: f */
    public static final int f101962f = 8;

    /* renamed from: a */
    public Mode f101963a;

    /* renamed from: b */
    public ErrorCorrectionLevel f101964b;

    /* renamed from: c */
    public C27061g f101965c;

    /* renamed from: d */
    public int f101966d = -1;

    /* renamed from: e */
    public C27072b f101967e;

    /* renamed from: f */
    public static boolean m109049f(int i11) {
        return i11 >= 0 && i11 < 8;
    }

    /* renamed from: a */
    public ErrorCorrectionLevel m109050a() {
        return this.f101964b;
    }

    /* renamed from: b */
    public int m109051b() {
        return this.f101966d;
    }

    /* renamed from: c */
    public C27072b m109052c() {
        return this.f101967e;
    }

    /* renamed from: d */
    public Mode m109053d() {
        return this.f101963a;
    }

    /* renamed from: e */
    public C27061g m109054e() {
        return this.f101965c;
    }

    /* renamed from: g */
    public void m109055g(ErrorCorrectionLevel errorCorrectionLevel) {
        this.f101964b = errorCorrectionLevel;
    }

    /* renamed from: h */
    public void m109056h(int i11) {
        this.f101966d = i11;
    }

    /* renamed from: i */
    public void m109057i(C27072b c27072b) {
        this.f101967e = c27072b;
    }

    /* renamed from: j */
    public void m109058j(Mode mode) {
        this.f101963a = mode;
    }

    /* renamed from: k */
    public void m109059k(C27061g c27061g) {
        this.f101965c = c27061g;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(200);
        sb2.append("<<\n");
        sb2.append(" mode: ");
        sb2.append(this.f101963a);
        sb2.append("\n ecLevel: ");
        sb2.append(this.f101964b);
        sb2.append("\n version: ");
        sb2.append(this.f101965c);
        sb2.append("\n maskPattern: ");
        sb2.append(this.f101966d);
        if (this.f101967e == null) {
            sb2.append("\n matrix: null\n");
        } else {
            sb2.append("\n matrix:\n");
            sb2.append(this.f101967e);
        }
        sb2.append(">>\n");
        return sb2.toString();
    }
}
