package com.chaoxing.mobile;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.util.DisplayMetrics;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.chaoxing.android.util.StorageUnit;
import com.chaoxing.mobile.chat.util.C10018h0;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C20276p {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.p$a */
    public class a implements Iterator<String> {

        /* renamed from: a */
        public String f74800a = null;

        /* renamed from: b */
        public final /* synthetic */ BufferedReader f74801b;

        public a(final BufferedReader val$finalReader) {
            this.f74801b = val$finalReader;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (this.f74800a == null && !hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f74800a;
            this.f74800a = null;
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f74800a != null) {
                return true;
            }
            try {
                String line = this.f74801b.readLine();
                this.f74800a = line;
                return line != null;
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.p$b */
    public class b implements Iterator<String> {

        /* renamed from: a */
        public String f74802a = null;

        /* renamed from: b */
        public final /* synthetic */ BufferedReader f74803b;

        public b(final BufferedReader val$finalReader) {
            this.f74803b = val$finalReader;
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String next() {
            if (this.f74802a == null && !hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.f74802a;
            this.f74802a = null;
            return str;
        }

        @Override // java.util.Iterator
        public boolean hasNext() throws IOException {
            if (this.f74802a != null) {
                return true;
            }
            try {
                String line = this.f74803b.readLine();
                this.f74802a = line;
                return line != null;
            } catch (IOException e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0060 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m80294f(@NonNull Context context) throws Throwable {
        BufferedReader bufferedReader;
        Throwable th2;
        try {
            bufferedReader = new BufferedReader(new FileReader(new File("/proc/meminfo")));
            try {
                try {
                    a aVar = new a(bufferedReader);
                    StringBuilder sb2 = new StringBuilder();
                    while (aVar.hasNext()) {
                        sb2.append(aVar.next());
                        if (aVar.hasNext()) {
                            sb2.append("\n");
                        }
                    }
                    String string = sb2.toString();
                    try {
                        bufferedReader.close();
                        return string;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return string;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (Exception e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th4) {
            bufferedReader = null;
            th2 = th4;
            if (bufferedReader != null) {
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m80296h(@NonNull Context context) throws Throwable {
        BufferedReader bufferedReader;
        try {
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/" + Process.myPid() + "/cmdline"));
            try {
                try {
                    String line = bufferedReader.readLine();
                    String strTrim = line != null ? line.trim() : null;
                    if (strTrim.length() != 0) {
                        try {
                            bufferedReader.close();
                        } catch (Exception unused) {
                        }
                        return strTrim;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                    } catch (Exception unused2) {
                    }
                }
                throw th;
            }
        } catch (Exception e13) {
            e = e13;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            if (bufferedReader != null) {
            }
            throw th;
        }
        try {
            bufferedReader.close();
        } catch (Exception unused3) {
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Nullable
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m80297i() throws Throwable {
        Throwable th2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/status")));
                try {
                    b bVar = new b(bufferedReader);
                    StringBuilder sb2 = new StringBuilder();
                    while (bVar.hasNext()) {
                        sb2.append(bVar.next());
                        if (bVar.hasNext()) {
                            sb2.append("\n");
                        }
                    }
                    String string = sb2.toString();
                    try {
                        bufferedReader.close();
                        return string;
                    } catch (Exception e11) {
                        e11.printStackTrace();
                        return string;
                    }
                } catch (Exception e12) {
                    e = e12;
                    e.printStackTrace();
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (Exception e13) {
                            e13.printStackTrace();
                        }
                    }
                    return null;
                }
            } catch (Throwable th3) {
                th2 = th3;
                if (0 != 0) {
                    try {
                        bufferedReader2.close();
                    } catch (Exception e14) {
                        e14.printStackTrace();
                    }
                }
                throw th2;
            }
        } catch (Exception e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th4) {
            th2 = th4;
            if (0 != 0) {
            }
            throw th2;
        }
    }

    @Nullable
    /* renamed from: b */
    public static String m80290b(@NonNull Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("version: ");
            sb2.append(packageInfo.versionName);
            sb2.append("/");
            sb2.append("versioncode: ");
            sb2.append(packageInfo.versionCode);
            sb2.append("/");
            sb2.append("firstinstalltime: ");
            Locale locale = Locale.US;
            sb2.append(new SimpleDateFormat("yyyyMMddHH:mm:ss.SSS", locale).format(Long.valueOf(packageInfo.firstInstallTime)));
            sb2.append("/");
            sb2.append("lastupdatetime: ");
            sb2.append(new SimpleDateFormat("yyyyMMddHH:mm:ss.SSS", locale).format(Long.valueOf(packageInfo.lastUpdateTime)));
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @NonNull
    /* renamed from: c */
    public static String m80291c() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("brand: ");
        sb2.append(Build.BRAND);
        sb2.append("/");
        sb2.append("model: ");
        sb2.append(Build.MODEL);
        sb2.append("/");
        sb2.append("version: ");
        sb2.append(Build.VERSION.RELEASE);
        sb2.append("/");
        sb2.append("sdk: ");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("/");
        String[] strArr = Build.SUPPORTED_ABIS;
        StringBuilder sb3 = new StringBuilder();
        if (strArr != null) {
            for (int i11 = 0; i11 < strArr.length; i11++) {
                sb3.append(strArr[i11]);
                if (i11 < strArr.length - 1) {
                    sb3.append(", ");
                }
            }
        }
        sb2.append("abi: ");
        sb2.append((CharSequence) sb3);
        sb2.append("/");
        sb2.append("hardware: ");
        sb2.append(Build.HARDWARE);
        return sb2.toString();
    }

    /* renamed from: e */
    public static boolean m80293e() throws IOException {
        Process processExec;
        String str = Build.TAGS;
        int i11 = 0;
        boolean z11 = str != null && str.contains("test-keys");
        if (!z11) {
            String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su", "/su/bin/su"};
            while (true) {
                if (i11 >= 10) {
                    break;
                }
                if (new File(strArr[i11]).exists()) {
                    z11 = true;
                    break;
                }
                i11++;
            }
        }
        if (z11) {
            return z11;
        }
        InputStream inputStream = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", C10018h0.f33502a});
            try {
                inputStream = processExec.getInputStream();
                boolean z12 = new BufferedReader(new InputStreamReader(inputStream)).readLine() == null ? z11 : true;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused) {
                    }
                }
                try {
                    processExec.destroy();
                } catch (Exception unused2) {
                }
                return z12;
            } catch (Throwable unused3) {
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused4) {
                    }
                }
                if (processExec == null) {
                    return z11;
                }
                try {
                    processExec.destroy();
                    return z11;
                } catch (Exception unused5) {
                    return z11;
                }
            }
        } catch (Throwable unused6) {
            processExec = null;
        }
    }

    @Nullable
    /* renamed from: g */
    public static String m80295g(@NonNull Context context) {
        try {
            ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("totalMem: ");
            StorageUnit storageUnit = StorageUnit.BYTES;
            sb2.append(storageUnit.toMegabytes(memoryInfo.totalMem));
            sb2.append("MB/");
            sb2.append("availMem: ");
            sb2.append(storageUnit.toMegabytes(memoryInfo.availMem));
            sb2.append("MB/");
            sb2.append("threshold: ");
            sb2.append(storageUnit.toMegabytes(memoryInfo.threshold));
            sb2.append("MB/");
            sb2.append("lowMemory: ");
            sb2.append(memoryInfo.lowMemory);
            return sb2.toString();
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: a */
    public static String m80289a(@NonNull Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity");
            if (Build.VERSION.SDK_INT >= 23) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities != null) {
                    ArrayList arrayList = new ArrayList();
                    if (networkCapabilities.hasTransport(0)) {
                        arrayList.add("CELLULAR");
                    } else if (networkCapabilities.hasTransport(1)) {
                        arrayList.add("WIFI");
                    } else if (networkCapabilities.hasTransport(2)) {
                        arrayList.add("BLUETOOTH");
                    } else if (networkCapabilities.hasTransport(3)) {
                        arrayList.add("ETHERNET");
                    } else if (networkCapabilities.hasTransport(4)) {
                        arrayList.add("VPN");
                    } else if (networkCapabilities.hasTransport(5)) {
                        arrayList.add("WIFI_AWARE");
                    } else if (networkCapabilities.hasTransport(6)) {
                        arrayList.add("LOWPAN");
                    }
                    StringBuilder sb2 = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        sb2.append((String) it.next());
                        if (it.hasNext()) {
                            sb2.append("|");
                        }
                    }
                    return sb2.toString();
                }
                return null;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                return activeNetworkInfo.getTypeName();
            }
            return null;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    @Nullable
    /* renamed from: d */
    public static String m80292d(@NonNull Context context) {
        try {
            DisplayMetrics displayMetrics = context.getApplicationContext().getResources().getDisplayMetrics();
            return displayMetrics.widthPixels + "x" + displayMetrics.heightPixels + "/density: " + displayMetrics.density;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }
}
