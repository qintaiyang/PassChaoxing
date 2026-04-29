package com.google.gson;

import com.google.gson.internal.C26933k;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.MalformedJsonException;
import java.io.IOException;
import java.io.Reader;
import java.io.StringReader;
import p052bx.C3031a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26942l {
    /* renamed from: d */
    public static AbstractC26866i m108271d(C3031a c3031a) throws JsonSyntaxException, JsonIOException {
        boolean zM4725l0 = c3031a.m4725l0();
        c3031a.m4712D0(true);
        try {
            try {
                return C26933k.m108239a(c3031a);
            } catch (OutOfMemoryError e11) {
                throw new JsonParseException("Failed parsing JSON source: " + c3031a + " to Json", e11);
            } catch (StackOverflowError e12) {
                throw new JsonParseException("Failed parsing JSON source: " + c3031a + " to Json", e12);
            }
        } finally {
            c3031a.m4712D0(zM4725l0);
        }
    }

    /* renamed from: e */
    public static AbstractC26866i m108272e(Reader reader) throws JsonSyntaxException, JsonIOException {
        try {
            C3031a c3031a = new C3031a(reader);
            AbstractC26866i abstractC26866iM108271d = m108271d(c3031a);
            if (!abstractC26866iM108271d.m108035y() && c3031a.mo4741y0() != JsonToken.END_DOCUMENT) {
                throw new JsonSyntaxException("Did not consume the entire document.");
            }
            return abstractC26866iM108271d;
        } catch (MalformedJsonException e11) {
            throw new JsonSyntaxException(e11);
        } catch (IOException e12) {
            throw new JsonIOException(e12);
        } catch (NumberFormatException e13) {
            throw new JsonSyntaxException(e13);
        }
    }

    /* renamed from: f */
    public static AbstractC26866i m108273f(String str) throws JsonSyntaxException {
        return m108272e(new StringReader(str));
    }

    @Deprecated
    public C26942l() {
    }

    @Deprecated
    /* renamed from: a */
    public AbstractC26866i m108274a(C3031a c3031a) throws JsonSyntaxException, JsonIOException {
        return m108271d(c3031a);
    }

    @Deprecated
    /* renamed from: b */
    public AbstractC26866i m108275b(Reader reader) throws JsonSyntaxException, JsonIOException {
        return m108272e(reader);
    }

    @Deprecated
    /* renamed from: c */
    public AbstractC26866i m108276c(String str) throws JsonSyntaxException {
        return m108273f(str);
    }
}
