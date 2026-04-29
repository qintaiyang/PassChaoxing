package okhttp3;

import androidx.activity.C0264s;
import com.huawei.hms.feature.dynamic.p308f.C27341e;
import java.io.Closeable;
import java.io.File;
import java.io.Flushable;
import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeSet;
import kotlin.C35487h2;
import kotlin.DeprecationLevel;
import kotlin.InterfaceC35700o;
import kotlin.InterfaceC36765z0;
import kotlin.collections.C35381h0;
import kotlin.collections.C35424v1;
import kotlin.jvm.internal.C35645f0;
import kotlin.jvm.internal.C35677v0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC35673t0;
import kotlin.p721io.C35493b;
import kotlin.text.C36670g0;
import kotlin.text.C36680l0;
import kotlin.text.C36700v0;
import okhttp3.Headers;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.Util;
import okhttp3.internal.cache.CacheRequest;
import okhttp3.internal.cache.CacheStrategy;
import okhttp3.internal.cache.DiskLruCache;
import okhttp3.internal.concurrent.TaskRunner;
import okhttp3.internal.http.HttpMethod;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p818io.FileSystem;
import okhttp3.internal.platform.Platform;
import okio.AbstractC38242u;
import okio.AbstractC38244v;
import okio.BufferedSource;
import okio.ByteString;
import okio.C38223l;
import okio.C38239s0;
import okio.InterfaceC38192e1;
import okio.InterfaceC38198g1;
import okio.InterfaceC38226m;
import org.apache.http.HttpHeaders;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p50.InterfaceC38925j;
import p50.InterfaceC38930o;
import r50.InterfaceC39455d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class Cache implements Closeable, Flushable {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private static final int ENTRY_BODY = 1;
    private static final int ENTRY_COUNT = 2;
    private static final int ENTRY_METADATA = 0;
    private static final int VERSION = 201105;

    @NotNull
    private final DiskLruCache cache;
    private int hitCount;
    private int networkCount;
    private int requestCount;
    private int writeAbortCount;
    private int writeSuccessCount;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class CacheResponseBody extends ResponseBody {

        @NotNull
        private final BufferedSource bodySource;

        @Nullable
        private final String contentLength;

        @Nullable
        private final String contentType;

        @NotNull
        private final DiskLruCache.Snapshot snapshot;

        public CacheResponseBody(@NotNull DiskLruCache.Snapshot snapshot, @Nullable String str, @Nullable String str2) {
            C35645f0.m144276p(snapshot, "snapshot");
            this.snapshot = snapshot;
            this.contentType = str;
            this.contentLength = str2;
            this.bodySource = C38239s0.m157770e(new AbstractC38244v(snapshot.getSource(1)) { // from class: okhttp3.Cache.CacheResponseBody.1
                @Override // okio.AbstractC38244v, okio.InterfaceC38198g1, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    this.getSnapshot().close();
                    super.close();
                }
            });
        }

        @Override // okhttp3.ResponseBody
        public long contentLength() {
            String str = this.contentLength;
            if (str != null) {
                return Util.toLongOrDefault(str, -1L);
            }
            return -1L;
        }

        @Override // okhttp3.ResponseBody
        @Nullable
        public MediaType contentType() {
            String str = this.contentType;
            if (str != null) {
                return MediaType.Companion.parse(str);
            }
            return null;
        }

        @NotNull
        public final DiskLruCache.Snapshot getSnapshot() {
            return this.snapshot;
        }

        @Override // okhttp3.ResponseBody
        @NotNull
        public BufferedSource source() {
            return this.bodySource;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cache.kt\nokhttp3/Cache$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,788:1\n2624#2,3:789\n*S KotlinDebug\n*F\n+ 1 Cache.kt\nokhttp3/Cache$Companion\n*L\n729#1:789,3\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final Headers varyHeaders(@NotNull Response response) {
            C35645f0.m144276p(response, "<this>");
            Response responseNetworkResponse = response.networkResponse();
            C35645f0.m144273m(responseNetworkResponse);
            return varyHeaders(responseNetworkResponse.request().headers(), response.headers());
        }

        private Companion() {
        }

        public final boolean hasVaryAll(@NotNull Response response) {
            C35645f0.m144276p(response, "<this>");
            return varyFields(response.headers()).contains("*");
        }

        @InterfaceC38930o
        @NotNull
        public final String key(@NotNull HttpUrl url) {
            C35645f0.m144276p(url, "url");
            return ByteString.Companion.m157183l(url.toString()).md5().hex();
        }

        public final int readInt$okhttp(@NotNull BufferedSource source) throws IOException {
            C35645f0.m144276p(source, "source");
            try {
                long jMo157155e0 = source.mo157155e0();
                String strMo157147Y = source.mo157147Y();
                if (jMo157155e0 >= 0 && jMo157155e0 <= 2147483647L && strMo157147Y.length() <= 0) {
                    return (int) jMo157155e0;
                }
                throw new IOException("expected an int but was \"" + jMo157155e0 + strMo157147Y + C36700v0.f136558b);
            } catch (NumberFormatException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        public final boolean varyMatches(@NotNull Response cachedResponse, @NotNull Headers cachedRequest, @NotNull Request newRequest) {
            C35645f0.m144276p(cachedResponse, "cachedResponse");
            C35645f0.m144276p(cachedRequest, "cachedRequest");
            C35645f0.m144276p(newRequest, "newRequest");
            Set<String> setVaryFields = varyFields(cachedResponse.headers());
            if (C0264s.m968a(setVaryFields) && setVaryFields.isEmpty()) {
                return true;
            }
            for (String str : setVaryFields) {
                if (!C35645f0.m144267g(cachedRequest.values(str), newRequest.headers(str))) {
                    return false;
                }
            }
            return true;
        }

        private final Set<String> varyFields(Headers headers) {
            int size = headers.size();
            TreeSet treeSet = null;
            for (int i11 = 0; i11 < size; i11++) {
                if (C36670g0.m149920c2(HttpHeaders.VARY, headers.name(i11), true)) {
                    String strValue = headers.value(i11);
                    if (treeSet == null) {
                        treeSet = new TreeSet(C36670g0.m149926i2(C35677v0.f133720a));
                    }
                    Iterator it = C36680l0.m150211n5(strValue, new char[]{','}, false, 0, 6, null).iterator();
                    while (it.hasNext()) {
                        treeSet.add(C36680l0.m150164b6((String) it.next()).toString());
                    }
                }
            }
            if (treeSet == null) {
                return C35424v1.m143436k();
            }
            return treeSet;
        }

        private final Headers varyHeaders(Headers headers, Headers headers2) {
            Set<String> setVaryFields = varyFields(headers2);
            if (setVaryFields.isEmpty()) {
                return Util.EMPTY_HEADERS;
            }
            Headers.Builder builder = new Headers.Builder();
            int size = headers.size();
            for (int i11 = 0; i11 < size; i11++) {
                String strName = headers.name(i11);
                if (setVaryFields.contains(strName)) {
                    builder.add(strName, headers.value(i11));
                }
            }
            return builder.build();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class Entry {

        @NotNull
        public static final Companion Companion = new Companion(null);

        @NotNull
        private static final String RECEIVED_MILLIS;

        @NotNull
        private static final String SENT_MILLIS;
        private final int code;

        @Nullable
        private final Handshake handshake;

        @NotNull
        private final String message;

        @NotNull
        private final Protocol protocol;
        private final long receivedResponseMillis;

        @NotNull
        private final String requestMethod;

        @NotNull
        private final Headers responseHeaders;
        private final long sentRequestMillis;

        @NotNull
        private final HttpUrl url;

        @NotNull
        private final Headers varyHeaders;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public Entry(@NotNull InterfaceC38198g1 rawSource) throws IOException {
            C35645f0.m144276p(rawSource, "rawSource");
            try {
                BufferedSource bufferedSourceM157770e = C38239s0.m157770e(rawSource);
                String strMo157147Y = bufferedSourceM157770e.mo157147Y();
                HttpUrl httpUrl = HttpUrl.Companion.parse(strMo157147Y);
                if (httpUrl == null) {
                    IOException iOException = new IOException("Cache corruption for " + strMo157147Y);
                    Platform.Companion.get().log("cache corruption", 5, iOException);
                    throw iOException;
                }
                this.url = httpUrl;
                this.requestMethod = bufferedSourceM157770e.mo157147Y();
                Headers.Builder builder = new Headers.Builder();
                int int$okhttp = Cache.Companion.readInt$okhttp(bufferedSourceM157770e);
                for (int i11 = 0; i11 < int$okhttp; i11++) {
                    builder.addLenient$okhttp(bufferedSourceM157770e.mo157147Y());
                }
                this.varyHeaders = builder.build();
                StatusLine statusLine = StatusLine.Companion.parse(bufferedSourceM157770e.mo157147Y());
                this.protocol = statusLine.protocol;
                this.code = statusLine.code;
                this.message = statusLine.message;
                Headers.Builder builder2 = new Headers.Builder();
                int int$okhttp2 = Cache.Companion.readInt$okhttp(bufferedSourceM157770e);
                for (int i12 = 0; i12 < int$okhttp2; i12++) {
                    builder2.addLenient$okhttp(bufferedSourceM157770e.mo157147Y());
                }
                String str = SENT_MILLIS;
                String str2 = builder2.get(str);
                String str3 = RECEIVED_MILLIS;
                String str4 = builder2.get(str3);
                builder2.removeAll(str);
                builder2.removeAll(str3);
                this.sentRequestMillis = str2 != null ? Long.parseLong(str2) : 0L;
                this.receivedResponseMillis = str4 != null ? Long.parseLong(str4) : 0L;
                this.responseHeaders = builder2.build();
                if (isHttps()) {
                    String strMo157147Y2 = bufferedSourceM157770e.mo157147Y();
                    if (strMo157147Y2.length() > 0) {
                        throw new IOException("expected \"\" but was \"" + strMo157147Y2 + C36700v0.f136558b);
                    }
                    this.handshake = Handshake.Companion.get(!bufferedSourceM157770e.mo157153d0() ? TlsVersion.Companion.forJavaName(bufferedSourceM157770e.mo157147Y()) : TlsVersion.SSL_3_0, CipherSuite.Companion.forJavaName(bufferedSourceM157770e.mo157147Y()), readCertificateList(bufferedSourceM157770e), readCertificateList(bufferedSourceM157770e));
                } else {
                    this.handshake = null;
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(rawSource, null);
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    C35493b.m143717a(rawSource, th2);
                    throw th3;
                }
            }
        }

        static {
            StringBuilder sb2 = new StringBuilder();
            Platform.Companion companion = Platform.Companion;
            sb2.append(companion.get().getPrefix());
            sb2.append("-Sent-Millis");
            SENT_MILLIS = sb2.toString();
            RECEIVED_MILLIS = companion.get().getPrefix() + "-Received-Millis";
        }

        private final boolean isHttps() {
            return C35645f0.m144267g(this.url.scheme(), "https");
        }

        private final List<Certificate> readCertificateList(BufferedSource bufferedSource) throws IOException, CertificateException {
            int int$okhttp = Cache.Companion.readInt$okhttp(bufferedSource);
            if (int$okhttp == -1) {
                return C35381h0.m142535J();
            }
            try {
                CertificateFactory certificateFactory = CertificateFactory.getInstance(C27341e.f103031b);
                ArrayList arrayList = new ArrayList(int$okhttp);
                for (int i11 = 0; i11 < int$okhttp; i11++) {
                    String strMo157147Y = bufferedSource.mo157147Y();
                    C38223l c38223l = new C38223l();
                    ByteString byteStringM157180h = ByteString.Companion.m157180h(strMo157147Y);
                    if (byteStringM157180h == null) {
                        throw new IOException("Corrupt certificate in cache entry");
                    }
                    c38223l.mo157234M(byteStringM157180h);
                    arrayList.add(certificateFactory.generateCertificate(c38223l.inputStream()));
                }
                return arrayList;
            } catch (CertificateException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        public final boolean matches(@NotNull Request request, @NotNull Response response) {
            C35645f0.m144276p(request, "request");
            C35645f0.m144276p(response, "response");
            return C35645f0.m144267g(this.url, request.url()) && C35645f0.m144267g(this.requestMethod, request.method()) && Cache.Companion.varyMatches(response, this.varyHeaders, request);
        }

        @NotNull
        public final Response response(@NotNull DiskLruCache.Snapshot snapshot) {
            C35645f0.m144276p(snapshot, "snapshot");
            String str = this.responseHeaders.get("Content-Type");
            String str2 = this.responseHeaders.get("Content-Length");
            return new Response.Builder().request(new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build()).protocol(this.protocol).code(this.code).message(this.message).headers(this.responseHeaders).body(new CacheResponseBody(snapshot, str, str2)).handshake(this.handshake).sentRequestAtMillis(this.sentRequestMillis).receivedResponseAtMillis(this.receivedResponseMillis).build();
        }

        public final void writeTo(@NotNull DiskLruCache.Editor editor) throws IOException {
            C35645f0.m144276p(editor, "editor");
            InterfaceC38226m interfaceC38226mM157769d = C38239s0.m157769d(editor.newSink(0));
            try {
                interfaceC38226mM157769d.mo157238V(this.url.toString()).writeByte(10);
                interfaceC38226mM157769d.mo157238V(this.requestMethod).writeByte(10);
                interfaceC38226mM157769d.mo157246w(this.varyHeaders.size()).writeByte(10);
                int size = this.varyHeaders.size();
                for (int i11 = 0; i11 < size; i11++) {
                    interfaceC38226mM157769d.mo157238V(this.varyHeaders.name(i11)).mo157238V(": ").mo157238V(this.varyHeaders.value(i11)).writeByte(10);
                }
                interfaceC38226mM157769d.mo157238V(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
                interfaceC38226mM157769d.mo157246w(this.responseHeaders.size() + 2).writeByte(10);
                int size2 = this.responseHeaders.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    interfaceC38226mM157769d.mo157238V(this.responseHeaders.name(i12)).mo157238V(": ").mo157238V(this.responseHeaders.value(i12)).writeByte(10);
                }
                interfaceC38226mM157769d.mo157238V(SENT_MILLIS).mo157238V(": ").mo157246w(this.sentRequestMillis).writeByte(10);
                interfaceC38226mM157769d.mo157238V(RECEIVED_MILLIS).mo157238V(": ").mo157246w(this.receivedResponseMillis).writeByte(10);
                if (isHttps()) {
                    interfaceC38226mM157769d.writeByte(10);
                    Handshake handshake = this.handshake;
                    C35645f0.m144273m(handshake);
                    interfaceC38226mM157769d.mo157238V(handshake.cipherSuite().javaName()).writeByte(10);
                    writeCertList(interfaceC38226mM157769d, this.handshake.peerCertificates());
                    writeCertList(interfaceC38226mM157769d, this.handshake.localCertificates());
                    interfaceC38226mM157769d.mo157238V(this.handshake.tlsVersion().javaName()).writeByte(10);
                }
                C35487h2 c35487h2 = C35487h2.f133515a;
                C35493b.m143717a(interfaceC38226mM157769d, null);
            } finally {
            }
        }

        private final void writeCertList(InterfaceC38226m interfaceC38226m, List<? extends Certificate> list) throws IOException, CertificateEncodingException {
            try {
                interfaceC38226m.mo157246w(list.size()).writeByte(10);
                Iterator<? extends Certificate> it = list.iterator();
                while (it.hasNext()) {
                    byte[] bytes = it.next().getEncoded();
                    ByteString.C38177a c38177a = ByteString.Companion;
                    C35645f0.m144275o(bytes, "bytes");
                    interfaceC38226m.mo157238V(ByteString.C38177a.m157172p(c38177a, bytes, 0, 0, 3, null).base64()).writeByte(10);
                }
            } catch (CertificateEncodingException e11) {
                throw new IOException(e11.getMessage());
            }
        }

        public Entry(@NotNull Response response) {
            C35645f0.m144276p(response, "response");
            this.url = response.request().url();
            this.varyHeaders = Cache.Companion.varyHeaders(response);
            this.requestMethod = response.request().method();
            this.protocol = response.protocol();
            this.code = response.code();
            this.message = response.message();
            this.responseHeaders = response.headers();
            this.handshake = response.handshake();
            this.sentRequestMillis = response.sentRequestAtMillis();
            this.receivedResponseMillis = response.receivedResponseAtMillis();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class RealCacheRequest implements CacheRequest {

        @NotNull
        private final InterfaceC38192e1 body;

        @NotNull
        private final InterfaceC38192e1 cacheOut;
        private boolean done;

        @NotNull
        private final DiskLruCache.Editor editor;
        final /* synthetic */ Cache this$0;

        public RealCacheRequest(@NotNull final Cache cache, DiskLruCache.Editor editor) {
            C35645f0.m144276p(editor, "editor");
            this.this$0 = cache;
            this.editor = editor;
            InterfaceC38192e1 interfaceC38192e1NewSink = editor.newSink(1);
            this.cacheOut = interfaceC38192e1NewSink;
            this.body = new AbstractC38242u(interfaceC38192e1NewSink) { // from class: okhttp3.Cache.RealCacheRequest.1
                @Override // okio.AbstractC38242u, okio.InterfaceC38192e1, java.io.Closeable, java.lang.AutoCloseable
                public void close() throws IOException {
                    Cache cache2 = cache;
                    RealCacheRequest realCacheRequest = this;
                    synchronized (cache2) {
                        if (realCacheRequest.getDone()) {
                            return;
                        }
                        realCacheRequest.setDone(true);
                        cache2.setWriteSuccessCount$okhttp(cache2.getWriteSuccessCount$okhttp() + 1);
                        super.close();
                        this.editor.commit();
                    }
                }
            };
        }

        @Override // okhttp3.internal.cache.CacheRequest
        public void abort() throws IOException {
            Cache cache = this.this$0;
            synchronized (cache) {
                if (this.done) {
                    return;
                }
                this.done = true;
                cache.setWriteAbortCount$okhttp(cache.getWriteAbortCount$okhttp() + 1);
                Util.closeQuietly(this.cacheOut);
                try {
                    this.editor.abort();
                } catch (IOException unused) {
                }
            }
        }

        @Override // okhttp3.internal.cache.CacheRequest
        @NotNull
        public InterfaceC38192e1 body() {
            return this.body;
        }

        public final boolean getDone() {
            return this.done;
        }

        public final void setDone(boolean z11) {
            this.done = z11;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @InterfaceC35673t0({"SMAP\nCache.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Cache.kt\nokhttp3/Cache$urls$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,788:1\n1#2:789\n*E\n"})
    /* renamed from: okhttp3.Cache$urls$1 */
    public static final class C381581 implements Iterator<String>, InterfaceC39455d {
        private boolean canRemove;

        @NotNull
        private final Iterator<DiskLruCache.Snapshot> delegate;

        @Nullable
        private String nextUrl;

        @Override // java.util.Iterator
        public boolean hasNext() {
            if (this.nextUrl != null) {
                return true;
            }
            this.canRemove = false;
            while (this.delegate.hasNext()) {
                try {
                    DiskLruCache.Snapshot next = this.delegate.next();
                    try {
                        continue;
                        this.nextUrl = C38239s0.m157770e(next.getSource(0)).mo157147Y();
                        C35493b.m143717a(next, null);
                        return true;
                    } finally {
                        try {
                            continue;
                        } catch (Throwable th2) {
                        }
                    }
                } catch (IOException unused) {
                }
            }
            return false;
        }

        @Override // java.util.Iterator
        @NotNull
        public String next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            String str = this.nextUrl;
            C35645f0.m144273m(str);
            this.nextUrl = null;
            this.canRemove = true;
            return str;
        }

        @Override // java.util.Iterator
        public void remove() {
            if (!this.canRemove) {
                throw new IllegalStateException("remove() before next()");
            }
            this.delegate.remove();
        }

        public C381581(Cache cache) {
            this.delegate = cache.getCache$okhttp().snapshots();
        }
    }

    public Cache(@NotNull File directory, long j11, @NotNull FileSystem fileSystem) {
        C35645f0.m144276p(directory, "directory");
        C35645f0.m144276p(fileSystem, "fileSystem");
        this.cache = new DiskLruCache(fileSystem, directory, VERSION, 2, j11, TaskRunner.INSTANCE);
    }

    public final synchronized int hitCount() {
        return this.hitCount;
    }

    public final synchronized int networkCount() {
        return this.networkCount;
    }

    public final synchronized int requestCount() {
        return this.requestCount;
    }

    public final synchronized void trackConditionalCacheHit$okhttp() {
        this.hitCount++;
    }

    public final synchronized void trackResponse$okhttp(@NotNull CacheStrategy cacheStrategy) {
        try {
            C35645f0.m144276p(cacheStrategy, "cacheStrategy");
            this.requestCount++;
            if (cacheStrategy.getNetworkRequest() != null) {
                this.networkCount++;
            } else if (cacheStrategy.getCacheResponse() != null) {
                this.hitCount++;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public final synchronized int writeAbortCount() {
        return this.writeAbortCount;
    }

    public final synchronized int writeSuccessCount() {
        return this.writeSuccessCount;
    }

    private final void abortQuietly(DiskLruCache.Editor editor) {
        if (editor != null) {
            try {
                editor.abort();
            } catch (IOException unused) {
            }
        }
    }

    @InterfaceC38930o
    @NotNull
    public static final String key(@NotNull HttpUrl httpUrl) {
        return Companion.key(httpUrl);
    }

    @InterfaceC38925j(name = "-deprecated_directory")
    @InterfaceC35700o(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @InterfaceC36765z0(expression = "directory", imports = {}))
    @NotNull
    /* renamed from: -deprecated_directory, reason: not valid java name */
    public final File m170535deprecated_directory() {
        return this.cache.getDirectory();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.cache.close();
    }

    public final void delete() throws IOException {
        this.cache.delete();
    }

    @InterfaceC38925j(name = "directory")
    @NotNull
    public final File directory() {
        return this.cache.getDirectory();
    }

    public final void evictAll() throws IOException {
        this.cache.evictAll();
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        this.cache.flush();
    }

    @Nullable
    public final Response get$okhttp(@NotNull Request request) throws IOException {
        C35645f0.m144276p(request, "request");
        try {
            DiskLruCache.Snapshot snapshot = this.cache.get(Companion.key(request.url()));
            if (snapshot == null) {
                return null;
            }
            try {
                Entry entry = new Entry(snapshot.getSource(0));
                Response response = entry.response(snapshot);
                if (entry.matches(request, response)) {
                    return response;
                }
                ResponseBody responseBodyBody = response.body();
                if (responseBodyBody != null) {
                    Util.closeQuietly(responseBodyBody);
                }
                return null;
            } catch (IOException unused) {
                Util.closeQuietly(snapshot);
                return null;
            }
        } catch (IOException unused2) {
        }
    }

    @NotNull
    public final DiskLruCache getCache$okhttp() {
        return this.cache;
    }

    public final int getWriteAbortCount$okhttp() {
        return this.writeAbortCount;
    }

    public final int getWriteSuccessCount$okhttp() {
        return this.writeSuccessCount;
    }

    public final void initialize() throws IOException {
        this.cache.initialize();
    }

    public final boolean isClosed() {
        return this.cache.isClosed();
    }

    public final long maxSize() {
        return this.cache.getMaxSize();
    }

    @Nullable
    public final CacheRequest put$okhttp(@NotNull Response response) {
        DiskLruCache.Editor editorEdit$default;
        C35645f0.m144276p(response, "response");
        String strMethod = response.request().method();
        if (HttpMethod.INSTANCE.invalidatesCache(response.request().method())) {
            try {
                remove$okhttp(response.request());
            } catch (IOException unused) {
            }
            return null;
        }
        if (!C35645f0.m144267g(strMethod, "GET")) {
            return null;
        }
        Companion companion = Companion;
        if (companion.hasVaryAll(response)) {
            return null;
        }
        Entry entry = new Entry(response);
        try {
            editorEdit$default = DiskLruCache.edit$default(this.cache, companion.key(response.request().url()), 0L, 2, null);
            if (editorEdit$default == null) {
                return null;
            }
            try {
                entry.writeTo(editorEdit$default);
                return new RealCacheRequest(this, editorEdit$default);
            } catch (IOException unused2) {
                abortQuietly(editorEdit$default);
                return null;
            }
        } catch (IOException unused3) {
            editorEdit$default = null;
        }
    }

    public final void remove$okhttp(@NotNull Request request) throws IOException {
        C35645f0.m144276p(request, "request");
        this.cache.remove(Companion.key(request.url()));
    }

    public final void setWriteAbortCount$okhttp(int i11) {
        this.writeAbortCount = i11;
    }

    public final void setWriteSuccessCount$okhttp(int i11) {
        this.writeSuccessCount = i11;
    }

    public final long size() throws IOException {
        return this.cache.size();
    }

    public final void update$okhttp(@NotNull Response cached, @NotNull Response network) {
        DiskLruCache.Editor editorEdit;
        C35645f0.m144276p(cached, "cached");
        C35645f0.m144276p(network, "network");
        Entry entry = new Entry(network);
        ResponseBody responseBodyBody = cached.body();
        C35645f0.m144274n(responseBodyBody, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
        try {
            editorEdit = ((CacheResponseBody) responseBodyBody).getSnapshot().edit();
            if (editorEdit == null) {
                return;
            }
            try {
                entry.writeTo(editorEdit);
                editorEdit.commit();
            } catch (IOException unused) {
                abortQuietly(editorEdit);
            }
        } catch (IOException unused2) {
            editorEdit = null;
        }
    }

    @NotNull
    public final Iterator<String> urls() throws IOException {
        return new C381581(this);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Cache(@NotNull File directory, long j11) {
        this(directory, j11, FileSystem.SYSTEM);
        C35645f0.m144276p(directory, "directory");
    }
}
