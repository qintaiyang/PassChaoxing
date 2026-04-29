package com.baidu.speech.audio;

import android.media.AudioRecord;
import android.net.LocalServerSocket;
import android.net.LocalSocket;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.speech.utils.LogUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class MicrophoneServer implements Runnable {
    private static final int PORT = 3277;
    public static final int S_DATA_LENGTH = 1920000;
    public static final int S_LENGTH = 640;
    public static final String TAG = "MicrophoneServer";
    private static HashMap<String, MicrophoneServer> sPorts = new HashMap<>();
    Future<Integer> future;
    private int mAudioSource;
    private String mInfile;
    private final int mServerPort;
    private LocalServerSocket mServerSocket;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private final byte[] sData = new byte[S_DATA_LENGTH];
    private final int sLen = 640;
    private long sLimit = 0;
    private ArrayList<SocketWrap> mRemoteOutputStreams = new ArrayList<>();
    private String SOCKET_ADDRESS = "com.baidu.speech";
    private DataInputStream mIn = null;
    private boolean firstStart = true;
    ExecutorService newSingleThreadExecutor = Executors.newSingleThreadExecutor();

    public static class MicInputStream extends InputStream {
        private static final int DEFAULT_BUFFER_SIZE = 160000;
        private String TAG = MicInputStream.class.getSimpleName();
        private AudioRecord mAudioRecord;

        @Override // java.io.InputStream
        public int read() throws IOException {
            throw new IOException("read not support");
        }

        public MicInputStream(int i11, int i12) {
            try {
                try {
                    this.mAudioRecord = new AudioRecord(i11, i12, 16, 2, DEFAULT_BUFFER_SIZE);
                    LogUtil.m16928i("audioSource : ", i11 + "");
                    LogUtil.m16928i(this.TAG, "startRecordingAndCheckStatus recorder status is " + this.mAudioRecord.getState());
                    this.mAudioRecord.startRecording();
                    byte[] bArr = new byte[32];
                    int i13 = 0;
                    int i14 = 0;
                    while (true) {
                        if (i14 >= 10) {
                            break;
                        }
                        int i15 = this.mAudioRecord.read(bArr, 0, 32);
                        if (i15 > 0) {
                            i13 = i15;
                            break;
                        }
                        i14++;
                    }
                    if (i13 <= 0) {
                        this.mAudioRecord.release();
                        new Exception("bad recorder, read(byte[])");
                    }
                    AudioRecord audioRecord = this.mAudioRecord;
                    if ((audioRecord == null || audioRecord.getRecordingState() == 3) && this.mAudioRecord.getState() != 0) {
                        return;
                    }
                    try {
                        this.mAudioRecord.release();
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    LogUtil.m16921d(this.TAG, "recorder start failed, RecordingState=" + this.mAudioRecord.getRecordingState());
                } catch (Exception e12) {
                    e12.printStackTrace();
                    AudioRecord audioRecord2 = this.mAudioRecord;
                    if ((audioRecord2 == null || audioRecord2.getRecordingState() == 3) && this.mAudioRecord.getState() != 0) {
                        return;
                    }
                    try {
                        this.mAudioRecord.release();
                    } catch (Exception e13) {
                        e13.printStackTrace();
                    }
                    LogUtil.m16921d(this.TAG, "recorder start failed, RecordingState=" + this.mAudioRecord.getRecordingState());
                }
            } catch (Throwable th2) {
                AudioRecord audioRecord3 = this.mAudioRecord;
                if ((audioRecord3 == null || audioRecord3.getRecordingState() == 3) && this.mAudioRecord.getState() != 0) {
                    throw th2;
                }
                try {
                    this.mAudioRecord.release();
                } catch (Exception e14) {
                    e14.printStackTrace();
                }
                LogUtil.m16921d(this.TAG, "recorder start failed, RecordingState=" + this.mAudioRecord.getRecordingState());
                throw th2;
            }
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            AudioRecord audioRecord = this.mAudioRecord;
            if (audioRecord != null) {
                audioRecord.release();
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i11, int i12) throws IOException {
            AudioRecord audioRecord = this.mAudioRecord;
            if (audioRecord == null) {
                throw new IOException("audio recorder is null");
            }
            int i13 = audioRecord.read(bArr, i11, i12);
            LogUtil.m16931v(this.TAG, " AudioRecord read: len:" + i13 + " byteOffset:" + i11 + " byteCount:" + i12);
            if (i13 >= 0 && i13 <= i12) {
                return i13;
            }
            throw new IOException("audio recdoder read error, len = " + i13);
        }
    }

    public static class SocketWrap extends LocalSocket {
        private final LocalSocket mSocket;
        private long mPosition = -1;
        byte[] data = new byte[8];

        @Override // android.net.LocalSocket, java.io.Closeable, java.lang.AutoCloseable
        public synchronized void close() throws IOException {
            this.mSocket.close();
        }

        private long byteArrayToInt(byte[] bArr) {
            byte[] bArr2 = new byte[8];
            int i11 = 7;
            int i12 = 0;
            while (i11 >= 0) {
                if (i12 < bArr.length) {
                    bArr2[i11] = bArr[i12];
                } else {
                    bArr2[i11] = 0;
                }
                i11--;
                i12++;
            }
            return ((bArr2[0] & 255) << 56) + ((bArr2[1] & 255) << 48) + ((bArr2[2] & 255) << 40) + ((bArr2[3] & 255) << 32) + ((bArr2[4] & 255) << 24) + ((bArr2[5] & 255) << 16) + ((bArr2[6] & 255) << 8) + (bArr2[7] & 255);
        }

        @Override // android.net.LocalSocket
        public OutputStream getOutputStream() throws IOException {
            return this.mSocket.getOutputStream();
        }

        public long getPosition(long j11) throws IOException {
            long j12 = this.mPosition;
            if (j12 >= 0) {
                return j12;
            }
            try {
                InputStream inputStream = this.mSocket.getInputStream();
                byte[] bArr = this.data;
                inputStream.read(bArr, 0, bArr.length);
                long jByteArrayToInt = byteArrayToInt(this.data);
                Log.i(MicrophoneServer.TAG, "audio mills is " + jByteArrayToInt);
                if (jByteArrayToInt > 0) {
                    this.mPosition = (Math.min(Math.max(0L, System.currentTimeMillis() - jByteArrayToInt), j11 / 32) / 20) * 640;
                } else {
                    this.mPosition = 640L;
                }
                this.mPosition = ((j11 - this.mPosition) + 1920000) % 1920000;
            } catch (Exception e11) {
                this.mPosition = (j11 - (-1919360)) % 1920000;
                e11.printStackTrace();
            }
            return this.mPosition;
        }

        public void setPosition(long j11) {
            this.mPosition = j11;
        }

        @Override // android.net.LocalSocket
        public void shutdownOutput() throws IOException {
            this.mSocket.shutdownOutput();
        }

        public SocketWrap(LocalSocket localSocket) throws IOException {
            this.mSocket = localSocket;
            try {
                localSocket.setSoTimeout(2000);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        }
    }

    private MicrophoneServer(String str, int i11) throws IOException {
        int iNextInt;
        LocalServerSocket localServerSocket;
        this.mInfile = str;
        this.mAudioSource = i11;
        Log.i(TAG, "infile:" + str + "  audioSource:" + i11);
        if (TextUtils.isEmpty(str)) {
            iNextInt = new Random().nextInt(1000);
            localServerSocket = new LocalServerSocket(this.SOCKET_ADDRESS + "_" + iNextInt);
        } else {
            iNextInt = new Random().nextInt(1000);
            localServerSocket = new LocalServerSocket(this.SOCKET_ADDRESS + "_" + iNextInt);
        }
        this.mServerSocket = localServerSocket;
        this.mServerPort = iNextInt;
        new Thread() { // from class: com.baidu.speech.audio.MicrophoneServer.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() throws IOException {
                while (true) {
                    try {
                        LocalSocket localSocketAccept = MicrophoneServer.this.mServerSocket.accept();
                        synchronized (MicrophoneServer.this.mRemoteOutputStreams) {
                            MicrophoneServer.this.mRemoteOutputStreams.add(new SocketWrap(localSocketAccept));
                            LogUtil.m16928i(MicrophoneServer.TAG, "add wrap socket, mRemoteOutputStreams size = " + MicrophoneServer.this.mRemoteOutputStreams.size() + " firstStart = " + MicrophoneServer.this.firstStart);
                            if (MicrophoneServer.this.mRemoteOutputStreams.size() == 1 && MicrophoneServer.this.firstStart) {
                                MicrophoneServer.this.firstStart = false;
                                if (MicrophoneServer.this.mIn != null) {
                                    try {
                                        MicrophoneServer.this.mIn.close();
                                        MicrophoneServer.this.mIn = null;
                                    } catch (Exception e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                MicrophoneServer microphoneServer = MicrophoneServer.this;
                                MicrophoneServer.this.mIn = new DataInputStream(microphoneServer.createInputStream(microphoneServer.mInfile, MicrophoneServer.this.mAudioSource));
                                new Thread(MicrophoneServer.this).start();
                            }
                        }
                    } catch (Exception e12) {
                        LogUtil.m16921d(MicrophoneServer.TAG, " mRemoteOutputStreams.size：" + MicrophoneServer.this.mRemoteOutputStreams.size());
                        MicrophoneServer.this.firstStart = true;
                        synchronized (MicrophoneServer.this.mRemoteOutputStreams) {
                            Iterator it = MicrophoneServer.this.mRemoteOutputStreams.iterator();
                            while (it.hasNext()) {
                                LocalSocket localSocket = (LocalSocket) it.next();
                                try {
                                    localSocket.getOutputStream().close();
                                    localSocket.close();
                                } catch (IOException e13) {
                                    e13.printStackTrace();
                                }
                            }
                            MicrophoneServer.this.mRemoteOutputStreams.clear();
                            if (MicrophoneServer.this.mIn != null) {
                                try {
                                    MicrophoneServer.this.mIn.close();
                                    MicrophoneServer.this.mIn = null;
                                } catch (Exception e14) {
                                    e14.printStackTrace();
                                }
                            }
                            try {
                                MicrophoneServer.this.mServerSocket.close();
                            } catch (Exception e15) {
                                e15.printStackTrace();
                            }
                            synchronized (MicrophoneServer.sPorts) {
                                MicrophoneServer.sPorts.remove(MicrophoneServer.this.mInfile);
                                e12.printStackTrace();
                                return;
                            }
                        }
                    }
                }
            }
        }.start();
    }

    public static int create(String str, int i11) throws IOException {
        int i12;
        synchronized (sPorts) {
            if (sPorts.get(str) == null) {
                try {
                    sPorts.put(str, new MicrophoneServer(str, i11));
                } catch (Exception e11) {
                    e11.printStackTrace();
                    return PORT;
                }
            }
            i12 = sPorts.get(str).mServerPort;
        }
        return i12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public InputStream createInputStream(String str, int i11) throws Exception {
        if (str == null || str.equals("")) {
            return new MicInputStream(i11, 16000);
        }
        if (str.startsWith("#")) {
            Matcher matcher = Pattern.compile("^#(.*)[#.](.*?)\\(").matcher(str);
            if (!matcher.find()) {
                throw new IOException("can not create inputStream");
            }
            return (InputStream) Class.forName(matcher.group(1)).getMethod(matcher.group(2), null).invoke(null, null);
        }
        if (str.startsWith("res://")) {
            String strReplaceFirst = str.replaceFirst("res://", "").replaceFirst("/", "");
            return getClass().getResourceAsStream("/" + strReplaceFirst);
        }
        if (!str.startsWith("asset://") && !str.startsWith("assets://")) {
            return str.startsWith("tcp://") ? new Socket("localhost", Integer.parseInt(str.replaceFirst("tcp://", "").replaceFirst("/", ""))).getInputStream() : new FileInputStream(str);
        }
        String strReplaceFirst2 = str.replaceFirst("assets://", "").replaceFirst("/", "");
        if (str.startsWith("asset://")) {
            strReplaceFirst2 = str.replaceFirst("asset://", "").replaceFirst("/", "");
        }
        return getClass().getResourceAsStream("/assets/" + strReplaceFirst2);
    }

    /* JADX WARN: Removed duplicated region for block: B:209:0x026d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:213:0x00b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() throws Throwable {
        MicrophoneServer microphoneServer;
        byte[] bArr;
        MicrophoneServer microphoneServer2;
        NBSRunnableInstrumentation.preRunMethod(this);
        while (true) {
            try {
                try {
                    long j11 = this.sLimit;
                    int length = (int) (j11 % r0.length);
                    try {
                        try {
                            this.mIn.readFully(this.sData, length, 640);
                            this.sLimit += 640;
                            final int i11 = length + 640;
                            synchronized (this.mRemoteOutputStreams) {
                                for (int i12 = 0; i12 < this.mRemoteOutputStreams.size(); i12++) {
                                    try {
                                        final SocketWrap socketWrap = this.mRemoteOutputStreams.get(i12);
                                        try {
                                            final int position = (int) (socketWrap.getPosition(this.sLimit) % this.sData.length);
                                            final OutputStream outputStream = socketWrap.getOutputStream();
                                            final int i13 = i11 - position;
                                            microphoneServer2 = this;
                                            try {
                                                try {
                                                    Future<Integer> futureSubmit = this.newSingleThreadExecutor.submit(new Callable<Integer>() { // from class: com.baidu.speech.audio.MicrophoneServer.2
                                                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                                                        /* JADX WARN: Can't rename method to resolve collision */
                                                        @Override // java.util.concurrent.Callable
                                                        public Integer call() throws Exception {
                                                            NBSRunnableInstrumentation.preRunMethod(this);
                                                            if (i13 >= 0) {
                                                                outputStream.write(MicrophoneServer.this.sData, position, i13);
                                                            } else {
                                                                outputStream.write(MicrophoneServer.this.sData, position, MicrophoneServer.this.sData.length - position);
                                                                outputStream.write(MicrophoneServer.this.sData, 0, i11);
                                                            }
                                                            socketWrap.setPosition(MicrophoneServer.this.sLimit);
                                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                                            return 0;
                                                        }

                                                        @Override // java.util.concurrent.Callable
                                                        public /* bridge */ /* synthetic */ Integer call() throws Exception {
                                                            NBSRunnableInstrumentation.preRunMethod(this);
                                                            Integer numCall = call();
                                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                                            return numCall;
                                                        }
                                                    });
                                                    microphoneServer2.future = futureSubmit;
                                                    futureSubmit.get(1000L, TimeUnit.MILLISECONDS);
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                                    throw th;
                                                }
                                            } catch (TimeoutException e11) {
                                                e = e11;
                                                throw e;
                                            } catch (Exception e12) {
                                                e = e12;
                                                e.printStackTrace();
                                                microphoneServer2.mRemoteOutputStreams.remove(socketWrap);
                                                socketWrap.getOutputStream().close();
                                                socketWrap.close();
                                            }
                                        } catch (TimeoutException e13) {
                                            e = e13;
                                        } catch (Exception e14) {
                                            e = e14;
                                            microphoneServer2 = this;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                    }
                                }
                                microphoneServer = this;
                                if (microphoneServer.mRemoteOutputStreams.size() <= 0) {
                                    break;
                                }
                            }
                        } catch (EOFException e15) {
                            microphoneServer = this;
                            e15.printStackTrace();
                            microphoneServer.firstStart = true;
                        }
                        synchronized (microphoneServer.mRemoteOutputStreams) {
                            try {
                                LogUtil.m16928i(TAG, "finally, mRemoteOutputStreams size = " + microphoneServer.mRemoteOutputStreams.size() + " firstStart = " + microphoneServer.firstStart);
                                if (microphoneServer.firstStart) {
                                    Iterator<SocketWrap> it = microphoneServer.mRemoteOutputStreams.iterator();
                                    while (it.hasNext()) {
                                        SocketWrap next = it.next();
                                        try {
                                            next.getOutputStream().close();
                                            next.close();
                                        } catch (IOException e16) {
                                            e16.printStackTrace();
                                        }
                                    }
                                    microphoneServer.mRemoteOutputStreams.clear();
                                    try {
                                        DataInputStream dataInputStream = microphoneServer.mIn;
                                        if (dataInputStream != null) {
                                            dataInputStream.close();
                                            microphoneServer.mIn = null;
                                        }
                                    } catch (Exception e17) {
                                        e17.printStackTrace();
                                    }
                                }
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                    } catch (TimeoutException e18) {
                        e = e18;
                        e.printStackTrace();
                        synchronized (sPorts) {
                            try {
                                try {
                                    microphoneServer.mServerSocket.close();
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            } catch (Exception unused) {
                                e.printStackTrace();
                            }
                            sPorts.remove(microphoneServer.mInfile);
                        }
                        synchronized (microphoneServer.mRemoteOutputStreams) {
                            try {
                                LogUtil.m16928i(TAG, "finally, mRemoteOutputStreams size = " + microphoneServer.mRemoteOutputStreams.size() + " firstStart = " + microphoneServer.firstStart);
                                if (microphoneServer.firstStart) {
                                    Iterator<SocketWrap> it2 = microphoneServer.mRemoteOutputStreams.iterator();
                                    while (it2.hasNext()) {
                                        SocketWrap next2 = it2.next();
                                        try {
                                            next2.getOutputStream().close();
                                            next2.close();
                                        } catch (IOException e19) {
                                            e19.printStackTrace();
                                        }
                                    }
                                    microphoneServer.mRemoteOutputStreams.clear();
                                    try {
                                        DataInputStream dataInputStream2 = microphoneServer.mIn;
                                        if (dataInputStream2 != null) {
                                            dataInputStream2.close();
                                            microphoneServer.mIn = null;
                                        }
                                    } catch (Exception e21) {
                                        e21.printStackTrace();
                                    }
                                }
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    } catch (Exception unused2) {
                        microphoneServer.firstStart = true;
                        synchronized (microphoneServer.mRemoteOutputStreams) {
                            for (int i14 = 0; i14 < microphoneServer.mRemoteOutputStreams.size(); i14++) {
                                try {
                                    try {
                                        OutputStream outputStream2 = microphoneServer.mRemoteOutputStreams.get(i14).getOutputStream();
                                        if (TextUtils.isEmpty(microphoneServer.mInfile)) {
                                            bArr = new byte[]{0, 0, 0, 0, 0, 0};
                                        } else {
                                            bArr = new byte[]{1, 0, 0, 0, 0, 0};
                                        }
                                        outputStream2.write(bArr, 0, bArr.length);
                                    } catch (Exception e22) {
                                        e22.printStackTrace();
                                    }
                                } finally {
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                }
                            }
                        }
                        synchronized (microphoneServer.mRemoteOutputStreams) {
                            try {
                                LogUtil.m16928i(TAG, "finally, mRemoteOutputStreams size = " + microphoneServer.mRemoteOutputStreams.size() + " firstStart = " + microphoneServer.firstStart);
                                if (microphoneServer.firstStart) {
                                    Iterator<SocketWrap> it3 = microphoneServer.mRemoteOutputStreams.iterator();
                                    while (it3.hasNext()) {
                                        SocketWrap next3 = it3.next();
                                        try {
                                            next3.getOutputStream().close();
                                            next3.close();
                                        } catch (IOException e23) {
                                            e23.printStackTrace();
                                        }
                                    }
                                    microphoneServer.mRemoteOutputStreams.clear();
                                    try {
                                        DataInputStream dataInputStream3 = microphoneServer.mIn;
                                        if (dataInputStream3 != null) {
                                            dataInputStream3.close();
                                            microphoneServer.mIn = null;
                                        }
                                    } catch (Exception e24) {
                                        e24.printStackTrace();
                                    }
                                }
                            } finally {
                                NBSRunnableInstrumentation.sufRunMethod(this);
                            }
                        }
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    Throwable th5 = th;
                    synchronized (microphoneServer.mRemoteOutputStreams) {
                        try {
                            LogUtil.m16928i(TAG, "finally, mRemoteOutputStreams size = " + microphoneServer.mRemoteOutputStreams.size() + " firstStart = " + microphoneServer.firstStart);
                            if (microphoneServer.firstStart) {
                                Iterator<SocketWrap> it4 = microphoneServer.mRemoteOutputStreams.iterator();
                                while (it4.hasNext()) {
                                    SocketWrap next4 = it4.next();
                                    try {
                                        next4.getOutputStream().close();
                                        next4.close();
                                    } catch (IOException e25) {
                                        e25.printStackTrace();
                                    }
                                }
                                microphoneServer.mRemoteOutputStreams.clear();
                                try {
                                    DataInputStream dataInputStream4 = microphoneServer.mIn;
                                    if (dataInputStream4 != null) {
                                        dataInputStream4.close();
                                        microphoneServer.mIn = null;
                                    }
                                } catch (Exception e26) {
                                    e26.printStackTrace();
                                }
                            }
                        } finally {
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th5;
                }
            } catch (TimeoutException e27) {
                e = e27;
                microphoneServer = this;
            } catch (Exception unused3) {
                microphoneServer = this;
            } catch (Throwable th6) {
                th = th6;
                microphoneServer = this;
                Throwable th52 = th;
                synchronized (microphoneServer.mRemoteOutputStreams) {
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return;
        }
        microphoneServer.firstStart = true;
        synchronized (microphoneServer.mRemoteOutputStreams) {
        }
    }
}
