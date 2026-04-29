package com.iflytek.cloud.msc.ist;

import com.iflytek.cloud.msc.util.log.DebugLog;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioAccessor {
    private static final int MAX_BUF_LEN = 5242880;
    private static final int MIN_OUTPUT_TIME = 3000;
    private final int DATA_LENGTH_OFFSET;
    private final String FILE_FMT;
    private final int FILE_LENGTH_OFFSET;
    private final int SIZE_OF_WAVE_HEADER;
    private RandomAccessFile mAccessFile;
    private AccesserType mAccesserType;
    private File mAudioFile;
    private short mBitsPerSample;
    private int mBufLen;
    private byte[] mBuffer;
    private ByteBuffer mByteBuffer;
    private int mDataCount;
    private FileChannel mFileChannel;
    private String mFilePath;
    private Object mFileSyncObj;
    private short mFormat;
    private long mLastFlushTime;
    private short mNumChannels;
    private int mOffset;
    private int mSampleRate;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AccesserType {
        WRITE_READ,
        READ_ONLY,
        BUFFER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum AudioKeys {
        CHANNEL,
        FORMAT,
        BIT,
        RATE
    }

    public AudioAccessor() throws IOException {
        this.mFilePath = null;
        this.mAccesserType = AccesserType.WRITE_READ;
        this.mOffset = 0;
        this.mByteBuffer = ByteBuffer.allocate(5242880);
        this.mBuffer = new byte[5242880];
        this.mBufLen = 0;
        this.mDataCount = 0;
        this.mLastFlushTime = System.currentTimeMillis();
        this.mAudioFile = null;
        this.mAccessFile = null;
        this.mFileChannel = null;
        this.mFileSyncObj = new Object();
        this.FILE_FMT = ".wav";
        this.SIZE_OF_WAVE_HEADER = 44;
        this.DATA_LENGTH_OFFSET = 40;
        this.FILE_LENGTH_OFFSET = 4;
        this.mNumChannels = (short) 1;
        this.mFormat = (short) 1;
        this.mBitsPerSample = (short) 16;
        this.mSampleRate = 16000;
        this.mAccesserType = AccesserType.BUFFER;
    }

    public synchronized void flush() throws IOException {
        try {
            if (AccesserType.WRITE_READ != this.mAccesserType) {
                throw new IOException("Current type is " + this.mAccesserType);
            }
            synchronized (this.mFileSyncObj) {
                this.mFileChannel.force(true);
                this.mLastFlushTime = System.currentTimeMillis();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized boolean putAudio(byte[] bArr, int i11) throws IOException {
        try {
            DebugLog.LogS("putAudio enter");
            if (bArr == null) {
                DebugLog.LogE("data is null !");
                throw null;
            }
            AccesserType accesserType = AccesserType.BUFFER;
            AccesserType accesserType2 = this.mAccesserType;
            if (accesserType == accesserType2 && 5242880 < this.mBufLen + i11) {
                DebugLog.LogE("Buffer is not enough ! " + this.mBufLen);
                throw new IOException("Buffer is not enough ! " + this.mBufLen);
            }
            if (AccesserType.READ_ONLY == accesserType2) {
                DebugLog.LogE("Current type is " + this.mAccesserType);
                throw new IOException("Current type is " + this.mAccesserType);
            }
            if (i11 > 0) {
                synchronized (this.mFileSyncObj) {
                    DebugLog.LogS("putAudio data len=" + i11);
                    System.arraycopy(bArr, 0, this.mBuffer, this.mBufLen, i11);
                    this.mBufLen = this.mBufLen + i11;
                    this.mDataCount = this.mDataCount + i11;
                    DebugLog.LogS("putAudio buf len=" + this.mBufLen);
                }
            }
            if (AccesserType.WRITE_READ == this.mAccesserType) {
                saveAudio();
            }
            DebugLog.LogS("putAudio leave");
        } catch (Throwable th2) {
            throw th2;
        }
        return true;
    }

    public void readAudioInfo() throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        readBytes(0, byteBufferAllocate);
        if ("RIFF".equalsIgnoreCase(new String(byteBufferAllocate.array()))) {
            this.mFormat = readShort(20);
            this.mNumChannels = readShort(22);
            this.mSampleRate = readInt(24);
            this.mBitsPerSample = readShort(34);
        }
    }

    public int readInt(int i11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        this.mFileChannel.position(i11);
        this.mFileChannel.read(byteBufferAllocate);
        return byteBufferAllocate.getInt(0) | (byteBufferAllocate.getInt(1) << 8) | (byteBufferAllocate.getInt(2) << 16) | (byteBufferAllocate.getInt(3) << 24);
    }

    public short readShort(int i11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        this.mFileChannel.position(i11);
        this.mFileChannel.read(byteBufferAllocate);
        return (short) (byteBufferAllocate.getShort(0) | (byteBufferAllocate.getShort(1) << 8));
    }

    public void writeBytes(int i11, ByteBuffer byteBuffer) throws IOException {
        DebugLog.LogS("writeBytes buffer len=" + byteBuffer.capacity());
        byteBuffer.rewind();
        this.mFileChannel.position((long) i11);
        DebugLog.LogS("writeBytes writen len=" + this.mFileChannel.write(byteBuffer));
    }

    public void writeInt(int i11, int i12) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
        byteBufferAllocate.put(0, (byte) i12);
        byteBufferAllocate.put(1, (byte) (i12 >> 8));
        byteBufferAllocate.put(2, (byte) (i12 >> 16));
        byteBufferAllocate.put(3, (byte) (i12 >> 24));
        writeBytes(i11, byteBufferAllocate);
    }

    public void writeShort(int i11, short s11) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(2);
        byteBufferAllocate.put(0, (byte) s11);
        byteBufferAllocate.put(1, (byte) (s11 >> 8));
        writeBytes(i11, byteBufferAllocate);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.iflytek.cloud.msc.ist.AudioAccessor$1 */
    public static /* synthetic */ class C281781 {
        static final /* synthetic */ int[] $SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys;

        static {
            int[] iArr = new int[AudioKeys.values().length];
            $SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys = iArr;
            try {
                iArr[AudioKeys.CHANNEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys[AudioKeys.FORMAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys[AudioKeys.BIT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys[AudioKeys.RATE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static AudioAccessor createBufferAccessor() throws IOException {
        return new AudioAccessor();
    }

    public static AudioAccessor createReadOnlyAccessor(String str) throws IOException {
        return new AudioAccessor(str);
    }

    public static AudioAccessor createWriteReadAccessor(String str, int i11) throws IOException {
        return new AudioAccessor(str, i11);
    }

    private long getFileLength() throws IOException {
        FileChannel fileChannel = this.mFileChannel;
        int size = fileChannel != null ? (int) fileChannel.size() : 0;
        DebugLog.LogD("getFileLength:" + size);
        return size;
    }

    private void initFile() throws IOException {
        if (AccesserType.BUFFER == this.mAccesserType) {
            return;
        }
        synchronized (this.mFileSyncObj) {
            try {
                String strConcat = this.mFilePath;
                if (strConcat == null) {
                    throw new IOException("File path is null");
                }
                AccesserType accesserType = AccesserType.WRITE_READ;
                AccesserType accesserType2 = this.mAccesserType;
                if (accesserType == accesserType2) {
                    int i11 = 0;
                    File file = new File(strConcat.endsWith("/") ? strConcat.substring(0, strConcat.lastIndexOf("/")) : strConcat);
                    if ((!file.isDirectory() || !file.exists()) && !file.mkdirs()) {
                        throw new IOException("create file path failed");
                    }
                    if (strConcat.endsWith(".wav") || strConcat.endsWith(".pcm")) {
                        File file2 = new File(strConcat);
                        this.mAudioFile = file2;
                        if (file2.exists()) {
                            throw new IOException("File is exists:" + strConcat);
                        }
                    } else {
                        if (!strConcat.endsWith("/")) {
                            strConcat = strConcat.concat("/");
                        }
                        strConcat = strConcat.concat(new SimpleDateFormat("yyyyMMdd_HHmmss_SSS", Locale.CHINA).format((Date) new java.sql.Date(System.currentTimeMillis())));
                        this.mAudioFile = new File(strConcat + ".wav");
                        while (this.mAudioFile.exists()) {
                            i11++;
                            this.mAudioFile = new File(strConcat + "_" + i11 + ".wav");
                        }
                    }
                    DebugLog.LogD("initFile createNewFile:" + strConcat);
                    if (!this.mAudioFile.createNewFile()) {
                        throw new IOException("create new file \"" + this.mAudioFile.getAbsolutePath() + "\" failed.");
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.mAudioFile, "rw");
                    this.mAccessFile = randomAccessFile;
                    this.mFileChannel = randomAccessFile.getChannel();
                    initAudioFileHeader();
                } else if (AccesserType.READ_ONLY == accesserType2) {
                    File file3 = new File(this.mFilePath);
                    this.mAudioFile = file3;
                    if (!file3.exists()) {
                        throw new IOException("File is not exist:" + this.mFilePath);
                    }
                    RandomAccessFile randomAccessFile2 = new RandomAccessFile(this.mAudioFile, "rw");
                    this.mAccessFile = randomAccessFile2;
                    this.mFileChannel = randomAccessFile2.getChannel();
                    readAudioInfo();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void saveAudio() throws IOException {
        DebugLog.LogS("saveAudioData enter");
        synchronized (this.mFileSyncObj) {
            try {
                if (this.mFileChannel != null) {
                    DebugLog.LogS("saveAudio write audio len:" + this.mBufLen + ", file length=" + getFileLength());
                    if (this.mBufLen > 0) {
                        this.mByteBuffer.clear();
                        int iCapacity = this.mByteBuffer.capacity() - this.mBufLen;
                        this.mByteBuffer.position(iCapacity);
                        this.mByteBuffer.put(this.mBuffer, 0, this.mBufLen);
                        writeBytes((int) getFileLength(), this.mByteBuffer, iCapacity);
                        this.mBufLen = 0;
                        updateAudioFileHeader();
                    }
                    if (AccesserType.WRITE_READ == this.mAccesserType && isTimeToFlush()) {
                        DebugLog.LogS("saveAudio flush to device.");
                        flush();
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogS("saveAudioData leave");
    }

    public void close() throws IOException {
        DebugLog.LogD("AudioAccesser close enter");
        synchronized (this.mFileSyncObj) {
            try {
                if (AccesserType.WRITE_READ == this.mAccesserType) {
                    saveAudio();
                }
                if (AccesserType.BUFFER != this.mAccesserType) {
                    FileChannel fileChannel = this.mFileChannel;
                    if (fileChannel != null) {
                        fileChannel.force(true);
                        this.mFileChannel.close();
                        this.mFileChannel = null;
                    }
                    RandomAccessFile randomAccessFile = this.mAccessFile;
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                        this.mAccessFile = null;
                    }
                }
                this.mBuffer = null;
                this.mByteBuffer.clear();
                this.mByteBuffer = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        DebugLog.LogD("AudioAccesser close leave");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int getAudio(byte[] bArr) throws IOException {
        DebugLog.LogS("getAudioData enter");
        int iMin = -1;
        if (AccesserType.BUFFER == this.mAccesserType) {
            if (bArr == null || bArr.length != getBufferLength()) {
                DebugLog.LogE("getAudioData buffer is null or length is error !");
            } else {
                synchronized (this.mFileSyncObj) {
                    try {
                        byte[] bArr2 = this.mBuffer;
                        if (bArr2 == null) {
                            throw new IOException("Data array is null!");
                        }
                        int i11 = this.mBufLen;
                        if (i11 > 0) {
                            System.arraycopy(bArr2, 0, bArr, 0, i11);
                            int i12 = this.mBufLen;
                            this.mBufLen = 0;
                            DebugLog.LogS("getAudioData len:" + i12);
                            iMin = i12;
                        } else {
                            iMin = 0;
                        }
                    } finally {
                    }
                }
            }
        } else if (bArr == null || bArr.length != getBufferLength()) {
            DebugLog.LogE("getAudioData buffer is null or length is not enough !");
        } else {
            synchronized (this.mFileSyncObj) {
                try {
                    if (this.mFileChannel == null) {
                        throw new IOException("File is null!");
                    }
                    if (getFileLength() > 44) {
                        this.mByteBuffer.clear();
                        iMin = (int) Math.min(this.mByteBuffer.capacity(), getFileLength() - this.mOffset);
                        DebugLog.LogS("getAudioData buffer len:" + iMin);
                        if (iMin > 0) {
                            this.mFileChannel.position(this.mOffset);
                            if (iMin != readBytes(this.mOffset, this.mByteBuffer)) {
                                throw new IOException("Read audio length error:" + iMin);
                            }
                            this.mByteBuffer.position(0);
                            this.mByteBuffer.get(bArr, 0, iMin);
                            this.mOffset += iMin;
                            DebugLog.LogS("getAudioData read len:" + iMin);
                        } else {
                            iMin = 0;
                        }
                    }
                } finally {
                }
            }
        }
        DebugLog.LogS("getAudioData leave");
        return iMin;
    }

    public String getAudioInfo(AudioKeys audioKeys) {
        int i11 = C281781.$SwitchMap$com$iflytek$cloud$msc$ist$AudioAccessor$AudioKeys[audioKeys.ordinal()];
        if (i11 == 1) {
            return String.valueOf((int) this.mNumChannels);
        }
        if (i11 == 2) {
            return String.valueOf((int) this.mFormat);
        }
        if (i11 == 3) {
            return String.valueOf((int) this.mBitsPerSample);
        }
        if (i11 != 4) {
            return null;
        }
        return String.valueOf(this.mSampleRate);
    }

    public int getBufferLength() {
        return 5242880;
    }

    public int getCacheLeft() {
        int i11;
        synchronized (this.mFileSyncObj) {
            i11 = 2621440 - this.mBufLen;
        }
        return i11;
    }

    public long getDataLength() {
        long j11;
        synchronized (this.mFileSyncObj) {
            j11 = this.mDataCount;
        }
        return j11;
    }

    public String getFilePath() {
        String absolutePath;
        synchronized (this.mFileSyncObj) {
            try {
                File file = this.mAudioFile;
                absolutePath = file != null ? file.getAbsolutePath() : null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return absolutePath;
    }

    public void initAudioFileHeader() throws IOException {
        writeBytes(0, "RIFF".getBytes());
        writeInt(4, 44);
        writeBytes(8, "WAVE".getBytes());
        writeBytes(12, "fmt ".getBytes());
        writeInt(16, 16);
        writeShort(20, this.mFormat);
        writeShort(22, this.mNumChannels);
        writeInt(24, this.mSampleRate);
        short s11 = this.mNumChannels;
        int i11 = this.mSampleRate * s11;
        short s12 = this.mBitsPerSample;
        int i12 = (i11 * s12) / 8;
        short s13 = (short) ((s11 * s12) / 8);
        DebugLog.LogS("writeAudioFileHeader NumChannels=" + ((int) this.mNumChannels) + "SampleRate=" + this.mSampleRate + ", transferRate=" + i12 + ", adjustValue=" + ((int) s13) + ", bit=" + ((int) this.mBitsPerSample));
        writeInt(28, i12);
        writeShort(32, s13);
        writeShort(34, this.mBitsPerSample);
        writeBytes(36, "data".getBytes());
        writeInt(40, 0);
    }

    public int readBytes(int i11, ByteBuffer byteBuffer) throws IOException {
        this.mFileChannel.position(i11);
        return this.mFileChannel.read(byteBuffer);
    }

    public void updateAudioFileHeader() throws IOException {
        DebugLog.LogS("updateHeader File length:" + getDataLength() + ", mem file length:" + this.mFileChannel.size());
        writeInt(4, (int) getDataLength());
        StringBuilder sb2 = new StringBuilder();
        sb2.append("updateHeader data length:");
        sb2.append(getDataLength() - 44);
        DebugLog.LogS(sb2.toString());
        writeInt(40, ((int) getDataLength()) - 44);
    }

    private boolean isTimeToFlush() {
        if (3000 <= System.currentTimeMillis() - this.mLastFlushTime) {
            return true;
        }
        return false;
    }

    public void writeBytes(int i11, ByteBuffer byteBuffer, int i12) throws IOException {
        DebugLog.LogS("writeBytes buffer len=" + (byteBuffer.capacity() - i12));
        byteBuffer.position(i12);
        this.mFileChannel.position((long) i11);
        DebugLog.LogS("writeBytes writen len=" + this.mFileChannel.write(byteBuffer));
    }

    public void writeBytes(int i11, byte[] bArr) throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length);
        byteBufferAllocate.put(bArr);
        writeBytes(i11, byteBufferAllocate);
    }

    public AudioAccessor(String str) throws IOException {
        this.mFilePath = null;
        this.mAccesserType = AccesserType.WRITE_READ;
        this.mOffset = 0;
        this.mByteBuffer = ByteBuffer.allocate(5242880);
        this.mBuffer = new byte[5242880];
        this.mBufLen = 0;
        this.mDataCount = 0;
        this.mLastFlushTime = System.currentTimeMillis();
        this.mAudioFile = null;
        this.mAccessFile = null;
        this.mFileChannel = null;
        this.mFileSyncObj = new Object();
        this.FILE_FMT = ".wav";
        this.SIZE_OF_WAVE_HEADER = 44;
        this.DATA_LENGTH_OFFSET = 40;
        this.FILE_LENGTH_OFFSET = 4;
        this.mNumChannels = (short) 1;
        this.mFormat = (short) 1;
        this.mBitsPerSample = (short) 16;
        this.mSampleRate = 16000;
        this.mFilePath = str;
        this.mAccesserType = AccesserType.READ_ONLY;
        initFile();
    }

    public AudioAccessor(String str, int i11) throws IOException {
        this.mFilePath = null;
        AccesserType accesserType = AccesserType.WRITE_READ;
        this.mAccesserType = accesserType;
        this.mOffset = 0;
        this.mByteBuffer = ByteBuffer.allocate(5242880);
        this.mBuffer = new byte[5242880];
        this.mBufLen = 0;
        this.mDataCount = 0;
        this.mLastFlushTime = System.currentTimeMillis();
        this.mAudioFile = null;
        this.mAccessFile = null;
        this.mFileChannel = null;
        this.mFileSyncObj = new Object();
        this.FILE_FMT = ".wav";
        this.SIZE_OF_WAVE_HEADER = 44;
        this.DATA_LENGTH_OFFSET = 40;
        this.FILE_LENGTH_OFFSET = 4;
        this.mNumChannels = (short) 1;
        this.mFormat = (short) 1;
        this.mBitsPerSample = (short) 16;
        this.mFilePath = str;
        this.mSampleRate = i11;
        this.mAccesserType = accesserType;
        initFile();
    }
}
