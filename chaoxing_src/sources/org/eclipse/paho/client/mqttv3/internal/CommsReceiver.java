package org.eclipse.paho.client.mqttv3.internal;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import org.eclipse.paho.client.mqttv3.MqttException;
import org.eclipse.paho.client.mqttv3.MqttToken;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttInputStream;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubAck;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubComp;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttPubRec;
import org.eclipse.paho.client.mqttv3.internal.wire.MqttWireMessage;
import org.eclipse.paho.client.mqttv3.logging.Logger;
import org.eclipse.paho.client.mqttv3.logging.LoggerFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class CommsReceiver implements Runnable {
    private static final String CLASS_NAME = "org.eclipse.paho.client.mqttv3.internal.CommsReceiver";
    private ClientComms clientComms;
    private ClientState clientState;
    private State current_state;

    /* renamed from: in */
    private MqttInputStream f141295in;
    private final Object lifecycle;
    private Thread recThread;
    private Future<?> receiverFuture;
    private State target_state;
    private String threadName;
    private CommsTokenStore tokenStore;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private Logger log = LoggerFactory.getLogger(LoggerFactory.MQTT_CLIENT_MSG_CAT, CLASS_NAME);

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        STOPPED,
        RUNNING,
        STARTING,
        RECEIVING;

        /* renamed from: values, reason: to resolve conflict with enum method */
        public static State[] valuesCustom() {
            State[] stateArrValuesCustom = values();
            int length = stateArrValuesCustom.length;
            State[] stateArr = new State[length];
            System.arraycopy(stateArrValuesCustom, 0, stateArr, 0, length);
            return stateArr;
        }
    }

    public CommsReceiver(ClientComms clientComms, ClientState clientState, CommsTokenStore commsTokenStore, InputStream inputStream) {
        State state = State.STOPPED;
        this.current_state = state;
        this.target_state = state;
        this.lifecycle = new Object();
        this.clientState = null;
        this.clientComms = null;
        this.tokenStore = null;
        this.recThread = null;
        this.f141295in = new MqttInputStream(clientState, inputStream);
        this.clientComms = clientComms;
        this.clientState = clientState;
        this.tokenStore = commsTokenStore;
        this.log.setResourceName(clientComms.getClient().getClientId());
    }

    public boolean isReceiving() {
        boolean z11;
        synchronized (this.lifecycle) {
            z11 = this.current_state == State.RECEIVING;
        }
        return z11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean isRunning() {
        boolean z11;
        synchronized (this.lifecycle) {
            try {
                State state = this.current_state;
                State state2 = State.RUNNING;
                if (state == state2 || state == State.RECEIVING) {
                    z11 = this.target_state == state2;
                }
            } finally {
            }
        }
        return z11;
    }

    public void start(String str, ExecutorService executorService) {
        this.threadName = str;
        this.log.fine(CLASS_NAME, "start", "855");
        synchronized (this.lifecycle) {
            try {
                State state = this.current_state;
                State state2 = State.STOPPED;
                if (state == state2 && this.target_state == state2) {
                    this.target_state = State.RUNNING;
                    if (executorService == null) {
                        new Thread(this).start();
                    } else {
                        this.receiverFuture = executorService.submit(this);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (!isRunning()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
    }

    public void stop() {
        synchronized (this.lifecycle) {
            try {
                Future<?> future = this.receiverFuture;
                if (future != null) {
                    future.cancel(true);
                }
                this.log.fine(CLASS_NAME, "stop", "850");
                if (isRunning()) {
                    this.target_state = State.STOPPED;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        while (isRunning()) {
            try {
                Thread.sleep(100L);
            } catch (Exception unused) {
            }
        }
        this.log.fine(CLASS_NAME, "stop", "851");
    }

    /* JADX WARN: Code restructure failed: missing block: B:142:0x016e, code lost:
    
        r2 = r9.lifecycle;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x0170, code lost:
    
        monitor-enter(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x0171, code lost:
    
        r9.current_state = org.eclipse.paho.client.mqttv3.internal.CommsReceiver.State.STOPPED;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0175, code lost:
    
        monitor-exit(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0176, code lost:
    
        r9.recThread = null;
        r9.log.fine(org.eclipse.paho.client.mqttv3.internal.CommsReceiver.CLASS_NAME, "run", "854");
        com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation.sufRunMethod(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0188, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0189, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x018b, code lost:
    
        com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation.sufRunMethod(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x018e, code lost:
    
        throw r0;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        State state;
        NBSRunnableInstrumentation.preRunMethod(this);
        Thread threadCurrentThread = Thread.currentThread();
        this.recThread = threadCurrentThread;
        threadCurrentThread.setName(this.threadName);
        synchronized (this.lifecycle) {
            try {
                this.current_state = State.RUNNING;
            } finally {
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }
        try {
            synchronized (this.lifecycle) {
                try {
                    state = this.target_state;
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
            MqttToken token = null;
            while (true) {
                State state2 = State.RUNNING;
                if (state != state2 || this.f141295in == null) {
                    break;
                }
                try {
                    try {
                        Logger logger = this.log;
                        String str = CLASS_NAME;
                        logger.fine(str, "run", "852");
                        if (this.f141295in.available() > 0) {
                            synchronized (this.lifecycle) {
                                try {
                                    this.current_state = State.RECEIVING;
                                } finally {
                                }
                            }
                        }
                        MqttWireMessage mqttWireMessage = this.f141295in.readMqttWireMessage();
                        synchronized (this.lifecycle) {
                            try {
                                this.current_state = state2;
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                        if (mqttWireMessage instanceof MqttAck) {
                            token = this.tokenStore.getToken(mqttWireMessage);
                            if (token != null) {
                                synchronized (token) {
                                    try {
                                        this.clientState.notifyReceivedAck((MqttAck) mqttWireMessage);
                                    } finally {
                                    }
                                }
                            } else {
                                if (!(mqttWireMessage instanceof MqttPubRec) && !(mqttWireMessage instanceof MqttPubComp) && !(mqttWireMessage instanceof MqttPubAck)) {
                                    MqttException mqttException = new MqttException(6);
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw mqttException;
                                }
                                this.log.fine(str, "run", "857");
                            }
                        } else if (mqttWireMessage != null) {
                            this.clientState.notifyReceivedMsg(mqttWireMessage);
                        } else if (!this.clientComms.isConnected() && !this.clientComms.isConnecting()) {
                            IOException iOException = new IOException("Connection is lost.");
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw iOException;
                        }
                        synchronized (this.lifecycle) {
                            try {
                                this.current_state = state2;
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    } catch (Throwable th2) {
                        synchronized (this.lifecycle) {
                            try {
                                this.current_state = State.RUNNING;
                                NBSRunnableInstrumentation.sufRunMethod(this);
                                throw th2;
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    }
                } catch (IOException e11) {
                    this.log.fine(CLASS_NAME, "run", "853");
                    State state3 = this.target_state;
                    State state4 = State.STOPPED;
                    if (state3 != state4) {
                        synchronized (this.lifecycle) {
                            try {
                                this.target_state = state4;
                                if (!this.clientComms.isDisconnecting()) {
                                    this.clientComms.shutdownConnection(token, new MqttException(32109, e11));
                                }
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    }
                    synchronized (this.lifecycle) {
                        try {
                            this.current_state = State.RUNNING;
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                } catch (MqttException e12) {
                    this.log.fine(CLASS_NAME, "run", "856", null, e12);
                    synchronized (this.lifecycle) {
                        try {
                            this.target_state = State.STOPPED;
                            this.clientComms.shutdownConnection(token, e12);
                            synchronized (this.lifecycle) {
                                try {
                                    this.current_state = State.RUNNING;
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                }
                synchronized (this.lifecycle) {
                    try {
                        state = this.target_state;
                    } finally {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                    }
                }
            }
        } catch (Throwable th3) {
            synchronized (this.lifecycle) {
                try {
                    this.current_state = State.STOPPED;
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th3;
                } finally {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        }
    }
}
