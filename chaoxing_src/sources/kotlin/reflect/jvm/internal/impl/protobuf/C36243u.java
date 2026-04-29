package kotlin.reflect.jvm.internal.impl.protobuf;

import com.landicorp.android.band.openmobileapi.util.ISO7816;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.u */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class C36243u {
    /* renamed from: e */
    public static boolean m147676e(byte[] bArr) {
        return m147677f(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    public static int m147672a(int i11) {
        if (i11 > -12) {
            return -1;
        }
        return i11;
    }

    /* renamed from: b */
    public static int m147673b(int i11, int i12) {
        if (i11 > -12 || i12 > -65) {
            return -1;
        }
        return i11 ^ (i12 << 8);
    }

    /* renamed from: c */
    public static int m147674c(int i11, int i12, int i13) {
        if (i11 > -12 || i12 > -65 || i13 > -65) {
            return -1;
        }
        return (i11 ^ (i12 << 8)) ^ (i13 << 16);
    }

    /* renamed from: d */
    public static int m147675d(byte[] bArr, int i11, int i12) {
        byte b11 = bArr[i11 - 1];
        int i13 = i12 - i11;
        if (i13 == 0) {
            return m147672a(b11);
        }
        if (i13 == 1) {
            return m147673b(b11, bArr[i11]);
        }
        if (i13 == 2) {
            return m147674c(b11, bArr[i11], bArr[i11 + 1]);
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0015, code lost:
    
        if (r7[r8] > (-65)) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0046, code lost:
    
        if (r7[r8] > (-65)) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0083, code lost:
    
        if (r7[r6] > (-65)) goto L53;
     */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int m147678g(int i11, byte[] bArr, int i12, int i13) {
        byte b11;
        int i14;
        int i15;
        if (i11 != 0) {
            if (i12 >= i13) {
                return i11;
            }
            byte b12 = (byte) i11;
            if (b12 < -32) {
                if (b12 >= -62) {
                    i15 = i12 + 1;
                }
                return -1;
            }
            if (b12 < -16) {
                byte b13 = (byte) (~(i11 >> 8));
                if (b13 == 0) {
                    int i16 = i12 + 1;
                    byte b14 = bArr[i12];
                    if (i16 >= i13) {
                        return m147673b(b12, b14);
                    }
                    i12 = i16;
                    b13 = b14;
                }
                if (b13 <= -65 && ((b12 != -32 || b13 >= -96) && (b12 != -19 || b13 < -96))) {
                    i15 = i12 + 1;
                }
                return -1;
            }
            byte b15 = (byte) (~(i11 >> 8));
            if (b15 == 0) {
                i14 = i12 + 1;
                b15 = bArr[i12];
                if (i14 >= i13) {
                    return m147673b(b12, b15);
                }
                b11 = 0;
            } else {
                b11 = (byte) (i11 >> 16);
                i14 = i12;
            }
            if (b11 == 0) {
                int i17 = i14 + 1;
                byte b16 = bArr[i14];
                if (i17 >= i13) {
                    return m147674c(b12, b15, b16);
                }
                b11 = b16;
                i14 = i17;
            }
            if (b15 <= -65 && (((b12 << 28) + (b15 + ISO7816.INS_MANAGE_CHANNEL)) >> 30) == 0 && b11 <= -65) {
                i12 = i14 + 1;
            }
            return -1;
            i12 = i15;
        }
        return m147679h(bArr, i12, i13);
    }

    /* renamed from: h */
    public static int m147679h(byte[] bArr, int i11, int i12) {
        while (i11 < i12 && bArr[i11] >= 0) {
            i11++;
        }
        if (i11 >= i12) {
            return 0;
        }
        return m147680i(bArr, i11, i12);
    }

    /* renamed from: i */
    public static int m147680i(byte[] bArr, int i11, int i12) {
        while (i11 < i12) {
            int i13 = i11 + 1;
            byte b11 = bArr[i11];
            if (b11 < 0) {
                if (b11 < -32) {
                    if (i13 >= i12) {
                        return b11;
                    }
                    if (b11 >= -62) {
                        i11 += 2;
                        if (bArr[i13] > -65) {
                        }
                    }
                    return -1;
                }
                if (b11 >= -16) {
                    if (i13 >= i12 - 2) {
                        return m147675d(bArr, i13, i12);
                    }
                    int i14 = i11 + 2;
                    byte b12 = bArr[i13];
                    if (b12 <= -65 && (((b11 << 28) + (b12 + ISO7816.INS_MANAGE_CHANNEL)) >> 30) == 0) {
                        int i15 = i11 + 3;
                        if (bArr[i14] <= -65) {
                            i11 += 4;
                            if (bArr[i15] > -65) {
                            }
                        }
                    }
                    return -1;
                }
                if (i13 >= i12 - 1) {
                    return m147675d(bArr, i13, i12);
                }
                int i16 = i11 + 2;
                byte b13 = bArr[i13];
                if (b13 <= -65 && ((b11 != -32 || b13 >= -96) && (b11 != -19 || b13 < -96))) {
                    i11 += 3;
                    if (bArr[i16] > -65) {
                    }
                }
                return -1;
            }
            i11 = i13;
        }
        return 0;
    }

    /* renamed from: f */
    public static boolean m147677f(byte[] bArr, int i11, int i12) {
        if (m147679h(bArr, i11, i12) == 0) {
            return true;
        }
        return false;
    }
}
