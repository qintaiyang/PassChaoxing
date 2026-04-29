package retrofit2;

import java.io.EOFException;
import java.io.IOException;
import java.util.regex.Pattern;
import javax.annotation.Nullable;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.Request;
import okhttp3.RequestBody;
import okio.C38223l;
import okio.InterfaceC38226m;
import p774n2.C37850f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C39529c0 {

    /* renamed from: m */
    public static final String f143376m = " \"<>^`{}|\\?#";

    /* renamed from: a */
    public final String f143378a;

    /* renamed from: b */
    public final HttpUrl f143379b;

    /* renamed from: c */
    @Nullable
    public String f143380c;

    /* renamed from: d */
    @Nullable
    public HttpUrl.Builder f143381d;

    /* renamed from: e */
    public final Request.Builder f143382e = new Request.Builder();

    /* renamed from: f */
    public final Headers.Builder f143383f;

    /* renamed from: g */
    @Nullable
    public MediaType f143384g;

    /* renamed from: h */
    public final boolean f143385h;

    /* renamed from: i */
    @Nullable
    public MultipartBody.Builder f143386i;

    /* renamed from: j */
    @Nullable
    public FormBody.Builder f143387j;

    /* renamed from: k */
    @Nullable
    public RequestBody f143388k;

    /* renamed from: l */
    public static final char[] f143375l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: n */
    public static final Pattern f143377n = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.c0$a */
    public static class a extends RequestBody {

        /* renamed from: a */
        public final RequestBody f143389a;

        /* renamed from: b */
        public final MediaType f143390b;

        @Override // okhttp3.RequestBody
        public long contentLength() throws IOException {
            return this.f143389a.contentLength();
        }

        @Override // okhttp3.RequestBody
        public MediaType contentType() {
            return this.f143390b;
        }

        @Override // okhttp3.RequestBody
        public void writeTo(InterfaceC38226m interfaceC38226m) throws IOException {
            this.f143389a.writeTo(interfaceC38226m);
        }

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f143389a = requestBody;
            this.f143390b = mediaType;
        }
    }

    /* renamed from: j */
    public static void m160380j(C38223l c38223l, String str, int i11, int i12, boolean z11) throws EOFException {
        C38223l c38223l2 = null;
        while (i11 < i12) {
            int iCodePointAt = str.codePointAt(i11);
            if (!z11 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || f143376m.indexOf(iCodePointAt) != -1 || (!z11 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (c38223l2 == null) {
                        c38223l2 = new C38223l();
                    }
                    c38223l2.mo157236Q(iCodePointAt);
                    while (!c38223l2.mo157153d0()) {
                        byte b11 = c38223l2.readByte();
                        c38223l.writeByte(37);
                        char[] cArr = f143375l;
                        c38223l.writeByte(cArr[((b11 & 255) >> 4) & 15]);
                        c38223l.writeByte(cArr[b11 & 15]);
                    }
                } else {
                    c38223l.mo157236Q(iCodePointAt);
                }
            }
            i11 += Character.charCount(iCodePointAt);
        }
    }

    /* renamed from: a */
    public void m160381a(String str, String str2, boolean z11) {
        if (z11) {
            this.f143387j.addEncoded(str, str2);
        } else {
            this.f143387j.add(str, str2);
        }
    }

    /* renamed from: b */
    public void m160382b(String str, String str2, boolean z11) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z11) {
                this.f143383f.addUnsafeNonAscii(str, str2);
                return;
            } else {
                this.f143383f.add(str, str2);
                return;
            }
        }
        try {
            this.f143384g = MediaType.get(str2);
        } catch (IllegalArgumentException e11) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e11);
        }
    }

    /* renamed from: c */
    public void m160383c(Headers headers) {
        this.f143383f.addAll(headers);
    }

    /* renamed from: d */
    public void m160384d(Headers headers, RequestBody requestBody) {
        this.f143386i.addPart(headers, requestBody);
    }

    /* renamed from: e */
    public void m160385e(MultipartBody.Part part) {
        this.f143386i.addPart(part);
    }

    /* renamed from: f */
    public void m160386f(String str, String str2, boolean z11) throws EOFException {
        if (this.f143380c == null) {
            throw new AssertionError();
        }
        String strM160379i = m160379i(str2, z11);
        String strReplace = this.f143380c.replace("{" + str + C37850f.f139769d, strM160379i);
        if (!f143377n.matcher(strReplace).matches()) {
            this.f143380c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    /* renamed from: g */
    public void m160387g(String str, @Nullable String str2, boolean z11) {
        String str3 = this.f143380c;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.f143379b.newBuilder(str3);
            this.f143381d = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f143379b + ", Relative: " + this.f143380c);
            }
            this.f143380c = null;
        }
        if (z11) {
            this.f143381d.addEncodedQueryParameter(str, str2);
        } else {
            this.f143381d.addQueryParameter(str, str2);
        }
    }

    /* renamed from: h */
    public <T> void m160388h(Class<T> cls, @Nullable T t11) {
        this.f143382e.tag(cls, t11);
    }

    /* renamed from: k */
    public Request.Builder m160389k() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.f143381d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.f143379b.resolve(this.f143380c);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f143379b + ", Relative: " + this.f143380c);
            }
        }
        RequestBody aVar = this.f143388k;
        if (aVar == null) {
            FormBody.Builder builder2 = this.f143387j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f143386i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (this.f143385h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f143384g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f143383f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f143382e.url(httpUrlResolve).headers(this.f143383f.build()).method(this.f143378a, aVar);
    }

    /* renamed from: l */
    public void m160390l(RequestBody requestBody) {
        this.f143388k = requestBody;
    }

    public C39529c0(String str, HttpUrl httpUrl, @Nullable String str2, @Nullable Headers headers, @Nullable MediaType mediaType, boolean z11, boolean z12, boolean z13) {
        this.f143378a = str;
        this.f143379b = httpUrl;
        this.f143380c = str2;
        this.f143384g = mediaType;
        this.f143385h = z11;
        if (headers != null) {
            this.f143383f = headers.newBuilder();
        } else {
            this.f143383f = new Headers.Builder();
        }
        if (z12) {
            this.f143387j = new FormBody.Builder();
        } else if (z13) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f143386i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    /* renamed from: i */
    public static String m160379i(String str, boolean z11) throws EOFException {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && f143376m.indexOf(iCodePointAt) == -1 && (z11 || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                C38223l c38223l = new C38223l();
                c38223l.mo157244o(str, 0, iCharCount);
                m160380j(c38223l, str, iCharCount, length, z11);
                return c38223l.mo157140K();
            }
        }
        return str;
    }

    /* renamed from: m */
    public void m160391m(Object obj) {
        this.f143380c = obj.toString();
    }
}
