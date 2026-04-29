package io.socket.engineio.client.transports;

import com.networkbench.agent.impl.instrumentation.NBSInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Transport;
import io.socket.thread.EventThread;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class PollingXHR extends Polling {
    private static final Logger logger = Logger.getLogger(PollingXHR.class.getName());

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static class Request extends Emitter {
        public static final String EVENT_DATA = "data";
        public static final String EVENT_ERROR = "error";
        public static final String EVENT_REQUEST_HEADERS = "requestHeaders";
        public static final String EVENT_RESPONSE_HEADERS = "responseHeaders";
        public static final String EVENT_SUCCESS = "success";
        private byte[] data;
        private HostnameVerifier hostnameVerifier;
        private String method;
        private Proxy proxy;
        private SSLContext sslContext;
        private String uri;
        private HttpURLConnection xhr;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        public static class Options {
            public byte[] data;
            public HostnameVerifier hostnameVerifier;
            public String method;
            public Proxy proxy;
            public SSLContext sslContext;
            public String uri;
        }

        private void onData(String str) {
            emit("data", str);
            onSuccess();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onError(Exception exc) {
            emit("error", exc);
        }

        private void onRequestHeaders(Map<String, List<String>> map) {
            emit("requestHeaders", map);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onResponseHeaders(Map<String, List<String>> map) {
            emit("responseHeaders", map);
        }

        private void onSuccess() {
            emit("success", new Object[0]);
        }

        private void cleanup() {
            HttpURLConnection httpURLConnection = this.xhr;
            if (httpURLConnection == null) {
                return;
            }
            httpURLConnection.disconnect();
            this.xhr = null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:58:0x00a1 A[EXC_TOP_SPLITTER, PHI: r1 r2
  0x00a1: PHI (r1v7 java.io.BufferedInputStream) = (r1v5 java.io.BufferedInputStream), (r1v8 java.io.BufferedInputStream) binds: [B:45:0x00b2, B:37:0x009f] A[DONT_GENERATE, DONT_INLINE]
  0x00a1: PHI (r2v7 ??) = (r2v6 ??), (r2v10 ??) binds: [B:45:0x00b2, B:37:0x009f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:60:0x00ad A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00bf A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:67:0x009a A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:69:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:71:0x00a4 A[PHI: r1
  0x00a4: PHI (r1v6 java.io.BufferedInputStream) = (r1v7 java.io.BufferedInputStream), (r1v8 java.io.BufferedInputStream) binds: [B:38:0x00a1, B:37:0x009f] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r2v1 */
        /* JADX WARN: Type inference failed for: r2v10 */
        /* JADX WARN: Type inference failed for: r2v14 */
        /* JADX WARN: Type inference failed for: r2v16 */
        /* JADX WARN: Type inference failed for: r2v20 */
        /* JADX WARN: Type inference failed for: r2v21 */
        /* JADX WARN: Type inference failed for: r2v22 */
        /* JADX WARN: Type inference failed for: r2v23 */
        /* JADX WARN: Type inference failed for: r2v3 */
        /* JADX WARN: Type inference failed for: r2v4, types: [java.io.BufferedReader] */
        /* JADX WARN: Type inference failed for: r2v5 */
        /* JADX WARN: Type inference failed for: r2v6 */
        /* JADX WARN: Type inference failed for: r2v7, types: [java.io.BufferedReader] */
        /* JADX WARN: Type inference failed for: r2v9, types: [java.io.BufferedReader] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x00b2 -> B:58:0x00a1). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onLoad() throws Throwable {
            Throwable th2;
            ?? r22;
            IOException e11;
            ?? bufferedReader;
            BufferedInputStream bufferedInputStream = null;
            try {
            } catch (IOException e12) {
                e11 = e12;
                bufferedReader = bufferedInputStream;
            } catch (Throwable th3) {
                th2 = th3;
                r22 = bufferedInputStream;
            }
            if ("application/octet-stream".equalsIgnoreCase(this.xhr.getContentType())) {
                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(this.xhr.getInputStream());
                try {
                    ArrayList arrayList = new ArrayList();
                    byte[] bArr = new byte[1024];
                    int i11 = 0;
                    while (true) {
                        int i12 = bufferedInputStream2.read(bArr);
                        if (i12 <= 0) {
                            break;
                        }
                        byte[] bArr2 = new byte[i12];
                        System.arraycopy(bArr, 0, bArr2, 0, i12);
                        arrayList.add(bArr2);
                        i11 += i12;
                    }
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(i11);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        byteBufferAllocate.put((byte[]) it.next());
                    }
                    onData(byteBufferAllocate.array());
                    bufferedReader = 0;
                    bufferedInputStream = bufferedInputStream2;
                    if (bufferedInputStream != null) {
                        try {
                            bufferedInputStream.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException e13) {
                    bufferedInputStream = bufferedInputStream2;
                    e11 = e13;
                    bufferedReader = 0;
                    onError(e11);
                    if (bufferedInputStream != null) {
                    }
                    if (bufferedReader != 0) {
                    }
                    cleanup();
                } catch (Throwable th4) {
                    bufferedInputStream = bufferedInputStream2;
                    th2 = th4;
                    r22 = 0;
                    if (bufferedInputStream != null) {
                    }
                    if (r22 != 0) {
                    }
                    cleanup();
                    throw th2;
                }
                if (bufferedReader == 0) {
                    try {
                        bufferedReader.close();
                    } catch (IOException unused2) {
                    }
                }
            } else {
                StringBuilder sb2 = new StringBuilder();
                bufferedReader = new BufferedReader(new InputStreamReader(this.xhr.getInputStream()));
                while (true) {
                    try {
                        try {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            } else {
                                sb2.append(line);
                            }
                        } catch (IOException e14) {
                            e11 = e14;
                            bufferedReader = bufferedReader;
                            onError(e11);
                            if (bufferedInputStream != null) {
                                try {
                                    bufferedInputStream.close();
                                } catch (IOException unused3) {
                                }
                            }
                            if (bufferedReader != 0) {
                            }
                            cleanup();
                        }
                    } catch (Throwable th5) {
                        th2 = th5;
                        r22 = bufferedReader;
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (r22 != 0) {
                            try {
                                r22.close();
                            } catch (IOException unused5) {
                            }
                        }
                        cleanup();
                        throw th2;
                    }
                }
                onData(sb2.toString());
                bufferedReader = bufferedReader;
                if (bufferedInputStream != null) {
                }
                if (bufferedReader == 0) {
                }
            }
            cleanup();
        }

        public Request(Options options) {
            String str = options.method;
            this.method = str == null ? "GET" : str;
            this.uri = options.uri;
            this.data = options.data;
            this.sslContext = options.sslContext;
            this.hostnameVerifier = options.hostnameVerifier;
            this.proxy = options.proxy;
        }

        private void onData(byte[] bArr) {
            emit("data", bArr);
            onSuccess();
        }

        public void create() throws ProtocolException {
            HttpURLConnection httpURLConnection;
            try {
                PollingXHR.logger.fine(String.format("xhr open %s: %s", this.method, this.uri));
                URL url = new URL(this.uri);
                Proxy proxy = this.proxy;
                if (proxy != null) {
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnectionWithProxy(url.openConnection(proxy));
                } else {
                    httpURLConnection = (HttpURLConnection) NBSInstrumentation.openConnection(url.openConnection());
                }
                this.xhr = httpURLConnection;
                httpURLConnection.setRequestMethod(this.method);
                this.xhr.setConnectTimeout(10000);
                HttpURLConnection httpURLConnection2 = this.xhr;
                if (httpURLConnection2 instanceof HttpsURLConnection) {
                    SSLContext sSLContext = this.sslContext;
                    if (sSLContext != null) {
                        ((HttpsURLConnection) httpURLConnection2).setSSLSocketFactory(sSLContext.getSocketFactory());
                    }
                    HostnameVerifier hostnameVerifier = this.hostnameVerifier;
                    if (hostnameVerifier != null) {
                        ((HttpsURLConnection) this.xhr).setHostnameVerifier(hostnameVerifier);
                    }
                }
                TreeMap treeMap = new TreeMap(String.CASE_INSENSITIVE_ORDER);
                if ("POST".equals(this.method)) {
                    this.xhr.setDoOutput(true);
                    treeMap.put("Content-type", new LinkedList(Arrays.asList("application/octet-stream")));
                }
                onRequestHeaders(treeMap);
                for (Map.Entry<String, List<String>> entry : treeMap.entrySet()) {
                    Iterator<String> it = entry.getValue().iterator();
                    while (it.hasNext()) {
                        this.xhr.addRequestProperty(entry.getKey(), it.next());
                    }
                }
                PollingXHR.logger.fine(String.format("sending xhr with url %s | data %s", this.uri, this.data));
                new Thread(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.Request.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
                    
                        if (r1 == null) goto L34;
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
                    
                        r1.close();
                     */
                    /* JADX WARN: Code restructure failed: missing block: B:32:0x0096, code lost:
                    
                        if (r1 == null) goto L34;
                     */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() throws Throwable {
                        BufferedOutputStream bufferedOutputStream;
                        NullPointerException e11;
                        IOException e12;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        BufferedOutputStream bufferedOutputStream2 = null;
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                        }
                        try {
                            try {
                                if (this.data != null) {
                                    Request.this.xhr.setFixedLengthStreamingMode(this.data.length);
                                    bufferedOutputStream = new BufferedOutputStream(Request.this.xhr.getOutputStream());
                                    try {
                                        bufferedOutputStream.write(this.data);
                                        bufferedOutputStream.flush();
                                        bufferedOutputStream2 = bufferedOutputStream;
                                    } catch (IOException e13) {
                                        e12 = e13;
                                        this.onError(e12);
                                    } catch (NullPointerException e14) {
                                        e11 = e14;
                                        this.onError(e11);
                                    }
                                }
                                this.onResponseHeaders(Request.this.xhr.getHeaderFields());
                                int responseCode = Request.this.xhr.getResponseCode();
                                if (200 == responseCode) {
                                    this.onLoad();
                                } else {
                                    this.onError(new IOException(Integer.toString(responseCode)));
                                }
                            } catch (IOException unused) {
                            }
                        } catch (IOException e15) {
                            bufferedOutputStream = null;
                            e12 = e15;
                        } catch (NullPointerException e16) {
                            bufferedOutputStream = null;
                            e11 = e16;
                        } catch (Throwable th3) {
                            th = th3;
                            if (0 != 0) {
                                try {
                                    bufferedOutputStream2.close();
                                } catch (IOException unused2) {
                                }
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th;
                        }
                        if (bufferedOutputStream2 != null) {
                            bufferedOutputStream2.close();
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }).start();
            } catch (IOException e11) {
                onError(e11);
            }
        }
    }

    public Request request() {
        return request(null);
    }

    @Override // io.socket.engineio.client.transports.Polling
    public void doPoll() throws ProtocolException {
        logger.fine("xhr poll");
        Request request = request();
        request.m138814on("data", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.5
            @Override // io.socket.emitter.Emitter.Listener
            public void call(final Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.5.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() throws NumberFormatException {
                        Object obj;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Object[] objArr2 = objArr;
                        if (objArr2.length > 0) {
                            obj = objArr2[0];
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            this.onData((String) obj);
                        } else if (obj instanceof byte[]) {
                            this.onData((byte[]) obj);
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        request.m138814on("error", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.6
            @Override // io.socket.emitter.Emitter.Listener
            public void call(final Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.6.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        Exception exc;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Object[] objArr2 = objArr;
                        if (objArr2.length > 0) {
                            Object obj = objArr2[0];
                            if (obj instanceof Exception) {
                                exc = (Exception) obj;
                            } else {
                                exc = null;
                            }
                        }
                        this.onError("xhr poll error", exc);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        request.create();
    }

    @Override // io.socket.engineio.client.transports.Polling
    public void doWrite(byte[] bArr, final Runnable runnable) throws ProtocolException {
        Request.Options options = new Request.Options();
        options.method = "POST";
        options.data = bArr;
        Request request = request(options);
        request.m138814on("success", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.3
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.3.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        runnable.run();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        request.m138814on("error", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.4
            @Override // io.socket.emitter.Emitter.Listener
            public void call(final Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.4.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0012  */
                    @Override // java.lang.Runnable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public void run() {
                        Exception exc;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Object[] objArr2 = objArr;
                        if (objArr2.length > 0) {
                            Object obj = objArr2[0];
                            if (obj instanceof Exception) {
                                exc = (Exception) obj;
                            } else {
                                exc = null;
                            }
                        }
                        this.onError("xhr post error", exc);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        request.create();
    }

    public Request request(Request.Options options) {
        if (options == null) {
            options = new Request.Options();
        }
        options.uri = uri();
        options.sslContext = this.sslContext;
        options.hostnameVerifier = this.hostnameVerifier;
        options.proxy = this.proxy;
        Request request = new Request(options);
        request.m138814on("requestHeaders", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.2
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.emit("requestHeaders", objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).m138814on("responseHeaders", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.PollingXHR.1
            @Override // io.socket.emitter.Emitter.Listener
            public void call(final Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.PollingXHR.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        this.emit("responseHeaders", objArr[0]);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return request;
    }

    public PollingXHR(Transport.Options options) {
        super(options);
    }
}
