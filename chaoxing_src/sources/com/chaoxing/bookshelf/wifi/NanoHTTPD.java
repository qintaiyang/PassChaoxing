package com.chaoxing.bookshelf.wifi;

import anet.channel.util.HttpConstant;
import com.baidu.platform.comapi.UIMsg;
import com.danikula.videocache.C25467i;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.PushbackInputStream;
import java.io.UnsupportedEncodingException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URLDecoder;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.TimeZone;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public abstract class NanoHTTPD {

    /* renamed from: i */
    public static final int f20778i = 30000;

    /* renamed from: j */
    public static final String f20779j = "text/plain";

    /* renamed from: k */
    public static final String f20780k = "text/html";

    /* renamed from: l */
    public static final String f20781l = "NanoHttpd.QUERY_STRING";

    /* renamed from: a */
    public final String f20782a;

    /* renamed from: b */
    public final int f20783b;

    /* renamed from: c */
    public ServerSocket f20784c;

    /* renamed from: e */
    public Thread f20786e;

    /* renamed from: f */
    public InterfaceC6683a f20787f;

    /* renamed from: h */
    public InterfaceC6674b f20789h;

    /* renamed from: d */
    public Set<Socket> f20785d = new HashSet();

    /* renamed from: g */
    public boolean f20788g = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Response {

        /* renamed from: a */
        public Status f20790a;

        /* renamed from: b */
        public String f20791b;

        /* renamed from: c */
        public InputStream f20792c;

        /* renamed from: d */
        public Map<String, String> f20793d;

        /* renamed from: e */
        public Method f20794e;

        /* renamed from: f */
        public boolean f20795f;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public enum Status {
            OK(200, "OK"),
            CREATED(201, "Created"),
            ACCEPTED(202, "Accepted"),
            NO_CONTENT(204, "No Content"),
            PARTIAL_CONTENT(206, "Partial Content"),
            REDIRECT(301, "Moved Permanently"),
            NOT_MODIFIED(304, "Not Modified"),
            BAD_REQUEST(400, "Bad Request"),
            UNAUTHORIZED(401, "Unauthorized"),
            FORBIDDEN(403, "Forbidden"),
            NOT_FOUND(404, "Not Found"),
            METHOD_NOT_ALLOWED(405, "Method Not Allowed"),
            RANGE_NOT_SATISFIABLE(416, "Requested Range Not Satisfiable"),
            INTERNAL_ERROR(500, "Internal Server Error");

            private final String description;
            private final int requestStatus;

            public String getDescription() {
                return "" + this.requestStatus + " " + this.description;
            }

            public int getRequestStatus() {
                return this.requestStatus;
            }

            Status(int requestStatus, String description) {
                this.requestStatus = requestStatus;
                this.description = description;
            }
        }

        public Response(String msg) {
            this(Status.OK, "text/html", msg);
        }

        public Response(Status status, String mimeType, InputStream data) {
            this.f20793d = new HashMap();
            this.f20790a = status;
            this.f20791b = mimeType;
            this.f20792c = data;
        }

        /* renamed from: b */
        public void m24378b(String name, String value) {
            this.f20793d.put(name, value);
        }

        /* renamed from: c */
        public InputStream m24379c() {
            return this.f20792c;
        }

        /* renamed from: d */
        public String m24380d() {
            return this.f20791b;
        }

        /* renamed from: e */
        public Method m24381e() {
            return this.f20794e;
        }

        /* renamed from: f */
        public Status m24382f() {
            return this.f20790a;
        }

        /* renamed from: g */
        public final void m24383g(OutputStream outputStream) throws IOException {
            String str = this.f20791b;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("E, d MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            try {
                if (this.f20790a == null) {
                    throw new Error("sendResponse(): Status can't be null.");
                }
                PrintWriter printWriter = new PrintWriter(outputStream);
                printWriter.print("HTTP/1.1 " + this.f20790a.getDescription() + " \r\n");
                if (str != null) {
                    printWriter.print("Content-Type: " + str + "\r\n");
                }
                Map<String, String> map = this.f20793d;
                if (map == null || map.get("Date") == null) {
                    printWriter.print("Date: " + simpleDateFormat.format(new Date()) + "\r\n");
                }
                Map<String, String> map2 = this.f20793d;
                if (map2 != null) {
                    for (String str2 : map2.keySet()) {
                        printWriter.print(str2 + ": " + this.f20793d.get(str2) + "\r\n");
                    }
                }
                printWriter.print("Connection: keep-alive\r\n");
                if (this.f20794e == Method.HEAD || !this.f20795f) {
                    m24385i(outputStream, printWriter);
                } else {
                    m24384h(outputStream, printWriter);
                }
                outputStream.flush();
                NanoHTTPD.m24360l(this.f20792c);
            } catch (IOException unused) {
            }
        }

        /* renamed from: h */
        public final void m24384h(OutputStream outputStream, PrintWriter pw2) throws IOException {
            pw2.print("Transfer-Encoding: chunked\r\n");
            pw2.print("\r\n");
            pw2.flush();
            byte[] bytes = "\r\n".getBytes();
            byte[] bArr = new byte[16384];
            while (true) {
                int i11 = this.f20792c.read(bArr);
                if (i11 <= 0) {
                    outputStream.write(String.format("0\r\n\r\n", new Object[0]).getBytes());
                    return;
                } else {
                    outputStream.write(String.format("%x\r\n", Integer.valueOf(i11)).getBytes());
                    outputStream.write(bArr, 0, i11);
                    outputStream.write(bytes);
                }
            }
        }

        /* renamed from: i */
        public final void m24385i(OutputStream outputStream, PrintWriter pw2) throws IOException {
            InputStream inputStream = this.f20792c;
            int iAvailable = inputStream != null ? inputStream.available() : 0;
            pw2.print("Content-Length: " + iAvailable + "\r\n");
            pw2.print("\r\n");
            pw2.flush();
            if (this.f20794e == Method.HEAD || this.f20792c == null) {
                return;
            }
            byte[] bArr = new byte[16384];
            while (iAvailable > 0) {
                int i11 = this.f20792c.read(bArr, 0, iAvailable > 16384 ? 16384 : iAvailable);
                if (i11 <= 0) {
                    return;
                }
                outputStream.write(bArr, 0, i11);
                iAvailable -= i11;
            }
        }

        /* renamed from: j */
        public void m24386j(boolean chunkedTransfer) {
            this.f20795f = chunkedTransfer;
        }

        /* renamed from: k */
        public void m24387k(InputStream data) {
            this.f20792c = data;
        }

        /* renamed from: l */
        public void m24388l(String mimeType) {
            this.f20791b = mimeType;
        }

        /* renamed from: m */
        public void m24389m(Method requestMethod) {
            this.f20794e = requestMethod;
        }

        /* renamed from: n */
        public void m24390n(Status status) {
            this.f20790a = status;
        }

        public Response(Status status, String mimeType, String txt) {
            ByteArrayInputStream byteArrayInputStream;
            this.f20793d = new HashMap();
            this.f20790a = status;
            this.f20791b = mimeType;
            if (txt != null) {
                try {
                    byteArrayInputStream = new ByteArrayInputStream(txt.getBytes("UTF-8"));
                } catch (UnsupportedEncodingException e11) {
                    e11.printStackTrace();
                    return;
                }
            } else {
                byteArrayInputStream = null;
            }
            this.f20792c = byteArrayInputStream;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static final class ResponseException extends Exception {
        private static final long serialVersionUID = 1;
        private final Response.Status status;

        public ResponseException(Response.Status status, String message) {
            super(message);
            this.status = status;
        }

        public Response.Status getStatus() {
            return this.status;
        }

        public ResponseException(Response.Status status, String message, Exception e11) {
            super(message, e11);
            this.status = status;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$a */
    public class RunnableC6673a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$a$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ Socket val$finalAccept;
            final /* synthetic */ InputStream val$inputStream;

            public a(final Socket val$finalAccept, final InputStream val$inputStream) {
                this.val$finalAccept = val$finalAccept;
                this.val$inputStream = val$inputStream;
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                OutputStream outputStream = null;
                try {
                    try {
                        outputStream = this.val$finalAccept.getOutputStream();
                        C6678f c6678f = NanoHTTPD.this.new C6678f(this.val$inputStream, outputStream, this.val$finalAccept.getInetAddress());
                        while (!this.val$finalAccept.isClosed()) {
                            NanoHTTPD nanoHTTPD = NanoHTTPD.this;
                            if (!nanoHTTPD.f20788g) {
                                nanoHTTPD.f20787f.mo24454f5();
                                NanoHTTPD.this.f20788g = true;
                            }
                            c6678f.execute();
                        }
                    } catch (Exception e11) {
                        if (!(e11 instanceof SocketException) || !"NanoHttpd Shutdown".equals(e11.getMessage())) {
                            e11.printStackTrace();
                        }
                    }
                    NanoHTTPD.m24360l(outputStream);
                    NanoHTTPD.m24360l(this.val$inputStream);
                    NanoHTTPD.m24362n(this.val$finalAccept);
                    NanoHTTPD.this.m24375t(this.val$finalAccept);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Throwable th2) {
                    NanoHTTPD.m24360l(outputStream);
                    NanoHTTPD.m24360l(this.val$inputStream);
                    NanoHTTPD.m24362n(this.val$finalAccept);
                    NanoHTTPD.this.m24375t(this.val$finalAccept);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
        }

        public RunnableC6673a() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            NBSRunnableInstrumentation.preRunMethod(this);
            do {
                try {
                    Socket socketAccept = NanoHTTPD.this.f20784c.accept();
                    NanoHTTPD.this.m24369k(socketAccept);
                    socketAccept.setSoTimeout(30000);
                    NanoHTTPD.this.f20789h.mo24391a(new a(socketAccept, socketAccept.getInputStream()));
                } catch (IOException unused) {
                }
            } while (!NanoHTTPD.this.f20784c.isClosed());
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$b */
    public interface InterfaceC6674b {
        /* renamed from: a */
        void mo24391a(Runnable code);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$c */
    public static class C6675c {

        /* renamed from: a */
        public String f20797a;

        /* renamed from: b */
        public String f20798b;

        /* renamed from: c */
        public String f20799c;

        public C6675c(String name, String value, String expires) {
            this.f20797a = name;
            this.f20798b = value;
            this.f20799c = expires;
        }

        /* renamed from: a */
        public String m24393a() {
            return String.format("%s=%s; expires=%s", this.f20797a, this.f20798b, this.f20799c);
        }

        /* renamed from: b */
        public static String m24392b(int days) {
            Calendar calendar = Calendar.getInstance();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss z", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("GMT"));
            calendar.add(5, days);
            return simpleDateFormat.format(calendar.getTime());
        }

        public C6675c(String name, String value) {
            this(name, value, 30);
        }

        public C6675c(String name, String value, int numDays) {
            this.f20797a = name;
            this.f20798b = value;
            this.f20799c = m24392b(numDays);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$d */
    public class C6676d implements Iterable<String> {

        /* renamed from: a */
        public HashMap<String, String> f20800a = new HashMap<>();

        /* renamed from: b */
        public ArrayList<C6675c> f20801b = new ArrayList<>();

        public C6676d(Map<String, String> httpHeaders) {
            String str = httpHeaders.get("cookie");
            if (str != null) {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.trim().split("=");
                    if (strArrSplit.length == 2) {
                        this.f20800a.put(strArrSplit[0], strArrSplit[1]);
                    }
                }
            }
        }

        /* renamed from: a */
        public void m24394a(String name) {
            m24397e(name, "-delete-", -30);
        }

        /* renamed from: c */
        public String m24395c(String name) {
            return this.f20800a.get(name);
        }

        /* renamed from: d */
        public void m24396d(C6675c cookie) {
            this.f20801b.add(cookie);
        }

        /* renamed from: e */
        public void m24397e(String name, String value, int expires) {
            this.f20801b.add(new C6675c(name, value, C6675c.m24392b(expires)));
        }

        /* renamed from: f */
        public void m24398f(Response response) {
            Iterator<C6675c> it = this.f20801b.iterator();
            while (it.hasNext()) {
                response.m24378b(HttpConstant.SET_COOKIE, it.next().m24393a());
            }
        }

        @Override // java.lang.Iterable
        public Iterator<String> iterator() {
            return this.f20800a.keySet().iterator();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$e */
    public static class C6677e implements InterfaceC6674b {

        /* renamed from: a */
        public long f20803a;

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6674b
        /* renamed from: a */
        public void mo24391a(Runnable code) {
            this.f20803a++;
            Thread thread = new Thread(code);
            thread.setDaemon(true);
            thread.setName("NanoHttpd Request Processor (#" + this.f20803a + ")");
            thread.start();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$f */
    public class C6678f implements InterfaceC6679g {

        /* renamed from: m */
        public static final int f20804m = 8192;

        /* renamed from: a */
        public final OutputStream f20805a;

        /* renamed from: b */
        public PushbackInputStream f20806b;

        /* renamed from: c */
        public int f20807c;

        /* renamed from: d */
        public int f20808d;

        /* renamed from: e */
        public String f20809e;

        /* renamed from: f */
        public Method f20810f;

        /* renamed from: g */
        public Map<String, String> f20811g;

        /* renamed from: h */
        public Map<String, String> f20812h;

        /* renamed from: i */
        public C6676d f20813i;

        /* renamed from: j */
        public String f20814j;

        /* renamed from: k */
        public InterfaceC6683a f20815k;

        public C6678f(InputStream inputStream, OutputStream outputStream) {
            this.f20806b = new PushbackInputStream(inputStream, 8192);
            this.f20805a = outputStream;
        }

        /* renamed from: f */
        public final int m24404f(final byte[] buf, int rlen) {
            int i11 = 0;
            while (true) {
                int i12 = i11 + 3;
                if (i12 >= rlen) {
                    return 0;
                }
                if (buf[i11] == 13 && buf[i11 + 1] == 10 && buf[i11 + 2] == 13 && buf[i12] == 10) {
                    return i11 + 4;
                }
                i11++;
            }
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        /* renamed from: a */
        public final Map<String, String> mo24399a() {
            return this.f20812h;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        /* renamed from: b */
        public final Map<String, String> mo24400b() {
            return this.f20811g;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        /* renamed from: c */
        public String mo24401c() {
            return this.f20814j;
        }

        /* renamed from: e */
        public final void m24403e(String parms, Map<String, String> p11) {
            if (parms == null) {
                this.f20814j = "";
                return;
            }
            this.f20814j = parms;
            StringTokenizer stringTokenizer = new StringTokenizer(parms, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                if (iIndexOf >= 0) {
                    p11.put(NanoHTTPD.this.m24366h(strNextToken.substring(0, iIndexOf)).trim(), NanoHTTPD.this.m24366h(strNextToken.substring(iIndexOf + 1)));
                } else {
                    p11.put(NanoHTTPD.this.m24366h(strNextToken).trim(), "");
                }
            }
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        public void execute() throws IOException {
            try {
                try {
                    byte[] bArr = new byte[8192];
                    this.f20807c = 0;
                    this.f20808d = 0;
                    try {
                        int i11 = this.f20806b.read(bArr, 0, 8192);
                        if (i11 == -1) {
                            NanoHTTPD.m24360l(this.f20806b);
                            NanoHTTPD.m24360l(this.f20805a);
                            throw new SocketException("NanoHttpd Shutdown");
                        }
                        while (i11 > 0) {
                            int i12 = this.f20808d + i11;
                            this.f20808d = i12;
                            int iM24404f = m24404f(bArr, i12);
                            this.f20807c = iM24404f;
                            if (iM24404f > 0) {
                                break;
                            }
                            PushbackInputStream pushbackInputStream = this.f20806b;
                            int i13 = this.f20808d;
                            i11 = pushbackInputStream.read(bArr, i13, 8192 - i13);
                        }
                        int i14 = this.f20807c;
                        int i15 = this.f20808d;
                        if (i14 < i15) {
                            this.f20806b.unread(bArr, i14, i15 - i14);
                        }
                        this.f20811g = new HashMap();
                        if (this.f20812h == null) {
                            this.f20812h = new HashMap();
                        }
                        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(bArr, 0, this.f20808d)));
                        HashMap map = new HashMap();
                        m24402d(bufferedReader, map, this.f20811g, this.f20812h);
                        Method methodLookup = Method.lookup(map.get("method"));
                        this.f20810f = methodLookup;
                        if (methodLookup == null) {
                            throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error.");
                        }
                        this.f20809e = map.get("uri");
                        this.f20813i = NanoHTTPD.this.new C6676d(this.f20812h);
                        Response responseMo24370o = NanoHTTPD.this.mo24370o(this);
                        if (responseMo24370o == null) {
                            throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: Serve() returned a null response.");
                        }
                        this.f20813i.m24398f(responseMo24370o);
                        responseMo24370o.m24389m(this.f20810f);
                        responseMo24370o.m24383g(this.f20805a);
                    } catch (Exception unused) {
                        NanoHTTPD.m24360l(this.f20806b);
                        NanoHTTPD.m24360l(this.f20805a);
                        throw new SocketException("NanoHttpd Shutdown");
                    }
                } finally {
                }
            } catch (ResponseException e11) {
                new Response(e11.getStatus(), "text/plain", e11.getMessage()).m24383g(this.f20805a);
                NanoHTTPD.m24360l(this.f20805a);
            } catch (SocketException e12) {
                throw e12;
            } catch (SocketTimeoutException e13) {
                throw e13;
            } catch (IOException e14) {
                new Response(Response.Status.INTERNAL_ERROR, "text/plain", "SERVER INTERNAL ERROR: IOException: " + e14.getMessage()).m24383g(this.f20805a);
                NanoHTTPD.m24360l(this.f20805a);
            }
        }

        /* renamed from: g */
        public InterfaceC6683a m24405g() {
            return this.f20815k;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        public C6676d getCookies() {
            return this.f20813i;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        public final InputStream getInputStream() {
            return this.f20806b;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        public final Method getMethod() {
            return this.f20810f;
        }

        @Override // com.chaoxing.bookshelf.wifi.NanoHTTPD.InterfaceC6679g
        public final String getUri() {
            return this.f20809e;
        }

        /* renamed from: h */
        public void m24406h(InterfaceC6683a serverListener) {
            this.f20815k = serverListener;
        }

        /* renamed from: d */
        public final void m24402d(BufferedReader in2, Map<String, String> pre, Map<String, String> parms, Map<String, String> headers) throws ResponseException, IOException {
            String strM24366h;
            try {
                String line = in2.readLine();
                if (line == null) {
                    return;
                }
                StringTokenizer stringTokenizer = new StringTokenizer(line);
                if (stringTokenizer.hasMoreTokens()) {
                    pre.put("method", stringTokenizer.nextToken());
                    if (stringTokenizer.hasMoreTokens()) {
                        String strNextToken = stringTokenizer.nextToken();
                        int iIndexOf = strNextToken.indexOf(63);
                        if (iIndexOf >= 0) {
                            m24403e(strNextToken.substring(iIndexOf + 1), parms);
                            strM24366h = NanoHTTPD.this.m24366h(strNextToken.substring(0, iIndexOf));
                        } else {
                            strM24366h = NanoHTTPD.this.m24366h(strNextToken);
                        }
                        if (stringTokenizer.hasMoreTokens()) {
                            String line2 = in2.readLine();
                            while (line2 != null && line2.trim().length() > 0) {
                                int iIndexOf2 = line2.indexOf(58);
                                if (iIndexOf2 >= 0) {
                                    headers.put(line2.substring(0, iIndexOf2).trim().toLowerCase(Locale.US), line2.substring(iIndexOf2 + 1).trim());
                                }
                                line2 = in2.readLine();
                            }
                        }
                        pre.put("uri", strM24366h);
                        return;
                    }
                    throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Missing URI. Usage: GET /example/file.html");
                }
                throw new ResponseException(Response.Status.BAD_REQUEST, "BAD REQUEST: Syntax error. Usage: GET /example/file.html");
            } catch (IOException e11) {
                throw new ResponseException(Response.Status.INTERNAL_ERROR, "SERVER INTERNAL ERROR: IOException: " + e11.getMessage(), e11);
            }
        }

        public C6678f(InputStream inputStream, OutputStream outputStream, InetAddress inetAddress) {
            String string;
            this.f20806b = new PushbackInputStream(inputStream, 8192);
            this.f20805a = outputStream;
            if (!inetAddress.isLoopbackAddress() && !inetAddress.isAnyLocalAddress()) {
                string = inetAddress.getHostAddress().toString();
            } else {
                string = C25467i.f97028i;
            }
            HashMap map = new HashMap();
            this.f20812h = map;
            map.put("remote-addr", string);
            this.f20812h.put("http-client-ip", string);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.bookshelf.wifi.NanoHTTPD$g */
    public interface InterfaceC6679g {
        /* renamed from: a */
        Map<String, String> mo24399a();

        /* renamed from: b */
        Map<String, String> mo24400b();

        /* renamed from: c */
        String mo24401c();

        void execute() throws IOException;

        C6676d getCookies();

        InputStream getInputStream();

        Method getMethod();

        String getUri();
    }

    /* renamed from: e */
    public synchronized void m24363e() {
        Iterator<Socket> it = this.f20785d.iterator();
        while (it.hasNext()) {
            m24362n(it.next());
        }
    }

    /* renamed from: k */
    public synchronized void m24369k(Socket socket) {
        this.f20785d.add(socket);
    }

    /* renamed from: o */
    public abstract Response mo24370o(InterfaceC6679g session);

    /* renamed from: t */
    public synchronized void m24375t(Socket socket) {
        this.f20785d.remove(socket);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum Method {
        GET,
        PUT,
        POST,
        DELETE,
        HEAD,
        OPTIONS;

        public static Method lookup(String method) {
            for (Method method2 : values()) {
                if (method2.toString().equalsIgnoreCase(method)) {
                    return method2;
                }
            }
            return null;
        }
    }

    /* renamed from: l */
    public static final void m24360l(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: m */
    public static final void m24361m(ServerSocket closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: n */
    public static final void m24362n(Socket closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.getInputStream().close();
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: f */
    public Map<String, List<String>> m24364f(String queryString) {
        HashMap map = new HashMap();
        if (queryString != null) {
            StringTokenizer stringTokenizer = new StringTokenizer(queryString, "&");
            while (stringTokenizer.hasMoreTokens()) {
                String strNextToken = stringTokenizer.nextToken();
                int iIndexOf = strNextToken.indexOf(61);
                String strTrim = (iIndexOf >= 0 ? m24366h(strNextToken.substring(0, iIndexOf)) : m24366h(strNextToken)).trim();
                if (!map.containsKey(strTrim)) {
                    map.put(strTrim, new ArrayList());
                }
                String strM24366h = iIndexOf >= 0 ? m24366h(strNextToken.substring(iIndexOf + 1)) : null;
                if (strM24366h != null) {
                    ((List) map.get(strTrim)).add(strM24366h);
                }
            }
        }
        return map;
    }

    /* renamed from: g */
    public Map<String, List<String>> m24365g(Map<String, String> parms) {
        return m24364f(parms.get(f20781l));
    }

    /* renamed from: h */
    public String m24366h(String str) {
        try {
            return URLDecoder.decode(str, "UTF8");
        } catch (UnsupportedEncodingException unused) {
            return null;
        }
    }

    /* renamed from: i */
    public final int m24367i() {
        ServerSocket serverSocket = this.f20784c;
        if (serverSocket == null) {
            return -1;
        }
        return serverSocket.getLocalPort();
    }

    @Deprecated
    /* renamed from: p */
    public Response m24371p(String uri, Method method, Map<String, String> headers, Map<String, String> parms, Map<String, String> files) {
        return new Response(Response.Status.NOT_FOUND, "text/plain", "Not Found");
    }

    /* renamed from: q */
    public void m24372q(InterfaceC6674b asyncRunner) {
        this.f20789h = asyncRunner;
    }

    /* renamed from: r */
    public void m24373r() throws IOException {
        ServerSocket serverSocket = new ServerSocket();
        this.f20784c = serverSocket;
        serverSocket.bind(this.f20782a != null ? new InetSocketAddress(this.f20782a, UIMsg.MsgDefine.MSG_BASE_VOICESEARCH_STATE) : new InetSocketAddress(UIMsg.MsgDefine.MSG_BASE_VOICESEARCH_STATE));
        this.f20787f.mo24452X3(UIMsg.MsgDefine.MSG_BASE_VOICESEARCH_STATE);
        Thread thread = new Thread(new RunnableC6673a());
        this.f20786e = thread;
        thread.setDaemon(true);
        this.f20786e.setName("NanoHttpd Main Listener");
        this.f20786e.start();
    }

    /* renamed from: s */
    public void m24374s() throws InterruptedException {
        try {
            m24361m(this.f20784c);
            m24363e();
            this.f20786e.join();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: u */
    public final boolean m24376u() {
        return (this.f20784c == null || this.f20786e == null) ? false : true;
    }

    public NanoHTTPD(String hostname, int port, InterfaceC6683a serverListener) {
        this.f20782a = hostname;
        this.f20783b = port;
        this.f20787f = serverListener;
        m24372q(new C6677e());
    }

    /* renamed from: j */
    public final boolean m24368j() {
        if (m24376u() && !this.f20784c.isClosed() && this.f20786e.isAlive()) {
            return true;
        }
        return false;
    }
}
