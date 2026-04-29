package p1111y5;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.router.reader.bean.BookFormat;
import java.io.File;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y5.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41551g {

    /* renamed from: a */
    public static String f150947a = "aivoice/share";

    /* renamed from: b */
    public static String f150948b = "image_cache";

    /* renamed from: a */
    public static void m168108a(File directory) {
        File[] fileArrListFiles;
        if (directory == null || !directory.exists() || !directory.isDirectory() || (fileArrListFiles = directory.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file.isDirectory()) {
                m168108a(file);
            } else {
                file.delete();
            }
        }
    }

    /* renamed from: c */
    public static String m168110c() {
        return "image_" + System.currentTimeMillis() + ".jpeg";
    }

    /* renamed from: d */
    public static String m168111d() {
        return "message_" + System.currentTimeMillis() + BookFormat.FORMAT_TXT;
    }

    /* renamed from: e */
    public static String m168112e(String msgId) {
        return "image_" + msgId + ".jpeg";
    }

    /* renamed from: b */
    public static String m168109b(Context context, String sub) {
        String str;
        File externalCacheDir = context.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        if (!TextUtils.isEmpty(sub)) {
            str = f150947a + File.separator + sub;
        } else {
            str = f150947a;
        }
        File file = new File(externalCacheDir, str);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }
}
