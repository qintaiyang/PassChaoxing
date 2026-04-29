package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3359l;
import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C3711b0;
import com.alibaba.fastjson2.util.C3746t;
import com.alibaba.fastjson2.util.C3747t0;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.math.BigInteger;
import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import java.util.Arrays;
import java.util.Date;
import java.util.TimeZone;
import java.util.UUID;
import p347t.C7227a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3369n1 extends JSONReader {

    /* renamed from: N */
    public final String f6192N;

    /* renamed from: O */
    public final char[] f6193O;

    /* renamed from: P */
    public final int f6194P;

    /* renamed from: Q */
    public final int f6195Q;

    /* renamed from: R */
    public final int f6196R;

    /* renamed from: S */
    public int f6197S;

    /* renamed from: T */
    public int f6198T;

    /* renamed from: U */
    public int f6199U;

    /* renamed from: V */
    public int f6200V;

    /* renamed from: W */
    public Closeable f6201W;

    /* renamed from: X */
    public int f6202X;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r11 = r10.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r11 > ' ') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (((1 << r11) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        r11 = r10.f5918c + 1;
        r10.f5918c = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r11 < r14) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        r10.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        r10.f5919d = r10.f6193O[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r10.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r11 == 65534) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        if (r11 != 65279) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        if (r10.f5919d != '/') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (r10.f5919d != '/') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        mo6847m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r10.f5919d + ", offset " + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3369n1(JSONReader.C3311b c3311b, byte[] bArr, int i9, int i10) {
        super(c3311b);
        this.f6202X = -1;
        this.f6192N = null;
        this.f6193O = new char[i10 / 2];
        int i11 = i9 + i10;
        int i12 = 0;
        int i13 = i9;
        while (i13 < i11) {
            this.f6193O[i12] = (char) (((bArr[i13] & 255) << 8) | (bArr[i13 + 1] & 255));
            i13 += 2;
            i12++;
        }
        this.f6195Q = i9;
        this.f6194P = i12;
        this.f6196R = i12;
        int i14 = this.f5918c;
        if (i14 >= i12) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = this.f6193O[i14];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i15 = this.f5918c + 1;
            this.f5918c = i15;
            if (i15 >= i10) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = this.f6193O[i15];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K0 */
    public String mo6765K0(String str) {
        int i9 = 0;
        int i10 = 1;
        int i11 = 1;
        while (true) {
            if (!(i9 < this.f5918c) || !(i9 < this.f6196R)) {
                break;
            }
            if (this.f6193O[i9] == '\n') {
                i10++;
                i11 = 1;
            }
            i9++;
            i11++;
        }
        StringBuilder sb = new StringBuilder();
        if (str != null && !str.isEmpty()) {
            sb.append(str);
            sb.append(", ");
        }
        sb.append("offset ");
        sb.append(this.f5918c);
        sb.append(", character ");
        sb.append(this.f5919d);
        sb.append(", line ");
        sb.append(i10);
        sb.append(", column ");
        sb.append(i11);
        sb.append(", fastjson-version ");
        sb.append("2.0.19");
        sb.append(i10 <= 1 ? ' ' : '\n');
        char[] cArr = this.f6193O;
        int i12 = this.f6195Q;
        int i13 = this.f6194P;
        if (i13 >= 65535) {
            i13 = 65535;
        }
        sb.append(cArr, i12, i13);
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:301:0x06a5, code lost:
    
        if (r15 != 'Z') goto L285;
     */
    /* JADX WARN: Code restructure failed: missing block: B:329:0x071a, code lost:
    
        if (r0 != 'Z') goto L315;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:17:0x0081. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:132:0x045f A[PHI: r15
  0x045f: PHI (r15v6 char) = (r15v5 char), (r15v5 char), (r15v83 char) binds: [B:113:0x040c, B:114:0x040e, B:120:0x041b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0461 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:161:0x04c8 A[PHI: r15
  0x04c8: PHI (r15v7 char) = (r15v6 char), (r15v6 char), (r15v75 char) binds: [B:132:0x045f, B:133:0x0461, B:139:0x046e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x04ca A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:190:0x0532 A[PHI: r15
  0x0532: PHI (r15v8 char) = (r15v7 char), (r15v7 char), (r15v64 char) binds: [B:161:0x04c8, B:162:0x04ca, B:168:0x04d7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0534 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x059c A[PHI: r15
  0x059c: PHI (r15v9 char) = (r15v8 char), (r15v8 char), (r15v53 char) binds: [B:190:0x0532, B:191:0x0534, B:197:0x0541] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x059e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0604 A[PHI: r15
  0x0604: PHI (r15v10 char) = (r15v9 char), (r15v9 char), (r15v42 char) binds: [B:219:0x059c, B:220:0x059e, B:226:0x05ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0606 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:277:0x066c A[PHI: r15
  0x066c: PHI (r15v11 char) = (r15v10 char), (r15v10 char), (r15v31 char) binds: [B:248:0x0604, B:249:0x0606, B:255:0x0613] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x066e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:284:0x067b  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x0729  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x072e  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0730  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ZonedDateTime mo6839k3(int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        char c28;
        char c29;
        char c30;
        char c31;
        char c32;
        boolean z9;
        int i10;
        char c33;
        char c34;
        char c35;
        char[] cArr;
        char c36;
        int i11;
        char c37;
        char c38;
        char c39;
        char c40;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        C3369n1 c3369n1;
        ZoneId zoneIdM7929a;
        char c48 = this.f5919d;
        if (c48 != '\"' && c48 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i9 < 19) {
            return null;
        }
        char[] cArr2 = this.f6193O;
        int i12 = this.f5918c;
        char c49 = cArr2[i12];
        char c50 = cArr2[i12 + 1];
        char c51 = cArr2[i12 + 2];
        char c52 = cArr2[i12 + 3];
        char c53 = cArr2[i12 + 4];
        char c54 = cArr2[i12 + 5];
        char c55 = cArr2[i12 + 6];
        char c56 = cArr2[i12 + 7];
        char c57 = cArr2[i12 + 8];
        char c58 = cArr2[i12 + 9];
        char c59 = cArr2[i12 + 10];
        char c60 = cArr2[i12 + 11];
        char c61 = cArr2[i12 + 12];
        char c62 = cArr2[i12 + 13];
        char c63 = cArr2[i12 + 14];
        char c64 = cArr2[i12 + 15];
        char c65 = cArr2[i12 + 16];
        char c66 = cArr2[i12 + 17];
        char c67 = cArr2[i12 + 18];
        char c68 = i9 == 19 ? ' ' : cArr2[i12 + 19];
        char c69 = '0';
        switch (i9) {
            case 19:
            case 20:
                c10 = c49;
                c11 = c50;
                c12 = c51;
                c13 = c52;
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = 0;
                c26 = '0';
                c27 = 0;
                break;
            case 21:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c11 = c50;
                c12 = c51;
                c13 = c52;
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 22:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c18 = cArr2[i12 + 21];
                c11 = c50;
                c12 = c51;
                c13 = c52;
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 23:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c18 = cArr2[i12 + 21];
                c11 = c50;
                c19 = cArr2[i12 + 22];
                c12 = c51;
                c13 = c52;
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 24:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c18 = cArr2[i12 + 21];
                c11 = c50;
                c19 = cArr2[i12 + 22];
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 25:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c18 = cArr2[i12 + 21];
                c11 = c50;
                c19 = cArr2[i12 + 22];
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c21 = cArr2[i12 + 24];
                c14 = c54;
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 26:
                c25 = cArr2[i12 + 20];
                c10 = c49;
                c18 = cArr2[i12 + 21];
                c11 = c50;
                c19 = cArr2[i12 + 22];
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c21 = cArr2[i12 + 24];
                c14 = c54;
                c22 = cArr2[i12 + 25];
                c15 = c55;
                c16 = c57;
                c17 = c58;
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 27:
                c25 = cArr2[i12 + 20];
                char c70 = cArr2[i12 + 21];
                c10 = c49;
                c18 = c70;
                c11 = c50;
                c19 = cArr2[i12 + 22];
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c21 = cArr2[i12 + 24];
                c14 = c54;
                c22 = cArr2[i12 + 25];
                c15 = c55;
                c23 = cArr2[i12 + 26];
                c16 = c57;
                c17 = c58;
                c24 = '0';
                c26 = '0';
                c27 = 0;
                break;
            case 28:
                c25 = cArr2[i12 + 20];
                char c71 = cArr2[i12 + 21];
                char c72 = cArr2[i12 + 22];
                c10 = c49;
                c18 = c71;
                c11 = c50;
                c19 = c72;
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c21 = cArr2[i12 + 24];
                c14 = c54;
                c22 = cArr2[i12 + 25];
                c15 = c55;
                c23 = cArr2[i12 + 26];
                c16 = c57;
                c24 = cArr2[i12 + 27];
                c17 = c58;
                c26 = '0';
                c27 = 0;
                break;
            case 29:
                c25 = cArr2[i12 + 20];
                char c73 = cArr2[i12 + 21];
                char c74 = cArr2[i12 + 22];
                c10 = c49;
                c18 = c73;
                c11 = c50;
                c19 = c74;
                c12 = c51;
                c20 = cArr2[i12 + 23];
                c13 = c52;
                c21 = cArr2[i12 + 24];
                c14 = c54;
                c22 = cArr2[i12 + 25];
                c15 = c55;
                c23 = cArr2[i12 + 26];
                c16 = c57;
                c24 = cArr2[i12 + 27];
                c26 = cArr2[i12 + 28];
                c27 = 0;
                c17 = c58;
                break;
            default:
                c25 = cArr2[i12 + 20];
                char c75 = cArr2[i12 + 21];
                char c76 = cArr2[i12 + 22];
                char c77 = cArr2[i12 + 23];
                char c78 = cArr2[i12 + 24];
                char c79 = cArr2[i12 + 25];
                char c80 = cArr2[i12 + 26];
                char c81 = cArr2[i12 + 27];
                char c82 = cArr2[i12 + 28];
                c10 = c49;
                c18 = c75;
                c11 = c50;
                c19 = c76;
                c12 = c51;
                c20 = c77;
                c13 = c52;
                c21 = c78;
                c14 = c54;
                c22 = c79;
                c15 = c55;
                c23 = c80;
                c16 = c57;
                c24 = c81;
                c27 = cArr2[i12 + 29];
                c26 = c82;
                c17 = c58;
                break;
        }
        if (c53 == '-' && c56 == '-' && ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && (c68 == '[' || c68 == 'Z' || c68 == '+' || c68 == '-' || c68 == ' '))) {
            c43 = c60;
            c44 = c63;
            c34 = c67;
            cArr = cArr2;
            i11 = i12;
            c38 = c10;
            c39 = c11;
            c45 = c12;
            z9 = false;
            c31 = 'Z';
            c33 = '0';
            c35 = '0';
            c36 = '0';
            c37 = '0';
            c40 = '0';
            c41 = '0';
            c42 = '0';
            c47 = '0';
            c46 = c66;
            i10 = 19;
        } else if (c53 == '-' && c56 == '-' && ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 21 || c18 == '[' || c18 == '+' || c18 == '-' || c18 == 'Z'))) {
            z9 = c18 == '|';
            c43 = c60;
            c44 = c63;
            c34 = c67;
            cArr = cArr2;
            i11 = i12;
            c69 = c25;
            c38 = c10;
            c39 = c11;
            c45 = c12;
            c31 = 'Z';
            c33 = '0';
            c35 = '0';
            c36 = '0';
            c37 = '0';
            c40 = '0';
            c41 = '0';
            c42 = '0';
            c47 = '0';
            c46 = c66;
            i10 = 21;
        } else {
            char c83 = '-';
            if (c53 == '-' && c56 == '-') {
                if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 22 || c19 == '[' || c19 == '+' || c19 == '-' || c19 == 'Z')) {
                    z9 = c19 == '|';
                    c33 = c18;
                    c34 = c67;
                    c43 = c60;
                    c44 = c63;
                    cArr = cArr2;
                    i11 = i12;
                    c69 = c25;
                    c38 = c10;
                    c39 = c11;
                    c45 = c12;
                    c31 = 'Z';
                    c35 = '0';
                    c36 = '0';
                    c37 = '0';
                    c40 = '0';
                    c41 = '0';
                    c42 = '0';
                    c47 = '0';
                    c46 = c66;
                    i10 = 22;
                } else {
                    c83 = '-';
                    if (c53 == c83) {
                        if (c53 == c83) {
                        }
                    }
                }
            } else if (c53 == c83 || c56 != c83) {
                if (c53 == c83 && c56 == c83) {
                    if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 23 || c20 == '[' || c20 == '|' || c20 == '+' || c20 == '-' || c20 == 'Z')) {
                        z9 = c20 == '|';
                        c33 = c18;
                        c34 = c67;
                        c35 = c19;
                        cArr = cArr2;
                        c43 = c60;
                        c44 = c63;
                        i11 = i12;
                        c69 = c25;
                        c38 = c10;
                        c39 = c11;
                        c45 = c12;
                        c31 = 'Z';
                        c36 = '0';
                        c37 = '0';
                        c40 = '0';
                        c41 = '0';
                        c42 = '0';
                        c47 = '0';
                        c46 = c66;
                        i10 = 23;
                    } else {
                        c83 = '-';
                        if (c53 == c83) {
                            if (c53 == c83) {
                            }
                        }
                    }
                } else if (c53 == c83 && c56 == c83) {
                    if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 24 || c21 == '[' || c21 == '|' || c21 == '+' || c21 == '-' || c21 == 'Z')) {
                        z9 = c21 == '|';
                        c33 = c18;
                        c34 = c67;
                        c35 = c19;
                        cArr = cArr2;
                        c36 = c20;
                        i11 = i12;
                        c43 = c60;
                        c44 = c63;
                        c69 = c25;
                        c38 = c10;
                        c39 = c11;
                        c45 = c12;
                        c31 = 'Z';
                        c37 = '0';
                        c40 = '0';
                        c41 = '0';
                        c42 = '0';
                        c47 = '0';
                        c46 = c66;
                        i10 = 24;
                    } else {
                        c83 = '-';
                        if (c53 == c83) {
                            if (c53 == c83) {
                            }
                        }
                    }
                } else if (c53 == c83 && c56 == c83) {
                    if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 25 || c22 == '[' || c22 == '|' || c22 == '+' || c22 == '-' || c22 == 'Z')) {
                        z9 = c22 == '|';
                        c33 = c18;
                        c34 = c67;
                        c35 = c19;
                        cArr = cArr2;
                        c36 = c20;
                        i11 = i12;
                        c37 = c21;
                        c43 = c60;
                        c44 = c63;
                        c69 = c25;
                        c38 = c10;
                        c39 = c11;
                        c45 = c12;
                        c31 = 'Z';
                        c40 = '0';
                        c41 = '0';
                        c42 = '0';
                        c47 = '0';
                        c46 = c66;
                        i10 = 25;
                    } else {
                        c83 = '-';
                        if (c53 == c83) {
                            if (c53 != c83) {
                            }
                        }
                    }
                } else if (c53 == c83 && c56 == c83) {
                    if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 26 || c23 == '[' || c23 == '|' || c23 == '+' || c23 == '-' || c23 == 'Z')) {
                        z9 = c23 == '|';
                        c33 = c18;
                        c34 = c67;
                        c35 = c19;
                        cArr = cArr2;
                        c36 = c20;
                        i11 = i12;
                        c37 = c21;
                        c43 = c60;
                        c44 = c63;
                        c69 = c25;
                        c38 = c10;
                        c39 = c11;
                        c31 = 'Z';
                        c41 = '0';
                        c42 = '0';
                        c46 = c66;
                        c40 = c22;
                        c45 = c12;
                        i10 = 26;
                        c47 = '0';
                    } else {
                        c83 = '-';
                        if (c53 != c83) {
                            if (c53 == c83) {
                            }
                        }
                    }
                } else {
                    if (c53 != c83 || c56 != c83) {
                        if (c53 == c83 && c56 == c83 && ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.')) {
                            if (i9 != 28) {
                                c28 = c26;
                                c29 = c66;
                                if (c28 != '[') {
                                    if (c28 != '|') {
                                        if (c28 != '+') {
                                            if (c28 != '-') {
                                            }
                                        }
                                    }
                                }
                            } else {
                                c28 = c26;
                                c29 = c66;
                            }
                            z9 = c28 == '|';
                            c33 = c18;
                            c34 = c67;
                            c35 = c19;
                            cArr = cArr2;
                            c36 = c20;
                            i11 = i12;
                            c37 = c21;
                            c69 = c25;
                            c38 = c10;
                            c39 = c11;
                            c31 = 'Z';
                            i10 = 28;
                            c40 = c22;
                            c41 = c23;
                            c42 = c24;
                            c43 = c60;
                            c44 = c63;
                            c45 = c12;
                            c46 = c29;
                            c47 = '0';
                        } else {
                            c28 = c26;
                            c29 = c66;
                        }
                        if (c53 == '-' && c56 == '-' && ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.')) {
                            if (i9 == 29) {
                                c30 = c27;
                                if (c30 != '[') {
                                    c32 = '|';
                                    if (c30 == '|' || c30 == '+') {
                                        c31 = 'Z';
                                    } else {
                                        c31 = 'Z';
                                        if (c30 != '-') {
                                        }
                                    }
                                }
                                z9 = c30 == c32;
                                i10 = 29;
                                c33 = c18;
                                c34 = c67;
                                c35 = c19;
                                cArr = cArr2;
                                c36 = c20;
                                i11 = i12;
                                c37 = c21;
                                c69 = c25;
                                c38 = c10;
                                c39 = c11;
                                c40 = c22;
                                c41 = c23;
                                c42 = c24;
                                c43 = c60;
                                c44 = c63;
                                c45 = c12;
                                c46 = c29;
                                c47 = c28;
                            } else {
                                c30 = c27;
                            }
                            c31 = 'Z';
                            c32 = '|';
                            if (c30 == c32) {
                            }
                            i10 = 29;
                            c33 = c18;
                            c34 = c67;
                            c35 = c19;
                            cArr = cArr2;
                            c36 = c20;
                            i11 = i12;
                            c37 = c21;
                            c69 = c25;
                            c38 = c10;
                            c39 = c11;
                            c40 = c22;
                            c41 = c23;
                            c42 = c24;
                            c43 = c60;
                            c44 = c63;
                            c45 = c12;
                            c46 = c29;
                            c47 = c28;
                        }
                        return null;
                    }
                    if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == ':' && c68 == '.' && (i9 == 27 || c24 == '[' || c24 == '|' || c24 == '+' || c24 == '-' || c24 == 'Z')) {
                        z9 = c24 == '|';
                        c33 = c18;
                        c34 = c67;
                        c35 = c19;
                        cArr = cArr2;
                        c36 = c20;
                        i11 = i12;
                        c37 = c21;
                        c43 = c60;
                        c44 = c63;
                        c69 = c25;
                        c38 = c10;
                        c39 = c11;
                        c31 = 'Z';
                        c42 = '0';
                        c46 = c66;
                        c40 = c22;
                        c41 = c23;
                        c45 = c12;
                        i10 = 27;
                        c47 = '0';
                    } else {
                        c83 = '-';
                        if (c53 == c83) {
                            c28 = c26;
                            c29 = c66;
                            if (c53 == '-') {
                                if (i9 == 29) {
                                }
                                c31 = 'Z';
                                c32 = '|';
                                if (c30 == c32) {
                                }
                                i10 = 29;
                                c33 = c18;
                                c34 = c67;
                                c35 = c19;
                                cArr = cArr2;
                                c36 = c20;
                                i11 = i12;
                                c37 = c21;
                                c69 = c25;
                                c38 = c10;
                                c39 = c11;
                                c40 = c22;
                                c41 = c23;
                                c42 = c24;
                                c43 = c60;
                                c44 = c63;
                                c45 = c12;
                                c46 = c29;
                                c47 = c28;
                            }
                            return null;
                        }
                    }
                }
            } else if ((c59 == ' ' || c59 == 'T') && c62 == ':' && c65 == 'Z' && c66 == '[' && i9 == 22 && c18 == ']') {
                c43 = c60;
                c44 = c63;
                cArr = cArr2;
                i11 = i12;
                c38 = c10;
                c39 = c11;
                c45 = c12;
                z9 = true;
                c31 = 'Z';
                i10 = 17;
                c34 = '0';
                c46 = '0';
                c33 = '0';
                c35 = '0';
                c36 = '0';
                c37 = '0';
                c40 = '0';
                c41 = '0';
                c42 = '0';
                c47 = '0';
            } else {
                c83 = '-';
                if (c53 == c83) {
                    if (c53 == c83) {
                    }
                }
            }
        }
        char c84 = cArr[i11 + i10];
        LocalDateTime localDateTimeM7930b = C3746t.m7930b(c38, c39, c45, c13, c14, c15, c16, c17, c43, c61, c44, c64, c46, c34, c69, c33, c35, c36, c37, c40, c41, c42, c47);
        if (z9) {
            c3369n1 = this;
            zoneIdM7929a = TimeZone.getTimeZone(new String(c3369n1.f6193O, c3369n1.f5918c + i10, i9 - i10)).toZoneId();
        } else {
            c3369n1 = this;
            if (c84 == c31) {
                zoneIdM7929a = ZoneOffset.UTC;
            } else {
                zoneIdM7929a = C3746t.m7929a((c84 == '+' || c84 == '-') ? new String(c3369n1.f6193O, c3369n1.f5918c + i10, i9 - i10) : c84 == ' ' ? new String(c3369n1.f6193O, c3369n1.f5918c + i10 + 1, (i9 - i10) - 1) : i10 < i9 ? new String(c3369n1.f6193O, c3369n1.f5918c + i10 + 1, (i9 - i10) - 2) : null, c3369n1.f5916a.f5948l);
            }
        }
        ZonedDateTime zonedDateTimeOfLocal = ZonedDateTime.ofLocal(localDateTimeM7930b, zoneIdM7929a, null);
        c3369n1.f5918c += i9 + 1;
        c3369n1.mo6824g1();
        boolean z10 = c3369n1.f5919d == ',';
        c3369n1.f5920e = z10;
        if (z10) {
            c3369n1.mo6824g1();
        }
        return zonedDateTimeOfLocal;
    }

    /* renamed from: y3 */
    private void m7356y3() {
        char[] cArr;
        String str;
        char c10 = this.f5919d;
        int i9 = this.f5918c;
        this.f5922g = false;
        int i10 = i9;
        int i11 = 0;
        while (true) {
            cArr = this.f6193O;
            char c11 = cArr[i10];
            if (c11 == '\\') {
                this.f5922g = true;
                int i12 = i10 + 1;
                char c12 = cArr[i12];
                if (c12 == 'u') {
                    i12 = i10 + 5;
                } else if (c12 == 'x') {
                    i12 = i10 + 3;
                }
                i10 = i12 + 1;
            } else if (c11 == c10) {
                break;
            } else {
                i10++;
            }
            i11++;
        }
        if (this.f5922g) {
            char[] cArr2 = new char[i11];
            int i13 = 0;
            while (true) {
                char[] cArr3 = this.f6193O;
                char cM6732i0 = cArr3[i9];
                if (cM6732i0 == '\\') {
                    int i14 = i9 + 1;
                    char c13 = cArr3[i14];
                    if (c13 == '\"' || c13 == '\\') {
                        i9 = i14;
                        cM6732i0 = c13;
                    } else if (c13 == 'u') {
                        char c14 = cArr3[i9 + 2];
                        char c15 = cArr3[i9 + 3];
                        char c16 = cArr3[i9 + 4];
                        i9 += 5;
                        cM6732i0 = JSONReader.m6732i0(c14, c15, c16, cArr3[i9]);
                    } else if (c13 != 'x') {
                        cM6732i0 = JSONReader.m6729c0(c13);
                        i9 = i14;
                    } else {
                        char c17 = cArr3[i9 + 2];
                        i9 += 3;
                        cM6732i0 = JSONReader.m6730f0(c17, cArr3[i9]);
                    }
                } else if (cM6732i0 == '\"') {
                    break;
                }
                cArr2[i13] = cM6732i0;
                i9++;
                i13++;
            }
            str = new String(cArr2);
            i10 = i9;
        } else {
            int i15 = this.f5918c;
            str = new String(cArr, i15, i10 - i15);
        }
        int i16 = i10 + 1;
        char c18 = i16 == this.f6196R ? (char) 26 : this.f6193O[i16];
        while (c18 <= ' ' && ((1 << c18) & JSONReader.f5910M) != 0) {
            i16++;
            c18 = this.f6193O[i16];
        }
        boolean z9 = c18 == ',';
        this.f5920e = z9;
        if (z9) {
            char[] cArr4 = this.f6193O;
            this.f5918c = i16 + 2;
            this.f5919d = cArr4[i16 + 1];
            while (true) {
                char c19 = this.f5919d;
                if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i17 = this.f5918c;
                if (i17 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr5 = this.f6193O;
                    this.f5918c = i17 + 1;
                    this.f5919d = cArr5[i17];
                }
            }
        } else {
            this.f5918c = i16 + 1;
            this.f5919d = c18;
        }
        this.f5933r = str;
    }

    /* renamed from: z3 */
    private void m7357z3() {
        char c10;
        char c11 = this.f5919d;
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        this.f5918c = i9 + 1;
        this.f5919d = cArr[i9];
        while (true) {
            char c12 = this.f5919d;
            if (c12 != '\\') {
                if (c12 != c11) {
                    int i10 = this.f5918c;
                    if (i10 >= this.f6196R) {
                        this.f5919d = (char) 26;
                        break;
                    } else {
                        char[] cArr2 = this.f6193O;
                        this.f5918c = i10 + 1;
                        this.f5919d = cArr2[i10];
                    }
                } else {
                    int i11 = this.f5918c;
                    if (i11 < this.f6196R) {
                        char[] cArr3 = this.f6193O;
                        this.f5918c = i11 + 1;
                        this.f5919d = cArr3[i11];
                    } else {
                        this.f5919d = (char) 26;
                    }
                }
            } else {
                int i12 = this.f5918c;
                if (i12 >= this.f6196R) {
                    throw new JSONException(mo6765K0("illegal string, end"));
                }
                char[] cArr4 = this.f6193O;
                int i13 = i12 + 1;
                this.f5918c = i13;
                char c13 = cArr4[i12];
                this.f5919d = c13;
                if (c13 == '\\' || c13 == '\"') {
                    this.f5918c = i12 + 2;
                    this.f5919d = cArr4[i13];
                } else if (c13 == 'u') {
                    this.f5918c = i12 + 6;
                    this.f5919d = cArr4[i12 + 5];
                } else {
                    this.f5919d = JSONReader.m6729c0(c13);
                }
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            char[] cArr5 = this.f6193O;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = cArr5[i14];
        }
        boolean z9 = c10 == ',';
        this.f5920e = z9;
        if (z9) {
            int i15 = this.f5918c;
            if (i15 >= this.f6196R) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = this.f6193O[i15];
            while (true) {
                char c14 = this.f5919d;
                if (c14 > ' ' || ((1 << c14) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i16 = this.f5918c + 1;
                this.f5918c = i16;
                if (i16 >= this.f6196R) {
                    this.f5919d = (char) 26;
                    return;
                }
                this.f5919d = this.f6193O[i16];
            }
            this.f5918c++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo6747B2() {
        LocalDate localDate;
        char c10;
        char c11 = this.f5919d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c12 = cArr[i9];
        char c13 = cArr[i9 + 1];
        char c14 = cArr[i9 + 2];
        char c15 = cArr[i9 + 3];
        char c16 = cArr[i9 + 4];
        char c17 = cArr[i9 + 5];
        char c18 = cArr[i9 + 6];
        char c19 = cArr[i9 + 7];
        char c20 = cArr[i9 + 8];
        char c21 = cArr[i9 + 9];
        if ((c16 == '-' && c19 == '-') || (c16 == '/' && c19 == '/')) {
            c16 = c18;
            c19 = c20;
            localDate = null;
            c20 = c21;
            c10 = '0';
        } else if ((c14 == '.' && c17 == '.') || (c14 == '-' && c17 == '-')) {
            c17 = c15;
            c14 = c20;
            localDate = null;
            c15 = c21;
            c20 = c13;
            c13 = c19;
            c10 = '0';
            c19 = c12;
            c12 = c18;
        } else if (c16 == 24180 && c18 == 26376 && c21 == 26085) {
            c16 = c17;
            c10 = '0';
            c17 = '0';
            localDate = null;
        } else {
            localDate = null;
            if (c16 != 45380 || c18 != 50900 || c21 != 51068) {
                if ((c16 == 24180 && c19 == 26376 && c21 == 26085) || (c16 == 45380 && c19 == 50900 && c21 == 51068)) {
                    c16 = c18;
                    c10 = '0';
                    c19 = '0';
                }
                return localDate;
            }
            c16 = c17;
            c10 = '0';
            c17 = '0';
        }
        if (c12 >= c10 && c12 <= '9' && c13 >= c10 && c13 <= '9' && c14 >= c10 && c14 <= '9' && c15 >= c10 && c15 <= '9') {
            int i10 = ((c12 - c10) * 1000) + ((c13 - c10) * 100) + ((c14 - c10) * 10) + (c15 - c10);
            if (c17 >= c10 && c17 <= '9' && c16 >= c10 && c16 <= '9') {
                int i11 = ((c17 - c10) * 10) + (c16 - c10);
                if (c19 >= c10 && c19 <= '9' && c20 >= c10 && c20 <= '9') {
                    int i12 = ((c19 - c10) * 10) + (c20 - c10);
                    if (i10 == 0 && i11 == 0 && i12 == 0) {
                        return localDate;
                    }
                    try {
                        LocalDate localDateOf = LocalDate.of(i10, i11, i12);
                        this.f5918c += 11;
                        mo6824g1();
                        boolean z9 = this.f5919d == ',';
                        this.f5920e = z9;
                        if (z9) {
                            mo6824g1();
                        }
                        return localDateOf;
                    } catch (DateTimeException e10) {
                        throw new JSONException(m6763J0(), e10);
                    }
                }
            }
        }
        return localDate;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo6749C2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        char c19 = cArr[i9 + 8];
        char c20 = cArr[i9 + 9];
        char c21 = cArr[i9 + 10];
        if (((c15 == 24180 && c18 == 26376 && c21 == 26085) || (c15 == 45380 && c18 == 50900 && c21 == 51068)) && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i10 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9') {
                int i11 = ((c16 - '0') * 10) + (c17 - '0');
                if (c19 >= '0' && c19 <= '9' && c20 >= '0' && c20 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i10, i11, ((c19 - '0') * 10) + (c20 - '0'));
                    this.f5918c += 12;
                    mo6824g1();
                    boolean z9 = this.f5919d == ',';
                    this.f5920e = z9;
                    if (z9) {
                        mo6824g1();
                    }
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D0 */
    public String mo6751D0() {
        String str = this.f5933r;
        if (str != null) {
            return str;
        }
        int i9 = this.f6198T;
        int i10 = this.f6197S;
        int i11 = i9 - i10;
        if (!this.f5921f) {
            return new String(this.f6193O, i10, i11);
        }
        char[] cArr = new char[this.f6199U];
        int i12 = 0;
        while (true) {
            char[] cArr2 = this.f6193O;
            char cM6732i0 = cArr2[i10];
            if (cM6732i0 == '\\') {
                int i13 = i10 + 1;
                char c10 = cArr2[i13];
                if (c10 == '\"' || c10 == '\\') {
                    i10 = i13;
                    cM6732i0 = c10;
                } else if (c10 == 'u') {
                    char c11 = cArr2[i10 + 2];
                    char c12 = cArr2[i10 + 3];
                    char c13 = cArr2[i10 + 4];
                    i10 += 5;
                    cM6732i0 = JSONReader.m6732i0(c11, c12, c13, cArr2[i10]);
                } else if (c10 != 'x') {
                    cM6732i0 = JSONReader.m6729c0(c10);
                    i10 = i13;
                } else {
                    char c14 = cArr2[i10 + 2];
                    i10 += 3;
                    cM6732i0 = JSONReader.m6730f0(c14, cArr2[i10]);
                }
            } else if (cM6732i0 == '\"') {
                String str2 = new String(cArr);
                this.f5933r = str2;
                return str2;
            }
            cArr[i12] = cM6732i0;
            i10++;
            i12++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D2 */
    public LocalDate mo6752D2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        if (c15 == '-' && c17 == '-') {
            c15 = '0';
            c17 = '0';
        }
        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i10 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c15 >= '0' && c15 <= '1' && c16 >= '0' && c16 <= '9') {
                int i11 = ((c15 - '0') * 10) + (c16 - '0');
                if (c17 >= '0' && c17 <= '3' && c18 >= '0' && c18 <= '9') {
                    try {
                        LocalDate localDateOf = LocalDate.of(i10, i11, ((c17 - '0') * 10) + (c18 - '0'));
                        this.f5918c += 9;
                        mo6824g1();
                        boolean z9 = this.f5919d == ',';
                        this.f5920e = z9;
                        if (z9) {
                            mo6824g1();
                        }
                        return localDateOf;
                    } catch (DateTimeException e10) {
                        throw new JSONException(m6763J0(), e10);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E0 */
    public final int mo6753E0() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("date only support string input : " + this.f5919d);
        }
        int i9 = this.f5918c;
        int i10 = 0;
        while (i9 < this.f6196R && this.f6193O[i9] != c10) {
            i9++;
            i10++;
        }
        return i10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        if (r9 == '-') goto L16;
     */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00c2  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LocalDate mo6754E2() {
        int i9;
        int i10;
        boolean z9;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f6193O;
        int i11 = this.f5918c;
        char c11 = cArr[i11];
        char c12 = cArr[i11 + 1];
        char c13 = cArr[i11 + 2];
        char c14 = cArr[i11 + 3];
        char c15 = cArr[i11 + 4];
        char c16 = cArr[i11 + 5];
        char c17 = cArr[i11 + 6];
        char c18 = cArr[i11 + 7];
        char c19 = cArr[i11 + 8];
        if ((c15 != 24180 || c17 != 26376 || c19 != 26085) && (c15 != 45380 || c17 != 50900 || c19 != 51068)) {
            if (c15 != '-' || c17 != '-') {
                if (c15 == '-') {
                }
                return null;
            }
            c17 = c16;
            c16 = '0';
            if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
                i9 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
                if (c16 >= '0' && c16 <= '9' && c17 >= '0' && c17 <= '9') {
                    i10 = ((c16 - '0') * 10) + (c17 - '0');
                    if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                        try {
                            LocalDate localDateOf = LocalDate.of(i9, i10, ((c18 - '0') * 10) + (c19 - '0'));
                            this.f5918c += 10;
                            mo6824g1();
                            z9 = this.f5919d != ',';
                            this.f5920e = z9;
                            if (z9) {
                                mo6824g1();
                            }
                            return localDateOf;
                        } catch (DateTimeException e10) {
                            throw new JSONException(m6763J0(), e10);
                        }
                    }
                }
            }
            return null;
        }
        c17 = c16;
        c19 = c18;
        c16 = '0';
        c18 = '0';
        if (c11 >= '0') {
            i9 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c16 >= '0') {
                i10 = ((c16 - '0') * 10) + (c17 - '0');
                if (c18 >= '0') {
                    LocalDate localDateOf2 = LocalDate.of(i9, i10, ((c18 - '0') * 10) + (c19 - '0'));
                    this.f5918c += 10;
                    mo6824g1();
                    if (this.f5919d != ',') {
                    }
                    this.f5920e = z9;
                    if (z9) {
                    }
                    return localDateOf2;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: G2 */
    public LocalDateTime mo6758G2() {
        char c10;
        char c11;
        char c12 = this.f5919d;
        if (c12 != '\"' && c12 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c13 = cArr[i9];
        char c14 = cArr[i9 + 1];
        char c15 = cArr[i9 + 2];
        char c16 = cArr[i9 + 3];
        char c17 = cArr[i9 + 4];
        char c18 = cArr[i9 + 5];
        char c19 = cArr[i9 + 6];
        char c20 = cArr[i9 + 7];
        char c21 = cArr[i9 + 8];
        char c22 = cArr[i9 + 9];
        char c23 = cArr[i9 + 10];
        char c24 = cArr[i9 + 11];
        char c25 = cArr[i9 + 12];
        char c26 = cArr[i9 + 13];
        char c27 = cArr[i9 + 14];
        char c28 = cArr[i9 + 15];
        if (c17 == '-' && c20 == '-' && ((c23 == 'T' || c23 == ' ') && c26 == ':')) {
            c20 = c22;
            c22 = c24;
            c23 = c25;
            c24 = c27;
            c17 = c18;
            c11 = c19;
            c26 = '0';
            c25 = c28;
            c10 = '0';
        } else {
            if (c21 != 'T' || c28 != 'Z') {
                return null;
            }
            c10 = c27;
            c11 = c18;
            c21 = c19;
        }
        if (c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9') {
            return null;
        }
        int i10 = ((c13 - '0') * 1000) + ((c14 - '0') * 100) + ((c15 - '0') * 10) + (c16 - '0');
        if (c17 < '0' || c17 > '9' || c11 < '0' || c11 > '9') {
            return null;
        }
        int i11 = ((c17 - '0') * 10) + (c11 - '0');
        if (c21 < '0' || c21 > '9' || c20 < '0' || c20 > '9') {
            return null;
        }
        int i12 = ((c21 - '0') * 10) + (c20 - '0');
        if (c22 < '0' || c22 > '9' || c23 < '0' || c23 > '9') {
            return null;
        }
        int i13 = ((c22 - '0') * 10) + (c23 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            return null;
        }
        int i14 = ((c24 - '0') * 10) + (c25 - '0');
        if (c26 < '0' || c26 > '9' || c10 < '0' || c10 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c26 - '0') * 10) + (c10 - '0'));
        this.f5918c += 17;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: H2 */
    public LocalDateTime mo6760H2() {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15 = this.f5919d;
        if (c15 != '\"' && c15 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c16 = cArr[i9];
        char c17 = cArr[i9 + 1];
        char c18 = cArr[i9 + 2];
        char c19 = cArr[i9 + 3];
        char c20 = cArr[i9 + 4];
        char c21 = cArr[i9 + 5];
        char c22 = cArr[i9 + 6];
        char c23 = cArr[i9 + 7];
        char c24 = cArr[i9 + 8];
        char c25 = cArr[i9 + 9];
        char c26 = cArr[i9 + 10];
        char c27 = cArr[i9 + 11];
        char c28 = cArr[i9 + 12];
        char c29 = cArr[i9 + 13];
        char c30 = cArr[i9 + 14];
        char c31 = cArr[i9 + 15];
        char c32 = cArr[i9 + 16];
        if (c20 == '-' && c23 == '-' && ((c26 == 'T' || c26 == ' ') && c29 == ':' && c32 == 'Z')) {
            c13 = c30;
            c12 = c27;
            c29 = c31;
            c23 = c25;
            c14 = c21;
            c26 = c28;
            c10 = '0';
            c11 = '0';
        } else {
            if (c20 != '-' || c22 != '-' || ((c24 != ' ' && c24 != 'T') || c27 != ':' || c30 != ':')) {
                return null;
            }
            c10 = c32;
            c11 = c31;
            c12 = c25;
            c22 = c21;
            c13 = c28;
            c14 = '0';
            c24 = '0';
        }
        if (c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9' || c19 < '0' || c19 > '9') {
            return null;
        }
        int i10 = ((c16 - '0') * 1000) + ((c17 - '0') * 100) + ((c18 - '0') * 10) + (c19 - '0');
        if (c14 < '0' || c14 > '9' || c22 < '0' || c22 > '9') {
            return null;
        }
        int i11 = ((c14 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c23 < '0' || c23 > '9') {
            return null;
        }
        int i12 = ((c24 - '0') * 10) + (c23 - '0');
        if (c12 < '0' || c12 > '9' || c26 < '0' || c26 > '9') {
            return null;
        }
        int i13 = ((c12 - '0') * 10) + (c26 - '0');
        if (c13 < '0' || c13 > '9' || c29 < '0' || c29 > '9') {
            return null;
        }
        int i14 = ((c13 - '0') * 10) + (c29 - '0');
        if (c11 < '0' || c11 > '9' || c10 < '0' || c10 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c11 - '0') * 10) + (c10 - '0'));
        this.f5918c += 18;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: I2 */
    public LocalDateTime mo6762I2() {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14 = this.f5919d;
        if (c14 != '\"' && c14 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c15 = cArr[i9];
        char c16 = cArr[i9 + 1];
        char c17 = cArr[i9 + 2];
        char c18 = cArr[i9 + 3];
        char c19 = cArr[i9 + 4];
        char c20 = cArr[i9 + 5];
        char c21 = cArr[i9 + 6];
        char c22 = cArr[i9 + 7];
        char c23 = cArr[i9 + 8];
        char c24 = cArr[i9 + 9];
        char c25 = cArr[i9 + 10];
        char c26 = cArr[i9 + 11];
        char c27 = cArr[i9 + 12];
        char c28 = cArr[i9 + 13];
        char c29 = cArr[i9 + 14];
        char c30 = cArr[i9 + 15];
        char c31 = cArr[i9 + 16];
        char c32 = cArr[i9 + 17];
        if (c19 == '-' && c21 == '-' && ((c24 == ' ' || c24 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c30 = c29;
            c10 = c26;
            c24 = c23;
            c21 = c20;
            c13 = '0';
            c11 = '0';
        } else if (c19 == '-' && c22 == '-' && ((c24 == ' ' || c24 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c30 = c29;
            c10 = c26;
            c24 = c23;
            c11 = c20;
            c13 = '0';
            c22 = '0';
        } else if (c19 == '-' && c22 == '-' && ((c25 == ' ' || c25 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c30 = c29;
            c10 = c26;
            c22 = c23;
            c11 = c20;
            c13 = '0';
            c25 = '0';
        } else {
            if (c19 == '-' && c22 == '-' && ((c25 == ' ' || c25 == 'T') && c28 == ':' && c30 == ':')) {
                c12 = c31;
                c10 = c27;
                c30 = c29;
                c25 = c26;
                c22 = c23;
                c11 = c20;
                c28 = '0';
            } else {
                if (c19 != '-' || c22 != '-' || ((c25 != ' ' && c25 != 'T') || c28 != ':' || c31 != ':')) {
                    return null;
                }
                c10 = c27;
                c28 = c29;
                c25 = c26;
                c22 = c23;
                c11 = c20;
                c12 = '0';
            }
            c13 = '0';
        }
        if (c15 < c13 || c15 > '9' || c16 < c13 || c16 > '9' || c17 < c13 || c17 > '9' || c18 < c13 || c18 > '9') {
            return null;
        }
        int i10 = ((c15 - c13) * 1000) + ((c16 - c13) * 100) + ((c17 - c13) * 10) + (c18 - c13);
        if (c11 < c13 || c11 > '9' || c21 < c13 || c21 > '9') {
            return null;
        }
        int i11 = ((c11 - c13) * 10) + (c21 - c13);
        if (c22 < c13 || c22 > '9' || c24 < c13 || c24 > '9') {
            return null;
        }
        int i12 = ((c22 - c13) * 10) + (c24 - c13);
        if (c25 < c13 || c25 > '9' || c10 < c13 || c10 > '9') {
            return null;
        }
        int i13 = ((c25 - c13) * 10) + (c10 - c13);
        if (c28 < c13 || c28 > '9' || c30 < c13 || c30 > '9') {
            return null;
        }
        int i14 = ((c28 - c13) * 10) + (c30 - c13);
        if (c12 < c13 || c12 > '9' || c32 < c13 || c32 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c12 - c13) * 10) + (c32 - c13));
        this.f5918c += 19;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: J2 */
    public LocalDateTime mo6764J2() {
        int i9;
        int i10;
        int i11;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f6193O;
        int i12 = this.f5918c;
        char c11 = cArr[i12];
        char c12 = cArr[i12 + 1];
        char c13 = cArr[i12 + 2];
        char c14 = cArr[i12 + 3];
        char c15 = cArr[i12 + 4];
        char c16 = cArr[i12 + 5];
        char c17 = cArr[i12 + 6];
        char c18 = cArr[i12 + 7];
        char c19 = cArr[i12 + 8];
        char c20 = cArr[i12 + 9];
        char c21 = cArr[i12 + 10];
        char c22 = cArr[i12 + 11];
        char c23 = cArr[i12 + 12];
        char c24 = cArr[i12 + 13];
        char c25 = cArr[i12 + 14];
        char c26 = cArr[i12 + 15];
        char c27 = cArr[i12 + 16];
        char c28 = cArr[i12 + 17];
        char c29 = cArr[i12 + 18];
        if (!((c15 == '-' && c18 == '-' && ((c21 == ' ' || c21 == 'T') && c24 == ':' && c27 == ':')) || (c15 == '/' && c18 == '/' && ((c21 == ' ' || c21 == 'T') && c24 == ':' && c27 == ':'))) || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            return null;
        }
        int i13 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
        if (c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            return null;
        }
        int i14 = ((c16 - '0') * 10) + (c17 - '0');
        if (c19 < '0' || c19 > '9' || c20 < '0' || c20 > '9') {
            return null;
        }
        int i15 = ((c19 - '0') * 10) + (c20 - '0');
        if (c22 < '0' || c22 > '9' || c23 < '0' || c23 > '9') {
            return null;
        }
        int i16 = ((c22 - '0') * 10) + (c23 - '0');
        if (c25 < '0' || c25 > '9' || c26 < '0' || c26 > '9') {
            return null;
        }
        int i17 = ((c25 - '0') * 10) + (c26 - '0');
        if (c28 < '0' || c28 > '9' || c29 < '0' || c29 > '9') {
            return null;
        }
        int i18 = ((c28 - '0') * 10) + (c29 - '0');
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            i9 = 1970;
            i10 = 1;
            i11 = 1;
        } else {
            i9 = i13;
            i10 = i14;
            i11 = i15;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i9, i10, i11, i16, i17, i18, 0);
        this.f5918c += 20;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K2 */
    public LocalDateTime mo6766K2(int i9) {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c20;
        char c21;
        char c22;
        char c23 = this.f5919d;
        if (c23 != '\"' && c23 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i9 < 21 || i9 > 29) {
            throw new JSONException("illegal localDatetime string : " + mo6819e3());
        }
        char[] cArr = this.f6193O;
        int i10 = this.f5918c;
        char c24 = cArr[i10];
        char c25 = cArr[i10 + 1];
        char c26 = cArr[i10 + 2];
        char c27 = cArr[i10 + 3];
        char c28 = cArr[i10 + 4];
        char c29 = cArr[i10 + 5];
        char c30 = cArr[i10 + 6];
        char c31 = cArr[i10 + 7];
        char c32 = cArr[i10 + 8];
        char c33 = cArr[i10 + 9];
        char c34 = cArr[i10 + 10];
        char c35 = cArr[i10 + 11];
        char c36 = cArr[i10 + 12];
        char c37 = cArr[i10 + 13];
        char c38 = cArr[i10 + 14];
        char c39 = cArr[i10 + 15];
        char c40 = cArr[i10 + 16];
        char c41 = cArr[i10 + 17];
        char c42 = cArr[i10 + 18];
        char c43 = cArr[i10 + 19];
        char c44 = '0';
        switch (i9) {
            case 21:
                c10 = cArr[i10 + 20];
                c11 = c33;
                c12 = c36;
                c13 = c38;
                c14 = c41;
                c15 = c42;
                c16 = '0';
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                break;
            case 22:
                char c45 = cArr[i10 + 20];
                c44 = cArr[i10 + 21];
                c11 = c33;
                c12 = c36;
                c13 = c38;
                c14 = c41;
                c15 = c42;
                c10 = c45;
                c16 = '0';
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                break;
            case 23:
                c10 = cArr[i10 + 20];
                char c46 = cArr[i10 + 21];
                c16 = cArr[i10 + 22];
                c11 = c33;
                c12 = c36;
                c14 = c41;
                c13 = c38;
                c15 = c42;
                c44 = c46;
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                break;
            case 24:
                c10 = cArr[i10 + 20];
                char c47 = cArr[i10 + 21];
                char c48 = cArr[i10 + 22];
                c13 = c38;
                c15 = c42;
                c44 = c47;
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c17 = cArr[i10 + 23];
                c11 = c33;
                c12 = c36;
                c14 = c41;
                c16 = c48;
                c20 = '0';
                break;
            case 25:
                c10 = cArr[i10 + 20];
                char c49 = cArr[i10 + 21];
                char c50 = cArr[i10 + 22];
                char c51 = cArr[i10 + 23];
                c22 = cArr[i10 + 24];
                c11 = c33;
                c12 = c36;
                c13 = c38;
                c14 = c41;
                c15 = c42;
                c44 = c49;
                c16 = c50;
                c17 = c51;
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                break;
            case 26:
                c10 = cArr[i10 + 20];
                char c52 = cArr[i10 + 21];
                char c53 = cArr[i10 + 22];
                char c54 = cArr[i10 + 23];
                c22 = cArr[i10 + 24];
                c18 = cArr[i10 + 25];
                c11 = c33;
                c12 = c36;
                c13 = c38;
                c14 = c41;
                c15 = c42;
                c44 = c52;
                c16 = c53;
                c17 = c54;
                c19 = '0';
                c20 = '0';
                c21 = '0';
                break;
            case 27:
                c10 = cArr[i10 + 20];
                char c55 = cArr[i10 + 21];
                char c56 = cArr[i10 + 22];
                char c57 = cArr[i10 + 23];
                c22 = cArr[i10 + 24];
                c44 = c55;
                c18 = cArr[i10 + 25];
                c19 = cArr[i10 + 26];
                c11 = c33;
                c12 = c36;
                c13 = c38;
                c14 = c41;
                c15 = c42;
                c16 = c56;
                c17 = c57;
                c20 = '0';
                c21 = '0';
                break;
            case 28:
                c10 = cArr[i10 + 20];
                char c58 = cArr[i10 + 21];
                char c59 = cArr[i10 + 22];
                char c60 = cArr[i10 + 23];
                c22 = cArr[i10 + 24];
                char c61 = cArr[i10 + 25];
                char c62 = cArr[i10 + 26];
                c20 = cArr[i10 + 27];
                c11 = c33;
                c12 = c36;
                c14 = c41;
                c16 = c59;
                c44 = c58;
                c18 = c61;
                c19 = c62;
                c13 = c38;
                c15 = c42;
                c17 = c60;
                c21 = '0';
                break;
            default:
                c10 = cArr[i10 + 20];
                c44 = cArr[i10 + 21];
                char c63 = cArr[i10 + 22];
                char c64 = cArr[i10 + 23];
                char c65 = cArr[i10 + 24];
                char c66 = cArr[i10 + 25];
                char c67 = cArr[i10 + 26];
                char c68 = cArr[i10 + 27];
                c18 = c66;
                c22 = c65;
                c21 = cArr[i10 + 28];
                c11 = c33;
                c12 = c36;
                c14 = c41;
                c16 = c63;
                c19 = c67;
                c13 = c38;
                c15 = c42;
                c17 = c64;
                c20 = c68;
                break;
        }
        char c69 = c11;
        if (c28 != '-' || c31 != '-' || ((c34 != ' ' && c34 != 'T') || c37 != ':' || c40 != ':' || c43 != '.')) {
            return null;
        }
        LocalDateTime localDateTimeM7930b = C3746t.m7930b(c24, c25, c26, c27, c29, c30, c32, c69, c35, c12, c13, c39, c14, c15, c10, c44, c16, c17, c22, c18, c19, c20, c21);
        if (localDateTimeM7930b == null) {
            return null;
        }
        this.f5918c += i9 + 1;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return localDateTimeM7930b;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M2 */
    public LocalTime mo6770M2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        char c19 = cArr[i9 + 8];
        char c20 = cArr[i9 + 9];
        if (c13 == ':' && c16 == ':' && c19 == '.' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            int i10 = ((c11 - '0') * 10) + (c12 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    int i12 = ((c17 - '0') * 10) + (c18 - '0');
                    if (c20 >= '0' && c20 <= '9') {
                        int i13 = (c20 - '0') * 100000000;
                        this.f5918c = i9 + 11;
                        mo6824g1();
                        boolean z9 = this.f5919d == ',';
                        this.f5920e = z9;
                        if (z9) {
                            mo6824g1();
                        }
                        return LocalTime.of(i10, i11, i12, i13);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: N2 */
    public LocalTime mo6772N2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        char c19 = cArr[i9 + 8];
        char c20 = cArr[i9 + 9];
        char c21 = cArr[i9 + 10];
        if (c13 == ':' && c16 == ':' && c19 == '.' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            int i10 = ((c11 - '0') * 10) + (c12 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    int i12 = ((c17 - '0') * 10) + (c18 - '0');
                    if (c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9') {
                        int i13 = (((c20 - '0') * 100) + ((c21 - '0') * 10)) * 1000000;
                        this.f5918c = i9 + 12;
                        mo6824g1();
                        boolean z9 = this.f5919d == ',';
                        this.f5920e = z9;
                        if (z9) {
                            mo6824g1();
                        }
                        return LocalTime.of(i10, i11, i12, i13);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: O2 */
    public LocalTime mo6774O2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        char c19 = cArr[i9 + 8];
        char c20 = cArr[i9 + 9];
        char c21 = cArr[i9 + 10];
        char c22 = cArr[i9 + 11];
        if (c13 == ':' && c16 == ':' && c19 == '.' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            int i10 = ((c11 - '0') * 10) + (c12 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    int i12 = ((c17 - '0') * 10) + (c18 - '0');
                    if (c20 >= '0' && c20 <= '9' && c21 >= '0' && c21 <= '9' && c22 >= '0' && c22 <= '9') {
                        int i13 = (((c20 - '0') * 100) + ((c21 - '0') * 10) + (c22 - '0')) * 1000000;
                        this.f5918c = i9 + 13;
                        mo6824g1();
                        boolean z9 = this.f5919d == ',';
                        this.f5920e = z9;
                        if (z9) {
                            mo6824g1();
                        }
                        return LocalTime.of(i10, i11, i12, i13);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: P2 */
    public LocalTime mo6775P2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        char c19 = cArr[i9 + 8];
        char c20 = cArr[i9 + 9];
        char c21 = cArr[i9 + 10];
        char c22 = cArr[i9 + 11];
        char c23 = cArr[i9 + 12];
        char c24 = cArr[i9 + 13];
        char c25 = cArr[i9 + 14];
        char c26 = cArr[i9 + 15];
        char c27 = cArr[i9 + 16];
        char c28 = cArr[i9 + 17];
        if (c13 != ':' || c16 != ':' || c19 != '.') {
            return null;
        }
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9') {
            return null;
        }
        int i10 = ((c11 - '0') * 10) + (c12 - '0');
        if (c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9') {
            return null;
        }
        int i11 = ((c14 - '0') * 10) + (c15 - '0');
        if (c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9') {
            return null;
        }
        int i12 = ((c17 - '0') * 10) + (c18 - '0');
        if (c20 < '0' || c20 > '9' || c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9' || c23 < '0' || c23 > '9' || c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9' || c26 < '0' || c26 > '9' || c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9') {
            return null;
        }
        int i13 = ((c20 - '0') * 100000000) + ((c21 - '0') * 10000000) + ((c22 - '0') * 1000000) + ((c23 - '0') * 100000) + ((c24 - '0') * 10000) + ((c25 - '0') * 1000) + ((c26 - '0') * 100) + ((c27 - '0') * 10) + (c28 - '0');
        this.f5918c = i9 + 19;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return LocalTime.of(i10, i11, i12, i13);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Q2 */
    public LocalTime mo6777Q2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        if (c13 == ':' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            int i10 = ((c11 - '0') * 10) + (c12 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                this.f5918c = i9 + 6;
                mo6824g1();
                boolean z9 = this.f5919d == ',';
                this.f5920e = z9;
                if (z9) {
                    mo6824g1();
                }
                return LocalTime.of(i10, i11);
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R2 */
    public LocalTime mo6779R2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        char c11 = cArr[i9];
        char c12 = cArr[i9 + 1];
        char c13 = cArr[i9 + 2];
        char c14 = cArr[i9 + 3];
        char c15 = cArr[i9 + 4];
        char c16 = cArr[i9 + 5];
        char c17 = cArr[i9 + 6];
        char c18 = cArr[i9 + 7];
        if (c13 == ':' && c16 == ':' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9') {
            int i10 = ((c11 - '0') * 10) + (c12 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    int i12 = ((c17 - '0') * 10) + (c18 - '0');
                    this.f5918c = i9 + 9;
                    mo6824g1();
                    boolean z9 = this.f5919d == ',';
                    this.f5920e = z9;
                    if (z9) {
                        mo6824g1();
                    }
                    return LocalTime.of(i10, i11, i12);
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S2 */
    public long mo6781S2() {
        int i9;
        int i10;
        int i11;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("date only support string input");
        }
        int i12 = this.f5918c;
        if (i12 + 18 >= this.f6196R) {
            this.f5923h = true;
            return 0L;
        }
        char[] cArr = this.f6193O;
        char c11 = cArr[i12];
        char c12 = cArr[i12 + 1];
        char c13 = cArr[i12 + 2];
        char c14 = cArr[i12 + 3];
        char c15 = cArr[i12 + 4];
        char c16 = cArr[i12 + 5];
        char c17 = cArr[i12 + 6];
        char c18 = cArr[i12 + 7];
        char c19 = cArr[i12 + 8];
        char c20 = cArr[i12 + 9];
        char c21 = cArr[i12 + 10];
        char c22 = cArr[i12 + 11];
        char c23 = cArr[i12 + 12];
        char c24 = cArr[i12 + 13];
        char c25 = cArr[i12 + 14];
        char c26 = cArr[i12 + 15];
        char c27 = cArr[i12 + 16];
        char c28 = cArr[i12 + 17];
        char c29 = cArr[i12 + 18];
        if ((c15 != '-' || c18 != '-' || ((c21 != ' ' && c21 != 'T') || c24 != ':' || c27 != ':')) && (c15 != '/' || c18 != '/' || ((c21 != ' ' && c21 != 'T') || c24 != ':' || c27 != ':'))) {
            this.f5923h = true;
            return 0L;
        }
        if (c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i13 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
        if (c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i14 = ((c16 - '0') * 10) + (c17 - '0');
        if (c19 < '0' || c19 > '9' || c20 < '0' || c20 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i15 = ((c19 - '0') * 10) + (c20 - '0');
        if (c22 < '0' || c22 > '9' || c23 < '0' || c23 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i16 = ((c22 - '0') * 10) + (c23 - '0');
        if (c25 < '0' || c25 > '9' || c26 < '0' || c26 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i17 = ((c25 - '0') * 10) + (c26 - '0');
        if (c28 < '0' || c28 > '9' || c29 < '0' || c29 > '9') {
            this.f5923h = true;
            return 0L;
        }
        int i18 = ((c28 - '0') * 10) + (c29 - '0');
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            i9 = 1970;
            i10 = 1;
            i11 = 1;
        } else {
            i9 = i13;
            i10 = i14;
            i11 = i15;
        }
        if (cArr[i12 + 19] != c10) {
            throw new JSONException(mo6765K0("illegal date input"));
        }
        this.f5918c = i12 + 20;
        mo6824g1();
        boolean z9 = this.f5919d == ',';
        this.f5920e = z9;
        if (z9) {
            mo6824g1();
        }
        return C3746t.m7931c(this.f5916a.m6911s(), i9, i10, i11, i16, i17, i18, 0);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U2 */
    public void mo6787U2() {
        char c10;
        char[] cArr = this.f6193O;
        int i9 = this.f5918c;
        if (cArr[i9] != 'u' || cArr[i9 + 1] != 'l' || cArr[i9 + 2] != 'l') {
            throw new JSONException("json syntax error, not match null, offset " + this.f5918c);
        }
        if (i9 + 3 == this.f6196R) {
            this.f5919d = (char) 26;
        } else {
            this.f5919d = cArr[i9 + 3];
        }
        this.f5918c = i9 + 4;
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c;
            if (i10 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr2 = this.f6193O;
                this.f5918c = i10 + 1;
                this.f5919d = cArr2[i10];
            }
        }
        boolean z9 = c10 == ',';
        this.f5920e = z9;
        if (!z9) {
            return;
        }
        int i11 = this.f5918c;
        if (i11 >= this.f6196R) {
            this.f5919d = (char) 26;
        } else {
            char[] cArr3 = this.f6193O;
            this.f5918c = i11 + 1;
            this.f5919d = cArr3[i11];
        }
        while (true) {
            char c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                return;
            }
            int i12 = this.f5918c;
            if (i12 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr4 = this.f6193O;
                this.f5918c = i12 + 1;
                this.f5919d = cArr4[i12];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo6788V0() {
        int i9;
        return this.f5919d == 'n' && (i9 = this.f5918c) < this.f6196R && this.f6193O[i9] == 'u';
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date mo6790V2() {
        char c10;
        char c11;
        int i9;
        Date date;
        char c12;
        char c13;
        int i10 = this.f5918c;
        int i11 = i10 + 2;
        int i12 = this.f6196R;
        if (i11 < i12) {
            char[] cArr = this.f6193O;
            if (cArr[i10] != 'u' || cArr[i10 + 1] != 'l' || cArr[i10 + 2] != 'l') {
                if (i10 + 1 < i12) {
                    char[] cArr2 = this.f6193O;
                    if (cArr2[i10] == 'e' && cArr2[i10 + 1] == 'w') {
                        if (i10 + 3 == i12) {
                            this.f5919d = (char) 26;
                        } else {
                            this.f5919d = cArr2[i10 + 2];
                        }
                        this.f5918c = i10 + 3;
                        while (true) {
                            c10 = this.f5919d;
                            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                                break;
                            }
                            int i13 = this.f5918c;
                            if (i13 >= this.f6196R) {
                                this.f5919d = (char) 26;
                            } else {
                                char[] cArr3 = this.f6193O;
                                this.f5918c = i13 + 1;
                                this.f5919d = cArr3[i13];
                            }
                        }
                        int i14 = this.f5918c;
                        int i15 = i14 + 4;
                        int i16 = this.f6196R;
                        if (i15 < i16 && c10 == 'D') {
                            char[] cArr4 = this.f6193O;
                            if (cArr4[i14] == 'a' && cArr4[i14 + 1] == 't' && cArr4[i14 + 2] == 'e') {
                                if (i14 + 3 == i16) {
                                    this.f5919d = (char) 26;
                                } else {
                                    this.f5919d = cArr4[i14 + 3];
                                }
                                this.f5918c = i14 + 4;
                                while (true) {
                                    c11 = this.f5919d;
                                    if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                                        break;
                                    }
                                    int i17 = this.f5918c;
                                    if (i17 >= this.f6196R) {
                                        this.f5919d = (char) 26;
                                    } else {
                                        char[] cArr5 = this.f6193O;
                                        this.f5918c = i17 + 1;
                                        this.f5919d = cArr5[i17];
                                    }
                                }
                                if (c11 != '(' || (i9 = this.f5918c) >= this.f6196R) {
                                    throw new JSONException("json syntax error, not match new Date" + this.f5918c);
                                }
                                char[] cArr6 = this.f6193O;
                                this.f5918c = i9 + 1;
                                this.f5919d = cArr6[i9];
                                while (true) {
                                    char c14 = this.f5919d;
                                    if (c14 > ' ' || ((1 << c14) & JSONReader.f5910M) == 0) {
                                        break;
                                    }
                                    int i18 = this.f5918c;
                                    if (i18 >= this.f6196R) {
                                        this.f5919d = (char) 26;
                                    } else {
                                        char[] cArr7 = this.f6193O;
                                        this.f5918c = i18 + 1;
                                        this.f5919d = cArr7[i18];
                                    }
                                }
                                long jMo6890z2 = mo6890z2();
                                if (this.f5919d != ')') {
                                    throw new JSONException("json syntax error, not match new Date" + this.f5918c);
                                }
                                int i19 = this.f5918c;
                                if (i19 >= this.f6196R) {
                                    this.f5919d = (char) 26;
                                } else {
                                    char[] cArr8 = this.f6193O;
                                    this.f5918c = i19 + 1;
                                    this.f5919d = cArr8[i19];
                                }
                                date = new Date(jMo6890z2);
                            }
                        }
                        throw new JSONException("json syntax error, not match new Date" + this.f5918c);
                    }
                }
                throw new JSONException("json syntax error, not match null or new Date" + this.f5918c);
            }
            if (i10 + 3 == i12) {
                this.f5919d = (char) 26;
            } else {
                this.f5919d = cArr[i10 + 3];
            }
            this.f5918c = i10 + 4;
            date = null;
        }
        while (true) {
            c12 = this.f5919d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f5910M) == 0) {
                break;
            }
            int i20 = this.f5918c;
            if (i20 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr9 = this.f6193O;
                this.f5918c = i20 + 1;
                this.f5919d = cArr9[i20];
            }
        }
        boolean z9 = c12 == ',';
        this.f5920e = z9;
        if (z9) {
            int i21 = this.f5918c;
            if (i21 == this.f6196R) {
                c13 = 26;
            } else {
                char[] cArr10 = this.f6193O;
                this.f5918c = i21 + 1;
                c13 = cArr10[i21];
            }
            this.f5919d = c13;
            while (true) {
                char c15 = this.f5919d;
                if (c15 > ' ' || ((1 << c15) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i22 = this.f5918c;
                if (i22 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr11 = this.f6193O;
                    this.f5918c = i22 + 1;
                    this.f5919d = cArr11[i22];
                }
            }
        }
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r4 == '\"') goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0049, code lost:
    
        if (r4 != '\'') goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004b, code lost:
    
        r13 = r20.f5918c;
        r14 = r13 + 5;
        r15 = r20.f6196R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r14 < r15) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r14 = r20.f6193O;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0064, code lost:
    
        if (r14[r13 + 1] != '$') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006c, code lost:
    
        if (r14[r13 + 2] != 'r') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0074, code lost:
    
        if (r14[r13 + 3] != 'e') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007c, code lost:
    
        if (r14[r13 + 4] != 'f') goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        if (r14[r13 + 5] != r4) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0086, code lost:
    
        if ((r13 + 6) < r15) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008a, code lost:
    
        r13 = r13 + 6;
        r20.f5918c = r13;
        r20.f5919d = r14[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        r2 = r20.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r2 > ' ') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009d, code lost:
    
        r2 = r20.f5918c + 1;
        r20.f5918c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r2 < r20.f6194P) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ab, code lost:
    
        r20.f5919d = r20.f6193O[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        if (r2 != ':') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b6, code lost:
    
        r2 = r20.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bc, code lost:
    
        if ((r2 + 1) < r20.f6196R) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bf, code lost:
    
        r5 = r20.f6193O;
        r2 = r2 + 1;
        r20.f5918c = r2;
        r20.f5919d = r5[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c8, code lost:
    
        r2 = r20.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ca, code lost:
    
        if (r2 > ' ') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d1, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d3, code lost:
    
        r2 = r20.f5918c + 1;
        r20.f5918c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00da, code lost:
    
        if (r2 < r20.f6194P) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        r20.f5919d = r20.f6193O[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e8, code lost:
    
        if (r2 == r4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ea, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ee, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ef, code lost:
    
        r20.f6200V = r20.f5918c;
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f7, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f8, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fc, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        r20.f5918c = r1;
        r20.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0101, code lost:
    
        return false;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6797Y0() {
        int i9;
        if (this.f5919d != '{' || (i9 = this.f5918c) == this.f6196R) {
            return false;
        }
        this.f5919d = this.f6193O[i9];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6194P) {
                this.f5918c = i9;
                this.f5919d = '{';
                return false;
            }
            this.f5919d = this.f6193O[i10];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6799Y2() {
        int i9;
        int i10;
        boolean z9;
        char c10;
        this.f5923h = false;
        this.f5929n = 0;
        this.f5930o = 0;
        this.f5931p = 0;
        this.f5932q = 0;
        this.f5925j = false;
        this.f5927l = (short) 0;
        this.f5928m = (byte) 0;
        char c11 = this.f5919d;
        if (c11 == '\"' || c11 == '\'') {
            char[] cArr = this.f6193O;
            int i11 = this.f5918c;
            int i12 = i11 + 1;
            this.f5918c = i12;
            char c12 = cArr[i11];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i12 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i11 + 2;
                    this.f5919d = cArr[i12];
                }
                mo6837k1(',');
                this.f5923h = true;
                return;
            }
        } else {
            c11 = 0;
        }
        int i13 = this.f5918c;
        char c13 = this.f5919d;
        if (c13 == '-') {
            this.f5925j = true;
            char[] cArr2 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr2[i13];
            i9 = Integer.MIN_VALUE;
        } else {
            if (c13 == '+') {
                char[] cArr3 = this.f6193O;
                this.f5918c = i13 + 1;
                this.f5919d = cArr3[i13];
            }
            i9 = -2147483647;
        }
        this.f5926k = (byte) 1;
        boolean z10 = false;
        while (true) {
            char c14 = this.f5919d;
            if (c14 < '0' || c14 > '9') {
                break;
            }
            if (!z10) {
                int i14 = c14 - '0';
                int i15 = this.f5932q * 10;
                this.f5932q = i15;
                if (i15 < -214748364 || i15 < i9 + i14) {
                    z10 = true;
                } else {
                    int i16 = i15 - i14;
                    this.f5932q = i16;
                    if (i16 < -214748364) {
                    }
                }
            }
            int i17 = this.f5918c;
            if (i17 == this.f6196R) {
                this.f5919d = (char) 26;
                this.f5918c = i17 + 1;
                break;
            } else {
                char[] cArr4 = this.f6193O;
                this.f5918c = i17 + 1;
                this.f5919d = cArr4[i17];
            }
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            char[] cArr5 = this.f6193O;
            int i18 = this.f5918c;
            this.f5918c = i18 + 1;
            this.f5919d = cArr5[i18];
            while (true) {
                char c15 = this.f5919d;
                if (c15 < '0' || c15 > '9') {
                    break;
                }
                if (!z10) {
                    int i19 = c15 - '0';
                    int i20 = this.f5932q * 10;
                    this.f5932q = i20;
                    if (i20 < -214748364 || i20 < i9 + i19) {
                        z10 = true;
                    } else {
                        int i21 = i20 - i19;
                        this.f5932q = i21;
                        if (i21 < -214748364) {
                        }
                    }
                }
                this.f5928m = (byte) (this.f5928m + 1);
                int i22 = this.f5918c;
                if (i22 == this.f6196R) {
                    this.f5919d = (char) 26;
                    this.f5918c = i22 + 1;
                    break;
                } else {
                    char[] cArr6 = this.f6193O;
                    this.f5918c = i22 + 1;
                    this.f5919d = cArr6[i22];
                }
            }
        }
        if (z10) {
            int i23 = this.f5925j ? i13 : i13 - 1;
            if ((this.f5928m > 0 ? this.f5918c - 2 : this.f5918c - 1) - i23 > 38) {
                this.f5926k = (byte) 8;
                this.f5933r = new String(this.f6193O, i23, (this.f5918c - 1) - i23);
            } else {
                m6750D(this.f6193O, i23, this.f5918c - 1);
            }
        } else {
            this.f5932q = -this.f5932q;
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            char[] cArr7 = this.f6193O;
            int i24 = this.f5918c;
            int i25 = i24 + 1;
            this.f5918c = i25;
            char c17 = cArr7[i24];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i24 + 2;
                this.f5919d = cArr7[i25];
                i10 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i24 + 2;
                    this.f5919d = cArr7[i25];
                }
                i10 = 0;
                z9 = false;
            }
            while (true) {
                char c18 = this.f5919d;
                if (c18 < '0' || c18 > '9') {
                    break;
                }
                i10 = (i10 * 10) + (c18 - '0');
                if (i10 > 1023) {
                    throw new JSONException("too large exp value : " + i10);
                }
                int i26 = this.f5918c;
                if (i26 == this.f6196R) {
                    this.f5919d = (char) 26;
                    break;
                } else {
                    char[] cArr8 = this.f6193O;
                    this.f5918c = i26 + 1;
                    this.f5919d = cArr8[i26];
                }
            }
            if (z9) {
                i10 = -i10;
            }
            this.f5927l = (short) i10;
            this.f5926k = (byte) 2;
        }
        int i27 = this.f5918c;
        if (i27 == i13) {
            char c19 = this.f5919d;
            if (c19 == 'n') {
                char[] cArr9 = this.f6193O;
                int i28 = i27 + 1;
                this.f5918c = i28;
                if (cArr9[i27] == 'u') {
                    int i29 = i27 + 2;
                    this.f5918c = i29;
                    if (cArr9[i28] == 'l') {
                        int i30 = i27 + 3;
                        this.f5918c = i30;
                        if (cArr9[i29] == 'l') {
                            this.f5923h = true;
                            this.f5926k = (byte) 5;
                            if (i30 == this.f6196R) {
                                this.f5919d = (char) 26;
                                this.f5918c = i27 + 4;
                            } else {
                                this.f5918c = i27 + 4;
                                this.f5919d = cArr9[i30];
                            }
                        }
                    }
                }
            } else if (c19 == 't') {
                char[] cArr10 = this.f6193O;
                int i31 = i27 + 1;
                this.f5918c = i31;
                if (cArr10[i27] == 'r') {
                    int i32 = i27 + 2;
                    this.f5918c = i32;
                    if (cArr10[i31] == 'u') {
                        int i33 = i27 + 3;
                        this.f5918c = i33;
                        if (cArr10[i32] == 'e') {
                            this.f5924i = true;
                            this.f5926k = (byte) 4;
                            if (i33 == this.f6196R) {
                                this.f5919d = (char) 26;
                                this.f5918c = i27 + 4;
                            } else {
                                this.f5918c = i27 + 4;
                                this.f5919d = cArr10[i33];
                            }
                        }
                    }
                }
            } else if (c19 == 'f') {
                char[] cArr11 = this.f6193O;
                int i34 = i27 + 1;
                this.f5918c = i34;
                if (cArr11[i27] == 'a') {
                    int i35 = i27 + 2;
                    this.f5918c = i35;
                    if (cArr11[i34] == 'l') {
                        int i36 = i27 + 3;
                        this.f5918c = i36;
                        if (cArr11[i35] == 's') {
                            int i37 = i27 + 4;
                            this.f5918c = i37;
                            if (cArr11[i36] == 'e') {
                                this.f5924i = false;
                                this.f5926k = (byte) 4;
                                if (i37 == this.f6196R) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i27 + 5;
                                } else {
                                    this.f5918c = i27 + 5;
                                    this.f5919d = cArr11[i37];
                                }
                            }
                        }
                    }
                }
            } else if (c19 == '{' && c11 == 0) {
                this.f5934s = mo6802Z2();
                this.f5926k = (byte) 6;
                return;
            } else if (c19 == '[' && c11 == 0) {
                this.f5934s = mo6805a2();
                this.f5926k = (byte) 7;
                return;
            }
        }
        if (c11 != 0) {
            if (this.f5919d != c11) {
                this.f5918c--;
                this.f5919d = c11;
                m7356y3();
                this.f5926k = (byte) 3;
                return;
            }
            int i38 = this.f5918c;
            if (i38 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr12 = this.f6193O;
                this.f5918c = i38 + 1;
                this.f5919d = cArr12[i38];
            }
        }
        char c20 = this.f5919d;
        if (c20 == 'L' || c20 == 'F' || c20 == 'D' || c20 == 'B' || c20 == 'S') {
            if (c20 == 'B') {
                this.f5926k = (byte) 9;
            } else if (c20 == 'D') {
                this.f5926k = (byte) 13;
            } else if (c20 == 'F') {
                this.f5926k = JSONReader.f5907J;
            } else if (c20 == 'L') {
                this.f5926k = JSONReader.f5906I;
            } else if (c20 == 'S') {
                this.f5926k = (byte) 10;
            }
            int i39 = this.f5918c;
            if (i39 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr13 = this.f6193O;
                this.f5918c = i39 + 1;
                this.f5919d = cArr13[i39];
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i40 = this.f5918c;
            if (i40 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr14 = this.f6193O;
                this.f5918c = i40 + 1;
                this.f5919d = cArr14[i40];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (!z11) {
            return;
        }
        int i41 = this.f5918c;
        if (i41 >= this.f6196R) {
            this.f5919d = (char) 26;
            return;
        }
        char[] cArr15 = this.f6193O;
        this.f5918c = i41 + 1;
        this.f5919d = cArr15[i41];
        while (true) {
            char c21 = this.f5919d;
            if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                return;
            }
            int i42 = this.f5918c;
            if (i42 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr16 = this.f6193O;
                this.f5918c = i42 + 1;
                this.f5919d = cArr16[i42];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo6813c3() {
        char[] cArr;
        if (this.f5919d != '/') {
            throw new JSONException("illegal pattern");
        }
        int i9 = this.f5918c;
        do {
            cArr = this.f6193O;
            if (cArr[i9] == '/') {
                break;
            }
            i9++;
        } while (i9 < this.f6196R);
        int i10 = this.f5918c;
        String str = new String(cArr, i10, i9 - i10);
        int i11 = i9 + 1;
        int i12 = this.f6196R;
        if (i11 == i12) {
            this.f5918c = i12;
            this.f5919d = (char) 26;
            return str;
        }
        char c10 = this.f6193O[i11];
        while (c10 <= ' ' && ((1 << c10) & JSONReader.f5910M) != 0) {
            i11++;
            c10 = this.f6193O[i11];
        }
        boolean z9 = c10 == ',';
        this.f5920e = z9;
        if (!z9) {
            this.f5918c = i11 + 1;
            this.f5919d = c10;
            return str;
        }
        char[] cArr2 = this.f6193O;
        this.f5918c = i11 + 2;
        this.f5919d = cArr2[i11 + 1];
        while (true) {
            char c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i13 = this.f5918c;
            if (i13 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr3 = this.f6193O;
                this.f5918c = i13 + 1;
                this.f5919d = cArr3[i13];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i9 = this.f6202X;
        if (i9 != -1) {
            C3359l.m7337w(i9, this.f6193O);
        }
        Closeable closeable = this.f6201W;
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0044, code lost:
    
        if (r1 != '}') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r1 != r14.f6196R) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r11 = r14.f6193O;
        r14.f5918c = r1 + 1;
        r14.f5919d = r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r1 > ' ') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r1 < r14.f6196R) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        r11 = r14.f6193O;
        r14.f5918c = r1 + 1;
        r14.f5919d = r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r1 != ',') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        r14.f5920e = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        if (r10 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        r1 = r14.f6193O;
        r10 = r14.f5918c;
        r11 = r10 + 1;
        r14.f5918c = r11;
        r14.f5919d = r1[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        if (r11 < r14.f6196R) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        if (r1 > ' ') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009e, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r1 < r14.f6196R) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        r10 = r14.f6193O;
        r14.f5918c = r1 + 1;
        r14.f5919d = r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b4, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00cc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("illegal reference : " + r0);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: d3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6816d3() {
        int i9 = this.f6200V;
        if (i9 == this.f6196R) {
            return null;
        }
        char[] cArr = this.f6193O;
        this.f5918c = i9 + 1;
        this.f5919d = cArr[i9];
        String strMo6819e3 = mo6819e3();
        while (true) {
            char c10 = this.f5919d;
            boolean z9 = true;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6194P) {
                this.f5919d = (char) 26;
                return strMo6819e3;
            }
            this.f5919d = this.f6193O[i10];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo6819e3() {
        boolean z9;
        boolean z10;
        String str;
        char c10;
        char c11 = this.f5919d;
        if (c11 != '\"' && c11 != '\'') {
            if (c11 != '+' && c11 != '-') {
                if (c11 == '[') {
                    return m6883w3(mo6805a2());
                }
                if (c11 != 'f') {
                    if (c11 == 'n') {
                        mo6787U2();
                        return null;
                    }
                    if (c11 != 't') {
                        if (c11 == '{') {
                            return m6886x3(mo6802Z2());
                        }
                        switch (c11) {
                            case '0':
                            case '1':
                            case '2':
                            case '3':
                            case '4':
                            case '5':
                            case '6':
                            case '7':
                            case '8':
                            case '9':
                                break;
                            default:
                                throw new JSONException("TODO : " + this.f5919d);
                        }
                    }
                }
                boolean zMo6835j2 = mo6835j2();
                this.f5924i = zMo6835j2;
                return zMo6835j2 ? C7227a.f22670j : C7227a.f22671k;
            }
            mo6799Y2();
            return m6744A0().toString();
        }
        int i9 = this.f5918c;
        int i10 = ((this.f6196R - i9) & (-4)) + i9;
        int i11 = i9;
        int i12 = 0;
        char c12 = 0;
        char c13 = 0;
        char c14 = 0;
        char c15 = 0;
        while (i11 < i10) {
            char[] cArr = this.f6193O;
            char c16 = cArr[i11];
            char c17 = cArr[i11 + 1];
            char c18 = cArr[i11 + 2];
            char c19 = cArr[i11 + 3];
            if (c16 == '\\' || c17 == '\\' || c18 == '\\' || c19 == '\\') {
                c15 = c19;
                c12 = c16;
                c13 = c17;
                c14 = c18;
                break;
            }
            if (c16 == c11 || c17 == c11 || c18 == c11 || c19 == c11) {
                c15 = c19;
                c12 = c16;
                c13 = c17;
                c14 = c18;
                z9 = true;
                break;
            }
            i11 += 4;
            i12 += 4;
            c15 = c19;
            c12 = c16;
            c13 = c17;
            c14 = c18;
        }
        z9 = false;
        if (!z9) {
            z10 = false;
            while (i11 < this.f6196R) {
                char[] cArr2 = this.f6193O;
                char c20 = cArr2[i11];
                if (c20 == '\\') {
                    int i13 = i11 + 1;
                    char c21 = cArr2[i13];
                    if (c21 == 'u') {
                        i13 = i11 + 5;
                    } else if (c21 == 'x') {
                        i13 = i11 + 3;
                    }
                    i11 = i13 + 1;
                    z10 = true;
                } else if (c20 != c11) {
                    i11++;
                }
                i12++;
            }
            throw new JSONException(mo6765K0("invalid escape character EOI"));
        }
        if (c12 != c11) {
            if (c13 == c11) {
                i11++;
                i12++;
            } else if (c14 == c11) {
                i11 += 2;
                i12 += 2;
            } else if (c15 == c11) {
                i11 += 3;
                i12 += 3;
            }
        }
        z10 = false;
        if (z10) {
            char[] cArr3 = new char[i12];
            int i14 = 0;
            while (true) {
                char[] cArr4 = this.f6193O;
                char cM6732i0 = cArr4[i9];
                if (cM6732i0 == '\\') {
                    int i15 = i9 + 1;
                    char c22 = cArr4[i15];
                    if (c22 == '\"' || c22 == '\\') {
                        i9 = i15;
                        cM6732i0 = c22;
                    } else if (c22 == 'u') {
                        char c23 = cArr4[i9 + 2];
                        char c24 = cArr4[i9 + 3];
                        char c25 = cArr4[i9 + 4];
                        i9 += 5;
                        cM6732i0 = JSONReader.m6732i0(c23, c24, c25, cArr4[i9]);
                    } else if (c22 != 'x') {
                        cM6732i0 = JSONReader.m6729c0(c22);
                        i9 = i15;
                    } else {
                        char c26 = cArr4[i9 + 2];
                        i9 += 3;
                        cM6732i0 = JSONReader.m6730f0(c26, cArr4[i9]);
                    }
                } else if (cM6732i0 == c11) {
                    break;
                }
                cArr3[i14] = cM6732i0;
                i9++;
                i14++;
            }
            str = new String(cArr3);
            i11 = i9;
        } else {
            String str2 = this.f6192N;
            if (str2 == null || C3711b0.f7080a <= 8) {
                char[] cArr5 = this.f6193O;
                int i16 = this.f5918c;
                str = new String(cArr5, i16, i11 - i16);
            } else {
                str = str2.substring(this.f5918c, i11);
            }
        }
        if ((this.f5916a.f5949m & JSONReader.Feature.TrimString.mask) != 0) {
            str = str.trim();
        }
        int i17 = i11 + 1;
        int i18 = this.f6196R;
        if (i17 == i18) {
            this.f5918c = i18;
            this.f5919d = (char) 26;
            this.f5920e = false;
            return str;
        }
        char c27 = this.f6193O[i17];
        while (c27 <= ' ' && ((1 << c27) & JSONReader.f5910M) != 0) {
            i17++;
            c27 = this.f6193O[i17];
        }
        boolean z11 = c27 == ',';
        this.f5920e = z11;
        if (!z11) {
            this.f5918c = i17 + 1;
            this.f5919d = c27;
            return str;
        }
        int i19 = i17 + 1;
        this.f5918c = i19;
        if (i19 == this.f6196R) {
            c10 = 26;
        } else {
            char[] cArr6 = this.f6193O;
            this.f5918c = i17 + 2;
            c10 = cArr6[i19];
        }
        this.f5919d = c10;
        while (true) {
            char c28 = this.f5919d;
            if (c28 > ' ' || ((1 << c28) & JSONReader.f5910M) == 0) {
                break;
            }
            int i20 = this.f5918c;
            if (i20 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr7 = this.f6193O;
                this.f5918c = i20 + 1;
                this.f5919d = cArr7[i20];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo6824g1() {
        int i9 = this.f5918c;
        if (i9 >= this.f6196R) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = this.f6193O[i9];
        while (true) {
            char c10 = this.f5919d;
            if (c10 != 0 && (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0)) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6196R) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = this.f6193O[i10];
        }
        this.f5918c++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        r14.f5920e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r2 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r1 = r14.f6193O;
        r2 = r14.f5918c;
        r14.f5918c = r2 + 1;
        r14.f5919d = r1[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        if (r1 > ' ') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if (r1 < r14.f6196R) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
    
        r2 = r14.f6193O;
        r14.f5918c = r1 + 1;
        r14.f5919d = r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r1 < r14.f6196R) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        r14.f5919d = r14.f6193O[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0094, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
    
        if (r1 > ' ') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        r1 = r14.f5918c + 1;
        r14.f5918c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        if (r1 < r14.f6196R) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a8, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
    
        r14.f5919d = r14.f6193O[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        r14.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6828h1() {
        int i9;
        int i10;
        char c10 = this.f5919d;
        boolean z9 = false;
        if ((c10 == '\"' || c10 == '\'') && (i9 = this.f5918c) < (i10 = this.f6196R)) {
            char[] cArr = this.f6193O;
            if (cArr[i9] == c10) {
                int i11 = i9 + 1;
                this.f5918c = i11;
                this.f5919d = i11 == i10 ? (char) 26 : cArr[i11];
                while (true) {
                    char c11 = this.f5919d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i12 = this.f5918c + 1;
                    this.f5918c = i12;
                    if (i12 >= this.f6196R) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    this.f5919d = this.f6193O[i12];
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h3 */
    public UUID mo6830h3() {
        char c10;
        char c11;
        char c12 = this.f5919d;
        if (c12 == 'n') {
            mo6787U2();
            return null;
        }
        if (c12 != '\"' && c12 != '\'') {
            throw new JSONException(mo6765K0("syntax error, can not read uuid"));
        }
        int i9 = this.f5918c;
        int i10 = i9 + 32;
        char[] cArr = this.f6193O;
        if (i10 < cArr.length && cArr[i9 + 32] == c12) {
            long jM7957c = C3747t0.m7957c(cArr, i9);
            long jM7957c2 = C3747t0.m7957c(this.f6193O, this.f5918c + 4);
            long jM7957c3 = C3747t0.m7957c(this.f6193O, this.f5918c + 8);
            long jM7957c4 = C3747t0.m7957c(this.f6193O, this.f5918c + 12);
            long jM7957c5 = C3747t0.m7957c(this.f6193O, this.f5918c + 16);
            long jM7957c6 = C3747t0.m7957c(this.f6193O, this.f5918c + 20);
            long jM7957c7 = C3747t0.m7957c(this.f6193O, this.f5918c + 24);
            long jM7957c8 = C3747t0.m7957c(this.f6193O, this.f5918c + 28);
            if ((jM7957c | jM7957c2 | jM7957c3 | jM7957c4 | jM7957c5 | jM7957c6 | jM7957c7 | jM7957c8) >= 0) {
                int i11 = this.f5918c;
                int i12 = i11 + 33;
                this.f5918c = i12;
                if (i12 < this.f6196R) {
                    char[] cArr2 = this.f6193O;
                    this.f5918c = i11 + 34;
                    this.f5919d = cArr2[i12];
                } else {
                    this.f5919d = (char) 26;
                }
                while (true) {
                    c11 = this.f5919d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i13 = this.f5918c;
                    if (i13 >= this.f6196R) {
                        this.f5919d = (char) 26;
                    } else {
                        char[] cArr3 = this.f6193O;
                        this.f5918c = i13 + 1;
                        this.f5919d = cArr3[i13];
                    }
                }
                boolean z9 = c11 == ',';
                this.f5920e = z9;
                if (z9) {
                    mo6824g1();
                }
                return new UUID((jM7957c << 48) | (jM7957c2 << 32) | (jM7957c3 << 16) | jM7957c4, (jM7957c5 << 48) | (jM7957c6 << 32) | (jM7957c7 << 16) | jM7957c8);
            }
        } else if (i9 + 36 < cArr.length && cArr[i9 + 36] == c12) {
            char c13 = cArr[i9 + 8];
            char c14 = cArr[i9 + 13];
            char c15 = cArr[i9 + 18];
            char c16 = cArr[i9 + 23];
            if (c13 == '-' && c14 == '-' && c15 == '-' && c16 == '-') {
                long jM7957c9 = C3747t0.m7957c(cArr, i9);
                long jM7957c10 = C3747t0.m7957c(this.f6193O, this.f5918c + 4);
                long jM7957c11 = C3747t0.m7957c(this.f6193O, this.f5918c + 9);
                long jM7957c12 = C3747t0.m7957c(this.f6193O, this.f5918c + 14);
                long jM7957c13 = C3747t0.m7957c(this.f6193O, this.f5918c + 19);
                long jM7957c14 = C3747t0.m7957c(this.f6193O, this.f5918c + 24);
                long jM7957c15 = C3747t0.m7957c(this.f6193O, this.f5918c + 28);
                long jM7957c16 = C3747t0.m7957c(this.f6193O, this.f5918c + 32);
                if ((jM7957c9 | jM7957c10 | jM7957c11 | jM7957c12 | jM7957c13 | jM7957c14 | jM7957c15 | jM7957c16) >= 0) {
                    int i14 = this.f5918c;
                    int i15 = i14 + 37;
                    this.f5918c = i15;
                    if (i15 < this.f6196R) {
                        char[] cArr4 = this.f6193O;
                        this.f5918c = i14 + 38;
                        this.f5919d = cArr4[i15];
                    } else {
                        this.f5919d = (char) 26;
                    }
                    while (true) {
                        c10 = this.f5919d;
                        if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                            break;
                        }
                        int i16 = this.f5918c;
                        if (i16 >= this.f6196R) {
                            this.f5919d = (char) 26;
                        } else {
                            char[] cArr5 = this.f6193O;
                            this.f5918c = i16 + 1;
                            this.f5919d = cArr5[i16];
                        }
                    }
                    boolean z10 = c10 == ',';
                    this.f5920e = z10;
                    if (z10) {
                        mo6824g1();
                    }
                    return new UUID((jM7957c9 << 48) | (jM7957c10 << 32) | (jM7957c11 << 16) | jM7957c12, (jM7957c13 << 48) | (jM7957c14 << 32) | (jM7957c15 << 16) | jM7957c16);
                }
            }
        }
        return UUID.fromString(mo6819e3());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: i1 */
    public boolean mo6831i1() {
        if (this.f5919d != 'I') {
            return false;
        }
        int i9 = this.f5918c;
        int i10 = i9 + 6;
        int i11 = this.f6196R;
        if (i10 >= i11) {
            return false;
        }
        char[] cArr = this.f6193O;
        if (cArr[i9] != 'n' || cArr[i9 + 1] != 'f' || cArr[i9 + 2] != 'i' || cArr[i9 + 3] != 'n' || cArr[i9 + 4] != 'i' || cArr[i9 + 5] != 't' || cArr[i9 + 6] != 'y') {
            return false;
        }
        int i12 = i9 + 7;
        this.f5918c = i12;
        if (i12 >= i11) {
            this.f5919d = (char) 26;
            return true;
        }
        this.f5918c = i9 + 8;
        this.f5919d = cArr[i12];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                return true;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6196R) {
                this.f5919d = (char) 26;
                return true;
            }
            char[] cArr2 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr2[i13];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        r16 = 0;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: i3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6833i3() {
        long j9;
        long j10;
        int i9;
        char cM6732i0;
        long j11;
        long j12;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            return -1L;
        }
        this.f5921f = false;
        int i10 = this.f5918c;
        this.f6197S = i10;
        char c11 = 'x';
        if (C3359l.f6161f) {
            int i11 = 0;
            j10 = 0;
            while (true) {
                if (i10 < this.f6196R) {
                    char[] cArr = this.f6193O;
                    char cM6732i02 = cArr[i10];
                    if (cM6732i02 != c10) {
                        if (cM6732i02 == '\\') {
                            this.f5921f = true;
                            int i12 = i10 + 1;
                            j9 = 0;
                            char c12 = cArr[i12];
                            if (c12 == 'u') {
                                char c13 = cArr[i10 + 2];
                                char c14 = cArr[i10 + 3];
                                char c15 = cArr[i10 + 4];
                                i10 += 5;
                                cM6732i02 = JSONReader.m6732i0(c13, c14, c15, cArr[i10]);
                            } else if (c12 != 'x') {
                                i10 = i12;
                                cM6732i02 = JSONReader.m6729c0(c12);
                            } else {
                                char c16 = cArr[i10 + 2];
                                i10 += 3;
                                cM6732i02 = JSONReader.m6730f0(c16, cArr[i10]);
                            }
                        } else {
                            j9 = 0;
                        }
                        if (cM6732i02 <= 255 && i11 < 8 && (i11 != 0 || cM6732i02 != 0)) {
                            switch (i11) {
                                case 0:
                                    j10 = (byte) cM6732i02;
                                    continue;
                                    i10++;
                                    i11++;
                                case 1:
                                    j11 = ((byte) cM6732i02) << 8;
                                    j12 = 255;
                                    break;
                                case 2:
                                    j11 = ((byte) cM6732i02) << InterfaceC3351j.a.f6093a0;
                                    j12 = 65535;
                                    break;
                                case 3:
                                    j11 = ((byte) cM6732i02) << 24;
                                    j12 = 16777215;
                                    break;
                                case 4:
                                    j11 = ((byte) cM6732i02) << 32;
                                    j12 = 4294967295L;
                                    break;
                                case 5:
                                    j11 = ((byte) cM6732i02) << 40;
                                    j12 = 1099511627775L;
                                    break;
                                case 6:
                                    j11 = ((byte) cM6732i02) << 48;
                                    j12 = 281474976710655L;
                                    break;
                                case 7:
                                    j11 = ((byte) cM6732i02) << 56;
                                    j12 = 72057594037927935L;
                                    break;
                                default:
                                    i10++;
                                    i11++;
                            }
                            j10 = (j10 & j12) + j11;
                            i10++;
                            i11++;
                        }
                    } else if (i11 == 0) {
                        i10 = this.f6197S;
                        j10 = 0;
                    } else {
                        this.f6199U = i11;
                        this.f6198T = i10;
                        i10++;
                    }
                }
            }
            i10 = this.f6197S;
        } else {
            j9 = 0;
        }
        j10 = j9;
        if (j10 == j9) {
            j10 = -3750763034362895579L;
            int i13 = 0;
            while (true) {
                char[] cArr2 = this.f6193O;
                char c17 = cArr2[i10];
                if (c17 == '\\') {
                    this.f5921f = true;
                    int i14 = i10 + 1;
                    char c18 = cArr2[i14];
                    if (c18 == 'u') {
                        char c19 = cArr2[i10 + 2];
                        char c20 = cArr2[i10 + 3];
                        char c21 = cArr2[i10 + 4];
                        i9 = i10 + 5;
                        cM6732i0 = JSONReader.m6732i0(c19, c20, c21, cArr2[i9]);
                    } else if (c18 != c11) {
                        cM6732i0 = JSONReader.m6729c0(c18);
                        j10 = (cM6732i0 ^ j10) * 1099511628211L;
                        i10 = i14 + 1;
                    } else {
                        char c22 = cArr2[i10 + 2];
                        i9 = i10 + 3;
                        cM6732i0 = JSONReader.m6730f0(c22, cArr2[i9]);
                    }
                    i14 = i9;
                    j10 = (cM6732i0 ^ j10) * 1099511628211L;
                    i10 = i14 + 1;
                } else if (c17 == '\"') {
                    this.f6199U = i13;
                    this.f6198T = i10;
                    this.f5933r = null;
                    i10++;
                } else {
                    i10++;
                    j10 = (c17 ^ j10) * 1099511628211L;
                }
                i13++;
                c11 = 'x';
            }
        }
        char c23 = i10 == this.f6196R ? (char) 26 : this.f6193O[i10];
        while (c23 <= ' ' && ((1 << c23) & JSONReader.f5910M) != j9) {
            i10++;
            c23 = this.f6193O[i10];
        }
        boolean z9 = c23 == ',';
        this.f5920e = z9;
        if (z9) {
            i10++;
            char c24 = i10 != this.f6196R ? this.f6193O[i10] : (char) 26;
            while (c24 <= ' ' && ((1 << c24) & JSONReader.f5910M) != j9) {
                i10++;
                c24 = this.f6193O[i10];
            }
            c23 = c24;
        }
        this.f5918c = i10 + 1;
        this.f5919d = c23;
        return j10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r13.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6837k1(char c10) {
        char c11;
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i9 = this.f5918c;
            if (i9 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr = this.f6193O;
                this.f5918c = i9 + 1;
                this.f5919d = cArr[i9];
            }
        }
        if (c11 == c10) {
            this.f5920e = c10 == ',';
            int i10 = this.f5918c;
            if (i10 < this.f6196R) {
                this.f5919d = this.f6193O[i10];
                while (true) {
                    char c12 = this.f5919d;
                    if (c12 != 0 && (c12 > ' ' || ((1 << c12) & JSONReader.f5910M) == 0)) {
                        break;
                    }
                    int i11 = this.f5918c + 1;
                    this.f5918c = i11;
                    if (i11 >= this.f6196R) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    this.f5919d = this.f6193O[i11];
                }
            } else {
                this.f5919d = (char) 26;
                return true;
            }
        } else {
            return false;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l1 */
    public boolean mo6841l1(char c10, char c11, char c12) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 2) <= (i11 = this.f6196R)) {
            char[] cArr = this.f6193O;
            if (cArr[i9] == c11 && cArr[i9 + 1] == c12) {
                char c13 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c14 = cArr[i10];
                int i12 = i10;
                while (c14 <= ' ' && ((1 << c14) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6196R) {
                        break;
                    }
                    c14 = this.f6193O[i12];
                }
                c13 = c14;
                if (i12 == i10) {
                    return false;
                }
                this.f5918c = i12 + 1;
                this.f5919d = c13;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m1 */
    public boolean mo6845m1(char c10, char c11, char c12, char c13) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 3) <= (i11 = this.f6196R)) {
            char[] cArr = this.f6193O;
            if (cArr[i9] == c11 && cArr[i9 + 1] == c12 && cArr[i9 + 2] == c13) {
                char c14 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c15 = cArr[i10];
                int i12 = i10;
                while (c15 <= ' ' && ((1 << c15) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6196R) {
                        break;
                    }
                    c15 = this.f6193O[i12];
                }
                c14 = c15;
                if (i12 == i10 && c14 != '(' && c14 != ',' && c14 != ']') {
                    return false;
                }
                this.f5918c = i12 + 1;
                this.f5919d = c14;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m2 */
    public double mo6846m2() throws NumberFormatException {
        int i9;
        boolean z9;
        boolean z10;
        double d10;
        char c10;
        double dM7119d;
        this.f5923h = false;
        char c11 = this.f5919d;
        if (c11 == '\"' || c11 == '\'') {
            char[] cArr = this.f6193O;
            int i10 = this.f5918c;
            int i11 = i10 + 1;
            this.f5918c = i11;
            char c12 = cArr[i10];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i11 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i10 + 2;
                    this.f5919d = cArr[i11];
                }
                mo6837k1(',');
                this.f5923h = true;
                return 0.0d;
            }
        } else {
            c11 = 0;
        }
        int i12 = this.f5918c;
        char c13 = this.f5919d;
        if (c13 == '-') {
            this.f5925j = true;
            char[] cArr2 = this.f6193O;
            this.f5918c = i12 + 1;
            this.f5919d = cArr2[i12];
        } else if (c13 == '+') {
            char[] cArr3 = this.f6193O;
            this.f5918c = i12 + 1;
            this.f5919d = cArr3[i12];
        }
        this.f5926k = (byte) 1;
        while (true) {
            char c14 = this.f5919d;
            if (c14 < '0' || c14 > '9') {
                break;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6196R) {
                this.f5919d = (char) 26;
                this.f5918c = i13 + 1;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr4[i13];
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            char[] cArr5 = this.f6193O;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = cArr5[i14];
            while (true) {
                char c15 = this.f5919d;
                if (c15 < '0' || c15 > '9') {
                    break;
                }
                this.f5928m = (byte) (this.f5928m + 1);
                int i15 = this.f5918c;
                if (i15 == this.f6196R) {
                    this.f5919d = (char) 26;
                    this.f5918c = i15 + 1;
                    break;
                }
                char[] cArr6 = this.f6193O;
                this.f5918c = i15 + 1;
                this.f5919d = cArr6[i15];
            }
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            char[] cArr7 = this.f6193O;
            int i16 = this.f5918c;
            int i17 = i16 + 1;
            this.f5918c = i17;
            char c17 = cArr7[i16];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i16 + 2;
                this.f5919d = cArr7[i17];
                i9 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i16 + 2;
                    this.f5919d = cArr7[i17];
                }
                i9 = 0;
                z9 = false;
            }
            while (true) {
                char c18 = this.f5919d;
                if (c18 < '0' || c18 > '9') {
                    break;
                }
                i9 = (i9 * 10) + (c18 - '0');
                if (i9 > 1023) {
                    throw new JSONException("too large exp value : " + i9);
                }
                int i18 = this.f5918c;
                if (i18 == this.f6196R) {
                    this.f5919d = (char) 26;
                    this.f5918c = i18 + 1;
                    break;
                }
                char[] cArr8 = this.f6193O;
                this.f5918c = i18 + 1;
                this.f5919d = cArr8[i18];
            }
            if (z9) {
                i9 = -i9;
            }
            this.f5927l = (short) i9;
            this.f5926k = (byte) 2;
        }
        int i19 = this.f5918c;
        if (i19 != i12) {
            z10 = false;
            d10 = 0.0d;
        } else {
            char c19 = this.f5919d;
            if (c19 == 'n') {
                char[] cArr9 = this.f6193O;
                int i20 = i19 + 1;
                this.f5918c = i20;
                if (cArr9[i19] == 'u') {
                    int i21 = i19 + 2;
                    this.f5918c = i21;
                    if (cArr9[i20] == 'l') {
                        int i22 = i19 + 3;
                        this.f5918c = i22;
                        if (cArr9[i21] == 'l') {
                            this.f5923h = true;
                            if (i22 == this.f6196R) {
                                this.f5919d = (char) 26;
                                this.f5918c = i19 + 4;
                            } else {
                                this.f5918c = i19 + 4;
                                this.f5919d = cArr9[i22];
                            }
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } else {
                if (c19 == 't') {
                    char[] cArr10 = this.f6193O;
                    int i23 = i19 + 1;
                    this.f5918c = i23;
                    if (cArr10[i19] == 'r') {
                        int i24 = i19 + 2;
                        this.f5918c = i24;
                        if (cArr10[i23] == 'u') {
                            int i25 = i19 + 3;
                            this.f5918c = i25;
                            if (cArr10[i24] == 'e') {
                                if (i25 == this.f6196R) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i19 + 4;
                                } else {
                                    this.f5918c = i19 + 4;
                                    this.f5919d = cArr10[i25];
                                }
                                d10 = 1.0d;
                                z10 = true;
                            }
                        }
                    }
                } else if (c19 == 'f') {
                    char[] cArr11 = this.f6193O;
                    int i26 = i19 + 1;
                    this.f5918c = i26;
                    if (cArr11[i19] == 'a') {
                        int i27 = i19 + 2;
                        this.f5918c = i27;
                        if (cArr11[i26] == 'l') {
                            int i28 = i19 + 3;
                            this.f5918c = i28;
                            if (cArr11[i27] == 's') {
                                int i29 = i19 + 4;
                                this.f5918c = i29;
                                if (cArr11[i28] == 'e') {
                                    if (i29 == this.f6196R) {
                                        this.f5919d = (char) 26;
                                        this.f5918c = i19 + 5;
                                    } else {
                                        this.f5918c = i19 + 5;
                                        this.f5919d = cArr11[i29];
                                    }
                                    z10 = true;
                                }
                            }
                        }
                    }
                } else {
                    if (c19 == '{' && c11 == 0) {
                        if (!mo6802Z2().isEmpty()) {
                            throw new JSONException(m6763J0());
                        }
                        this.f5923h = true;
                    } else if (c19 == '[' && c11 == 0) {
                        if (!mo6805a2().isEmpty()) {
                            throw new JSONException(m6763J0());
                        }
                        this.f5923h = true;
                    }
                    z10 = true;
                }
                z10 = false;
            }
            d10 = 0.0d;
        }
        int i30 = this.f5918c;
        int i31 = i30 - i12;
        String strMo6819e3 = null;
        if (c11 != 0) {
            if (this.f5919d != c11) {
                this.f5918c = i30 - 1;
                this.f5919d = c11;
                strMo6819e3 = mo6819e3();
            }
            int i32 = this.f5918c;
            if (i32 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr12 = this.f6193O;
                this.f5918c = i32 + 1;
                this.f5919d = cArr12[i32];
            }
        }
        if (!z10) {
            if (strMo6819e3 != null) {
                try {
                    dM7119d = Double.parseDouble(strMo6819e3);
                } catch (NumberFormatException e10) {
                    throw new JSONException(m6763J0(), e10);
                }
            } else {
                dM7119d = C3319b.m7119d(this.f6193O, i12 - 1, i31);
            }
            d10 = dM7119d;
            char c20 = this.f5919d;
            if (c20 == 'L' || c20 == 'F' || c20 == 'D' || c20 == 'B' || c20 == 'S') {
                if (c20 == 'B') {
                    this.f5926k = (byte) 9;
                } else if (c20 == 'D') {
                    this.f5926k = (byte) 13;
                } else if (c20 == 'F') {
                    this.f5926k = JSONReader.f5907J;
                } else if (c20 == 'L') {
                    this.f5926k = JSONReader.f5906I;
                } else if (c20 == 'S') {
                    this.f5926k = (byte) 10;
                }
                int i33 = this.f5918c;
                if (i33 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr13 = this.f6193O;
                    this.f5918c = i33 + 1;
                    this.f5919d = cArr13[i33];
                }
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i34 = this.f5918c;
            if (i34 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr14 = this.f6193O;
                this.f5918c = i34 + 1;
                this.f5919d = cArr14[i34];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (z11) {
            int i35 = this.f5918c;
            if (i35 >= this.f6196R) {
                this.f5919d = (char) 26;
                return d10;
            }
            char[] cArr15 = this.f6193O;
            this.f5918c = i35 + 1;
            this.f5919d = cArr15[i35];
            while (true) {
                char c21 = this.f5919d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i36 = this.f5918c;
                if (i36 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr16 = this.f6193O;
                    this.f5918c = i36 + 1;
                    this.f5919d = cArr16[i36];
                }
            }
        }
        return d10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        r6.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        return;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6847m3() {
        while (this.f5919d != '\n') {
            int i9 = this.f5918c + 1;
            this.f5918c = i9;
            if (i9 >= this.f6194P) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = this.f6193O[i9];
        }
        int i10 = this.f5918c + 1;
        this.f5918c = i10;
        if (i10 >= this.f6194P) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = this.f6193O[i10];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i11 = this.f5918c + 1;
            this.f5918c = i11;
            if (i11 >= this.f6194P) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = this.f6193O[i11];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo6849n1(char c10, char c11, char c12, char c13, char c14) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 4) <= (i11 = this.f6196R)) {
            char[] cArr = this.f6193O;
            if (cArr[i9] == c11 && cArr[i9 + 1] == c12 && cArr[i9 + 2] == c13 && cArr[i9 + 3] == c14) {
                char c15 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c16 = cArr[i10];
                int i12 = i10;
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6196R) {
                        break;
                    }
                    c16 = this.f6193O[i12];
                }
                c15 = c16;
                if (i12 == i10 && c15 != '(' && c15 != ':') {
                    return false;
                }
                this.f5918c = i12 + 1;
                this.f5919d = c15;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    public String mo6850n2() {
        int i9;
        int i10;
        long j9;
        int i11;
        char c10;
        int i12;
        char c11;
        int i13;
        long j10;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        int i14;
        int i15;
        String str;
        C3369n1 c3369n1 = this;
        if (c3369n1.f5919d == '/') {
            c3369n1.mo6847m3();
        }
        char c12 = c3369n1.f5919d;
        if (c12 != '\"' && c12 != '\'') {
            return null;
        }
        int i16 = 0;
        c3369n1.f5921f = false;
        int i17 = c3369n1.f5918c;
        c3369n1.f6197S = i17;
        while (true) {
            int i18 = c3369n1.f6196R;
            if (i17 >= i18) {
                break;
            }
            char[] cArr = c3369n1.f6193O;
            char c13 = cArr[i17];
            if (c13 == '\\') {
                c3369n1.f5921f = true;
                int i19 = i17 + 1;
                char c14 = cArr[i19];
                if (c14 == 'u') {
                    i19 = i17 + 5;
                } else if (c14 == 'x') {
                    i19 = i17 + 3;
                }
                i17 = i19 + 1;
            } else if (c13 == c12) {
                c3369n1.f6199U = i16;
                c3369n1.f6198T = i17;
                int i20 = i17 + 1;
                char c15 = i20 < i18 ? cArr[i20] : (char) 26;
                while (c15 <= ' ' && ((1 << c15) & JSONReader.f5910M) != 0) {
                    i20++;
                    c15 = c3369n1.f6193O[i20];
                }
                if (c15 != ':') {
                    throw new JSONException("syntax error : " + i20);
                }
                i17 = i20 + 1;
                char c16 = i17 == c3369n1.f6196R ? (char) 26 : c3369n1.f6193O[i17];
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f5910M) != 0) {
                    i17++;
                    c16 = c3369n1.f6193O[i17];
                }
                c3369n1.f5918c = i17 + 1;
                c3369n1.f5919d = c16;
            } else {
                i17++;
            }
            i16++;
        }
        int i21 = c3369n1.f6198T;
        int i22 = c3369n1.f6197S;
        if (i21 < i22) {
            throw new JSONException("syntax error : " + i17);
        }
        if (c3369n1.f5921f) {
            return c3369n1.mo6874u0();
        }
        switch (c3369n1.f6199U) {
            case 1:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char c17 = c3369n1.f6193O[i10];
                if ((c17 & 255) == c17) {
                    i11 = (byte) c17;
                    j10 = i11;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 2:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr2 = c3369n1.f6193O;
                c10 = cArr2[i10];
                char c18 = cArr2[i10 + 1];
                if ((c10 & 255) == c10 && (c18 & 255) == c18) {
                    i12 = ((byte) c18) << 8;
                    i11 = i12 + c10;
                    j10 = i11;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 3:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr3 = c3369n1.f6193O;
                c10 = cArr3[i10];
                c11 = cArr3[i10 + 1];
                char c19 = cArr3[i10 + 2];
                if ((c10 & 255) == c10 && (c11 & 255) == c11 && (c19 & 255) == c19) {
                    i13 = c19 << 16;
                    i12 = i13 + (c11 << '\b');
                    i11 = i12 + c10;
                    j10 = i11;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 4:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr4 = c3369n1.f6193O;
                c10 = cArr4[i10];
                c11 = cArr4[i10 + 1];
                char c20 = cArr4[i10 + 2];
                char c21 = cArr4[i10 + 3];
                if ((c10 & 255) == c10 && (c11 & 255) == c11 && (c20 & 255) == c20 && (c21 & 255) == c21) {
                    i13 = (c21 << 24) + (c20 << 16);
                    i12 = i13 + (c11 << '\b');
                    i11 = i12 + c10;
                    j10 = i11;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 5:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr5 = c3369n1.f6193O;
                char c22 = cArr5[i10];
                char c23 = cArr5[i10 + 1];
                char c24 = cArr5[i10 + 2];
                char c25 = cArr5[i10 + 3];
                char c26 = cArr5[i10 + 4];
                if ((c22 & 255) == c22 && (c23 & 255) == c23 && (c24 & 255) == c24 && (c25 & 255) == c25 && (c26 & 255) == c26) {
                    j11 = c22 + (c26 << 32) + (c25 << 24) + (c24 << 16) + (c23 << 8);
                    j12 = j11;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 6:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr6 = c3369n1.f6193O;
                char c27 = cArr6[i10];
                char c28 = cArr6[i10 + 1];
                char c29 = cArr6[i10 + 2];
                char c30 = cArr6[i10 + 3];
                char c31 = cArr6[i10 + 4];
                char c32 = cArr6[i10 + 5];
                if ((c27 & 255) == c27 && (c28 & 255) == c28 && (c29 & 255) == c29 && (c30 & 255) == c30 && (c31 & 255) == c31 && (c32 & 255) == c32) {
                    j10 = (c32 << 40) + (c31 << 32) + (c30 << 24) + (c29 << 16) + (c28 << 8) + c27;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 7:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr7 = c3369n1.f6193O;
                char c33 = cArr7[i10];
                char c34 = cArr7[i10 + 1];
                char c35 = cArr7[i10 + 2];
                char c36 = cArr7[i10 + 3];
                char c37 = cArr7[i10 + 4];
                char c38 = cArr7[i10 + 5];
                char c39 = cArr7[i10 + 6];
                if ((c33 & 255) == c33 && (c34 & 255) == c34 && (c35 & 255) == c35 && (c36 & 255) == c36 && (c37 & 255) == c37 && (c38 & 255) == c38 && (c39 & 255) == c39) {
                    j11 = c33 + (c39 << 48) + (c38 << 40) + (c37 << 32) + (c36 << 24) + (c35 << 16) + (c34 << 8);
                    j12 = j11;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 8:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr8 = c3369n1.f6193O;
                char c40 = cArr8[i10];
                char c41 = cArr8[i10 + 1];
                char c42 = cArr8[i10 + 2];
                char c43 = cArr8[i10 + 3];
                char c44 = cArr8[i10 + 4];
                char c45 = cArr8[i10 + 5];
                char c46 = cArr8[i10 + 6];
                char c47 = cArr8[i10 + 7];
                if ((c40 & 255) == c40 && (c41 & 255) == c41 && (c42 & 255) == c42 && (c43 & 255) == c43 && (c44 & 255) == c44 && (c45 & 255) == c45 && (c46 & 255) == c46 && (c47 & 255) == c47) {
                    j10 = (c47 << 56) + (c46 << 48) + (c45 << 40) + (c44 << 32) + (c43 << 24) + (c42 << 16) + (c41 << 8) + c40;
                    j12 = j10;
                    j13 = j9;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 9:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr9 = c3369n1.f6193O;
                char c48 = cArr9[i10];
                char c49 = cArr9[i10 + 1];
                char c50 = cArr9[i10 + 2];
                char c51 = cArr9[i10 + 3];
                char c52 = cArr9[i10 + 4];
                char c53 = cArr9[i10 + 5];
                char c54 = cArr9[i10 + 6];
                char c55 = cArr9[i10 + 7];
                char c56 = cArr9[i10 + 8];
                if ((c48 & 255) != c48 || (c49 & 255) != c49 || (c50 & 255) != c50 || (c51 & 255) != c51 || (c52 & 255) != c52 || (c53 & 255) != c53 || (c54 & 255) != c54 || (c55 & 255) != c55 || (c56 & 255) != c56) {
                    j12 = j9;
                    j13 = j12;
                    break;
                } else {
                    j13 = (c56 << 56) + (c55 << 48) + (c54 << 40) + (c53 << 32) + (c52 << 24) + (c51 << 16) + (c50 << 8) + c49;
                    j12 = c48;
                    break;
                }
                break;
            case 10:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr10 = c3369n1.f6193O;
                char c57 = cArr10[i10];
                char c58 = cArr10[i10 + 1];
                char c59 = cArr10[i10 + 2];
                char c60 = cArr10[i10 + 3];
                char c61 = cArr10[i10 + 4];
                char c62 = cArr10[i10 + 5];
                char c63 = cArr10[i10 + 6];
                char c64 = cArr10[i10 + 7];
                char c65 = cArr10[i10 + 8];
                char c66 = cArr10[i10 + 9];
                if ((c57 & 255) == c57 && (c58 & 255) == c58 && (c59 & 255) == c59 && (c60 & 255) == c60 && (c61 & 255) == c61 && (c62 & 255) == c62 && (c63 & 255) == c63 && (c64 & 255) == c64 && (c65 & 255) == c65 && (c66 & 255) == c66) {
                    j14 = c58 << (c57 + '\b');
                    j15 = c59 + (c66 << 56) + (c65 << 48) + (c64 << 40) + (c63 << 32) + (c62 << 24) + (c61 << 16) + (c60 << 8);
                    j13 = j15;
                    j12 = j14;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 11:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr11 = c3369n1.f6193O;
                char c67 = cArr11[i10];
                char c68 = cArr11[i10 + 1];
                char c69 = cArr11[i10 + 2];
                char c70 = cArr11[i10 + 3];
                char c71 = cArr11[i10 + 4];
                char c72 = cArr11[i10 + 5];
                char c73 = cArr11[i10 + 6];
                char c74 = cArr11[i10 + 7];
                char c75 = cArr11[i10 + 8];
                char c76 = cArr11[i10 + 9];
                char c77 = cArr11[i10 + 10];
                if ((c67 & 255) == c67 && (c68 & 255) == c68 && (c69 & 255) == c69 && (c70 & 255) == c70 && (c71 & 255) == c71 && (c72 & 255) == c72 && (c73 & 255) == c73 && (c74 & 255) == c74 && (c75 & 255) == c75 && (c76 & 255) == c76 && (c77 & 255) == c77) {
                    j14 = c69 << (((c68 << '\b') + 16) + c67);
                    j15 = c70 + (c77 << 56) + (c76 << 48) + (c75 << 40) + (c74 << 32) + (c73 << 24) + (c72 << 16) + (c71 << 8);
                    j13 = j15;
                    j12 = j14;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 12:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr12 = c3369n1.f6193O;
                char c78 = cArr12[i10];
                char c79 = cArr12[i10 + 1];
                char c80 = cArr12[i10 + 2];
                char c81 = cArr12[i10 + 3];
                char c82 = cArr12[i10 + 4];
                char c83 = cArr12[i10 + 5];
                char c84 = cArr12[i10 + 6];
                char c85 = cArr12[i10 + 7];
                char c86 = cArr12[i10 + 8];
                char c87 = cArr12[i10 + 9];
                char c88 = cArr12[i10 + 10];
                char c89 = cArr12[i10 + 11];
                if ((c78 & 255) == c78 && (c79 & 255) == c79 && (c80 & 255) == c80 && (c81 & 255) == c81 && (c82 & 255) == c82 && (c83 & 255) == c83 && (c84 & 255) == c84 && (c85 & 255) == c85 && (c86 & 255) == c86 && (c87 & 255) == c87 && (c88 & 255) == c88 && (c89 & 255) == c89) {
                    j14 = c81 << ((((c80 << 16) + 24) + (c79 << '\b')) + c78);
                    j16 = (c89 << 56) + (c88 << 48) + (c87 << 40) + (c86 << 32) + (c85 << 24) + (c84 << 16) + (c83 << 8);
                    j17 = c82;
                    j15 = j16 + j17;
                    j13 = j15;
                    j12 = j14;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 13:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr13 = c3369n1.f6193O;
                char c91 = cArr13[i10];
                char c92 = cArr13[i10 + 1];
                char c93 = cArr13[i10 + 2];
                char c94 = cArr13[i10 + 3];
                char c95 = cArr13[i10 + 4];
                char c96 = cArr13[i10 + 5];
                char c97 = cArr13[i10 + 6];
                char c98 = cArr13[i10 + 7];
                char c99 = cArr13[i10 + 8];
                char c100 = cArr13[i10 + 9];
                char c101 = cArr13[i10 + 10];
                char c102 = cArr13[i10 + 11];
                char c103 = cArr13[i10 + 12];
                if ((c91 & 255) == c91 && (c92 & 255) == c92 && (c93 & 255) == c93 && (c94 & 255) == c94 && (c95 & 255) == c95 && (c96 & 255) == c96 && (c97 & 255) == c97 && (c98 & 255) == c98 && (c99 & 255) == c99 && (c100 & 255) == c100 && (c101 & 255) == c101 && (c102 & 255) == c102 && (c103 & 255) == c103) {
                    j14 = c91 + (c95 << 32) + (c94 << 24) + (c93 << 16) + (c92 << 8);
                    j16 = (c103 << 56) + (c102 << 48) + (c101 << 40) + (c100 << 32) + (c99 << 24) + (c98 << 16) + (c97 << 8);
                    j17 = c96;
                    j15 = j16 + j17;
                    j13 = j15;
                    j12 = j14;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 14:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr14 = c3369n1.f6193O;
                char c104 = cArr14[i10];
                char c105 = cArr14[i10 + 1];
                char c106 = cArr14[i10 + 2];
                char c107 = cArr14[i10 + 3];
                char c108 = cArr14[i10 + 4];
                char c109 = cArr14[i10 + 5];
                char c110 = cArr14[i10 + 6];
                char c111 = cArr14[i10 + 7];
                char c112 = cArr14[i10 + 8];
                char c113 = cArr14[i10 + 9];
                char c114 = cArr14[i10 + 10];
                char c115 = cArr14[i10 + 11];
                char c116 = cArr14[i10 + 12];
                char c117 = cArr14[i10 + 13];
                if ((c104 & 255) == c104 && (c105 & 255) == c105 && (c106 & 255) == c106 && (c107 & 255) == c107 && (c108 & 255) == c108 && (c109 & 255) == c109 && (c110 & 255) == c110 && (c111 & 255) == c111 && (c112 & 255) == c112 && (c113 & 255) == c113 && (c114 & 255) == c114 && (c115 & 255) == c115 && (c116 & 255) == c116 && (c117 & 255) == c117) {
                    j18 = (c109 << 40) + (c108 << 32) + (c107 << 24) + (c106 << 16) + (c105 << 8) + c104;
                    j13 = (c117 << 56) + (c116 << 48) + (c115 << 40) + (c114 << 32) + (c113 << 24) + (c112 << 16) + (c111 << 8) + c110;
                    j12 = j18;
                    break;
                }
                j12 = j9;
                j13 = j12;
                break;
            case 15:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                char[] cArr15 = c3369n1.f6193O;
                char c118 = cArr15[i10];
                char c119 = cArr15[i10 + 1];
                char c120 = cArr15[i10 + 2];
                char c121 = cArr15[i10 + 3];
                char c122 = cArr15[i10 + 4];
                char c123 = cArr15[i10 + 5];
                char c124 = cArr15[i10 + 6];
                char c125 = cArr15[i10 + 7];
                char c126 = cArr15[i10 + 8];
                char c127 = cArr15[i10 + 9];
                char c128 = cArr15[i10 + 10];
                char c129 = cArr15[i10 + 11];
                char c130 = cArr15[i10 + 12];
                char c131 = cArr15[i10 + 13];
                char c132 = cArr15[i10 + 14];
                if ((c118 & 255) == c118 && (c119 & 255) == c119 && (c120 & 255) == c120 && (c121 & 255) == c121 && (c122 & 255) == c122 && (c123 & 255) == c123 && (c124 & 255) == c124 && (c125 & 255) == c125 && (c126 & 255) == c126 && (c127 & 255) == c127 && (c128 & 255) == c128 && (c129 & 255) == c129 && (c130 & 255) == c130 && (c131 & 255) == c131 && (c132 & 255) == c132) {
                    j14 = c118 + (c124 << 48) + (c123 << 40) + (c122 << 32) + (c121 << 24) + (c120 << 16) + (c119 << 8);
                    j15 = (c132 << 56) + (c131 << 48) + (c130 << 40) + (c129 << 32) + (c128 << 24) + (c127 << 16) + (c126 << 8) + c125;
                    c3369n1 = this;
                    j13 = j15;
                    j12 = j14;
                    break;
                }
                c3369n1 = this;
                j12 = j9;
                j13 = j12;
                break;
            case 16:
                char[] cArr16 = c3369n1.f6193O;
                char c133 = cArr16[i22];
                char c134 = cArr16[i22 + 1];
                char c135 = cArr16[i22 + 2];
                char c136 = cArr16[i22 + 3];
                char c137 = cArr16[i22 + 4];
                j9 = -1;
                char c138 = cArr16[i22 + 5];
                char c139 = cArr16[i22 + 6];
                char c140 = cArr16[i22 + 7];
                char c141 = cArr16[i22 + 8];
                char c142 = cArr16[i22 + 9];
                char c143 = cArr16[i22 + 10];
                char c144 = cArr16[i22 + 11];
                char c145 = cArr16[i22 + 12];
                i9 = i21;
                char c146 = cArr16[i22 + 13];
                i10 = i22;
                char c147 = cArr16[i22 + 14];
                char c148 = cArr16[i10 + 15];
                if ((c133 & 255) == c133 && (c134 & 255) == c134 && (c135 & 255) == c135 && (c136 & 255) == c136 && (c137 & 255) == c137 && (c138 & 255) == c138 && (c139 & 255) == c139 && (c140 & 255) == c140 && (c141 & 255) == c141 && (c142 & 255) == c142 && (c143 & 255) == c143 && (c144 & 255) == c144 && (c145 & 255) == c145 && (c146 & 255) == c146 && (c147 & 255) == c147 && (c148 & 255) == c148) {
                    j18 = (c140 << 56) + (c139 << 48) + (c138 << 40) + (c137 << 32) + (c136 << 24) + (c135 << 16) + (c134 << 8) + c133;
                    long j19 = (c148 << 56) + (c147 << 48) + (c146 << 40) + (c145 << 32) + (c144 << 24) + (c143 << 16) + (c142 << 8) + c141;
                    c3369n1 = this;
                    j13 = j19;
                    j12 = j18;
                    break;
                }
                c3369n1 = this;
                j12 = j9;
                j13 = j12;
                break;
            default:
                i9 = i21;
                i10 = i22;
                j9 = -1;
                j12 = j9;
                j13 = j12;
                break;
        }
        if (j12 == j9) {
            i14 = i9;
            i15 = i10;
        } else if (j13 != j9) {
            C3359l.b[] bVarArr = C3359l.f6168m;
            int length = ((int) j13) & (bVarArr.length - 1);
            C3359l.b bVar = bVarArr[length];
            if (bVar == null) {
                String str2 = c3369n1.f6192N;
                if (str2 != null) {
                    str = str2.substring(i10, i9);
                } else {
                    int i23 = i10;
                    str = new String(c3369n1.f6193O, i23, i9 - i23);
                }
                String str3 = str;
                bVarArr[length] = new C3359l.b(str3, j12, j13);
                return str3;
            }
            i14 = i9;
            i15 = i10;
            long j20 = bVar.f6183b;
            if (j20 == j12 && j20 == j13) {
                return bVar.f6182a;
            }
        } else {
            i14 = i9;
            i15 = i10;
            C3359l.c[] cVarArr = C3359l.f6167l;
            int length2 = ((int) j12) & (cVarArr.length - 1);
            C3359l.c cVar = cVarArr[length2];
            if (cVar == null) {
                String str4 = c3369n1.f6192N;
                String strSubstring = str4 != null ? str4.substring(i15, i14) : new String(c3369n1.f6193O, i15, i14 - i15);
                cVarArr[length2] = new C3359l.c(strSubstring, j12);
                return strSubstring;
            }
            if (cVar.f6186b == j12) {
                return cVar.f6185a;
            }
        }
        String str5 = c3369n1.f6192N;
        return str5 != null ? str5.substring(i15, i14) : new String(c3369n1.f6193O, i15, i14 - i15);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo6851n3() {
        char[] cArr;
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException(mo6765K0("not support unquoted name"));
        }
        int i9 = this.f5918c;
        while (true) {
            cArr = this.f6193O;
            char c11 = cArr[i9];
            if (c11 == '\\') {
                int i10 = i9 + 1;
                char c12 = cArr[i10];
                if (c12 == 'u') {
                    i10 = i9 + 5;
                } else if (c12 == 'x') {
                    i10 = i9 + 3;
                }
                i9 = i10 + 1;
            } else {
                if (c11 == c10) {
                    break;
                }
                i9++;
            }
        }
        int i11 = i9 + 1;
        char c13 = cArr[i11];
        while (c13 <= ' ' && ((1 << c13) & JSONReader.f5910M) != 0) {
            i11++;
            c13 = this.f6193O[i11];
        }
        if (c13 != ':') {
            throw new JSONException("syntax error, expect ',', but '" + c13 + "'");
        }
        int i12 = i11 + 1;
        char c14 = this.f6193O[i12];
        while (c14 <= ' ' && ((1 << c14) & JSONReader.f5910M) != 0) {
            i12++;
            c14 = this.f6193O[i12];
        }
        this.f5918c = i12 + 1;
        this.f5919d = c14;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo6853o1(char c10, char c11, char c12, char c13, char c14, char c15) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 5) <= (i11 = this.f6196R)) {
            char[] cArr = this.f6193O;
            if (cArr[i9] == c11 && cArr[i9 + 1] == c12 && cArr[i9 + 2] == c13 && cArr[i9 + 3] == c14 && cArr[i9 + 4] == c15) {
                char c16 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c17 = cArr[i10];
                int i12 = i10;
                while (c17 <= ' ' && ((1 << c17) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6196R) {
                        break;
                    }
                    c17 = this.f6193O[i12];
                }
                c16 = c17;
                if (i12 == i10 && c16 != '(') {
                    return false;
                }
                this.f5918c = i12 + 1;
                this.f5919d = c16;
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:155:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03c1  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03e2  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0412  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0357 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6854o2() {
        long j9;
        int i9;
        boolean z9;
        char c10;
        char c11;
        char c12;
        char c13;
        int i10;
        long j10;
        char c14;
        int i11;
        char cM6732i0;
        char cM6729c0;
        int i12;
        long j11;
        long j12;
        char c15;
        String str;
        String strMo6874u0;
        char c16 = this.f5919d;
        if (c16 != '\"' && c16 != '\'') {
            if ((this.f5916a.f5949m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m6724P0(c16)) {
                return mo6858p2();
            }
            if (this.f5919d == '}' || mo6788V0()) {
                return -1L;
            }
            if (this.f5919d != '[' || this.f6197S <= 0 || (strMo6874u0 = mo6874u0()) == null) {
                str = "illegal fieldName input" + this.f5919d;
            } else {
                str = "illegal fieldName input " + this.f5919d + ", previous fieldName " + strMo6874u0;
            }
            throw new JSONException(mo6765K0(str));
        }
        this.f5933r = null;
        this.f5921f = false;
        int i13 = this.f5918c;
        this.f6197S = i13;
        boolean z10 = C3359l.f6161f;
        if (z10) {
            j9 = 0;
            int i14 = i13 + 9;
            if (i14 < this.f6196R) {
                char[] cArr = this.f6193O;
                c10 = '8';
                char c17 = cArr[i13];
                c11 = '0';
                int i15 = i13 + 1;
                c12 = '(';
                char c18 = cArr[i15];
                int i16 = i13 + 2;
                char c19 = cArr[i16];
                c13 = ' ';
                int i17 = i13 + 3;
                char c20 = cArr[i17];
                int i18 = i13 + 4;
                char c21 = cArr[i18];
                int i19 = i13 + 5;
                char c22 = cArr[i19];
                int i20 = i13 + 6;
                i9 = i13;
                char c23 = cArr[i20];
                z9 = z10;
                int i21 = i9 + 7;
                char c24 = cArr[i21];
                int i22 = i9 + 8;
                char c25 = cArr[i22];
                if (c17 != c16) {
                    if (c18 != c16 || c17 == 0) {
                        c15 = c25;
                    } else {
                        c15 = c25;
                        if (c17 != '\\' && c17 <= 255) {
                            j10 = (byte) c17;
                            this.f6199U = 1;
                            this.f6198T = i15;
                            i10 = i16;
                        }
                    }
                    if (c19 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c17 <= 255 && c18 <= 255) {
                        j10 = (((byte) c18) << 8) + c17;
                        this.f6199U = 2;
                        this.f6198T = i16;
                        i10 = i17;
                    } else if (c20 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255) {
                        j10 = (((byte) c19) << InterfaceC3351j.a.f6093a0) + (c18 << '\b') + c17;
                        this.f6199U = 3;
                        this.f6198T = i17;
                        i10 = i18;
                    } else if (c21 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255) {
                        this.f6199U = 4;
                        this.f6198T = i18;
                        i10 = i19;
                        j10 = (((byte) c20) << 24) + (c19 << 16) + (c18 << '\b') + c17;
                    } else if (c22 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c21 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255 && c21 <= 255) {
                        this.f6199U = 5;
                        this.f6198T = i19;
                        j10 = (((byte) c21) << 32) + (c20 << 24) + (c19 << 16) + (c18 << 8) + c17;
                        i10 = i20;
                    } else if (c23 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c21 != '\\' && c22 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255 && c21 <= 255 && c22 <= 255) {
                        j10 = (((byte) c22) << 40) + (c21 << 32) + (c20 << 24) + (c19 << 16) + (c18 << 8) + c17;
                        this.f6199U = 6;
                        this.f6198T = i20;
                        i10 = i21;
                    } else if (c24 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255) {
                        j10 = c17 + (((byte) c23) << 48) + (c22 << 40) + (c21 << 32) + (c20 << 24) + (c19 << 16) + (c18 << 8);
                        this.f6199U = 7;
                        this.f6198T = i21;
                        i10 = i22;
                    } else if (c15 == c16 && c17 != 0 && c17 != '\\' && c18 != '\\' && c19 != '\\' && c20 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c24 != '\\' && c17 <= 255 && c18 <= 255 && c19 <= 255 && c20 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255 && c24 <= 255) {
                        j10 = c17 + (((byte) c24) << 56) + (c23 << 48) + (c22 << 40) + (c21 << 32) + (c20 << 24) + (c19 << 16) + (c18 << 8);
                        this.f6199U = 8;
                        this.f6198T = i22;
                        i10 = i14;
                    }
                }
                if (z9 && j10 == j9) {
                    i12 = 0;
                    while (true) {
                        if (i10 < this.f6196R) {
                            char[] cArr2 = this.f6193O;
                            char cM6732i02 = cArr2[i10];
                            if (cM6732i02 != c16) {
                                if (cM6732i02 == '\\') {
                                    this.f5921f = true;
                                    int i23 = i10 + 1;
                                    char c26 = cArr2[i23];
                                    if (c26 == 'u') {
                                        char c27 = cArr2[i10 + 2];
                                        char c28 = cArr2[i10 + 3];
                                        char c29 = cArr2[i10 + 4];
                                        i10 += 5;
                                        cM6732i02 = JSONReader.m6732i0(c27, c28, c29, cArr2[i10]);
                                    } else if (c26 != 'x') {
                                        cM6732i02 = JSONReader.m6729c0(c26);
                                        i10 = i23;
                                    } else {
                                        char c30 = cArr2[i10 + 2];
                                        i10 += 3;
                                        cM6732i02 = JSONReader.m6730f0(c30, cArr2[i10]);
                                    }
                                }
                                if (cM6732i02 <= 255 && i12 < 8 && (i12 != 0 || cM6732i02 != 0)) {
                                    switch (i12) {
                                        case 0:
                                            j10 = (byte) cM6732i02;
                                            break;
                                        case 1:
                                            j10 = (((byte) cM6732i02) << 8) + (j10 & 255);
                                            break;
                                        case 2:
                                            j11 = ((byte) cM6732i02) << InterfaceC3351j.a.f6093a0;
                                            j12 = 65535;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                        case 3:
                                            j11 = ((byte) cM6732i02) << 24;
                                            j12 = 16777215;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                        case 4:
                                            j11 = ((byte) cM6732i02) << c13;
                                            j12 = 4294967295L;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                        case 5:
                                            j11 = ((byte) cM6732i02) << c12;
                                            j12 = 1099511627775L;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                        case 6:
                                            j11 = ((byte) cM6732i02) << c11;
                                            j12 = 281474976710655L;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                        case 7:
                                            j11 = ((byte) cM6732i02) << c10;
                                            j12 = 72057594037927935L;
                                            j10 = j11 + (j10 & j12);
                                            break;
                                    }
                                    i10++;
                                    i12++;
                                }
                            } else if (i12 == 0) {
                                i10 = this.f6197S;
                            } else {
                                this.f6199U = i12;
                                this.f6198T = i10;
                                i10++;
                            }
                        }
                    }
                    i10 = this.f6197S;
                    j10 = j9;
                }
                if (j10 == j9) {
                    j10 = -3750763034362895579L;
                    int i24 = i10;
                    int i25 = 0;
                    while (true) {
                        char[] cArr3 = this.f6193O;
                        char c31 = cArr3[i24];
                        if (c31 == '\\') {
                            this.f5921f = true;
                            int i26 = i24 + 1;
                            char c32 = cArr3[i26];
                            if (c32 == 'u') {
                                char c33 = cArr3[i24 + 2];
                                char c34 = cArr3[i24 + 3];
                                char c35 = cArr3[i24 + 4];
                                i11 = i24 + 5;
                                cM6732i0 = JSONReader.m6732i0(c33, c34, c35, cArr3[i11]);
                            } else if (c32 != 'x') {
                                cM6729c0 = JSONReader.m6729c0(c32);
                                j10 = (j10 ^ cM6729c0) * 1099511628211L;
                                i24 = i26 + 1;
                            } else {
                                char c36 = cArr3[i24 + 2];
                                i11 = i24 + 3;
                                cM6732i0 = JSONReader.m6730f0(c36, cArr3[i11]);
                            }
                            i26 = i11;
                            cM6729c0 = cM6732i0;
                            j10 = (j10 ^ cM6729c0) * 1099511628211L;
                            i24 = i26 + 1;
                        } else if (c31 == c16) {
                            this.f6199U = i25;
                            this.f6198T = i24;
                            i10 = i24 + 1;
                        } else {
                            i24++;
                            j10 = (j10 ^ c31) * 1099511628211L;
                        }
                        i25++;
                    }
                }
                if (i10 < this.f6196R) {
                    c14 = this.f6193O[i10];
                    while (c14 <= ' ' && ((1 << c14) & JSONReader.f5910M) != j9) {
                        i10++;
                        c14 = this.f6193O[i10];
                    }
                } else {
                    c14 = 26;
                }
                if (c14 != ':') {
                    throw new JSONException(mo6765K0("expect ':', but " + c14));
                }
                int i27 = i10 + 1;
                char c37 = i27 == this.f6196R ? (char) 26 : this.f6193O[i27];
                while (c37 <= ' ' && ((1 << c37) & JSONReader.f5910M) != j9) {
                    i27++;
                    c37 = this.f6193O[i27];
                }
                this.f5918c = i27 + 1;
                this.f5919d = c37;
                return j10;
            }
            j10 = j9;
            i10 = i9;
            if (z9) {
                i12 = 0;
                while (true) {
                    if (i10 < this.f6196R) {
                    }
                    i10++;
                    i12++;
                }
                i10 = this.f6197S;
                j10 = j9;
            }
            if (j10 == j9) {
            }
            if (i10 < this.f6196R) {
            }
            if (c14 != ':') {
            }
        } else {
            j9 = 0;
        }
        i9 = i13;
        z9 = z10;
        c10 = '8';
        c11 = '0';
        c12 = '(';
        c13 = ' ';
        j10 = j9;
        i10 = i9;
        if (z9) {
        }
        if (j10 == j9) {
        }
        if (i10 < this.f6196R) {
        }
        if (c14 != ':') {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0143, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("error, offset " + r22.f5918c + ", char " + r22.f5919d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0189, code lost:
    
        r22.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x018e, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0144 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d3  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6855o3() {
        long j9;
        long j10;
        long j11;
        int i9;
        int i10;
        char c10 = this.f5919d;
        if (c10 != '\"') {
            j9 = 0;
            char c11 = '{';
            j10 = JSONReader.f5910M;
            if (c10 == '+') {
                while (true) {
                    i9 = this.f5918c;
                    i10 = this.f6196R;
                    if (i9 >= i10) {
                        j11 = 1;
                        char[] cArr = this.f6193O;
                        int i11 = i9 + 1;
                        this.f5918c = i11;
                        char c12 = cArr[i9];
                        this.f5919d = c12;
                        if (c12 != '}' && c12 != ']' && c12 != c11 && c12 != '[') {
                            if (c12 != '\"' && c12 != '\'') {
                                if (c12 == ',') {
                                    this.f5920e = true;
                                    if (i11 >= i10) {
                                        this.f5919d = (char) 26;
                                        return;
                                    }
                                    this.f5919d = cArr[i11];
                                    while (true) {
                                        char c13 = this.f5919d;
                                        if (c13 <= ' ' && ((1 << c13) & JSONReader.f5910M) != 0) {
                                            int i12 = this.f5918c + 1;
                                            this.f5918c = i12;
                                            if (i12 >= this.f6196R) {
                                                this.f5919d = (char) 26;
                                                return;
                                            }
                                            this.f5919d = this.f6193O[i12];
                                        }
                                    }
                                    this.f5920e = true;
                                    this.f5918c++;
                                } else {
                                    c11 = '{';
                                }
                            }
                        }
                    } else {
                        j11 = 1;
                        this.f5919d = (char) 26;
                    }
                }
            } else {
                if (c10 != 'S') {
                    if (c10 != '[') {
                        if (c10 != 'f' && c10 != 'n' && c10 != 't') {
                            if (c10 == '{') {
                                mo6824g1();
                                while (this.f5919d != '}') {
                                    mo6851n3();
                                    mo6855o3();
                                }
                                mo6824g1();
                            } else if (c10 != '-' && c10 != '.') {
                                switch (c10) {
                                    case '0':
                                    case '1':
                                    case '2':
                                    case '3':
                                    case '4':
                                    case '5':
                                    case '6':
                                    case '7':
                                    case '8':
                                    case '9':
                                        break;
                                    default:
                                        throw new JSONException("error, offset " + this.f5918c + ", char " + this.f5919d);
                                }
                            }
                        }
                        while (true) {
                            i9 = this.f5918c;
                            i10 = this.f6196R;
                            if (i9 >= i10) {
                            }
                            c11 = '{';
                        }
                    } else {
                        mo6824g1();
                        int i13 = 0;
                        while (this.f5919d != ']') {
                            if (i13 != 0 && !this.f5920e) {
                                throw new JSONValidException(mo6765K0("illegal value"));
                            }
                            this.f5920e = false;
                            mo6855o3();
                            i13++;
                        }
                        mo6824g1();
                    }
                } else {
                    if (!mo6868s1()) {
                        throw new JSONException("error, offset " + this.f5918c + ", char " + this.f5919d);
                    }
                    mo6855o3();
                }
                j11 = 1;
            }
        } else {
            j9 = 0;
            j10 = JSONReader.f5910M;
            j11 = 1;
            m7357z3();
        }
        char c14 = this.f5919d;
        if (c14 != ',') {
            if (this.f5920e || c14 == '}' || c14 == ']' || c14 == 26) {
                return;
            }
            throw new JSONValidException("offset " + this.f5918c);
        }
        this.f5920e = true;
        int i14 = this.f5918c;
        if (i14 >= this.f6194P) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = this.f6193O[i14];
        while (true) {
            char c15 = this.f5919d;
            if (c15 <= ' ' && ((j11 << c15) & j10) != j9) {
                int i15 = this.f5918c + 1;
                this.f5918c = i15;
                if (i15 >= this.f6194P) {
                    this.f5919d = (char) 26;
                    return;
                }
                this.f5919d = this.f6193O[i15];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p1 */
    public boolean mo6857p1() {
        if (this.f5919d != 'n') {
            return false;
        }
        int i9 = this.f5918c;
        if (i9 + 2 >= this.f6196R || this.f6193O[i9] != 'u') {
            return false;
        }
        mo6787U2();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0143, code lost:
    
        r25.f6199U = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0145, code lost:
    
        if (r3 != 26) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        r25.f6198T = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014a, code lost:
    
        r25.f6198T = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0150, code lost:
    
        r2 = r25.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0152, code lost:
    
        if (r2 > ' ') goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015a, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015c, code lost:
    
        mo6824g1();
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6858p2() {
        char c10;
        char c11;
        char c12;
        long j9;
        long j10;
        this.f5921f = false;
        this.f6197S = this.f5918c - 1;
        char c13 = this.f5919d;
        char c14 = '!';
        char c15 = '}';
        char c16 = '{';
        char c17 = ']';
        char c18 = '\\';
        long j11 = 0;
        if (C3359l.f6161f) {
            int i9 = 0;
            while (true) {
                int i10 = this.f5918c;
                if (i10 <= this.f6196R) {
                    char c19 = this.f5919d;
                    if (c19 != '\f' && c19 != '\r' && c19 != 26 && c19 != ':' && c19 != '[' && c19 != c17 && c19 != c16 && c19 != c15 && c19 != ' ' && c19 != c14) {
                        switch (c19) {
                            case '\b':
                            case '\t':
                            case '\n':
                                break;
                            default:
                                switch (c19) {
                                    case '(':
                                    case ')':
                                    case '*':
                                    case '+':
                                    case ',':
                                    case '-':
                                    case '.':
                                    case '/':
                                        break;
                                    default:
                                        switch (c19) {
                                            case '<':
                                            case '=':
                                            case '>':
                                                break;
                                            default:
                                                if (c19 == '\\') {
                                                    this.f5921f = true;
                                                    char[] cArr = this.f6193O;
                                                    int i11 = i10 + 1;
                                                    this.f5918c = i11;
                                                    char c20 = cArr[i10];
                                                    this.f5919d = c20;
                                                    if (c20 != '\"' && c20 != ':' && c20 != '@' && c20 != '\\') {
                                                        if (c20 == 'u') {
                                                            int i12 = i10 + 2;
                                                            this.f5918c = i12;
                                                            char c21 = cArr[i11];
                                                            int i13 = i10 + 3;
                                                            this.f5918c = i13;
                                                            char c22 = cArr[i12];
                                                            int i14 = i10 + 4;
                                                            this.f5918c = i14;
                                                            char c23 = cArr[i13];
                                                            this.f5918c = i10 + 5;
                                                            this.f5919d = JSONReader.m6732i0(c21, c22, c23, cArr[i14]);
                                                        } else if (c20 == 'x') {
                                                            int i15 = i10 + 2;
                                                            this.f5918c = i15;
                                                            char c24 = cArr[i11];
                                                            this.f5918c = i10 + 3;
                                                            this.f5919d = JSONReader.m6730f0(c24, cArr[i15]);
                                                        } else if (c20 != '*' && c20 != '+') {
                                                            switch (c20) {
                                                                case '-':
                                                                case '.':
                                                                case '/':
                                                                    break;
                                                                default:
                                                                    switch (c20) {
                                                                        case '<':
                                                                        case '=':
                                                                        case '>':
                                                                            break;
                                                                        default:
                                                                            this.f5919d = JSONReader.m6729c0(c20);
                                                                            break;
                                                                    }
                                                            }
                                                        }
                                                    }
                                                }
                                                char c25 = this.f5919d;
                                                if (c25 > 255 || i9 >= 8 || (i9 == 0 && c25 == 0)) {
                                                    break;
                                                } else {
                                                    byte b2 = (byte) c25;
                                                    switch (i9) {
                                                        case 0:
                                                            j11 = b2;
                                                            break;
                                                        case 1:
                                                            j9 = b2 << 8;
                                                            j10 = 255;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 2:
                                                            j9 = b2 << InterfaceC3351j.a.f6093a0;
                                                            j10 = 65535;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 3:
                                                            j9 = b2 << 24;
                                                            j10 = 16777215;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 4:
                                                            j9 = b2 << 32;
                                                            j10 = 4294967295L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 5:
                                                            j9 = b2 << 40;
                                                            j10 = 1099511627775L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 6:
                                                            j9 = b2 << 48;
                                                            j10 = 281474976710655L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 7:
                                                            j9 = b2 << 56;
                                                            j10 = 72057594037927935L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                    }
                                                    int i16 = this.f5918c;
                                                    if (i16 >= this.f6196R) {
                                                        c12 = 26;
                                                    } else {
                                                        char[] cArr2 = this.f6193O;
                                                        this.f5918c = i16 + 1;
                                                        c12 = cArr2[i16];
                                                    }
                                                    this.f5919d = c12;
                                                    i9++;
                                                    c14 = '!';
                                                    c15 = '}';
                                                    c16 = '{';
                                                    c17 = ']';
                                                }
                                                break;
                                        }
                                }
                        }
                    }
                }
            }
            this.f5919d = c13;
            this.f5918c = this.f6197S + 1;
            j11 = 0;
        }
        if (j11 == 0) {
            j11 = -3750763034362895579L;
            int i17 = 0;
            while (true) {
                c10 = this.f5919d;
                if (c10 == c18) {
                    this.f5921f = true;
                    char[] cArr3 = this.f6193O;
                    int i18 = this.f5918c;
                    int i19 = i18 + 1;
                    this.f5918c = i19;
                    char c26 = cArr3[i18];
                    this.f5919d = c26;
                    if (c26 != '\"' && c26 != ':' && c26 != '@' && c26 != c18) {
                        if (c26 == 'u') {
                            int i20 = i18 + 2;
                            this.f5918c = i20;
                            char c27 = cArr3[i19];
                            int i21 = i18 + 3;
                            this.f5918c = i21;
                            char c28 = cArr3[i20];
                            int i22 = i18 + 4;
                            this.f5918c = i22;
                            char c29 = cArr3[i21];
                            this.f5918c = i18 + 5;
                            this.f5919d = JSONReader.m6732i0(c27, c28, c29, cArr3[i22]);
                        } else if (c26 == 'x') {
                            int i23 = i18 + 2;
                            this.f5918c = i23;
                            char c30 = cArr3[i19];
                            this.f5918c = i18 + 3;
                            this.f5919d = JSONReader.m6730f0(c30, cArr3[i23]);
                        } else if (c26 != '*' && c26 != '+') {
                            switch (c26) {
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (c26) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            this.f5919d = JSONReader.m6729c0(c26);
                                            break;
                                    }
                            }
                        }
                    }
                    mo6824g1();
                    j11 = (j11 ^ this.f5919d) * 1099511628211L;
                } else if (c10 != '\f' && c10 != '\r' && c10 != 26 && c10 != ':' && c10 != '[' && c10 != ']' && c10 != '{' && c10 != '}' && c10 != ' ' && c10 != '!') {
                    switch (c10) {
                        case '\b':
                        case '\t':
                        case '\n':
                            break;
                        default:
                            switch (c10) {
                                case '(':
                                case ')':
                                case '*':
                                case '+':
                                case ',':
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (c10) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            long j12 = (j11 ^ c10) * 1099511628211L;
                                            int i24 = this.f5918c;
                                            if (i24 >= this.f6196R) {
                                                c11 = 26;
                                            } else {
                                                char[] cArr4 = this.f6193O;
                                                this.f5918c = i24 + 1;
                                                c11 = cArr4[i24];
                                            }
                                            this.f5919d = c11;
                                            j11 = j12;
                                            continue;
                                    }
                            }
                    }
                }
                i17++;
                c18 = '\\';
            }
            this.f6199U = i17;
            if (c10 == 26) {
                this.f6198T = this.f5918c;
            } else {
                this.f6198T = this.f5918c - 1;
            }
            while (true) {
                char c31 = this.f5919d;
                if (c31 <= ' ' && ((1 << c31) & JSONReader.f5910M) != 0) {
                    mo6824g1();
                }
            }
        }
        if (this.f5919d == ':') {
            int i25 = this.f5918c;
            if (i25 == this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr5 = this.f6193O;
                this.f5918c = i25 + 1;
                this.f5919d = cArr5[i25];
            }
            while (true) {
                char c32 = this.f5919d;
                if (c32 <= ' ' && ((1 << c32) & JSONReader.f5910M) != 0) {
                    int i26 = this.f5918c;
                    if (i26 == this.f6196R) {
                        this.f5919d = (char) 26;
                        return j11;
                    }
                    char[] cArr6 = this.f6193O;
                    this.f5918c = i26 + 1;
                    this.f5919d = cArr6[i26];
                }
            }
        }
        return j11;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s1 */
    public boolean mo6868s1() {
        if (this.f5919d != 'S') {
            return false;
        }
        int i9 = this.f5918c;
        int i10 = i9 + 1;
        int i11 = this.f6196R;
        if (i10 >= i11) {
            return false;
        }
        char[] cArr = this.f6193O;
        if (cArr[i9] != 'e' || cArr[i9 + 1] != 't') {
            return false;
        }
        int i12 = i9 + 2;
        this.f5918c = i12;
        if (i12 >= i11) {
            this.f5919d = (char) 26;
            return true;
        }
        this.f5918c = i9 + 3;
        this.f5919d = cArr[i12];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                return true;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6196R) {
                this.f5919d = (char) 26;
                return true;
            }
            char[] cArr2 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr2[i13];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s2 */
    public float mo6869s2() throws NumberFormatException {
        int i9;
        boolean z9;
        boolean z10;
        float f10;
        char c10;
        float fM7121f;
        this.f5923h = false;
        char c11 = this.f5919d;
        if (c11 == '\"' || c11 == '\'') {
            char[] cArr = this.f6193O;
            int i10 = this.f5918c;
            int i11 = i10 + 1;
            this.f5918c = i11;
            char c12 = cArr[i10];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i11 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i10 + 2;
                    this.f5919d = cArr[i11];
                }
                mo6837k1(',');
                this.f5923h = true;
                return 0.0f;
            }
        } else {
            c11 = 0;
        }
        int i12 = this.f5918c;
        char c13 = this.f5919d;
        if (c13 == '-') {
            this.f5925j = true;
            char[] cArr2 = this.f6193O;
            this.f5918c = i12 + 1;
            this.f5919d = cArr2[i12];
        } else if (c13 == '+') {
            char[] cArr3 = this.f6193O;
            this.f5918c = i12 + 1;
            this.f5919d = cArr3[i12];
        }
        this.f5926k = (byte) 1;
        while (true) {
            char c14 = this.f5919d;
            if (c14 < '0' || c14 > '9') {
                break;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6196R) {
                this.f5919d = (char) 26;
                this.f5918c = i13 + 1;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr4[i13];
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            char[] cArr5 = this.f6193O;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = cArr5[i14];
            while (true) {
                char c15 = this.f5919d;
                if (c15 < '0' || c15 > '9') {
                    break;
                }
                this.f5928m = (byte) (this.f5928m + 1);
                int i15 = this.f5918c;
                if (i15 == this.f6196R) {
                    this.f5919d = (char) 26;
                    this.f5918c = i15 + 1;
                    break;
                }
                char[] cArr6 = this.f6193O;
                this.f5918c = i15 + 1;
                this.f5919d = cArr6[i15];
            }
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            char[] cArr7 = this.f6193O;
            int i16 = this.f5918c;
            int i17 = i16 + 1;
            this.f5918c = i17;
            char c17 = cArr7[i16];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i16 + 2;
                this.f5919d = cArr7[i17];
                i9 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i16 + 2;
                    this.f5919d = cArr7[i17];
                }
                i9 = 0;
                z9 = false;
            }
            while (true) {
                char c18 = this.f5919d;
                if (c18 < '0' || c18 > '9') {
                    break;
                }
                i9 = (i9 * 10) + (c18 - '0');
                if (i9 > 1023) {
                    throw new JSONException("too large exp value : " + i9);
                }
                int i18 = this.f5918c;
                if (i18 == this.f6196R) {
                    this.f5919d = (char) 26;
                    this.f5918c = i18 + 1;
                    break;
                }
                char[] cArr8 = this.f6193O;
                this.f5918c = i18 + 1;
                this.f5919d = cArr8[i18];
            }
            if (z9) {
                i9 = -i9;
            }
            this.f5927l = (short) i9;
            this.f5926k = (byte) 2;
        }
        int i19 = this.f5918c;
        if (i19 != i12) {
            z10 = false;
            f10 = 0.0f;
        } else {
            char c19 = this.f5919d;
            if (c19 == 'n') {
                char[] cArr9 = this.f6193O;
                int i20 = i19 + 1;
                this.f5918c = i20;
                if (cArr9[i19] == 'u') {
                    int i21 = i19 + 2;
                    this.f5918c = i21;
                    if (cArr9[i20] == 'l') {
                        int i22 = i19 + 3;
                        this.f5918c = i22;
                        if (cArr9[i21] == 'l') {
                            this.f5923h = true;
                            if (i22 == this.f6196R) {
                                this.f5919d = (char) 26;
                                this.f5918c = i19 + 4;
                            } else {
                                this.f5918c = i19 + 4;
                                this.f5919d = cArr9[i22];
                            }
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } else {
                if (c19 == 't') {
                    char[] cArr10 = this.f6193O;
                    int i23 = i19 + 1;
                    this.f5918c = i23;
                    if (cArr10[i19] == 'r') {
                        int i24 = i19 + 2;
                        this.f5918c = i24;
                        if (cArr10[i23] == 'u') {
                            int i25 = i19 + 3;
                            this.f5918c = i25;
                            if (cArr10[i24] == 'e') {
                                if (i25 == this.f6196R) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i19 + 4;
                                } else {
                                    this.f5918c = i19 + 4;
                                    this.f5919d = cArr10[i25];
                                }
                                f10 = 1.0f;
                                z10 = true;
                            }
                        }
                    }
                } else if (c19 == 'f') {
                    char[] cArr11 = this.f6193O;
                    int i26 = i19 + 1;
                    this.f5918c = i26;
                    if (cArr11[i19] == 'a') {
                        int i27 = i19 + 2;
                        this.f5918c = i27;
                        if (cArr11[i26] == 'l') {
                            int i28 = i19 + 3;
                            this.f5918c = i28;
                            if (cArr11[i27] == 's') {
                                int i29 = i19 + 4;
                                this.f5918c = i29;
                                if (cArr11[i28] == 'e') {
                                    if (i29 == this.f6196R) {
                                        this.f5919d = (char) 26;
                                        this.f5918c = i19 + 5;
                                    } else {
                                        this.f5918c = i19 + 5;
                                        this.f5919d = cArr11[i29];
                                    }
                                    z10 = true;
                                }
                            }
                        }
                    }
                } else {
                    if (c19 == '{' && c11 == 0) {
                        if (!mo6802Z2().isEmpty()) {
                            throw new JSONException(m6763J0());
                        }
                        this.f5923h = true;
                    } else if (c19 == '[' && c11 == 0) {
                        if (!mo6805a2().isEmpty()) {
                            throw new JSONException(m6763J0());
                        }
                        this.f5923h = true;
                    }
                    z10 = true;
                }
                z10 = false;
            }
            f10 = 0.0f;
        }
        int i30 = this.f5918c;
        int i31 = i30 - i12;
        String strMo6819e3 = null;
        if (c11 != 0) {
            if (this.f5919d != c11) {
                this.f5918c = i30 - 1;
                this.f5919d = c11;
                strMo6819e3 = mo6819e3();
            }
            int i32 = this.f5918c;
            if (i32 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr12 = this.f6193O;
                this.f5918c = i32 + 1;
                this.f5919d = cArr12[i32];
            }
        }
        if (!z10) {
            if (strMo6819e3 != null) {
                try {
                    fM7121f = Float.parseFloat(strMo6819e3);
                } catch (NumberFormatException e10) {
                    throw new JSONException(m6763J0(), e10);
                }
            } else {
                fM7121f = C3319b.m7121f(this.f6193O, i12 - 1, i31);
            }
            f10 = fM7121f;
            char c20 = this.f5919d;
            if (c20 == 'L' || c20 == 'F' || c20 == 'D' || c20 == 'B' || c20 == 'S') {
                if (c20 == 'B') {
                    this.f5926k = (byte) 9;
                } else if (c20 == 'D') {
                    this.f5926k = (byte) 13;
                } else if (c20 == 'F') {
                    this.f5926k = JSONReader.f5907J;
                } else if (c20 == 'L') {
                    this.f5926k = JSONReader.f5906I;
                } else if (c20 == 'S') {
                    this.f5926k = (byte) 10;
                }
                int i33 = this.f5918c;
                if (i33 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr13 = this.f6193O;
                    this.f5918c = i33 + 1;
                    this.f5919d = cArr13[i33];
                }
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i34 = this.f5918c;
            if (i34 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr14 = this.f6193O;
                this.f5918c = i34 + 1;
                this.f5919d = cArr14[i34];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (z11) {
            int i35 = this.f5918c;
            if (i35 >= this.f6196R) {
                this.f5919d = (char) 26;
                return f10;
            }
            char[] cArr15 = this.f6193O;
            this.f5918c = i35 + 1;
            this.f5919d = cArr15[i35];
            while (true) {
                char c21 = this.f5919d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i36 = this.f5918c;
                if (i36 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr16 = this.f6193O;
                    this.f5918c = i36 + 1;
                    this.f5919d = cArr16[i36];
                }
            }
        }
        return f10;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Failed to find switch 'out' block (already processed)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.calcSwitchOut(SwitchRegionMaker.java:200)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.process(SwitchRegionMaker.java:61)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:112)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:95)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.LoopRegionMaker.process(LoopRegionMaker.java:124)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.IfRegionMaker.process(IfRegionMaker.java:101)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.traverse(RegionMaker.java:106)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeRegion(RegionMaker.java:66)
        	at jadx.core.dex.visitors.regions.maker.RegionMaker.makeMthRegion(RegionMaker.java:48)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:25)
        */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0083  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public java.lang.String mo6874u0() {
        /*
            r9 = this;
            boolean r0 = r9.f5921f
            if (r0 != 0) goto L1e
            java.lang.String r0 = r9.f6192N
            if (r0 == 0) goto L11
            int r1 = r9.f6197S
            int r2 = r9.f6198T
            java.lang.String r0 = r0.substring(r1, r2)
            return r0
        L11:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r9.f6193O
            int r2 = r9.f6197S
            int r3 = r9.f6198T
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L1e:
            int r0 = r9.f6199U
            char[] r0 = new char[r0]
            int r1 = r9.f6197S
            r2 = 0
        L25:
            int r3 = r9.f6198T
            if (r1 >= r3) goto L90
            char[] r3 = r9.f6193O
            char r4 = r3[r1]
            r5 = 34
            r6 = 92
            if (r4 != r6) goto L86
            int r4 = r1 + 1
            char r7 = r3[r4]
            if (r7 == r5) goto L83
            r5 = 58
            if (r7 == r5) goto L83
            r5 = 64
            if (r7 == r5) goto L83
            if (r7 == r6) goto L83
            r5 = 117(0x75, float:1.64E-43)
            if (r7 == r5) goto L6e
            r5 = 120(0x78, float:1.68E-43)
            if (r7 == r5) goto L61
            r1 = 42
            if (r7 == r1) goto L83
            r1 = 43
            if (r7 == r1) goto L83
            switch(r7) {
                case 45: goto L83;
                case 46: goto L83;
                case 47: goto L83;
                default: goto L56;
            }
        L56:
            switch(r7) {
                case 60: goto L83;
                case 61: goto L83;
                case 62: goto L83;
                default: goto L59;
            }
        L59:
            char r1 = com.alibaba.fastjson2.JSONReader.m6729c0(r7)
            r8 = r4
            r4 = r1
            r1 = r8
            goto L89
        L61:
            int r4 = r1 + 2
            char r4 = r3[r4]
            int r1 = r1 + 3
            char r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m6730f0(r4, r3)
            goto L89
        L6e:
            int r4 = r1 + 2
            char r4 = r3[r4]
            int r5 = r1 + 3
            char r5 = r3[r5]
            int r6 = r1 + 4
            char r6 = r3[r6]
            int r1 = r1 + 5
            char r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m6732i0(r4, r5, r6, r3)
            goto L89
        L83:
            r1 = r4
            r4 = r7
            goto L89
        L86:
            if (r4 != r5) goto L89
            goto L90
        L89:
            r0[r2] = r4
            int r1 = r1 + 1
            int r2 = r2 + 1
            goto L25
        L90:
            java.lang.String r1 = new java.lang.String
            r1.<init>(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C3369n1.mo6874u0():java.lang.String");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo6875u2() {
        char c10;
        char c11;
        if (this.f5919d == 'n') {
            char[] cArr = this.f6193O;
            int i9 = this.f5918c;
            if (cArr[i9] == 'u' && cArr[i9 + 1] == 'l' && cArr[i9 + 2] == 'l') {
                if (i9 + 3 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5919d = cArr[i9 + 3];
                }
                this.f5918c = i9 + 4;
                while (true) {
                    c10 = this.f5919d;
                    if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i10 = this.f5918c;
                    if (i10 >= this.f6196R) {
                        this.f5919d = (char) 26;
                    } else {
                        char[] cArr2 = this.f6193O;
                        this.f5918c = i10 + 1;
                        this.f5919d = cArr2[i10];
                    }
                }
                boolean z9 = c10 == ',';
                this.f5920e = z9;
                if (z9) {
                    int i11 = this.f5918c;
                    if (i11 == this.f6196R) {
                        c11 = 26;
                    } else {
                        char[] cArr3 = this.f6193O;
                        this.f5918c = i11 + 1;
                        c11 = cArr3[i11];
                    }
                    this.f5919d = c11;
                    while (true) {
                        char c12 = this.f5919d;
                        if (c12 > ' ' || ((1 << c12) & JSONReader.f5910M) == 0) {
                            break;
                        }
                        int i12 = this.f5918c;
                        if (i12 >= this.f6196R) {
                            this.f5919d = (char) 26;
                        } else {
                            char[] cArr4 = this.f6193O;
                            this.f5918c = i12 + 1;
                            this.f5919d = cArr4[i12];
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x007d, code lost:
    
        r11 = false;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: w2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Integer mo6882w2() {
        char c10;
        boolean z9;
        boolean z10;
        char c11;
        int i9 = this.f5918c;
        char c12 = this.f5919d;
        if (c12 == '\"' || c12 == '\'') {
            char[] cArr = this.f6193O;
            int i10 = i9 + 1;
            this.f5918c = i10;
            char c13 = cArr[i9];
            this.f5919d = c13;
            if (c13 == c12) {
                if (i10 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i9 + 2;
                    this.f5919d = cArr[i10];
                    mo6837k1(',');
                }
                return null;
            }
            c10 = c12;
        } else {
            c10 = 0;
        }
        char c14 = this.f5919d;
        if (c14 == '-') {
            char[] cArr2 = this.f6193O;
            int i11 = this.f5918c;
            this.f5918c = i11 + 1;
            this.f5919d = cArr2[i11];
            z9 = true;
        } else {
            if (c14 == '+') {
                char[] cArr3 = this.f6193O;
                int i12 = this.f5918c;
                this.f5918c = i12 + 1;
                this.f5919d = cArr3[i12];
            }
            z9 = false;
        }
        int i13 = 0;
        while (true) {
            char c15 = this.f5919d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            int i14 = (i13 * 10) + (c15 - '0');
            if (i14 < i13) {
                z10 = true;
                break;
            }
            int i15 = this.f5918c;
            if (i15 == this.f6196R) {
                this.f5919d = (char) 26;
                this.f5918c = i15 + 1;
                i13 = i14;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i15 + 1;
            this.f5919d = cArr4[i15];
            i13 = i14;
        }
        char c16 = this.f5919d;
        if (c16 == '.' || c16 == 'e' || c16 == 'E' || c16 == 't' || c16 == 'f' || c16 == 'n' || c16 == '{' || c16 == '[' || z10 || !(c10 == 0 || c16 == c10)) {
            this.f5918c = i9;
            this.f5919d = c12;
            mo6799Y2();
            if (this.f5923h) {
                return null;
            }
            return Integer.valueOf(m6878v0());
        }
        if (c10 != 0) {
            int i16 = this.f5918c;
            if (i16 == this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr5 = this.f6193O;
                this.f5918c = i16 + 1;
                this.f5919d = cArr5[i16];
            }
        }
        char c17 = this.f5919d;
        if (c17 == 'L' || c17 == 'F' || c17 == 'D' || c17 == 'B' || c17 == 'S') {
            if (c17 == 'B') {
                this.f5926k = (byte) 9;
            } else if (c17 == 'D') {
                this.f5926k = (byte) 13;
            } else if (c17 == 'F') {
                this.f5926k = JSONReader.f5907J;
            } else if (c17 == 'L') {
                this.f5926k = JSONReader.f5906I;
            } else if (c17 == 'S') {
                this.f5926k = (byte) 10;
            }
            int i17 = this.f5918c;
            if (i17 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr6 = this.f6193O;
                this.f5918c = i17 + 1;
                this.f5919d = cArr6[i17];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i18 = this.f5918c;
            if (i18 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr7 = this.f6193O;
                this.f5918c = i18 + 1;
                this.f5919d = cArr7[i18];
            }
        }
        boolean z11 = c11 == ',';
        this.f5920e = z11;
        if (z11) {
            int i19 = this.f5918c;
            if (i19 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr8 = this.f6193O;
                this.f5918c = i19 + 1;
                this.f5919d = cArr8[i19];
                while (true) {
                    char c18 = this.f5919d;
                    if (c18 > ' ' || ((1 << c18) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i20 = this.f5918c;
                    if (i20 >= this.f6196R) {
                        this.f5919d = (char) 26;
                    } else {
                        char[] cArr9 = this.f6193O;
                        this.f5918c = i20 + 1;
                        this.f5919d = cArr9[i20];
                    }
                }
            }
        }
        if (z9) {
            i13 = -i13;
        }
        return Integer.valueOf(i13);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: x2 */
    public int mo6885x2() {
        char c10;
        boolean z9;
        boolean z10;
        char c11;
        char c12;
        char c13;
        int i9 = this.f5918c;
        char c14 = this.f5919d;
        if (c14 == '\"' || c14 == '\'') {
            char[] cArr = this.f6193O;
            this.f5918c = i9 + 1;
            this.f5919d = cArr[i9];
            c10 = c14;
        } else {
            c10 = 0;
        }
        char c15 = this.f5919d;
        if (c15 == '-') {
            char[] cArr2 = this.f6193O;
            int i10 = this.f5918c;
            this.f5918c = i10 + 1;
            this.f5919d = cArr2[i10];
            z9 = true;
        } else {
            if (c15 == '+') {
                char[] cArr3 = this.f6193O;
                int i11 = this.f5918c;
                this.f5918c = i11 + 1;
                this.f5919d = cArr3[i11];
            }
            z9 = false;
        }
        int i12 = 0;
        while (true) {
            char c16 = this.f5919d;
            if (c16 < '0' || c16 > '9') {
                break;
            }
            int i13 = (i12 * 10) + (c16 - '0');
            if (i13 < i12) {
                z10 = true;
                break;
            }
            int i14 = this.f5918c;
            if (i14 == this.f6196R) {
                this.f5919d = (char) 26;
                i12 = i13;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i14 + 1;
            this.f5919d = cArr4[i14];
            i12 = i13;
        }
        z10 = false;
        char c17 = this.f5919d;
        if (c17 == '.' || c17 == 'e' || c17 == 'E' || c17 == 't' || c17 == 'f' || c17 == 'n' || c17 == '{' || c17 == '[' || z10 || !(c10 == 0 || c17 == c10)) {
            this.f5918c = i9;
            this.f5919d = c14;
            mo6799Y2();
            if (this.f5926k != 1) {
                return m6878v0();
            }
            BigInteger bigIntegerM6867s0 = m6867s0();
            try {
                return bigIntegerM6867s0.intValueExact();
            } catch (ArithmeticException unused) {
                throw new JSONException("int overflow, value " + bigIntegerM6867s0);
            }
        }
        if (c10 != 0) {
            int i15 = i9 + 1;
            int i16 = this.f5918c;
            this.f5923h = i15 == i16;
            if (i16 == this.f6196R) {
                c13 = 26;
            } else {
                char[] cArr5 = this.f6193O;
                this.f5918c = i16 + 1;
                c13 = cArr5[i16];
            }
            this.f5919d = c13;
        }
        char c18 = this.f5919d;
        if (c18 == 'L' || c18 == 'F' || c18 == 'D' || c18 == 'B' || c18 == 'S') {
            if (c18 == 'B') {
                this.f5926k = (byte) 9;
            } else if (c18 == 'D') {
                this.f5926k = (byte) 13;
            } else if (c18 == 'F') {
                this.f5926k = JSONReader.f5907J;
            } else if (c18 == 'L') {
                this.f5926k = JSONReader.f5906I;
            } else if (c18 == 'S') {
                this.f5926k = (byte) 10;
            }
            int i17 = this.f5918c;
            if (i17 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr6 = this.f6193O;
                this.f5918c = i17 + 1;
                this.f5919d = cArr6[i17];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i18 = this.f5918c;
            if (i18 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr7 = this.f6193O;
                this.f5918c = i18 + 1;
                this.f5919d = cArr7[i18];
            }
        }
        boolean z11 = c11 == ',';
        this.f5920e = z11;
        if (z11) {
            int i19 = this.f5918c;
            if (i19 == this.f6196R) {
                c12 = 26;
            } else {
                char[] cArr8 = this.f6193O;
                this.f5918c = i19 + 1;
                c12 = cArr8[i19];
            }
            this.f5919d = c12;
            while (true) {
                char c19 = this.f5919d;
                if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i20 = this.f5918c;
                if (i20 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr9 = this.f6193O;
                    this.f5918c = i20 + 1;
                    this.f5919d = cArr9[i20];
                }
            }
        }
        return z9 ? -i12 : i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x0082, code lost:
    
        r6 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0092, code lost:
    
        r16 = r7;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Long mo6888y2() {
        char c10;
        boolean z9;
        boolean z10;
        boolean z11;
        char c11;
        int i9 = this.f5918c;
        char c12 = this.f5919d;
        if (c12 == '\"' || c12 == '\'') {
            char[] cArr = this.f6193O;
            int i10 = i9 + 1;
            this.f5918c = i10;
            char c13 = cArr[i9];
            this.f5919d = c13;
            if (c13 == c12) {
                if (i10 == this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i9 + 2;
                    this.f5919d = cArr[i10];
                }
                mo6837k1(',');
                return null;
            }
            c10 = c12;
        } else {
            c10 = 0;
        }
        char c14 = this.f5919d;
        if (c14 == '-') {
            char[] cArr2 = this.f6193O;
            int i11 = this.f5918c;
            this.f5918c = i11 + 1;
            this.f5919d = cArr2[i11];
            z9 = true;
        } else {
            if (c14 == '+') {
                char[] cArr3 = this.f6193O;
                int i12 = this.f5918c;
                this.f5918c = i12 + 1;
                this.f5919d = cArr3[i12];
            }
            z9 = false;
        }
        long j9 = 0;
        while (true) {
            char c15 = this.f5919d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            z10 = z9;
            long j10 = (10 * j9) + (c15 - '0');
            if (j10 < j9) {
                z11 = true;
                break;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6196R) {
                this.f5919d = (char) 26;
                j9 = j10;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i13 + 1;
            this.f5919d = cArr4[i13];
            j9 = j10;
            z9 = z10;
        }
        char c16 = this.f5919d;
        if (c16 == '.' || c16 == 'e' || c16 == 'E' || c16 == 't' || c16 == 'f' || c16 == 'n' || c16 == '{' || c16 == '[' || z11 || !(c10 == 0 || c16 == c10)) {
            this.f5918c = i9;
            this.f5919d = c12;
            mo6799Y2();
            return m6881w0();
        }
        if (c10 != 0) {
            int i14 = this.f5918c;
            if (i14 == this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr5 = this.f6193O;
                this.f5918c = i14 + 1;
                this.f5919d = cArr5[i14];
            }
        }
        char c17 = this.f5919d;
        if (c17 == 'L' || c17 == 'F' || c17 == 'D' || c17 == 'B' || c17 == 'S') {
            if (c17 == 'B') {
                this.f5926k = (byte) 9;
            } else if (c17 == 'D') {
                this.f5926k = (byte) 13;
            } else if (c17 == 'F') {
                this.f5926k = JSONReader.f5907J;
            } else if (c17 == 'L') {
                this.f5926k = JSONReader.f5906I;
            } else if (c17 == 'S') {
                this.f5926k = (byte) 10;
            }
            int i15 = this.f5918c;
            if (i15 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr6 = this.f6193O;
                this.f5918c = i15 + 1;
                this.f5919d = cArr6[i15];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i16 = this.f5918c;
            if (i16 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr7 = this.f6193O;
                this.f5918c = i16 + 1;
                this.f5919d = cArr7[i16];
            }
        }
        boolean z12 = c11 == ',';
        this.f5920e = z12;
        if (z12) {
            int i17 = this.f5918c;
            if (i17 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr8 = this.f6193O;
                this.f5918c = i17 + 1;
                this.f5919d = cArr8[i17];
                while (true) {
                    char c18 = this.f5919d;
                    if (c18 > ' ' || ((1 << c18) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i18 = this.f5918c;
                    if (i18 >= this.f6196R) {
                        this.f5919d = (char) 26;
                    } else {
                        char[] cArr9 = this.f6193O;
                        this.f5918c = i18 + 1;
                        this.f5919d = cArr9[i18];
                    }
                }
            }
        }
        if (z10) {
            j9 = -j9;
        }
        return Long.valueOf(j9);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5 A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6889z0() {
        char c10;
        char c11;
        long j9;
        long j10;
        int i9 = this.f6197S;
        char c12 = 'x';
        char c13 = 'u';
        char c14 = '\\';
        if (C3359l.f6161f) {
            int i10 = 0;
            long j11 = 0;
            while (i9 < this.f6196R) {
                char[] cArr = this.f6193O;
                char cM6732i0 = cArr[i9];
                if (cM6732i0 == c14) {
                    int i11 = i9 + 1;
                    char c15 = cArr[i11];
                    if (c15 == 'u') {
                        char c16 = cArr[i9 + 2];
                        char c17 = cArr[i9 + 3];
                        char c18 = cArr[i9 + 4];
                        i9 += 5;
                        cM6732i0 = JSONReader.m6732i0(c16, c17, c18, cArr[i9]);
                    } else if (c15 != c12) {
                        cM6732i0 = JSONReader.m6729c0(c15);
                        i9 = i11;
                    } else {
                        char c19 = cArr[i9 + 2];
                        i9 += 3;
                        cM6732i0 = JSONReader.m6730f0(c19, cArr[i9]);
                    }
                } else {
                    if (cM6732i0 == '\"') {
                    }
                    if (j11 != 0) {
                        return j11;
                    }
                }
                if (cM6732i0 > 255 || i10 >= 8 || (i10 == 0 && cM6732i0 == 0)) {
                    i9 = this.f6197S;
                    j11 = 0;
                    if (j11 != 0) {
                    }
                } else {
                    if ((cM6732i0 != '_' && cM6732i0 != '-') || (c11 = this.f6193O[i9 + 1]) == '\"' || c11 == '\'' || c11 == cM6732i0) {
                        if (cM6732i0 >= 'A' && cM6732i0 <= 'Z') {
                            cM6732i0 = (char) (cM6732i0 + ' ');
                        }
                        switch (i10) {
                            case 0:
                                j11 = (byte) cM6732i0;
                                break;
                            case 1:
                                j9 = ((byte) cM6732i0) << 8;
                                j10 = 255;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 2:
                                j9 = ((byte) cM6732i0) << InterfaceC3351j.a.f6093a0;
                                j10 = 65535;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 3:
                                j9 = ((byte) cM6732i0) << 24;
                                j10 = 16777215;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 4:
                                j9 = ((byte) cM6732i0) << 32;
                                j10 = 4294967295L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 5:
                                j9 = ((byte) cM6732i0) << 40;
                                j10 = 1099511627775L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 6:
                                j9 = ((byte) cM6732i0) << 48;
                                j10 = 281474976710655L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 7:
                                j9 = ((byte) cM6732i0) << 56;
                                j10 = 72057594037927935L;
                                j11 = (j11 & j10) + j9;
                                break;
                        }
                        i10++;
                    }
                    i9++;
                    c12 = 'x';
                    c14 = '\\';
                }
            }
            if (j11 != 0) {
            }
        }
        long j12 = -3750763034362895579L;
        while (i9 < this.f6196R) {
            char[] cArr2 = this.f6193O;
            char cM6732i02 = cArr2[i9];
            if (cM6732i02 == '\\') {
                int i12 = i9 + 1;
                char c20 = cArr2[i12];
                if (c20 == c13) {
                    char c21 = cArr2[i9 + 2];
                    char c22 = cArr2[i9 + 3];
                    char c23 = cArr2[i9 + 4];
                    i9 += 5;
                    cM6732i02 = JSONReader.m6732i0(c21, c22, c23, cArr2[i9]);
                } else if (c20 != 'x') {
                    cM6732i02 = JSONReader.m6729c0(c20);
                    i9 = i12;
                } else {
                    char c24 = cArr2[i9 + 2];
                    i9 += 3;
                    cM6732i02 = JSONReader.m6730f0(c24, cArr2[i9]);
                }
            } else if (cM6732i02 == '\"') {
                return j12;
            }
            i9++;
            if ((cM6732i02 != '_' && cM6732i02 != '-') || (c10 = this.f6193O[i9]) == '\"' || c10 == '\'' || c10 == cM6732i02) {
                if (cM6732i02 >= 'A' && cM6732i02 <= 'Z') {
                    cM6732i02 = (char) (cM6732i02 + ' ');
                }
                j12 = 1099511628211L * (cM6732i02 ^ j12);
            }
            c13 = 'u';
        }
        return j12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        r16 = r5;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6890z2() {
        char c10;
        boolean z9;
        boolean z10;
        boolean z11;
        char c11;
        char c12;
        char c13;
        int i9 = this.f5918c;
        char c14 = this.f5919d;
        if (c14 == '\"' || c14 == '\'') {
            char[] cArr = this.f6193O;
            this.f5918c = i9 + 1;
            this.f5919d = cArr[i9];
            c10 = c14;
        } else {
            c10 = 0;
        }
        char c15 = this.f5919d;
        if (c15 == '-') {
            char[] cArr2 = this.f6193O;
            int i10 = this.f5918c;
            this.f5918c = i10 + 1;
            this.f5919d = cArr2[i10];
            z9 = true;
        } else {
            if (c15 == '+') {
                char[] cArr3 = this.f6193O;
                int i11 = this.f5918c;
                this.f5918c = i11 + 1;
                this.f5919d = cArr3[i11];
            }
            z9 = false;
        }
        long j9 = 0;
        while (true) {
            char c16 = this.f5919d;
            if (c16 < '0' || c16 > '9') {
                break;
            }
            z10 = z9;
            long j10 = (10 * j9) + (c16 - '0');
            if (j10 < j9) {
                z11 = true;
                break;
            }
            int i12 = this.f5918c;
            if (i12 >= this.f6196R) {
                this.f5919d = (char) 26;
                j9 = j10;
                break;
            }
            char[] cArr4 = this.f6193O;
            this.f5918c = i12 + 1;
            this.f5919d = cArr4[i12];
            j9 = j10;
            z9 = z10;
        }
        z11 = false;
        char c17 = this.f5919d;
        if (c17 == '.' || c17 == 'e' || c17 == 'E' || c17 == 't' || c17 == 'f' || c17 == 'n' || c17 == '{' || c17 == '[' || z11 || !(c10 == 0 || c17 == c10)) {
            this.f5918c = i9;
            this.f5919d = c14;
            mo6799Y2();
            if (this.f5926k != 1) {
                return m6884x0();
            }
            BigInteger bigIntegerM6867s0 = m6867s0();
            try {
                return bigIntegerM6867s0.longValueExact();
            } catch (ArithmeticException unused) {
                throw new JSONException("long overflow, value " + bigIntegerM6867s0);
            }
        }
        if (c10 != 0) {
            int i13 = i9 + 1;
            int i14 = this.f5918c;
            this.f5923h = i13 == i14;
            if (i14 == this.f6196R) {
                c13 = 26;
            } else {
                char[] cArr5 = this.f6193O;
                this.f5918c = i14 + 1;
                c13 = cArr5[i14];
            }
            this.f5919d = c13;
        }
        char c18 = this.f5919d;
        if (c18 == 'L' || c18 == 'F' || c18 == 'D' || c18 == 'B' || c18 == 'S') {
            if (c18 == 'B') {
                this.f5926k = (byte) 9;
            } else if (c18 == 'D') {
                this.f5926k = (byte) 13;
            } else if (c18 == 'F') {
                this.f5926k = JSONReader.f5907J;
            } else if (c18 == 'L') {
                this.f5926k = JSONReader.f5906I;
            } else if (c18 == 'S') {
                this.f5926k = (byte) 10;
            }
            int i15 = this.f5918c;
            if (i15 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr6 = this.f6193O;
                this.f5918c = i15 + 1;
                this.f5919d = cArr6[i15];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i16 = this.f5918c;
            if (i16 >= this.f6196R) {
                this.f5919d = (char) 26;
            } else {
                char[] cArr7 = this.f6193O;
                this.f5918c = i16 + 1;
                this.f5919d = cArr7[i16];
            }
        }
        boolean z12 = c11 == ',';
        this.f5920e = z12;
        if (z12) {
            int i17 = this.f5918c;
            if (i17 == this.f6196R) {
                c12 = 26;
            } else {
                char[] cArr8 = this.f6193O;
                this.f5918c = i17 + 1;
                c12 = cArr8[i17];
            }
            this.f5919d = c12;
            while (true) {
                char c19 = this.f5919d;
                if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i18 = this.f5918c;
                if (i18 >= this.f6196R) {
                    this.f5919d = (char) 26;
                } else {
                    char[] cArr9 = this.f6193O;
                    this.f5918c = i18 + 1;
                    this.f5919d = cArr9[i18];
                }
            }
        }
        return z10 ? -j9 : j9;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo6872t2() {
        char[] cArr;
        int i9;
        int i10;
        char c10;
        char c11;
        mo6824g1();
        if (this.f5919d == '\'') {
            int i11 = this.f5918c;
            this.f5918c = i11 + 1;
            while (true) {
                cArr = this.f6193O;
                i9 = this.f5918c;
                i10 = i9 + 1;
                this.f5918c = i10;
                c10 = cArr[i9];
                this.f5919d = c10;
                if (c10 < '0' || c10 > '9') {
                    if (c10 < 'A' || c10 > 'F') {
                        break;
                    }
                }
            }
            if (c10 == '\'') {
                int i12 = i9 + 2;
                this.f5918c = i12;
                this.f5919d = cArr[i10];
                int i13 = (i12 - i11) - 2;
                if (i13 == 0) {
                    return new byte[0];
                }
                if (i13 % 2 == 0) {
                    int i14 = i13 / 2;
                    byte[] bArr = new byte[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        char[] cArr2 = this.f6193O;
                        int i16 = (i15 * 2) + i11;
                        char c12 = cArr2[i16];
                        char c13 = cArr2[i16 + 1];
                        char c14 = '7';
                        if (c12 <= '9') {
                            c11 = '0';
                        } else {
                            c11 = '7';
                        }
                        int i17 = c12 - c11;
                        if (c13 <= '9') {
                            c14 = '0';
                        }
                        bArr[i15] = (byte) ((c13 - c14) | (i17 << 4));
                    }
                    mo6837k1(',');
                    return bArr;
                }
                throw new JSONException("illegal state. " + i13);
            }
            throw new JSONException("illegal state. " + this.f5919d);
        }
        throw new JSONException("illegal state. " + this.f5919d);
    }

    public C3369n1(JSONReader.C3311b c3311b, Reader reader) throws IOException {
        char c10;
        super(c3311b);
        this.f6202X = -1;
        this.f6201W = reader;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f6202X = iIdentityHashCode;
        char[] cArrM7317c = C3359l.m7317c(iIdentityHashCode);
        cArrM7317c = cArrM7317c == null ? new char[8192] : cArrM7317c;
        int i9 = 0;
        while (true) {
            try {
                int i10 = reader.read(cArrM7317c, i9, cArrM7317c.length - i9);
                if (i10 == -1) {
                    break;
                }
                i9 += i10;
                if (i9 == cArrM7317c.length) {
                    int length = cArrM7317c.length;
                    cArrM7317c = Arrays.copyOf(cArrM7317c, length + (length >> 1));
                }
            } catch (IOException e10) {
                throw new JSONException("read error", e10);
            }
        }
        this.f6192N = null;
        this.f6193O = cArrM7317c;
        this.f5918c = 0;
        this.f6194P = i9;
        this.f6195Q = 0;
        this.f6196R = i9;
        if (i9 <= 0) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = cArrM7317c[0];
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i11 = this.f5918c + 1;
            this.f5918c = i11;
            if (i11 >= this.f6194P) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = cArrM7317c[i11];
        }
        this.f5918c++;
        if (c10 == 65534 || c10 == 65279) {
            mo6824g1();
        }
        while (this.f5919d == '/') {
            mo6824g1();
            if (this.f5919d == '/') {
                mo6847m3();
            } else {
                throw new JSONException("input not support " + this.f5919d + ", offset " + this.f5918c);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        r5.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r6 == 65534) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r6 != 65279) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r5.f5919d != '/') goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r5.f5919d != '/') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        mo6847m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r5.f5919d + ", offset " + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3369n1(JSONReader.C3311b c3311b, String str, char[] cArr, int i9, int i10) {
        super(c3311b);
        this.f6202X = -1;
        this.f6192N = str;
        this.f6193O = cArr;
        this.f5918c = i9;
        this.f6194P = i10;
        this.f6195Q = i9;
        int i11 = i9 + i10;
        this.f6196R = i11;
        if (i9 >= i11) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = cArr[i9];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i12 = this.f5918c + 1;
            this.f5918c = i12;
            if (i12 >= i10) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = cArr[i12];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r9.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (r10 == 65534) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        if (r10 != 65279) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
    
        if (r9.f5919d != '/') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        mo6824g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        if (r9.f5919d != '/') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
    
        mo6847m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r9.f5919d + ", offset " + r9.f5918c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3369n1(JSONReader.C3311b c3311b, InputStream inputStream) {
        super(c3311b);
        this.f6202X = -1;
        this.f6201W = inputStream;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        byte[] bArrM7316b = C3359l.m7316b(iIdentityHashCode);
        int i9 = 0;
        while (true) {
            try {
                try {
                    int i10 = inputStream.read(bArrM7316b, i9, bArrM7316b.length - i9);
                    if (i10 == -1) {
                        break;
                    }
                    i9 += i10;
                    if (i9 == bArrM7316b.length) {
                        bArrM7316b = Arrays.copyOf(bArrM7316b, bArrM7316b.length + 8192);
                    }
                } catch (IOException e10) {
                    throw new JSONException("read error", e10);
                }
            } catch (Throwable th) {
                C3359l.m7336v(iIdentityHashCode, bArrM7316b);
                throw th;
            }
        }
        if (i9 % 2 != 1) {
            int i11 = i9 / 2;
            char[] cArr = new char[i11];
            int i12 = 0;
            int i13 = 0;
            while (i12 < i9) {
                cArr[i13] = (char) (((bArrM7316b[i12] & 255) << 8) | (bArrM7316b[i12 + 1] & 255));
                i12 += 2;
                i13++;
            }
            C3359l.m7336v(iIdentityHashCode, bArrM7316b);
            this.f6192N = null;
            this.f6193O = cArr;
            this.f5918c = 0;
            this.f6194P = i11;
            this.f6195Q = 0;
            this.f6196R = i11;
            if (i11 <= 0) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = cArr[0];
            while (true) {
                char c10 = this.f5919d;
                if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i14 = this.f5918c + 1;
                this.f5918c = i14;
                if (i14 >= this.f6194P) {
                    this.f5919d = (char) 26;
                    return;
                }
                this.f5919d = cArr[i14];
            }
        } else {
            throw new JSONException("illegal input utf16 bytes, length " + i9);
        }
    }
}
