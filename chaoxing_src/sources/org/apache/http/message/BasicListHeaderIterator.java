package org.apache.http.message;

import java.util.List;
import java.util.NoSuchElementException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BasicListHeaderIterator implements HeaderIterator {
    protected final List allHeaders;
    protected int currentIndex;
    protected String headerName;
    protected int lastIndex;

    public int findNext(int i11) {
        if (i11 < -1) {
            return -1;
        }
        int size = this.allHeaders.size() - 1;
        boolean zFilterHeader = false;
        while (!zFilterHeader && i11 < size) {
            i11++;
            zFilterHeader = filterHeader(i11);
        }
        if (zFilterHeader) {
            return i11;
        }
        return -1;
    }

    public boolean filterHeader(int i11) {
        if (this.headerName == null) {
            return true;
        }
        return this.headerName.equalsIgnoreCase(((Header) this.allHeaders.get(i11)).getName());
    }

    @Override // org.apache.http.HeaderIterator, java.util.Iterator
    public boolean hasNext() {
        return this.currentIndex >= 0;
    }

    @Override // org.apache.http.HeaderIterator
    public Header nextHeader() throws NoSuchElementException {
        int i11 = this.currentIndex;
        if (i11 < 0) {
            throw new NoSuchElementException("Iteration already finished.");
        }
        this.lastIndex = i11;
        this.currentIndex = findNext(i11);
        return (Header) this.allHeaders.get(i11);
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        int i11 = this.lastIndex;
        if (i11 < 0) {
            throw new IllegalStateException("No header to remove.");
        }
        this.allHeaders.remove(i11);
        this.lastIndex = -1;
        this.currentIndex--;
    }

    public BasicListHeaderIterator(List list, String str) {
        if (list != null) {
            this.allHeaders = list;
            this.headerName = str;
            this.currentIndex = findNext(-1);
            this.lastIndex = -1;
            return;
        }
        throw new IllegalArgumentException("Header list must not be null.");
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextHeader();
    }
}
