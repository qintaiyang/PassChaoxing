package ie;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ie.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C33964j {
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m137167a(@NonNull File file) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        if (file != null) {
            try {
                if (file.exists() && file.isFile()) {
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    fileInputStream = new FileInputStream(file);
                    try {
                        try {
                            byte[] bArr = new byte[file.length() < ((long) 262144) ? (int) file.length() : 262144];
                            while (true) {
                                int i11 = fileInputStream.read(bArr);
                                if (i11 == -1) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i11);
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb2 = new StringBuilder();
                            for (byte b11 : bArrDigest) {
                                sb2.append(String.format("%02x", Byte.valueOf(b11)));
                            }
                            String string = sb2.toString();
                            try {
                                fileInputStream.close();
                            } catch (Exception unused) {
                            }
                            return string;
                        } catch (Exception e11) {
                            e = e11;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                }
            } catch (Exception e12) {
                e = e12;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                if (fileInputStream2 != null) {
                }
                throw th;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m137168b(@NonNull InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[262144];
            while (true) {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i11);
            }
            inputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m137169c(@NonNull String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb2 = new StringBuilder();
            for (byte b11 : bArrDigest) {
                sb2.append(String.format("%02x", Byte.valueOf(b11)));
            }
            return sb2.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m137170d(@NonNull File file) throws Throwable {
        try {
            String strM137167a = m137167a(file);
            if (strM137167a != null && strM137167a.length() == 32) {
                return strM137167a.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m137171e(@NonNull InputStream inputStream) {
        try {
            String strM137168b = m137168b(inputStream);
            if (strM137168b != null && strM137168b.length() == 32) {
                return strM137168b.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m137172f(@NonNull String str) {
        try {
            String strM137169c = m137169c(str);
            if (strM137169c != null && strM137169c.length() == 32) {
                return strM137169c.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
