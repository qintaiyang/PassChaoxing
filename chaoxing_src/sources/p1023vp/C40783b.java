package p1023vp;

import android.content.Context;
import android.os.Build;
import androidx.annotation.RequiresApi;
import ie.C33967m;
import java.io.File;
import java.util.ArrayDeque;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: vp.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class C40783b {

    /* renamed from: a */
    public static final String f148501a = "Abi64WebViewCompat";

    /* renamed from: b */
    public static final String f148502b = "deleteGpucacheDir";

    /* renamed from: c */
    public static final String f148503c = "WebViewChromiumPrefs";

    /* renamed from: d */
    public static final String f148504d = "app_webview";

    /* renamed from: e */
    public static final String f148505e = "GPUCache";

    /* renamed from: a */
    public static /* synthetic */ void m165654a(Context context) {
        try {
            if (C33967m.m137204k(context, f148501a, f148502b, 0) >= 1) {
                return;
            }
            C33967m.m137216w(context, f148501a, f148502b, 1);
            context.getSharedPreferences(f148503c, 0).edit().clear().apply();
            m165655b(context);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @RequiresApi(api = 24)
    /* renamed from: b */
    public static void m165655b(Context context) {
        File file = new File(context.getDataDir(), f148504d);
        File fileM165656c = file.exists() ? m165656c(file, f148505e) : null;
        if (fileM165656c != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(fileM165656c);
            while (arrayDeque.size() != 0) {
                File[] fileArrListFiles = ((File) arrayDeque.poll()).listFiles();
                if (fileArrListFiles != null) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            arrayDeque.add(file2);
                        } else {
                            try {
                                file2.delete();
                            } catch (Exception e11) {
                                e11.printStackTrace();
                            }
                        }
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public static File m165656c(File rootDir, String dirName) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(rootDir);
        while (arrayDeque.size() != 0) {
            File file = (File) arrayDeque.poll();
            if (Objects.equals(file.getName(), dirName)) {
                return file;
            }
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    if (file2.isDirectory()) {
                        arrayDeque.add(file2);
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: d */
    public static void m165657d(Context context) {
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        final Context applicationContext = context.getApplicationContext();
        new Thread(new Runnable() { // from class: vp.a
            @Override // java.lang.Runnable
            public final void run() {
                C40783b.m165654a(applicationContext);
            }
        }).start();
    }
}
