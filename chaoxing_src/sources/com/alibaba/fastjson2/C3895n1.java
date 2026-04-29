package com.alibaba.fastjson2;

import com.alibaba.fastjson2.C3885l;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.util.C4237b0;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4273t0;
import com.huawei.hms.framework.common.ExceptionCode;
import io.noties.markwon.ext.latex.C34207e;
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
import okhttp3.internal.p819ws.WebSocketProtocol;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.n1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C3895n1 extends JSONReader {

    /* renamed from: N */
    public final String f7919N;

    /* renamed from: O */
    public final char[] f7920O;

    /* renamed from: P */
    public final int f7921P;

    /* renamed from: Q */
    public final int f7922Q;

    /* renamed from: R */
    public final int f7923R;

    /* renamed from: S */
    public int f7924S;

    /* renamed from: T */
    public int f7925T;

    /* renamed from: U */
    public int f7926U;

    /* renamed from: V */
    public int f7927V;

    /* renamed from: W */
    public Closeable f7928W;

    /* renamed from: X */
    public int f7929X;

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0069, code lost:
    
        r11 = r10.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006b, code lost:
    
        if (r11 > ' ') goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0072, code lost:
    
        if (((1 << r11) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0074, code lost:
    
        r11 = r10.f7645c + 1;
        r10.f7645c = r11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007a, code lost:
    
        if (r11 < r14) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007c, code lost:
    
        r10.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x007e, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007f, code lost:
    
        r10.f7646d = r10.f7920O[r11];
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0086, code lost:
    
        r10.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008f, code lost:
    
        if (r11 == 65534) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0094, code lost:
    
        if (r11 != 65279) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x009d, code lost:
    
        if (r10.f7646d != '/') goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a4, code lost:
    
        if (r10.f7646d != '/') goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        mo10129m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cc, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r10.f7646d + ", offset " + r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00cd, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3895n1(JSONReader.C3837b c3837b, byte[] bArr, int i11, int i12) {
        super(c3837b);
        this.f7929X = -1;
        this.f7919N = null;
        this.f7920O = new char[i12 / 2];
        int i13 = i11 + i12;
        int i14 = 0;
        int i15 = i11;
        while (i15 < i13) {
            this.f7920O[i14] = (char) (((bArr[i15] & 255) << 8) | (bArr[i15 + 1] & 255));
            i15 += 2;
            i14++;
        }
        this.f7922Q = i11;
        this.f7921P = i14;
        this.f7923R = i14;
        int i16 = this.f7645c;
        if (i16 >= i14) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = this.f7920O[i16];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i17 = this.f7645c + 1;
            this.f7645c = i17;
            if (i17 >= i12) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = this.f7920O[i17];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K0 */
    public String mo10047K0(String str) {
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            if (!(i11 < this.f7645c) || !(i11 < this.f7923R)) {
                break;
            }
            if (this.f7920O[i11] == '\n') {
                i12++;
                i13 = 1;
            }
            i11++;
            i13++;
        }
        StringBuilder sb2 = new StringBuilder();
        if (str != null && !str.isEmpty()) {
            sb2.append(str);
            sb2.append(", ");
        }
        sb2.append("offset ");
        sb2.append(this.f7645c);
        sb2.append(", character ");
        sb2.append(this.f7646d);
        sb2.append(", line ");
        sb2.append(i12);
        sb2.append(", column ");
        sb2.append(i13);
        sb2.append(", fastjson-version ");
        sb2.append("2.0.19");
        sb2.append(i12 <= 1 ? C34207e.f129636e : '\n');
        char[] cArr = this.f7920O;
        int i14 = this.f7922Q;
        int i15 = this.f7921P;
        if (i15 >= 65535) {
            i15 = 65535;
        }
        sb2.append(cArr, i14, i15);
        return sb2.toString();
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
    public ZonedDateTime mo10121k3(int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25;
        char c26;
        char c27;
        char c28;
        char c29;
        char c31;
        char c32;
        char c33;
        char c34;
        char c35;
        boolean z11;
        int i12;
        char c36;
        char c37;
        char c38;
        char[] cArr;
        char c39;
        int i13;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        char c51;
        char c52;
        C3895n1 c3895n1;
        ZoneId zoneIdM11211a;
        char c53 = this.f7646d;
        if (c53 != '\"' && c53 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i11 < 19) {
            return null;
        }
        char[] cArr2 = this.f7920O;
        int i14 = this.f7645c;
        char c54 = cArr2[i14];
        char c55 = cArr2[i14 + 1];
        char c56 = cArr2[i14 + 2];
        char c57 = cArr2[i14 + 3];
        char c58 = cArr2[i14 + 4];
        char c59 = cArr2[i14 + 5];
        char c61 = cArr2[i14 + 6];
        char c62 = cArr2[i14 + 7];
        char c63 = cArr2[i14 + 8];
        char c64 = cArr2[i14 + 9];
        char c65 = cArr2[i14 + 10];
        char c66 = cArr2[i14 + 11];
        char c67 = cArr2[i14 + 12];
        char c68 = cArr2[i14 + 13];
        char c69 = cArr2[i14 + 14];
        char c71 = cArr2[i14 + 15];
        char c72 = cArr2[i14 + 16];
        char c73 = cArr2[i14 + 17];
        char c74 = cArr2[i14 + 18];
        char c75 = i11 == 19 ? C34207e.f129636e : cArr2[i14 + 19];
        char c76 = '0';
        switch (i11) {
            case 19:
            case 20:
                c11 = c54;
                c12 = c55;
                c13 = c56;
                c14 = c57;
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c27 = 0;
                c28 = '0';
                c29 = 0;
                break;
            case 21:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c12 = c55;
                c13 = c56;
                c14 = c57;
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 22:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c19 = cArr2[i14 + 21];
                c12 = c55;
                c13 = c56;
                c14 = c57;
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 23:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c19 = cArr2[i14 + 21];
                c12 = c55;
                c21 = cArr2[i14 + 22];
                c13 = c56;
                c14 = c57;
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 24:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c19 = cArr2[i14 + 21];
                c12 = c55;
                c21 = cArr2[i14 + 22];
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 25:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c19 = cArr2[i14 + 21];
                c12 = c55;
                c21 = cArr2[i14 + 22];
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c23 = cArr2[i14 + 24];
                c15 = c59;
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 26:
                c27 = cArr2[i14 + 20];
                c11 = c54;
                c19 = cArr2[i14 + 21];
                c12 = c55;
                c21 = cArr2[i14 + 22];
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c23 = cArr2[i14 + 24];
                c15 = c59;
                c24 = cArr2[i14 + 25];
                c16 = c61;
                c17 = c63;
                c18 = c64;
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 27:
                c27 = cArr2[i14 + 20];
                char c77 = cArr2[i14 + 21];
                c11 = c54;
                c19 = c77;
                c12 = c55;
                c21 = cArr2[i14 + 22];
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c23 = cArr2[i14 + 24];
                c15 = c59;
                c24 = cArr2[i14 + 25];
                c16 = c61;
                c25 = cArr2[i14 + 26];
                c17 = c63;
                c18 = c64;
                c26 = '0';
                c28 = '0';
                c29 = 0;
                break;
            case 28:
                c27 = cArr2[i14 + 20];
                char c78 = cArr2[i14 + 21];
                char c79 = cArr2[i14 + 22];
                c11 = c54;
                c19 = c78;
                c12 = c55;
                c21 = c79;
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c23 = cArr2[i14 + 24];
                c15 = c59;
                c24 = cArr2[i14 + 25];
                c16 = c61;
                c25 = cArr2[i14 + 26];
                c17 = c63;
                c26 = cArr2[i14 + 27];
                c18 = c64;
                c28 = '0';
                c29 = 0;
                break;
            case 29:
                c27 = cArr2[i14 + 20];
                char c81 = cArr2[i14 + 21];
                char c82 = cArr2[i14 + 22];
                c11 = c54;
                c19 = c81;
                c12 = c55;
                c21 = c82;
                c13 = c56;
                c22 = cArr2[i14 + 23];
                c14 = c57;
                c23 = cArr2[i14 + 24];
                c15 = c59;
                c24 = cArr2[i14 + 25];
                c16 = c61;
                c25 = cArr2[i14 + 26];
                c17 = c63;
                c26 = cArr2[i14 + 27];
                c28 = cArr2[i14 + 28];
                c29 = 0;
                c18 = c64;
                break;
            default:
                c27 = cArr2[i14 + 20];
                char c83 = cArr2[i14 + 21];
                char c84 = cArr2[i14 + 22];
                char c85 = cArr2[i14 + 23];
                char c86 = cArr2[i14 + 24];
                char c87 = cArr2[i14 + 25];
                char c88 = cArr2[i14 + 26];
                char c89 = cArr2[i14 + 27];
                char c91 = cArr2[i14 + 28];
                c11 = c54;
                c19 = c83;
                c12 = c55;
                c21 = c84;
                c13 = c56;
                c22 = c85;
                c14 = c57;
                c23 = c86;
                c15 = c59;
                c24 = c87;
                c16 = c61;
                c25 = c88;
                c17 = c63;
                c26 = c89;
                c29 = cArr2[i14 + 29];
                c28 = c91;
                c18 = c64;
                break;
        }
        if (c58 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && (c75 == '[' || c75 == 'Z' || c75 == '+' || c75 == '-' || c75 == ' '))) {
            c47 = c66;
            c48 = c69;
            c37 = c74;
            cArr = cArr2;
            i13 = i14;
            c42 = c11;
            c43 = c12;
            c49 = c13;
            z11 = false;
            c34 = 'Z';
            c36 = '0';
            c38 = '0';
            c39 = '0';
            c41 = '0';
            c44 = '0';
            c45 = '0';
            c46 = '0';
            c52 = '0';
            c51 = c73;
            i12 = 19;
        } else if (c58 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 21 || c19 == '[' || c19 == '+' || c19 == '-' || c19 == 'Z'))) {
            z11 = c19 == '|';
            c47 = c66;
            c48 = c69;
            c37 = c74;
            cArr = cArr2;
            i13 = i14;
            c76 = c27;
            c42 = c11;
            c43 = c12;
            c49 = c13;
            c34 = 'Z';
            c36 = '0';
            c38 = '0';
            c39 = '0';
            c41 = '0';
            c44 = '0';
            c45 = '0';
            c46 = '0';
            c52 = '0';
            c51 = c73;
            i12 = 21;
        } else {
            char c92 = '-';
            if (c58 == '-' && c62 == '-') {
                if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 22 || c21 == '[' || c21 == '+' || c21 == '-' || c21 == 'Z')) {
                    z11 = c21 == '|';
                    c36 = c19;
                    c37 = c74;
                    c47 = c66;
                    c48 = c69;
                    cArr = cArr2;
                    i13 = i14;
                    c76 = c27;
                    c42 = c11;
                    c43 = c12;
                    c49 = c13;
                    c34 = 'Z';
                    c38 = '0';
                    c39 = '0';
                    c41 = '0';
                    c44 = '0';
                    c45 = '0';
                    c46 = '0';
                    c52 = '0';
                    c51 = c73;
                    i12 = 22;
                } else {
                    c92 = '-';
                    if (c58 == c92) {
                        if (c58 == c92) {
                        }
                    }
                }
            } else if (c58 == c92 || c62 != c92) {
                if (c58 == c92 && c62 == c92) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 23 || c22 == '[' || c22 == '|' || c22 == '+' || c22 == '-' || c22 == 'Z')) {
                        z11 = c22 == '|';
                        c36 = c19;
                        c37 = c74;
                        c38 = c21;
                        cArr = cArr2;
                        c47 = c66;
                        c48 = c69;
                        i13 = i14;
                        c76 = c27;
                        c42 = c11;
                        c43 = c12;
                        c49 = c13;
                        c34 = 'Z';
                        c39 = '0';
                        c41 = '0';
                        c44 = '0';
                        c45 = '0';
                        c46 = '0';
                        c52 = '0';
                        c51 = c73;
                        i12 = 23;
                    } else {
                        c92 = '-';
                        if (c58 == c92) {
                            if (c58 == c92) {
                            }
                        }
                    }
                } else if (c58 == c92 && c62 == c92) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 24 || c23 == '[' || c23 == '|' || c23 == '+' || c23 == '-' || c23 == 'Z')) {
                        z11 = c23 == '|';
                        c36 = c19;
                        c37 = c74;
                        c38 = c21;
                        cArr = cArr2;
                        c39 = c22;
                        i13 = i14;
                        c47 = c66;
                        c48 = c69;
                        c76 = c27;
                        c42 = c11;
                        c43 = c12;
                        c49 = c13;
                        c34 = 'Z';
                        c41 = '0';
                        c44 = '0';
                        c45 = '0';
                        c46 = '0';
                        c52 = '0';
                        c51 = c73;
                        i12 = 24;
                    } else {
                        c92 = '-';
                        if (c58 == c92) {
                            if (c58 == c92) {
                            }
                        }
                    }
                } else if (c58 == c92 && c62 == c92) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 25 || c24 == '[' || c24 == '|' || c24 == '+' || c24 == '-' || c24 == 'Z')) {
                        z11 = c24 == '|';
                        c36 = c19;
                        c37 = c74;
                        c38 = c21;
                        cArr = cArr2;
                        c39 = c22;
                        i13 = i14;
                        c41 = c23;
                        c47 = c66;
                        c48 = c69;
                        c76 = c27;
                        c42 = c11;
                        c43 = c12;
                        c49 = c13;
                        c34 = 'Z';
                        c44 = '0';
                        c45 = '0';
                        c46 = '0';
                        c52 = '0';
                        c51 = c73;
                        i12 = 25;
                    } else {
                        c92 = '-';
                        if (c58 == c92) {
                            if (c58 != c92) {
                            }
                        }
                    }
                } else if (c58 == c92 && c62 == c92) {
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 26 || c25 == '[' || c25 == '|' || c25 == '+' || c25 == '-' || c25 == 'Z')) {
                        z11 = c25 == '|';
                        c36 = c19;
                        c37 = c74;
                        c38 = c21;
                        cArr = cArr2;
                        c39 = c22;
                        i13 = i14;
                        c41 = c23;
                        c47 = c66;
                        c48 = c69;
                        c76 = c27;
                        c42 = c11;
                        c43 = c12;
                        c34 = 'Z';
                        c45 = '0';
                        c46 = '0';
                        c51 = c73;
                        c44 = c24;
                        c49 = c13;
                        i12 = 26;
                        c52 = '0';
                    } else {
                        c92 = '-';
                        if (c58 != c92) {
                            if (c58 == c92) {
                            }
                        }
                    }
                } else {
                    if (c58 != c92 || c62 != c92) {
                        if (c58 == c92 && c62 == c92 && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.')) {
                            if (i11 != 28) {
                                c31 = c28;
                                c32 = c73;
                                if (c31 != '[') {
                                    if (c31 != '|') {
                                        if (c31 != '+') {
                                            if (c31 != '-') {
                                            }
                                        }
                                    }
                                }
                            } else {
                                c31 = c28;
                                c32 = c73;
                            }
                            z11 = c31 == '|';
                            c36 = c19;
                            c37 = c74;
                            c38 = c21;
                            cArr = cArr2;
                            c39 = c22;
                            i13 = i14;
                            c41 = c23;
                            c76 = c27;
                            c42 = c11;
                            c43 = c12;
                            c34 = 'Z';
                            i12 = 28;
                            c44 = c24;
                            c45 = c25;
                            c46 = c26;
                            c47 = c66;
                            c48 = c69;
                            c49 = c13;
                            c51 = c32;
                            c52 = '0';
                        } else {
                            c31 = c28;
                            c32 = c73;
                        }
                        if (c58 == '-' && c62 == '-' && ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.')) {
                            if (i11 == 29) {
                                c33 = c29;
                                if (c33 != '[') {
                                    c35 = '|';
                                    if (c33 == '|' || c33 == '+') {
                                        c34 = 'Z';
                                    } else {
                                        c34 = 'Z';
                                        if (c33 != '-') {
                                        }
                                    }
                                }
                                z11 = c33 == c35;
                                i12 = 29;
                                c36 = c19;
                                c37 = c74;
                                c38 = c21;
                                cArr = cArr2;
                                c39 = c22;
                                i13 = i14;
                                c41 = c23;
                                c76 = c27;
                                c42 = c11;
                                c43 = c12;
                                c44 = c24;
                                c45 = c25;
                                c46 = c26;
                                c47 = c66;
                                c48 = c69;
                                c49 = c13;
                                c51 = c32;
                                c52 = c31;
                            } else {
                                c33 = c29;
                            }
                            c34 = 'Z';
                            c35 = '|';
                            if (c33 == c35) {
                            }
                            i12 = 29;
                            c36 = c19;
                            c37 = c74;
                            c38 = c21;
                            cArr = cArr2;
                            c39 = c22;
                            i13 = i14;
                            c41 = c23;
                            c76 = c27;
                            c42 = c11;
                            c43 = c12;
                            c44 = c24;
                            c45 = c25;
                            c46 = c26;
                            c47 = c66;
                            c48 = c69;
                            c49 = c13;
                            c51 = c32;
                            c52 = c31;
                        }
                        return null;
                    }
                    if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == ':' && c75 == '.' && (i11 == 27 || c26 == '[' || c26 == '|' || c26 == '+' || c26 == '-' || c26 == 'Z')) {
                        z11 = c26 == '|';
                        c36 = c19;
                        c37 = c74;
                        c38 = c21;
                        cArr = cArr2;
                        c39 = c22;
                        i13 = i14;
                        c41 = c23;
                        c47 = c66;
                        c48 = c69;
                        c76 = c27;
                        c42 = c11;
                        c43 = c12;
                        c34 = 'Z';
                        c46 = '0';
                        c51 = c73;
                        c44 = c24;
                        c45 = c25;
                        c49 = c13;
                        i12 = 27;
                        c52 = '0';
                    } else {
                        c92 = '-';
                        if (c58 == c92) {
                            c31 = c28;
                            c32 = c73;
                            if (c58 == '-') {
                                if (i11 == 29) {
                                }
                                c34 = 'Z';
                                c35 = '|';
                                if (c33 == c35) {
                                }
                                i12 = 29;
                                c36 = c19;
                                c37 = c74;
                                c38 = c21;
                                cArr = cArr2;
                                c39 = c22;
                                i13 = i14;
                                c41 = c23;
                                c76 = c27;
                                c42 = c11;
                                c43 = c12;
                                c44 = c24;
                                c45 = c25;
                                c46 = c26;
                                c47 = c66;
                                c48 = c69;
                                c49 = c13;
                                c51 = c32;
                                c52 = c31;
                            }
                            return null;
                        }
                    }
                }
            } else if ((c65 == ' ' || c65 == 'T') && c68 == ':' && c72 == 'Z' && c73 == '[' && i11 == 22 && c19 == ']') {
                c47 = c66;
                c48 = c69;
                cArr = cArr2;
                i13 = i14;
                c42 = c11;
                c43 = c12;
                c49 = c13;
                z11 = true;
                c34 = 'Z';
                i12 = 17;
                c37 = '0';
                c51 = '0';
                c36 = '0';
                c38 = '0';
                c39 = '0';
                c41 = '0';
                c44 = '0';
                c45 = '0';
                c46 = '0';
                c52 = '0';
            } else {
                c92 = '-';
                if (c58 == c92) {
                    if (c58 == c92) {
                    }
                }
            }
        }
        char c93 = cArr[i13 + i12];
        LocalDateTime localDateTimeM11212b = C4272t.m11212b(c42, c43, c49, c14, c15, c16, c17, c18, c47, c67, c48, c71, c51, c37, c76, c36, c38, c39, c41, c44, c45, c46, c52);
        if (z11) {
            c3895n1 = this;
            zoneIdM11211a = TimeZone.getTimeZone(new String(c3895n1.f7920O, c3895n1.f7645c + i12, i11 - i12)).toZoneId();
        } else {
            c3895n1 = this;
            if (c93 == c34) {
                zoneIdM11211a = ZoneOffset.UTC;
            } else {
                zoneIdM11211a = C4272t.m11211a((c93 == '+' || c93 == '-') ? new String(c3895n1.f7920O, c3895n1.f7645c + i12, i11 - i12) : c93 == ' ' ? new String(c3895n1.f7920O, c3895n1.f7645c + i12 + 1, (i11 - i12) - 1) : i12 < i11 ? new String(c3895n1.f7920O, c3895n1.f7645c + i12 + 1, (i11 - i12) - 2) : null, c3895n1.f7643a.f7675l);
            }
        }
        ZonedDateTime zonedDateTimeOfLocal = ZonedDateTime.ofLocal(localDateTimeM11212b, zoneIdM11211a, null);
        c3895n1.f7645c += i11 + 1;
        c3895n1.mo10106g1();
        boolean z12 = c3895n1.f7646d == ',';
        c3895n1.f7647e = z12;
        if (z12) {
            c3895n1.mo10106g1();
        }
        return zonedDateTimeOfLocal;
    }

    /* renamed from: y3 */
    private void m10638y3() {
        char[] cArr;
        String str;
        char c11 = this.f7646d;
        int i11 = this.f7645c;
        this.f7649g = false;
        int i12 = i11;
        int i13 = 0;
        while (true) {
            cArr = this.f7920O;
            char c12 = cArr[i12];
            if (c12 == '\\') {
                this.f7649g = true;
                int i14 = i12 + 1;
                char c13 = cArr[i14];
                if (c13 == 'u') {
                    i14 = i12 + 5;
                } else if (c13 == 'x') {
                    i14 = i12 + 3;
                }
                i12 = i14 + 1;
            } else if (c12 == c11) {
                break;
            } else {
                i12++;
            }
            i13++;
        }
        if (this.f7649g) {
            char[] cArr2 = new char[i13];
            int i15 = 0;
            while (true) {
                char[] cArr3 = this.f7920O;
                char cM10014i0 = cArr3[i11];
                if (cM10014i0 == '\\') {
                    int i16 = i11 + 1;
                    char c14 = cArr3[i16];
                    if (c14 == '\"' || c14 == '\\') {
                        i11 = i16;
                        cM10014i0 = c14;
                    } else if (c14 == 'u') {
                        char c15 = cArr3[i11 + 2];
                        char c16 = cArr3[i11 + 3];
                        char c17 = cArr3[i11 + 4];
                        i11 += 5;
                        cM10014i0 = JSONReader.m10014i0(c15, c16, c17, cArr3[i11]);
                    } else if (c14 != 'x') {
                        cM10014i0 = JSONReader.m10011c0(c14);
                        i11 = i16;
                    } else {
                        char c18 = cArr3[i11 + 2];
                        i11 += 3;
                        cM10014i0 = JSONReader.m10012f0(c18, cArr3[i11]);
                    }
                } else if (cM10014i0 == '\"') {
                    break;
                }
                cArr2[i15] = cM10014i0;
                i11++;
                i15++;
            }
            str = new String(cArr2);
            i12 = i11;
        } else {
            int i17 = this.f7645c;
            str = new String(cArr, i17, i12 - i17);
        }
        int i18 = i12 + 1;
        char c19 = i18 == this.f7923R ? (char) 26 : this.f7920O[i18];
        while (c19 <= ' ' && ((1 << c19) & JSONReader.f7637M) != 0) {
            i18++;
            c19 = this.f7920O[i18];
        }
        boolean z11 = c19 == ',';
        this.f7647e = z11;
        if (z11) {
            char[] cArr4 = this.f7920O;
            this.f7645c = i18 + 2;
            this.f7646d = cArr4[i18 + 1];
            while (true) {
                char c21 = this.f7646d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i19 = this.f7645c;
                if (i19 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr5 = this.f7920O;
                    this.f7645c = i19 + 1;
                    this.f7646d = cArr5[i19];
                }
            }
        } else {
            this.f7645c = i18 + 1;
            this.f7646d = c19;
        }
        this.f7660r = str;
    }

    /* renamed from: z3 */
    private void m10639z3() {
        char c11;
        char c12 = this.f7646d;
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        this.f7645c = i11 + 1;
        this.f7646d = cArr[i11];
        while (true) {
            char c13 = this.f7646d;
            if (c13 != '\\') {
                if (c13 != c12) {
                    int i12 = this.f7645c;
                    if (i12 >= this.f7923R) {
                        this.f7646d = (char) 26;
                        break;
                    } else {
                        char[] cArr2 = this.f7920O;
                        this.f7645c = i12 + 1;
                        this.f7646d = cArr2[i12];
                    }
                } else {
                    int i13 = this.f7645c;
                    if (i13 < this.f7923R) {
                        char[] cArr3 = this.f7920O;
                        this.f7645c = i13 + 1;
                        this.f7646d = cArr3[i13];
                    } else {
                        this.f7646d = (char) 26;
                    }
                }
            } else {
                int i14 = this.f7645c;
                if (i14 >= this.f7923R) {
                    throw new JSONException(mo10047K0("illegal string, end"));
                }
                char[] cArr4 = this.f7920O;
                int i15 = i14 + 1;
                this.f7645c = i15;
                char c14 = cArr4[i14];
                this.f7646d = c14;
                if (c14 == '\\' || c14 == '\"') {
                    this.f7645c = i14 + 2;
                    this.f7646d = cArr4[i15];
                } else if (c14 == 'u') {
                    this.f7645c = i14 + 6;
                    this.f7646d = cArr4[i14 + 5];
                } else {
                    this.f7646d = JSONReader.m10011c0(c14);
                }
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            char[] cArr5 = this.f7920O;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = cArr5[i16];
        }
        boolean z11 = c11 == ',';
        this.f7647e = z11;
        if (z11) {
            int i17 = this.f7645c;
            if (i17 >= this.f7923R) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = this.f7920O[i17];
            while (true) {
                char c15 = this.f7646d;
                if (c15 > ' ' || ((1 << c15) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i18 = this.f7645c + 1;
                this.f7645c = i18;
                if (i18 >= this.f7923R) {
                    this.f7646d = (char) 26;
                    return;
                }
                this.f7646d = this.f7920O[i18];
            }
            this.f7645c++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo10029B2() {
        LocalDate localDate;
        char c11;
        char c12 = this.f7646d;
        if (c12 != '\"' && c12 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c13 = cArr[i11];
        char c14 = cArr[i11 + 1];
        char c15 = cArr[i11 + 2];
        char c16 = cArr[i11 + 3];
        char c17 = cArr[i11 + 4];
        char c18 = cArr[i11 + 5];
        char c19 = cArr[i11 + 6];
        char c21 = cArr[i11 + 7];
        char c22 = cArr[i11 + 8];
        char c23 = cArr[i11 + 9];
        if ((c17 == '-' && c21 == '-') || (c17 == '/' && c21 == '/')) {
            c17 = c19;
            c21 = c22;
            localDate = null;
            c22 = c23;
            c11 = '0';
        } else if ((c15 == '.' && c18 == '.') || (c15 == '-' && c18 == '-')) {
            c18 = c16;
            c15 = c22;
            localDate = null;
            c16 = c23;
            c22 = c14;
            c14 = c21;
            c11 = '0';
            c21 = c13;
            c13 = c19;
        } else if (c17 == 24180 && c19 == 26376 && c23 == 26085) {
            c17 = c18;
            c11 = '0';
            c18 = '0';
            localDate = null;
        } else {
            localDate = null;
            if (c17 != 45380 || c19 != 50900 || c23 != 51068) {
                if ((c17 == 24180 && c21 == 26376 && c23 == 26085) || (c17 == 45380 && c21 == 50900 && c23 == 51068)) {
                    c17 = c19;
                    c11 = '0';
                    c21 = '0';
                }
                return localDate;
            }
            c17 = c18;
            c11 = '0';
            c18 = '0';
        }
        if (c13 >= c11 && c13 <= '9' && c14 >= c11 && c14 <= '9' && c15 >= c11 && c15 <= '9' && c16 >= c11 && c16 <= '9') {
            int i12 = ((c13 - c11) * 1000) + ((c14 - c11) * 100) + ((c15 - c11) * 10) + (c16 - c11);
            if (c18 >= c11 && c18 <= '9' && c17 >= c11 && c17 <= '9') {
                int i13 = ((c18 - c11) * 10) + (c17 - c11);
                if (c21 >= c11 && c21 <= '9' && c22 >= c11 && c22 <= '9') {
                    int i14 = ((c21 - c11) * 10) + (c22 - c11);
                    if (i12 == 0 && i13 == 0 && i14 == 0) {
                        return localDate;
                    }
                    try {
                        LocalDate localDateOf = LocalDate.of(i12, i13, i14);
                        this.f7645c += 11;
                        mo10106g1();
                        boolean z11 = this.f7646d == ',';
                        this.f7647e = z11;
                        if (z11) {
                            mo10106g1();
                        }
                        return localDateOf;
                    } catch (DateTimeException e11) {
                        throw new JSONException(m10045J0(), e11);
                    }
                }
            }
        }
        return localDate;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo10031C2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        char c21 = cArr[i11 + 8];
        char c22 = cArr[i11 + 9];
        char c23 = cArr[i11 + 10];
        if (((c16 == 24180 && c19 == 26376 && c23 == 26085) || (c16 == 45380 && c19 == 50900 && c23 == 51068)) && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
            int i12 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
            if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                int i13 = ((c17 - '0') * 10) + (c18 - '0');
                if (c21 >= '0' && c21 <= '9' && c22 >= '0' && c22 <= '9') {
                    LocalDate localDateOf = LocalDate.of(i12, i13, ((c21 - '0') * 10) + (c22 - '0'));
                    this.f7645c += 12;
                    mo10106g1();
                    boolean z11 = this.f7646d == ',';
                    this.f7647e = z11;
                    if (z11) {
                        mo10106g1();
                    }
                    return localDateOf;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D0 */
    public String mo10033D0() {
        String str = this.f7660r;
        if (str != null) {
            return str;
        }
        int i11 = this.f7925T;
        int i12 = this.f7924S;
        int i13 = i11 - i12;
        if (!this.f7648f) {
            return new String(this.f7920O, i12, i13);
        }
        char[] cArr = new char[this.f7926U];
        int i14 = 0;
        while (true) {
            char[] cArr2 = this.f7920O;
            char cM10014i0 = cArr2[i12];
            if (cM10014i0 == '\\') {
                int i15 = i12 + 1;
                char c11 = cArr2[i15];
                if (c11 == '\"' || c11 == '\\') {
                    i12 = i15;
                    cM10014i0 = c11;
                } else if (c11 == 'u') {
                    char c12 = cArr2[i12 + 2];
                    char c13 = cArr2[i12 + 3];
                    char c14 = cArr2[i12 + 4];
                    i12 += 5;
                    cM10014i0 = JSONReader.m10014i0(c12, c13, c14, cArr2[i12]);
                } else if (c11 != 'x') {
                    cM10014i0 = JSONReader.m10011c0(c11);
                    i12 = i15;
                } else {
                    char c15 = cArr2[i12 + 2];
                    i12 += 3;
                    cM10014i0 = JSONReader.m10012f0(c15, cArr2[i12]);
                }
            } else if (cM10014i0 == '\"') {
                String str2 = new String(cArr);
                this.f7660r = str2;
                return str2;
            }
            cArr[i14] = cM10014i0;
            i12++;
            i14++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: D2 */
    public LocalDate mo10034D2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        if (c16 == '-' && c18 == '-') {
            c16 = '0';
            c18 = '0';
        }
        if (c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
            int i12 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
            if (c16 >= '0' && c16 <= '1' && c17 >= '0' && c17 <= '9') {
                int i13 = ((c16 - '0') * 10) + (c17 - '0');
                if (c18 >= '0' && c18 <= '3' && c19 >= '0' && c19 <= '9') {
                    try {
                        LocalDate localDateOf = LocalDate.of(i12, i13, ((c18 - '0') * 10) + (c19 - '0'));
                        this.f7645c += 9;
                        mo10106g1();
                        boolean z11 = this.f7646d == ',';
                        this.f7647e = z11;
                        if (z11) {
                            mo10106g1();
                        }
                        return localDateOf;
                    } catch (DateTimeException e11) {
                        throw new JSONException(m10045J0(), e11);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E0 */
    public final int mo10035E0() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("date only support string input : " + this.f7646d);
        }
        int i11 = this.f7645c;
        int i12 = 0;
        while (i11 < this.f7923R && this.f7920O[i11] != c11) {
            i11++;
            i12++;
        }
        return i12;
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
    public LocalDate mo10036E2() {
        int i11;
        int i12;
        boolean z11;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        char[] cArr = this.f7920O;
        int i13 = this.f7645c;
        char c12 = cArr[i13];
        char c13 = cArr[i13 + 1];
        char c14 = cArr[i13 + 2];
        char c15 = cArr[i13 + 3];
        char c16 = cArr[i13 + 4];
        char c17 = cArr[i13 + 5];
        char c18 = cArr[i13 + 6];
        char c19 = cArr[i13 + 7];
        char c21 = cArr[i13 + 8];
        if ((c16 != 24180 || c18 != 26376 || c21 != 26085) && (c16 != 45380 || c18 != 50900 || c21 != 51068)) {
            if (c16 != '-' || c18 != '-') {
                if (c16 == '-') {
                }
                return null;
            }
            c18 = c17;
            c17 = '0';
            if (c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9' && c15 >= '0' && c15 <= '9') {
                i11 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
                if (c17 >= '0' && c17 <= '9' && c18 >= '0' && c18 <= '9') {
                    i12 = ((c17 - '0') * 10) + (c18 - '0');
                    if (c19 >= '0' && c19 <= '9' && c21 >= '0' && c21 <= '9') {
                        try {
                            LocalDate localDateOf = LocalDate.of(i11, i12, ((c19 - '0') * 10) + (c21 - '0'));
                            this.f7645c += 10;
                            mo10106g1();
                            z11 = this.f7646d != ',';
                            this.f7647e = z11;
                            if (z11) {
                                mo10106g1();
                            }
                            return localDateOf;
                        } catch (DateTimeException e11) {
                            throw new JSONException(m10045J0(), e11);
                        }
                    }
                }
            }
            return null;
        }
        c18 = c17;
        c21 = c19;
        c17 = '0';
        c19 = '0';
        if (c12 >= '0') {
            i11 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
            if (c17 >= '0') {
                i12 = ((c17 - '0') * 10) + (c18 - '0');
                if (c19 >= '0') {
                    LocalDate localDateOf2 = LocalDate.of(i11, i12, ((c19 - '0') * 10) + (c21 - '0'));
                    this.f7645c += 10;
                    mo10106g1();
                    if (this.f7646d != ',') {
                    }
                    this.f7647e = z11;
                    if (z11) {
                    }
                    return localDateOf2;
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: G2 */
    public LocalDateTime mo10040G2() {
        char c11;
        char c12;
        char c13 = this.f7646d;
        if (c13 != '\"' && c13 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c14 = cArr[i11];
        char c15 = cArr[i11 + 1];
        char c16 = cArr[i11 + 2];
        char c17 = cArr[i11 + 3];
        char c18 = cArr[i11 + 4];
        char c19 = cArr[i11 + 5];
        char c21 = cArr[i11 + 6];
        char c22 = cArr[i11 + 7];
        char c23 = cArr[i11 + 8];
        char c24 = cArr[i11 + 9];
        char c25 = cArr[i11 + 10];
        char c26 = cArr[i11 + 11];
        char c27 = cArr[i11 + 12];
        char c28 = cArr[i11 + 13];
        char c29 = cArr[i11 + 14];
        char c31 = cArr[i11 + 15];
        if (c18 == '-' && c22 == '-' && ((c25 == 'T' || c25 == ' ') && c28 == ':')) {
            c22 = c24;
            c24 = c26;
            c25 = c27;
            c26 = c29;
            c18 = c19;
            c12 = c21;
            c28 = '0';
            c27 = c31;
            c11 = '0';
        } else {
            if (c23 != 'T' || c31 != 'Z') {
                return null;
            }
            c11 = c29;
            c12 = c19;
            c23 = c21;
        }
        if (c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9' || c17 < '0' || c17 > '9') {
            return null;
        }
        int i12 = ((c14 - '0') * 1000) + ((c15 - '0') * 100) + ((c16 - '0') * 10) + (c17 - '0');
        if (c18 < '0' || c18 > '9' || c12 < '0' || c12 > '9') {
            return null;
        }
        int i13 = ((c18 - '0') * 10) + (c12 - '0');
        if (c23 < '0' || c23 > '9' || c22 < '0' || c22 > '9') {
            return null;
        }
        int i14 = ((c23 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            return null;
        }
        int i15 = ((c24 - '0') * 10) + (c25 - '0');
        if (c26 < '0' || c26 > '9' || c27 < '0' || c27 > '9') {
            return null;
        }
        int i16 = ((c26 - '0') * 10) + (c27 - '0');
        if (c28 < '0' || c28 > '9' || c11 < '0' || c11 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c28 - '0') * 10) + (c11 - '0'));
        this.f7645c += 17;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: H2 */
    public LocalDateTime mo10042H2() {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16 = this.f7646d;
        if (c16 != '\"' && c16 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c17 = cArr[i11];
        char c18 = cArr[i11 + 1];
        char c19 = cArr[i11 + 2];
        char c21 = cArr[i11 + 3];
        char c22 = cArr[i11 + 4];
        char c23 = cArr[i11 + 5];
        char c24 = cArr[i11 + 6];
        char c25 = cArr[i11 + 7];
        char c26 = cArr[i11 + 8];
        char c27 = cArr[i11 + 9];
        char c28 = cArr[i11 + 10];
        char c29 = cArr[i11 + 11];
        char c31 = cArr[i11 + 12];
        char c32 = cArr[i11 + 13];
        char c33 = cArr[i11 + 14];
        char c34 = cArr[i11 + 15];
        char c35 = cArr[i11 + 16];
        if (c22 == '-' && c25 == '-' && ((c28 == 'T' || c28 == ' ') && c32 == ':' && c35 == 'Z')) {
            c14 = c33;
            c13 = c29;
            c32 = c34;
            c25 = c27;
            c15 = c23;
            c28 = c31;
            c11 = '0';
            c12 = '0';
        } else {
            if (c22 != '-' || c24 != '-' || ((c26 != ' ' && c26 != 'T') || c29 != ':' || c33 != ':')) {
                return null;
            }
            c11 = c35;
            c12 = c34;
            c13 = c27;
            c24 = c23;
            c14 = c31;
            c15 = '0';
            c26 = '0';
        }
        if (c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9' || c19 < '0' || c19 > '9' || c21 < '0' || c21 > '9') {
            return null;
        }
        int i12 = ((c17 - '0') * 1000) + ((c18 - '0') * 100) + ((c19 - '0') * 10) + (c21 - '0');
        if (c15 < '0' || c15 > '9' || c24 < '0' || c24 > '9') {
            return null;
        }
        int i13 = ((c15 - '0') * 10) + (c24 - '0');
        if (c26 < '0' || c26 > '9' || c25 < '0' || c25 > '9') {
            return null;
        }
        int i14 = ((c26 - '0') * 10) + (c25 - '0');
        if (c13 < '0' || c13 > '9' || c28 < '0' || c28 > '9') {
            return null;
        }
        int i15 = ((c13 - '0') * 10) + (c28 - '0');
        if (c14 < '0' || c14 > '9' || c32 < '0' || c32 > '9') {
            return null;
        }
        int i16 = ((c14 - '0') * 10) + (c32 - '0');
        if (c12 < '0' || c12 > '9' || c11 < '0' || c11 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c12 - '0') * 10) + (c11 - '0'));
        this.f7645c += 18;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: I2 */
    public LocalDateTime mo10044I2() {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15 = this.f7646d;
        if (c15 != '\"' && c15 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c16 = cArr[i11];
        char c17 = cArr[i11 + 1];
        char c18 = cArr[i11 + 2];
        char c19 = cArr[i11 + 3];
        char c21 = cArr[i11 + 4];
        char c22 = cArr[i11 + 5];
        char c23 = cArr[i11 + 6];
        char c24 = cArr[i11 + 7];
        char c25 = cArr[i11 + 8];
        char c26 = cArr[i11 + 9];
        char c27 = cArr[i11 + 10];
        char c28 = cArr[i11 + 11];
        char c29 = cArr[i11 + 12];
        char c31 = cArr[i11 + 13];
        char c32 = cArr[i11 + 14];
        char c33 = cArr[i11 + 15];
        char c34 = cArr[i11 + 16];
        char c35 = cArr[i11 + 17];
        if (c21 == '-' && c23 == '-' && ((c26 == ' ' || c26 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c33 = c32;
            c11 = c28;
            c26 = c25;
            c23 = c22;
            c14 = '0';
            c12 = '0';
        } else if (c21 == '-' && c24 == '-' && ((c26 == ' ' || c26 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c33 = c32;
            c11 = c28;
            c26 = c25;
            c12 = c22;
            c14 = '0';
            c24 = '0';
        } else if (c21 == '-' && c24 == '-' && ((c27 == ' ' || c27 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c33 = c32;
            c11 = c28;
            c24 = c25;
            c12 = c22;
            c14 = '0';
            c27 = '0';
        } else {
            if (c21 == '-' && c24 == '-' && ((c27 == ' ' || c27 == 'T') && c31 == ':' && c33 == ':')) {
                c13 = c34;
                c11 = c29;
                c33 = c32;
                c27 = c28;
                c24 = c25;
                c12 = c22;
                c31 = '0';
            } else {
                if (c21 != '-' || c24 != '-' || ((c27 != ' ' && c27 != 'T') || c31 != ':' || c34 != ':')) {
                    return null;
                }
                c11 = c29;
                c31 = c32;
                c27 = c28;
                c24 = c25;
                c12 = c22;
                c13 = '0';
            }
            c14 = '0';
        }
        if (c16 < c14 || c16 > '9' || c17 < c14 || c17 > '9' || c18 < c14 || c18 > '9' || c19 < c14 || c19 > '9') {
            return null;
        }
        int i12 = ((c16 - c14) * 1000) + ((c17 - c14) * 100) + ((c18 - c14) * 10) + (c19 - c14);
        if (c12 < c14 || c12 > '9' || c23 < c14 || c23 > '9') {
            return null;
        }
        int i13 = ((c12 - c14) * 10) + (c23 - c14);
        if (c24 < c14 || c24 > '9' || c26 < c14 || c26 > '9') {
            return null;
        }
        int i14 = ((c24 - c14) * 10) + (c26 - c14);
        if (c27 < c14 || c27 > '9' || c11 < c14 || c11 > '9') {
            return null;
        }
        int i15 = ((c27 - c14) * 10) + (c11 - c14);
        if (c31 < c14 || c31 > '9' || c33 < c14 || c33 > '9') {
            return null;
        }
        int i16 = ((c31 - c14) * 10) + (c33 - c14);
        if (c13 < c14 || c13 > '9' || c35 < c14 || c35 > '9') {
            return null;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c13 - c14) * 10) + (c35 - c14));
        this.f7645c += 19;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: J2 */
    public LocalDateTime mo10046J2() {
        int i11;
        int i12;
        int i13;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("date only support string input");
        }
        char[] cArr = this.f7920O;
        int i14 = this.f7645c;
        char c12 = cArr[i14];
        char c13 = cArr[i14 + 1];
        char c14 = cArr[i14 + 2];
        char c15 = cArr[i14 + 3];
        char c16 = cArr[i14 + 4];
        char c17 = cArr[i14 + 5];
        char c18 = cArr[i14 + 6];
        char c19 = cArr[i14 + 7];
        char c21 = cArr[i14 + 8];
        char c22 = cArr[i14 + 9];
        char c23 = cArr[i14 + 10];
        char c24 = cArr[i14 + 11];
        char c25 = cArr[i14 + 12];
        char c26 = cArr[i14 + 13];
        char c27 = cArr[i14 + 14];
        char c28 = cArr[i14 + 15];
        char c29 = cArr[i14 + 16];
        char c31 = cArr[i14 + 17];
        char c32 = cArr[i14 + 18];
        if (!((c16 == '-' && c19 == '-' && ((c23 == ' ' || c23 == 'T') && c26 == ':' && c29 == ':')) || (c16 == '/' && c19 == '/' && ((c23 == ' ' || c23 == 'T') && c26 == ':' && c29 == ':'))) || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9') {
            return null;
        }
        int i15 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
        if (c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9') {
            return null;
        }
        int i16 = ((c17 - '0') * 10) + (c18 - '0');
        if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
            return null;
        }
        int i17 = ((c21 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            return null;
        }
        int i18 = ((c24 - '0') * 10) + (c25 - '0');
        if (c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9') {
            return null;
        }
        int i19 = ((c27 - '0') * 10) + (c28 - '0');
        if (c31 < '0' || c31 > '9' || c32 < '0' || c32 > '9') {
            return null;
        }
        int i21 = ((c31 - '0') * 10) + (c32 - '0');
        if (i15 == 0 && i16 == 0 && i17 == 0) {
            i11 = 1970;
            i12 = 1;
            i13 = 1;
        } else {
            i11 = i15;
            i12 = i16;
            i13 = i17;
        }
        LocalDateTime localDateTimeOf = LocalDateTime.of(i11, i12, i13, i18, i19, i21, 0);
        this.f7645c += 20;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return localDateTimeOf;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K2 */
    public LocalDateTime mo10048K2(int i11) {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19;
        char c21;
        char c22;
        char c23;
        char c24;
        char c25 = this.f7646d;
        if (c25 != '\"' && c25 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i11 < 21 || i11 > 29) {
            throw new JSONException("illegal localDatetime string : " + mo10101e3());
        }
        char[] cArr = this.f7920O;
        int i12 = this.f7645c;
        char c26 = cArr[i12];
        char c27 = cArr[i12 + 1];
        char c28 = cArr[i12 + 2];
        char c29 = cArr[i12 + 3];
        char c31 = cArr[i12 + 4];
        char c32 = cArr[i12 + 5];
        char c33 = cArr[i12 + 6];
        char c34 = cArr[i12 + 7];
        char c35 = cArr[i12 + 8];
        char c36 = cArr[i12 + 9];
        char c37 = cArr[i12 + 10];
        char c38 = cArr[i12 + 11];
        char c39 = cArr[i12 + 12];
        char c41 = cArr[i12 + 13];
        char c42 = cArr[i12 + 14];
        char c43 = cArr[i12 + 15];
        char c44 = cArr[i12 + 16];
        char c45 = cArr[i12 + 17];
        char c46 = cArr[i12 + 18];
        char c47 = cArr[i12 + 19];
        char c48 = '0';
        switch (i11) {
            case 21:
                c11 = cArr[i12 + 20];
                c12 = c36;
                c13 = c39;
                c14 = c42;
                c15 = c45;
                c16 = c46;
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                break;
            case 22:
                char c49 = cArr[i12 + 20];
                c48 = cArr[i12 + 21];
                c12 = c36;
                c13 = c39;
                c14 = c42;
                c15 = c45;
                c16 = c46;
                c11 = c49;
                c17 = '0';
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                break;
            case 23:
                c11 = cArr[i12 + 20];
                char c51 = cArr[i12 + 21];
                c17 = cArr[i12 + 22];
                c12 = c36;
                c13 = c39;
                c15 = c45;
                c14 = c42;
                c16 = c46;
                c48 = c51;
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                break;
            case 24:
                c11 = cArr[i12 + 20];
                char c52 = cArr[i12 + 21];
                char c53 = cArr[i12 + 22];
                c14 = c42;
                c16 = c46;
                c48 = c52;
                c19 = '0';
                c21 = '0';
                c23 = '0';
                c24 = '0';
                c18 = cArr[i12 + 23];
                c12 = c36;
                c13 = c39;
                c15 = c45;
                c17 = c53;
                c22 = '0';
                break;
            case 25:
                c11 = cArr[i12 + 20];
                char c54 = cArr[i12 + 21];
                char c55 = cArr[i12 + 22];
                char c56 = cArr[i12 + 23];
                c24 = cArr[i12 + 24];
                c12 = c36;
                c13 = c39;
                c14 = c42;
                c15 = c45;
                c16 = c46;
                c48 = c54;
                c17 = c55;
                c18 = c56;
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                break;
            case 26:
                c11 = cArr[i12 + 20];
                char c57 = cArr[i12 + 21];
                char c58 = cArr[i12 + 22];
                char c59 = cArr[i12 + 23];
                c24 = cArr[i12 + 24];
                c19 = cArr[i12 + 25];
                c12 = c36;
                c13 = c39;
                c14 = c42;
                c15 = c45;
                c16 = c46;
                c48 = c57;
                c17 = c58;
                c18 = c59;
                c21 = '0';
                c22 = '0';
                c23 = '0';
                break;
            case 27:
                c11 = cArr[i12 + 20];
                char c61 = cArr[i12 + 21];
                char c62 = cArr[i12 + 22];
                char c63 = cArr[i12 + 23];
                c24 = cArr[i12 + 24];
                c48 = c61;
                c19 = cArr[i12 + 25];
                c21 = cArr[i12 + 26];
                c12 = c36;
                c13 = c39;
                c14 = c42;
                c15 = c45;
                c16 = c46;
                c17 = c62;
                c18 = c63;
                c22 = '0';
                c23 = '0';
                break;
            case 28:
                c11 = cArr[i12 + 20];
                char c64 = cArr[i12 + 21];
                char c65 = cArr[i12 + 22];
                char c66 = cArr[i12 + 23];
                c24 = cArr[i12 + 24];
                char c67 = cArr[i12 + 25];
                char c68 = cArr[i12 + 26];
                c22 = cArr[i12 + 27];
                c12 = c36;
                c13 = c39;
                c15 = c45;
                c17 = c65;
                c48 = c64;
                c19 = c67;
                c21 = c68;
                c14 = c42;
                c16 = c46;
                c18 = c66;
                c23 = '0';
                break;
            default:
                c11 = cArr[i12 + 20];
                c48 = cArr[i12 + 21];
                char c69 = cArr[i12 + 22];
                char c71 = cArr[i12 + 23];
                char c72 = cArr[i12 + 24];
                char c73 = cArr[i12 + 25];
                char c74 = cArr[i12 + 26];
                char c75 = cArr[i12 + 27];
                c19 = c73;
                c24 = c72;
                c23 = cArr[i12 + 28];
                c12 = c36;
                c13 = c39;
                c15 = c45;
                c17 = c69;
                c21 = c74;
                c14 = c42;
                c16 = c46;
                c18 = c71;
                c22 = c75;
                break;
        }
        char c76 = c12;
        if (c31 != '-' || c34 != '-' || ((c37 != ' ' && c37 != 'T') || c41 != ':' || c44 != ':' || c47 != '.')) {
            return null;
        }
        LocalDateTime localDateTimeM11212b = C4272t.m11212b(c26, c27, c28, c29, c32, c33, c35, c76, c38, c13, c14, c43, c15, c16, c11, c48, c17, c18, c24, c19, c21, c22, c23);
        if (localDateTimeM11212b == null) {
            return null;
        }
        this.f7645c += i11 + 1;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return localDateTimeM11212b;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: M2 */
    public LocalTime mo10052M2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        char c21 = cArr[i11 + 8];
        char c22 = cArr[i11 + 9];
        if (c14 == ':' && c17 == ':' && c21 == '.' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i12 = ((c12 - '0') * 10) + (c13 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                    int i14 = ((c18 - '0') * 10) + (c19 - '0');
                    if (c22 >= '0' && c22 <= '9') {
                        int i15 = (c22 - '0') * 100000000;
                        this.f7645c = i11 + 11;
                        mo10106g1();
                        boolean z11 = this.f7646d == ',';
                        this.f7647e = z11;
                        if (z11) {
                            mo10106g1();
                        }
                        return LocalTime.of(i12, i13, i14, i15);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: N2 */
    public LocalTime mo10054N2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        char c21 = cArr[i11 + 8];
        char c22 = cArr[i11 + 9];
        char c23 = cArr[i11 + 10];
        if (c14 == ':' && c17 == ':' && c21 == '.' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i12 = ((c12 - '0') * 10) + (c13 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                    int i14 = ((c18 - '0') * 10) + (c19 - '0');
                    if (c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9') {
                        int i15 = (((c22 - '0') * 100) + ((c23 - '0') * 10)) * 1000000;
                        this.f7645c = i11 + 12;
                        mo10106g1();
                        boolean z11 = this.f7646d == ',';
                        this.f7647e = z11;
                        if (z11) {
                            mo10106g1();
                        }
                        return LocalTime.of(i12, i13, i14, i15);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: O2 */
    public LocalTime mo10056O2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        char c21 = cArr[i11 + 8];
        char c22 = cArr[i11 + 9];
        char c23 = cArr[i11 + 10];
        char c24 = cArr[i11 + 11];
        if (c14 == ':' && c17 == ':' && c21 == '.' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i12 = ((c12 - '0') * 10) + (c13 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                    int i14 = ((c18 - '0') * 10) + (c19 - '0');
                    if (c22 >= '0' && c22 <= '9' && c23 >= '0' && c23 <= '9' && c24 >= '0' && c24 <= '9') {
                        int i15 = (((c22 - '0') * 100) + ((c23 - '0') * 10) + (c24 - '0')) * 1000000;
                        this.f7645c = i11 + 13;
                        mo10106g1();
                        boolean z11 = this.f7646d == ',';
                        this.f7647e = z11;
                        if (z11) {
                            mo10106g1();
                        }
                        return LocalTime.of(i12, i13, i14, i15);
                    }
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: P2 */
    public LocalTime mo10057P2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        char c21 = cArr[i11 + 8];
        char c22 = cArr[i11 + 9];
        char c23 = cArr[i11 + 10];
        char c24 = cArr[i11 + 11];
        char c25 = cArr[i11 + 12];
        char c26 = cArr[i11 + 13];
        char c27 = cArr[i11 + 14];
        char c28 = cArr[i11 + 15];
        char c29 = cArr[i11 + 16];
        char c31 = cArr[i11 + 17];
        if (c14 != ':' || c17 != ':' || c21 != '.') {
            return null;
        }
        if (c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9') {
            return null;
        }
        int i12 = ((c12 - '0') * 10) + (c13 - '0');
        if (c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9') {
            return null;
        }
        int i13 = ((c15 - '0') * 10) + (c16 - '0');
        if (c18 < '0' || c18 > '9' || c19 < '0' || c19 > '9') {
            return null;
        }
        int i14 = ((c18 - '0') * 10) + (c19 - '0');
        if (c22 < '0' || c22 > '9' || c23 < '0' || c23 > '9' || c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9' || c26 < '0' || c26 > '9' || c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9' || c29 < '0' || c29 > '9' || c31 < '0' || c31 > '9') {
            return null;
        }
        int i15 = ((c22 - '0') * 100000000) + ((c23 - '0') * ExceptionCode.CRASH_EXCEPTION) + ((c24 - '0') * 1000000) + ((c25 - '0') * 100000) + ((c26 - '0') * 10000) + ((c27 - '0') * 1000) + ((c28 - '0') * 100) + ((c29 - '0') * 10) + (c31 - '0');
        this.f7645c = i11 + 19;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return LocalTime.of(i12, i13, i14, i15);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Q2 */
    public LocalTime mo10059Q2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        if (c14 == ':' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i12 = ((c12 - '0') * 10) + (c13 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                this.f7645c = i11 + 6;
                mo10106g1();
                boolean z11 = this.f7646d == ',';
                this.f7647e = z11;
                if (z11) {
                    mo10106g1();
                }
                return LocalTime.of(i12, i13);
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: R2 */
    public LocalTime mo10061R2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localTime only support string input");
        }
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        char c12 = cArr[i11];
        char c13 = cArr[i11 + 1];
        char c14 = cArr[i11 + 2];
        char c15 = cArr[i11 + 3];
        char c16 = cArr[i11 + 4];
        char c17 = cArr[i11 + 5];
        char c18 = cArr[i11 + 6];
        char c19 = cArr[i11 + 7];
        if (c14 == ':' && c17 == ':' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9') {
            int i12 = ((c12 - '0') * 10) + (c13 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c19 >= '0' && c19 <= '9') {
                    int i14 = ((c18 - '0') * 10) + (c19 - '0');
                    this.f7645c = i11 + 9;
                    mo10106g1();
                    boolean z11 = this.f7646d == ',';
                    this.f7647e = z11;
                    if (z11) {
                        mo10106g1();
                    }
                    return LocalTime.of(i12, i13, i14);
                }
            }
        }
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: S2 */
    public long mo10063S2() {
        int i11;
        int i12;
        int i13;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("date only support string input");
        }
        int i14 = this.f7645c;
        if (i14 + 18 >= this.f7923R) {
            this.f7650h = true;
            return 0L;
        }
        char[] cArr = this.f7920O;
        char c12 = cArr[i14];
        char c13 = cArr[i14 + 1];
        char c14 = cArr[i14 + 2];
        char c15 = cArr[i14 + 3];
        char c16 = cArr[i14 + 4];
        char c17 = cArr[i14 + 5];
        char c18 = cArr[i14 + 6];
        char c19 = cArr[i14 + 7];
        char c21 = cArr[i14 + 8];
        char c22 = cArr[i14 + 9];
        char c23 = cArr[i14 + 10];
        char c24 = cArr[i14 + 11];
        char c25 = cArr[i14 + 12];
        char c26 = cArr[i14 + 13];
        char c27 = cArr[i14 + 14];
        char c28 = cArr[i14 + 15];
        char c29 = cArr[i14 + 16];
        char c31 = cArr[i14 + 17];
        char c32 = cArr[i14 + 18];
        if ((c16 != '-' || c19 != '-' || ((c23 != ' ' && c23 != 'T') || c26 != ':' || c29 != ':')) && (c16 != '/' || c19 != '/' || ((c23 != ' ' && c23 != 'T') || c26 != ':' || c29 != ':'))) {
            this.f7650h = true;
            return 0L;
        }
        if (c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9' || c15 < '0' || c15 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i15 = ((c12 - '0') * 1000) + ((c13 - '0') * 100) + ((c14 - '0') * 10) + (c15 - '0');
        if (c17 < '0' || c17 > '9' || c18 < '0' || c18 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i16 = ((c17 - '0') * 10) + (c18 - '0');
        if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i17 = ((c21 - '0') * 10) + (c22 - '0');
        if (c24 < '0' || c24 > '9' || c25 < '0' || c25 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i18 = ((c24 - '0') * 10) + (c25 - '0');
        if (c27 < '0' || c27 > '9' || c28 < '0' || c28 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i19 = ((c27 - '0') * 10) + (c28 - '0');
        if (c31 < '0' || c31 > '9' || c32 < '0' || c32 > '9') {
            this.f7650h = true;
            return 0L;
        }
        int i21 = ((c31 - '0') * 10) + (c32 - '0');
        if (i15 == 0 && i16 == 0 && i17 == 0) {
            i11 = 1970;
            i12 = 1;
            i13 = 1;
        } else {
            i11 = i15;
            i12 = i16;
            i13 = i17;
        }
        if (cArr[i14 + 19] != c11) {
            throw new JSONException(mo10047K0("illegal date input"));
        }
        this.f7645c = i14 + 20;
        mo10106g1();
        boolean z11 = this.f7646d == ',';
        this.f7647e = z11;
        if (z11) {
            mo10106g1();
        }
        return C4272t.m11213c(this.f7643a.m10193s(), i11, i12, i13, i18, i19, i21, 0);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: U2 */
    public void mo10069U2() {
        char c11;
        char[] cArr = this.f7920O;
        int i11 = this.f7645c;
        if (cArr[i11] != 'u' || cArr[i11 + 1] != 'l' || cArr[i11 + 2] != 'l') {
            throw new JSONException("json syntax error, not match null, offset " + this.f7645c);
        }
        if (i11 + 3 == this.f7923R) {
            this.f7646d = (char) 26;
        } else {
            this.f7646d = cArr[i11 + 3];
        }
        this.f7645c = i11 + 4;
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c;
            if (i12 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr2 = this.f7920O;
                this.f7645c = i12 + 1;
                this.f7646d = cArr2[i12];
            }
        }
        boolean z11 = c11 == ',';
        this.f7647e = z11;
        if (!z11) {
            return;
        }
        int i13 = this.f7645c;
        if (i13 >= this.f7923R) {
            this.f7646d = (char) 26;
        } else {
            char[] cArr3 = this.f7920O;
            this.f7645c = i13 + 1;
            this.f7646d = cArr3[i13];
        }
        while (true) {
            char c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                return;
            }
            int i14 = this.f7645c;
            if (i14 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr4 = this.f7920O;
                this.f7645c = i14 + 1;
                this.f7646d = cArr4[i14];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo10070V0() {
        int i11;
        return this.f7646d == 'n' && (i11 = this.f7645c) < this.f7923R && this.f7920O[i11] == 'u';
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Date mo10072V2() {
        char c11;
        char c12;
        int i11;
        Date date;
        char c13;
        char c14;
        int i12 = this.f7645c;
        int i13 = i12 + 2;
        int i14 = this.f7923R;
        if (i13 < i14) {
            char[] cArr = this.f7920O;
            if (cArr[i12] != 'u' || cArr[i12 + 1] != 'l' || cArr[i12 + 2] != 'l') {
                if (i12 + 1 < i14) {
                    char[] cArr2 = this.f7920O;
                    if (cArr2[i12] == 'e' && cArr2[i12 + 1] == 'w') {
                        if (i12 + 3 == i14) {
                            this.f7646d = (char) 26;
                        } else {
                            this.f7646d = cArr2[i12 + 2];
                        }
                        this.f7645c = i12 + 3;
                        while (true) {
                            c11 = this.f7646d;
                            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                                break;
                            }
                            int i15 = this.f7645c;
                            if (i15 >= this.f7923R) {
                                this.f7646d = (char) 26;
                            } else {
                                char[] cArr3 = this.f7920O;
                                this.f7645c = i15 + 1;
                                this.f7646d = cArr3[i15];
                            }
                        }
                        int i16 = this.f7645c;
                        int i17 = i16 + 4;
                        int i18 = this.f7923R;
                        if (i17 < i18 && c11 == 'D') {
                            char[] cArr4 = this.f7920O;
                            if (cArr4[i16] == 'a' && cArr4[i16 + 1] == 't' && cArr4[i16 + 2] == 'e') {
                                if (i16 + 3 == i18) {
                                    this.f7646d = (char) 26;
                                } else {
                                    this.f7646d = cArr4[i16 + 3];
                                }
                                this.f7645c = i16 + 4;
                                while (true) {
                                    c12 = this.f7646d;
                                    if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                                        break;
                                    }
                                    int i19 = this.f7645c;
                                    if (i19 >= this.f7923R) {
                                        this.f7646d = (char) 26;
                                    } else {
                                        char[] cArr5 = this.f7920O;
                                        this.f7645c = i19 + 1;
                                        this.f7646d = cArr5[i19];
                                    }
                                }
                                if (c12 != '(' || (i11 = this.f7645c) >= this.f7923R) {
                                    throw new JSONException("json syntax error, not match new Date" + this.f7645c);
                                }
                                char[] cArr6 = this.f7920O;
                                this.f7645c = i11 + 1;
                                this.f7646d = cArr6[i11];
                                while (true) {
                                    char c15 = this.f7646d;
                                    if (c15 > ' ' || ((1 << c15) & JSONReader.f7637M) == 0) {
                                        break;
                                    }
                                    int i21 = this.f7645c;
                                    if (i21 >= this.f7923R) {
                                        this.f7646d = (char) 26;
                                    } else {
                                        char[] cArr7 = this.f7920O;
                                        this.f7645c = i21 + 1;
                                        this.f7646d = cArr7[i21];
                                    }
                                }
                                long jMo10172z2 = mo10172z2();
                                if (this.f7646d != ')') {
                                    throw new JSONException("json syntax error, not match new Date" + this.f7645c);
                                }
                                int i22 = this.f7645c;
                                if (i22 >= this.f7923R) {
                                    this.f7646d = (char) 26;
                                } else {
                                    char[] cArr8 = this.f7920O;
                                    this.f7645c = i22 + 1;
                                    this.f7646d = cArr8[i22];
                                }
                                date = new Date(jMo10172z2);
                            }
                        }
                        throw new JSONException("json syntax error, not match new Date" + this.f7645c);
                    }
                }
                throw new JSONException("json syntax error, not match null or new Date" + this.f7645c);
            }
            if (i12 + 3 == i14) {
                this.f7646d = (char) 26;
            } else {
                this.f7646d = cArr[i12 + 3];
            }
            this.f7645c = i12 + 4;
            date = null;
        }
        while (true) {
            c13 = this.f7646d;
            if (c13 > ' ' || ((1 << c13) & JSONReader.f7637M) == 0) {
                break;
            }
            int i23 = this.f7645c;
            if (i23 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr9 = this.f7920O;
                this.f7645c = i23 + 1;
                this.f7646d = cArr9[i23];
            }
        }
        boolean z11 = c13 == ',';
        this.f7647e = z11;
        if (z11) {
            int i24 = this.f7645c;
            if (i24 == this.f7923R) {
                c14 = 26;
            } else {
                char[] cArr10 = this.f7920O;
                this.f7645c = i24 + 1;
                c14 = cArr10[i24];
            }
            this.f7646d = c14;
            while (true) {
                char c16 = this.f7646d;
                if (c16 > ' ' || ((1 << c16) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i25 = this.f7645c;
                if (i25 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr11 = this.f7920O;
                    this.f7645c = i25 + 1;
                    this.f7646d = cArr11[i25];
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
    
        r13 = r20.f7645c;
        r14 = r13 + 5;
        r15 = r20.f7923R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r14 < r15) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0057, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0058, code lost:
    
        r14 = r20.f7920O;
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
        r20.f7645c = r13;
        r20.f7646d = r14[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0092, code lost:
    
        r2 = r20.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0094, code lost:
    
        if (r2 > ' ') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009b, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x009d, code lost:
    
        r2 = r20.f7645c + 1;
        r20.f7645c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r2 < r20.f7921P) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00aa, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00ab, code lost:
    
        r20.f7646d = r20.f7920O[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00b4, code lost:
    
        if (r2 != ':') goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00b6, code lost:
    
        r2 = r20.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00bc, code lost:
    
        if ((r2 + 1) < r20.f7923R) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00bf, code lost:
    
        r5 = r20.f7920O;
        r2 = r2 + 1;
        r20.f7645c = r2;
        r20.f7646d = r5[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00c8, code lost:
    
        r2 = r20.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ca, code lost:
    
        if (r2 > ' ') goto L79;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00d1, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00d3, code lost:
    
        r2 = r20.f7645c + 1;
        r20.f7645c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00da, code lost:
    
        if (r2 < r20.f7921P) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00dc, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00e0, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00e1, code lost:
    
        r20.f7646d = r20.f7920O[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00e8, code lost:
    
        if (r2 == r4) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00ea, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00ee, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x00ef, code lost:
    
        r20.f7927V = r20.f7645c;
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f7, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x00f8, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x00fc, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x00fd, code lost:
    
        r20.f7645c = r1;
        r20.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0101, code lost:
    
        return false;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10079Y0() {
        int i11;
        if (this.f7646d != '{' || (i11 = this.f7645c) == this.f7923R) {
            return false;
        }
        this.f7646d = this.f7920O[i11];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7921P) {
                this.f7645c = i11;
                this.f7646d = '{';
                return false;
            }
            this.f7646d = this.f7920O[i12];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10081Y2() {
        int i11;
        int i12;
        boolean z11;
        char c11;
        this.f7650h = false;
        this.f7656n = 0;
        this.f7657o = 0;
        this.f7658p = 0;
        this.f7659q = 0;
        this.f7652j = false;
        this.f7654l = (short) 0;
        this.f7655m = (byte) 0;
        char c12 = this.f7646d;
        if (c12 == '\"' || c12 == '\'') {
            char[] cArr = this.f7920O;
            int i13 = this.f7645c;
            int i14 = i13 + 1;
            this.f7645c = i14;
            char c13 = cArr[i13];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i14 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i13 + 2;
                    this.f7646d = cArr[i14];
                }
                mo10119k1(',');
                this.f7650h = true;
                return;
            }
        } else {
            c12 = 0;
        }
        int i15 = this.f7645c;
        char c14 = this.f7646d;
        if (c14 == '-') {
            this.f7652j = true;
            char[] cArr2 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr2[i15];
            i11 = Integer.MIN_VALUE;
        } else {
            if (c14 == '+') {
                char[] cArr3 = this.f7920O;
                this.f7645c = i15 + 1;
                this.f7646d = cArr3[i15];
            }
            i11 = -2147483647;
        }
        this.f7653k = (byte) 1;
        boolean z12 = false;
        while (true) {
            char c15 = this.f7646d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            if (!z12) {
                int i16 = c15 - '0';
                int i17 = this.f7659q * 10;
                this.f7659q = i17;
                if (i17 < -214748364 || i17 < i11 + i16) {
                    z12 = true;
                } else {
                    int i18 = i17 - i16;
                    this.f7659q = i18;
                    if (i18 < -214748364) {
                    }
                }
            }
            int i19 = this.f7645c;
            if (i19 == this.f7923R) {
                this.f7646d = (char) 26;
                this.f7645c = i19 + 1;
                break;
            } else {
                char[] cArr4 = this.f7920O;
                this.f7645c = i19 + 1;
                this.f7646d = cArr4[i19];
            }
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            char[] cArr5 = this.f7920O;
            int i21 = this.f7645c;
            this.f7645c = i21 + 1;
            this.f7646d = cArr5[i21];
            while (true) {
                char c16 = this.f7646d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                if (!z12) {
                    int i22 = c16 - '0';
                    int i23 = this.f7659q * 10;
                    this.f7659q = i23;
                    if (i23 < -214748364 || i23 < i11 + i22) {
                        z12 = true;
                    } else {
                        int i24 = i23 - i22;
                        this.f7659q = i24;
                        if (i24 < -214748364) {
                        }
                    }
                }
                this.f7655m = (byte) (this.f7655m + 1);
                int i25 = this.f7645c;
                if (i25 == this.f7923R) {
                    this.f7646d = (char) 26;
                    this.f7645c = i25 + 1;
                    break;
                } else {
                    char[] cArr6 = this.f7920O;
                    this.f7645c = i25 + 1;
                    this.f7646d = cArr6[i25];
                }
            }
        }
        if (z12) {
            int i26 = this.f7652j ? i15 : i15 - 1;
            if ((this.f7655m > 0 ? this.f7645c - 2 : this.f7645c - 1) - i26 > 38) {
                this.f7653k = (byte) 8;
                this.f7660r = new String(this.f7920O, i26, (this.f7645c - 1) - i26);
            } else {
                m10032D(this.f7920O, i26, this.f7645c - 1);
            }
        } else {
            this.f7659q = -this.f7659q;
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            char[] cArr7 = this.f7920O;
            int i27 = this.f7645c;
            int i28 = i27 + 1;
            this.f7645c = i28;
            char c18 = cArr7[i27];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i27 + 2;
                this.f7646d = cArr7[i28];
                i12 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i27 + 2;
                    this.f7646d = cArr7[i28];
                }
                i12 = 0;
                z11 = false;
            }
            while (true) {
                char c19 = this.f7646d;
                if (c19 < '0' || c19 > '9') {
                    break;
                }
                i12 = (i12 * 10) + (c19 - '0');
                if (i12 > 1023) {
                    throw new JSONException("too large exp value : " + i12);
                }
                int i29 = this.f7645c;
                if (i29 == this.f7923R) {
                    this.f7646d = (char) 26;
                    break;
                } else {
                    char[] cArr8 = this.f7920O;
                    this.f7645c = i29 + 1;
                    this.f7646d = cArr8[i29];
                }
            }
            if (z11) {
                i12 = -i12;
            }
            this.f7654l = (short) i12;
            this.f7653k = (byte) 2;
        }
        int i31 = this.f7645c;
        if (i31 == i15) {
            char c21 = this.f7646d;
            if (c21 == 'n') {
                char[] cArr9 = this.f7920O;
                int i32 = i31 + 1;
                this.f7645c = i32;
                if (cArr9[i31] == 'u') {
                    int i33 = i31 + 2;
                    this.f7645c = i33;
                    if (cArr9[i32] == 'l') {
                        int i34 = i31 + 3;
                        this.f7645c = i34;
                        if (cArr9[i33] == 'l') {
                            this.f7650h = true;
                            this.f7653k = (byte) 5;
                            if (i34 == this.f7923R) {
                                this.f7646d = (char) 26;
                                this.f7645c = i31 + 4;
                            } else {
                                this.f7645c = i31 + 4;
                                this.f7646d = cArr9[i34];
                            }
                        }
                    }
                }
            } else if (c21 == 't') {
                char[] cArr10 = this.f7920O;
                int i35 = i31 + 1;
                this.f7645c = i35;
                if (cArr10[i31] == 'r') {
                    int i36 = i31 + 2;
                    this.f7645c = i36;
                    if (cArr10[i35] == 'u') {
                        int i37 = i31 + 3;
                        this.f7645c = i37;
                        if (cArr10[i36] == 'e') {
                            this.f7651i = true;
                            this.f7653k = (byte) 4;
                            if (i37 == this.f7923R) {
                                this.f7646d = (char) 26;
                                this.f7645c = i31 + 4;
                            } else {
                                this.f7645c = i31 + 4;
                                this.f7646d = cArr10[i37];
                            }
                        }
                    }
                }
            } else if (c21 == 'f') {
                char[] cArr11 = this.f7920O;
                int i38 = i31 + 1;
                this.f7645c = i38;
                if (cArr11[i31] == 'a') {
                    int i39 = i31 + 2;
                    this.f7645c = i39;
                    if (cArr11[i38] == 'l') {
                        int i41 = i31 + 3;
                        this.f7645c = i41;
                        if (cArr11[i39] == 's') {
                            int i42 = i31 + 4;
                            this.f7645c = i42;
                            if (cArr11[i41] == 'e') {
                                this.f7651i = false;
                                this.f7653k = (byte) 4;
                                if (i42 == this.f7923R) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i31 + 5;
                                } else {
                                    this.f7645c = i31 + 5;
                                    this.f7646d = cArr11[i42];
                                }
                            }
                        }
                    }
                }
            } else if (c21 == '{' && c12 == 0) {
                this.f7661s = mo10084Z2();
                this.f7653k = (byte) 6;
                return;
            } else if (c21 == '[' && c12 == 0) {
                this.f7661s = mo10087a2();
                this.f7653k = (byte) 7;
                return;
            }
        }
        if (c12 != 0) {
            if (this.f7646d != c12) {
                this.f7645c--;
                this.f7646d = c12;
                m10638y3();
                this.f7653k = (byte) 3;
                return;
            }
            int i43 = this.f7645c;
            if (i43 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr12 = this.f7920O;
                this.f7645c = i43 + 1;
                this.f7646d = cArr12[i43];
            }
        }
        char c22 = this.f7646d;
        if (c22 == 'L' || c22 == 'F' || c22 == 'D' || c22 == 'B' || c22 == 'S') {
            if (c22 == 'B') {
                this.f7653k = (byte) 9;
            } else if (c22 == 'D') {
                this.f7653k = (byte) 13;
            } else if (c22 == 'F') {
                this.f7653k = (byte) 12;
            } else if (c22 == 'L') {
                this.f7653k = (byte) 11;
            } else if (c22 == 'S') {
                this.f7653k = (byte) 10;
            }
            int i44 = this.f7645c;
            if (i44 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr13 = this.f7920O;
                this.f7645c = i44 + 1;
                this.f7646d = cArr13[i44];
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i45 = this.f7645c;
            if (i45 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr14 = this.f7920O;
                this.f7645c = i45 + 1;
                this.f7646d = cArr14[i45];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (!z13) {
            return;
        }
        int i46 = this.f7645c;
        if (i46 >= this.f7923R) {
            this.f7646d = (char) 26;
            return;
        }
        char[] cArr15 = this.f7920O;
        this.f7645c = i46 + 1;
        this.f7646d = cArr15[i46];
        while (true) {
            char c23 = this.f7646d;
            if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                return;
            }
            int i47 = this.f7645c;
            if (i47 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr16 = this.f7920O;
                this.f7645c = i47 + 1;
                this.f7646d = cArr16[i47];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo10095c3() {
        char[] cArr;
        if (this.f7646d != '/') {
            throw new JSONException("illegal pattern");
        }
        int i11 = this.f7645c;
        do {
            cArr = this.f7920O;
            if (cArr[i11] == '/') {
                break;
            }
            i11++;
        } while (i11 < this.f7923R);
        int i12 = this.f7645c;
        String str = new String(cArr, i12, i11 - i12);
        int i13 = i11 + 1;
        int i14 = this.f7923R;
        if (i13 == i14) {
            this.f7645c = i14;
            this.f7646d = (char) 26;
            return str;
        }
        char c11 = this.f7920O[i13];
        while (c11 <= ' ' && ((1 << c11) & JSONReader.f7637M) != 0) {
            i13++;
            c11 = this.f7920O[i13];
        }
        boolean z11 = c11 == ',';
        this.f7647e = z11;
        if (!z11) {
            this.f7645c = i13 + 1;
            this.f7646d = c11;
            return str;
        }
        char[] cArr2 = this.f7920O;
        this.f7645c = i13 + 2;
        this.f7646d = cArr2[i13 + 1];
        while (true) {
            char c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i15 = this.f7645c;
            if (i15 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr3 = this.f7920O;
                this.f7645c = i15 + 1;
                this.f7646d = cArr3[i15];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i11 = this.f7929X;
        if (i11 != -1) {
            C3885l.m10619w(i11, this.f7920O);
        }
        Closeable closeable = this.f7928W;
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
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        if (r1 != r14.f7923R) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004c, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x004f, code lost:
    
        r11 = r14.f7920O;
        r14.f7645c = r1 + 1;
        r14.f7646d = r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        if (r1 > ' ') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0062, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0064, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0068, code lost:
    
        if (r1 < r14.f7923R) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x006d, code lost:
    
        r11 = r14.f7920O;
        r14.f7645c = r1 + 1;
        r14.f7646d = r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r1 != ',') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007d, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007e, code lost:
    
        r14.f7647e = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0080, code lost:
    
        if (r10 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0082, code lost:
    
        r1 = r14.f7920O;
        r10 = r14.f7645c;
        r11 = r10 + 1;
        r14.f7645c = r11;
        r14.f7646d = r1[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        if (r11 < r14.f7923R) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0095, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0097, code lost:
    
        if (r1 > ' ') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x009e, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a0, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a4, code lost:
    
        if (r1 < r14.f7923R) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00a6, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00a9, code lost:
    
        r10 = r14.f7920O;
        r14.f7645c = r1 + 1;
        r14.f7646d = r10[r1];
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
    public String mo10098d3() {
        int i11 = this.f7927V;
        if (i11 == this.f7923R) {
            return null;
        }
        char[] cArr = this.f7920O;
        this.f7645c = i11 + 1;
        this.f7646d = cArr[i11];
        String strMo10101e3 = mo10101e3();
        while (true) {
            char c11 = this.f7646d;
            boolean z11 = true;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7921P) {
                this.f7646d = (char) 26;
                return strMo10101e3;
            }
            this.f7646d = this.f7920O[i12];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo10101e3() {
        boolean z11;
        boolean z12;
        String str;
        char c11;
        char c12 = this.f7646d;
        if (c12 != '\"' && c12 != '\'') {
            if (c12 != '+' && c12 != '-') {
                if (c12 == '[') {
                    return m10165w3(mo10087a2());
                }
                if (c12 != 'f') {
                    if (c12 == 'n') {
                        mo10069U2();
                        return null;
                    }
                    if (c12 != 't') {
                        if (c12 == '{') {
                            return m10168x3(mo10084Z2());
                        }
                        switch (c12) {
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
                                throw new JSONException("TODO : " + this.f7646d);
                        }
                    }
                }
                boolean zMo10117j2 = mo10117j2();
                this.f7651i = zMo10117j2;
                return zMo10117j2 ? C40111a.f146200j : "false";
            }
            mo10081Y2();
            return m10026A0().toString();
        }
        int i11 = this.f7645c;
        int i12 = ((this.f7923R - i11) & (-4)) + i11;
        int i13 = i11;
        int i14 = 0;
        char c13 = 0;
        char c14 = 0;
        char c15 = 0;
        char c16 = 0;
        while (i13 < i12) {
            char[] cArr = this.f7920O;
            char c17 = cArr[i13];
            char c18 = cArr[i13 + 1];
            char c19 = cArr[i13 + 2];
            char c21 = cArr[i13 + 3];
            if (c17 == '\\' || c18 == '\\' || c19 == '\\' || c21 == '\\') {
                c16 = c21;
                c13 = c17;
                c14 = c18;
                c15 = c19;
                break;
            }
            if (c17 == c12 || c18 == c12 || c19 == c12 || c21 == c12) {
                c16 = c21;
                c13 = c17;
                c14 = c18;
                c15 = c19;
                z11 = true;
                break;
            }
            i13 += 4;
            i14 += 4;
            c16 = c21;
            c13 = c17;
            c14 = c18;
            c15 = c19;
        }
        z11 = false;
        if (!z11) {
            z12 = false;
            while (i13 < this.f7923R) {
                char[] cArr2 = this.f7920O;
                char c22 = cArr2[i13];
                if (c22 == '\\') {
                    int i15 = i13 + 1;
                    char c23 = cArr2[i15];
                    if (c23 == 'u') {
                        i15 = i13 + 5;
                    } else if (c23 == 'x') {
                        i15 = i13 + 3;
                    }
                    i13 = i15 + 1;
                    z12 = true;
                } else if (c22 != c12) {
                    i13++;
                }
                i14++;
            }
            throw new JSONException(mo10047K0("invalid escape character EOI"));
        }
        if (c13 != c12) {
            if (c14 == c12) {
                i13++;
                i14++;
            } else if (c15 == c12) {
                i13 += 2;
                i14 += 2;
            } else if (c16 == c12) {
                i13 += 3;
                i14 += 3;
            }
        }
        z12 = false;
        if (z12) {
            char[] cArr3 = new char[i14];
            int i16 = 0;
            while (true) {
                char[] cArr4 = this.f7920O;
                char cM10014i0 = cArr4[i11];
                if (cM10014i0 == '\\') {
                    int i17 = i11 + 1;
                    char c24 = cArr4[i17];
                    if (c24 == '\"' || c24 == '\\') {
                        i11 = i17;
                        cM10014i0 = c24;
                    } else if (c24 == 'u') {
                        char c25 = cArr4[i11 + 2];
                        char c26 = cArr4[i11 + 3];
                        char c27 = cArr4[i11 + 4];
                        i11 += 5;
                        cM10014i0 = JSONReader.m10014i0(c25, c26, c27, cArr4[i11]);
                    } else if (c24 != 'x') {
                        cM10014i0 = JSONReader.m10011c0(c24);
                        i11 = i17;
                    } else {
                        char c28 = cArr4[i11 + 2];
                        i11 += 3;
                        cM10014i0 = JSONReader.m10012f0(c28, cArr4[i11]);
                    }
                } else if (cM10014i0 == c12) {
                    break;
                }
                cArr3[i16] = cM10014i0;
                i11++;
                i16++;
            }
            str = new String(cArr3);
            i13 = i11;
        } else {
            String str2 = this.f7919N;
            if (str2 == null || C4237b0.f8807a <= 8) {
                char[] cArr5 = this.f7920O;
                int i18 = this.f7645c;
                str = new String(cArr5, i18, i13 - i18);
            } else {
                str = str2.substring(this.f7645c, i13);
            }
        }
        if ((this.f7643a.f7676m & JSONReader.Feature.TrimString.mask) != 0) {
            str = str.trim();
        }
        int i19 = i13 + 1;
        int i21 = this.f7923R;
        if (i19 == i21) {
            this.f7645c = i21;
            this.f7646d = (char) 26;
            this.f7647e = false;
            return str;
        }
        char c29 = this.f7920O[i19];
        while (c29 <= ' ' && ((1 << c29) & JSONReader.f7637M) != 0) {
            i19++;
            c29 = this.f7920O[i19];
        }
        boolean z13 = c29 == ',';
        this.f7647e = z13;
        if (!z13) {
            this.f7645c = i19 + 1;
            this.f7646d = c29;
            return str;
        }
        int i22 = i19 + 1;
        this.f7645c = i22;
        if (i22 == this.f7923R) {
            c11 = 26;
        } else {
            char[] cArr6 = this.f7920O;
            this.f7645c = i19 + 2;
            c11 = cArr6[i22];
        }
        this.f7646d = c11;
        while (true) {
            char c31 = this.f7646d;
            if (c31 > ' ' || ((1 << c31) & JSONReader.f7637M) == 0) {
                break;
            }
            int i23 = this.f7645c;
            if (i23 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr7 = this.f7920O;
                this.f7645c = i23 + 1;
                this.f7646d = cArr7[i23];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo10106g1() {
        int i11 = this.f7645c;
        if (i11 >= this.f7923R) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = this.f7920O[i11];
        while (true) {
            char c11 = this.f7646d;
            if (c11 != 0 && (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0)) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7923R) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = this.f7920O[i12];
        }
        this.f7645c++;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0056, code lost:
    
        r14.f7647e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0058, code lost:
    
        if (r2 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005a, code lost:
    
        r1 = r14.f7920O;
        r2 = r14.f7645c;
        r14.f7645c = r2 + 1;
        r14.f7646d = r1[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0066, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0068, code lost:
    
        if (r1 > ' ') goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x006f, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0071, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0075, code lost:
    
        if (r1 < r14.f7923R) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007a, code lost:
    
        r2 = r14.f7920O;
        r14.f7645c = r1 + 1;
        r14.f7646d = r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0085, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0089, code lost:
    
        if (r1 < r14.f7923R) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008b, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x008d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x008e, code lost:
    
        r14.f7646d = r14.f7920O[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0094, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0096, code lost:
    
        if (r1 > ' ') goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009d, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x009f, code lost:
    
        r1 = r14.f7645c + 1;
        r14.f7645c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a6, code lost:
    
        if (r1 < r14.f7923R) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00a8, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ab, code lost:
    
        r14.f7646d = r14.f7920O[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        r14.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00b7, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10110h1() {
        int i11;
        int i12;
        char c11 = this.f7646d;
        boolean z11 = false;
        if ((c11 == '\"' || c11 == '\'') && (i11 = this.f7645c) < (i12 = this.f7923R)) {
            char[] cArr = this.f7920O;
            if (cArr[i11] == c11) {
                int i13 = i11 + 1;
                this.f7645c = i13;
                this.f7646d = i13 == i12 ? (char) 26 : cArr[i13];
                while (true) {
                    char c12 = this.f7646d;
                    if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i14 = this.f7645c + 1;
                    this.f7645c = i14;
                    if (i14 >= this.f7923R) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    this.f7646d = this.f7920O[i14];
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h3 */
    public UUID mo10112h3() {
        char c11;
        char c12;
        char c13 = this.f7646d;
        if (c13 == 'n') {
            mo10069U2();
            return null;
        }
        if (c13 != '\"' && c13 != '\'') {
            throw new JSONException(mo10047K0("syntax error, can not read uuid"));
        }
        int i11 = this.f7645c;
        int i12 = i11 + 32;
        char[] cArr = this.f7920O;
        if (i12 < cArr.length && cArr[i11 + 32] == c13) {
            long jM11239c = C4273t0.m11239c(cArr, i11);
            long jM11239c2 = C4273t0.m11239c(this.f7920O, this.f7645c + 4);
            long jM11239c3 = C4273t0.m11239c(this.f7920O, this.f7645c + 8);
            long jM11239c4 = C4273t0.m11239c(this.f7920O, this.f7645c + 12);
            long jM11239c5 = C4273t0.m11239c(this.f7920O, this.f7645c + 16);
            long jM11239c6 = C4273t0.m11239c(this.f7920O, this.f7645c + 20);
            long jM11239c7 = C4273t0.m11239c(this.f7920O, this.f7645c + 24);
            long jM11239c8 = C4273t0.m11239c(this.f7920O, this.f7645c + 28);
            if ((jM11239c | jM11239c2 | jM11239c3 | jM11239c4 | jM11239c5 | jM11239c6 | jM11239c7 | jM11239c8) >= 0) {
                int i13 = this.f7645c;
                int i14 = i13 + 33;
                this.f7645c = i14;
                if (i14 < this.f7923R) {
                    char[] cArr2 = this.f7920O;
                    this.f7645c = i13 + 34;
                    this.f7646d = cArr2[i14];
                } else {
                    this.f7646d = (char) 26;
                }
                while (true) {
                    c12 = this.f7646d;
                    if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i15 = this.f7645c;
                    if (i15 >= this.f7923R) {
                        this.f7646d = (char) 26;
                    } else {
                        char[] cArr3 = this.f7920O;
                        this.f7645c = i15 + 1;
                        this.f7646d = cArr3[i15];
                    }
                }
                boolean z11 = c12 == ',';
                this.f7647e = z11;
                if (z11) {
                    mo10106g1();
                }
                return new UUID((jM11239c << 48) | (jM11239c2 << 32) | (jM11239c3 << 16) | jM11239c4, (jM11239c5 << 48) | (jM11239c6 << 32) | (jM11239c7 << 16) | jM11239c8);
            }
        } else if (i11 + 36 < cArr.length && cArr[i11 + 36] == c13) {
            char c14 = cArr[i11 + 8];
            char c15 = cArr[i11 + 13];
            char c16 = cArr[i11 + 18];
            char c17 = cArr[i11 + 23];
            if (c14 == '-' && c15 == '-' && c16 == '-' && c17 == '-') {
                long jM11239c9 = C4273t0.m11239c(cArr, i11);
                long jM11239c10 = C4273t0.m11239c(this.f7920O, this.f7645c + 4);
                long jM11239c11 = C4273t0.m11239c(this.f7920O, this.f7645c + 9);
                long jM11239c12 = C4273t0.m11239c(this.f7920O, this.f7645c + 14);
                long jM11239c13 = C4273t0.m11239c(this.f7920O, this.f7645c + 19);
                long jM11239c14 = C4273t0.m11239c(this.f7920O, this.f7645c + 24);
                long jM11239c15 = C4273t0.m11239c(this.f7920O, this.f7645c + 28);
                long jM11239c16 = C4273t0.m11239c(this.f7920O, this.f7645c + 32);
                if ((jM11239c9 | jM11239c10 | jM11239c11 | jM11239c12 | jM11239c13 | jM11239c14 | jM11239c15 | jM11239c16) >= 0) {
                    int i16 = this.f7645c;
                    int i17 = i16 + 37;
                    this.f7645c = i17;
                    if (i17 < this.f7923R) {
                        char[] cArr4 = this.f7920O;
                        this.f7645c = i16 + 38;
                        this.f7646d = cArr4[i17];
                    } else {
                        this.f7646d = (char) 26;
                    }
                    while (true) {
                        c11 = this.f7646d;
                        if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                            break;
                        }
                        int i18 = this.f7645c;
                        if (i18 >= this.f7923R) {
                            this.f7646d = (char) 26;
                        } else {
                            char[] cArr5 = this.f7920O;
                            this.f7645c = i18 + 1;
                            this.f7646d = cArr5[i18];
                        }
                    }
                    boolean z12 = c11 == ',';
                    this.f7647e = z12;
                    if (z12) {
                        mo10106g1();
                    }
                    return new UUID((jM11239c9 << 48) | (jM11239c10 << 32) | (jM11239c11 << 16) | jM11239c12, (jM11239c13 << 48) | (jM11239c14 << 32) | (jM11239c15 << 16) | jM11239c16);
                }
            }
        }
        return UUID.fromString(mo10101e3());
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: i1 */
    public boolean mo10113i1() {
        if (this.f7646d != 'I') {
            return false;
        }
        int i11 = this.f7645c;
        int i12 = i11 + 6;
        int i13 = this.f7923R;
        if (i12 >= i13) {
            return false;
        }
        char[] cArr = this.f7920O;
        if (cArr[i11] != 'n' || cArr[i11 + 1] != 'f' || cArr[i11 + 2] != 'i' || cArr[i11 + 3] != 'n' || cArr[i11 + 4] != 'i' || cArr[i11 + 5] != 't' || cArr[i11 + 6] != 'y') {
            return false;
        }
        int i14 = i11 + 7;
        this.f7645c = i14;
        if (i14 >= i13) {
            this.f7646d = (char) 26;
            return true;
        }
        this.f7645c = i11 + 8;
        this.f7646d = cArr[i14];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                return true;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7923R) {
                this.f7646d = (char) 26;
                return true;
            }
            char[] cArr2 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr2[i15];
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
    public long mo10115i3() {
        long j11;
        long j12;
        int i11;
        char cM10014i0;
        long j13;
        long j14;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            return -1L;
        }
        this.f7648f = false;
        int i12 = this.f7645c;
        this.f7924S = i12;
        char c12 = 'x';
        if (C3885l.f7888f) {
            int i13 = 0;
            j12 = 0;
            while (true) {
                if (i12 < this.f7923R) {
                    char[] cArr = this.f7920O;
                    char cM10014i02 = cArr[i12];
                    if (cM10014i02 != c11) {
                        if (cM10014i02 == '\\') {
                            this.f7648f = true;
                            int i14 = i12 + 1;
                            j11 = 0;
                            char c13 = cArr[i14];
                            if (c13 == 'u') {
                                char c14 = cArr[i12 + 2];
                                char c15 = cArr[i12 + 3];
                                char c16 = cArr[i12 + 4];
                                i12 += 5;
                                cM10014i02 = JSONReader.m10014i0(c14, c15, c16, cArr[i12]);
                            } else if (c13 != 'x') {
                                i12 = i14;
                                cM10014i02 = JSONReader.m10011c0(c13);
                            } else {
                                char c17 = cArr[i12 + 2];
                                i12 += 3;
                                cM10014i02 = JSONReader.m10012f0(c17, cArr[i12]);
                            }
                        } else {
                            j11 = 0;
                        }
                        if (cM10014i02 <= 255 && i13 < 8 && (i13 != 0 || cM10014i02 != 0)) {
                            switch (i13) {
                                case 0:
                                    j12 = (byte) cM10014i02;
                                    continue;
                                    i12++;
                                    i13++;
                                case 1:
                                    j13 = ((byte) cM10014i02) << 8;
                                    j14 = 255;
                                    break;
                                case 2:
                                    j13 = ((byte) cM10014i02) << 16;
                                    j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j13 = ((byte) cM10014i02) << 24;
                                    j14 = 16777215;
                                    break;
                                case 4:
                                    j13 = ((byte) cM10014i02) << 32;
                                    j14 = 4294967295L;
                                    break;
                                case 5:
                                    j13 = ((byte) cM10014i02) << 40;
                                    j14 = 1099511627775L;
                                    break;
                                case 6:
                                    j13 = ((byte) cM10014i02) << 48;
                                    j14 = 281474976710655L;
                                    break;
                                case 7:
                                    j13 = ((byte) cM10014i02) << 56;
                                    j14 = 72057594037927935L;
                                    break;
                                default:
                                    i12++;
                                    i13++;
                            }
                            j12 = (j12 & j14) + j13;
                            i12++;
                            i13++;
                        }
                    } else if (i13 == 0) {
                        i12 = this.f7924S;
                        j12 = 0;
                    } else {
                        this.f7926U = i13;
                        this.f7925T = i12;
                        i12++;
                    }
                }
            }
            i12 = this.f7924S;
        } else {
            j11 = 0;
        }
        j12 = j11;
        if (j12 == j11) {
            j12 = -3750763034362895579L;
            int i15 = 0;
            while (true) {
                char[] cArr2 = this.f7920O;
                char c18 = cArr2[i12];
                if (c18 == '\\') {
                    this.f7648f = true;
                    int i16 = i12 + 1;
                    char c19 = cArr2[i16];
                    if (c19 == 'u') {
                        char c21 = cArr2[i12 + 2];
                        char c22 = cArr2[i12 + 3];
                        char c23 = cArr2[i12 + 4];
                        i11 = i12 + 5;
                        cM10014i0 = JSONReader.m10014i0(c21, c22, c23, cArr2[i11]);
                    } else if (c19 != c12) {
                        cM10014i0 = JSONReader.m10011c0(c19);
                        j12 = (cM10014i0 ^ j12) * 1099511628211L;
                        i12 = i16 + 1;
                    } else {
                        char c24 = cArr2[i12 + 2];
                        i11 = i12 + 3;
                        cM10014i0 = JSONReader.m10012f0(c24, cArr2[i11]);
                    }
                    i16 = i11;
                    j12 = (cM10014i0 ^ j12) * 1099511628211L;
                    i12 = i16 + 1;
                } else if (c18 == '\"') {
                    this.f7926U = i15;
                    this.f7925T = i12;
                    this.f7660r = null;
                    i12++;
                } else {
                    i12++;
                    j12 = (c18 ^ j12) * 1099511628211L;
                }
                i15++;
                c12 = 'x';
            }
        }
        char c25 = i12 == this.f7923R ? (char) 26 : this.f7920O[i12];
        while (c25 <= ' ' && ((1 << c25) & JSONReader.f7637M) != j11) {
            i12++;
            c25 = this.f7920O[i12];
        }
        boolean z11 = c25 == ',';
        this.f7647e = z11;
        if (z11) {
            i12++;
            char c26 = i12 != this.f7923R ? this.f7920O[i12] : (char) 26;
            while (c26 <= ' ' && ((1 << c26) & JSONReader.f7637M) != j11) {
                i12++;
                c26 = this.f7920O[i12];
            }
            c25 = c26;
        }
        this.f7645c = i12 + 1;
        this.f7646d = c25;
        return j12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r13.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005a, code lost:
    
        return true;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: k1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10119k1(char c11) {
        char c12;
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i11 = this.f7645c;
            if (i11 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr = this.f7920O;
                this.f7645c = i11 + 1;
                this.f7646d = cArr[i11];
            }
        }
        if (c12 == c11) {
            this.f7647e = c11 == ',';
            int i12 = this.f7645c;
            if (i12 < this.f7923R) {
                this.f7646d = this.f7920O[i12];
                while (true) {
                    char c13 = this.f7646d;
                    if (c13 != 0 && (c13 > ' ' || ((1 << c13) & JSONReader.f7637M) == 0)) {
                        break;
                    }
                    int i13 = this.f7645c + 1;
                    this.f7645c = i13;
                    if (i13 >= this.f7923R) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    this.f7646d = this.f7920O[i13];
                }
            } else {
                this.f7646d = (char) 26;
                return true;
            }
        } else {
            return false;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: l1 */
    public boolean mo10123l1(char c11, char c12, char c13) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 2) <= (i13 = this.f7923R)) {
            char[] cArr = this.f7920O;
            if (cArr[i11] == c12 && cArr[i11 + 1] == c13) {
                char c14 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c15 = cArr[i12];
                int i14 = i12;
                while (c15 <= ' ' && ((1 << c15) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7923R) {
                        break;
                    }
                    c15 = this.f7920O[i14];
                }
                c14 = c15;
                if (i14 == i12) {
                    return false;
                }
                this.f7645c = i14 + 1;
                this.f7646d = c14;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m1 */
    public boolean mo10127m1(char c11, char c12, char c13, char c14) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 3) <= (i13 = this.f7923R)) {
            char[] cArr = this.f7920O;
            if (cArr[i11] == c12 && cArr[i11 + 1] == c13 && cArr[i11 + 2] == c14) {
                char c15 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c16 = cArr[i12];
                int i14 = i12;
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7923R) {
                        break;
                    }
                    c16 = this.f7920O[i14];
                }
                c15 = c16;
                if (i14 == i12 && c15 != '(' && c15 != ',' && c15 != ']') {
                    return false;
                }
                this.f7645c = i14 + 1;
                this.f7646d = c15;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m2 */
    public double mo10128m2() throws NumberFormatException {
        int i11;
        boolean z11;
        boolean z12;
        double d11;
        char c11;
        double dM10401d;
        this.f7650h = false;
        char c12 = this.f7646d;
        if (c12 == '\"' || c12 == '\'') {
            char[] cArr = this.f7920O;
            int i12 = this.f7645c;
            int i13 = i12 + 1;
            this.f7645c = i13;
            char c13 = cArr[i12];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i13 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i12 + 2;
                    this.f7646d = cArr[i13];
                }
                mo10119k1(',');
                this.f7650h = true;
                return 0.0d;
            }
        } else {
            c12 = 0;
        }
        int i14 = this.f7645c;
        char c14 = this.f7646d;
        if (c14 == '-') {
            this.f7652j = true;
            char[] cArr2 = this.f7920O;
            this.f7645c = i14 + 1;
            this.f7646d = cArr2[i14];
        } else if (c14 == '+') {
            char[] cArr3 = this.f7920O;
            this.f7645c = i14 + 1;
            this.f7646d = cArr3[i14];
        }
        this.f7653k = (byte) 1;
        while (true) {
            char c15 = this.f7646d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7923R) {
                this.f7646d = (char) 26;
                this.f7645c = i15 + 1;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr4[i15];
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            char[] cArr5 = this.f7920O;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = cArr5[i16];
            while (true) {
                char c16 = this.f7646d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                this.f7655m = (byte) (this.f7655m + 1);
                int i17 = this.f7645c;
                if (i17 == this.f7923R) {
                    this.f7646d = (char) 26;
                    this.f7645c = i17 + 1;
                    break;
                }
                char[] cArr6 = this.f7920O;
                this.f7645c = i17 + 1;
                this.f7646d = cArr6[i17];
            }
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            char[] cArr7 = this.f7920O;
            int i18 = this.f7645c;
            int i19 = i18 + 1;
            this.f7645c = i19;
            char c18 = cArr7[i18];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i18 + 2;
                this.f7646d = cArr7[i19];
                i11 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i18 + 2;
                    this.f7646d = cArr7[i19];
                }
                i11 = 0;
                z11 = false;
            }
            while (true) {
                char c19 = this.f7646d;
                if (c19 < '0' || c19 > '9') {
                    break;
                }
                i11 = (i11 * 10) + (c19 - '0');
                if (i11 > 1023) {
                    throw new JSONException("too large exp value : " + i11);
                }
                int i21 = this.f7645c;
                if (i21 == this.f7923R) {
                    this.f7646d = (char) 26;
                    this.f7645c = i21 + 1;
                    break;
                }
                char[] cArr8 = this.f7920O;
                this.f7645c = i21 + 1;
                this.f7646d = cArr8[i21];
            }
            if (z11) {
                i11 = -i11;
            }
            this.f7654l = (short) i11;
            this.f7653k = (byte) 2;
        }
        int i22 = this.f7645c;
        if (i22 != i14) {
            z12 = false;
            d11 = 0.0d;
        } else {
            char c21 = this.f7646d;
            if (c21 == 'n') {
                char[] cArr9 = this.f7920O;
                int i23 = i22 + 1;
                this.f7645c = i23;
                if (cArr9[i22] == 'u') {
                    int i24 = i22 + 2;
                    this.f7645c = i24;
                    if (cArr9[i23] == 'l') {
                        int i25 = i22 + 3;
                        this.f7645c = i25;
                        if (cArr9[i24] == 'l') {
                            this.f7650h = true;
                            if (i25 == this.f7923R) {
                                this.f7646d = (char) 26;
                                this.f7645c = i22 + 4;
                            } else {
                                this.f7645c = i22 + 4;
                                this.f7646d = cArr9[i25];
                            }
                            z12 = true;
                        }
                    }
                }
                z12 = false;
            } else {
                if (c21 == 't') {
                    char[] cArr10 = this.f7920O;
                    int i26 = i22 + 1;
                    this.f7645c = i26;
                    if (cArr10[i22] == 'r') {
                        int i27 = i22 + 2;
                        this.f7645c = i27;
                        if (cArr10[i26] == 'u') {
                            int i28 = i22 + 3;
                            this.f7645c = i28;
                            if (cArr10[i27] == 'e') {
                                if (i28 == this.f7923R) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i22 + 4;
                                } else {
                                    this.f7645c = i22 + 4;
                                    this.f7646d = cArr10[i28];
                                }
                                d11 = 1.0d;
                                z12 = true;
                            }
                        }
                    }
                } else if (c21 == 'f') {
                    char[] cArr11 = this.f7920O;
                    int i29 = i22 + 1;
                    this.f7645c = i29;
                    if (cArr11[i22] == 'a') {
                        int i31 = i22 + 2;
                        this.f7645c = i31;
                        if (cArr11[i29] == 'l') {
                            int i32 = i22 + 3;
                            this.f7645c = i32;
                            if (cArr11[i31] == 's') {
                                int i33 = i22 + 4;
                                this.f7645c = i33;
                                if (cArr11[i32] == 'e') {
                                    if (i33 == this.f7923R) {
                                        this.f7646d = (char) 26;
                                        this.f7645c = i22 + 5;
                                    } else {
                                        this.f7645c = i22 + 5;
                                        this.f7646d = cArr11[i33];
                                    }
                                    z12 = true;
                                }
                            }
                        }
                    }
                } else {
                    if (c21 == '{' && c12 == 0) {
                        if (!mo10084Z2().isEmpty()) {
                            throw new JSONException(m10045J0());
                        }
                        this.f7650h = true;
                    } else if (c21 == '[' && c12 == 0) {
                        if (!mo10087a2().isEmpty()) {
                            throw new JSONException(m10045J0());
                        }
                        this.f7650h = true;
                    }
                    z12 = true;
                }
                z12 = false;
            }
            d11 = 0.0d;
        }
        int i34 = this.f7645c;
        int i35 = i34 - i14;
        String strMo10101e3 = null;
        if (c12 != 0) {
            if (this.f7646d != c12) {
                this.f7645c = i34 - 1;
                this.f7646d = c12;
                strMo10101e3 = mo10101e3();
            }
            int i36 = this.f7645c;
            if (i36 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr12 = this.f7920O;
                this.f7645c = i36 + 1;
                this.f7646d = cArr12[i36];
            }
        }
        if (!z12) {
            if (strMo10101e3 != null) {
                try {
                    dM10401d = Double.parseDouble(strMo10101e3);
                } catch (NumberFormatException e11) {
                    throw new JSONException(m10045J0(), e11);
                }
            } else {
                dM10401d = C3845b.m10401d(this.f7920O, i14 - 1, i35);
            }
            d11 = dM10401d;
            char c22 = this.f7646d;
            if (c22 == 'L' || c22 == 'F' || c22 == 'D' || c22 == 'B' || c22 == 'S') {
                if (c22 == 'B') {
                    this.f7653k = (byte) 9;
                } else if (c22 == 'D') {
                    this.f7653k = (byte) 13;
                } else if (c22 == 'F') {
                    this.f7653k = (byte) 12;
                } else if (c22 == 'L') {
                    this.f7653k = (byte) 11;
                } else if (c22 == 'S') {
                    this.f7653k = (byte) 10;
                }
                int i37 = this.f7645c;
                if (i37 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr13 = this.f7920O;
                    this.f7645c = i37 + 1;
                    this.f7646d = cArr13[i37];
                }
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i38 = this.f7645c;
            if (i38 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr14 = this.f7920O;
                this.f7645c = i38 + 1;
                this.f7646d = cArr14[i38];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (z13) {
            int i39 = this.f7645c;
            if (i39 >= this.f7923R) {
                this.f7646d = (char) 26;
                return d11;
            }
            char[] cArr15 = this.f7920O;
            this.f7645c = i39 + 1;
            this.f7646d = cArr15[i39];
            while (true) {
                char c23 = this.f7646d;
                if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i41 = this.f7645c;
                if (i41 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr16 = this.f7920O;
                    this.f7645c = i41 + 1;
                    this.f7646d = cArr16[i41];
                }
            }
        }
        return d11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0045, code lost:
    
        r6.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        return;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: m3 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10129m3() {
        while (this.f7646d != '\n') {
            int i11 = this.f7645c + 1;
            this.f7645c = i11;
            if (i11 >= this.f7921P) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = this.f7920O[i11];
        }
        int i12 = this.f7645c + 1;
        this.f7645c = i12;
        if (i12 >= this.f7921P) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = this.f7920O[i12];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i13 = this.f7645c + 1;
            this.f7645c = i13;
            if (i13 >= this.f7921P) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = this.f7920O[i13];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo10131n1(char c11, char c12, char c13, char c14, char c15) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 4) <= (i13 = this.f7923R)) {
            char[] cArr = this.f7920O;
            if (cArr[i11] == c12 && cArr[i11 + 1] == c13 && cArr[i11 + 2] == c14 && cArr[i11 + 3] == c15) {
                char c16 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c17 = cArr[i12];
                int i14 = i12;
                while (c17 <= ' ' && ((1 << c17) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7923R) {
                        break;
                    }
                    c17 = this.f7920O[i14];
                }
                c16 = c17;
                if (i14 == i12 && c16 != '(' && c16 != ':') {
                    return false;
                }
                this.f7645c = i14 + 1;
                this.f7646d = c16;
                return true;
            }
        }
        return false;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    public String mo10132n2() {
        int i11;
        int i12;
        long j11;
        int i13;
        char c11;
        int i14;
        char c12;
        int i15;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        long j19;
        long j21;
        int i16;
        int i17;
        String str;
        C3895n1 c3895n1 = this;
        if (c3895n1.f7646d == '/') {
            c3895n1.mo10129m3();
        }
        char c13 = c3895n1.f7646d;
        if (c13 != '\"' && c13 != '\'') {
            return null;
        }
        int i18 = 0;
        c3895n1.f7648f = false;
        int i19 = c3895n1.f7645c;
        c3895n1.f7924S = i19;
        while (true) {
            int i21 = c3895n1.f7923R;
            if (i19 >= i21) {
                break;
            }
            char[] cArr = c3895n1.f7920O;
            char c14 = cArr[i19];
            if (c14 == '\\') {
                c3895n1.f7648f = true;
                int i22 = i19 + 1;
                char c15 = cArr[i22];
                if (c15 == 'u') {
                    i22 = i19 + 5;
                } else if (c15 == 'x') {
                    i22 = i19 + 3;
                }
                i19 = i22 + 1;
            } else if (c14 == c13) {
                c3895n1.f7926U = i18;
                c3895n1.f7925T = i19;
                int i23 = i19 + 1;
                char c16 = i23 < i21 ? cArr[i23] : (char) 26;
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f7637M) != 0) {
                    i23++;
                    c16 = c3895n1.f7920O[i23];
                }
                if (c16 != ':') {
                    throw new JSONException("syntax error : " + i23);
                }
                i19 = i23 + 1;
                char c17 = i19 == c3895n1.f7923R ? (char) 26 : c3895n1.f7920O[i19];
                while (c17 <= ' ' && ((1 << c17) & JSONReader.f7637M) != 0) {
                    i19++;
                    c17 = c3895n1.f7920O[i19];
                }
                c3895n1.f7645c = i19 + 1;
                c3895n1.f7646d = c17;
            } else {
                i19++;
            }
            i18++;
        }
        int i24 = c3895n1.f7925T;
        int i25 = c3895n1.f7924S;
        if (i24 < i25) {
            throw new JSONException("syntax error : " + i19);
        }
        if (c3895n1.f7648f) {
            return c3895n1.mo10156u0();
        }
        switch (c3895n1.f7926U) {
            case 1:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char c18 = c3895n1.f7920O[i12];
                if ((c18 & 255) == c18) {
                    i13 = (byte) c18;
                    j12 = i13;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 2:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr2 = c3895n1.f7920O;
                c11 = cArr2[i12];
                char c19 = cArr2[i12 + 1];
                if ((c11 & 255) == c11 && (c19 & 255) == c19) {
                    i14 = ((byte) c19) << 8;
                    i13 = i14 + c11;
                    j12 = i13;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 3:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr3 = c3895n1.f7920O;
                c11 = cArr3[i12];
                c12 = cArr3[i12 + 1];
                char c21 = cArr3[i12 + 2];
                if ((c11 & 255) == c11 && (c12 & 255) == c12 && (c21 & 255) == c21) {
                    i15 = c21 << 16;
                    i14 = i15 + (c12 << '\b');
                    i13 = i14 + c11;
                    j12 = i13;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 4:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr4 = c3895n1.f7920O;
                c11 = cArr4[i12];
                c12 = cArr4[i12 + 1];
                char c22 = cArr4[i12 + 2];
                char c23 = cArr4[i12 + 3];
                if ((c11 & 255) == c11 && (c12 & 255) == c12 && (c22 & 255) == c22 && (c23 & 255) == c23) {
                    i15 = (c23 << 24) + (c22 << 16);
                    i14 = i15 + (c12 << '\b');
                    i13 = i14 + c11;
                    j12 = i13;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 5:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr5 = c3895n1.f7920O;
                char c24 = cArr5[i12];
                char c25 = cArr5[i12 + 1];
                char c26 = cArr5[i12 + 2];
                char c27 = cArr5[i12 + 3];
                char c28 = cArr5[i12 + 4];
                if ((c24 & 255) == c24 && (c25 & 255) == c25 && (c26 & 255) == c26 && (c27 & 255) == c27 && (c28 & 255) == c28) {
                    j13 = c24 + (c28 << 32) + (c27 << 24) + (c26 << 16) + (c25 << 8);
                    j14 = j13;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 6:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr6 = c3895n1.f7920O;
                char c29 = cArr6[i12];
                char c31 = cArr6[i12 + 1];
                char c32 = cArr6[i12 + 2];
                char c33 = cArr6[i12 + 3];
                char c34 = cArr6[i12 + 4];
                char c35 = cArr6[i12 + 5];
                if ((c29 & 255) == c29 && (c31 & 255) == c31 && (c32 & 255) == c32 && (c33 & 255) == c33 && (c34 & 255) == c34 && (c35 & 255) == c35) {
                    j12 = (c35 << 40) + (c34 << 32) + (c33 << 24) + (c32 << 16) + (c31 << 8) + c29;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 7:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr7 = c3895n1.f7920O;
                char c36 = cArr7[i12];
                char c37 = cArr7[i12 + 1];
                char c38 = cArr7[i12 + 2];
                char c39 = cArr7[i12 + 3];
                char c41 = cArr7[i12 + 4];
                char c42 = cArr7[i12 + 5];
                char c43 = cArr7[i12 + 6];
                if ((c36 & 255) == c36 && (c37 & 255) == c37 && (c38 & 255) == c38 && (c39 & 255) == c39 && (c41 & 255) == c41 && (c42 & 255) == c42 && (c43 & 255) == c43) {
                    j13 = c36 + (c43 << 48) + (c42 << 40) + (c41 << 32) + (c39 << 24) + (c38 << 16) + (c37 << 8);
                    j14 = j13;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 8:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr8 = c3895n1.f7920O;
                char c44 = cArr8[i12];
                char c45 = cArr8[i12 + 1];
                char c46 = cArr8[i12 + 2];
                char c47 = cArr8[i12 + 3];
                char c48 = cArr8[i12 + 4];
                char c49 = cArr8[i12 + 5];
                char c51 = cArr8[i12 + 6];
                char c52 = cArr8[i12 + 7];
                if ((c44 & 255) == c44 && (c45 & 255) == c45 && (c46 & 255) == c46 && (c47 & 255) == c47 && (c48 & 255) == c48 && (c49 & 255) == c49 && (c51 & 255) == c51 && (c52 & 255) == c52) {
                    j12 = (c52 << 56) + (c51 << 48) + (c49 << 40) + (c48 << 32) + (c47 << 24) + (c46 << 16) + (c45 << 8) + c44;
                    j14 = j12;
                    j15 = j11;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 9:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr9 = c3895n1.f7920O;
                char c53 = cArr9[i12];
                char c54 = cArr9[i12 + 1];
                char c55 = cArr9[i12 + 2];
                char c56 = cArr9[i12 + 3];
                char c57 = cArr9[i12 + 4];
                char c58 = cArr9[i12 + 5];
                char c59 = cArr9[i12 + 6];
                char c61 = cArr9[i12 + 7];
                char c62 = cArr9[i12 + 8];
                if ((c53 & 255) != c53 || (c54 & 255) != c54 || (c55 & 255) != c55 || (c56 & 255) != c56 || (c57 & 255) != c57 || (c58 & 255) != c58 || (c59 & 255) != c59 || (c61 & 255) != c61 || (c62 & 255) != c62) {
                    j14 = j11;
                    j15 = j14;
                    break;
                } else {
                    j15 = (c62 << 56) + (c61 << 48) + (c59 << 40) + (c58 << 32) + (c57 << 24) + (c56 << 16) + (c55 << 8) + c54;
                    j14 = c53;
                    break;
                }
                break;
            case 10:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr10 = c3895n1.f7920O;
                char c63 = cArr10[i12];
                char c64 = cArr10[i12 + 1];
                char c65 = cArr10[i12 + 2];
                char c66 = cArr10[i12 + 3];
                char c67 = cArr10[i12 + 4];
                char c68 = cArr10[i12 + 5];
                char c69 = cArr10[i12 + 6];
                char c71 = cArr10[i12 + 7];
                char c72 = cArr10[i12 + 8];
                char c73 = cArr10[i12 + 9];
                if ((c63 & 255) == c63 && (c64 & 255) == c64 && (c65 & 255) == c65 && (c66 & 255) == c66 && (c67 & 255) == c67 && (c68 & 255) == c68 && (c69 & 255) == c69 && (c71 & 255) == c71 && (c72 & 255) == c72 && (c73 & 255) == c73) {
                    j16 = c64 << (c63 + '\b');
                    j17 = c65 + (c73 << 56) + (c72 << 48) + (c71 << 40) + (c69 << 32) + (c68 << 24) + (c67 << 16) + (c66 << 8);
                    j15 = j17;
                    j14 = j16;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 11:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr11 = c3895n1.f7920O;
                char c74 = cArr11[i12];
                char c75 = cArr11[i12 + 1];
                char c76 = cArr11[i12 + 2];
                char c77 = cArr11[i12 + 3];
                char c78 = cArr11[i12 + 4];
                char c79 = cArr11[i12 + 5];
                char c81 = cArr11[i12 + 6];
                char c82 = cArr11[i12 + 7];
                char c83 = cArr11[i12 + 8];
                char c84 = cArr11[i12 + 9];
                char c85 = cArr11[i12 + 10];
                if ((c74 & 255) == c74 && (c75 & 255) == c75 && (c76 & 255) == c76 && (c77 & 255) == c77 && (c78 & 255) == c78 && (c79 & 255) == c79 && (c81 & 255) == c81 && (c82 & 255) == c82 && (c83 & 255) == c83 && (c84 & 255) == c84 && (c85 & 255) == c85) {
                    j16 = c76 << (((c75 << '\b') + 16) + c74);
                    j17 = c77 + (c85 << 56) + (c84 << 48) + (c83 << 40) + (c82 << 32) + (c81 << 24) + (c79 << 16) + (c78 << 8);
                    j15 = j17;
                    j14 = j16;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 12:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr12 = c3895n1.f7920O;
                char c86 = cArr12[i12];
                char c87 = cArr12[i12 + 1];
                char c88 = cArr12[i12 + 2];
                char c89 = cArr12[i12 + 3];
                char c91 = cArr12[i12 + 4];
                char c92 = cArr12[i12 + 5];
                char c93 = cArr12[i12 + 6];
                char c94 = cArr12[i12 + 7];
                char c95 = cArr12[i12 + 8];
                char c96 = cArr12[i12 + 9];
                char c97 = cArr12[i12 + 10];
                char c98 = cArr12[i12 + 11];
                if ((c86 & 255) == c86 && (c87 & 255) == c87 && (c88 & 255) == c88 && (c89 & 255) == c89 && (c91 & 255) == c91 && (c92 & 255) == c92 && (c93 & 255) == c93 && (c94 & 255) == c94 && (c95 & 255) == c95 && (c96 & 255) == c96 && (c97 & 255) == c97 && (c98 & 255) == c98) {
                    j16 = c89 << ((((c88 << 16) + 24) + (c87 << '\b')) + c86);
                    j18 = (c98 << 56) + (c97 << 48) + (c96 << 40) + (c95 << 32) + (c94 << 24) + (c93 << 16) + (c92 << 8);
                    j19 = c91;
                    j17 = j18 + j19;
                    j15 = j17;
                    j14 = j16;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 13:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr13 = c3895n1.f7920O;
                char c99 = cArr13[i12];
                char c100 = cArr13[i12 + 1];
                char c101 = cArr13[i12 + 2];
                char c102 = cArr13[i12 + 3];
                char c103 = cArr13[i12 + 4];
                char c104 = cArr13[i12 + 5];
                char c105 = cArr13[i12 + 6];
                char c106 = cArr13[i12 + 7];
                char c107 = cArr13[i12 + 8];
                char c108 = cArr13[i12 + 9];
                char c109 = cArr13[i12 + 10];
                char c110 = cArr13[i12 + 11];
                char c111 = cArr13[i12 + 12];
                if ((c99 & 255) == c99 && (c100 & 255) == c100 && (c101 & 255) == c101 && (c102 & 255) == c102 && (c103 & 255) == c103 && (c104 & 255) == c104 && (c105 & 255) == c105 && (c106 & 255) == c106 && (c107 & 255) == c107 && (c108 & 255) == c108 && (c109 & 255) == c109 && (c110 & 255) == c110 && (c111 & 255) == c111) {
                    j16 = c99 + (c103 << 32) + (c102 << 24) + (c101 << 16) + (c100 << 8);
                    j18 = (c111 << 56) + (c110 << 48) + (c109 << 40) + (c108 << 32) + (c107 << 24) + (c106 << 16) + (c105 << 8);
                    j19 = c104;
                    j17 = j18 + j19;
                    j15 = j17;
                    j14 = j16;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 14:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr14 = c3895n1.f7920O;
                char c112 = cArr14[i12];
                char c113 = cArr14[i12 + 1];
                char c114 = cArr14[i12 + 2];
                char c115 = cArr14[i12 + 3];
                char c116 = cArr14[i12 + 4];
                char c117 = cArr14[i12 + 5];
                char c118 = cArr14[i12 + 6];
                char c119 = cArr14[i12 + 7];
                char c120 = cArr14[i12 + 8];
                char c121 = cArr14[i12 + 9];
                char c122 = cArr14[i12 + 10];
                char c123 = cArr14[i12 + 11];
                char c124 = cArr14[i12 + 12];
                char c125 = cArr14[i12 + 13];
                if ((c112 & 255) == c112 && (c113 & 255) == c113 && (c114 & 255) == c114 && (c115 & 255) == c115 && (c116 & 255) == c116 && (c117 & 255) == c117 && (c118 & 255) == c118 && (c119 & 255) == c119 && (c120 & 255) == c120 && (c121 & 255) == c121 && (c122 & 255) == c122 && (c123 & 255) == c123 && (c124 & 255) == c124 && (c125 & 255) == c125) {
                    j21 = (c117 << 40) + (c116 << 32) + (c115 << 24) + (c114 << 16) + (c113 << 8) + c112;
                    j15 = (c125 << 56) + (c124 << 48) + (c123 << 40) + (c122 << 32) + (c121 << 24) + (c120 << 16) + (c119 << 8) + c118;
                    j14 = j21;
                    break;
                }
                j14 = j11;
                j15 = j14;
                break;
            case 15:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                char[] cArr15 = c3895n1.f7920O;
                char c126 = cArr15[i12];
                char c127 = cArr15[i12 + 1];
                char c128 = cArr15[i12 + 2];
                char c129 = cArr15[i12 + 3];
                char c130 = cArr15[i12 + 4];
                char c131 = cArr15[i12 + 5];
                char c132 = cArr15[i12 + 6];
                char c133 = cArr15[i12 + 7];
                char c134 = cArr15[i12 + 8];
                char c135 = cArr15[i12 + 9];
                char c136 = cArr15[i12 + 10];
                char c137 = cArr15[i12 + 11];
                char c138 = cArr15[i12 + 12];
                char c139 = cArr15[i12 + 13];
                char c140 = cArr15[i12 + 14];
                if ((c126 & 255) == c126 && (c127 & 255) == c127 && (c128 & 255) == c128 && (c129 & 255) == c129 && (c130 & 255) == c130 && (c131 & 255) == c131 && (c132 & 255) == c132 && (c133 & 255) == c133 && (c134 & 255) == c134 && (c135 & 255) == c135 && (c136 & 255) == c136 && (c137 & 255) == c137 && (c138 & 255) == c138 && (c139 & 255) == c139 && (c140 & 255) == c140) {
                    j16 = c126 + (c132 << 48) + (c131 << 40) + (c130 << 32) + (c129 << 24) + (c128 << 16) + (c127 << 8);
                    j17 = (c140 << 56) + (c139 << 48) + (c138 << 40) + (c137 << 32) + (c136 << 24) + (c135 << 16) + (c134 << 8) + c133;
                    c3895n1 = this;
                    j15 = j17;
                    j14 = j16;
                    break;
                }
                c3895n1 = this;
                j14 = j11;
                j15 = j14;
                break;
            case 16:
                char[] cArr16 = c3895n1.f7920O;
                char c141 = cArr16[i25];
                char c142 = cArr16[i25 + 1];
                char c143 = cArr16[i25 + 2];
                char c144 = cArr16[i25 + 3];
                char c145 = cArr16[i25 + 4];
                j11 = -1;
                char c146 = cArr16[i25 + 5];
                char c147 = cArr16[i25 + 6];
                char c148 = cArr16[i25 + 7];
                char c149 = cArr16[i25 + 8];
                char c150 = cArr16[i25 + 9];
                char c151 = cArr16[i25 + 10];
                char c152 = cArr16[i25 + 11];
                char c153 = cArr16[i25 + 12];
                i11 = i24;
                char c154 = cArr16[i25 + 13];
                i12 = i25;
                char c155 = cArr16[i25 + 14];
                char c156 = cArr16[i12 + 15];
                if ((c141 & 255) == c141 && (c142 & 255) == c142 && (c143 & 255) == c143 && (c144 & 255) == c144 && (c145 & 255) == c145 && (c146 & 255) == c146 && (c147 & 255) == c147 && (c148 & 255) == c148 && (c149 & 255) == c149 && (c150 & 255) == c150 && (c151 & 255) == c151 && (c152 & 255) == c152 && (c153 & 255) == c153 && (c154 & 255) == c154 && (c155 & 255) == c155 && (c156 & 255) == c156) {
                    j21 = (c148 << 56) + (c147 << 48) + (c146 << 40) + (c145 << 32) + (c144 << 24) + (c143 << 16) + (c142 << 8) + c141;
                    long j22 = (c156 << 56) + (c155 << 48) + (c154 << 40) + (c153 << 32) + (c152 << 24) + (c151 << 16) + (c150 << 8) + c149;
                    c3895n1 = this;
                    j15 = j22;
                    j14 = j21;
                    break;
                }
                c3895n1 = this;
                j14 = j11;
                j15 = j14;
                break;
            default:
                i11 = i24;
                i12 = i25;
                j11 = -1;
                j14 = j11;
                j15 = j14;
                break;
        }
        if (j14 == j11) {
            i16 = i11;
            i17 = i12;
        } else if (j15 != j11) {
            C3885l.b[] bVarArr = C3885l.f7895m;
            int length = ((int) j15) & (bVarArr.length - 1);
            C3885l.b bVar = bVarArr[length];
            if (bVar == null) {
                String str2 = c3895n1.f7919N;
                if (str2 != null) {
                    str = str2.substring(i12, i11);
                } else {
                    int i26 = i12;
                    str = new String(c3895n1.f7920O, i26, i11 - i26);
                }
                String str3 = str;
                bVarArr[length] = new C3885l.b(str3, j14, j15);
                return str3;
            }
            i16 = i11;
            i17 = i12;
            long j23 = bVar.f7910b;
            if (j23 == j14 && j23 == j15) {
                return bVar.f7909a;
            }
        } else {
            i16 = i11;
            i17 = i12;
            C3885l.c[] cVarArr = C3885l.f7894l;
            int length2 = ((int) j14) & (cVarArr.length - 1);
            C3885l.c cVar = cVarArr[length2];
            if (cVar == null) {
                String str4 = c3895n1.f7919N;
                String strSubstring = str4 != null ? str4.substring(i17, i16) : new String(c3895n1.f7920O, i17, i16 - i17);
                cVarArr[length2] = new C3885l.c(strSubstring, j14);
                return strSubstring;
            }
            if (cVar.f7913b == j14) {
                return cVar.f7912a;
            }
        }
        String str5 = c3895n1.f7919N;
        return str5 != null ? str5.substring(i17, i16) : new String(c3895n1.f7920O, i17, i16 - i17);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo10133n3() {
        char[] cArr;
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException(mo10047K0("not support unquoted name"));
        }
        int i11 = this.f7645c;
        while (true) {
            cArr = this.f7920O;
            char c12 = cArr[i11];
            if (c12 == '\\') {
                int i12 = i11 + 1;
                char c13 = cArr[i12];
                if (c13 == 'u') {
                    i12 = i11 + 5;
                } else if (c13 == 'x') {
                    i12 = i11 + 3;
                }
                i11 = i12 + 1;
            } else {
                if (c12 == c11) {
                    break;
                }
                i11++;
            }
        }
        int i13 = i11 + 1;
        char c14 = cArr[i13];
        while (c14 <= ' ' && ((1 << c14) & JSONReader.f7637M) != 0) {
            i13++;
            c14 = this.f7920O[i13];
        }
        if (c14 != ':') {
            throw new JSONException("syntax error, expect ',', but '" + c14 + "'");
        }
        int i14 = i13 + 1;
        char c15 = this.f7920O[i14];
        while (c15 <= ' ' && ((1 << c15) & JSONReader.f7637M) != 0) {
            i14++;
            c15 = this.f7920O[i14];
        }
        this.f7645c = i14 + 1;
        this.f7646d = c15;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo10135o1(char c11, char c12, char c13, char c14, char c15, char c16) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 5) <= (i13 = this.f7923R)) {
            char[] cArr = this.f7920O;
            if (cArr[i11] == c12 && cArr[i11 + 1] == c13 && cArr[i11 + 2] == c14 && cArr[i11 + 3] == c15 && cArr[i11 + 4] == c16) {
                char c17 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c18 = cArr[i12];
                int i14 = i12;
                while (c18 <= ' ' && ((1 << c18) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7923R) {
                        break;
                    }
                    c18 = this.f7920O[i14];
                }
                c17 = c18;
                if (i14 == i12 && c17 != '(') {
                    return false;
                }
                this.f7645c = i14 + 1;
                this.f7646d = c17;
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
    public long mo10136o2() {
        long j11;
        int i11;
        boolean z11;
        char c11;
        char c12;
        char c13;
        char c14;
        int i12;
        long j12;
        char c15;
        int i13;
        char cM10014i0;
        char cM10011c0;
        int i14;
        long j13;
        long j14;
        char c16;
        String str;
        String strMo10156u0;
        char c17 = this.f7646d;
        if (c17 != '\"' && c17 != '\'') {
            if ((this.f7643a.f7676m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m10006P0(c17)) {
                return mo10140p2();
            }
            if (this.f7646d == '}' || mo10070V0()) {
                return -1L;
            }
            if (this.f7646d != '[' || this.f7924S <= 0 || (strMo10156u0 = mo10156u0()) == null) {
                str = "illegal fieldName input" + this.f7646d;
            } else {
                str = "illegal fieldName input " + this.f7646d + ", previous fieldName " + strMo10156u0;
            }
            throw new JSONException(mo10047K0(str));
        }
        this.f7660r = null;
        this.f7648f = false;
        int i15 = this.f7645c;
        this.f7924S = i15;
        boolean z12 = C3885l.f7888f;
        if (z12) {
            j11 = 0;
            int i16 = i15 + 9;
            if (i16 < this.f7923R) {
                char[] cArr = this.f7920O;
                c11 = '8';
                char c18 = cArr[i15];
                c12 = '0';
                int i17 = i15 + 1;
                c13 = '(';
                char c19 = cArr[i17];
                int i18 = i15 + 2;
                char c21 = cArr[i18];
                c14 = C34207e.f129636e;
                int i19 = i15 + 3;
                char c22 = cArr[i19];
                int i21 = i15 + 4;
                char c23 = cArr[i21];
                int i22 = i15 + 5;
                char c24 = cArr[i22];
                int i23 = i15 + 6;
                i11 = i15;
                char c25 = cArr[i23];
                z11 = z12;
                int i24 = i11 + 7;
                char c26 = cArr[i24];
                int i25 = i11 + 8;
                char c27 = cArr[i25];
                if (c18 != c17) {
                    if (c19 != c17 || c18 == 0) {
                        c16 = c27;
                    } else {
                        c16 = c27;
                        if (c18 != '\\' && c18 <= 255) {
                            j12 = (byte) c18;
                            this.f7926U = 1;
                            this.f7925T = i17;
                            i12 = i18;
                        }
                    }
                    if (c21 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c18 <= 255 && c19 <= 255) {
                        j12 = (((byte) c19) << 8) + c18;
                        this.f7926U = 2;
                        this.f7925T = i18;
                        i12 = i19;
                    } else if (c22 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255) {
                        j12 = (((byte) c21) << 16) + (c19 << '\b') + c18;
                        this.f7926U = 3;
                        this.f7925T = i19;
                        i12 = i21;
                    } else if (c23 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c22 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255 && c22 <= 255) {
                        this.f7926U = 4;
                        this.f7925T = i21;
                        i12 = i22;
                        j12 = (((byte) c22) << 24) + (c21 << 16) + (c19 << '\b') + c18;
                    } else if (c24 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255) {
                        this.f7926U = 5;
                        this.f7925T = i22;
                        j12 = (((byte) c23) << 32) + (c22 << 24) + (c21 << 16) + (c19 << 8) + c18;
                        i12 = i23;
                    } else if (c25 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c24 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255 && c24 <= 255) {
                        j12 = (((byte) c24) << 40) + (c23 << 32) + (c22 << 24) + (c21 << 16) + (c19 << 8) + c18;
                        this.f7926U = 6;
                        this.f7925T = i23;
                        i12 = i24;
                    } else if (c26 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c24 != '\\' && c25 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255 && c24 <= 255 && c25 <= 255) {
                        j12 = c18 + (((byte) c25) << 48) + (c24 << 40) + (c23 << 32) + (c22 << 24) + (c21 << 16) + (c19 << 8);
                        this.f7926U = 7;
                        this.f7925T = i24;
                        i12 = i25;
                    } else if (c16 == c17 && c18 != 0 && c18 != '\\' && c19 != '\\' && c21 != '\\' && c22 != '\\' && c23 != '\\' && c24 != '\\' && c25 != '\\' && c26 != '\\' && c18 <= 255 && c19 <= 255 && c21 <= 255 && c22 <= 255 && c23 <= 255 && c24 <= 255 && c25 <= 255 && c26 <= 255) {
                        j12 = c18 + (((byte) c26) << 56) + (c25 << 48) + (c24 << 40) + (c23 << 32) + (c22 << 24) + (c21 << 16) + (c19 << 8);
                        this.f7926U = 8;
                        this.f7925T = i25;
                        i12 = i16;
                    }
                }
                if (z11 && j12 == j11) {
                    i14 = 0;
                    while (true) {
                        if (i12 < this.f7923R) {
                            char[] cArr2 = this.f7920O;
                            char cM10014i02 = cArr2[i12];
                            if (cM10014i02 != c17) {
                                if (cM10014i02 == '\\') {
                                    this.f7648f = true;
                                    int i26 = i12 + 1;
                                    char c28 = cArr2[i26];
                                    if (c28 == 'u') {
                                        char c29 = cArr2[i12 + 2];
                                        char c31 = cArr2[i12 + 3];
                                        char c32 = cArr2[i12 + 4];
                                        i12 += 5;
                                        cM10014i02 = JSONReader.m10014i0(c29, c31, c32, cArr2[i12]);
                                    } else if (c28 != 'x') {
                                        cM10014i02 = JSONReader.m10011c0(c28);
                                        i12 = i26;
                                    } else {
                                        char c33 = cArr2[i12 + 2];
                                        i12 += 3;
                                        cM10014i02 = JSONReader.m10012f0(c33, cArr2[i12]);
                                    }
                                }
                                if (cM10014i02 <= 255 && i14 < 8 && (i14 != 0 || cM10014i02 != 0)) {
                                    switch (i14) {
                                        case 0:
                                            j12 = (byte) cM10014i02;
                                            break;
                                        case 1:
                                            j12 = (((byte) cM10014i02) << 8) + (j12 & 255);
                                            break;
                                        case 2:
                                            j13 = ((byte) cM10014i02) << 16;
                                            j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                        case 3:
                                            j13 = ((byte) cM10014i02) << 24;
                                            j14 = 16777215;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                        case 4:
                                            j13 = ((byte) cM10014i02) << c14;
                                            j14 = 4294967295L;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                        case 5:
                                            j13 = ((byte) cM10014i02) << c13;
                                            j14 = 1099511627775L;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                        case 6:
                                            j13 = ((byte) cM10014i02) << c12;
                                            j14 = 281474976710655L;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                        case 7:
                                            j13 = ((byte) cM10014i02) << c11;
                                            j14 = 72057594037927935L;
                                            j12 = j13 + (j12 & j14);
                                            break;
                                    }
                                    i12++;
                                    i14++;
                                }
                            } else if (i14 == 0) {
                                i12 = this.f7924S;
                            } else {
                                this.f7926U = i14;
                                this.f7925T = i12;
                                i12++;
                            }
                        }
                    }
                    i12 = this.f7924S;
                    j12 = j11;
                }
                if (j12 == j11) {
                    j12 = -3750763034362895579L;
                    int i27 = i12;
                    int i28 = 0;
                    while (true) {
                        char[] cArr3 = this.f7920O;
                        char c34 = cArr3[i27];
                        if (c34 == '\\') {
                            this.f7648f = true;
                            int i29 = i27 + 1;
                            char c35 = cArr3[i29];
                            if (c35 == 'u') {
                                char c36 = cArr3[i27 + 2];
                                char c37 = cArr3[i27 + 3];
                                char c38 = cArr3[i27 + 4];
                                i13 = i27 + 5;
                                cM10014i0 = JSONReader.m10014i0(c36, c37, c38, cArr3[i13]);
                            } else if (c35 != 'x') {
                                cM10011c0 = JSONReader.m10011c0(c35);
                                j12 = (j12 ^ cM10011c0) * 1099511628211L;
                                i27 = i29 + 1;
                            } else {
                                char c39 = cArr3[i27 + 2];
                                i13 = i27 + 3;
                                cM10014i0 = JSONReader.m10012f0(c39, cArr3[i13]);
                            }
                            i29 = i13;
                            cM10011c0 = cM10014i0;
                            j12 = (j12 ^ cM10011c0) * 1099511628211L;
                            i27 = i29 + 1;
                        } else if (c34 == c17) {
                            this.f7926U = i28;
                            this.f7925T = i27;
                            i12 = i27 + 1;
                        } else {
                            i27++;
                            j12 = (j12 ^ c34) * 1099511628211L;
                        }
                        i28++;
                    }
                }
                if (i12 < this.f7923R) {
                    c15 = this.f7920O[i12];
                    while (c15 <= ' ' && ((1 << c15) & JSONReader.f7637M) != j11) {
                        i12++;
                        c15 = this.f7920O[i12];
                    }
                } else {
                    c15 = 26;
                }
                if (c15 != ':') {
                    throw new JSONException(mo10047K0("expect ':', but " + c15));
                }
                int i31 = i12 + 1;
                char c41 = i31 == this.f7923R ? (char) 26 : this.f7920O[i31];
                while (c41 <= ' ' && ((1 << c41) & JSONReader.f7637M) != j11) {
                    i31++;
                    c41 = this.f7920O[i31];
                }
                this.f7645c = i31 + 1;
                this.f7646d = c41;
                return j12;
            }
            j12 = j11;
            i12 = i11;
            if (z11) {
                i14 = 0;
                while (true) {
                    if (i12 < this.f7923R) {
                    }
                    i12++;
                    i14++;
                }
                i12 = this.f7924S;
                j12 = j11;
            }
            if (j12 == j11) {
            }
            if (i12 < this.f7923R) {
            }
            if (c15 != ':') {
            }
        } else {
            j11 = 0;
        }
        i11 = i15;
        z11 = z12;
        c11 = '8';
        c12 = '0';
        c13 = '(';
        c14 = C34207e.f129636e;
        j12 = j11;
        i12 = i11;
        if (z11) {
        }
        if (j12 == j11) {
        }
        if (i12 < this.f7923R) {
        }
        if (c15 != ':') {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0143, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("error, offset " + r22.f7645c + ", char " + r22.f7646d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0189, code lost:
    
        r22.f7645c++;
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
    public void mo10137o3() {
        long j11;
        long j12;
        long j13;
        int i11;
        int i12;
        char c11 = this.f7646d;
        if (c11 != '\"') {
            j11 = 0;
            char c12 = '{';
            j12 = JSONReader.f7637M;
            if (c11 == '+') {
                while (true) {
                    i11 = this.f7645c;
                    i12 = this.f7923R;
                    if (i11 >= i12) {
                        j13 = 1;
                        char[] cArr = this.f7920O;
                        int i13 = i11 + 1;
                        this.f7645c = i13;
                        char c13 = cArr[i11];
                        this.f7646d = c13;
                        if (c13 != '}' && c13 != ']' && c13 != c12 && c13 != '[') {
                            if (c13 != '\"' && c13 != '\'') {
                                if (c13 == ',') {
                                    this.f7647e = true;
                                    if (i13 >= i12) {
                                        this.f7646d = (char) 26;
                                        return;
                                    }
                                    this.f7646d = cArr[i13];
                                    while (true) {
                                        char c14 = this.f7646d;
                                        if (c14 <= ' ' && ((1 << c14) & JSONReader.f7637M) != 0) {
                                            int i14 = this.f7645c + 1;
                                            this.f7645c = i14;
                                            if (i14 >= this.f7923R) {
                                                this.f7646d = (char) 26;
                                                return;
                                            }
                                            this.f7646d = this.f7920O[i14];
                                        }
                                    }
                                    this.f7647e = true;
                                    this.f7645c++;
                                } else {
                                    c12 = '{';
                                }
                            }
                        }
                    } else {
                        j13 = 1;
                        this.f7646d = (char) 26;
                    }
                }
            } else {
                if (c11 != 'S') {
                    if (c11 != '[') {
                        if (c11 != 'f' && c11 != 'n' && c11 != 't') {
                            if (c11 == '{') {
                                mo10106g1();
                                while (this.f7646d != '}') {
                                    mo10133n3();
                                    mo10137o3();
                                }
                                mo10106g1();
                            } else if (c11 != '-' && c11 != '.') {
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
                                        throw new JSONException("error, offset " + this.f7645c + ", char " + this.f7646d);
                                }
                            }
                        }
                        while (true) {
                            i11 = this.f7645c;
                            i12 = this.f7923R;
                            if (i11 >= i12) {
                            }
                            c12 = '{';
                        }
                    } else {
                        mo10106g1();
                        int i15 = 0;
                        while (this.f7646d != ']') {
                            if (i15 != 0 && !this.f7647e) {
                                throw new JSONValidException(mo10047K0("illegal value"));
                            }
                            this.f7647e = false;
                            mo10137o3();
                            i15++;
                        }
                        mo10106g1();
                    }
                } else {
                    if (!mo10150s1()) {
                        throw new JSONException("error, offset " + this.f7645c + ", char " + this.f7646d);
                    }
                    mo10137o3();
                }
                j13 = 1;
            }
        } else {
            j11 = 0;
            j12 = JSONReader.f7637M;
            j13 = 1;
            m10639z3();
        }
        char c15 = this.f7646d;
        if (c15 != ',') {
            if (this.f7647e || c15 == '}' || c15 == ']' || c15 == 26) {
                return;
            }
            throw new JSONValidException("offset " + this.f7645c);
        }
        this.f7647e = true;
        int i16 = this.f7645c;
        if (i16 >= this.f7921P) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = this.f7920O[i16];
        while (true) {
            char c16 = this.f7646d;
            if (c16 <= ' ' && ((j13 << c16) & j12) != j11) {
                int i17 = this.f7645c + 1;
                this.f7645c = i17;
                if (i17 >= this.f7921P) {
                    this.f7646d = (char) 26;
                    return;
                }
                this.f7646d = this.f7920O[i17];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p1 */
    public boolean mo10139p1() {
        if (this.f7646d != 'n') {
            return false;
        }
        int i11 = this.f7645c;
        if (i11 + 2 >= this.f7923R || this.f7920O[i11] != 'u') {
            return false;
        }
        mo10069U2();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0143, code lost:
    
        r25.f7926U = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0145, code lost:
    
        if (r3 != 26) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0147, code lost:
    
        r25.f7925T = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014a, code lost:
    
        r25.f7925T = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0150, code lost:
    
        r2 = r25.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0152, code lost:
    
        if (r2 > ' ') goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015a, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015c, code lost:
    
        mo10106g1();
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: p2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10140p2() {
        char c11;
        char c12;
        char c13;
        long j11;
        long j12;
        this.f7648f = false;
        this.f7924S = this.f7645c - 1;
        char c14 = this.f7646d;
        char c15 = '!';
        char c16 = '}';
        char c17 = '{';
        char c18 = ']';
        char c19 = '\\';
        long j13 = 0;
        if (C3885l.f7888f) {
            int i11 = 0;
            while (true) {
                int i12 = this.f7645c;
                if (i12 <= this.f7923R) {
                    char c21 = this.f7646d;
                    if (c21 != '\f' && c21 != '\r' && c21 != 26 && c21 != ':' && c21 != '[' && c21 != c18 && c21 != c17 && c21 != c16 && c21 != ' ' && c21 != c15) {
                        switch (c21) {
                            case '\b':
                            case '\t':
                            case '\n':
                                break;
                            default:
                                switch (c21) {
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
                                        switch (c21) {
                                            case '<':
                                            case '=':
                                            case '>':
                                                break;
                                            default:
                                                if (c21 == '\\') {
                                                    this.f7648f = true;
                                                    char[] cArr = this.f7920O;
                                                    int i13 = i12 + 1;
                                                    this.f7645c = i13;
                                                    char c22 = cArr[i12];
                                                    this.f7646d = c22;
                                                    if (c22 != '\"' && c22 != ':' && c22 != '@' && c22 != '\\') {
                                                        if (c22 == 'u') {
                                                            int i14 = i12 + 2;
                                                            this.f7645c = i14;
                                                            char c23 = cArr[i13];
                                                            int i15 = i12 + 3;
                                                            this.f7645c = i15;
                                                            char c24 = cArr[i14];
                                                            int i16 = i12 + 4;
                                                            this.f7645c = i16;
                                                            char c25 = cArr[i15];
                                                            this.f7645c = i12 + 5;
                                                            this.f7646d = JSONReader.m10014i0(c23, c24, c25, cArr[i16]);
                                                        } else if (c22 == 'x') {
                                                            int i17 = i12 + 2;
                                                            this.f7645c = i17;
                                                            char c26 = cArr[i13];
                                                            this.f7645c = i12 + 3;
                                                            this.f7646d = JSONReader.m10012f0(c26, cArr[i17]);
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
                                                                            this.f7646d = JSONReader.m10011c0(c22);
                                                                            break;
                                                                    }
                                                            }
                                                        }
                                                    }
                                                }
                                                char c27 = this.f7646d;
                                                if (c27 > 255 || i11 >= 8 || (i11 == 0 && c27 == 0)) {
                                                    break;
                                                } else {
                                                    byte b11 = (byte) c27;
                                                    switch (i11) {
                                                        case 0:
                                                            j13 = b11;
                                                            break;
                                                        case 1:
                                                            j11 = b11 << 8;
                                                            j12 = 255;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 2:
                                                            j11 = b11 << 16;
                                                            j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 3:
                                                            j11 = b11 << 24;
                                                            j12 = 16777215;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 4:
                                                            j11 = b11 << 32;
                                                            j12 = 4294967295L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 5:
                                                            j11 = b11 << 40;
                                                            j12 = 1099511627775L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 6:
                                                            j11 = b11 << 48;
                                                            j12 = 281474976710655L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 7:
                                                            j11 = b11 << 56;
                                                            j12 = 72057594037927935L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                    }
                                                    int i18 = this.f7645c;
                                                    if (i18 >= this.f7923R) {
                                                        c13 = 26;
                                                    } else {
                                                        char[] cArr2 = this.f7920O;
                                                        this.f7645c = i18 + 1;
                                                        c13 = cArr2[i18];
                                                    }
                                                    this.f7646d = c13;
                                                    i11++;
                                                    c15 = '!';
                                                    c16 = '}';
                                                    c17 = '{';
                                                    c18 = ']';
                                                }
                                                break;
                                        }
                                }
                        }
                    }
                }
            }
            this.f7646d = c14;
            this.f7645c = this.f7924S + 1;
            j13 = 0;
        }
        if (j13 == 0) {
            j13 = -3750763034362895579L;
            int i19 = 0;
            while (true) {
                c11 = this.f7646d;
                if (c11 == c19) {
                    this.f7648f = true;
                    char[] cArr3 = this.f7920O;
                    int i21 = this.f7645c;
                    int i22 = i21 + 1;
                    this.f7645c = i22;
                    char c28 = cArr3[i21];
                    this.f7646d = c28;
                    if (c28 != '\"' && c28 != ':' && c28 != '@' && c28 != c19) {
                        if (c28 == 'u') {
                            int i23 = i21 + 2;
                            this.f7645c = i23;
                            char c29 = cArr3[i22];
                            int i24 = i21 + 3;
                            this.f7645c = i24;
                            char c31 = cArr3[i23];
                            int i25 = i21 + 4;
                            this.f7645c = i25;
                            char c32 = cArr3[i24];
                            this.f7645c = i21 + 5;
                            this.f7646d = JSONReader.m10014i0(c29, c31, c32, cArr3[i25]);
                        } else if (c28 == 'x') {
                            int i26 = i21 + 2;
                            this.f7645c = i26;
                            char c33 = cArr3[i22];
                            this.f7645c = i21 + 3;
                            this.f7646d = JSONReader.m10012f0(c33, cArr3[i26]);
                        } else if (c28 != '*' && c28 != '+') {
                            switch (c28) {
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (c28) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            this.f7646d = JSONReader.m10011c0(c28);
                                            break;
                                    }
                            }
                        }
                    }
                    mo10106g1();
                    j13 = (j13 ^ this.f7646d) * 1099511628211L;
                } else if (c11 != '\f' && c11 != '\r' && c11 != 26 && c11 != ':' && c11 != '[' && c11 != ']' && c11 != '{' && c11 != '}' && c11 != ' ' && c11 != '!') {
                    switch (c11) {
                        case '\b':
                        case '\t':
                        case '\n':
                            break;
                        default:
                            switch (c11) {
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
                                    switch (c11) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            long j14 = (j13 ^ c11) * 1099511628211L;
                                            int i27 = this.f7645c;
                                            if (i27 >= this.f7923R) {
                                                c12 = 26;
                                            } else {
                                                char[] cArr4 = this.f7920O;
                                                this.f7645c = i27 + 1;
                                                c12 = cArr4[i27];
                                            }
                                            this.f7646d = c12;
                                            j13 = j14;
                                            continue;
                                    }
                            }
                    }
                }
                i19++;
                c19 = '\\';
            }
            this.f7926U = i19;
            if (c11 == 26) {
                this.f7925T = this.f7645c;
            } else {
                this.f7925T = this.f7645c - 1;
            }
            while (true) {
                char c34 = this.f7646d;
                if (c34 <= ' ' && ((1 << c34) & JSONReader.f7637M) != 0) {
                    mo10106g1();
                }
            }
        }
        if (this.f7646d == ':') {
            int i28 = this.f7645c;
            if (i28 == this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr5 = this.f7920O;
                this.f7645c = i28 + 1;
                this.f7646d = cArr5[i28];
            }
            while (true) {
                char c35 = this.f7646d;
                if (c35 <= ' ' && ((1 << c35) & JSONReader.f7637M) != 0) {
                    int i29 = this.f7645c;
                    if (i29 == this.f7923R) {
                        this.f7646d = (char) 26;
                        return j13;
                    }
                    char[] cArr6 = this.f7920O;
                    this.f7645c = i29 + 1;
                    this.f7646d = cArr6[i29];
                }
            }
        }
        return j13;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s1 */
    public boolean mo10150s1() {
        if (this.f7646d != 'S') {
            return false;
        }
        int i11 = this.f7645c;
        int i12 = i11 + 1;
        int i13 = this.f7923R;
        if (i12 >= i13) {
            return false;
        }
        char[] cArr = this.f7920O;
        if (cArr[i11] != 'e' || cArr[i11 + 1] != 't') {
            return false;
        }
        int i14 = i11 + 2;
        this.f7645c = i14;
        if (i14 >= i13) {
            this.f7646d = (char) 26;
            return true;
        }
        this.f7645c = i11 + 3;
        this.f7646d = cArr[i14];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                return true;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7923R) {
                this.f7646d = (char) 26;
                return true;
            }
            char[] cArr2 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr2[i15];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: s2 */
    public float mo10151s2() throws NumberFormatException {
        int i11;
        boolean z11;
        boolean z12;
        float f11;
        char c11;
        float fM10403f;
        this.f7650h = false;
        char c12 = this.f7646d;
        if (c12 == '\"' || c12 == '\'') {
            char[] cArr = this.f7920O;
            int i12 = this.f7645c;
            int i13 = i12 + 1;
            this.f7645c = i13;
            char c13 = cArr[i12];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i13 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i12 + 2;
                    this.f7646d = cArr[i13];
                }
                mo10119k1(',');
                this.f7650h = true;
                return 0.0f;
            }
        } else {
            c12 = 0;
        }
        int i14 = this.f7645c;
        char c14 = this.f7646d;
        if (c14 == '-') {
            this.f7652j = true;
            char[] cArr2 = this.f7920O;
            this.f7645c = i14 + 1;
            this.f7646d = cArr2[i14];
        } else if (c14 == '+') {
            char[] cArr3 = this.f7920O;
            this.f7645c = i14 + 1;
            this.f7646d = cArr3[i14];
        }
        this.f7653k = (byte) 1;
        while (true) {
            char c15 = this.f7646d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7923R) {
                this.f7646d = (char) 26;
                this.f7645c = i15 + 1;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr4[i15];
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            char[] cArr5 = this.f7920O;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = cArr5[i16];
            while (true) {
                char c16 = this.f7646d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                this.f7655m = (byte) (this.f7655m + 1);
                int i17 = this.f7645c;
                if (i17 == this.f7923R) {
                    this.f7646d = (char) 26;
                    this.f7645c = i17 + 1;
                    break;
                }
                char[] cArr6 = this.f7920O;
                this.f7645c = i17 + 1;
                this.f7646d = cArr6[i17];
            }
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            char[] cArr7 = this.f7920O;
            int i18 = this.f7645c;
            int i19 = i18 + 1;
            this.f7645c = i19;
            char c18 = cArr7[i18];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i18 + 2;
                this.f7646d = cArr7[i19];
                i11 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i18 + 2;
                    this.f7646d = cArr7[i19];
                }
                i11 = 0;
                z11 = false;
            }
            while (true) {
                char c19 = this.f7646d;
                if (c19 < '0' || c19 > '9') {
                    break;
                }
                i11 = (i11 * 10) + (c19 - '0');
                if (i11 > 1023) {
                    throw new JSONException("too large exp value : " + i11);
                }
                int i21 = this.f7645c;
                if (i21 == this.f7923R) {
                    this.f7646d = (char) 26;
                    this.f7645c = i21 + 1;
                    break;
                }
                char[] cArr8 = this.f7920O;
                this.f7645c = i21 + 1;
                this.f7646d = cArr8[i21];
            }
            if (z11) {
                i11 = -i11;
            }
            this.f7654l = (short) i11;
            this.f7653k = (byte) 2;
        }
        int i22 = this.f7645c;
        if (i22 != i14) {
            z12 = false;
            f11 = 0.0f;
        } else {
            char c21 = this.f7646d;
            if (c21 == 'n') {
                char[] cArr9 = this.f7920O;
                int i23 = i22 + 1;
                this.f7645c = i23;
                if (cArr9[i22] == 'u') {
                    int i24 = i22 + 2;
                    this.f7645c = i24;
                    if (cArr9[i23] == 'l') {
                        int i25 = i22 + 3;
                        this.f7645c = i25;
                        if (cArr9[i24] == 'l') {
                            this.f7650h = true;
                            if (i25 == this.f7923R) {
                                this.f7646d = (char) 26;
                                this.f7645c = i22 + 4;
                            } else {
                                this.f7645c = i22 + 4;
                                this.f7646d = cArr9[i25];
                            }
                            z12 = true;
                        }
                    }
                }
                z12 = false;
            } else {
                if (c21 == 't') {
                    char[] cArr10 = this.f7920O;
                    int i26 = i22 + 1;
                    this.f7645c = i26;
                    if (cArr10[i22] == 'r') {
                        int i27 = i22 + 2;
                        this.f7645c = i27;
                        if (cArr10[i26] == 'u') {
                            int i28 = i22 + 3;
                            this.f7645c = i28;
                            if (cArr10[i27] == 'e') {
                                if (i28 == this.f7923R) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i22 + 4;
                                } else {
                                    this.f7645c = i22 + 4;
                                    this.f7646d = cArr10[i28];
                                }
                                f11 = 1.0f;
                                z12 = true;
                            }
                        }
                    }
                } else if (c21 == 'f') {
                    char[] cArr11 = this.f7920O;
                    int i29 = i22 + 1;
                    this.f7645c = i29;
                    if (cArr11[i22] == 'a') {
                        int i31 = i22 + 2;
                        this.f7645c = i31;
                        if (cArr11[i29] == 'l') {
                            int i32 = i22 + 3;
                            this.f7645c = i32;
                            if (cArr11[i31] == 's') {
                                int i33 = i22 + 4;
                                this.f7645c = i33;
                                if (cArr11[i32] == 'e') {
                                    if (i33 == this.f7923R) {
                                        this.f7646d = (char) 26;
                                        this.f7645c = i22 + 5;
                                    } else {
                                        this.f7645c = i22 + 5;
                                        this.f7646d = cArr11[i33];
                                    }
                                    z12 = true;
                                }
                            }
                        }
                    }
                } else {
                    if (c21 == '{' && c12 == 0) {
                        if (!mo10084Z2().isEmpty()) {
                            throw new JSONException(m10045J0());
                        }
                        this.f7650h = true;
                    } else if (c21 == '[' && c12 == 0) {
                        if (!mo10087a2().isEmpty()) {
                            throw new JSONException(m10045J0());
                        }
                        this.f7650h = true;
                    }
                    z12 = true;
                }
                z12 = false;
            }
            f11 = 0.0f;
        }
        int i34 = this.f7645c;
        int i35 = i34 - i14;
        String strMo10101e3 = null;
        if (c12 != 0) {
            if (this.f7646d != c12) {
                this.f7645c = i34 - 1;
                this.f7646d = c12;
                strMo10101e3 = mo10101e3();
            }
            int i36 = this.f7645c;
            if (i36 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr12 = this.f7920O;
                this.f7645c = i36 + 1;
                this.f7646d = cArr12[i36];
            }
        }
        if (!z12) {
            if (strMo10101e3 != null) {
                try {
                    fM10403f = Float.parseFloat(strMo10101e3);
                } catch (NumberFormatException e11) {
                    throw new JSONException(m10045J0(), e11);
                }
            } else {
                fM10403f = C3845b.m10403f(this.f7920O, i14 - 1, i35);
            }
            f11 = fM10403f;
            char c22 = this.f7646d;
            if (c22 == 'L' || c22 == 'F' || c22 == 'D' || c22 == 'B' || c22 == 'S') {
                if (c22 == 'B') {
                    this.f7653k = (byte) 9;
                } else if (c22 == 'D') {
                    this.f7653k = (byte) 13;
                } else if (c22 == 'F') {
                    this.f7653k = (byte) 12;
                } else if (c22 == 'L') {
                    this.f7653k = (byte) 11;
                } else if (c22 == 'S') {
                    this.f7653k = (byte) 10;
                }
                int i37 = this.f7645c;
                if (i37 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr13 = this.f7920O;
                    this.f7645c = i37 + 1;
                    this.f7646d = cArr13[i37];
                }
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i38 = this.f7645c;
            if (i38 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr14 = this.f7920O;
                this.f7645c = i38 + 1;
                this.f7646d = cArr14[i38];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (z13) {
            int i39 = this.f7645c;
            if (i39 >= this.f7923R) {
                this.f7646d = (char) 26;
                return f11;
            }
            char[] cArr15 = this.f7920O;
            this.f7645c = i39 + 1;
            this.f7646d = cArr15[i39];
            while (true) {
                char c23 = this.f7646d;
                if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i41 = this.f7645c;
                if (i41 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr16 = this.f7920O;
                    this.f7645c = i41 + 1;
                    this.f7646d = cArr16[i41];
                }
            }
        }
        return f11;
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
    public java.lang.String mo10156u0() {
        /*
            r9 = this;
            boolean r0 = r9.f7648f
            if (r0 != 0) goto L1e
            java.lang.String r0 = r9.f7919N
            if (r0 == 0) goto L11
            int r1 = r9.f7924S
            int r2 = r9.f7925T
            java.lang.String r0 = r0.substring(r1, r2)
            return r0
        L11:
            java.lang.String r0 = new java.lang.String
            char[] r1 = r9.f7920O
            int r2 = r9.f7924S
            int r3 = r9.f7925T
            int r3 = r3 - r2
            r0.<init>(r1, r2, r3)
            return r0
        L1e:
            int r0 = r9.f7926U
            char[] r0 = new char[r0]
            int r1 = r9.f7924S
            r2 = 0
        L25:
            int r3 = r9.f7925T
            if (r1 >= r3) goto L90
            char[] r3 = r9.f7920O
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
            char r1 = com.alibaba.fastjson2.JSONReader.m10011c0(r7)
            r8 = r4
            r4 = r1
            r1 = r8
            goto L89
        L61:
            int r4 = r1 + 2
            char r4 = r3[r4]
            int r1 = r1 + 3
            char r3 = r3[r1]
            char r4 = com.alibaba.fastjson2.JSONReader.m10012f0(r4, r3)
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
            char r4 = com.alibaba.fastjson2.JSONReader.m10014i0(r4, r5, r6, r3)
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
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson2.C3895n1.mo10156u0():java.lang.String");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo10157u2() {
        char c11;
        char c12;
        if (this.f7646d == 'n') {
            char[] cArr = this.f7920O;
            int i11 = this.f7645c;
            if (cArr[i11] == 'u' && cArr[i11 + 1] == 'l' && cArr[i11 + 2] == 'l') {
                if (i11 + 3 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7646d = cArr[i11 + 3];
                }
                this.f7645c = i11 + 4;
                while (true) {
                    c11 = this.f7646d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i12 = this.f7645c;
                    if (i12 >= this.f7923R) {
                        this.f7646d = (char) 26;
                    } else {
                        char[] cArr2 = this.f7920O;
                        this.f7645c = i12 + 1;
                        this.f7646d = cArr2[i12];
                    }
                }
                boolean z11 = c11 == ',';
                this.f7647e = z11;
                if (z11) {
                    int i13 = this.f7645c;
                    if (i13 == this.f7923R) {
                        c12 = 26;
                    } else {
                        char[] cArr3 = this.f7920O;
                        this.f7645c = i13 + 1;
                        c12 = cArr3[i13];
                    }
                    this.f7646d = c12;
                    while (true) {
                        char c13 = this.f7646d;
                        if (c13 > ' ' || ((1 << c13) & JSONReader.f7637M) == 0) {
                            break;
                        }
                        int i14 = this.f7645c;
                        if (i14 >= this.f7923R) {
                            this.f7646d = (char) 26;
                        } else {
                            char[] cArr4 = this.f7920O;
                            this.f7645c = i14 + 1;
                            this.f7646d = cArr4[i14];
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
    public Integer mo10164w2() {
        char c11;
        boolean z11;
        boolean z12;
        char c12;
        int i11 = this.f7645c;
        char c13 = this.f7646d;
        if (c13 == '\"' || c13 == '\'') {
            char[] cArr = this.f7920O;
            int i12 = i11 + 1;
            this.f7645c = i12;
            char c14 = cArr[i11];
            this.f7646d = c14;
            if (c14 == c13) {
                if (i12 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i11 + 2;
                    this.f7646d = cArr[i12];
                    mo10119k1(',');
                }
                return null;
            }
            c11 = c13;
        } else {
            c11 = 0;
        }
        char c15 = this.f7646d;
        if (c15 == '-') {
            char[] cArr2 = this.f7920O;
            int i13 = this.f7645c;
            this.f7645c = i13 + 1;
            this.f7646d = cArr2[i13];
            z11 = true;
        } else {
            if (c15 == '+') {
                char[] cArr3 = this.f7920O;
                int i14 = this.f7645c;
                this.f7645c = i14 + 1;
                this.f7646d = cArr3[i14];
            }
            z11 = false;
        }
        int i15 = 0;
        while (true) {
            char c16 = this.f7646d;
            if (c16 < '0' || c16 > '9') {
                break;
            }
            int i16 = (i15 * 10) + (c16 - '0');
            if (i16 < i15) {
                z12 = true;
                break;
            }
            int i17 = this.f7645c;
            if (i17 == this.f7923R) {
                this.f7646d = (char) 26;
                this.f7645c = i17 + 1;
                i15 = i16;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i17 + 1;
            this.f7646d = cArr4[i17];
            i15 = i16;
        }
        char c17 = this.f7646d;
        if (c17 == '.' || c17 == 'e' || c17 == 'E' || c17 == 't' || c17 == 'f' || c17 == 'n' || c17 == '{' || c17 == '[' || z12 || !(c11 == 0 || c17 == c11)) {
            this.f7645c = i11;
            this.f7646d = c13;
            mo10081Y2();
            if (this.f7650h) {
                return null;
            }
            return Integer.valueOf(m10160v0());
        }
        if (c11 != 0) {
            int i18 = this.f7645c;
            if (i18 == this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr5 = this.f7920O;
                this.f7645c = i18 + 1;
                this.f7646d = cArr5[i18];
            }
        }
        char c18 = this.f7646d;
        if (c18 == 'L' || c18 == 'F' || c18 == 'D' || c18 == 'B' || c18 == 'S') {
            if (c18 == 'B') {
                this.f7653k = (byte) 9;
            } else if (c18 == 'D') {
                this.f7653k = (byte) 13;
            } else if (c18 == 'F') {
                this.f7653k = (byte) 12;
            } else if (c18 == 'L') {
                this.f7653k = (byte) 11;
            } else if (c18 == 'S') {
                this.f7653k = (byte) 10;
            }
            int i19 = this.f7645c;
            if (i19 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr6 = this.f7920O;
                this.f7645c = i19 + 1;
                this.f7646d = cArr6[i19];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i21 = this.f7645c;
            if (i21 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr7 = this.f7920O;
                this.f7645c = i21 + 1;
                this.f7646d = cArr7[i21];
            }
        }
        boolean z13 = c12 == ',';
        this.f7647e = z13;
        if (z13) {
            int i22 = this.f7645c;
            if (i22 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr8 = this.f7920O;
                this.f7645c = i22 + 1;
                this.f7646d = cArr8[i22];
                while (true) {
                    char c19 = this.f7646d;
                    if (c19 > ' ' || ((1 << c19) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i23 = this.f7645c;
                    if (i23 >= this.f7923R) {
                        this.f7646d = (char) 26;
                    } else {
                        char[] cArr9 = this.f7920O;
                        this.f7645c = i23 + 1;
                        this.f7646d = cArr9[i23];
                    }
                }
            }
        }
        if (z11) {
            i15 = -i15;
        }
        return Integer.valueOf(i15);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: x2 */
    public int mo10167x2() {
        char c11;
        boolean z11;
        boolean z12;
        char c12;
        char c13;
        char c14;
        int i11 = this.f7645c;
        char c15 = this.f7646d;
        if (c15 == '\"' || c15 == '\'') {
            char[] cArr = this.f7920O;
            this.f7645c = i11 + 1;
            this.f7646d = cArr[i11];
            c11 = c15;
        } else {
            c11 = 0;
        }
        char c16 = this.f7646d;
        if (c16 == '-') {
            char[] cArr2 = this.f7920O;
            int i12 = this.f7645c;
            this.f7645c = i12 + 1;
            this.f7646d = cArr2[i12];
            z11 = true;
        } else {
            if (c16 == '+') {
                char[] cArr3 = this.f7920O;
                int i13 = this.f7645c;
                this.f7645c = i13 + 1;
                this.f7646d = cArr3[i13];
            }
            z11 = false;
        }
        int i14 = 0;
        while (true) {
            char c17 = this.f7646d;
            if (c17 < '0' || c17 > '9') {
                break;
            }
            int i15 = (i14 * 10) + (c17 - '0');
            if (i15 < i14) {
                z12 = true;
                break;
            }
            int i16 = this.f7645c;
            if (i16 == this.f7923R) {
                this.f7646d = (char) 26;
                i14 = i15;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i16 + 1;
            this.f7646d = cArr4[i16];
            i14 = i15;
        }
        z12 = false;
        char c18 = this.f7646d;
        if (c18 == '.' || c18 == 'e' || c18 == 'E' || c18 == 't' || c18 == 'f' || c18 == 'n' || c18 == '{' || c18 == '[' || z12 || !(c11 == 0 || c18 == c11)) {
            this.f7645c = i11;
            this.f7646d = c15;
            mo10081Y2();
            if (this.f7653k != 1) {
                return m10160v0();
            }
            BigInteger bigIntegerM10149s0 = m10149s0();
            try {
                return bigIntegerM10149s0.intValueExact();
            } catch (ArithmeticException unused) {
                throw new JSONException("int overflow, value " + bigIntegerM10149s0);
            }
        }
        if (c11 != 0) {
            int i17 = i11 + 1;
            int i18 = this.f7645c;
            this.f7650h = i17 == i18;
            if (i18 == this.f7923R) {
                c14 = 26;
            } else {
                char[] cArr5 = this.f7920O;
                this.f7645c = i18 + 1;
                c14 = cArr5[i18];
            }
            this.f7646d = c14;
        }
        char c19 = this.f7646d;
        if (c19 == 'L' || c19 == 'F' || c19 == 'D' || c19 == 'B' || c19 == 'S') {
            if (c19 == 'B') {
                this.f7653k = (byte) 9;
            } else if (c19 == 'D') {
                this.f7653k = (byte) 13;
            } else if (c19 == 'F') {
                this.f7653k = (byte) 12;
            } else if (c19 == 'L') {
                this.f7653k = (byte) 11;
            } else if (c19 == 'S') {
                this.f7653k = (byte) 10;
            }
            int i19 = this.f7645c;
            if (i19 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr6 = this.f7920O;
                this.f7645c = i19 + 1;
                this.f7646d = cArr6[i19];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i21 = this.f7645c;
            if (i21 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr7 = this.f7920O;
                this.f7645c = i21 + 1;
                this.f7646d = cArr7[i21];
            }
        }
        boolean z13 = c12 == ',';
        this.f7647e = z13;
        if (z13) {
            int i22 = this.f7645c;
            if (i22 == this.f7923R) {
                c13 = 26;
            } else {
                char[] cArr8 = this.f7920O;
                this.f7645c = i22 + 1;
                c13 = cArr8[i22];
            }
            this.f7646d = c13;
            while (true) {
                char c21 = this.f7646d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i23 = this.f7645c;
                if (i23 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr9 = this.f7920O;
                    this.f7645c = i23 + 1;
                    this.f7646d = cArr9[i23];
                }
            }
        }
        return z11 ? -i14 : i14;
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
    public Long mo10170y2() {
        char c11;
        boolean z11;
        boolean z12;
        boolean z13;
        char c12;
        int i11 = this.f7645c;
        char c13 = this.f7646d;
        if (c13 == '\"' || c13 == '\'') {
            char[] cArr = this.f7920O;
            int i12 = i11 + 1;
            this.f7645c = i12;
            char c14 = cArr[i11];
            this.f7646d = c14;
            if (c14 == c13) {
                if (i12 == this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i11 + 2;
                    this.f7646d = cArr[i12];
                }
                mo10119k1(',');
                return null;
            }
            c11 = c13;
        } else {
            c11 = 0;
        }
        char c15 = this.f7646d;
        if (c15 == '-') {
            char[] cArr2 = this.f7920O;
            int i13 = this.f7645c;
            this.f7645c = i13 + 1;
            this.f7646d = cArr2[i13];
            z11 = true;
        } else {
            if (c15 == '+') {
                char[] cArr3 = this.f7920O;
                int i14 = this.f7645c;
                this.f7645c = i14 + 1;
                this.f7646d = cArr3[i14];
            }
            z11 = false;
        }
        long j11 = 0;
        while (true) {
            char c16 = this.f7646d;
            if (c16 < '0' || c16 > '9') {
                break;
            }
            z12 = z11;
            long j12 = (10 * j11) + (c16 - '0');
            if (j12 < j11) {
                z13 = true;
                break;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7923R) {
                this.f7646d = (char) 26;
                j11 = j12;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i15 + 1;
            this.f7646d = cArr4[i15];
            j11 = j12;
            z11 = z12;
        }
        char c17 = this.f7646d;
        if (c17 == '.' || c17 == 'e' || c17 == 'E' || c17 == 't' || c17 == 'f' || c17 == 'n' || c17 == '{' || c17 == '[' || z13 || !(c11 == 0 || c17 == c11)) {
            this.f7645c = i11;
            this.f7646d = c13;
            mo10081Y2();
            return m10163w0();
        }
        if (c11 != 0) {
            int i16 = this.f7645c;
            if (i16 == this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr5 = this.f7920O;
                this.f7645c = i16 + 1;
                this.f7646d = cArr5[i16];
            }
        }
        char c18 = this.f7646d;
        if (c18 == 'L' || c18 == 'F' || c18 == 'D' || c18 == 'B' || c18 == 'S') {
            if (c18 == 'B') {
                this.f7653k = (byte) 9;
            } else if (c18 == 'D') {
                this.f7653k = (byte) 13;
            } else if (c18 == 'F') {
                this.f7653k = (byte) 12;
            } else if (c18 == 'L') {
                this.f7653k = (byte) 11;
            } else if (c18 == 'S') {
                this.f7653k = (byte) 10;
            }
            int i17 = this.f7645c;
            if (i17 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr6 = this.f7920O;
                this.f7645c = i17 + 1;
                this.f7646d = cArr6[i17];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i18 = this.f7645c;
            if (i18 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr7 = this.f7920O;
                this.f7645c = i18 + 1;
                this.f7646d = cArr7[i18];
            }
        }
        boolean z14 = c12 == ',';
        this.f7647e = z14;
        if (z14) {
            int i19 = this.f7645c;
            if (i19 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr8 = this.f7920O;
                this.f7645c = i19 + 1;
                this.f7646d = cArr8[i19];
                while (true) {
                    char c19 = this.f7646d;
                    if (c19 > ' ' || ((1 << c19) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i21 = this.f7645c;
                    if (i21 >= this.f7923R) {
                        this.f7646d = (char) 26;
                    } else {
                        char[] cArr9 = this.f7920O;
                        this.f7645c = i21 + 1;
                        this.f7646d = cArr9[i21];
                    }
                }
            }
        }
        if (z12) {
            j11 = -j11;
        }
        return Long.valueOf(j11);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x00e5 A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10171z0() {
        char c11;
        char c12;
        long j11;
        long j12;
        int i11 = this.f7924S;
        char c13 = 'x';
        char c14 = 'u';
        char c15 = '\\';
        if (C3885l.f7888f) {
            int i12 = 0;
            long j13 = 0;
            while (i11 < this.f7923R) {
                char[] cArr = this.f7920O;
                char cM10014i0 = cArr[i11];
                if (cM10014i0 == c15) {
                    int i13 = i11 + 1;
                    char c16 = cArr[i13];
                    if (c16 == 'u') {
                        char c17 = cArr[i11 + 2];
                        char c18 = cArr[i11 + 3];
                        char c19 = cArr[i11 + 4];
                        i11 += 5;
                        cM10014i0 = JSONReader.m10014i0(c17, c18, c19, cArr[i11]);
                    } else if (c16 != c13) {
                        cM10014i0 = JSONReader.m10011c0(c16);
                        i11 = i13;
                    } else {
                        char c21 = cArr[i11 + 2];
                        i11 += 3;
                        cM10014i0 = JSONReader.m10012f0(c21, cArr[i11]);
                    }
                } else {
                    if (cM10014i0 == '\"') {
                    }
                    if (j13 != 0) {
                        return j13;
                    }
                }
                if (cM10014i0 > 255 || i12 >= 8 || (i12 == 0 && cM10014i0 == 0)) {
                    i11 = this.f7924S;
                    j13 = 0;
                    if (j13 != 0) {
                    }
                } else {
                    if ((cM10014i0 != '_' && cM10014i0 != '-') || (c12 = this.f7920O[i11 + 1]) == '\"' || c12 == '\'' || c12 == cM10014i0) {
                        if (cM10014i0 >= 'A' && cM10014i0 <= 'Z') {
                            cM10014i0 = (char) (cM10014i0 + C34207e.f129636e);
                        }
                        switch (i12) {
                            case 0:
                                j13 = (byte) cM10014i0;
                                break;
                            case 1:
                                j11 = ((byte) cM10014i0) << 8;
                                j12 = 255;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 2:
                                j11 = ((byte) cM10014i0) << 16;
                                j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 3:
                                j11 = ((byte) cM10014i0) << 24;
                                j12 = 16777215;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 4:
                                j11 = ((byte) cM10014i0) << 32;
                                j12 = 4294967295L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 5:
                                j11 = ((byte) cM10014i0) << 40;
                                j12 = 1099511627775L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 6:
                                j11 = ((byte) cM10014i0) << 48;
                                j12 = 281474976710655L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 7:
                                j11 = ((byte) cM10014i0) << 56;
                                j12 = 72057594037927935L;
                                j13 = (j13 & j12) + j11;
                                break;
                        }
                        i12++;
                    }
                    i11++;
                    c13 = 'x';
                    c15 = '\\';
                }
            }
            if (j13 != 0) {
            }
        }
        long j14 = -3750763034362895579L;
        while (i11 < this.f7923R) {
            char[] cArr2 = this.f7920O;
            char cM10014i02 = cArr2[i11];
            if (cM10014i02 == '\\') {
                int i14 = i11 + 1;
                char c22 = cArr2[i14];
                if (c22 == c14) {
                    char c23 = cArr2[i11 + 2];
                    char c24 = cArr2[i11 + 3];
                    char c25 = cArr2[i11 + 4];
                    i11 += 5;
                    cM10014i02 = JSONReader.m10014i0(c23, c24, c25, cArr2[i11]);
                } else if (c22 != 'x') {
                    cM10014i02 = JSONReader.m10011c0(c22);
                    i11 = i14;
                } else {
                    char c26 = cArr2[i11 + 2];
                    i11 += 3;
                    cM10014i02 = JSONReader.m10012f0(c26, cArr2[i11]);
                }
            } else if (cM10014i02 == '\"') {
                return j14;
            }
            i11++;
            if ((cM10014i02 != '_' && cM10014i02 != '-') || (c11 = this.f7920O[i11]) == '\"' || c11 == '\'' || c11 == cM10014i02) {
                if (cM10014i02 >= 'A' && cM10014i02 <= 'Z') {
                    cM10014i02 = (char) (cM10014i02 + C34207e.f129636e);
                }
                j14 = 1099511628211L * (cM10014i02 ^ j14);
            }
            c14 = 'u';
        }
        return j14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x007a, code lost:
    
        r16 = r5;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10172z2() {
        char c11;
        boolean z11;
        boolean z12;
        boolean z13;
        char c12;
        char c13;
        char c14;
        int i11 = this.f7645c;
        char c15 = this.f7646d;
        if (c15 == '\"' || c15 == '\'') {
            char[] cArr = this.f7920O;
            this.f7645c = i11 + 1;
            this.f7646d = cArr[i11];
            c11 = c15;
        } else {
            c11 = 0;
        }
        char c16 = this.f7646d;
        if (c16 == '-') {
            char[] cArr2 = this.f7920O;
            int i12 = this.f7645c;
            this.f7645c = i12 + 1;
            this.f7646d = cArr2[i12];
            z11 = true;
        } else {
            if (c16 == '+') {
                char[] cArr3 = this.f7920O;
                int i13 = this.f7645c;
                this.f7645c = i13 + 1;
                this.f7646d = cArr3[i13];
            }
            z11 = false;
        }
        long j11 = 0;
        while (true) {
            char c17 = this.f7646d;
            if (c17 < '0' || c17 > '9') {
                break;
            }
            z12 = z11;
            long j12 = (10 * j11) + (c17 - '0');
            if (j12 < j11) {
                z13 = true;
                break;
            }
            int i14 = this.f7645c;
            if (i14 >= this.f7923R) {
                this.f7646d = (char) 26;
                j11 = j12;
                break;
            }
            char[] cArr4 = this.f7920O;
            this.f7645c = i14 + 1;
            this.f7646d = cArr4[i14];
            j11 = j12;
            z11 = z12;
        }
        z13 = false;
        char c18 = this.f7646d;
        if (c18 == '.' || c18 == 'e' || c18 == 'E' || c18 == 't' || c18 == 'f' || c18 == 'n' || c18 == '{' || c18 == '[' || z13 || !(c11 == 0 || c18 == c11)) {
            this.f7645c = i11;
            this.f7646d = c15;
            mo10081Y2();
            if (this.f7653k != 1) {
                return m10166x0();
            }
            BigInteger bigIntegerM10149s0 = m10149s0();
            try {
                return bigIntegerM10149s0.longValueExact();
            } catch (ArithmeticException unused) {
                throw new JSONException("long overflow, value " + bigIntegerM10149s0);
            }
        }
        if (c11 != 0) {
            int i15 = i11 + 1;
            int i16 = this.f7645c;
            this.f7650h = i15 == i16;
            if (i16 == this.f7923R) {
                c14 = 26;
            } else {
                char[] cArr5 = this.f7920O;
                this.f7645c = i16 + 1;
                c14 = cArr5[i16];
            }
            this.f7646d = c14;
        }
        char c19 = this.f7646d;
        if (c19 == 'L' || c19 == 'F' || c19 == 'D' || c19 == 'B' || c19 == 'S') {
            if (c19 == 'B') {
                this.f7653k = (byte) 9;
            } else if (c19 == 'D') {
                this.f7653k = (byte) 13;
            } else if (c19 == 'F') {
                this.f7653k = (byte) 12;
            } else if (c19 == 'L') {
                this.f7653k = (byte) 11;
            } else if (c19 == 'S') {
                this.f7653k = (byte) 10;
            }
            int i17 = this.f7645c;
            if (i17 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr6 = this.f7920O;
                this.f7645c = i17 + 1;
                this.f7646d = cArr6[i17];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i18 = this.f7645c;
            if (i18 >= this.f7923R) {
                this.f7646d = (char) 26;
            } else {
                char[] cArr7 = this.f7920O;
                this.f7645c = i18 + 1;
                this.f7646d = cArr7[i18];
            }
        }
        boolean z14 = c12 == ',';
        this.f7647e = z14;
        if (z14) {
            int i19 = this.f7645c;
            if (i19 == this.f7923R) {
                c13 = 26;
            } else {
                char[] cArr8 = this.f7920O;
                this.f7645c = i19 + 1;
                c13 = cArr8[i19];
            }
            this.f7646d = c13;
            while (true) {
                char c21 = this.f7646d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i21 = this.f7645c;
                if (i21 >= this.f7923R) {
                    this.f7646d = (char) 26;
                } else {
                    char[] cArr9 = this.f7920O;
                    this.f7645c = i21 + 1;
                    this.f7646d = cArr9[i21];
                }
            }
        }
        return z12 ? -j11 : j11;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo10154t2() {
        char[] cArr;
        int i11;
        int i12;
        char c11;
        char c12;
        mo10106g1();
        if (this.f7646d == '\'') {
            int i13 = this.f7645c;
            this.f7645c = i13 + 1;
            while (true) {
                cArr = this.f7920O;
                i11 = this.f7645c;
                i12 = i11 + 1;
                this.f7645c = i12;
                c11 = cArr[i11];
                this.f7646d = c11;
                if (c11 < '0' || c11 > '9') {
                    if (c11 < 'A' || c11 > 'F') {
                        break;
                    }
                }
            }
            if (c11 == '\'') {
                int i14 = i11 + 2;
                this.f7645c = i14;
                this.f7646d = cArr[i12];
                int i15 = (i14 - i13) - 2;
                if (i15 == 0) {
                    return new byte[0];
                }
                if (i15 % 2 == 0) {
                    int i16 = i15 / 2;
                    byte[] bArr = new byte[i16];
                    for (int i17 = 0; i17 < i16; i17++) {
                        char[] cArr2 = this.f7920O;
                        int i18 = (i17 * 2) + i13;
                        char c13 = cArr2[i18];
                        char c14 = cArr2[i18 + 1];
                        char c15 = '7';
                        if (c13 <= '9') {
                            c12 = '0';
                        } else {
                            c12 = '7';
                        }
                        int i19 = c13 - c12;
                        if (c14 <= '9') {
                            c15 = '0';
                        }
                        bArr[i17] = (byte) ((c14 - c15) | (i19 << 4));
                    }
                    mo10119k1(',');
                    return bArr;
                }
                throw new JSONException("illegal state. " + i15);
            }
            throw new JSONException("illegal state. " + this.f7646d);
        }
        throw new JSONException("illegal state. " + this.f7646d);
    }

    public C3895n1(JSONReader.C3837b c3837b, Reader reader) throws IOException {
        char c11;
        super(c3837b);
        this.f7929X = -1;
        this.f7928W = reader;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7929X = iIdentityHashCode;
        char[] cArrM10599c = C3885l.m10599c(iIdentityHashCode);
        cArrM10599c = cArrM10599c == null ? new char[8192] : cArrM10599c;
        int i11 = 0;
        while (true) {
            try {
                int i12 = reader.read(cArrM10599c, i11, cArrM10599c.length - i11);
                if (i12 == -1) {
                    break;
                }
                i11 += i12;
                if (i11 == cArrM10599c.length) {
                    int length = cArrM10599c.length;
                    cArrM10599c = Arrays.copyOf(cArrM10599c, length + (length >> 1));
                }
            } catch (IOException e11) {
                throw new JSONException("read error", e11);
            }
        }
        this.f7919N = null;
        this.f7920O = cArrM10599c;
        this.f7645c = 0;
        this.f7921P = i11;
        this.f7922Q = 0;
        this.f7923R = i11;
        if (i11 <= 0) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = cArrM10599c[0];
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i13 = this.f7645c + 1;
            this.f7645c = i13;
            if (i13 >= this.f7921P) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = cArrM10599c[i13];
        }
        this.f7645c++;
        if (c11 == 65534 || c11 == 65279) {
            mo10106g1();
        }
        while (this.f7646d == '/') {
            mo10106g1();
            if (this.f7646d == '/') {
                mo10129m3();
            } else {
                throw new JSONException("input not support " + this.f7646d + ", offset " + this.f7645c);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0044, code lost:
    
        r5.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r6 == 65534) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0052, code lost:
    
        if (r6 != 65279) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r5.f7646d != '/') goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005d, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
    
        if (r5.f7646d != '/') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0064, code lost:
    
        mo10129m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r5.f7646d + ", offset " + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3895n1(JSONReader.C3837b c3837b, String str, char[] cArr, int i11, int i12) {
        super(c3837b);
        this.f7929X = -1;
        this.f7919N = str;
        this.f7920O = cArr;
        this.f7645c = i11;
        this.f7921P = i12;
        this.f7922Q = i11;
        int i13 = i11 + i12;
        this.f7923R = i13;
        if (i11 >= i13) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = cArr[i11];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i14 = this.f7645c + 1;
            this.f7645c = i14;
            if (i14 >= i12) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = cArr[i14];
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r9.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0091, code lost:
    
        if (r10 == 65534) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
    
        if (r10 != 65279) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0098, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x009f, code lost:
    
        if (r9.f7646d != '/') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a1, code lost:
    
        mo10106g1();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00a6, code lost:
    
        if (r9.f7646d != '/') goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a8, code lost:
    
        mo10129m3();
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00d0, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("input not support " + r9.f7646d + ", offset " + r9.f7645c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00d1, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C3895n1(JSONReader.C3837b c3837b, InputStream inputStream) {
        super(c3837b);
        this.f7929X = -1;
        this.f7928W = inputStream;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        byte[] bArrM10598b = C3885l.m10598b(iIdentityHashCode);
        int i11 = 0;
        while (true) {
            try {
                try {
                    int i12 = inputStream.read(bArrM10598b, i11, bArrM10598b.length - i11);
                    if (i12 == -1) {
                        break;
                    }
                    i11 += i12;
                    if (i11 == bArrM10598b.length) {
                        bArrM10598b = Arrays.copyOf(bArrM10598b, bArrM10598b.length + 8192);
                    }
                } catch (IOException e11) {
                    throw new JSONException("read error", e11);
                }
            } catch (Throwable th2) {
                C3885l.m10618v(iIdentityHashCode, bArrM10598b);
                throw th2;
            }
        }
        if (i11 % 2 != 1) {
            int i13 = i11 / 2;
            char[] cArr = new char[i13];
            int i14 = 0;
            int i15 = 0;
            while (i14 < i11) {
                cArr[i15] = (char) (((bArrM10598b[i14] & 255) << 8) | (bArrM10598b[i14 + 1] & 255));
                i14 += 2;
                i15++;
            }
            C3885l.m10618v(iIdentityHashCode, bArrM10598b);
            this.f7919N = null;
            this.f7920O = cArr;
            this.f7645c = 0;
            this.f7921P = i13;
            this.f7922Q = 0;
            this.f7923R = i13;
            if (i13 <= 0) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = cArr[0];
            while (true) {
                char c11 = this.f7646d;
                if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i16 = this.f7645c + 1;
                this.f7645c = i16;
                if (i16 >= this.f7921P) {
                    this.f7646d = (char) 26;
                    return;
                }
                this.f7646d = cArr[i16];
            }
        } else {
            throw new JSONException("illegal input utf16 bytes, length " + i11);
        }
    }
}
