package p016b3;

import a3.a;
import a3.d;
import com.alibaba.android.arouter.utils.C3209b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2594d implements d {
    /* renamed from: a */
    public String m1926a() {
        return "(Unknown Source)";
    }

    /* renamed from: b */
    public String m1927b(StackTraceElement stackTraceElement) {
        return "";
    }

    /* renamed from: c */
    public String m1928c(StackTraceElement stackTraceElement, boolean z9, boolean z10) {
        StringBuilder sb = new StringBuilder();
        sb.append(stackTraceElement.getClassName());
        sb.append(C3209b.f5673h);
        sb.append(stackTraceElement.getMethodName());
        if (stackTraceElement.isNativeMethod()) {
            sb.append(m1929d());
        } else if (stackTraceElement.getFileName() == null || stackTraceElement.getFileName().length() <= 0) {
            sb.append(m1926a());
        } else {
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            if (stackTraceElement.getLineNumber() >= 0) {
                sb.append(":");
                sb.append(stackTraceElement.getLineNumber());
            }
            sb.append(")");
        }
        if (z10) {
            sb.append(m1930e(stackTraceElement));
        }
        return sb.toString();
    }

    /* renamed from: d */
    public String m1929d() {
        return "(Native Method)";
    }

    /* renamed from: e */
    public String m1930e(StackTraceElement stackTraceElement) {
        StringBuilder sb = new StringBuilder();
        String className = stackTraceElement.getClassName();
        Class clsA = a.b.a(className);
        if (clsA != null) {
            sb.append(a.M(a.L(clsA), a.a0(a.a, clsA, a.N(className))));
        }
        return sb.toString();
    }
}
