package ly;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.utils.C3734b;
import com.kbeanie.multipicker.api.exceptions.PickerException;
import i90.C33936a;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ly.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C37570b {

    /* renamed from: a */
    public static final String f138580a = "b";

    /* renamed from: c */
    public static void m154485c(File file, File file2) throws IOException {
        m154486d(file, file2, true);
    }

    /* renamed from: a */
    public static boolean m154483a(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    /* renamed from: d */
    public static void m154486d(File file, File file2, boolean z11) throws IOException {
        if (file == null) {
            throw new NullPointerException("Source must not be null");
        }
        if (file2 == null) {
            throw new NullPointerException("Destination must not be null");
        }
        if (!file.exists()) {
            throw new FileNotFoundException("Source '" + file + "' does not exist");
        }
        if (file.isDirectory()) {
            throw new IOException("Source '" + file + "' exists but is a directory");
        }
        if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            throw new IOException("Source '" + file + "' and destination '" + file2 + "' are the same");
        }
        if (file2.getParentFile() != null && !file2.getParentFile().exists() && !file2.getParentFile().mkdirs()) {
            throw new IOException("Destination '" + file2 + "' directory cannot be created");
        }
        if (!file2.exists() || file2.canWrite()) {
            m154488f(file, file2, z11);
            return;
        }
        throw new IOException("Destination '" + file2 + "' exists but is read-only");
    }

    /* renamed from: e */
    public static long m154487e(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[2048];
        long j11 = 0;
        while (true) {
            int i11 = inputStream.read(bArr);
            if (-1 == i11) {
                return j11;
            }
            outputStream.write(bArr, 0, i11);
            j11 += i11;
        }
    }

    /* renamed from: g */
    public static String m154489g(Context context) {
        C33936a c33936a = new C33936a(context);
        String strM137068a = c33936a.m137068a();
        if (strM137068a != null && !strM137068a.isEmpty()) {
            return strM137068a;
        }
        try {
            return context.getString(context.getApplicationInfo().labelRes);
        } catch (Exception unused) {
            String packageName = context.getPackageName();
            String strSubstring = packageName.contains(C3734b.f7400h) ? packageName.substring(packageName.lastIndexOf(C3734b.f7400h) + 1) : context.getPackageName();
            c33936a.m137071d(strSubstring);
            return strSubstring;
        }
    }

    /* renamed from: i */
    public static String m154491i(String str, Context context) throws PickerException {
        if (Build.VERSION.SDK_INT >= 23 && !m154483a(context)) {
            Log.e(f138580a, "android.permission.WRITE_EXTERNAL_STORAGE permission not available");
            throw new PickerException("android.permission.WRITE_EXTERNAL_STORAGE permission not available");
        }
        File externalFilesDir = context.getExternalFilesDir(str);
        if (externalFilesDir != null) {
            return externalFilesDir.getAbsolutePath();
        }
        throw new PickerException("Couldn't initialize External Files Directory");
    }

    /* renamed from: j */
    public static String m154492j(String str, Context context) throws PickerException {
        if (Build.VERSION.SDK_INT >= 23 && !m154483a(context)) {
            Log.e(f138580a, "android.permission.WRITE_EXTERNAL_STORAGE permission not available");
            throw new PickerException("android.permission.WRITE_EXTERNAL_STORAGE permission not available");
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        String strM154489g = m154489g(context);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(externalStorageDirectory.getAbsolutePath());
        String str2 = File.separator;
        sb2.append(str2);
        sb2.append(strM154489g);
        File file = new File(sb2.toString());
        if (!file.exists()) {
            file.mkdir();
        }
        File file2 = new File(file.getAbsolutePath() + str2 + strM154489g + " " + str);
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file2.getAbsolutePath();
    }

    /* renamed from: b */
    public static int m154484b(InputStream inputStream, OutputStream outputStream) throws IOException {
        long jM154487e = m154487e(inputStream, outputStream);
        if (jM154487e > 2147483647L) {
            return -1;
        }
        return (int) jM154487e;
    }

    /* renamed from: f */
    public static void m154488f(File file, File file2, boolean z11) throws IOException {
        if (file2.exists() && file2.isDirectory()) {
            throw new IOException("Destination '" + file2 + "' exists but is a directory");
        }
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            try {
                m154484b(fileInputStream, fileOutputStream);
                fileInputStream.close();
                if (file.length() == file2.length()) {
                    if (z11) {
                        file2.setLastModified(file.lastModified());
                    }
                } else {
                    throw new IOException("Failed to copy full contents from '" + file + "' to '" + file2 + "'");
                }
            } finally {
                fileOutputStream.flush();
                fileOutputStream.close();
            }
        } catch (Throwable th2) {
            fileInputStream.close();
            throw th2;
        }
    }

    /* renamed from: h */
    public static String m154490h(Context context) throws PickerException {
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir != null) {
            return externalCacheDir.getAbsolutePath();
        }
        throw new PickerException("Couldn't intialize External Cache Directory");
    }

    /* renamed from: k */
    public static String m154493k(Context context) {
        return context.getFilesDir().getAbsolutePath();
    }
}
