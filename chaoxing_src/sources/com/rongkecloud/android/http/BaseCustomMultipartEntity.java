package com.rongkecloud.android.http;

import com.rongkecloud.android.http.mime.HttpMultipartMode;
import com.rongkecloud.android.http.mime.MultipartEntity;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
class BaseCustomMultipartEntity extends MultipartEntity {
    private final UploadProgressListener mListener;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CountingOutputStream extends FilterOutputStream {
        private int mLastProgressValue;
        private OutputStream mOutStream;
        private int mProgressValue;

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i11, int i12) throws IOException {
            this.mOutStream.write(bArr, i11, i12);
            this.mProgressValue += i12;
            BaseCustomMultipartEntity.this.mListener.progress(this.mProgressValue);
        }

        public CountingOutputStream(OutputStream outputStream) {
            super(outputStream);
            this.mOutStream = outputStream;
            this.mProgressValue = 0;
            this.mLastProgressValue = 0;
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i11) throws IOException {
            this.mOutStream.write(i11);
            this.mProgressValue++;
            BaseCustomMultipartEntity.this.mListener.progress(this.mProgressValue);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface UploadProgressListener {
        void progress(long j11);

        void setTotalUploadFilesSize(long j11);
    }

    public BaseCustomMultipartEntity(UploadProgressListener uploadProgressListener) {
        this.mListener = uploadProgressListener;
    }

    @Override // com.rongkecloud.android.http.mime.MultipartEntity, org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        super.writeTo(new CountingOutputStream(outputStream));
    }

    public BaseCustomMultipartEntity(HttpMultipartMode httpMultipartMode, UploadProgressListener uploadProgressListener) {
        super(httpMultipartMode);
        this.mListener = uploadProgressListener;
    }

    public BaseCustomMultipartEntity(HttpMultipartMode httpMultipartMode, String str, Charset charset, UploadProgressListener uploadProgressListener) {
        super(httpMultipartMode, str, charset);
        this.mListener = uploadProgressListener;
    }
}
