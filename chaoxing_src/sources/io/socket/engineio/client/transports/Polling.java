package io.socket.engineio.client.transports;

import anet.channel.util.HttpConstant;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import io.socket.emitter.Emitter;
import io.socket.engineio.client.Transport;
import io.socket.engineio.parser.Packet;
import io.socket.engineio.parser.Parser;
import io.socket.parseqs.ParseQS;
import io.socket.thread.EventThread;
import io.socket.utf8.UTF8Exception;
import io.socket.yeast.Yeast;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Logger;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class Polling extends Transport {
    public static final String EVENT_POLL = "poll";
    public static final String EVENT_POLL_COMPLETE = "pollComplete";
    public static final String NAME = "polling";
    private static final Logger logger = Logger.getLogger(Polling.class.getName());
    private boolean polling;

    public abstract void doPoll();

    public abstract void doWrite(byte[] bArr, Runnable runnable);

    @Override // io.socket.engineio.client.Transport
    public void onData(String str) throws NumberFormatException {
        _onData(str);
    }

    @Override // io.socket.engineio.client.Transport
    public void write(Packet[] packetArr) throws UTF8Exception {
        this.writable = false;
        final Runnable runnable = new Runnable() { // from class: io.socket.engineio.client.transports.Polling.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Polling polling = this;
                polling.writable = true;
                polling.emit("drain", new Object[0]);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        Parser.encodePayload(packetArr, new Parser.EncodeCallback<byte[]>() { // from class: io.socket.engineio.client.transports.Polling.5
            @Override // io.socket.engineio.parser.Parser.EncodeCallback
            public /* bridge */ /* synthetic */ void call(byte[] bArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                call2(bArr);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }

            /* renamed from: call, reason: avoid collision after fix types in other method */
            public void call2(byte[] bArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                this.doWrite(bArr, runnable);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    private void _onData(Object obj) throws NumberFormatException {
        Logger logger2 = logger;
        logger2.fine(String.format("polling got data %s", obj));
        Parser.DecodePayloadCallback decodePayloadCallback = new Parser.DecodePayloadCallback() { // from class: io.socket.engineio.client.transports.Polling.2
            @Override // io.socket.engineio.parser.Parser.DecodePayloadCallback
            public boolean call(Packet packet, int i11, int i12) {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (((Transport) this).readyState == Transport.ReadyState.OPENING) {
                    this.onOpen();
                }
                if ("close".equals(packet.type)) {
                    this.onClose();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return false;
                }
                this.onPacket(packet);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return true;
            }
        };
        if (obj instanceof String) {
            Parser.decodePayload((String) obj, (Parser.DecodePayloadCallback<String>) decodePayloadCallback);
        } else if (obj instanceof byte[]) {
            Parser.decodePayload((byte[]) obj, decodePayloadCallback);
        }
        if (this.readyState != Transport.ReadyState.CLOSED) {
            this.polling = false;
            emit(EVENT_POLL_COMPLETE, new Object[0]);
            Transport.ReadyState readyState = this.readyState;
            if (readyState == Transport.ReadyState.OPEN) {
                poll();
            } else {
                logger2.fine(String.format("ignoring poll - transport state '%s'", readyState));
            }
        }
    }

    private void poll() {
        logger.fine(NAME);
        this.polling = true;
        doPoll();
        emit(EVENT_POLL, new Object[0]);
    }

    @Override // io.socket.engineio.client.Transport
    public void doClose() {
        Emitter.Listener listener = new Emitter.Listener() { // from class: io.socket.engineio.client.transports.Polling.3
            @Override // io.socket.emitter.Emitter.Listener
            public void call(Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                Polling.logger.fine("writing close packet");
                try {
                    this.write(new Packet[]{new Packet("close")});
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (UTF8Exception e11) {
                    RuntimeException runtimeException = new RuntimeException(e11);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw runtimeException;
                }
            }
        };
        if (this.readyState == Transport.ReadyState.OPEN) {
            logger.fine("transport open - closing");
            listener.call(new Object[0]);
        } else {
            logger.fine("transport not open - deferring close");
            once("open", listener);
        }
    }

    @Override // io.socket.engineio.client.Transport
    public void onData(byte[] bArr) throws NumberFormatException {
        _onData(bArr);
    }

    public void pause(final Runnable runnable) {
        EventThread.exec(new Runnable() { // from class: io.socket.engineio.client.transports.Polling.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                final Polling polling = Polling.this;
                ((Transport) polling).readyState = Transport.ReadyState.PAUSED;
                final Runnable runnable2 = new Runnable() { // from class: io.socket.engineio.client.transports.Polling.1.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Polling.logger.fine("paused");
                        ((Transport) polling).readyState = Transport.ReadyState.PAUSED;
                        runnable.run();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                };
                if (!Polling.this.polling && Polling.this.writable) {
                    runnable2.run();
                } else {
                    final int[] iArr = {0};
                    if (Polling.this.polling) {
                        Polling.logger.fine("we are currently polling - waiting to pause");
                        iArr[0] = iArr[0] + 1;
                        Polling.this.once(Polling.EVENT_POLL_COMPLETE, new Emitter.Listener() { // from class: io.socket.engineio.client.transports.Polling.1.2
                            @Override // io.socket.emitter.Emitter.Listener
                            public void call(Object... objArr) {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                Polling.logger.fine("pre-pause polling complete");
                                int[] iArr2 = iArr;
                                int i11 = iArr2[0] - 1;
                                iArr2[0] = i11;
                                if (i11 == 0) {
                                    runnable2.run();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                    if (!Polling.this.writable) {
                        Polling.logger.fine("we are currently writing - waiting to pause");
                        iArr[0] = iArr[0] + 1;
                        Polling.this.once("drain", new Emitter.Listener() { // from class: io.socket.engineio.client.transports.Polling.1.3
                            @Override // io.socket.emitter.Emitter.Listener
                            public void call(Object... objArr) {
                                NBSRunnableInstrumentation.preRunMethod(this);
                                Polling.logger.fine("pre-pause writing complete");
                                int[] iArr2 = iArr;
                                int i11 = iArr2[0] - 1;
                                iArr2[0] = i11;
                                if (i11 == 0) {
                                    runnable2.run();
                                }
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        });
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
    }

    public String uri() {
        String str;
        String str2;
        Map map = this.query;
        if (map == null) {
            map = new HashMap();
        }
        String str3 = this.secure ? "https" : "http";
        if (this.timestampRequests) {
            map.put(this.timestampParam, Yeast.yeast());
        }
        String strEncode = ParseQS.encode(map);
        if (this.port <= 0 || ((!"https".equals(str3) || this.port == 443) && (!"http".equals(str3) || this.port == 80))) {
            str = "";
        } else {
            str = Constants.COLON_SEPARATOR + this.port;
        }
        if (strEncode.length() > 0) {
            strEncode = "?" + strEncode;
        }
        boolean zContains = this.hostname.contains(Constants.COLON_SEPARATOR);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str3);
        sb2.append(HttpConstant.SCHEME_SPLIT);
        if (zContains) {
            str2 = "[" + this.hostname + "]";
        } else {
            str2 = this.hostname;
        }
        sb2.append(str2);
        sb2.append(str);
        sb2.append(this.path);
        sb2.append(strEncode);
        return sb2.toString();
    }

    public Polling(Transport.Options options) {
        super(options);
        this.name = NAME;
    }

    @Override // io.socket.engineio.client.Transport
    public void doOpen() {
        poll();
    }
}
