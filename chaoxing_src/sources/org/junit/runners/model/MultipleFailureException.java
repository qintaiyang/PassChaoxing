package org.junit.runners.model;

import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.TestCouldNotBeSkippedException;
import org.junit.internal.AssumptionViolatedException;
import org.junit.internal.Throwables;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MultipleFailureException extends Exception {
    private static final long serialVersionUID = 1;
    private final List<Throwable> fErrors;

    @Override // java.lang.Throwable
    public void printStackTrace() {
        Iterator<Throwable> it = this.fErrors.iterator();
        while (it.hasNext()) {
            it.next().printStackTrace();
        }
    }

    public List<Throwable> getFailures() {
        return Collections.unmodifiableList(this.fErrors);
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder(String.format("There were %d errors:", Integer.valueOf(this.fErrors.size())));
        for (Throwable th2 : this.fErrors) {
            sb2.append(String.format("%n  %s(%s)", th2.getClass().getName(), th2.getMessage()));
        }
        return sb2.toString();
    }

    public MultipleFailureException(List<Throwable> list) {
        if (!list.isEmpty()) {
            this.fErrors = new ArrayList(list.size());
            for (Throwable testCouldNotBeSkippedException : list) {
                if (testCouldNotBeSkippedException instanceof AssumptionViolatedException) {
                    testCouldNotBeSkippedException = new TestCouldNotBeSkippedException((AssumptionViolatedException) testCouldNotBeSkippedException);
                }
                this.fErrors.add(testCouldNotBeSkippedException);
            }
            return;
        }
        throw new IllegalArgumentException("List of Throwables must not be empty");
    }

    public static void assertEmpty(List<Throwable> list) throws Exception {
        if (list.isEmpty()) {
            return;
        }
        if (list.size() == 1) {
            throw Throwables.rethrowAsException(list.get(0));
        }
        throw new org.junit.internal.runners.model.MultipleFailureException(list);
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        Iterator<Throwable> it = this.fErrors.iterator();
        while (it.hasNext()) {
            it.next().printStackTrace(printStream);
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        Iterator<Throwable> it = this.fErrors.iterator();
        while (it.hasNext()) {
            it.next().printStackTrace(printWriter);
        }
    }
}
