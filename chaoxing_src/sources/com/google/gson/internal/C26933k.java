package com.google.gson.internal;

import com.google.gson.AbstractC26866i;
import com.google.gson.C26940j;
import com.google.gson.JsonIOException;
import com.google.gson.JsonParseException;
import com.google.gson.JsonSyntaxException;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;
import java.util.Objects;
import p052bx.C3031a;
import p052bx.C3033c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.google.gson.internal.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class C26933k {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.google.gson.internal.k$b */
    public static final class b extends Writer {

        /* renamed from: a */
        public final Appendable f101464a;

        /* renamed from: b */
        public final a f101465b = new a();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.google.gson.internal.k$b$a */
        public static class a implements CharSequence {

            /* renamed from: a */
            public char[] f101466a;

            /* renamed from: b */
            public String f101467b;

            public a() {
            }

            /* renamed from: a */
            public void m108242a(char[] cArr) {
                this.f101466a = cArr;
                this.f101467b = null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i11) {
                return this.f101466a[i11];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f101466a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i11, int i12) {
                return new String(this.f101466a, i11, i12 - i11);
            }

            @Override // java.lang.CharSequence
            public String toString() {
                if (this.f101467b == null) {
                    this.f101467b = new String(this.f101466a);
                }
                return this.f101467b;
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) throws IOException {
            this.f101465b.m108242a(cArr);
            this.f101464a.append(this.f101465b, i11, i12 + i11);
        }

        public b(Appendable appendable) {
            this.f101464a = appendable;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence) throws IOException {
            this.f101464a.append(charSequence);
            return this;
        }

        @Override // java.io.Writer
        public void write(int i11) throws IOException {
            this.f101464a.append((char) i11);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public Writer append(CharSequence charSequence, int i11, int i12) throws IOException {
            this.f101464a.append(charSequence, i11, i12);
            return this;
        }

        @Override // java.io.Writer
        public void write(String str, int i11, int i12) throws IOException {
            Objects.requireNonNull(str);
            this.f101464a.append(str, i11, i12 + i11);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    /* renamed from: b */
    public static void m108240b(AbstractC26866i abstractC26866i, C3033c c3033c) throws IOException {
        TypeAdapters.f101391V.mo18838i(c3033c, abstractC26866i);
    }

    /* renamed from: c */
    public static Writer m108241c(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new b(appendable);
    }

    public C26933k() {
        throw new UnsupportedOperationException();
    }

    /* renamed from: a */
    public static AbstractC26866i m108239a(C3031a c3031a) throws JsonParseException {
        boolean z11;
        try {
            try {
                c3031a.mo4741y0();
                z11 = false;
            } catch (EOFException e11) {
                e = e11;
                z11 = true;
            }
            try {
                return TypeAdapters.f101391V.mo18837e(c3031a);
            } catch (EOFException e12) {
                e = e12;
                if (z11) {
                    return C26940j.f101486a;
                }
                throw new JsonSyntaxException(e);
            }
        } catch (MalformedJsonException e13) {
            throw new JsonSyntaxException(e13);
        } catch (IOException e14) {
            throw new JsonIOException(e14);
        } catch (NumberFormatException e15) {
            throw new JsonSyntaxException(e15);
        }
    }
}
