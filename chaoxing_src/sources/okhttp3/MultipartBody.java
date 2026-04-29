package okhttp3;

import com.landicorp.android.band.openmobileapi.util.ISO7816;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.text.C36700v0;
import okhttp3.Headers;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import okhttp3.internal.Util;
import okio.ByteString;
import okio.C38223l;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38922g;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class MultipartBody extends RequestBody {

    @InterfaceC38922g
    @NotNull
    public static final MediaType ALTERNATIVE;

    @NotNull
    private static final byte[] COLONSPACE;

    @NotNull
    private static final byte[] CRLF;

    @NotNull
    public static final Companion Companion = new Companion(null);

    @NotNull
    private static final byte[] DASHDASH;

    @InterfaceC38922g
    @NotNull
    public static final MediaType DIGEST;

    @InterfaceC38922g
    @NotNull
    public static final MediaType FORM;

    @InterfaceC38922g
    @NotNull
    public static final MediaType MIXED;

    @InterfaceC38922g
    @NotNull
    public static final MediaType PARALLEL;

    @NotNull
    private final ByteString boundaryByteString;
    private long contentLength;

    @NotNull
    private final MediaType contentType;

    @NotNull
    private final List<Part> parts;

    @NotNull
    private final MediaType type;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Builder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
    public static final class Builder {

        @NotNull
        private final ByteString boundary;

        @NotNull
        private final List<Part> parts;

        @NotNull
        private MediaType type;

        /* JADX WARN: Multi-variable type inference failed */
        @InterfaceC38926k
        public Builder() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String name, @NotNull String value) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(value, "value");
            addPart(Part.Companion.createFormData(name, value));
            return this;
        }

        @NotNull
        public final Builder addPart(@NotNull RequestBody body) {
            C35645f0.m144276p(body, "body");
            addPart(Part.Companion.create(body));
            return this;
        }

        @InterfaceC38926k
        public Builder(@NotNull String boundary) {
            C35645f0.m144276p(boundary, "boundary");
            this.boundary = ByteString.Companion.m157183l(boundary);
            this.type = MultipartBody.MIXED;
            this.parts = new ArrayList();
        }

        @NotNull
        public final Builder addFormDataPart(@NotNull String name, @Nullable String str, @NotNull RequestBody body) {
            C35645f0.m144276p(name, "name");
            C35645f0.m144276p(body, "body");
            addPart(Part.Companion.createFormData(name, str, body));
            return this;
        }

        @NotNull
        public final Builder addPart(@Nullable Headers headers, @NotNull RequestBody body) {
            C35645f0.m144276p(body, "body");
            addPart(Part.Companion.create(headers, body));
            return this;
        }

        @NotNull
        public final MultipartBody build() {
            if (this.parts.isEmpty()) {
                throw new IllegalStateException("Multipart body must have at least one part.");
            }
            return new MultipartBody(this.boundary, this.type, Util.toImmutableList(this.parts));
        }

        @NotNull
        public final Builder setType(@NotNull MediaType type) {
            C35645f0.m144276p(type, "type");
            if (C35645f0.m144267g(type.type(), "multipart")) {
                this.type = type;
                return this;
            }
            throw new IllegalArgumentException(("multipart != " + type).toString());
        }

        @NotNull
        public final Builder addPart(@NotNull Part part) {
            C35645f0.m144276p(part, "part");
            this.parts.add(part);
            return this;
        }

        /* JADX WARN: Illegal instructions before constructor call */
        public /* synthetic */ Builder(String str, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            if ((i11 & 1) != 0) {
                str = UUID.randomUUID().toString();
                C35645f0.m144275o(str, "randomUUID().toString()");
            }
            this(str);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final void appendQuotedString$okhttp(@NotNull StringBuilder sb2, @NotNull String key) {
            C35645f0.m144276p(sb2, "<this>");
            C35645f0.m144276p(key, "key");
            sb2.append(C36700v0.f136558b);
            int length = key.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = key.charAt(i11);
                if (cCharAt == '\n') {
                    sb2.append("%0A");
                } else if (cCharAt == '\r') {
                    sb2.append("%0D");
                } else if (cCharAt == '\"') {
                    sb2.append("%22");
                } else {
                    sb2.append(cCharAt);
                }
            }
            sb2.append(C36700v0.f136558b);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Part {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private final RequestBody body;

        @Nullable
        private final Headers headers;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @InterfaceC35673t0({"SMAP\nMultipartBody.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultipartBody.kt\nokhttp3/MultipartBody$Part$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,345:1\n1#2:346\n*E\n"})
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            @InterfaceC38930o
            @NotNull
            public final Part create(@NotNull RequestBody body) {
                C35645f0.m144276p(body, "body");
                return create(null, body);
            }

            @InterfaceC38930o
            @NotNull
            public final Part createFormData(@NotNull String name, @NotNull String value) {
                C35645f0.m144276p(name, "name");
                C35645f0.m144276p(value, "value");
                return createFormData(name, null, RequestBody.Companion.create$default(RequestBody.Companion, value, (MediaType) null, 1, (Object) null));
            }

            private Companion() {
            }

            @InterfaceC38930o
            @NotNull
            public final Part create(@Nullable Headers headers, @NotNull RequestBody body) {
                C35645f0.m144276p(body, "body");
                DefaultConstructorMarker defaultConstructorMarker = null;
                if ((headers != null ? headers.get("Content-Type") : null) != null) {
                    throw new IllegalArgumentException("Unexpected header: Content-Type");
                }
                if ((headers != null ? headers.get("Content-Length") : null) == null) {
                    return new Part(headers, body, defaultConstructorMarker);
                }
                throw new IllegalArgumentException("Unexpected header: Content-Length");
            }

            @InterfaceC38930o
            @NotNull
            public final Part createFormData(@NotNull String name, @Nullable String str, @NotNull RequestBody body) {
                C35645f0.m144276p(name, "name");
                C35645f0.m144276p(body, "body");
                StringBuilder sb2 = new StringBuilder();
                sb2.append("form-data; name=");
                Companion companion = MultipartBody.Companion;
                companion.appendQuotedString$okhttp(sb2, name);
                if (str != null) {
                    sb2.append("; filename=");
                    companion.appendQuotedString$okhttp(sb2, str);
                }
                String string = sb2.toString();
                C35645f0.m144275o(string, "StringBuilder().apply(builderAction).toString()");
                return create(new Headers.Builder().addUnsafeNonAscii("Content-Disposition", string).build(), body);
            }
        }

        public /* synthetic */ Part(Headers headers, RequestBody requestBody, DefaultConstructorMarker defaultConstructorMarker) {
            this(headers, requestBody);
        }

        @InterfaceC38930o
        @NotNull
        public static final Part create(@Nullable Headers headers, @NotNull RequestBody requestBody) {
            return Companion.create(headers, requestBody);
        }

        @InterfaceC38930o
        @NotNull
        public static final Part createFormData(@NotNull String str, @NotNull String str2) {
            return Companion.createFormData(str, str2);
        }

        private Part(Headers headers, RequestBody requestBody) {
            this.headers = headers;
            this.body = requestBody;
        }

        @InterfaceC38930o
        @NotNull
        public static final Part create(@NotNull RequestBody requestBody) {
            return Companion.create(requestBody);
        }

        @InterfaceC38930o
        @NotNull
        public static final Part createFormData(@NotNull String str, @Nullable String str2, @NotNull RequestBody requestBody) {
            return Companion.createFormData(str, str2, requestBody);
        }

        @InterfaceC38925j(name = "-deprecated_body")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "body", imports = {}))
        @NotNull
        /* renamed from: -deprecated_body, reason: not valid java name */
        public final RequestBody m170606deprecated_body() {
            return this.body;
        }

        @InterfaceC38925j(name = "-deprecated_headers")
        @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "headers", imports = {}))
        @Nullable
        /* renamed from: -deprecated_headers, reason: not valid java name */
        public final Headers m170607deprecated_headers() {
            return this.headers;
        }

        @InterfaceC38925j(name = "body")
        @NotNull
        public final RequestBody body() {
            return this.body;
        }

        @InterfaceC38925j(name = "headers")
        @Nullable
        public final Headers headers() {
            return this.headers;
        }
    }

    static {
        MediaType.Companion companion = MediaType.Companion;
        MIXED = companion.get("multipart/mixed");
        ALTERNATIVE = companion.get("multipart/alternative");
        DIGEST = companion.get("multipart/digest");
        PARALLEL = companion.get("multipart/parallel");
        FORM = companion.get("multipart/form-data");
        COLONSPACE = new byte[]{58, ISO7816.INS_VERIFY_20};
        CRLF = new byte[]{13, 10};
        DASHDASH = new byte[]{45, 45};
    }

    public MultipartBody(@NotNull ByteString boundaryByteString, @NotNull MediaType type, @NotNull List<Part> parts) {
        C35645f0.m144276p(boundaryByteString, "boundaryByteString");
        C35645f0.m144276p(type, "type");
        C35645f0.m144276p(parts, "parts");
        this.boundaryByteString = boundaryByteString;
        this.type = type;
        this.parts = parts;
        this.contentType = MediaType.Companion.get(type + "; boundary=" + boundary());
        this.contentLength = -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final long writeOrCountBytes(InterfaceC38226m interfaceC38226m, boolean z11) throws IOException {
        C38223l c38223l;
        if (z11) {
            interfaceC38226m = new C38223l();
            c38223l = interfaceC38226m;
        } else {
            c38223l = 0;
        }
        int size = this.parts.size();
        long j11 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            Part part = this.parts.get(i11);
            Headers headers = part.headers();
            RequestBody requestBodyBody = part.body();
            C35645f0.m144273m(interfaceC38226m);
            interfaceC38226m.write(DASHDASH);
            interfaceC38226m.mo157234M(this.boundaryByteString);
            interfaceC38226m.write(CRLF);
            if (headers != null) {
                int size2 = headers.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    interfaceC38226m.mo157238V(headers.name(i12)).write(COLONSPACE).mo157238V(headers.value(i12)).write(CRLF);
                }
            }
            MediaType mediaTypeContentType = requestBodyBody.contentType();
            if (mediaTypeContentType != null) {
                interfaceC38226m.mo157238V("Content-Type: ").mo157238V(mediaTypeContentType.toString()).write(CRLF);
            }
            long jContentLength = requestBodyBody.contentLength();
            if (jContentLength != -1) {
                interfaceC38226m.mo157238V("Content-Length: ").mo157246w(jContentLength).write(CRLF);
            } else if (z11) {
                C35645f0.m144273m(c38223l);
                c38223l.clear();
                return -1L;
            }
            byte[] bArr = CRLF;
            interfaceC38226m.write(bArr);
            if (z11) {
                j11 += jContentLength;
            } else {
                requestBodyBody.writeTo(interfaceC38226m);
            }
            interfaceC38226m.write(bArr);
        }
        C35645f0.m144273m(interfaceC38226m);
        byte[] bArr2 = DASHDASH;
        interfaceC38226m.write(bArr2);
        interfaceC38226m.mo157234M(this.boundaryByteString);
        interfaceC38226m.write(bArr2);
        interfaceC38226m.write(CRLF);
        if (!z11) {
            return j11;
        }
        C35645f0.m144273m(c38223l);
        long size3 = j11 + c38223l.size();
        c38223l.clear();
        return size3;
    }

    @InterfaceC38925j(name = "-deprecated_parts")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "parts", imports = {}))
    @NotNull
    /* renamed from: -deprecated_parts, reason: not valid java name */
    public final List<Part> m170603deprecated_parts() {
        return this.parts;
    }

    @InterfaceC38925j(name = "-deprecated_type")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "type", imports = {}))
    @NotNull
    /* renamed from: -deprecated_type, reason: not valid java name */
    public final MediaType m170605deprecated_type() {
        return this.type;
    }

    @InterfaceC38925j(name = "boundary")
    @NotNull
    public final String boundary() {
        return this.boundaryByteString.utf8();
    }

    @Override // okhttp3.RequestBody
    public long contentLength() throws IOException {
        long j11 = this.contentLength;
        if (j11 != -1) {
            return j11;
        }
        long jWriteOrCountBytes = writeOrCountBytes(null, true);
        this.contentLength = jWriteOrCountBytes;
        return jWriteOrCountBytes;
    }

    @Override // okhttp3.RequestBody
    @NotNull
    public MediaType contentType() {
        return this.contentType;
    }

    @NotNull
    public final Part part(int i11) {
        return this.parts.get(i11);
    }

    @InterfaceC38925j(name = "parts")
    @NotNull
    public final List<Part> parts() {
        return this.parts;
    }

    @InterfaceC38925j(name = "size")
    public final int size() {
        return this.parts.size();
    }

    @InterfaceC38925j(name = "type")
    @NotNull
    public final MediaType type() {
        return this.type;
    }

    @Override // okhttp3.RequestBody
    public void writeTo(@NotNull InterfaceC38226m sink) throws IOException {
        C35645f0.m144276p(sink, "sink");
        writeOrCountBytes(sink, false);
    }

    @InterfaceC38925j(name = "-deprecated_boundary")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "boundary", imports = {}))
    @NotNull
    /* renamed from: -deprecated_boundary, reason: not valid java name */
    public final String m170602deprecated_boundary() {
        return boundary();
    }

    @InterfaceC38925j(name = "-deprecated_size")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "size", imports = {}))
    /* renamed from: -deprecated_size, reason: not valid java name */
    public final int m170604deprecated_size() {
        return size();
    }
}
