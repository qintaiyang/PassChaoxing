package com.huawei.hms.hatool;

import com.huawei.secure.android.common.encrypt.hash.PBKDF2;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import com.huawei.secure.android.common.encrypt.utils.HexUtil;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.huawei.hms.hatool.x */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C27464x {

    /* renamed from: a */
    private String f103362a = AbstractC27451q0.m110400i().getFilesDir().getPath();

    /* renamed from: b */
    private String m110495b(String str) throws Throwable {
        File file = new File(m110491a(str), "hianalytics_" + str);
        if (m110493a(file)) {
            return C27434k1.m110289a(file);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(128);
        C27434k1.m110292a(file, strGenerateSecureRandomStr);
        return strGenerateSecureRandomStr;
    }

    /* renamed from: a */
    public String m110500a() throws Throwable {
        String strM110495b;
        String strM110495b2;
        String strM110495b3;
        String strM110495b4;
        String strM110499d = m110499d();
        if (m110496b()) {
            C27460v.m110474c("hmsSdk", "refresh components");
            strM110495b = EncryptUtil.generateSecureRandomStr(128);
            m110492a("aprpap", strM110495b);
            strM110495b2 = EncryptUtil.generateSecureRandomStr(128);
            m110492a("febdoc", strM110495b2);
            strM110495b3 = EncryptUtil.generateSecureRandomStr(128);
            m110492a("marfil", strM110495b3);
            strM110495b4 = EncryptUtil.generateSecureRandomStr(128);
            m110492a("maywnj", strM110495b4);
            C27411d.m110162b(AbstractC27451q0.m110400i(), "Privacy_MY", "assemblyFlash", System.currentTimeMillis());
        } else {
            strM110495b = m110495b("aprpap");
            strM110495b2 = m110495b("febdoc");
            strM110495b3 = m110495b("marfil");
            strM110495b4 = m110495b("maywnj");
        }
        return HexUtil.byteArray2HexStr(PBKDF2.pbkdf2(m110494a(strM110495b, strM110495b2, strM110495b3, strM110499d), HexUtil.hexStr2ByteArray(strM110495b4), 10000, 16));
    }

    /* renamed from: a */
    private String m110491a(String str) {
        return this.f103362a + "/hms/component/".replace("component", str);
    }

    /* renamed from: b */
    private boolean m110496b() {
        long jM110157a = C27411d.m110157a(AbstractC27451q0.m110400i(), "Privacy_MY", "assemblyFlash", -1L);
        if (-1 != jM110157a) {
            return System.currentTimeMillis() - jM110157a > 31536000000L;
        }
        C27460v.m110474c("hmsSdk", "First init components");
        return true;
    }

    /* renamed from: c */
    public static boolean m110498c() {
        return m110497b(new File(AbstractC27451q0.m110400i().getFilesDir().getPath() + "/hms"));
    }

    /* renamed from: d */
    private String m110499d() {
        return "f6040d0e807aaec325ecf44823765544e92905158169f694b282bf17388632cf95a83bae7d2d235c1f039b0df1dcca5fda619b6f7f459f2ff8d70ddb7b601592fe29fcae58c028f319b3b12495e67aa5390942a997a8cb572c8030b2df5c2b622608bea02b0c3e5d4dff3f72c9e3204049a45c0760cd3604af8d57f0e0c693cc";
    }

    /* renamed from: a */
    private void m110492a(String str, String str2) throws Throwable {
        File file = new File(m110491a(str));
        File file2 = new File(m110491a(str), "hianalytics_" + str);
        if (!file.exists() && file.mkdirs()) {
            C27460v.m110474c("hmsSdk", "file directory is mkdirs");
        }
        if (m110493a(file2)) {
            C27434k1.m110292a(file2, str2);
        } else {
            C27460v.m110479f("hmsSdk", "refreshComponent():file is not found,and file is create failed");
        }
    }

    /* renamed from: b */
    private static boolean m110497b(File file) {
        File[] fileArrListFiles;
        if (file == null || !file.exists() || !file.isDirectory() || (fileArrListFiles = file.listFiles()) == null || fileArrListFiles.length == 0) {
            return false;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isFile()) {
                if (!file2.delete()) {
                    C27460v.m110474c("hmsSdk", "delete file failed : " + file2.getName());
                }
            } else if (file2.isDirectory()) {
                m110497b(file2);
            }
        }
        return file.delete();
    }

    /* renamed from: a */
    private boolean m110493a(File file) {
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            C27460v.m110479f("hmsSdk", "create new file error!");
            return false;
        }
    }

    /* renamed from: a */
    private char[] m110494a(String str, String str2, String str3, String str4) throws UnsupportedEncodingException {
        byte[] bArrHexStr2ByteArray = HexUtil.hexStr2ByteArray(str);
        byte[] bArrHexStr2ByteArray2 = HexUtil.hexStr2ByteArray(str2);
        byte[] bArrHexStr2ByteArray3 = HexUtil.hexStr2ByteArray(str3);
        byte[] bArrHexStr2ByteArray4 = HexUtil.hexStr2ByteArray(str4);
        int length = bArrHexStr2ByteArray.length;
        if (length > bArrHexStr2ByteArray2.length) {
            length = bArrHexStr2ByteArray2.length;
        }
        if (length > bArrHexStr2ByteArray3.length) {
            length = bArrHexStr2ByteArray3.length;
        }
        if (length > bArrHexStr2ByteArray4.length) {
            length = bArrHexStr2ByteArray4.length;
        }
        char[] cArr = new char[length];
        for (int i11 = 0; i11 < length; i11++) {
            cArr[i11] = (char) (((bArrHexStr2ByteArray[i11] ^ bArrHexStr2ByteArray2[i11]) ^ bArrHexStr2ByteArray3[i11]) ^ bArrHexStr2ByteArray4[i11]);
        }
        return cArr;
    }
}
