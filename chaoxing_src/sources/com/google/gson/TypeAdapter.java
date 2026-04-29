package com.google.gson;

import com.google.gson.internal.bind.C26923a;
import com.google.gson.internal.bind.C26924b;
import com.google.gson.stream.JsonToken;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class TypeAdapter<T> {
    /* renamed from: e */
    public abstract T mo18837e(C3031a c3031a) throws IOException;

    /* renamed from: i */
    public abstract void mo18838i(C3033c c3033c, T t11) throws IOException;

    /* renamed from: a */
    public final T m107957a(Reader reader) throws IOException {
        return mo18837e(new C3031a(reader));
    }

    /* renamed from: b */
    public final T m107958b(String str) throws IOException {
        return m107957a(new StringReader(str));
    }

    /* renamed from: c */
    public final T m107959c(AbstractC26866i abstractC26866i) {
        try {
            return mo18837e(new C26923a(abstractC26866i));
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: d */
    public final TypeAdapter<T> m107960d() {
        return new TypeAdapter<T>() { // from class: com.google.gson.TypeAdapter.1
            @Override // com.google.gson.TypeAdapter
            /* renamed from: i */
            public void mo18838i(C3033c c3033c, T t11) throws IOException {
                if (t11 == null) {
                    c3033c.mo4761o0();
                } else {
                    TypeAdapter.this.mo18838i(c3033c, t11);
                }
            }

            @Override // com.google.gson.TypeAdapter
            /* renamed from: e */
            public T mo18837e(C3031a c3031a) throws IOException {
                if (c3031a.mo4741y0() == JsonToken.NULL) {
                    c3031a.mo4736u0();
                    return null;
                }
                return (T) TypeAdapter.this.mo18837e(c3031a);
            }
        };
    }

    /* renamed from: f */
    public final String m107961f(T t11) {
        StringWriter stringWriter = new StringWriter();
        try {
            m107962g(stringWriter, t11);
            return stringWriter.toString();
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }

    /* renamed from: g */
    public final void m107962g(Writer writer, T t11) throws IOException {
        mo18838i(new C3033c(writer), t11);
    }

    /* renamed from: h */
    public final AbstractC26866i m107963h(T t11) {
        try {
            C26924b c26924b = new C26924b();
            mo18838i(c26924b, t11);
            return c26924b.m108212G0();
        } catch (IOException e11) {
            throw new JsonIOException(e11);
        }
    }
}
