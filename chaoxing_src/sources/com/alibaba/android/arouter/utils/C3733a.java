package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.util.Log;
import com.alibaba.android.arouter.launcher.C3731a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p729l0.C37287b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.android.arouter.utils.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3733a {

    /* renamed from: a */
    public static final String f7386a = ".classes";

    /* renamed from: b */
    public static final String f7387b = ".zip";

    /* renamed from: c */
    public static final String f7388c = "code_cache" + File.separator + "secondary-dexes";

    /* renamed from: d */
    public static final String f7389d = "multidex.version";

    /* renamed from: e */
    public static final String f7390e = "dex.number";

    /* renamed from: f */
    public static final int f7391f = 2;

    /* renamed from: g */
    public static final int f7392g = 1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.alibaba.android.arouter.utils.a$a */
    public class a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ Set val$classNames;
        final /* synthetic */ String val$packageName;
        final /* synthetic */ CountDownLatch val$parserCtl;
        final /* synthetic */ String val$path;

        public a(String str, String str2, Set set, CountDownLatch countDownLatch) {
            this.val$path = str;
            this.val$packageName = str2;
            this.val$classNames = set;
            this.val$parserCtl = countDownLatch;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            DexFile dexFile = null;
            try {
                if (this.val$path.endsWith(".zip")) {
                    dexFile = DexFile.loadDex(this.val$path, this.val$path + ".tmp", 0);
                } else {
                    dexFile = new DexFile(this.val$path);
                }
                Enumeration<String> enumerationEntries = dexFile.entries();
                while (enumerationEntries.hasMoreElements()) {
                    String strNextElement = enumerationEntries.nextElement();
                    if (strNextElement.startsWith(this.val$packageName)) {
                        this.val$classNames.add(strNextElement);
                    }
                }
            } catch (Throwable th2) {
                try {
                    Log.e(C3734b.f7393a, "Scan map file in dex files made error.", th2);
                    if (dexFile != null) {
                    }
                } catch (Throwable th3) {
                    if (dexFile != null) {
                        try {
                            dexFile.close();
                        } catch (Throwable unused) {
                        }
                    }
                    this.val$parserCtl.countDown();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                }
            }
            try {
                dexFile.close();
            } catch (Throwable unused2) {
            }
            this.val$parserCtl.countDown();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001f A[PHI: r1
  0x001f: PHI (r1v9 java.lang.String) = (r1v7 java.lang.String), (r1v7 java.lang.String), (r1v10 java.lang.String) binds: [B:13:0x004f, B:15:0x0053, B:6:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean m9725d() throws NumberFormatException {
        boolean z11 = false;
        String str = null;
        try {
            if (m9726e()) {
                str = "'YunOS'";
                if (Integer.valueOf(System.getProperty("ro.build.version.sdk")).intValue() >= 21) {
                    z11 = true;
                }
            } else {
                str = "'Android'";
                String property = System.getProperty("java.vm.version");
                if (property != null) {
                    Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(property);
                    if (matcher.matches()) {
                        int i11 = Integer.parseInt(matcher.group(1));
                        int i12 = Integer.parseInt(matcher.group(2));
                        if (i11 > 2 || (i11 == 2 && i12 >= 1)) {
                        }
                    }
                }
            }
        } catch (NumberFormatException | Exception unused) {
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("VM with name ");
        sb2.append(str);
        sb2.append(z11 ? " has multidex support" : " does not have multidex support");
        Log.i("ARouter::", sb2.toString());
        return z11;
    }

    /* renamed from: e */
    public static boolean m9726e() {
        try {
            String property = System.getProperty("ro.yunos.version");
            String property2 = System.getProperty("java.vm.name");
            if (property2 == null || !property2.toLowerCase().contains("lemur")) {
                if (property == null) {
                    return false;
                }
                if (property.trim().length() <= 0) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: a */
    public static Set<String> m9722a(Context context, String str) throws InterruptedException, PackageManager.NameNotFoundException, IOException {
        HashSet hashSet = new HashSet();
        List<String> listM9724c = m9724c(context);
        CountDownLatch countDownLatch = new CountDownLatch(listM9724c.size());
        Iterator<String> it = listM9724c.iterator();
        while (it.hasNext()) {
            C37287b.m153251a().execute(new a(it.next(), str, hashSet, countDownLatch));
        }
        countDownLatch.await();
        Log.d("ARouter::", "Filter " + hashSet.size() + " classes by packageName <" + str + ">");
        return hashSet;
    }

    /* renamed from: b */
    public static SharedPreferences m9723b(Context context) {
        return context.getSharedPreferences(f7389d, 4);
    }

    /* renamed from: f */
    public static List<String> m9727f(ApplicationInfo applicationInfo) {
        ArrayList arrayList = new ArrayList();
        String[] strArr = applicationInfo.splitSourceDirs;
        if (strArr != null) {
            arrayList.addAll(Arrays.asList(strArr));
            Log.d("ARouter::", "Found InstantRun support");
            return arrayList;
        }
        try {
            File file = new File((String) Class.forName("com.android.tools.fd.runtime.Paths").getMethod("getDexFileDirectory", String.class).invoke(null, applicationInfo.packageName));
            if (file.exists() && file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    if (file2 != null && file2.exists() && file2.isFile() && file2.getName().endsWith(".dex")) {
                        arrayList.add(file2.getAbsolutePath());
                    }
                }
                Log.d("ARouter::", "Found InstantRun support");
            }
            return arrayList;
        } catch (Exception e11) {
            Log.e("ARouter::", "InstantRun support error, " + e11.getMessage());
            return arrayList;
        }
    }

    /* renamed from: c */
    public static List<String> m9724c(Context context) throws PackageManager.NameNotFoundException, IOException {
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        File file = new File(applicationInfo.sourceDir);
        ArrayList arrayList = new ArrayList();
        arrayList.add(applicationInfo.sourceDir);
        String str = file.getName() + f7386a;
        if (!m9725d()) {
            int i11 = m9723b(context).getInt(f7390e, 1);
            File file2 = new File(applicationInfo.dataDir, f7388c);
            for (int i12 = 2; i12 <= i11; i12++) {
                File file3 = new File(file2, str + i12 + ".zip");
                if (file3.isFile()) {
                    arrayList.add(file3.getAbsolutePath());
                } else {
                    throw new IOException("Missing extracted secondary dex file '" + file3.getPath() + "'");
                }
            }
        }
        if (C3731a.m9674g()) {
            arrayList.addAll(m9727f(applicationInfo));
        }
        return arrayList;
    }
}
