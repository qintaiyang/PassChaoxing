package io.agora.utils;

import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import io.agora.base.internal.CalledByNative;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
class DnsParseRequest {
    private Thread parseThread = null;

    /* JADX INFO: Access modifiers changed from: private */
    public static native void nativeResolveDoneCallback(long handle, boolean succ, Object addresses, long count);

    @CalledByNative
    public DnsParseRequest() {
    }

    @CalledByNative
    public boolean makeRequest(final long nativeHandle, final String name) {
        if (name.isEmpty()) {
            return false;
        }
        Thread thread = this.parseThread;
        if (thread != null && thread.isAlive()) {
            return false;
        }
        Thread thread2 = new Thread(new Runnable() { // from class: io.agora.utils.DnsParseRequest.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws UnknownHostException {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    InetAddress[] allByName = InetAddress.getAllByName(name);
                    ArrayList arrayList = new ArrayList();
                    for (InetAddress inetAddress : allByName) {
                        arrayList.add(inetAddress.getHostAddress());
                    }
                    DnsParseRequest.nativeResolveDoneCallback(nativeHandle, true, arrayList, arrayList.size());
                } catch (Exception unused) {
                    DnsParseRequest.nativeResolveDoneCallback(nativeHandle, false, null, 0L);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        });
        this.parseThread = thread2;
        thread2.start();
        return true;
    }
}
