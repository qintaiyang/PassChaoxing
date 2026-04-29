package p039b3;

import com.alibaba.android.arouter.utils.C3734b;
import com.xiaomi.mipush.sdk.Constants;
import p004a3.AbstractC0058a;
import p004a3.InterfaceC0061d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: b3.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C2861d implements InterfaceC0061d {
    @Override // p004a3.InterfaceC0061d
    /* renamed from: a */
    public String mo235a() {
        return "(Unknown Source)";
    }

    @Override // p004a3.InterfaceC0061d
    /* renamed from: b */
    public String mo236b(StackTraceElement stackTraceElement) {
        return "";
    }

    @Override // p004a3.InterfaceC0061d
    /* renamed from: c */
    public String mo237c(StackTraceElement stackTraceElement, boolean z11, boolean z12) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(stackTraceElement.getClassName());
        sb2.append(C3734b.f7400h);
        sb2.append(stackTraceElement.getMethodName());
        if (stackTraceElement.isNativeMethod()) {
            sb2.append(mo238d());
        } else if (stackTraceElement.getFileName() == null || stackTraceElement.getFileName().length() <= 0) {
            sb2.append(mo235a());
        } else {
            sb2.append("(");
            sb2.append(stackTraceElement.getFileName());
            if (stackTraceElement.getLineNumber() >= 0) {
                sb2.append(Constants.COLON_SEPARATOR);
                sb2.append(stackTraceElement.getLineNumber());
            }
            sb2.append(")");
        }
        if (z12) {
            sb2.append(mo239e(stackTraceElement));
        }
        return sb2.toString();
    }

    @Override // p004a3.InterfaceC0061d
    /* renamed from: d */
    public String mo238d() {
        return "(Native Method)";
    }

    @Override // p004a3.InterfaceC0061d
    /* renamed from: e */
    public String mo239e(StackTraceElement stackTraceElement) {
        StringBuilder sb2 = new StringBuilder();
        String className = stackTraceElement.getClassName();
        Class<?> clsMo233a = C2858a.f2850b.mo233a(className);
        if (clsMo233a != null) {
            sb2.append(AbstractC0058a.m192M(AbstractC0058a.m191L(clsMo233a), AbstractC0058a.m207a0(C2858a.f2849a, clsMo233a, AbstractC0058a.m193N(className))));
        }
        return sb2.toString();
    }
}
