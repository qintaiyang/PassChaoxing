package com.baidu.xclient.gdid.p173j;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Pair;
import com.baidu.geofence.GeoFence;
import com.baidu.mshield.p122b.p124b.C4509a;
import com.baidu.mshield.p122b.p127e.C4516b;
import com.baidu.mshield.p122b.p127e.C4517c;
import com.baidu.sec.privacy.p165e.C4801a;
import com.baidu.sec.privacy.p167f.C4811g;
import com.baidu.xclient.gdid.C4848d;
import com.baidu.xclient.gdid.C4852f;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import java.io.File;
import java.io.FileFilter;
import java.util.Random;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.baidu.xclient.gdid.j.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C4860d {

    /* renamed from: a */
    public static String f13765a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";

    /* renamed from: a */
    public static JSONObject m13848a(Context context, JSONObject jSONObject, String str) {
        if (jSONObject == null) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("1", m13856d(context));
            jSONObject2.put("2", C4848d.m13707a().m13710a(context));
            jSONObject2.put("3", m13853b(context));
            jSONObject2.put(GeoFence.BUNDLE_KEY_LOCERRORCODE, C4509a.m12004a(context));
            jSONObject2.put(GeoFence.BUNDLE_KEY_FENCE, str);
            jSONObject2.put(AiChannelData.channel_writing, System.currentTimeMillis());
            jSONObject2.put("7", "");
            jSONObject2.put("8", C4848d.f13731c);
            jSONObject2.put(AiChannelData.channel_translation, C4852f.f13752b);
            jSONObject2.put("10", C4852f.f13753c);
            jSONObject2.put("11", "");
            jSONObject2.put(AiChannelData.channel_text_to_image, "");
            jSONObject2.put(AiChannelData.channel_ppt, 1);
            jSONObject2.put("14", C4848d.m13707a().m13725c("ws"));
            jSONObject2.put("20", C4509a.m12006c(context));
            jSONObject2.put("21", C4509a.m12005b(context));
            jSONObject2.put("22", "");
            jSONObject2.put("23", "");
            jSONObject2.put("30", "");
            jSONObject2.put("module_section", jSONArray);
            return jSONObject2;
        } catch (Throwable th) {
            m13849a(th);
            return null;
        }
    }

    /* renamed from: b */
    public static String m13852b() {
        try {
            return C4811g.m13637a("ro.build.fingerprint", "");
        } catch (Throwable th) {
            m13849a(th);
            return "";
        }
    }

    /* renamed from: c */
    public static int m13854c() {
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
        } catch (Throwable th) {
            m13849a(th);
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
    public static void m13849a(Throwable th) {
    }

    /* renamed from: b */
    public static String m13853b(Context context) {
        String str = "";
        try {
            PackageInfo packageInfoM12042a = C4517c.m12042a(context, C4848d.m13707a().m13710a(context), 0);
            String str2 = packageInfoM12042a != null ? packageInfoM12042a.versionName : "";
            try {
                return TextUtils.isEmpty(str2) ? "" : str2;
            } catch (Throwable th) {
                str = str2;
                th = th;
                m13849a(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* renamed from: c */
    public static Pair<String, String> m13855c(Context context) {
        Pair<String, String> pairM13547c = C4801a.m13532a(context).m13547c();
        return pairM13547c == null ? new Pair<>("", "") : pairM13547c;
    }

    /* renamed from: a */
    public static boolean m13850a(Context context) {
        try {
            NetworkInfo networkInfoM12041a = C4516b.m12041a(context);
            if (networkInfoM12041a == null) {
                return false;
            }
            return networkInfoM12041a.isConnected();
        } catch (Throwable th) {
            m13849a(th);
            return false;
        }
    }

    /* renamed from: d */
    public static String m13856d(Context context) {
        try {
            return context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        } catch (Throwable th) {
            m13849a(th);
            return "";
        }
    }

    /* renamed from: a */
    public static byte[] m13851a() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f13765a.toCharArray();
            for (int i9 = 0; i9 < 16; i9++) {
                int iNextInt = new Random().nextInt(62);
                if (iNextInt >= 0 && iNextInt < charArray.length) {
                    cArr[i9] = charArray[iNextInt];
                }
            }
        } catch (Throwable th) {
            m13849a(th);
        }
        return new String(cArr).getBytes();
    }
}
