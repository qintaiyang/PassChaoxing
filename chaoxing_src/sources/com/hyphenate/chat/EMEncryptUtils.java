package com.hyphenate.chat;

import android.util.Base64;
import com.hyphenate.util.EMLog;
import com.hyphenate.util.EasyUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import org.android.agoo.common.AgooConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class EMEncryptUtils {
    private static final String TAG = "encrypt";

    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void decryptFile(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        int length;
        byte[] bArr;
        int i11;
        RandomAccessFile randomAccessFile2 = null;
        FileOutputStream fileOutputStream2 = null;
        randomAccessFile2 = null;
        try {
            try {
                EMLog.m113210d(TAG, "decrypt file:" + str);
                randomAccessFile = new RandomAccessFile(str, "r");
                try {
                    length = (int) randomAccessFile.length();
                    bArr = new byte[length];
                    i11 = randomAccessFile.read(bArr);
                } catch (Exception e11) {
                    e = e11;
                    fileOutputStream = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (randomAccessFile != null) {
                    }
                    if (fileOutputStream2 != null) {
                    }
                }
            } catch (Exception unused) {
                return;
            }
        } catch (Exception e12) {
            e = e12;
            fileOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            fileOutputStream = null;
            randomAccessFile = randomAccessFile2;
            fileOutputStream2 = fileOutputStream;
            if (randomAccessFile != null) {
            }
            if (fileOutputStream2 != null) {
            }
        }
        if (i11 != length) {
            EMLog.m113211e(TAG, "error read file, file len:" + length + " readLen:" + i11);
            try {
                randomAccessFile.close();
                return;
            } catch (Exception unused2) {
                return;
            }
        }
        byte[] bArrDecrypt = EMClient.getInstance().getEncryptProvider().decrypt(bArr, str2);
        fileOutputStream = new FileOutputStream(str, false);
        try {
            fileOutputStream.write(bArrDecrypt);
            EMLog.m113210d(TAG, "decrypted file:" + str);
            try {
                randomAccessFile.close();
            } catch (Exception unused3) {
            }
            fileOutputStream.close();
        } catch (Exception e13) {
            e = e13;
            randomAccessFile2 = randomAccessFile;
            try {
                e.printStackTrace();
                if (randomAccessFile2 != null) {
                    try {
                        randomAccessFile2.close();
                    } catch (Exception unused4) {
                    }
                }
                if (fileOutputStream != null) {
                    fileOutputStream.close();
                }
            } catch (Throwable th4) {
                th = th4;
                randomAccessFile = randomAccessFile2;
                fileOutputStream2 = fileOutputStream;
                if (randomAccessFile != null) {
                    try {
                        randomAccessFile.close();
                    } catch (Exception unused5) {
                    }
                }
                if (fileOutputStream2 != null) {
                    throw th;
                }
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Exception unused6) {
                    throw th;
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream2 = fileOutputStream;
            if (randomAccessFile != null) {
            }
            if (fileOutputStream2 != null) {
            }
        }
    }

    public static String decryptMessage(String str, String str2) {
        try {
            EMLog.m113210d(TAG, "encrypted str:" + str);
            byte[] bArrDecode = Base64.decode(str, 0);
            EMLog.m113210d(TAG, "base64 decode bytes:" + EasyUtils.convertByteArrayToString(bArrDecode));
            byte[] bArrDecrypt = EMClient.getInstance().getEncryptProvider().decrypt(bArrDecode, str2);
            EMLog.m113210d(TAG, "decrypt bytes:" + EasyUtils.convertByteArrayToString(bArrDecrypt));
            String str3 = new String(bArrDecrypt, "UTF-8");
            EMLog.m113210d(TAG, "descripted str:" + str3);
            return str3;
        } catch (Exception e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00e7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String encryptFile(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2 = null;
        FileOutputStream fileOutputStream2 = null;
        randomAccessFile2 = null;
        try {
            EMLog.m113210d(TAG, "try to encrypt file:" + str);
            randomAccessFile = new RandomAccessFile(str, "r");
        } catch (Exception e11) {
            e = e11;
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream = null;
            randomAccessFile = randomAccessFile2;
            fileOutputStream2 = fileOutputStream;
            if (randomAccessFile != null) {
            }
            if (fileOutputStream2 != null) {
            }
        }
        try {
            int length = (int) randomAccessFile.length();
            EMLog.m113210d(TAG, "try to encrypt file:" + str + " original len:" + length);
            byte[] bArr = new byte[length];
            int i11 = randomAccessFile.read(bArr);
            if (i11 != length) {
                EMLog.m113211e(TAG, "error read file, file len:" + length + " readLen:" + i11);
                randomAccessFile.close();
                try {
                    randomAccessFile.close();
                } catch (Exception unused) {
                }
                return str;
            }
            byte[] bArrEncrypt = EMClient.getInstance().getEncryptProvider().encrypt(bArr, str2);
            int iLastIndexOf = str.lastIndexOf(46);
            File fileCreateTempFile = File.createTempFile(AgooConstants.MESSAGE_ENCRYPTED, iLastIndexOf >= 0 ? str.substring(iLastIndexOf) : null);
            fileOutputStream = new FileOutputStream(fileCreateTempFile);
            try {
                fileOutputStream.write(bArrEncrypt);
                String absolutePath = fileCreateTempFile.getAbsolutePath();
                EMLog.m113210d(TAG, "generated encrypted file:" + absolutePath);
                try {
                    randomAccessFile.close();
                } catch (Exception unused2) {
                }
                try {
                    fileOutputStream.close();
                } catch (Exception unused3) {
                }
                return absolutePath;
            } catch (Exception e12) {
                e = e12;
                randomAccessFile2 = randomAccessFile;
                try {
                    e.printStackTrace();
                    if (randomAccessFile2 != null) {
                        try {
                            randomAccessFile2.close();
                        } catch (Exception unused4) {
                        }
                    }
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (Exception unused5) {
                        }
                    }
                    return str;
                } catch (Throwable th3) {
                    th = th3;
                    randomAccessFile = randomAccessFile2;
                    fileOutputStream2 = fileOutputStream;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (Exception unused6) {
                        }
                    }
                    if (fileOutputStream2 != null) {
                        throw th;
                    }
                    try {
                        fileOutputStream2.close();
                        throw th;
                    } catch (Exception unused7) {
                        throw th;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream2 = fileOutputStream;
                if (randomAccessFile != null) {
                }
                if (fileOutputStream2 != null) {
                }
            }
        } catch (Exception e13) {
            e = e13;
            fileOutputStream = null;
        } catch (Throwable th5) {
            th = th5;
            if (randomAccessFile != null) {
            }
            if (fileOutputStream2 != null) {
            }
        }
    }

    public static String encryptMessage(String str, String str2) throws UnsupportedEncodingException {
        try {
            EMEncryptProvider encryptProvider = EMClient.getInstance().getEncryptProvider();
            byte[] bytes = str.getBytes("UTF-8");
            EMLog.m113210d(TAG, "utf-8 bytes:" + EasyUtils.convertByteArrayToString(bytes));
            byte[] bArrEncrypt = encryptProvider.encrypt(bytes, str2);
            EMLog.m113210d(TAG, "encrypted bytes:" + EasyUtils.convertByteArrayToString(bArrEncrypt));
            byte[] bArrEncode = Base64.encode(bArrEncrypt, 0);
            EMLog.m113210d(TAG, "base64 bytes:" + EasyUtils.convertByteArrayToString(bArrEncode));
            String str3 = new String(bArrEncode);
            EMLog.m113210d(TAG, "encrypted str:" + str3);
            return str3;
        } catch (Exception e11) {
            e11.printStackTrace();
            EMLog.m113211e(TAG, "encryption error, send plain msg");
            return str;
        }
    }
}
