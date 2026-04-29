package com.networkbench.agent.impl.instrumentation.p411io;

import com.networkbench.agent.impl.NBSAgent;
import com.networkbench.agent.impl.p391d.C29243f;
import com.networkbench.agent.impl.p391d.InterfaceC29242e;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class NBSCountingInputStream extends InputStream implements NBSStreamCompleteListenerSource {
    private static final InterfaceC29242e log = C29243f.m117462a();
    private final ByteBuffer buffer;
    private long count;
    private boolean enableBuffering;
    private final InputStream impl;
    private final C29459a listenerManager;

    public NBSCountingInputStream(InputStream inputStream) {
        this.count = 0L;
        this.listenerManager = new C29459a();
        this.enableBuffering = false;
        this.impl = inputStream;
        InterfaceC29242e interfaceC29242e = log;
        interfaceC29242e.mo117454a("new NBSCountingInputStream");
        if (!this.enableBuffering) {
            this.buffer = null;
            return;
        }
        interfaceC29242e.mo117454a("buffer enabled");
        this.buffer = ByteBuffer.allocate(NBSAgent.getResponseBodyLimit());
        fillBuffer();
    }

    /* renamed from: a */
    private int m118562a() {
        if (m118567b()) {
            return -1;
        }
        return this.buffer.get() & 255;
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i11) {
        if (markSupported()) {
            this.impl.mark(i11);
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (m118566a(1L)) {
                        int iM118562a = m118562a();
                        if (iM118562a >= 0) {
                            this.count++;
                        }
                        return iM118562a;
                    }
                } finally {
                }
            }
        }
        try {
            int i11 = this.impl.read();
            if (i11 >= 0) {
                this.count++;
                return i11;
            }
            m118568c();
            return i11;
        } catch (IOException e11) {
            m118565a(e11);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public synchronized void reset() throws IOException {
        if (markSupported()) {
            try {
                this.impl.reset();
            } catch (IOException e11) {
                m118565a(e11);
                throw e11;
            }
        }
    }

    /* renamed from: b */
    private boolean m118567b() {
        return !this.buffer.hasRemaining();
    }

    /* renamed from: c */
    private void m118568c() {
        if (this.listenerManager.m118575a()) {
            return;
        }
        this.listenerManager.m118573a(new NBSStreamCompleteEvent(this, this.count));
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource
    public void addStreamCompleteListener(NBSStreamCompleteListener nBSStreamCompleteListener) {
        C29459a c29459a = this.listenerManager;
        if (c29459a != null) {
            c29459a.m118574a(nBSStreamCompleteListener);
        }
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        try {
            return (this.enableBuffering ? this.buffer.remaining() : 0) + this.impl.available();
        } catch (IOException e11) {
            m118565a(e11);
            throw e11;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            InputStream inputStream = this.impl;
            if (inputStream != null) {
                inputStream.close();
            }
            m118568c();
        } catch (IOException e11) {
            m118565a(e11);
            throw e11;
        }
    }

    public void fillBuffer() {
        int i11;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null || !byteBuffer.hasArray()) {
            return;
        }
        synchronized (this.buffer) {
            try {
                i11 = this.impl.read(this.buffer.array(), 0, this.buffer.capacity());
            } catch (IOException e11) {
                log.mo117460d(e11.toString());
                i11 = 0;
            }
            if (i11 <= 0) {
                this.buffer.limit(0);
            } else if (i11 < this.buffer.capacity()) {
                this.buffer.limit(i11);
            }
        }
    }

    public String getBufferAsString() {
        String str;
        ByteBuffer byteBuffer = this.buffer;
        if (byteBuffer == null) {
            return "";
        }
        synchronized (byteBuffer) {
            byte[] bArr = new byte[this.buffer.limit()];
            for (int i11 = 0; i11 < this.buffer.limit(); i11++) {
                bArr[i11] = this.buffer.get(i11);
            }
            try {
                str = new String(bArr, "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                str = null;
            }
        }
        return str;
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return this.impl.markSupported();
    }

    @Override // com.networkbench.agent.impl.instrumentation.p411io.NBSStreamCompleteListenerSource
    public void removeStreamCompleteListener(NBSStreamCompleteListener nBSStreamCompleteListener) {
        this.listenerManager.m118577b(nBSStreamCompleteListener);
    }

    public void setBufferingEnabled(boolean z11) {
        this.enableBuffering = z11;
    }

    @Override // java.io.InputStream
    public long skip(long j11) throws IOException {
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (m118566a(j11)) {
                        this.buffer.position((int) j11);
                        this.count += j11;
                        return j11;
                    }
                    j11 -= this.buffer.remaining();
                    if (j11 <= 0) {
                        throw new IOException("partial read from buffer (skip) failed");
                    }
                    ByteBuffer byteBuffer = this.buffer;
                    byteBuffer.position(byteBuffer.remaining());
                } finally {
                }
            }
        }
        try {
            long jSkip = this.impl.skip(j11);
            this.count += jSkip;
            return jSkip;
        } catch (IOException e11) {
            m118565a(e11);
            throw e11;
        }
    }

    /* renamed from: a */
    private int m118563a(byte[] bArr) {
        return m118564a(bArr, 0, bArr.length);
    }

    /* renamed from: a */
    private int m118564a(byte[] bArr, int i11, int i12) {
        if (m118567b()) {
            return -1;
        }
        int iRemaining = this.buffer.remaining();
        this.buffer.get(bArr, i11, i12);
        return iRemaining - this.buffer.remaining();
    }

    /* renamed from: a */
    private boolean m118566a(long j11) {
        return ((long) this.buffer.remaining()) >= j11;
    }

    /* renamed from: a */
    private void m118565a(Exception exc) {
        if (this.listenerManager.m118575a()) {
            return;
        }
        this.listenerManager.m118576b(new NBSStreamCompleteEvent(this, this.count, exc));
    }

    public NBSCountingInputStream(InputStream inputStream, boolean z11) {
        this.count = 0L;
        this.listenerManager = new C29459a();
        this.impl = inputStream;
        this.enableBuffering = z11;
        if (z11) {
            this.buffer = ByteBuffer.allocate(NBSAgent.getResponseBodyLimit());
            fillBuffer();
        } else {
            this.buffer = null;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int length = bArr.length;
        int iM118564a = 0;
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                try {
                    if (m118566a(length)) {
                        int iM118563a = m118563a(bArr);
                        if (iM118563a >= 0) {
                            this.count += iM118563a;
                            return iM118563a;
                        }
                        throw new IOException("readBufferBytes failed");
                    }
                    int iRemaining = this.buffer.remaining();
                    if (iRemaining > 0) {
                        iM118564a = m118564a(bArr, 0, iRemaining);
                        if (iM118564a >= 0) {
                            length -= iM118564a;
                            this.count += iM118564a;
                        } else {
                            throw new IOException("partial read from buffer failed");
                        }
                    }
                } finally {
                }
            }
        }
        try {
            int i11 = this.impl.read(bArr, iM118564a, length);
            if (i11 >= 0) {
                this.count += i11;
                return i11 + iM118564a;
            }
            log.mo117459c("end flag:" + i11);
            if (iM118564a > 0) {
                return iM118564a;
            }
            m118568c();
            return i11;
        } catch (IOException e11) {
            log.mo117460d("NOTIFY STREAM ERROR: " + e11.toString());
            e11.printStackTrace();
            m118565a(e11);
            throw e11;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        int iM118564a;
        if (this.enableBuffering) {
            synchronized (this.buffer) {
                if (i12 != 0) {
                    try {
                        if (m118566a(i12)) {
                            int iM118564a2 = m118564a(bArr, i11, i12);
                            if (iM118564a2 >= 0) {
                                this.count += iM118564a2;
                                return iM118564a2;
                            }
                            throw new IOException("readBufferBytes failed");
                        }
                    } finally {
                    }
                }
                int iRemaining = this.buffer.remaining();
                if (iRemaining > 0) {
                    iM118564a = m118564a(bArr, i11, iRemaining);
                    if (iM118564a >= 0) {
                        i12 -= iM118564a;
                        this.count += iM118564a;
                    } else {
                        throw new IOException("partial read from buffer failed");
                    }
                } else {
                    iM118564a = 0;
                }
            }
        } else {
            iM118564a = 0;
        }
        try {
            InputStream inputStream = this.impl;
            if (inputStream == null) {
                return 0;
            }
            int i13 = inputStream.read(bArr, i11 + iM118564a, i12);
            if (i13 >= 0) {
                this.count += i13;
                return i13 + iM118564a;
            }
            if (iM118564a > 0) {
                return iM118564a;
            }
            m118568c();
            return i13;
        } catch (IOException e11) {
            m118565a(e11);
            throw e11;
        }
    }
}
