package p234i2;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.util.Locale;
import p180d2.C5692a;
import p203f2.C5834b;
import p203f2.C5836d;
import p203f2.C5837e;
import p284n2.C6271d;
import p284n2.C6278k;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: i2.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C6019c {

    /* renamed from: a */
    public boolean f18723a;

    /* renamed from: b */
    public String f18724b = C6278k.m20946d(24);

    /* JADX WARN: Removed duplicated region for block: B:51:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static byte[] m20291g(byte[]... bArr) throws Throwable {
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
        } catch (Exception e10) {
            e = e10;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        } catch (Throwable th) {
            th = th;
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
                        dataOutputStream.write(m20288d(bArr2.length).getBytes());
                        dataOutputStream.write(bArr2);
                    }
                    dataOutputStream.flush();
                    byteArray = byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e11) {
                    e = e11;
                    C6271d.m20878e(e);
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
            } catch (Throwable th2) {
                th = th2;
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
        } catch (Exception e12) {
            e = e12;
            dataOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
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
    public C6018b m20293b(C6020d c6020d, String str) {
        ByteArrayInputStream byteArrayInputStream;
        String str2;
        String str3;
        ByteArrayInputStream byteArrayInputStream2 = null;
        try {
            byteArrayInputStream = new ByteArrayInputStream(c6020d.m20295a());
            try {
                try {
                    byte[] bArr = new byte[5];
                    byteArrayInputStream.read(bArr);
                    byte[] bArr2 = new byte[m20287a(new String(bArr))];
                    byteArrayInputStream.read(bArr2);
                    str2 = new String(bArr2);
                } catch (Exception e10) {
                    e = e10;
                    str2 = null;
                }
                try {
                    byte[] bArr3 = new byte[5];
                    byteArrayInputStream.read(bArr3);
                    int iM20287a = m20287a(new String(bArr3));
                    if (iM20287a > 0) {
                        byte[] bArrM19670b = new byte[iM20287a];
                        byteArrayInputStream.read(bArrM19670b);
                        if (this.f18723a) {
                            bArrM19670b = m20290f(this.f18724b, bArrM19670b, str);
                        }
                        if (c6020d.m20296b()) {
                            bArrM19670b = C5834b.m19670b(bArrM19670b);
                        }
                        str3 = new String(bArrM19670b);
                    } else {
                        str3 = null;
                    }
                    try {
                        byteArrayInputStream.close();
                    } catch (Exception unused) {
                    }
                } catch (Exception e11) {
                    e = e11;
                    C6271d.m20878e(e);
                    if (byteArrayInputStream != null) {
                        try {
                            byteArrayInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                    str3 = null;
                    if (str2 == null) {
                    }
                    return new C6018b(str2, str3);
                }
            } catch (Throwable th) {
                th = th;
                byteArrayInputStream2 = byteArrayInputStream;
                if (byteArrayInputStream2 != null) {
                    try {
                        byteArrayInputStream2.close();
                    } catch (Exception unused3) {
                    }
                }
                throw th;
            }
        } catch (Exception e12) {
            e = e12;
            byteArrayInputStream = null;
            str2 = null;
        } catch (Throwable th2) {
            th = th2;
        }
        if (str2 == null || str3 != null) {
            return new C6018b(str2, str3);
        }
        return null;
    }

    /* renamed from: c */
    public C6020d m20294c(C6018b c6018b, boolean z9, String str) {
        if (c6018b == null) {
            return null;
        }
        byte[] bytes = c6018b.m20285b().getBytes();
        byte[] bytes2 = c6018b.m20284a().getBytes();
        if (z9) {
            try {
                bytes2 = C5834b.m19669a(bytes2);
            } catch (Exception unused) {
                z9 = false;
            }
        }
        return new C6020d(z9, this.f18723a ? m20291g(bytes, m20289e(this.f18724b, C5692a.f17667e), m20292h(this.f18724b, bytes2, str)) : m20291g(bytes, bytes2));
    }

    public C6019c(boolean z9) {
        this.f18723a = z9;
    }

    /* renamed from: a */
    public static int m20287a(String str) {
        return Integer.parseInt(str);
    }

    /* renamed from: d */
    public static String m20288d(int i9) {
        return String.format(Locale.getDefault(), "%05d", Integer.valueOf(i9));
    }

    /* renamed from: e */
    public static byte[] m20289e(String str, String str2) {
        return C5836d.m19672a(str, str2);
    }

    /* renamed from: f */
    public static byte[] m20290f(String str, byte[] bArr, String str2) {
        return C5837e.m19675b(str, bArr, str2);
    }

    /* renamed from: h */
    public static byte[] m20292h(String str, byte[] bArr, String str2) {
        return C5837e.m19677d(str, bArr, str2);
    }
}
