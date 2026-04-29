package p995up;

import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.webkit.WebView;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: up.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40552b {
    /* renamed from: a */
    public static void m164959a(File file, boolean deleted) throws IOException {
        if (deleted) {
            try {
                if (file.exists()) {
                    return;
                }
                file.createNewFile();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static void m164961c(Context context) {
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        try {
            String str = "";
            String strM164960b = m164960b(context);
            if (!TextUtils.equals(context.getPackageName(), strM164960b)) {
                if (TextUtils.isEmpty(strM164960b)) {
                    strM164960b = context.getPackageName();
                }
                WebView.setDataDirectorySuffix(strM164960b);
                str = "_" + strM164960b;
            }
            m164962d(context, str);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @TargetApi(28)
    /* renamed from: d */
    public static void m164962d(Context context, String suffix) throws IOException {
        File file = new File(context.getDataDir().getAbsolutePath() + "/app_webview" + suffix + "/webview_data.lock");
        if (file.exists()) {
            try {
                FileLock fileLockTryLock = new RandomAccessFile(file, "rw").getChannel().tryLock();
                if (fileLockTryLock != null) {
                    fileLockTryLock.close();
                } else {
                    m164959a(file, file.delete());
                }
            } catch (Exception e11) {
                e11.printStackTrace();
                m164959a(file, file.exists() ? file.delete() : false);
            }
        }
    }

    /* renamed from: b */
    public static String m164960b(Context context) {
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo != null && runningAppProcessInfo.pid == iMyPid) {
                return runningAppProcessInfo.processName;
            }
        }
        return null;
    }
}
