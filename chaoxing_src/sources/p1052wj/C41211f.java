package p1052wj;

import android.os.Build;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: wj.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C41211f {

    /* renamed from: a */
    public static final String f149641a = "RomUtils";

    /* renamed from: a */
    public static boolean m166616a() {
        String str = Build.MANUFACTURER;
        return str.contains("QiKU") || str.contains("360");
    }

    /* renamed from: b */
    public static boolean m166617b() {
        return Build.MANUFACTURER.contains("HUAWEI");
    }

    /* renamed from: c */
    public static boolean m166618c() throws Throwable {
        String strM166624i = m166624i("ro.build.display.id");
        if (TextUtils.isEmpty(strM166624i)) {
            return false;
        }
        return strM166624i.contains("flyme") || strM166624i.toLowerCase().contains("flyme");
    }

    /* renamed from: d */
    public static boolean m166619d() {
        return !TextUtils.isEmpty(m166624i("ro.miui.ui.version.name"));
    }

    /* renamed from: e */
    public static boolean m166620e() {
        String str = Build.MANUFACTURER;
        return str.contains("OPPO") || str.contains("oppo");
    }

    /* renamed from: f */
    public static boolean m166621f() {
        String str = Build.MANUFACTURER;
        return str.contains("VIVO") || str.contains("vivo");
    }

    /* renamed from: g */
    public static double m166622g() throws Throwable {
        int iIndexOf;
        try {
            String strM166624i = m166624i("ro.build.version.emui");
            if (strM166624i != null && (iIndexOf = strM166624i.indexOf("_")) >= 0) {
                String strSubstring = strM166624i.substring(iIndexOf + 1);
                if (strSubstring.length() > 0) {
                    return Double.parseDouble(strSubstring);
                }
            }
            return 4.0d;
        } catch (Exception e11) {
            e11.printStackTrace();
            return 4.0d;
        }
    }

    /* renamed from: h */
    public static int m166623h() throws Throwable {
        String strM166624i = m166624i("ro.miui.ui.version.name");
        if (strM166624i == null) {
            return -1;
        }
        try {
            return Integer.parseInt(strM166624i.substring(1));
        } catch (Exception unused) {
            C6335d.m22919d().mo22907e(f149641a, "get miui version code error, version : " + strM166624i);
            return -1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0078 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m166624i(String propName) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + propName).getInputStream()), 1024);
            try {
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    try {
                        bufferedReader.close();
                        return line;
                    } catch (IOException e11) {
                        C6335d.m22919d().mo22908e(f149641a, "Exception while closing InputStream", e11);
                        return line;
                    }
                } catch (IOException e12) {
                    e = e12;
                    C6335d.m22919d().mo22908e(f149641a, "Unable to read sysprop " + propName, e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e13) {
                            C6335d.m22919d().mo22908e(f149641a, "Exception while closing InputStream", e13);
                        }
                    }
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException e14) {
                        C6335d.m22919d().mo22908e(f149641a, "Exception while closing InputStream", e14);
                    }
                }
                throw th;
            }
        } catch (IOException e15) {
            e = e15;
            bufferedReader = null;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader2 != null) {
            }
            throw th;
        }
    }
}
