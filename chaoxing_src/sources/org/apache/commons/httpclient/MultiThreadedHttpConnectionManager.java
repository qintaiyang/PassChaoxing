package org.apache.commons.httpclient;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.SocketException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.WeakHashMap;
import org.apache.commons.httpclient.params.HttpConnectionManagerParams;
import org.apache.commons.httpclient.params.HttpConnectionParams;
import org.apache.commons.httpclient.protocol.Protocol;
import org.apache.commons.httpclient.util.IdleConnectionHandler;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MultiThreadedHttpConnectionManager implements HttpConnectionManager {
    private static WeakHashMap ALL_CONNECTION_MANAGERS = null;
    public static final int DEFAULT_MAX_HOST_CONNECTIONS = 2;
    public static final int DEFAULT_MAX_TOTAL_CONNECTIONS = 20;
    private static final Log LOG;
    private static final ReferenceQueue REFERENCE_QUEUE;
    private static ReferenceQueueThread REFERENCE_QUEUE_THREAD;
    private static final Map REFERENCE_TO_CONNECTION_SOURCE;

    /* renamed from: class$org$apache$commons$httpclient$MultiThreadedHttpConnectionManager */
    static /* synthetic */ Class f141273x99592cd0;
    private HttpConnectionManagerParams params = new HttpConnectionManagerParams();
    private volatile boolean shutdown = false;
    private ConnectionPool connectionPool = new ConnectionPool();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class ConnectionPool {
        private LinkedList freeConnections;
        private IdleConnectionHandler idleConnectionHandler;
        private final Map mapHosts;
        private int numConnections;
        private LinkedList waitingThreads;

        private ConnectionPool() {
            this.freeConnections = new LinkedList();
            this.waitingThreads = new LinkedList();
            this.mapHosts = new HashMap();
            this.idleConnectionHandler = new IdleConnectionHandler();
            this.numConnections = 0;
        }

        private synchronized void deleteConnection(HttpConnection httpConnection) {
            try {
                HostConfiguration hostConfigurationConfigurationForConnection = MultiThreadedHttpConnectionManager.this.configurationForConnection(httpConnection);
                if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                    Log log = MultiThreadedHttpConnectionManager.LOG;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Reclaiming connection, hostConfig=");
                    stringBuffer.append(hostConfigurationConfigurationForConnection);
                    log.debug(stringBuffer.toString());
                }
                httpConnection.close();
                HostConnectionPool hostPool = getHostPool(hostConfigurationConfigurationForConnection, true);
                hostPool.freeConnections.remove(httpConnection);
                int i11 = hostPool.numConnections - 1;
                hostPool.numConnections = i11;
                this.numConnections--;
                if (i11 == 0 && hostPool.waitingThreads.isEmpty()) {
                    this.mapHosts.remove(hostConfigurationConfigurationForConnection);
                }
                this.idleConnectionHandler.remove(httpConnection);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized void closeIdleConnections(long j11) {
            this.idleConnectionHandler.closeIdleConnections(j11);
        }

        public synchronized HttpConnection createConnection(HostConfiguration hostConfiguration) {
            HttpConnectionWithReference httpConnectionWithReference;
            try {
                HostConnectionPool hostPool = getHostPool(hostConfiguration, true);
                if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                    Log log = MultiThreadedHttpConnectionManager.LOG;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Allocating new connection, hostConfig=");
                    stringBuffer.append(hostConfiguration);
                    log.debug(stringBuffer.toString());
                }
                httpConnectionWithReference = new HttpConnectionWithReference(hostConfiguration);
                httpConnectionWithReference.getParams().setDefaults(MultiThreadedHttpConnectionManager.this.params);
                httpConnectionWithReference.setHttpConnectionManager(MultiThreadedHttpConnectionManager.this);
                this.numConnections++;
                hostPool.numConnections++;
                MultiThreadedHttpConnectionManager.storeReferenceToConnection(httpConnectionWithReference, hostConfiguration, this);
            } catch (Throwable th2) {
                throw th2;
            }
            return httpConnectionWithReference;
        }

        public synchronized void deleteClosedConnections() {
            Iterator it = this.freeConnections.iterator();
            while (it.hasNext()) {
                HttpConnection httpConnection = (HttpConnection) it.next();
                if (!httpConnection.isOpen()) {
                    it.remove();
                    deleteConnection(httpConnection);
                }
            }
        }

        public synchronized void deleteLeastUsedConnection() {
            try {
                HttpConnection httpConnection = (HttpConnection) this.freeConnections.removeFirst();
                if (httpConnection != null) {
                    deleteConnection(httpConnection);
                } else if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                    MultiThreadedHttpConnectionManager.LOG.debug("Attempted to reclaim an unused connection but there were none.");
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized HttpConnection getFreeConnection(HostConfiguration hostConfiguration) {
            HttpConnectionWithReference httpConnectionWithReference;
            try {
                HostConnectionPool hostPool = getHostPool(hostConfiguration, false);
                if (hostPool == null || hostPool.freeConnections.size() <= 0) {
                    if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                        Log log = MultiThreadedHttpConnectionManager.LOG;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("There were no free connections to get, hostConfig=");
                        stringBuffer.append(hostConfiguration);
                        log.debug(stringBuffer.toString());
                    }
                    httpConnectionWithReference = null;
                } else {
                    httpConnectionWithReference = (HttpConnectionWithReference) hostPool.freeConnections.removeLast();
                    this.freeConnections.remove(httpConnectionWithReference);
                    MultiThreadedHttpConnectionManager.storeReferenceToConnection(httpConnectionWithReference, hostConfiguration, this);
                    if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                        Log log2 = MultiThreadedHttpConnectionManager.LOG;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Getting free connection, hostConfig=");
                        stringBuffer2.append(hostConfiguration);
                        log2.debug(stringBuffer2.toString());
                    }
                    this.idleConnectionHandler.remove(httpConnectionWithReference);
                }
            } catch (Throwable th2) {
                throw th2;
            }
            return httpConnectionWithReference;
        }

        public synchronized HostConnectionPool getHostPool(HostConfiguration hostConfiguration, boolean z11) {
            HostConnectionPool hostConnectionPool;
            MultiThreadedHttpConnectionManager.LOG.trace("enter HttpConnectionManager.ConnectionPool.getHostPool(HostConfiguration)");
            hostConnectionPool = (HostConnectionPool) this.mapHosts.get(hostConfiguration);
            if (hostConnectionPool == null && z11) {
                hostConnectionPool = new HostConnectionPool();
                hostConnectionPool.hostConfiguration = hostConfiguration;
                this.mapHosts.put(hostConfiguration, hostConnectionPool);
            }
            return hostConnectionPool;
        }

        public synchronized void handleLostConnection(HostConfiguration hostConfiguration) {
            try {
                HostConnectionPool hostPool = getHostPool(hostConfiguration, true);
                int i11 = hostPool.numConnections - 1;
                hostPool.numConnections = i11;
                if (i11 == 0 && hostPool.waitingThreads.isEmpty()) {
                    this.mapHosts.remove(hostConfiguration);
                }
                this.numConnections--;
                notifyWaitingThread(hostConfiguration);
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public synchronized void notifyWaitingThread(HostConfiguration hostConfiguration) {
            notifyWaitingThread(getHostPool(hostConfiguration, true));
        }

        public synchronized void shutdown() {
            try {
                Iterator it = this.freeConnections.iterator();
                while (it.hasNext()) {
                    HttpConnection httpConnection = (HttpConnection) it.next();
                    it.remove();
                    httpConnection.close();
                }
                MultiThreadedHttpConnectionManager.shutdownCheckedOutConnections(this);
                Iterator it2 = this.waitingThreads.iterator();
                while (it2.hasNext()) {
                    WaitingThread waitingThread = (WaitingThread) it2.next();
                    it2.remove();
                    waitingThread.interruptedByConnectionPool = true;
                    waitingThread.thread.interrupt();
                }
                this.mapHosts.clear();
                this.idleConnectionHandler.removeAll();
            } catch (Throwable th2) {
                throw th2;
            }
        }

        public void freeConnection(HttpConnection httpConnection) {
            HostConfiguration hostConfigurationConfigurationForConnection = MultiThreadedHttpConnectionManager.this.configurationForConnection(httpConnection);
            if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                Log log = MultiThreadedHttpConnectionManager.LOG;
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append("Freeing connection, hostConfig=");
                stringBuffer.append(hostConfigurationConfigurationForConnection);
                log.debug(stringBuffer.toString());
            }
            synchronized (this) {
                try {
                    if (MultiThreadedHttpConnectionManager.this.shutdown) {
                        httpConnection.close();
                        return;
                    }
                    HostConnectionPool hostPool = getHostPool(hostConfigurationConfigurationForConnection, true);
                    hostPool.freeConnections.add(httpConnection);
                    if (hostPool.numConnections == 0) {
                        Log log2 = MultiThreadedHttpConnectionManager.LOG;
                        StringBuffer stringBuffer2 = new StringBuffer();
                        stringBuffer2.append("Host connection pool not found, hostConfig=");
                        stringBuffer2.append(hostConfigurationConfigurationForConnection);
                        log2.error(stringBuffer2.toString());
                        hostPool.numConnections = 1;
                    }
                    this.freeConnections.add(httpConnection);
                    MultiThreadedHttpConnectionManager.removeReferenceToConnection((HttpConnectionWithReference) httpConnection);
                    if (this.numConnections == 0) {
                        Log log3 = MultiThreadedHttpConnectionManager.LOG;
                        StringBuffer stringBuffer3 = new StringBuffer();
                        stringBuffer3.append("Host connection pool not found, hostConfig=");
                        stringBuffer3.append(hostConfigurationConfigurationForConnection);
                        log3.error(stringBuffer3.toString());
                        this.numConnections = 1;
                    }
                    this.idleConnectionHandler.add(httpConnection);
                    notifyWaitingThread(hostPool);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        public synchronized void notifyWaitingThread(HostConnectionPool hostConnectionPool) {
            WaitingThread waitingThread;
            try {
                if (hostConnectionPool.waitingThreads.size() > 0) {
                    if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                        Log log = MultiThreadedHttpConnectionManager.LOG;
                        StringBuffer stringBuffer = new StringBuffer();
                        stringBuffer.append("Notifying thread waiting on host pool, hostConfig=");
                        stringBuffer.append(hostConnectionPool.hostConfiguration);
                        log.debug(stringBuffer.toString());
                    }
                    waitingThread = (WaitingThread) hostConnectionPool.waitingThreads.removeFirst();
                    this.waitingThreads.remove(waitingThread);
                } else if (this.waitingThreads.size() > 0) {
                    if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                        MultiThreadedHttpConnectionManager.LOG.debug("No-one waiting on host pool, notifying next waiting thread.");
                    }
                    waitingThread = (WaitingThread) this.waitingThreads.removeFirst();
                    waitingThread.hostConnectionPool.waitingThreads.remove(waitingThread);
                } else {
                    if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                        MultiThreadedHttpConnectionManager.LOG.debug("Notifying no-one, there are no waiting threads");
                    }
                    waitingThread = null;
                }
                if (waitingThread != null) {
                    waitingThread.interruptedByConnectionPool = true;
                    waitingThread.thread.interrupt();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ConnectionSource {
        public ConnectionPool connectionPool;
        public HostConfiguration hostConfiguration;

        private ConnectionSource() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HostConnectionPool {
        public LinkedList freeConnections;
        public HostConfiguration hostConfiguration;
        public int numConnections;
        public LinkedList waitingThreads;

        private HostConnectionPool() {
            this.freeConnections = new LinkedList();
            this.waitingThreads = new LinkedList();
            this.numConnections = 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HttpConnectionAdapter extends HttpConnection {
        private HttpConnection wrappedConnection;

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isResponseAvailable() throws IOException {
            if (hasConnection()) {
                return this.wrappedConnection.isResponseAvailable();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void print(String str) throws IllegalStateException, IOException {
            if (!hasConnection()) {
                throw new IllegalStateException("Connection has been released");
            }
            this.wrappedConnection.print(str);
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void printLine() throws IllegalStateException, IOException {
            if (!hasConnection()) {
                throw new IllegalStateException("Connection has been released");
            }
            this.wrappedConnection.printLine();
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public String readLine() throws IllegalStateException, IOException {
            if (hasConnection()) {
                return this.wrappedConnection.readLine();
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void write(byte[] bArr, int i11, int i12) throws IllegalStateException, IOException {
            if (!hasConnection()) {
                throw new IllegalStateException("Connection has been released");
            }
            this.wrappedConnection.write(bArr, i11, i12);
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void writeLine() throws IllegalStateException, IOException {
            if (!hasConnection()) {
                throw new IllegalStateException("Connection has been released");
            }
            this.wrappedConnection.writeLine();
        }

        public HttpConnection getWrappedConnection() {
            return this.wrappedConnection;
        }

        public boolean hasConnection() {
            return this.wrappedConnection != null;
        }

        public HttpConnectionAdapter(HttpConnection httpConnection) {
            super(httpConnection.getHost(), httpConnection.getPort(), httpConnection.getProtocol());
            this.wrappedConnection = httpConnection;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void close() throws IOException {
            if (hasConnection()) {
                this.wrappedConnection.close();
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean closeIfStale() throws IOException {
            if (hasConnection()) {
                return this.wrappedConnection.closeIfStale();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void flushRequestOutputStream() throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.flushRequestOutputStream();
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public String getHost() {
            if (hasConnection()) {
                return this.wrappedConnection.getHost();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public HttpConnectionManager getHttpConnectionManager() {
            if (hasConnection()) {
                return this.wrappedConnection.getHttpConnectionManager();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public InputStream getLastResponseInputStream() {
            if (hasConnection()) {
                return this.wrappedConnection.getLastResponseInputStream();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public InetAddress getLocalAddress() {
            if (hasConnection()) {
                return this.wrappedConnection.getLocalAddress();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public HttpConnectionParams getParams() {
            if (hasConnection()) {
                return this.wrappedConnection.getParams();
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public int getPort() {
            if (hasConnection()) {
                return this.wrappedConnection.getPort();
            }
            return -1;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public Protocol getProtocol() {
            if (hasConnection()) {
                return this.wrappedConnection.getProtocol();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public String getProxyHost() {
            if (hasConnection()) {
                return this.wrappedConnection.getProxyHost();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public int getProxyPort() {
            if (hasConnection()) {
                return this.wrappedConnection.getProxyPort();
            }
            return -1;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public OutputStream getRequestOutputStream() throws IllegalStateException, IOException {
            if (hasConnection()) {
                return this.wrappedConnection.getRequestOutputStream();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public InputStream getResponseInputStream() throws IllegalStateException, IOException {
            if (hasConnection()) {
                return this.wrappedConnection.getResponseInputStream();
            }
            return null;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public int getSendBufferSize() throws SocketException {
            if (hasConnection()) {
                return this.wrappedConnection.getSendBufferSize();
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public int getSoTimeout() throws SocketException {
            if (hasConnection()) {
                return this.wrappedConnection.getSoTimeout();
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public String getVirtualHost() {
            if (hasConnection()) {
                return this.wrappedConnection.getVirtualHost();
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isOpen() {
            if (hasConnection()) {
                return this.wrappedConnection.isOpen();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isProxied() {
            if (hasConnection()) {
                return this.wrappedConnection.isProxied();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isResponseAvailable(int i11) throws IOException {
            if (hasConnection()) {
                return this.wrappedConnection.isResponseAvailable(i11);
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isSecure() {
            if (hasConnection()) {
                return this.wrappedConnection.isSecure();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isStaleCheckingEnabled() {
            if (hasConnection()) {
                return this.wrappedConnection.isStaleCheckingEnabled();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public boolean isTransparent() {
            if (hasConnection()) {
                return this.wrappedConnection.isTransparent();
            }
            return false;
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void open() throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.open();
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void releaseConnection() {
            if (!isLocked() && hasConnection()) {
                HttpConnection httpConnection = this.wrappedConnection;
                this.wrappedConnection = null;
                httpConnection.releaseConnection();
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setConnectionTimeout(int i11) {
            if (hasConnection()) {
                this.wrappedConnection.setConnectionTimeout(i11);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setHost(String str) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setHost(str);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setHttpConnectionManager(HttpConnectionManager httpConnectionManager) {
            if (hasConnection()) {
                this.wrappedConnection.setHttpConnectionManager(httpConnectionManager);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setLastResponseInputStream(InputStream inputStream) {
            if (hasConnection()) {
                this.wrappedConnection.setLastResponseInputStream(inputStream);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setLocalAddress(InetAddress inetAddress) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setLocalAddress(inetAddress);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setParams(HttpConnectionParams httpConnectionParams) {
            if (hasConnection()) {
                this.wrappedConnection.setParams(httpConnectionParams);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setPort(int i11) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setPort(i11);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setProtocol(Protocol protocol) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setProtocol(protocol);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setProxyHost(String str) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setProxyHost(str);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setProxyPort(int i11) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setProxyPort(i11);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setSendBufferSize(int i11) throws SocketException {
            if (hasConnection()) {
                this.wrappedConnection.setSendBufferSize(i11);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setSoTimeout(int i11) throws IllegalStateException, SocketException {
            if (hasConnection()) {
                this.wrappedConnection.setSoTimeout(i11);
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setSocketTimeout(int i11) throws IllegalStateException, SocketException {
            if (hasConnection()) {
                this.wrappedConnection.setSocketTimeout(i11);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setStaleCheckingEnabled(boolean z11) {
            if (hasConnection()) {
                this.wrappedConnection.setStaleCheckingEnabled(z11);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void setVirtualHost(String str) throws IllegalStateException {
            if (hasConnection()) {
                this.wrappedConnection.setVirtualHost(str);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void shutdownOutput() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            if (hasConnection()) {
                this.wrappedConnection.shutdownOutput();
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void tunnelCreated() throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.tunnelCreated();
            }
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void print(String str, String str2) throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.print(str, str2);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void printLine(String str) throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.printLine(str);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public String readLine(String str) throws IllegalStateException, IOException {
            if (hasConnection()) {
                return this.wrappedConnection.readLine(str);
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void write(byte[] bArr) throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.write(bArr);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void writeLine(byte[] bArr) throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.writeLine(bArr);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }

        @Override // org.apache.commons.httpclient.HttpConnection
        public void printLine(String str, String str2) throws IllegalStateException, IOException {
            if (hasConnection()) {
                this.wrappedConnection.printLine(str, str2);
                return;
            }
            throw new IllegalStateException("Connection has been released");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ReferenceQueueThread extends Thread {
        private volatile boolean shutdown = false;

        public void shutdown() {
            this.shutdown = true;
            interrupt();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws InterruptedException {
            while (!this.shutdown) {
                try {
                    Reference referenceRemove = MultiThreadedHttpConnectionManager.REFERENCE_QUEUE.remove();
                    if (referenceRemove != null) {
                        handleReference(referenceRemove);
                    }
                } catch (InterruptedException e11) {
                    MultiThreadedHttpConnectionManager.LOG.debug("ReferenceQueueThread interrupted", e11);
                }
            }
        }

        public ReferenceQueueThread() {
            setDaemon(true);
            setName("MultiThreadedHttpConnectionManager cleanup");
        }

        private void handleReference(Reference reference) {
            ConnectionSource connectionSource;
            synchronized (MultiThreadedHttpConnectionManager.REFERENCE_TO_CONNECTION_SOURCE) {
                connectionSource = (ConnectionSource) MultiThreadedHttpConnectionManager.REFERENCE_TO_CONNECTION_SOURCE.remove(reference);
            }
            if (connectionSource != null) {
                if (MultiThreadedHttpConnectionManager.LOG.isDebugEnabled()) {
                    Log log = MultiThreadedHttpConnectionManager.LOG;
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Connection reclaimed by garbage collector, hostConfig=");
                    stringBuffer.append(connectionSource.hostConfiguration);
                    log.debug(stringBuffer.toString());
                }
                connectionSource.connectionPool.handleLostConnection(connectionSource.hostConfiguration);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class WaitingThread {
        public HostConnectionPool hostConnectionPool;
        public boolean interruptedByConnectionPool;
        public Thread thread;

        private WaitingThread() {
            this.interruptedByConnectionPool = false;
        }
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnection(HostConfiguration hostConfiguration) {
        while (true) {
            try {
                return getConnectionWithTimeout(hostConfiguration, 0L);
            } catch (ConnectionPoolTimeoutException e11) {
                LOG.debug("Unexpected exception while waiting for connection", e11);
            }
        }
    }

    public int getConnectionsInPool(HostConfiguration hostConfiguration) {
        int i11;
        synchronized (this.connectionPool) {
            try {
                HostConnectionPool hostPool = this.connectionPool.getHostPool(hostConfiguration, false);
                i11 = hostPool != null ? hostPool.numConnections : 0;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return i11;
    }

    public int getConnectionsInUse(HostConfiguration hostConfiguration) {
        return getConnectionsInPool(hostConfiguration);
    }

    public synchronized void shutdown() {
        synchronized (this.connectionPool) {
            try {
                if (!this.shutdown) {
                    this.shutdown = true;
                    this.connectionPool.shutdown();
                }
            } finally {
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class HttpConnectionWithReference extends HttpConnection {
        public WeakReference reference;

        public HttpConnectionWithReference(HostConfiguration hostConfiguration) {
            super(hostConfiguration);
            this.reference = new WeakReference(this, MultiThreadedHttpConnectionManager.REFERENCE_QUEUE);
        }
    }

    static {
        Class clsClass$ = f141273x99592cd0;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.MultiThreadedHttpConnectionManager");
            f141273x99592cd0 = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
        REFERENCE_TO_CONNECTION_SOURCE = new HashMap();
        REFERENCE_QUEUE = new ReferenceQueue();
        ALL_CONNECTION_MANAGERS = new WeakHashMap();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public HostConfiguration configurationForConnection(HttpConnection httpConnection) {
        HostConfiguration hostConfiguration = new HostConfiguration();
        hostConfiguration.setHost(httpConnection.getHost(), httpConnection.getPort(), httpConnection.getProtocol());
        if (httpConnection.getLocalAddress() != null) {
            hostConfiguration.setLocalAddress(httpConnection.getLocalAddress());
        }
        if (httpConnection.getProxyHost() != null) {
            hostConfiguration.setProxy(httpConnection.getProxyHost(), httpConnection.getProxyPort());
        }
        return hostConfiguration;
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x0109 A[Catch: all -> 0x0044, PHI: r15 r16
  0x0109: PHI (r15v9 org.apache.commons.httpclient.MultiThreadedHttpConnectionManager$WaitingThread) = 
  (r15v3 org.apache.commons.httpclient.MultiThreadedHttpConnectionManager$WaitingThread)
  (r15v10 org.apache.commons.httpclient.MultiThreadedHttpConnectionManager$WaitingThread)
 binds: [B:56:0x00ec, B:63:0x0107] A[DONT_GENERATE, DONT_INLINE]
  0x0109: PHI (r16v6 long) = (r16v3 long), (r16v1 long) binds: [B:56:0x00ec, B:63:0x0107] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0013, B:10:0x0031, B:12:0x0035, B:14:0x003d, B:17:0x0047, B:19:0x004b, B:21:0x0053, B:22:0x005a, B:24:0x005e, B:26:0x006a, B:69:0x0123, B:71:0x0127, B:73:0x0137, B:74:0x013a, B:62:0x00f9, B:64:0x0109, B:53:0x00da, B:55:0x00de, B:75:0x013b, B:76:0x0143, B:77:0x0144), top: B:81:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0127 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0013, B:10:0x0031, B:12:0x0035, B:14:0x003d, B:17:0x0047, B:19:0x004b, B:21:0x0053, B:22:0x005a, B:24:0x005e, B:26:0x006a, B:69:0x0123, B:71:0x0127, B:73:0x0137, B:74:0x013a, B:62:0x00f9, B:64:0x0109, B:53:0x00da, B:55:0x00de, B:75:0x013b, B:76:0x0143, B:77:0x0144), top: B:81:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0137 A[Catch: all -> 0x0044, TryCatch #0 {all -> 0x0044, blocks: (B:4:0x0013, B:10:0x0031, B:12:0x0035, B:14:0x003d, B:17:0x0047, B:19:0x004b, B:21:0x0053, B:22:0x005a, B:24:0x005e, B:26:0x006a, B:69:0x0123, B:71:0x0127, B:73:0x0137, B:74:0x013a, B:62:0x00f9, B:64:0x0109, B:53:0x00da, B:55:0x00de, B:75:0x013b, B:76:0x0143, B:77:0x0144), top: B:81:0x0013 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private HttpConnection doGetConnection(HostConfiguration hostConfiguration, long j11) throws ConnectionPoolTimeoutException {
        HttpConnection freeConnection;
        int maxConnectionsPerHost = this.params.getMaxConnectionsPerHost(hostConfiguration);
        int maxTotalConnections = this.params.getMaxTotalConnections();
        synchronized (this.connectionPool) {
            try {
                HostConfiguration hostConfiguration2 = new HostConfiguration(hostConfiguration);
                boolean z11 = true;
                HostConnectionPool hostPool = this.connectionPool.getHostPool(hostConfiguration2, true);
                long j12 = 0;
                if (j11 <= 0) {
                    z11 = false;
                }
                long jCurrentTimeMillis = j11;
                long jCurrentTimeMillis2 = 0;
                freeConnection = null;
                WaitingThread waitingThread = null;
                while (freeConnection == null) {
                    if (this.shutdown) {
                        throw new IllegalStateException("Connection factory has been shutdown.");
                    }
                    if (hostPool.freeConnections.size() > 0) {
                        freeConnection = this.connectionPool.getFreeConnection(hostConfiguration2);
                    } else if (hostPool.numConnections < maxConnectionsPerHost && this.connectionPool.numConnections < maxTotalConnections) {
                        freeConnection = this.connectionPool.createConnection(hostConfiguration2);
                    } else if (hostPool.numConnections >= maxConnectionsPerHost || this.connectionPool.freeConnections.size() <= 0) {
                        try {
                            if (z11 && jCurrentTimeMillis <= j12) {
                                throw new ConnectionPoolTimeoutException("Timeout waiting for connection");
                            }
                            try {
                                Log log = LOG;
                                if (log.isDebugEnabled()) {
                                    StringBuffer stringBuffer = new StringBuffer();
                                    stringBuffer.append("Unable to get a connection, waiting..., hostConfig=");
                                    stringBuffer.append(hostConfiguration2);
                                    log.debug(stringBuffer.toString());
                                }
                                if (waitingThread == null) {
                                    WaitingThread waitingThread2 = new WaitingThread();
                                    try {
                                        waitingThread2.hostConnectionPool = hostPool;
                                        waitingThread2.thread = Thread.currentThread();
                                        waitingThread = waitingThread2;
                                    } catch (InterruptedException e11) {
                                        e = e11;
                                        waitingThread = waitingThread2;
                                    } catch (Throwable th2) {
                                        th = th2;
                                        waitingThread = waitingThread2;
                                        if (!waitingThread.interruptedByConnectionPool) {
                                        }
                                        if (z11) {
                                        }
                                        throw th;
                                    }
                                } else {
                                    waitingThread.interruptedByConnectionPool = false;
                                }
                                if (z11) {
                                    jCurrentTimeMillis2 = System.currentTimeMillis();
                                }
                                hostPool.waitingThreads.addLast(waitingThread);
                                this.connectionPool.waitingThreads.addLast(waitingThread);
                                this.connectionPool.wait(jCurrentTimeMillis);
                                if (!waitingThread.interruptedByConnectionPool) {
                                    hostPool.waitingThreads.remove(waitingThread);
                                    this.connectionPool.waitingThreads.remove(waitingThread);
                                }
                            } catch (InterruptedException e12) {
                                e = e12;
                            }
                            if (z11) {
                                jCurrentTimeMillis -= System.currentTimeMillis() - jCurrentTimeMillis2;
                            }
                            j12 = 0;
                            boolean z12 = waitingThread.interruptedByConnectionPool;
                            if (!z12) {
                                LOG.debug("Interrupted while waiting for connection", e);
                                throw new IllegalThreadStateException("Interrupted while waiting in MultiThreadedHttpConnectionManager");
                            }
                            if (!z12) {
                                hostPool.waitingThreads.remove(waitingThread);
                                this.connectionPool.waitingThreads.remove(waitingThread);
                            }
                            if (z11) {
                            }
                            j12 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            if (!waitingThread.interruptedByConnectionPool) {
                                hostPool.waitingThreads.remove(waitingThread);
                                this.connectionPool.waitingThreads.remove(waitingThread);
                            }
                            if (z11) {
                                System.currentTimeMillis();
                            }
                            throw th;
                        }
                        e = e12;
                    } else {
                        this.connectionPool.deleteLeastUsedConnection();
                        freeConnection = this.connectionPool.createConnection(hostConfiguration2);
                    }
                }
            } finally {
            }
        }
        return freeConnection;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeReferenceToConnection(HttpConnectionWithReference httpConnectionWithReference) {
        Map map = REFERENCE_TO_CONNECTION_SOURCE;
        synchronized (map) {
            map.remove(httpConnectionWithReference.reference);
        }
    }

    public static void shutdownAll() {
        synchronized (REFERENCE_TO_CONNECTION_SOURCE) {
            try {
                synchronized (ALL_CONNECTION_MANAGERS) {
                    try {
                        for (MultiThreadedHttpConnectionManager multiThreadedHttpConnectionManager : (MultiThreadedHttpConnectionManager[]) ALL_CONNECTION_MANAGERS.keySet().toArray(new MultiThreadedHttpConnectionManager[ALL_CONNECTION_MANAGERS.size()])) {
                            if (multiThreadedHttpConnectionManager != null) {
                                multiThreadedHttpConnectionManager.shutdown();
                            }
                        }
                    } finally {
                    }
                }
                ReferenceQueueThread referenceQueueThread = REFERENCE_QUEUE_THREAD;
                if (referenceQueueThread != null) {
                    referenceQueueThread.shutdown();
                    REFERENCE_QUEUE_THREAD = null;
                }
                REFERENCE_TO_CONNECTION_SOURCE.clear();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void shutdownCheckedOutConnections(ConnectionPool connectionPool) throws IOException {
        ArrayList arrayList = new ArrayList();
        Map map = REFERENCE_TO_CONNECTION_SOURCE;
        synchronized (map) {
            try {
                Iterator it = map.keySet().iterator();
                while (it.hasNext()) {
                    Reference reference = (Reference) it.next();
                    if (((ConnectionSource) REFERENCE_TO_CONNECTION_SOURCE.get(reference)).connectionPool == connectionPool) {
                        it.remove();
                        HttpConnection httpConnection = (HttpConnection) reference.get();
                        if (httpConnection != null) {
                            arrayList.add(httpConnection);
                        }
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            HttpConnection httpConnection2 = (HttpConnection) it2.next();
            httpConnection2.close();
            httpConnection2.setHttpConnectionManager(null);
            httpConnection2.releaseConnection();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void storeReferenceToConnection(HttpConnectionWithReference httpConnectionWithReference, HostConfiguration hostConfiguration, ConnectionPool connectionPool) {
        ConnectionSource connectionSource = new ConnectionSource();
        connectionSource.connectionPool = connectionPool;
        connectionSource.hostConfiguration = hostConfiguration;
        Map map = REFERENCE_TO_CONNECTION_SOURCE;
        synchronized (map) {
            try {
                if (REFERENCE_QUEUE_THREAD == null) {
                    ReferenceQueueThread referenceQueueThread = new ReferenceQueueThread();
                    REFERENCE_QUEUE_THREAD = referenceQueueThread;
                    referenceQueueThread.start();
                }
                map.put(httpConnectionWithReference.reference, connectionSource);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void closeIdleConnections(long j11) {
        this.connectionPool.closeIdleConnections(j11);
        deleteClosedConnections();
    }

    public void deleteClosedConnections() {
        this.connectionPool.deleteClosedConnections();
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnectionWithTimeout(HostConfiguration hostConfiguration, long j11) throws ConnectionPoolTimeoutException {
        Log log = LOG;
        log.trace("enter HttpConnectionManager.getConnectionWithTimeout(HostConfiguration, long)");
        if (hostConfiguration == null) {
            throw new IllegalArgumentException("hostConfiguration is null");
        }
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("HttpConnectionManager.getConnection:  config = ");
            stringBuffer.append(hostConfiguration);
            stringBuffer.append(", timeout = ");
            stringBuffer.append(j11);
            log.debug(stringBuffer.toString());
        }
        return new HttpConnectionAdapter(doGetConnection(hostConfiguration, j11));
    }

    public int getConnectionsInUse() {
        return getConnectionsInPool();
    }

    public int getMaxConnectionsPerHost() {
        return this.params.getDefaultMaxConnectionsPerHost();
    }

    public int getMaxTotalConnections() {
        return this.params.getMaxTotalConnections();
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnectionManagerParams getParams() {
        return this.params;
    }

    public boolean isConnectionStaleCheckingEnabled() {
        return this.params.isStaleCheckingEnabled();
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void releaseConnection(HttpConnection httpConnection) throws IOException {
        LOG.trace("enter HttpConnectionManager.releaseConnection(HttpConnection)");
        if (httpConnection instanceof HttpConnectionAdapter) {
            httpConnection = ((HttpConnectionAdapter) httpConnection).getWrappedConnection();
        }
        SimpleHttpConnectionManager.finishLastResponse(httpConnection);
        this.connectionPool.freeConnection(httpConnection);
    }

    public void setConnectionStaleCheckingEnabled(boolean z11) {
        this.params.setStaleCheckingEnabled(z11);
    }

    public void setMaxConnectionsPerHost(int i11) {
        this.params.setDefaultMaxConnectionsPerHost(i11);
    }

    public void setMaxTotalConnections(int i11) {
        this.params.setMaxTotalConnections(i11);
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public void setParams(HttpConnectionManagerParams httpConnectionManagerParams) {
        if (httpConnectionManagerParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpConnectionManagerParams;
    }

    public MultiThreadedHttpConnectionManager() {
        synchronized (ALL_CONNECTION_MANAGERS) {
            ALL_CONNECTION_MANAGERS.put(this, null);
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    @Override // org.apache.commons.httpclient.HttpConnectionManager
    public HttpConnection getConnection(HostConfiguration hostConfiguration, long j11) throws HttpException {
        LOG.trace("enter HttpConnectionManager.getConnection(HostConfiguration, long)");
        try {
            return getConnectionWithTimeout(hostConfiguration, j11);
        } catch (ConnectionPoolTimeoutException e11) {
            throw new HttpException(e11.getMessage());
        }
    }

    public int getConnectionsInPool() {
        int i11;
        synchronized (this.connectionPool) {
            i11 = this.connectionPool.numConnections;
        }
        return i11;
    }
}
