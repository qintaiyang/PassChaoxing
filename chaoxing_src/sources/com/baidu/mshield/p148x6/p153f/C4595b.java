package com.baidu.mshield.p148x6.p153f;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p125c.C4510a;
import com.baidu.mshield.p122b.p127e.C4515a;
import com.baidu.mshield.p148x6.p149b.C4580b;
import com.baidu.mshield.p148x6.p150c.C4583b;
import com.baidu.sec.privacy.p167f.C4807c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4595b {
    /* renamed from: a */
    public static void m12653a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28 && C4807c.m13594d(context) && C4604k.m12708a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                C4510a.m12008a("write Ext id");
                File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                new File(fileM12029a.getParent()).mkdirs();
                FileWriter fileWriter = new FileWriter(fileM12029a, false);
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: b */
    public static String m12655b(Context context) {
        try {
            String strM12495Q = C4583b.m12606b() ? new C4580b(context).m12495Q() : new C4580b(context).m12479A();
            if (TextUtils.isEmpty(strM12495Q)) {
                strM12495Q = C4583b.m12606b() ? m12656b(context, "x_o_b_d") : m12656b(context, "x_b_d");
            }
            return TextUtils.isEmpty(strM12495Q) ? C4583b.m12606b() ? m12651a(context, ".x_o_b_d") : m12651a(context, ".x_b_d") : strM12495Q;
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: c */
    public static void m12658c(Context context) {
        try {
            C4580b c4580b = new C4580b(context);
            String strM12655b = m12655b(context);
            if (!TextUtils.isEmpty(strM12655b) && !c4580b.m12545l()) {
                if (!m12654a(strM12655b)) {
                    return;
                }
                m12652a(context, 1);
                m12652a(context, 2);
                m12652a(context, 3);
            }
            c4580b.m12525f(true);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: d */
    public static void m12660d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C4583b.m12606b()) {
                new C4580b(context).m12556q(str);
                m12657b(context, str, "x_o_b_d");
                m12653a(context, str, ".x_o_b_d");
            } else {
                new C4580b(context).m12536i(str);
                m12657b(context, str, "x_b_d");
                m12653a(context, str, ".x_b_d");
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: e */
    public static void m12661e(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new C4580b(context).m12572y(str);
            m12657b(context, str, "g_b_d_v");
            m12653a(context, str, ".g_b_d_v");
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: c */
    public static void m12659c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C4583b.m12606b()) {
                new C4580b(context).m12554p(str);
                m12657b(context, str, "g_m_o_bs");
                m12653a(context, str, ".g_m_o_bs");
            } else {
                new C4580b(context).m12524f(str);
                m12657b(context, str, "g_m_b_s");
                m12653a(context, str, ".g_m_b_s");
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: b */
    public static void m12657b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !C4604k.m12708a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
            return;
        }
        try {
            C4515a.m12033a(context, str2, str);
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
    }

    /* renamed from: a */
    public static String m12651a(Context context, String str) {
        try {
            if (!C4807c.m13594d(context) || !C4604k.m12708a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                return "";
            }
            File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory() + File.separator + str);
            if (fileM12029a == null || !fileM12029a.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileM12029a));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                } else {
                    bufferedReader.close();
                    return sb.toString().trim();
                }
            }
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: b */
    public static String m12656b(Context context, String str) {
        try {
            return C4515a.m12039d(context, str);
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m12654a(String str) {
        try {
        } catch (Throwable th) {
            C4599f.m12685b(th);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.length() > 70;
    }

    /* renamed from: a */
    public static void m12652a(Context context, int i9) {
        String str;
        String str2;
        try {
            C4580b c4580b = new C4580b(context);
            if (i9 == 1) {
                if (C4583b.m12606b()) {
                    c4580b.m12556q("");
                    str = "x_o_b_d";
                    str2 = ".x_o_b_d";
                } else {
                    c4580b.m12536i("");
                    str = "x_b_d";
                    str2 = ".x_b_d";
                }
            } else if (i9 == 2) {
                c4580b.m12572y("");
                str = "g_b_d_v";
                str2 = ".g_b_d_v";
            } else if (i9 == 3) {
                c4580b.m12542k("");
                str = "g_c_o_m";
                str2 = ".g_c_o_m";
            } else {
                str = "";
                str2 = str;
            }
            try {
                if (!TextUtils.isEmpty(str) && C4604k.m12708a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
                    C4515a.m12033a(context, str, "");
                }
            } catch (Throwable th) {
                C4599f.m12685b(th);
            }
            try {
                if (!TextUtils.isEmpty(str2) && C4807c.m13594d(context) && C4604k.m12708a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                    File fileM12029a = C4515a.m12029a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                    if (fileM12029a == null || !fileM12029a.exists()) {
                        return;
                    }
                    fileM12029a.delete();
                }
            } catch (Throwable th2) {
                C4599f.m12685b(th2);
            }
        } catch (Throwable th3) {
            C4599f.m12685b(th3);
        }
    }

    /* renamed from: a */
    public static String m12650a(Context context) {
        String strM12479A;
        String strM12656b;
        String strM12651a;
        try {
            if (C4583b.m12606b()) {
                strM12479A = new C4580b(context).m12495Q();
                strM12656b = m12656b(context, "x_o_b_d");
                strM12651a = m12651a(context, ".x_o_b_d");
            } else {
                strM12479A = new C4580b(context).m12479A();
                strM12656b = m12656b(context, "x_b_d");
                strM12651a = m12651a(context, ".x_b_d");
            }
            boolean zM12708a = C4604k.m12708a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            boolean zM12708a2 = C4604k.m12708a(context, new String[]{"android.permission.WRITE_SETTINGS"});
            return (zM12708a && zM12708a2) ? (TextUtils.isEmpty(strM12479A) && TextUtils.isEmpty(strM12656b) && TextUtils.isEmpty(strM12651a)) ? "1" : (TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12656b) || TextUtils.isEmpty(strM12651a)) ? (!TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12656b) || TextUtils.isEmpty(strM12651a)) ? GeoFence.BUNDLE_KEY_LOCERRORCODE : "3" : "2" : (!zM12708a || zM12708a2) ? (zM12708a || !zM12708a2) ? !TextUtils.isEmpty(strM12479A) ? "2" : GeoFence.BUNDLE_KEY_LOCERRORCODE : (TextUtils.isEmpty(strM12479A) && TextUtils.isEmpty(strM12656b)) ? "1" : (TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12656b)) ? (!TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12656b)) ? GeoFence.BUNDLE_KEY_LOCERRORCODE : "3" : "2" : (TextUtils.isEmpty(strM12479A) && TextUtils.isEmpty(strM12651a)) ? "1" : (TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12651a)) ? (!TextUtils.isEmpty(strM12479A) || TextUtils.isEmpty(strM12651a)) ? GeoFence.BUNDLE_KEY_LOCERRORCODE : "3" : "2";
        } catch (Throwable th) {
            C4599f.m12685b(th);
            return GeoFence.BUNDLE_KEY_LOCERRORCODE;
        }
    }
}
