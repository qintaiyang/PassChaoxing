package com.ksy.statlibrary.util;

import com.alibaba.fastjson2.InterfaceC3877j;
import p563f2.C32947a;
import uy.C40588c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class Base64Code {
    private static final char[] ENCODE_MAP = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_".toCharArray();
    private static final byte[] DECODE_MAP = new byte[128];

    public static byte[] decode(String str) {
        byte[] bArr = new byte[decodeLength(str)];
        decode(str, bArr, 0);
        return bArr;
    }

    public static String encode(byte[] bArr) {
        return encode(bArr, 0, bArr.length);
    }

    static {
        for (byte b11 = 0; b11 < 64; b11 = (byte) (b11 + 1)) {
            DECODE_MAP[ENCODE_MAP[b11]] = b11;
        }
        byte[] bArr = DECODE_MAP;
        bArr[43] = 62;
        bArr[47] = 63;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String encode(byte[] bArr, int i11, int i12) {
        int i13;
        int i14;
        char c11;
        StringBuilder sb2 = new StringBuilder(i12 * 3);
        int i15 = i11;
        while (true) {
            int i16 = i11 + i12;
            if (i15 >= i16) {
                return sb2.toString();
            }
            byte b11 = bArr[i15];
            int i17 = (b11 & C40588c.f148091l) >> 2;
            int i18 = (b11 & 3) << 4;
            int i19 = i15 + 1;
            int i21 = 0;
            if (i19 < i16) {
                byte b12 = bArr[i19];
                i14 = (b12 & InterfaceC3877j.a.f7822b0) >> 4;
                i13 = (b12 & 15) << 2;
            } else {
                i13 = 0;
                i14 = 0;
            }
            int i22 = i15 + 2;
            if (i22 < i16) {
                byte b13 = bArr[i22];
                c11 = b13 & 63 ? 1 : 0;
                i21 = (b13 & 192) >> 6;
            } else {
                c11 = 0;
            }
            if (i22 < i16) {
                char[] cArr = ENCODE_MAP;
                sb2.append(cArr[i17]);
                sb2.append(cArr[i18 | i14]);
                sb2.append(cArr[i13 | i21]);
                sb2.append(cArr[c11]);
            } else if (i19 < i16) {
                char[] cArr2 = ENCODE_MAP;
                sb2.append(cArr2[i17]);
                sb2.append(cArr2[i18 | i14]);
                sb2.append(cArr2[i13]);
                sb2.append(C32947a.f126952h);
            } else {
                char[] cArr3 = ENCODE_MAP;
                sb2.append(cArr3[i17]);
                sb2.append(cArr3[i18 | i14]);
                sb2.append(C32947a.f126952h);
                sb2.append(C32947a.f126952h);
            }
            i15 += 3;
        }
    }

    private Base64Code() {
    }

    /*  JADX ERROR: JadxRuntimeException in pass: SimplifyVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r6v4 int, still in use, count: 2, list:
          (r6v4 int) from 0x0037: IF  (r6v4 int) < (wrap:int:0x0036: ARRAY_LENGTH (r10v0 byte[]) A[WRAPPED] (LINE:9))  -> B:14:0x0039 A[HIDDEN] (LINE:9)
          (r6v4 int) from 0x0040: APUT 
          (r10v0 byte[] A[IMMUTABLE_TYPE])
          (r6v4 int)
          (wrap:byte:0x003f: CAST (byte) (wrap:int:0x003d: ARITH (wrap:byte:0x003b: AGET 
          (r4v7 byte[] A[IMMUTABLE_TYPE])
          (wrap:byte:0x0039: AGET (r0v0 byte[] A[IMMUTABLE_TYPE]), (r1v1 int) A[WRAPPED] (LINE:10))
         A[WRAPPED] (LINE:10)) << (4 byte) A[WRAPPED] (LINE:10)))
         (LINE:10)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:162)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:127)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:91)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.utils.InsnRemover.unbindAllArgs(InsnRemover.java:106)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:90)
        	at jadx.core.utils.InsnRemover.unbindArgUsage(InsnRemover.java:174)
        	at jadx.core.dex.instructions.args.InsnArg.wrapInstruction(InsnArg.java:141)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyArgs(SimplifyVisitor.java:116)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyInsn(SimplifyVisitor.java:132)
        	at jadx.core.dex.visitors.SimplifyVisitor.simplifyBlock(SimplifyVisitor.java:86)
        	at jadx.core.dex.visitors.SimplifyVisitor.visit(SimplifyVisitor.java:71)
        */
    public static int decode(java.lang.String r9, byte[] r10, int r11) {
        /*
            byte[] r0 = r9.getBytes()
            r1 = 0
            r2 = 0
        L6:
            int r3 = r0.length
            if (r1 >= r3) goto L83
            int r3 = r1 % 4
            r4 = 2
            if (r3 != 0) goto L1d
            int r3 = r11 + r1
            int r3 = r3 - r2
            byte[] r5 = com.ksy.statlibrary.util.Base64Code.DECODE_MAP
            r6 = r0[r1]
            r5 = r5[r6]
            int r4 = r5 << 2
            byte r4 = (byte) r4
            r10[r3] = r4
            goto L80
        L1d:
            r5 = 1
            if (r3 != r5) goto L43
            int r6 = r11 + r1
            int r6 = r6 - r2
            int r7 = r6 + (-1)
            int r8 = r10.length
            if (r7 >= r8) goto L43
            r3 = r10[r7]
            byte[] r4 = com.ksy.statlibrary.util.Base64Code.DECODE_MAP
            r5 = r0[r1]
            r5 = r4[r5]
            int r5 = r5 >> 4
            r3 = r3 | r5
            byte r3 = (byte) r3
            r10[r7] = r3
            int r3 = r10.length
            if (r6 >= r3) goto L80
            r3 = r0[r1]
            r3 = r4[r3]
            int r3 = r3 << 4
            byte r3 = (byte) r3
            r10[r6] = r3
            goto L80
        L43:
            if (r3 != r4) goto L68
            int r6 = r11 + r1
            int r6 = r6 - r2
            int r7 = r6 + (-1)
            int r8 = r10.length
            if (r7 >= r8) goto L68
            r3 = r10[r7]
            byte[] r5 = com.ksy.statlibrary.util.Base64Code.DECODE_MAP
            r8 = r0[r1]
            r8 = r5[r8]
            int r4 = r8 >>> 2
            r3 = r3 | r4
            byte r3 = (byte) r3
            r10[r7] = r3
            int r3 = r10.length
            if (r6 >= r3) goto L80
            r3 = r0[r1]
            r3 = r5[r3]
            int r3 = r3 << 6
            byte r3 = (byte) r3
            r10[r6] = r3
            goto L80
        L68:
            r4 = 3
            if (r3 != r4) goto L80
            int r3 = r11 + r1
            int r3 = r3 - r2
            int r3 = r3 - r5
            int r4 = r10.length
            if (r3 >= r4) goto L80
            r4 = r10[r3]
            byte[] r5 = com.ksy.statlibrary.util.Base64Code.DECODE_MAP
            r6 = r0[r1]
            r5 = r5[r6]
            r4 = r4 | r5
            byte r4 = (byte) r4
            r10[r3] = r4
            int r2 = r2 + 1
        L80:
            int r1 = r1 + 1
            goto L6
        L83:
            int r9 = decodeLength(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ksy.statlibrary.util.Base64Code.decode(java.lang.String, byte[], int):int");
    }

    public static int decodeLength(String str) {
        int length = str.length();
        if (length == 0) {
            return 0;
        }
        int i11 = length - 2;
        if (str.charAt(i11) == '=') {
            return (i11 * 3) / 4;
        }
        int i12 = length - 1;
        if (str.charAt(i12) == '=') {
            return (i12 * 3) / 4;
        }
        return (length * 3) / 4;
    }
}
