package com.baidu.speech;

import android.media.AudioRecord;
import android.net.LocalSocket;
import android.net.LocalSocketAddress;
import com.baidu.speech.audio.MicrophoneServer;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public final class MicrophoneInputStream extends InputStream {
    private static final String TAG = "MicrophoneInputStream";
    private String SOCKET_ADDRESS;
    private final LocalSocket socket;
    private final InputStream source;

    public MicrophoneInputStream() throws IOException {
        this(1, 16000);
    }

    public long mills() {
        return 0L;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        return 0;
    }

    public MicrophoneInputStream(int i11) throws IOException {
        this(1, i11);
    }

    public void mills(long j11) {
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i11, int i12) throws IOException {
        return this.source.read(bArr, i11, i12);
    }

    public MicrophoneInputStream(int i11, int i12) throws IOException {
        this(i11, i12, null);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        super.close();
        InputStream inputStream = this.source;
        if (inputStream != null) {
            inputStream.close();
        }
        LocalSocket localSocket = this.socket;
        if (localSocket != null) {
            localSocket.close();
        }
    }

    public MicrophoneInputStream(int i11, int i12, InputStream inputStream) throws IOException {
        this(i11, i12, inputStream, null);
    }

    public MicrophoneInputStream(int i11, int i12, InputStream inputStream, AudioRecord audioRecord) throws IOException {
        this.SOCKET_ADDRESS = "com.baidu.speech";
        final LocalSocket[] localSocketArr = new LocalSocket[1];
        MicrophoneServer.create("", i11);
        try {
            this.socket = (LocalSocket) Executors.newSingleThreadExecutor().submit(new Callable<LocalSocket>() { // from class: com.baidu.speech.MicrophoneInputStream.1
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public LocalSocket call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    localSocketArr[0] = new LocalSocket();
                    localSocketArr[0].connect(new LocalSocketAddress(MicrophoneInputStream.this.SOCKET_ADDRESS));
                    localSocketArr[0].getOutputStream().write(0);
                    if (localSocketArr[0].getInputStream().read(new byte[640]) != 6) {
                        LocalSocket localSocket = localSocketArr[0];
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return localSocket;
                    }
                    localSocketArr[0].close();
                    IOException iOException = new IOException("Recorder open failed");
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw iOException;
                }

                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ LocalSocket call() throws Exception {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    LocalSocket localSocketCall = call();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return localSocketCall;
                }
            }).get(23000L, TimeUnit.MILLISECONDS);
            this.source = localSocketArr[0].getInputStream();
            new Thread() { // from class: com.baidu.speech.MicrophoneInputStream.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() throws IOException {
                    while (true) {
                        try {
                            MicrophoneInputStream.this.socket.getInputStream().read(new byte[640]);
                        } catch (Exception e11) {
                            e11.printStackTrace();
                            return;
                        }
                    }
                }
            }.start();
        } catch (Exception e11) {
            LocalSocket localSocket = localSocketArr[0];
            if (localSocket != null) {
                localSocket.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw new IOException(e11);
        }
    }

    public MicrophoneInputStream(int i11, InputStream inputStream) throws IOException {
        this(1, i11, inputStream);
    }

    public MicrophoneInputStream(AudioRecord audioRecord) throws IOException {
        this(1, 16000, null, audioRecord);
    }
}
