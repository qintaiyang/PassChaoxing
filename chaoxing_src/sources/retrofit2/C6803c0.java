package retrofit2;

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
import p284n2.C6273f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: retrofit2.c0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public final class C6803c0 {

    /* renamed from: m */
    public static final String f20390m = " \"<>^`{}|\\?#";

    /* renamed from: a */
    public final String f20392a;

    /* renamed from: b */
    public final HttpUrl f20393b;

    /* renamed from: c */
    @Nullable
    public String f20394c;

    /* renamed from: d */
    @Nullable
    public HttpUrl.Builder f20395d;

    /* renamed from: e */
    public final Request.Builder f20396e = new Request.Builder();

    /* renamed from: f */
    public final Headers.Builder f20397f;

    /* renamed from: g */
    @Nullable
    public MediaType f20398g;

    /* renamed from: h */
    public final boolean f20399h;

    /* renamed from: i */
    @Nullable
    public MultipartBody.Builder f20400i;

    /* renamed from: j */
    @Nullable
    public FormBody.Builder f20401j;

    /* renamed from: k */
    @Nullable
    public RequestBody f20402k;

    /* renamed from: l */
    public static final char[] f20389l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* renamed from: n */
    public static final Pattern f20391n = Pattern.compile("(.*/)?(\\.|%2e|%2E){1,2}(/.*)?");

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: retrofit2.c0$a */
    public static class a extends RequestBody {

        /* renamed from: a */
        public final RequestBody f20403a;

        /* renamed from: b */
        public final MediaType f20404b;

        public long contentLength() throws IOException {
            return this.f20403a.contentLength();
        }

        public MediaType contentType() {
            return this.f20404b;
        }

        public void writeTo(okio.m mVar) throws IOException {
            this.f20403a.writeTo(mVar);
        }

        public a(RequestBody requestBody, MediaType mediaType) {
            this.f20403a = requestBody;
            this.f20404b = mediaType;
        }
    }

    /* renamed from: j */
    public static void m22249j(okio.l lVar, String str, int i9, int i10, boolean z9) {
        okio.l lVar2 = null;
        while (i9 < i10) {
            int iCodePointAt = str.codePointAt(i9);
            if (!z9 || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                if (iCodePointAt < 32 || iCodePointAt >= 127 || f20390m.indexOf(iCodePointAt) != -1 || (!z9 && (iCodePointAt == 47 || iCodePointAt == 37))) {
                    if (lVar2 == null) {
                        lVar2 = new okio.l();
                    }
                    lVar2.j1(iCodePointAt);
                    while (!lVar2.d0()) {
                        byte b2 = lVar2.readByte();
                        lVar.T0(37);
                        char[] cArr = f20389l;
                        lVar.T0(cArr[((b2 & 255) >> 4) & 15]);
                        lVar.T0(cArr[b2 & 15]);
                    }
                } else {
                    lVar.j1(iCodePointAt);
                }
            }
            i9 += Character.charCount(iCodePointAt);
        }
    }

    /* renamed from: a */
    public void m22250a(String str, String str2, boolean z9) {
        if (z9) {
            this.f20401j.addEncoded(str, str2);
        } else {
            this.f20401j.add(str, str2);
        }
    }

    /* renamed from: b */
    public void m22251b(String str, String str2, boolean z9) {
        if (!"Content-Type".equalsIgnoreCase(str)) {
            if (z9) {
                this.f20397f.addUnsafeNonAscii(str, str2);
                return;
            } else {
                this.f20397f.add(str, str2);
                return;
            }
        }
        try {
            this.f20398g = MediaType.get(str2);
        } catch (IllegalArgumentException e10) {
            throw new IllegalArgumentException("Malformed content type: " + str2, e10);
        }
    }

    /* renamed from: c */
    public void m22252c(Headers headers) {
        this.f20397f.addAll(headers);
    }

    /* renamed from: d */
    public void m22253d(Headers headers, RequestBody requestBody) {
        this.f20400i.addPart(headers, requestBody);
    }

    /* renamed from: e */
    public void m22254e(MultipartBody.Part part) {
        this.f20400i.addPart(part);
    }

    /* renamed from: f */
    public void m22255f(String str, String str2, boolean z9) {
        if (this.f20394c == null) {
            throw new AssertionError();
        }
        String strM22248i = m22248i(str2, z9);
        String strReplace = this.f20394c.replace("{" + str + C6273f.f19310d, strM22248i);
        if (!f20391n.matcher(strReplace).matches()) {
            this.f20394c = strReplace;
            return;
        }
        throw new IllegalArgumentException("@Path parameters shouldn't perform path traversal ('.' or '..'): " + str2);
    }

    /* renamed from: g */
    public void m22256g(String str, @Nullable String str2, boolean z9) {
        String str3 = this.f20394c;
        if (str3 != null) {
            HttpUrl.Builder builderNewBuilder = this.f20393b.newBuilder(str3);
            this.f20395d = builderNewBuilder;
            if (builderNewBuilder == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f20393b + ", Relative: " + this.f20394c);
            }
            this.f20394c = null;
        }
        if (z9) {
            this.f20395d.addEncodedQueryParameter(str, str2);
        } else {
            this.f20395d.addQueryParameter(str, str2);
        }
    }

    /* renamed from: h */
    public <T> void m22257h(Class<T> cls, @Nullable T t9) {
        this.f20396e.tag(cls, t9);
    }

    /* renamed from: k */
    public Request.Builder m22258k() {
        HttpUrl httpUrlResolve;
        HttpUrl.Builder builder = this.f20395d;
        if (builder != null) {
            httpUrlResolve = builder.build();
        } else {
            httpUrlResolve = this.f20393b.resolve(this.f20394c);
            if (httpUrlResolve == null) {
                throw new IllegalArgumentException("Malformed URL. Base: " + this.f20393b + ", Relative: " + this.f20394c);
            }
        }
        FormBody aVar = this.f20402k;
        if (aVar == null) {
            FormBody.Builder builder2 = this.f20401j;
            if (builder2 != null) {
                aVar = builder2.build();
            } else {
                MultipartBody.Builder builder3 = this.f20400i;
                if (builder3 != null) {
                    aVar = builder3.build();
                } else if (this.f20399h) {
                    aVar = RequestBody.create((MediaType) null, new byte[0]);
                }
            }
        }
        MediaType mediaType = this.f20398g;
        if (mediaType != null) {
            if (aVar != null) {
                aVar = new a(aVar, mediaType);
            } else {
                this.f20397f.add("Content-Type", mediaType.toString());
            }
        }
        return this.f20396e.url(httpUrlResolve).headers(this.f20397f.build()).method(this.f20392a, aVar);
    }

    /* renamed from: l */
    public void m22259l(RequestBody requestBody) {
        this.f20402k = requestBody;
    }

    public C6803c0(String str, HttpUrl httpUrl, @Nullable String str2, @Nullable Headers headers, @Nullable MediaType mediaType, boolean z9, boolean z10, boolean z11) {
        this.f20392a = str;
        this.f20393b = httpUrl;
        this.f20394c = str2;
        this.f20398g = mediaType;
        this.f20399h = z9;
        if (headers != null) {
            this.f20397f = headers.newBuilder();
        } else {
            this.f20397f = new Headers.Builder();
        }
        if (z10) {
            this.f20401j = new FormBody.Builder();
        } else if (z11) {
            MultipartBody.Builder builder = new MultipartBody.Builder();
            this.f20400i = builder;
            builder.setType(MultipartBody.FORM);
        }
    }

    /* renamed from: i */
    public static String m22248i(String str, boolean z9) {
        int length = str.length();
        int iCharCount = 0;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt >= 32 && iCodePointAt < 127 && f20390m.indexOf(iCodePointAt) == -1 && (z9 || (iCodePointAt != 47 && iCodePointAt != 37))) {
                iCharCount += Character.charCount(iCodePointAt);
            } else {
                okio.l lVar = new okio.l();
                lVar.i1(str, 0, iCharCount);
                m22249j(lVar, str, iCharCount, length, z9);
                return lVar.K();
            }
        }
        return str;
    }

    /* renamed from: m */
    public void m22260m(Object obj) {
        this.f20394c = obj.toString();
    }
}
