package com.networkbench.agent.impl.instrumentation;

import android.text.TextUtils;
import com.networkbench.agent.impl.harvest.Harvest;
import com.networkbench.agent.impl.harvest.HttpLibType;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingInputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSCountingOutputStream;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteEvent;
import com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener;
import com.networkbench.agent.impl.p374a.p375a.C29107b;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.C29245h;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import com.networkbench.agent.impl.p396e.p398b.C29318c;
import com.networkbench.agent.impl.util.C29680ae;
import com.networkbench.agent.impl.util.C29682ag;
import com.networkbench.agent.impl.util.C29709t;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.ProtocolException;
import java.net.URL;
import java.security.Permission;
import java.security.Principal;
import java.security.cert.Certificate;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class NBSHttpsURLConnectionExtension extends HttpsURLConnection {
    private static final InterfaceC29242e log = C29243f.m117462a();

    /* renamed from: a */
    NBSCountingInputStream f111227a;
    private HttpsURLConnection impl;
    private NBSTransactionState transactionState;

    @Override // java.net.URLConnection
    public Object getContent() throws IOException {
        getTransactionState();
        try {
            Object content = this.impl.getContent();
            if (this.impl.getContentLength() >= 0) {
                NBSTransactionState transactionState = getTransactionState();
                if (!transactionState.isComplete()) {
                    addTransactionAndErrorData(transactionState);
                }
            }
            return content;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderField(int i11) {
        getTransactionState();
        String headerField = this.impl.getHeaderField(i11);
        checkResponse();
        return headerField;
    }

    private NBSTransactionState getTransactionState() {
        if (this.transactionState == null) {
            NBSTransactionState nBSTransactionState = new NBSTransactionState();
            this.transactionState = nBSTransactionState;
            NBSTransactionStateUtil.setUrlAndCarrier(nBSTransactionState, this.impl);
        }
        return this.transactionState;
    }

    private void processAppendRequestProperty(String str, String str2) {
        if (this.transactionState.checkAmpsHeader(str)) {
            this.impl.setRequestProperty(str, str2);
            this.transactionState.getApmsList().put(str, str2);
        } else {
            this.impl.addRequestProperty(str, str2);
        }
        this.transactionState.requestHeaderParam.put(str.toLowerCase(), this.impl.getRequestProperty(str));
        getTransactionState().setNBSRequestHeader(str, this.impl.getRequestProperty(str));
    }

    @Override // java.net.HttpURLConnection
    public void disconnect() {
        try {
            NBSTransactionState nBSTransactionState = this.transactionState;
            if (nBSTransactionState != null && !nBSTransactionState.isComplete()) {
                NBSTransactionState nBSTransactionState2 = this.transactionState;
                if (nBSTransactionState2.isConnect) {
                    addTransactionAndErrorData(nBSTransactionState2);
                }
            }
        } catch (Throwable unused) {
        }
        this.impl.disconnect();
    }

    @Override // java.net.URLConnection
    public boolean getAllowUserInteraction() {
        return this.impl.getAllowUserInteraction();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public String getCipherSuite() {
        return this.impl.getCipherSuite();
    }

    @Override // java.net.URLConnection
    public int getConnectTimeout() {
        return this.impl.getConnectTimeout();
    }

    @Override // java.net.URLConnection
    public boolean getDefaultUseCaches() {
        return this.impl.getDefaultUseCaches();
    }

    @Override // java.net.URLConnection
    public boolean getDoInput() {
        return this.impl.getDoInput();
    }

    @Override // java.net.URLConnection
    public boolean getDoOutput() {
        return this.impl.getDoOutput();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public HostnameVerifier getHostnameVerifier() {
        return this.impl.getHostnameVerifier();
    }

    @Override // java.net.HttpURLConnection
    public boolean getInstanceFollowRedirects() {
        return this.impl.getInstanceFollowRedirects();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getLocalCertificates() {
        return this.impl.getLocalCertificates();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getLocalPrincipal() {
        return this.impl.getLocalPrincipal();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Principal getPeerPrincipal() throws SSLPeerUnverifiedException {
        return this.impl.getPeerPrincipal();
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public Permission getPermission() throws IOException {
        return this.impl.getPermission();
    }

    @Override // java.net.URLConnection
    public int getReadTimeout() {
        return this.impl.getReadTimeout();
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getRequestProperties() {
        return this.impl.getRequestProperties();
    }

    @Override // java.net.URLConnection
    public String getRequestProperty(String str) {
        return this.impl.getRequestProperty(str);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public SSLSocketFactory getSSLSocketFactory() {
        return this.impl.getSSLSocketFactory();
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public Certificate[] getServerCertificates() throws SSLPeerUnverifiedException {
        try {
            return this.impl.getServerCertificates();
        } catch (SSLPeerUnverifiedException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.URLConnection
    public URL getURL() {
        return this.impl.getURL();
    }

    @Override // java.net.URLConnection
    public boolean getUseCaches() {
        return this.impl.getUseCaches();
    }

    @Override // java.net.URLConnection
    public void setAllowUserInteraction(boolean z11) {
        this.impl.setAllowUserInteraction(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setChunkedStreamingMode(int i11) {
        this.impl.setChunkedStreamingMode(i11);
    }

    @Override // java.net.URLConnection
    public void setConnectTimeout(int i11) {
        this.impl.setConnectTimeout(i11);
    }

    @Override // java.net.URLConnection
    public void setDefaultUseCaches(boolean z11) {
        this.impl.setDefaultUseCaches(z11);
    }

    @Override // java.net.URLConnection
    public void setDoInput(boolean z11) {
        this.impl.setDoInput(z11);
    }

    @Override // java.net.URLConnection
    public void setDoOutput(boolean z11) {
        this.impl.setDoOutput(z11);
    }

    @Override // java.net.HttpURLConnection
    public void setFixedLengthStreamingMode(int i11) {
        this.impl.setFixedLengthStreamingMode(i11);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setHostnameVerifier(HostnameVerifier hostnameVerifier) {
        this.impl.setHostnameVerifier(hostnameVerifier);
    }

    @Override // java.net.URLConnection
    public void setIfModifiedSince(long j11) {
        this.impl.setIfModifiedSince(j11);
    }

    @Override // java.net.HttpURLConnection
    public void setInstanceFollowRedirects(boolean z11) {
        this.impl.setInstanceFollowRedirects(z11);
    }

    @Override // java.net.URLConnection
    public void setReadTimeout(int i11) {
        this.impl.setReadTimeout(i11);
    }

    @Override // javax.net.ssl.HttpsURLConnection
    public void setSSLSocketFactory(SSLSocketFactory sSLSocketFactory) {
        this.impl.setSSLSocketFactory(sSLSocketFactory);
    }

    @Override // java.net.URLConnection
    public void setUseCaches(boolean z11) {
        this.impl.setUseCaches(z11);
    }

    @Override // java.net.URLConnection
    public String toString() {
        return this.impl.toString();
    }

    @Override // java.net.HttpURLConnection
    public boolean usingProxy() {
        return this.impl.usingProxy();
    }

    public NBSHttpsURLConnectionExtension(HttpsURLConnection httpsURLConnection) {
        super(httpsURLConnection.getURL());
        this.impl = httpsURLConnection;
        getTransactionState();
        try {
            if (Harvest.isHttp_network_enabled()) {
                getTransactionState();
                this.transactionState.setDnsElapse(C29709t.m120031a(httpsURLConnection.getURL().getHost()));
                this.transactionState.setHttpLibType(HttpLibType.URLConnection);
                NBSTransactionStateUtil.setCrossProcessHeader(this.transactionState, httpsURLConnection);
                try {
                    this.transactionState.requestHeaderParam.putAll(C29682ag.m119649e(this.impl.getRequestProperties()));
                } catch (Throwable th2) {
                    C29245h.m117478e("Util.getHeader requestHeaderParam  has error .... " + th2);
                }
            }
        } catch (Throwable th3) {
            C29245h.m117475c("NBSHttpURLConnectionExtension has an error : ", th3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addTransactionAndErrorData(NBSTransactionState nBSTransactionState) {
        String exception;
        try {
            if (Harvest.isHttp_network_enabled()) {
                try {
                    nBSTransactionState.setContentType(C29682ag.m119658g(this.impl.getContentType()));
                } catch (Exception e11) {
                    log.mo117455a("NBSHttpsURLConnectionExtension addTransactionAndErrorData() has an error : ", e11);
                }
                try {
                    nBSTransactionState.responseHeaderParam = C29682ag.m119649e(this.impl.getHeaderFields());
                } catch (Exception e12) {
                    C29245h.m117478e("addTransactionAndErrorData has error :  " + e12);
                }
                C29107b c29107bEnd = nBSTransactionState.end();
                if (c29107bEnd != null) {
                    int iM116808s = c29107bEnd.m116808s();
                    if (iM116808s >= 400) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            InputStream errorStream = getErrorStream();
                            if (errorStream instanceof NBSCountingInputStream) {
                                sb2.append(((NBSCountingInputStream) errorStream).getBufferAsString());
                            }
                        } catch (Throwable th2) {
                            log.mo117460d(th2.toString());
                        }
                        if (this.impl.getHeaderFields() != null && this.impl.getHeaderFields().size() > 0) {
                            TreeMap treeMap = new TreeMap();
                            try {
                                Map<String, List<String>> headerFields = this.impl.getHeaderFields();
                                for (String str : headerFields.keySet()) {
                                    if (!TextUtils.isEmpty(str)) {
                                        treeMap.put(str, headerFields.get(str).get(0));
                                    }
                                }
                            } catch (Exception unused) {
                            }
                            if (nBSTransactionState.getException() == null) {
                                exception = "";
                            } else {
                                exception = nBSTransactionState.getException();
                            }
                            if (TextUtils.isEmpty(sb2.toString())) {
                                nBSTransactionState.setErrorDataInfo(exception, treeMap, "");
                            } else {
                                nBSTransactionState.setErrorDataInfo(sb2.toString(), treeMap, exception);
                            }
                        } else {
                            sb2.append("no response");
                        }
                    }
                    if (iM116808s == 504 && nBSTransactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
                        log.mo117454a("error  504 ,  message:" + nBSTransactionState.getErrorData().f109748a);
                        return;
                    }
                    C29680ae.m119551a(new C29318c(nBSTransactionState));
                }
            }
        } catch (Exception e13) {
            log.mo117455a("NBSHttpsURLConnectionExtension addTransactionAndErrorData has an error : ", e13);
        }
    }

    private void checkResponse() {
        if (!getTransactionState().isComplete()) {
            NBSTransactionStateUtil.inspectAndInstrumentResponse(getTransactionState(), this.impl);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void error(Exception exc) {
        String string;
        try {
            if (Harvest.isHttp_network_enabled()) {
                NBSTransactionState transactionState = getTransactionState();
                try {
                    transactionState.setContentType(C29682ag.m119658g(this.impl.getContentType()));
                } catch (Exception e11) {
                    log.mo117455a("NBSTransactionStateUtil. getContentType occur an error", e11);
                }
                if (transactionState != null) {
                    try {
                        if (!transactionState.hasParseUrlParams) {
                            NBSTransactionStateUtil.processUrlParams(transactionState, this.impl);
                        }
                    } catch (Exception e12) {
                        log.mo117455a("NBSTransactionStateUtil.processUrlParams occur an error", e12);
                    }
                }
                if (!transactionState.isComplete()) {
                    if (transactionState.getException() != null) {
                        string = transactionState.getException();
                    } else {
                        string = exc.toString();
                    }
                    NBSTransactionStateUtil.inspectAndInstrumentResponse(transactionState, this.impl);
                    NBSTransactionStateUtil.setErrorCodeFromExceptionUrl(transactionState, exc);
                    if (transactionState.getStatusCode() == 0 || transactionState.getStatusCode() == -1) {
                        transactionState.setErrorCode(-1, exc.toString());
                        transactionState.setStatusCode(-1);
                    }
                    transactionState.end();
                    if (transactionState.isError()) {
                        StringBuilder sb2 = new StringBuilder();
                        try {
                            InputStream errorStream = getErrorStream();
                            if (errorStream instanceof NBSCountingInputStream) {
                                sb2.append(((NBSCountingInputStream) errorStream).getBufferAsString());
                            }
                        } catch (Throwable th2) {
                            log.mo117460d(th2.toString());
                        }
                        TreeMap treeMap = new TreeMap();
                        try {
                            if (this.impl.getHeaderFields() != null && this.impl.getHeaderFields().size() > 0) {
                                Map<String, List<String>> headerFields = this.impl.getHeaderFields();
                                for (String str : headerFields.keySet()) {
                                    if (!TextUtils.isEmpty(str)) {
                                        treeMap.put(str, headerFields.get(str).get(0));
                                    }
                                }
                            }
                        } catch (Throwable unused) {
                        }
                        if (TextUtils.isEmpty(sb2.toString())) {
                            transactionState.setErrorDataInfo(string, treeMap, "");
                        } else {
                            transactionState.setErrorDataInfo(sb2.toString(), treeMap, string);
                        }
                    }
                    if (transactionState.getStatusCode() == 504 && transactionState.getErrorData().f109748a.startsWith("Unsatisfiable")) {
                        log.mo117454a("error  504 ,  message:" + transactionState.getErrorData().f109748a);
                        return;
                    }
                    C29680ae.m119551a(new C29318c(transactionState));
                    return;
                }
                NBSTransactionStateUtil.setErrorCodeFromException(transactionState, exc);
                C29245h.m117496w("httpUrlconnet error  setErrorCodeFromException : " + exc.toString());
            }
        } catch (Exception e13) {
            log.mo117455a("NBSHttpsURLConnectionExtension error() has an error : ", e13);
        }
    }

    @Override // java.net.URLConnection
    public void addRequestProperty(String str, String str2) {
        processAppendRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public void connect() throws IOException {
        getTransactionState();
        try {
            this.impl.connect();
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.URLConnection
    public String getContentEncoding() {
        getTransactionState();
        String contentEncoding = this.impl.getContentEncoding();
        checkResponse();
        return contentEncoding;
    }

    @Override // java.net.URLConnection
    public int getContentLength() {
        getTransactionState();
        int contentLength = this.impl.getContentLength();
        checkResponse();
        return contentLength;
    }

    @Override // java.net.URLConnection
    public String getContentType() {
        getTransactionState();
        String contentType = this.impl.getContentType();
        checkResponse();
        return contentType;
    }

    @Override // java.net.URLConnection
    public long getDate() {
        getTransactionState();
        long date = this.impl.getDate();
        checkResponse();
        return date;
    }

    @Override // java.net.HttpURLConnection
    public InputStream getErrorStream() {
        getTransactionState();
        NBSCountingInputStream nBSCountingInputStream = this.f111227a;
        if (nBSCountingInputStream != null) {
            return nBSCountingInputStream;
        }
        try {
            NBSCountingInputStream nBSCountingInputStream2 = new NBSCountingInputStream(this.impl.getErrorStream(), true);
            this.f111227a = nBSCountingInputStream2;
            return nBSCountingInputStream2;
        } catch (Throwable th2) {
            log.mo117460d(th2.toString());
            return this.impl.getErrorStream();
        }
    }

    @Override // java.net.URLConnection
    public long getExpiration() {
        getTransactionState();
        long expiration = this.impl.getExpiration();
        checkResponse();
        return expiration;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public long getHeaderFieldDate(String str, long j11) {
        getTransactionState();
        long headerFieldDate = this.impl.getHeaderFieldDate(str, j11);
        checkResponse();
        return headerFieldDate;
    }

    @Override // java.net.URLConnection
    public int getHeaderFieldInt(String str, int i11) {
        getTransactionState();
        int headerFieldInt = this.impl.getHeaderFieldInt(str, i11);
        checkResponse();
        return headerFieldInt;
    }

    @Override // java.net.HttpURLConnection, java.net.URLConnection
    public String getHeaderFieldKey(int i11) {
        getTransactionState();
        String headerFieldKey = this.impl.getHeaderFieldKey(i11);
        checkResponse();
        return headerFieldKey;
    }

    @Override // java.net.URLConnection
    public Map<String, List<String>> getHeaderFields() {
        getTransactionState();
        Map<String, List<String>> headerFields = this.impl.getHeaderFields();
        checkResponse();
        return headerFields;
    }

    @Override // java.net.URLConnection
    public long getIfModifiedSince() {
        getTransactionState();
        long ifModifiedSince = this.impl.getIfModifiedSince();
        checkResponse();
        return ifModifiedSince;
    }

    @Override // java.net.URLConnection
    public InputStream getInputStream() throws IOException {
        final NBSTransactionState transactionState = getTransactionState();
        if (transactionState == null) {
            return this.impl.getInputStream();
        }
        try {
            C29680ae.f112132c.remove(transactionState);
            NBSCountingInputStream nBSCountingInputStream = new NBSCountingInputStream(this.impl.getInputStream());
            NBSTransactionStateUtil.inspectAndInstrumentResponse(transactionState, this.impl);
            nBSCountingInputStream.addStreamCompleteListener(new NBSStreamCompleteListener() { // from class: com.networkbench.agent.impl.instrumentation.NBSHttpsURLConnectionExtension.1
                @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
                public void streamComplete(NBSStreamCompleteEvent nBSStreamCompleteEvent) throws IOException {
                    if (transactionState.isComplete()) {
                        return;
                    }
                    int responseCode = 0;
                    try {
                        responseCode = NBSHttpsURLConnectionExtension.this.impl.getResponseCode();
                        transactionState.setStatusCode(responseCode);
                    } catch (IOException unused) {
                    }
                    long bytes = nBSStreamCompleteEvent.getBytes();
                    if (responseCode != 206) {
                        long contentLength = NBSHttpsURLConnectionExtension.this.impl.getContentLength();
                        if (contentLength >= 0) {
                            bytes = contentLength;
                        }
                    }
                    transactionState.setBytesReceived(bytes);
                    NBSHttpsURLConnectionExtension.this.addTransactionAndErrorData(transactionState);
                }

                @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
                public void streamError(NBSStreamCompleteEvent nBSStreamCompleteEvent) throws IOException {
                    try {
                        transactionState.setStatusCode(NBSHttpsURLConnectionExtension.this.impl.getResponseCode());
                    } catch (IOException e11) {
                        C29245h.m117496w(" streamError : " + e11.toString());
                    }
                    if (!transactionState.isComplete()) {
                        transactionState.setBytesReceived(nBSStreamCompleteEvent.getBytes());
                    }
                    NBSHttpsURLConnectionExtension.this.error(nBSStreamCompleteEvent.getException());
                    C29245h.m117496w("NBSHttpsURLConnectionExtension  streamError : " + nBSStreamCompleteEvent.getBytes());
                }
            });
            return nBSCountingInputStream;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.URLConnection
    public long getLastModified() {
        getTransactionState();
        long lastModified = this.impl.getLastModified();
        checkResponse();
        return lastModified;
    }

    @Override // java.net.URLConnection
    public OutputStream getOutputStream() throws IOException {
        final NBSTransactionState transactionState = getTransactionState();
        try {
            NBSCountingOutputStream nBSCountingOutputStream = new NBSCountingOutputStream(this.impl.getOutputStream());
            nBSCountingOutputStream.addStreamCompleteListener(new NBSStreamCompleteListener() { // from class: com.networkbench.agent.impl.instrumentation.NBSHttpsURLConnectionExtension.2
                @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
                public void streamComplete(NBSStreamCompleteEvent nBSStreamCompleteEvent) throws NumberFormatException {
                    if (transactionState.isComplete()) {
                        return;
                    }
                    String requestProperty = NBSHttpsURLConnectionExtension.this.impl.getRequestProperty(C41761b.f151462j);
                    long bytes = nBSStreamCompleteEvent.getBytes();
                    if (requestProperty != null) {
                        try {
                            bytes = Long.parseLong(requestProperty);
                        } catch (NumberFormatException unused) {
                        }
                    }
                    transactionState.setBytesSent(bytes);
                }

                @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListener
                public void streamError(NBSStreamCompleteEvent nBSStreamCompleteEvent) {
                    if (!transactionState.isComplete()) {
                        transactionState.setBytesSent(nBSStreamCompleteEvent.getBytes());
                    }
                    NBSHttpsURLConnectionExtension.this.error(nBSStreamCompleteEvent.getException());
                }
            });
            return nBSCountingOutputStream;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.HttpURLConnection
    public String getRequestMethod() {
        NBSTransactionState transactionState = getTransactionState();
        String requestMethod = this.impl.getRequestMethod();
        NBSTransactionStateUtil.setRequestMethod(transactionState, requestMethod);
        this.transactionState.setHttpLibType(HttpLibType.URLConnection);
        return requestMethod;
    }

    @Override // java.net.HttpURLConnection
    public int getResponseCode() throws IOException {
        getTransactionState();
        try {
            int responseCode = this.impl.getResponseCode();
            C29245h.m117496w(" getResponseCode : " + responseCode);
            this.transactionState.setStatusCode(responseCode);
            this.transactionState.setEndTime(System.currentTimeMillis());
            C29680ae.f112132c.add(this.transactionState);
            checkResponse();
            return responseCode;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.HttpURLConnection
    public String getResponseMessage() throws IOException {
        getTransactionState();
        try {
            String responseMessage = this.impl.getResponseMessage();
            checkResponse();
            return responseMessage;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.HttpURLConnection
    public void setRequestMethod(String str) throws ProtocolException {
        getTransactionState();
        try {
            this.impl.setRequestMethod(str);
            NBSTransactionState nBSTransactionState = this.transactionState;
            if (nBSTransactionState != null) {
                nBSTransactionState.setHttpLibType(HttpLibType.URLConnection);
                NBSTransactionStateUtil.setRequestMethod(getTransactionState(), str);
            }
        } catch (ProtocolException e11) {
            error(e11);
            throw e11;
        }
    }

    @Override // java.net.URLConnection
    public void setRequestProperty(String str, String str2) {
        processAppendRequestProperty(str, str2);
    }

    @Override // java.net.URLConnection
    public String getHeaderField(String str) {
        getTransactionState();
        String headerField = this.impl.getHeaderField(str);
        checkResponse();
        return headerField;
    }

    @Override // java.net.URLConnection
    public Object getContent(Class[] clsArr) throws IOException {
        getTransactionState();
        try {
            Object content = this.impl.getContent(clsArr);
            checkResponse();
            return content;
        } catch (IOException e11) {
            error(e11);
            throw e11;
        }
    }
}
