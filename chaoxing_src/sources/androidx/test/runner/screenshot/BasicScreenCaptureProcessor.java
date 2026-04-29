package androidx.test.runner.screenshot;

import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.UUID;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@Deprecated
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class BasicScreenCaptureProcessor implements ScreenCaptureProcessor {
    protected String mDefaultFilenamePrefix;
    protected File mDefaultScreenshotPath;
    protected String mFileNameDelimiter;
    protected String mTag;
    private static int sAndroidRuntimeVersion = Build.VERSION.SDK_INT;
    private static String sAndroidDeviceName = Build.DEVICE;

    public BasicScreenCaptureProcessor() {
        this(new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "screenshots"));
    }

    public BasicScreenCaptureProcessor(File defaultScreenshotPath) {
        this.mTag = "BasicScreenCaptureProcessor";
        this.mFileNameDelimiter = Constants.ACCEPT_TIME_SEPARATOR_SERVER;
        this.mDefaultFilenamePrefix = "screenshot";
        this.mDefaultScreenshotPath = defaultScreenshotPath;
    }

    @VisibleForTesting
    public static void setAndroidDeviceName(String deviceName) {
        sAndroidDeviceName = deviceName;
    }

    @VisibleForTesting
    public static void setAndroidRuntimeVersion(int sdkInt) {
        sAndroidRuntimeVersion = sdkInt;
    }

    public String getDefaultFilename() {
        String str = this.mDefaultFilenamePrefix;
        String str2 = this.mFileNameDelimiter;
        return getFilename(str + str2 + sAndroidDeviceName + str2 + sAndroidRuntimeVersion);
    }

    public String getFilename(String prefix) {
        return prefix + this.mFileNameDelimiter + String.valueOf(UUID.randomUUID());
    }

    @Override // androidx.test.runner.screenshot.ScreenCaptureProcessor
    public String process(ScreenCapture capture) throws Throwable {
        String defaultFilename = capture.getName() == null ? getDefaultFilename() : getFilename(capture.getName());
        String str = defaultFilename + C3734b.f7400h + capture.getFormat().toString().toLowerCase();
        File file = this.mDefaultScreenshotPath;
        file.mkdirs();
        if (!file.isDirectory() && !file.canWrite()) {
            throw new IOException(String.format("The directory %s does not exist and could not be created or is not writable.", file));
        }
        File file2 = new File(file, str);
        BufferedOutputStream bufferedOutputStream = null;
        try {
            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(new FileOutputStream(file2));
            try {
                capture.getBitmap().compress(capture.getFormat(), 100, bufferedOutputStream2);
                bufferedOutputStream2.flush();
                try {
                    bufferedOutputStream2.close();
                    return str;
                } catch (IOException e11) {
                    Log.e(this.mTag, "Could not close output steam.", e11);
                    return str;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedOutputStream = bufferedOutputStream2;
                if (bufferedOutputStream != null) {
                    try {
                        bufferedOutputStream.close();
                    } catch (IOException e12) {
                        Log.e(this.mTag, "Could not close output steam.", e12);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
