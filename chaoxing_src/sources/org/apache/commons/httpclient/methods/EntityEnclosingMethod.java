package org.apache.commons.httpclient.methods;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import org.apache.commons.httpclient.ChunkedOutputStream;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpConnection;
import org.apache.commons.httpclient.HttpState;
import org.apache.commons.httpclient.HttpVersion;
import org.apache.commons.httpclient.ProtocolException;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import p1133ys.C41761b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public abstract class EntityEnclosingMethod extends ExpectContinueMethod {
    public static final long CONTENT_LENGTH_AUTO = -2;
    public static final long CONTENT_LENGTH_CHUNKED = -1;
    private static final Log LOG;

    /* renamed from: class$org$apache$commons$httpclient$methods$EntityEnclosingMethod */
    static /* synthetic */ Class f141276x4b21b24d;
    private boolean chunked;
    private int repeatCount;
    private long requestContentLength;
    private RequestEntity requestEntity;
    private InputStream requestStream;
    private String requestString;

    public EntityEnclosingMethod() {
        this.requestStream = null;
        this.requestString = null;
        this.repeatCount = 0;
        this.requestContentLength = -2L;
        this.chunked = false;
        setFollowRedirects(false);
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public boolean getFollowRedirects() {
        return false;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public void setFollowRedirects(boolean z11) {
        if (z11) {
            throw new IllegalArgumentException("Entity enclosing requests cannot be redirected without user intervention");
        }
        super.setFollowRedirects(false);
    }

    public void setRequestBody(InputStream inputStream) {
        LOG.trace("enter EntityEnclosingMethod.setRequestBody(InputStream)");
        clearRequestBody();
        this.requestStream = inputStream;
    }

    public void setRequestContentLength(int i11) {
        LOG.trace("enter EntityEnclosingMethod.setRequestContentLength(int)");
        this.requestContentLength = i11;
    }

    static {
        Class clsClass$ = f141276x4b21b24d;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.EntityEnclosingMethod");
            f141276x4b21b24d = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public void addContentLengthRequestHeader(HttpState httpState, HttpConnection httpConnection) throws IOException {
        LOG.trace("enter EntityEnclosingMethod.addContentLengthRequestHeader(HttpState, HttpConnection)");
        if (getRequestHeader(C41761b.f151462j) == null && getRequestHeader("Transfer-Encoding") == null) {
            long requestContentLength = getRequestContentLength();
            if (requestContentLength >= 0) {
                addRequestHeader("Content-Length", String.valueOf(requestContentLength));
            } else {
                if (getEffectiveVersion().greaterEquals(HttpVersion.HTTP_1_1)) {
                    addRequestHeader("Transfer-Encoding", "chunked");
                    return;
                }
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(getEffectiveVersion());
                stringBuffer.append(" does not support chunk encoding");
                throw new ProtocolException(stringBuffer.toString());
            }
        }
    }

    @Override // org.apache.commons.httpclient.methods.ExpectContinueMethod, org.apache.commons.httpclient.HttpMethodBase
    public void addRequestHeaders(HttpState httpState, HttpConnection httpConnection) throws IOException, IllegalArgumentException {
        RequestEntity requestEntity;
        LOG.trace("enter EntityEnclosingMethod.addRequestHeaders(HttpState, HttpConnection)");
        super.addRequestHeaders(httpState, httpConnection);
        addContentLengthRequestHeader(httpState, httpConnection);
        if (getRequestHeader("Content-Type") != null || (requestEntity = getRequestEntity()) == null || requestEntity.getContentType() == null) {
            return;
        }
        setRequestHeader("Content-Type", requestEntity.getContentType());
    }

    public void clearRequestBody() {
        LOG.trace("enter EntityEnclosingMethod.clearRequestBody()");
        this.requestStream = null;
        this.requestString = null;
        this.requestEntity = null;
    }

    public byte[] generateRequestBody() {
        LOG.trace("enter EntityEnclosingMethod.renerateRequestBody()");
        return null;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public String getRequestCharSet() {
        if (getRequestHeader("Content-Type") != null) {
            return super.getRequestCharSet();
        }
        RequestEntity requestEntity = this.requestEntity;
        return requestEntity != null ? getContentCharSet(new Header("Content-Type", requestEntity.getContentType())) : super.getRequestCharSet();
    }

    public long getRequestContentLength() {
        LOG.trace("enter EntityEnclosingMethod.getRequestContentLength()");
        if (!hasRequestContent()) {
            return 0L;
        }
        if (this.chunked) {
            return -1L;
        }
        if (this.requestEntity == null) {
            this.requestEntity = generateRequestEntity();
        }
        RequestEntity requestEntity = this.requestEntity;
        if (requestEntity == null) {
            return 0L;
        }
        return requestEntity.getContentLength();
    }

    @Override // org.apache.commons.httpclient.methods.ExpectContinueMethod
    public boolean hasRequestContent() {
        LOG.trace("enter EntityEnclosingMethod.hasRequestContent()");
        return (this.requestEntity == null && this.requestStream == null && this.requestString == null) ? false : true;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase, org.apache.commons.httpclient.HttpMethod
    public void recycle() {
        LOG.trace("enter EntityEnclosingMethod.recycle()");
        clearRequestBody();
        this.requestContentLength = -2L;
        this.repeatCount = 0;
        this.chunked = false;
        super.recycle();
    }

    public void setContentChunked(boolean z11) {
        this.chunked = z11;
    }

    @Override // org.apache.commons.httpclient.HttpMethodBase
    public boolean writeRequestBody(HttpState httpState, HttpConnection httpConnection) throws IllegalStateException, IOException {
        Log log = LOG;
        log.trace("enter EntityEnclosingMethod.writeRequestBody(HttpState, HttpConnection)");
        if (!hasRequestContent()) {
            log.debug("Request body has not been specified");
            return true;
        }
        if (this.requestEntity == null) {
            this.requestEntity = generateRequestEntity();
        }
        if (this.requestEntity == null) {
            log.debug("Request body is empty");
            return true;
        }
        long requestContentLength = getRequestContentLength();
        if (this.repeatCount > 0 && !this.requestEntity.isRepeatable()) {
            throw new ProtocolException("Unbuffered entity enclosing request can not be repeated.");
        }
        this.repeatCount++;
        OutputStream requestOutputStream = httpConnection.getRequestOutputStream();
        if (requestContentLength < 0) {
            requestOutputStream = new ChunkedOutputStream(requestOutputStream);
        }
        this.requestEntity.writeRequest(requestOutputStream);
        if (requestOutputStream instanceof ChunkedOutputStream) {
            ((ChunkedOutputStream) requestOutputStream).finish();
        }
        requestOutputStream.flush();
        log.debug("Request body sent");
        return true;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public RequestEntity generateRequestEntity() {
        byte[] bArrGenerateRequestBody = generateRequestBody();
        if (bArrGenerateRequestBody != null) {
            this.requestEntity = new ByteArrayRequestEntity(bArrGenerateRequestBody);
        } else if (this.requestStream != null) {
            this.requestEntity = new InputStreamRequestEntity(this.requestStream, this.requestContentLength);
            this.requestStream = null;
        } else if (this.requestString != null) {
            String requestCharSet = getRequestCharSet();
            try {
                this.requestEntity = new StringRequestEntity(this.requestString, null, requestCharSet);
            } catch (UnsupportedEncodingException unused) {
                Log log = LOG;
                if (log.isWarnEnabled()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    stringBuffer.append(requestCharSet);
                    stringBuffer.append(" not supported");
                    log.warn(stringBuffer.toString());
                }
                try {
                    this.requestEntity = new StringRequestEntity(this.requestString, null, null);
                } catch (UnsupportedEncodingException unused2) {
                }
            }
        }
        return this.requestEntity;
    }

    public RequestEntity getRequestEntity() {
        return generateRequestEntity();
    }

    public void setRequestContentLength(long j11) {
        LOG.trace("enter EntityEnclosingMethod.setRequestContentLength(int)");
        this.requestContentLength = j11;
    }

    public void setRequestEntity(RequestEntity requestEntity) {
        clearRequestBody();
        this.requestEntity = requestEntity;
    }

    public void setRequestBody(String str) {
        LOG.trace("enter EntityEnclosingMethod.setRequestBody(String)");
        clearRequestBody();
        this.requestString = str;
    }

    public EntityEnclosingMethod(String str) {
        super(str);
        this.requestStream = null;
        this.requestString = null;
        this.repeatCount = 0;
        this.requestContentLength = -2L;
        this.chunked = false;
        setFollowRedirects(false);
    }
}
