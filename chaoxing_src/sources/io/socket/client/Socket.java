package io.socket.client;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.socket.client.C34896On;
import io.socket.client.Manager;
import io.socket.emitter.Emitter;
import io.socket.hasbinary.HasBinary;
import io.socket.parser.Packet;
import io.socket.thread.EventThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class Socket extends Emitter {
    public static final String EVENT_CONNECT = "connect";
    public static final String EVENT_CONNECTING = "connecting";
    public static final String EVENT_CONNECT_ERROR = "connect_error";
    public static final String EVENT_CONNECT_TIMEOUT = "connect_timeout";
    public static final String EVENT_DISCONNECT = "disconnect";
    public static final String EVENT_ERROR = "error";
    public static final String EVENT_MESSAGE = "message";
    public static final String EVENT_PING = "ping";
    public static final String EVENT_PONG = "pong";
    public static final String EVENT_RECONNECT = "reconnect";
    public static final String EVENT_RECONNECTING = "reconnecting";
    public static final String EVENT_RECONNECT_ATTEMPT = "reconnect_attempt";
    public static final String EVENT_RECONNECT_ERROR = "reconnect_error";
    public static final String EVENT_RECONNECT_FAILED = "reconnect_failed";
    private volatile boolean connected;

    /* renamed from: id */
    String f132270id;
    private int ids;

    /* renamed from: io */
    private Manager f132271io;
    private String nsp;
    private Queue<C34896On.Handle> subs;
    private static final Logger logger = Logger.getLogger(Socket.class.getName());
    protected static Map<String, Integer> events = new HashMap<String, Integer>() { // from class: io.socket.client.Socket.1
        {
            put("connect", 1);
            put("connect_error", 1);
            put("connect_timeout", 1);
            put(Socket.EVENT_CONNECTING, 1);
            put(Socket.EVENT_DISCONNECT, 1);
            put("error", 1);
            put("reconnect", 1);
            put("reconnect_attempt", 1);
            put("reconnect_failed", 1);
            put("reconnect_error", 1);
            put("reconnecting", 1);
            put("ping", 1);
            put("pong", 1);
        }
    };
    private Map<Integer, Ack> acks = new HashMap();
    private final Queue<List<Object>> receiveBuffer = new LinkedList();
    private final Queue<Packet<JSONArray>> sendBuffer = new LinkedList();

    private Ack ack(final int i11) {
        final boolean[] zArr = {false};
        return new Ack() { // from class: io.socket.client.Socket.7
            @Override // io.socket.client.Ack
            public void call(final Object... objArr) {
                NBSRunnableInstrumentation.preRunMethod(this);
                EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.7.1
                    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                    @Override // java.lang.Runnable
                    public void run() {
                        int i12;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        boolean[] zArr2 = zArr;
                        if (zArr2[0]) {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            return;
                        }
                        zArr2[0] = true;
                        Logger logger2 = Socket.logger;
                        Object[] objArr2 = objArr;
                        if (objArr2.length == 0) {
                            objArr2 = null;
                        }
                        logger2.fine(String.format("sending ack %s", objArr2));
                        JSONArray jSONArray = new JSONArray();
                        for (Object obj : objArr) {
                            jSONArray.put(obj);
                        }
                        if (HasBinary.hasBinary(jSONArray)) {
                            i12 = 6;
                        } else {
                            i12 = 3;
                        }
                        Packet packet = new Packet(i12, jSONArray);
                        C349037 c349037 = C349037.this;
                        packet.f132275id = i11;
                        this.packet(packet);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                });
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
    }

    private void onconnect() {
        this.connected = true;
        emit("connect", new Object[0]);
        emitBuffered();
    }

    @Override // io.socket.emitter.Emitter
    public Emitter emit(final String str, final Object... objArr) {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            /* JADX WARN: Type inference failed for: r0v12, types: [T, org.json.JSONArray] */
            @Override // java.lang.Runnable
            public void run() {
                int i11;
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Socket.events.containsKey(str)) {
                    Socket.super.emit(str, objArr);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                ArrayList arrayList = new ArrayList(objArr.length + 1);
                arrayList.add(str);
                arrayList.addAll(Arrays.asList(objArr));
                JSONArray jSONArray = new JSONArray();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                if (HasBinary.hasBinary(jSONArray)) {
                    i11 = 5;
                } else {
                    i11 = 2;
                }
                Packet packet = new Packet(i11, jSONArray);
                if (arrayList.get(arrayList.size() - 1) instanceof Ack) {
                    Socket.logger.fine(String.format("emitting packet with ack id %d", Integer.valueOf(Socket.this.ids)));
                    Socket.this.acks.put(Integer.valueOf(Socket.this.ids), (Ack) arrayList.remove(arrayList.size() - 1));
                    packet.data = Socket.remove(jSONArray, jSONArray.length() - 1);
                    packet.f132275id = Socket.access$708(Socket.this);
                }
                if (Socket.this.connected) {
                    Socket.this.packet(packet);
                } else {
                    Socket.this.sendBuffer.add(packet);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public static /* synthetic */ int access$708(Socket socket) {
        int i11 = socket.ids;
        socket.ids = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void destroy() {
        Queue<C34896On.Handle> queue = this.subs;
        if (queue != null) {
            Iterator<C34896On.Handle> it = queue.iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
            this.subs = null;
        }
        this.f132271io.destroy(this);
    }

    private void emitBuffered() {
        while (true) {
            List<Object> listPoll = this.receiveBuffer.poll();
            if (listPoll == null) {
                break;
            } else {
                super.emit((String) listPoll.get(0), listPoll.toArray());
            }
        }
        this.receiveBuffer.clear();
        while (true) {
            Packet<JSONArray> packetPoll = this.sendBuffer.poll();
            if (packetPoll == null) {
                this.sendBuffer.clear();
                return;
            }
            packet(packetPoll);
        }
    }

    private void onack(Packet<JSONArray> packet) {
        Ack ackRemove = this.acks.remove(Integer.valueOf(packet.f132275id));
        if (ackRemove == null) {
            logger.fine(String.format("bad ack %s", Integer.valueOf(packet.f132275id)));
        } else {
            logger.fine(String.format("calling ack %s with %s", Integer.valueOf(packet.f132275id), packet.data));
            ackRemove.call(toArray(packet.data));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onclose(String str) {
        logger.fine(String.format("close (%s)", str));
        this.connected = false;
        this.f132270id = null;
        emit(EVENT_DISCONNECT, str);
    }

    private void ondisconnect() {
        logger.fine(String.format("server disconnect (%s)", this.nsp));
        destroy();
        onclose("io server disconnect");
    }

    private void onevent(Packet<JSONArray> packet) {
        ArrayList arrayList = new ArrayList(Arrays.asList(toArray(packet.data)));
        Logger logger2 = logger;
        logger2.fine(String.format("emitting event %s", arrayList));
        if (packet.f132275id >= 0) {
            logger2.fine("attaching ack callback to event");
            arrayList.add(ack(packet.f132275id));
        }
        if (!this.connected) {
            this.receiveBuffer.add(arrayList);
        } else {
            if (arrayList.isEmpty()) {
                return;
            }
            super.emit(arrayList.remove(0).toString(), arrayList.toArray());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onopen() {
        logger.fine("transport is open - connecting");
        if ("/".equals(this.nsp)) {
            return;
        }
        packet(new Packet(0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onpacket(Packet<?> packet) {
        if (this.nsp.equals(packet.nsp)) {
            switch (packet.type) {
                case 0:
                    onconnect();
                    break;
                case 1:
                    ondisconnect();
                    break;
                case 2:
                    onevent(packet);
                    break;
                case 3:
                    onack(packet);
                    break;
                case 4:
                    emit("error", packet.data);
                    break;
                case 5:
                    onevent(packet);
                    break;
                case 6:
                    onack(packet);
                    break;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void packet(Packet packet) {
        packet.nsp = this.nsp;
        this.f132271io.packet(packet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONArray remove(JSONArray jSONArray, int i11) {
        Object obj;
        JSONArray jSONArray2 = new JSONArray();
        for (int i12 = 0; i12 < jSONArray.length(); i12++) {
            if (i12 != i11) {
                try {
                    obj = jSONArray.get(i12);
                } catch (JSONException unused) {
                    obj = null;
                }
                jSONArray2.put(obj);
            }
        }
        return jSONArray2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void subEvents() {
        if (this.subs != null) {
            return;
        }
        this.subs = new LinkedList<C34896On.Handle>(this.f132271io) { // from class: io.socket.client.Socket.2
            final /* synthetic */ Manager val$io;

            {
                this.val$io = manager;
                add(C34896On.m138811on(manager, "open", new Emitter.Listener() { // from class: io.socket.client.Socket.2.1
                    @Override // io.socket.emitter.Emitter.Listener
                    public void call(Object... objArr) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Socket.this.onopen();
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }));
                add(C34896On.m138811on(manager, "packet", new Emitter.Listener() { // from class: io.socket.client.Socket.2.2
                    @Override // io.socket.emitter.Emitter.Listener
                    public void call(Object... objArr) {
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Socket.this.onpacket((Packet) objArr[0]);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }));
                add(C34896On.m138811on(manager, "close", new Emitter.Listener() { // from class: io.socket.client.Socket.2.3
                    @Override // io.socket.emitter.Emitter.Listener
                    public void call(Object... objArr) {
                        String str;
                        NBSRunnableInstrumentation.preRunMethod(this);
                        Socket socket = Socket.this;
                        if (objArr.length > 0) {
                            str = (String) objArr[0];
                        } else {
                            str = null;
                        }
                        socket.onclose(str);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }));
            }
        };
    }

    public Socket close() {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.8
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (Socket.this.connected) {
                    Socket.logger.fine(String.format("performing disconnect (%s)", Socket.this.nsp));
                    Socket.this.packet(new Packet(1));
                }
                Socket.this.destroy();
                if (Socket.this.connected) {
                    Socket.this.onclose("io client disconnect");
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public boolean connected() {
        return this.connected;
    }

    public Emitter emit(final String str, final Object[] objArr, final Ack ack) {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.6
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                int i11;
                NBSRunnableInstrumentation.preRunMethod(this);
                ArrayList<Object> arrayList = new ArrayList<Object>() { // from class: io.socket.client.Socket.6.1
                    {
                        add(str);
                        Object[] objArr2 = objArr;
                        if (objArr2 != null) {
                            addAll(Arrays.asList(objArr2));
                        }
                    }
                };
                JSONArray jSONArray = new JSONArray();
                Iterator<Object> it = arrayList.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                if (HasBinary.hasBinary(jSONArray)) {
                    i11 = 5;
                } else {
                    i11 = 2;
                }
                Packet packet = new Packet(i11, jSONArray);
                Socket.logger.fine(String.format("emitting packet with ack id %d", Integer.valueOf(Socket.this.ids)));
                Socket.this.acks.put(Integer.valueOf(Socket.this.ids), ack);
                packet.f132275id = Socket.access$708(Socket.this);
                Socket.this.packet(packet);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    /* renamed from: id */
    public String m138812id() {
        return this.f132270id;
    }

    /* renamed from: io */
    public Manager m138813io() {
        return this.f132271io;
    }

    public Socket open() {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.3
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                if (!Socket.this.connected) {
                    Socket.this.subEvents();
                    Socket.this.f132271io.open();
                    if (Manager.ReadyState.OPEN == Socket.this.f132271io.readyState) {
                        Socket.this.onopen();
                    }
                    Socket.this.emit(Socket.EVENT_CONNECTING, new Object[0]);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public Socket send(final Object... objArr) {
        EventThread.exec(new Runnable() { // from class: io.socket.client.Socket.4
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                Socket.this.emit("message", objArr);
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        return this;
    }

    public Socket(Manager manager, String str) {
        this.f132271io = manager;
        this.nsp = str;
    }

    private static Object[] toArray(JSONArray jSONArray) {
        Object obj;
        int length = jSONArray.length();
        Object[] objArr = new Object[length];
        for (int i11 = 0; i11 < length; i11++) {
            Object obj2 = null;
            try {
                obj = jSONArray.get(i11);
            } catch (JSONException e11) {
                logger.log(Level.WARNING, "An error occured while retrieving data from JSONArray", (Throwable) e11);
                obj = null;
            }
            if (!JSONObject.NULL.equals(obj)) {
                obj2 = obj;
            }
            objArr[i11] = obj2;
        }
        return objArr;
    }

    public Socket connect() {
        return open();
    }

    public Socket disconnect() {
        return close();
    }
}
