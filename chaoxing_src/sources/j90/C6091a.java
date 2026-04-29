package j90;

import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.LinkedHashMap;
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C6091a {

    /* renamed from: a */
    public static LinkedHashMap<String, String> f18836a = new LinkedHashMap<>();

    /* renamed from: b */
    public static String f18837b = "=";

    /* renamed from: c */
    public static String f18838c = ":";

    /* renamed from: d */
    public static String f18839d = C6273f.f19308b;

    /* renamed from: e */
    public static String f18840e = "=========================================================\r\n";

    /* renamed from: f */
    public static boolean f18841f = false;

    /* renamed from: a */
    public static synchronized void m20441a(String str, String str2) {
        String str3;
        try {
            if (f18841f) {
                DebugLog.LogS("appendInfo:" + str + "," + str2);
                if (TextUtils.isEmpty(str2)) {
                    str3 = "";
                } else {
                    str3 = str2 + f18838c;
                }
                f18836a.put(str, str3 + System.currentTimeMillis());
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
