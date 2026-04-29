package io.socket.client;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.socket.backo.Backoff;
import io.socket.client.C34896On;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Socket;
import io.socket.parser.Packet;
import io.socket.parser.Parser;
import io.socket.thread.EventThread;
import java.net.URI;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Manager extends Emitter {
    public static final String EVENT_CLOSE = "close";
    public static final String EVENT_CONNECT_ERROR = "connect_error";
    public static final String EVENT_CONNECT_TIMEOUT = "connect_timeout";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_OPEN = "open";
    public static final String EVENT_PACKET = "packet";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    public static final String EVENT_RECONNECT = "reconnect";
    public static final String EVENT_RECONNECTING = "reconnecting";
    public static final String EVENT_RECONNECT_ATTEMPT = "reconnect_attempt";
    public static final String EVENT_RECONNECT_ERROR = "reconnect_error";
    public static final String EVENT_RECONNECT_FAILED = "reconnect_failed";
    public static final String EVENT_TRANSPORT = "transport";
    static HostnameVerifier defaultHostnameVerifier;
    static SSLContext defaultSSLContext;
    private static final Logger logger = Logger.getLogger(Manager.class.getName());
    private double _randomizationFactor;
    private boolean _reconnection;
    private int _reconnectionAttempts;
    private long _reconnectionDelay;
    private long _reconnectionDelayMax;
    private long _timeout;
    private Backoff backoff;
    private Set<Socket> connecting;
    private Parser.Decoder decoder;
    private Parser.Encoder encoder;
    private boolean encoding;
    io.socket.engineio.client.Socket engine;
    private Date lastPing;
    ConcurrentHashMap<String, Socket> nsps;
    private Options opts;
    private List<Packet> packetBuffer;
    ReadyState readyState;
    private boolean reconnecting;
    private boolean skipReconnect;
    private Queue<C34896On.Handle> subs;
    private URI uri;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: io.socket.client.Manager$11 */
    public class C3488611 extends TimerTask {
        final /* synthetic */ Manager val$self;

        public C3488611(Manager manager) {
            this.val$self = manager;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            EventThread.exec(new Runnable() { // from class: io.socket.client.Manager.11.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    if (C3488611.this.val$self.skipReconnect) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    Manager.logger.fine("attempting reconnect");
                    int attempts = C3488611.this.val$self.backoff.getAttempts();
                    C3488611.this.val$self.emitAll("reconnect_attempt", Integer.valueOf(attempts));
                    C3488611.this.val$self.emitAll("reconnecting", Integer.valueOf(attempts));
                    if (C3488611.this.val$self.skipReconnect) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    } else {
                        C3488611.this.val$self.open(new OpenCallback() { // from class: io.socket.client.Manager.11.1.1
                            @Override // io.socket.client.Manager.OpenCallback
                            public void call(Exception exc) {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                if (exc != null) {
                                    Manager.logger.fine("reconnect attempt error");
                                    C3488611.this.val$self.reconnecting = false;
                                    C3488611.this.val$self.reconnect();
                                    C3488611.this.val$self.emitAll("reconnect_error", exc);
                                } else {
                                    Manager.logger.fine("reconnect success");
                                    C3488611.this.val$self.onreconnect();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            });
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OpenCallback {
        void call(Exception exc);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Options extends Socket.Options {
        public double randomizationFactor;
        public int reconnectionAttempts;
        public long reconnectionDelay;
        public long reconnectionDelayMax;
        public boolean reconnection = true;
        public long timeout = 20000;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ReadyState {
        CLOSED,
        OPENING,
        OPEN
    }

    public Manager() {
        this(null, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ondata(String str) {
        this.decoder.add(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ondecoded(Packet packet) {
        emit("packet", packet);
    }

    public Manager open() {
        return open(null);
    }

    public final double randomizationFactor() {
        return this._randomizationFactor;
    }

    public boolean reconnection() {
        return this._reconnection;
    }

    public int reconnectionAttempts() {
        return this._reconnectionAttempts;
    }

    public final long reconnectionDelay() {
        return this._reconnectionDelay;
    }

    public final long reconnectionDelayMax() {
        return this._reconnectionDelayMax;
    }

    public long timeout() {
        return this._timeout;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Engine extends io.socket.engineio.client.Socket {
        public Engine(URI uri, Socket.Options options) {
            super(uri, options);
        }
    }

    public Manager(URI uri) {
        this(uri, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void cleanup() {
        logger.fine("cleanup");
        while (true) {
            C34896On.Handle handlePoll = this.subs.poll();
            if (handlePoll == null) {
                this.packetBuffer.clear();
                this.encoding = false;
                this.lastPing = null;
                this.decoder.destroy();
                return;
            }
            handlePoll.destroy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void maybeReconnectOnOpen() {
        if (!this.reconnecting && this._reconnection && this.backoff.getAttempts() == 0) {
            reconnect();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onclose(String str) {
        logger.fine("onclose");
        cleanup();
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        emit("close", str);
        if (!this._reconnection || this.skipReconnect) {
            return;
        }
        reconnect();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ondata(byte[] bArr) {
        this.decoder.add(bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onerror(Exception exc) {
        logger.log(Level.FINE, "error", (Throwable) exc);
        emitAll("error", exc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onopen() {
        logger.fine("open");
        cleanup();
        this.readyState = ReadyState.OPEN;
        emit("open", new Object[0]);
        io.socket.engineio.client.Socket socket = this.engine;
        this.subs.add(C34896On.m138811on(socket, "data", new Emitter.Listener() { // from class: io.socket.client.Manager.2
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Object obj = objArr[0];
                if (obj instanceof String) {
                    Manager.this.ondata((String) obj);
                } else if (obj instanceof byte[]) {
                    Manager.this.ondata((byte[]) obj);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
        this.subs.add(C34896On.m138811on(socket, "ping", new Emitter.Listener() { // from class: io.socket.client.Manager.3
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.this.onping();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
        this.subs.add(C34896On.m138811on(socket, "pong", new Emitter.Listener() { // from class: io.socket.client.Manager.4
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.this.onpong();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
        this.subs.add(C34896On.m138811on(socket, "error", new Emitter.Listener() { // from class: io.socket.client.Manager.5
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.this.onerror((Exception) objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
        this.subs.add(C34896On.m138811on(socket, "close", new Emitter.Listener() { // from class: io.socket.client.Manager.6
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.this.onclose((String) objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
        this.subs.add(C34896On.m138811on(this.decoder, Parser.Decoder.EVENT_DECODED, new Emitter.Listener() { // from class: io.socket.client.Manager.7
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.this.ondecoded((Packet) objArr[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onping() {
        this.lastPing = new Date();
        emitAll("ping", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onpong() {
        emitAll("pong", Long.valueOf(this.lastPing != null ? new Date().getTime() - this.lastPing.getTime() : 0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onreconnect() {
        int attempts = this.backoff.getAttempts();
        this.reconnecting = false;
        this.backoff.reset();
        updateSocketIds();
        emitAll("reconnect", Integer.valueOf(attempts));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processPacketQueue() {
        if (this.packetBuffer.isEmpty() || this.encoding) {
            return;
        }
        packet(this.packetBuffer.remove(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void reconnect() {
        if (this.reconnecting || this.skipReconnect) {
            return;
        }
        if (this.backoff.getAttempts() >= this._reconnectionAttempts) {
            logger.fine("reconnect failed");
            this.backoff.reset();
            emitAll("reconnect_failed", new Object[0]);
            this.reconnecting = false;
            return;
        }
        long jDuration = this.backoff.duration();
        logger.fine(String.format("will wait %dms before reconnect attempt", Long.valueOf(jDuration)));
        this.reconnecting = true;
        final Timer timer = new Timer();
        timer.schedule(new C3488611(this), jDuration);
        this.subs.add(new C34896On.Handle() { // from class: io.socket.client.Manager.12
            @Override // io.socket.client.C34896On.Handle
            public void destroy() {
                timer.cancel();
            }
        });
    }

    private void updateSocketIds() {
        Iterator<Socket> it = this.nsps.values().iterator();
        while (it.hasNext()) {
            it.next().f132270id = this.engine.m138815id();
        }
    }

    public void close() {
        logger.fine(Socket.EVENT_DISCONNECT);
        this.skipReconnect = true;
        this.reconnecting = false;
        if (this.readyState != ReadyState.OPEN) {
            cleanup();
        }
        this.backoff.reset();
        this.readyState = ReadyState.CLOSED;
        io.socket.engineio.client.Socket socket = this.engine;
        if (socket != null) {
            socket.close();
        }
    }

    public void destroy(Socket socket) {
        this.connecting.remove(socket);
        if (this.connecting.isEmpty()) {
            close();
        }
    }

    public Manager open(final OpenCallback openCallback) {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Manager.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                ReadyState readyState;
                RunnableC348841 runnableC348841;
                NBSRunnableInstrumentation.preRunMethod(this);
                Manager.logger.fine(String.format("readyState %s", Manager.this.readyState));
                ReadyState readyState2 = Manager.this.readyState;
                if (readyState2 != ReadyState.OPEN && readyState2 != (readyState = ReadyState.OPENING)) {
                    Manager.logger.fine(String.format("opening %s", Manager.this.uri));
                    Manager.this.engine = new Engine(Manager.this.uri, Manager.this.opts);
                    final Manager manager = Manager.this;
                    final io.socket.engineio.client.Socket socket = manager.engine;
                    manager.readyState = readyState;
                    manager.skipReconnect = false;
                    socket.m138814on("transport", new Emitter.Listener() { // from class: io.socket.client.Manager.1.1
                        @Override // io.socket.emitter.Emitter.Listener
                        public void call(Object... objArr) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            manager.emit("transport", objArr);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    final C34896On.Handle handleM138811on = C34896On.m138811on(socket, "open", new Emitter.Listener() { // from class: io.socket.client.Manager.1.2
                        @Override // io.socket.emitter.Emitter.Listener
                        public void call(Object... objArr) {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            manager.onopen();
                            OpenCallback openCallback2 = openCallback;
                            if (openCallback2 != null) {
                                openCallback2.call(null);
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    C34896On.Handle handleM138811on2 = C34896On.m138811on(socket, "error", new Emitter.Listener() { // from class: io.socket.client.Manager.1.3
                        @Override // io.socket.emitter.Emitter.Listener
                        public void call(Object... objArr) {
                            Object obj;
                            NBSRunnableInstrumentation.preRunMethod(this);
                            Exception exc = null;
                            if (objArr.length > 0) {
                                obj = objArr[0];
                            } else {
                                obj = null;
                            }
                            Manager.logger.fine("connect_error");
                            manager.cleanup();
                            Manager manager2 = manager;
                            manager2.readyState = ReadyState.CLOSED;
                            manager2.emitAll("connect_error", obj);
                            if (openCallback == null) {
                                manager.maybeReconnectOnOpen();
                            } else {
                                if (obj instanceof Exception) {
                                    exc = (Exception) obj;
                                }
                                openCallback.call(new SocketIOException("Connection error", exc));
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    });
                    if (Manager.this._timeout >= 0) {
                        final long j11 = Manager.this._timeout;
                        Manager.logger.fine(String.format("connection attempt will timeout after %d", Long.valueOf(j11)));
                        final Timer timer = new Timer();
                        runnableC348841 = this;
                        timer.schedule(new TimerTask() { // from class: io.socket.client.Manager.1.4
                            @Override // java.util.TimerTask, java.lang.Runnable
                            public void run() {
                                EventThread.exec(new Runnable() { // from class: io.socket.client.Manager.1.4.1
                                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        NBSRunnableInstrumentation.preRunMethod(this);
                                        Manager.logger.fine(String.format("connect attempt timed out after %d", Long.valueOf(j11)));
                                        handleM138811on.destroy();
                                        socket.close();
                                        socket.emit("error", new SocketIOException("timeout"));
                                        AnonymousClass4 anonymousClass4 = AnonymousClass4.this;
                                        manager.emitAll("connect_timeout", Long.valueOf(j11));
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                    }
                                });
                            }
                        }, j11);
                        Manager.this.subs.add(new C34896On.Handle() { // from class: io.socket.client.Manager.1.5
                            @Override // io.socket.client.C34896On.Handle
                            public void destroy() {
                                timer.cancel();
                            }
                        });
                    } else {
                        runnableC348841 = this;
                    }
                    Manager.this.subs.add(handleM138811on);
                    Manager.this.subs.add(handleM138811on2);
                    Manager.this.engine.open();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public void packet(Packet packet) {
        logger.fine(String.format("writing packet %s", packet));
        if (this.encoding) {
            this.packetBuffer.add(packet);
        } else {
            this.encoding = true;
            this.encoder.encode(packet, new Parser.Encoder.Callback() { // from class: io.socket.client.Manager.10
                @Override // io.socket.parser.Parser.Encoder.Callback
                public void call(Object[] objArr) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    for (Object obj : objArr) {
                        if (obj instanceof String) {
                            this.engine.write((String) obj);
                        } else if (obj instanceof byte[]) {
                            this.engine.write((byte[]) obj);
                        }
                    }
                    this.encoding = false;
                    this.processPacketQueue();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public Manager randomizationFactor(double d11) {
        this._randomizationFactor = d11;
        Backoff backoff = this.backoff;
        if (backoff != null) {
            backoff.setJitter(d11);
        }
        return this;
    }

    public Manager reconnection(boolean z11) {
        this._reconnection = z11;
        return this;
    }

    public Manager reconnectionAttempts(int i11) {
        this._reconnectionAttempts = i11;
        return this;
    }

    public Manager reconnectionDelay(long j11) {
        this._reconnectionDelay = j11;
        Backoff backoff = this.backoff;
        if (backoff != null) {
            backoff.setMin(j11);
        }
        return this;
    }

    public Manager reconnectionDelayMax(long j11) {
        this._reconnectionDelayMax = j11;
        Backoff backoff = this.backoff;
        if (backoff != null) {
            backoff.setMax(j11);
        }
        return this;
    }

    public Socket socket(String str) {
        final Socket socket = this.nsps.get(str);
        if (socket == null) {
            socket = new Socket(this, str);
            Socket socketPutIfAbsent = this.nsps.putIfAbsent(str, socket);
            if (socketPutIfAbsent != null) {
                return socketPutIfAbsent;
            }
            socket.m138814on(Socket.EVENT_CONNECTING, new Emitter.Listener() { // from class: io.socket.client.Manager.8
                @Override // io.socket.emitter.Emitter.Listener
                public void call(Object... objArr) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    this.connecting.add(socket);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
            socket.m138814on("connect", new Emitter.Listener() { // from class: io.socket.client.Manager.9
                @Override // io.socket.emitter.Emitter.Listener
                public void call(Object... objArr) {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    socket.f132270id = this.engine.m138815id();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
        return socket;
    }

    public Manager timeout(long j11) {
        this._timeout = j11;
        return this;
    }

    public Manager(Options options) {
        this(null, options);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitAll(String str, Object... objArr) {
        emit(str, objArr);
        Iterator<Socket> it = this.nsps.values().iterator();
        while (it.hasNext()) {
            it.next().emit(str, objArr);
        }
    }

    public Manager(URI uri, Options options) {
        this.connecting = new HashSet();
        options = options == null ? new Options() : options;
        if (options.path == null) {
            options.path = "/socket.io";
        }
        if (options.sslContext == null) {
            options.sslContext = defaultSSLContext;
        }
        if (options.hostnameVerifier == null) {
            options.hostnameVerifier = defaultHostnameVerifier;
        }
        this.opts = options;
        this.nsps = new ConcurrentHashMap<>();
        this.subs = new LinkedList();
        reconnection(options.reconnection);
        int i11 = options.reconnectionAttempts;
        reconnectionAttempts(i11 == 0 ? Integer.MAX_VALUE : i11);
        long j11 = options.reconnectionDelay;
        reconnectionDelay(j11 == 0 ? 1000L : j11);
        long j12 = options.reconnectionDelayMax;
        reconnectionDelayMax(j12 == 0 ? 5000L : j12);
        double d11 = options.randomizationFactor;
        randomizationFactor(d11 == 0.0d ? 0.5d : d11);
        this.backoff = new Backoff().setMin(reconnectionDelay()).setMax(reconnectionDelayMax()).setJitter(randomizationFactor());
        timeout(options.timeout);
        this.readyState = ReadyState.CLOSED;
        this.uri = uri;
        this.encoding = false;
        this.packetBuffer = new ArrayList();
        this.encoder = new Parser.Encoder();
        this.decoder = new Parser.Decoder();
    }
}
