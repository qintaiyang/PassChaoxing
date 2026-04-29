package org.apache.commons.httpclient.methods;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FileRequestEntity implements RequestEntity {
    final String contentType;
    final File file;

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public long getContentLength() {
        return this.file.length();
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public String getContentType() {
        return this.contentType;
    }

    @Override // org.apache.commons.httpclient.methods.RequestEntity
    public void writeRequest(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        FileInputStream fileInputStream = new FileInputStream(this.file);
        while (true) {
            try {
                int i11 = fileInputStream.read(bArr);
                if (i11 < 0) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i11);
                }
            } finally {
                fileInputStream.close();
            }
        }
    }

    public FileRequestEntity(File file, String str) {
        if (file != null) {
            this.file = file;
            this.contentType = str;
            return;
        }
        throw new IllegalArgumentException("File may not be null");
    }
}
