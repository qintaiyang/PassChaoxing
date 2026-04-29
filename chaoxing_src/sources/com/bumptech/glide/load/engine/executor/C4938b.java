package com.bumptech.glide.load.engine.executor;

import android.os.StrictMode;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.bumptech.glide.load.engine.executor.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class C4938b {

    /* renamed from: a */
    public static final String f14246a = "GlideRuntimeCompat";

    /* renamed from: b */
    public static final String f14247b = "cpu[0-9]+";

    /* renamed from: c */
    public static final String f14248c = "/sys/devices/system/cpu/";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.bumptech.glide.load.engine.executor.b$a */
    public class a implements FilenameFilter {

        /* renamed from: a */
        public final /* synthetic */ Pattern f14249a;

        public a(Pattern pattern) {
            this.f14249a = pattern;
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File file, String str) {
            return this.f14249a.matcher(str).matches();
        }
    }

    /* renamed from: b */
    public static int m14533b() {
        File[] fileArrListFiles;
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            fileArrListFiles = new File(f14248c).listFiles(new a(Pattern.compile(f14247b)));
        } catch (Throwable th) {
            try {
                if (Log.isLoggable(f14246a, 6)) {
                    Log.e(f14246a, "Failed to calculate accurate cpu count", th);
                }
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                fileArrListFiles = null;
            } finally {
                StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
            }
        }
        return Math.max(1, fileArrListFiles != null ? fileArrListFiles.length : 0);
    }

    /* renamed from: a */
    public static int m14532a() {
        return Runtime.getRuntime().availableProcessors();
    }
}
