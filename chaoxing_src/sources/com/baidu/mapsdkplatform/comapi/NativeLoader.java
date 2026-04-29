package com.baidu.mapsdkplatform.comapi;

import android.annotation.TargetApi;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashSet;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import tv.cjump.jni.DeviceUtils;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class NativeLoader {

    /* renamed from: a */
    private static final String f13841a = "NativeLoader";

    /* renamed from: b */
    private static Context f13842b;

    /* renamed from: e */
    private static NativeLoader f13845e;

    /* renamed from: c */
    private static final Set<String> f13843c = new HashSet();

    /* renamed from: d */
    private static final Set<String> f13844d = new HashSet();

    /* renamed from: f */
    private static EnumC4967c f13846f = EnumC4967c.ARMEABI;

    /* renamed from: g */
    private static boolean f13847g = false;

    /* renamed from: h */
    private static String f13848h = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$a */
    public class C4965a implements FilenameFilter {

        /* renamed from: a */
        final /* synthetic */ String f13849a;

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return (str == null || !str.contains("libBaiduMapSDK_") || str.contains(this.f13849a)) ? false : true;
        }

        public C4965a(String str) {
            this.f13849a = str;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$c */
    public enum EnumC4967c {
        ARMEABI("armeabi"),
        ARMV7("armeabi-v7a"),
        ARM64("arm64-v8a"),
        X86(DeviceUtils.ABI_X86),
        X86_64("x86_64");


        /* renamed from: g */
        private String f13858g;

        /* renamed from: a */
        public String m14809a() {
            return this.f13858g;
        }

        EnumC4967c(String str) {
            this.f13858g = str;
        }
    }

    /* renamed from: a */
    public static void m14796a(boolean z11, String str) {
        f13847g = z11;
        f13848h = str;
    }

    /* renamed from: b */
    private boolean m14800b(String str) {
        try {
            Set<String> set = f13843c;
            synchronized (set) {
                try {
                    if (set.contains(str)) {
                        return true;
                    }
                    System.loadLibrary(str);
                    synchronized (set) {
                        set.add(str);
                    }
                    return true;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th3.printStackTrace();
            return m14797a(str);
        }
    }

    /* renamed from: c */
    private boolean m14803c(String str, String str2) {
        EnumC4967c enumC4967c = EnumC4967c.ARMEABI;
        if (m14798a(str2, enumC4967c)) {
            return m14808g(str2, str);
        }
        Log.e(f13841a, "found lib " + enumC4967c.m14809a() + "/" + str + ".so error");
        return false;
    }

    /* renamed from: d */
    private boolean m14805d(String str, String str2) {
        return !m14798a(str2, EnumC4967c.ARMV7) ? m14803c(str, str2) : m14808g(str2, str);
    }

    public synchronized boolean loadLibrary(String str) {
        if (!f13847g) {
            return m14800b(str);
        }
        String str2 = f13848h;
        if (str2 == null || str2.isEmpty()) {
            Log.e(f13841a, "Given custom so file path is null, please check!");
            return false;
        }
        return m14797a(str);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.baidu.mapsdkplatform.comapi.NativeLoader$b */
    public static /* synthetic */ class C4966b {

        /* renamed from: a */
        static final /* synthetic */ int[] f13851a;

        static {
            int[] iArr = new int[EnumC4967c.values().length];
            f13851a = iArr;
            try {
                iArr[EnumC4967c.ARM64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13851a[EnumC4967c.ARMV7.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13851a[EnumC4967c.ARMEABI.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f13851a[EnumC4967c.X86_64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f13851a[EnumC4967c.X86.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: e */
    private boolean m14806e(String str, String str2) {
        return !m14798a(str2, EnumC4967c.X86_64) ? m14807f(str, str2) : m14808g(str2, str);
    }

    /* renamed from: f */
    private boolean m14807f(String str, String str2) {
        return !m14798a(str2, EnumC4967c.X86) ? m14805d(str, str2) : m14808g(str2, str);
    }

    /* renamed from: g */
    private boolean m14808g(String str, String str2) {
        try {
            System.loadLibrary(new File(m14799b(), str).getAbsolutePath());
            Set<String> set = f13843c;
            synchronized (set) {
                set.add(str2);
            }
            m14794a(str, str2);
            return true;
        } catch (Throwable th2) {
            Set<String> set2 = f13844d;
            synchronized (set2) {
                set2.add(str2);
                m14795a(th2);
                return false;
            }
        }
    }

    public static synchronized NativeLoader getInstance() {
        try {
            if (f13845e == null) {
                f13845e = new NativeLoader();
                f13846f = m14802c();
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f13845e;
    }

    public static void setContext(Context context) {
        f13842b = context;
    }

    private NativeLoader() {
    }

    /* renamed from: a */
    private boolean m14797a(String str) {
        boolean zM14801b;
        String strMapLibraryName = System.mapLibraryName(str);
        Set<String> set = f13843c;
        synchronized (set) {
            try {
                if (set.contains(str)) {
                    return true;
                }
                int i11 = C4966b.f13851a[f13846f.ordinal()];
                if (i11 == 1) {
                    zM14801b = m14801b(str, strMapLibraryName);
                } else if (i11 == 2) {
                    zM14801b = m14805d(str, strMapLibraryName);
                } else if (i11 == 3) {
                    zM14801b = m14803c(str, strMapLibraryName);
                } else if (i11 != 4) {
                    zM14801b = i11 != 5 ? false : m14807f(str, strMapLibraryName);
                } else {
                    zM14801b = m14806e(str, strMapLibraryName);
                }
                synchronized (set) {
                    set.add(str);
                }
                return zM14801b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @TargetApi(21)
    /* renamed from: c */
    private static EnumC4967c m14802c() {
        String str = Build.SUPPORTED_ABIS[0];
        if (str == null) {
            return EnumC4967c.ARMEABI;
        }
        if (str.contains("arm") && str.contains("v7")) {
            f13846f = EnumC4967c.ARMV7;
        }
        if (str.contains("arm") && str.contains("64") && m14804d()) {
            f13846f = EnumC4967c.ARM64;
        }
        if (str.contains(DeviceUtils.ABI_X86)) {
            if (str.contains("64")) {
                f13846f = EnumC4967c.X86_64;
            } else {
                f13846f = EnumC4967c.X86;
            }
        }
        return f13846f;
    }

    /* renamed from: d */
    private static boolean m14804d() {
        if (Build.VERSION.SDK_INT >= 23) {
            return Process.is64Bit();
        }
        return Build.CPU_ABI.equals(Build.SUPPORTED_64_BIT_ABIS[0]);
    }

    /* renamed from: b */
    private boolean m14801b(String str, String str2) {
        if (!m14798a(str2, EnumC4967c.ARM64)) {
            return m14805d(str, str2);
        }
        return m14808g(str2, str);
    }

    /* renamed from: b */
    private String m14799b() {
        if (f13842b == null) {
            return "";
        }
        File file = new File(f13842b.getFilesDir(), "libs" + File.separator + f13846f.m14809a());
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: a */
    private boolean m14798a(String str, EnumC4967c enumC4967c) throws Throwable {
        String strM14791a;
        ZipFile zipFile;
        File file = new File(m14799b(), str);
        if (file.exists() && file.length() > 0) {
            return true;
        }
        String str2 = m14792a(enumC4967c) + str;
        if (!f13847g) {
            strM14791a = m14791a();
        } else {
            strM14791a = f13848h;
        }
        if (strM14791a == null || strM14791a.isEmpty()) {
            return false;
        }
        ZipFile zipFile2 = null;
        try {
            try {
                zipFile = new ZipFile(strM14791a);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e11) {
            e = e11;
        }
        try {
            ZipEntry entry = zipFile.getEntry(str2);
            if (entry == null) {
                try {
                    zipFile.close();
                    return false;
                } catch (IOException e12) {
                    Log.e(f13841a, "Release file failed", e12);
                    return false;
                }
            }
            m14793a(zipFile.getInputStream(entry), new FileOutputStream(new File(m14799b(), str)));
            try {
                zipFile.close();
                return true;
            } catch (IOException e13) {
                Log.e(f13841a, "Release file failed", e13);
                return true;
            }
        } catch (Exception e14) {
            e = e14;
            zipFile2 = zipFile;
            Log.e(f13841a, "Copy library file error", e);
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e15) {
                    Log.e(f13841a, "Release file failed", e15);
                }
            }
            return false;
        } catch (Throwable th3) {
            th = th3;
            zipFile2 = zipFile;
            if (zipFile2 != null) {
                try {
                    zipFile2.close();
                } catch (IOException e16) {
                    Log.e(f13841a, "Release file failed", e16);
                }
            }
            throw th;
        }
    }

    /* renamed from: a */
    private void m14794a(String str, String str2) {
        if (str == null || str.isEmpty() || !str.contains("libBaiduMapSDK_")) {
            return;
        }
        try {
            String[] strArrSplit = str.split("_v");
            if (strArrSplit.length <= 1) {
                return;
            }
            File[] fileArrListFiles = new File(m14799b()).listFiles(new C4965a(strArrSplit[1]));
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return;
            }
            for (File file : fileArrListFiles) {
                file.delete();
            }
        } catch (Exception unused) {
        }
    }

    @TargetApi(8)
    /* renamed from: a */
    private String m14791a() {
        return f13842b == null ? "" : f13842b.getPackageCodePath();
    }

    /* renamed from: a */
    private void m14795a(Throwable th2) {
        Log.e(f13841a, "loadException", th2);
        for (String str : f13844d) {
            Log.e(f13841a, str + " Failed to load.");
        }
    }

    /* renamed from: a */
    private void m14793a(InputStream inputStream, FileOutputStream fileOutputStream) throws IOException {
        byte[] bArr = new byte[4096];
        while (true) {
            try {
                int i11 = inputStream.read(bArr);
                if (i11 == -1) {
                    break;
                } else {
                    fileOutputStream.write(bArr, 0, i11);
                }
            } finally {
            }
        }
        fileOutputStream.flush();
        try {
            inputStream.close();
        } catch (IOException e11) {
            Log.e(f13841a, "Close InputStream error", e11);
        }
        try {
            fileOutputStream.close();
        } catch (IOException e12) {
            Log.e(f13841a, "Close OutputStream error", e12);
        }
    }

    /* renamed from: a */
    private String m14792a(EnumC4967c enumC4967c) {
        return "lib/" + enumC4967c.m14809a() + "/";
    }
}
