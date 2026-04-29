package androidx.test.espresso.util;

import androidx.test.espresso.core.internal.deps.guava.base.Joiner;
import androidx.test.espresso.core.internal.deps.guava.base.Strings;
import com.alibaba.android.arouter.utils.C3734b;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class TracingUtil {
    private static final String SPAN_NAME_EXCLUDE = "[^0-9A-Za-z._$()\\[\\] /:-]";
    private static final int SPAN_NAME_MAX_LEN = 100;

    public static String getClassName(Object obj, String str) {
        String simpleName = obj == null ? null : obj.getClass().getSimpleName();
        if (!Strings.isNullOrEmpty(simpleName)) {
            str = simpleName;
        }
        return Strings.nullToEmpty(str);
    }

    public static String getSpanName(String str, String str2, Object... objArr) {
        String strSanitizeName = sanitizeName(str, SPAN_NAME_EXCLUDE, -1);
        String strSanitizeName2 = sanitizeName(str2, SPAN_NAME_EXCLUDE, -1);
        ArrayList arrayList = new ArrayList();
        if (objArr != null) {
            for (Object obj : objArr) {
                if (obj != null) {
                    String strSanitizeName3 = sanitizeName(obj.toString(), SPAN_NAME_EXCLUDE, -1);
                    if (!strSanitizeName3.isEmpty()) {
                        arrayList.add(strSanitizeName3);
                    }
                }
            }
        }
        if (!strSanitizeName.isEmpty() && !strSanitizeName2.isEmpty()) {
            strSanitizeName = strSanitizeName + C3734b.f7400h;
        }
        String str3 = strSanitizeName + strSanitizeName2;
        if (!arrayList.isEmpty()) {
            str3 = str3 + "(" + Joiner.m2172on(", ").join(arrayList) + ")";
        }
        return sanitizeName(str3, null, 100);
    }

    private static String sanitizeName(String str, String str2, int i11) {
        if (str == null) {
            return "";
        }
        if (!Strings.isNullOrEmpty(str2)) {
            str = str.replaceAll(str2, "").trim();
        }
        return (i11 <= 0 || str.length() <= i11) ? str : str.substring(0, i11).trim();
    }

    private TracingUtil() {
    }
}
