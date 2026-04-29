package com.efs.sdk.base.newsharedpreferences;

import android.content.SharedPreferences;
import android.os.FileObserver;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import android.util.Pair;
import com.chaoxing.ocr.p261ui.camera.C23470c;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.Vector;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public final class SharedPreferencesNewImpl implements SharedPreferences {
    private static final String BACKUP_FILE_SUFFIX = ".bak";
    private static final int CONTENT_LENGTH_LOST = 1;
    private static final int CONTENT_OVER_SIZE = 7;
    private static final int DATA_TYPE_ERROR = 8;
    private static final int DATA_TYPE_INVALID = 9;
    private static final long DELAY_TIME_TO_SAVE = 1000;
    private static final byte FINISH_MARK = 18;
    private static final int FINISH_MARK_LENGTH = 1;
    private static final int ID_LENGTH = 4;
    private static final int INIT_EXCEPTION = 10;
    private static final int LOAD_BAK_FILE = 12;
    private static final int MAPPED_BUFFER_ERROR = 4;
    private static final int MAX_HANDLERTHREAD = 3;
    private static final long MAX_LOCK_FILE_TIME = 10000;
    private static final int MAX_NUM = Integer.MAX_VALUE;
    private static final int MAX_TRY_TIME = 6;
    private static final int MIN_INCREASE_LENGTH = 1024;
    private static final int MODIFY_ID_LOST = 2;
    private static final int OTHER_EXCEPTION = 11;
    private static final String TAG = "SharedPreferencesNew";
    private static final long TRY_RELOAD_INTERVAL = 60;
    private static final int TRY_SAVE_TIME_DELAY = 2000;
    private static final int TYPE_CAST_EXCEPTION = 13;
    private static final int VALUE_LOST = 3;
    private static final Object mFileMonitorSyncObj = new Object();
    private static HandlerThread[] mHandlerThreadPool = new HandlerThread[3];
    private static final int mSaveMessageID = 21310;
    private static ExecutorService sCachedThreadPool;
    private String mBackupFilePath;
    private int mCurTryTime;
    private Vector<SharedPreferences.Editor> mEditorList;
    private OnSharedPreferenceErrorListener mErrorListener;
    private File mFile;
    private FileChannel mFileChannel;
    private FileMonitor mFileMonitor;
    private Handler mHandler;
    private boolean mIsSaving;
    private final ArrayList<SharedPreferences.OnSharedPreferenceChangeListener> mListeners;
    private boolean mLoaded;
    private final LinkedHashMap<String, Object> mMap;
    private MappedByteBuffer mMappedByteBuffer;
    private int mModifyErrorCnt;
    private int mModifyID;
    private RunnableEx mSaveRunnable;
    private final Object mSyncObj;
    private final Object mSyncSaveObj;
    private final Runnable mTryReloadRunnable;
    private long mTryReloadStartTime;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ByteLongUtils {
        public static byte[] longToBytes(long j11) {
            return ByteBuffer.allocate(8).putLong(j11).array();
        }

        private ByteLongUtils() {
        }

        public static long bytesToLong(byte[] bArr) {
            return ByteBuffer.wrap(bArr).getLong();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class EditorImpl implements SharedPreferences.Editor {
        private boolean mClear;
        private HashMap<String, Object> mModified = new HashMap<>();

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor clear() {
            synchronized (this) {
                this.mClear = true;
            }
            return this;
        }

        public final boolean doClear() {
            boolean z11;
            synchronized (this) {
                z11 = this.mClear;
                this.mClear = false;
            }
            return z11;
        }

        public final HashMap<String, Object> getAll() {
            HashMap<String, Object> map;
            synchronized (this) {
                map = this.mModified;
            }
            return map;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putBoolean(String str, boolean z11) {
            synchronized (this) {
                this.mModified.put(str, Boolean.valueOf(z11));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putFloat(String str, float f11) {
            synchronized (this) {
                this.mModified.put(str, Float.valueOf(f11));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putInt(String str, int i11) {
            synchronized (this) {
                this.mModified.put(str, Integer.valueOf(i11));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putLong(String str, long j11) {
            synchronized (this) {
                this.mModified.put(str, Long.valueOf(j11));
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putString(String str, String str2) {
            synchronized (this) {
                this.mModified.put(str, str2);
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor remove(String str) {
            synchronized (this) {
                this.mModified.put(str, null);
            }
            return this;
        }

        public EditorImpl() {
        }

        @Override // android.content.SharedPreferences.Editor
        public final void apply() {
            SharedPreferencesNewImpl.this.save(this, false, false, true);
        }

        @Override // android.content.SharedPreferences.Editor
        public final boolean commit() {
            SharedPreferencesNewImpl.this.save(this, false, true, false);
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            throw new RuntimeException("putStringSet is not supported!");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public final class FileMonitor extends FileObserver {
        public FileMonitor(String str, int i11) {
            super(str, i11);
        }

        @Override // android.os.FileObserver
        public final void onEvent(int i11, String str) {
            if (SharedPreferencesNewImpl.this.mListeners.size() > 0) {
                SharedPreferencesNewImpl.this.tryReload();
            } else {
                stopWatching();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public interface OnSharedPreferenceErrorListener {
        void onError(String str, int i11, long j11);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public static abstract class RunnableEx implements Runnable {
        private Object mArg;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public Object getArg() {
            return this.mArg;
        }

        public void setArg(Object obj) {
            this.mArg = obj;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SUPPORTED_TYPE {
        static final byte TYPE_BOOLEAN = 4;
        static final byte TYPE_FLOAT = 2;
        static final byte TYPE_INT = 1;
        static final byte TYPE_LONG = 3;
        static final byte TYPE_STRING = 5;

        private SUPPORTED_TYPE() {
        }
    }

    public SharedPreferencesNewImpl(File file) {
        this(file, 0, null, false);
    }

    private void backup() throws IOException {
        FileChannel channel;
        Closeable closeable = null;
        try {
            File file = new File(this.mBackupFilePath);
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                channel = fileOutputStream.getChannel();
                try {
                    this.mFileChannel.transferTo(0L, this.mMappedByteBuffer.capacity(), channel);
                    safeClose(fileOutputStream);
                } catch (Throwable th2) {
                    th = th2;
                    closeable = fileOutputStream;
                    try {
                        th.printStackTrace();
                        safeClose(closeable);
                        safeClose(channel);
                    } catch (Throwable th3) {
                        safeClose(closeable);
                        safeClose(channel);
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                channel = null;
            }
        } catch (Throwable th5) {
            th = th5;
            channel = null;
        }
        safeClose(channel);
    }

    private byte getBCCCode(byte[] bArr) {
        byte b11 = 0;
        for (byte b12 : bArr) {
            b11 = (byte) (b11 ^ b12);
        }
        return b11;
    }

    private Pair<byte[], Integer> getOneString(byte[] bArr, int i11) throws Exception {
        int i12;
        byte[] bArr2;
        byte[] bArr3 = new byte[4];
        System.arraycopy(bArr, i11, bArr3, 0, 4);
        byte b11 = bArr[i11 + 4];
        if (b11 != 18 && b11 != getMaskByte(bArr3)) {
            throw new Exception("length string's finish mark missing");
        }
        int i13 = i11 + 5;
        int iBytesToInt = ByteIntUtils.bytesToInt(bArr3);
        if (iBytesToInt < 0 || (i12 = i13 + iBytesToInt) >= bArr.length || iBytesToInt > Integer.MAX_VALUE) {
            throw new Exception("length string is invalid");
        }
        if (iBytesToInt != 0) {
            bArr2 = new byte[iBytesToInt];
            System.arraycopy(bArr, i13, bArr2, 0, iBytesToInt);
            byte b12 = bArr[i12];
            if (b12 != 18 && b12 != getMaskByte(bArr2)) {
                throw new Exception("Stored bytes' finish mark missing");
            }
            i13 = i12;
        } else {
            bArr2 = null;
        }
        return new Pair<>(bArr2, Integer.valueOf(i13 + 1));
    }

    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void load(boolean z11) throws IOException {
        byte[] bArr = null;
        FileLock fileLockLockFile = z11 ? null : lockFile(true);
        if (fileLockLockFile == null && !z11) {
            if (z11) {
                return;
            }
            loadFromBakFile();
            return;
        }
        boolean bytesIntoMap = false;
        try {
            try {
                reallocBuffer();
                MappedByteBuffer mappedByteBuffer = this.mMappedByteBuffer;
                if (mappedByteBuffer == null || mappedByteBuffer.capacity() == 0) {
                    try {
                        bytesIntoMap = parseBytesIntoMap(null, true);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    if (!bytesIntoMap || this.mModifyID < 0) {
                        loadFromBakFile();
                    }
                    if (fileLockLockFile == null) {
                        return;
                    }
                } else {
                    long contentLength = getContentLength();
                    if (contentLength <= 10) {
                        try {
                            bytesIntoMap = parseBytesIntoMap(null, true);
                        } catch (Exception e12) {
                            e12.printStackTrace();
                        }
                        if (!bytesIntoMap || this.mModifyID < 0) {
                            loadFromBakFile();
                        }
                        if (fileLockLockFile == null) {
                            return;
                        }
                    } else {
                        int modifyID = getModifyID();
                        this.mModifyID = modifyID;
                        if (modifyID > 0) {
                            synchronized (this.mSyncObj) {
                                try {
                                    try {
                                        this.mMappedByteBuffer.position(10);
                                        bArr = new byte[((int) contentLength) - 10];
                                        safeBufferGet(this.mMappedByteBuffer, bArr);
                                    } catch (Exception e13) {
                                        e13.printStackTrace();
                                        if (bytesIntoMap || (bArr == null && this.mModifyID < 0)) {
                                            loadFromBakFile();
                                        }
                                        if (fileLockLockFile == null) {
                                            return;
                                        }
                                        fileLockLockFile.release();
                                    }
                                } catch (Throwable unused) {
                                    try {
                                        bytesIntoMap = parseBytesIntoMap(bArr, true);
                                    } catch (Exception e14) {
                                        e14.printStackTrace();
                                    }
                                    if (bytesIntoMap || (bArr == null && this.mModifyID < 0)) {
                                        loadFromBakFile();
                                    }
                                    if (fileLockLockFile == null) {
                                        return;
                                    }
                                    fileLockLockFile.release();
                                }
                            }
                        }
                        try {
                            bytesIntoMap = parseBytesIntoMap(bArr, true);
                        } catch (Exception e15) {
                            e15.printStackTrace();
                        }
                        if (!bytesIntoMap || (bArr == null && this.mModifyID < 0)) {
                            loadFromBakFile();
                        }
                        if (fileLockLockFile == null) {
                            return;
                        }
                    }
                }
            } catch (OutOfMemoryError unused2) {
                this.mFile.delete();
                new File(this.mBackupFilePath).delete();
                bytesIntoMap = parseBytesIntoMap(bArr, true);
                if (bytesIntoMap) {
                    loadFromBakFile();
                    if (fileLockLockFile == null) {
                    }
                }
                fileLockLockFile.release();
            } catch (Throwable unused3) {
                bytesIntoMap = parseBytesIntoMap(bArr, true);
                if (bytesIntoMap) {
                    loadFromBakFile();
                    if (fileLockLockFile == null) {
                    }
                }
                fileLockLockFile.release();
            }
            fileLockLockFile.release();
        } catch (Exception e16) {
            e16.printStackTrace();
        }
    }

    private boolean merge(SharedPreferences.Editor editor, Map map, boolean z11) {
        if (editor == null) {
            return false;
        }
        EditorImpl editorImpl = (EditorImpl) editor;
        boolean zDoClear = editorImpl.doClear();
        if (zDoClear) {
            map.clear();
            this.mEditorList.clear();
        }
        HashMap<String, Object> all = editorImpl.getAll();
        if (all.size() == 0) {
            return zDoClear;
        }
        synchronized (editor) {
            try {
                for (Map.Entry<String, Object> entry : all.entrySet()) {
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    if (value == null) {
                        map.remove(key);
                    } else {
                        if (map.containsKey(key)) {
                            map.remove(key);
                        }
                        map.put(key, value);
                    }
                    if (!z11) {
                        notifyDataChanged(key);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return true;
    }

    private boolean safeBufferGet(MappedByteBuffer mappedByteBuffer, byte[] bArr) {
        if (mappedByteBuffer == null || bArr == null || bArr.length == 0) {
            return false;
        }
        Arrays.fill(bArr, (byte) 0);
        int iPosition = mappedByteBuffer.position();
        if (iPosition + bArr.length > mappedByteBuffer.capacity()) {
            return false;
        }
        mappedByteBuffer.get(bArr);
        return true;
    }

    private void startLoadFromDisk(boolean z11) {
        synchronized (this) {
            this.mLoaded = false;
        }
        Runnable runnable = new Runnable() { // from class: com.efs.sdk.base.newsharedpreferences.SharedPreferencesNewImpl.5
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                synchronized (SharedPreferencesNewImpl.this) {
                    try {
                        SharedPreferencesNewImpl.this.loadFromDiskLocked();
                    } catch (Throwable th2) {
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        throw th2;
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        if (z11) {
            runnable.run();
        } else {
            sCachedThreadPool.execute(runnable);
        }
    }

    public final boolean checkTypeValid(byte b11) {
        return b11 == 4 || b11 == 2 || b11 == 1 || b11 == 3 || b11 == 5;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ByteFloatUtils {
        public static byte[] floatToBytes(float f11) {
            return ByteBuffer.allocate(4).putFloat(f11).array();
        }

        private ByteFloatUtils() {
        }

        public static float bytesToFloat(byte[] bArr) {
            return ByteBuffer.wrap(bArr).getFloat();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class ByteIntUtils {
        public static byte[] intToBytes(int i11) {
            return ByteBuffer.allocate(4).putInt(i11).array();
        }

        private ByteIntUtils() {
        }

        public static int bytesToInt(byte[] bArr) {
            return ByteBuffer.wrap(bArr).getInt();
        }
    }

    static {
        for (int i11 = 0; i11 < 3; i11++) {
            mHandlerThreadPool[i11] = new HandlerThread("newsp".concat(String.valueOf(i11)));
            mHandlerThreadPool[i11].start();
        }
        sCachedThreadPool = Executors.newCachedThreadPool();
    }

    public SharedPreferencesNewImpl(File file, boolean z11) {
        this(file, 0, null, z11);
    }

    private MappedByteBuffer allocBuffer(int i11) {
        MappedByteBuffer mappedByteBuffer = this.mMappedByteBuffer;
        int iPosition = mappedByteBuffer != null ? mappedByteBuffer.position() : 0;
        try {
            this.mMappedByteBuffer = this.mFileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, i11);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        MappedByteBuffer mappedByteBuffer2 = this.mMappedByteBuffer;
        if (mappedByteBuffer2 != null) {
            mappedByteBuffer2.position(iPosition);
        }
        return this.mMappedByteBuffer;
    }

    private void awaitLoadedLocked() {
        if (!this.mLoaded) {
            synchronized (this) {
                while (!this.mLoaded) {
                    try {
                        wait();
                    } catch (Throwable th2) {
                        th2.printStackTrace();
                    } finally {
                    }
                }
            }
        }
        tryReload();
    }

    private byte[] getBytes(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            if (obj instanceof String) {
                return ((String) obj).getBytes();
            }
            if (obj instanceof Boolean) {
                return new byte[]{((Boolean) obj).booleanValue() ? (byte) 1 : (byte) 0};
            }
            if (obj instanceof Float) {
                return ByteFloatUtils.floatToBytes(((Float) obj).floatValue());
            }
            if (obj instanceof Integer) {
                return ByteIntUtils.intToBytes(((Integer) obj).intValue());
            }
            if (obj instanceof Long) {
                return ByteLongUtils.longToBytes(((Long) obj).longValue());
            }
            return null;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    private int getContentLength() {
        if (this.mMappedByteBuffer == null || this.mFileChannel == null) {
            return -1;
        }
        synchronized (this.mSyncObj) {
            try {
                this.mMappedByteBuffer.position(0);
                byte[] bArr = new byte[4];
                safeBufferGet(this.mMappedByteBuffer, bArr);
                int iBytesToInt = ByteIntUtils.bytesToInt(bArr);
                this.mMappedByteBuffer.position(4);
                byte b11 = this.mMappedByteBuffer.get();
                if (b11 == 18 || b11 == getMaskByte(bArr)) {
                    if (iBytesToInt >= 0) {
                        if (iBytesToInt > Integer.MAX_VALUE) {
                            iBytesToInt = Integer.MAX_VALUE;
                        }
                        return iBytesToInt;
                    }
                }
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    File file = this.mFile;
                    String absolutePath = file != null ? file.getAbsolutePath() : null;
                    File file2 = this.mFile;
                    onSharedPreferenceErrorListener.onError(absolutePath, 1, file2 != null ? file2.length() : 0L);
                }
                return -1;
            } finally {
            }
        }
    }

    private Pair<Integer, byte[][]> getDataBytes() {
        byte[][] bArr;
        ArrayList arrayList;
        synchronized (this.mMap) {
            bArr = new byte[this.mMap.size() * 5][];
            arrayList = new ArrayList(this.mMap.entrySet());
            this.mEditorList.clear();
        }
        int i11 = 0;
        int i12 = 0;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            Map.Entry entry = (Map.Entry) arrayList.get(size);
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (str != null && str.trim().length() > 0 && value != null) {
                byte[] bytes = str.getBytes();
                byte[] bArrIntToBytes = ByteIntUtils.intToBytes(bytes.length);
                bArr[i12] = bArrIntToBytes;
                bArr[i12 + 1] = bytes;
                int length = i11 + bArrIntToBytes.length + bytes.length;
                byte[] bytes2 = getBytes(value);
                byte[] bArrIntToBytes2 = ByteIntUtils.intToBytes(bytes2.length);
                bArr[i12 + 2] = bArrIntToBytes2;
                bArr[i12 + 3] = bytes2;
                int length2 = length + bArrIntToBytes2.length + bytes2.length;
                bArr[i12 + 4] = new byte[]{(byte) getObjectType(value)};
                i11 = length2 + 1;
                i12 += 5;
            }
        }
        return new Pair<>(Integer.valueOf(i11), bArr);
    }

    private HandlerThread getHandlerThread() {
        int iNextInt = new Random().nextInt();
        if (iNextInt < 0) {
            iNextInt = -iNextInt;
        }
        return mHandlerThreadPool[iNextInt % 3];
    }

    private Object getObjectByType(byte[] bArr, int i11) {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            if (i11 == 5) {
                return new String(bArr);
            }
            boolean z11 = true;
            if (i11 == 4) {
                if (bArr[0] != 1) {
                    z11 = false;
                }
                return Boolean.valueOf(z11);
            }
            if (i11 == 2) {
                return Float.valueOf(ByteFloatUtils.bytesToFloat(bArr));
            }
            if (i11 == 1) {
                return Integer.valueOf(ByteIntUtils.bytesToInt(bArr));
            }
            if (i11 == 3) {
                return Long.valueOf(ByteLongUtils.bytesToLong(bArr));
            }
            return null;
        } catch (Throwable th2) {
            th2.printStackTrace();
            return null;
        }
    }

    private int getObjectType(Object obj) {
        if (obj instanceof String) {
            return 5;
        }
        if (obj instanceof Boolean) {
            return 4;
        }
        if (obj instanceof Float) {
            return 2;
        }
        if (obj instanceof Integer) {
            return 1;
        }
        return obj instanceof Long ? 3 : 0;
    }

    private int increaseModifyID() {
        int i11 = (this.mModifyID + 1) % Integer.MAX_VALUE;
        this.mModifyID = i11;
        return i11;
    }

    private boolean initBuffer() throws IOException {
        boolean zExists = true;
        if (this.mMappedByteBuffer != null) {
            return true;
        }
        try {
            if (!this.mFile.exists()) {
                this.mFile.getParentFile().mkdirs();
                this.mFile.createNewFile();
                zExists = new File(this.mBackupFilePath).exists();
            } else if (this.mFile.length() == 0) {
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    onSharedPreferenceErrorListener.onError(this.mFile.getAbsolutePath(), 4, this.mFile.length());
                }
                zExists = false;
            }
            this.mFileChannel = new RandomAccessFile(this.mFile, "rw").getChannel();
            allocBuffer(10);
            if (!zExists) {
                initFileHeader();
            }
            return zExists;
        } catch (Exception e11) {
            e11.printStackTrace();
            OnSharedPreferenceErrorListener onSharedPreferenceErrorListener2 = this.mErrorListener;
            if (onSharedPreferenceErrorListener2 != null) {
                onSharedPreferenceErrorListener2.onError(this.mFile.getAbsolutePath() + " " + e11.getCause(), 10, -1L);
            }
            return false;
        }
    }

    private void initFileHeader() {
        if (this.mMappedByteBuffer != null) {
            byte[] bArr = new byte[10];
            byte[] bArrIntToBytes = ByteIntUtils.intToBytes(0);
            System.arraycopy(bArrIntToBytes, 0, bArr, 0, 4);
            bArr[4] = getMaskByte(bArrIntToBytes);
            byte[] bArrIntToBytes2 = ByteIntUtils.intToBytes(0);
            System.arraycopy(bArrIntToBytes2, 0, bArr, 5, 4);
            bArr[9] = getMaskByte(bArrIntToBytes2);
            this.mMappedByteBuffer.position(0);
            this.mMappedByteBuffer.put(bArr);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v9 */
    private boolean loadFromBakFile() throws IOException {
        byte[] bArr;
        RandomAccessFile randomAccessFile;
        int iBytesToInt;
        int length = 0;
        boolean bytesIntoMap = true;
        RandomAccessFile randomAccessFile2 = null;
        byte[] bArr2 = null;
        try {
            randomAccessFile = new RandomAccessFile(this.mBackupFilePath, "r");
            try {
                byte[] bArr3 = new byte[4];
                randomAccessFile.read(bArr3, 0, 4);
                iBytesToInt = ByteIntUtils.bytesToInt(bArr3);
            } catch (Throwable th2) {
                th = th2;
                bArr = bArr2;
                randomAccessFile2 = randomAccessFile;
                try {
                    th.printStackTrace();
                    safeClose(randomAccessFile2);
                    try {
                        bytesIntoMap = parseBytesIntoMap(bArr, false);
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                    if (onSharedPreferenceErrorListener != null) {
                        onSharedPreferenceErrorListener.onError(this.mBackupFilePath + "#" + th.getCause() + "#" + bytesIntoMap, 12, bArr != null ? bArr.length : 0);
                    }
                    return bytesIntoMap;
                } finally {
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bArr = null;
        }
        if (iBytesToInt <= 10) {
            safeClose(randomAccessFile);
            try {
                parseBytesIntoMap(null, false);
            } catch (Exception e12) {
                e12.printStackTrace();
            }
            return false;
        }
        if (iBytesToInt > Integer.MAX_VALUE) {
            iBytesToInt = Integer.MAX_VALUE;
        }
        if (iBytesToInt > randomAccessFile.length()) {
            iBytesToInt = (int) randomAccessFile.length();
        }
        int i11 = iBytesToInt - 10;
        bArr2 = new byte[i11];
        randomAccessFile.seek(10L);
        randomAccessFile.read(bArr2);
        safeClose(randomAccessFile);
        try {
            bytesIntoMap = parseBytesIntoMap(bArr2, false);
        } catch (Exception e13) {
            e13.printStackTrace();
        }
        OnSharedPreferenceErrorListener onSharedPreferenceErrorListener2 = this.mErrorListener;
        if (onSharedPreferenceErrorListener2 != null) {
            onSharedPreferenceErrorListener2.onError(this.mBackupFilePath + "#" + ((Object) "") + "#" + bytesIntoMap, 12, i11);
        }
        return bytesIntoMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadFromDiskLocked() throws IOException {
        if (this.mLoaded) {
            return;
        }
        load(false);
        this.mLoaded = true;
        notifyAll();
    }

    private FileLock lockFile(boolean z11) throws InterruptedException, IOException {
        FileChannel fileChannel = this.mFileChannel;
        FileLock fileLockTryLock = null;
        if (fileChannel == null) {
            return null;
        }
        if (z11) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            while (fileLockTryLock == null) {
                try {
                    fileLockTryLock = this.mFileChannel.tryLock();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
                if (fileLockTryLock == null) {
                    try {
                        Thread.sleep(100L);
                    } catch (Exception e12) {
                        e12.printStackTrace();
                    }
                }
                if (SystemClock.uptimeMillis() - jUptimeMillis > 10000) {
                    break;
                }
            }
        } else {
            try {
                return fileChannel.tryLock();
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        return fileLockTryLock;
    }

    private void mergeWhenReload() {
        synchronized (this.mMap) {
            try {
                if (this.mEditorList.size() > 0) {
                    Iterator<SharedPreferences.Editor> it = this.mEditorList.iterator();
                    while (it.hasNext()) {
                        merge(it.next(), this.mMap, true);
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    private void notifyDataChanged(String str) {
        if (this.mListeners.size() > 0) {
            for (int i11 = 0; i11 < this.mListeners.size(); i11++) {
                SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = this.mListeners.get(i11);
                if (onSharedPreferenceChangeListener != null) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this, str);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0059, code lost:
    
        r3 = r12.mErrorListener;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x005b, code lost:
    
        if (r3 == null) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x005d, code lost:
    
        r5 = r12.mFile;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x005f, code lost:
    
        if (r5 == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0061, code lost:
    
        r5 = r5.getAbsolutePath();
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0068, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0069, code lost:
    
        r3.onError(r5, 8, r13.length);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean parseBytesIntoMap(byte[] bArr, boolean z11) {
        LinkedHashMap linkedHashMap;
        synchronized (this.mMap) {
            if (z11) {
                try {
                    linkedHashMap = new LinkedHashMap(this.mMap);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                    if (onSharedPreferenceErrorListener != null) {
                        StringBuilder sb2 = new StringBuilder();
                        File file = this.mFile;
                        sb2.append(file != null ? file.getAbsolutePath() : null);
                        sb2.append("#");
                        sb2.append(e11.getCause());
                        onSharedPreferenceErrorListener.onError(sb2.toString(), 3, bArr.length);
                    }
                } finally {
                }
            } else {
                linkedHashMap = null;
            }
            if (z11 && this.mModifyID > 0) {
                this.mMap.clear();
            }
            if (bArr != null && bArr.length != 0) {
                boolean z12 = false;
                int i11 = 0;
                boolean z13 = true;
                while (true) {
                    if (i11 >= bArr.length) {
                        z12 = z13;
                        break;
                    }
                    Pair<byte[], Integer> oneString = getOneString(bArr, i11);
                    Pair<byte[], Integer> oneString2 = getOneString(bArr, ((Integer) oneString.second).intValue());
                    int iIntValue = ((Integer) oneString2.second).intValue();
                    byte b11 = bArr[iIntValue];
                    byte b12 = bArr[iIntValue + 1];
                    int i12 = iIntValue + 2;
                    if (b12 != 18 && b12 != getMaskByte(new byte[]{b11})) {
                        break;
                    }
                    if (checkTypeValid(b11)) {
                        Object objectByType = getObjectByType((byte[]) oneString2.first, b11);
                        Object obj = oneString.first;
                        if (obj != null && ((byte[]) obj).length > 0 && objectByType != null) {
                            String str = new String((byte[]) obj);
                            if (z11 || !this.mMap.containsKey(str)) {
                                this.mMap.put(str, objectByType);
                            }
                        }
                        i11 = i12;
                    } else {
                        OnSharedPreferenceErrorListener onSharedPreferenceErrorListener2 = this.mErrorListener;
                        if (onSharedPreferenceErrorListener2 != null) {
                            File file2 = this.mFile;
                            onSharedPreferenceErrorListener2.onError(file2 != null ? file2.getAbsolutePath() : null, 9, bArr.length);
                        }
                        i11 = i12;
                        z13 = false;
                    }
                }
                if (!z12 && z11) {
                    this.mMap.putAll(linkedHashMap);
                }
                return z12;
            }
            return true;
        }
    }

    private void reallocBuffer() {
        int contentLength;
        if (this.mMappedByteBuffer == null) {
            return;
        }
        synchronized (this.mSyncObj) {
            try {
                contentLength = getContentLength();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            if (contentLength > this.mMappedByteBuffer.capacity()) {
                allocBuffer(contentLength + 1024);
            }
        }
    }

    private void safeBufferPut(MappedByteBuffer mappedByteBuffer, byte[] bArr) {
        if (mappedByteBuffer == null || bArr == null || bArr.length == 0) {
            return;
        }
        if (mappedByteBuffer.position() + bArr.length >= mappedByteBuffer.capacity()) {
            mappedByteBuffer = allocBuffer(mappedByteBuffer.position() + bArr.length + 1024);
        }
        mappedByteBuffer.put(bArr);
    }

    private void safeClose(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void save(SharedPreferences.Editor editor, boolean z11, boolean z12, boolean z13) {
        if (editor == null) {
            return;
        }
        synchronized (this.mMap) {
            try {
                this.mCurTryTime = 0;
                if (merge(editor, this.mMap, false)) {
                    this.mEditorList.add(editor);
                } else if (this.mEditorList.size() == 0) {
                    return;
                }
                if (z12) {
                    saveInner(z11);
                    return;
                }
                long j11 = z13 ? 1000L : 0L;
                this.mSaveRunnable.setArg(Boolean.valueOf(z11));
                Message messageObtain = Message.obtain(this.mHandler, this.mSaveRunnable);
                messageObtain.what = mSaveMessageID;
                this.mHandler.sendMessageDelayed(messageObtain, j11);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void saveInner(final boolean z11) {
        synchronized (this.mSyncSaveObj) {
            FileLock fileLockLockFile = lockFile(false);
            if (fileLockLockFile != null) {
                try {
                    this.mIsSaving = true;
                    if (tryReloadWhenSave()) {
                        mergeWhenReload();
                        notifyDataChanged(null);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
                synchronized (this.mMap) {
                    if (this.mEditorList.size() <= 0) {
                        try {
                            fileLockLockFile.release();
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                        this.mIsSaving = false;
                        return;
                    }
                    saveToMappedBuffer(obtainTotalBytes(), z11);
                    backup();
                }
            } else {
                int i11 = this.mCurTryTime;
                this.mCurTryTime = i11 + 1;
                if (i11 < 6) {
                    this.mHandler.postDelayed(new Runnable() { // from class: com.efs.sdk.base.newsharedpreferences.SharedPreferencesNewImpl.3
                        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                        @Override // java.lang.Runnable
                        public void run() {
                            NBSRunnableInstrumentation.preRunMethod(this);
                            SharedPreferencesNewImpl.this.saveInner(z11);
                            NBSRunnableInstrumentation.sufRunMethod(this);
                        }
                    }, C23470c.f86893b);
                }
            }
        }
    }

    private void saveToMappedBuffer(byte[] bArr, boolean z11) {
        synchronized (this.mSyncObj) {
            try {
                this.mMappedByteBuffer.position(0);
                safeBufferPut(this.mMappedByteBuffer, bArr);
                if (z11) {
                    this.mMappedByteBuffer.force();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final int getModifyID() {
        OnSharedPreferenceErrorListener onSharedPreferenceErrorListener;
        if (this.mMappedByteBuffer == null) {
            return -1;
        }
        synchronized (this.mSyncObj) {
            try {
                this.mMappedByteBuffer.position(5);
                byte[] bArr = new byte[4];
                safeBufferGet(this.mMappedByteBuffer, bArr);
                int iBytesToInt = ByteIntUtils.bytesToInt(bArr);
                this.mMappedByteBuffer.position(9);
                byte b11 = this.mMappedByteBuffer.get();
                if (b11 == 18 || b11 == getMaskByte(bArr)) {
                    if (iBytesToInt >= 0) {
                        return iBytesToInt;
                    }
                }
                int i11 = this.mModifyErrorCnt + 1;
                this.mModifyErrorCnt = i11;
                if (i11 < 3 && (onSharedPreferenceErrorListener = this.mErrorListener) != null) {
                    File file = this.mFile;
                    String absolutePath = file != null ? file.getAbsolutePath() : null;
                    File file2 = this.mFile;
                    onSharedPreferenceErrorListener.onError(absolutePath, 2, file2 != null ? file2.length() : 0L);
                }
                return -1;
            } finally {
            }
        }
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        throw new RuntimeException("putStringSet is not supported!");
    }

    public final void onDestroy() {
        if (this.mIsSaving || this.mHandler.hasMessages(mSaveMessageID)) {
            saveInner(false);
        }
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.mListeners) {
                this.mListeners.add(onSharedPreferenceChangeListener);
                if (this.mFileMonitor == null) {
                    try {
                        File file = new File(this.mBackupFilePath);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                    this.mFileMonitor = new FileMonitor(this.mBackupFilePath, 2);
                }
            }
            synchronized (mFileMonitorSyncObj) {
                this.mFileMonitor.startWatching();
            }
        }
    }

    public final void setSharedPreferenceErrorListener(OnSharedPreferenceErrorListener onSharedPreferenceErrorListener) {
        this.mErrorListener = onSharedPreferenceErrorListener;
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        if (onSharedPreferenceChangeListener != null) {
            synchronized (this.mListeners) {
                try {
                    this.mListeners.remove(onSharedPreferenceChangeListener);
                    if (this.mFileMonitor != null && this.mListeners.size() <= 0) {
                        this.mFileMonitor.stopWatching();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public SharedPreferencesNewImpl(File file, OnSharedPreferenceErrorListener onSharedPreferenceErrorListener) {
        this(file, 0, onSharedPreferenceErrorListener, false);
    }

    private byte getMaskByte(byte[] bArr) {
        return getBCCCode(bArr);
    }

    private byte[] obtainTotalBytes() {
        String absolutePath;
        Pair<Integer, byte[][]> dataBytes = getDataBytes();
        int iIntValue = ((Integer) dataBytes.first).intValue() + 10 + ((byte[][]) dataBytes.second).length;
        if (iIntValue > Integer.MAX_VALUE) {
            iIntValue = Integer.MAX_VALUE;
        }
        byte[] bArr = new byte[iIntValue];
        byte[] bArrIntToBytes = ByteIntUtils.intToBytes(iIntValue);
        System.arraycopy(bArrIntToBytes, 0, bArr, 0, bArrIntToBytes.length);
        int length = bArrIntToBytes.length;
        bArr[length] = getMaskByte(bArrIntToBytes);
        int i11 = length + 1;
        byte[] bArrIntToBytes2 = ByteIntUtils.intToBytes(increaseModifyID());
        System.arraycopy(bArrIntToBytes2, 0, bArr, i11, bArrIntToBytes2.length);
        int length2 = i11 + bArrIntToBytes2.length;
        bArr[length2] = getMaskByte(bArrIntToBytes2);
        int i12 = length2 + 1;
        byte[][] bArr2 = (byte[][]) dataBytes.second;
        int length3 = bArr2.length;
        int i13 = 0;
        while (true) {
            if (i13 >= length3) {
                break;
            }
            byte[] bArr3 = bArr2[i13];
            if (bArr3 != null) {
                if (bArr3.length + i12 + 1 <= Integer.MAX_VALUE) {
                    System.arraycopy(bArr3, 0, bArr, i12, bArr3.length);
                    int length4 = i12 + bArr3.length;
                    bArr[length4] = getMaskByte(bArr3);
                    i12 = length4 + 1;
                } else {
                    StringBuilder sb2 = new StringBuilder("Write too much data in ");
                    File file = this.mFile;
                    String absolutePath2 = null;
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    Log.e(TAG, sb2.toString());
                    OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                    if (onSharedPreferenceErrorListener != null) {
                        File file2 = this.mFile;
                        if (file2 != null) {
                            absolutePath2 = file2.getAbsolutePath();
                        }
                        onSharedPreferenceErrorListener.onError(absolutePath2, 7, -1L);
                        return bArr;
                    }
                }
            }
            i13++;
        }
        return bArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void tryReload() {
        if (SystemClock.uptimeMillis() - this.mTryReloadStartTime > 60) {
            this.mTryReloadStartTime = SystemClock.uptimeMillis();
            this.mHandler.removeCallbacks(this.mTryReloadRunnable);
            this.mHandler.post(this.mTryReloadRunnable);
        }
    }

    private boolean tryReloadWhenSave() throws IOException {
        int modifyID = getModifyID();
        if (modifyID > 0 && modifyID != this.mModifyID) {
            load(true);
            return true;
        }
        return false;
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        boolean zContainsKey;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            zContainsKey = this.mMap.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        awaitLoadedLocked();
        return new EditorImpl();
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            map = new HashMap(this.mMap);
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z11) {
        String absolutePath;
        long length;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            try {
                Boolean bool = (Boolean) this.mMap.get(str);
                if (bool != null) {
                    z11 = bool.booleanValue();
                }
            } catch (ClassCastException e11) {
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    StringBuilder sb2 = new StringBuilder();
                    File file = this.mFile;
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    sb2.append("#");
                    sb2.append(str);
                    sb2.append(e11);
                    String string = sb2.toString();
                    File file2 = this.mFile;
                    if (file2 != null) {
                        length = file2.length();
                    } else {
                        length = 0;
                    }
                    onSharedPreferenceErrorListener.onError(string, 13, length);
                }
                return z11;
            }
        }
        return z11;
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f11) {
        String absolutePath;
        long length;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            try {
                Float f12 = (Float) this.mMap.get(str);
                if (f12 != null) {
                    f11 = f12.floatValue();
                }
            } catch (ClassCastException e11) {
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    StringBuilder sb2 = new StringBuilder();
                    File file = this.mFile;
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    sb2.append("#");
                    sb2.append(str);
                    sb2.append(e11);
                    String string = sb2.toString();
                    File file2 = this.mFile;
                    if (file2 != null) {
                        length = file2.length();
                    } else {
                        length = 0;
                    }
                    onSharedPreferenceErrorListener.onError(string, 13, length);
                }
                return f11;
            }
        }
        return f11;
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i11) {
        String absolutePath;
        long length;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            try {
                Integer num = (Integer) this.mMap.get(str);
                if (num != null) {
                    i11 = num.intValue();
                }
            } catch (ClassCastException e11) {
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    StringBuilder sb2 = new StringBuilder();
                    File file = this.mFile;
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    sb2.append("#");
                    sb2.append(str);
                    sb2.append(e11);
                    String string = sb2.toString();
                    File file2 = this.mFile;
                    if (file2 != null) {
                        length = file2.length();
                    } else {
                        length = 0;
                    }
                    onSharedPreferenceErrorListener.onError(string, 13, length);
                }
                return i11;
            }
        }
        return i11;
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j11) {
        String absolutePath;
        long length;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            try {
                Long l11 = (Long) this.mMap.get(str);
                if (l11 != null) {
                    j11 = l11.longValue();
                }
            } catch (ClassCastException e11) {
                OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                if (onSharedPreferenceErrorListener != null) {
                    StringBuilder sb2 = new StringBuilder();
                    File file = this.mFile;
                    if (file != null) {
                        absolutePath = file.getAbsolutePath();
                    } else {
                        absolutePath = null;
                    }
                    sb2.append(absolutePath);
                    sb2.append("#");
                    sb2.append(str);
                    sb2.append(e11);
                    String string = sb2.toString();
                    File file2 = this.mFile;
                    if (file2 != null) {
                        length = file2.length();
                    } else {
                        length = 0;
                    }
                    onSharedPreferenceErrorListener.onError(string, 13, length);
                }
                return j11;
            }
        }
        return j11;
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        String absolutePath;
        long length;
        awaitLoadedLocked();
        synchronized (this.mMap) {
            try {
                try {
                    String str3 = (String) this.mMap.get(str);
                    if (str3 != null) {
                        str2 = str3;
                    }
                } catch (ClassCastException e11) {
                    OnSharedPreferenceErrorListener onSharedPreferenceErrorListener = this.mErrorListener;
                    if (onSharedPreferenceErrorListener != null) {
                        StringBuilder sb2 = new StringBuilder();
                        File file = this.mFile;
                        if (file != null) {
                            absolutePath = file.getAbsolutePath();
                        } else {
                            absolutePath = null;
                        }
                        sb2.append(absolutePath);
                        sb2.append("#");
                        sb2.append(str);
                        sb2.append(e11);
                        String string = sb2.toString();
                        File file2 = this.mFile;
                        if (file2 != null) {
                            length = file2.length();
                        } else {
                            length = 0;
                        }
                        onSharedPreferenceErrorListener.onError(string, 13, length);
                    }
                    return str2;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return str2;
    }

    public SharedPreferencesNewImpl(File file, int i11, OnSharedPreferenceErrorListener onSharedPreferenceErrorListener) {
        this(file, i11, onSharedPreferenceErrorListener, false);
    }

    public SharedPreferencesNewImpl(File file, int i11, OnSharedPreferenceErrorListener onSharedPreferenceErrorListener, boolean z11) {
        this.mMap = new LinkedHashMap<>();
        this.mListeners = new ArrayList<>();
        this.mLoaded = true;
        this.mSyncObj = new Object();
        this.mSyncSaveObj = new Object();
        this.mEditorList = new Vector<>();
        this.mIsSaving = false;
        this.mTryReloadRunnable = new Runnable() { // from class: com.efs.sdk.base.newsharedpreferences.SharedPreferencesNewImpl.2
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                int modifyID = SharedPreferencesNewImpl.this.getModifyID();
                if (modifyID > 0 && modifyID != SharedPreferencesNewImpl.this.mModifyID) {
                    SharedPreferencesNewImpl.this.saveInner(false);
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        };
        this.mSaveRunnable = new RunnableEx() { // from class: com.efs.sdk.base.newsharedpreferences.SharedPreferencesNewImpl.4
            @Override // java.lang.Runnable
            public void run() {
                SharedPreferencesNewImpl.this.saveInner(((Boolean) getArg()).booleanValue());
            }
        };
        this.mErrorListener = onSharedPreferenceErrorListener;
        this.mHandler = new Handler(getHandlerThread().getLooper());
        this.mFile = file;
        this.mBackupFilePath = file.getAbsolutePath() + BACKUP_FILE_SUFFIX;
        if (initBuffer()) {
            startLoadFromDisk(z11);
        }
        this.mHandler.post(new Runnable() { // from class: com.efs.sdk.base.newsharedpreferences.SharedPreferencesNewImpl.1
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

            @Override // java.lang.Runnable
            public void run() throws IOException {
                NBSRunnableInstrumentation.preRunMethod(this);
                try {
                    File file2 = new File(SharedPreferencesNewImpl.this.mBackupFilePath);
                    if (!file2.exists()) {
                        file2.createNewFile();
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                } catch (Exception e11) {
                    e11.printStackTrace();
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            }
        });
    }
}
