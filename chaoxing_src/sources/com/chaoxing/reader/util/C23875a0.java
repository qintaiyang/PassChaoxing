package com.chaoxing.reader.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.bookshelf.C6606a;
import com.chaoxing.bookshelf.C6660m;
import com.chaoxing.util.Security;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33157q;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.util.a0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23875a0 {

    /* renamed from: a */
    public static String f89537a = null;

    /* renamed from: b */
    public static String f89538b = null;

    /* renamed from: c */
    public static String f89539c = null;

    /* renamed from: d */
    public static boolean f89540d = false;

    /* renamed from: e */
    public static final String f89541e = "user_c";

    /* renamed from: f */
    public static final String f89542f = "a0";

    /* renamed from: a */
    public static boolean m96858a(Context context, String filename, String key) {
        return context.getSharedPreferences(filename, 0).getBoolean(key, false);
    }

    /* renamed from: b */
    public static int m96859b(Context context, String filename, String key) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(filename, 0);
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getInt(key, 0);
        }
        return 0;
    }

    /* renamed from: c */
    public static String m96860c(Context context, String filename, String key) {
        return context.getSharedPreferences(filename, 0).getString(key, "");
    }

    /* renamed from: A */
    public static void m96853A(boolean extra) {
        f89540d = extra;
    }

    /* renamed from: B */
    public static void m96854B(String userName) {
        f89539c = userName;
    }

    /* renamed from: C */
    public static void m96855C(Context context, String field, boolean value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("settings", 0).edit();
        editorEdit.putBoolean(field, value);
        editorEdit.commit();
    }

    /* renamed from: D */
    public static void m96856D(Context context, String field, String value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("settings", 0).edit();
        editorEdit.putString(field, value);
        editorEdit.commit();
    }

    /* renamed from: E */
    public static void m96857E(Context context, String field, int value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("settings", 0).edit();
        editorEdit.putInt(field, value);
        editorEdit.commit();
    }

    /* renamed from: h */
    public static String m96865h() {
        String strM96877t;
        if (f89540d) {
            String str = f89539c;
            if (str != null && str.length() > 0) {
                f89538b = f89539c;
            }
        } else {
            f89538b = "unRegister";
            String strM96864g = m96864g();
            if (strM96864g != null && strM96864g.length() > 0 && (strM96877t = m96877t(strM96864g, "username")) != null && strM96877t.length() > 0) {
                f89538b = strM96877t;
            }
        }
        return f89538b;
    }

    /* renamed from: l */
    public static boolean m96869l(Context context, String field) {
        return context.getSharedPreferences("settings", 0).getBoolean(field, false);
    }

    /* renamed from: m */
    public static String m96870m(Context context, String field) {
        return context.getSharedPreferences("settings", 0).getString(field, "");
    }

    /* renamed from: n */
    public static int m96871n(Context context, String field) {
        return context.getSharedPreferences("settings", 0).getInt(field, -1);
    }

    /* renamed from: s */
    public static String m96876s() {
        File file = new File(C6660m.m24253m().m24270h(), C6606a.f20460b);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: t */
    public static String m96877t(String strJson, String key) {
        try {
            return new JSONObject(strJson).optString(key);
        } catch (JSONException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: v */
    public static byte[] m96879v(FileInputStream inStream) throws Exception {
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

    /* renamed from: w */
    public static String m96880w(String filename) throws Exception {
        return new String(m96879v(new FileInputStream(filename)));
    }

    /* renamed from: x */
    public static int m96881x(String userName, String strJson) {
        if (userName == null || strJson == null) {
            return -1;
        }
        f89537a = null;
        f89538b = null;
        File file = new File(m96876s() + "/user_c");
        if (file.exists()) {
            file.delete();
        }
        m96882y(file, strJson);
        return 0;
    }

    /* renamed from: y */
    public static int m96882y(File file, String content) {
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

    /* renamed from: z */
    public static int m96883z(String userName, String strJson) {
        if (userName == null || strJson == null) {
            return -1;
        }
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            file.delete();
        }
        m96882y(file, strJson);
        return 0;
    }

    /* renamed from: d */
    public static void m96861d(Context context, String filename, String key, Object value) {
        String lowerCase = value.getClass().getName().toLowerCase(Locale.getDefault());
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(filename, 0).edit();
        if ("int".equals(lowerCase)) {
            editorEdit.putInt(key, ((Integer) value).intValue());
        } else if (TypedValues.Custom.S_BOOLEAN.equals(lowerCase)) {
            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
        } else if ("java.lang.string".equals(lowerCase)) {
            editorEdit.putString(key, (String) value);
        } else if (TypedValues.Custom.S_FLOAT.equals(lowerCase)) {
            editorEdit.putFloat(key, ((Float) value).floatValue());
        } else if ("long".equals(lowerCase)) {
            editorEdit.putLong(key, ((Long) value).longValue());
        }
        editorEdit.commit();
    }

    /* renamed from: e */
    public static void m96862e() {
        String strM96876s = m96876s();
        if (strM96876s == null) {
            C6335d.m22919d().mo22907e(f89542f, "deleteCurUserInfo failed! ConstantModule.USER_ROOT_DIR is null");
            return;
        }
        File file = new File(strM96876s + "/user_c");
        if (file.exists()) {
            file.delete();
        }
    }

    /* renamed from: f */
    public static String m96863f(String userName, String uniqueId) {
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            try {
                String strM96880w = m96880w(file.getAbsolutePath());
                if (strM96880w != null) {
                    return new Security().BindingInfo(m96877t(strM96880w, "regcode"), Integer.parseInt(uniqueId));
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: g */
    public static String m96864g() {
        File file = new File(m96876s() + "/user_c");
        if (file.exists()) {
            try {
                return m96880w(file.getAbsolutePath());
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: i */
    public static String m96866i() {
        String strM96877t;
        String strM96876s = m96876s();
        if (f89540d) {
            String str = f89539c;
            if (str != null && str.length() > 0) {
                File file = new File(strM96876s + "/" + f89539c);
                if (!file.exists()) {
                    file.mkdirs();
                }
                f89537a = file.getAbsolutePath();
            }
        } else {
            String strM96864g = m96864g();
            File file2 = new File(strM96876s + "/public");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            f89537a = file2.getAbsolutePath();
            if (strM96864g != null && strM96864g.length() > 0 && (strM96877t = m96877t(strM96864g, "username")) != null && strM96877t.length() > 0) {
                File file3 = new File(strM96876s + "/" + strM96877t);
                if (!file3.exists()) {
                    file3.mkdirs();
                }
                f89537a = file3.getAbsolutePath();
            }
        }
        return f89537a;
    }

    /* renamed from: j */
    public static String m96867j() {
        File file = new File(m96876s() + "/public");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file.getAbsolutePath();
    }

    /* renamed from: k */
    public static String m96868k(String userName, String uniqueId) {
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            try {
                String strM96880w = m96880w(file.getAbsolutePath());
                if (strM96880w != null) {
                    return m96877t(strM96880w, "regcode");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: o */
    public static String m96872o(String userName, String uniqueId) {
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            try {
                String strM96880w = m96880w(file.getAbsolutePath());
                if (strM96880w != null) {
                    String strBindingInfo = new Security().BindingInfo(m96877t(strM96880w, "regcode"), Integer.parseInt(uniqueId));
                    C33157q c33157q = new C33157q();
                    c33157q.m134697b(strBindingInfo);
                    return c33157q.m134696a("uid");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: p */
    public static String m96873p(String userName, String uniqueId) {
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            try {
                String strM96880w = m96880w(file.getAbsolutePath());
                if (strM96880w != null) {
                    return new Security().UlibInfo(m96877t(strM96880w, "libinfo"), m96877t(strM96880w, "username"), uniqueId);
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: q */
    public static String m96874q(String userName, String uniqueId) {
        File file = new File(m96875r(userName) + "/" + userName + "_c");
        if (file.exists()) {
            try {
                String strM96880w = m96880w(file.getAbsolutePath());
                if (strM96880w != null) {
                    return m96877t(strM96880w, "username");
                }
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
        return null;
    }

    /* renamed from: r */
    public static String m96875r(String userName) {
        String strM96876s = m96876s();
        File file = new File(strM96876s);
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(strM96876s + "/" + userName + "/");
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file2.getAbsolutePath();
    }

    /* renamed from: u */
    public static int m96878u() {
        File file = new File(m96876s() + "/user_c");
        if (file.exists()) {
            file.delete();
        }
        f89537a = null;
        f89538b = null;
        return 0;
    }
}
