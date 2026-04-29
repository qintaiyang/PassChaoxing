package org.apache.commons.httpclient.protocol;

import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import org.apache.commons.httpclient.ConnectTimeoutException;
import org.apache.commons.httpclient.util.TimeoutController;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public final class ControllerThreadSocketFactory {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class SocketTask implements Runnable {
        private IOException exception;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        private Socket socket;

        public abstract void doit() throws IOException;

        public Socket getSocket() {
            return this.socket;
        }

        public void setSocket(Socket socket) {
            this.socket = socket;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                doit();
            } catch (IOException e11) {
                this.exception = e11;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    public static Socket createSocket(final ProtocolSocketFactory protocolSocketFactory, final String str, final int i11, final InetAddress inetAddress, final int i12, int i13) throws InterruptedException, IOException {
        SocketTask socketTask = new SocketTask() { // from class: org.apache.commons.httpclient.protocol.ControllerThreadSocketFactory.1
            @Override // org.apache.commons.httpclient.protocol.ControllerThreadSocketFactory.SocketTask
            public void doit() throws IOException {
                setSocket(protocolSocketFactory.createSocket(str, i11, inetAddress, i12));
            }
        };
        try {
            TimeoutController.execute(socketTask, i13);
            Socket socket = socketTask.getSocket();
            if (socketTask.exception == null) {
                return socket;
            }
            throw socketTask.exception;
        } catch (TimeoutController.TimeoutException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("The host did not accept the connection within timeout of ");
            stringBuffer.append(i13);
            stringBuffer.append(" ms");
            throw new ConnectTimeoutException(stringBuffer.toString());
        }
    }

    private ControllerThreadSocketFactory() {
    }

    public static Socket createSocket(SocketTask socketTask, int i11) throws InterruptedException, IOException {
        try {
            TimeoutController.execute(socketTask, i11);
            Socket socket = socketTask.getSocket();
            if (socketTask.exception == null) {
                return socket;
            }
            throw socketTask.exception;
        } catch (TimeoutController.TimeoutException unused) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("The host did not accept the connection within timeout of ");
            stringBuffer.append(i11);
            stringBuffer.append(" ms");
            throw new ConnectTimeoutException(stringBuffer.toString());
        }
    }
}
