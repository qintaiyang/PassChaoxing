package io.socket.engineio.client;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.socket.emitter.Emitter;
import io.socket.engineio.parser.Packet;
import io.socket.engineio.parser.Parser;
import io.socket.thread.EventThread;
import io.socket.utf8.UTF8Exception;
import java.net.Proxy;
import java.util.Map;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class Transport extends Emitter {
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_DRAIN = "drain";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_REQUEST_HEADERS = "requestHeaders";
    public static final String EVENT_RESPONSE_HEADERS = "responseHeaders";
    protected String hostname;
    protected HostnameVerifier hostnameVerifier;
    public String name;
    protected String path;
    protected int port;
    protected Proxy proxy;
    protected String proxyLogin;
    protected String proxyPassword;
    public Map<String, String> query;
    protected ReadyState readyState;
    protected boolean secure;
    protected Socket socket;
    protected SSLContext sslContext;
    protected String timestampParam;
    protected boolean timestampRequests;
    public boolean writable;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Options {
        public String hostname;
        public HostnameVerifier hostnameVerifier;
        public String path;
        public Proxy proxy;
        public String proxyLogin;
        public String proxyPassword;
        public Map<String, String> query;
        public boolean secure;
        protected Socket socket;
        public SSLContext sslContext;
        public String timestampParam;
        public boolean timestampRequests;
        public int port = -1;
        public int policyPort = -1;
    }

    public abstract void doClose();

    public abstract void doOpen();

    public void onData(String str) {
        onPacket(Parser.decodePacket(str));
    }

    public void onPacket(Packet packet) {
        emit("packet", packet);
    }

    public abstract void write(Packet[] packetArr) throws UTF8Exception;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReadyState {
        OPENING,
        OPEN,
        CLOSED,
        PAUSED;

        @Override // java.lang.Enum
        public String toString() {
            return super.toString().toLowerCase();
        }
    }

    public Transport close() {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Transport.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Transport transport = Transport.this;
                ReadyState readyState = transport.readyState;
                if (readyState == ReadyState.OPENING || readyState == ReadyState.OPEN) {
                    transport.doClose();
                    Transport.this.onClose();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public void onClose() {
        this.readyState = ReadyState.CLOSED;
        emit("close", new Object[0]);
    }

    public void onData(byte[] bArr) {
        onPacket(Parser.decodePacket(bArr));
    }

    public Transport onError(String str, Exception exc) {
        emit("error", new EngineIOException(str, exc));
        return this;
    }

    public void onOpen() {
        this.readyState = ReadyState.OPEN;
        this.writable = true;
        emit("open", new Object[0]);
    }

    public Transport open() {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Transport.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Transport transport = Transport.this;
                ReadyState readyState = transport.readyState;
                if (readyState == ReadyState.CLOSED || readyState == null) {
                    transport.readyState = ReadyState.OPENING;
                    transport.doOpen();
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public void send(final Packet[] packetArr) {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Transport.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Transport transport = Transport.this;
                if (transport.readyState == ReadyState.OPEN) {
                    try {
                        transport.write(packetArr);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } catch (UTF8Exception e11) {
                        RuntimeException runtimeException = new RuntimeException(e11);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw runtimeException;
                    }
                }
                RuntimeException runtimeException2 = new RuntimeException("Transport not open");
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw runtimeException2;
            }
        });
    }

    public Transport(Options options) {
        this.path = options.path;
        this.hostname = options.hostname;
        this.port = options.port;
        this.secure = options.secure;
        this.query = options.query;
        this.timestampParam = options.timestampParam;
        this.timestampRequests = options.timestampRequests;
        this.sslContext = options.sslContext;
        this.socket = options.socket;
        this.hostnameVerifier = options.hostnameVerifier;
        this.proxy = options.proxy;
        this.proxyLogin = options.proxyLogin;
        this.proxyPassword = options.proxyPassword;
    }
}
