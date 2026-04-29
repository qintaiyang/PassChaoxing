package p881qd;

import com.google.gson.C26941k;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: qd.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C39275a {
    /* renamed from: a */
    public static void m159843a(File file) throws Throwable {
        C26941k c26941k;
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                c26941k = new C26941k();
                m159844b(file, file, c26941k);
                fileOutputStream = new FileOutputStream(new File(file, "md5.txt"));
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream.write(c26941k.toString().getBytes("utf-8"));
                try {
                    fileOutputStream.close();
                } catch (Exception unused) {
                }
            } catch (IOException e11) {
                throw e11;
            } catch (NoSuchAlgorithmException e12) {
                throw e12;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                if (fileOutputStream2 != null) {
                    try {
                        fileOutputStream2.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (IOException e13) {
        } catch (NoSuchAlgorithmException e14) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.InputStream] */
    /* renamed from: c */
    public static String m159845c(File file) throws Throwable {
        FileInputStream fileInputStream;
        Throwable th2;
        ?? r82;
        NoSuchAlgorithmException e11;
        IOException e12;
        MessageDigest messageDigest;
        try {
            try {
                messageDigest = MessageDigest.getInstance("MD5");
                fileInputStream = new FileInputStream(file);
            } catch (Throwable th3) {
                th2 = th3;
                r82 = file;
            }
            try {
                DigestInputStream digestInputStream = new DigestInputStream(fileInputStream, messageDigest);
                try {
                    while (digestInputStream.read(new byte[8986]) != -1) {
                    }
                    byte[] bArrDigest = messageDigest.digest();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (byte b11 : bArrDigest) {
                        String hexString = Integer.toHexString(b11 & 255);
                        if (hexString.length() == 1) {
                            hexString = "0" + hexString;
                        }
                        stringBuffer.append(hexString);
                    }
                    String string = stringBuffer.toString();
                    try {
                        digestInputStream.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    try {
                        fileInputStream.close();
                    } catch (IOException e14) {
                        e14.printStackTrace();
                    }
                    return string;
                } catch (IOException e15) {
                    e12 = e15;
                    e12.printStackTrace();
                    throw e12;
                } catch (NoSuchAlgorithmException e16) {
                    e11 = e16;
                    e11.printStackTrace();
                    throw e11;
                }
            } catch (IOException e17) {
                e12 = e17;
            } catch (NoSuchAlgorithmException e18) {
                e11 = e18;
            } catch (Throwable th4) {
                th2 = th4;
                r82 = 0;
                if (r82 != 0) {
                    try {
                        r82.close();
                    } catch (IOException e19) {
                        e19.printStackTrace();
                    }
                }
                if (fileInputStream == null) {
                    throw th2;
                }
                try {
                    fileInputStream.close();
                    throw th2;
                } catch (IOException e21) {
                    e21.printStackTrace();
                    throw th2;
                }
            }
        } catch (IOException e22) {
            e12 = e22;
        } catch (NoSuchAlgorithmException e23) {
            e11 = e23;
        } catch (Throwable th5) {
            fileInputStream = null;
            th2 = th5;
            r82 = 0;
        }
    }

    /* renamed from: b */
    public static void m159844b(File file, File file2, C26941k c26941k) throws Throwable {
        File[] fileArrListFiles;
        if (file2 == null || !file2.isDirectory() || (fileArrListFiles = file2.listFiles()) == null || fileArrListFiles.length == 0) {
            return;
        }
        for (File file3 : fileArrListFiles) {
            if (file3.isFile()) {
                if (!"md5.txt".equals(file3.getName())) {
                    String strM159845c = m159845c(file3);
                    String strSubstring = file3.getPath().substring(file.getPath().length());
                    String str = File.separator;
                    if (strSubstring.startsWith(str)) {
                        strSubstring = strSubstring.substring(str.length());
                    }
                    c26941k.m108260G(strSubstring.replaceAll("\\\\", "/"), strM159845c);
                }
            } else if (file3.isDirectory()) {
                m159844b(file, file3, c26941k);
            }
        }
    }
}
