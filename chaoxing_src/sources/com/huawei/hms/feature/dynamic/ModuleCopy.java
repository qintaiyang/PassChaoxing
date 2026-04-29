package com.huawei.hms.feature.dynamic;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.huawei.hms.common.util.Logger;
import com.huawei.hms.feature.dynamic.p308f.C27340d;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class ModuleCopy {

    /* renamed from: a */
    public static final String f102950a = "ModuleCopy";

    /* renamed from: b */
    public static final int f102951b = 2048;

    /* renamed from: c */
    public static final int f102952c = 0;

    /* renamed from: d */
    public static final int f102953d = 1;

    /* renamed from: e */
    public static final String f102954e = "module_uri_path";

    /* renamed from: f */
    public static final String f102955f = "loader_uri_path";

    /* renamed from: g */
    public static final String f102956g = "dynamic_modules";

    /* renamed from: h */
    public static final String f102957h = ".apk";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.feature.dynamic.ModuleCopy$a */
    public static class RunnableC27325a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String f102958a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27325a(String str) {
            this.f102958a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ModuleCopy.m109832c(this.f102958a);
            } catch (SecurityException unused) {
                Logger.m109759w(ModuleCopy.f102950a, "Delete file failed: SecurityException.");
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.huawei.hms.feature.dynamic.ModuleCopy$b */
    public static class RunnableC27326b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ String[] f102959a;

        /* renamed from: b */
        public final /* synthetic */ int f102960b;

        /* renamed from: c */
        public final /* synthetic */ String f102961c;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC27326b(String[] strArr, int i11, String str) {
            this.f102959a = strArr;
            this.f102960b = i11;
            this.f102961c = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            for (String str : this.f102959a) {
                if (Integer.parseInt(str) < this.f102960b) {
                    Logger.m109755i(ModuleCopy.f102950a, "Delete low version:" + this.f102960b + " in modulePath.");
                    ModuleCopy.m109832c(this.f102961c + File.separator + str);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: a */
    public static int m109824a(String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            Logger.m109755i(f102950a, "No version dirs in module path, need mkdir.");
            return 0;
        }
        int iMax = 0;
        for (String str : strArr) {
            iMax = Math.max(Integer.parseInt(str), iMax);
        }
        return iMax;
    }

    /* renamed from: b */
    public static void m109831b(String str) {
        C27330c.m109833a(1, "DeleteFile").execute(new RunnableC27325a(str));
    }

    public static void clearLowVersionModule(int i11, String str, String[] strArr, String str2) {
        C27330c.m109833a(1, str2).execute(new RunnableC27326b(strArr, i11, str));
    }

    public static boolean isLocalModuleFile(Context context, String str) throws IOException {
        if (context == null || TextUtils.isEmpty(str)) {
            Logger.m109759w(f102950a, "context or filePath is null.");
            return false;
        }
        try {
            return new File(str).getCanonicalPath().startsWith(getProtectedPath(context) + File.separator + "dynamic_modules");
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static String m109825a(Context context, Bundle bundle, int i11, Uri uri) {
        String str;
        String string;
        String strValueOf;
        StringBuilder sb2;
        String[] list;
        int iM109824a;
        if (i11 == 0) {
            str = InterfaceC27329b.f102988j;
            string = bundle.getString(InterfaceC27329b.f102988j);
            strValueOf = String.valueOf(bundle.getInt(InterfaceC27329b.f102989k));
            sb2 = new StringBuilder();
        } else {
            str = InterfaceC27329b.f102994p;
            string = bundle.getString(InterfaceC27329b.f102994p);
            strValueOf = String.valueOf(bundle.getInt(InterfaceC27329b.f102995q));
            sb2 = new StringBuilder();
        }
        sb2.append(bundle.getString(str));
        sb2.append(".apk");
        String string2 = sb2.toString();
        try {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(getProtectedPath(context));
            String str2 = File.separator;
            sb3.append(str2);
            sb3.append("dynamic_modules");
            sb3.append(str2);
            sb3.append(string);
            String string3 = sb3.toString();
            String str3 = string3 + str2 + strValueOf;
            String str4 = str3 + str2 + string2;
            if (new File(string3).exists() && (iM109824a = m109824a((list = new File(string3).list()))) >= Integer.parseInt(strValueOf)) {
                clearLowVersionModule(iM109824a, string3, list, f102950a);
                return string3 + str2 + iM109824a + str2 + string2;
            }
            return m109826a(context, str3, uri, str4);
        } catch (IOException e11) {
            Logger.m109759w(f102950a, "request modulePath error: " + e11.getMessage());
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003c  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m109832c(String str) {
        boolean z11;
        File file = new File(str);
        if (!file.isDirectory() || file.list() == null) {
            z11 = true;
        } else {
            z11 = true;
            for (String str2 : file.list()) {
                if (z11) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(str);
                    sb2.append(File.separator);
                    sb2.append(str2);
                    z11 = m109832c(sb2.toString());
                }
            }
        }
        return z11 && file.delete();
    }

    public static void closeQuietly(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
                Logger.m109752e(f102950a, "An exception occurred while closing the 'Closeable' object.");
            }
        }
    }

    public static void copyModule(Context context, Bundle bundle) {
        if (context == null || bundle == null) {
            Logger.m109752e(f102950a, "The context or module info bundle is null.");
            return;
        }
        boolean zM109829a = m109829a(bundle);
        m109828a(context, bundle, 0);
        if (zM109829a) {
            bundle.putString(InterfaceC27329b.f102996r, bundle.getString(InterfaceC27329b.f102992n));
        } else {
            m109828a(context, bundle, 1);
        }
    }

    public static String getProtectedPath(Context context) throws IOException {
        if (Build.VERSION.SDK_INT >= 24) {
            return context.createDeviceProtectedStorageContext().getDataDir().getCanonicalPath();
        }
        String canonicalPath = context.getFilesDir().getCanonicalPath();
        int iLastIndexOf = canonicalPath.lastIndexOf(File.separator);
        return iLastIndexOf <= 0 ? canonicalPath : canonicalPath.substring(0, iLastIndexOf);
    }

    public static boolean makeDirectory(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return true;
            }
            return file.mkdirs();
        } catch (Exception e11) {
            Logger.m109752e(f102950a, "makeDirectory Exception: " + e11.getMessage());
            return false;
        }
    }

    public static String trimLastSection(String str) {
        int iLastIndexOf = str.lastIndexOf(File.separator);
        return iLastIndexOf <= 0 ? str : str.substring(0, iLastIndexOf);
    }

    /* renamed from: a */
    public static String m109826a(Context context, String str, Uri uri, String str2) throws Throwable {
        if (!makeDirectory(str)) {
            Logger.m109752e(f102950a, "makeDirectory return false");
            return null;
        }
        m109827a(context, uri, str2);
        if (C27340d.m109851b(context, str2)) {
            return str2;
        }
        Logger.m109759w(f102950a, "The coped module apk is invalid.");
        m109831b(str2);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* renamed from: a */
    public static void m109827a(Context context, Uri uri, String str) throws Throwable {
        InputStream inputStreamOpenInputStream;
        IOException e11;
        FileNotFoundException e12;
        InputStream inputStream;
        StringBuilder sb2;
        String message;
        BufferedOutputStream bufferedOutputStream = null;
        try {
            try {
                inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            } catch (Throwable th2) {
                th = th2;
                inputStream = context;
            }
        } catch (FileNotFoundException e13) {
            e12 = e13;
            inputStreamOpenInputStream = null;
        } catch (IOException e14) {
            e11 = e14;
            inputStreamOpenInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
        try {
            if (inputStreamOpenInputStream == null) {
                Logger.m109759w(f102950a, "Get input stream failed: null.");
                closeQuietly(inputStreamOpenInputStream);
                closeQuietly(null);
                return;
            }
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(str));
            try {
                byte[] bArr = new byte[2048];
                while (true) {
                    int i11 = inputStreamOpenInputStream.read(bArr);
                    if (i11 == -1) {
                        closeQuietly(inputStreamOpenInputStream);
                        closeQuietly(bufferedOutputStream2);
                        return;
                    }
                    bufferedOutputStream2.write(bArr, 0, i11);
                }
            } catch (FileNotFoundException e15) {
                bufferedOutputStream = bufferedOutputStream2;
                e12 = e15;
                sb2 = new StringBuilder();
                sb2.append("FileNotFoundException:");
                message = e12.getMessage();
                context = inputStreamOpenInputStream;
                sb2.append(message);
                Logger.m109752e(f102950a, sb2.toString());
                closeQuietly(context);
                closeQuietly(bufferedOutputStream);
            } catch (IOException e16) {
                bufferedOutputStream = bufferedOutputStream2;
                e11 = e16;
                sb2 = new StringBuilder();
                sb2.append("IOException ");
                message = e11.getMessage();
                context = inputStreamOpenInputStream;
                sb2.append(message);
                Logger.m109752e(f102950a, sb2.toString());
                closeQuietly(context);
                closeQuietly(bufferedOutputStream);
            } catch (Throwable th4) {
                th = th4;
                bufferedOutputStream = bufferedOutputStream2;
                inputStream = inputStreamOpenInputStream;
                closeQuietly(inputStream);
                closeQuietly(bufferedOutputStream);
                throw th;
            }
        } catch (FileNotFoundException e17) {
            e12 = e17;
        } catch (IOException e18) {
            e11 = e18;
        } catch (Throwable th5) {
            th = th5;
            th = th;
            inputStream = inputStreamOpenInputStream;
            closeQuietly(inputStream);
            closeQuietly(bufferedOutputStream);
            throw th;
        }
    }

    /* renamed from: a */
    public static void m109828a(Context context, Bundle bundle, int i11) {
        String string = bundle.getString(i11 == 0 ? f102954e : f102955f);
        Logger.m109755i(f102950a, "path:" + string);
        String strM109825a = m109825a(context, bundle, i11, Uri.parse(string));
        if (TextUtils.isEmpty(strM109825a)) {
            Logger.m109759w(f102950a, "checkModulePath failed: null.");
        } else if (i11 == 0) {
            bundle.putString(InterfaceC27329b.f102992n, strM109825a);
        } else {
            bundle.putString(InterfaceC27329b.f102996r, strM109825a);
        }
    }

    /* renamed from: a */
    public static boolean m109829a(Bundle bundle) {
        return TextUtils.equals(bundle.getString(InterfaceC27329b.f102992n), bundle.getString(InterfaceC27329b.f102996r));
    }
}
