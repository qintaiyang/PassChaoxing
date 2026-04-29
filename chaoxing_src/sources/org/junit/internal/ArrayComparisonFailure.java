package org.junit.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class ArrayComparisonFailure extends AssertionError {
    private static final long serialVersionUID = 1;
    private final AssertionError fCause;
    private final List<Integer> fIndices = new ArrayList();
    private final String fMessage;

    @Override // java.lang.Throwable
    public synchronized Throwable getCause() {
        try {
        } catch (Throwable th2) {
            throw th2;
        }
        return super.getCause() == null ? this.fCause : super.getCause();
    }

    public void addDimension(int i11) {
        this.fIndices.add(0, Integer.valueOf(i11));
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb2 = new StringBuilder();
        String str = this.fMessage;
        if (str != null) {
            sb2.append(str);
        }
        sb2.append("arrays first differed at element ");
        Iterator<Integer> it = this.fIndices.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            sb2.append("[");
            sb2.append(iIntValue);
            sb2.append("]");
        }
        sb2.append("; ");
        sb2.append(getCause().getMessage());
        return sb2.toString();
    }

    public ArrayComparisonFailure(String str, AssertionError assertionError, int i11) {
        this.fMessage = str;
        this.fCause = assertionError;
        initCause(assertionError);
        addDimension(i11);
    }

    @Override // java.lang.Throwable
    public String toString() {
        return getMessage();
    }
}
