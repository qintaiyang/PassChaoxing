package fi.iki.elonen;

import anet.channel.util.HttpConstant;
import com.danikula.videocache.C25467i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutput;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.io.RandomAccessFile;
import java.io.UnsupportedEncodingException;
import java.io.Writer;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.SSLException;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public abstract class NanoHTTPD {

    /* renamed from: h */
    public static final Pattern f127248h = Pattern.compile("([ |\t]*Content-Disposition[ |\t]*:)(.*)", 2);

    /* renamed from: i */
    public static final Pattern f127249i = Pattern.compile("([ |\t]*content-type[ |\t]*:)(.*)", 2);

    /* renamed from: j */
    public static final Pattern f127250j = Pattern.compile("[ |\t]*([a-zA-Z]*)[ |\t]*=[ |\t]*['|\"]([^\"^']*)['|\"]");

    /* renamed from: k */
    public static final Logger f127251k = Logger.getLogger(NanoHTTPD.class.getName());

    /* renamed from: l */
    public static Map<String, String> f127252l;

    /* renamed from: a */
    public final String f127253a;

    /* renamed from: b */
    public final int f127254b;

    /* renamed from: c */
    public volatile ServerSocket f127255c;

    /* renamed from: d */
    public InterfaceC33084o f127256d;

    /* renamed from: e */
    public Thread f127257e;

    /* renamed from: f */
    public InterfaceC33071b f127258f;

    /* renamed from: g */
    public InterfaceC33087r f127259g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Method {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS,
        TRACE,
        CONNECT,
        PATCH,
        PROPFIND,
        PROPPATCH,
        MKCOL,
        MOVE,
        COPY,
        LOCK,
        UNLOCK;

        public static Method lookup(String str) {
            if (str == null) {
                return null;
            }
            try {
                return valueOf(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Response implements Closeable {

        /* renamed from: a */
        public InterfaceC33069b f127261a;

        /* renamed from: b */
        public String f127262b;

        /* renamed from: c */
        public InputStream f127263c;

        /* renamed from: d */
        public long f127264d;

        /* renamed from: e */
        public final Map<String, String> f127265e = new HashMap<String, String>() { // from class: fi.iki.elonen.NanoHTTPD.Response.1
            @Override // java.util.HashMap, java.util.AbstractMap, java.util.Map
            public String put(String str, String str2) {
                Response.this.f127266f.put(str == null ? str : str.toLowerCase(), str2);
                return (String) super.put((C330671) str, str2);
            }
        };

        /* renamed from: f */
        public final Map<String, String> f127266f = new HashMap();

        /* renamed from: g */
        public Method f127267g;

        /* renamed from: h */
        public boolean f127268h;

        /* renamed from: i */
        public boolean f127269i;

        /* renamed from: j */
        public boolean f127270j;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Status implements InterfaceC33069b {
            SWITCH_PROTOCOL(101, "Switching Protocols"),
            OK(200, "OK"),
            CREATED(201, "Created"),
            ACCEPTED(202, "Accepted"),
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            MULTI_STATUS(207, "Multi-Status"),
            REDIRECT(301, "Moved Permanently"),
            FOUND(302, "Found"),
            REDIRECT_SEE_OTHER(303, "See Other"),
            NOT_MODIFIED(304, "Not Modified"),
            TEMPORARY_REDIRECT(307, "Temporary Redirect"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
            NOT_ACCEPTABLE(406, "Not Acceptable"),
            REQUEST_TIMEOUT(408, "Request Timeout"),
            CONFLICT(409, "Conflict"),
            GONE(410, "Gone"),
            LENGTH_REQUIRED(411, "Length Required"),
            PRECONDITION_FAILED(412, "Precondition Failed"),
            PAYLOAD_TOO_LARGE(413, "Payload Too Large"),
            UNSUPPORTED_MEDIA_TYPE(415, "Unsupported Media Type"),
            RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
            EXPECTATION_FAILED(417, "Expectation Failed"),
            TOO_MANY_REQUESTS(429, "Too Many Requests"),
            INTERNAL_ERROR(500, "Internal Server Error"),
            NOT_IMPLEMENTED(501, "Not Implemented"),
            SERVICE_UNAVAILABLE(503, "Service Unavailable"),
            UNSUPPORTED_HTTP_VERSION(505, "HTTP Version Not Supported");

            private final String description;
            private final int requestStatus;

            @Override // fi.iki.elonen.NanoHTTPD.Response.InterfaceC33069b
            public String getDescription() {
                return "" + this.requestStatus + " " + this.description;
            }

            public int getRequestStatus() {
                return this.requestStatus;
            }

            Status(int i11, String str) {
                this.requestStatus = i11;
                this.description = str;
            }

            public static Status lookup(int i11) {
                for (Status status : values()) {
                    if (status.getRequestStatus() == i11) {
                        return status;
                    }
                }
                return null;
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: fi.iki.elonen.NanoHTTPD$Response$a */
        public static class C33068a extends FilterOutputStream {
            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(int i11) throws IOException {
                write(new byte[]{(byte) i11}, 0, 1);
            }

            /* renamed from: g */
            public void m134371g() throws IOException {
                ((FilterOutputStream) this).out.write("0\r\n\r\n".getBytes());
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr) throws IOException {
                write(bArr, 0, bArr.length);
            }

            public C33068a(OutputStream outputStream) {
                super(outputStream);
            }

            @Override // java.io.FilterOutputStream, java.io.OutputStream
            public void write(byte[] bArr, int i11, int i12) throws IOException {
                if (i12 == 0) {
                    return;
                }
                ((FilterOutputStream) this).out.write(String.format("%x\r\n", Integer.valueOf(i12)).getBytes());
                ((FilterOutputStream) this).out.write(bArr, i11, i12);
                ((FilterOutputStream) this).out.write("\r\n".getBytes());
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: fi.iki.elonen.NanoHTTPD$Response$b */
        public interface InterfaceC33069b {
            String getDescription();
        }

        /* renamed from: D */
        public void m134360D(boolean z11) {
            this.f127269i = z11;
        }

        /* renamed from: a */
        public long m134361a(PrintWriter printWriter, long j11) throws NumberFormatException {
            String str = this.f127266f.get(C41761b.f151462j.toLowerCase());
            if (str != null) {
                try {
                    j11 = Long.parseLong(str);
                } catch (NumberFormatException unused) {
                    NanoHTTPD.f127251k.severe("content-length was no number " + str);
                }
            }
            printWriter.print("Content-Length: " + j11 + "\r\n");
            return j11;
        }

        /* renamed from: c0 */
        public boolean m134362c0() {
            return "close".equals(this.f127266f.get("connection".toLowerCase()));
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            InputStream inputStream = this.f127263c;
            if (inputStream != null) {
                inputStream.close();
            }
        }

        /* renamed from: f0 */
        public final void m134363f0(OutputStream outputStream, long j11) throws IOException {
            if (this.f127267g == Method.HEAD || !this.f127268h) {
                if (!this.f127269i) {
                    m134368p(outputStream, j11);
                    return;
                }
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                m134368p(gZIPOutputStream, -1L);
                gZIPOutputStream.finish();
                return;
            }
            C33068a c33068a = new C33068a(outputStream);
            if (this.f127269i) {
                GZIPOutputStream gZIPOutputStream2 = new GZIPOutputStream(c33068a);
                m134368p(gZIPOutputStream2, -1L);
                gZIPOutputStream2.finish();
            } else {
                m134368p(c33068a, -1L);
            }
            c33068a.m134371g();
        }

        /* renamed from: g */
        public String m134364g() {
            return this.f127262b;
        }

        /* renamed from: i */
        public void m134365i(Method method) {
            this.f127267g = method;
        }

        /* renamed from: i0 */
        public void m134366i0(boolean z11) {
            this.f127270j = z11;
        }

        /* renamed from: j */
        public void m134367j(OutputStream outputStream) throws IOException, NumberFormatException {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.f127261a == null) {
                    throw new Error("sendResponse(): Status can't be null.");
                }
                PrintWriter printWriter = new PrintWriter((Writer) new BufferedWriter(new OutputStreamWriter(outputStream, new C33073d(this.f127262b).m134379g())), false);
                printWriter.append("HTTP/1.1 ").append((CharSequence) this.f127261a.getDescription()).append(" \r\n");
                String str = this.f127262b;
                if (str != null) {
                    printWriter.append("Content-Type").append(": ").append((CharSequence) str).append("\r\n");
                }
                if (this.f127266f.get("date".toLowerCase()) == null) {
                    printWriter.append("Date").append(": ").append((CharSequence) simpleDateFormat.format(new Date())).append("\r\n");
                }
                for (Map.Entry<String, String> entry : this.f127265e.entrySet()) {
                    m134369q(printWriter, entry.getKey(), entry.getValue());
                }
                if (this.f127266f.get("connection".toLowerCase()) == null) {
                    printWriter.append("Connection").append(": ").append((CharSequence) (this.f127270j ? "keep-alive" : "close")).append("\r\n");
                }
                if (this.f127266f.get(C41761b.f151462j.toLowerCase()) != null) {
                    this.f127269i = false;
                }
                if (this.f127269i) {
                    printWriter.append("Content-Encoding").append(": ").append("gzip").append("\r\n");
                    this.f127268h = true;
                }
                long jM134361a = this.f127263c != null ? this.f127264d : 0L;
                if (this.f127267g != Method.HEAD && this.f127268h) {
                    printWriter.append("Transfer-Encoding").append(": ").append("chunked").append("\r\n");
                } else if (!this.f127269i) {
                    jM134361a = m134361a(printWriter, jM134361a);
                }
                printWriter.append("\r\n");
                printWriter.flush();
                m134363f0(outputStream, jM134361a);
                outputStream.flush();
                NanoHTTPD.m134351u(this.f127263c);
            } catch (IOException e11) {
                NanoHTTPD.f127251k.log(Level.SEVERE, "Could not sendCmd response to the client", (Throwable) e11);
            }
        }

        /* renamed from: p */
        public final void m134368p(OutputStream outputStream, long j11) throws IOException {
            byte[] bArr = new byte[(int) 8192];
            boolean z11 = j11 == -1;
            while (true) {
                if (j11 <= 0 && !z11) {
                    return;
                }
                int i11 = this.f127263c.read(bArr, 0, (int) (z11 ? 8192L : Math.min(j11, 8192L)));
                if (i11 <= 0) {
                    return;
                }
                outputStream.write(bArr, 0, i11);
                if (!z11) {
                    j11 -= i11;
                }
            }
        }

        /* renamed from: v */
        public void m134370v(String str, String str2) {
            this.f127265e.put(str, str2);
        }

        public Response(InterfaceC33069b interfaceC33069b, String str, InputStream inputStream, long j11) {
            this.f127261a = interfaceC33069b;
            this.f127262b = str;
            if (inputStream == null) {
                this.f127263c = new ByteArrayInputStream(new byte[0]);
                this.f127264d = 0L;
            } else {
                this.f127263c = inputStream;
                this.f127264d = j11;
            }
            this.f127268h = this.f127264d < 0;
            this.f127270j = true;
        }

        /* renamed from: q */
        public void m134369q(PrintWriter printWriter, String str, String str2) {
            printWriter.append((CharSequence) str).append(": ").append((CharSequence) str2).append("\r\n");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 6569838532917408380L;
        private final Response.Status status;

        public ResponseException(Response.Status status, String str) {
            super(str);
            this.status = status;
        }

        public ResponseException(Response.Status status, String str, Exception exc) {
            super(str, exc);
            this.status = status;
        }

        public Response.Status getStatus() {
            return this.status;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$b */
    public interface InterfaceC33071b {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: fi.iki.elonen.NanoHTTPD$c */
    public class RunnableC33072c implements Runnable {

        /* renamed from: a */
        private final InputStream f127274a;

        /* renamed from: a */
        private final Socket f127275a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC33072c(InputStream inputStream, Socket socket) {
            this.f127274a = inputStream;
            this.f127275a = socket;
        }

        /* renamed from: a */
        public void m134372a() throws IOException {
            NanoHTTPD.m134351u(this.f127274a);
            NanoHTTPD.m134351u(this.f127275a);
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            OutputStream outputStream;
            NBSRunnableInstrumentation.preRunMethod(this);
            OutputStream outputStream2 = null;
            try {
                try {
                    outputStream = this.f127275a.getOutputStream();
                } catch (Exception e11) {
                    e = e11;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
            } catch (Exception e12) {
                e = e12;
                outputStream2 = outputStream;
                if ((!(e instanceof SocketException) || !"NanoHttpd Shutdown".equals(e.getMessage())) && !(e instanceof SocketTimeoutException)) {
                    NanoHTTPD.f127251k.log(Level.SEVERE, "Communication with the client broken, or an bug in the handler code", (Throwable) e);
                }
                outputStream = outputStream2;
                NanoHTTPD.m134351u(outputStream);
                NanoHTTPD.m134351u(this.f127274a);
                NanoHTTPD.m134351u(this.f127275a);
                ((C33076g) NanoHTTPD.this.f127258f).m134382b(this);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            } catch (Throwable th3) {
                th = th3;
                outputStream2 = outputStream;
                NanoHTTPD.m134351u(outputStream2);
                NanoHTTPD.m134351u(this.f127274a);
                NanoHTTPD.m134351u(this.f127275a);
                ((C33076g) NanoHTTPD.this.f127258f).m134382b(this);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw th;
            }
            if (((C33080k) NanoHTTPD.this.f127259g) != null) {
                C33081l c33081l = NanoHTTPD.this.new C33081l(new C33079j(), this.f127274a, outputStream, this.f127275a.getInetAddress());
                while (!this.f127275a.isClosed()) {
                    c33081l.m134393f();
                }
                NanoHTTPD.m134351u(outputStream);
                NanoHTTPD.m134351u(this.f127274a);
                NanoHTTPD.m134351u(this.f127275a);
                ((C33076g) NanoHTTPD.this.f127258f).m134382b(this);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            throw null;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$d */
    public static class C33073d {

        /* renamed from: e */
        public static final Pattern f127276e = Pattern.compile("[ |\t]*([^/^ ^;^,]+/[^ ^;^,]+)", 2);

        /* renamed from: f */
        public static final Pattern f127277f = Pattern.compile("[ |\t]*(charset)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

        /* renamed from: g */
        public static final Pattern f127278g = Pattern.compile("[ |\t]*(boundary)[ |\t]*=[ |\t]*['|\"]?([^\"^'^;^,]*)['|\"]?", 2);

        /* renamed from: a */
        public final String f127279a;

        /* renamed from: b */
        public final String f127280b;

        /* renamed from: c */
        public final String f127281c;

        /* renamed from: d */
        public final String f127282d;

        /* renamed from: a */
        public C33073d m134373a() {
            if (this.f127281c != null) {
                return this;
            }
            return new C33073d(this.f127279a + "; charset=UTF-8");
        }

        /* renamed from: b */
        public String m134374b() {
            return this.f127282d;
        }

        /* renamed from: d */
        public boolean m134376d() {
            return "multipart/form-data".equalsIgnoreCase(this.f127280b);
        }

        /* renamed from: e */
        public String m134377e() {
            return this.f127280b;
        }

        /* renamed from: f */
        public String m134378f() {
            return this.f127279a;
        }

        /* renamed from: g */
        public String m134379g() {
            String str = this.f127281c;
            return str == null ? "US-ASCII" : str;
        }

        public C33073d(String str) {
            String strM134375c;
            this.f127279a = str;
            if (str != null) {
                this.f127280b = m134375c(str, f127276e, "", 1);
                strM134375c = m134375c(str, f127277f, null, 2);
            } else {
                this.f127280b = "";
                strM134375c = "UTF-8";
            }
            this.f127281c = strM134375c;
            if ("multipart/form-data".equalsIgnoreCase(this.f127280b)) {
                this.f127282d = m134375c(str, f127278g, null, 2);
            } else {
                this.f127282d = null;
            }
        }

        /* renamed from: c */
        public final String m134375c(String str, Pattern pattern, String str2, int i11) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher.group(i11);
            }
            return str2;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$e */
    public static class C33074e {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$f */
    public class C33075f implements Iterable<String> {

        /* renamed from: a */
        public final HashMap<String, String> f127283a = new HashMap<>();

        /* renamed from: b */
        public final ArrayList<C33074e> f127284b = new ArrayList<>();

        /* renamed from: a */
        public void m134380a(Response response) {
            Iterator<C33074e> it = this.f127284b.iterator();
            while (it.hasNext()) {
                it.next().getClass();
                response.m134370v(HttpConstant.SET_COOKIE, String.format("%s=%s; expires=%s", null, null, null));
            }
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f127283a.keySet().iterator();
        }

        public C33075f(NanoHTTPD nanoHTTPD, Map<String, String> map) {
            String str = map.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.trim().split("=");
                    if (strArrSplit.length == 2) {
                        this.f127283a.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$g */
    public static class C33076g implements InterfaceC33071b {

        /* renamed from: a */
        public long f127285a;

        /* renamed from: b */
        public final List<RunnableC33072c> f127286b = Collections.synchronizedList(new ArrayList());

        /* renamed from: a */
        public void m134381a() throws IOException {
            Iterator it = new ArrayList(this.f127286b).iterator();
            while (it.hasNext()) {
                ((RunnableC33072c) it.next()).m134372a();
            }
        }

        /* renamed from: b */
        public void m134382b(RunnableC33072c runnableC33072c) {
            this.f127286b.remove(runnableC33072c);
        }

        /* renamed from: c */
        public void m134383c(RunnableC33072c runnableC33072c) {
            this.f127285a++;
            Thread thread = new Thread(runnableC33072c);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.f127285a + ")");
            this.f127286b.add(runnableC33072c);
            thread.start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$h */
    public static class C33077h implements InterfaceC33084o {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$i */
    public static class C33078i implements InterfaceC33085p {

        /* renamed from: a */
        public final File f127287a;

        /* renamed from: b */
        public final OutputStream f127288b;

        @Override // fi.iki.elonen.NanoHTTPD.InterfaceC33085p
        /* renamed from: a */
        public void mo134384a() throws Exception {
            NanoHTTPD.m134351u(this.f127288b);
            if (this.f127287a.delete()) {
                return;
            }
            throw new Exception("could not delete temporary file: " + this.f127287a.getAbsolutePath());
        }

        /* renamed from: b */
        public String m134385b() {
            return this.f127287a.getAbsolutePath();
        }

        public C33078i(File file) throws IOException {
            File fileCreateTempFile = File.createTempFile("NanoHTTPD-", "", file);
            this.f127287a = fileCreateTempFile;
            this.f127288b = new FileOutputStream(fileCreateTempFile);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$j */
    public static class C33079j implements InterfaceC33086q {

        /* renamed from: a */
        public final File f127289a;

        /* renamed from: b */
        public final List<InterfaceC33085p> f127290b;

        /* renamed from: a */
        public InterfaceC33085p m134386a(String str) {
            C33078i c33078i = new C33078i(this.f127289a);
            this.f127290b.add(c33078i);
            return c33078i;
        }

        /* renamed from: b */
        public void m134387b() {
            Iterator<InterfaceC33085p> it = this.f127290b.iterator();
            while (it.hasNext()) {
                try {
                    it.next().mo134384a();
                } catch (Exception e11) {
                    NanoHTTPD.f127251k.log(Level.WARNING, "could not delete file ", (Throwable) e11);
                }
            }
            this.f127290b.clear();
        }

        public C33079j() {
            File file = new File(System.getProperty("java.io.tmpdir"));
            this.f127289a = file;
            if (!file.exists()) {
                file.mkdirs();
            }
            this.f127290b = new ArrayList();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$k */
    public class C33080k implements InterfaceC33087r {
        public C33080k(NanoHTTPD nanoHTTPD) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$l */
    public class C33081l implements InterfaceC33082m {

        /* renamed from: a */
        public final InterfaceC33086q f127291a;

        /* renamed from: b */
        public final OutputStream f127292b;

        /* renamed from: c */
        public final BufferedInputStream f127293c;

        /* renamed from: d */
        public int f127294d;

        /* renamed from: e */
        public int f127295e;

        /* renamed from: f */
        public String f127296f;

        /* renamed from: g */
        public Method f127297g;

        /* renamed from: h */
        public Map<String, List<String>> f127298h;

        /* renamed from: i */
        public Map<String, String> f127299i;

        /* renamed from: j */
        public C33075f f127300j;

        /* renamed from: k */
        public String f127301k;

        /* renamed from: l */
        public String f127302l;

        /* renamed from: m */
        public String f127303m;

        /* renamed from: a */
        public final int m134388a(byte[] bArr, int i11) {
            int i12;
            int i13 = 0;
            while (true) {
                int i14 = i13 + 1;
                if (i14 >= i11) {
                    return 0;
                }
                byte b11 = bArr[i13];
                if (b11 == 13 && bArr[i14] == 10 && (i12 = i13 + 3) < i11 && bArr[i13 + 2] == 13 && bArr[i12] == 10) {
                    return i13 + 4;
                }
                if (b11 == 10 && bArr[i14] == 10) {
                    return i13 + 2;
                }
                i13 = i14;
            }
        }

        /* renamed from: k */
        public final int[] m134398k(ByteBuffer byteBuffer, byte[] bArr) {
            int[] iArr = new int[0];
            if (byteBuffer.remaining() < bArr.length) {
                return iArr;
            }
            int length = bArr.length + 4096;
            byte[] bArr2 = new byte[length];
            int iRemaining = byteBuffer.remaining() < length ? byteBuffer.remaining() : length;
            byteBuffer.get(bArr2, 0, iRemaining);
            int length2 = iRemaining - bArr.length;
            int i11 = 0;
            do {
                for (int i12 = 0; i12 < length2; i12++) {
                    for (int i13 = 0; i13 < bArr.length && bArr2[i12 + i13] == bArr[i13]; i13++) {
                        if (i13 == bArr.length - 1) {
                            int[] iArr2 = new int[iArr.length + 1];
                            System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                            iArr2[iArr.length] = i11 + i12;
                            iArr = iArr2;
                        }
                    }
                }
                i11 += length2;
                System.arraycopy(bArr2, length - bArr.length, bArr2, 0, bArr.length);
                length2 = length - bArr.length;
                if (byteBuffer.remaining() < length2) {
                    length2 = byteBuffer.remaining();
                }
                byteBuffer.get(bArr2, bArr.length, length2);
            } while (length2 > 0);
            return iArr;
        }

        public C33081l(InterfaceC33086q interfaceC33086q, InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            this.f127291a = interfaceC33086q;
            this.f127293c = new BufferedInputStream(inputStream, 8192);
            this.f127292b = outputStream;
            this.f127302l = (inetAddress.isLoopbackAddress() || inetAddress.isAnyLocalAddress()) ? C25467i.f97028i : inetAddress.getHostAddress().toString();
            this.f127299i = new HashMap();
        }

        /* renamed from: b */
        public final Method m134389b() {
            return this.f127297g;
        }

        /* renamed from: c */
        public String m134390c() {
            return this.f127301k;
        }

        /* renamed from: d */
        public final String m134391d(ByteBuffer byteBuffer, int i11, int i12, String str) throws Throwable {
            ByteBuffer byteBufferDuplicate;
            FileOutputStream fileOutputStream;
            C33078i c33078i;
            if (i12 <= 0) {
                return "";
            }
            FileOutputStream fileOutputStream2 = null;
            try {
                try {
                    InterfaceC33085p interfaceC33085pM134386a = ((C33079j) this.f127291a).m134386a(str);
                    byteBufferDuplicate = byteBuffer.duplicate();
                    c33078i = (C33078i) interfaceC33085pM134386a;
                    fileOutputStream = new FileOutputStream(c33078i.m134385b());
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e11) {
                e = e11;
            }
            try {
                FileChannel channel = fileOutputStream.getChannel();
                byteBufferDuplicate.position(i11).limit(i11 + i12);
                channel.write(byteBufferDuplicate.slice());
                String strM134385b = c33078i.m134385b();
                NanoHTTPD.m134351u(fileOutputStream);
                return strM134385b;
            } catch (Exception e12) {
                e = e12;
                throw new Error(e);
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream2 = fileOutputStream;
                NanoHTTPD.m134351u(fileOutputStream2);
                throw th;
            }
        }

        /* renamed from: e */
        public final Map<String, String> m134392e() {
            return this.f127299i;
        }

        /* renamed from: f */
        public void m134393f() throws IOException {
            Response responseM134340c;
            OutputStream outputStream;
            byte[] bArr;
            boolean z11;
            int i11;
            Response responseMo123857d = null;
            try {
                try {
                    try {
                        try {
                            bArr = new byte[8192];
                            z11 = false;
                            this.f127294d = 0;
                            this.f127295e = 0;
                            this.f127293c.mark(8192);
                            try {
                                i11 = this.f127293c.read(bArr, 0, 8192);
                            } catch (SSLException e11) {
                                throw e11;
                            } catch (IOException unused) {
                                NanoHTTPD.m134351u(this.f127293c);
                                NanoHTTPD.m134351u(this.f127292b);
                                throw new SocketException("NanoHttpd Shutdown");
                            }
                        } catch (ResponseException e12) {
                            responseM134340c = NanoHTTPD.m134340c(e12.getStatus(), "text/plain", e12.getMessage());
                            outputStream = this.f127292b;
                            responseM134340c.m134367j(outputStream);
                            NanoHTTPD.m134351u(this.f127292b);
                            NanoHTTPD.m134351u(responseMo123857d);
                            ((C33079j) this.f127291a).m134387b();
                        }
                    } catch (SocketException e13) {
                        throw e13;
                    } catch (SSLException e14) {
                        responseM134340c = NanoHTTPD.m134340c(Response.Status.INTERNAL_ERROR, "text/plain", "SSL PROTOCOL FAILURE: " + e14.getMessage());
                        outputStream = this.f127292b;
                        responseM134340c.m134367j(outputStream);
                        NanoHTTPD.m134351u(this.f127292b);
                        NanoHTTPD.m134351u(responseMo123857d);
                        ((C33079j) this.f127291a).m134387b();
                    }
                } catch (SocketTimeoutException e15) {
                    throw e15;
                } catch (IOException e16) {
                    responseM134340c = NanoHTTPD.m134340c(Response.Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e16.getMessage());
                    outputStream = this.f127292b;
                    responseM134340c.m134367j(outputStream);
                    NanoHTTPD.m134351u(this.f127292b);
                    NanoHTTPD.m134351u(responseMo123857d);
                    ((C33079j) this.f127291a).m134387b();
                }
                if (i11 == -1) {
                    NanoHTTPD.m134351u(this.f127293c);
                    NanoHTTPD.m134351u(this.f127292b);
                    throw new SocketException("NanoHttpd Shutdown");
                }
                while (i11 > 0) {
                    int i12 = this.f127295e + i11;
                    this.f127295e = i12;
                    int iM134388a = m134388a(bArr, i12);
                    this.f127294d = iM134388a;
                    if (iM134388a > 0) {
                        break;
                    }
                    BufferedInputStream bufferedInputStream = this.f127293c;
                    int i13 = this.f127295e;
                    i11 = bufferedInputStream.read(bArr, i13, 8192 - i13);
                }
                if (this.f127294d < this.f127295e) {
                    this.f127293c.reset();
                    this.f127293c.skip(this.f127294d);
                }
                this.f127298h = new HashMap();
                Map<String, String> map = this.f127299i;
                if (map == null) {
                    this.f127299i = new HashMap();
                } else {
                    map.clear();
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f127295e)));
                HashMap map2 = new HashMap();
                m134395h(bufferedReader, map2, this.f127298h, this.f127299i);
                String str = this.f127302l;
                if (str != null) {
                    this.f127299i.put("remote-addr", str);
                    this.f127299i.put("http-client-ip", this.f127302l);
                }
                Method methodLookup = Method.lookup((String) map2.get("method"));
                this.f127297g = methodLookup;
                if (methodLookup == null) {
                    throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error. HTTP verb " + ((String) map2.get("method")) + " unhandled.");
                }
                this.f127296f = (String) map2.get("uri");
                this.f127300j = new C33075f(NanoHTTPD.this, this.f127299i);
                String str2 = this.f127299i.get("connection");
                boolean z12 = "HTTP/1.1".equals(this.f127303m) && (str2 == null || !str2.matches("(?i).*close.*"));
                responseMo123857d = NanoHTTPD.this.mo123857d(this);
                if (responseMo123857d == null) {
                    throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                }
                String str3 = this.f127299i.get("accept-encoding");
                this.f127300j.m134380a(responseMo123857d);
                responseMo123857d.m134365i(this.f127297g);
                if (NanoHTTPD.this.m134357r(responseMo123857d) && str3 != null && str3.contains("gzip")) {
                    z11 = true;
                }
                responseMo123857d.m134360D(z11);
                responseMo123857d.m134366i0(z12);
                responseMo123857d.m134367j(this.f127292b);
                if (!z12 || responseMo123857d.m134362c0()) {
                    throw new SocketException("NanoHttpd Shutdown");
                }
                NanoHTTPD.m134351u(responseMo123857d);
                ((C33079j) this.f127291a).m134387b();
            } catch (Throwable th2) {
                NanoHTTPD.m134351u(null);
                ((C33079j) this.f127291a).m134387b();
                throw th2;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:74:0x01a6, code lost:
        
            throw new fi.iki.elonen.NanoHTTPD.ResponseException(fi.iki.elonen.NanoHTTPD.Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but chunk does not start with boundary.");
         */
        /* renamed from: g */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m134394g(C33073d c33073d, ByteBuffer byteBuffer, Map<String, List<String>> map, Map<String, String> map2) throws Throwable {
            byte b11;
            String strGroup;
            try {
                int[] iArrM134398k = m134398k(byteBuffer, c33073d.m134374b().getBytes());
                int i11 = 2;
                if (iArrM134398k.length < 2) {
                    throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but contains less than two boundary strings.");
                }
                int i12 = 1024;
                byte[] bArr = new byte[1024];
                int i13 = 0;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    int i16 = 1;
                    if (i14 >= iArrM134398k.length - 1) {
                        return;
                    }
                    byteBuffer.position(iArrM134398k[i14]);
                    int iRemaining = byteBuffer.remaining() < i12 ? byteBuffer.remaining() : 1024;
                    byteBuffer.get(bArr, i13, iRemaining);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, i13, iRemaining), Charset.forName(c33073d.m134379g())), iRemaining);
                    String line = bufferedReader.readLine();
                    if (line == null || !line.contains(c33073d.m134374b())) {
                        break;
                    }
                    String line2 = bufferedReader.readLine();
                    String str = null;
                    String strGroup2 = null;
                    String strTrim = null;
                    int i17 = 2;
                    while (line2 != null && line2.trim().length() > 0) {
                        Matcher matcher = NanoHTTPD.f127248h.matcher(line2);
                        if (matcher.matches()) {
                            Matcher matcher2 = NanoHTTPD.f127250j.matcher(matcher.group(i11));
                            while (matcher2.find()) {
                                String strGroup3 = matcher2.group(i16);
                                if ("floder_name".equalsIgnoreCase(strGroup3)) {
                                    strGroup = matcher2.group(2);
                                } else {
                                    if ("filename".equalsIgnoreCase(strGroup3)) {
                                        strGroup2 = matcher2.group(2);
                                        if (!strGroup2.isEmpty()) {
                                            if (i15 > 0) {
                                                strGroup = str + String.valueOf(i15);
                                                i15++;
                                            } else {
                                                i15++;
                                            }
                                        }
                                    }
                                    i16 = 1;
                                }
                                str = strGroup;
                                i16 = 1;
                            }
                        }
                        Matcher matcher3 = NanoHTTPD.f127249i.matcher(line2);
                        if (matcher3.matches()) {
                            strTrim = matcher3.group(2).trim();
                        }
                        line2 = bufferedReader.readLine();
                        i17++;
                        i11 = 2;
                        i16 = 1;
                    }
                    int i18 = 0;
                    while (true) {
                        int i19 = i17 - 1;
                        if (i17 <= 0) {
                            break;
                        }
                        do {
                            b11 = bArr[i18];
                            i18++;
                        } while (b11 != 10);
                        i17 = i19;
                    }
                    if (i18 >= iRemaining - 4) {
                        throw new ResponseException(Response.Status.INTERNAL_ERROR, "Multipart header size exceeds MAX_HEADER_SIZE.");
                    }
                    int i21 = iArrM134398k[i14] + i18;
                    i14++;
                    int i22 = iArrM134398k[i14] - 4;
                    byteBuffer.position(i21);
                    List<String> arrayList = map.get(str);
                    if (arrayList == null) {
                        arrayList = new ArrayList<>();
                        map.put(str, arrayList);
                    }
                    int i23 = i22 - i21;
                    if (strTrim == null) {
                        byte[] bArr2 = new byte[i23];
                        byteBuffer.get(bArr2);
                        arrayList.add(new String(bArr2, c33073d.m134379g()));
                    } else {
                        String strM134391d = m134391d(byteBuffer, i21, i23, strGroup2);
                        if (map2.containsKey(str)) {
                            int i24 = 2;
                            while (true) {
                                if (!map2.containsKey(str + i24)) {
                                    break;
                                } else {
                                    i24++;
                                }
                            }
                            map2.put(str + i24, strM134391d);
                        } else {
                            map2.put(str, strM134391d);
                        }
                        arrayList.add(strGroup2);
                    }
                    i12 = 1024;
                    i11 = 2;
                    i13 = 0;
                }
            } catch (ResponseException e11) {
                throw e11;
            } catch (Exception e12) {
                throw new ResponseException(Response.Status.INTERNAL_ERROR, e12.toString());
            }
        }

        /* renamed from: i */
        public final void m134396i(String str, Map<String, List<String>> map) {
            String strTrim;
            String strM134343g;
            if (str == null) {
                this.f127301k = "";
                return;
            }
            this.f127301k = str;
            StringTokenizer stringTokenizer = new StringTokenizer(str, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    strTrim = NanoHTTPD.m134343g(strNextToken.substring(0, iIndexOf)).trim();
                    strM134343g = NanoHTTPD.m134343g(strNextToken.substring(iIndexOf + 1));
                } else {
                    strTrim = NanoHTTPD.m134343g(strNextToken).trim();
                    strM134343g = "";
                }
                List<String> arrayList = map.get(strTrim);
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                    map.put(strTrim, arrayList);
                }
                arrayList.add(strM134343g);
            }
        }

        /* renamed from: j */
        public void m134397j(Map<String, String> map) throws Throwable {
            long j11;
            RandomAccessFile randomAccessFile;
            ByteArrayOutputStream byteArrayOutputStream;
            DataOutput dataOutputStream;
            ByteBuffer map2;
            RandomAccessFile randomAccessFile2 = null;
            try {
                if (this.f127299i.containsKey(C41761b.f151462j)) {
                    j11 = Long.parseLong(this.f127299i.get(C41761b.f151462j));
                } else {
                    j11 = this.f127294d < this.f127295e ? r4 - r2 : 0L;
                }
                if (j11 < 1024) {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                    randomAccessFile = null;
                } else {
                    try {
                        randomAccessFile = new RandomAccessFile(((C33078i) ((C33079j) this.f127291a).m134386a(null)).m134385b(), "rw");
                        byteArrayOutputStream = null;
                        dataOutputStream = randomAccessFile;
                    } catch (Exception e11) {
                        throw new Error(e11);
                    }
                }
                try {
                    byte[] bArr = new byte[512];
                    while (this.f127295e >= 0 && j11 > 0) {
                        int i11 = this.f127293c.read(bArr, 0, (int) Math.min(j11, 512L));
                        this.f127295e = i11;
                        j11 -= i11;
                        if (i11 > 0) {
                            dataOutputStream.write(bArr, 0, i11);
                        }
                    }
                    if (byteArrayOutputStream != null) {
                        map2 = ByteBuffer.wrap(byteArrayOutputStream.toByteArray(), 0, byteArrayOutputStream.size());
                    } else {
                        map2 = randomAccessFile.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, randomAccessFile.length());
                        randomAccessFile.seek(0L);
                    }
                    if (Method.POST.equals(this.f127297g)) {
                        C33073d c33073d = new C33073d(this.f127299i.get("content-type"));
                        if (!c33073d.m134376d()) {
                            byte[] bArr2 = new byte[map2.remaining()];
                            map2.get(bArr2);
                            String strTrim = new String(bArr2, c33073d.m134379g()).trim();
                            if ("application/x-www-form-urlencoded".equalsIgnoreCase(c33073d.m134377e())) {
                                m134396i(strTrim, this.f127298h);
                            } else if (strTrim.length() != 0) {
                                map.put("postData", strTrim);
                            }
                        } else {
                            if (c33073d.m134374b() == null) {
                                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Content type is multipart/form-data but boundary missing. Usage: GET /example/file.html");
                            }
                            m134394g(c33073d, map2, this.f127298h, map);
                        }
                    } else if (Method.PUT.equals(this.f127297g)) {
                        map.put("content", m134391d(map2, 0, map2.limit(), null));
                    }
                    NanoHTTPD.m134351u(randomAccessFile);
                } catch (Throwable th2) {
                    th = th2;
                    randomAccessFile2 = randomAccessFile;
                    NanoHTTPD.m134351u(randomAccessFile2);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                NanoHTTPD.m134351u(randomAccessFile2);
                throw th;
            }
        }

        /* renamed from: l */
        public final String m134399l() {
            return this.f127296f;
        }

        @Deprecated
        /* renamed from: m */
        public final Map<String, String> m134400m() {
            HashMap map = new HashMap();
            for (String str : this.f127298h.keySet()) {
                map.put(str, this.f127298h.get(str).get(0));
            }
            return map;
        }

        /* renamed from: h */
        public final void m134395h(BufferedReader bufferedReader, Map<String, String> map, Map<String, List<String>> map2, Map<String, String> map3) throws ResponseException, IOException {
            String strM134343g;
            try {
                String line = bufferedReader.readLine();
                if (line == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line);
                if (stringTokenizer.hasMoreTokens()) {
                    map.put("method", stringTokenizer.nextToken());
                    if (stringTokenizer.hasMoreTokens()) {
                        String strNextToken = stringTokenizer.nextToken();
                        int iIndexOf = strNextToken.indexOf(63);
                        if (iIndexOf >= 0) {
                            m134396i(strNextToken.substring(iIndexOf + 1), map2);
                            strM134343g = NanoHTTPD.m134343g(strNextToken.substring(0, iIndexOf));
                        } else {
                            strM134343g = NanoHTTPD.m134343g(strNextToken);
                        }
                        if (stringTokenizer.hasMoreTokens()) {
                            this.f127303m = stringTokenizer.nextToken();
                        } else {
                            this.f127303m = "HTTP/1.1";
                            NanoHTTPD.f127251k.log(Level.FINE, "no protocol version specified, strange. Assuming HTTP/1.1.");
                        }
                        while (true) {
                            String line2 = bufferedReader.readLine();
                            if (line2 == null || line2.trim().isEmpty()) {
                                break;
                            }
                            int iIndexOf2 = line2.indexOf(58);
                            if (iIndexOf2 >= 0) {
                                map3.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                            }
                        }
                        map.put("uri", strM134343g);
                        return;
                    }
                    throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            } catch (IOException e11) {
                throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e11.getMessage(), e11);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$m */
    public interface InterfaceC33082m {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: fi.iki.elonen.NanoHTTPD$n */
    public class RunnableC33083n implements Runnable {

        /* renamed from: a */
        private final int f127305a;

        /* renamed from: a */
        private IOException f127307a;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* renamed from: a */
        private boolean f127308a = false;

        public RunnableC33083n(int i11) {
            this.f127305a = i11;
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            InetSocketAddress inetSocketAddress;
            Socket socketAccept;
            InputStream inputStream;
            NanoHTTPD nanoHTTPD;
            InterfaceC33071b interfaceC33071b;
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ServerSocket serverSocket = NanoHTTPD.this.f127255c;
                if (NanoHTTPD.this.f127253a != null) {
                    inetSocketAddress = new InetSocketAddress(NanoHTTPD.this.f127253a, NanoHTTPD.this.f127254b);
                } else {
                    inetSocketAddress = new InetSocketAddress(NanoHTTPD.this.f127254b);
                }
                serverSocket.bind(inetSocketAddress);
                this.f127308a = true;
                do {
                    try {
                        socketAccept = NanoHTTPD.this.f127255c.accept();
                        int i11 = this.f127305a;
                        if (i11 > 0) {
                            socketAccept.setSoTimeout(i11);
                        }
                        inputStream = socketAccept.getInputStream();
                        nanoHTTPD = NanoHTTPD.this;
                        interfaceC33071b = nanoHTTPD.f127258f;
                    } catch (IOException e11) {
                        NanoHTTPD.f127251k.log(Level.FINE, "Communication with the client broken", (Throwable) e11);
                    }
                    if (nanoHTTPD != null) {
                        ((C33076g) interfaceC33071b).m134383c(nanoHTTPD.new RunnableC33072c(inputStream, socketAccept));
                    } else {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw null;
                    }
                } while (!NanoHTTPD.this.f127255c.isClosed());
                NBSRunnableInstrumentation.sufRunMethod(this);
            } catch (IOException e12) {
                this.f127307a = e12;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$o */
    public interface InterfaceC33084o {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$p */
    public interface InterfaceC33085p {
        /* renamed from: a */
        void mo134384a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$q */
    public interface InterfaceC33086q {
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: fi.iki.elonen.NanoHTTPD$r */
    public interface InterfaceC33087r {
    }

    public NanoHTTPD(int i11) {
        this(null, i11);
    }

    public NanoHTTPD(String str, int i11) {
        this.f127256d = new C33077h();
        this.f127253a = null;
        this.f127254b = i11;
        m134355n(new C33080k());
        m134354m(new C33076g());
    }

    /* renamed from: b */
    public static Response m134339b(Response.InterfaceC33069b interfaceC33069b, String str, InputStream inputStream, long j11) {
        return new Response(interfaceC33069b, str, inputStream, j11);
    }

    /* renamed from: c */
    public static Response m134340c(Response.InterfaceC33069b interfaceC33069b, String str, String str2) throws UnsupportedEncodingException {
        byte[] bytes;
        C33073d c33073d = new C33073d(str);
        if (str2 == null) {
            return new Response(interfaceC33069b, str, new ByteArrayInputStream(new byte[0]), 0L);
        }
        try {
            if (!Charset.forName(c33073d.m134379g()).newEncoder().canEncode(str2)) {
                c33073d = c33073d.m134373a();
            }
            bytes = str2.getBytes(c33073d.m134379g());
        } catch (UnsupportedEncodingException e11) {
            f127251k.log(Level.SEVERE, "encoding problem, responding nothing", (Throwable) e11);
            bytes = new byte[0];
        }
        return new Response(interfaceC33069b, c33073d.m134378f(), new ByteArrayInputStream(bytes), bytes.length);
    }

    /* renamed from: g */
    public static String m134343g(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException e11) {
            f127251k.log(Level.WARNING, "Encoding not supported, ignored", (Throwable) e11);
            return null;
        }
    }

    /* renamed from: i */
    public static Map<String, String> m134345i() throws IOException {
        if (f127252l == null) {
            HashMap map = new HashMap();
            f127252l = map;
            m134349p(map, "META-INF/nanohttpd/default-mimetypes.properties");
            m134349p(f127252l, "META-INF/nanohttpd/mimetypes.properties");
            if (f127252l.isEmpty()) {
                f127251k.log(Level.WARNING, "no mime types found in the classpath! please provide mimetypes.properties");
            }
        }
        return f127252l;
    }

    /* renamed from: p */
    public static void m134349p(Map<String, String> map, String str) throws IOException {
        try {
            Enumeration<URL> resources = NanoHTTPD.class.getClassLoader().getResources(str);
            while (resources.hasMoreElements()) {
                URL urlNextElement = resources.nextElement();
                Properties properties = new Properties();
                InputStream inputStreamOpenStream = null;
                try {
                    try {
                        inputStreamOpenStream = urlNextElement.openStream();
                        properties.load(inputStreamOpenStream);
                    } catch (IOException e11) {
                        f127251k.log(Level.SEVERE, "could not load mimetypes from " + urlNextElement, (Throwable) e11);
                    }
                    m134351u(inputStreamOpenStream);
                    map.putAll(properties);
                } catch (Throwable th2) {
                    m134351u(inputStreamOpenStream);
                    throw th2;
                }
            }
        } catch (IOException unused) {
            f127251k.log(Level.INFO, "no mime types available at " + str);
        }
    }

    /* renamed from: u */
    public static final void m134351u(Object obj) throws IOException {
        if (obj != null) {
            try {
                if (obj instanceof Closeable) {
                    ((Closeable) obj).close();
                } else if (obj instanceof Socket) {
                    ((Socket) obj).close();
                } else {
                    if (!(obj instanceof ServerSocket)) {
                        throw new IllegalArgumentException("Unknown object to close");
                    }
                    ((ServerSocket) obj).close();
                }
            } catch (IOException e11) {
                f127251k.log(Level.SEVERE, "Could not close", (Throwable) e11);
            }
        }
    }

    /* renamed from: d */
    public Response mo123857d(InterfaceC33082m interfaceC33082m) throws Throwable {
        HashMap map = new HashMap();
        C33081l c33081l = (C33081l) interfaceC33082m;
        Method methodM134389b = c33081l.m134389b();
        if (Method.PUT.equals(methodM134389b) || Method.POST.equals(methodM134389b)) {
            try {
                c33081l.m134397j(map);
            } catch (ResponseException e11) {
                return m134340c(e11.getStatus(), "text/plain", e11.getMessage());
            } catch (IOException e12) {
                return m134340c(Response.Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e12.getMessage());
            }
        }
        ((HashMap) c33081l.m134400m()).put(com.chaoxing.bookshelf.wifi.NanoHTTPD.f20781l, c33081l.m134390c());
        return m134340c(Response.Status.NOT_FOUND, "text/plain", "Not Found");
    }

    /* renamed from: l */
    public void m134353l() throws IOException {
        ((C33077h) this.f127256d).getClass();
        this.f127255c = new ServerSocket();
        this.f127255c.setReuseAddress(true);
        RunnableC33083n runnableC33083n = new RunnableC33083n(5000);
        Thread thread = new Thread(runnableC33083n);
        this.f127257e = thread;
        thread.setDaemon(true);
        this.f127257e.setName("NanoHttpd Main Listener");
        this.f127257e.start();
        while (!runnableC33083n.f127308a && runnableC33083n.f127307a == null) {
            try {
                Thread.sleep(10L);
            } catch (Throwable unused) {
            }
        }
        if (runnableC33083n.f127307a != null) {
            throw runnableC33083n.f127307a;
        }
    }

    /* renamed from: m */
    public void m134354m(InterfaceC33071b interfaceC33071b) {
        this.f127258f = interfaceC33071b;
    }

    /* renamed from: n */
    public void m134355n(InterfaceC33087r interfaceC33087r) {
        this.f127259g = interfaceC33087r;
    }

    /* renamed from: q */
    public final boolean m134356q() {
        return (this.f127255c == null || this.f127257e == null) ? false : true;
    }

    /* renamed from: t */
    public void m134358t() throws InterruptedException {
        try {
            m134351u(this.f127255c);
            ((C33076g) this.f127258f).m134381a();
            Thread thread = this.f127257e;
            if (thread != null) {
                thread.join();
            }
        } catch (Exception e11) {
            f127251k.log(Level.SEVERE, "Could not stopReceiver all connections", (Throwable) e11);
        }
    }

    /* renamed from: r */
    public boolean m134357r(Response response) {
        if (response.m134364g() != null && response.m134364g().toLowerCase().contains("text/")) {
            return true;
        }
        return false;
    }
}
