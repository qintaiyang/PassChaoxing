package org.apache.commons.httpclient.util;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.apache.commons.httpclient.HttpConnectionManager;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class IdleConnectionTimeoutThread extends Thread {
    private List connectionManagers = new ArrayList();
    private boolean shutdown = false;
    private long timeoutInterval = 1000;
    private long connectionTimeout = 3000;

    public synchronized void addConnectionManager(HttpConnectionManager httpConnectionManager) {
        if (this.shutdown) {
            throw new IllegalStateException("IdleConnectionTimeoutThread has been shutdown");
        }
        this.connectionManagers.add(httpConnectionManager);
    }

    public synchronized void removeConnectionManager(HttpConnectionManager httpConnectionManager) {
        if (this.shutdown) {
            throw new IllegalStateException("IdleConnectionTimeoutThread has been shutdown");
        }
        this.connectionManagers.remove(httpConnectionManager);
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public synchronized void run() {
        while (!this.shutdown) {
            Iterator it = this.connectionManagers.iterator();
            while (it.hasNext()) {
                handleCloseIdleConnections((HttpConnectionManager) it.next());
            }
            try {
                wait(this.timeoutInterval);
            } catch (InterruptedException unused) {
            }
        }
        this.connectionManagers.clear();
    }

    public synchronized void setConnectionTimeout(long j11) {
        if (this.shutdown) {
            throw new IllegalStateException("IdleConnectionTimeoutThread has been shutdown");
        }
        this.connectionTimeout = j11;
    }

    public synchronized void setTimeoutInterval(long j11) {
        if (this.shutdown) {
            throw new IllegalStateException("IdleConnectionTimeoutThread has been shutdown");
        }
        this.timeoutInterval = j11;
    }

    public synchronized void shutdown() {
        this.shutdown = true;
        notifyAll();
    }

    public void handleCloseIdleConnections(HttpConnectionManager httpConnectionManager) {
        httpConnectionManager.closeIdleConnections(this.connectionTimeout);
    }

    public IdleConnectionTimeoutThread() {
        setDaemon(true);
    }
}
