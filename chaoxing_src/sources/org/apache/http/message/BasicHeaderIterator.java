package org.apache.http.message;

import java.util.NoSuchElementException;
import org.apache.http.Header;
import org.apache.http.HeaderIterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class BasicHeaderIterator implements HeaderIterator {
    protected final Header[] allHeaders;
    protected int currentIndex;
    protected String headerName;

    public int findNext(int i11) {
        if (i11 < -1) {
            return -1;
        }
        int length = this.allHeaders.length - 1;
        boolean zFilterHeader = false;
        while (!zFilterHeader && i11 < length) {
            i11++;
            zFilterHeader = filterHeader(i11);
        }
        if (zFilterHeader) {
            return i11;
        }
        return -1;
    }

    public boolean filterHeader(int i11) {
        String str = this.headerName;
        return str == null || str.equalsIgnoreCase(this.allHeaders[i11].getName());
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
        this.currentIndex = findNext(i11);
        return this.allHeaders[i11];
    }

    @Override // java.util.Iterator
    public void remove() throws UnsupportedOperationException {
        throw new UnsupportedOperationException("Removing headers is not supported.");
    }

    public BasicHeaderIterator(Header[] headerArr, String str) {
        if (headerArr != null) {
            this.allHeaders = headerArr;
            this.headerName = str;
            this.currentIndex = findNext(-1);
            return;
        }
        throw new IllegalArgumentException("Header array must not be null.");
    }

    @Override // java.util.Iterator
    public final Object next() throws NoSuchElementException {
        return nextHeader();
    }
}
