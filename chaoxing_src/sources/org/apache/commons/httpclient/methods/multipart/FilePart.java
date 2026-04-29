package org.apache.commons.httpclient.methods.multipart;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import org.apache.commons.httpclient.util.EncodingUtil;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class FilePart extends PartBase {
    public static final String DEFAULT_CHARSET = "ISO-8859-1";
    public static final String DEFAULT_CONTENT_TYPE = "application/octet-stream";
    public static final String DEFAULT_TRANSFER_ENCODING = "binary";
    protected static final String FILE_NAME = "; filename=";
    private static final byte[] FILE_NAME_BYTES;
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$methods$multipart$FilePart;
    private PartSource source;

    public FilePart(String str, PartSource partSource, String str2, String str3) {
        super(str, str2 == null ? "application/octet-stream" : str2, str3 == null ? "ISO-8859-1" : str3, "binary");
        if (partSource == null) {
            throw new IllegalArgumentException("Source may not be null");
        }
        this.source = partSource;
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$methods$multipart$FilePart;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.methods.multipart.FilePart");
            class$org$apache$commons$httpclient$methods$multipart$FilePart = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
        FILE_NAME_BYTES = EncodingUtil.getAsciiBytes(FILE_NAME);
    }

    public PartSource getSource() {
        LOG.trace("enter getSource()");
        return this.source;
    }

    @Override // org.apache.commons.httpclient.methods.multipart.Part
    public long lengthOfData() throws IOException {
        LOG.trace("enter lengthOfData()");
        return this.source.getLength();
    }

    @Override // org.apache.commons.httpclient.methods.multipart.Part
    public void sendData(OutputStream outputStream) throws IOException {
        Log log = LOG;
        log.trace("enter sendData(OutputStream out)");
        if (lengthOfData() == 0) {
            log.debug("No data to send.");
            return;
        }
        byte[] bArr = new byte[4096];
        InputStream inputStreamCreateInputStream = this.source.createInputStream();
        while (true) {
            try {
                int i11 = inputStreamCreateInputStream.read(bArr);
                if (i11 < 0) {
                    return;
                } else {
                    outputStream.write(bArr, 0, i11);
                }
            } finally {
                inputStreamCreateInputStream.close();
            }
        }
    }

    @Override // org.apache.commons.httpclient.methods.multipart.Part
    public void sendDispositionHeader(OutputStream outputStream) throws IOException {
        LOG.trace("enter sendDispositionHeader(OutputStream out)");
        super.sendDispositionHeader(outputStream);
        String fileName = this.source.getFileName();
        if (fileName != null) {
            outputStream.write(FILE_NAME_BYTES);
            byte[] bArr = Part.QUOTE_BYTES;
            outputStream.write(bArr);
            outputStream.write(EncodingUtil.getAsciiBytes(fileName));
            outputStream.write(bArr);
        }
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public FilePart(String str, PartSource partSource) {
        this(str, partSource, (String) null, (String) null);
    }

    public FilePart(String str, File file) throws FileNotFoundException {
        this(str, new FilePartSource(file), (String) null, (String) null);
    }

    public FilePart(String str, File file, String str2, String str3) throws FileNotFoundException {
        this(str, new FilePartSource(file), str2, str3);
    }

    public FilePart(String str, String str2, File file) throws FileNotFoundException {
        this(str, new FilePartSource(str2, file), (String) null, (String) null);
    }

    public FilePart(String str, String str2, File file, String str3, String str4) throws FileNotFoundException {
        this(str, new FilePartSource(str2, file), str3, str4);
    }
}
