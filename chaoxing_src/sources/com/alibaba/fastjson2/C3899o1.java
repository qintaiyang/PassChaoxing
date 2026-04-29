package com.alibaba.fastjson2;

import com.alibaba.fastjson2.InterfaceC3877j;
import com.alibaba.fastjson2.JSONReader;
import com.alibaba.fastjson2.reader.InterfaceC3996ga;
import com.alibaba.fastjson2.util.C4272t;
import com.alibaba.fastjson2.util.C4273t0;
import com.alibaba.fastjson2.util.C4281z;
import com.huawei.hms.framework.common.ExceptionCode;
import com.landicorp.android.band.openmobileapi.util.ISO7816;
import io.noties.markwon.ext.latex.C34207e;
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
import kotlin.text.C36700v0;
import okhttp3.internal.p819ws.WebSocketProtocol;
import okio.C38219j1;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.o1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3899o1 extends JSONReader {

    /* renamed from: N */
    public final byte[] f7930N;

    /* renamed from: O */
    public final int f7931O;

    /* renamed from: P */
    public final int f7932P;

    /* renamed from: Q */
    public final int f7933Q;

    /* renamed from: R */
    public int f7934R;

    /* renamed from: S */
    public int f7935S;

    /* renamed from: T */
    public int f7936T;

    /* renamed from: U */
    public boolean f7937U;

    /* renamed from: V */
    public int f7938V;

    /* renamed from: W */
    public final InputStream f7939W;

    /* renamed from: X */
    public int f7940X;

    public C3899o1(JSONReader.C3837b c3837b, InputStream inputStream) throws IOException {
        super(c3837b);
        this.f7940X = -1;
        int iIdentityHashCode = System.identityHashCode(Thread.currentThread()) & 3;
        this.f7940X = iIdentityHashCode;
        byte[] bArrM10598b = C3885l.m10598b(iIdentityHashCode);
        bArrM10598b = bArrM10598b == null ? new byte[8192] : bArrM10598b;
        int i11 = 0;
        while (true) {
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
        }
        this.f7930N = bArrM10598b;
        this.f7645c = 0;
        this.f7931O = i11;
        this.f7939W = inputStream;
        this.f7932P = 0;
        this.f7933Q = i11;
        mo10106g1();
        while (this.f7646d == '/') {
            mo10106g1();
            if (this.f7646d != '/') {
                throw new JSONException("input not support " + this.f7646d + ", offset " + this.f7645c);
            }
            mo10129m3();
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: K0 */
    public String mo10047K0(String str) {
        int i11 = 0;
        int i12 = 1;
        int i13 = 1;
        while (true) {
            if (i11 >= this.f7645c || i11 >= this.f7933Q) {
                break;
            }
            if (this.f7930N[i11] == 10) {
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
        byte[] bArr = this.f7930N;
        int i14 = this.f7932P;
        int i15 = this.f7931O;
        if (i15 >= 65535) {
            i15 = 65535;
        }
        sb2.append(new String(bArr, i14, i15));
        return sb2.toString();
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
        char c36;
        char c37;
        char c38;
        char c39;
        char c41;
        char c42;
        char c43;
        char c44;
        char c45;
        char c46;
        char c47;
        char c48;
        char c49;
        int i12;
        int i13;
        char c51;
        char c52;
        char c53;
        boolean z11;
        char c54;
        char c55;
        char c56;
        char c57;
        char c58;
        C3899o1 c3899o1;
        ZoneId zoneIdM11211a;
        char c59 = this.f7646d;
        if (c59 != '\"' && c59 != '\'') {
            throw new JSONException("date only support string input");
        }
        if (i11 < 19) {
            return null;
        }
        byte[] bArr = this.f7930N;
        int i14 = this.f7645c;
        char c61 = (char) bArr[i14];
        char c62 = (char) bArr[i14 + 1];
        char c63 = (char) bArr[i14 + 2];
        char c64 = (char) bArr[i14 + 3];
        char c65 = (char) bArr[i14 + 4];
        char c66 = (char) bArr[i14 + 5];
        char c67 = (char) bArr[i14 + 6];
        char c68 = (char) bArr[i14 + 7];
        char c69 = (char) bArr[i14 + 8];
        char c71 = (char) bArr[i14 + 9];
        char c72 = (char) bArr[i14 + 10];
        char c73 = (char) bArr[i14 + 11];
        char c74 = (char) bArr[i14 + 12];
        char c75 = (char) bArr[i14 + 13];
        char c76 = (char) bArr[i14 + 14];
        char c77 = (char) bArr[i14 + 15];
        char c78 = (char) bArr[i14 + 16];
        char c79 = (char) bArr[i14 + 17];
        char c81 = (char) bArr[i14 + 18];
        char c82 = i11 == 19 ? C34207e.f129636e : (char) bArr[i14 + 19];
        char c83 = '0';
        switch (i11) {
            case 19:
            case 20:
                c11 = c81;
                c12 = c62;
                c13 = c63;
                c14 = c64;
                c15 = c66;
                c16 = c67;
                c17 = c69;
                c18 = c71;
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
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                c12 = c62;
                c13 = c63;
                c14 = c64;
                c15 = c66;
                c16 = c67;
                c17 = c69;
                c18 = c71;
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
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                c19 = (char) bArr[i14 + 21];
                c12 = c62;
                c13 = c63;
                c14 = c64;
                c15 = c66;
                c16 = c67;
                c17 = c69;
                c18 = c71;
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
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c84 = (char) bArr[i14 + 21];
                c12 = c62;
                c14 = c64;
                c15 = c66;
                c16 = c67;
                c17 = c69;
                c18 = c71;
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                c21 = (char) bArr[i14 + 22];
                c19 = c84;
                c13 = c63;
                c22 = '0';
                break;
            case 24:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c85 = (char) bArr[i14 + 21];
                char c86 = (char) bArr[i14 + 22];
                c22 = (char) bArr[i14 + 23];
                c19 = c85;
                c13 = c63;
                c12 = c62;
                c15 = c66;
                c16 = c67;
                c17 = c69;
                c18 = c71;
                c21 = c86;
                c24 = '0';
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                c14 = c64;
                c23 = '0';
                break;
            case 25:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c87 = (char) bArr[i14 + 21];
                char c88 = (char) bArr[i14 + 22];
                char c89 = (char) bArr[i14 + 23];
                c12 = c62;
                c16 = c67;
                c17 = c69;
                c18 = c71;
                c21 = c88;
                c25 = '0';
                c26 = '0';
                c28 = '0';
                c29 = 0;
                c14 = c64;
                c23 = (char) bArr[i14 + 24];
                c19 = c87;
                c13 = c63;
                c22 = c89;
                c15 = c66;
                c24 = '0';
                break;
            case 26:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c91 = (char) bArr[i14 + 21];
                char c92 = (char) bArr[i14 + 22];
                char c93 = (char) bArr[i14 + 23];
                char c94 = (char) bArr[i14 + 24];
                c24 = (char) bArr[i14 + 25];
                c19 = c91;
                c13 = c63;
                c22 = c93;
                c15 = c66;
                c12 = c62;
                c17 = c69;
                c18 = c71;
                c21 = c92;
                c26 = '0';
                c28 = '0';
                c29 = 0;
                c14 = c64;
                c23 = c94;
                c16 = c67;
                c25 = '0';
                break;
            case 27:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c95 = (char) bArr[i14 + 21];
                char c96 = (char) bArr[i14 + 22];
                char c97 = (char) bArr[i14 + 23];
                char c98 = (char) bArr[i14 + 24];
                char c99 = (char) bArr[i14 + 25];
                c12 = c62;
                c18 = c71;
                c21 = c96;
                c28 = '0';
                c29 = 0;
                c14 = c64;
                c23 = c98;
                c16 = c67;
                c25 = (char) bArr[i14 + 26];
                c19 = c95;
                c13 = c63;
                c22 = c97;
                c15 = c66;
                c24 = c99;
                c17 = c69;
                c26 = '0';
                break;
            case 28:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c100 = (char) bArr[i14 + 21];
                char c101 = (char) bArr[i14 + 22];
                char c102 = (char) bArr[i14 + 23];
                c31 = (char) bArr[i14 + 24];
                char c103 = (char) bArr[i14 + 25];
                c32 = (char) bArr[i14 + 26];
                c26 = (char) bArr[i14 + 27];
                c19 = c100;
                c13 = c63;
                c22 = c102;
                c15 = c66;
                c24 = c103;
                c17 = c69;
                c12 = c62;
                c21 = c101;
                c28 = '0';
                c29 = 0;
                c14 = c64;
                c23 = c31;
                c16 = c67;
                c25 = c32;
                c18 = c71;
                break;
            case 29:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c104 = (char) bArr[i14 + 21];
                char c105 = (char) bArr[i14 + 22];
                char c106 = (char) bArr[i14 + 23];
                c31 = (char) bArr[i14 + 24];
                char c107 = (char) bArr[i14 + 25];
                c32 = (char) bArr[i14 + 26];
                char c108 = (char) bArr[i14 + 27];
                c28 = (char) bArr[i14 + 28];
                c19 = c104;
                c13 = c63;
                c22 = c106;
                c15 = c66;
                c24 = c107;
                c17 = c69;
                c26 = c108;
                c12 = c62;
                c21 = c105;
                c29 = 0;
                c14 = c64;
                c23 = c31;
                c16 = c67;
                c25 = c32;
                c18 = c71;
                break;
            default:
                c11 = c81;
                c27 = (char) bArr[i14 + 20];
                char c109 = (char) bArr[i14 + 21];
                char c110 = (char) bArr[i14 + 22];
                char c111 = (char) bArr[i14 + 23];
                char c112 = (char) bArr[i14 + 24];
                char c113 = (char) bArr[i14 + 25];
                char c114 = (char) bArr[i14 + 26];
                char c115 = (char) bArr[i14 + 27];
                char c116 = (char) bArr[i14 + 28];
                c29 = (char) bArr[i14 + 29];
                c12 = c62;
                c19 = c109;
                c21 = c110;
                c13 = c63;
                c14 = c64;
                c22 = c111;
                c23 = c112;
                c15 = c66;
                c16 = c67;
                c24 = c113;
                c25 = c114;
                c17 = c69;
                c18 = c71;
                c26 = c115;
                c28 = c116;
                break;
        }
        if (c65 == '-' && c68 == '-' && ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && (c82 == '[' || c82 == 'Z' || c82 == '+' || c82 == '-' || c82 == ' '))) {
            c44 = c73;
            c45 = c74;
            c43 = c77;
            i12 = i14;
            c48 = c61;
            c47 = c12;
            c49 = c11;
            c55 = c13;
            c46 = c14;
            z11 = false;
            c53 = '+';
            c52 = '-';
            c51 = 'Z';
            c41 = '0';
            c39 = '0';
            c38 = '0';
            c54 = '0';
            c37 = '0';
            c36 = '0';
            c56 = '0';
            c35 = '0';
            c42 = c79;
            i13 = 19;
        } else if (c65 == '-' && c68 == '-' && ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 21 || c19 == '[' || c19 == '+' || c19 == '-' || c19 == 'Z'))) {
            z11 = c19 == '|';
            c44 = c73;
            c45 = c74;
            c43 = c77;
            i12 = i14;
            c48 = c61;
            c47 = c12;
            c49 = c11;
            c83 = c27;
            c55 = c13;
            c46 = c14;
            c53 = '+';
            c52 = '-';
            c51 = 'Z';
            c41 = '0';
            c39 = '0';
            c38 = '0';
            c54 = '0';
            c37 = '0';
            c36 = '0';
            c56 = '0';
            c35 = '0';
            c42 = c79;
            i13 = 21;
        } else {
            char c117 = '-';
            if (c65 == '-' && c68 == '-') {
                if ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 22 || c21 == '[' || c21 == '+' || c21 == '-' || c21 == 'Z')) {
                    z11 = c21 == '|';
                    c44 = c73;
                    c45 = c74;
                    c43 = c77;
                    i12 = i14;
                    c48 = c61;
                    c47 = c12;
                    c83 = c27;
                    c55 = c13;
                    c46 = c14;
                    c53 = '+';
                    c52 = '-';
                    c51 = 'Z';
                    c39 = '0';
                    c38 = '0';
                    c54 = '0';
                    c36 = '0';
                    c56 = '0';
                    c35 = '0';
                    c42 = c79;
                    c41 = c19;
                    c49 = c11;
                    i13 = 22;
                    c37 = '0';
                } else {
                    c117 = '-';
                    if (c65 == c117) {
                        if (c65 == c117) {
                        }
                        if (c65 == c117) {
                        }
                    }
                }
            } else if (c65 == c117 || c68 != c117) {
                if (c65 == c117 && c68 == c117) {
                    if ((c72 != ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 23 || c22 == '[' || c22 == '|' || c22 == '+' || c22 == '-' || c22 == 'Z')) {
                        z11 = c22 == '|';
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c47 = c12;
                        c83 = c27;
                        c55 = c13;
                        c46 = c14;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c54 = '0';
                        c36 = '0';
                        c56 = '0';
                        c35 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 23;
                        c38 = '0';
                        c37 = '0';
                    } else {
                        c117 = '-';
                    }
                }
                if (c65 == c117 && c68 == c117) {
                    if ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 24 || c23 == '[' || c23 == '|' || c23 == '+' || c23 == '-' || c23 == 'Z')) {
                        z11 = c23 == '|';
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c83 = c27;
                        c55 = c13;
                        c46 = c14;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c36 = '0';
                        c56 = '0';
                        c35 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 24;
                        c37 = '0';
                        c38 = c22;
                        c47 = c12;
                        c54 = '0';
                    } else {
                        c117 = '-';
                        if (c65 == c117) {
                            if (c65 != c117) {
                            }
                        }
                    }
                } else if (c65 == c117 && c68 == c117) {
                    if ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 25 || c24 == '[' || c24 == '|' || c24 == '+' || c24 == '-' || c24 == 'Z')) {
                        z11 = c24 == '|';
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c83 = c27;
                        c46 = c14;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c36 = '0';
                        c35 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 25;
                        c37 = '0';
                        c38 = c22;
                        c47 = c12;
                        c54 = c23;
                        c55 = c13;
                        c56 = '0';
                    } else {
                        c117 = '-';
                        if (c65 != c117) {
                            if (c65 == c117) {
                            }
                            if (c65 == c117) {
                            }
                        }
                    }
                } else {
                    if (c65 != c117 || c68 != c117) {
                        if (c65 == c117 && c68 == c117) {
                            if ((c72 != ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 27 || c26 == '[' || c26 == '|' || c26 == '+' || c26 == '-' || c26 == 'Z')) {
                                z11 = c26 == '|';
                                c44 = c73;
                                c43 = c77;
                                i12 = i14;
                                c83 = c27;
                                c53 = '+';
                                c52 = '-';
                                c51 = 'Z';
                                c41 = c19;
                                c39 = c21;
                                c36 = c25;
                                c45 = c74;
                                c48 = c61;
                                c49 = c11;
                                c42 = c79;
                                c38 = c22;
                                c37 = c24;
                                c47 = c12;
                                c46 = c14;
                                i13 = 27;
                                c35 = '0';
                                c54 = c23;
                                c55 = c13;
                                c56 = '0';
                            } else {
                                c117 = '-';
                            }
                        }
                        if (c65 == c117 && c68 == c117 && ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.')) {
                            if (i11 != 28) {
                                c33 = c28;
                                c34 = c79;
                                if (c33 == '[' || c33 == '|' || c33 == '+' || c33 == '-' || c33 == 'Z') {
                                }
                                c54 = c23;
                                c55 = c13;
                                c56 = c26;
                            } else {
                                c33 = c28;
                                c34 = c79;
                            }
                            z11 = c33 == '|';
                            c44 = c73;
                            c43 = c77;
                            i12 = i14;
                            c83 = c27;
                            c53 = '+';
                            c52 = '-';
                            c51 = 'Z';
                            i13 = 28;
                            c41 = c19;
                            c39 = c21;
                            c36 = c25;
                            c45 = c74;
                            c48 = c61;
                            c49 = c11;
                            c42 = c34;
                            c38 = c22;
                            c37 = c24;
                            c47 = c12;
                            c46 = c14;
                            c35 = '0';
                            c54 = c23;
                            c55 = c13;
                            c56 = c26;
                        } else {
                            c33 = c28;
                            c34 = c79;
                        }
                        if (c65 == '-' && c68 == '-' && ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.')) {
                            if (i11 == 29) {
                                c57 = c29;
                                if (c57 != '[') {
                                    c58 = '|';
                                    c53 = '+';
                                    c52 = '-';
                                    if (c57 == '|' || c57 == '+') {
                                        c51 = 'Z';
                                    } else {
                                        c51 = 'Z';
                                        if (c57 != '-') {
                                        }
                                    }
                                }
                                z11 = c57 == c58;
                                i13 = 29;
                                c41 = c19;
                                c49 = c11;
                                c37 = c24;
                                c46 = c14;
                                c35 = c33;
                                c44 = c73;
                                c43 = c77;
                                i12 = i14;
                                c83 = c27;
                                c39 = c21;
                                c36 = c25;
                                c45 = c74;
                                c48 = c61;
                                c42 = c34;
                                c38 = c22;
                                c47 = c12;
                                c54 = c23;
                                c55 = c13;
                                c56 = c26;
                            } else {
                                c57 = c29;
                            }
                            c53 = '+';
                            c52 = '-';
                            c51 = 'Z';
                            c58 = '|';
                            if (c57 == c58) {
                            }
                            i13 = 29;
                            c41 = c19;
                            c49 = c11;
                            c37 = c24;
                            c46 = c14;
                            c35 = c33;
                            c44 = c73;
                            c43 = c77;
                            i12 = i14;
                            c83 = c27;
                            c39 = c21;
                            c36 = c25;
                            c45 = c74;
                            c48 = c61;
                            c42 = c34;
                            c38 = c22;
                            c47 = c12;
                            c54 = c23;
                            c55 = c13;
                            c56 = c26;
                        }
                        return null;
                    }
                    if ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == ':' && c82 == '.' && (i11 == 26 || c25 == '[' || c25 == '|' || c25 == '+' || c25 == '-' || c25 == 'Z')) {
                        z11 = c25 == '|';
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c83 = c27;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c36 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 26;
                        c38 = c22;
                        c37 = c24;
                        c47 = c12;
                        c46 = c14;
                        c35 = '0';
                        c54 = c23;
                        c55 = c13;
                        c56 = '0';
                    } else {
                        c117 = '-';
                        if (c65 == c117) {
                            if (c72 != ' ') {
                                if (c26 == '|') {
                                }
                                c44 = c73;
                                c43 = c77;
                                i12 = i14;
                                c83 = c27;
                                c53 = '+';
                                c52 = '-';
                                c51 = 'Z';
                                c41 = c19;
                                c39 = c21;
                                c36 = c25;
                                c45 = c74;
                                c48 = c61;
                                c49 = c11;
                                c42 = c79;
                                c38 = c22;
                                c37 = c24;
                                c47 = c12;
                                c46 = c14;
                                i13 = 27;
                                c35 = '0';
                                c54 = c23;
                                c55 = c13;
                                c56 = '0';
                            } else {
                                if (c26 == '|') {
                                }
                                c44 = c73;
                                c43 = c77;
                                i12 = i14;
                                c83 = c27;
                                c53 = '+';
                                c52 = '-';
                                c51 = 'Z';
                                c41 = c19;
                                c39 = c21;
                                c36 = c25;
                                c45 = c74;
                                c48 = c61;
                                c49 = c11;
                                c42 = c79;
                                c38 = c22;
                                c37 = c24;
                                c47 = c12;
                                c46 = c14;
                                i13 = 27;
                                c35 = '0';
                                c54 = c23;
                                c55 = c13;
                                c56 = '0';
                            }
                        }
                        if (c65 == c117) {
                            c33 = c28;
                            c34 = c79;
                            if (c65 == '-') {
                                if (i11 == 29) {
                                }
                                c53 = '+';
                                c52 = '-';
                                c51 = 'Z';
                                c58 = '|';
                                if (c57 == c58) {
                                }
                                i13 = 29;
                                c41 = c19;
                                c49 = c11;
                                c37 = c24;
                                c46 = c14;
                                c35 = c33;
                                c44 = c73;
                                c43 = c77;
                                i12 = i14;
                                c83 = c27;
                                c39 = c21;
                                c36 = c25;
                                c45 = c74;
                                c48 = c61;
                                c42 = c34;
                                c38 = c22;
                                c47 = c12;
                                c54 = c23;
                                c55 = c13;
                                c56 = c26;
                            }
                            return null;
                        }
                    }
                }
            } else if ((c72 == ' ' || c72 == 'T') && c75 == ':' && c78 == 'Z' && c79 == '[' && i11 == 22 && c19 == ']') {
                c44 = c73;
                c45 = c74;
                c43 = c77;
                i12 = i14;
                c48 = c61;
                c47 = c12;
                c55 = c13;
                c46 = c14;
                z11 = true;
                c53 = '+';
                c52 = '-';
                c51 = 'Z';
                i13 = 17;
                c49 = '0';
                c42 = '0';
                c41 = '0';
                c39 = '0';
                c38 = '0';
                c54 = '0';
                c37 = '0';
                c36 = '0';
                c56 = '0';
                c35 = '0';
            } else {
                c117 = '-';
                if (c65 == c117) {
                    if (c72 != ' ') {
                        if (c22 == '|') {
                        }
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c47 = c12;
                        c83 = c27;
                        c55 = c13;
                        c46 = c14;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c54 = '0';
                        c36 = '0';
                        c56 = '0';
                        c35 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 23;
                        c38 = '0';
                        c37 = '0';
                    } else {
                        if (c22 == '|') {
                        }
                        c44 = c73;
                        c45 = c74;
                        c43 = c77;
                        i12 = i14;
                        c47 = c12;
                        c83 = c27;
                        c55 = c13;
                        c46 = c14;
                        c53 = '+';
                        c52 = '-';
                        c51 = 'Z';
                        c54 = '0';
                        c36 = '0';
                        c56 = '0';
                        c35 = '0';
                        c42 = c79;
                        c41 = c19;
                        c39 = c21;
                        c48 = c61;
                        c49 = c11;
                        i13 = 23;
                        c38 = '0';
                        c37 = '0';
                    }
                }
                if (c65 == c117) {
                    if (c65 == c117) {
                    }
                }
            }
        }
        char c118 = (char) bArr[i12 + i13];
        LocalDateTime localDateTimeM11212b = C4272t.m11212b(c48, c47, c55, c46, c15, c16, c17, c18, c44, c45, c76, c43, c42, c49, c83, c41, c39, c38, c54, c37, c36, c56, c35);
        if (z11) {
            c3899o1 = this;
            zoneIdM11211a = TimeZone.getTimeZone(new String(c3899o1.f7930N, c3899o1.f7645c + i13, i11 - i13)).toZoneId();
        } else {
            c3899o1 = this;
            if (c118 == c51) {
                zoneIdM11211a = ZoneOffset.UTC;
            } else {
                zoneIdM11211a = C4272t.m11211a((c118 == c53 || c118 == c52) ? new String(c3899o1.f7930N, c3899o1.f7645c + i13, i11 - i13, StandardCharsets.US_ASCII) : c118 == ' ' ? new String(c3899o1.f7930N, c3899o1.f7645c + i13 + 1, (i11 - i13) - 1, StandardCharsets.US_ASCII) : i13 < i11 ? new String(c3899o1.f7930N, c3899o1.f7645c + i13 + 1, (i11 - i13) - 2, StandardCharsets.US_ASCII) : null, c3899o1.f7643a.f7675l);
            }
        }
        ZonedDateTime zonedDateTimeOfLocal = ZonedDateTime.ofLocal(localDateTimeM11212b, zoneIdM11211a, null);
        c3899o1.f7645c += i11 + 1;
        c3899o1.mo10106g1();
        boolean z12 = c3899o1.f7646d == ',';
        c3899o1.f7647e = z12;
        if (z12) {
            c3899o1.mo10106g1();
        }
        return zonedDateTimeOfLocal;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: B2 */
    public LocalDate mo10029B2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        if ((b15 != 45 || b18 != 45) && (b15 != 47 || b18 != 47)) {
            if ((b13 == 46 && b16 == 46) || (b13 == 45 && b16 == 45)) {
                b16 = b14;
                b13 = b19;
                b14 = b21;
                b19 = b11;
                b21 = b12;
                b11 = b17;
                b12 = b18;
            }
            return null;
        }
        b15 = b17;
        if (b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57) {
            int i12 = ((b11 - 48) * 1000) + ((b12 - 48) * 100) + ((b13 - 48) * 10) + (b14 - 48);
            if (b16 >= 48 && b16 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b16 - 48) * 10) + (b15 - 48);
                if (b19 >= 48 && b19 <= 57 && b21 >= 48 && b21 <= 57) {
                    int i14 = ((b19 - 48) * 10) + (b21 - 48);
                    if (i12 == 0 && i13 == 0 && i14 == 0) {
                        return null;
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
        return null;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: C2 */
    public LocalDate mo10031C2() {
        char c11 = this.f7646d;
        if (c11 != '\"' && c11 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        byte b22 = bArr[i11 + 10];
        if (b15 == 45 && b18 == 45 && b22 == 90 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57 && b13 >= 48 && b13 <= 57 && b14 >= 48 && b14 <= 57) {
            int i12 = ((b11 - 48) * 1000) + ((b12 - 48) * 100) + ((b13 - 48) * 10) + (b14 - 48);
            if (b16 >= 48 && b16 <= 49 && b17 >= 48 && b17 <= 57) {
                int i13 = ((b16 - 48) * 10) + (b17 - 48);
                if (b19 >= 48 && b19 <= 57 && b21 >= 48 && b21 <= 57) {
                    int i14 = ((b19 - 48) * 10) + (b21 - 48);
                    if (i12 == 0 && i13 == 0 && i14 == 0) {
                        return null;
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
    public String mo10033D0() {
        String str = this.f7660r;
        if (str != null) {
            return str;
        }
        int i11 = this.f7935S;
        int i12 = this.f7934R;
        int i13 = i11 - i12;
        if (!this.f7648f) {
            return new String(this.f7930N, i12, i13, this.f7937U ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.f7936T];
        int i14 = 0;
        while (true) {
            byte[] bArr = this.f7930N;
            byte bM10014i0 = bArr[i12];
            if (bM10014i0 < 0) {
                int i15 = bM10014i0 & 255;
                switch (i15 >> 4) {
                    case 12:
                    case 13:
                        byte b11 = bArr[i12 + 1];
                        if ((b11 & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i12);
                        }
                        i15 = ((bM10014i0 & 31) << 6) | (b11 & 63);
                        i12 += 2;
                        cArr[i14] = (char) i15;
                        break;
                    case 14:
                        byte b12 = bArr[i12 + 1];
                        int i16 = i12 + 2;
                        byte b13 = bArr[i16];
                        if ((b12 & 192) != 128 || (b13 & 192) != 128) {
                            break;
                        } else {
                            i15 = ((bM10014i0 & 15) << 12) | ((b12 & 63) << 6) | (b13 & 63);
                            i12 += 3;
                            cArr[i14] = (char) i15;
                            break;
                        }
                        break;
                    default:
                        if ((bM10014i0 >> 3) != -2) {
                            i12++;
                            cArr[i14] = (char) i15;
                            break;
                        } else {
                            byte b14 = bArr[i12 + 1];
                            int i17 = i12 + 3;
                            byte b15 = bArr[i12 + 2];
                            i12 += 4;
                            byte b16 = bArr[i17];
                            int i18 = (((bM10014i0 << 18) ^ (b14 << 12)) ^ (b15 << 6)) ^ (3678080 ^ b16);
                            if ((b14 & 192) != 128 || (b15 & 192) != 128 || (b16 & 192) != 128 || i18 < 65536 || i18 >= 1114112) {
                                break;
                            } else {
                                int i19 = i14 + 1;
                                cArr[i14] = (char) ((i18 >>> 10) + C38219j1.f141063d);
                                cArr[i19] = (char) ((i18 & 1023) + C38219j1.f141064e);
                                i14 = i19;
                                break;
                            }
                        }
                }
            } else {
                if (bM10014i0 == 92) {
                    int i21 = i12 + 1;
                    byte b17 = (char) bArr[i21];
                    if (b17 == 34 || b17 == 92) {
                        i12 = i21;
                        bM10014i0 = b17;
                    } else if (b17 == 117) {
                        byte b18 = bArr[i12 + 2];
                        byte b19 = bArr[i12 + 3];
                        byte b21 = bArr[i12 + 4];
                        i12 += 5;
                        bM10014i0 = JSONReader.m10014i0(b18, b19, b21, bArr[i12]);
                    } else if (b17 != 120) {
                        bM10014i0 = JSONReader.m10011c0(b17);
                        i12 = i21;
                    } else {
                        byte b22 = bArr[i12 + 2];
                        i12 += 3;
                        bM10014i0 = JSONReader.m10012f0(b22, bArr[i12]);
                    }
                } else if (bM10014i0 == 34) {
                    String str2 = new String(cArr);
                    this.f7660r = str2;
                    return str2;
                }
                cArr[i14] = (char) bM10014i0;
                i12++;
            }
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        char c12 = (char) bArr[i11];
        char c13 = (char) bArr[i11 + 1];
        char c14 = (char) bArr[i11 + 2];
        char c15 = (char) bArr[i11 + 3];
        char c16 = (char) bArr[i11 + 4];
        char c17 = (char) bArr[i11 + 5];
        char c18 = (char) bArr[i11 + 6];
        char c19 = (char) bArr[i11 + 7];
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
    public int mo10035E0() {
        byte b11 = this.f7646d;
        if (b11 != 34 && b11 != 39) {
            throw new JSONException("date only support string input");
        }
        int i11 = this.f7645c;
        int i12 = 0;
        while (i11 < this.f7933Q && this.f7930N[i11] != b11) {
            i11++;
            i12++;
        }
        return i12;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: E2 */
    public LocalDate mo10036E2() {
        char c11;
        char c12;
        char c13;
        char c14;
        char c15;
        char c16;
        char c17;
        char c18;
        char c19 = this.f7646d;
        if (c19 != '\"' && c19 != '\'') {
            throw new JSONException("localDate only support string input");
        }
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        if (b15 != 45 || b17 != 45) {
            if (b15 == 45 && b18 == 45) {
                c11 = (char) b11;
                c12 = (char) b12;
                c13 = (char) b13;
                c14 = (char) b14;
                c15 = (char) b16;
                c16 = (char) b17;
                c17 = (char) b19;
                c18 = '0';
            }
            return null;
        }
        c11 = (char) b11;
        c12 = (char) b12;
        c13 = (char) b13;
        c14 = (char) b14;
        c17 = (char) b19;
        c18 = (char) b18;
        c16 = (char) b16;
        c15 = '0';
        if (c11 >= '0' && c11 <= '9' && c12 >= '0' && c12 <= '9' && c13 >= '0' && c13 <= '9' && c14 >= '0' && c14 <= '9') {
            int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
            if (c15 >= '0' && c15 <= '9' && c16 >= '0' && c16 <= '9') {
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c18 >= '0' && c18 <= '9' && c17 >= '0' && c17 <= '9') {
                    try {
                        LocalDate localDateOf = LocalDate.of(i12, i13, ((c18 - '0') * 10) + (c17 - '0'));
                        this.f7645c += 10;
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
    /* renamed from: G2 */
    public LocalDateTime mo10040G2() {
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
        char c26 = this.f7646d;
        if (c26 != '\"' && c26 != '\'') {
            throw new JSONException("date only support string input");
        }
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        byte b22 = bArr[i11 + 10];
        byte b23 = bArr[i11 + 11];
        byte b24 = bArr[i11 + 12];
        byte b25 = bArr[i11 + 13];
        byte b26 = bArr[i11 + 14];
        byte b27 = bArr[i11 + 15];
        if (b15 == 45 && b18 == 45 && ((b22 == 84 || b22 == 32) && b25 == 58)) {
            c11 = (char) b11;
            c12 = (char) b12;
            c13 = (char) b13;
            c14 = (char) b14;
            c15 = (char) b16;
            c16 = (char) b17;
            c19 = (char) b19;
            c17 = (char) b21;
            c21 = (char) b23;
            c22 = (char) b24;
            c23 = (char) b26;
            c24 = (char) b27;
            c18 = '0';
        } else {
            if (b19 == 84 && b27 == 90) {
                c11 = (char) b11;
                char c27 = (char) b12;
                c13 = (char) b13;
                c14 = (char) b14;
                c15 = (char) b15;
                c16 = (char) b16;
                c19 = (char) b17;
                c17 = (char) b18;
                c21 = (char) b21;
                c22 = (char) b22;
                c23 = (char) b23;
                c24 = (char) b24;
                c25 = (char) b26;
                c18 = (char) b25;
                c12 = c27;
                if (c11 >= '0' || c11 > '9' || c12 < '0' || c12 > '9' || c13 < '0' || c13 > '9' || c14 < '0' || c14 > '9') {
                    return null;
                }
                int i12 = ((c11 - '0') * 1000) + ((c12 - '0') * 100) + ((c13 - '0') * 10) + (c14 - '0');
                if (c15 < '0' || c15 > '9' || c16 < '0' || c16 > '9') {
                    return null;
                }
                int i13 = ((c15 - '0') * 10) + (c16 - '0');
                if (c19 < '0' || c19 > '9' || c17 < '0' || c17 > '9') {
                    return null;
                }
                int i14 = ((c19 - '0') * 10) + (c17 - '0');
                if (c21 < '0' || c21 > '9' || c22 < '0' || c22 > '9') {
                    return null;
                }
                int i15 = ((c21 - '0') * 10) + (c22 - '0');
                if (c23 < '0' || c23 > '9' || c24 < '0' || c24 > '9') {
                    return null;
                }
                int i16 = ((c23 - '0') * 10) + (c24 - '0');
                if (c18 < '0' || c18 > '9' || c25 < '0' || c25 > '9') {
                    return null;
                }
                LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c18 - '0') * 10) + (c25 - '0'));
                this.f7645c += 17;
                mo10106g1();
                boolean z11 = this.f7646d == ',';
                this.f7647e = z11;
                if (z11) {
                    mo10106g1();
                }
                return localDateTimeOf;
            }
            if (b15 == -27 && b16 == -71 && b17 == -76 && b19 == -26 && b21 == -100 && b22 == -120 && b25 == -26 && b26 == -105 && b27 == -91) {
                c11 = (char) b11;
                c12 = (char) b12;
                c13 = (char) b13;
                c14 = (char) b14;
                c16 = (char) b18;
                c19 = (char) b23;
                c17 = (char) b24;
                c18 = '0';
                c15 = '0';
            } else {
                if (b15 != -27 || b16 != -71 || b17 != -76 || b21 != -26 || b22 != -100 || b23 != -120 || b25 != -26 || b26 != -105 || b27 != -91) {
                    return null;
                }
                c11 = (char) b11;
                c12 = (char) b12;
                c13 = (char) b13;
                c14 = (char) b14;
                c15 = (char) b18;
                c16 = (char) b19;
                c17 = (char) b24;
                c18 = '0';
                c19 = '0';
            }
            c21 = '0';
            c22 = '0';
            c23 = '0';
            c24 = '0';
        }
        c25 = '0';
        if (c11 >= '0') {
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
    public LocalDateTime mo10042H2() {
        byte b11;
        byte b12;
        byte b13;
        byte b14;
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
        char c33 = this.f7646d;
        if (c33 != '\"' && c33 != '\'') {
            throw new JSONException("date only support string input");
        }
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b15 = bArr[i11];
        byte b16 = bArr[i11 + 1];
        byte b17 = bArr[i11 + 2];
        byte b18 = bArr[i11 + 3];
        byte b19 = bArr[i11 + 4];
        byte b21 = bArr[i11 + 5];
        byte b22 = bArr[i11 + 6];
        byte b23 = bArr[i11 + 7];
        byte b24 = bArr[i11 + 8];
        byte b25 = bArr[i11 + 9];
        byte b26 = bArr[i11 + 10];
        byte b27 = bArr[i11 + 11];
        byte b28 = bArr[i11 + 12];
        byte b29 = bArr[i11 + 13];
        byte b31 = bArr[i11 + 14];
        byte b32 = bArr[i11 + 15];
        byte b33 = bArr[i11 + 16];
        if (b19 != 45 || b23 != 45 || ((b26 != 84 && b26 != 32) || b29 != 58 || b33 != 90)) {
            if (b19 == 45 && b22 == 45) {
                if (b24 != 32 && b24 != 84) {
                    b14 = b29;
                    b11 = b24;
                    b12 = b31;
                    b13 = b32;
                    if (b19 == -27) {
                    }
                    return null;
                }
                if (b27 == 58) {
                    b11 = b24;
                    b12 = b31;
                    if (b12 == 58) {
                        char c34 = (char) b15;
                        c25 = (char) b16;
                        c26 = (char) b17;
                        c27 = (char) b18;
                        char c35 = (char) b21;
                        char c36 = (char) b23;
                        char c37 = (char) b25;
                        char c38 = (char) b26;
                        char c39 = (char) b29;
                        char c41 = (char) b32;
                        c28 = (char) b33;
                        c11 = c34;
                        c29 = c41;
                        c22 = (char) b28;
                        c23 = c39;
                        c24 = '0';
                        c19 = c37;
                        c21 = c38;
                        c17 = '0';
                        c18 = c36;
                        c31 = c35;
                        c32 = '0';
                    }
                }
                b13 = b32;
                b14 = b29;
                if (b19 == -27) {
                }
                return null;
            }
            b11 = b24;
            b12 = b31;
            b13 = b32;
            b14 = b29;
            if (b19 == -27 || b21 != -71 || b22 != -76 || b25 != -26 || b26 != -100 || b27 != -120 || b12 != -26 || b13 != -105 || b33 != -91) {
                return null;
            }
            c11 = (char) b15;
            c12 = (char) b16;
            c13 = (char) b17;
            c14 = (char) b18;
            c15 = (char) b23;
            c16 = (char) b11;
            c17 = (char) b28;
            c18 = (char) b14;
            c19 = '0';
            c21 = '0';
            c22 = '0';
            c23 = '0';
            c24 = '0';
            if (c11 >= c24 || c11 > '9' || c25 < c24 || c25 > '9' || c26 < c24 || c26 > '9' || c27 < c24 || c27 > '9') {
                return null;
            }
            int i12 = ((c11 - c24) * 1000) + ((c25 - c24) * 100) + ((c26 - c24) * 10) + (c27 - c24);
            if (c32 < c24 || c32 > '9' || c31 < c24 || c31 > '9') {
                return null;
            }
            int i13 = ((c32 - c24) * 10) + (c31 - c24);
            if (c17 < c24 || c17 > '9' || c18 < c24 || c18 > '9') {
                return null;
            }
            int i14 = ((c17 - c24) * 10) + (c18 - c24);
            if (c19 < c24 || c19 > '9' || c21 < c24 || c21 > '9') {
                return null;
            }
            int i15 = ((c19 - c24) * 10) + (c21 - c24);
            if (c22 < c24 || c22 > '9' || c23 < c24 || c23 > '9') {
                return null;
            }
            int i16 = ((c22 - c24) * 10) + (c23 - c24);
            if (c29 < c24 || c29 > '9' || c28 < c24 || c28 > '9') {
                return null;
            }
            LocalDateTime localDateTimeOf = LocalDateTime.of(i12, i13, i14, i15, i16, ((c29 - c24) * 10) + (c28 - c24));
            this.f7645c += 18;
            mo10106g1();
            boolean z11 = this.f7646d == ',';
            this.f7647e = z11;
            if (z11) {
                mo10106g1();
            }
            return localDateTimeOf;
        }
        c11 = (char) b15;
        c12 = (char) b16;
        c13 = (char) b17;
        c14 = (char) b18;
        c15 = (char) b21;
        c16 = (char) b22;
        char c42 = (char) b24;
        char c43 = (char) b25;
        char c44 = (char) b27;
        c22 = (char) b31;
        c23 = (char) b32;
        c24 = '0';
        c19 = c44;
        c21 = (char) b28;
        c17 = c42;
        c18 = c43;
        c32 = c15;
        c31 = c16;
        c26 = c13;
        c27 = c14;
        c29 = '0';
        c25 = c12;
        c28 = '0';
        if (c11 >= c24) {
        }
        return null;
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        char c16 = (char) bArr[i11];
        char c17 = (char) bArr[i11 + 1];
        char c18 = (char) bArr[i11 + 2];
        char c19 = (char) bArr[i11 + 3];
        char c21 = (char) bArr[i11 + 4];
        char c22 = (char) bArr[i11 + 5];
        char c23 = (char) bArr[i11 + 6];
        char c24 = (char) bArr[i11 + 7];
        char c25 = (char) bArr[i11 + 8];
        char c26 = (char) bArr[i11 + 9];
        char c27 = (char) bArr[i11 + 10];
        char c28 = (char) bArr[i11 + 11];
        char c29 = (char) bArr[i11 + 12];
        char c31 = (char) bArr[i11 + 13];
        char c32 = (char) bArr[i11 + 14];
        char c33 = (char) bArr[i11 + 15];
        char c34 = (char) bArr[i11 + 16];
        char c35 = (char) bArr[i11 + 17];
        if (c21 == '-' && c23 == '-' && ((c26 == ' ' || c26 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c11 = c28;
            c26 = c25;
            c33 = c32;
            c23 = c22;
            c14 = '0';
            c12 = '0';
        } else if (c21 == '-' && c24 == '-' && ((c26 == ' ' || c26 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c11 = c28;
            c26 = c25;
            c33 = c32;
            c12 = c22;
            c14 = '0';
            c24 = '0';
        } else if (c21 == '-' && c24 == '-' && ((c27 == ' ' || c27 == 'T') && c29 == ':' && c33 == ':')) {
            c13 = c34;
            c11 = c28;
            c24 = c25;
            c33 = c32;
            c12 = c22;
            c14 = '0';
            c27 = '0';
        } else {
            if (c21 == '-' && c24 == '-' && ((c27 == ' ' || c27 == 'T') && c31 == ':' && c33 == ':')) {
                c13 = c34;
                c11 = c29;
                c27 = c28;
                c24 = c25;
                c33 = c32;
                c12 = c22;
                c31 = '0';
            } else {
                if (c21 != '-' || c24 != '-' || ((c27 != ' ' && c27 != 'T') || c31 != ':' || c34 != ':')) {
                    return null;
                }
                c11 = c29;
                c27 = c28;
                c24 = c25;
                c31 = c32;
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
        byte[] bArr = this.f7930N;
        int i14 = this.f7645c;
        byte b11 = bArr[i14];
        byte b12 = bArr[i14 + 1];
        byte b13 = bArr[i14 + 2];
        byte b14 = bArr[i14 + 3];
        byte b15 = bArr[i14 + 4];
        byte b16 = bArr[i14 + 5];
        byte b17 = bArr[i14 + 6];
        byte b18 = bArr[i14 + 7];
        byte b19 = bArr[i14 + 8];
        byte b21 = bArr[i14 + 9];
        byte b22 = bArr[i14 + 10];
        byte b23 = bArr[i14 + 11];
        byte b24 = bArr[i14 + 12];
        byte b25 = bArr[i14 + 13];
        byte b26 = bArr[i14 + 14];
        byte b27 = bArr[i14 + 15];
        byte b28 = bArr[i14 + 16];
        byte b29 = bArr[i14 + 17];
        byte b31 = bArr[i14 + 18];
        if (!((b15 == 45 && b18 == 45 && ((b22 == 32 || b22 == 84) && b25 == 58 && b28 == 58)) || (b15 == 47 && b18 == 47 && ((b22 == 32 || b22 == 84) && b25 == 58 && b28 == 58))) || b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57 || b13 < 48 || b13 > 57 || b14 < 48 || b14 > 57) {
            return null;
        }
        int i15 = ((b11 - 48) * 1000) + ((b12 - 48) * 100) + ((b13 - 48) * 10) + (b14 - 48);
        if (b16 < 48 || b16 > 57 || b17 < 48 || b17 > 57) {
            return null;
        }
        int i16 = ((b16 - 48) * 10) + (b17 - 48);
        if (b19 < 48 || b19 > 57 || b21 < 48 || b21 > 57) {
            return null;
        }
        int i17 = ((b19 - 48) * 10) + (b21 - 48);
        if (b23 < 48 || b23 > 57 || b24 < 48 || b24 > 57) {
            return null;
        }
        int i18 = ((b23 - 48) * 10) + (b24 - 48);
        if (b26 < 48 || b26 > 57 || b27 < 48 || b27 > 57) {
            return null;
        }
        int i19 = ((b26 - 48) * 10) + (b27 - 48);
        if (b29 < 48 || b29 > 57 || b31 < 48 || b31 > 57) {
            return null;
        }
        int i21 = ((b29 - 48) * 10) + (b31 - 48);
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
        char c25;
        char c26;
        char c27;
        if (this.f7646d != '\"') {
            throw new JSONException("date only support string input");
        }
        if (i11 < 21 || i11 > 29) {
            throw new JSONException("illeal localdatetime string : " + mo10101e3());
        }
        byte[] bArr = this.f7930N;
        int i12 = this.f7645c;
        char c28 = (char) bArr[i12];
        char c29 = (char) bArr[i12 + 1];
        char c31 = (char) bArr[i12 + 2];
        char c32 = (char) bArr[i12 + 3];
        char c33 = (char) bArr[i12 + 4];
        char c34 = (char) bArr[i12 + 5];
        char c35 = (char) bArr[i12 + 6];
        char c36 = (char) bArr[i12 + 7];
        char c37 = (char) bArr[i12 + 8];
        char c38 = (char) bArr[i12 + 9];
        char c39 = (char) bArr[i12 + 10];
        char c41 = (char) bArr[i12 + 11];
        char c42 = (char) bArr[i12 + 12];
        char c43 = (char) bArr[i12 + 13];
        char c44 = (char) bArr[i12 + 14];
        char c45 = (char) bArr[i12 + 15];
        char c46 = (char) bArr[i12 + 16];
        char c47 = (char) bArr[i12 + 17];
        char c48 = (char) bArr[i12 + 18];
        char c49 = (char) bArr[i12 + 19];
        char c51 = '0';
        switch (i11) {
            case 21:
                c11 = (char) bArr[i12 + 20];
                c12 = c37;
                c13 = c38;
                c14 = c42;
                c15 = c41;
                c16 = c47;
                c17 = c48;
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                break;
            case 22:
                char c52 = (char) bArr[i12 + 20];
                c51 = (char) bArr[i12 + 21];
                c12 = c37;
                c13 = c38;
                c14 = c42;
                c15 = c41;
                c16 = c47;
                c17 = c48;
                c11 = c52;
                c18 = '0';
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                break;
            case 23:
                char c53 = (char) bArr[i12 + 20];
                char c54 = (char) bArr[i12 + 21];
                c18 = (char) bArr[i12 + 22];
                c12 = c37;
                c13 = c38;
                c14 = c42;
                c15 = c41;
                c16 = c47;
                c17 = c48;
                c11 = c53;
                c51 = c54;
                c19 = '0';
                c21 = '0';
                c22 = '0';
                c23 = '0';
                c24 = '0';
                c25 = '0';
                break;
            case 24:
                c26 = (char) bArr[i12 + 20];
                c12 = c37;
                c13 = c38;
                c14 = c42;
                c15 = c41;
                c16 = c47;
                c17 = c48;
                c51 = (char) bArr[i12 + 21];
                c18 = (char) bArr[i12 + 22];
                c21 = '0';
                c22 = '0';
                c24 = '0';
                c25 = '0';
                c19 = (char) bArr[i12 + 23];
                c11 = c26;
                c23 = '0';
                break;
            case 25:
                c26 = (char) bArr[i12 + 20];
                char c55 = (char) bArr[i12 + 21];
                c14 = c42;
                c16 = c47;
                c51 = c55;
                c18 = (char) bArr[i12 + 22];
                c19 = (char) bArr[i12 + 23];
                c22 = '0';
                c24 = '0';
                c25 = '0';
                c12 = c37;
                c13 = c38;
                c15 = c41;
                c17 = c48;
                c21 = (char) bArr[i12 + 24];
                c11 = c26;
                c23 = '0';
                break;
            case 26:
                char c56 = (char) bArr[i12 + 20];
                char c57 = (char) bArr[i12 + 21];
                char c58 = (char) bArr[i12 + 22];
                char c59 = (char) bArr[i12 + 23];
                c27 = (char) bArr[i12 + 24];
                c22 = (char) bArr[i12 + 25];
                c14 = c42;
                c16 = c47;
                c11 = c56;
                c51 = c57;
                c18 = c58;
                c19 = c59;
                c23 = '0';
                c24 = '0';
                c25 = '0';
                c12 = c37;
                c13 = c38;
                c15 = c41;
                c17 = c48;
                c21 = c27;
                break;
            case 27:
                char c61 = (char) bArr[i12 + 20];
                char c62 = (char) bArr[i12 + 21];
                char c63 = (char) bArr[i12 + 22];
                char c64 = (char) bArr[i12 + 23];
                c27 = (char) bArr[i12 + 24];
                char c65 = (char) bArr[i12 + 25];
                c23 = (char) bArr[i12 + 26];
                c11 = c61;
                c14 = c42;
                c16 = c47;
                c51 = c62;
                c18 = c63;
                c19 = c64;
                c22 = c65;
                c24 = '0';
                c25 = '0';
                c12 = c37;
                c13 = c38;
                c15 = c41;
                c17 = c48;
                c21 = c27;
                break;
            case 28:
                char c66 = (char) bArr[i12 + 20];
                char c67 = (char) bArr[i12 + 21];
                char c68 = (char) bArr[i12 + 22];
                char c69 = (char) bArr[i12 + 23];
                char c71 = (char) bArr[i12 + 24];
                char c72 = (char) bArr[i12 + 25];
                char c73 = (char) bArr[i12 + 26];
                c14 = c42;
                c16 = c47;
                c51 = c67;
                c18 = c68;
                c19 = c69;
                c22 = c72;
                c25 = '0';
                c24 = (char) bArr[i12 + 27];
                c12 = c37;
                c13 = c38;
                c15 = c41;
                c17 = c48;
                c11 = c66;
                c21 = c71;
                c23 = c73;
                break;
            default:
                char c74 = (char) bArr[i12 + 20];
                char c75 = (char) bArr[i12 + 21];
                char c76 = (char) bArr[i12 + 22];
                char c77 = (char) bArr[i12 + 23];
                char c78 = (char) bArr[i12 + 24];
                char c79 = (char) bArr[i12 + 25];
                char c81 = (char) bArr[i12 + 26];
                char c82 = (char) bArr[i12 + 27];
                c25 = (char) bArr[i12 + 28];
                c11 = c74;
                c14 = c42;
                c16 = c47;
                c19 = c77;
                c12 = c37;
                c13 = c38;
                c15 = c41;
                c17 = c48;
                c21 = c78;
                c51 = c75;
                c18 = c76;
                c22 = c79;
                c23 = c81;
                c24 = c82;
                break;
        }
        char c83 = c11;
        if (c33 != '-' || c36 != '-' || ((c39 != ' ' && c39 != 'T') || c43 != ':' || c46 != ':' || c49 != '.')) {
            return null;
        }
        LocalDateTime localDateTimeM11212b = C4272t.m11212b(c28, c29, c31, c32, c34, c35, c12, c13, c15, c14, c44, c45, c16, c17, c83, c51, c18, c19, c21, c22, c23, c24, c25);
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        if (b13 == 58 && b16 == 58 && b19 == 46 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i12 = ((b11 - 48) * 10) + (b12 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i14 = ((b17 - 48) * 10) + (b18 - 48);
                    if (b21 >= 48 && b21 <= 57) {
                        int i15 = (b21 - 48) * 100000000;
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        byte b22 = bArr[i11 + 10];
        if (b13 == 58 && b16 == 58 && b19 == 46 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i12 = ((b11 - 48) * 10) + (b12 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i14 = ((b17 - 48) * 10) + (b18 - 48);
                    if (b21 >= 48 && b21 <= 57 && b22 >= 48 && b22 <= 57) {
                        int i15 = (((b21 - 48) * 100) + ((b22 - 48) * 10)) * 1000000;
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        byte b22 = bArr[i11 + 10];
        byte b23 = bArr[i11 + 11];
        if (b13 == 58 && b16 == 58 && b19 == 46 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i12 = ((b11 - 48) * 10) + (b12 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i14 = ((b17 - 48) * 10) + (b18 - 48);
                    if (b21 >= 48 && b21 <= 57 && b22 >= 48 && b22 <= 57 && b23 >= 48 && b23 <= 57) {
                        int i15 = (((b21 - 48) * 100) + ((b22 - 48) * 10) + (b23 - 48)) * 1000000;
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        byte b19 = bArr[i11 + 8];
        byte b21 = bArr[i11 + 9];
        byte b22 = bArr[i11 + 10];
        byte b23 = bArr[i11 + 11];
        byte b24 = bArr[i11 + 12];
        byte b25 = bArr[i11 + 13];
        byte b26 = bArr[i11 + 14];
        byte b27 = bArr[i11 + 15];
        byte b28 = bArr[i11 + 16];
        byte b29 = bArr[i11 + 17];
        if (b13 != 58 || b16 != 58 || b19 != 46) {
            return null;
        }
        if (b11 < 48 || b11 > 57 || b12 < 48 || b12 > 57) {
            return null;
        }
        int i12 = ((b11 - 48) * 10) + (b12 - 48);
        if (b14 < 48 || b14 > 57 || b15 < 48 || b15 > 57) {
            return null;
        }
        int i13 = ((b14 - 48) * 10) + (b15 - 48);
        if (b17 < 48 || b17 > 57 || b18 < 48 || b18 > 57) {
            return null;
        }
        int i14 = ((b17 - 48) * 10) + (b18 - 48);
        if (b21 < 48 || b21 > 57 || b22 < 48 || b22 > 57 || b23 < 48 || b23 > 57 || b24 < 48 || b24 > 57 || b25 < 48 || b25 > 57 || b26 < 48 || b26 > 57 || b27 < 48 || b27 > 57 || b28 < 48 || b28 > 57 || b29 < 48 || b29 > 57) {
            return null;
        }
        int i15 = ((b21 - 48) * 100000000) + ((b22 - 48) * ExceptionCode.CRASH_EXCEPTION) + ((b23 - 48) * 1000000) + ((b24 - 48) * 100000) + ((b25 - 48) * 10000) + ((b26 - 48) * 1000) + ((b27 - 48) * 100) + ((b28 - 48) * 10) + (b29 - 48);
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        if (b13 == 58 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i12 = ((b11 - 48) * 10) + (b12 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        byte b11 = bArr[i11];
        byte b12 = bArr[i11 + 1];
        byte b13 = bArr[i11 + 2];
        byte b14 = bArr[i11 + 3];
        byte b15 = bArr[i11 + 4];
        byte b16 = bArr[i11 + 5];
        byte b17 = bArr[i11 + 6];
        byte b18 = bArr[i11 + 7];
        if (b13 == 58 && b16 == 58 && b11 >= 48 && b11 <= 57 && b12 >= 48 && b12 <= 57) {
            int i12 = ((b11 - 48) * 10) + (b12 - 48);
            if (b14 >= 48 && b14 <= 57 && b15 >= 48 && b15 <= 57) {
                int i13 = ((b14 - 48) * 10) + (b15 - 48);
                if (b17 >= 48 && b17 <= 57 && b18 >= 48 && b18 <= 57) {
                    int i14 = ((b17 - 48) * 10) + (b18 - 48);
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
        byte b11 = this.f7646d;
        if (b11 != 34 && b11 != 39) {
            throw new JSONException("date only support string input");
        }
        int i14 = this.f7645c;
        if (i14 + 18 >= this.f7933Q) {
            this.f7650h = true;
            return 0L;
        }
        byte[] bArr = this.f7930N;
        byte b12 = bArr[i14];
        byte b13 = bArr[i14 + 1];
        byte b14 = bArr[i14 + 2];
        byte b15 = bArr[i14 + 3];
        byte b16 = bArr[i14 + 4];
        byte b17 = bArr[i14 + 5];
        byte b18 = bArr[i14 + 6];
        byte b19 = bArr[i14 + 7];
        byte b21 = bArr[i14 + 8];
        byte b22 = bArr[i14 + 9];
        byte b23 = bArr[i14 + 10];
        byte b24 = bArr[i14 + 11];
        byte b25 = bArr[i14 + 12];
        byte b26 = bArr[i14 + 13];
        byte b27 = bArr[i14 + 14];
        byte b28 = bArr[i14 + 15];
        byte b29 = bArr[i14 + 16];
        byte b31 = bArr[i14 + 17];
        byte b32 = bArr[i14 + 18];
        if ((b16 != 45 || b19 != 45 || ((b23 != 32 && b23 != 84) || b26 != 58 || b29 != 58)) && (b16 != 47 || b19 != 47 || ((b23 != 32 && b23 != 84) || b26 != 58 || b29 != 58))) {
            this.f7650h = true;
            return 0L;
        }
        if (b12 < 48 || b12 > 57 || b13 < 48 || b13 > 57 || b14 < 48 || b14 > 57 || b15 < 48 || b15 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i15 = ((b12 - 48) * 1000) + ((b13 - 48) * 100) + ((b14 - 48) * 10) + (b15 - 48);
        if (b17 < 48 || b17 > 57 || b18 < 48 || b18 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i16 = ((b17 - 48) * 10) + (b18 - 48);
        if (b21 < 48 || b21 > 57 || b22 < 48 || b22 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i17 = ((b21 - 48) * 10) + (b22 - 48);
        if (b24 < 48 || b24 > 57 || b25 < 48 || b25 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i18 = ((b24 - 48) * 10) + (b25 - 48);
        if (b27 < 48 || b27 > 57 || b28 < 48 || b28 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i19 = ((b27 - 48) * 10) + (b28 - 48);
        if (b31 < 48 || b31 > 57 || b32 < 48 || b32 > 57) {
            this.f7650h = true;
            return 0L;
        }
        int i21 = ((b31 - 48) * 10) + (b32 - 48);
        if (i15 == 0 && i16 == 0 && i17 == 0) {
            i11 = 1970;
            i12 = 1;
            i13 = 1;
        } else {
            i11 = i15;
            i12 = i16;
            i13 = i17;
        }
        if (bArr[i14 + 19] != b11) {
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
        byte[] bArr = this.f7930N;
        int i11 = this.f7645c;
        if (bArr[i11] != 117 || bArr[i11 + 1] != 108 || bArr[i11 + 2] != 108) {
            throw new JSONException("json syntax error, not match null" + this.f7645c);
        }
        if (i11 + 3 == this.f7933Q) {
            this.f7646d = (char) 26;
        } else {
            this.f7646d = (char) bArr[i11 + 3];
        }
        this.f7645c = i11 + 4;
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c;
            if (i12 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr2 = this.f7930N;
                this.f7645c = i12 + 1;
                this.f7646d = (char) bArr2[i12];
            }
        }
        boolean z11 = c11 == ',';
        this.f7647e = z11;
        if (!z11) {
            return;
        }
        int i13 = this.f7645c;
        if (i13 >= this.f7933Q) {
            this.f7646d = (char) 26;
        } else {
            byte[] bArr3 = this.f7930N;
            this.f7645c = i13 + 1;
            this.f7646d = (char) bArr3[i13];
        }
        while (true) {
            char c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                return;
            }
            int i14 = this.f7645c;
            if (i14 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr4 = this.f7930N;
                this.f7645c = i14 + 1;
                this.f7646d = (char) bArr4[i14];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: V0 */
    public boolean mo10070V0() {
        int i11;
        return this.f7646d == 'n' && (i11 = this.f7645c) < this.f7933Q && this.f7930N[i11] == 117;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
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
        int i14 = this.f7933Q;
        if (i13 < i14) {
            byte[] bArr = this.f7930N;
            if (bArr[i12] != 117 || bArr[i12 + 1] != 108 || bArr[i12 + 2] != 108) {
                if (i12 + 1 < i14) {
                    byte[] bArr2 = this.f7930N;
                    if (bArr2[i12] == 101 && bArr2[i12 + 1] == 119) {
                        if (i12 + 3 == i14) {
                            this.f7646d = (char) 26;
                        } else {
                            this.f7646d = (char) bArr2[i12 + 2];
                        }
                        this.f7645c = i12 + 3;
                        while (true) {
                            c11 = this.f7646d;
                            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                                break;
                            }
                            int i15 = this.f7645c;
                            if (i15 >= this.f7933Q) {
                                this.f7646d = (char) 26;
                            } else {
                                byte[] bArr3 = this.f7930N;
                                this.f7645c = i15 + 1;
                                this.f7646d = (char) bArr3[i15];
                            }
                        }
                        int i16 = this.f7645c;
                        int i17 = i16 + 4;
                        int i18 = this.f7933Q;
                        if (i17 < i18 && c11 == 'D') {
                            byte[] bArr4 = this.f7930N;
                            if (bArr4[i16] == 97 && bArr4[i16 + 1] == 116 && bArr4[i16 + 2] == 101) {
                                if (i16 + 3 == i18) {
                                    this.f7646d = (char) 26;
                                } else {
                                    this.f7646d = (char) bArr4[i16 + 3];
                                }
                                this.f7645c = i16 + 4;
                                while (true) {
                                    c12 = this.f7646d;
                                    if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                                        break;
                                    }
                                    int i19 = this.f7645c;
                                    if (i19 >= this.f7933Q) {
                                        this.f7646d = (char) 26;
                                    } else {
                                        byte[] bArr5 = this.f7930N;
                                        this.f7645c = i19 + 1;
                                        this.f7646d = (char) bArr5[i19];
                                    }
                                }
                                if (c12 != '(' || (i11 = this.f7645c) >= this.f7933Q) {
                                    throw new JSONException("json syntax error, not match new Date" + this.f7645c);
                                }
                                byte[] bArr6 = this.f7930N;
                                this.f7645c = i11 + 1;
                                this.f7646d = (char) bArr6[i11];
                                while (true) {
                                    char c15 = this.f7646d;
                                    if (c15 > ' ' || ((1 << c15) & JSONReader.f7637M) == 0) {
                                        break;
                                    }
                                    int i21 = this.f7645c;
                                    if (i21 >= this.f7933Q) {
                                        this.f7646d = (char) 26;
                                    } else {
                                        byte[] bArr7 = this.f7930N;
                                        this.f7645c = i21 + 1;
                                        this.f7646d = (char) bArr7[i21];
                                    }
                                }
                                long jMo10172z2 = mo10172z2();
                                if (this.f7646d != ')') {
                                    throw new JSONException("json syntax error, not match new Date" + this.f7645c);
                                }
                                int i22 = this.f7645c;
                                if (i22 >= this.f7933Q) {
                                    this.f7646d = (char) 26;
                                } else {
                                    byte[] bArr8 = this.f7930N;
                                    this.f7645c = i22 + 1;
                                    this.f7646d = (char) bArr8[i22];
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
                this.f7646d = (char) bArr[i12 + 3];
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
            if (i23 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr9 = this.f7930N;
                this.f7645c = i23 + 1;
                this.f7646d = (char) bArr9[i23];
            }
        }
        boolean z11 = c13 == ',';
        this.f7647e = z11;
        if (z11) {
            int i24 = this.f7645c;
            if (i24 == this.f7933Q) {
                c14 = 26;
            } else {
                byte[] bArr10 = this.f7930N;
                this.f7645c = i24 + 1;
                c14 = (char) bArr10[i24];
            }
            this.f7646d = c14;
            while (true) {
                char c16 = this.f7646d;
                if (c16 > ' ' || ((1 << c16) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i25 = this.f7645c;
                if (i25 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr11 = this.f7930N;
                    this.f7645c = i25 + 1;
                    this.f7646d = (char) bArr11[i25];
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
    
        r19.f7654l = (short) r6;
        r19.f7653k = 2;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: X2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void mo10078X2(InterfaceC3996ga interfaceC3996ga, boolean z11) {
        char c11;
        boolean z12;
        char c12;
        int i11;
        byte b11;
        this.f7650h = false;
        this.f7651i = false;
        this.f7656n = 0;
        this.f7657o = 0;
        this.f7658p = 0;
        this.f7659q = 0;
        this.f7652j = false;
        this.f7654l = (short) 0;
        this.f7655m = (byte) 0;
        char c13 = this.f7646d;
        if (c13 == '\"' || c13 == '\'') {
            byte[] bArr = this.f7930N;
            int i12 = this.f7645c;
            this.f7645c = i12 + 1;
            this.f7646d = (char) bArr[i12];
        } else {
            c13 = 0;
        }
        int i13 = this.f7645c;
        if (this.f7646d == '-') {
            this.f7652j = true;
            byte[] bArr2 = this.f7930N;
            this.f7645c = i13 + 1;
            this.f7646d = (char) bArr2[i13];
        }
        this.f7653k = (byte) 1;
        boolean z13 = false;
        while (true) {
            c11 = this.f7646d;
            if (c11 < '0' || c11 > '9') {
                break;
            }
            if (!z13) {
                int i14 = this.f7659q;
                int i15 = (i14 * 10) + (c11 - '0');
                if (i15 < i14) {
                    z13 = true;
                } else {
                    this.f7659q = i15;
                }
            }
            byte[] bArr3 = this.f7930N;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = (char) bArr3[i16];
        }
        if (c11 == '.') {
            this.f7653k = (byte) 2;
            byte[] bArr4 = this.f7930N;
            int i17 = this.f7645c;
            this.f7645c = i17 + 1;
            this.f7646d = (char) bArr4[i17];
            while (true) {
                char c14 = this.f7646d;
                if (c14 < '0' || c14 > '9') {
                    break;
                }
                if (!z13) {
                    int i18 = this.f7659q;
                    int i19 = (i18 * 10) + (c14 - '0');
                    if (i19 < i18) {
                        z13 = true;
                    } else {
                        this.f7659q = i19;
                    }
                }
                this.f7655m = (byte) (this.f7655m + 1);
                byte[] bArr5 = this.f7930N;
                int i21 = this.f7645c;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr5[i21];
            }
        }
        if (z13) {
            m10159v(this.f7930N, this.f7652j ? i13 : i13 - 1, this.f7645c - 1);
        }
        char c15 = this.f7646d;
        if (c15 == 'e' || c15 == 'E') {
            byte[] bArr6 = this.f7930N;
            int i22 = this.f7645c;
            int i23 = i22 + 1;
            this.f7645c = i23;
            char c16 = (char) bArr6[i22];
            this.f7646d = c16;
            if (c16 == '-') {
                this.f7645c = i22 + 2;
                this.f7646d = (char) bArr6[i23];
                z12 = true;
            } else {
                if (c16 == '+') {
                    this.f7645c = i22 + 2;
                    this.f7646d = (char) bArr6[i23];
                }
                z12 = false;
            }
            int i24 = 0;
            while (true) {
                char c17 = this.f7646d;
                if (c17 < '0' || c17 > '9') {
                    break;
                }
                i24 = (i24 * 10) + (c17 - '0');
                if (i24 > 1023) {
                    throw new JSONException("too large exp value : " + i24);
                }
                byte[] bArr7 = this.f7930N;
                int i25 = this.f7645c;
                this.f7645c = i25 + 1;
                this.f7646d = (char) bArr7[i25];
            }
        }
        int i26 = this.f7645c;
        int i27 = i26 - i13;
        if (i26 == i13) {
            char c18 = this.f7646d;
            if (c18 == 'n') {
                byte[] bArr8 = this.f7930N;
                int i28 = i26 + 1;
                this.f7645c = i28;
                if (bArr8[i26] == 117) {
                    int i29 = i26 + 2;
                    this.f7645c = i29;
                    if (bArr8[i28] == 108) {
                        int i31 = i26 + 3;
                        this.f7645c = i31;
                        if (bArr8[i29] == 108) {
                            this.f7650h = true;
                            this.f7653k = (byte) 5;
                            this.f7645c = i26 + 4;
                            this.f7646d = (char) bArr8[i31];
                        }
                    }
                }
            } else if (c18 == 't') {
                byte[] bArr9 = this.f7930N;
                int i32 = i26 + 1;
                this.f7645c = i32;
                if (bArr9[i26] == 114) {
                    int i33 = i26 + 2;
                    this.f7645c = i33;
                    if (bArr9[i32] == 117) {
                        int i34 = i26 + 3;
                        this.f7645c = i34;
                        if (bArr9[i33] == 101) {
                            this.f7651i = true;
                            this.f7653k = (byte) 4;
                            this.f7645c = i26 + 4;
                            this.f7646d = (char) bArr9[i34];
                        }
                    }
                }
            } else if (c18 == 'f') {
                byte[] bArr10 = this.f7930N;
                int i35 = i26 + 1;
                this.f7645c = i35;
                if (bArr10[i26] == 97) {
                    int i36 = i26 + 2;
                    this.f7645c = i36;
                    if (bArr10[i35] == 108) {
                        int i37 = i26 + 3;
                        this.f7645c = i37;
                        if (bArr10[i36] == 115) {
                            int i38 = i26 + 4;
                            this.f7645c = i38;
                            if (bArr10[i37] == 101) {
                                this.f7651i = false;
                                this.f7653k = (byte) 4;
                                this.f7645c = i26 + 5;
                                this.f7646d = (char) bArr10[i38];
                            }
                        }
                    }
                }
            } else if (c18 == '{' && c13 == 0) {
                this.f7661s = mo10084Z2();
                this.f7653k = (byte) 6;
                return;
            } else if (c18 == '[' && c13 == 0) {
                this.f7661s = mo10087a2();
                this.f7653k = (byte) 7;
                return;
            }
        }
        if (c13 != 0) {
            if (this.f7646d != c13) {
                this.f7645c--;
                this.f7646d = c13;
                mo10642y3();
                this.f7653k = (byte) 3;
                return;
            }
            byte[] bArr11 = this.f7930N;
            int i39 = this.f7645c;
            this.f7645c = i39 + 1;
            this.f7646d = (char) bArr11[i39];
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i41 = this.f7645c;
            if (i41 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr12 = this.f7930N;
                this.f7645c = i41 + 1;
                this.f7646d = (char) bArr12[i41];
            }
        }
        boolean z14 = c12 == ',';
        this.f7647e = z14;
        if (z14) {
            byte[] bArr13 = this.f7930N;
            int i42 = this.f7645c;
            int i43 = i42 + 1;
            this.f7645c = i43;
            this.f7646d = (char) bArr13[i42];
            if (i43 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                while (true) {
                    char c19 = this.f7646d;
                    if (c19 > ' ' || ((1 << c19) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i44 = this.f7645c;
                    if (i44 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr14 = this.f7930N;
                        this.f7645c = i44 + 1;
                        this.f7646d = (char) bArr14[i44];
                    }
                }
            }
        }
        if (!z11 && ((b11 = this.f7653k) == 1 || b11 == 2)) {
            interfaceC3996ga.mo10828e(this.f7930N, i13 - 1, i27);
            return;
        }
        if (this.f7653k == 1) {
            int i45 = this.f7657o;
            if (i45 == 0 && i45 == 0 && this.f7658p == 0 && (i11 = this.f7659q) != Integer.MIN_VALUE) {
                if (this.f7652j) {
                    i11 = -i11;
                }
                interfaceC3996ga.accept(i11);
                return;
            } else if (i45 == 0 && i45 == 0) {
                long j11 = this.f7659q & 4294967295L;
                long j12 = 4294967295L & this.f7658p;
                if (j12 >= -2147483648L && j12 <= 2147483647L) {
                    long j13 = (j12 << 32) + j11;
                    if (this.f7652j) {
                        j13 = -j13;
                    }
                    interfaceC3996ga.accept(j13);
                    return;
                }
            }
        }
        interfaceC3996ga.mo10829f(m10026A0());
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0042, code lost:
    
        if (r4 == 34) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0046, code lost:
    
        if (r4 != 39) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        r13 = r17.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        if ((r13 + 5) < r17.f7933Q) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0054, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0055, code lost:
    
        r14 = r17.f7930N;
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
        r17.f7645c = r13;
        r17.f7646d = (char) r14[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0089, code lost:
    
        r2 = r17.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x008b, code lost:
    
        if (r2 > ' ') goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0092, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0094, code lost:
    
        r2 = r17.f7645c + 1;
        r17.f7645c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009b, code lost:
    
        if (r2 < r17.f7931O) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009d, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00a1, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a2, code lost:
    
        r17.f7646d = (char) r17.f7930N[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00ac, code lost:
    
        if (r2 == ':') goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ae, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00b2, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00b3, code lost:
    
        r2 = r17.f7930N;
        r13 = r17.f7645c + 1;
        r17.f7645c = r13;
        r17.f7646d = (char) r2[r13];
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bf, code lost:
    
        r2 = r17.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00c1, code lost:
    
        if (r2 > 32) goto L71;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00c8, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ca, code lost:
    
        r2 = r17.f7645c + 1;
        r17.f7645c = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d1, code lost:
    
        if (r2 < r17.f7931O) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d3, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d7, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00d8, code lost:
    
        r17.f7646d = (char) r17.f7930N[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00e0, code lost:
    
        if (r2 == r4) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00e2, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00e6, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00e7, code lost:
    
        r17.f7938V = r17.f7645c;
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00ef, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f0, code lost:
    
        r17.f7645c = r1;
        r17.f7646d = '{';
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f4, code lost:
    
        return false;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10079Y0() {
        if (this.f7646d != '{') {
            return false;
        }
        int i11 = this.f7645c;
        this.f7646d = (char) this.f7930N[i11];
        while (true) {
            byte b11 = this.f7646d;
            if (b11 > 32 || ((1 << b11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7931O) {
                this.f7645c = i11;
                this.f7646d = '{';
                return false;
            }
            this.f7646d = (char) this.f7930N[i12];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ee  */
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
            byte[] bArr = this.f7930N;
            int i13 = this.f7645c;
            int i14 = i13 + 1;
            this.f7645c = i14;
            char c13 = (char) bArr[i13];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i14 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i13 + 2;
                    this.f7646d = (char) bArr[i14];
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
            byte[] bArr2 = this.f7930N;
            this.f7645c = i15 + 1;
            this.f7646d = (char) bArr2[i15];
            i11 = Integer.MIN_VALUE;
        } else {
            if (c14 == '+') {
                byte[] bArr3 = this.f7930N;
                this.f7645c = i15 + 1;
                this.f7646d = (char) bArr3[i15];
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
            if (i19 == this.f7933Q) {
                this.f7646d = (char) 26;
                this.f7645c = i19 + 1;
                break;
            } else {
                byte[] bArr4 = this.f7930N;
                this.f7645c = i19 + 1;
                this.f7646d = (char) bArr4[i19];
            }
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            byte[] bArr5 = this.f7930N;
            int i21 = this.f7645c;
            this.f7645c = i21 + 1;
            this.f7646d = (char) bArr5[i21];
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
                if (i25 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    this.f7645c = i25 + 1;
                    break;
                } else {
                    byte[] bArr6 = this.f7930N;
                    this.f7645c = i25 + 1;
                    this.f7646d = (char) bArr6[i25];
                }
            }
        }
        if (z12) {
            int i26 = this.f7652j ? i15 : i15 - 1;
            if ((this.f7655m > 0 ? this.f7645c - 2 : this.f7645c - 1) - i26 > 38) {
                this.f7653k = (byte) 8;
                this.f7660r = new String(this.f7930N, i26, (this.f7645c - 1) - i26);
            } else {
                m10159v(this.f7930N, i26, this.f7645c - 1);
            }
        } else {
            this.f7659q = -this.f7659q;
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            byte[] bArr7 = this.f7930N;
            int i27 = this.f7645c;
            int i28 = i27 + 1;
            this.f7645c = i28;
            char c18 = (char) bArr7[i27];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i27 + 2;
                this.f7646d = (char) bArr7[i28];
                i12 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i27 + 2;
                    this.f7646d = (char) bArr7[i28];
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
                if (i29 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    break;
                } else {
                    byte[] bArr8 = this.f7930N;
                    this.f7645c = i29 + 1;
                    this.f7646d = (char) bArr8[i29];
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
                byte[] bArr9 = this.f7930N;
                int i32 = i31 + 1;
                this.f7645c = i32;
                if (bArr9[i31] == 117) {
                    int i33 = i31 + 2;
                    this.f7645c = i33;
                    if (bArr9[i32] == 108) {
                        int i34 = i31 + 3;
                        this.f7645c = i34;
                        if (bArr9[i33] == 108) {
                            this.f7650h = true;
                            this.f7653k = (byte) 5;
                            if (i34 == this.f7933Q) {
                                this.f7646d = (char) 26;
                                this.f7645c = i31 + 4;
                            } else {
                                this.f7645c = i31 + 4;
                                this.f7646d = (char) bArr9[i34];
                            }
                        }
                    }
                }
            } else if (c21 == 't') {
                byte[] bArr10 = this.f7930N;
                int i35 = i31 + 1;
                this.f7645c = i35;
                if (bArr10[i31] == 114) {
                    int i36 = i31 + 2;
                    this.f7645c = i36;
                    if (bArr10[i35] == 117) {
                        int i37 = i31 + 3;
                        this.f7645c = i37;
                        if (bArr10[i36] == 101) {
                            this.f7651i = true;
                            this.f7653k = (byte) 4;
                            if (i37 == this.f7933Q) {
                                this.f7646d = (char) 26;
                                this.f7645c = i31 + 4;
                            } else {
                                this.f7645c = i31 + 4;
                                this.f7646d = (char) bArr10[i37];
                            }
                        }
                    }
                }
            } else if (c21 == 'f') {
                byte[] bArr11 = this.f7930N;
                int i38 = i31 + 1;
                this.f7645c = i38;
                if (bArr11[i31] == 97) {
                    int i39 = i31 + 2;
                    this.f7645c = i39;
                    if (bArr11[i38] == 108) {
                        int i41 = i31 + 3;
                        this.f7645c = i41;
                        if (bArr11[i39] == 115) {
                            int i42 = i31 + 4;
                            this.f7645c = i42;
                            if (bArr11[i41] == 101) {
                                this.f7651i = false;
                                this.f7653k = (byte) 4;
                                if (i42 == this.f7933Q) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i31 + 5;
                                } else {
                                    this.f7645c = i31 + 5;
                                    this.f7646d = (char) bArr11[i42];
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
                mo10642y3();
                this.f7653k = (byte) 3;
                return;
            }
            int i43 = this.f7645c;
            if (i43 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr12 = this.f7930N;
                this.f7645c = i43 + 1;
                this.f7646d = (char) bArr12[i43];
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
            if (i44 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr13 = this.f7930N;
                this.f7645c = i44 + 1;
                this.f7646d = (char) bArr13[i44];
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i45 = this.f7645c;
            if (i45 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr14 = this.f7930N;
                this.f7645c = i45 + 1;
                this.f7646d = (char) bArr14[i45];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (!z13) {
            return;
        }
        int i46 = this.f7645c;
        if (i46 >= this.f7933Q) {
            this.f7646d = (char) 26;
            return;
        }
        byte[] bArr15 = this.f7930N;
        this.f7645c = i46 + 1;
        this.f7646d = (char) bArr15[i46];
        while (true) {
            char c23 = this.f7646d;
            if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                return;
            }
            int i47 = this.f7645c;
            if (i47 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr16 = this.f7930N;
                this.f7645c = i47 + 1;
                this.f7646d = (char) bArr16[i47];
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: c3 */
    public String mo10095c3() {
        byte[] bArr;
        char c11;
        if (this.f7646d != '/') {
            throw new JSONException("illegal pattern");
        }
        int i11 = this.f7645c;
        do {
            bArr = this.f7930N;
            if (((char) bArr[i11]) == '/') {
                break;
            }
            i11++;
        } while (i11 < this.f7933Q);
        int i12 = this.f7645c;
        String str = new String(bArr, i12, i11 - i12, StandardCharsets.UTF_8);
        int i13 = i11 + 1;
        int i14 = this.f7933Q;
        if (i13 == i14) {
            this.f7645c = i14;
            this.f7646d = (char) 26;
            return str;
        }
        byte b11 = this.f7930N[i13];
        while (true) {
            c11 = (char) b11;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            i13++;
            b11 = this.f7930N[i13];
        }
        boolean z11 = c11 == ',';
        this.f7647e = z11;
        if (!z11) {
            this.f7645c = i13 + 1;
            this.f7646d = c11;
            return str;
        }
        byte[] bArr2 = this.f7930N;
        this.f7645c = i13 + 2;
        this.f7646d = (char) bArr2[i13 + 1];
        while (true) {
            char c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i15 = this.f7645c;
            if (i15 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr3 = this.f7930N;
                this.f7645c = i15 + 1;
                this.f7646d = (char) bArr3[i15];
            }
        }
        return str;
    }

    @Override // com.alibaba.fastjson2.JSONReader, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i11 = this.f7940X;
        if (i11 != -1) {
            C3885l.m10618v(i11, this.f7930N);
        }
        InputStream inputStream = this.f7939W;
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
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004c, code lost:
    
        if (r1 != r14.f7933Q) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x004e, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        r11 = r14.f7930N;
        r14.f7645c = r1 + 1;
        r14.f7646d = (char) r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005c, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005e, code lost:
    
        if (r1 > ' ') goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0065, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006b, code lost:
    
        if (r1 < r14.f7933Q) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0070, code lost:
    
        r11 = r14.f7930N;
        r14.f7645c = r1 + 1;
        r14.f7646d = (char) r11[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x007e, code lost:
    
        if (r1 != ',') goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0082, code lost:
    
        r14.f7647e = r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0084, code lost:
    
        if (r10 == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0086, code lost:
    
        r1 = r14.f7930N;
        r10 = r14.f7645c;
        r11 = r10 + 1;
        r14.f7645c = r11;
        r14.f7646d = (char) r1[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0095, code lost:
    
        if (r11 < r14.f7933Q) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0097, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0099, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x009a, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x009c, code lost:
    
        if (r1 > ' ') goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00a3, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00a5, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00a9, code lost:
    
        if (r1 < r14.f7933Q) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ab, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00ae, code lost:
    
        r10 = r14.f7930N;
        r14.f7645c = r1 + 1;
        r14.f7646d = (char) r10[r1];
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
    public String mo10098d3() {
        int i11 = this.f7938V;
        if (i11 == this.f7933Q) {
            return null;
        }
        byte[] bArr = this.f7930N;
        this.f7645c = i11 + 1;
        this.f7646d = (char) bArr[i11];
        String strMo10101e3 = mo10101e3();
        while (true) {
            char c11 = this.f7646d;
            boolean z11 = true;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7931O) {
                this.f7646d = (char) 26;
                return strMo10101e3;
            }
            this.f7646d = (char) this.f7930N[i12];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: e3 */
    public String mo10101e3() {
        String str;
        int i11;
        byte b11 = this.f7646d;
        byte b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        if (b11 != 34 && b11 != 39) {
            if (b11 != 43 && b11 != 45) {
                if (b11 == 91) {
                    return m10165w3(mo10087a2());
                }
                if (b11 != 102) {
                    if (b11 == 110) {
                        mo10069U2();
                        return null;
                    }
                    if (b11 != 116) {
                        if (b11 == 123) {
                            return m10168x3(mo10084Z2());
                        }
                        switch (b11) {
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
        int i12 = this.f7645c;
        this.f7649g = false;
        int i13 = i12;
        int i14 = 0;
        boolean z11 = true;
        while (i13 < this.f7933Q) {
            byte[] bArr = this.f7930N;
            byte b13 = bArr[i13];
            if (b13 == 92) {
                this.f7649g = true;
                int i15 = i13 + 1;
                byte b14 = bArr[i15];
                if (b14 == 117) {
                    i15 = i13 + 5;
                } else if (b14 == 120) {
                    i15 = i13 + 3;
                }
                i13 = i15 + 1;
            } else if (b13 < 0) {
                switch ((b13 & 255) >> 4) {
                    case 12:
                    case 13:
                        i13 += 2;
                        break;
                    case 14:
                        i13 += 3;
                        break;
                    default:
                        if ((b13 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i13);
                        }
                        i13 += 4;
                        i14++;
                        break;
                }
                z11 = false;
            } else {
                if (b13 == b11) {
                    if (this.f7649g) {
                        char[] cArr = new char[i14];
                        int i16 = 0;
                        while (true) {
                            byte[] bArr2 = this.f7930N;
                            byte b15 = bArr2[i12];
                            if (b15 != 92) {
                                if (b15 != b12) {
                                    if (b15 < 0) {
                                        switch ((b15 & 255) >> 4) {
                                            case 12:
                                            case 13:
                                                int i17 = i12 + 1;
                                                i12 += 2;
                                                cArr[i16] = (char) ((bArr2[i17] & 63) | ((b15 & 31) << 6));
                                                break;
                                            case 14:
                                                int i18 = i12 + 2;
                                                byte b16 = bArr2[i12 + 1];
                                                i12 += 3;
                                                cArr[i16] = (char) (((b16 & 63) << 6) | ((b15 & 15) << 12) | (bArr2[i18] & 63));
                                                break;
                                            default:
                                                if ((b15 >> 3) != -2) {
                                                    throw new JSONException("malformed input around byte " + i12);
                                                }
                                                byte b17 = bArr2[i12 + 1];
                                                int i19 = i12 + 3;
                                                byte b18 = bArr2[i12 + 2];
                                                i12 += 4;
                                                byte b19 = bArr2[i19];
                                                int i21 = (((b15 << 18) ^ (b17 << 12)) ^ (b18 << 6)) ^ (b19 ^ 3678080);
                                                if ((b17 & 192) != 128 || (b18 & 192) != 128 || (b19 & 192) != 128 || i21 < 65536 || i21 >= 1114112) {
                                                    break;
                                                } else {
                                                    int i22 = i16 + 1;
                                                    cArr[i16] = (char) ((i21 >>> 10) + C38219j1.f141063d);
                                                    cArr[i22] = (char) ((i21 & 1023) + C38219j1.f141064e);
                                                    i16 = i22;
                                                    break;
                                                }
                                                break;
                                        }
                                    } else {
                                        cArr[i16] = (char) b15;
                                        i12++;
                                    }
                                } else {
                                    str = new String(cArr);
                                    i13 = i12;
                                }
                            } else {
                                int i23 = i12 + 1;
                                byte bM10014i0 = bArr2[i23];
                                if (bM10014i0 != b12 && bM10014i0 != 92) {
                                    if (bM10014i0 == 117) {
                                        byte b21 = bArr2[i12 + 2];
                                        byte b22 = bArr2[i12 + 3];
                                        byte b23 = bArr2[i12 + 4];
                                        i11 = i12 + 5;
                                        bM10014i0 = JSONReader.m10014i0(b21, b22, b23, bArr2[i11]);
                                    } else if (bM10014i0 != 120) {
                                        bM10014i0 = JSONReader.m10011c0(bM10014i0);
                                    } else {
                                        byte b24 = bArr2[i12 + 2];
                                        i11 = i12 + 3;
                                        bM10014i0 = JSONReader.m10012f0(b24, bArr2[i11]);
                                    }
                                    i23 = i11;
                                }
                                cArr[i16] = (char) bM10014i0;
                                i12 = i23 + 1;
                            }
                            i16++;
                            b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                        }
                        throw new JSONException("malformed input around byte " + i12);
                    }
                    int i24 = this.f7645c;
                    str = new String(bArr, i24, i13 - i24, z11 ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
                    if ((this.f7643a.f7676m & JSONReader.Feature.TrimString.mask) != 0) {
                        str = str.trim();
                    }
                    int i25 = i13 + 1;
                    int i26 = this.f7933Q;
                    if (i25 == i26) {
                        this.f7645c = i26;
                        this.f7646d = (char) 26;
                        this.f7647e = false;
                        return str;
                    }
                    byte b25 = this.f7930N[i25];
                    while (b25 <= 32 && ((1 << b25) & JSONReader.f7637M) != 0) {
                        i25++;
                        b25 = this.f7930N[i25];
                    }
                    boolean z12 = b25 == 44;
                    this.f7647e = z12;
                    if (z12) {
                        this.f7645c = i25 + 1;
                        mo10106g1();
                        return str;
                    }
                    this.f7645c = i25 + 1;
                    this.f7646d = (char) b25;
                    return str;
                }
                i13++;
            }
            i14++;
            b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        }
        throw new JSONException("invalid escape character EOI");
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: f3 */
    public void mo10104f3(InterfaceC3996ga interfaceC3996ga, boolean z11) {
        byte b11 = this.f7646d;
        int i11 = this.f7645c;
        this.f7649g = false;
        int i12 = i11;
        int i13 = 0;
        while (true) {
            byte[] bArr = this.f7930N;
            byte b12 = bArr[i12];
            byte b13 = InterfaceC3877j.a.f7864w0;
            byte b14 = 117;
            if (b12 == 92) {
                this.f7649g = true;
                int i14 = i12 + 1;
                byte b15 = bArr[i14];
                if (b15 == 117) {
                    i14 = i12 + 5;
                } else if (b15 == 120) {
                    i14 = i12 + 3;
                }
                i12 = i14 + 1;
            } else if (b12 < 0) {
                switch ((b12 & 255) >> 4) {
                    case 12:
                    case 13:
                        i12 += 2;
                        break;
                    case 14:
                        i12 += 3;
                        break;
                    default:
                        if ((b12 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i12);
                        }
                        i12 += 4;
                        i13++;
                        break;
                }
            } else {
                if (b12 == b11) {
                    if (this.f7649g) {
                        int i15 = i12 - this.f7645c;
                        char[] cArr = new char[i13];
                        int i16 = 0;
                        while (true) {
                            byte[] bArr2 = this.f7930N;
                            byte bM10014i0 = bArr2[i11];
                            if (bM10014i0 == 92) {
                                int i17 = i11 + 1;
                                byte b16 = bArr2[i17];
                                if (b16 == 34 || b16 == 92) {
                                    i11 = i17;
                                    bM10014i0 = b16;
                                } else if (b16 == b14) {
                                    byte b17 = bArr2[i11 + 2];
                                    byte b18 = bArr2[i11 + 3];
                                    byte b19 = bArr2[i11 + 4];
                                    i11 += 5;
                                    bM10014i0 = JSONReader.m10014i0(b17, b18, b19, bArr2[i11]);
                                } else if (b16 != b13) {
                                    bM10014i0 = JSONReader.m10011c0(b16);
                                    i11 = i17;
                                } else {
                                    byte b21 = bArr2[i11 + 2];
                                    i11 += 3;
                                    bM10014i0 = JSONReader.m10012f0(b21, bArr2[i11]);
                                }
                            } else if (bM10014i0 == 34) {
                                byte[] bArr3 = new byte[i15];
                                interfaceC3996ga.mo10828e(bArr3, 0, C4281z.m11259e(cArr, 0, i13, bArr3, 0));
                                i12 = i11;
                            }
                            if (bM10014i0 < 0) {
                                switch ((bM10014i0 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i18 = i11 + 1;
                                        i11 += 2;
                                        cArr[i16] = (char) ((this.f7930N[i18] & 63) | ((bM10014i0 & 31) << 6));
                                        break;
                                    case 14:
                                        byte[] bArr4 = this.f7930N;
                                        int i19 = i11 + 2;
                                        byte b22 = bArr4[i11 + 1];
                                        i11 += 3;
                                        cArr[i16] = (char) (((b22 & 63) << 6) | ((bM10014i0 & 15) << 12) | (bArr4[i19] & 63));
                                        break;
                                    default:
                                        if ((bM10014i0 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i11);
                                        }
                                        byte[] bArr5 = this.f7930N;
                                        byte b23 = bArr5[i11 + 1];
                                        int i21 = i11 + 3;
                                        byte b24 = bArr5[i11 + 2];
                                        i11 += 4;
                                        byte b25 = bArr5[i21];
                                        int i22 = (((bM10014i0 << 18) ^ (b23 << 12)) ^ (b24 << 6)) ^ (b25 ^ 3678080);
                                        if ((b23 & 192) != 128 || (b24 & 192) != 128 || (b25 & 192) != 128 || i22 < 65536 || i22 >= 1114112) {
                                            break;
                                        } else {
                                            int i23 = i16 + 1;
                                            cArr[i16] = (char) ((i22 >>> 10) + C38219j1.f141063d);
                                            cArr[i23] = (char) ((i22 & 1023) + C38219j1.f141064e);
                                            i16 = i23;
                                            break;
                                        }
                                        break;
                                }
                            } else {
                                cArr[i16] = (char) bM10014i0;
                                i11++;
                            }
                            i16++;
                            b13 = InterfaceC3877j.a.f7864w0;
                            b14 = 117;
                        }
                        throw new JSONException("malformed input around byte " + i11);
                    }
                    int i24 = this.f7645c;
                    if (z11) {
                        i24--;
                    }
                    int i25 = i12 - this.f7645c;
                    if (z11) {
                        i25 += 2;
                    }
                    if (z11 && b11 == 39) {
                        byte[] bArr6 = new byte[i25];
                        System.arraycopy(bArr, this.f7645c - 1, bArr6, 0, i25);
                        bArr6[0] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                        bArr6[i25 - 1] = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                        interfaceC3996ga.mo10828e(bArr6, 0, i25);
                    } else {
                        interfaceC3996ga.mo10828e(bArr, i24, i25);
                    }
                    int i26 = i12 + 1;
                    byte b26 = this.f7930N[i26];
                    while (b26 <= 32 && ((1 << b26) & JSONReader.f7637M) != 0) {
                        i26++;
                        b26 = this.f7930N[i26];
                    }
                    boolean z12 = b26 == 44;
                    this.f7647e = z12;
                    if (z12) {
                        this.f7645c = i26 + 1;
                        mo10106g1();
                        return;
                    } else {
                        this.f7645c = i26 + 1;
                        this.f7646d = (char) b26;
                        return;
                    }
                }
                i12++;
            }
            i13++;
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: g1 */
    public void mo10106g1() {
        int i11 = this.f7645c;
        if (i11 >= this.f7933Q) {
            this.f7646d = (char) 26;
            return;
        }
        byte b11 = this.f7930N[i11];
        while (true) {
            if (b11 != 0 && (b11 > 32 || ((1 << b11) & JSONReader.f7637M) == 0)) {
                break;
            }
            int i12 = this.f7645c + 1;
            this.f7645c = i12;
            if (i12 >= this.f7933Q) {
                this.f7646d = (char) 26;
                return;
            }
            b11 = this.f7930N[i12];
        }
        if (b11 >= 0) {
            this.f7645c++;
            this.f7646d = (char) b11;
            return;
        }
        switch ((b11 & 255) >> 4) {
            case 12:
            case 13:
                int i13 = this.f7645c;
                this.f7645c = i13 + 2;
                byte b12 = this.f7930N[i13 + 1];
                if ((b12 & 192) == 128) {
                    this.f7646d = (char) (((b11 & 31) << 6) | (b12 & 63));
                    return;
                }
                throw new JSONException("malformed input around byte " + this.f7645c);
            case 14:
                int i14 = this.f7645c;
                this.f7645c = i14 + 3;
                byte[] bArr = this.f7930N;
                byte b13 = bArr[i14 + 1];
                byte b14 = bArr[i14 + 2];
                if ((b13 & 192) == 128 && (b14 & 192) == 128) {
                    this.f7646d = (char) (((b11 & 15) << 12) | ((b13 & 63) << 6) | (b14 & 63));
                    return;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("malformed input around byte ");
                sb2.append(this.f7645c - 1);
                throw new JSONException(sb2.toString());
            default:
                throw new JSONException("malformed input around byte " + this.f7645c);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0055, code lost:
    
        if (r1 != ',') goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0057, code lost:
    
        r2 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0058, code lost:
    
        r14.f7647e = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005a, code lost:
    
        if (r2 == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x005c, code lost:
    
        r1 = r14.f7930N;
        r2 = r14.f7645c;
        r14.f7645c = r2 + 1;
        r14.f7646d = (char) r1[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0069, code lost:
    
        r1 = r14.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006b, code lost:
    
        if (r1 > ' ') goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0072, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0074, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0078, code lost:
    
        if (r1 < r14.f7933Q) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007a, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        r2 = r14.f7930N;
        r14.f7645c = r1 + 1;
        r14.f7646d = (char) r2[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0089, code lost:
    
        r1 = r14.f7645c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        if (r1 < r14.f7933Q) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008f, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0091, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0092, code lost:
    
        r1 = r14.f7930N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0096, code lost:
    
        if (r1 > 32) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x009d, code lost:
    
        if (((1 << r1) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x009f, code lost:
    
        r1 = r14.f7645c + 1;
        r14.f7645c = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00a6, code lost:
    
        if (r1 < r14.f7933Q) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a8, code lost:
    
        r14.f7646d = 26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00aa, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ab, code lost:
    
        r1 = r14.f7930N[r1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b0, code lost:
    
        if (r1 < 0) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b2, code lost:
    
        r14.f7645c++;
        r14.f7646d = (char) r1;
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
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r14.f7645c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00de, code lost:
    
        r2 = r14.f7645c;
        r14.f7645c = r2 + 3;
        r5 = r14.f7930N;
        r6 = r5[r2 + 1];
        r2 = r5[r2 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f0, code lost:
    
        if ((r6 & 192) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00f4, code lost:
    
        if ((r2 & 192) != 128) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f6, code lost:
    
        r14.f7646d = (char) ((((r1 & 15) << 12) | ((r6 & 63) << 6)) | (r2 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x011d, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + (r14.f7645c - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x011e, code lost:
    
        r2 = r14.f7645c;
        r14.f7645c = r2 + 2;
        r2 = r14.f7930N[r2 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012b, code lost:
    
        if ((r2 & 192) != 128) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x012d, code lost:
    
        r14.f7646d = (char) (((r1 & 31) << 6) | (r2 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0137, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x014e, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r14.f7645c);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: h1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean mo10110h1() {
        int i11;
        int i12;
        byte b11 = this.f7646d;
        boolean z11 = false;
        if ((b11 == 34 || b11 == 39) && (i11 = this.f7645c) < (i12 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == b11) {
                int i13 = i11 + 1;
                this.f7645c = i13;
                this.f7646d = i13 == i12 ? (char) 26 : (char) bArr[i13];
                while (true) {
                    char c11 = this.f7646d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i14 = this.f7645c + 1;
                    this.f7645c = i14;
                    if (i14 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    this.f7646d = (char) this.f7930N[i14];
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
        byte b11 = this.f7646d;
        if (b11 == 110) {
            mo10069U2();
            return null;
        }
        if (b11 != 34 && b11 != 39) {
            throw new JSONException(mo10047K0("syntax error, can not read uuid"));
        }
        int i11 = this.f7645c;
        int i12 = i11 + 32;
        byte[] bArr = this.f7930N;
        if (i12 < bArr.length && bArr[i11 + 32] == b11) {
            long jM11238b = C4273t0.m11238b(bArr, i11);
            long jM11238b2 = C4273t0.m11238b(this.f7930N, this.f7645c + 4);
            long jM11238b3 = C4273t0.m11238b(this.f7930N, this.f7645c + 8);
            long jM11238b4 = C4273t0.m11238b(this.f7930N, this.f7645c + 12);
            long jM11238b5 = C4273t0.m11238b(this.f7930N, this.f7645c + 16);
            long jM11238b6 = C4273t0.m11238b(this.f7930N, this.f7645c + 20);
            long jM11238b7 = C4273t0.m11238b(this.f7930N, this.f7645c + 24);
            long jM11238b8 = C4273t0.m11238b(this.f7930N, this.f7645c + 28);
            if ((jM11238b | jM11238b2 | jM11238b3 | jM11238b4 | jM11238b5 | jM11238b6 | jM11238b7 | jM11238b8) >= 0) {
                int i13 = this.f7645c;
                int i14 = i13 + 33;
                this.f7645c = i14;
                if (i14 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr2 = this.f7930N;
                    this.f7645c = i13 + 34;
                    this.f7646d = (char) bArr2[i14];
                }
                while (true) {
                    c12 = this.f7646d;
                    if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i15 = this.f7645c;
                    if (i15 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr3 = this.f7930N;
                        this.f7645c = i15 + 1;
                        this.f7646d = (char) bArr3[i15];
                    }
                }
                boolean z11 = c12 == ',';
                this.f7647e = z11;
                if (z11) {
                    mo10106g1();
                }
                return new UUID((jM11238b << 48) | (jM11238b2 << 32) | (jM11238b3 << 16) | jM11238b4, (jM11238b5 << 48) | (jM11238b6 << 32) | (jM11238b7 << 16) | jM11238b8);
            }
        } else if (i11 + 36 < bArr.length && bArr[i11 + 36] == b11) {
            char c13 = (char) bArr[i11 + 8];
            char c14 = (char) bArr[i11 + 13];
            char c15 = (char) bArr[i11 + 18];
            char c16 = (char) bArr[i11 + 23];
            if (c13 == '-' && c14 == '-' && c15 == '-' && c16 == '-') {
                long jM11238b9 = C4273t0.m11238b(bArr, i11);
                long jM11238b10 = C4273t0.m11238b(this.f7930N, this.f7645c + 4);
                long jM11238b11 = C4273t0.m11238b(this.f7930N, this.f7645c + 9);
                long jM11238b12 = C4273t0.m11238b(this.f7930N, this.f7645c + 14);
                long jM11238b13 = C4273t0.m11238b(this.f7930N, this.f7645c + 19);
                long jM11238b14 = C4273t0.m11238b(this.f7930N, this.f7645c + 24);
                long jM11238b15 = C4273t0.m11238b(this.f7930N, this.f7645c + 28);
                long jM11238b16 = C4273t0.m11238b(this.f7930N, this.f7645c + 32);
                if ((jM11238b9 | jM11238b10 | jM11238b11 | jM11238b12 | jM11238b13 | jM11238b14 | jM11238b15 | jM11238b16) >= 0) {
                    int i16 = this.f7645c;
                    int i17 = i16 + 37;
                    this.f7645c = i17;
                    if (i17 == this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr4 = this.f7930N;
                        this.f7645c = i16 + 38;
                        this.f7646d = (char) bArr4[i17];
                    }
                    while (true) {
                        c11 = this.f7646d;
                        if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                            break;
                        }
                        int i18 = this.f7645c;
                        if (i18 >= this.f7933Q) {
                            this.f7646d = (char) 26;
                        } else {
                            byte[] bArr5 = this.f7930N;
                            this.f7645c = i18 + 1;
                            this.f7646d = (char) bArr5[i18];
                        }
                    }
                    boolean z12 = c11 == ',';
                    this.f7647e = z12;
                    if (z12) {
                        mo10106g1();
                    }
                    return new UUID((jM11238b9 << 48) | (jM11238b10 << 32) | (jM11238b11 << 16) | jM11238b12, (jM11238b13 << 48) | (jM11238b14 << 32) | (jM11238b15 << 16) | jM11238b16);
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
        int i13 = this.f7933Q;
        if (i12 >= i13) {
            return false;
        }
        byte[] bArr = this.f7930N;
        if (bArr[i11] != 110 || bArr[i11 + 1] != 102 || bArr[i11 + 2] != 105 || bArr[i11 + 3] != 110 || bArr[i11 + 4] != 105 || bArr[i11 + 5] != 116 || bArr[i11 + 6] != 121) {
            return false;
        }
        int i14 = i11 + 7;
        this.f7645c = i14;
        if (i14 >= i13) {
            this.f7646d = (char) 26;
            return true;
        }
        this.f7645c = i11 + 8;
        this.f7646d = (char) bArr[i14];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                return true;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7933Q) {
                this.f7646d = (char) 26;
                return true;
            }
            byte[] bArr2 = this.f7930N;
            this.f7645c = i15 + 1;
            this.f7646d = (char) bArr2[i15];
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
    public long mo10115i3() {
        long j11;
        long j12;
        char cM10014i0;
        long j13;
        long j14;
        byte b11 = this.f7646d;
        byte b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
        if (b11 != 34 && b11 != 39) {
            throw new JSONException(mo10047K0("illegal character " + this.f7646d));
        }
        boolean z11 = true;
        this.f7937U = true;
        this.f7648f = false;
        int i11 = this.f7645c;
        this.f7934R = i11;
        boolean z12 = C3885l.f7888f;
        byte b13 = InterfaceC3877j.a.f7864w0;
        if (z12) {
            int i12 = 0;
            j12 = 0;
            while (true) {
                if (i11 < this.f7933Q) {
                    byte[] bArr = this.f7930N;
                    j11 = 0;
                    byte bM10014i0 = bArr[i11];
                    if (bM10014i0 != b11) {
                        if (bM10014i0 == 92) {
                            this.f7648f = true;
                            int i13 = i11 + 1;
                            byte b14 = bArr[i13];
                            if (b14 == 117) {
                                byte b15 = bArr[i11 + 2];
                                byte b16 = bArr[i11 + 3];
                                byte b17 = bArr[i11 + 4];
                                i11 += 5;
                                bM10014i0 = JSONReader.m10014i0(b15, b16, b17, bArr[i11]);
                            } else if (b14 != 120) {
                                bM10014i0 = JSONReader.m10011c0(b14);
                                i11 = i13;
                            } else {
                                byte b18 = bArr[i11 + 2];
                                i11 += 3;
                                bM10014i0 = JSONReader.m10012f0(b18, bArr[i11]);
                            }
                        } else if (bM10014i0 == -61 || bM10014i0 == -62) {
                            i11++;
                            bM10014i0 = (char) ((bArr[i11] & 63) | ((bM10014i0 & 31) << 6));
                        }
                        if (bM10014i0 <= 255 && bM10014i0 >= 0 && i12 < 8 && (i12 != 0 || bM10014i0 != 0)) {
                            switch (i12) {
                                case 0:
                                    j12 = bM10014i0;
                                    continue;
                                    i11++;
                                    i12++;
                                case 1:
                                    j13 = bM10014i0 << 8;
                                    j14 = 255;
                                    break;
                                case 2:
                                    j13 = bM10014i0 << 16;
                                    j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                    break;
                                case 3:
                                    j13 = bM10014i0 << 24;
                                    j14 = 16777215;
                                    break;
                                case 4:
                                    j13 = bM10014i0 << 32;
                                    j14 = 4294967295L;
                                    break;
                                case 5:
                                    j13 = bM10014i0 << 40;
                                    j14 = 1099511627775L;
                                    break;
                                case 6:
                                    j13 = bM10014i0 << 48;
                                    j14 = 281474976710655L;
                                    break;
                                case 7:
                                    j13 = bM10014i0 << 56;
                                    j14 = 72057594037927935L;
                                    break;
                                default:
                                    i11++;
                                    i12++;
                            }
                            j12 = (j12 & j14) + j13;
                            i11++;
                            i12++;
                        }
                    } else if (i12 == 0) {
                        i11 = this.f7934R;
                    } else {
                        this.f7936T = i12;
                        this.f7935S = i11;
                        i11++;
                    }
                } else {
                    j11 = 0;
                }
            }
            i11 = this.f7934R;
        } else {
            j11 = 0;
        }
        j12 = j11;
        if (j12 == j11) {
            j12 = -3750763034362895579L;
            int i14 = 0;
            while (true) {
                byte[] bArr2 = this.f7930N;
                byte b19 = bArr2[i11];
                if (b19 == 92) {
                    this.f7648f = z11;
                    int i15 = i11 + 1;
                    byte b21 = bArr2[i15];
                    if (b21 == 117) {
                        byte b22 = bArr2[i11 + 2];
                        byte b23 = bArr2[i11 + 3];
                        byte b24 = bArr2[i11 + 4];
                        int i16 = i11 + 5;
                        cM10014i0 = JSONReader.m10014i0(b22, b23, b24, bArr2[i16]);
                        i15 = i16;
                    } else if (b21 != b13) {
                        cM10014i0 = JSONReader.m10011c0(b21);
                    } else {
                        byte b25 = bArr2[i11 + 2];
                        int i17 = i11 + 3;
                        cM10014i0 = JSONReader.m10012f0(b25, bArr2[i17]);
                        i15 = i17;
                    }
                    j12 = (cM10014i0 ^ j12) * 1099511628211L;
                    i11 = i15 + 1;
                } else if (b19 == b12) {
                    this.f7936T = i14;
                    this.f7935S = i11;
                    i11++;
                } else {
                    if (b19 < 0) {
                        switch ((b19 & 255) >> 4) {
                            case 12:
                            case 13:
                                byte b26 = bArr2[i11 + 1];
                                if ((b26 & 192) != 128) {
                                    throw new JSONException("malformed input around byte " + i11);
                                }
                                b19 = (char) (((b19 & 31) << 6) | (b26 & 63));
                                i11 += 2;
                                this.f7937U = false;
                                break;
                            case 14:
                                byte b27 = bArr2[i11 + 1];
                                byte b28 = bArr2[i11 + 2];
                                if ((b27 & 192) != 128 || (b28 & 192) != 128) {
                                    break;
                                } else {
                                    b19 = (char) (((b19 & 15) << 12) | ((b27 & 63) << 6) | (b28 & 63));
                                    i11 += 3;
                                    this.f7937U = false;
                                    break;
                                }
                                break;
                            default:
                                if ((b19 >> 3) != -2) {
                                    throw new JSONException("malformed input around byte " + i11);
                                }
                                byte b29 = bArr2[i11 + 1];
                                int i18 = i11 + 3;
                                byte b31 = bArr2[i11 + 2];
                                i11 += 4;
                                byte b32 = bArr2[i18];
                                int i19 = (((b19 << 18) ^ (b29 << 12)) ^ (b31 << 6)) ^ (b32 ^ 3678080);
                                if ((b29 & 192) != 128 || (b31 & 192) != 128 || (b32 & 192) != 128 || i19 < 65536 || i19 >= 1114112) {
                                    break;
                                } else {
                                    i14++;
                                    j12 = (((char) ((i19 & 1023) + C38219j1.f141064e)) ^ ((((char) ((i19 >>> 10) + C38219j1.f141063d)) ^ j12) * 1099511628211L)) * 1099511628211L;
                                    break;
                                }
                                break;
                        }
                    } else {
                        i11++;
                    }
                    j12 = (b19 ^ j12) * 1099511628211L;
                    i14++;
                    b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                    z11 = true;
                    b13 = InterfaceC3877j.a.f7864w0;
                }
                i14++;
                b12 = ISO7816.INS_MANAGE_SECURITY_ENVIRONMENT;
                z11 = true;
                b13 = InterfaceC3877j.a.f7864w0;
            }
        }
        byte b33 = i11 == this.f7933Q ? (byte) 26 : this.f7930N[i11];
        while (b33 <= 32 && ((1 << b33) & JSONReader.f7637M) != j11) {
            i11++;
            b33 = this.f7930N[i11];
        }
        boolean z13 = b33 == 44;
        this.f7647e = z13;
        if (z13) {
            i11++;
            byte b34 = i11 != this.f7933Q ? this.f7930N[i11] : (byte) 26;
            while (b34 <= 32 && ((1 << b34) & JSONReader.f7637M) != j11) {
                i11++;
                b34 = this.f7930N[i11];
            }
            b33 = b34;
        }
        this.f7645c = i11 + 1;
        this.f7646d = (char) b33;
        return j12;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0053, code lost:
    
        if (r14 < 0) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0055, code lost:
    
        r13.f7645c++;
        r13.f7646d = (char) r14;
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
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r13.f7645c);
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r0 = r13.f7645c;
        r13.f7645c = r0 + 3;
        r3 = r13.f7930N;
        r4 = r3[r0 + 1];
        r0 = r3[r0 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0093, code lost:
    
        if ((r4 & 192) != 128) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0097, code lost:
    
        if ((r0 & 192) != 128) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0099, code lost:
    
        r13.f7646d = (char) ((((r14 & 15) << 12) | ((r4 & 63) << 6)) | (r0 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + (r13.f7645c - 1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00c1, code lost:
    
        r0 = r13.f7645c;
        r13.f7645c = r0 + 2;
        r0 = r13.f7930N[r0 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ce, code lost:
    
        if ((r0 & 192) != 128) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00d0, code lost:
    
        r13.f7646d = (char) (((r14 & 31) << 6) | (r0 & 63));
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00da, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00f1, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("malformed input around byte " + r13.f7645c);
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
            if (i11 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr = this.f7930N;
                this.f7645c = i11 + 1;
                this.f7646d = (char) bArr[i11];
            }
        }
        if (c12 == c11) {
            this.f7647e = c12 == ',';
            int i12 = this.f7645c;
            if (i12 < this.f7933Q) {
                byte b11 = this.f7930N[i12];
                while (true) {
                    if (b11 != 0 && (b11 > 32 || ((1 << b11) & JSONReader.f7637M) == 0)) {
                        break;
                    }
                    int i13 = this.f7645c + 1;
                    this.f7645c = i13;
                    if (i13 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                        return true;
                    }
                    b11 = this.f7930N[i13];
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
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 2) <= (i13 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == c12 && bArr[i11 + 1] == c13) {
                char c14 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c15 = (char) bArr[i12];
                int i14 = i12;
                while (c15 <= ' ' && ((1 << c15) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7933Q) {
                        break;
                    }
                    c15 = (char) this.f7930N[i14];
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
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 3) <= (i13 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == c12 && bArr[i11 + 1] == c13 && bArr[i11 + 2] == c14) {
                char c15 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c16 = (char) bArr[i12];
                int i14 = i12;
                while (c16 <= ' ' && ((1 << c16) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7933Q) {
                        break;
                    }
                    c16 = (char) this.f7930N[i14];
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
        double dM10400c;
        this.f7650h = false;
        char c12 = this.f7646d;
        if (c12 == '\"' || c12 == '\'') {
            byte[] bArr = this.f7930N;
            int i12 = this.f7645c;
            int i13 = i12 + 1;
            this.f7645c = i13;
            char c13 = (char) bArr[i12];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i13 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i12 + 2;
                    this.f7646d = (char) bArr[i13];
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
            byte[] bArr2 = this.f7930N;
            this.f7645c = i14 + 1;
            this.f7646d = (char) bArr2[i14];
        } else if (c14 == '+') {
            byte[] bArr3 = this.f7930N;
            this.f7645c = i14 + 1;
            this.f7646d = (char) bArr3[i14];
        }
        this.f7653k = (byte) 1;
        while (true) {
            char c15 = this.f7646d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7933Q) {
                this.f7646d = (char) 26;
                this.f7645c = i15 + 1;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i15 + 1;
            this.f7646d = (char) bArr4[i15];
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            byte[] bArr5 = this.f7930N;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = (char) bArr5[i16];
            while (true) {
                char c16 = this.f7646d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                this.f7655m = (byte) (this.f7655m + 1);
                int i17 = this.f7645c;
                if (i17 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    this.f7645c = i17 + 1;
                    break;
                }
                byte[] bArr6 = this.f7930N;
                this.f7645c = i17 + 1;
                this.f7646d = (char) bArr6[i17];
            }
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            byte[] bArr7 = this.f7930N;
            int i18 = this.f7645c;
            int i19 = i18 + 1;
            this.f7645c = i19;
            char c18 = (char) bArr7[i18];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i18 + 2;
                this.f7646d = (char) bArr7[i19];
                i11 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i18 + 2;
                    this.f7646d = (char) bArr7[i19];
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
                if (i21 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    this.f7645c = i21 + 1;
                    break;
                }
                byte[] bArr8 = this.f7930N;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr8[i21];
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
                byte[] bArr9 = this.f7930N;
                int i23 = i22 + 1;
                this.f7645c = i23;
                if (bArr9[i22] == 117) {
                    int i24 = i22 + 2;
                    this.f7645c = i24;
                    if (bArr9[i23] == 108) {
                        int i25 = i22 + 3;
                        this.f7645c = i25;
                        if (bArr9[i24] == 108) {
                            this.f7650h = true;
                            if (i25 == this.f7933Q) {
                                this.f7646d = (char) 26;
                                this.f7645c = i22 + 4;
                            } else {
                                this.f7645c = i22 + 4;
                                this.f7646d = (char) bArr9[i25];
                            }
                            z12 = true;
                        }
                    }
                }
                z12 = false;
            } else {
                if (c21 == 't') {
                    byte[] bArr10 = this.f7930N;
                    int i26 = i22 + 1;
                    this.f7645c = i26;
                    if (bArr10[i22] == 114) {
                        int i27 = i22 + 2;
                        this.f7645c = i27;
                        if (bArr10[i26] == 117) {
                            int i28 = i22 + 3;
                            this.f7645c = i28;
                            if (bArr10[i27] == 101) {
                                if (i28 == this.f7933Q) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i22 + 4;
                                } else {
                                    this.f7645c = i22 + 4;
                                    this.f7646d = (char) bArr10[i28];
                                }
                                d11 = 1.0d;
                                z12 = true;
                            }
                        }
                    }
                } else if (c21 == 'f') {
                    byte[] bArr11 = this.f7930N;
                    int i29 = i22 + 1;
                    this.f7645c = i29;
                    if (bArr11[i22] == 97) {
                        int i31 = i22 + 2;
                        this.f7645c = i31;
                        if (bArr11[i29] == 108) {
                            int i32 = i22 + 3;
                            this.f7645c = i32;
                            if (bArr11[i31] == 115) {
                                int i33 = i22 + 4;
                                this.f7645c = i33;
                                if (bArr11[i32] == 101) {
                                    if (i33 == this.f7933Q) {
                                        this.f7646d = (char) 26;
                                        this.f7645c = i22 + 5;
                                    } else {
                                        this.f7645c = i22 + 5;
                                        this.f7646d = (char) bArr11[i33];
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
            if (i36 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr12 = this.f7930N;
                this.f7645c = i36 + 1;
                this.f7646d = (char) bArr12[i36];
            }
        }
        if (!z12) {
            if (strMo10101e3 != null) {
                try {
                    dM10400c = Double.parseDouble(strMo10101e3);
                } catch (NumberFormatException e11) {
                    throw new JSONException(m10045J0(), e11);
                }
            } else {
                dM10400c = C3845b.m10400c(this.f7930N, i14 - 1, i35);
            }
            d11 = dM10400c;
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
                if (i37 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr13 = this.f7930N;
                    this.f7645c = i37 + 1;
                    this.f7646d = (char) bArr13[i37];
                }
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i38 = this.f7645c;
            if (i38 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr14 = this.f7930N;
                this.f7645c = i38 + 1;
                this.f7646d = (char) bArr14[i38];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (z13) {
            int i39 = this.f7645c;
            if (i39 >= this.f7933Q) {
                this.f7646d = (char) 26;
                return d11;
            }
            byte[] bArr15 = this.f7930N;
            this.f7645c = i39 + 1;
            this.f7646d = (char) bArr15[i39];
            while (true) {
                char c23 = this.f7646d;
                if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i41 = this.f7645c;
                if (i41 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr16 = this.f7930N;
                    this.f7645c = i41 + 1;
                    this.f7646d = (char) bArr16[i41];
                }
            }
        }
        return d11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0047, code lost:
    
        r6.f7645c++;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004d, code lost:
    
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
            if (i11 >= this.f7931O) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = (char) this.f7930N[i11];
        }
        int i12 = this.f7645c + 1;
        this.f7645c = i12;
        if (i12 >= this.f7931O) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = (char) this.f7930N[i12];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i13 = this.f7645c + 1;
            this.f7645c = i13;
            if (i13 >= this.f7931O) {
                this.f7646d = (char) 26;
                return;
            }
            this.f7646d = (char) this.f7930N[i13];
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n1 */
    public boolean mo10131n1(char c11, char c12, char c13, char c14, char c15) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 4) <= (i13 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == c12 && bArr[i11 + 1] == c13 && bArr[i11 + 2] == c14 && bArr[i11 + 3] == c15) {
                char c16 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c17 = (char) bArr[i12];
                int i14 = i12;
                while (c17 <= ' ' && ((1 << c17) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7933Q) {
                        break;
                    }
                    c17 = (char) this.f7930N[i14];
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

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0586, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x058b, code lost:
    
        if (r5.f7913b != r9) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x058f, code lost:
    
        return r5.f7912a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0590, code lost:
    
        r5 = r22.f7930N;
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
    
        return mo10156u0();
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x05bb, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("syntax error : " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00de, code lost:
    
        r1 = r22.f7935S;
        r3 = r22.f7934R;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
    
        if (r1 < r3) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e4, code lost:
    
        r1 = r1 - r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e7, code lost:
    
        if (r22.f7648f != false) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00e9, code lost:
    
        r4 = r22.f7937U;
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
    
        r14 = r22.f7930N;
        r16 = -1;
        r9 = (((((((r14[r3 + 7] << 56) + (r14[r3 + 6] << 48)) + (r14[r3 + 5] << 40)) + (r14[r3 + 4] << 32)) + (r14[r3 + 3] << 24)) + (r14[r3 + 2] << 16)) + (r14[r3 + 1] << 8)) + r14[r3];
        r11 = (((((((r14[r3 + 15] << 56) + (r14[r3 + 14] << 48)) + (r14[r3 + 13] << 40)) + (r14[r3 + 12] << 32)) + (r14[r3 + 11] << 24)) + (r14[r3 + 10] << 16)) + (r14[r3 + 9] << 8)) + r14[r3 + 8];
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0183, code lost:
    
        r16 = -1;
        r6 = ((((((r5[r3 + 6] << 48) + (r5[r3 + 5] << 40)) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 14] << 56) + (r5[r3 + 13] << 48)) + (r5[r3 + 12] << 40)) + (r5[r3 + 11] << 32)) + (r5[r3 + 10] << 24)) + (r5[r3 + 9] << 16)) + (r5[r3 + 8] << 8);
        r5 = r22.f7930N[r3 + 7];
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x01f8, code lost:
    
        r11 = r8 + r5;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01fe, code lost:
    
        r16 = -1;
        r6 = (((((r5[r3 + 5] << 40) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 13] << 56) + (r5[r3 + 12] << 48)) + (r5[r3 + 11] << 40)) + (r5[r3 + 10] << 32)) + (r5[r3 + 9] << 24)) + (r5[r3 + 8] << 16)) + (r5[r3 + 8] << 8);
        r5 = r22.f7930N[r3 + 6];
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x026c, code lost:
    
        r16 = -1;
        r6 = ((((r5[r3 + 4] << 32) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 12] << 56) + (r5[r3 + 11] << 48)) + (r5[r3 + 10] << 40)) + (r5[r3 + 9] << 32)) + (r5[r3 + 8] << 24)) + (r5[r3 + 7] << 16)) + (r5[r3 + 6] << 8);
        r5 = r22.f7930N[r3 + 5];
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02d3, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = (((r5[r3 + 3] << 24) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 11] << 56) + (r5[r3 + 10] << 48)) + (r5[r3 + 9] << 40)) + (r5[r3 + 8] << 32)) + (r5[r3 + 7] << 24)) + (r5[r3 + 6] << 16)) + (r5[r3 + 5] << 8);
        r5 = r5[r3 + 4];
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x032f, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = ((r5[r3 + 2] << 16) + (r5[r3 + 1] << 8)) + r5[r3];
        r8 = ((((((r5[r3 + 10] << 56) + (r5[r3 + 9] << 48)) + (r5[r3 + 8] << 40)) + (r5[r3 + 7] << 32)) + (r5[r3 + 6] << 24)) + (r5[r3 + 5] << 16)) + (r5[r3 + 4] << 8);
        r5 = r5[r3 + 3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0385, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = (r5[r3 + 1] << 8) + r5[r3];
        r8 = ((((((r5[r3 + 9] << 56) + (r5[r3 + 8] << 48)) + (r5[r3 + 7] << 40)) + (r5[r3 + 6] << 32)) + (r5[r3 + 5] << 24)) + (r5[r3 + 4] << 16)) + (r5[r3 + 3] << 8);
        r5 = r5[r3 + 2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x03d5, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = r5[r3];
        r8 = ((((((r5[r3 + 8] << 56) + (r5[r3 + 7] << 48)) + (r5[r3 + 6] << 40)) + (r5[r3 + 5] << 32)) + (r5[r3 + 4] << 24)) + (r5[r3 + 3] << 16)) + (r5[r3 + 2] << 8);
        r5 = r5[r3 + 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x041f, code lost:
    
        r16 = -1;
        r6 = ((((((r5[r3 + 7] << 56) + (r5[r3 + 6] << 48)) + (r5[r3 + 5] << 40)) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f7930N[r3];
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
        r5 = r22.f7930N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x04a1, code lost:
    
        r16 = -1;
        r6 = ((((r5[r3 + 5] << 40) + (r5[r3 + 4] << 32)) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f7930N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x04d0, code lost:
    
        r16 = -1;
        r6 = (((r5[r3 + 4] << 32) + (r5[r3 + 3] << 24)) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
        r5 = r22.f7930N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x04f6, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = ((r5[r3 + 3] << 24) + (r5[r3 + 2] << 16)) + (r5[r3 + 1] << 8);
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
        r5 = r22.f7930N;
        r6 = (r5[r3 + 2] << 16) + (r5[r3 + 1] << 8);
        r5 = r5[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0524, code lost:
    
        r16 = -1;
        r5 = r22.f7930N;
        r6 = r5[r3 + 1] << 8;
        r5 = r5[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0530, code lost:
    
        r16 = -1;
        r5 = r22.f7930N[r3];
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x053a, code lost:
    
        if (r9 == r16) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x053e, code lost:
    
        if (r11 == r16) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0540, code lost:
    
        r6 = com.alibaba.fastjson2.C3885l.f7895m;
        r2 = ((int) r11) & (r6.length - 1);
        r5 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0549, code lost:
    
        if (r5 != null) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x054b, code lost:
    
        r8 = new java.lang.String(r22.f7930N, r3, r1, java.nio.charset.StandardCharsets.US_ASCII);
        r6[r2] = new com.alibaba.fastjson2.C3885l.b(r8, r9, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x055b, code lost:
    
        return r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0560, code lost:
    
        if (r5.f7910b != r9) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0566, code lost:
    
        if (r5.f7911c != r11) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x056a, code lost:
    
        return r5.f7909a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x056b, code lost:
    
        r6 = com.alibaba.fastjson2.C3885l.f7894l;
        r2 = ((int) r9) & (r6.length - 1);
        r5 = r6[r2];
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0574, code lost:
    
        if (r5 != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0576, code lost:
    
        r4 = new java.lang.String(r22.f7930N, r3, r1, java.nio.charset.StandardCharsets.US_ASCII);
        r6[r2] = new com.alibaba.fastjson2.C3885l.c(r4, r9);
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo10132n2() {
        int i11;
        byte b11 = this.f7646d;
        if (b11 != 34 && b11 != 39) {
            return null;
        }
        this.f7937U = true;
        this.f7648f = false;
        int i12 = this.f7645c;
        this.f7934R = i12;
        int i13 = 0;
        while (true) {
            if (i12 < this.f7933Q) {
                byte[] bArr = this.f7930N;
                byte b12 = bArr[i12];
                if (b12 == 92) {
                    this.f7648f = true;
                    int i14 = i12 + 1;
                    byte b13 = bArr[i14];
                    if (b13 == 117) {
                        i14 = i12 + 5;
                    } else if (b13 == 120) {
                        i14 = i12 + 3;
                    }
                    i12 = i14 + 1;
                } else if (b12 == b11) {
                    this.f7936T = i13;
                    this.f7935S = i12;
                    int i15 = i12 + 1;
                    byte b14 = bArr[i15];
                    while (true) {
                        i11 = b14 & 255;
                        if (i11 <= 32 && ((1 << i11) & JSONReader.f7637M) != 0) {
                            i15++;
                            b14 = this.f7930N[i15];
                        }
                    }
                    if (i11 != 58) {
                        throw new JSONException("syntax error : " + i15);
                    }
                    i12 = i15 + 1;
                    byte b15 = i12 == this.f7933Q ? (byte) 26 : this.f7930N[i12];
                    while (b15 <= 32 && ((1 << b15) & JSONReader.f7637M) != 0) {
                        i12++;
                        b15 = this.f7930N[i12];
                    }
                    this.f7645c = i12 + 1;
                    this.f7646d = (char) b15;
                } else if (b12 >= 0) {
                    i12++;
                } else {
                    if (this.f7937U) {
                        this.f7937U = false;
                    }
                    switch ((b12 & 255) >> 4) {
                        case 12:
                        case 13:
                            i12 += 2;
                            break;
                        case 14:
                            i12 += 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i12);
                    }
                }
                i13++;
            }
        }
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: n3 */
    public boolean mo10133n3() {
        byte[] bArr;
        if (this.f7646d != '\"') {
            throw new JSONException("not support unquoted name");
        }
        int i11 = this.f7645c;
        while (true) {
            bArr = this.f7930N;
            byte b11 = bArr[i11];
            if (b11 == 92) {
                i11 += 2;
            } else {
                if (b11 == 34) {
                    break;
                }
                i11++;
            }
        }
        int i12 = i11 + 1;
        byte b12 = bArr[i12];
        while (b12 <= 32 && ((1 << b12) & JSONReader.f7637M) != 0) {
            i12++;
            b12 = this.f7930N[i12];
        }
        if (b12 != 58) {
            throw new JSONException("syntax error, expect ',', but '" + ((int) b12) + "'");
        }
        int i13 = i12 + 1;
        byte b13 = this.f7930N[i13];
        while (b13 <= 32 && ((1 << b13) & JSONReader.f7637M) != 0) {
            i13++;
            b13 = this.f7930N[i13];
        }
        this.f7645c = i13 + 1;
        this.f7646d = (char) b13;
        return true;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: o1 */
    public boolean mo10135o1(char c11, char c12, char c13, char c14, char c15, char c16) {
        int i11;
        int i12;
        int i13;
        if (this.f7646d == c11 && (i12 = (i11 = this.f7645c) + 5) <= (i13 = this.f7933Q)) {
            byte[] bArr = this.f7930N;
            if (bArr[i11] == c12 && bArr[i11 + 1] == c13 && bArr[i11 + 2] == c14 && bArr[i11 + 3] == c15 && bArr[i11 + 4] == c16) {
                char c17 = 26;
                if (i12 == i13) {
                    this.f7645c = i12;
                    this.f7646d = (char) 26;
                    return true;
                }
                char c18 = (char) bArr[i12];
                int i14 = i12;
                while (c18 <= ' ' && ((1 << c18) & JSONReader.f7637M) != 0) {
                    i14++;
                    if (i14 == this.f7933Q) {
                        break;
                    }
                    c18 = (char) this.f7930N[i14];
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

    /* JADX WARN: Code restructure failed: missing block: B:225:0x038f, code lost:
    
        r6 = r28.f7934R;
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
    public long mo10136o2() {
        int i11;
        boolean z11;
        char c11;
        char c12;
        char c13;
        char c14;
        long j11;
        byte b11;
        char cM10014i0;
        int i12;
        long j12;
        long j13;
        long j14;
        byte bM10014i0;
        byte b12;
        String str;
        String strMo10156u0;
        char c15 = this.f7646d;
        if (c15 != '\"' && c15 != '\'') {
            if ((this.f7643a.f7676m & JSONReader.Feature.AllowUnQuotedFieldNames.mask) != 0 && JSONReader.m10006P0(c15)) {
                return mo10140p2();
            }
            if (this.f7646d == '}' || mo10070V0()) {
                return -1L;
            }
            if (this.f7646d != '[' || this.f7934R <= 0 || (strMo10156u0 = mo10156u0()) == null) {
                str = "illegal fieldName input" + this.f7646d;
            } else {
                str = "illegal fieldName input " + this.f7646d + ", previous fieldName " + strMo10156u0;
            }
            throw new JSONException(mo10047K0(str));
        }
        this.f7937U = true;
        this.f7648f = false;
        int i13 = this.f7645c;
        this.f7934R = i13;
        boolean z12 = C3885l.f7888f;
        if (z12) {
            int i14 = i13 + 9;
            c11 = '8';
            if (i14 < this.f7933Q) {
                byte[] bArr = this.f7930N;
                c12 = '0';
                byte b13 = bArr[i13];
                if (b13 == c15) {
                    z11 = z12;
                    j11 = 0;
                    c13 = '(';
                    c14 = C34207e.f129636e;
                } else {
                    c13 = '(';
                    int i15 = i13 + 1;
                    c14 = C34207e.f129636e;
                    byte b14 = bArr[i15];
                    if (b14 != c15 || b13 == 92 || b13 <= 0 || b13 > 255) {
                        int i16 = i13 + 2;
                        byte b15 = bArr[i16];
                        if (b15 != c15 || b13 == 92 || b14 == 92 || b13 > 255 || b14 > 255 || b13 < 0 || b14 <= 0) {
                            int i17 = i13 + 3;
                            byte b16 = bArr[i17];
                            if (b16 != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b13 < 0 || b14 < 0 || b15 <= 0) {
                                int i18 = i13 + 4;
                                byte b17 = bArr[i18];
                                if (b17 != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b13 < 0 || b14 < 0 || b15 < 0 || b16 <= 0) {
                                    int i19 = i13 + 5;
                                    byte b18 = bArr[i19];
                                    if (b18 != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 <= 0) {
                                        int i21 = i13 + 6;
                                        byte b19 = bArr[i21];
                                        if (b19 != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 < 0 || b18 <= 0) {
                                            i11 = i13;
                                            z11 = z12;
                                            int i22 = i11 + 7;
                                            byte b21 = bArr[i22];
                                            if (b21 != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b19 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255 || b19 > 255 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 < 0 || b18 < 0 || b19 <= 0) {
                                                int i23 = i11 + 8;
                                                if (bArr[i23] != c15 || b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b17 == 92 || b18 == 92 || b19 == 92 || b21 == 92 || b13 > 255 || b14 > 255 || b15 > 255 || b16 > 255 || b17 > 255 || b18 > 255 || b19 > 255 || b21 > 255 || b13 < 0 || b14 < 0 || b15 < 0 || b16 < 0 || b17 < 0 || b18 < 0 || b19 < 0 || b21 <= 0) {
                                                    j11 = 0;
                                                    i13 = i11;
                                                } else {
                                                    this.f7936T = 8;
                                                    this.f7935S = i23;
                                                    j11 = b13 + (b21 << 56) + (b19 << 48) + (b18 << 40) + (b17 << 32) + (b16 << 24) + (b15 << 16) + (b14 << 8);
                                                    i13 = i14;
                                                }
                                            } else {
                                                this.f7936T = 7;
                                                this.f7935S = i22;
                                                i13 = i11 + 8;
                                                j11 = (b19 << 48) + (b18 << 40) + (b17 << 32) + (b16 << 24) + (b15 << 16) + (b14 << 8) + b13;
                                            }
                                        } else {
                                            z11 = z12;
                                            j11 = (b18 << 40) + (b17 << 32) + (b16 << 24) + (b15 << 16) + (b14 << 8) + b13;
                                            this.f7936T = 6;
                                            this.f7935S = i21;
                                            i13 += 7;
                                        }
                                    } else {
                                        j11 = (b17 << 32) + (b16 << 24) + (b15 << 16) + (b14 << 8) + b13;
                                        this.f7936T = 5;
                                        this.f7935S = i19;
                                        i13 += 6;
                                        z11 = z12;
                                    }
                                    if (z11 && j11 == 0) {
                                        i12 = 0;
                                        while (true) {
                                            if (i13 < this.f7933Q) {
                                                byte[] bArr2 = this.f7930N;
                                                byte bM10011c0 = bArr2[i13];
                                                if (bM10011c0 != c15) {
                                                    if (bM10011c0 == 92) {
                                                        this.f7648f = true;
                                                        int i24 = i13 + 1;
                                                        byte b22 = bArr2[i24];
                                                        if (b22 == 117) {
                                                            byte b23 = bArr2[i13 + 2];
                                                            byte b24 = bArr2[i13 + 3];
                                                            byte b25 = bArr2[i13 + 4];
                                                            i13 += 5;
                                                            bM10014i0 = JSONReader.m10014i0(b23, b24, b25, bArr2[i13]);
                                                        } else if (b22 != 120) {
                                                            i13 = i24;
                                                            b12 = 255;
                                                            bM10011c0 = JSONReader.m10011c0(b22);
                                                            if (bM10011c0 > b12) {
                                                                this.f7937U = false;
                                                            }
                                                        } else {
                                                            byte b26 = bArr2[i13 + 2];
                                                            i13 += 3;
                                                            bM10014i0 = JSONReader.m10012f0(b26, bArr2[i13]);
                                                        }
                                                        bM10011c0 = bM10014i0;
                                                        b12 = 255;
                                                        if (bM10011c0 > b12) {
                                                        }
                                                    } else if (bM10011c0 == -61 || bM10011c0 == -62) {
                                                        i13++;
                                                        bM10011c0 = (char) ((bArr2[i13] & 63) | ((bM10011c0 & 31) << 6));
                                                        this.f7937U = false;
                                                    }
                                                    if (bM10011c0 <= 255 && bM10011c0 >= 0 && i12 < 8 && (i12 != 0 || bM10011c0 != 0)) {
                                                        switch (i12) {
                                                            case 0:
                                                                j12 = bM10011c0;
                                                                j11 = j12;
                                                                break;
                                                            case 1:
                                                                j12 = (bM10011c0 << 8) + (j11 & 255);
                                                                j11 = j12;
                                                                break;
                                                            case 2:
                                                                j13 = bM10011c0 << 16;
                                                                j14 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                            case 3:
                                                                j13 = bM10011c0 << 24;
                                                                j14 = 16777215;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                            case 4:
                                                                j13 = bM10011c0 << c14;
                                                                j14 = 4294967295L;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                            case 5:
                                                                j13 = bM10011c0 << c13;
                                                                j14 = 1099511627775L;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                            case 6:
                                                                j13 = bM10011c0 << c12;
                                                                j14 = 281474976710655L;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                            case 7:
                                                                j13 = bM10011c0 << c11;
                                                                j14 = 72057594037927935L;
                                                                j11 = j13 + (j11 & j14);
                                                                break;
                                                        }
                                                        i13++;
                                                        i12++;
                                                    }
                                                } else if (i12 == 0) {
                                                    i13 = this.f7934R;
                                                } else {
                                                    this.f7936T = i12;
                                                    this.f7935S = i13;
                                                    i13++;
                                                }
                                            }
                                        }
                                    }
                                    if (j11 == 0) {
                                        j11 = -3750763034362895579L;
                                        int i25 = 0;
                                        while (true) {
                                            byte[] bArr3 = this.f7930N;
                                            byte b27 = bArr3[i13];
                                            if (b27 == 92) {
                                                this.f7648f = true;
                                                int i26 = i13 + 1;
                                                byte b28 = bArr3[i26];
                                                if (b28 == 117) {
                                                    byte b29 = bArr3[i13 + 2];
                                                    byte b31 = bArr3[i13 + 3];
                                                    byte b32 = bArr3[i13 + 4];
                                                    int i27 = i13 + 5;
                                                    cM10014i0 = JSONReader.m10014i0(b29, b31, b32, bArr3[i27]);
                                                    i26 = i27;
                                                } else if (b28 != 120) {
                                                    cM10014i0 = JSONReader.m10011c0(b28);
                                                } else {
                                                    int i28 = i13 + 3;
                                                    cM10014i0 = JSONReader.m10012f0(bArr3[i13 + 2], bArr3[i28]);
                                                    i26 = i28;
                                                }
                                                j11 = (cM10014i0 ^ j11) * 1099511628211L;
                                                i13 = i26 + 1;
                                            } else if (b27 == c15) {
                                                this.f7936T = i25;
                                                this.f7935S = i13;
                                                i13++;
                                            } else {
                                                if (b27 >= 0) {
                                                    i13++;
                                                } else {
                                                    switch ((b27 & 255) >> 4) {
                                                        case 12:
                                                        case 13:
                                                            byte b33 = bArr3[i13 + 1];
                                                            if ((b33 & 192) != 128) {
                                                                throw new JSONException("malformed input around byte " + i13);
                                                            }
                                                            b27 = (char) ((b33 & 63) | ((b27 & 31) << 6));
                                                            i13 += 2;
                                                            this.f7937U = false;
                                                            j11 = (j11 ^ b27) * 1099511628211L;
                                                            break;
                                                        case 14:
                                                            byte b34 = bArr3[i13 + 1];
                                                            byte b35 = bArr3[i13 + 2];
                                                            if ((b34 & 192) != 128 || (b35 & 192) != 128) {
                                                                break;
                                                            } else {
                                                                b27 = (char) ((b35 & 63) | ((b27 & 15) << 12) | ((b34 & 63) << 6));
                                                                i13 += 3;
                                                                this.f7937U = false;
                                                                break;
                                                            }
                                                            break;
                                                        default:
                                                            throw new JSONException("malformed input around byte " + i13);
                                                    }
                                                }
                                                j11 = (j11 ^ b27) * 1099511628211L;
                                            }
                                            i25++;
                                        }
                                    }
                                    b11 = this.f7930N[i13];
                                    while (b11 <= 32 && ((1 << b11) & JSONReader.f7637M) != 0) {
                                        i13++;
                                        b11 = this.f7930N[i13];
                                    }
                                    if (b11 != 58) {
                                        throw new JSONException(mo10047K0("expect ':', but " + ((int) b11)));
                                    }
                                    int i29 = i13 + 1;
                                    byte b36 = i29 == this.f7933Q ? (byte) 26 : this.f7930N[i29];
                                    while (b36 <= 32 && ((1 << b36) & JSONReader.f7637M) != 0) {
                                        i29++;
                                        b36 = this.f7930N[i29];
                                    }
                                    this.f7645c = i29 + 1;
                                    this.f7646d = (char) b36;
                                    return j11;
                                }
                                j11 = (b16 << 24) + (b15 << 16) + (b14 << 8) + b13;
                                this.f7936T = 4;
                                this.f7935S = i18;
                                i13 += 5;
                            } else {
                                j11 = (b15 << 16) + (b14 << 8) + b13;
                                this.f7936T = 3;
                                this.f7935S = i17;
                                i13 += 4;
                            }
                        } else {
                            j11 = (b14 << 8) + b13;
                            this.f7936T = 2;
                            this.f7935S = i16;
                            i13 += 3;
                        }
                    } else {
                        j11 = b13;
                        this.f7936T = 1;
                        this.f7935S = i15;
                        i13 += 2;
                    }
                    z11 = z12;
                }
                if (z11) {
                    i12 = 0;
                    while (true) {
                        if (i13 < this.f7933Q) {
                        }
                        i13++;
                        i12++;
                    }
                }
                if (j11 == 0) {
                }
                b11 = this.f7930N[i13];
                while (b11 <= 32) {
                    i13++;
                    b11 = this.f7930N[i13];
                }
                if (b11 != 58) {
                }
            } else {
                i11 = i13;
                z11 = z12;
            }
        } else {
            i11 = i13;
            z11 = z12;
            c11 = '8';
        }
        c12 = '0';
        c13 = '(';
        c14 = C34207e.f129636e;
        j11 = 0;
        i13 = i11;
        if (z11) {
        }
        if (j11 == 0) {
        }
        b11 = this.f7930N[i13];
        while (b11 <= 32) {
        }
        if (b11 != 58) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:73:0x014e, code lost:
    
        throw new com.alibaba.fastjson2.JSONException("error, offset " + r22.f7645c + ", char " + r22.f7646d);
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0194, code lost:
    
        r22.f7645c++;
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
    public void mo10137o3() {
        long j11;
        long j12;
        int i11;
        int i12;
        this.f7647e = false;
        char c11 = this.f7646d;
        char c12 = C36700v0.f136558b;
        if (c11 != '\"') {
            j11 = JSONReader.f7637M;
            j12 = 1;
            if (c11 == '+') {
                while (true) {
                    i11 = this.f7645c;
                    i12 = this.f7933Q;
                    if (i11 >= i12) {
                        byte[] bArr = this.f7930N;
                        int i13 = i11 + 1;
                        this.f7645c = i13;
                        char c13 = (char) bArr[i11];
                        this.f7646d = c13;
                        if (c13 != '}' && c13 != ']' && c13 != '{' && c13 != '[') {
                            if (c13 != c12 && c13 != '\'') {
                                if (c13 == ',') {
                                    this.f7647e = true;
                                    if (i13 >= i12) {
                                        this.f7646d = (char) 26;
                                        return;
                                    }
                                    this.f7646d = (char) bArr[i13];
                                    while (true) {
                                        char c14 = this.f7646d;
                                        if (c14 <= ' ' && ((1 << c14) & JSONReader.f7637M) != 0) {
                                            int i14 = this.f7645c + 1;
                                            this.f7645c = i14;
                                            if (i14 >= this.f7933Q) {
                                                this.f7646d = (char) 26;
                                                return;
                                            }
                                            this.f7646d = (char) this.f7930N[i14];
                                        }
                                    }
                                    this.f7645c++;
                                } else {
                                    c12 = C36700v0.f136558b;
                                }
                            }
                        }
                    } else {
                        this.f7646d = (char) 26;
                    }
                }
            } else if (c11 != 'S') {
                if (c11 == '[') {
                    mo10106g1();
                    int i15 = 0;
                    while (this.f7646d != ']') {
                        if (i15 != 0 && !this.f7647e) {
                            throw new JSONValidException("offset " + this.f7645c);
                        }
                        this.f7647e = false;
                        mo10137o3();
                        i15++;
                    }
                    mo10106g1();
                } else if (c11 != 'f' && c11 != 'n' && c11 != 't') {
                    if (c11 != '{') {
                        if (c11 != '-' && c11 != '.') {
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
                                    throw new JSONException("TODO : " + this.f7646d);
                            }
                        }
                        while (true) {
                            i11 = this.f7645c;
                            i12 = this.f7933Q;
                            if (i11 >= i12) {
                            }
                            c12 = C36700v0.f136558b;
                        }
                    } else {
                        mo10106g1();
                        while (this.f7646d != '}') {
                            mo10133n3();
                            mo10137o3();
                        }
                        mo10106g1();
                    }
                }
            } else {
                if (!mo10150s1()) {
                    throw new JSONException("error, offset " + this.f7645c + ", char " + this.f7646d);
                }
                mo10137o3();
            }
        } else {
            j11 = JSONReader.f7637M;
            j12 = 1;
            m10643z3();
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
        if (i16 >= this.f7933Q) {
            this.f7646d = (char) 26;
            return;
        }
        this.f7646d = (char) this.f7930N[i16];
        while (true) {
            char c16 = this.f7646d;
            if (c16 <= ' ' && ((j12 << c16) & j11) != 0) {
                int i17 = this.f7645c + 1;
                this.f7645c = i17;
                if (i17 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                    return;
                }
                this.f7646d = (char) this.f7930N[i17];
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
        if (i11 + 2 >= this.f7933Q || this.f7930N[i11] != 117) {
            return false;
        }
        mo10069U2();
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x0145, code lost:
    
        r25.f7936T = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0147, code lost:
    
        if (r3 != 26) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0149, code lost:
    
        r25.f7935S = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x014c, code lost:
    
        r25.f7935S = r8 - 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0152, code lost:
    
        r2 = r25.f7646d;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0154, code lost:
    
        if (r2 > ' ') goto L170;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015c, code lost:
    
        if (((1 << r2) & com.alibaba.fastjson2.JSONReader.f7637M) == 0) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x015e, code lost:
    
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
        this.f7934R = this.f7645c - 1;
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
                if (i12 <= this.f7933Q) {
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
                                                    byte[] bArr = this.f7930N;
                                                    int i13 = i12 + 1;
                                                    this.f7645c = i13;
                                                    char c22 = (char) bArr[i12];
                                                    this.f7646d = c22;
                                                    if (c22 != '\"' && c22 != ':' && c22 != '@' && c22 != '\\') {
                                                        if (c22 == 'u') {
                                                            int i14 = i12 + 2;
                                                            this.f7645c = i14;
                                                            byte b11 = bArr[i13];
                                                            int i15 = i12 + 3;
                                                            this.f7645c = i15;
                                                            byte b12 = bArr[i14];
                                                            int i16 = i12 + 4;
                                                            this.f7645c = i16;
                                                            byte b13 = bArr[i15];
                                                            this.f7645c = i12 + 5;
                                                            this.f7646d = JSONReader.m10014i0(b11, b12, b13, bArr[i16]);
                                                        } else if (c22 == 'x') {
                                                            int i17 = i12 + 2;
                                                            this.f7645c = i17;
                                                            byte b14 = bArr[i13];
                                                            this.f7645c = i12 + 3;
                                                            this.f7646d = JSONReader.m10012f0(b14, bArr[i17]);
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
                                                char c23 = this.f7646d;
                                                if (c23 > 127 || i11 >= 8 || (i11 == 0 && c23 == 0)) {
                                                    break;
                                                } else {
                                                    byte b15 = (byte) c23;
                                                    switch (i11) {
                                                        case 0:
                                                            j13 = b15;
                                                            break;
                                                        case 1:
                                                            j11 = b15 << 8;
                                                            j12 = 255;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 2:
                                                            j11 = b15 << 16;
                                                            j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 3:
                                                            j11 = b15 << 24;
                                                            j12 = 16777215;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 4:
                                                            j11 = b15 << 32;
                                                            j12 = 4294967295L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 5:
                                                            j11 = b15 << 40;
                                                            j12 = 1099511627775L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 6:
                                                            j11 = b15 << 48;
                                                            j12 = 281474976710655L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                        case 7:
                                                            j11 = b15 << 56;
                                                            j12 = 72057594037927935L;
                                                            j13 = j11 + (j13 & j12);
                                                            break;
                                                    }
                                                    int i18 = this.f7645c;
                                                    if (i18 >= this.f7933Q) {
                                                        c13 = 26;
                                                    } else {
                                                        byte[] bArr2 = this.f7930N;
                                                        this.f7645c = i18 + 1;
                                                        c13 = (char) bArr2[i18];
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
            this.f7645c = this.f7934R + 1;
            j13 = 0;
        }
        if (j13 == 0) {
            j13 = -3750763034362895579L;
            int i19 = 0;
            while (true) {
                c11 = this.f7646d;
                if (c11 == c19) {
                    this.f7648f = true;
                    byte[] bArr3 = this.f7930N;
                    int i21 = this.f7645c;
                    int i22 = i21 + 1;
                    this.f7645c = i22;
                    char c24 = (char) bArr3[i21];
                    this.f7646d = c24;
                    if (c24 != '\"' && c24 != ':' && c24 != '@' && c24 != c19) {
                        if (c24 == 'u') {
                            int i23 = i21 + 2;
                            this.f7645c = i23;
                            char c25 = (char) bArr3[i22];
                            int i24 = i21 + 3;
                            this.f7645c = i24;
                            char c26 = (char) bArr3[i23];
                            int i25 = i21 + 4;
                            this.f7645c = i25;
                            char c27 = (char) bArr3[i24];
                            this.f7645c = i21 + 5;
                            this.f7646d = JSONReader.m10014i0(c25, c26, c27, (char) bArr3[i25]);
                        } else if (c24 == 'x') {
                            int i26 = i21 + 2;
                            this.f7645c = i26;
                            char c28 = (char) bArr3[i22];
                            this.f7645c = i21 + 3;
                            this.f7646d = JSONReader.m10012f0(c28, (char) bArr3[i26]);
                        } else if (c24 != '*' && c24 != '+') {
                            switch (c24) {
                                case '-':
                                case '.':
                                case '/':
                                    break;
                                default:
                                    switch (c24) {
                                        case '<':
                                        case '=':
                                        case '>':
                                            break;
                                        default:
                                            this.f7646d = JSONReader.m10011c0(c24);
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
                                            if (i27 >= this.f7933Q) {
                                                c12 = 26;
                                            } else {
                                                byte[] bArr4 = this.f7930N;
                                                this.f7645c = i27 + 1;
                                                c12 = (char) bArr4[i27];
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
            this.f7936T = i19;
            if (c11 == 26) {
                this.f7935S = this.f7645c;
            } else {
                this.f7935S = this.f7645c - 1;
            }
            while (true) {
                char c29 = this.f7646d;
                if (c29 <= ' ' && ((1 << c29) & JSONReader.f7637M) != 0) {
                    mo10106g1();
                }
            }
        }
        if (this.f7646d == ':') {
            int i28 = this.f7645c;
            if (i28 == this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr5 = this.f7930N;
                this.f7645c = i28 + 1;
                this.f7646d = (char) bArr5[i28];
            }
            while (true) {
                char c31 = this.f7646d;
                if (c31 <= ' ' && ((1 << c31) & JSONReader.f7637M) != 0) {
                    int i29 = this.f7645c;
                    if (i29 == this.f7933Q) {
                        this.f7646d = (char) 26;
                        return j13;
                    }
                    byte[] bArr6 = this.f7930N;
                    this.f7645c = i29 + 1;
                    this.f7646d = (char) bArr6[i29];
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
        int i13 = this.f7933Q;
        if (i12 >= i13) {
            return false;
        }
        byte[] bArr = this.f7930N;
        if (bArr[i11] != 101 || bArr[i11 + 1] != 116) {
            return false;
        }
        int i14 = i11 + 2;
        this.f7645c = i14;
        if (i14 >= i13) {
            this.f7646d = (char) 26;
            return true;
        }
        this.f7645c = i11 + 3;
        this.f7646d = (char) bArr[i14];
        while (true) {
            char c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                return true;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7933Q) {
                this.f7646d = (char) 26;
                return true;
            }
            byte[] bArr2 = this.f7930N;
            this.f7645c = i15 + 1;
            this.f7646d = (char) bArr2[i15];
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
        float fM10402e;
        this.f7650h = false;
        char c12 = this.f7646d;
        if (c12 == '\"' || c12 == '\'') {
            byte[] bArr = this.f7930N;
            int i12 = this.f7645c;
            int i13 = i12 + 1;
            this.f7645c = i13;
            char c13 = (char) bArr[i12];
            this.f7646d = c13;
            if (c13 == c12) {
                if (i13 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i12 + 2;
                    this.f7646d = (char) bArr[i13];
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
            byte[] bArr2 = this.f7930N;
            this.f7645c = i14 + 1;
            this.f7646d = (char) bArr2[i14];
        } else if (c14 == '+') {
            byte[] bArr3 = this.f7930N;
            this.f7645c = i14 + 1;
            this.f7646d = (char) bArr3[i14];
        }
        this.f7653k = (byte) 1;
        while (true) {
            char c15 = this.f7646d;
            if (c15 < '0' || c15 > '9') {
                break;
            }
            int i15 = this.f7645c;
            if (i15 == this.f7933Q) {
                this.f7646d = (char) 26;
                this.f7645c = i15 + 1;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i15 + 1;
            this.f7646d = (char) bArr4[i15];
        }
        if (this.f7646d == '.') {
            this.f7653k = (byte) 2;
            byte[] bArr5 = this.f7930N;
            int i16 = this.f7645c;
            this.f7645c = i16 + 1;
            this.f7646d = (char) bArr5[i16];
            while (true) {
                char c16 = this.f7646d;
                if (c16 < '0' || c16 > '9') {
                    break;
                }
                this.f7655m = (byte) (this.f7655m + 1);
                int i17 = this.f7645c;
                if (i17 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    this.f7645c = i17 + 1;
                    break;
                }
                byte[] bArr6 = this.f7930N;
                this.f7645c = i17 + 1;
                this.f7646d = (char) bArr6[i17];
            }
        }
        char c17 = this.f7646d;
        if (c17 == 'e' || c17 == 'E') {
            byte[] bArr7 = this.f7930N;
            int i18 = this.f7645c;
            int i19 = i18 + 1;
            this.f7645c = i19;
            char c18 = (char) bArr7[i18];
            this.f7646d = c18;
            if (c18 == '-') {
                this.f7645c = i18 + 2;
                this.f7646d = (char) bArr7[i19];
                i11 = 0;
                z11 = true;
            } else {
                if (c18 == '+') {
                    this.f7645c = i18 + 2;
                    this.f7646d = (char) bArr7[i19];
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
                if (i21 == this.f7933Q) {
                    this.f7646d = (char) 26;
                    this.f7645c = i21 + 1;
                    break;
                }
                byte[] bArr8 = this.f7930N;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr8[i21];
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
                byte[] bArr9 = this.f7930N;
                int i23 = i22 + 1;
                this.f7645c = i23;
                if (bArr9[i22] == 117) {
                    int i24 = i22 + 2;
                    this.f7645c = i24;
                    if (bArr9[i23] == 108) {
                        int i25 = i22 + 3;
                        this.f7645c = i25;
                        if (bArr9[i24] == 108) {
                            this.f7650h = true;
                            if (i25 == this.f7933Q) {
                                this.f7646d = (char) 26;
                                this.f7645c = i22 + 4;
                            } else {
                                this.f7645c = i22 + 4;
                                this.f7646d = (char) bArr9[i25];
                            }
                            z12 = true;
                        }
                    }
                }
                z12 = false;
            } else {
                if (c21 == 't') {
                    byte[] bArr10 = this.f7930N;
                    int i26 = i22 + 1;
                    this.f7645c = i26;
                    if (bArr10[i22] == 114) {
                        int i27 = i22 + 2;
                        this.f7645c = i27;
                        if (bArr10[i26] == 117) {
                            int i28 = i22 + 3;
                            this.f7645c = i28;
                            if (bArr10[i27] == 101) {
                                if (i28 == this.f7933Q) {
                                    this.f7646d = (char) 26;
                                    this.f7645c = i22 + 4;
                                } else {
                                    this.f7645c = i22 + 4;
                                    this.f7646d = (char) bArr10[i28];
                                }
                                f11 = 1.0f;
                                z12 = true;
                            }
                        }
                    }
                } else if (c21 == 'f') {
                    byte[] bArr11 = this.f7930N;
                    int i29 = i22 + 1;
                    this.f7645c = i29;
                    if (bArr11[i22] == 97) {
                        int i31 = i22 + 2;
                        this.f7645c = i31;
                        if (bArr11[i29] == 108) {
                            int i32 = i22 + 3;
                            this.f7645c = i32;
                            if (bArr11[i31] == 115) {
                                int i33 = i22 + 4;
                                this.f7645c = i33;
                                if (bArr11[i32] == 101) {
                                    if (i33 == this.f7933Q) {
                                        this.f7646d = (char) 26;
                                        this.f7645c = i22 + 5;
                                    } else {
                                        this.f7645c = i22 + 5;
                                        this.f7646d = (char) bArr11[i33];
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
            if (i36 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr12 = this.f7930N;
                this.f7645c = i36 + 1;
                this.f7646d = (char) bArr12[i36];
            }
        }
        if (!z12) {
            if (strMo10101e3 != null) {
                try {
                    fM10402e = Float.parseFloat(strMo10101e3);
                } catch (NumberFormatException e11) {
                    throw new JSONException(m10045J0(), e11);
                }
            } else {
                fM10402e = C3845b.m10402e(this.f7930N, i14 - 1, i35);
            }
            f11 = fM10402e;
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
                if (i37 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr13 = this.f7930N;
                    this.f7645c = i37 + 1;
                    this.f7646d = (char) bArr13[i37];
                }
            }
        }
        while (true) {
            c11 = this.f7646d;
            if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                break;
            }
            int i38 = this.f7645c;
            if (i38 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr14 = this.f7930N;
                this.f7645c = i38 + 1;
                this.f7646d = (char) bArr14[i38];
            }
        }
        boolean z13 = c11 == ',';
        this.f7647e = z13;
        if (z13) {
            int i39 = this.f7645c;
            if (i39 >= this.f7933Q) {
                this.f7646d = (char) 26;
                return f11;
            }
            byte[] bArr15 = this.f7930N;
            this.f7645c = i39 + 1;
            this.f7646d = (char) bArr15[i39];
            while (true) {
                char c23 = this.f7646d;
                if (c23 > ' ' || ((1 << c23) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i41 = this.f7645c;
                if (i41 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr16 = this.f7930N;
                    this.f7645c = i41 + 1;
                    this.f7646d = (char) bArr16[i41];
                }
            }
        }
        return f11;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0100 A[FALL_THROUGH] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String mo10156u0() {
        int i11;
        int i12 = this.f7935S;
        int i13 = this.f7934R;
        int i14 = i12 - i13;
        if (!this.f7648f) {
            return new String(this.f7930N, i13, i14, this.f7937U ? StandardCharsets.US_ASCII : StandardCharsets.UTF_8);
        }
        char[] cArr = new char[this.f7936T];
        int i15 = 0;
        while (i13 < this.f7935S) {
            byte[] bArr = this.f7930N;
            byte bM10014i0 = bArr[i13];
            if (bM10014i0 < 0) {
                switch ((bM10014i0 & 255) >> 4) {
                    case 12:
                    case 13:
                        byte b11 = bArr[i13 + 1];
                        if ((b11 & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i13);
                        }
                        i11 = (b11 & 63) | ((bM10014i0 & 31) << 6);
                        i13 += 2;
                        break;
                    case 14:
                        byte b12 = bArr[i13 + 1];
                        int i16 = i13 + 2;
                        byte b13 = bArr[i16];
                        if ((b12 & 192) != 128 || (b13 & 192) != 128) {
                            throw new JSONException("malformed input around byte " + i16);
                        }
                        i11 = (b13 & 63) | ((bM10014i0 & 15) << 12) | ((b12 & 63) << 6);
                        i13 += 3;
                        break;
                        break;
                    default:
                        throw new JSONException("malformed input around byte " + i13);
                }
                cArr[i15] = (char) i11;
            } else {
                if (bM10014i0 == 92) {
                    int i17 = i13 + 1;
                    byte b14 = (char) bArr[i17];
                    if (b14 == 34 || b14 == 58 || b14 == 64 || b14 == 92) {
                        i13 = i17;
                        bM10014i0 = b14;
                    } else if (b14 == 117) {
                        byte b15 = bArr[i13 + 2];
                        byte b16 = bArr[i13 + 3];
                        byte b17 = bArr[i13 + 4];
                        i13 += 5;
                        bM10014i0 = JSONReader.m10014i0(b15, b16, b17, bArr[i13]);
                    } else if (b14 == 120) {
                        byte b18 = bArr[i13 + 2];
                        i13 += 3;
                        bM10014i0 = JSONReader.m10012f0(b18, bArr[i13]);
                    } else if (b14 != 42 && b14 != 43) {
                        switch (b14) {
                            default:
                                switch (b14) {
                                    case 60:
                                    case 61:
                                    case 62:
                                        break;
                                    default:
                                        bM10014i0 = JSONReader.m10011c0(b14);
                                        i13 = i17;
                                        break;
                                }
                            case 45:
                            case 46:
                            case 47:
                                break;
                        }
                    }
                } else if (bM10014i0 == 34) {
                    return new String(cArr);
                }
                cArr[i15] = (char) bM10014i0;
                i13++;
            }
            i15++;
        }
        return new String(cArr);
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: u2 */
    public boolean mo10157u2() {
        char c11;
        char c12;
        if (this.f7646d == 'n') {
            byte[] bArr = this.f7930N;
            int i11 = this.f7645c;
            if (bArr[i11] == 117 && bArr[i11 + 1] == 108 && bArr[i11 + 2] == 108) {
                if (i11 + 3 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7646d = (char) bArr[i11 + 3];
                }
                this.f7645c = i11 + 4;
                while (true) {
                    c11 = this.f7646d;
                    if (c11 > ' ' || ((1 << c11) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i12 = this.f7645c;
                    if (i12 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr2 = this.f7930N;
                        this.f7645c = i12 + 1;
                        this.f7646d = (char) bArr2[i12];
                    }
                }
                boolean z11 = c11 == ',';
                this.f7647e = z11;
                if (z11) {
                    int i13 = this.f7645c;
                    if (i13 == this.f7933Q) {
                        c12 = 26;
                    } else {
                        byte[] bArr3 = this.f7930N;
                        this.f7645c = i13 + 1;
                        c12 = (char) bArr3[i13];
                    }
                    this.f7646d = c12;
                    while (true) {
                        char c13 = this.f7646d;
                        if (c13 > ' ' || ((1 << c13) & JSONReader.f7637M) == 0) {
                            break;
                        }
                        int i14 = this.f7645c;
                        if (i14 >= this.f7933Q) {
                            this.f7646d = (char) 26;
                        } else {
                            byte[] bArr4 = this.f7930N;
                            this.f7645c = i14 + 1;
                            this.f7646d = (char) bArr4[i14];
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
    public Integer mo10164w2() {
        char c11;
        boolean z11;
        boolean z12;
        char c12;
        int i11 = this.f7645c;
        char c13 = this.f7646d;
        if (c13 == '\"' || c13 == '\'') {
            byte[] bArr = this.f7930N;
            int i12 = i11 + 1;
            this.f7645c = i12;
            char c14 = (char) bArr[i11];
            this.f7646d = c14;
            if (c14 == c13) {
                if (i12 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i11 + 2;
                    this.f7646d = (char) bArr[i12];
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
            byte[] bArr2 = this.f7930N;
            int i13 = this.f7645c;
            this.f7645c = i13 + 1;
            this.f7646d = (char) bArr2[i13];
            z11 = true;
        } else {
            if (c15 == '+') {
                byte[] bArr3 = this.f7930N;
                int i14 = this.f7645c;
                this.f7645c = i14 + 1;
                this.f7646d = (char) bArr3[i14];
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
            if (i17 == this.f7933Q) {
                this.f7646d = (char) 26;
                this.f7645c = i17 + 1;
                i15 = i16;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i17 + 1;
            this.f7646d = (char) bArr4[i17];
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
            if (i18 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr5 = this.f7930N;
                this.f7645c = i18 + 1;
                this.f7646d = (char) bArr5[i18];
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
            if (i19 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr6 = this.f7930N;
                this.f7645c = i19 + 1;
                this.f7646d = (char) bArr6[i19];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i21 = this.f7645c;
            if (i21 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr7 = this.f7930N;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr7[i21];
            }
        }
        boolean z13 = c12 == ',';
        this.f7647e = z13;
        if (z13) {
            int i22 = this.f7645c;
            if (i22 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr8 = this.f7930N;
                this.f7645c = i22 + 1;
                this.f7646d = (char) bArr8[i22];
                while (true) {
                    char c19 = this.f7646d;
                    if (c19 > ' ' || ((1 << c19) & JSONReader.f7637M) == 0) {
                        break;
                    }
                    int i23 = this.f7645c;
                    if (i23 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr9 = this.f7930N;
                        this.f7645c = i23 + 1;
                        this.f7646d = (char) bArr9[i23];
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
    public final int mo10167x2() {
        char c11;
        boolean z11;
        boolean z12;
        char c12;
        char c13;
        char c14;
        int i11 = this.f7645c;
        char c15 = this.f7646d;
        if (c15 == '\"' || c15 == '\'') {
            byte[] bArr = this.f7930N;
            this.f7645c = i11 + 1;
            this.f7646d = (char) bArr[i11];
            c11 = c15;
        } else {
            c11 = 0;
        }
        char c16 = this.f7646d;
        if (c16 == '-') {
            byte[] bArr2 = this.f7930N;
            int i12 = this.f7645c;
            this.f7645c = i12 + 1;
            this.f7646d = (char) bArr2[i12];
            z11 = true;
        } else {
            if (c16 == '+') {
                byte[] bArr3 = this.f7930N;
                int i13 = this.f7645c;
                this.f7645c = i13 + 1;
                this.f7646d = (char) bArr3[i13];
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
            if (i16 == this.f7933Q) {
                this.f7646d = (char) 26;
                i14 = i15;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i16 + 1;
            this.f7646d = (char) bArr4[i16];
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
                throw new JSONException("int overflow, value " + bigIntegerM10149s0.toString());
            }
        }
        if (c11 != 0) {
            int i17 = i11 + 1;
            int i18 = this.f7645c;
            this.f7650h = i17 == i18;
            if (i18 == this.f7933Q) {
                c14 = 26;
            } else {
                byte[] bArr5 = this.f7930N;
                this.f7645c = i18 + 1;
                c14 = (char) bArr5[i18];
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
            if (i19 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr6 = this.f7930N;
                this.f7645c = i19 + 1;
                this.f7646d = (char) bArr6[i19];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i21 = this.f7645c;
            if (i21 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr7 = this.f7930N;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr7[i21];
            }
        }
        boolean z13 = c12 == ',';
        this.f7647e = z13;
        if (z13) {
            int i22 = this.f7645c;
            if (i22 == this.f7933Q) {
                c13 = 26;
            } else {
                byte[] bArr8 = this.f7930N;
                this.f7645c = i22 + 1;
                c13 = (char) bArr8[i22];
            }
            this.f7646d = c13;
            while (true) {
                char c21 = this.f7646d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i23 = this.f7645c;
                if (i23 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr9 = this.f7930N;
                    this.f7645c = i23 + 1;
                    this.f7646d = (char) bArr9[i23];
                }
            }
        }
        return z11 ? -i14 : i14;
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x00aa, code lost:
    
        r16 = 0;
     */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: y2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Long mo10170y2() {
        char c11;
        boolean z11;
        long j11;
        boolean z12;
        char c12;
        int i11 = this.f7645c;
        char c13 = this.f7646d;
        if (c13 == '\"' || c13 == '\'') {
            byte[] bArr = this.f7930N;
            int i12 = i11 + 1;
            this.f7645c = i12;
            char c14 = (char) bArr[i11];
            this.f7646d = c14;
            if (c14 == c13) {
                if (i12 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i11 + 2;
                    this.f7646d = (char) bArr[i12];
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
            byte[] bArr2 = this.f7930N;
            int i13 = this.f7645c;
            int i14 = i13 + 1;
            this.f7645c = i14;
            char c16 = (char) bArr2[i13];
            this.f7646d = c16;
            if (c16 == c11) {
                if (i14 == this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    this.f7645c = i13 + 2;
                    this.f7646d = (char) bArr2[i14];
                }
                mo10119k1(',');
                return null;
            }
            z11 = true;
        } else {
            if (c15 == '+') {
                byte[] bArr3 = this.f7930N;
                int i15 = this.f7645c;
                this.f7645c = i15 + 1;
                this.f7646d = (char) bArr3[i15];
            }
            z11 = false;
        }
        long j12 = 0;
        while (true) {
            char c17 = this.f7646d;
            if (c17 < '0' || c17 > '9') {
                break;
            }
            j11 = 0;
            long j13 = (10 * j12) + (c17 - '0');
            if (j13 < j12) {
                z12 = true;
                break;
            }
            int i16 = this.f7645c;
            if (i16 == this.f7933Q) {
                this.f7646d = (char) 26;
                j12 = j13;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i16 + 1;
            this.f7646d = (char) bArr4[i16];
            j12 = j13;
        }
        z12 = false;
        char c18 = this.f7646d;
        if (c18 == '.' || c18 == 'e' || c18 == 'E' || c18 == 't' || c18 == 'f' || c18 == 'n' || c18 == '{' || c18 == '[' || z12 || !(c11 == 0 || c18 == c11)) {
            this.f7645c = i11;
            this.f7646d = c13;
            mo10081Y2();
            return m10163w0();
        }
        if (c11 != 0) {
            int i17 = this.f7645c;
            if (i17 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr5 = this.f7930N;
                this.f7645c = i17 + 1;
                this.f7646d = (char) bArr5[i17];
            }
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
            int i18 = this.f7645c;
            if (i18 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr6 = this.f7930N;
                this.f7645c = i18 + 1;
                this.f7646d = (char) bArr6[i18];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == j11) {
                break;
            }
            int i19 = this.f7645c;
            if (i19 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr7 = this.f7930N;
                this.f7645c = i19 + 1;
                this.f7646d = (char) bArr7[i19];
            }
        }
        boolean z13 = c12 == ',';
        this.f7647e = z13;
        if (z13) {
            int i21 = this.f7645c;
            if (i21 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr8 = this.f7930N;
                this.f7645c = i21 + 1;
                this.f7646d = (char) bArr8[i21];
                while (true) {
                    char c21 = this.f7646d;
                    if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == j11) {
                        break;
                    }
                    int i22 = this.f7645c;
                    if (i22 >= this.f7933Q) {
                        this.f7646d = (char) 26;
                    } else {
                        byte[] bArr9 = this.f7930N;
                        this.f7645c = i22 + 1;
                        this.f7646d = (char) bArr9[i22];
                    }
                }
            }
        }
        if (z11) {
            j12 = -j12;
        }
        return Long.valueOf(j12);
    }

    /* renamed from: y3 */
    public void mo10642y3() {
        String str;
        int i11;
        byte b11 = this.f7646d;
        int i12 = this.f7645c;
        this.f7649g = false;
        int i13 = i12;
        int i14 = 0;
        boolean z11 = true;
        while (true) {
            byte[] bArr = this.f7930N;
            byte b12 = bArr[i13];
            if (b12 == 92) {
                this.f7649g = true;
                int i15 = i13 + 1;
                byte b13 = bArr[i15];
                if (b13 == 117) {
                    i15 = i13 + 5;
                } else if (b13 == 120) {
                    i15 = i13 + 3;
                }
                i13 = i15 + 1;
            } else if (b12 < 0) {
                switch ((b12 & 255) >> 4) {
                    case 12:
                    case 13:
                        i13 += 2;
                        break;
                    case 14:
                        i13 += 3;
                        break;
                    default:
                        if ((b12 >> 3) != -2) {
                            throw new JSONException("malformed input around byte " + i13);
                        }
                        i13 += 4;
                        i14++;
                        break;
                }
                z11 = false;
            } else {
                if (b12 == b11) {
                    if (this.f7649g) {
                        char[] cArr = new char[i14];
                        int i16 = 0;
                        while (true) {
                            byte[] bArr2 = this.f7930N;
                            byte b14 = bArr2[i12];
                            if (b14 == 92) {
                                int i17 = i12 + 1;
                                byte bM10014i0 = bArr2[i17];
                                if (bM10014i0 != 34 && bM10014i0 != 92) {
                                    if (bM10014i0 == 117) {
                                        byte b15 = bArr2[i12 + 2];
                                        byte b16 = bArr2[i12 + 3];
                                        byte b17 = bArr2[i12 + 4];
                                        i11 = i12 + 5;
                                        bM10014i0 = JSONReader.m10014i0(b15, b16, b17, bArr2[i11]);
                                    } else if (bM10014i0 != 120) {
                                        bM10014i0 = JSONReader.m10011c0(bM10014i0);
                                    } else {
                                        byte b18 = bArr2[i12 + 2];
                                        i11 = i12 + 3;
                                        bM10014i0 = JSONReader.m10012f0(b18, bArr2[i11]);
                                    }
                                    i17 = i11;
                                }
                                cArr[i16] = (char) bM10014i0;
                                i12 = i17 + 1;
                            } else if (b14 == 34) {
                                str = new String(cArr);
                                i13 = i12;
                            } else if (b14 >= 0) {
                                cArr[i16] = (char) b14;
                                i12++;
                            } else {
                                switch ((b14 & 255) >> 4) {
                                    case 12:
                                    case 13:
                                        int i18 = i12 + 1;
                                        i12 += 2;
                                        cArr[i16] = (char) ((bArr2[i18] & 63) | ((b14 & 31) << 6));
                                        break;
                                    case 14:
                                        int i19 = i12 + 2;
                                        byte b19 = bArr2[i12 + 1];
                                        i12 += 3;
                                        cArr[i16] = (char) ((bArr2[i19] & 63) | ((b14 & 15) << 12) | ((b19 & 63) << 6));
                                        break;
                                    default:
                                        if ((b14 >> 3) != -2) {
                                            throw new JSONException("malformed input around byte " + i12);
                                        }
                                        byte b21 = bArr2[i12 + 1];
                                        int i21 = i12 + 3;
                                        byte b22 = bArr2[i12 + 2];
                                        i12 += 4;
                                        byte b23 = bArr2[i21];
                                        int i22 = (((b14 << 18) ^ (b21 << 12)) ^ (b22 << 6)) ^ (3678080 ^ b23);
                                        if ((b21 & 192) != 128 || (b22 & 192) != 128 || (b23 & 192) != 128 || i22 < 65536 || i22 >= 1114112) {
                                            break;
                                        } else {
                                            int i23 = i16 + 1;
                                            cArr[i16] = (char) ((i22 >>> 10) + C38219j1.f141063d);
                                            cArr[i23] = (char) ((i22 & 1023) + C38219j1.f141064e);
                                            i16 = i23;
                                            break;
                                        }
                                }
                            }
                            i16++;
                        }
                        throw new JSONException("malformed input around byte " + i12);
                    }
                    if (z11) {
                        int i24 = this.f7645c;
                        str = new String(bArr, i24, i13 - i24, StandardCharsets.US_ASCII);
                    } else {
                        int i25 = this.f7645c;
                        str = new String(bArr, i25, i13 - i25, StandardCharsets.UTF_8);
                    }
                    int i26 = i13 + 1;
                    byte b24 = this.f7930N[i26];
                    while (b24 <= 32 && ((1 << b24) & JSONReader.f7637M) != 0) {
                        i26++;
                        b24 = this.f7930N[i26];
                    }
                    this.f7647e = b24 == 44;
                    if (b24 == 44) {
                        this.f7645c = i26 + 1;
                        mo10106g1();
                    } else {
                        this.f7645c = i26 + 1;
                        this.f7646d = (char) b24;
                    }
                    this.f7660r = str;
                    return;
                }
                i13++;
            }
            i14++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00fc A[RETURN] */
    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: z0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long mo10171z0() {
        byte b11;
        int i11;
        int i12;
        byte bM10011c0;
        int i13;
        byte bM10014i0;
        byte b12;
        byte b13;
        long j11;
        long j12;
        int i14 = this.f7934R;
        boolean z11 = C3885l.f7888f;
        byte b14 = InterfaceC3877j.a.f7864w0;
        byte b15 = 92;
        if (z11) {
            int i15 = 0;
            long j13 = 0;
            while (i14 < this.f7933Q) {
                byte[] bArr = this.f7930N;
                byte bM10014i02 = bArr[i14];
                if (bM10014i02 == b15) {
                    int i16 = i14 + 1;
                    byte b16 = bArr[i16];
                    if (b16 == 117) {
                        byte b17 = bArr[i14 + 2];
                        byte b18 = bArr[i14 + 3];
                        byte b19 = bArr[i14 + 4];
                        i14 += 5;
                        bM10014i02 = JSONReader.m10014i0(b17, b18, b19, bArr[i14]);
                    } else if (b16 != b14) {
                        bM10014i02 = JSONReader.m10011c0(b16);
                        i14 = i16;
                    } else {
                        byte b21 = bArr[i14 + 2];
                        i14 += 3;
                        bM10014i02 = JSONReader.m10012f0(b21, bArr[i14]);
                    }
                } else if (bM10014i02 == -61 || bM10014i02 == -62) {
                    i14++;
                    bM10014i02 = (char) ((bArr[i14] & 63) | ((bM10014i02 & 31) << 6));
                } else {
                    if (bM10014i02 == 34) {
                    }
                    if (j13 != 0) {
                        return j13;
                    }
                }
                if (i15 >= 8 || bM10014i02 > 255 || bM10014i02 < 0 || (i15 == 0 && bM10014i02 == 0)) {
                    i14 = this.f7934R;
                    j13 = 0;
                    if (j13 != 0) {
                    }
                } else {
                    if ((bM10014i02 != 95 && bM10014i02 != 45) || (b13 = this.f7930N[i14 + 1]) == 34 || b13 == 39 || b13 == bM10014i02) {
                        if (bM10014i02 >= 65 && bM10014i02 <= 90) {
                            bM10014i02 = (char) (bM10014i02 + ISO7816.INS_VERIFY_20);
                        }
                        switch (i15) {
                            case 0:
                                j13 = bM10014i02;
                                break;
                            case 1:
                                j11 = bM10014i02 << 8;
                                j12 = 255;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 2:
                                j11 = bM10014i02 << 16;
                                j12 = WebSocketProtocol.PAYLOAD_SHORT_MAX;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 3:
                                j11 = bM10014i02 << 24;
                                j12 = 16777215;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 4:
                                j11 = bM10014i02 << 32;
                                j12 = 4294967295L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 5:
                                j11 = bM10014i02 << 40;
                                j12 = 1099511627775L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 6:
                                j11 = bM10014i02 << 48;
                                j12 = 281474976710655L;
                                j13 = (j13 & j12) + j11;
                                break;
                            case 7:
                                j11 = bM10014i02 << 56;
                                j12 = 72057594037927935L;
                                j13 = (j13 & j12) + j11;
                                break;
                        }
                        i15++;
                    }
                    i14++;
                    b14 = InterfaceC3877j.a.f7864w0;
                    b15 = 92;
                }
            }
            if (j13 != 0) {
            }
        }
        long j14 = -3750763034362895579L;
        if (this.f7937U && !this.f7648f) {
            for (int i17 = this.f7934R; i17 < this.f7935S; i17++) {
                byte[] bArr2 = this.f7930N;
                byte b22 = (char) bArr2[i17];
                if (b22 >= 65 && b22 <= 90) {
                    b22 = (char) (b22 + ISO7816.INS_VERIFY_20);
                }
                if ((b22 != 95 && b22 != 45) || (b12 = bArr2[i17 + 1]) == 34 || b12 == 39 || b12 == b22) {
                    j14 = (b22 ^ j14) * 1099511628211L;
                }
            }
            return j14;
        }
        while (true) {
            byte[] bArr3 = this.f7930N;
            byte b23 = bArr3[i14];
            if (b23 == 92) {
                int i18 = i14 + 1;
                char c11 = (char) bArr3[i18];
                if (c11 == 'u') {
                    byte b24 = bArr3[i14 + 2];
                    byte b25 = bArr3[i14 + 3];
                    byte b26 = bArr3[i14 + 4];
                    i13 = i14 + 5;
                    bM10014i0 = JSONReader.m10014i0(b24, b25, b26, bArr3[i13]);
                } else if (c11 != 'x') {
                    bM10011c0 = JSONReader.m10011c0(c11);
                    i12 = i18 + 1;
                } else {
                    byte b27 = bArr3[i14 + 2];
                    i13 = i14 + 3;
                    bM10014i0 = JSONReader.m10012f0(b27, bArr3[i13]);
                }
                i18 = i13;
                bM10011c0 = bM10014i0;
                i12 = i18 + 1;
            } else {
                if (b23 == 34) {
                    return j14;
                }
                if (b23 >= 0) {
                    if (b23 >= 65 && b23 <= 90) {
                        b23 = (char) (b23 + ISO7816.INS_VERIFY_20);
                    }
                    byte b28 = b23;
                    i12 = i14 + 1;
                    bM10011c0 = b28;
                } else {
                    switch ((b23 & 255) >> 4) {
                        case 12:
                        case 13:
                            b11 = (char) ((bArr3[i14 + 1] & 63) | ((b23 & 31) << 6));
                            i11 = i14 + 2;
                            break;
                        case 14:
                            b11 = (char) ((bArr3[i14 + 2] & 63) | ((b23 & 15) << 12) | ((bArr3[i14 + 1] & 63) << 6));
                            i11 = i14 + 3;
                            break;
                        default:
                            throw new JSONException("malformed input around byte " + i14);
                    }
                    i12 = i11;
                    bM10011c0 = b11;
                }
            }
            if (bM10011c0 != 95) {
                j14 = (bM10011c0 ^ j14) * 1099511628211L;
            }
            i14 = i12;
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
    public final long mo10172z2() {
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
            byte[] bArr = this.f7930N;
            this.f7645c = i11 + 1;
            this.f7646d = (char) bArr[i11];
            c11 = c15;
        } else {
            c11 = 0;
        }
        char c16 = this.f7646d;
        if (c16 == '-') {
            byte[] bArr2 = this.f7930N;
            int i12 = this.f7645c;
            this.f7645c = i12 + 1;
            this.f7646d = (char) bArr2[i12];
            z11 = true;
        } else {
            if (c16 == '+') {
                byte[] bArr3 = this.f7930N;
                int i13 = this.f7645c;
                this.f7645c = i13 + 1;
                this.f7646d = (char) bArr3[i13];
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
            if (i14 == this.f7933Q) {
                this.f7646d = (char) 26;
                j11 = j12;
                break;
            }
            byte[] bArr4 = this.f7930N;
            this.f7645c = i14 + 1;
            this.f7646d = (char) bArr4[i14];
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
            if (i16 == this.f7933Q) {
                c14 = 26;
            } else {
                byte[] bArr5 = this.f7930N;
                this.f7645c = i16 + 1;
                c14 = (char) bArr5[i16];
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
            if (i17 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr6 = this.f7930N;
                this.f7645c = i17 + 1;
                this.f7646d = (char) bArr6[i17];
            }
        }
        while (true) {
            c12 = this.f7646d;
            if (c12 > ' ' || ((1 << c12) & JSONReader.f7637M) == 0) {
                break;
            }
            int i18 = this.f7645c;
            if (i18 >= this.f7933Q) {
                this.f7646d = (char) 26;
            } else {
                byte[] bArr7 = this.f7930N;
                this.f7645c = i18 + 1;
                this.f7646d = (char) bArr7[i18];
            }
        }
        boolean z14 = c12 == ',';
        this.f7647e = z14;
        if (z14) {
            int i19 = this.f7645c;
            if (i19 == this.f7933Q) {
                c13 = 26;
            } else {
                byte[] bArr8 = this.f7930N;
                this.f7645c = i19 + 1;
                c13 = (char) bArr8[i19];
            }
            this.f7646d = c13;
            while (true) {
                char c21 = this.f7646d;
                if (c21 > ' ' || ((1 << c21) & JSONReader.f7637M) == 0) {
                    break;
                }
                int i21 = this.f7645c;
                if (i21 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                } else {
                    byte[] bArr9 = this.f7930N;
                    this.f7645c = i21 + 1;
                    this.f7646d = (char) bArr9[i21];
                }
            }
        }
        return z12 ? -j11 : j11;
    }

    /* renamed from: z3 */
    public void m10643z3() {
        int i11;
        byte b11;
        byte b12 = this.f7646d;
        while (true) {
            i11 = this.f7645c;
            if (i11 + 4 >= this.f7933Q) {
                break;
            }
            int i12 = i11 + 4;
            byte[] bArr = this.f7930N;
            if (i12 >= bArr.length) {
                break;
            }
            byte b13 = bArr[i11];
            byte b14 = bArr[i11 + 1];
            byte b15 = bArr[i11 + 2];
            byte b16 = bArr[i11 + 3];
            if (b13 == 92 || b14 == 92 || b15 == 92 || b16 == 92 || b13 == 34 || b14 == 34 || b15 == 34 || b16 == 34) {
                break;
            } else {
                this.f7645c = i11 + 4;
            }
        }
        byte[] bArr2 = this.f7930N;
        this.f7645c = i11 + 1;
        byte b17 = bArr2[i11];
        while (true) {
            if (b17 != 92) {
                if (b17 != b12) {
                    int i13 = this.f7645c;
                    if (i13 >= this.f7933Q) {
                        break;
                    }
                    byte[] bArr3 = this.f7930N;
                    this.f7645c = i13 + 1;
                    b17 = bArr3[i13];
                } else {
                    int i14 = this.f7645c;
                    if (i14 < this.f7933Q) {
                        byte[] bArr4 = this.f7930N;
                        this.f7645c = i14 + 1;
                        b11 = bArr4[i14];
                    }
                }
            } else {
                byte[] bArr5 = this.f7930N;
                int i15 = this.f7645c;
                int i16 = i15 + 1;
                this.f7645c = i16;
                byte b18 = bArr5[i15];
                if (b18 == 92 || b18 == 34) {
                    this.f7645c = i15 + 2;
                    b17 = bArr5[i16];
                } else if (b18 == 117) {
                    this.f7645c = i15 + 6;
                    b17 = bArr5[i15 + 5];
                } else {
                    JSONReader.m10011c0(b18);
                    b17 = b18;
                }
            }
        }
        b11 = 26;
        while (b11 <= 32 && ((1 << b11) & JSONReader.f7637M) != 0) {
            byte[] bArr6 = this.f7930N;
            int i17 = this.f7645c;
            this.f7645c = i17 + 1;
            b11 = bArr6[i17];
        }
        boolean z11 = b11 == 44;
        this.f7647e = z11;
        if (z11) {
            int i18 = this.f7645c;
            if (i18 >= this.f7933Q) {
                this.f7646d = (char) 26;
                return;
            }
            b11 = this.f7930N[i18];
            while (b11 <= 32 && ((1 << b11) & JSONReader.f7637M) != 0) {
                int i19 = this.f7645c + 1;
                this.f7645c = i19;
                if (i19 >= this.f7933Q) {
                    this.f7646d = (char) 26;
                    return;
                }
                b11 = this.f7930N[i19];
            }
            this.f7645c++;
        }
        this.f7646d = (char) b11;
    }

    @Override // com.alibaba.fastjson2.JSONReader
    /* renamed from: t2 */
    public byte[] mo10154t2() {
        byte[] bArr;
        int i11;
        int i12;
        char c11;
        byte b11;
        mo10106g1();
        if (this.f7646d == '\'') {
            int i13 = this.f7645c;
            this.f7645c = i13 + 1;
            while (true) {
                bArr = this.f7930N;
                i11 = this.f7645c;
                i12 = i11 + 1;
                this.f7645c = i12;
                c11 = (char) bArr[i11];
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
                this.f7646d = (char) bArr[i12];
                int i15 = (i14 - i13) - 2;
                if (i15 == 0) {
                    return new byte[0];
                }
                if (i15 % 2 == 0) {
                    int i16 = i15 / 2;
                    byte[] bArr2 = new byte[i16];
                    for (int i17 = 0; i17 < i16; i17++) {
                        byte[] bArr3 = this.f7930N;
                        int i18 = (i17 * 2) + i13;
                        byte b12 = bArr3[i18];
                        byte b13 = bArr3[i18 + 1];
                        byte b14 = 55;
                        if (b12 <= 57) {
                            b11 = 48;
                        } else {
                            b11 = 55;
                        }
                        int i19 = b12 - b11;
                        if (b13 <= 57) {
                            b14 = 48;
                        }
                        bArr2[i17] = (byte) ((b13 - b14) | (i19 << 4));
                    }
                    mo10119k1(',');
                    return bArr2;
                }
                throw new JSONException("illegal state. " + i15);
            }
            throw new JSONException("illegal state. " + this.f7646d);
        }
        throw new JSONException("illegal state. " + this.f7646d);
    }

    public C3899o1(JSONReader.C3837b c3837b, byte[] bArr, int i11, int i12) {
        super(c3837b);
        this.f7940X = -1;
        this.f7930N = bArr;
        this.f7645c = i11;
        this.f7931O = i12;
        this.f7939W = null;
        this.f7932P = i11;
        this.f7933Q = i12 + i11;
        mo10106g1();
        while (this.f7646d == '/') {
            mo10106g1();
            if (this.f7646d == '/') {
                mo10129m3();
            } else {
                throw new JSONException("input not support " + this.f7646d + ", offset " + i11);
            }
        }
    }
}
