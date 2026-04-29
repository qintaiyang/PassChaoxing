package com.baidu.mshield.p181x6.p186f;

import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.baidu.mshield.p155b.p158c.C5036a;
import com.baidu.mshield.p155b.p160e.C5041a;
import com.baidu.mshield.p181x6.p182b.C5106b;
import com.baidu.mshield.p181x6.p183c.C5109b;
import com.baidu.sec.privacy.p200f.C5333c;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.baidu.mshield.x6.f.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5121b {
    /* renamed from: a */
    public static void m15934a(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 28 && C5333c.m16875d(context) && C5130k.m15989a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                C5036a.m15289a("write Ext id");
                File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                new File(fileM15310a.getParent()).mkdirs();
                FileWriter fileWriter = new FileWriter(fileM15310a, false);
                fileWriter.write(str);
                fileWriter.flush();
                fileWriter.close();
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: b */
    public static String m15936b(Context context) {
        try {
            String strM15776Q = C5109b.m15887b() ? new C5106b(context).m15776Q() : new C5106b(context).m15760A();
            if (TextUtils.isEmpty(strM15776Q)) {
                strM15776Q = C5109b.m15887b() ? m15937b(context, "x_o_b_d") : m15937b(context, "x_b_d");
            }
            return TextUtils.isEmpty(strM15776Q) ? C5109b.m15887b() ? m15932a(context, ".x_o_b_d") : m15932a(context, ".x_b_d") : strM15776Q;
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static void m15939c(Context context) {
        try {
            C5106b c5106b = new C5106b(context);
            String strM15936b = m15936b(context);
            if (!TextUtils.isEmpty(strM15936b) && !c5106b.m15826l()) {
                if (!m15935a(strM15936b)) {
                    return;
                }
                m15933a(context, 1);
                m15933a(context, 2);
                m15933a(context, 3);
            }
            c5106b.m15806f(true);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: d */
    public static void m15941d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C5109b.m15887b()) {
                new C5106b(context).m15837q(str);
                m15938b(context, str, "x_o_b_d");
                m15934a(context, str, ".x_o_b_d");
            } else {
                new C5106b(context).m15817i(str);
                m15938b(context, str, "x_b_d");
                m15934a(context, str, ".x_b_d");
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: e */
    public static void m15942e(Context context, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            new C5106b(context).m15853y(str);
            m15938b(context, str, "g_b_d_v");
            m15934a(context, str, ".g_b_d_v");
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: c */
    public static void m15940c(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (C5109b.m15887b()) {
                new C5106b(context).m15835p(str);
                m15938b(context, str, "g_m_o_bs");
                m15934a(context, str, ".g_m_o_bs");
            } else {
                new C5106b(context).m15805f(str);
                m15938b(context, str, "g_m_b_s");
                m15934a(context, str, ".g_m_b_s");
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: b */
    public static void m15938b(Context context, String str, String str2) {
        if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str) || !C5130k.m15989a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
            return;
        }
        try {
            C5041a.m15314a(context, str2, str);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
    }

    /* renamed from: a */
    public static String m15932a(Context context, String str) {
        try {
            if (!C5333c.m16875d(context) || !C5130k.m15989a(context, new String[]{"android.permission.READ_EXTERNAL_STORAGE"})) {
                return "";
            }
            File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory() + File.separator + str);
            if (fileM15310a == null || !fileM15310a.exists()) {
                return "";
            }
            BufferedReader bufferedReader = new BufferedReader(new FileReader(fileM15310a));
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                } else {
                    bufferedReader.close();
                    return sb2.toString().trim();
                }
            }
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: b */
    public static String m15937b(Context context, String str) {
        try {
            return C5041a.m15320d(context, str);
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static boolean m15935a(String str) {
        try {
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.length() > 70;
    }

    /* renamed from: a */
    public static void m15933a(Context context, int i11) {
        String str;
        String str2;
        try {
            C5106b c5106b = new C5106b(context);
            if (i11 == 1) {
                if (C5109b.m15887b()) {
                    c5106b.m15837q("");
                    str = "x_o_b_d";
                    str2 = ".x_o_b_d";
                } else {
                    c5106b.m15817i("");
                    str = "x_b_d";
                    str2 = ".x_b_d";
                }
            } else if (i11 == 2) {
                c5106b.m15853y("");
                str = "g_b_d_v";
                str2 = ".g_b_d_v";
            } else if (i11 == 3) {
                c5106b.m15823k("");
                str = "g_c_o_m";
                str2 = ".g_c_o_m";
            } else {
                str = "";
                str2 = str;
            }
            try {
                if (!TextUtils.isEmpty(str) && C5130k.m15989a(context, new String[]{"android.permission.WRITE_SETTINGS"})) {
                    C5041a.m15314a(context, str, "");
                }
            } catch (Throwable th2) {
                C5125f.m15966b(th2);
            }
            try {
                if (!TextUtils.isEmpty(str2) && C5333c.m16875d(context) && C5130k.m15989a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"})) {
                    File fileM15310a = C5041a.m15310a(context, Environment.getExternalStorageDirectory() + File.separator + str2);
                    if (fileM15310a == null || !fileM15310a.exists()) {
                        return;
                    }
                    fileM15310a.delete();
                }
            } catch (Throwable th3) {
                C5125f.m15966b(th3);
            }
        } catch (Throwable th4) {
            C5125f.m15966b(th4);
        }
    }

    /* renamed from: a */
    public static String m15931a(Context context) {
        String strM15760A;
        String strM15937b;
        String strM15932a;
        try {
            if (C5109b.m15887b()) {
                strM15760A = new C5106b(context).m15776Q();
                strM15937b = m15937b(context, "x_o_b_d");
                strM15932a = m15932a(context, ".x_o_b_d");
            } else {
                strM15760A = new C5106b(context).m15760A();
                strM15937b = m15937b(context, "x_b_d");
                strM15932a = m15932a(context, ".x_b_d");
            }
            boolean zM15989a = C5130k.m15989a(context, new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"});
            boolean zM15989a2 = C5130k.m15989a(context, new String[]{"android.permission.WRITE_SETTINGS"});
            return (zM15989a && zM15989a2) ? (TextUtils.isEmpty(strM15760A) && TextUtils.isEmpty(strM15937b) && TextUtils.isEmpty(strM15932a)) ? "1" : (TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15937b) || TextUtils.isEmpty(strM15932a)) ? (!TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15937b) || TextUtils.isEmpty(strM15932a)) ? "4" : "3" : "2" : (!zM15989a || zM15989a2) ? (zM15989a || !zM15989a2) ? !TextUtils.isEmpty(strM15760A) ? "2" : "4" : (TextUtils.isEmpty(strM15760A) && TextUtils.isEmpty(strM15937b)) ? "1" : (TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15937b)) ? (!TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15937b)) ? "4" : "3" : "2" : (TextUtils.isEmpty(strM15760A) && TextUtils.isEmpty(strM15932a)) ? "1" : (TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15932a)) ? (!TextUtils.isEmpty(strM15760A) || TextUtils.isEmpty(strM15932a)) ? "4" : "3" : "2";
        } catch (Throwable th2) {
            C5125f.m15966b(th2);
            return "4";
        }
    }
}
