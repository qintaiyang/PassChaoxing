package p584ft;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ft.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33160t {

    /* renamed from: a */
    public static String f127494a = null;

    /* renamed from: b */
    public static String f127495b = null;

    /* renamed from: c */
    public static String f127496c = null;

    /* renamed from: d */
    public static boolean f127497d = false;

    /* renamed from: e */
    public static final String f127498e = "user_c";

    /* renamed from: a */
    public static String m134706a(String strJson, String key) {
        try {
            return new JSONObject(strJson).optString(key);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public static byte[] m134707b(FileInputStream inStream) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int i11 = inStream.read(bArr);
            if (i11 == -1) {
                byteArrayOutputStream.close();
                inStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i11);
        }
    }

    /* renamed from: c */
    public static String m134708c(String filename) throws Exception {
        return new String(m134707b(new FileInputStream(filename)));
    }

    /* renamed from: d */
    public static int m134709d(File file, String content) {
        if (file == null) {
            return -1;
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(content.getBytes());
            fileOutputStream.close();
            return 0;
        } catch (Exception e11) {
            e11.printStackTrace();
            return -2;
        }
    }

    /* renamed from: e */
    public static void m134710e(boolean extra) {
        f127497d = extra;
    }

    /* renamed from: f */
    public static void m134711f(String userName) {
        f127496c = userName;
    }
}
