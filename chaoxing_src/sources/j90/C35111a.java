package j90;

import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: j90.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class C35111a {

    /* renamed from: a */
    public static LinkedHashMap<String, String> f132659a = new LinkedHashMap<>();

    /* renamed from: b */
    public static String f132660b = "=";

    /* renamed from: c */
    public static String f132661c = Constants.COLON_SEPARATOR;

    /* renamed from: d */
    public static String f132662d = ";";

    /* renamed from: e */
    public static String f132663e = "=========================================================\r\n";

    /* renamed from: f */
    public static boolean f132664f = false;

    /* renamed from: a */
    public static synchronized void m139290a(String str, String str2) {
        String str3;
        try {
            if (f132664f) {
                DebugLog.LogS("appendInfo:" + str + "," + str2);
                if (TextUtils.isEmpty(str2)) {
                    str3 = "";
                } else {
                    str3 = str2 + f132661c;
                }
                f132659a.put(str, str3 + System.currentTimeMillis());
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
