package com.baidu.xclient.gdid.p206j;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.mshield.p155b.p157b.C5035a;
import com.baidu.mshield.p155b.p160e.C5042b;
import com.baidu.mshield.p155b.p160e.C5043c;
import com.baidu.sec.privacy.p198e.C5327a;
import com.baidu.sec.privacy.p200f.C5337g;
import com.baidu.xclient.gdid.C5374d;
import com.baidu.xclient.gdid.C5378f;
import java.io.File;
import java.io.FileFilter;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.j.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5386d {

    /* renamed from: a */
    public static String f15492a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: a */
    public static JSONObject m17129a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1", m17137d(context));
            jSONObject2.put("2", C5374d.m16988a().m16991a(context));
            jSONObject2.put("3", m17134b(context));
            jSONObject2.put("4", C5035a.m15285a(context));
            jSONObject2.put("5", str);
            jSONObject2.put("6", System.currentTimeMillis());
            jSONObject2.put("7", "");
            jSONObject2.put("8", C5374d.f15458c);
            jSONObject2.put("9", C5378f.f15479b);
            jSONObject2.put("10", C5378f.f15480c);
            jSONObject2.put("11", "");
            jSONObject2.put("12", "");
            jSONObject2.put("13", 1);
            jSONObject2.put("14", C5374d.m16988a().m17006c("ws"));
            jSONObject2.put("20", C5035a.m15287c(context));
            jSONObject2.put("21", C5035a.m15286b(context));
            jSONObject2.put("22", "");
            jSONObject2.put("23", "");
            jSONObject2.put("30", "");
            jSONObject2.put("module_section", jSONArray);
            return jSONObject2;
        } catch (Throwable th2) {
            m17130a(th2);
            return null;
        }
    }

    /* renamed from: b */
    public static String m17133b() {
        try {
            return C5337g.m16918a("ro.build.fingerprint", "");
        } catch (Throwable th2) {
            m17130a(th2);
            return "";
        }
    }

    /* renamed from: c */
    public static int m17135c() {
        try {
            File file = new File("/sys/devices/system/cpu");
            if (file.exists() && file.isDirectory()) {
                File[] fileArrListFiles = file.listFiles(new a());
                if (fileArrListFiles == null) {
                    return 0;
                }
                return fileArrListFiles.length;
            }
            return -1;
        } catch (Throwable th2) {
            m17130a(th2);
            return -1;
        }
    }

    /* renamed from: com.baidu.xclient.gdid.j.d$a */
    public class a implements FileFilter {
        @Override // java.io.FileFilter
        public boolean accept(File file) {
            return file.getName().matches("^cpu\\d+");
        }
    }

    /* renamed from: a */
    public static void m17130a(Throwable th2) {
    }

    /* renamed from: b */
    public static String m17134b(Context context) {
        String str = "";
        try {
            PackageInfo packageInfoM15323a = C5043c.m15323a(context, C5374d.m16988a().m16991a(context), 0);
            String str2 = packageInfoM15323a != null ? packageInfoM15323a.versionName : "";
            try {
                return TextUtils.isEmpty(str2) ? "" : str2;
            } catch (Throwable th2) {
                str = str2;
                th = th2;
                m17130a(th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: c */
    public static Pair<String, String> m17136c(Context context) {
        Pair<String, String> pairM16828c = C5327a.m16813a(context).m16828c();
        return pairM16828c == null ? new Pair<>("", "") : pairM16828c;
    }

    /* renamed from: a */
    public static boolean m17131a(Context context) {
        try {
            NetworkInfo networkInfoM15322a = C5042b.m15322a(context);
            if (networkInfoM15322a == null) {
                return false;
            }
            return networkInfoM15322a.isConnected();
        } catch (Throwable th2) {
            m17130a(th2);
            return false;
        }
    }

    /* renamed from: d */
    public static String m17137d(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th2) {
            m17130a(th2);
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m17132a() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f15492a.toCharArray();
            for (int i11 = 0; i11 < 16; i11++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i11] = charArray[iNextInt];
                }
            }
        } catch (Throwable th2) {
            m17130a(th2);
        }
        return new String(cArr).getBytes();
    }
}
