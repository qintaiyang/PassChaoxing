package io.agora.rtm.internal;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import com.networkbench.agent.impl.kshark.AndroidReferenceMatchers;
import io.agora.common.Logging;
import java.io.File;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class AgoraSysUtils {
    private static final String TAG = "AgoraSysUtils";

    public static String getAppStorageDir(Context context) {
        if (context == null) {
            return null;
        }
        if (context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            Logging.m137346w(TAG, "write external storage is not granted");
            return null;
        }
        File file = new File(Environment.getExternalStorageDirectory().getAbsolutePath(), context.getApplicationInfo().packageName);
        file.mkdirs();
        return file.getAbsolutePath();
    }

    public static String getDeviceId() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(Build.MANUFACTURER);
        sb2.append("/");
        sb2.append(Build.MODEL);
        sb2.append("/");
        sb2.append(Build.PRODUCT);
        sb2.append("/");
        String str = Build.DEVICE;
        sb2.append(str);
        sb2.append("/");
        sb2.append(Build.VERSION.SDK_INT);
        sb2.append("/");
        sb2.append(System.getProperty("os.version"));
        String string = sb2.toString();
        if (string != null) {
            string = string.toLowerCase();
        }
        Matcher matcher = Pattern.compile(".*[A-Z][A-M][0-9]$").matcher(Build.ID);
        if (Build.BRAND.toLowerCase().equals(AndroidReferenceMatchers.SAMSUNG) && str.toLowerCase().startsWith("cs02")) {
            matcher.find();
        }
        return string;
    }

    public static String getDeviceInfo() {
        String str = Build.MANUFACTURER + "/" + Build.MODEL;
        return str != null ? str.toLowerCase() : str;
    }

    public static String getSystemInfo() {
        return "Android/" + Build.VERSION.RELEASE;
    }

    public static String getCacheDir(Context context) {
        return context.getCacheDir().getAbsolutePath();
    }

    public static String getNativeLibraryDir(Context context) {
        return context.getApplicationInfo().nativeLibraryDir;
    }
}
