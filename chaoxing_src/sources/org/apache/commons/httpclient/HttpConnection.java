package org.apache.commons.httpclient;

import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.InetAddress;
import java.net.Socket;
import java.net.SocketException;
import org.apache.commons.httpclient.params.HttpConnectionParams;
import org.apache.commons.httpclient.protocol.Protocol;
import org.apache.commons.httpclient.protocol.SecureProtocolSocketFactory;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.httpclient.util.ExceptionUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HttpConnection {
    private static final byte[] CRLF = {13, 10};
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HttpConnection;
    private String hostName;
    private HttpConnectionManager httpConnectionManager;
    private InputStream inputStream;
    protected boolean isOpen;
    private InputStream lastResponseInputStream;
    private InetAddress localAddress;
    private boolean locked;
    private OutputStream outputStream;
    private HttpConnectionParams params;
    private int portNumber;
    private Protocol protocolInUse;
    private String proxyHostName;
    private int proxyPortNumber;
    private Socket socket;
    private boolean tunnelEstablished;
    private boolean usingSecureSocket;

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HttpConnection;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HttpConnection");
            class$org$apache$commons$httpclient$HttpConnection = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public HttpConnection(String str, int i11) {
        this(null, -1, str, null, i11, Protocol.getProtocol("http"));
    }

    public boolean isResponseAvailable() throws IOException {
        LOG.trace("enter HttpConnection.isResponseAvailable()");
        return this.isOpen && this.inputStream.available() > 0;
    }

    public void print(String str) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.print(String)");
        write(EncodingUtil.getBytes(str, "ISO-8859-1"));
    }

    public void printLine(String str) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.printLine(String)");
        writeLine(EncodingUtil.getBytes(str, "ISO-8859-1"));
    }

    public String readLine() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.readLine()");
        assertOpen();
        return HttpParser.readLine(this.inputStream);
    }

    public void write(byte[] bArr) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.write(byte[])");
        write(bArr, 0, bArr.length);
    }

    public void writeLine(byte[] bArr) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.writeLine(byte[])");
        write(bArr);
        writeLine();
    }

    public HttpConnection(String str, int i11, Protocol protocol) {
        this(null, -1, str, null, i11, protocol);
    }

    public void assertNotOpen() throws IllegalStateException {
        if (this.isOpen) {
            throw new IllegalStateException("Connection is open");
        }
    }

    public void assertOpen() throws IllegalStateException {
        if (!this.isOpen) {
            throw new IllegalStateException("Connection is not open");
        }
    }

    public void close() throws IOException {
        LOG.trace("enter HttpConnection.close()");
        closeSocketAndStreams();
    }

    public boolean closeIfStale() throws IOException {
        if (!this.isOpen || !isStale()) {
            return false;
        }
        LOG.debug("Connection is stale, closing...");
        close();
        return true;
    }

    public void closeSocketAndStreams() throws IOException {
        LOG.trace("enter HttpConnection.closeSockedAndStreams()");
        this.isOpen = false;
        this.lastResponseInputStream = null;
        OutputStream outputStream = this.outputStream;
        if (outputStream != null) {
            this.outputStream = null;
            try {
                outputStream.close();
            } catch (Exception e11) {
                LOG.debug("Exception caught when closing output", e11);
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            this.inputStream = null;
            try {
                inputStream.close();
            } catch (Exception e12) {
                LOG.debug("Exception caught when closing input", e12);
            }
        }
        Socket socket = this.socket;
        if (socket != null) {
            this.socket = null;
            try {
                socket.close();
            } catch (Exception e13) {
                LOG.debug("Exception caught when closing socket", e13);
            }
        }
        this.tunnelEstablished = false;
        this.usingSecureSocket = false;
    }

    public void flushRequestOutputStream() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.flushRequestOutputStream()");
        assertOpen();
        this.outputStream.flush();
    }

    public String getHost() {
        return this.hostName;
    }

    public HttpConnectionManager getHttpConnectionManager() {
        return this.httpConnectionManager;
    }

    public InputStream getLastResponseInputStream() {
        return this.lastResponseInputStream;
    }

    public InetAddress getLocalAddress() {
        return this.localAddress;
    }

    public HttpConnectionParams getParams() {
        return this.params;
    }

    public int getPort() {
        int i11 = this.portNumber;
        return i11 < 0 ? isSecure() ? 443 : 80 : i11;
    }

    public Protocol getProtocol() {
        return this.protocolInUse;
    }

    public String getProxyHost() {
        return this.proxyHostName;
    }

    public int getProxyPort() {
        return this.proxyPortNumber;
    }

    public OutputStream getRequestOutputStream() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.getRequestOutputStream()");
        assertOpen();
        OutputStream outputStream = this.outputStream;
        return Wire.CONTENT_WIRE.enabled() ? new WireLogOutputStream(outputStream, Wire.CONTENT_WIRE) : outputStream;
    }

    public InputStream getResponseInputStream() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.getResponseInputStream()");
        assertOpen();
        return this.inputStream;
    }

    public int getSendBufferSize() throws SocketException {
        Socket socket = this.socket;
        if (socket == null) {
            return -1;
        }
        return socket.getSendBufferSize();
    }

    public int getSoTimeout() throws SocketException {
        return this.params.getSoTimeout();
    }

    public Socket getSocket() {
        return this.socket;
    }

    public String getVirtualHost() {
        return this.hostName;
    }

    public boolean isLocked() {
        return this.locked;
    }

    public boolean isOpen() {
        return this.isOpen;
    }

    public boolean isProxied() {
        return this.proxyHostName != null && this.proxyPortNumber > 0;
    }

    public boolean isSecure() {
        return this.protocolInUse.isSecure();
    }

    public boolean isStale() throws IOException {
        if (!this.isOpen) {
            return true;
        }
        boolean z11 = false;
        try {
            if (this.inputStream.available() > 0) {
                return false;
            }
            try {
                this.socket.setSoTimeout(1);
                this.inputStream.mark(1);
                if (this.inputStream.read() == -1) {
                    z11 = true;
                } else {
                    this.inputStream.reset();
                }
                return z11;
            } finally {
                this.socket.setSoTimeout(this.params.getSoTimeout());
            }
        } catch (InterruptedIOException e11) {
            if (ExceptionUtil.isSocketTimeoutException(e11)) {
                return false;
            }
            throw e11;
        } catch (IOException e12) {
            LOG.debug("An error occurred while reading from the socket, is appears to be stale", e12);
            return true;
        }
    }

    public boolean isStaleCheckingEnabled() {
        return this.params.isStaleCheckingEnabled();
    }

    public void open() throws IllegalStateException, IOException {
        Log log = LOG;
        log.trace("enter HttpConnection.open()");
        String str = this.proxyHostName;
        String str2 = str == null ? this.hostName : str;
        int i11 = str == null ? this.portNumber : this.proxyPortNumber;
        assertNotOpen();
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Open connection to ");
            stringBuffer.append(str2);
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(i11);
            log.debug(stringBuffer.toString());
        }
        try {
            if (this.socket == null) {
                this.usingSecureSocket = isSecure() && !isProxied();
                this.socket = ((isSecure() && isProxied()) ? Protocol.getProtocol("http").getSocketFactory() : this.protocolInUse.getSocketFactory()).createSocket(str2, i11, this.localAddress, 0, this.params);
            }
            this.socket.setTcpNoDelay(this.params.getTcpNoDelay());
            this.socket.setSoTimeout(this.params.getSoTimeout());
            int linger = this.params.getLinger();
            if (linger >= 0) {
                this.socket.setSoLinger(linger > 0, linger);
            }
            int sendBufferSize = this.params.getSendBufferSize();
            if (sendBufferSize >= 0) {
                this.socket.setSendBufferSize(sendBufferSize);
            }
            int receiveBufferSize = this.params.getReceiveBufferSize();
            if (receiveBufferSize >= 0) {
                this.socket.setReceiveBufferSize(receiveBufferSize);
            }
            int sendBufferSize2 = this.socket.getSendBufferSize();
            int i12 = 2048;
            if (sendBufferSize2 > 2048 || sendBufferSize2 <= 0) {
                sendBufferSize2 = 2048;
            }
            int receiveBufferSize2 = this.socket.getReceiveBufferSize();
            if (receiveBufferSize2 <= 2048 && receiveBufferSize2 > 0) {
                i12 = receiveBufferSize2;
            }
            this.inputStream = new BufferedInputStream(this.socket.getInputStream(), i12);
            this.outputStream = new BufferedOutputStream(this.socket.getOutputStream(), sendBufferSize2);
            this.isOpen = true;
        } catch (IOException e11) {
            closeSocketAndStreams();
            throw e11;
        }
    }

    public void releaseConnection() {
        Log log = LOG;
        log.trace("enter HttpConnection.releaseConnection()");
        if (this.locked) {
            log.debug("Connection is locked.  Call to releaseConnection() ignored.");
        } else if (this.httpConnectionManager == null) {
            log.warn("HttpConnectionManager is null.  Connection cannot be released.");
        } else {
            log.debug("Releasing connection back to connection manager.");
            this.httpConnectionManager.releaseConnection(this);
        }
    }

    public void setConnectionTimeout(int i11) {
        this.params.setConnectionTimeout(i11);
    }

    public void setHost(String str) throws IllegalStateException {
        if (str == null) {
            throw new IllegalArgumentException("host parameter is null");
        }
        assertNotOpen();
        this.hostName = str;
    }

    public void setHttpConnectionManager(HttpConnectionManager httpConnectionManager) {
        this.httpConnectionManager = httpConnectionManager;
    }

    public void setLastResponseInputStream(InputStream inputStream) {
        this.lastResponseInputStream = inputStream;
    }

    public void setLocked(boolean z11) {
        this.locked = z11;
    }

    public void setParams(HttpConnectionParams httpConnectionParams) {
        if (httpConnectionParams == null) {
            throw new IllegalArgumentException("Parameters may not be null");
        }
        this.params = httpConnectionParams;
    }

    public void setSendBufferSize(int i11) throws SocketException {
        this.params.setSendBufferSize(i11);
    }

    public void setSoTimeout(int i11) throws IllegalStateException, SocketException {
        this.params.setSoTimeout(i11);
        Socket socket = this.socket;
        if (socket != null) {
            socket.setSoTimeout(i11);
        }
    }

    public void setStaleCheckingEnabled(boolean z11) {
        this.params.setStaleCheckingEnabled(z11);
    }

    public void shutdownOutput() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        LOG.trace("enter HttpConnection.shutdownOutput()");
        try {
            this.socket.getClass().getMethod("shutdownOutput", null).invoke(this.socket, null);
        } catch (Exception e11) {
            LOG.debug("Unexpected Exception caught", e11);
        }
    }

    public void tunnelCreated() throws IllegalStateException, IOException {
        Log log = LOG;
        log.trace("enter HttpConnection.tunnelCreated()");
        if (!isSecure() || !isProxied()) {
            throw new IllegalStateException("Connection must be secure and proxied to use this feature");
        }
        if (this.usingSecureSocket) {
            throw new IllegalStateException("Already using a secure socket");
        }
        if (log.isDebugEnabled()) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("Secure tunnel to ");
            stringBuffer.append(this.hostName);
            stringBuffer.append(Constants.COLON_SEPARATOR);
            stringBuffer.append(this.portNumber);
            log.debug(stringBuffer.toString());
        }
        this.socket = ((SecureProtocolSocketFactory) this.protocolInUse.getSocketFactory()).createSocket(this.socket, this.hostName, this.portNumber, true);
        int sendBufferSize = this.params.getSendBufferSize();
        if (sendBufferSize >= 0) {
            this.socket.setSendBufferSize(sendBufferSize);
        }
        int receiveBufferSize = this.params.getReceiveBufferSize();
        if (receiveBufferSize >= 0) {
            this.socket.setReceiveBufferSize(receiveBufferSize);
        }
        int sendBufferSize2 = this.socket.getSendBufferSize();
        if (sendBufferSize2 > 2048) {
            sendBufferSize2 = 2048;
        }
        int receiveBufferSize2 = this.socket.getReceiveBufferSize();
        this.inputStream = new BufferedInputStream(this.socket.getInputStream(), receiveBufferSize2 <= 2048 ? receiveBufferSize2 : 2048);
        this.outputStream = new BufferedOutputStream(this.socket.getOutputStream(), sendBufferSize2);
        this.usingSecureSocket = true;
        this.tunnelEstablished = true;
    }

    public HttpConnection(String str, String str2, int i11, Protocol protocol) {
        this(null, -1, str, str2, i11, protocol);
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public boolean isTransparent() {
        if (isProxied() && !this.tunnelEstablished) {
            return false;
        }
        return true;
    }

    public void print(String str, String str2) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.print(String)");
        write(EncodingUtil.getBytes(str, str2));
    }

    public void printLine(String str, String str2) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.printLine(String)");
        writeLine(EncodingUtil.getBytes(str, str2));
    }

    public void setLocalAddress(InetAddress inetAddress) throws IllegalStateException {
        assertNotOpen();
        this.localAddress = inetAddress;
    }

    public void setPort(int i11) throws IllegalStateException {
        assertNotOpen();
        this.portNumber = i11;
    }

    public void setProtocol(Protocol protocol) throws IllegalStateException {
        assertNotOpen();
        if (protocol != null) {
            this.protocolInUse = protocol;
            return;
        }
        throw new IllegalArgumentException("protocol is null");
    }

    public void setProxyHost(String str) throws IllegalStateException {
        assertNotOpen();
        this.proxyHostName = str;
    }

    public void setProxyPort(int i11) throws IllegalStateException {
        assertNotOpen();
        this.proxyPortNumber = i11;
    }

    public void setSocketTimeout(int i11) throws IllegalStateException, SocketException {
        assertOpen();
        Socket socket = this.socket;
        if (socket != null) {
            socket.setSoTimeout(i11);
        }
    }

    public void setVirtualHost(String str) throws IllegalStateException {
        assertNotOpen();
    }

    public void write(byte[] bArr, int i11, int i12) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.write(byte[], int, int)");
        if (i11 < 0) {
            throw new IllegalArgumentException("Array offset may not be negative");
        }
        if (i12 >= 0) {
            if (i11 + i12 <= bArr.length) {
                assertOpen();
                this.outputStream.write(bArr, i11, i12);
                return;
            }
            throw new IllegalArgumentException("Given offset and length exceed the array length");
        }
        throw new IllegalArgumentException("Array length may not be negative");
    }

    public HttpConnection(String str, int i11, String str2, int i12) {
        this(str, i11, str2, null, i12, Protocol.getProtocol("http"));
    }

    public boolean isResponseAvailable(int i11) throws IllegalStateException, IOException {
        Log log = LOG;
        log.trace("enter HttpConnection.isResponseAvailable(int)");
        assertOpen();
        boolean z11 = true;
        if (this.inputStream.available() > 0) {
            return true;
        }
        try {
        } catch (IOException e11) {
            LOG.debug("An error ocurred while resetting soTimeout, we will assume that no response is available.", e11);
        }
        try {
            try {
                this.socket.setSoTimeout(i11);
                this.inputStream.mark(1);
                if (this.inputStream.read() != -1) {
                    this.inputStream.reset();
                    log.debug("Input data available");
                } else {
                    log.debug("Input data not available");
                    z11 = false;
                }
                this.socket.setSoTimeout(this.params.getSoTimeout());
                return z11;
            } catch (Throwable th2) {
                try {
                    this.socket.setSoTimeout(this.params.getSoTimeout());
                } catch (IOException e12) {
                    LOG.debug("An error ocurred while resetting soTimeout, we will assume that no response is available.", e12);
                }
                throw th2;
            }
        } catch (InterruptedIOException e13) {
            if (ExceptionUtil.isSocketTimeoutException(e13)) {
                Log log2 = LOG;
                if (log2.isDebugEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append("Input data not available after ");
                    stringBuffer.append(i11);
                    stringBuffer.append(" ms");
                    log2.debug(stringBuffer.toString());
                }
                this.socket.setSoTimeout(this.params.getSoTimeout());
                return false;
            }
            throw e13;
        }
    }

    public String readLine(String str) throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.readLine()");
        assertOpen();
        return HttpParser.readLine(this.inputStream, str);
    }

    public void writeLine() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.writeLine()");
        write(CRLF);
    }

    public HttpConnection(HostConfiguration hostConfiguration) {
        this(hostConfiguration.getProxyHost(), hostConfiguration.getProxyPort(), hostConfiguration.getHost(), hostConfiguration.getPort(), hostConfiguration.getProtocol());
        this.localAddress = hostConfiguration.getLocalAddress();
    }

    public void printLine() throws IllegalStateException, IOException {
        LOG.trace("enter HttpConnection.printLine()");
        writeLine();
    }

    public HttpConnection(String str, int i11, String str2, String str3, int i12, Protocol protocol) {
        this(str, i11, str2, i12, protocol);
    }

    public HttpConnection(String str, int i11, String str2, int i12, Protocol protocol) {
        this.hostName = null;
        this.portNumber = -1;
        this.proxyHostName = null;
        this.proxyPortNumber = -1;
        this.socket = null;
        this.inputStream = null;
        this.outputStream = null;
        this.lastResponseInputStream = null;
        this.isOpen = false;
        this.params = new HttpConnectionParams();
        this.locked = false;
        this.usingSecureSocket = false;
        this.tunnelEstablished = false;
        if (str2 == null) {
            throw new IllegalArgumentException("host parameter is null");
        }
        if (protocol != null) {
            this.proxyHostName = str;
            this.proxyPortNumber = i11;
            this.hostName = str2;
            this.portNumber = protocol.resolvePort(i12);
            this.protocolInUse = protocol;
            return;
        }
        throw new IllegalArgumentException("protocol is null");
    }
}
