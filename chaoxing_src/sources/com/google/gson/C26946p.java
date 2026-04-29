package com.google.gson;

import com.google.gson.internal.C26933k;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.util.Iterator;
import java.util.NoSuchElementException;
import p052bx.C3031a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26946p implements Iterator<AbstractC26866i> {

    /* renamed from: a */
    public final C3031a f101489a;

    /* renamed from: b */
    public final Object f101490b;

    public C26946p(String str) {
        this(new StringReader(str));
    }

    public C26946p(Reader reader) {
        C3031a c3031a = new C3031a(reader);
        this.f101489a = c3031a;
        c3031a.m4712D0(true);
        this.f101490b = new Object();
    }

    @Override // java.util.Iterator
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AbstractC26866i next() throws JsonParseException {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        try {
            return C26933k.m108239a(this.f101489a);
        } catch (OutOfMemoryError e11) {
            throw new JsonParseException("Failed parsing JSON source to Json", e11);
        } catch (StackOverflowError e12) {
            throw new JsonParseException("Failed parsing JSON source to Json", e12);
        }
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        boolean z11;
        synchronized (this.f101490b) {
            try {
                try {
                    try {
                        z11 = this.f101489a.mo4741y0() != JsonToken.END_DOCUMENT;
                    } catch (IOException e11) {
                        throw new JsonIOException(e11);
                    }
                } catch (MalformedJsonException e12) {
                    throw new JsonSyntaxException(e12);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return z11;
    }

    @Override // java.util.Iterator
    public void remove() {
        throw new UnsupportedOperationException();
    }
}
