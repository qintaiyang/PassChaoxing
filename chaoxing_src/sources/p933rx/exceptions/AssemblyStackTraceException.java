package p933rx.exceptions;

import f90.C33015c;
import java.util.HashSet;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class AssemblyStackTraceException extends RuntimeException {
    private static final long serialVersionUID = 2038859767182585852L;

    @Override // java.lang.Throwable
    public synchronized Throwable fillInStackTrace() {
        return this;
    }

    public static AssemblyStackTraceException find(Throwable th2) {
        HashSet hashSet = new HashSet();
        while (!(th2 instanceof AssemblyStackTraceException)) {
            if (th2 != null && th2.getCause() != null) {
                th2 = th2.getCause();
                if (!hashSet.add(th2)) {
                }
            }
            return null;
        }
        return (AssemblyStackTraceException) th2;
    }

    public void attachTo(Throwable th2) {
        HashSet hashSet = new HashSet();
        while (th2.getCause() != null) {
            th2 = th2.getCause();
            if (!hashSet.add(th2)) {
                C33015c.m134136I(this);
                return;
            }
        }
        try {
            th2.initCause(this);
        } catch (IllegalStateException unused) {
            C33015c.m134136I(new RuntimeException("Received an exception with a cause set to null, instead of being unset. To fix this, look down the chain of causes. The last exception had a cause explicitly set to null. It should be unset instead.", th2));
        }
    }

    public AssemblyStackTraceException(String str) {
        super(str);
    }
}
