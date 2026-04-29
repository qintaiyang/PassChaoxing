package org.apache.commons.httpclient.methods.multipart;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Random;
import org.apache.commons.httpclient.methods.RequestEntity;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class MultipartRequestEntity implements RequestEntity {
    private static byte[] MULTIPART_CHARS = null;
    private static final String MULTIPART_FORM_CONTENT_TYPE = "multipart/form-data";

    /* renamed from: class$org$apache$commons$httpclient$methods$multipart$MultipartRequestEntity */
    static /* synthetic */ Class f141278xc64d05b;
    private static final Log log;
    private byte[] multipartBoundary;
    private HttpMethodParams params;
    protected Part[] parts;

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public boolean isRepeatable() {
        int i11 = 0;
        while (true) {
            Part[] partArr = this.parts;
            if (i11 >= partArr.length) {
                return true;
            }
            if (!partArr[i11].isRepeatable()) {
                return false;
            }
            i11++;
        }
    }

    static {
        Class clsClass$ = f141278xc64d05b;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.multipart.MultipartRequestEntity");
            f141278xc64d05b = clsClass$;
        }
        log = LogFactory.getLog(clsClass$);
        MULTIPART_CHARS = EncodingUtil.getAsciiBytes("-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ");
    }

    private static byte[] generateMultipartBoundary() {
        Random random = new Random();
        int iNextInt = random.nextInt(11) + 30;
        byte[] bArr = new byte[iNextInt];
        for (int i11 = 0; i11 < iNextInt; i11++) {
            byte[] bArr2 = MULTIPART_CHARS;
            bArr[i11] = bArr2[random.nextInt(bArr2.length)];
        }
        return bArr;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public long getContentLength() {
        try {
            return Part.getLengthOfParts(this.parts, getMultipartBoundary());
        } catch (Exception e11) {
            log.error("An exception occurred while getting the length of the parts", e11);
            return 0L;
        }
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public String getContentType() {
        StringBuffer stringBuffer = new StringBuffer("multipart/form-data");
        stringBuffer.append("; boundary=");
        stringBuffer.append(EncodingUtil.getAsciiString(getMultipartBoundary()));
        return stringBuffer.toString();
    }

    public byte[] getMultipartBoundary() {
        if (this.multipartBoundary == null) {
            String str = (String) this.params.getParameter(HttpMethodParams.MULTIPART_BOUNDARY);
            if (str != null) {
                this.multipartBoundary = EncodingUtil.getAsciiBytes(str);
            } else {
                this.multipartBoundary = generateMultipartBoundary();
            }
        }
        return this.multipartBoundary;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public void writeRequest(OutputStream outputStream) throws IOException {
        Part.sendParts(outputStream, this.parts, getMultipartBoundary());
    }

    public MultipartRequestEntity(Part[] partArr, HttpMethodParams httpMethodParams) {
        if (partArr != null) {
            if (httpMethodParams != null) {
                this.parts = partArr;
                this.params = httpMethodParams;
                return;
            }
            throw new IllegalArgumentException("params cannot be null");
        }
        throw new IllegalArgumentException("parts cannot be null");
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }
}
