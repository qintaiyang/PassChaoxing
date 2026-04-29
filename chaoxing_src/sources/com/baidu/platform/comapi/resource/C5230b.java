package com.baidu.platform.comapi.resource;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.AssetManager;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.mapapi.OpenLogUtil;
import com.baidu.mapsdkplatform.comapi.commonutils.C4979b;
import com.baidu.platform.comapi.JNIInitializer;
import com.baidu.platform.comapi.util.MD5;
import com.baidu.platform.comapi.util.SysOSUtil;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.platform.comapi.resource.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5230b {

    /* renamed from: a */
    public static final C5230b f15218a = new C5230b();

    /* renamed from: b */
    private final SharedPreferences f15219b = JNIInitializer.getCachedContext().getSharedPreferences("engine_resource_sp", 0);

    /* renamed from: b */
    private boolean m16535b(File file, byte[] bArr) throws Throwable {
        if (file != null && file.exists() && bArr != null) {
            FileInputStream fileInputStream = null;
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    byte[] bArr2 = new byte[fileInputStream2.available()];
                    fileInputStream2.read(bArr2);
                    if (Arrays.equals(bArr2, bArr)) {
                        C5229a.m16528a(fileInputStream2);
                        return false;
                    }
                } catch (IOException unused) {
                } catch (Throwable th2) {
                    th = th2;
                    fileInputStream = fileInputStream2;
                    C5229a.m16528a(fileInputStream);
                    throw th;
                }
                fileInputStream = fileInputStream2;
            } catch (IOException unused2) {
            } catch (Throwable th3) {
                th = th3;
            }
            C5229a.m16528a(fileInputStream);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006a A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #3 {all -> 0x004c, blocks: (B:3:0x0001, B:5:0x0008, B:6:0x0014, B:8:0x001e, B:10:0x002e, B:14:0x0050, B:22:0x0060, B:23:0x0064, B:25:0x006a), top: B:36:0x0001 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void m16536a(ResourceList resourceList) {
        File file;
        boolean zM16535b;
        try {
            Context cachedContext = JNIInitializer.getCachedContext();
            boolean zM16534a = false;
            byte[] bArrResVer = null;
            boolean zM16533a = true;
            try {
                String strM16530a = m16530a();
                file = new File(strM16530a, "/ver.dat");
                try {
                    bArrResVer = resourceList.resVer();
                    zM16535b = m16535b(file, bArrResVer);
                    if (zM16535b) {
                        try {
                            AssetManager assets = cachedContext.getAssets();
                            byte[] bArr = new byte[65536];
                            for (String str : resourceList.resList()) {
                                zM16533a = m16533a(assets, bArr, str, strM16530a + "/" + str);
                            }
                        } catch (RuntimeException | Exception unused) {
                            zM16533a = zM16535b;
                            zM16535b = zM16533a;
                            if (zM16535b) {
                                zM16534a = m16534a(file, bArrResVer);
                            }
                            if (OpenLogUtil.isMapLogEnable()) {
                            }
                        }
                    }
                    m16532a(strM16530a);
                    zM16534a = zM16533a;
                } catch (RuntimeException | Exception unused2) {
                }
            } catch (RuntimeException | Exception unused3) {
                file = null;
            }
            if (zM16535b && zM16534a) {
                zM16534a = m16534a(file, bArrResVer);
            }
            if (OpenLogUtil.isMapLogEnable()) {
                C4979b.m14854a().m14857a("initEngineRes firstInit = " + zM16535b + "; isInitSucceed = " + zM16534a);
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private C5230b() {
    }

    /* renamed from: a */
    private String m16530a() {
        String outputDirPath = SysOSUtil.getInstance().getOutputDirPath();
        File file = new File(outputDirPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return outputDirPath;
    }

    /* renamed from: a */
    private boolean m16533a(AssetManager assetManager, byte[] bArr, String str, String str2) throws IOException {
        InputStream inputStreamOpen = null;
        try {
            if (!TextUtils.isEmpty(str) && str.endsWith(".dir")) {
                String strSubstring = str.substring(0, str.indexOf(".dir"));
                String strSubstring2 = str2.substring(0, str2.indexOf(".dir"));
                String[] list = assetManager.list(strSubstring);
                if (list != null && list.length > 0) {
                    File file = new File(strSubstring2);
                    if (file.exists()) {
                        file.delete();
                    }
                    file.mkdirs();
                    for (String str3 : list) {
                        if (!TextUtils.isEmpty(str3)) {
                            m16533a(assetManager, bArr, strSubstring + "/" + str3, strSubstring2 + "/" + str3);
                        }
                    }
                }
            } else {
                inputStreamOpen = assetManager.open(str);
                File file2 = new File(str2);
                File parentFile = file2.getParentFile();
                if (parentFile != null && !parentFile.isDirectory()) {
                    parentFile.mkdirs();
                }
                if (file2.exists()) {
                    file2.delete();
                }
                file2.createNewFile();
                C5229a.m16529a(inputStreamOpen, new FileOutputStream(file2), bArr);
            }
            C5229a.m16528a(inputStreamOpen);
            return true;
        } catch (Exception unused) {
            C5229a.m16528a(null);
            return false;
        } catch (Throwable th2) {
            C5229a.m16528a(null);
            throw th2;
        }
    }

    /* renamed from: a */
    private boolean m16534a(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream;
        if (file != null && bArr != null) {
            FileOutputStream fileOutputStream2 = null;
            try {
                if (file.exists()) {
                    file.delete();
                }
                file.createNewFile();
                fileOutputStream = new FileOutputStream(file);
            } catch (Exception unused) {
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                fileOutputStream.write(bArr);
                C5229a.m16528a(fileOutputStream);
                return true;
            } catch (Exception unused2) {
                fileOutputStream2 = fileOutputStream;
                C5229a.m16528a(fileOutputStream2);
                return false;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                C5229a.m16528a(fileOutputStream2);
                throw th;
            }
        }
        return false;
    }

    /* renamed from: a */
    private void m16532a(String str) {
        if (this.f15219b == null) {
            return;
        }
        File file = new File(str, "shader/");
        String mD5String = MD5.getMD5String(Build.FINGERPRINT);
        if (!file.exists()) {
            this.f15219b.edit().putString(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, mD5String).commit();
            return;
        }
        String string = this.f15219b.getString(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, "");
        if (TextUtils.isEmpty(string) || !(string.equals(mD5String) || MD5.getMD5String(string).equals(mD5String))) {
            m16531a(file);
            if (file.exists()) {
                return;
            }
            this.f15219b.edit().putString(HiAnalyticsConstant.HaKey.BI_KEY_FINGERPRINT, mD5String).commit();
        }
    }

    /* renamed from: a */
    private static void m16531a(File file) {
        if (file == null) {
            return;
        }
        if (!file.isFile() && (!file.exists() || file.list() == null || file.list().length != 0)) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (int i11 = 0; i11 < fileArrListFiles.length; i11++) {
                    m16531a(fileArrListFiles[i11]);
                    fileArrListFiles[i11].delete();
                }
            }
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        file.delete();
    }
}
