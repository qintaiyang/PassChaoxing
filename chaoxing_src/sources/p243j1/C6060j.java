package p243j1;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6060j implements InterfaceC6059i {

    /* renamed from: b */
    public static final C6060j f18793b = new C6060j(false);

    /* renamed from: c */
    public static final C6060j f18794c = new C6060j(true);

    /* renamed from: a */
    public final boolean f18795a;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r3 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if (r2 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        r8 = m20389b(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0039, code lost:
    
        if (r8 != null) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x003c, code lost:
    
        if (r1 == (-1)) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x003e, code lost:
    
        r8 = r8.substring(0, r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0046, code lost:
    
        return m20391d(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0047, code lost:
    
        if (r2 == false) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0049, code lost:
    
        if (r1 == (-1)) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x004b, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0050, code lost:
    
        if (m20394g(r8) == null) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0052, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0053, code lost:
    
        return false;
     */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m20390c(String str) {
        int i9 = 0;
        boolean z9 = false;
        boolean z10 = false;
        while (true) {
            if (i9 >= str.length()) {
                i9 = -1;
                break;
            }
            char cCharAt = str.charAt(i9);
            if (cCharAt == '.') {
                z9 = true;
            } else if (cCharAt == ':') {
                if (z9) {
                    return false;
                }
                z10 = true;
            } else {
                if (cCharAt == '%') {
                    break;
                }
                if (Character.digit(cCharAt, 16) == -1) {
                    return false;
                }
            }
            i9++;
        }
    }

    /* renamed from: d */
    public static boolean m20391d(String str) {
        int iIndexOf;
        int i9 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == ':') {
                i9++;
            }
        }
        if (i9 >= 2 && i9 <= 8) {
            int i11 = i9 + 1;
            int i12 = 8 - i11;
            boolean z9 = false;
            for (int i13 = 0; i13 < str.length() - 1; i13++) {
                if (str.charAt(i13) == ':' && str.charAt(i13 + 1) == ':') {
                    if (z9) {
                        return false;
                    }
                    int i14 = i12 + 1;
                    if (i13 == 0) {
                        i14 = i12 + 2;
                    }
                    if (i13 == str.length() - 2) {
                        i14++;
                    }
                    i12 = i14;
                    z9 = true;
                }
            }
            if (str.charAt(0) == ':' && str.charAt(1) != ':') {
                return false;
            }
            if (str.charAt(str.length() - 1) == ':' && str.charAt(str.length() - 2) != ':') {
                return false;
            }
            if (z9 && i12 <= 0) {
                return false;
            }
            if (!z9 && i11 != 8) {
                return false;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            try {
                for (int i15 = str.charAt(0) == ':' ? 1 : 0; i15 < str.length(); i15 = iIndexOf + 1) {
                    iIndexOf = str.indexOf(58, i15);
                    if (iIndexOf == -1) {
                        iIndexOf = str.length();
                    }
                    if (str.charAt(i15) == ':') {
                        for (int i16 = 0; i16 < i12; i16++) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                    } else {
                        byteBufferAllocate.putShort(m20392e(str, i15, iIndexOf));
                    }
                }
                return true;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: g */
    public static byte[] m20394g(String str) {
        int i9 = 0;
        for (int i10 = 0; i10 < str.length(); i10++) {
            if (str.charAt(i10) == '.') {
                i9++;
            }
        }
        if (i9 + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i11 = 0;
        for (int i12 = 0; i12 < 4; i12++) {
            int iIndexOf = str.indexOf(46, i11);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i12] = m20393f(str, i11, iIndexOf);
                i11 = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }

    @Override // p243j1.InterfaceC6059i
    /* renamed from: a */
    public boolean mo20374a(String str) {
        if (str != null && m20390c(str)) {
            return this.f18795a ? str.indexOf(46) != -1 : str.indexOf(58) != -1;
        }
        return false;
    }

    /* renamed from: b */
    public static String m20389b(String str) {
        int iLastIndexOf = str.lastIndexOf(58) + 1;
        String strSubstring = str.substring(0, iLastIndexOf);
        byte[] bArrM20394g = m20394g(str.substring(iLastIndexOf));
        if (bArrM20394g == null) {
            return null;
        }
        return strSubstring + Integer.toHexString(((bArrM20394g[0] & 255) << 8) | (bArrM20394g[1] & 255)) + ":" + Integer.toHexString((bArrM20394g[3] & 255) | ((bArrM20394g[2] & 255) << 8));
    }

    /* renamed from: e */
    public static short m20392e(String str, int i9, int i10) {
        int i11 = i10 - i9;
        if (i11 <= 0 || i11 > 4) {
            throw new NumberFormatException();
        }
        int iDigit = 0;
        while (i9 < i10) {
            iDigit = (iDigit << 4) | Character.digit(str.charAt(i9), 16);
            i9++;
        }
        return (short) iDigit;
    }

    /* renamed from: f */
    public static byte m20393f(String str, int i9, int i10) {
        int i11 = i10 - i9;
        if (i11 <= 0 || i11 > 3) {
            throw new NumberFormatException();
        }
        if (i11 > 1 && str.charAt(i9) == '0') {
            throw new NumberFormatException();
        }
        int i12 = 0;
        while (i9 < i10) {
            int i13 = i12 * 10;
            int iDigit = Character.digit(str.charAt(i9), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i12 = i13 + iDigit;
            i9++;
        }
        if (i12 <= 255) {
            return (byte) i12;
        }
        throw new NumberFormatException();
    }

    public C6060j(boolean z9) {
        this.f18795a = z9;
    }
}
