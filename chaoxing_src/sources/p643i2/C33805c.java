package p643i2;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;
import p502d2.C32376a;
import p563f2.C32948b;
import p563f2.C32950d;
import p563f2.C32951e;
import p774n2.C37848d;
import p774n2.C37855k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C33805c {

    /* renamed from: a */
    public boolean f129170a;

    /* renamed from: b */
    public String f129171b = C37855k.m155758d(24);

    /* JADX WARN: Removed duplicated region for block: B:51:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m136820g(byte[]... bArr) throws Throwable {
        DataOutputStream dataOutputStream;
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2 = null;
        byteArray = null;
        byte[] byteArray = null;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Exception e11) {
            e = e11;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            dataOutputStream = null;
            if (byteArrayOutputStream2 != null) {
            }
            if (dataOutputStream == null) {
            }
        }
        try {
            dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                try {
                    for (byte[] bArr2 : bArr) {
                        dataOutputStream.write(m136817d(bArr2.length).getBytes());
                        dataOutputStream.write(bArr2);
                    }
                    dataOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e12) {
                    e = e12;
                    C37848d.m155690e(e);
                    if (byteArrayOutputStream != null) {
                        try {
                            byteArrayOutputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (dataOutputStream != null) {
                        dataOutputStream.close();
                    }
                    return byteArray;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream2 = byteArrayOutputStream;
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                if (dataOutputStream == null) {
                    throw th;
                }
                try {
                    dataOutputStream.close();
                    throw th;
                } catch (Exception unused4) {
                    throw th;
                }
            }
        } catch (Exception e13) {
            e = e13;
            dataOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            dataOutputStream = null;
            byteArrayOutputStream2 = byteArrayOutputStream;
            if (byteArrayOutputStream2 != null) {
            }
            if (dataOutputStream == null) {
            }
        }
        try {
            dataOutputStream.close();
        } catch (Exception unused5) {
        }
        return byteArray;
    }

    /* renamed from: b */
    public C33804b m136822b(C33806d c33806d, String str) {
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(c33806d.m136824a());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[m136816a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Exception e11) {
                    e = e11;
                    str2 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int iM136816a = m136816a(new String(bArr3));
                    if (iM136816a > 0) {
                        byte[] bArrM133987b = new byte[iM136816a];
                        byteArrayInputStream.read(bArrM133987b);
                        if (this.f129170a) {
                            bArrM133987b = m136819f(this.f129171b, bArrM133987b, str);
                        }
                        if (c33806d.m136825b()) {
                            bArrM133987b = C32948b.m133987b(bArrM133987b);
                        }
                        str3 = new String(bArrM133987b);
                    } else {
                        str3 = null;
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e12) {
                    e = e12;
                    C37848d.m155690e(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str3 = null;
                    if (str2 == null) {
                    }
                    return new C33804b(str2, str3);
                }
            } catch (Throwable th2) {
                th = th2;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th3) {
            th = th3;
        }
        if (str2 == null || str3 != null) {
            return new C33804b(str2, str3);
        }
        return null;
    }

    /* renamed from: c */
    public C33806d m136823c(C33804b c33804b, boolean z11, String str) {
        if (c33804b == null) {
            return null;
        }
        byte[] bytes = c33804b.m136814b().getBytes();
        byte[] bytes2 = c33804b.m136813a().getBytes();
        if (z11) {
            try {
                bytes2 = C32948b.m133986a(bytes2);
            } catch (Exception unused) {
                z11 = false;
            }
        }
        return new C33806d(z11, this.f129170a ? m136820g(bytes, m136818e(this.f129171b, C32376a.f125325e), m136821h(this.f129171b, bytes2, str)) : m136820g(bytes, bytes2));
    }

    public C33805c(boolean z11) {
        this.f129170a = z11;
    }

    /* renamed from: a */
    public static int m136816a(String str) {
        return Integer.parseInt(str);
    }

    /* renamed from: d */
    public static String m136817d(int i11) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i11));
    }

    /* renamed from: e */
    public static byte[] m136818e(String str, String str2) {
        return C32950d.m133989a(str, str2);
    }

    /* renamed from: f */
    public static byte[] m136819f(String str, byte[] bArr, String str2) {
        return C32951e.m133992b(str, bArr, str2);
    }

    /* renamed from: h */
    public static byte[] m136821h(String str, byte[] bArr, String str2) {
        return C32951e.m133994d(str, bArr, str2);
    }
}
