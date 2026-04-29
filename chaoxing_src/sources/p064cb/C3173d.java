package p064cb;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.StatFs;
import com.chaoxing.android.log.C6335d;
import com.networkbench.agent.impl.NBSSpanMetricUnit;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.text.DecimalFormat;
import p878q9.C39258a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: cb.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C3173d {

    /* renamed from: a */
    public static final long f3844a = 10485760;

    /* renamed from: c */
    public static Bitmap m5394c(String url) {
        try {
            return NBSBitmapFactoryInstrumentation.decodeStream(new FileInputStream(url));
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static boolean m5392a(File path) {
        if (path.exists()) {
            boolean zDelete = true;
            if (path.isDirectory()) {
                File[] fileArrListFiles = path.listFiles();
                if (fileArrListFiles != null) {
                    for (File file : fileArrListFiles) {
                        zDelete &= m5392a(file);
                    }
                }
                zDelete &= path.delete();
            }
            if (path.isFile()) {
                zDelete &= path.delete();
            }
            if (!zDelete) {
                C6335d.m22919d().mo22954v("Delete failed;");
            }
            return zDelete;
        }
        C6335d.m22919d().mo22954v("File does not exist.");
        return false;
    }

    /* renamed from: b */
    public static long m5393b(Context context) {
        try {
            StatFs statFs = new StatFs(C39258a.m159706h(context).getDirectory().getAbsolutePath());
            return statFs.getAvailableBlocks() * statFs.getBlockSize();
        } catch (RuntimeException unused) {
            return 0L;
        }
    }

    /* renamed from: d */
    public static String m5395d(long size) {
        if (size / 1048576 > 0) {
            return "" + new DecimalFormat("#.##").format(size / 1048576.0f) + NBSSpanMetricUnit.Megabytes;
        }
        long j11 = size / 1024;
        if (j11 > 0) {
            return "" + j11 + NBSSpanMetricUnit.Kilobytes;
        }
        return "" + size + NBSSpanMetricUnit.Byte;
    }
}
