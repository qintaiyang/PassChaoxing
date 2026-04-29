package com.huawei.secure.android.common.encrypt.hash;

import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.huawei.secure.android.common.encrypt.utils.C27867a;
import com.huawei.secure.android.common.encrypt.utils.C27868b;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class FileSHA256 {

    /* renamed from: a */
    private static final int f105213a = 8192;

    /* renamed from: c */
    private static final String f105215c = "FileSHA256";

    /* renamed from: d */
    private static final String f105216d = "";

    /* renamed from: b */
    private static final String f105214b = "SHA-256";

    /* renamed from: e */
    private static final String[] f105217e = {f105214b, "SHA-384", "SHA-512"};

    /* renamed from: a */
    private static boolean m112667a(File file) {
        return file != null && file.exists() && file.length() > 0;
    }

    /* renamed from: a */
    private static boolean m112668a(String str) {
        for (String str2 : f105217e) {
            if (str2.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static String fileSHA256Encrypt(File file) {
        return fileSHAEncrypt(file, f105214b);
    }

    public static String inputStreamSHA256Encrypt(InputStream inputStream) {
        return inputStream == null ? "" : inputStreamSHAEncrypt(inputStream, f105214b);
    }

    public static String inputStreamSHAEncrypt(InputStream inputStream, String str) throws IOException {
        if (inputStream == null) {
            return "";
        }
        byte[] bArr = new byte[8192];
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance(str);
                while (true) {
                    int i11 = inputStream.read(bArr);
                    if (i11 < 0) {
                        String strByteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
                        C27867a.m112708a(inputStream);
                        return strByteArray2HexStr;
                    }
                    if (i11 > 0) {
                        messageDigest.update(bArr, 0, i11);
                    }
                }
            } catch (IOException | NoSuchAlgorithmException unused) {
                C27868b.m112717b(f105215c, "inputstraem exception");
                C27867a.m112708a(inputStream);
                return "";
            }
        } catch (Throwable th2) {
            C27867a.m112708a(inputStream);
            throw th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String fileSHAEncrypt(File file, String str) throws Throwable {
        FileInputStream fileInputStream;
        if (!TextUtils.isEmpty(str) && m112668a(str)) {
            if (!m112667a(file)) {
                C27868b.m112717b(f105215c, "file is not valid");
                return "";
            }
            ExifInterface.SeekableByteOrderedDataInputStream seekableByteOrderedDataInputStream = 0;
            String strByteArray2HexStr = null;
            try {
                try {
                    MessageDigest messageDigest = MessageDigest.getInstance(str);
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[8192];
                        boolean z11 = false;
                        while (true) {
                            int i11 = fileInputStream.read(bArr);
                            if (i11 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i11);
                            z11 = true;
                        }
                        if (z11) {
                            strByteArray2HexStr = HexUtil.byteArray2HexStr(messageDigest.digest());
                        }
                        C27867a.m112708a((InputStream) fileInputStream);
                        return strByteArray2HexStr;
                    } catch (IOException e11) {
                        e = e11;
                        C27868b.m112717b(f105215c, "IOException" + e.getMessage());
                        C27867a.m112708a((InputStream) fileInputStream);
                        return null;
                    } catch (NoSuchAlgorithmException e12) {
                        e = e12;
                        C27868b.m112717b(f105215c, "NoSuchAlgorithmException" + e.getMessage());
                        C27867a.m112708a((InputStream) fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    seekableByteOrderedDataInputStream = "";
                    C27867a.m112708a((InputStream) seekableByteOrderedDataInputStream);
                    throw th;
                }
            } catch (IOException e13) {
                e = e13;
                fileInputStream = null;
            } catch (NoSuchAlgorithmException e14) {
                e = e14;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                C27867a.m112708a((InputStream) seekableByteOrderedDataInputStream);
                throw th;
            }
        } else {
            C27868b.m112717b(f105215c, "algorithm is empty or not safe");
            return "";
        }
    }

    public static boolean validateFileSHA(File file, String str, String str2) {
        if (!TextUtils.isEmpty(str) && m112668a(str2)) {
            return str.equals(fileSHAEncrypt(file, str2));
        }
        C27868b.m112717b(f105215c, "hash value is null || algorithm is illegal");
        return false;
    }

    public static boolean validateFileSHA256(File file, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equalsIgnoreCase(fileSHA256Encrypt(file));
    }

    public static boolean validateInputStreamSHA(InputStream inputStream, String str, String str2) {
        if (!TextUtils.isEmpty(str) && m112668a(str2)) {
            return str.equals(inputStreamSHAEncrypt(inputStream, str2));
        }
        C27868b.m112717b(f105215c, "hash value is null || algorithm is illegal");
        return false;
    }

    public static boolean validateInputStreamSHA256(InputStream inputStream, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(inputStreamSHA256Encrypt(inputStream));
    }
}
