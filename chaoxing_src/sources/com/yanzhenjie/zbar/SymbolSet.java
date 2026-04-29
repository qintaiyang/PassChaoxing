package com.yanzhenjie.zbar;

import java.util.AbstractCollection;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class SymbolSet extends AbstractCollection<Symbol> {
    private long peer;

    private native void destroy(long j11);

    private native long firstSymbol(long j11);

    private static native void init();

    public synchronized void destroy() {
        long j11 = this.peer;
        if (j11 != 0) {
            destroy(j11);
            this.peer = 0L;
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public native int size();

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator<Symbol> iterator() {
        long jFirstSymbol = firstSymbol(this.peer);
        return jFirstSymbol == 0 ? new SymbolIterator(null) : new SymbolIterator(new Symbol(jFirstSymbol));
    }

    static {
        System.loadLibrary("zbar");
        init();
    }

    public SymbolSet(long j11) {
        this.peer = j11;
    }

    public void finalize() {
        destroy();
    }
}
