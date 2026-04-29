package com.panoramagl.downloaders;

import com.panoramagl.downloaders.ssl.EasySSLSocketFactory;
import com.panoramagl.utils.PLLog;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.httpclient.DefaultHttpMethodRetryHandler;
import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.params.HttpMethodParams;
import org.apache.commons.httpclient.protocol.Protocol;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class PLHTTPFileDownloader extends PLFileDownloaderBase {
    public PLHTTPFileDownloader() {
    }

    static {
        Protocol.registerProtocol("https", new Protocol("https", new EasySSLSocketFactory(), 443));
    }

    public PLHTTPFileDownloader(String str) {
        super(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00c0, code lost:
    
        if (r17 == 0) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00c6, code lost:
    
        if (isRunning() == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c8, code lost:
    
        r5 = r11.toByteArray();
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        if (r6 == false) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ce, code lost:
    
        r4.didEndDownload(r3, r5, java.lang.System.currentTimeMillis() - r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00d7, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00d8, code lost:
    
        r16 = r11;
        r10 = r12;
        r11 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00dd, code lost:
    
        r11.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e1, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00e2, code lost:
    
        com.panoramagl.utils.PLLog.error("PLHTTPFileDownloader::downloadFile", r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00f7, code lost:
    
        throw new com.panoramagl.downloaders.PLRequestInvalidatedException(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0100, code lost:
    
        throw new java.io.IOException("Request data has invalid size (0)");
     */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0132 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:0x013c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0120 A[Catch: all -> 0x012d, TryCatch #11 {all -> 0x012d, blocks: (B:70:0x011a, B:72:0x0120, B:74:0x0125), top: B:123:0x011a }] */
    @Override // com.panoramagl.downloaders.PLFileDownloaderBase
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public byte[] downloadFile() throws IOException {
        int i11;
        byte[] bArr;
        InputStream responseBodyAsStream;
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] bArr2;
        setRunning(true);
        String url = getURL();
        PLFileDownloaderListener listener = getListener();
        boolean z11 = listener != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpClient httpClient = new HttpClient();
        GetMethod getMethod = new GetMethod(url);
        HttpMethodParams params = getMethod.getParams();
        params.setParameter("http.useragent", "PanoramaGL Android");
        params.setParameter("http.protocol.content-charset", "UTF-8");
        params.setParameter(HttpMethodParams.RETRY_HANDLER, new DefaultHttpMethodRetryHandler(getMaxAttempts(), false));
        int i12 = -1;
        try {
            int iExecuteMethod = httpClient.executeMethod(getMethod);
            try {
                if (iExecuteMethod != 200) {
                    throw new IOException(getMethod.getStatusText());
                }
                Header requestHeader = getMethod.getRequestHeader("Content-Length");
                long j11 = requestHeader != null ? Long.parseLong(requestHeader.getValue()) : 1L;
                if (!isRunning()) {
                    throw new PLRequestInvalidatedException(url);
                }
                if (z11) {
                    listener.didBeginDownload(url, jCurrentTimeMillis);
                }
                responseBodyAsStream = getMethod.getResponseBodyAsStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                    try {
                        byte[] bArr3 = new byte[256];
                        int i13 = 0;
                        while (true) {
                            int i14 = responseBodyAsStream.read(bArr3);
                            if (i14 == i12) {
                                break;
                            }
                            if (!isRunning()) {
                                throw new PLRequestInvalidatedException(url);
                            }
                            byteArrayOutputStream2.write(bArr3, 0, i14);
                            int i15 = i13 + i14;
                            if (z11) {
                                bArr2 = bArr3;
                                listener.didProgressDownload(url, (int) ((i15 / j11) * 100.0f));
                            } else {
                                bArr2 = bArr3;
                            }
                            i13 = i15;
                            bArr3 = bArr2;
                            i12 = -1;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        byteArrayOutputStream = byteArrayOutputStream2;
                        i11 = iExecuteMethod;
                        bArr = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    i11 = iExecuteMethod;
                    bArr = null;
                    byteArrayOutputStream = null;
                    try {
                        if (isRunning()) {
                            PLLog.error("PLHTTPFileDownloader::downloadFile", th);
                            if (z11) {
                                listener.didErrorDownload(url, th.toString(), i11, bArr);
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e11) {
                                PLLog.error("PLHTTPFileDownloader::downloadFile", e11);
                            }
                        }
                        if (responseBodyAsStream != null) {
                            try {
                                responseBodyAsStream.close();
                            } catch (IOException e12) {
                                PLLog.error("PLHTTPFileDownloader::downloadFile", e12);
                            }
                        }
                        getMethod.releaseConnection();
                        byte[] byteArray = bArr;
                        setRunning(false);
                        return byteArray;
                    } catch (Throwable th4) {
                        if (byteArrayOutputStream != null) {
                            try {
                                byteArrayOutputStream.close();
                            } catch (IOException e13) {
                                PLLog.error("PLHTTPFileDownloader::downloadFile", e13);
                            }
                        }
                        if (responseBodyAsStream != null) {
                            try {
                                responseBodyAsStream.close();
                            } catch (IOException e14) {
                                PLLog.error("PLHTTPFileDownloader::downloadFile", e14);
                            }
                        }
                        getMethod.releaseConnection();
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                th = th5;
                i11 = iExecuteMethod;
                bArr = null;
                responseBodyAsStream = null;
                byteArrayOutputStream = null;
                if (isRunning()) {
                }
                if (byteArrayOutputStream != null) {
                }
                if (responseBodyAsStream != null) {
                }
                getMethod.releaseConnection();
                byte[] byteArray2 = bArr;
                setRunning(false);
                return byteArray2;
            }
        } catch (Throwable th6) {
            th = th6;
            i11 = -1;
        }
        try {
            responseBodyAsStream.close();
        } catch (IOException e15) {
            PLLog.error("PLHTTPFileDownloader::downloadFile", e15);
        }
        getMethod.releaseConnection();
        setRunning(false);
        return byteArray2;
        getMethod.releaseConnection();
        setRunning(false);
        return byteArray2;
    }

    public PLHTTPFileDownloader(String str, PLFileDownloaderListener pLFileDownloaderListener) {
        super(str, pLFileDownloaderListener);
    }
}
