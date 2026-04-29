package tc;

import android.content.ContentValues;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.chaoxing.mobile.C19747o;
import com.networkbench.agent.impl.instrumentation.NBSBitmapFactoryInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import l30.C37316a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: tc.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40272c {

    /* renamed from: a */
    public static String f146648a = Environment.getExternalStorageDirectory().getPath();

    /* renamed from: b */
    public static String f146649b = Environment.getExternalStorageDirectory() + "/DCIM/Camera/";

    /* renamed from: e */
    public static boolean m163517e(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return true;
            }
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            return file.createNewFile();
        } catch (IOException e11) {
            e11.printStackTrace();
            return true;
        }
    }

    /* renamed from: g */
    public static boolean m163519g(String str) {
        try {
            File file = new File(str);
            if (file.exists()) {
                return file.delete();
            }
            return false;
        } catch (Exception e11) {
            e11.printStackTrace();
            return false;
        }
    }

    /* renamed from: i */
    public static String m163521i(String str) {
        int iLastIndexOf;
        return (str == null || str.length() <= 0 || (iLastIndexOf = str.lastIndexOf(46)) <= -1 || iLastIndexOf >= str.length() + (-1)) ? "" : str.substring(iLastIndexOf + 1);
    }

    /* renamed from: j */
    public static String m163522j() {
        return new SimpleDateFormat(C37316a.f137891a).format(new Date(System.currentTimeMillis()));
    }

    /* renamed from: l */
    public static Boolean m163524l(Context context, Bitmap bitmap, String str) throws IOException {
        if (str == null || str.equals("")) {
            str = new SimpleDateFormat(C37316a.f137891a).format(new Date(System.currentTimeMillis())) + C19747o.f72588d;
        }
        File file = new File(f146649b, str);
        if (file.exists()) {
            file.delete();
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return Boolean.TRUE;
        } catch (FileNotFoundException e11) {
            e11.printStackTrace();
            return Boolean.FALSE;
        } catch (IOException e12) {
            e12.printStackTrace();
            return Boolean.FALSE;
        }
    }

    /* renamed from: a */
    public static Bitmap m163513a(Bitmap bitmap, int i11) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        float f11 = 1 / i11;
        matrix.postScale(f11, f11);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public static Bitmap m163514b(Bitmap bitmap, int i11, int i12) {
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        Matrix matrix = new Matrix();
        matrix.postScale(i11 / width, i12 / height);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width, height, matrix, true);
        bitmap.recycle();
        return bitmapCreateBitmap;
    }

    /* renamed from: c */
    public static void m163515c(Context context, String str) {
        if (!TextUtils.isEmpty(str) && context != null) {
            ContentValues contentValues = new ContentValues(2);
            String strM163521i = m163521i(str);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("image/");
            if (TextUtils.isEmpty(strM163521i)) {
                strM163521i = "jpeg";
            }
            sb2.append(strM163521i);
            contentValues.put("mime_type", sb2.toString());
            contentValues.put("_data", str);
            context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
        }
    }

    /* renamed from: d */
    public static boolean m163516d(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }

    /* renamed from: f */
    public static void m163518f(File file) {
        if (file.isDirectory()) {
            for (File file2 : file.listFiles()) {
                m163518f(file2);
            }
        }
        file.delete();
    }

    /* renamed from: h */
    public static Bitmap m163520h(String str) {
        return NBSBitmapFactoryInstrumentation.decodeFile(str);
    }

    /* renamed from: k */
    public static boolean m163523k() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return false;
        }
        return true;
    }

    /* renamed from: m */
    public static void m163525m(Bitmap bitmap, String str, int i11) throws IOException {
        try {
            m163519g(str);
            if (m163517e(str)) {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                if (bitmap.compress(Bitmap.CompressFormat.JPEG, i11, fileOutputStream)) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
        }
    }
}
