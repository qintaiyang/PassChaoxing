package yt;

import android.graphics.Bitmap;
import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: yt.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C41765c {

    /* renamed from: a */
    public static final String f151471a = Environment.getExternalStorageDirectory().getPath();

    /* renamed from: b */
    public static final String f151472b = "Video";

    /* renamed from: c */
    public static final String f151473c = "VideoTest";

    /* renamed from: a */
    public static void m168907a(File root) {
        if (root == null) {
            return;
        }
        try {
            if (root.isDirectory()) {
                File[] fileArrListFiles = root.listFiles();
                if (fileArrListFiles == null) {
                    return;
                }
                for (File file : fileArrListFiles) {
                    m168907a(file);
                }
            }
            root.delete();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: b */
    public static String m168908b(String name) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(f151471a);
        String str = File.separator;
        sb2.append(str);
        sb2.append(name);
        sb2.append(str);
        return sb2.toString();
    }

    /* renamed from: c */
    public static String m168909c() {
        String strM168908b = m168908b(f151472b);
        File file = new File(strM168908b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strM168908b;
    }

    /* renamed from: d */
    public static String m168910d() {
        String strM168908b = m168908b(f151473c);
        File file = new File(strM168908b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return strM168908b;
    }

    /* renamed from: e */
    public static void m168911e(Bitmap bitmap, File file) {
        if (bitmap != null) {
            try {
                bitmap.compress(Bitmap.CompressFormat.JPEG, 100, new FileOutputStream(file));
                bitmap.recycle();
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
        }
    }
}
