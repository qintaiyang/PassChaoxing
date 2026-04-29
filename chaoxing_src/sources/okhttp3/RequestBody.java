package okhttp3;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.p721io.C35493b;
import kotlin.text.C36665e;
import okhttp3.internal.Util;
import okio.ByteString;
import okio.C38239s0;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38926k;
import p50.InterfaceC38930o;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class RequestBody {

    @NotNull
    public static final Companion Companion = new Companion(null);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, String str, MediaType mediaType, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(str, mediaType);
        }

        @InterfaceC38926k
        @NotNull
        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @InterfaceC38930o
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] content) {
            C35645f0.m144276p(content, "content");
            return create$default(this, mediaType, content, 0, 0, 12, (Object) null);
        }

        private Companion() {
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, ByteString byteString, MediaType mediaType, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(byteString, mediaType);
        }

        @InterfaceC38926k
        @NotNull
        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @InterfaceC38930o
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] content, int i11) {
            C35645f0.m144276p(content, "content");
            return create$default(this, mediaType, content, i11, 0, 8, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, byte[] bArr, MediaType mediaType, int i11, int i12, int i13, Object obj) {
            if ((i13 & 1) != 0) {
                mediaType = null;
            }
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = bArr.length;
            }
            return companion.create(bArr, mediaType, i11, i12);
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        public final RequestBody create(@NotNull byte[] bArr) {
            C35645f0.m144276p(bArr, "<this>");
            return create$default(this, bArr, (MediaType) null, 0, 0, 7, (Object) null);
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        public final RequestBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
            C35645f0.m144276p(bArr, "<this>");
            return create$default(this, bArr, mediaType, 0, 0, 6, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, File file, MediaType mediaType, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                mediaType = null;
            }
            return companion.create(file, mediaType);
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        public final RequestBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType, int i11) {
            C35645f0.m144276p(bArr, "<this>");
            return create$default(this, bArr, mediaType, i11, 0, 4, (Object) null);
        }

        public static /* synthetic */ RequestBody create$default(Companion companion, MediaType mediaType, byte[] bArr, int i11, int i12, int i13, Object obj) {
            if ((i13 & 4) != 0) {
                i11 = 0;
            }
            if ((i13 & 8) != 0) {
                i12 = bArr.length;
            }
            return companion.create(mediaType, bArr, i11, i12);
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@NotNull String str, @Nullable MediaType mediaType) {
            C35645f0.m144276p(str, "<this>");
            Charset charset = C36665e.f136435b;
            if (mediaType != null) {
                Charset charsetCharset$default = MediaType.charset$default(mediaType, null, 1, null);
                if (charsetCharset$default == null) {
                    mediaType = MediaType.Companion.parse(mediaType + "; charset=utf-8");
                } else {
                    charset = charsetCharset$default;
                }
            }
            byte[] bytes = str.getBytes(charset);
            C35645f0.m144275o(bytes, "this as java.lang.String).getBytes(charset)");
            return create(bytes, mediaType, 0, bytes.length);
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@NotNull final ByteString byteString, @Nullable final MediaType mediaType) {
            C35645f0.m144276p(byteString, "<this>");
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return byteString.size();
                }

                @Override // okhttp3.RequestBody
                @Nullable
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@NotNull InterfaceC38226m sink) throws IOException {
                    C35645f0.m144276p(sink, "sink");
                    sink.mo157234M(byteString);
                }
            };
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38926k
        @NotNull
        @InterfaceC38930o
        public final RequestBody create(@NotNull final byte[] bArr, @Nullable final MediaType mediaType, final int i11, final int i12) {
            C35645f0.m144276p(bArr, "<this>");
            Util.checkOffsetAndCount(bArr.length, i11, i12);
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$toRequestBody$2
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return i12;
                }

                @Override // okhttp3.RequestBody
                @Nullable
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@NotNull InterfaceC38226m sink) throws IOException {
                    C35645f0.m144276p(sink, "sink");
                    sink.write(bArr, i11, i12);
                }
            };
        }

        @InterfaceC38925j(name = "create")
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@NotNull final File file, @Nullable final MediaType mediaType) {
            C35645f0.m144276p(file, "<this>");
            return new RequestBody() { // from class: okhttp3.RequestBody$Companion$asRequestBody$1
                @Override // okhttp3.RequestBody
                public long contentLength() {
                    return file.length();
                }

                @Override // okhttp3.RequestBody
                @Nullable
                public MediaType contentType() {
                    return mediaType;
                }

                @Override // okhttp3.RequestBody
                public void writeTo(@NotNull InterfaceC38226m sink) throws FileNotFoundException {
                    C35645f0.m144276p(sink, "sink");
                    InterfaceC38198g1 interfaceC38198g1M157785t = C38239s0.m157785t(file);
                    try {
                        sink.mo157239X(interfaceC38198g1M157785t);
                        C35493b.m143717a(interfaceC38198g1M157785t, null);
                    } finally {
                    }
                }
            };
        }

        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull String content) {
            C35645f0.m144276p(content, "content");
            return create(content, mediaType);
        }

        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull ByteString content) {
            C35645f0.m144276p(content, "content");
            return create(content, mediaType);
        }

        @InterfaceC38926k
        @NotNull
        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
        @InterfaceC38930o
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] content, int i11, int i12) {
            C35645f0.m144276p(content, "content");
            return create(content, mediaType, i11, i12);
        }

        @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
        @InterfaceC38930o
        @NotNull
        public final RequestBody create(@Nullable MediaType mediaType, @NotNull File file) {
            C35645f0.m144276p(file, "file");
            return create(file, mediaType);
        }
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@NotNull File file, @Nullable MediaType mediaType) {
        return Companion.create(file, mediaType);
    }

    @Nullable
    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(@NotNull InterfaceC38226m interfaceC38226m) throws IOException;

    @InterfaceC38925j(name = "create")
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@NotNull String str, @Nullable MediaType mediaType) {
        return Companion.create(str, mediaType);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'file' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "file.asRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.asRequestBody"}))
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull File file) {
        return Companion.create(mediaType, file);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull String str) {
        return Companion.create(mediaType, str);
    }

    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull ByteString byteString) {
        return Companion.create(mediaType, byteString);
    }

    @InterfaceC38926k
    @NotNull
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @InterfaceC38930o
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr) {
        return Companion.create(mediaType, bArr);
    }

    @InterfaceC38926k
    @NotNull
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @InterfaceC38930o
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr, int i11) {
        return Companion.create(mediaType, bArr, i11);
    }

    @InterfaceC38926k
    @NotNull
    @InterfaceC35700o(level = DeprecationLevel.WARNING, message = "Moved to extension function. Put the 'content' argument first to fix Java", replaceWith = @InterfaceC36765z0(expression = "content.toRequestBody(contentType, offset, byteCount)", imports = {"okhttp3.RequestBody.Companion.toRequestBody"}))
    @InterfaceC38930o
    public static final RequestBody create(@Nullable MediaType mediaType, @NotNull byte[] bArr, int i11, int i12) {
        return Companion.create(mediaType, bArr, i11, i12);
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38930o
    @NotNull
    public static final RequestBody create(@NotNull ByteString byteString, @Nullable MediaType mediaType) {
        return Companion.create(byteString, mediaType);
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    public static final RequestBody create(@NotNull byte[] bArr) {
        return Companion.create(bArr);
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    public static final RequestBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType) {
        return Companion.create(bArr, mediaType);
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    public static final RequestBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType, int i11) {
        return Companion.create(bArr, mediaType, i11);
    }

    @InterfaceC38925j(name = "create")
    @InterfaceC38926k
    @NotNull
    @InterfaceC38930o
    public static final RequestBody create(@NotNull byte[] bArr, @Nullable MediaType mediaType, int i11, int i12) {
        return Companion.create(bArr, mediaType, i11, i12);
    }
}
