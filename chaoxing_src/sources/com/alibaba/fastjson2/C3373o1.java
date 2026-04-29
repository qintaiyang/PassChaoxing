package com.alibaba.fastjson2;

import com.alibaba.fastjson2.InterfaceC3351j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3470ga;
import com.alibaba.fastjson2.util.C3746t;
import com.alibaba.fastjson2.util.C3747t0;
import com.alibaba.fastjson2.util.C3755z;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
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
/* renamed from: com.alibaba.fastjson2.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3373o1 extends JSONReader {

    /* renamed from: N */
    public final byte[] f6203N;

    /* renamed from: O */
    public final int f6204O;

    /* renamed from: P */
    public final int f6205P;

    /* renamed from: Q */
    public final int f6206Q;

    /* renamed from: R */
    public int f6207R;

    /* renamed from: S */
    public int f6208S;

    /* renamed from: T */
    public int f6209T;

    /* renamed from: U */
    public boolean f6210U;

    /* renamed from: V */
    public int f6211V;

    /* renamed from: W */
    public final InputStream f6212W;

    /* renamed from: X */
    public int f6213X;

    public C3373o1(JSONReader.C3311b c3311b, InputStream inputStream) throws IOException {
        super(c3311b);
        this.f6213X = -1;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f6213X = iIdentityHashCode;
        byte[] bArrM7316b = C3359l.m7316b(iIdentityHashCode);
        bArrM7316b = bArrM7316b == null ? new byte[8192] : bArrM7316b;
        int i9 = 0;
        while (true) {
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
        }
        this.f6203N = bArrM7316b;
        this.f5918c = 0;
        this.f6204O = i9;
        this.f6212W = inputStream;
        this.f6205P = 0;
        this.f6206Q = i9;
        mo6824g1();
        while (this.f5919d == '/') {
            mo6824g1();
            if (this.f5919d != '/') {
                throw new JSONException("input not support " + this.f5919d + ", offset " + this.f5918c);
            }
            mo6847m3();
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K0 */
    public String mo6765K0(String str) {
        int i9 = 0;
        int i10 = 1;
        int i11 = 1;
        while (true) {
            if (i9 >= this.f5918c || i9 >= this.f6206Q) {
                break;
            }
            if (this.f6203N[i9] == 10) {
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
        byte[] bArr = this.f6203N;
        int i12 = this.f6205P;
        int i13 = this.f6204O;
        if (i13 >= 65535) {
            i13 = 65535;
        }
        sb.append(new String(bArr, i12, i13));
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:327:0x079b, code lost:
    
        if (r0 != 'Z') goto L313;
     */
    /* JADX WARN: Removed duplicated region for block: B:127:0x04f1 A[PHI: r15
  0x04f1: PHI (r15v7 char) = (r15v6 char), (r15v6 char), (r15v95 char) binds: [B:109:0x049c, B:110:0x049e, B:116:0x04ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:128:0x04f3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0529  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x055a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:185:0x05c1 A[PHI: r15
  0x05c1: PHI (r15v9 char) = (r15v8 char), (r15v8 char), (r15v74 char) binds: [B:156:0x0558, B:157:0x055a, B:163:0x0567] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x05c3 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:215:0x062a A[PHI: r15
  0x062a: PHI (r15v10 char) = (r15v9 char), (r15v9 char), (r15v62 char) binds: [B:185:0x05c1, B:186:0x05c3, B:192:0x05d0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:216:0x062c A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:245:0x068c A[PHI: r15
  0x068c: PHI (r15v11 char) = (r15v10 char), (r15v10 char), (r15v49 char) binds: [B:215:0x062a, B:216:0x062c, B:222:0x0639] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x068e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x06c2  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x06ee A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:281:0x06fb  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x07aa  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x07b1  */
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
        char c33;
        char c34;
        char c35;
        char c36;
        char c37;
        char c38;
        char c39;
        char c40;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        int i10;
        int i11;
        char c46;
        char c47;
        char c48;
        boolean z9;
        char c49;
        char c50;
        char c51;
        char c52;
        char c53;
        C3373o1 c3373o1;
        ZoneId zoneIdM7929a;
        char c54 = this.f5919d;
        if (c54 != '\"' && c54 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i9 < 19) {
            return null;
        }
        byte[] bArr = this.f6203N;
        int i12 = this.f5918c;
        char c55 = (char) bArr[i12];
        char c56 = (char) bArr[i12 + 1];
        char c57 = (char) bArr[i12 + 2];
        char c58 = (char) bArr[i12 + 3];
        char c59 = (char) bArr[i12 + 4];
        char c60 = (char) bArr[i12 + 5];
        char c61 = (char) bArr[i12 + 6];
        char c62 = (char) bArr[i12 + 7];
        char c63 = (char) bArr[i12 + 8];
        char c64 = (char) bArr[i12 + 9];
        char c65 = (char) bArr[i12 + 10];
        char c66 = (char) bArr[i12 + 11];
        char c67 = (char) bArr[i12 + 12];
        char c68 = (char) bArr[i12 + 13];
        char c69 = (char) bArr[i12 + 14];
        char c70 = (char) bArr[i12 + 15];
        char c71 = (char) bArr[i12 + 16];
        char c72 = (char) bArr[i12 + 17];
        char c73 = (char) bArr[i12 + 18];
        char c74 = i9 == 19 ? ' ' : (char) bArr[i12 + 19];
        char c75 = '0';
        switch (i9) {
            case 19:
            case 20:
                c10 = c73;
                c11 = c56;
                c12 = c57;
                c13 = c58;
                c14 = c60;
                c15 = c61;
                c16 = c63;
                c17 = c64;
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
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                c11 = c56;
                c12 = c57;
                c13 = c58;
                c14 = c60;
                c15 = c61;
                c16 = c63;
                c17 = c64;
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
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                c18 = (char) bArr[i12 + 21];
                c11 = c56;
                c12 = c57;
                c13 = c58;
                c14 = c60;
                c15 = c61;
                c16 = c63;
                c17 = c64;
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
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c76 = (char) bArr[i12 + 21];
                c11 = c56;
                c13 = c58;
                c14 = c60;
                c15 = c61;
                c16 = c63;
                c17 = c64;
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                c19 = (char) bArr[i12 + 22];
                c18 = c76;
                c12 = c57;
                c20 = '0';
                break;
            case 24:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c77 = (char) bArr[i12 + 21];
                char c78 = (char) bArr[i12 + 22];
                c20 = (char) bArr[i12 + 23];
                c18 = c77;
                c12 = c57;
                c11 = c56;
                c14 = c60;
                c15 = c61;
                c16 = c63;
                c17 = c64;
                c19 = c78;
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                c13 = c58;
                c21 = '0';
                break;
            case 25:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c79 = (char) bArr[i12 + 21];
                char c80 = (char) bArr[i12 + 22];
                char c81 = (char) bArr[i12 + 23];
                c11 = c56;
                c15 = c61;
                c16 = c63;
                c17 = c64;
                c19 = c80;
                c23 = '0';
                c24 = '0';
                c26 = '0';
                c27 = 0;
                c13 = c58;
                c21 = (char) bArr[i12 + 24];
                c18 = c79;
                c12 = c57;
                c20 = c81;
                c14 = c60;
                c22 = '0';
                break;
            case 26:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c82 = (char) bArr[i12 + 21];
                char c83 = (char) bArr[i12 + 22];
                char c84 = (char) bArr[i12 + 23];
                char c85 = (char) bArr[i12 + 24];
                c22 = (char) bArr[i12 + 25];
                c18 = c82;
                c12 = c57;
                c20 = c84;
                c14 = c60;
                c11 = c56;
                c16 = c63;
                c17 = c64;
                c19 = c83;
                c24 = '0';
                c26 = '0';
                c27 = 0;
                c13 = c58;
                c21 = c85;
                c15 = c61;
                c23 = '0';
                break;
            case 27:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c86 = (char) bArr[i12 + 21];
                char c87 = (char) bArr[i12 + 22];
                char c88 = (char) bArr[i12 + 23];
                char c89 = (char) bArr[i12 + 24];
                char c91 = (char) bArr[i12 + 25];
                c11 = c56;
                c17 = c64;
                c19 = c87;
                c26 = '0';
                c27 = 0;
                c13 = c58;
                c21 = c89;
                c15 = c61;
                c23 = (char) bArr[i12 + 26];
                c18 = c86;
                c12 = c57;
                c20 = c88;
                c14 = c60;
                c22 = c91;
                c16 = c63;
                c24 = '0';
                break;
            case 28:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c92 = (char) bArr[i12 + 21];
                char c93 = (char) bArr[i12 + 22];
                char c94 = (char) bArr[i12 + 23];
                c28 = (char) bArr[i12 + 24];
                char c95 = (char) bArr[i12 + 25];
                c29 = (char) bArr[i12 + 26];
                c24 = (char) bArr[i12 + 27];
                c18 = c92;
                c12 = c57;
                c20 = c94;
                c14 = c60;
                c22 = c95;
                c16 = c63;
                c11 = c56;
                c19 = c93;
                c26 = '0';
                c27 = 0;
                c13 = c58;
                c21 = c28;
                c15 = c61;
                c23 = c29;
                c17 = c64;
                break;
            case 29:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c96 = (char) bArr[i12 + 21];
                char c97 = (char) bArr[i12 + 22];
                char c98 = (char) bArr[i12 + 23];
                c28 = (char) bArr[i12 + 24];
                char c99 = (char) bArr[i12 + 25];
                c29 = (char) bArr[i12 + 26];
                char c100 = (char) bArr[i12 + 27];
                c26 = (char) bArr[i12 + 28];
                c18 = c96;
                c12 = c57;
                c20 = c98;
                c14 = c60;
                c22 = c99;
                c16 = c63;
                c24 = c100;
                c11 = c56;
                c19 = c97;
                c27 = 0;
                c13 = c58;
                c21 = c28;
                c15 = c61;
                c23 = c29;
                c17 = c64;
                break;
            default:
                c10 = c73;
                c25 = (char) bArr[i12 + 20];
                char c101 = (char) bArr[i12 + 21];
                char c102 = (char) bArr[i12 + 22];
                char c103 = (char) bArr[i12 + 23];
                char c104 = (char) bArr[i12 + 24];
                char c105 = (char) bArr[i12 + 25];
                char c106 = (char) bArr[i12 + 26];
                char c107 = (char) bArr[i12 + 27];
                char c108 = (char) bArr[i12 + 28];
                c27 = (char) bArr[i12 + 29];
                c11 = c56;
                c18 = c101;
                c19 = c102;
                c12 = c57;
                c13 = c58;
                c20 = c103;
                c21 = c104;
                c14 = c60;
                c15 = c61;
                c22 = c105;
                c23 = c106;
                c16 = c63;
                c17 = c64;
                c24 = c107;
                c26 = c108;
                break;
        }
        if (c59 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && (c74 == '[' || c74 == 'Z' || c74 == '+' || c74 == '-' || c74 == ' '))) {
            c40 = c66;
            c41 = c67;
            c39 = c70;
            i10 = i12;
            c44 = c55;
            c43 = c11;
            c45 = c10;
            c50 = c12;
            c42 = c13;
            z9 = false;
            c48 = '+';
            c47 = '-';
            c46 = 'Z';
            c37 = '0';
            c36 = '0';
            c35 = '0';
            c49 = '0';
            c34 = '0';
            c33 = '0';
            c51 = '0';
            c32 = '0';
            c38 = c72;
            i11 = 19;
        } else if (c59 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 21 || c18 == '[' || c18 == '+' || c18 == '-' || c18 == 'Z'))) {
            z9 = c18 == '|';
            c40 = c66;
            c41 = c67;
            c39 = c70;
            i10 = i12;
            c44 = c55;
            c43 = c11;
            c45 = c10;
            c75 = c25;
            c50 = c12;
            c42 = c13;
            c48 = '+';
            c47 = '-';
            c46 = 'Z';
            c37 = '0';
            c36 = '0';
            c35 = '0';
            c49 = '0';
            c34 = '0';
            c33 = '0';
            c51 = '0';
            c32 = '0';
            c38 = c72;
            i11 = 21;
        } else {
            char c109 = '-';
            if (c59 == '-' && c62 == '-') {
                if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 22 || c19 == '[' || c19 == '+' || c19 == '-' || c19 == 'Z')) {
                    z9 = c19 == '|';
                    c40 = c66;
                    c41 = c67;
                    c39 = c70;
                    i10 = i12;
                    c44 = c55;
                    c43 = c11;
                    c75 = c25;
                    c50 = c12;
                    c42 = c13;
                    c48 = '+';
                    c47 = '-';
                    c46 = 'Z';
                    c36 = '0';
                    c35 = '0';
                    c49 = '0';
                    c33 = '0';
                    c51 = '0';
                    c32 = '0';
                    c38 = c72;
                    c37 = c18;
                    c45 = c10;
                    i11 = 22;
                    c34 = '0';
                } else {
                    c109 = '-';
                    if (c59 == c109) {
                        if (c59 == c109) {
                        }
                        if (c59 == c109) {
                        }
                    }
                }
            } else if (c59 == c109 || c62 != c109) {
                if (c59 == c109 && c62 == c109) {
                    if ((c65 != ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 23 || c20 == '[' || c20 == '|' || c20 == '+' || c20 == '-' || c20 == 'Z')) {
                        z9 = c20 == '|';
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c43 = c11;
                        c75 = c25;
                        c50 = c12;
                        c42 = c13;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c49 = '0';
                        c33 = '0';
                        c51 = '0';
                        c32 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 23;
                        c35 = '0';
                        c34 = '0';
                    } else {
                        c109 = '-';
                    }
                }
                if (c59 == c109 && c62 == c109) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 24 || c21 == '[' || c21 == '|' || c21 == '+' || c21 == '-' || c21 == 'Z')) {
                        z9 = c21 == '|';
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c75 = c25;
                        c50 = c12;
                        c42 = c13;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c33 = '0';
                        c51 = '0';
                        c32 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 24;
                        c34 = '0';
                        c35 = c20;
                        c43 = c11;
                        c49 = '0';
                    } else {
                        c109 = '-';
                        if (c59 == c109) {
                            if (c59 != c109) {
                            }
                        }
                    }
                } else if (c59 == c109 && c62 == c109) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 25 || c22 == '[' || c22 == '|' || c22 == '+' || c22 == '-' || c22 == 'Z')) {
                        z9 = c22 == '|';
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c75 = c25;
                        c42 = c13;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c33 = '0';
                        c32 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 25;
                        c34 = '0';
                        c35 = c20;
                        c43 = c11;
                        c49 = c21;
                        c50 = c12;
                        c51 = '0';
                    } else {
                        c109 = '-';
                        if (c59 != c109) {
                            if (c59 == c109) {
                            }
                            if (c59 == c109) {
                            }
                        }
                    }
                } else {
                    if (c59 != c109 || c62 != c109) {
                        if (c59 == c109 && c62 == c109) {
                            if ((c65 != ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 27 || c24 == '[' || c24 == '|' || c24 == '+' || c24 == '-' || c24 == 'Z')) {
                                z9 = c24 == '|';
                                c40 = c66;
                                c39 = c70;
                                i10 = i12;
                                c75 = c25;
                                c48 = '+';
                                c47 = '-';
                                c46 = 'Z';
                                c37 = c18;
                                c36 = c19;
                                c33 = c23;
                                c41 = c67;
                                c44 = c55;
                                c45 = c10;
                                c38 = c72;
                                c35 = c20;
                                c34 = c22;
                                c43 = c11;
                                c42 = c13;
                                i11 = 27;
                                c32 = '0';
                                c49 = c21;
                                c50 = c12;
                                c51 = '0';
                            } else {
                                c109 = '-';
                            }
                        }
                        if (c59 == c109 && c62 == c109 && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.')) {
                            if (i9 != 28) {
                                c30 = c26;
                                c31 = c72;
                                if (c30 == '[' || c30 == '|' || c30 == '+' || c30 == '-' || c30 == 'Z') {
                                }
                                c49 = c21;
                                c50 = c12;
                                c51 = c24;
                            } else {
                                c30 = c26;
                                c31 = c72;
                            }
                            z9 = c30 == '|';
                            c40 = c66;
                            c39 = c70;
                            i10 = i12;
                            c75 = c25;
                            c48 = '+';
                            c47 = '-';
                            c46 = 'Z';
                            i11 = 28;
                            c37 = c18;
                            c36 = c19;
                            c33 = c23;
                            c41 = c67;
                            c44 = c55;
                            c45 = c10;
                            c38 = c31;
                            c35 = c20;
                            c34 = c22;
                            c43 = c11;
                            c42 = c13;
                            c32 = '0';
                            c49 = c21;
                            c50 = c12;
                            c51 = c24;
                        } else {
                            c30 = c26;
                            c31 = c72;
                        }
                        if (c59 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.')) {
                            if (i9 == 29) {
                                c52 = c27;
                                if (c52 != '[') {
                                    c53 = '|';
                                    c48 = '+';
                                    c47 = '-';
                                    if (c52 == '|' || c52 == '+') {
                                        c46 = 'Z';
                                    } else {
                                        c46 = 'Z';
                                        if (c52 != '-') {
                                        }
                                    }
                                }
                                z9 = c52 == c53;
                                i11 = 29;
                                c37 = c18;
                                c45 = c10;
                                c34 = c22;
                                c42 = c13;
                                c32 = c30;
                                c40 = c66;
                                c39 = c70;
                                i10 = i12;
                                c75 = c25;
                                c36 = c19;
                                c33 = c23;
                                c41 = c67;
                                c44 = c55;
                                c38 = c31;
                                c35 = c20;
                                c43 = c11;
                                c49 = c21;
                                c50 = c12;
                                c51 = c24;
                            } else {
                                c52 = c27;
                            }
                            c48 = '+';
                            c47 = '-';
                            c46 = 'Z';
                            c53 = '|';
                            if (c52 == c53) {
                            }
                            i11 = 29;
                            c37 = c18;
                            c45 = c10;
                            c34 = c22;
                            c42 = c13;
                            c32 = c30;
                            c40 = c66;
                            c39 = c70;
                            i10 = i12;
                            c75 = c25;
                            c36 = c19;
                            c33 = c23;
                            c41 = c67;
                            c44 = c55;
                            c38 = c31;
                            c35 = c20;
                            c43 = c11;
                            c49 = c21;
                            c50 = c12;
                            c51 = c24;
                        }
                        return null;
                    }
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == ':' && c74 == '.' && (i9 == 26 || c23 == '[' || c23 == '|' || c23 == '+' || c23 == '-' || c23 == 'Z')) {
                        z9 = c23 == '|';
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c75 = c25;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c33 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 26;
                        c35 = c20;
                        c34 = c22;
                        c43 = c11;
                        c42 = c13;
                        c32 = '0';
                        c49 = c21;
                        c50 = c12;
                        c51 = '0';
                    } else {
                        c109 = '-';
                        if (c59 == c109) {
                            if (c65 != ' ') {
                                if (c24 == '|') {
                                }
                                c40 = c66;
                                c39 = c70;
                                i10 = i12;
                                c75 = c25;
                                c48 = '+';
                                c47 = '-';
                                c46 = 'Z';
                                c37 = c18;
                                c36 = c19;
                                c33 = c23;
                                c41 = c67;
                                c44 = c55;
                                c45 = c10;
                                c38 = c72;
                                c35 = c20;
                                c34 = c22;
                                c43 = c11;
                                c42 = c13;
                                i11 = 27;
                                c32 = '0';
                                c49 = c21;
                                c50 = c12;
                                c51 = '0';
                            } else {
                                if (c24 == '|') {
                                }
                                c40 = c66;
                                c39 = c70;
                                i10 = i12;
                                c75 = c25;
                                c48 = '+';
                                c47 = '-';
                                c46 = 'Z';
                                c37 = c18;
                                c36 = c19;
                                c33 = c23;
                                c41 = c67;
                                c44 = c55;
                                c45 = c10;
                                c38 = c72;
                                c35 = c20;
                                c34 = c22;
                                c43 = c11;
                                c42 = c13;
                                i11 = 27;
                                c32 = '0';
                                c49 = c21;
                                c50 = c12;
                                c51 = '0';
                            }
                        }
                        if (c59 == c109) {
                            c30 = c26;
                            c31 = c72;
                            if (c59 == '-') {
                                if (i9 == 29) {
                                }
                                c48 = '+';
                                c47 = '-';
                                c46 = 'Z';
                                c53 = '|';
                                if (c52 == c53) {
                                }
                                i11 = 29;
                                c37 = c18;
                                c45 = c10;
                                c34 = c22;
                                c42 = c13;
                                c32 = c30;
                                c40 = c66;
                                c39 = c70;
                                i10 = i12;
                                c75 = c25;
                                c36 = c19;
                                c33 = c23;
                                c41 = c67;
                                c44 = c55;
                                c38 = c31;
                                c35 = c20;
                                c43 = c11;
                                c49 = c21;
                                c50 = c12;
                                c51 = c24;
                            }
                            return null;
                        }
                    }
                }
            } else if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c71 == 'Z' && c72 == '[' && i9 == 22 && c18 == ']') {
                c40 = c66;
                c41 = c67;
                c39 = c70;
                i10 = i12;
                c44 = c55;
                c43 = c11;
                c50 = c12;
                c42 = c13;
                z9 = true;
                c48 = '+';
                c47 = '-';
                c46 = 'Z';
                i11 = 17;
                c45 = '0';
                c38 = '0';
                c37 = '0';
                c36 = '0';
                c35 = '0';
                c49 = '0';
                c34 = '0';
                c33 = '0';
                c51 = '0';
                c32 = '0';
            } else {
                c109 = '-';
                if (c59 == c109) {
                    if (c65 != ' ') {
                        if (c20 == '|') {
                        }
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c43 = c11;
                        c75 = c25;
                        c50 = c12;
                        c42 = c13;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c49 = '0';
                        c33 = '0';
                        c51 = '0';
                        c32 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 23;
                        c35 = '0';
                        c34 = '0';
                    } else {
                        if (c20 == '|') {
                        }
                        c40 = c66;
                        c41 = c67;
                        c39 = c70;
                        i10 = i12;
                        c43 = c11;
                        c75 = c25;
                        c50 = c12;
                        c42 = c13;
                        c48 = '+';
                        c47 = '-';
                        c46 = 'Z';
                        c49 = '0';
                        c33 = '0';
                        c51 = '0';
                        c32 = '0';
                        c38 = c72;
                        c37 = c18;
                        c36 = c19;
                        c44 = c55;
                        c45 = c10;
                        i11 = 23;
                        c35 = '0';
                        c34 = '0';
                    }
                }
                if (c59 == c109) {
                    if (c59 == c109) {
                    }
                }
            }
        }
        char c110 = (char) bArr[i10 + i11];
        LocalDateTime localDateTimeM7930b = C3746t.m7930b(c44, c43, c50, c42, c14, c15, c16, c17, c40, c41, c69, c39, c38, c45, c75, c37, c36, c35, c49, c34, c33, c51, c32);
        if (z9) {
            c3373o1 = this;
            zoneIdM7929a = TimeZone.getTimeZone(new String(c3373o1.f6203N, c3373o1.f5918c + i11, i9 - i11)).toZoneId();
        } else {
            c3373o1 = this;
            if (c110 == c46) {
                zoneIdM7929a = ZoneOffset.UTC;
            } else {
                zoneIdM7929a = C3746t.m7929a((c110 == c48 || c110 == c47) ? new String(c3373o1.f6203N, c3373o1.f5918c + i11, i9 - i11, StandardCharsets.US_ASCII) : c110 == ' ' ? new String(c3373o1.f6203N, c3373o1.f5918c + i11 + 1, (i9 - i11) - 1, StandardCharsets.US_ASCII) : i11 < i9 ? new String(c3373o1.f6203N, c3373o1.f5918c + i11 + 1, (i9 - i11) - 2, StandardCharsets.US_ASCII) : null, c3373o1.f5916a.f5948l);
            }
        }
        ZonedDateTime zonedDateTimeOfLocal = ZonedDateTime.ofLocal(localDateTimeM7930b, zoneIdM7929a, null);
        c3373o1.f5918c += i9 + 1;
        c3373o1.mo6824g1();
        boolean z10 = c3373o1.f5919d == ',';
        c3373o1.f5920e = z10;
        if (z10) {
            c3373o1.mo6824g1();
        }
        return zonedDateTimeOfLocal;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo6747B2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        if ((b13 != 45 || b16 != 45) && (b13 != 47 || b16 != 47)) {
            if ((b11 == 46 && b14 == 46) || (b11 == 45 && b14 == 45)) {
                b14 = b12;
                b11 = b17;
                b12 = b18;
                b17 = b2;
                b18 = b10;
                b2 = b15;
                b10 = b16;
            }
            return null;
        }
        b13 = b15;
        if (b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 1000) + ((b10 - InterfaceC3351j.a.f6099d0) * 100) + ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b12 - InterfaceC3351j.a.f6099d0);
            if (b14 >= 48 && b14 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b14 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i12 = ((b17 - InterfaceC3351j.a.f6099d0) * 10) + (b18 - InterfaceC3351j.a.f6099d0);
                    if (i10 == 0 && i11 == 0 && i12 == 0) {
                        return null;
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
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo6749C2() {
        char c10 = this.f5919d;
        if (c10 != '\"' && c10 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        byte b19 = bArr[i9 + 10];
        if (b13 == 45 && b16 == 45 && b19 == 90 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 1000) + ((b10 - InterfaceC3351j.a.f6099d0) * 100) + ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b12 - InterfaceC3351j.a.f6099d0);
            if (b14 >= 48 && b14 <= 49 && b15 >= 48 && b15 <= 57) {
                int i11 = ((b14 - InterfaceC3351j.a.f6099d0) * 10) + (b15 - InterfaceC3351j.a.f6099d0);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i12 = ((b17 - InterfaceC3351j.a.f6099d0) * 10) + (b18 - InterfaceC3351j.a.f6099d0);
                    if (i10 == 0 && i11 == 0 && i12 == 0) {
                        return null;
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
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x0095, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r6);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6751D0() {
        String str = this.f5933r;
        if (str != null) {
            return str;
        }
        int i9 = this.f6208S;
        int i10 = this.f6207R;
        int i11 = i9 - i10;
        if (!this.f5921f) {
            return new String(this.f6203N, i10, i11, this.f6210U ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.f6209T];
        int i12 = 0;
        while (true) {
            byte[] bArr = this.f6203N;
            byte bM6732i0 = bArr[i10];
            if (bM6732i0 < 0) {
                int i13 = bM6732i0 & 255;
                switch (i13 >> 4) {
                    case 12:
                    case 13:
                        byte b2 = bArr[i10 + 1];
                        if ((b2 & InterfaceC3351j.a.f6080O) != 128) {
                            throw new JSONException("malformed input around byte " + i10);
                        }
                        i13 = ((bM6732i0 & 31) << 6) | (b2 & InterfaceC3351j.a.f6103f0);
                        i10 += 2;
                        cArr[i12] = (char) i13;
                        break;
                    case 14:
                        byte b10 = bArr[i10 + 1];
                        int i14 = i10 + 2;
                        byte b11 = bArr[i14];
                        if ((b10 & InterfaceC3351j.a.f6080O) != 128 || (b11 & InterfaceC3351j.a.f6080O) != 128) {
                            break;
                        } else {
                            i13 = ((bM6732i0 & 15) << 12) | ((b10 & InterfaceC3351j.a.f6103f0) << 6) | (b11 & InterfaceC3351j.a.f6103f0);
                            i10 += 3;
                            cArr[i12] = (char) i13;
                            break;
                        }
                        break;
                    default:
                        if ((bM6732i0 >> 3) != -2) {
                            i10++;
                            cArr[i12] = (char) i13;
                            break;
                        } else {
                            byte b12 = bArr[i10 + 1];
                            int i15 = i10 + 3;
                            byte b13 = bArr[i10 + 2];
                            i10 += 4;
                            byte b14 = bArr[i15];
                            int i16 = (((bM6732i0 << 18) ^ (b12 << JSONReader.f5907J)) ^ (b13 << 6)) ^ (3678080 ^ b14);
                            if ((b12 & InterfaceC3351j.a.f6080O) != 128 || (b13 & InterfaceC3351j.a.f6080O) != 128 || (b14 & InterfaceC3351j.a.f6080O) != 128 || i16 < 65536 || i16 >= 1114112) {
                                break;
                            } else {
                                int i17 = i12 + 1;
                                cArr[i12] = (char) ((i16 >>> 10) + 55232);
                                cArr[i17] = (char) ((i16 & 1023) + 56320);
                                i12 = i17;
                                break;
                            }
                        }
                }
            } else {
                if (bM6732i0 == 92) {
                    int i18 = i10 + 1;
                    byte b15 = (char) bArr[i18];
                    if (b15 == 34 || b15 == 92) {
                        i10 = i18;
                        bM6732i0 = b15;
                    } else if (b15 == 117) {
                        byte b16 = bArr[i10 + 2];
                        byte b17 = bArr[i10 + 3];
                        byte b18 = bArr[i10 + 4];
                        i10 += 5;
                        bM6732i0 = JSONReader.m6732i0(b16, b17, b18, bArr[i10]);
                    } else if (b15 != 120) {
                        bM6732i0 = JSONReader.m6729c0(b15);
                        i10 = i18;
                    } else {
                        byte b19 = bArr[i10 + 2];
                        i10 += 3;
                        bM6732i0 = JSONReader.m6730f0(b19, bArr[i10]);
                    }
                } else if (bM6732i0 == 34) {
                    String str2 = new String(cArr);
                    this.f5933r = str2;
                    return str2;
                }
                cArr[i12] = (char) bM6732i0;
                i10++;
            }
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        char c11 = (char) bArr[i9];
        char c12 = (char) bArr[i9 + 1];
        char c13 = (char) bArr[i9 + 2];
        char c14 = (char) bArr[i9 + 3];
        char c15 = (char) bArr[i9 + 4];
        char c16 = (char) bArr[i9 + 5];
        char c17 = (char) bArr[i9 + 6];
        char c18 = (char) bArr[i9 + 7];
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
    public int mo6753E0() {
        byte b2 = this.f5919d;
        if (b2 != 34 && b2 != 39) {
            throw new JSONException("date only support string input");
        }
        int i9 = this.f5918c;
        int i10 = 0;
        while (i9 < this.f6206Q && this.f6203N[i9] != b2) {
            i9++;
            i10++;
        }
        return i10;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E2 */
    public LocalDate mo6754E2() {
        char c10;
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18 = this.f5919d;
        if (c18 != '\"' && c18 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        if (b13 != 45 || b15 != 45) {
            if (b13 == 45 && b16 == 45) {
                c10 = (char) b2;
                c11 = (char) b10;
                c12 = (char) b11;
                c13 = (char) b12;
                c14 = (char) b14;
                c15 = (char) b15;
                c16 = (char) b17;
                c17 = '0';
            }
            return null;
        }
        c10 = (char) b2;
        c11 = (char) b10;
        c12 = (char) b11;
        c13 = (char) b12;
        c16 = (char) b17;
        c17 = (char) b16;
        c15 = (char) b14;
        c14 = '0';
        if (c10 >= '0' && c10 <= '9' && c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
            if (c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c16 >= '0' && c16 <= '9') {
                    try {
                        LocalDate localDateOf = LocalDate.of(i10, i11, ((c17 - '0') * 10) + (c16 - '0'));
                        this.f5918c += 10;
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
    /* renamed from: G2 */
    public LocalDateTime mo6758G2() {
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
        char c24 = this.f5919d;
        if (c24 != '\"' && c24 != '\'') {
            throw new JSONException("date only support string input");
        }
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        byte b19 = bArr[i9 + 10];
        byte b20 = bArr[i9 + 11];
        byte b21 = bArr[i9 + 12];
        byte b22 = bArr[i9 + 13];
        byte b23 = bArr[i9 + 14];
        byte b24 = bArr[i9 + 15];
        if (b13 == 45 && b16 == 45 && ((b19 == 84 || b19 == 32) && b22 == 58)) {
            c10 = (char) b2;
            c11 = (char) b10;
            c12 = (char) b11;
            c13 = (char) b12;
            c14 = (char) b14;
            c15 = (char) b15;
            c18 = (char) b17;
            c16 = (char) b18;
            c19 = (char) b20;
            c20 = (char) b21;
            c21 = (char) b23;
            c22 = (char) b24;
            c17 = '0';
        } else {
            if (b17 == 84 && b24 == 90) {
                c10 = (char) b2;
                char c25 = (char) b10;
                c12 = (char) b11;
                c13 = (char) b12;
                c14 = (char) b13;
                c15 = (char) b14;
                c18 = (char) b15;
                c16 = (char) b16;
                c19 = (char) b18;
                c20 = (char) b19;
                c21 = (char) b20;
                c22 = (char) b21;
                c23 = (char) b23;
                c17 = (char) b22;
                c11 = c25;
                if (c10 >= '0' || c10 > '9' || c11 < '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9') {
                    return null;
                }
                int i10 = ((c10 - '0') * 1000) + ((c11 - '0') * 100) + ((c12 - '0') * 10) + (c13 - '0');
                if (c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9') {
                    return null;
                }
                int i11 = ((c14 - '0') * 10) + (c15 - '0');
                if (c18 < '0' || c18 > '9' || c16 < '0' || c16 > '9') {
                    return null;
                }
                int i12 = ((c18 - '0') * 10) + (c16 - '0');
                if (c19 < '0' || c19 > '9' || c20 < '0' || c20 > '9') {
                    return null;
                }
                int i13 = ((c19 - '0') * 10) + (c20 - '0');
                if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
                    return null;
                }
                int i14 = ((c21 - '0') * 10) + (c22 - '0');
                if (c17 < '0' || c17 > '9' || c23 < '0' || c23 > '9') {
                    return null;
                }
                LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c17 - '0') * 10) + (c23 - '0'));
                this.f5918c += 17;
                mo6824g1();
                boolean z9 = this.f5919d == ',';
                this.f5920e = z9;
                if (z9) {
                    mo6824g1();
                }
                return localDateTimeOf;
            }
            if (b13 == -27 && b14 == -71 && b15 == -76 && b17 == -26 && b18 == -100 && b19 == -120 && b22 == -26 && b23 == -105 && b24 == -91) {
                c10 = (char) b2;
                c11 = (char) b10;
                c12 = (char) b11;
                c13 = (char) b12;
                c15 = (char) b16;
                c18 = (char) b20;
                c16 = (char) b21;
                c17 = '0';
                c14 = '0';
            } else {
                if (b13 != -27 || b14 != -71 || b15 != -76 || b18 != -26 || b19 != -100 || b20 != -120 || b22 != -26 || b23 != -105 || b24 != -91) {
                    return null;
                }
                c10 = (char) b2;
                c11 = (char) b10;
                c12 = (char) b11;
                c13 = (char) b12;
                c14 = (char) b16;
                c15 = (char) b17;
                c16 = (char) b21;
                c17 = '0';
                c18 = '0';
            }
            c19 = '0';
            c20 = '0';
            c21 = '0';
            c22 = '0';
        }
        c23 = '0';
        if (c10 >= '0') {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f8  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: H2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public LocalDateTime mo6760H2() {
        byte b2;
        byte b10;
        byte b11;
        byte b12;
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
        char c30 = this.f5919d;
        if (c30 != '\"' && c30 != '\'') {
            throw new JSONException("date only support string input");
        }
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b13 = bArr[i9];
        byte b14 = bArr[i9 + 1];
        byte b15 = bArr[i9 + 2];
        byte b16 = bArr[i9 + 3];
        byte b17 = bArr[i9 + 4];
        byte b18 = bArr[i9 + 5];
        byte b19 = bArr[i9 + 6];
        byte b20 = bArr[i9 + 7];
        byte b21 = bArr[i9 + 8];
        byte b22 = bArr[i9 + 9];
        byte b23 = bArr[i9 + 10];
        byte b24 = bArr[i9 + 11];
        byte b25 = bArr[i9 + 12];
        byte b26 = bArr[i9 + 13];
        byte b27 = bArr[i9 + 14];
        byte b28 = bArr[i9 + 15];
        byte b29 = bArr[i9 + 16];
        if (b17 != 45 || b20 != 45 || ((b23 != 84 && b23 != 32) || b26 != 58 || b29 != 90)) {
            if (b17 == 45 && b19 == 45) {
                if (b21 != 32 && b21 != 84) {
                    b12 = b26;
                    b2 = b21;
                    b10 = b27;
                    b11 = b28;
                    if (b17 == -27) {
                    }
                    return null;
                }
                if (b24 == 58) {
                    b2 = b21;
                    b10 = b27;
                    if (b10 == 58) {
                        char c31 = (char) b13;
                        c23 = (char) b14;
                        c24 = (char) b15;
                        c25 = (char) b16;
                        char c32 = (char) b18;
                        char c33 = (char) b20;
                        char c34 = (char) b22;
                        char c35 = (char) b23;
                        char c36 = (char) b26;
                        char c37 = (char) b28;
                        c26 = (char) b29;
                        c10 = c31;
                        c27 = c37;
                        c20 = (char) b25;
                        c21 = c36;
                        c22 = '0';
                        c18 = c34;
                        c19 = c35;
                        c16 = '0';
                        c17 = c33;
                        c28 = c32;
                        c29 = '0';
                    }
                }
                b11 = b28;
                b12 = b26;
                if (b17 == -27) {
                }
                return null;
            }
            b2 = b21;
            b10 = b27;
            b11 = b28;
            b12 = b26;
            if (b17 == -27 || b18 != -71 || b19 != -76 || b22 != -26 || b23 != -100 || b24 != -120 || b10 != -26 || b11 != -105 || b29 != -91) {
                return null;
            }
            c10 = (char) b13;
            c11 = (char) b14;
            c12 = (char) b15;
            c13 = (char) b16;
            c14 = (char) b20;
            c15 = (char) b2;
            c16 = (char) b25;
            c17 = (char) b12;
            c18 = '0';
            c19 = '0';
            c20 = '0';
            c21 = '0';
            c22 = '0';
            if (c10 >= c22 || c10 > '9' || c23 < c22 || c23 > '9' || c24 < c22 || c24 > '9' || c25 < c22 || c25 > '9') {
                return null;
            }
            int i10 = ((c10 - c22) * 1000) + ((c23 - c22) * 100) + ((c24 - c22) * 10) + (c25 - c22);
            if (c29 < c22 || c29 > '9' || c28 < c22 || c28 > '9') {
                return null;
            }
            int i11 = ((c29 - c22) * 10) + (c28 - c22);
            if (c16 < c22 || c16 > '9' || c17 < c22 || c17 > '9') {
                return null;
            }
            int i12 = ((c16 - c22) * 10) + (c17 - c22);
            if (c18 < c22 || c18 > '9' || c19 < c22 || c19 > '9') {
                return null;
            }
            int i13 = ((c18 - c22) * 10) + (c19 - c22);
            if (c20 < c22 || c20 > '9' || c21 < c22 || c21 > '9') {
                return null;
            }
            int i14 = ((c20 - c22) * 10) + (c21 - c22);
            if (c27 < c22 || c27 > '9' || c26 < c22 || c26 > '9') {
                return null;
            }
            LocalDateTime localDateTimeOf = LocalDateTime.of(i10, i11, i12, i13, i14, ((c27 - c22) * 10) + (c26 - c22));
            this.f5918c += 18;
            mo6824g1();
            boolean z9 = this.f5919d == ',';
            this.f5920e = z9;
            if (z9) {
                mo6824g1();
            }
            return localDateTimeOf;
        }
        c10 = (char) b13;
        c11 = (char) b14;
        c12 = (char) b15;
        c13 = (char) b16;
        c14 = (char) b18;
        c15 = (char) b19;
        char c38 = (char) b21;
        char c39 = (char) b22;
        char c40 = (char) b24;
        c20 = (char) b27;
        c21 = (char) b28;
        c22 = '0';
        c18 = c40;
        c19 = (char) b25;
        c16 = c38;
        c17 = c39;
        c29 = c14;
        c28 = c15;
        c24 = c12;
        c25 = c13;
        c27 = '0';
        c23 = c11;
        c26 = '0';
        if (c10 >= c22) {
        }
        return null;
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        char c15 = (char) bArr[i9];
        char c16 = (char) bArr[i9 + 1];
        char c17 = (char) bArr[i9 + 2];
        char c18 = (char) bArr[i9 + 3];
        char c19 = (char) bArr[i9 + 4];
        char c20 = (char) bArr[i9 + 5];
        char c21 = (char) bArr[i9 + 6];
        char c22 = (char) bArr[i9 + 7];
        char c23 = (char) bArr[i9 + 8];
        char c24 = (char) bArr[i9 + 9];
        char c25 = (char) bArr[i9 + 10];
        char c26 = (char) bArr[i9 + 11];
        char c27 = (char) bArr[i9 + 12];
        char c28 = (char) bArr[i9 + 13];
        char c29 = (char) bArr[i9 + 14];
        char c30 = (char) bArr[i9 + 15];
        char c31 = (char) bArr[i9 + 16];
        char c32 = (char) bArr[i9 + 17];
        if (c19 == '-' && c21 == '-' && ((c24 == ' ' || c24 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c10 = c26;
            c24 = c23;
            c30 = c29;
            c21 = c20;
            c13 = '0';
            c11 = '0';
        } else if (c19 == '-' && c22 == '-' && ((c24 == ' ' || c24 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c10 = c26;
            c24 = c23;
            c30 = c29;
            c11 = c20;
            c13 = '0';
            c22 = '0';
        } else if (c19 == '-' && c22 == '-' && ((c25 == ' ' || c25 == 'T') && c27 == ':' && c30 == ':')) {
            c12 = c31;
            c10 = c26;
            c22 = c23;
            c30 = c29;
            c11 = c20;
            c13 = '0';
            c25 = '0';
        } else {
            if (c19 == '-' && c22 == '-' && ((c25 == ' ' || c25 == 'T') && c28 == ':' && c30 == ':')) {
                c12 = c31;
                c10 = c27;
                c25 = c26;
                c22 = c23;
                c30 = c29;
                c11 = c20;
                c28 = '0';
            } else {
                if (c19 != '-' || c22 != '-' || ((c25 != ' ' && c25 != 'T') || c28 != ':' || c31 != ':')) {
                    return null;
                }
                c10 = c27;
                c25 = c26;
                c22 = c23;
                c28 = c29;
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
        byte[] bArr = this.f6203N;
        int i12 = this.f5918c;
        byte b2 = bArr[i12];
        byte b10 = bArr[i12 + 1];
        byte b11 = bArr[i12 + 2];
        byte b12 = bArr[i12 + 3];
        byte b13 = bArr[i12 + 4];
        byte b14 = bArr[i12 + 5];
        byte b15 = bArr[i12 + 6];
        byte b16 = bArr[i12 + 7];
        byte b17 = bArr[i12 + 8];
        byte b18 = bArr[i12 + 9];
        byte b19 = bArr[i12 + 10];
        byte b20 = bArr[i12 + 11];
        byte b21 = bArr[i12 + 12];
        byte b22 = bArr[i12 + 13];
        byte b23 = bArr[i12 + 14];
        byte b24 = bArr[i12 + 15];
        byte b25 = bArr[i12 + 16];
        byte b26 = bArr[i12 + 17];
        byte b27 = bArr[i12 + 18];
        if (!((b13 == 45 && b16 == 45 && ((b19 == 32 || b19 == 84) && b22 == 58 && b25 == 58)) || (b13 == 47 && b16 == 47 && ((b19 == 32 || b19 == 84) && b22 == 58 && b25 == 58))) || b2 < 48 || b2 > 57 || b10 < 48 || b10 > 57 || b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57) {
            return null;
        }
        int i13 = ((b2 - InterfaceC3351j.a.f6099d0) * 1000) + ((b10 - InterfaceC3351j.a.f6099d0) * 100) + ((b11 - InterfaceC3351j.a.f6099d0) * 10) + (b12 - InterfaceC3351j.a.f6099d0);
        if (b14 < 48 || b14 > 57 || b15 < 48 || b15 > 57) {
            return null;
        }
        int i14 = ((b14 - InterfaceC3351j.a.f6099d0) * 10) + (b15 - InterfaceC3351j.a.f6099d0);
        if (b17 < 48 || b17 > 57 || b18 < 48 || b18 > 57) {
            return null;
        }
        int i15 = ((b17 - InterfaceC3351j.a.f6099d0) * 10) + (b18 - InterfaceC3351j.a.f6099d0);
        if (b20 < 48 || b20 > 57 || b21 < 48 || b21 > 57) {
            return null;
        }
        int i16 = ((b20 - InterfaceC3351j.a.f6099d0) * 10) + b21 + InterfaceC3351j.a.f6084S;
        if (b23 < 48 || b23 > 57 || b24 < 48 || b24 > 57) {
            return null;
        }
        int i17 = ((b23 - InterfaceC3351j.a.f6099d0) * 10) + (b24 - InterfaceC3351j.a.f6099d0);
        if (b26 < 48 || b26 > 57 || b27 < 48 || b27 > 57) {
            return null;
        }
        int i18 = ((b26 - InterfaceC3351j.a.f6099d0) * 10) + b27 + InterfaceC3351j.a.f6084S;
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
        char c23;
        char c24;
        char c25;
        if (this.f5919d != '\"') {
            throw new JSONException("date only support string input");
        }
        if (i9 < 21 || i9 > 29) {
            throw new JSONException("illeal localdatetime string : " + mo6819e3());
        }
        byte[] bArr = this.f6203N;
        int i10 = this.f5918c;
        char c26 = (char) bArr[i10];
        char c27 = (char) bArr[i10 + 1];
        char c28 = (char) bArr[i10 + 2];
        char c29 = (char) bArr[i10 + 3];
        char c30 = (char) bArr[i10 + 4];
        char c31 = (char) bArr[i10 + 5];
        char c32 = (char) bArr[i10 + 6];
        char c33 = (char) bArr[i10 + 7];
        char c34 = (char) bArr[i10 + 8];
        char c35 = (char) bArr[i10 + 9];
        char c36 = (char) bArr[i10 + 10];
        char c37 = (char) bArr[i10 + 11];
        char c38 = (char) bArr[i10 + 12];
        char c39 = (char) bArr[i10 + 13];
        char c40 = (char) bArr[i10 + 14];
        char c41 = (char) bArr[i10 + 15];
        char c42 = (char) bArr[i10 + 16];
        char c43 = (char) bArr[i10 + 17];
        char c44 = (char) bArr[i10 + 18];
        char c45 = (char) bArr[i10 + 19];
        char c46 = '0';
        switch (i9) {
            case 21:
                c10 = (char) bArr[i10 + 20];
                c11 = c34;
                c12 = c35;
                c13 = c38;
                c14 = c37;
                c15 = c43;
                c16 = c44;
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                break;
            case 22:
                char c47 = (char) bArr[i10 + 20];
                c46 = (char) bArr[i10 + 21];
                c11 = c34;
                c12 = c35;
                c13 = c38;
                c14 = c37;
                c15 = c43;
                c16 = c44;
                c10 = c47;
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                break;
            case 23:
                char c48 = (char) bArr[i10 + 20];
                char c49 = (char) bArr[i10 + 21];
                c17 = (char) bArr[i10 + 22];
                c11 = c34;
                c12 = c35;
                c13 = c38;
                c14 = c37;
                c15 = c43;
                c16 = c44;
                c10 = c48;
                c46 = c49;
                c18 = '0';
                c19 = '0';
                c20 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                break;
            case 24:
                c24 = (char) bArr[i10 + 20];
                c11 = c34;
                c12 = c35;
                c13 = c38;
                c14 = c37;
                c15 = c43;
                c16 = c44;
                c46 = (char) bArr[i10 + 21];
                c17 = (char) bArr[i10 + 22];
                c19 = '0';
                c20 = '0';
                c22 = '0';
                c23 = '0';
                c18 = (char) bArr[i10 + 23];
                c10 = c24;
                c21 = '0';
                break;
            case 25:
                c24 = (char) bArr[i10 + 20];
                char c50 = (char) bArr[i10 + 21];
                c13 = c38;
                c15 = c43;
                c46 = c50;
                c17 = (char) bArr[i10 + 22];
                c18 = (char) bArr[i10 + 23];
                c20 = '0';
                c22 = '0';
                c23 = '0';
                c11 = c34;
                c12 = c35;
                c14 = c37;
                c16 = c44;
                c19 = (char) bArr[i10 + 24];
                c10 = c24;
                c21 = '0';
                break;
            case 26:
                char c51 = (char) bArr[i10 + 20];
                char c52 = (char) bArr[i10 + 21];
                char c53 = (char) bArr[i10 + 22];
                char c54 = (char) bArr[i10 + 23];
                c25 = (char) bArr[i10 + 24];
                c20 = (char) bArr[i10 + 25];
                c13 = c38;
                c15 = c43;
                c10 = c51;
                c46 = c52;
                c17 = c53;
                c18 = c54;
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c11 = c34;
                c12 = c35;
                c14 = c37;
                c16 = c44;
                c19 = c25;
                break;
            case 27:
                char c55 = (char) bArr[i10 + 20];
                char c56 = (char) bArr[i10 + 21];
                char c57 = (char) bArr[i10 + 22];
                char c58 = (char) bArr[i10 + 23];
                c25 = (char) bArr[i10 + 24];
                char c59 = (char) bArr[i10 + 25];
                c21 = (char) bArr[i10 + 26];
                c10 = c55;
                c13 = c38;
                c15 = c43;
                c46 = c56;
                c17 = c57;
                c18 = c58;
                c20 = c59;
                c22 = '0';
                c23 = '0';
                c11 = c34;
                c12 = c35;
                c14 = c37;
                c16 = c44;
                c19 = c25;
                break;
            case 28:
                char c60 = (char) bArr[i10 + 20];
                char c61 = (char) bArr[i10 + 21];
                char c62 = (char) bArr[i10 + 22];
                char c63 = (char) bArr[i10 + 23];
                char c64 = (char) bArr[i10 + 24];
                char c65 = (char) bArr[i10 + 25];
                char c66 = (char) bArr[i10 + 26];
                c13 = c38;
                c15 = c43;
                c46 = c61;
                c17 = c62;
                c18 = c63;
                c20 = c65;
                c23 = '0';
                c22 = (char) bArr[i10 + 27];
                c11 = c34;
                c12 = c35;
                c14 = c37;
                c16 = c44;
                c10 = c60;
                c19 = c64;
                c21 = c66;
                break;
            default:
                char c67 = (char) bArr[i10 + 20];
                char c68 = (char) bArr[i10 + 21];
                char c69 = (char) bArr[i10 + 22];
                char c70 = (char) bArr[i10 + 23];
                char c71 = (char) bArr[i10 + 24];
                char c72 = (char) bArr[i10 + 25];
                char c73 = (char) bArr[i10 + 26];
                char c74 = (char) bArr[i10 + 27];
                c23 = (char) bArr[i10 + 28];
                c10 = c67;
                c13 = c38;
                c15 = c43;
                c18 = c70;
                c11 = c34;
                c12 = c35;
                c14 = c37;
                c16 = c44;
                c19 = c71;
                c46 = c68;
                c17 = c69;
                c20 = c72;
                c21 = c73;
                c22 = c74;
                break;
        }
        char c75 = c10;
        if (c30 != '-' || c33 != '-' || ((c36 != ' ' && c36 != 'T') || c39 != ':' || c42 != ':' || c45 != '.')) {
            return null;
        }
        LocalDateTime localDateTimeM7930b = C3746t.m7930b(c26, c27, c28, c29, c31, c32, c11, c12, c14, c13, c40, c41, c15, c16, c75, c46, c17, c18, c19, c20, c21, c22, c23);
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        if (b11 == 58 && b14 == 58 && b17 == 46 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                    int i12 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
                    if (b18 >= 48 && b18 <= 57) {
                        int i13 = (b18 - InterfaceC3351j.a.f6099d0) * 100000000;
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        byte b19 = bArr[i9 + 10];
        if (b11 == 58 && b14 == 58 && b17 == 46 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                    int i12 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
                    if (b18 >= 48 && b18 <= 57 && b19 >= 48 && b19 <= 57) {
                        int i13 = (((b18 - InterfaceC3351j.a.f6099d0) * 100) + ((b19 - InterfaceC3351j.a.f6099d0) * 10)) * 1000000;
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        byte b19 = bArr[i9 + 10];
        byte b20 = bArr[i9 + 11];
        if (b11 == 58 && b14 == 58 && b17 == 46 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                    int i12 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
                    if (b18 >= 48 && b18 <= 57 && b19 >= 48 && b19 <= 57 && b20 >= 48 && b20 <= 57) {
                        int i13 = (((b18 - InterfaceC3351j.a.f6099d0) * 100) + ((b19 - InterfaceC3351j.a.f6099d0) * 10) + (b20 - InterfaceC3351j.a.f6099d0)) * 1000000;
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        byte b17 = bArr[i9 + 8];
        byte b18 = bArr[i9 + 9];
        byte b19 = bArr[i9 + 10];
        byte b20 = bArr[i9 + 11];
        byte b21 = bArr[i9 + 12];
        byte b22 = bArr[i9 + 13];
        byte b23 = bArr[i9 + 14];
        byte b24 = bArr[i9 + 15];
        byte b25 = bArr[i9 + 16];
        byte b26 = bArr[i9 + 17];
        if (b11 != 58 || b14 != 58 || b17 != 46) {
            return null;
        }
        if (b2 < 48 || b2 > 57 || b10 < 48 || b10 > 57) {
            return null;
        }
        int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
        if (b12 < 48 || b12 > 57 || b13 < 48 || b13 > 57) {
            return null;
        }
        int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
        if (b15 < 48 || b15 > 57 || b16 < 48 || b16 > 57) {
            return null;
        }
        int i12 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
        if (b18 < 48 || b18 > 57 || b19 < 48 || b19 > 57 || b20 < 48 || b20 > 57 || b21 < 48 || b21 > 57 || b22 < 48 || b22 > 57 || b23 < 48 || b23 > 57 || b24 < 48 || b24 > 57 || b25 < 48 || b25 > 57 || b26 < 48 || b26 > 57) {
            return null;
        }
        int i13 = ((b18 - InterfaceC3351j.a.f6099d0) * 100000000) + ((b19 - InterfaceC3351j.a.f6099d0) * 10000000) + ((b20 - InterfaceC3351j.a.f6099d0) * 1000000) + ((b21 - InterfaceC3351j.a.f6099d0) * 100000) + ((b22 - InterfaceC3351j.a.f6099d0) * 10000) + ((b23 - InterfaceC3351j.a.f6099d0) * 1000) + ((b24 + InterfaceC3351j.a.f6084S) * 100) + ((b25 + InterfaceC3351j.a.f6084S) * 10) + b26 + InterfaceC3351j.a.f6084S;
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        if (b11 == 58 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        byte b2 = bArr[i9];
        byte b10 = bArr[i9 + 1];
        byte b11 = bArr[i9 + 2];
        byte b12 = bArr[i9 + 3];
        byte b13 = bArr[i9 + 4];
        byte b14 = bArr[i9 + 5];
        byte b15 = bArr[i9 + 6];
        byte b16 = bArr[i9 + 7];
        if (b11 == 58 && b14 == 58 && b2 >= 48 && b2 <= 57 && b10 >= 48 && b10 <= 57) {
            int i10 = ((b2 - InterfaceC3351j.a.f6099d0) * 10) + (b10 - InterfaceC3351j.a.f6099d0);
            if (b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57) {
                int i11 = ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
                if (b15 >= 48 && b15 <= 57 && b16 >= 48 && b16 <= 57) {
                    int i12 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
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
        byte b2 = this.f5919d;
        if (b2 != 34 && b2 != 39) {
            throw new JSONException("date only support string input");
        }
        int i12 = this.f5918c;
        if (i12 + 18 >= this.f6206Q) {
            this.f5923h = true;
            return 0L;
        }
        byte[] bArr = this.f6203N;
        byte b10 = bArr[i12];
        byte b11 = bArr[i12 + 1];
        byte b12 = bArr[i12 + 2];
        byte b13 = bArr[i12 + 3];
        byte b14 = bArr[i12 + 4];
        byte b15 = bArr[i12 + 5];
        byte b16 = bArr[i12 + 6];
        byte b17 = bArr[i12 + 7];
        byte b18 = bArr[i12 + 8];
        byte b19 = bArr[i12 + 9];
        byte b20 = bArr[i12 + 10];
        byte b21 = bArr[i12 + 11];
        byte b22 = bArr[i12 + 12];
        byte b23 = bArr[i12 + 13];
        byte b24 = bArr[i12 + 14];
        byte b25 = bArr[i12 + 15];
        byte b26 = bArr[i12 + 16];
        byte b27 = bArr[i12 + 17];
        byte b28 = bArr[i12 + 18];
        if ((b14 != 45 || b17 != 45 || ((b20 != 32 && b20 != 84) || b23 != 58 || b26 != 58)) && (b14 != 47 || b17 != 47 || ((b20 != 32 && b20 != 84) || b23 != 58 || b26 != 58))) {
            this.f5923h = true;
            return 0L;
        }
        if (b10 < 48 || b10 > 57 || b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57 || b13 < 48 || b13 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i13 = ((b10 - InterfaceC3351j.a.f6099d0) * 1000) + ((b11 - InterfaceC3351j.a.f6099d0) * 100) + ((b12 - InterfaceC3351j.a.f6099d0) * 10) + (b13 - InterfaceC3351j.a.f6099d0);
        if (b15 < 48 || b15 > 57 || b16 < 48 || b16 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i14 = ((b15 - InterfaceC3351j.a.f6099d0) * 10) + (b16 - InterfaceC3351j.a.f6099d0);
        if (b18 < 48 || b18 > 57 || b19 < 48 || b19 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i15 = ((b18 - InterfaceC3351j.a.f6099d0) * 10) + (b19 - InterfaceC3351j.a.f6099d0);
        if (b21 < 48 || b21 > 57 || b22 < 48 || b22 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i16 = ((b21 - InterfaceC3351j.a.f6099d0) * 10) + (b22 - InterfaceC3351j.a.f6099d0);
        if (b24 < 48 || b24 > 57 || b25 < 48 || b25 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i17 = ((b24 - InterfaceC3351j.a.f6099d0) * 10) + (b25 - InterfaceC3351j.a.f6099d0);
        if (b27 < 48 || b27 > 57 || b28 < 48 || b28 > 57) {
            this.f5923h = true;
            return 0L;
        }
        int i18 = ((b27 + InterfaceC3351j.a.f6084S) * 10) + b28 + InterfaceC3351j.a.f6084S;
        if (i13 == 0 && i14 == 0 && i15 == 0) {
            i9 = 1970;
            i10 = 1;
            i11 = 1;
        } else {
            i9 = i13;
            i10 = i14;
            i11 = i15;
        }
        if (bArr[i12 + 19] != b2) {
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
        byte[] bArr = this.f6203N;
        int i9 = this.f5918c;
        if (bArr[i9] != 117 || bArr[i9 + 1] != 108 || bArr[i9 + 2] != 108) {
            throw new JSONException("json syntax error, not match null" + this.f5918c);
        }
        if (i9 + 3 == this.f6206Q) {
            this.f5919d = (char) 26;
        } else {
            this.f5919d = (char) bArr[i9 + 3];
        }
        this.f5918c = i9 + 4;
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c;
            if (i10 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr2 = this.f6203N;
                this.f5918c = i10 + 1;
                this.f5919d = (char) bArr2[i10];
            }
        }
        boolean z9 = c10 == ',';
        this.f5920e = z9;
        if (!z9) {
            return;
        }
        int i11 = this.f5918c;
        if (i11 >= this.f6206Q) {
            this.f5919d = (char) 26;
        } else {
            byte[] bArr3 = this.f6203N;
            this.f5918c = i11 + 1;
            this.f5919d = (char) bArr3[i11];
        }
        while (true) {
            char c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                return;
            }
            int i12 = this.f5918c;
            if (i12 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr4 = this.f6203N;
                this.f5918c = i12 + 1;
                this.f5919d = (char) bArr4[i12];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo6788V0() {
        int i9;
        return this.f5919d == 'n' && (i9 = this.f5918c) < this.f6206Q && this.f6203N[i9] == 117;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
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
        int i12 = this.f6206Q;
        if (i11 < i12) {
            byte[] bArr = this.f6203N;
            if (bArr[i10] != 117 || bArr[i10 + 1] != 108 || bArr[i10 + 2] != 108) {
                if (i10 + 1 < i12) {
                    byte[] bArr2 = this.f6203N;
                    if (bArr2[i10] == 101 && bArr2[i10 + 1] == 119) {
                        if (i10 + 3 == i12) {
                            this.f5919d = (char) 26;
                        } else {
                            this.f5919d = (char) bArr2[i10 + 2];
                        }
                        this.f5918c = i10 + 3;
                        while (true) {
                            c10 = this.f5919d;
                            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                                break;
                            }
                            int i13 = this.f5918c;
                            if (i13 >= this.f6206Q) {
                                this.f5919d = (char) 26;
                            } else {
                                byte[] bArr3 = this.f6203N;
                                this.f5918c = i13 + 1;
                                this.f5919d = (char) bArr3[i13];
                            }
                        }
                        int i14 = this.f5918c;
                        int i15 = i14 + 4;
                        int i16 = this.f6206Q;
                        if (i15 < i16 && c10 == 'D') {
                            byte[] bArr4 = this.f6203N;
                            if (bArr4[i14] == 97 && bArr4[i14 + 1] == 116 && bArr4[i14 + 2] == 101) {
                                if (i14 + 3 == i16) {
                                    this.f5919d = (char) 26;
                                } else {
                                    this.f5919d = (char) bArr4[i14 + 3];
                                }
                                this.f5918c = i14 + 4;
                                while (true) {
                                    c11 = this.f5919d;
                                    if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                                        break;
                                    }
                                    int i17 = this.f5918c;
                                    if (i17 >= this.f6206Q) {
                                        this.f5919d = (char) 26;
                                    } else {
                                        byte[] bArr5 = this.f6203N;
                                        this.f5918c = i17 + 1;
                                        this.f5919d = (char) bArr5[i17];
                                    }
                                }
                                if (c11 != '(' || (i9 = this.f5918c) >= this.f6206Q) {
                                    throw new JSONException("json syntax error, not match new Date" + this.f5918c);
                                }
                                byte[] bArr6 = this.f6203N;
                                this.f5918c = i9 + 1;
                                this.f5919d = (char) bArr6[i9];
                                while (true) {
                                    char c14 = this.f5919d;
                                    if (c14 > ' ' || ((1 << c14) & JSONReader.f5910M) == 0) {
                                        break;
                                    }
                                    int i18 = this.f5918c;
                                    if (i18 >= this.f6206Q) {
                                        this.f5919d = (char) 26;
                                    } else {
                                        byte[] bArr7 = this.f6203N;
                                        this.f5918c = i18 + 1;
                                        this.f5919d = (char) bArr7[i18];
                                    }
                                }
                                long jMo6890z2 = mo6890z2();
                                if (this.f5919d != ')') {
                                    throw new JSONException("json syntax error, not match new Date" + this.f5918c);
                                }
                                int i19 = this.f5918c;
                                if (i19 >= this.f6206Q) {
                                    this.f5919d = (char) 26;
                                } else {
                                    byte[] bArr8 = this.f6203N;
                                    this.f5918c = i19 + 1;
                                    this.f5919d = (char) bArr8[i19];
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
                this.f5919d = (char) bArr[i10 + 3];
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
            if (i20 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr9 = this.f6203N;
                this.f5918c = i20 + 1;
                this.f5919d = (char) bArr9[i20];
            }
        }
        boolean z9 = c12 == ',';
        this.f5920e = z9;
        if (z9) {
            int i21 = this.f5918c;
            if (i21 == this.f6206Q) {
                c13 = 26;
            } else {
                byte[] bArr10 = this.f6203N;
                this.f5918c = i21 + 1;
                c13 = (char) bArr10[i21];
            }
            this.f5919d = c13;
            while (true) {
                char c15 = this.f5919d;
                if (c15 > ' ' || ((1 << c15) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i22 = this.f5918c;
                if (i22 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr11 = this.f6203N;
                    this.f5918c = i22 + 1;
                    this.f5919d = (char) bArr11[i22];
                }
            }
        }
        return date;
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x0127, code lost:
    
        if (r5 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0129, code lost:
    
        r6 = -r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x012a, code lost:
    
        r19.f5927l = (short) r6;
        r19.f5926k = 2;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: X2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6796X2(InterfaceC3470ga interfaceC3470ga, boolean z9) {
        char c10;
        boolean z10;
        char c11;
        int i9;
        byte b2;
        this.f5923h = false;
        this.f5924i = false;
        this.f5929n = 0;
        this.f5930o = 0;
        this.f5931p = 0;
        this.f5932q = 0;
        this.f5925j = false;
        this.f5927l = (short) 0;
        this.f5928m = (byte) 0;
        char c12 = this.f5919d;
        if (c12 == '\"' || c12 == '\'') {
            byte[] bArr = this.f6203N;
            int i10 = this.f5918c;
            this.f5918c = i10 + 1;
            this.f5919d = (char) bArr[i10];
        } else {
            c12 = 0;
        }
        int i11 = this.f5918c;
        if (this.f5919d == '-') {
            this.f5925j = true;
            byte[] bArr2 = this.f6203N;
            this.f5918c = i11 + 1;
            this.f5919d = (char) bArr2[i11];
        }
        this.f5926k = (byte) 1;
        boolean z11 = false;
        while (true) {
            c10 = this.f5919d;
            if (c10 < '0' || c10 > '9') {
                break;
            }
            if (!z11) {
                int i12 = this.f5932q;
                int i13 = (i12 * 10) + (c10 - '0');
                if (i13 < i12) {
                    z11 = true;
                } else {
                    this.f5932q = i13;
                }
            }
            byte[] bArr3 = this.f6203N;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = (char) bArr3[i14];
        }
        if (c10 == '.') {
            this.f5926k = (byte) 2;
            byte[] bArr4 = this.f6203N;
            int i15 = this.f5918c;
            this.f5918c = i15 + 1;
            this.f5919d = (char) bArr4[i15];
            while (true) {
                char c13 = this.f5919d;
                if (c13 < '0' || c13 > '9') {
                    break;
                }
                if (!z11) {
                    int i16 = this.f5932q;
                    int i17 = (i16 * 10) + (c13 - '0');
                    if (i17 < i16) {
                        z11 = true;
                    } else {
                        this.f5932q = i17;
                    }
                }
                this.f5928m = (byte) (this.f5928m + 1);
                byte[] bArr5 = this.f6203N;
                int i18 = this.f5918c;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr5[i18];
            }
        }
        if (z11) {
            m6877v(this.f6203N, this.f5925j ? i11 : i11 - 1, this.f5918c - 1);
        }
        char c14 = this.f5919d;
        if (c14 == 'e' || c14 == 'E') {
            byte[] bArr6 = this.f6203N;
            int i19 = this.f5918c;
            int i20 = i19 + 1;
            this.f5918c = i20;
            char c15 = (char) bArr6[i19];
            this.f5919d = c15;
            if (c15 == '-') {
                this.f5918c = i19 + 2;
                this.f5919d = (char) bArr6[i20];
                z10 = true;
            } else {
                if (c15 == '+') {
                    this.f5918c = i19 + 2;
                    this.f5919d = (char) bArr6[i20];
                }
                z10 = false;
            }
            int i21 = 0;
            while (true) {
                char c16 = this.f5919d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                i21 = (i21 * 10) + (c16 - '0');
                if (i21 > 1023) {
                    throw new JSONException("too large exp value : " + i21);
                }
                byte[] bArr7 = this.f6203N;
                int i22 = this.f5918c;
                this.f5918c = i22 + 1;
                this.f5919d = (char) bArr7[i22];
            }
        }
        int i23 = this.f5918c;
        int i24 = i23 - i11;
        if (i23 == i11) {
            char c17 = this.f5919d;
            if (c17 == 'n') {
                byte[] bArr8 = this.f6203N;
                int i25 = i23 + 1;
                this.f5918c = i25;
                if (bArr8[i23] == 117) {
                    int i26 = i23 + 2;
                    this.f5918c = i26;
                    if (bArr8[i25] == 108) {
                        int i27 = i23 + 3;
                        this.f5918c = i27;
                        if (bArr8[i26] == 108) {
                            this.f5923h = true;
                            this.f5926k = (byte) 5;
                            this.f5918c = i23 + 4;
                            this.f5919d = (char) bArr8[i27];
                        }
                    }
                }
            } else if (c17 == 't') {
                byte[] bArr9 = this.f6203N;
                int i28 = i23 + 1;
                this.f5918c = i28;
                if (bArr9[i23] == 114) {
                    int i29 = i23 + 2;
                    this.f5918c = i29;
                    if (bArr9[i28] == 117) {
                        int i30 = i23 + 3;
                        this.f5918c = i30;
                        if (bArr9[i29] == 101) {
                            this.f5924i = true;
                            this.f5926k = (byte) 4;
                            this.f5918c = i23 + 4;
                            this.f5919d = (char) bArr9[i30];
                        }
                    }
                }
            } else if (c17 == 'f') {
                byte[] bArr10 = this.f6203N;
                int i31 = i23 + 1;
                this.f5918c = i31;
                if (bArr10[i23] == 97) {
                    int i32 = i23 + 2;
                    this.f5918c = i32;
                    if (bArr10[i31] == 108) {
                        int i33 = i23 + 3;
                        this.f5918c = i33;
                        if (bArr10[i32] == 115) {
                            int i34 = i23 + 4;
                            this.f5918c = i34;
                            if (bArr10[i33] == 101) {
                                this.f5924i = false;
                                this.f5926k = (byte) 4;
                                this.f5918c = i23 + 5;
                                this.f5919d = (char) bArr10[i34];
                            }
                        }
                    }
                }
            } else if (c17 == '{' && c12 == 0) {
                this.f5934s = mo6802Z2();
                this.f5926k = (byte) 6;
                return;
            } else if (c17 == '[' && c12 == 0) {
                this.f5934s = mo6805a2();
                this.f5926k = (byte) 7;
                return;
            }
        }
        if (c12 != 0) {
            if (this.f5919d != c12) {
                this.f5918c--;
                this.f5919d = c12;
                mo7360y3();
                this.f5926k = (byte) 3;
                return;
            }
            byte[] bArr11 = this.f6203N;
            int i35 = this.f5918c;
            this.f5918c = i35 + 1;
            this.f5919d = (char) bArr11[i35];
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i36 = this.f5918c;
            if (i36 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr12 = this.f6203N;
                this.f5918c = i36 + 1;
                this.f5919d = (char) bArr12[i36];
            }
        }
        boolean z12 = c11 == ',';
        this.f5920e = z12;
        if (z12) {
            byte[] bArr13 = this.f6203N;
            int i37 = this.f5918c;
            int i38 = i37 + 1;
            this.f5918c = i38;
            this.f5919d = (char) bArr13[i37];
            if (i38 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                while (true) {
                    char c18 = this.f5919d;
                    if (c18 > ' ' || ((1 << c18) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i39 = this.f5918c;
                    if (i39 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr14 = this.f6203N;
                        this.f5918c = i39 + 1;
                        this.f5919d = (char) bArr14[i39];
                    }
                }
            }
        }
        if (!z9 && ((b2 = this.f5926k) == 1 || b2 == 2)) {
            interfaceC3470ga.mo7546e(this.f6203N, i11 - 1, i24);
            return;
        }
        if (this.f5926k == 1) {
            int i40 = this.f5930o;
            if (i40 == 0 && i40 == 0 && this.f5931p == 0 && (i9 = this.f5932q) != Integer.MIN_VALUE) {
                if (this.f5925j) {
                    i9 = -i9;
                }
                interfaceC3470ga.accept(i9);
                return;
            } else if (i40 == 0 && i40 == 0) {
                long j9 = this.f5932q & 4294967295L;
                long j10 = 4294967295L & this.f5931p;
                if (j10 >= -2147483648L && j10 <= 2147483647L) {
                    long j11 = (j10 << 32) + j9;
                    if (this.f5925j) {
                        j11 = -j11;
                    }
                    interfaceC3470ga.accept(j11);
                    return;
                }
            }
        }
        interfaceC3470ga.mo7547f(m6744A0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r4 == 34) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        if (r4 != 39) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r13 = r17.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if ((r13 + 5) < r17.f6206Q) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        r14 = r17.f6203N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005f, code lost:
    
        if (r14[r13 + 1] != 36) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        if (r14[r13 + 2] != 114) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006f, code lost:
    
        if (r14[r13 + 3] != 101) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0077, code lost:
    
        if (r14[r13 + 4] != 102) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x007d, code lost:
    
        if (r14[r13 + 5] == r4) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0080, code lost:
    
        r13 = r13 + 6;
        r17.f5918c = r13;
        r17.f5919d = (char) r14[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        r2 = r17.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        if (r2 > ' ') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        r2 = r17.f5918c + 1;
        r17.f5918c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        if (r2 < r17.f6204O) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
    
        r17.f5919d = (char) r17.f6203N[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if (r2 == ':') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b3, code lost:
    
        r2 = r17.f6203N;
        r13 = r17.f5918c + 1;
        r17.f5918c = r13;
        r17.f5919d = (char) r2[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bf, code lost:
    
        r2 = r17.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c1, code lost:
    
        if (r2 > 32) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c8, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ca, code lost:
    
        r2 = r17.f5918c + 1;
        r17.f5918c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d1, code lost:
    
        if (r2 < r17.f6204O) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d7, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d8, code lost:
    
        r17.f5919d = (char) r17.f6203N[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e0, code lost:
    
        if (r2 == r4) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e2, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e7, code lost:
    
        r17.f6211V = r17.f5918c;
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ef, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        r17.f5918c = r1;
        r17.f5919d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f4, code lost:
    
        return false;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6797Y0() {
        if (this.f5919d != '{') {
            return false;
        }
        int i9 = this.f5918c;
        this.f5919d = (char) this.f6203N[i9];
        while (true) {
            byte b2 = this.f5919d;
            if (b2 > 32 || ((1 << b2) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6204O) {
                this.f5918c = i9;
                this.f5919d = '{';
                return false;
            }
            this.f5919d = (char) this.f6203N[i10];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee  */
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
            byte[] bArr = this.f6203N;
            int i11 = this.f5918c;
            int i12 = i11 + 1;
            this.f5918c = i12;
            char c12 = (char) bArr[i11];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i12 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i11 + 2;
                    this.f5919d = (char) bArr[i12];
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
            byte[] bArr2 = this.f6203N;
            this.f5918c = i13 + 1;
            this.f5919d = (char) bArr2[i13];
            i9 = Integer.MIN_VALUE;
        } else {
            if (c13 == '+') {
                byte[] bArr3 = this.f6203N;
                this.f5918c = i13 + 1;
                this.f5919d = (char) bArr3[i13];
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
            if (i17 == this.f6206Q) {
                this.f5919d = (char) 26;
                this.f5918c = i17 + 1;
                break;
            } else {
                byte[] bArr4 = this.f6203N;
                this.f5918c = i17 + 1;
                this.f5919d = (char) bArr4[i17];
            }
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            byte[] bArr5 = this.f6203N;
            int i18 = this.f5918c;
            this.f5918c = i18 + 1;
            this.f5919d = (char) bArr5[i18];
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
                if (i22 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    this.f5918c = i22 + 1;
                    break;
                } else {
                    byte[] bArr6 = this.f6203N;
                    this.f5918c = i22 + 1;
                    this.f5919d = (char) bArr6[i22];
                }
            }
        }
        if (z10) {
            int i23 = this.f5925j ? i13 : i13 - 1;
            if ((this.f5928m > 0 ? this.f5918c - 2 : this.f5918c - 1) - i23 > 38) {
                this.f5926k = (byte) 8;
                this.f5933r = new String(this.f6203N, i23, (this.f5918c - 1) - i23);
            } else {
                m6877v(this.f6203N, i23, this.f5918c - 1);
            }
        } else {
            this.f5932q = -this.f5932q;
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            byte[] bArr7 = this.f6203N;
            int i24 = this.f5918c;
            int i25 = i24 + 1;
            this.f5918c = i25;
            char c17 = (char) bArr7[i24];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i24 + 2;
                this.f5919d = (char) bArr7[i25];
                i10 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i24 + 2;
                    this.f5919d = (char) bArr7[i25];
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
                if (i26 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    break;
                } else {
                    byte[] bArr8 = this.f6203N;
                    this.f5918c = i26 + 1;
                    this.f5919d = (char) bArr8[i26];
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
                byte[] bArr9 = this.f6203N;
                int i28 = i27 + 1;
                this.f5918c = i28;
                if (bArr9[i27] == 117) {
                    int i29 = i27 + 2;
                    this.f5918c = i29;
                    if (bArr9[i28] == 108) {
                        int i30 = i27 + 3;
                        this.f5918c = i30;
                        if (bArr9[i29] == 108) {
                            this.f5923h = true;
                            this.f5926k = (byte) 5;
                            if (i30 == this.f6206Q) {
                                this.f5919d = (char) 26;
                                this.f5918c = i27 + 4;
                            } else {
                                this.f5918c = i27 + 4;
                                this.f5919d = (char) bArr9[i30];
                            }
                        }
                    }
                }
            } else if (c19 == 't') {
                byte[] bArr10 = this.f6203N;
                int i31 = i27 + 1;
                this.f5918c = i31;
                if (bArr10[i27] == 114) {
                    int i32 = i27 + 2;
                    this.f5918c = i32;
                    if (bArr10[i31] == 117) {
                        int i33 = i27 + 3;
                        this.f5918c = i33;
                        if (bArr10[i32] == 101) {
                            this.f5924i = true;
                            this.f5926k = (byte) 4;
                            if (i33 == this.f6206Q) {
                                this.f5919d = (char) 26;
                                this.f5918c = i27 + 4;
                            } else {
                                this.f5918c = i27 + 4;
                                this.f5919d = (char) bArr10[i33];
                            }
                        }
                    }
                }
            } else if (c19 == 'f') {
                byte[] bArr11 = this.f6203N;
                int i34 = i27 + 1;
                this.f5918c = i34;
                if (bArr11[i27] == 97) {
                    int i35 = i27 + 2;
                    this.f5918c = i35;
                    if (bArr11[i34] == 108) {
                        int i36 = i27 + 3;
                        this.f5918c = i36;
                        if (bArr11[i35] == 115) {
                            int i37 = i27 + 4;
                            this.f5918c = i37;
                            if (bArr11[i36] == 101) {
                                this.f5924i = false;
                                this.f5926k = (byte) 4;
                                if (i37 == this.f6206Q) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i27 + 5;
                                } else {
                                    this.f5918c = i27 + 5;
                                    this.f5919d = (char) bArr11[i37];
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
                mo7360y3();
                this.f5926k = (byte) 3;
                return;
            }
            int i38 = this.f5918c;
            if (i38 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr12 = this.f6203N;
                this.f5918c = i38 + 1;
                this.f5919d = (char) bArr12[i38];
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
            if (i39 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr13 = this.f6203N;
                this.f5918c = i39 + 1;
                this.f5919d = (char) bArr13[i39];
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i40 = this.f5918c;
            if (i40 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr14 = this.f6203N;
                this.f5918c = i40 + 1;
                this.f5919d = (char) bArr14[i40];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (!z11) {
            return;
        }
        int i41 = this.f5918c;
        if (i41 >= this.f6206Q) {
            this.f5919d = (char) 26;
            return;
        }
        byte[] bArr15 = this.f6203N;
        this.f5918c = i41 + 1;
        this.f5919d = (char) bArr15[i41];
        while (true) {
            char c21 = this.f5919d;
            if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                return;
            }
            int i42 = this.f5918c;
            if (i42 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr16 = this.f6203N;
                this.f5918c = i42 + 1;
                this.f5919d = (char) bArr16[i42];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo6813c3() {
        byte[] bArr;
        char c10;
        if (this.f5919d != '/') {
            throw new JSONException("illegal pattern");
        }
        int i9 = this.f5918c;
        do {
            bArr = this.f6203N;
            if (((char) bArr[i9]) == '/') {
                break;
            }
            i9++;
        } while (i9 < this.f6206Q);
        int i10 = this.f5918c;
        String str = new String(bArr, i10, i9 - i10, StandardCharsets.UTF_8);
        int i11 = i9 + 1;
        int i12 = this.f6206Q;
        if (i11 == i12) {
            this.f5918c = i12;
            this.f5919d = (char) 26;
            return str;
        }
        byte b2 = this.f6203N[i11];
        while (true) {
            c10 = (char) b2;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            i11++;
            b2 = this.f6203N[i11];
        }
        boolean z9 = c10 == ',';
        this.f5920e = z9;
        if (!z9) {
            this.f5918c = i11 + 1;
            this.f5919d = c10;
            return str;
        }
        byte[] bArr2 = this.f6203N;
        this.f5918c = i11 + 2;
        this.f5919d = (char) bArr2[i11 + 1];
        while (true) {
            char c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i13 = this.f5918c;
            if (i13 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr3 = this.f6203N;
                this.f5918c = i13 + 1;
                this.f5919d = (char) bArr3[i13];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i9 = this.f6213X;
        if (i9 != -1) {
            C3359l.m7336v(i9, this.f6203N);
        }
        InputStream inputStream = this.f6212W;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        if (r1 != '}') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0048, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r1 != r14.f6206Q) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r11 = r14.f6203N;
        r14.f5918c = r1 + 1;
        r14.f5919d = (char) r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r1 > ' ') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r1 < r14.f6206Q) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r11 = r14.f6203N;
        r14.f5918c = r1 + 1;
        r14.f5919d = (char) r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r1 != ',') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        r14.f5920e = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if (r10 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        r1 = r14.f6203N;
        r10 = r14.f5918c;
        r11 = r10 + 1;
        r14.f5918c = r11;
        r14.f5919d = (char) r1[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        if (r11 < r14.f6206Q) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        if (r1 > ' ') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
    
        if (r1 < r14.f6206Q) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
    
        r10 = r14.f6203N;
        r14.f5918c = r1 + 1;
        r14.f5919d = (char) r10[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ba, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d2, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("illegal reference : " + r0);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: d3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6816d3() {
        int i9 = this.f6211V;
        if (i9 == this.f6206Q) {
            return null;
        }
        byte[] bArr = this.f6203N;
        this.f5918c = i9 + 1;
        this.f5919d = (char) bArr[i9];
        String strMo6819e3 = mo6819e3();
        while (true) {
            char c10 = this.f5919d;
            boolean z9 = true;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6204O) {
                this.f5919d = (char) 26;
                return strMo6819e3;
            }
            this.f5919d = (char) this.f6203N[i10];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo6819e3() {
        String str;
        int i9;
        byte b2 = this.f5919d;
        byte b10 = 34;
        if (b2 != 34 && b2 != 39) {
            if (b2 != 43 && b2 != 45) {
                if (b2 == 91) {
                    return m6883w3(mo6805a2());
                }
                if (b2 != 102) {
                    if (b2 == 110) {
                        mo6787U2();
                        return null;
                    }
                    if (b2 != 116) {
                        if (b2 == 123) {
                            return m6886x3(mo6802Z2());
                        }
                        switch (b2) {
                            case 48:
                            case 49:
                            case 50:
                            case 51:
                            case 52:
                            case 53:
                            case 54:
                            case 55:
                            case 56:
                            case 57:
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
        int i10 = this.f5918c;
        this.f5922g = false;
        int i11 = i10;
        int i12 = 0;
        boolean z9 = true;
        while (i11 < this.f6206Q) {
            byte[] bArr = this.f6203N;
            byte b11 = bArr[i11];
            if (b11 == 92) {
                this.f5922g = true;
                int i13 = i11 + 1;
                byte b12 = bArr[i13];
                if (b12 == 117) {
                    i13 = i11 + 5;
                } else if (b12 == 120) {
                    i13 = i11 + 3;
                }
                i11 = i13 + 1;
            } else if (b11 < 0) {
                switch ((b11 & 255) >> 4) {
                    case 12:
                    case 13:
                        i11 += 2;
                        break;
                    case 14:
                        i11 += 3;
                        break;
                    default:
                        if ((b11 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i11);
                        }
                        i11 += 4;
                        i12++;
                        break;
                }
                z9 = false;
            } else {
                if (b11 == b2) {
                    if (this.f5922g) {
                        char[] cArr = new char[i12];
                        int i14 = 0;
                        while (true) {
                            byte[] bArr2 = this.f6203N;
                            byte b13 = bArr2[i10];
                            if (b13 != 92) {
                                if (b13 != b10) {
                                    if (b13 < 0) {
                                        switch ((b13 & 255) >> 4) {
                                            case 12:
                                            case 13:
                                                int i15 = i10 + 1;
                                                i10 += 2;
                                                cArr[i14] = (char) ((bArr2[i15] & InterfaceC3351j.a.f6103f0) | ((b13 & 31) << 6));
                                                break;
                                            case 14:
                                                int i16 = i10 + 2;
                                                byte b14 = bArr2[i10 + 1];
                                                i10 += 3;
                                                cArr[i14] = (char) (((b14 & InterfaceC3351j.a.f6103f0) << 6) | ((b13 & 15) << 12) | (bArr2[i16] & InterfaceC3351j.a.f6103f0));
                                                break;
                                            default:
                                                if ((b13 >> 3) != -2) {
                                                    throw new JSONException("malformed input around byte " + i10);
                                                }
                                                byte b15 = bArr2[i10 + 1];
                                                int i17 = i10 + 3;
                                                byte b16 = bArr2[i10 + 2];
                                                i10 += 4;
                                                byte b17 = bArr2[i17];
                                                int i18 = (((b13 << 18) ^ (b15 << JSONReader.f5907J)) ^ (b16 << 6)) ^ (b17 ^ 3678080);
                                                if ((b15 & InterfaceC3351j.a.f6080O) != 128 || (b16 & InterfaceC3351j.a.f6080O) != 128 || (b17 & InterfaceC3351j.a.f6080O) != 128 || i18 < 65536 || i18 >= 1114112) {
                                                    break;
                                                } else {
                                                    int i19 = i14 + 1;
                                                    cArr[i14] = (char) ((i18 >>> 10) + 55232);
                                                    cArr[i19] = (char) ((i18 & 1023) + 56320);
                                                    i14 = i19;
                                                    break;
                                                }
                                                break;
                                        }
                                    } else {
                                        cArr[i14] = (char) b13;
                                        i10++;
                                    }
                                } else {
                                    str = new String(cArr);
                                    i11 = i10;
                                }
                            } else {
                                int i20 = i10 + 1;
                                byte bM6732i0 = bArr2[i20];
                                if (bM6732i0 != b10 && bM6732i0 != 92) {
                                    if (bM6732i0 == 117) {
                                        byte b18 = bArr2[i10 + 2];
                                        byte b19 = bArr2[i10 + 3];
                                        byte b20 = bArr2[i10 + 4];
                                        i9 = i10 + 5;
                                        bM6732i0 = JSONReader.m6732i0(b18, b19, b20, bArr2[i9]);
                                    } else if (bM6732i0 != 120) {
                                        bM6732i0 = JSONReader.m6729c0(bM6732i0);
                                    } else {
                                        byte b21 = bArr2[i10 + 2];
                                        i9 = i10 + 3;
                                        bM6732i0 = JSONReader.m6730f0(b21, bArr2[i9]);
                                    }
                                    i20 = i9;
                                }
                                cArr[i14] = (char) bM6732i0;
                                i10 = i20 + 1;
                            }
                            i14++;
                            b10 = 34;
                        }
                        throw new JSONException("malformed input around byte " + i10);
                    }
                    int i21 = this.f5918c;
                    str = new String(bArr, i21, i11 - i21, z9 ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
                    if ((this.f5916a.f5949m & JSONReader.Feature.TrimString.mask) != 0) {
                        str = str.trim();
                    }
                    int i22 = i11 + 1;
                    int i23 = this.f6206Q;
                    if (i22 == i23) {
                        this.f5918c = i23;
                        this.f5919d = (char) 26;
                        this.f5920e = false;
                        return str;
                    }
                    byte b22 = this.f6203N[i22];
                    while (b22 <= 32 && ((1 << b22) & JSONReader.f5910M) != 0) {
                        i22++;
                        b22 = this.f6203N[i22];
                    }
                    boolean z10 = b22 == 44;
                    this.f5920e = z10;
                    if (z10) {
                        this.f5918c = i22 + 1;
                        mo6824g1();
                        return str;
                    }
                    this.f5918c = i22 + 1;
                    this.f5919d = (char) b22;
                    return str;
                }
                i11++;
            }
            i12++;
            b10 = 34;
        }
        throw new JSONException("invalid escape character EOI");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: f3 */
    public void mo6822f3(InterfaceC3470ga interfaceC3470ga, boolean z9) {
        byte b2 = this.f5919d;
        int i9 = this.f5918c;
        this.f5922g = false;
        int i10 = i9;
        int i11 = 0;
        while (true) {
            byte[] bArr = this.f6203N;
            byte b10 = bArr[i10];
            byte b11 = InterfaceC3351j.a.f6137w0;
            byte b12 = 117;
            if (b10 == 92) {
                this.f5922g = true;
                int i12 = i10 + 1;
                byte b13 = bArr[i12];
                if (b13 == 117) {
                    i12 = i10 + 5;
                } else if (b13 == 120) {
                    i12 = i10 + 3;
                }
                i10 = i12 + 1;
            } else if (b10 < 0) {
                switch ((b10 & 255) >> 4) {
                    case 12:
                    case 13:
                        i10 += 2;
                        break;
                    case 14:
                        i10 += 3;
                        break;
                    default:
                        if ((b10 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i10);
                        }
                        i10 += 4;
                        i11++;
                        break;
                }
            } else {
                if (b10 == b2) {
                    if (this.f5922g) {
                        int i13 = i10 - this.f5918c;
                        char[] cArr = new char[i11];
                        int i14 = 0;
                        while (true) {
                            byte[] bArr2 = this.f6203N;
                            byte bM6732i0 = bArr2[i9];
                            if (bM6732i0 == 92) {
                                int i15 = i9 + 1;
                                byte b14 = bArr2[i15];
                                if (b14 == 34 || b14 == 92) {
                                    i9 = i15;
                                    bM6732i0 = b14;
                                } else if (b14 == b12) {
                                    byte b15 = bArr2[i9 + 2];
                                    byte b16 = bArr2[i9 + 3];
                                    byte b17 = bArr2[i9 + 4];
                                    i9 += 5;
                                    bM6732i0 = JSONReader.m6732i0(b15, b16, b17, bArr2[i9]);
                                } else if (b14 != b11) {
                                    bM6732i0 = JSONReader.m6729c0(b14);
                                    i9 = i15;
                                } else {
                                    byte b18 = bArr2[i9 + 2];
                                    i9 += 3;
                                    bM6732i0 = JSONReader.m6730f0(b18, bArr2[i9]);
                                }
                            } else if (bM6732i0 == 34) {
                                byte[] bArr3 = new byte[i13];
                                interfaceC3470ga.mo7546e(bArr3, 0, C3755z.m7977e(cArr, 0, i11, bArr3, 0));
                                i10 = i9;
                            }
                            if (bM6732i0 < 0) {
                                switch ((bM6732i0 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i16 = i9 + 1;
                                        i9 += 2;
                                        cArr[i14] = (char) ((this.f6203N[i16] & InterfaceC3351j.a.f6103f0) | ((bM6732i0 & 31) << 6));
                                        break;
                                    case 14:
                                        byte[] bArr4 = this.f6203N;
                                        int i17 = i9 + 2;
                                        byte b19 = bArr4[i9 + 1];
                                        i9 += 3;
                                        cArr[i14] = (char) (((b19 & InterfaceC3351j.a.f6103f0) << 6) | ((bM6732i0 & 15) << 12) | (bArr4[i17] & InterfaceC3351j.a.f6103f0));
                                        break;
                                    default:
                                        if ((bM6732i0 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i9);
                                        }
                                        byte[] bArr5 = this.f6203N;
                                        byte b20 = bArr5[i9 + 1];
                                        int i18 = i9 + 3;
                                        byte b21 = bArr5[i9 + 2];
                                        i9 += 4;
                                        byte b22 = bArr5[i18];
                                        int i19 = (((bM6732i0 << 18) ^ (b20 << JSONReader.f5907J)) ^ (b21 << 6)) ^ (b22 ^ 3678080);
                                        if ((b20 & InterfaceC3351j.a.f6080O) != 128 || (b21 & InterfaceC3351j.a.f6080O) != 128 || (b22 & InterfaceC3351j.a.f6080O) != 128 || i19 < 65536 || i19 >= 1114112) {
                                            break;
                                        } else {
                                            int i20 = i14 + 1;
                                            cArr[i14] = (char) ((i19 >>> 10) + 55232);
                                            cArr[i20] = (char) ((i19 & 1023) + 56320);
                                            i14 = i20;
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                cArr[i14] = (char) bM6732i0;
                                i9++;
                            }
                            i14++;
                            b11 = InterfaceC3351j.a.f6137w0;
                            b12 = 117;
                        }
                        throw new JSONException("malformed input around byte " + i9);
                    }
                    int i21 = this.f5918c;
                    if (z9) {
                        i21--;
                    }
                    int i22 = i10 - this.f5918c;
                    if (z9) {
                        i22 += 2;
                    }
                    if (z9 && b2 == 39) {
                        byte[] bArr6 = new byte[i22];
                        System.arraycopy(bArr, this.f5918c - 1, bArr6, 0, i22);
                        bArr6[0] = 34;
                        bArr6[i22 - 1] = 34;
                        interfaceC3470ga.mo7546e(bArr6, 0, i22);
                    } else {
                        interfaceC3470ga.mo7546e(bArr, i21, i22);
                    }
                    int i23 = i10 + 1;
                    byte b23 = this.f6203N[i23];
                    while (b23 <= 32 && ((1 << b23) & JSONReader.f5910M) != 0) {
                        i23++;
                        b23 = this.f6203N[i23];
                    }
                    boolean z10 = b23 == 44;
                    this.f5920e = z10;
                    if (z10) {
                        this.f5918c = i23 + 1;
                        mo6824g1();
                        return;
                    } else {
                        this.f5918c = i23 + 1;
                        this.f5919d = (char) b23;
                        return;
                    }
                }
                i10++;
            }
            i11++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo6824g1() {
        int i9 = this.f5918c;
        if (i9 >= this.f6206Q) {
            this.f5919d = (char) 26;
            return;
        }
        byte b2 = this.f6203N[i9];
        while (true) {
            if (b2 != 0 && (b2 > 32 || ((1 << b2) & JSONReader.f5910M) == 0)) {
                break;
            }
            int i10 = this.f5918c + 1;
            this.f5918c = i10;
            if (i10 >= this.f6206Q) {
                this.f5919d = (char) 26;
                return;
            }
            b2 = this.f6203N[i10];
        }
        if (b2 >= 0) {
            this.f5918c++;
            this.f5919d = (char) b2;
            return;
        }
        switch ((b2 & 255) >> 4) {
            case 12:
            case 13:
                int i11 = this.f5918c;
                this.f5918c = i11 + 2;
                byte b10 = this.f6203N[i11 + 1];
                if ((b10 & InterfaceC3351j.a.f6080O) == 128) {
                    this.f5919d = (char) (((b2 & 31) << 6) | (b10 & InterfaceC3351j.a.f6103f0));
                    return;
                }
                throw new JSONException("malformed input around byte " + this.f5918c);
            case 14:
                int i12 = this.f5918c;
                this.f5918c = i12 + 3;
                byte[] bArr = this.f6203N;
                byte b11 = bArr[i12 + 1];
                byte b12 = bArr[i12 + 2];
                if ((b11 & InterfaceC3351j.a.f6080O) == 128 && (b12 & InterfaceC3351j.a.f6080O) == 128) {
                    this.f5919d = (char) (((b2 & 15) << 12) | ((b11 & InterfaceC3351j.a.f6103f0) << 6) | (b12 & InterfaceC3351j.a.f6103f0));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                sb.append("malformed input around byte ");
                sb.append(this.f5918c - 1);
                throw new JSONException(sb.toString());
            default:
                throw new JSONException("malformed input around byte " + this.f5918c);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        r14.f5920e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r2 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r14.f6203N;
        r2 = r14.f5918c;
        r14.f5918c = r2 + 1;
        r14.f5919d = (char) r1[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        r1 = r14.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r1 > ' ') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r1 < r14.f6206Q) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        r2 = r14.f6203N;
        r14.f5918c = r1 + 1;
        r14.f5919d = (char) r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        r1 = r14.f5918c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        if (r1 < r14.f6206Q) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        r1 = r14.f6203N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        if (r1 > 32) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        r1 = r14.f5918c + 1;
        r14.f5918c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
    
        if (r1 < r14.f6206Q) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a8, code lost:
    
        r14.f5919d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
    
        r1 = r14.f6203N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b0, code lost:
    
        if (r1 < 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        r14.f5918c++;
        r14.f5919d = (char) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ba, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00c4, code lost:
    
        switch(((r1 & 255) >> 4)) {
            case 12: goto L66;
            case 13: goto L66;
            case 14: goto L59;
            default: goto L57;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00dd, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r14.f5918c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00de, code lost:
    
        r2 = r14.f5918c;
        r14.f5918c = r2 + 3;
        r5 = r14.f6203N;
        r6 = r5[r2 + 1];
        r2 = r5[r2 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f0, code lost:
    
        if ((r6 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f4, code lost:
    
        if ((r2 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f6, code lost:
    
        r14.f5919d = (char) ((((r1 & 15) << 12) | ((r6 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0) << 6)) | (r2 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011d, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + (r14.f5918c - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011e, code lost:
    
        r2 = r14.f5918c;
        r14.f5918c = r2 + 2;
        r2 = r14.f6203N[r2 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012b, code lost:
    
        if ((r2 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012d, code lost:
    
        r14.f5919d = (char) (((r1 & 31) << 6) | (r2 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0137, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014e, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r14.f5918c);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo6828h1() {
        int i9;
        int i10;
        byte b2 = this.f5919d;
        boolean z9 = false;
        if ((b2 == 34 || b2 == 39) && (i9 = this.f5918c) < (i10 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == b2) {
                int i11 = i9 + 1;
                this.f5918c = i11;
                this.f5919d = i11 == i10 ? (char) 26 : (char) bArr[i11];
                while (true) {
                    char c10 = this.f5919d;
                    if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i12 = this.f5918c + 1;
                    this.f5918c = i12;
                    if (i12 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    this.f5919d = (char) this.f6203N[i12];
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
        byte b2 = this.f5919d;
        if (b2 == 110) {
            mo6787U2();
            return null;
        }
        if (b2 != 34 && b2 != 39) {
            throw new JSONException(mo6765K0("syntax error, can not read uuid"));
        }
        int i9 = this.f5918c;
        int i10 = i9 + 32;
        byte[] bArr = this.f6203N;
        if (i10 < bArr.length && bArr[i9 + 32] == b2) {
            long jM7956b = C3747t0.m7956b(bArr, i9);
            long jM7956b2 = C3747t0.m7956b(this.f6203N, this.f5918c + 4);
            long jM7956b3 = C3747t0.m7956b(this.f6203N, this.f5918c + 8);
            long jM7956b4 = C3747t0.m7956b(this.f6203N, this.f5918c + 12);
            long jM7956b5 = C3747t0.m7956b(this.f6203N, this.f5918c + 16);
            long jM7956b6 = C3747t0.m7956b(this.f6203N, this.f5918c + 20);
            long jM7956b7 = C3747t0.m7956b(this.f6203N, this.f5918c + 24);
            long jM7956b8 = C3747t0.m7956b(this.f6203N, this.f5918c + 28);
            if ((jM7956b | jM7956b2 | jM7956b3 | jM7956b4 | jM7956b5 | jM7956b6 | jM7956b7 | jM7956b8) >= 0) {
                int i11 = this.f5918c;
                int i12 = i11 + 33;
                this.f5918c = i12;
                if (i12 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr2 = this.f6203N;
                    this.f5918c = i11 + 34;
                    this.f5919d = (char) bArr2[i12];
                }
                while (true) {
                    c11 = this.f5919d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i13 = this.f5918c;
                    if (i13 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr3 = this.f6203N;
                        this.f5918c = i13 + 1;
                        this.f5919d = (char) bArr3[i13];
                    }
                }
                boolean z9 = c11 == ',';
                this.f5920e = z9;
                if (z9) {
                    mo6824g1();
                }
                return new UUID((jM7956b << 48) | (jM7956b2 << 32) | (jM7956b3 << 16) | jM7956b4, (jM7956b5 << 48) | (jM7956b6 << 32) | (jM7956b7 << 16) | jM7956b8);
            }
        } else if (i9 + 36 < bArr.length && bArr[i9 + 36] == b2) {
            char c12 = (char) bArr[i9 + 8];
            char c13 = (char) bArr[i9 + 13];
            char c14 = (char) bArr[i9 + 18];
            char c15 = (char) bArr[i9 + 23];
            if (c12 == '-' && c13 == '-' && c14 == '-' && c15 == '-') {
                long jM7956b9 = C3747t0.m7956b(bArr, i9);
                long jM7956b10 = C3747t0.m7956b(this.f6203N, this.f5918c + 4);
                long jM7956b11 = C3747t0.m7956b(this.f6203N, this.f5918c + 9);
                long jM7956b12 = C3747t0.m7956b(this.f6203N, this.f5918c + 14);
                long jM7956b13 = C3747t0.m7956b(this.f6203N, this.f5918c + 19);
                long jM7956b14 = C3747t0.m7956b(this.f6203N, this.f5918c + 24);
                long jM7956b15 = C3747t0.m7956b(this.f6203N, this.f5918c + 28);
                long jM7956b16 = C3747t0.m7956b(this.f6203N, this.f5918c + 32);
                if ((jM7956b9 | jM7956b10 | jM7956b11 | jM7956b12 | jM7956b13 | jM7956b14 | jM7956b15 | jM7956b16) >= 0) {
                    int i14 = this.f5918c;
                    int i15 = i14 + 37;
                    this.f5918c = i15;
                    if (i15 == this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr4 = this.f6203N;
                        this.f5918c = i14 + 38;
                        this.f5919d = (char) bArr4[i15];
                    }
                    while (true) {
                        c10 = this.f5919d;
                        if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                            break;
                        }
                        int i16 = this.f5918c;
                        if (i16 >= this.f6206Q) {
                            this.f5919d = (char) 26;
                        } else {
                            byte[] bArr5 = this.f6203N;
                            this.f5918c = i16 + 1;
                            this.f5919d = (char) bArr5[i16];
                        }
                    }
                    boolean z10 = c10 == ',';
                    this.f5920e = z10;
                    if (z10) {
                        mo6824g1();
                    }
                    return new UUID((jM7956b9 << 48) | (jM7956b10 << 32) | (jM7956b11 << 16) | jM7956b12, (jM7956b13 << 48) | (jM7956b14 << 32) | (jM7956b15 << 16) | jM7956b16);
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
        int i11 = this.f6206Q;
        if (i10 >= i11) {
            return false;
        }
        byte[] bArr = this.f6203N;
        if (bArr[i9] != 110 || bArr[i9 + 1] != 102 || bArr[i9 + 2] != 105 || bArr[i9 + 3] != 110 || bArr[i9 + 4] != 105 || bArr[i9 + 5] != 116 || bArr[i9 + 6] != 121) {
            return false;
        }
        int i12 = i9 + 7;
        this.f5918c = i12;
        if (i12 >= i11) {
            this.f5919d = (char) 26;
            return true;
        }
        this.f5918c = i9 + 8;
        this.f5919d = (char) bArr[i12];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                return true;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6206Q) {
                this.f5919d = (char) 26;
                return true;
            }
            byte[] bArr2 = this.f6203N;
            this.f5918c = i13 + 1;
            this.f5919d = (char) bArr2[i13];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:116:0x024c, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x0299, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r5);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: i3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6833i3() {
        long j9;
        long j10;
        char cM6732i0;
        long j11;
        long j12;
        byte b2 = this.f5919d;
        byte b10 = 34;
        if (b2 != 34 && b2 != 39) {
            throw new JSONException(mo6765K0("illegal character " + this.f5919d));
        }
        boolean z9 = true;
        this.f6210U = true;
        this.f5921f = false;
        int i9 = this.f5918c;
        this.f6207R = i9;
        boolean z10 = C3359l.f6161f;
        byte b11 = InterfaceC3351j.a.f6137w0;
        if (z10) {
            int i10 = 0;
            j10 = 0;
            while (true) {
                if (i9 < this.f6206Q) {
                    byte[] bArr = this.f6203N;
                    j9 = 0;
                    byte bM6732i0 = bArr[i9];
                    if (bM6732i0 != b2) {
                        if (bM6732i0 == 92) {
                            this.f5921f = true;
                            int i11 = i9 + 1;
                            byte b12 = bArr[i11];
                            if (b12 == 117) {
                                byte b13 = bArr[i9 + 2];
                                byte b14 = bArr[i9 + 3];
                                byte b15 = bArr[i9 + 4];
                                i9 += 5;
                                bM6732i0 = JSONReader.m6732i0(b13, b14, b15, bArr[i9]);
                            } else if (b12 != 120) {
                                bM6732i0 = JSONReader.m6729c0(b12);
                                i9 = i11;
                            } else {
                                byte b16 = bArr[i9 + 2];
                                i9 += 3;
                                bM6732i0 = JSONReader.m6730f0(b16, bArr[i9]);
                            }
                        } else if (bM6732i0 == -61 || bM6732i0 == -62) {
                            i9++;
                            bM6732i0 = (char) ((bArr[i9] & InterfaceC3351j.a.f6103f0) | ((bM6732i0 & 31) << 6));
                        }
                        if (bM6732i0 <= 255 && bM6732i0 >= 0 && i10 < 8 && (i10 != 0 || bM6732i0 != 0)) {
                            switch (i10) {
                                case 0:
                                    j10 = bM6732i0;
                                    continue;
                                    i9++;
                                    i10++;
                                case 1:
                                    j11 = bM6732i0 << 8;
                                    j12 = 255;
                                    break;
                                case 2:
                                    j11 = bM6732i0 << InterfaceC3351j.a.f6093a0;
                                    j12 = 65535;
                                    break;
                                case 3:
                                    j11 = bM6732i0 << 24;
                                    j12 = 16777215;
                                    break;
                                case 4:
                                    j11 = bM6732i0 << 32;
                                    j12 = 4294967295L;
                                    break;
                                case 5:
                                    j11 = bM6732i0 << 40;
                                    j12 = 1099511627775L;
                                    break;
                                case 6:
                                    j11 = bM6732i0 << 48;
                                    j12 = 281474976710655L;
                                    break;
                                case 7:
                                    j11 = bM6732i0 << 56;
                                    j12 = 72057594037927935L;
                                    break;
                                default:
                                    i9++;
                                    i10++;
                            }
                            j10 = (j10 & j12) + j11;
                            i9++;
                            i10++;
                        }
                    } else if (i10 == 0) {
                        i9 = this.f6207R;
                    } else {
                        this.f6209T = i10;
                        this.f6208S = i9;
                        i9++;
                    }
                } else {
                    j9 = 0;
                }
            }
            i9 = this.f6207R;
        } else {
            j9 = 0;
        }
        j10 = j9;
        if (j10 == j9) {
            j10 = -3750763034362895579L;
            int i12 = 0;
            while (true) {
                byte[] bArr2 = this.f6203N;
                byte b17 = bArr2[i9];
                if (b17 == 92) {
                    this.f5921f = z9;
                    int i13 = i9 + 1;
                    byte b18 = bArr2[i13];
                    if (b18 == 117) {
                        byte b19 = bArr2[i9 + 2];
                        byte b20 = bArr2[i9 + 3];
                        byte b21 = bArr2[i9 + 4];
                        int i14 = i9 + 5;
                        cM6732i0 = JSONReader.m6732i0(b19, b20, b21, bArr2[i14]);
                        i13 = i14;
                    } else if (b18 != b11) {
                        cM6732i0 = JSONReader.m6729c0(b18);
                    } else {
                        byte b22 = bArr2[i9 + 2];
                        int i15 = i9 + 3;
                        cM6732i0 = JSONReader.m6730f0(b22, bArr2[i15]);
                        i13 = i15;
                    }
                    j10 = (cM6732i0 ^ j10) * 1099511628211L;
                    i9 = i13 + 1;
                } else if (b17 == b10) {
                    this.f6209T = i12;
                    this.f6208S = i9;
                    i9++;
                } else {
                    if (b17 < 0) {
                        switch ((b17 & 255) >> 4) {
                            case 12:
                            case 13:
                                byte b23 = bArr2[i9 + 1];
                                if ((b23 & InterfaceC3351j.a.f6080O) != 128) {
                                    throw new JSONException("malformed input around byte " + i9);
                                }
                                b17 = (char) (((b17 & 31) << 6) | (b23 & InterfaceC3351j.a.f6103f0));
                                i9 += 2;
                                this.f6210U = false;
                                break;
                            case 14:
                                byte b24 = bArr2[i9 + 1];
                                byte b25 = bArr2[i9 + 2];
                                if ((b24 & InterfaceC3351j.a.f6080O) != 128 || (b25 & InterfaceC3351j.a.f6080O) != 128) {
                                    break;
                                } else {
                                    b17 = (char) (((b17 & 15) << 12) | ((b24 & InterfaceC3351j.a.f6103f0) << 6) | (b25 & InterfaceC3351j.a.f6103f0));
                                    i9 += 3;
                                    this.f6210U = false;
                                    break;
                                }
                                break;
                            default:
                                if ((b17 >> 3) != -2) {
                                    throw new JSONException("malformed input around byte " + i9);
                                }
                                byte b26 = bArr2[i9 + 1];
                                int i16 = i9 + 3;
                                byte b27 = bArr2[i9 + 2];
                                i9 += 4;
                                byte b28 = bArr2[i16];
                                int i17 = (((b17 << 18) ^ (b26 << JSONReader.f5907J)) ^ (b27 << 6)) ^ (b28 ^ 3678080);
                                if ((b26 & InterfaceC3351j.a.f6080O) != 128 || (b27 & InterfaceC3351j.a.f6080O) != 128 || (b28 & InterfaceC3351j.a.f6080O) != 128 || i17 < 65536 || i17 >= 1114112) {
                                    break;
                                } else {
                                    i12++;
                                    j10 = (((char) ((i17 & 1023) + 56320)) ^ ((((char) ((i17 >>> 10) + 55232)) ^ j10) * 1099511628211L)) * 1099511628211L;
                                    break;
                                }
                                break;
                        }
                    } else {
                        i9++;
                    }
                    j10 = (b17 ^ j10) * 1099511628211L;
                    i12++;
                    b10 = 34;
                    z9 = true;
                    b11 = InterfaceC3351j.a.f6137w0;
                }
                i12++;
                b10 = 34;
                z9 = true;
                b11 = InterfaceC3351j.a.f6137w0;
            }
        }
        byte b29 = i9 == this.f6206Q ? (byte) 26 : this.f6203N[i9];
        while (b29 <= 32 && ((1 << b29) & JSONReader.f5910M) != j9) {
            i9++;
            b29 = this.f6203N[i9];
        }
        boolean z11 = b29 == 44;
        this.f5920e = z11;
        if (z11) {
            i9++;
            byte b30 = i9 != this.f6206Q ? this.f6203N[i9] : (byte) 26;
            while (b30 <= 32 && ((1 << b30) & JSONReader.f5910M) != j9) {
                i9++;
                b30 = this.f6203N[i9];
            }
            b29 = b30;
        }
        this.f5918c = i9 + 1;
        this.f5919d = (char) b29;
        return j10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r14 < 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r13.f5918c++;
        r13.f5919d = (char) r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0067, code lost:
    
        switch(((r14 & 255) >> 4)) {
            case 12: goto L40;
            case 13: goto L40;
            case 14: goto L33;
            default: goto L31;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0080, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r13.f5918c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r0 = r13.f5918c;
        r13.f5918c = r0 + 3;
        r3 = r13.f6203N;
        r4 = r3[r0 + 1];
        r0 = r3[r0 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if ((r4 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
    
        if ((r0 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        r13.f5919d = (char) ((((r14 & 15) << 12) | ((r4 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0) << 6)) | (r0 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + (r13.f5918c - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        r0 = r13.f5918c;
        r13.f5918c = r0 + 2;
        r0 = r13.f6203N[r0 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        if ((r0 & com.alibaba.fastjson2.InterfaceC3351j.a.f6080O) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        r13.f5919d = (char) (((r14 & 31) << 6) | (r0 & com.alibaba.fastjson2.InterfaceC3351j.a.f6103f0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00da, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f1, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r13.f5918c);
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
            if (i9 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr = this.f6203N;
                this.f5918c = i9 + 1;
                this.f5919d = (char) bArr[i9];
            }
        }
        if (c11 == c10) {
            this.f5920e = c11 == ',';
            int i10 = this.f5918c;
            if (i10 < this.f6206Q) {
                byte b2 = this.f6203N[i10];
                while (true) {
                    if (b2 != 0 && (b2 > 32 || ((1 << b2) & JSONReader.f5910M) == 0)) {
                        break;
                    }
                    int i11 = this.f5918c + 1;
                    this.f5918c = i11;
                    if (i11 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                        return true;
                    }
                    b2 = this.f6203N[i11];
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
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 2) <= (i11 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == c11 && bArr[i9 + 1] == c12) {
                char c13 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c14 = (char) bArr[i10];
                int i12 = i10;
                while (c14 <= ' ' && ((1 << c14) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6206Q) {
                        break;
                    }
                    c14 = (char) this.f6203N[i12];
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
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 3) <= (i11 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == c11 && bArr[i9 + 1] == c12 && bArr[i9 + 2] == c13) {
                char c14 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c15 = (char) bArr[i10];
                int i12 = i10;
                while (c15 <= ' ' && ((1 << c15) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6206Q) {
                        break;
                    }
                    c15 = (char) this.f6203N[i12];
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
        double dM7118c;
        this.f5923h = false;
        char c11 = this.f5919d;
        if (c11 == '\"' || c11 == '\'') {
            byte[] bArr = this.f6203N;
            int i10 = this.f5918c;
            int i11 = i10 + 1;
            this.f5918c = i11;
            char c12 = (char) bArr[i10];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i11 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i10 + 2;
                    this.f5919d = (char) bArr[i11];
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
            byte[] bArr2 = this.f6203N;
            this.f5918c = i12 + 1;
            this.f5919d = (char) bArr2[i12];
        } else if (c13 == '+') {
            byte[] bArr3 = this.f6203N;
            this.f5918c = i12 + 1;
            this.f5919d = (char) bArr3[i12];
        }
        this.f5926k = (byte) 1;
        while (true) {
            char c14 = this.f5919d;
            if (c14 < '0' || c14 > '9') {
                break;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6206Q) {
                this.f5919d = (char) 26;
                this.f5918c = i13 + 1;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i13 + 1;
            this.f5919d = (char) bArr4[i13];
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            byte[] bArr5 = this.f6203N;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = (char) bArr5[i14];
            while (true) {
                char c15 = this.f5919d;
                if (c15 < '0' || c15 > '9') {
                    break;
                }
                this.f5928m = (byte) (this.f5928m + 1);
                int i15 = this.f5918c;
                if (i15 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    this.f5918c = i15 + 1;
                    break;
                }
                byte[] bArr6 = this.f6203N;
                this.f5918c = i15 + 1;
                this.f5919d = (char) bArr6[i15];
            }
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            byte[] bArr7 = this.f6203N;
            int i16 = this.f5918c;
            int i17 = i16 + 1;
            this.f5918c = i17;
            char c17 = (char) bArr7[i16];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i16 + 2;
                this.f5919d = (char) bArr7[i17];
                i9 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i16 + 2;
                    this.f5919d = (char) bArr7[i17];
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
                if (i18 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    this.f5918c = i18 + 1;
                    break;
                }
                byte[] bArr8 = this.f6203N;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr8[i18];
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
                byte[] bArr9 = this.f6203N;
                int i20 = i19 + 1;
                this.f5918c = i20;
                if (bArr9[i19] == 117) {
                    int i21 = i19 + 2;
                    this.f5918c = i21;
                    if (bArr9[i20] == 108) {
                        int i22 = i19 + 3;
                        this.f5918c = i22;
                        if (bArr9[i21] == 108) {
                            this.f5923h = true;
                            if (i22 == this.f6206Q) {
                                this.f5919d = (char) 26;
                                this.f5918c = i19 + 4;
                            } else {
                                this.f5918c = i19 + 4;
                                this.f5919d = (char) bArr9[i22];
                            }
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } else {
                if (c19 == 't') {
                    byte[] bArr10 = this.f6203N;
                    int i23 = i19 + 1;
                    this.f5918c = i23;
                    if (bArr10[i19] == 114) {
                        int i24 = i19 + 2;
                        this.f5918c = i24;
                        if (bArr10[i23] == 117) {
                            int i25 = i19 + 3;
                            this.f5918c = i25;
                            if (bArr10[i24] == 101) {
                                if (i25 == this.f6206Q) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i19 + 4;
                                } else {
                                    this.f5918c = i19 + 4;
                                    this.f5919d = (char) bArr10[i25];
                                }
                                d10 = 1.0d;
                                z10 = true;
                            }
                        }
                    }
                } else if (c19 == 'f') {
                    byte[] bArr11 = this.f6203N;
                    int i26 = i19 + 1;
                    this.f5918c = i26;
                    if (bArr11[i19] == 97) {
                        int i27 = i19 + 2;
                        this.f5918c = i27;
                        if (bArr11[i26] == 108) {
                            int i28 = i19 + 3;
                            this.f5918c = i28;
                            if (bArr11[i27] == 115) {
                                int i29 = i19 + 4;
                                this.f5918c = i29;
                                if (bArr11[i28] == 101) {
                                    if (i29 == this.f6206Q) {
                                        this.f5919d = (char) 26;
                                        this.f5918c = i19 + 5;
                                    } else {
                                        this.f5918c = i19 + 5;
                                        this.f5919d = (char) bArr11[i29];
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
            if (i32 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr12 = this.f6203N;
                this.f5918c = i32 + 1;
                this.f5919d = (char) bArr12[i32];
            }
        }
        if (!z10) {
            if (strMo6819e3 != null) {
                try {
                    dM7118c = Double.parseDouble(strMo6819e3);
                } catch (NumberFormatException e10) {
                    throw new JSONException(m6763J0(), e10);
                }
            } else {
                dM7118c = C3319b.m7118c(this.f6203N, i12 - 1, i31);
            }
            d10 = dM7118c;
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
                if (i33 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr13 = this.f6203N;
                    this.f5918c = i33 + 1;
                    this.f5919d = (char) bArr13[i33];
                }
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i34 = this.f5918c;
            if (i34 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr14 = this.f6203N;
                this.f5918c = i34 + 1;
                this.f5919d = (char) bArr14[i34];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (z11) {
            int i35 = this.f5918c;
            if (i35 >= this.f6206Q) {
                this.f5919d = (char) 26;
                return d10;
            }
            byte[] bArr15 = this.f6203N;
            this.f5918c = i35 + 1;
            this.f5919d = (char) bArr15[i35];
            while (true) {
                char c21 = this.f5919d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i36 = this.f5918c;
                if (i36 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr16 = this.f6203N;
                    this.f5918c = i36 + 1;
                    this.f5919d = (char) bArr16[i36];
                }
            }
        }
        return d10;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r6.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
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
            if (i9 >= this.f6204O) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = (char) this.f6203N[i9];
        }
        int i10 = this.f5918c + 1;
        this.f5918c = i10;
        if (i10 >= this.f6204O) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = (char) this.f6203N[i10];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i11 = this.f5918c + 1;
            this.f5918c = i11;
            if (i11 >= this.f6204O) {
                this.f5919d = (char) 26;
                return;
            }
            this.f5919d = (char) this.f6203N[i11];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo6849n1(char c10, char c11, char c12, char c13, char c14) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 4) <= (i11 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == c11 && bArr[i9 + 1] == c12 && bArr[i9 + 2] == c13 && bArr[i9 + 3] == c14) {
                char c15 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c16 = (char) bArr[i10];
                int i12 = i10;
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6206Q) {
                        break;
                    }
                    c16 = (char) this.f6203N[i12];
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

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0586, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x058b, code lost:
    
        if (r5.f6186b != r9) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x058f, code lost:
    
        return r5.f6185a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0590, code lost:
    
        r5 = r22.f6203N;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x0594, code lost:
    
        if (r4 == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x0596, code lost:
    
        r4 = java.nio.charset.StandardCharsets.US_ASCII;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0599, code lost:
    
        r4 = java.nio.charset.StandardCharsets.UTF_8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x059e, code lost:
    
        return new java.lang.String(r5, r3, r1, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x05a3, code lost:
    
        return mo6874u0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x05bb, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("syntax error : " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        r1 = r22.f6208S;
        r3 = r22.f6207R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r1 < r3) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        r1 = r1 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e7, code lost:
    
        if (r22.f5921f != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e9, code lost:
    
        r4 = r22.f6210U;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00eb, code lost:
    
        if (r4 == false) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f9, code lost:
    
        switch(r1) {
            case 1: goto L82;
            case 2: goto L81;
            case 3: goto L80;
            case 4: goto L77;
            case 5: goto L76;
            case 6: goto L75;
            case 7: goto L74;
            case 8: goto L71;
            case 9: goto L70;
            case 10: goto L69;
            case 11: goto L68;
            case 12: goto L67;
            case 13: goto L66;
            case 14: goto L65;
            case 15: goto L63;
            case 16: goto L62;
            default: goto L61;
        };
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fc, code lost:
    
        r9 = -1;
        r11 = -1;
        r16 = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0104, code lost:
    
        r14 = r22.f6203N;
        r16 = -1;
        r9 = (((((((r14[r3 + 7] << 56) + (r14[r3 + 6] << 48)) + (r14[r3 + 5] << 40)) + (r14[r3 + 4] << 32)) + (r14[r3 + 3] << 24)) + (r14[r3 + 2] << 16)) + (r14[r3 + 1] << 8)) + r14[r3];
        r11 = (((((((r14[r3 + 15] << 56) + (r14[r3 + 14] << 48)) + (r14[r3 + 13] << 40)) + (r14[r3 + 12] << 32)) + (r14[r3 + 11] << 24)) + (r14[r3 + 10] << 16)) + (r14[r3 + 9] << 8)) + r14[r3 + 8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0183, code lost:
    
        r16 = -1;
        r6 = ((((((r5[r3 + 6] << 48) + (r5[r3 + 5] << 40)) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 14] << 56) + (r5[r3 + 13] << 48)) + (r5[r3 + 12] << 40)) + (r5[r3 + 11] << 32)) + (r5[r3 + 10] << 24)) + (r5[r3 + 9] << 16)) + (r5[r3 + 8] << 8);
        r5 = r22.f6203N[r3 + 7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
    
        r11 = r8 + r5;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fe, code lost:
    
        r16 = -1;
        r6 = (((((r5[r3 + 5] << 40) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 13] << 56) + (r5[r3 + 12] << 48)) + (r5[r3 + 11] << 40)) + (r5[r3 + 10] << 32)) + (r5[r3 + 9] << 24)) + (r5[r3 + 8] << 16)) + (r5[r3 + 8] << 8);
        r5 = r22.f6203N[r3 + 6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x026c, code lost:
    
        r16 = -1;
        r6 = ((((r5[r3 + 4] << 32) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 12] << 56) + (r5[r3 + 11] << 48)) + (r5[r3 + 10] << 40)) + (r5[r3 + 9] << 32)) + (r5[r3 + 8] << 24)) + (r5[r3 + 7] << 16)) + (r5[r3 + 6] << 8);
        r5 = r22.f6203N[r3 + 5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02d3, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = (((r5[r3 + 3] << 24) + (r5[r3 + 2] << com.alibaba.fastjson2.InterfaceC3351j.a.f6093a0)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 11] << 56) + (r5[r3 + 10] << 48)) + (r5[r3 + 9] << 40)) + (r5[r3 + 8] << 32)) + (r5[r3 + 7] << 24)) + (r5[r3 + 6] << 16)) + (r5[r3 + 5] << 8);
        r5 = r5[r3 + 4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x032f, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = ((r5[r3 + 2] << com.alibaba.fastjson2.InterfaceC3351j.a.f6093a0) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 10] << 56) + (r5[r3 + 9] << 48)) + (r5[r3 + 8] << 40)) + (r5[r3 + 7] << 32)) + (r5[r3 + 6] << 24)) + (r5[r3 + 5] << 16)) + (r5[r3 + 4] << 8);
        r5 = r5[r3 + 3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0385, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = (r5[r3 + 1] << 8) + r5[r3];
        r8 = ((((((r5[r3 + 9] << 56) + (r5[r3 + 8] << 48)) + (r5[r3 + 7] << 40)) + (r5[r3 + 6] << 32)) + (r5[r3 + 5] << 24)) + (r5[r3 + 4] << 16)) + (r5[r3 + 3] << 8);
        r5 = r5[r3 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x03d5, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = r5[r3];
        r8 = ((((((r5[r3 + 8] << 56) + (r5[r3 + 7] << 48)) + (r5[r3 + 6] << 40)) + (r5[r3 + 5] << 32)) + (r5[r3 + 4] << 24)) + (r5[r3 + 3] << 16)) + (r5[r3 + 2] << 8);
        r5 = r5[r3 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x041f, code lost:
    
        r16 = -1;
        r6 = ((((((r5[r3 + 7] << 56) + (r5[r3 + 6] << 48)) + (r5[r3 + 5] << 40)) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f6203N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0461, code lost:
    
        r9 = r6 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0464, code lost:
    
        r11 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x0468, code lost:
    
        r16 = -1;
        r6 = (((((r5[r3 + 6] << 48) + (r5[r3 + 5] << 40)) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f6203N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x04a1, code lost:
    
        r16 = -1;
        r6 = ((((r5[r3 + 5] << 40) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f6203N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x04d0, code lost:
    
        r16 = -1;
        r6 = (((r5[r3 + 4] << 32) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f6203N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x04f6, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = ((r5[r3 + 3] << 24) + (r5[r3 + 2] << com.alibaba.fastjson2.InterfaceC3351j.a.f6093a0)) + (r5[r3 + 1] << 8);
        r5 = r5[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x050d, code lost:
    
        r5 = r6 + r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x050f, code lost:
    
        r9 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0512, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = (r5[r3 + 2] << com.alibaba.fastjson2.InterfaceC3351j.a.f6093a0) + (r5[r3 + 1] << 8);
        r5 = r5[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0524, code lost:
    
        r16 = -1;
        r5 = r22.f6203N;
        r6 = r5[r3 + 1] << 8;
        r5 = r5[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0530, code lost:
    
        r16 = -1;
        r5 = r22.f6203N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x053a, code lost:
    
        if (r9 == r16) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x053e, code lost:
    
        if (r11 == r16) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0540, code lost:
    
        r6 = com.alibaba.fastjson2.C3359l.f6168m;
        r2 = ((int) r11) & (r6.length - 1);
        r5 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0549, code lost:
    
        if (r5 != null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x054b, code lost:
    
        r8 = new java.lang.String(r22.f6203N, r3, r1, java.nio.charset.StandardCharsets.US_ASCII);
        r6[r2] = new com.alibaba.fastjson2.C3359l.b(r8, r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x055b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0560, code lost:
    
        if (r5.f6183b != r9) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0566, code lost:
    
        if (r5.f6184c != r11) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x056a, code lost:
    
        return r5.f6182a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x056b, code lost:
    
        r6 = com.alibaba.fastjson2.C3359l.f6167l;
        r2 = ((int) r9) & (r6.length - 1);
        r5 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0574, code lost:
    
        if (r5 != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0576, code lost:
    
        r4 = new java.lang.String(r22.f6203N, r3, r1, java.nio.charset.StandardCharsets.US_ASCII);
        r6[r2] = new com.alibaba.fastjson2.C3359l.c(r4, r9);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6850n2() {
        int i9;
        byte b2 = this.f5919d;
        if (b2 != 34 && b2 != 39) {
            return null;
        }
        this.f6210U = true;
        this.f5921f = false;
        int i10 = this.f5918c;
        this.f6207R = i10;
        int i11 = 0;
        while (true) {
            if (i10 < this.f6206Q) {
                byte[] bArr = this.f6203N;
                byte b10 = bArr[i10];
                if (b10 == 92) {
                    this.f5921f = true;
                    int i12 = i10 + 1;
                    byte b11 = bArr[i12];
                    if (b11 == 117) {
                        i12 = i10 + 5;
                    } else if (b11 == 120) {
                        i12 = i10 + 3;
                    }
                    i10 = i12 + 1;
                } else if (b10 == b2) {
                    this.f6209T = i11;
                    this.f6208S = i10;
                    int i13 = i10 + 1;
                    byte b12 = bArr[i13];
                    while (true) {
                        i9 = b12 & 255;
                        if (i9 <= 32 && ((1 << i9) & JSONReader.f5910M) != 0) {
                            i13++;
                            b12 = this.f6203N[i13];
                        }
                    }
                    if (i9 != 58) {
                        throw new JSONException("syntax error : " + i13);
                    }
                    i10 = i13 + 1;
                    byte b13 = i10 == this.f6206Q ? (byte) 26 : this.f6203N[i10];
                    while (b13 <= 32 && ((1 << b13) & JSONReader.f5910M) != 0) {
                        i10++;
                        b13 = this.f6203N[i10];
                    }
                    this.f5918c = i10 + 1;
                    this.f5919d = (char) b13;
                } else if (b10 >= 0) {
                    i10++;
                } else {
                    if (this.f6210U) {
                        this.f6210U = false;
                    }
                    switch ((b10 & 255) >> 4) {
                        case 12:
                        case 13:
                            i10 += 2;
                            break;
                        case 14:
                            i10 += 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i10);
                    }
                }
                i11++;
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo6851n3() {
        byte[] bArr;
        if (this.f5919d != '\"') {
            throw new JSONException("not support unquoted name");
        }
        int i9 = this.f5918c;
        while (true) {
            bArr = this.f6203N;
            byte b2 = bArr[i9];
            if (b2 == 92) {
                i9 += 2;
            } else {
                if (b2 == 34) {
                    break;
                }
                i9++;
            }
        }
        int i10 = i9 + 1;
        byte b10 = bArr[i10];
        while (b10 <= 32 && ((1 << b10) & JSONReader.f5910M) != 0) {
            i10++;
            b10 = this.f6203N[i10];
        }
        if (b10 != 58) {
            throw new JSONException("syntax error, expect ',', but '" + ((int) b10) + "'");
        }
        int i11 = i10 + 1;
        byte b11 = this.f6203N[i11];
        while (b11 <= 32 && ((1 << b11) & JSONReader.f5910M) != 0) {
            i11++;
            b11 = this.f6203N[i11];
        }
        this.f5918c = i11 + 1;
        this.f5919d = (char) b11;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo6853o1(char c10, char c11, char c12, char c13, char c14, char c15) {
        int i9;
        int i10;
        int i11;
        if (this.f5919d == c10 && (i10 = (i9 = this.f5918c) + 5) <= (i11 = this.f6206Q)) {
            byte[] bArr = this.f6203N;
            if (bArr[i9] == c11 && bArr[i9 + 1] == c12 && bArr[i9 + 2] == c13 && bArr[i9 + 3] == c14 && bArr[i9 + 4] == c15) {
                char c16 = 26;
                if (i10 == i11) {
                    this.f5918c = i10;
                    this.f5919d = (char) 26;
                    return true;
                }
                char c17 = (char) bArr[i10];
                int i12 = i10;
                while (c17 <= ' ' && ((1 << c17) & JSONReader.f5910M) != 0) {
                    i12++;
                    if (i12 == this.f6206Q) {
                        break;
                    }
                    c17 = (char) this.f6203N[i12];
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

    /* JADX WARN: Code restructure failed: missing block: B:225:0x038f, code lost:
    
        r6 = r28.f6207R;
        r8 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:279:0x04cf, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r6);
     */
    /* JADX WARN: Removed duplicated region for block: B:178:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x0398  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x041d  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0393 A[SYNTHETIC] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6854o2() {
        int i9;
        boolean z9;
        char c10;
        char c11;
        char c12;
        char c13;
        long j9;
        byte b2;
        char cM6732i0;
        int i10;
        long j10;
        long j11;
        long j12;
        byte bM6732i0;
        byte b10;
        String str;
        String strMo6874u0;
        char c14 = this.f5919d;
        if (c14 != '\"' && c14 != '\'') {
            if ((this.f5916a.f5949m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m6724P0(c14)) {
                return mo6858p2();
            }
            if (this.f5919d == '}' || mo6788V0()) {
                return -1L;
            }
            if (this.f5919d != '[' || this.f6207R <= 0 || (strMo6874u0 = mo6874u0()) == null) {
                str = "illegal fieldName input" + this.f5919d;
            } else {
                str = "illegal fieldName input " + this.f5919d + ", previous fieldName " + strMo6874u0;
            }
            throw new JSONException(mo6765K0(str));
        }
        this.f6210U = true;
        this.f5921f = false;
        int i11 = this.f5918c;
        this.f6207R = i11;
        boolean z10 = C3359l.f6161f;
        if (z10) {
            int i12 = i11 + 9;
            c10 = '8';
            if (i12 < this.f6206Q) {
                byte[] bArr = this.f6203N;
                c11 = '0';
                byte b11 = bArr[i11];
                if (b11 == c14) {
                    z9 = z10;
                    j9 = 0;
                    c12 = '(';
                    c13 = ' ';
                } else {
                    c12 = '(';
                    int i13 = i11 + 1;
                    c13 = ' ';
                    byte b12 = bArr[i13];
                    if (b12 != c14 || b11 == 92 || b11 <= 0 || b11 > 255) {
                        int i14 = i11 + 2;
                        byte b13 = bArr[i14];
                        if (b13 != c14 || b11 == 92 || b12 == 92 || b11 > 255 || b12 > 255 || b11 < 0 || b12 <= 0) {
                            int i15 = i11 + 3;
                            byte b14 = bArr[i15];
                            if (b14 != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b11 < 0 || b12 < 0 || b13 <= 0) {
                                int i16 = i11 + 4;
                                byte b15 = bArr[i16];
                                if (b15 != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b11 < 0 || b12 < 0 || b13 < 0 || b14 <= 0) {
                                    int i17 = i11 + 5;
                                    byte b16 = bArr[i17];
                                    if (b16 != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b11 < 0 || b12 < 0 || b13 < 0 || b14 < 0 || b15 <= 0) {
                                        int i18 = i11 + 6;
                                        byte b17 = bArr[i18];
                                        if (b17 != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b11 < 0 || b12 < 0 || b13 < 0 || b14 < 0 || b15 < 0 || b16 <= 0) {
                                            i9 = i11;
                                            z9 = z10;
                                            int i19 = i9 + 7;
                                            byte b18 = bArr[i19];
                                            if (b18 != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b11 < 0 || b12 < 0 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 <= 0) {
                                                int i20 = i9 + 8;
                                                if (bArr[i20] != c14 || b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b11 > 255 || b12 > 255 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255 || b11 < 0 || b12 < 0 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 < 0 || b18 <= 0) {
                                                    j9 = 0;
                                                    i11 = i9;
                                                } else {
                                                    this.f6209T = 8;
                                                    this.f6208S = i20;
                                                    j9 = b11 + (b18 << 56) + (b17 << 48) + (b16 << 40) + (b15 << 32) + (b14 << 24) + (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8);
                                                    i11 = i12;
                                                }
                                            } else {
                                                this.f6209T = 7;
                                                this.f6208S = i19;
                                                i11 = i9 + 8;
                                                j9 = (b17 << 48) + (b16 << 40) + (b15 << 32) + (b14 << 24) + (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8) + b11;
                                            }
                                        } else {
                                            z9 = z10;
                                            j9 = (b16 << 40) + (b15 << 32) + (b14 << 24) + (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8) + b11;
                                            this.f6209T = 6;
                                            this.f6208S = i18;
                                            i11 += 7;
                                        }
                                    } else {
                                        j9 = (b15 << 32) + (b14 << 24) + (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8) + b11;
                                        this.f6209T = 5;
                                        this.f6208S = i17;
                                        i11 += 6;
                                        z9 = z10;
                                    }
                                    if (z9 && j9 == 0) {
                                        i10 = 0;
                                        while (true) {
                                            if (i11 < this.f6206Q) {
                                                byte[] bArr2 = this.f6203N;
                                                byte bM6729c0 = bArr2[i11];
                                                if (bM6729c0 != c14) {
                                                    if (bM6729c0 == 92) {
                                                        this.f5921f = true;
                                                        int i21 = i11 + 1;
                                                        byte b19 = bArr2[i21];
                                                        if (b19 == 117) {
                                                            byte b20 = bArr2[i11 + 2];
                                                            byte b21 = bArr2[i11 + 3];
                                                            byte b22 = bArr2[i11 + 4];
                                                            i11 += 5;
                                                            bM6732i0 = JSONReader.m6732i0(b20, b21, b22, bArr2[i11]);
                                                        } else if (b19 != 120) {
                                                            i11 = i21;
                                                            b10 = 255;
                                                            bM6729c0 = JSONReader.m6729c0(b19);
                                                            if (bM6729c0 > b10) {
                                                                this.f6210U = false;
                                                            }
                                                        } else {
                                                            byte b23 = bArr2[i11 + 2];
                                                            i11 += 3;
                                                            bM6732i0 = JSONReader.m6730f0(b23, bArr2[i11]);
                                                        }
                                                        bM6729c0 = bM6732i0;
                                                        b10 = 255;
                                                        if (bM6729c0 > b10) {
                                                        }
                                                    } else if (bM6729c0 == -61 || bM6729c0 == -62) {
                                                        i11++;
                                                        bM6729c0 = (char) ((bArr2[i11] & InterfaceC3351j.a.f6103f0) | ((bM6729c0 & 31) << 6));
                                                        this.f6210U = false;
                                                    }
                                                    if (bM6729c0 <= 255 && bM6729c0 >= 0 && i10 < 8 && (i10 != 0 || bM6729c0 != 0)) {
                                                        switch (i10) {
                                                            case 0:
                                                                j10 = bM6729c0;
                                                                j9 = j10;
                                                                break;
                                                            case 1:
                                                                j10 = (bM6729c0 << 8) + (j9 & 255);
                                                                j9 = j10;
                                                                break;
                                                            case 2:
                                                                j11 = bM6729c0 << InterfaceC3351j.a.f6093a0;
                                                                j12 = 65535;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                            case 3:
                                                                j11 = bM6729c0 << 24;
                                                                j12 = 16777215;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                            case 4:
                                                                j11 = bM6729c0 << c13;
                                                                j12 = 4294967295L;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                            case 5:
                                                                j11 = bM6729c0 << c12;
                                                                j12 = 1099511627775L;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                            case 6:
                                                                j11 = bM6729c0 << c11;
                                                                j12 = 281474976710655L;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                            case 7:
                                                                j11 = bM6729c0 << c10;
                                                                j12 = 72057594037927935L;
                                                                j9 = j11 + (j9 & j12);
                                                                break;
                                                        }
                                                        i11++;
                                                        i10++;
                                                    }
                                                } else if (i10 == 0) {
                                                    i11 = this.f6207R;
                                                } else {
                                                    this.f6209T = i10;
                                                    this.f6208S = i11;
                                                    i11++;
                                                }
                                            }
                                        }
                                    }
                                    if (j9 == 0) {
                                        j9 = -3750763034362895579L;
                                        int i22 = 0;
                                        while (true) {
                                            byte[] bArr3 = this.f6203N;
                                            byte b24 = bArr3[i11];
                                            if (b24 == 92) {
                                                this.f5921f = true;
                                                int i23 = i11 + 1;
                                                byte b25 = bArr3[i23];
                                                if (b25 == 117) {
                                                    byte b26 = bArr3[i11 + 2];
                                                    byte b27 = bArr3[i11 + 3];
                                                    byte b28 = bArr3[i11 + 4];
                                                    int i24 = i11 + 5;
                                                    cM6732i0 = JSONReader.m6732i0(b26, b27, b28, bArr3[i24]);
                                                    i23 = i24;
                                                } else if (b25 != 120) {
                                                    cM6732i0 = JSONReader.m6729c0(b25);
                                                } else {
                                                    int i25 = i11 + 3;
                                                    cM6732i0 = JSONReader.m6730f0(bArr3[i11 + 2], bArr3[i25]);
                                                    i23 = i25;
                                                }
                                                j9 = (cM6732i0 ^ j9) * 1099511628211L;
                                                i11 = i23 + 1;
                                            } else if (b24 == c14) {
                                                this.f6209T = i22;
                                                this.f6208S = i11;
                                                i11++;
                                            } else {
                                                if (b24 >= 0) {
                                                    i11++;
                                                } else {
                                                    switch ((b24 & 255) >> 4) {
                                                        case 12:
                                                        case 13:
                                                            byte b29 = bArr3[i11 + 1];
                                                            if ((b29 & InterfaceC3351j.a.f6080O) != 128) {
                                                                throw new JSONException("malformed input around byte " + i11);
                                                            }
                                                            b24 = (char) ((b29 & InterfaceC3351j.a.f6103f0) | ((b24 & 31) << 6));
                                                            i11 += 2;
                                                            this.f6210U = false;
                                                            j9 = (j9 ^ b24) * 1099511628211L;
                                                            break;
                                                        case 14:
                                                            byte b30 = bArr3[i11 + 1];
                                                            byte b31 = bArr3[i11 + 2];
                                                            if ((b30 & InterfaceC3351j.a.f6080O) != 128 || (b31 & InterfaceC3351j.a.f6080O) != 128) {
                                                                break;
                                                            } else {
                                                                b24 = (char) ((b31 & InterfaceC3351j.a.f6103f0) | ((b24 & 15) << 12) | ((b30 & InterfaceC3351j.a.f6103f0) << 6));
                                                                i11 += 3;
                                                                this.f6210U = false;
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            throw new JSONException("malformed input around byte " + i11);
                                                    }
                                                }
                                                j9 = (j9 ^ b24) * 1099511628211L;
                                            }
                                            i22++;
                                        }
                                    }
                                    b2 = this.f6203N[i11];
                                    while (b2 <= 32 && ((1 << b2) & JSONReader.f5910M) != 0) {
                                        i11++;
                                        b2 = this.f6203N[i11];
                                    }
                                    if (b2 != 58) {
                                        throw new JSONException(mo6765K0("expect ':', but " + ((int) b2)));
                                    }
                                    int i26 = i11 + 1;
                                    byte b32 = i26 == this.f6206Q ? (byte) 26 : this.f6203N[i26];
                                    while (b32 <= 32 && ((1 << b32) & JSONReader.f5910M) != 0) {
                                        i26++;
                                        b32 = this.f6203N[i26];
                                    }
                                    this.f5918c = i26 + 1;
                                    this.f5919d = (char) b32;
                                    return j9;
                                }
                                j9 = (b14 << 24) + (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8) + b11;
                                this.f6209T = 4;
                                this.f6208S = i16;
                                i11 += 5;
                            } else {
                                j9 = (b13 << InterfaceC3351j.a.f6093a0) + (b12 << 8) + b11;
                                this.f6209T = 3;
                                this.f6208S = i15;
                                i11 += 4;
                            }
                        } else {
                            j9 = (b12 << 8) + b11;
                            this.f6209T = 2;
                            this.f6208S = i14;
                            i11 += 3;
                        }
                    } else {
                        j9 = b11;
                        this.f6209T = 1;
                        this.f6208S = i13;
                        i11 += 2;
                    }
                    z9 = z10;
                }
                if (z9) {
                    i10 = 0;
                    while (true) {
                        if (i11 < this.f6206Q) {
                        }
                        i11++;
                        i10++;
                    }
                }
                if (j9 == 0) {
                }
                b2 = this.f6203N[i11];
                while (b2 <= 32) {
                    i11++;
                    b2 = this.f6203N[i11];
                }
                if (b2 != 58) {
                }
            } else {
                i9 = i11;
                z9 = z10;
            }
        } else {
            i9 = i11;
            z9 = z10;
            c10 = '8';
        }
        c11 = '0';
        c12 = '(';
        c13 = ' ';
        j9 = 0;
        i11 = i9;
        if (z9) {
        }
        if (j9 == 0) {
        }
        b2 = this.f6203N[i11];
        while (b2 <= 32) {
        }
        if (b2 != 58) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x014e, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("error, offset " + r22.f5918c + ", char " + r22.f5919d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0194, code lost:
    
        r22.f5918c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0199, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:117:0x014f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dd  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo6855o3() {
        long j9;
        long j10;
        int i9;
        int i10;
        this.f5920e = false;
        char c10 = this.f5919d;
        char c11 = '\"';
        if (c10 != '\"') {
            j9 = JSONReader.f5910M;
            j10 = 1;
            if (c10 == '+') {
                while (true) {
                    i9 = this.f5918c;
                    i10 = this.f6206Q;
                    if (i9 >= i10) {
                        byte[] bArr = this.f6203N;
                        int i11 = i9 + 1;
                        this.f5918c = i11;
                        char c12 = (char) bArr[i9];
                        this.f5919d = c12;
                        if (c12 != '}' && c12 != ']' && c12 != '{' && c12 != '[') {
                            if (c12 != c11 && c12 != '\'') {
                                if (c12 == ',') {
                                    this.f5920e = true;
                                    if (i11 >= i10) {
                                        this.f5919d = (char) 26;
                                        return;
                                    }
                                    this.f5919d = (char) bArr[i11];
                                    while (true) {
                                        char c13 = this.f5919d;
                                        if (c13 <= ' ' && ((1 << c13) & JSONReader.f5910M) != 0) {
                                            int i12 = this.f5918c + 1;
                                            this.f5918c = i12;
                                            if (i12 >= this.f6206Q) {
                                                this.f5919d = (char) 26;
                                                return;
                                            }
                                            this.f5919d = (char) this.f6203N[i12];
                                        }
                                    }
                                    this.f5918c++;
                                } else {
                                    c11 = '\"';
                                }
                            }
                        }
                    } else {
                        this.f5919d = (char) 26;
                    }
                }
            } else if (c10 != 'S') {
                if (c10 == '[') {
                    mo6824g1();
                    int i13 = 0;
                    while (this.f5919d != ']') {
                        if (i13 != 0 && !this.f5920e) {
                            throw new JSONValidException("offset " + this.f5918c);
                        }
                        this.f5920e = false;
                        mo6855o3();
                        i13++;
                    }
                    mo6824g1();
                } else if (c10 != 'f' && c10 != 'n' && c10 != 't') {
                    if (c10 != '{') {
                        if (c10 != '-' && c10 != '.') {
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
                                    throw new JSONException("TODO : " + this.f5919d);
                            }
                        }
                        while (true) {
                            i9 = this.f5918c;
                            i10 = this.f6206Q;
                            if (i9 >= i10) {
                            }
                            c11 = '\"';
                        }
                    } else {
                        mo6824g1();
                        while (this.f5919d != '}') {
                            mo6851n3();
                            mo6855o3();
                        }
                        mo6824g1();
                    }
                }
            } else {
                if (!mo6868s1()) {
                    throw new JSONException("error, offset " + this.f5918c + ", char " + this.f5919d);
                }
                mo6855o3();
            }
        } else {
            j9 = JSONReader.f5910M;
            j10 = 1;
            m7361z3();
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
        if (i14 >= this.f6206Q) {
            this.f5919d = (char) 26;
            return;
        }
        this.f5919d = (char) this.f6203N[i14];
        while (true) {
            char c15 = this.f5919d;
            if (c15 <= ' ' && ((j10 << c15) & j9) != 0) {
                int i15 = this.f5918c + 1;
                this.f5918c = i15;
                if (i15 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                    return;
                }
                this.f5919d = (char) this.f6203N[i15];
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
        if (i9 + 2 >= this.f6206Q || this.f6203N[i9] != 117) {
            return false;
        }
        mo6787U2();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0145, code lost:
    
        r25.f6209T = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0147, code lost:
    
        if (r3 != 26) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
    
        r25.f6208S = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
    
        r25.f6208S = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        r2 = r25.f5919d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0154, code lost:
    
        if (r2 > ' ') goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015c, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f5910M) == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015e, code lost:
    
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
        this.f6207R = this.f5918c - 1;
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
                if (i10 <= this.f6206Q) {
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
                                                    byte[] bArr = this.f6203N;
                                                    int i11 = i10 + 1;
                                                    this.f5918c = i11;
                                                    char c20 = (char) bArr[i10];
                                                    this.f5919d = c20;
                                                    if (c20 != '\"' && c20 != ':' && c20 != '@' && c20 != '\\') {
                                                        if (c20 == 'u') {
                                                            int i12 = i10 + 2;
                                                            this.f5918c = i12;
                                                            byte b2 = bArr[i11];
                                                            int i13 = i10 + 3;
                                                            this.f5918c = i13;
                                                            byte b10 = bArr[i12];
                                                            int i14 = i10 + 4;
                                                            this.f5918c = i14;
                                                            byte b11 = bArr[i13];
                                                            this.f5918c = i10 + 5;
                                                            this.f5919d = JSONReader.m6732i0(b2, b10, b11, bArr[i14]);
                                                        } else if (c20 == 'x') {
                                                            int i15 = i10 + 2;
                                                            this.f5918c = i15;
                                                            byte b12 = bArr[i11];
                                                            this.f5918c = i10 + 3;
                                                            this.f5919d = JSONReader.m6730f0(b12, bArr[i15]);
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
                                                char c21 = this.f5919d;
                                                if (c21 > 127 || i9 >= 8 || (i9 == 0 && c21 == 0)) {
                                                    break;
                                                } else {
                                                    byte b13 = (byte) c21;
                                                    switch (i9) {
                                                        case 0:
                                                            j11 = b13;
                                                            break;
                                                        case 1:
                                                            j9 = b13 << 8;
                                                            j10 = 255;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 2:
                                                            j9 = b13 << InterfaceC3351j.a.f6093a0;
                                                            j10 = 65535;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 3:
                                                            j9 = b13 << 24;
                                                            j10 = 16777215;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 4:
                                                            j9 = b13 << 32;
                                                            j10 = 4294967295L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 5:
                                                            j9 = b13 << 40;
                                                            j10 = 1099511627775L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 6:
                                                            j9 = b13 << 48;
                                                            j10 = 281474976710655L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                        case 7:
                                                            j9 = b13 << 56;
                                                            j10 = 72057594037927935L;
                                                            j11 = j9 + (j11 & j10);
                                                            break;
                                                    }
                                                    int i16 = this.f5918c;
                                                    if (i16 >= this.f6206Q) {
                                                        c12 = 26;
                                                    } else {
                                                        byte[] bArr2 = this.f6203N;
                                                        this.f5918c = i16 + 1;
                                                        c12 = (char) bArr2[i16];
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
            this.f5918c = this.f6207R + 1;
            j11 = 0;
        }
        if (j11 == 0) {
            j11 = -3750763034362895579L;
            int i17 = 0;
            while (true) {
                c10 = this.f5919d;
                if (c10 == c18) {
                    this.f5921f = true;
                    byte[] bArr3 = this.f6203N;
                    int i18 = this.f5918c;
                    int i19 = i18 + 1;
                    this.f5918c = i19;
                    char c22 = (char) bArr3[i18];
                    this.f5919d = c22;
                    if (c22 != '\"' && c22 != ':' && c22 != '@' && c22 != c18) {
                        if (c22 == 'u') {
                            int i20 = i18 + 2;
                            this.f5918c = i20;
                            char c23 = (char) bArr3[i19];
                            int i21 = i18 + 3;
                            this.f5918c = i21;
                            char c24 = (char) bArr3[i20];
                            int i22 = i18 + 4;
                            this.f5918c = i22;
                            char c25 = (char) bArr3[i21];
                            this.f5918c = i18 + 5;
                            this.f5919d = JSONReader.m6732i0(c23, c24, c25, (char) bArr3[i22]);
                        } else if (c22 == 'x') {
                            int i23 = i18 + 2;
                            this.f5918c = i23;
                            char c26 = (char) bArr3[i19];
                            this.f5918c = i18 + 3;
                            this.f5919d = JSONReader.m6730f0(c26, (char) bArr3[i23]);
                        } else if (c22 != '*' && c22 != '+') {
                            switch (c22) {
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (c22) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            this.f5919d = JSONReader.m6729c0(c22);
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
                                            if (i24 >= this.f6206Q) {
                                                c11 = 26;
                                            } else {
                                                byte[] bArr4 = this.f6203N;
                                                this.f5918c = i24 + 1;
                                                c11 = (char) bArr4[i24];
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
            this.f6209T = i17;
            if (c10 == 26) {
                this.f6208S = this.f5918c;
            } else {
                this.f6208S = this.f5918c - 1;
            }
            while (true) {
                char c27 = this.f5919d;
                if (c27 <= ' ' && ((1 << c27) & JSONReader.f5910M) != 0) {
                    mo6824g1();
                }
            }
        }
        if (this.f5919d == ':') {
            int i25 = this.f5918c;
            if (i25 == this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr5 = this.f6203N;
                this.f5918c = i25 + 1;
                this.f5919d = (char) bArr5[i25];
            }
            while (true) {
                char c28 = this.f5919d;
                if (c28 <= ' ' && ((1 << c28) & JSONReader.f5910M) != 0) {
                    int i26 = this.f5918c;
                    if (i26 == this.f6206Q) {
                        this.f5919d = (char) 26;
                        return j11;
                    }
                    byte[] bArr6 = this.f6203N;
                    this.f5918c = i26 + 1;
                    this.f5919d = (char) bArr6[i26];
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
        int i11 = this.f6206Q;
        if (i10 >= i11) {
            return false;
        }
        byte[] bArr = this.f6203N;
        if (bArr[i9] != 101 || bArr[i9 + 1] != 116) {
            return false;
        }
        int i12 = i9 + 2;
        this.f5918c = i12;
        if (i12 >= i11) {
            this.f5919d = (char) 26;
            return true;
        }
        this.f5918c = i9 + 3;
        this.f5919d = (char) bArr[i12];
        while (true) {
            char c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                return true;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6206Q) {
                this.f5919d = (char) 26;
                return true;
            }
            byte[] bArr2 = this.f6203N;
            this.f5918c = i13 + 1;
            this.f5919d = (char) bArr2[i13];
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
        float fM7120e;
        this.f5923h = false;
        char c11 = this.f5919d;
        if (c11 == '\"' || c11 == '\'') {
            byte[] bArr = this.f6203N;
            int i10 = this.f5918c;
            int i11 = i10 + 1;
            this.f5918c = i11;
            char c12 = (char) bArr[i10];
            this.f5919d = c12;
            if (c12 == c11) {
                if (i11 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i10 + 2;
                    this.f5919d = (char) bArr[i11];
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
            byte[] bArr2 = this.f6203N;
            this.f5918c = i12 + 1;
            this.f5919d = (char) bArr2[i12];
        } else if (c13 == '+') {
            byte[] bArr3 = this.f6203N;
            this.f5918c = i12 + 1;
            this.f5919d = (char) bArr3[i12];
        }
        this.f5926k = (byte) 1;
        while (true) {
            char c14 = this.f5919d;
            if (c14 < '0' || c14 > '9') {
                break;
            }
            int i13 = this.f5918c;
            if (i13 == this.f6206Q) {
                this.f5919d = (char) 26;
                this.f5918c = i13 + 1;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i13 + 1;
            this.f5919d = (char) bArr4[i13];
        }
        if (this.f5919d == '.') {
            this.f5926k = (byte) 2;
            byte[] bArr5 = this.f6203N;
            int i14 = this.f5918c;
            this.f5918c = i14 + 1;
            this.f5919d = (char) bArr5[i14];
            while (true) {
                char c15 = this.f5919d;
                if (c15 < '0' || c15 > '9') {
                    break;
                }
                this.f5928m = (byte) (this.f5928m + 1);
                int i15 = this.f5918c;
                if (i15 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    this.f5918c = i15 + 1;
                    break;
                }
                byte[] bArr6 = this.f6203N;
                this.f5918c = i15 + 1;
                this.f5919d = (char) bArr6[i15];
            }
        }
        char c16 = this.f5919d;
        if (c16 == 'e' || c16 == 'E') {
            byte[] bArr7 = this.f6203N;
            int i16 = this.f5918c;
            int i17 = i16 + 1;
            this.f5918c = i17;
            char c17 = (char) bArr7[i16];
            this.f5919d = c17;
            if (c17 == '-') {
                this.f5918c = i16 + 2;
                this.f5919d = (char) bArr7[i17];
                i9 = 0;
                z9 = true;
            } else {
                if (c17 == '+') {
                    this.f5918c = i16 + 2;
                    this.f5919d = (char) bArr7[i17];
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
                if (i18 == this.f6206Q) {
                    this.f5919d = (char) 26;
                    this.f5918c = i18 + 1;
                    break;
                }
                byte[] bArr8 = this.f6203N;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr8[i18];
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
                byte[] bArr9 = this.f6203N;
                int i20 = i19 + 1;
                this.f5918c = i20;
                if (bArr9[i19] == 117) {
                    int i21 = i19 + 2;
                    this.f5918c = i21;
                    if (bArr9[i20] == 108) {
                        int i22 = i19 + 3;
                        this.f5918c = i22;
                        if (bArr9[i21] == 108) {
                            this.f5923h = true;
                            if (i22 == this.f6206Q) {
                                this.f5919d = (char) 26;
                                this.f5918c = i19 + 4;
                            } else {
                                this.f5918c = i19 + 4;
                                this.f5919d = (char) bArr9[i22];
                            }
                            z10 = true;
                        }
                    }
                }
                z10 = false;
            } else {
                if (c19 == 't') {
                    byte[] bArr10 = this.f6203N;
                    int i23 = i19 + 1;
                    this.f5918c = i23;
                    if (bArr10[i19] == 114) {
                        int i24 = i19 + 2;
                        this.f5918c = i24;
                        if (bArr10[i23] == 117) {
                            int i25 = i19 + 3;
                            this.f5918c = i25;
                            if (bArr10[i24] == 101) {
                                if (i25 == this.f6206Q) {
                                    this.f5919d = (char) 26;
                                    this.f5918c = i19 + 4;
                                } else {
                                    this.f5918c = i19 + 4;
                                    this.f5919d = (char) bArr10[i25];
                                }
                                f10 = 1.0f;
                                z10 = true;
                            }
                        }
                    }
                } else if (c19 == 'f') {
                    byte[] bArr11 = this.f6203N;
                    int i26 = i19 + 1;
                    this.f5918c = i26;
                    if (bArr11[i19] == 97) {
                        int i27 = i19 + 2;
                        this.f5918c = i27;
                        if (bArr11[i26] == 108) {
                            int i28 = i19 + 3;
                            this.f5918c = i28;
                            if (bArr11[i27] == 115) {
                                int i29 = i19 + 4;
                                this.f5918c = i29;
                                if (bArr11[i28] == 101) {
                                    if (i29 == this.f6206Q) {
                                        this.f5919d = (char) 26;
                                        this.f5918c = i19 + 5;
                                    } else {
                                        this.f5918c = i19 + 5;
                                        this.f5919d = (char) bArr11[i29];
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
            if (i32 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr12 = this.f6203N;
                this.f5918c = i32 + 1;
                this.f5919d = (char) bArr12[i32];
            }
        }
        if (!z10) {
            if (strMo6819e3 != null) {
                try {
                    fM7120e = Float.parseFloat(strMo6819e3);
                } catch (NumberFormatException e10) {
                    throw new JSONException(m6763J0(), e10);
                }
            } else {
                fM7120e = C3319b.m7120e(this.f6203N, i12 - 1, i31);
            }
            f10 = fM7120e;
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
                if (i33 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr13 = this.f6203N;
                    this.f5918c = i33 + 1;
                    this.f5919d = (char) bArr13[i33];
                }
            }
        }
        while (true) {
            c10 = this.f5919d;
            if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                break;
            }
            int i34 = this.f5918c;
            if (i34 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr14 = this.f6203N;
                this.f5918c = i34 + 1;
                this.f5919d = (char) bArr14[i34];
            }
        }
        boolean z11 = c10 == ',';
        this.f5920e = z11;
        if (z11) {
            int i35 = this.f5918c;
            if (i35 >= this.f6206Q) {
                this.f5919d = (char) 26;
                return f10;
            }
            byte[] bArr15 = this.f6203N;
            this.f5918c = i35 + 1;
            this.f5919d = (char) bArr15[i35];
            while (true) {
                char c21 = this.f5919d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i36 = this.f5918c;
                if (i36 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr16 = this.f6203N;
                    this.f5918c = i36 + 1;
                    this.f5919d = (char) bArr16[i36];
                }
            }
        }
        return f10;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[FALL_THROUGH] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo6874u0() {
        int i9;
        int i10 = this.f6208S;
        int i11 = this.f6207R;
        int i12 = i10 - i11;
        if (!this.f5921f) {
            return new String(this.f6203N, i11, i12, this.f6210U ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.f6209T];
        int i13 = 0;
        while (i11 < this.f6208S) {
            byte[] bArr = this.f6203N;
            byte bM6732i0 = bArr[i11];
            if (bM6732i0 < 0) {
                switch ((bM6732i0 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b2 = bArr[i11 + 1];
                        if ((b2 & InterfaceC3351j.a.f6080O) != 128) {
                            throw new JSONException("malformed input around byte " + i11);
                        }
                        i9 = (b2 & InterfaceC3351j.a.f6103f0) | ((bM6732i0 & 31) << 6);
                        i11 += 2;
                        break;
                    case 14:
                        byte b10 = bArr[i11 + 1];
                        int i14 = i11 + 2;
                        byte b11 = bArr[i14];
                        if ((b10 & InterfaceC3351j.a.f6080O) != 128 || (b11 & InterfaceC3351j.a.f6080O) != 128) {
                            throw new JSONException("malformed input around byte " + i14);
                        }
                        i9 = (b11 & InterfaceC3351j.a.f6103f0) | ((bM6732i0 & 15) << 12) | ((b10 & InterfaceC3351j.a.f6103f0) << 6);
                        i11 += 3;
                        break;
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + i11);
                }
                cArr[i13] = (char) i9;
            } else {
                if (bM6732i0 == 92) {
                    int i15 = i11 + 1;
                    byte b12 = (char) bArr[i15];
                    if (b12 == 34 || b12 == 58 || b12 == 64 || b12 == 92) {
                        i11 = i15;
                        bM6732i0 = b12;
                    } else if (b12 == 117) {
                        byte b13 = bArr[i11 + 2];
                        byte b14 = bArr[i11 + 3];
                        byte b15 = bArr[i11 + 4];
                        i11 += 5;
                        bM6732i0 = JSONReader.m6732i0(b13, b14, b15, bArr[i11]);
                    } else if (b12 == 120) {
                        byte b16 = bArr[i11 + 2];
                        i11 += 3;
                        bM6732i0 = JSONReader.m6730f0(b16, bArr[i11]);
                    } else if (b12 != 42 && b12 != 43) {
                        switch (b12) {
                            default:
                                switch (b12) {
                                    case 60:
                                    case 61:
                                    case 62:
                                        break;
                                    default:
                                        bM6732i0 = JSONReader.m6729c0(b12);
                                        i11 = i15;
                                        break;
                                }
                            case 45:
                            case 46:
                            case 47:
                                break;
                        }
                    }
                } else if (bM6732i0 == 34) {
                    return new String(cArr);
                }
                cArr[i13] = (char) bM6732i0;
                i11++;
            }
            i13++;
        }
        return new String(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo6875u2() {
        char c10;
        char c11;
        if (this.f5919d == 'n') {
            byte[] bArr = this.f6203N;
            int i9 = this.f5918c;
            if (bArr[i9] == 117 && bArr[i9 + 1] == 108 && bArr[i9 + 2] == 108) {
                if (i9 + 3 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5919d = (char) bArr[i9 + 3];
                }
                this.f5918c = i9 + 4;
                while (true) {
                    c10 = this.f5919d;
                    if (c10 > ' ' || ((1 << c10) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i10 = this.f5918c;
                    if (i10 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr2 = this.f6203N;
                        this.f5918c = i10 + 1;
                        this.f5919d = (char) bArr2[i10];
                    }
                }
                boolean z9 = c10 == ',';
                this.f5920e = z9;
                if (z9) {
                    int i11 = this.f5918c;
                    if (i11 == this.f6206Q) {
                        c11 = 26;
                    } else {
                        byte[] bArr3 = this.f6203N;
                        this.f5918c = i11 + 1;
                        c11 = (char) bArr3[i11];
                    }
                    this.f5919d = c11;
                    while (true) {
                        char c12 = this.f5919d;
                        if (c12 > ' ' || ((1 << c12) & JSONReader.f5910M) == 0) {
                            break;
                        }
                        int i12 = this.f5918c;
                        if (i12 >= this.f6206Q) {
                            this.f5919d = (char) 26;
                        } else {
                            byte[] bArr4 = this.f6203N;
                            this.f5918c = i12 + 1;
                            this.f5919d = (char) bArr4[i12];
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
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
            byte[] bArr = this.f6203N;
            int i10 = i9 + 1;
            this.f5918c = i10;
            char c13 = (char) bArr[i9];
            this.f5919d = c13;
            if (c13 == c12) {
                if (i10 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i9 + 2;
                    this.f5919d = (char) bArr[i10];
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
            byte[] bArr2 = this.f6203N;
            int i11 = this.f5918c;
            this.f5918c = i11 + 1;
            this.f5919d = (char) bArr2[i11];
            z9 = true;
        } else {
            if (c14 == '+') {
                byte[] bArr3 = this.f6203N;
                int i12 = this.f5918c;
                this.f5918c = i12 + 1;
                this.f5919d = (char) bArr3[i12];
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
            if (i15 == this.f6206Q) {
                this.f5919d = (char) 26;
                this.f5918c = i15 + 1;
                i13 = i14;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i15 + 1;
            this.f5919d = (char) bArr4[i15];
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
            if (i16 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr5 = this.f6203N;
                this.f5918c = i16 + 1;
                this.f5919d = (char) bArr5[i16];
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
            if (i17 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr6 = this.f6203N;
                this.f5918c = i17 + 1;
                this.f5919d = (char) bArr6[i17];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i18 = this.f5918c;
            if (i18 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr7 = this.f6203N;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr7[i18];
            }
        }
        boolean z11 = c11 == ',';
        this.f5920e = z11;
        if (z11) {
            int i19 = this.f5918c;
            if (i19 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr8 = this.f6203N;
                this.f5918c = i19 + 1;
                this.f5919d = (char) bArr8[i19];
                while (true) {
                    char c18 = this.f5919d;
                    if (c18 > ' ' || ((1 << c18) & JSONReader.f5910M) == 0) {
                        break;
                    }
                    int i20 = this.f5918c;
                    if (i20 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr9 = this.f6203N;
                        this.f5918c = i20 + 1;
                        this.f5919d = (char) bArr9[i20];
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
    public final int mo6885x2() {
        char c10;
        boolean z9;
        boolean z10;
        char c11;
        char c12;
        char c13;
        int i9 = this.f5918c;
        char c14 = this.f5919d;
        if (c14 == '\"' || c14 == '\'') {
            byte[] bArr = this.f6203N;
            this.f5918c = i9 + 1;
            this.f5919d = (char) bArr[i9];
            c10 = c14;
        } else {
            c10 = 0;
        }
        char c15 = this.f5919d;
        if (c15 == '-') {
            byte[] bArr2 = this.f6203N;
            int i10 = this.f5918c;
            this.f5918c = i10 + 1;
            this.f5919d = (char) bArr2[i10];
            z9 = true;
        } else {
            if (c15 == '+') {
                byte[] bArr3 = this.f6203N;
                int i11 = this.f5918c;
                this.f5918c = i11 + 1;
                this.f5919d = (char) bArr3[i11];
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
            if (i14 == this.f6206Q) {
                this.f5919d = (char) 26;
                i12 = i13;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i14 + 1;
            this.f5919d = (char) bArr4[i14];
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
                throw new JSONException("int overflow, value " + bigIntegerM6867s0.toString());
            }
        }
        if (c10 != 0) {
            int i15 = i9 + 1;
            int i16 = this.f5918c;
            this.f5923h = i15 == i16;
            if (i16 == this.f6206Q) {
                c13 = 26;
            } else {
                byte[] bArr5 = this.f6203N;
                this.f5918c = i16 + 1;
                c13 = (char) bArr5[i16];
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
            if (i17 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr6 = this.f6203N;
                this.f5918c = i17 + 1;
                this.f5919d = (char) bArr6[i17];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i18 = this.f5918c;
            if (i18 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr7 = this.f6203N;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr7[i18];
            }
        }
        boolean z11 = c11 == ',';
        this.f5920e = z11;
        if (z11) {
            int i19 = this.f5918c;
            if (i19 == this.f6206Q) {
                c12 = 26;
            } else {
                byte[] bArr8 = this.f6203N;
                this.f5918c = i19 + 1;
                c12 = (char) bArr8[i19];
            }
            this.f5919d = c12;
            while (true) {
                char c19 = this.f5919d;
                if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i20 = this.f5918c;
                if (i20 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr9 = this.f6203N;
                    this.f5918c = i20 + 1;
                    this.f5919d = (char) bArr9[i20];
                }
            }
        }
        return z9 ? -i12 : i12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        r16 = 0;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Long mo6888y2() {
        char c10;
        boolean z9;
        long j9;
        boolean z10;
        char c11;
        int i9 = this.f5918c;
        char c12 = this.f5919d;
        if (c12 == '\"' || c12 == '\'') {
            byte[] bArr = this.f6203N;
            int i10 = i9 + 1;
            this.f5918c = i10;
            char c13 = (char) bArr[i9];
            this.f5919d = c13;
            if (c13 == c12) {
                if (i10 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i9 + 2;
                    this.f5919d = (char) bArr[i10];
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
            byte[] bArr2 = this.f6203N;
            int i11 = this.f5918c;
            int i12 = i11 + 1;
            this.f5918c = i12;
            char c15 = (char) bArr2[i11];
            this.f5919d = c15;
            if (c15 == c10) {
                if (i12 == this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    this.f5918c = i11 + 2;
                    this.f5919d = (char) bArr2[i12];
                }
                mo6837k1(',');
                return null;
            }
            z9 = true;
        } else {
            if (c14 == '+') {
                byte[] bArr3 = this.f6203N;
                int i13 = this.f5918c;
                this.f5918c = i13 + 1;
                this.f5919d = (char) bArr3[i13];
            }
            z9 = false;
        }
        long j10 = 0;
        while (true) {
            char c16 = this.f5919d;
            if (c16 < '0' || c16 > '9') {
                break;
            }
            j9 = 0;
            long j11 = (10 * j10) + (c16 - '0');
            if (j11 < j10) {
                z10 = true;
                break;
            }
            int i14 = this.f5918c;
            if (i14 == this.f6206Q) {
                this.f5919d = (char) 26;
                j10 = j11;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i14 + 1;
            this.f5919d = (char) bArr4[i14];
            j10 = j11;
        }
        z10 = false;
        char c17 = this.f5919d;
        if (c17 == '.' || c17 == 'e' || c17 == 'E' || c17 == 't' || c17 == 'f' || c17 == 'n' || c17 == '{' || c17 == '[' || z10 || !(c10 == 0 || c17 == c10)) {
            this.f5918c = i9;
            this.f5919d = c12;
            mo6799Y2();
            return m6881w0();
        }
        if (c10 != 0) {
            int i15 = this.f5918c;
            if (i15 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr5 = this.f6203N;
                this.f5918c = i15 + 1;
                this.f5919d = (char) bArr5[i15];
            }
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
            int i16 = this.f5918c;
            if (i16 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr6 = this.f6203N;
                this.f5918c = i16 + 1;
                this.f5919d = (char) bArr6[i16];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == j9) {
                break;
            }
            int i17 = this.f5918c;
            if (i17 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr7 = this.f6203N;
                this.f5918c = i17 + 1;
                this.f5919d = (char) bArr7[i17];
            }
        }
        boolean z11 = c11 == ',';
        this.f5920e = z11;
        if (z11) {
            int i18 = this.f5918c;
            if (i18 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr8 = this.f6203N;
                this.f5918c = i18 + 1;
                this.f5919d = (char) bArr8[i18];
                while (true) {
                    char c19 = this.f5919d;
                    if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == j9) {
                        break;
                    }
                    int i19 = this.f5918c;
                    if (i19 >= this.f6206Q) {
                        this.f5919d = (char) 26;
                    } else {
                        byte[] bArr9 = this.f6203N;
                        this.f5918c = i19 + 1;
                        this.f5919d = (char) bArr9[i19];
                    }
                }
            }
        }
        if (z9) {
            j10 = -j10;
        }
        return Long.valueOf(j10);
    }

    /* renamed from: y3 */
    public void mo7360y3() {
        String str;
        int i9;
        byte b2 = this.f5919d;
        int i10 = this.f5918c;
        this.f5922g = false;
        int i11 = i10;
        int i12 = 0;
        boolean z9 = true;
        while (true) {
            byte[] bArr = this.f6203N;
            byte b10 = bArr[i11];
            if (b10 == 92) {
                this.f5922g = true;
                int i13 = i11 + 1;
                byte b11 = bArr[i13];
                if (b11 == 117) {
                    i13 = i11 + 5;
                } else if (b11 == 120) {
                    i13 = i11 + 3;
                }
                i11 = i13 + 1;
            } else if (b10 < 0) {
                switch ((b10 & 255) >> 4) {
                    case 12:
                    case 13:
                        i11 += 2;
                        break;
                    case 14:
                        i11 += 3;
                        break;
                    default:
                        if ((b10 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i11);
                        }
                        i11 += 4;
                        i12++;
                        break;
                }
                z9 = false;
            } else {
                if (b10 == b2) {
                    if (this.f5922g) {
                        char[] cArr = new char[i12];
                        int i14 = 0;
                        while (true) {
                            byte[] bArr2 = this.f6203N;
                            byte b12 = bArr2[i10];
                            if (b12 == 92) {
                                int i15 = i10 + 1;
                                byte bM6732i0 = bArr2[i15];
                                if (bM6732i0 != 34 && bM6732i0 != 92) {
                                    if (bM6732i0 == 117) {
                                        byte b13 = bArr2[i10 + 2];
                                        byte b14 = bArr2[i10 + 3];
                                        byte b15 = bArr2[i10 + 4];
                                        i9 = i10 + 5;
                                        bM6732i0 = JSONReader.m6732i0(b13, b14, b15, bArr2[i9]);
                                    } else if (bM6732i0 != 120) {
                                        bM6732i0 = JSONReader.m6729c0(bM6732i0);
                                    } else {
                                        byte b16 = bArr2[i10 + 2];
                                        i9 = i10 + 3;
                                        bM6732i0 = JSONReader.m6730f0(b16, bArr2[i9]);
                                    }
                                    i15 = i9;
                                }
                                cArr[i14] = (char) bM6732i0;
                                i10 = i15 + 1;
                            } else if (b12 == 34) {
                                str = new String(cArr);
                                i11 = i10;
                            } else if (b12 >= 0) {
                                cArr[i14] = (char) b12;
                                i10++;
                            } else {
                                switch ((b12 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i16 = i10 + 1;
                                        i10 += 2;
                                        cArr[i14] = (char) ((bArr2[i16] & InterfaceC3351j.a.f6103f0) | ((b12 & 31) << 6));
                                        break;
                                    case 14:
                                        int i17 = i10 + 2;
                                        byte b17 = bArr2[i10 + 1];
                                        i10 += 3;
                                        cArr[i14] = (char) ((bArr2[i17] & InterfaceC3351j.a.f6103f0) | ((b12 & 15) << 12) | ((b17 & InterfaceC3351j.a.f6103f0) << 6));
                                        break;
                                    default:
                                        if ((b12 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i10);
                                        }
                                        byte b18 = bArr2[i10 + 1];
                                        int i18 = i10 + 3;
                                        byte b19 = bArr2[i10 + 2];
                                        i10 += 4;
                                        byte b20 = bArr2[i18];
                                        int i19 = (((b12 << 18) ^ (b18 << JSONReader.f5907J)) ^ (b19 << 6)) ^ (3678080 ^ b20);
                                        if ((b18 & InterfaceC3351j.a.f6080O) != 128 || (b19 & InterfaceC3351j.a.f6080O) != 128 || (b20 & InterfaceC3351j.a.f6080O) != 128 || i19 < 65536 || i19 >= 1114112) {
                                            break;
                                        } else {
                                            int i20 = i14 + 1;
                                            cArr[i14] = (char) ((i19 >>> 10) + 55232);
                                            cArr[i20] = (char) ((i19 & 1023) + 56320);
                                            i14 = i20;
                                            break;
                                        }
                                }
                            }
                            i14++;
                        }
                        throw new JSONException("malformed input around byte " + i10);
                    }
                    if (z9) {
                        int i21 = this.f5918c;
                        str = new String(bArr, i21, i11 - i21, StandardCharsets.US_ASCII);
                    } else {
                        int i22 = this.f5918c;
                        str = new String(bArr, i22, i11 - i22, StandardCharsets.UTF_8);
                    }
                    int i23 = i11 + 1;
                    byte b21 = this.f6203N[i23];
                    while (b21 <= 32 && ((1 << b21) & JSONReader.f5910M) != 0) {
                        i23++;
                        b21 = this.f6203N[i23];
                    }
                    this.f5920e = b21 == 44;
                    if (b21 == 44) {
                        this.f5918c = i23 + 1;
                        mo6824g1();
                    } else {
                        this.f5918c = i23 + 1;
                        this.f5919d = (char) b21;
                    }
                    this.f5933r = str;
                    return;
                }
                i11++;
            }
            i12++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo6889z0() {
        byte b2;
        int i9;
        int i10;
        byte bM6729c0;
        int i11;
        byte bM6732i0;
        byte b10;
        byte b11;
        long j9;
        long j10;
        int i12 = this.f6207R;
        boolean z9 = C3359l.f6161f;
        byte b12 = InterfaceC3351j.a.f6137w0;
        byte b13 = 92;
        if (z9) {
            int i13 = 0;
            long j11 = 0;
            while (i12 < this.f6206Q) {
                byte[] bArr = this.f6203N;
                byte bM6732i02 = bArr[i12];
                if (bM6732i02 == b13) {
                    int i14 = i12 + 1;
                    byte b14 = bArr[i14];
                    if (b14 == 117) {
                        byte b15 = bArr[i12 + 2];
                        byte b16 = bArr[i12 + 3];
                        byte b17 = bArr[i12 + 4];
                        i12 += 5;
                        bM6732i02 = JSONReader.m6732i0(b15, b16, b17, bArr[i12]);
                    } else if (b14 != b12) {
                        bM6732i02 = JSONReader.m6729c0(b14);
                        i12 = i14;
                    } else {
                        byte b18 = bArr[i12 + 2];
                        i12 += 3;
                        bM6732i02 = JSONReader.m6730f0(b18, bArr[i12]);
                    }
                } else if (bM6732i02 == -61 || bM6732i02 == -62) {
                    i12++;
                    bM6732i02 = (char) ((bArr[i12] & InterfaceC3351j.a.f6103f0) | ((bM6732i02 & 31) << 6));
                } else {
                    if (bM6732i02 == 34) {
                    }
                    if (j11 != 0) {
                        return j11;
                    }
                }
                if (i13 >= 8 || bM6732i02 > 255 || bM6732i02 < 0 || (i13 == 0 && bM6732i02 == 0)) {
                    i12 = this.f6207R;
                    j11 = 0;
                    if (j11 != 0) {
                    }
                } else {
                    if ((bM6732i02 != 95 && bM6732i02 != 45) || (b11 = this.f6203N[i12 + 1]) == 34 || b11 == 39 || b11 == bM6732i02) {
                        if (bM6732i02 >= 65 && bM6732i02 <= 90) {
                            bM6732i02 = (char) (bM6732i02 + 32);
                        }
                        switch (i13) {
                            case 0:
                                j11 = bM6732i02;
                                break;
                            case 1:
                                j9 = bM6732i02 << 8;
                                j10 = 255;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 2:
                                j9 = bM6732i02 << InterfaceC3351j.a.f6093a0;
                                j10 = 65535;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 3:
                                j9 = bM6732i02 << 24;
                                j10 = 16777215;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 4:
                                j9 = bM6732i02 << 32;
                                j10 = 4294967295L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 5:
                                j9 = bM6732i02 << 40;
                                j10 = 1099511627775L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 6:
                                j9 = bM6732i02 << 48;
                                j10 = 281474976710655L;
                                j11 = (j11 & j10) + j9;
                                break;
                            case 7:
                                j9 = bM6732i02 << 56;
                                j10 = 72057594037927935L;
                                j11 = (j11 & j10) + j9;
                                break;
                        }
                        i13++;
                    }
                    i12++;
                    b12 = InterfaceC3351j.a.f6137w0;
                    b13 = 92;
                }
            }
            if (j11 != 0) {
            }
        }
        long j12 = -3750763034362895579L;
        if (this.f6210U && !this.f5921f) {
            for (int i15 = this.f6207R; i15 < this.f6208S; i15++) {
                byte[] bArr2 = this.f6203N;
                byte b19 = (char) bArr2[i15];
                if (b19 >= 65 && b19 <= 90) {
                    b19 = (char) (b19 + 32);
                }
                if ((b19 != 95 && b19 != 45) || (b10 = bArr2[i15 + 1]) == 34 || b10 == 39 || b10 == b19) {
                    j12 = (b19 ^ j12) * 1099511628211L;
                }
            }
            return j12;
        }
        while (true) {
            byte[] bArr3 = this.f6203N;
            byte b20 = bArr3[i12];
            if (b20 == 92) {
                int i16 = i12 + 1;
                char c10 = (char) bArr3[i16];
                if (c10 == 'u') {
                    byte b21 = bArr3[i12 + 2];
                    byte b22 = bArr3[i12 + 3];
                    byte b23 = bArr3[i12 + 4];
                    i11 = i12 + 5;
                    bM6732i0 = JSONReader.m6732i0(b21, b22, b23, bArr3[i11]);
                } else if (c10 != 'x') {
                    bM6729c0 = JSONReader.m6729c0(c10);
                    i10 = i16 + 1;
                } else {
                    byte b24 = bArr3[i12 + 2];
                    i11 = i12 + 3;
                    bM6732i0 = JSONReader.m6730f0(b24, bArr3[i11]);
                }
                i16 = i11;
                bM6729c0 = bM6732i0;
                i10 = i16 + 1;
            } else {
                if (b20 == 34) {
                    return j12;
                }
                if (b20 >= 0) {
                    if (b20 >= 65 && b20 <= 90) {
                        b20 = (char) (b20 + 32);
                    }
                    byte b25 = b20;
                    i10 = i12 + 1;
                    bM6729c0 = b25;
                } else {
                    switch ((b20 & 255) >> 4) {
                        case 12:
                        case 13:
                            b2 = (char) ((bArr3[i12 + 1] & InterfaceC3351j.a.f6103f0) | ((b20 & 31) << 6));
                            i9 = i12 + 2;
                            break;
                        case 14:
                            b2 = (char) ((bArr3[i12 + 2] & InterfaceC3351j.a.f6103f0) | ((b20 & 15) << 12) | ((bArr3[i12 + 1] & InterfaceC3351j.a.f6103f0) << 6));
                            i9 = i12 + 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i12);
                    }
                    i10 = i9;
                    bM6729c0 = b2;
                }
            }
            if (bM6729c0 != 95) {
                j12 = (bM6729c0 ^ j12) * 1099511628211L;
            }
            i12 = i10;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007e, code lost:
    
        r16 = r5;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long mo6890z2() {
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
            byte[] bArr = this.f6203N;
            this.f5918c = i9 + 1;
            this.f5919d = (char) bArr[i9];
            c10 = c14;
        } else {
            c10 = 0;
        }
        char c15 = this.f5919d;
        if (c15 == '-') {
            byte[] bArr2 = this.f6203N;
            int i10 = this.f5918c;
            this.f5918c = i10 + 1;
            this.f5919d = (char) bArr2[i10];
            z9 = true;
        } else {
            if (c15 == '+') {
                byte[] bArr3 = this.f6203N;
                int i11 = this.f5918c;
                this.f5918c = i11 + 1;
                this.f5919d = (char) bArr3[i11];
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
            if (i12 == this.f6206Q) {
                this.f5919d = (char) 26;
                j9 = j10;
                break;
            }
            byte[] bArr4 = this.f6203N;
            this.f5918c = i12 + 1;
            this.f5919d = (char) bArr4[i12];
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
            if (i14 == this.f6206Q) {
                c13 = 26;
            } else {
                byte[] bArr5 = this.f6203N;
                this.f5918c = i14 + 1;
                c13 = (char) bArr5[i14];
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
            if (i15 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr6 = this.f6203N;
                this.f5918c = i15 + 1;
                this.f5919d = (char) bArr6[i15];
            }
        }
        while (true) {
            c11 = this.f5919d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f5910M) == 0) {
                break;
            }
            int i16 = this.f5918c;
            if (i16 >= this.f6206Q) {
                this.f5919d = (char) 26;
            } else {
                byte[] bArr7 = this.f6203N;
                this.f5918c = i16 + 1;
                this.f5919d = (char) bArr7[i16];
            }
        }
        boolean z12 = c11 == ',';
        this.f5920e = z12;
        if (z12) {
            int i17 = this.f5918c;
            if (i17 == this.f6206Q) {
                c12 = 26;
            } else {
                byte[] bArr8 = this.f6203N;
                this.f5918c = i17 + 1;
                c12 = (char) bArr8[i17];
            }
            this.f5919d = c12;
            while (true) {
                char c19 = this.f5919d;
                if (c19 > ' ' || ((1 << c19) & JSONReader.f5910M) == 0) {
                    break;
                }
                int i18 = this.f5918c;
                if (i18 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                } else {
                    byte[] bArr9 = this.f6203N;
                    this.f5918c = i18 + 1;
                    this.f5919d = (char) bArr9[i18];
                }
            }
        }
        return z10 ? -j9 : j9;
    }

    /* renamed from: z3 */
    public void m7361z3() {
        int i9;
        byte b2;
        byte b10 = this.f5919d;
        while (true) {
            i9 = this.f5918c;
            if (i9 + 4 >= this.f6206Q) {
                break;
            }
            int i10 = i9 + 4;
            byte[] bArr = this.f6203N;
            if (i10 >= bArr.length) {
                break;
            }
            byte b11 = bArr[i9];
            byte b12 = bArr[i9 + 1];
            byte b13 = bArr[i9 + 2];
            byte b14 = bArr[i9 + 3];
            if (b11 == 92 || b12 == 92 || b13 == 92 || b14 == 92 || b11 == 34 || b12 == 34 || b13 == 34 || b14 == 34) {
                break;
            } else {
                this.f5918c = i9 + 4;
            }
        }
        byte[] bArr2 = this.f6203N;
        this.f5918c = i9 + 1;
        byte b15 = bArr2[i9];
        while (true) {
            if (b15 != 92) {
                if (b15 != b10) {
                    int i11 = this.f5918c;
                    if (i11 >= this.f6206Q) {
                        break;
                    }
                    byte[] bArr3 = this.f6203N;
                    this.f5918c = i11 + 1;
                    b15 = bArr3[i11];
                } else {
                    int i12 = this.f5918c;
                    if (i12 < this.f6206Q) {
                        byte[] bArr4 = this.f6203N;
                        this.f5918c = i12 + 1;
                        b2 = bArr4[i12];
                    }
                }
            } else {
                byte[] bArr5 = this.f6203N;
                int i13 = this.f5918c;
                int i14 = i13 + 1;
                this.f5918c = i14;
                byte b16 = bArr5[i13];
                if (b16 == 92 || b16 == 34) {
                    this.f5918c = i13 + 2;
                    b15 = bArr5[i14];
                } else if (b16 == 117) {
                    this.f5918c = i13 + 6;
                    b15 = bArr5[i13 + 5];
                } else {
                    JSONReader.m6729c0(b16);
                    b15 = b16;
                }
            }
        }
        b2 = 26;
        while (b2 <= 32 && ((1 << b2) & JSONReader.f5910M) != 0) {
            byte[] bArr6 = this.f6203N;
            int i15 = this.f5918c;
            this.f5918c = i15 + 1;
            b2 = bArr6[i15];
        }
        boolean z9 = b2 == 44;
        this.f5920e = z9;
        if (z9) {
            int i16 = this.f5918c;
            if (i16 >= this.f6206Q) {
                this.f5919d = (char) 26;
                return;
            }
            b2 = this.f6203N[i16];
            while (b2 <= 32 && ((1 << b2) & JSONReader.f5910M) != 0) {
                int i17 = this.f5918c + 1;
                this.f5918c = i17;
                if (i17 >= this.f6206Q) {
                    this.f5919d = (char) 26;
                    return;
                }
                b2 = this.f6203N[i17];
            }
            this.f5918c++;
        }
        this.f5919d = (char) b2;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo6872t2() {
        byte[] bArr;
        int i9;
        int i10;
        char c10;
        byte b2;
        mo6824g1();
        if (this.f5919d == '\'') {
            int i11 = this.f5918c;
            this.f5918c = i11 + 1;
            while (true) {
                bArr = this.f6203N;
                i9 = this.f5918c;
                i10 = i9 + 1;
                this.f5918c = i10;
                c10 = (char) bArr[i9];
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
                this.f5919d = (char) bArr[i10];
                int i13 = (i12 - i11) - 2;
                if (i13 == 0) {
                    return new byte[0];
                }
                if (i13 % 2 == 0) {
                    int i14 = i13 / 2;
                    byte[] bArr2 = new byte[i14];
                    for (int i15 = 0; i15 < i14; i15++) {
                        byte[] bArr3 = this.f6203N;
                        int i16 = (i15 * 2) + i11;
                        byte b10 = bArr3[i16];
                        byte b11 = bArr3[i16 + 1];
                        byte b12 = 55;
                        if (b10 <= 57) {
                            b2 = InterfaceC3351j.a.f6099d0;
                        } else {
                            b2 = 55;
                        }
                        int i17 = b10 - b2;
                        if (b11 <= 57) {
                            b12 = InterfaceC3351j.a.f6099d0;
                        }
                        bArr2[i15] = (byte) ((b11 - b12) | (i17 << 4));
                    }
                    mo6837k1(',');
                    return bArr2;
                }
                throw new JSONException("illegal state. " + i13);
            }
            throw new JSONException("illegal state. " + this.f5919d);
        }
        throw new JSONException("illegal state. " + this.f5919d);
    }

    public C3373o1(JSONReader.C3311b c3311b, byte[] bArr, int i9, int i10) {
        super(c3311b);
        this.f6213X = -1;
        this.f6203N = bArr;
        this.f5918c = i9;
        this.f6204O = i10;
        this.f6212W = null;
        this.f6205P = i9;
        this.f6206Q = i10 + i9;
        mo6824g1();
        while (this.f5919d == '/') {
            mo6824g1();
            if (this.f5919d == '/') {
                mo6847m3();
            } else {
                throw new JSONException("input not support " + this.f5919d + ", offset " + i9);
            }
        }
    }
}
