package org.junit.internal;

import java.io.PrintStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class RealSystem implements JUnitSystem {
    @Override // org.junit.internal.JUnitSystem
    public PrintStream out() {
        return System.out;
    }

    @Override // org.junit.internal.JUnitSystem
    @Deprecated
    public void exit(int i11) {
        System.exit(i11);
    }
}
