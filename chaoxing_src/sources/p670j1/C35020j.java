package p670j1;

import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j1.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C35020j implements InterfaceC35019i {

    /* renamed from: b */
    public static final C35020j f132483b = new C35020j(false);

    /* renamed from: c */
    public static final C35020j f132484c = new C35020j(true);

    /* renamed from: a */
    public final boolean f132485a;

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0031, code lost:
    
        if (r3 == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0033, code lost:
    
        if (r2 == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0035, code lost:
    
        r8 = m139040b(r8);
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
    
        return m139042d(r8);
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
    
        if (m139045g(r8) == null) goto L36;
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
    public static boolean m139041c(String str) {
        int i11 = 0;
        boolean z11 = false;
        boolean z12 = false;
        while (true) {
            if (i11 >= str.length()) {
                i11 = -1;
                break;
            }
            char cCharAt = str.charAt(i11);
            if (cCharAt == '.') {
                z11 = true;
            } else if (cCharAt == ':') {
                if (z11) {
                    return false;
                }
                z12 = true;
            } else {
                if (cCharAt == '%') {
                    break;
                }
                if (Character.digit(cCharAt, 16) == -1) {
                    return false;
                }
            }
            i11++;
        }
    }

    /* renamed from: d */
    public static boolean m139042d(String str) {
        int iIndexOf;
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == ':') {
                i11++;
            }
        }
        if (i11 >= 2 && i11 <= 8) {
            int i13 = i11 + 1;
            int i14 = 8 - i13;
            boolean z11 = false;
            for (int i15 = 0; i15 < str.length() - 1; i15++) {
                if (str.charAt(i15) == ':' && str.charAt(i15 + 1) == ':') {
                    if (z11) {
                        return false;
                    }
                    int i16 = i14 + 1;
                    if (i15 == 0) {
                        i16 = i14 + 2;
                    }
                    if (i15 == str.length() - 2) {
                        i16++;
                    }
                    i14 = i16;
                    z11 = true;
                }
            }
            if (str.charAt(0) == ':' && str.charAt(1) != ':') {
                return false;
            }
            if (str.charAt(str.length() - 1) == ':' && str.charAt(str.length() - 2) != ':') {
                return false;
            }
            if (z11 && i14 <= 0) {
                return false;
            }
            if (!z11 && i13 != 8) {
                return false;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(16);
            try {
                for (int i17 = str.charAt(0) == ':' ? 1 : 0; i17 < str.length(); i17 = iIndexOf + 1) {
                    iIndexOf = str.indexOf(58, i17);
                    if (iIndexOf == -1) {
                        iIndexOf = str.length();
                    }
                    if (str.charAt(i17) == ':') {
                        for (int i18 = 0; i18 < i14; i18++) {
                            byteBufferAllocate.putShort((short) 0);
                        }
                    } else {
                        byteBufferAllocate.putShort(m139043e(str, i17, iIndexOf));
                    }
                }
                return true;
            } catch (NumberFormatException unused) {
            }
        }
        return false;
    }

    /* renamed from: g */
    public static byte[] m139045g(String str) {
        int i11 = 0;
        for (int i12 = 0; i12 < str.length(); i12++) {
            if (str.charAt(i12) == '.') {
                i11++;
            }
        }
        if (i11 + 1 != 4) {
            return null;
        }
        byte[] bArr = new byte[4];
        int i13 = 0;
        for (int i14 = 0; i14 < 4; i14++) {
            int iIndexOf = str.indexOf(46, i13);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            try {
                bArr[i14] = m139044f(str, i13, iIndexOf);
                i13 = iIndexOf + 1;
            } catch (NumberFormatException unused) {
                return null;
            }
        }
        return bArr;
    }

    @Override // p670j1.InterfaceC35019i
    /* renamed from: a */
    public boolean mo139025a(String str) {
        if (str != null && m139041c(str)) {
            return this.f132485a ? str.indexOf(46) != -1 : str.indexOf(58) != -1;
        }
        return false;
    }

    /* renamed from: b */
    public static String m139040b(String str) {
        int iLastIndexOf = str.lastIndexOf(58) + 1;
        String strSubstring = str.substring(0, iLastIndexOf);
        byte[] bArrM139045g = m139045g(str.substring(iLastIndexOf));
        if (bArrM139045g == null) {
            return null;
        }
        return strSubstring + Integer.toHexString(((bArrM139045g[0] & 255) << 8) | (bArrM139045g[1] & 255)) + Constants.COLON_SEPARATOR + Integer.toHexString((bArrM139045g[3] & 255) | ((bArrM139045g[2] & 255) << 8));
    }

    /* renamed from: e */
    public static short m139043e(String str, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 <= 0 || i13 > 4) {
            throw new NumberFormatException();
        }
        int iDigit = 0;
        while (i11 < i12) {
            iDigit = (iDigit << 4) | Character.digit(str.charAt(i11), 16);
            i11++;
        }
        return (short) iDigit;
    }

    /* renamed from: f */
    public static byte m139044f(String str, int i11, int i12) {
        int i13 = i12 - i11;
        if (i13 <= 0 || i13 > 3) {
            throw new NumberFormatException();
        }
        if (i13 > 1 && str.charAt(i11) == '0') {
            throw new NumberFormatException();
        }
        int i14 = 0;
        while (i11 < i12) {
            int i15 = i14 * 10;
            int iDigit = Character.digit(str.charAt(i11), 10);
            if (iDigit < 0) {
                throw new NumberFormatException();
            }
            i14 = i15 + iDigit;
            i11++;
        }
        if (i14 <= 255) {
            return (byte) i14;
        }
        throw new NumberFormatException();
    }

    public C35020j(boolean z11) {
        this.f132485a = z11;
    }
}
