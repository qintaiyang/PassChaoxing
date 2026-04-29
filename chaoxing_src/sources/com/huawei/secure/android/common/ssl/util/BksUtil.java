package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class BksUtil {

    /* renamed from: a */
    private static final String f105395a = "BksUtil";

    /* renamed from: b */
    private static final String f105396b = "com.huawei.hwid";

    /* renamed from: c */
    private static final String f105397c = "com.huawei.hwid";

    /* renamed from: d */
    private static final String f105398d = "com.huawei.hms";

    /* renamed from: e */
    private static final String f105399e = "com.huawei.hwid.tv";

    /* renamed from: g */
    private static final String f105401g = "files/hmsrootcas.bks";

    /* renamed from: h */
    private static final String f105402h = "4.0.2.300";

    /* renamed from: i */
    private static final String f105403i = "aegis";

    /* renamed from: j */
    private static final String f105404j = "hmsrootcas.bks";

    /* renamed from: k */
    private static final long f105405k = 604800000;

    /* renamed from: l */
    private static final String f105406l = "last_update_time";

    /* renamed from: m */
    private static final String f105407m = "B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05";

    /* renamed from: n */
    private static final String f105408n = "3517262215D8D3008CBF888750B6418EDC4D562AC33ED6874E0D73ABA667BC3C";

    /* renamed from: o */
    private static final String f105409o = "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539";

    /* renamed from: q */
    private static final String f105411q = "";

    /* renamed from: r */
    private static final String f105412r = "bks_hash";

    /* renamed from: f */
    private static final Uri f105400f = Uri.parse("content://com.huawei.hwid");

    /* renamed from: p */
    private static final String[] f105410p = {"B92825C2BD5D6D6D1E7F39EECD17843B7D9016F611136B75441BC6F4D3F00F05", "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539"};

    /* renamed from: a */
    private static boolean m112765a(int i11) {
        return i11 >= 40002300;
    }

    /* renamed from: b */
    private static String m112767b(Context context) {
        return m112762a(context) + File.separator + "hmsrootcas.bks";
    }

    /* renamed from: c */
    private static boolean m112772c(Context context) {
        return new File(m112762a(context) + File.separator + "hmsrootcas.bks").exists();
    }

    /* renamed from: a */
    private static void m112764a(InputStream inputStream, Context context) throws Throwable {
        FileOutputStream fileOutputStream;
        if (inputStream == null || context == null) {
            return;
        }
        String strM112762a = m112762a(context);
        if (!new File(strM112762a).exists()) {
            m112761a(strM112762a);
        }
        File file = new File(strM112762a, "hmsrootcas.bks");
        if (file.exists()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                C27880e.m112806c(f105395a, "write output stream ");
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused) {
        }
        try {
            byte[] bArr = new byte[2048];
            while (true) {
                int i11 = inputStream.read(bArr, 0, 2048);
                if (i11 == -1) {
                    AbstractC27879d.m112797a((OutputStream) fileOutputStream);
                    return;
                }
                fileOutputStream.write(bArr, 0, i11);
            }
        } catch (IOException unused2) {
            fileOutputStream2 = fileOutputStream;
            C27880e.m112805b(f105395a, " IOException");
            AbstractC27879d.m112797a((OutputStream) fileOutputStream2);
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream2 = fileOutputStream;
            AbstractC27879d.m112797a((OutputStream) fileOutputStream2);
            throw th;
        }
    }

    /* renamed from: b */
    private static boolean m112770b(String str) throws NumberFormatException {
        int i11;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        C27880e.m112806c(f105395a, "hms version code is : " + str);
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = f105402h.split("\\.");
        int length = strArrSplit.length;
        int length2 = strArrSplit2.length;
        int iMax = Math.max(length, length2);
        int i12 = 0;
        while (i12 < iMax) {
            if (i12 < length) {
                try {
                    i11 = Integer.parseInt(strArrSplit[i12]);
                } catch (Exception e11) {
                    C27880e.m112805b(f105395a, " exception : " + e11.getMessage());
                    return i12 >= length2;
                }
            } else {
                i11 = 0;
            }
            int i13 = i12 < length2 ? Integer.parseInt(strArrSplit2[i12]) : 0;
            if (i11 < i13) {
                return false;
            }
            if (i11 > i13) {
                return true;
            }
            i12++;
        }
        return true;
    }

    public static synchronized InputStream getBksFromTss(Context context) {
        InputStream inputStream;
        InputStream inputStreamOpenInputStream;
        InputStream byteArrayInputStream;
        try {
            C27880e.m112806c(f105395a, "get bks from tss begin");
            if (context != null) {
                ContextUtil.setContext(context);
            }
            Context contextUtil = ContextUtil.getInstance();
            InputStream inputStream2 = null;
            if (contextUtil == null) {
                C27880e.m112805b(f105395a, "context is null");
                return null;
            }
            if (!m112770b(C27881f.m112809a("com.huawei.hwid")) && !m112770b(C27881f.m112809a("com.huawei.hms"))) {
                C27880e.m112805b(f105395a, "hms version code is too low : " + C27881f.m112809a("com.huawei.hwid"));
                return null;
            }
            if (!m112773c(contextUtil, "com.huawei.hwid") && !m112769b(contextUtil, "com.huawei.hms")) {
                C27880e.m112805b(f105395a, "hms sign error");
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                inputStreamOpenInputStream = contextUtil.getContentResolver().openInputStream(Uri.withAppendedPath(f105400f, f105401g));
                try {
                    try {
                        byte[] bArr = new byte[1024];
                        while (true) {
                            int i11 = inputStreamOpenInputStream.read(bArr);
                            if (i11 <= -1) {
                                break;
                            }
                            byteArrayOutputStream.write(bArr, 0, i11);
                        }
                        byteArrayOutputStream.flush();
                        byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    InputStream inputStream3 = inputStreamOpenInputStream;
                    inputStream = inputStream2;
                    inputStream2 = inputStream3;
                    byteArrayInputStream = inputStream;
                    inputStreamOpenInputStream = inputStream2;
                    AbstractC27879d.m112796a(inputStreamOpenInputStream);
                    AbstractC27879d.m112797a((OutputStream) byteArrayOutputStream);
                    AbstractC27879d.m112796a(byteArrayInputStream);
                    throw th;
                }
                try {
                    String strM112813a = C27882g.m112813a(f105412r, "", contextUtil);
                    String strM112768b = m112768b(byteArrayOutputStream.toByteArray());
                    if (m112772c(contextUtil) && strM112813a.equals(strM112768b)) {
                        C27880e.m112806c(f105395a, "bks not update");
                    } else {
                        C27880e.m112806c(f105395a, "update bks and sp");
                        m112764a(byteArrayInputStream, contextUtil);
                        C27882g.m112819b(f105412r, strM112768b, contextUtil);
                    }
                    AbstractC27879d.m112796a(inputStreamOpenInputStream);
                    AbstractC27879d.m112797a((OutputStream) byteArrayOutputStream);
                    AbstractC27879d.m112796a(byteArrayInputStream);
                } catch (Exception e12) {
                    e = e12;
                    inputStream2 = byteArrayInputStream;
                    C27880e.m112805b(f105395a, "Get bks from HMS_VERSION_CODE exception : No content provider" + e.getMessage());
                    AbstractC27879d.m112796a(inputStreamOpenInputStream);
                    AbstractC27879d.m112797a((OutputStream) byteArrayOutputStream);
                    AbstractC27879d.m112796a(inputStream2);
                    return getFilesBksIS(contextUtil);
                } catch (Throwable th3) {
                    th = th3;
                    AbstractC27879d.m112796a(inputStreamOpenInputStream);
                    AbstractC27879d.m112797a((OutputStream) byteArrayOutputStream);
                    AbstractC27879d.m112796a(byteArrayInputStream);
                    throw th;
                }
            } catch (Exception e13) {
                e = e13;
                inputStreamOpenInputStream = null;
            } catch (Throwable th4) {
                th = th4;
                inputStream = null;
                byteArrayInputStream = inputStream;
                inputStreamOpenInputStream = inputStream2;
                AbstractC27879d.m112796a(inputStreamOpenInputStream);
                AbstractC27879d.m112797a((OutputStream) byteArrayOutputStream);
                AbstractC27879d.m112796a(byteArrayInputStream);
                throw th;
            }
            return getFilesBksIS(contextUtil);
        } finally {
        }
    }

    private BksUtil() {
    }

    public static InputStream getFilesBksIS(Context context) {
        if (m112772c(context)) {
            C27880e.m112806c(f105395a, "getFilesBksIS ");
            try {
                return new FileInputStream(m112767b(context));
            } catch (FileNotFoundException unused) {
                C27880e.m112805b(f105395a, "FileNotFoundExceptio: ");
                return null;
            }
        }
        return null;
    }

    /* renamed from: c */
    private static boolean m112773c(Context context, String str) {
        byte[] bArrM112766a = m112766a(context, str);
        for (String str2 : f105410p) {
            if (str2.equalsIgnoreCase(m112771c(bArrM112766a))) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    private static String m112771c(byte[] bArr) {
        if (bArr != null && bArr.length != 0) {
            try {
                return m112763a(MessageDigest.getInstance("SHA-256").digest(bArr));
            } catch (NoSuchAlgorithmException e11) {
                Log.e(f105395a, "NoSuchAlgorithmException" + e11.getMessage());
            }
        }
        return "";
    }

    /* renamed from: b */
    private static boolean m112769b(Context context, String str) {
        return "E49D5C2C0E11B3B1B96CA56C6DE2A14EC7DAB5CCC3B5F300D03E5B4DBA44F539".equalsIgnoreCase(m112771c(m112766a(context, str)));
    }

    /* renamed from: b */
    private static String m112768b(byte[] bArr) throws NoSuchAlgorithmException {
        if (bArr == null) {
            return "";
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(bArr);
            return m112763a(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            C27880e.m112805b(f105395a, "inputstraem exception");
            return "";
        }
    }

    /* renamed from: a */
    private static int m112761a(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        File file = new File(str);
        if (file.exists()) {
            C27880e.m112808e(f105395a, "The directory  has already exists");
            return 1;
        }
        if (file.mkdirs()) {
            C27880e.m112803a(f105395a, "create directory  success");
            return 0;
        }
        C27880e.m112805b(f105395a, "create directory  failed");
        return -1;
    }

    /* renamed from: a */
    private static String m112762a(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext().getFilesDir() + File.separator + f105403i;
        }
        return context.getApplicationContext().getFilesDir() + File.separator + f105403i;
    }

    /* renamed from: a */
    private static byte[] m112766a(Context context, String str) {
        PackageInfo packageInfo;
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                if (packageManager != null && (packageInfo = packageManager.getPackageInfo(str, 64)) != null) {
                    return packageInfo.signatures[0].toByteArray();
                }
            } catch (PackageManager.NameNotFoundException e11) {
                Log.e(f105395a, "PackageManager.NameNotFoundException : " + e11.getMessage());
            } catch (Exception e12) {
                Log.e(f105395a, "get pm exception : " + e12.getMessage());
            }
            return new byte[0];
        }
        Log.e(f105395a, "packageName is null or context is null");
        return new byte[0];
    }

    /* renamed from: a */
    private static String m112763a(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        for (byte b11 : bArr) {
            String hexString = Integer.toHexString(b11 & 255);
            if (hexString.length() == 1) {
                sb2.append('0');
            }
            sb2.append(hexString);
        }
        return sb2.toString();
    }
}
