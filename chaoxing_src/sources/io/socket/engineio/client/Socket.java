package io.socket.engineio.client;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.umeng.analytics.pro.C30761bd;
import com.xiaomi.mipush.sdk.Constants;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Transport;
import io.socket.engineio.client.transports.Polling;
import io.socket.engineio.client.transports.PollingXHR;
import io.socket.engineio.client.transports.WebSocket;
import io.socket.engineio.parser.Packet;
import io.socket.parseqs.ParseQS;
import io.socket.thread.EventThread;
import java.net.Proxy;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import org.json.JSONException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Socket extends Emitter {
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_DATA = "data";
    public static final String EVENT_DRAIN = "drain";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_FLUSH = "flush";
    public static final String EVENT_HANDSHAKE = "handshake";
    public static final String EVENT_HEARTBEAT = "heartbeat";
    public static final String EVENT_MESSAGE = "message";
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_PACKET_CREATE = "packetCreate";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    public static final String EVENT_TRANSPORT = "transport";
    public static final String EVENT_UPGRADE = "upgrade";
    public static final String EVENT_UPGRADE_ERROR = "upgradeError";
    public static final String EVENT_UPGRADING = "upgrading";
    private static final String PROBE_ERROR = "probe error";
    public static final int PROTOCOL = 3;
    private static HostnameVerifier defaultHostnameVerifier;
    private static SSLContext defaultSSLContext;
    private static final Logger logger = Logger.getLogger(Socket.class.getName());
    private static boolean priorWebsocketSuccess = false;
    private ScheduledExecutorService heartbeatScheduler;
    String hostname;
    private HostnameVerifier hostnameVerifier;

    /* renamed from: id */
    private String f132273id;
    private final Emitter.Listener onHeartbeatAsListener;
    private String path;
    private long pingInterval;
    private Future pingIntervalTimer;
    private long pingTimeout;
    private Future pingTimeoutTimer;
    private int policyPort;
    int port;
    private int prevBufferLen;
    public Proxy proxy;
    public String proxyLogin;
    public String proxyPassword;
    private Map<String, String> query;
    private ReadyState readyState;
    private boolean rememberUpgrade;
    private boolean secure;
    private SSLContext sslContext;
    private String timestampParam;
    private boolean timestampRequests;
    Transport transport;
    private List<String> transports;
    private boolean upgrade;
    private List<String> upgrades;
    private boolean upgrading;
    LinkedList<Packet> writeBuffer;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: io.socket.engineio.client.Socket$7 */
    public class C349227 implements Emitter.Listener {
        final /* synthetic */ Runnable[] val$cleanup;
        final /* synthetic */ boolean[] val$failed;
        final /* synthetic */ String val$name;
        final /* synthetic */ Socket val$self;
        final /* synthetic */ Transport[] val$transport;

        public C349227(boolean[] zArr, String str, Transport[] transportArr, Socket socket, Runnable[] runnableArr) {
            this.val$failed = zArr;
            this.val$name = str;
            this.val$transport = transportArr;
            this.val$self = socket;
            this.val$cleanup = runnableArr;
        }

        @Override // io.socket.emitter.Emitter.Listener
        public void call(Object... objArr) {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (this.val$failed[0]) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            Socket.logger.fine(String.format("probe transport '%s' opened", this.val$name));
            this.val$transport[0].send(new Packet[]{new Packet("ping", C30761bd.f117880s)});
            this.val$transport[0].once("packet", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.7.1
                @Override // io.socket.emitter.Emitter.Listener
                public void call(Object... objArr2) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C349227.this.val$failed[0]) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    Packet packet = (Packet) objArr2[0];
                    if ("pong".equals(packet.type) && C30761bd.f117880s.equals(packet.data)) {
                        Socket.logger.fine(String.format("probe transport '%s' pong", C349227.this.val$name));
                        C349227.this.val$self.upgrading = true;
                        C349227 c349227 = C349227.this;
                        c349227.val$self.emit(Socket.EVENT_UPGRADING, c349227.val$transport[0]);
                        Transport transport = C349227.this.val$transport[0];
                        if (transport != null) {
                            boolean unused = Socket.priorWebsocketSuccess = WebSocket.NAME.equals(transport.name);
                            Socket.logger.fine(String.format("pausing current transport '%s'", C349227.this.val$self.transport.name));
                            ((Polling) C349227.this.val$self.transport).pause(new Runnable() { // from class: io.socket.engineio.client.Socket.7.1.1
                                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                @Override // java.lang.Runnable
                                public void run() {
                                    NBSRunnableInstrumentation.preRunMethod(this);
                                    C349227 c3492272 = C349227.this;
                                    if (c3492272.val$failed[0]) {
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    if (ReadyState.CLOSED == c3492272.val$self.readyState) {
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return;
                                    }
                                    Socket.logger.fine("changing transport and sending upgrade packet");
                                    C349227.this.val$cleanup[0].run();
                                    C349227 c3492273 = C349227.this;
                                    c3492273.val$self.setTransport(c3492273.val$transport[0]);
                                    C349227.this.val$transport[0].send(new Packet[]{new Packet("upgrade")});
                                    C349227 c3492274 = C349227.this;
                                    c3492274.val$self.emit("upgrade", c3492274.val$transport[0]);
                                    C349227 c3492275 = C349227.this;
                                    c3492275.val$transport[0] = null;
                                    c3492275.val$self.upgrading = false;
                                    C349227.this.val$self.flush();
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            });
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                    } else {
                        Socket.logger.fine(String.format("probe transport '%s' failed", C349227.this.val$name));
                        EngineIOException engineIOException = new EngineIOException(Socket.PROBE_ERROR);
                        C349227 c3492272 = C349227.this;
                        engineIOException.transport = c3492272.val$transport[0].name;
                        c3492272.val$self.emit(Socket.EVENT_UPGRADE_ERROR, engineIOException);
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Options extends Transport.Options {
        public String host;
        public String query;
        public boolean rememberUpgrade;
        public String[] transports;
        public boolean upgrade = true;

        /* JADX INFO: Access modifiers changed from: private */
        public static Options fromURI(URI uri, Options options) {
            if (options == null) {
                options = new Options();
            }
            options.host = uri.getHost();
            options.secure = "https".equals(uri.getScheme()) || "wss".equals(uri.getScheme());
            options.port = uri.getPort();
            String rawQuery = uri.getRawQuery();
            if (rawQuery != null) {
                options.query = rawQuery;
            }
            return options;
        }
    }

    public Socket() {
        this(new Options());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onClose(String str) {
        onClose(str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDrain() {
        for (int i11 = 0; i11 < this.prevBufferLen; i11++) {
            this.writeBuffer.poll();
        }
        this.prevBufferLen = 0;
        if (this.writeBuffer.size() == 0) {
            emit("drain", new Object[0]);
        } else {
            flush();
        }
    }

    private void onHandshake(HandshakeData handshakeData) {
        emit(EVENT_HANDSHAKE, handshakeData);
        String str = handshakeData.sid;
        this.f132273id = str;
        this.transport.query.put("sid", str);
        this.upgrades = filterUpgrades(Arrays.asList(handshakeData.upgrades));
        this.pingInterval = handshakeData.pingInterval;
        this.pingTimeout = handshakeData.pingTimeout;
        onOpen();
        if (ReadyState.CLOSED == this.readyState) {
            return;
        }
        setPing();
        off(EVENT_HEARTBEAT, this.onHeartbeatAsListener);
        m138814on(EVENT_HEARTBEAT, this.onHeartbeatAsListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPacket(String str, Runnable runnable) {
        sendPacket(new Packet(str), runnable);
    }

    public void send(String str) {
        send(str, (Runnable) null);
    }

    public void write(String str) {
        write(str, (Runnable) null);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReadyState {
        OPENING,
        OPEN,
        CLOSING,
        CLOSED;

        @Override // java.lang.Enum
        public String toString() {
            return super.toString().toLowerCase();
        }
    }

    public Socket(String str) throws URISyntaxException {
        this(str, (Options) null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Transport createTransport(String str) {
        Transport pollingXHR;
        logger.fine(String.format("creating transport '%s'", str));
        HashMap map = new HashMap(this.query);
        map.put("EIO", String.valueOf(3));
        map.put("transport", str);
        String str2 = this.f132273id;
        if (str2 != null) {
            map.put("sid", str2);
        }
        Transport.Options options = new Transport.Options();
        options.sslContext = this.sslContext;
        options.hostname = this.hostname;
        options.port = this.port;
        options.secure = this.secure;
        options.path = this.path;
        options.query = map;
        options.timestampRequests = this.timestampRequests;
        options.timestampParam = this.timestampParam;
        options.policyPort = this.policyPort;
        options.socket = this;
        options.hostnameVerifier = this.hostnameVerifier;
        options.proxy = this.proxy;
        options.proxyLogin = this.proxyLogin;
        options.proxyPassword = this.proxyPassword;
        if (WebSocket.NAME.equals(str)) {
            pollingXHR = new WebSocket(options);
        } else {
            if (!Polling.NAME.equals(str)) {
                throw new RuntimeException();
            }
            pollingXHR = new PollingXHR(options);
        }
        emit("transport", pollingXHR);
        return pollingXHR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flush() {
        if (this.readyState == ReadyState.CLOSED || !this.transport.writable || this.upgrading || this.writeBuffer.size() == 0) {
            return;
        }
        logger.fine(String.format("flushing %d packets in socket", Integer.valueOf(this.writeBuffer.size())));
        this.prevBufferLen = this.writeBuffer.size();
        Transport transport = this.transport;
        LinkedList<Packet> linkedList = this.writeBuffer;
        transport.send((Packet[]) linkedList.toArray(new Packet[linkedList.size()]));
        emit(EVENT_FLUSH, new Object[0]);
    }

    private ScheduledExecutorService getHeartbeatScheduler() {
        ScheduledExecutorService scheduledExecutorService = this.heartbeatScheduler;
        if (scheduledExecutorService == null || scheduledExecutorService.isShutdown()) {
            this.heartbeatScheduler = Executors.newSingleThreadScheduledExecutor();
        }
        return this.heartbeatScheduler;
    }

    private void onClose(String str, Exception exc) {
        ReadyState readyState = ReadyState.OPENING;
        ReadyState readyState2 = this.readyState;
        if (readyState == readyState2 || ReadyState.OPEN == readyState2 || ReadyState.CLOSING == readyState2) {
            logger.fine(String.format("socket close with reason: %s", str));
            Future future = this.pingIntervalTimer;
            if (future != null) {
                future.cancel(false);
            }
            Future future2 = this.pingTimeoutTimer;
            if (future2 != null) {
                future2.cancel(false);
            }
            ScheduledExecutorService scheduledExecutorService = this.heartbeatScheduler;
            if (scheduledExecutorService != null) {
                scheduledExecutorService.shutdown();
            }
            this.transport.off("close");
            this.transport.close();
            this.transport.off();
            this.readyState = ReadyState.CLOSED;
            this.f132273id = null;
            emit("close", str, exc);
            this.writeBuffer.clear();
            this.prevBufferLen = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onError(Exception exc) {
        logger.fine(String.format("socket error %s", exc));
        priorWebsocketSuccess = false;
        emit("error", exc);
        onClose("transport error", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onHeartbeat(long j11) {
        Future future = this.pingTimeoutTimer;
        if (future != null) {
            future.cancel(false);
        }
        if (j11 <= 0) {
            j11 = this.pingInterval + this.pingTimeout;
        }
        this.pingTimeoutTimer = getHeartbeatScheduler().schedule(new Runnable() { // from class: io.socket.engineio.client.Socket.14
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.14.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        if (this.readyState != ReadyState.CLOSED) {
                            this.onClose("ping timeout");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        } else {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, j11, TimeUnit.MILLISECONDS);
    }

    private void onOpen() {
        Logger logger2 = logger;
        logger2.fine("socket open");
        ReadyState readyState = ReadyState.OPEN;
        this.readyState = readyState;
        priorWebsocketSuccess = WebSocket.NAME.equals(this.transport.name);
        emit("open", new Object[0]);
        flush();
        if (this.readyState == readyState && this.upgrade && (this.transport instanceof Polling)) {
            logger2.fine("starting upgrade probes");
            Iterator<String> it = this.upgrades.iterator();
            while (it.hasNext()) {
                probe(it.next());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void onPacket(Packet packet) {
        ReadyState readyState = this.readyState;
        if (readyState != ReadyState.OPENING && readyState != ReadyState.OPEN) {
            logger.fine(String.format("packet received with socket readyState '%s'", readyState));
            return;
        }
        logger.fine(String.format("socket received: type '%s', data '%s'", packet.type, packet.data));
        emit("packet", packet);
        emit(EVENT_HEARTBEAT, new Object[0]);
        if ("open".equals(packet.type)) {
            try {
                onHandshake(new HandshakeData((String) packet.data));
                return;
            } catch (JSONException e11) {
                emit("error", new EngineIOException(e11));
                return;
            }
        }
        if ("pong".equals(packet.type)) {
            setPing();
            emit("pong", new Object[0]);
        } else if ("error".equals(packet.type)) {
            EngineIOException engineIOException = new EngineIOException("server error");
            engineIOException.code = packet.data;
            onError(engineIOException);
        } else if ("message".equals(packet.type)) {
            emit("data", packet.data);
            emit("message", packet.data);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ping() {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.16
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket.this.sendPacket("ping", new Runnable() { // from class: io.socket.engineio.client.Socket.16.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Socket.this.emit("ping", new Object[0]);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private void probe(final String str) {
        logger.fine(String.format("probing transport '%s'", str));
        final Transport[] transportArr = {createTransport(str)};
        final boolean[] zArr = {false};
        priorWebsocketSuccess = false;
        final Runnable[] runnableArr = {new Runnable() { // from class: io.socket.engineio.client.Socket.13
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                transportArr[0].off("open", c349227);
                transportArr[0].off("error", listener);
                transportArr[0].off("close", listener);
                this.off("close", listener);
                this.off(Socket.EVENT_UPGRADING, listener);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }};
        final Emitter.Listener c349227 = new C349227(zArr, str, transportArr, this, runnableArr);
        final Emitter.Listener listener = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.8
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                boolean[] zArr2 = zArr;
                if (zArr2[0]) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                zArr2[0] = true;
                runnableArr[0].run();
                transportArr[0].close();
                transportArr[0] = null;
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        final Emitter.Listener listener2 = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.9
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                EngineIOException engineIOException;
                NBSRunnableInstrumentation.preRunMethod(this);
                Object obj = objArr[0];
                if (obj instanceof Exception) {
                    engineIOException = new EngineIOException(Socket.PROBE_ERROR, (Exception) obj);
                } else if (obj instanceof String) {
                    engineIOException = new EngineIOException("probe error: " + ((String) obj));
                } else {
                    engineIOException = new EngineIOException(Socket.PROBE_ERROR);
                }
                engineIOException.transport = transportArr[0].name;
                listener.call(new Object[0]);
                Socket.logger.fine(String.format("probe transport \"%s\" failed because of error: %s", str, obj));
                this.emit(Socket.EVENT_UPGRADE_ERROR, engineIOException);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        final Emitter.Listener listener3 = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.10
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                listener2.call("transport closed");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        final Emitter.Listener listener4 = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.11
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                listener2.call("socket closed");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        final Emitter.Listener listener5 = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.12
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Transport transport = (Transport) objArr[0];
                Transport transport2 = transportArr[0];
                if (transport2 != null && !transport.name.equals(transport2.name)) {
                    Socket.logger.fine(String.format("'%s' works - aborting '%s'", transport.name, transportArr[0].name));
                    listener.call(new Object[0]);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        transportArr[0].once("open", c349227);
        transportArr[0].once("error", listener2);
        transportArr[0].once("close", listener3);
        once("close", listener4);
        once(EVENT_UPGRADING, listener5);
        transportArr[0].open();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPacket(String str, String str2, Runnable runnable) {
        sendPacket(new Packet(str, str2), runnable);
    }

    public static void setDefaultHostnameVerifier(HostnameVerifier hostnameVerifier) {
        defaultHostnameVerifier = hostnameVerifier;
    }

    public static void setDefaultSSLContext(SSLContext sSLContext) {
        defaultSSLContext = sSLContext;
    }

    private void setPing() {
        Future future = this.pingIntervalTimer;
        if (future != null) {
            future.cancel(false);
        }
        this.pingIntervalTimer = getHeartbeatScheduler().schedule(new Runnable() { // from class: io.socket.engineio.client.Socket.15
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.15.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Socket.logger.fine(String.format("writing ping packet - expecting pong within %sms", Long.valueOf(this.pingTimeout)));
                        this.ping();
                        Socket socket = this;
                        socket.onHeartbeat(socket.pingTimeout);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }, this.pingInterval, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setTransport(Transport transport) {
        Logger logger2 = logger;
        logger2.fine(String.format("setting transport %s", transport.name));
        Transport transport2 = this.transport;
        if (transport2 != null) {
            logger2.fine(String.format("clearing existing transport %s", transport2.name));
            this.transport.off();
        }
        this.transport = transport;
        transport.m138814on("drain", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.6
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.onDrain();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).m138814on("packet", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.5
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                Packet packet;
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket socket = this;
                if (objArr.length > 0) {
                    packet = (Packet) objArr[0];
                } else {
                    packet = null;
                }
                socket.onPacket(packet);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).m138814on("error", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.4
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                Exception exc;
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket socket = this;
                if (objArr.length > 0) {
                    exc = (Exception) objArr[0];
                } else {
                    exc = null;
                }
                socket.onError(exc);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }).m138814on("close", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.3
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.onClose("transport close");
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public Socket close() {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.20
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Socket.this.readyState == ReadyState.OPENING || Socket.this.readyState == ReadyState.OPEN) {
                    Socket.this.readyState = ReadyState.CLOSING;
                    final Socket socket = Socket.this;
                    final Runnable runnable = new Runnable() { // from class: io.socket.engineio.client.Socket.20.1
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            socket.onClose("forced close");
                            Socket.logger.fine("socket closing - telling transport to close");
                            socket.transport.close();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                    final Emitter.Listener[] listenerArr = new Emitter.Listener[1];
                    listenerArr[0] = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.20.2
                        @Override // io.socket.emitter.Emitter.Listener
                        public void call(Object... objArr) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            socket.off("upgrade", listenerArr[0]);
                            socket.off(Socket.EVENT_UPGRADE_ERROR, listenerArr[0]);
                            runnable.run();
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                    final Runnable runnable2 = new Runnable() { // from class: io.socket.engineio.client.Socket.20.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            socket.once("upgrade", listenerArr[0]);
                            socket.once(Socket.EVENT_UPGRADE_ERROR, listenerArr[0]);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    };
                    if (Socket.this.writeBuffer.size() > 0) {
                        Socket.this.once("drain", new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.20.4
                            @Override // io.socket.emitter.Emitter.Listener
                            public void call(Object... objArr) {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                if (Socket.this.upgrading) {
                                    runnable2.run();
                                } else {
                                    runnable.run();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    } else if (Socket.this.upgrading) {
                        runnable2.run();
                    } else {
                        runnable.run();
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public List<String> filterUpgrades(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            if (this.transports.contains(str)) {
                arrayList.add(str);
            }
        }
        return arrayList;
    }

    /* renamed from: id */
    public String m138815id() {
        return this.f132273id;
    }

    public Socket open() {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Removed duplicated region for block: B:9:0x0021  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void run() {
                String str;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Socket.this.rememberUpgrade && Socket.priorWebsocketSuccess) {
                    List list = Socket.this.transports;
                    str = WebSocket.NAME;
                    if (!list.contains(WebSocket.NAME)) {
                    }
                } else {
                    if (Socket.this.transports.size() == 0) {
                        final Socket socket = Socket.this;
                        EventThread.nextTick(new Runnable() { // from class: io.socket.engineio.client.Socket.2.1
                            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                            @Override // java.lang.Runnable
                            public void run() {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                socket.emit("error", new EngineIOException("No transports available"));
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    str = (String) Socket.this.transports.get(0);
                }
                Socket.this.readyState = ReadyState.OPENING;
                Transport transportCreateTransport = Socket.this.createTransport(str);
                Socket.this.setTransport(transportCreateTransport);
                transportCreateTransport.open();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public void send(byte[] bArr) {
        send(bArr, (Runnable) null);
    }

    public void write(String str, Runnable runnable) {
        send(str, runnable);
    }

    public Socket(URI uri) {
        this(uri, (Options) null);
    }

    public void send(final String str, final Runnable runnable) {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.17
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket.this.sendPacket("message", str, runnable);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void write(byte[] bArr) {
        write(bArr, (Runnable) null);
    }

    public Socket(String str, Options options) throws URISyntaxException {
        this(str == null ? null : new URI(str), options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendPacket(String str, byte[] bArr, Runnable runnable) {
        sendPacket(new Packet(str, bArr), runnable);
    }

    public void send(final byte[] bArr, final Runnable runnable) {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.Socket.18
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket.this.sendPacket("message", bArr, runnable);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public void write(byte[] bArr, Runnable runnable) {
        send(bArr, runnable);
    }

    public Socket(URI uri, Options options) {
        this(uri != null ? Options.fromURI(uri, options) : options);
    }

    public Socket(Options options) {
        this.writeBuffer = new LinkedList<>();
        this.onHeartbeatAsListener = new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.1
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                long jLongValue;
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket socket = Socket.this;
                if (objArr.length > 0) {
                    jLongValue = ((Long) objArr[0]).longValue();
                } else {
                    jLongValue = 0;
                }
                socket.onHeartbeat(jLongValue);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        String strSubstring = options.host;
        if (strSubstring != null) {
            if (strSubstring.split(Constants.COLON_SEPARATOR).length > 2) {
                int iIndexOf = strSubstring.indexOf(91);
                strSubstring = iIndexOf != -1 ? strSubstring.substring(iIndexOf + 1) : strSubstring;
                int iLastIndexOf = strSubstring.lastIndexOf(93);
                if (iLastIndexOf != -1) {
                    strSubstring = strSubstring.substring(0, iLastIndexOf);
                }
            }
            options.hostname = strSubstring;
        }
        boolean z11 = options.secure;
        this.secure = z11;
        if (options.port == -1) {
            options.port = z11 ? 443 : 80;
        }
        SSLContext sSLContext = options.sslContext;
        this.sslContext = sSLContext == null ? defaultSSLContext : sSLContext;
        String str = options.hostname;
        this.hostname = str == null ? "localhost" : str;
        this.port = options.port;
        String str2 = options.query;
        this.query = str2 != null ? ParseQS.decode(str2) : new HashMap<>();
        this.upgrade = options.upgrade;
        StringBuilder sb2 = new StringBuilder();
        String str3 = options.path;
        sb2.append((str3 == null ? "/engine.io" : str3).replaceAll("/$", ""));
        sb2.append("/");
        this.path = sb2.toString();
        String str4 = options.timestampParam;
        this.timestampParam = str4 == null ? "t" : str4;
        this.timestampRequests = options.timestampRequests;
        String[] strArr = options.transports;
        this.transports = new ArrayList(Arrays.asList(strArr == null ? new String[]{Polling.NAME, WebSocket.NAME} : strArr));
        int i11 = options.policyPort;
        this.policyPort = i11 == 0 ? 843 : i11;
        this.rememberUpgrade = options.rememberUpgrade;
        HostnameVerifier hostnameVerifier = options.hostnameVerifier;
        this.hostnameVerifier = hostnameVerifier == null ? defaultHostnameVerifier : hostnameVerifier;
        this.proxy = options.proxy;
        this.proxyLogin = options.proxyLogin;
        this.proxyPassword = options.proxyPassword;
    }

    private void sendPacket(Packet packet, final Runnable runnable) {
        ReadyState readyState = ReadyState.CLOSING;
        ReadyState readyState2 = this.readyState;
        if (readyState == readyState2 || ReadyState.CLOSED == readyState2) {
            return;
        }
        emit(EVENT_PACKET_CREATE, packet);
        this.writeBuffer.offer(packet);
        if (runnable != null) {
            once(EVENT_FLUSH, new Emitter.Listener() { // from class: io.socket.engineio.client.Socket.19
                @Override // io.socket.emitter.Emitter.Listener
                public void call(Object... objArr) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    runnable.run();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        flush();
    }
}
