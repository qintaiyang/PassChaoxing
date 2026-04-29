package org.apache.commons.httpclient;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
class Wire {
    private Log log;
    public static Wire HEADER_WIRE = new Wire(LogFactory.getLog("httpclient.wire.header"));
    public static Wire CONTENT_WIRE = new Wire(LogFactory.getLog("httpclient.wire.content"));

    public void input(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("Input may not be null");
        }
        wire("<< ", inputStream);
    }

    public void output(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            throw new IllegalArgumentException("Output may not be null");
        }
        wire(">> ", inputStream);
    }

    private void wire(String str, InputStream inputStream) throws IOException {
        StringBuffer stringBuffer = new StringBuffer();
        while (true) {
            int i11 = inputStream.read();
            if (i11 == -1) {
                break;
            }
            if (i11 == 13) {
                stringBuffer.append("[\\r]");
            } else if (i11 == 10) {
                stringBuffer.append("[\\n]\"");
                stringBuffer.insert(0, "\"");
                stringBuffer.insert(0, str);
                this.log.debug(stringBuffer.toString());
                stringBuffer.setLength(0);
            } else if (i11 < 32 || i11 > 127) {
                stringBuffer.append("[0x");
                stringBuffer.append(Integer.toHexString(i11));
                stringBuffer.append("]");
            } else {
                stringBuffer.append((char) i11);
            }
        }
        if (stringBuffer.length() > 0) {
            stringBuffer.append("\"");
            stringBuffer.insert(0, "\"");
            stringBuffer.insert(0, str);
            this.log.debug(stringBuffer.toString());
        }
    }

    public boolean enabled() {
        return this.log.isDebugEnabled();
    }

    private Wire(Log log) {
        this.log = log;
    }

    public void input(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr != null) {
            wire("<< ", new ByteArrayInputStream(bArr, i11, i12));
            return;
        }
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(byte[] bArr, int i11, int i12) throws IOException {
        if (bArr != null) {
            wire(">> ", new ByteArrayInputStream(bArr, i11, i12));
            return;
        }
        throw new IllegalArgumentException("Output may not be null");
    }

    public void input(byte[] bArr) throws IOException {
        if (bArr != null) {
            wire("<< ", new ByteArrayInputStream(bArr));
            return;
        }
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(byte[] bArr) throws IOException {
        if (bArr != null) {
            wire(">> ", new ByteArrayInputStream(bArr));
            return;
        }
        throw new IllegalArgumentException("Output may not be null");
    }

    public void input(int i11) throws IOException {
        input(new byte[]{(byte) i11});
    }

    public void output(int i11) throws IOException {
        output(new byte[]{(byte) i11});
    }

    public void input(String str) throws IOException {
        if (str != null) {
            input(str.getBytes());
            return;
        }
        throw new IllegalArgumentException("Input may not be null");
    }

    public void output(String str) throws IOException {
        if (str != null) {
            output(str.getBytes());
            return;
        }
        throw new IllegalArgumentException("Output may not be null");
    }
}
