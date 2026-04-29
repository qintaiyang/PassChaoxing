package com.networkbench.com.google.gson.internal;

import com.networkbench.com.google.gson.JsonElement;
import com.networkbench.com.google.gson.JsonIOException;
import com.networkbench.com.google.gson.JsonNull;
import com.networkbench.com.google.gson.JsonParseException;
import com.networkbench.com.google.gson.JsonSyntaxException;
import com.networkbench.com.google.gson.internal.p433a.C29800m;
import com.networkbench.com.google.gson.stream.JsonReader;
import com.networkbench.com.google.gson.stream.JsonWriter;
import com.networkbench.com.google.gson.stream.MalformedJsonException;
import java.io.EOFException;
import java.io.IOException;
import java.io.Writer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class Streams {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.networkbench.com.google.gson.internal.Streams$a */
    public static final class C29783a extends Writer {

        /* renamed from: a */
        private final Appendable f112683a;

        /* renamed from: b */
        private final a f112684b;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.networkbench.com.google.gson.internal.Streams$a$a */
        public static class a implements CharSequence {

            /* renamed from: a */
            char[] f112685a;

            @Override // java.lang.CharSequence
            public char charAt(int i11) {
                return this.f112685a[i11];
            }

            @Override // java.lang.CharSequence
            public int length() {
                return this.f112685a.length;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i11, int i12) {
                return new String(this.f112685a, i11, i12 - i11);
            }
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i11, int i12) throws IOException {
            a aVar = this.f112684b;
            aVar.f112685a = cArr;
            this.f112683a.append(aVar, i11, i12 + i11);
        }

        private C29783a(Appendable appendable) {
            this.f112684b = new a();
            this.f112683a = appendable;
        }

        @Override // java.io.Writer
        public void write(int i11) throws IOException {
            this.f112683a.append((char) i11);
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() {
        }
    }

    public static void write(JsonElement jsonElement, JsonWriter jsonWriter) throws IOException {
        C29800m.f112755P.write(jsonWriter, jsonElement);
    }

    public static Writer writerForAppendable(Appendable appendable) {
        return appendable instanceof Writer ? (Writer) appendable : new C29783a(appendable);
    }

    public static JsonElement parse(JsonReader jsonReader) throws JsonParseException {
        boolean z11;
        try {
            try {
                jsonReader.peek();
                z11 = false;
            } catch (EOFException e11) {
                e = e11;
                z11 = true;
            }
            try {
                return C29800m.f112755P.read(jsonReader);
            } catch (EOFException e12) {
                e = e12;
                if (z11) {
                    return JsonNull.INSTANCE;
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
