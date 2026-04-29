package com.chaoxing.android.log;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.android.log.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6350s {
    /* renamed from: a */
    public static String m23014a(String str, boolean z11) {
        return (str == null || !z11) ? str : str.substring(str.lastIndexOf(C3734b.f7400h) + 1);
    }

    /* renamed from: b */
    public static String m23015b(String str, int i11) {
        StringBuilder sb2 = new StringBuilder();
        for (int i12 = 0; i12 < i11; i12++) {
            sb2.append("    ");
        }
        if (str == null) {
            return sb2.toString();
        }
        return str + ((Object) sb2);
    }

    /* renamed from: c */
    public static String m23016c(int i11, int i12, boolean z11, String str) {
        if (i11 < 0 || i12 <= 0) {
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i13 = i12 - 1;
        for (int i14 = 0; i14 < i12; i14++) {
            String strM23017d = m23017d(i11 + i14, z11);
            if (strM23017d == null) {
                break;
            }
            String strM23015b = m23015b(str, i13);
            if (sb2.length() > 0) {
                sb2.insert(0, strM23015b + strM23017d + "\n");
            } else {
                sb2.append(strM23015b);
                sb2.append(strM23017d);
            }
            i13--;
        }
        return sb2.toString();
    }

    /* renamed from: d */
    public static String m23017d(int i11, boolean z11) {
        StackTraceElement stackTraceElement;
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        if (stackTrace.length > i11) {
            stackTraceElement = stackTrace[i11];
        } else {
            stackTraceElement = null;
        }
        if (stackTraceElement == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(m23014a(stackTraceElement.getClassName(), z11));
        sb2.append(C3734b.f7400h);
        sb2.append(stackTraceElement.getMethodName());
        if (stackTraceElement.isNativeMethod()) {
            sb2.append("(Native Method)");
        } else if (stackTraceElement.getFileName() != null) {
            if (stackTraceElement.getLineNumber() >= 0) {
                sb2.append("(");
                sb2.append(stackTraceElement.getFileName());
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(stackTraceElement.getLineNumber());
                sb2.append(")");
            } else {
                sb2.append("(");
                sb2.append(stackTraceElement.getFileName());
                sb2.append(")");
            }
        } else if (stackTraceElement.getLineNumber() >= 0) {
            sb2.append("(Unknown Source:");
            sb2.append(stackTraceElement.getLineNumber());
            sb2.append(")");
        } else {
            sb2.append("(Unknown Source)");
        }
        sb2.append(" ");
        return sb2.toString();
    }
}
