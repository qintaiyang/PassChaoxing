package com.chaoxing.aicommon.utils;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aicommon.utils.m */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5142m {
    /* JADX WARN: Removed duplicated region for block: B:46:0x007b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m15642a(@NonNull File file) throws Throwable {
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
                                int i9 = fileInputStream.read(bArr);
                                if (i9 == -1) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i9);
                            }
                            byte[] bArrDigest = messageDigest.digest();
                            StringBuilder sb = new StringBuilder();
                            for (byte b2 : bArrDigest) {
                                sb.append(String.format("%02x", Byte.valueOf(b2)));
                            }
                            String string = sb.toString();
                            try {
                                fileInputStream.close();
                            } catch (Exception unused) {
                            }
                            return string;
                        } catch (Exception e10) {
                            e = e10;
                            e.printStackTrace();
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (Exception unused2) {
                                }
                            }
                            return null;
                        }
                    } catch (Throwable th) {
                        th = th;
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
            } catch (Exception e11) {
                e = e11;
                fileInputStream = null;
            } catch (Throwable th2) {
                th = th2;
                if (fileInputStream2 != null) {
                }
                throw th;
            }
        }
        return null;
    }

    /* renamed from: b */
    public static String m15643b(@NonNull InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            byte[] bArr = new byte[262144];
            while (true) {
                int i9 = inputStream.read(bArr);
                if (i9 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i9);
            }
            inputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static String m15644c(@NonNull String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                sb.append(String.format("%02x", Byte.valueOf(b2)));
            }
            return sb.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public static String m15645d(@NonNull File file) throws Throwable {
        try {
            String strM15642a = m15642a(file);
            if (strM15642a != null && strM15642a.length() == 32) {
                return strM15642a.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: e */
    public static String m15646e(@NonNull InputStream inputStream) {
        try {
            String strM15643b = m15643b(inputStream);
            if (strM15643b != null && strM15643b.length() == 32) {
                return strM15643b.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: f */
    public static String m15647f(@NonNull String str) {
        try {
            String strM15644c = m15644c(str);
            if (strM15644c != null && strM15644c.length() == 32) {
                return strM15644c.substring(8, 24);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
