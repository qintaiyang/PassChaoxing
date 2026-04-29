package com.landicorp.robert.comm.link;

import com.landicorp.robert.comm.control.Logger;
import com.landicorp.robert.comm.decode.Decode;
import com.landicorp.robert.comm.setting.CSetting;
import com.landicorp.robert.comm.util.LogFile;
import com.landicorp.robert.comm.util.StringUtil;
import java.io.IOException;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class DecodeThread extends Thread {
    private static final String LOG_FILENAME = "I-DecodeThread.txt";
    private Decode decode;
    private CSetting setting;
    private RecordThread recordThread = null;
    private boolean bExit = false;
    private SyncQueue<byte[]> decodeQueue = new SyncQueue<>();
    private Queue<short[]> debugQueue = new LinkedList();

    public byte[] GetDataFromDecodeQueue() {
        return this.decodeQueue.decrease();
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        synchronized (this) {
            super.run();
            try {
                try {
                    init();
                    while (!this.bExit) {
                        short[] sArrGetDataFromRecordQueue = this.recordThread.GetDataFromRecordQueue();
                        if (sArrGetDataFromRecordQueue != null) {
                            Logger.shareInstance().writeLog("DecodeThread_RecordFile.pcm", StringUtil.shortArrayToByteArray(sArrGetDataFromRecordQueue));
                            if (this.decode.DecodeDataStream(sArrGetDataFromRecordQueue) > 0) {
                                while (true) {
                                    byte[] bArrGetDecodeResult = this.decode.GetDecodeResult();
                                    if (bArrGetDecodeResult == null) {
                                        break;
                                    }
                                    this.decodeQueue.increase(bArrGetDecodeResult);
                                    Logger.shareInstance().writeLog(LOG_FILENAME, "Decode complete,length:" + bArrGetDecodeResult.length);
                                    Logger.shareInstance().writeLog(LOG_FILENAME, "Decode Stream:" + StringUtil.byte2HexStr(bArrGetDecodeResult, true));
                                    writeDebugRecordFile(this.debugQueue, "SUCCESS");
                                }
                            }
                        }
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } finally {
                release();
            }
        }
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        try {
            this.bExit = false;
            if (this.recordThread == null) {
                RecordThread recordThread = new RecordThread(this.setting);
                this.recordThread = recordThread;
                recordThread.setDaemon(true);
            }
            this.recordThread.start();
            super.start();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    private void release() {
        RecordThread recordThread = this.recordThread;
        if (recordThread != null) {
            recordThread.Stop();
        }
        SyncQueue<byte[]> syncQueue = this.decodeQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
    }

    public byte[] GetDataFromDecodeQueue(Long l11) {
        return this.decodeQueue.decrease(l11.longValue());
    }

    public void Reset() {
        RecordThread recordThread = this.recordThread;
        if (recordThread != null) {
            recordThread.reset();
        }
        SyncQueue<byte[]> syncQueue = this.decodeQueue;
        if (syncQueue != null) {
            syncQueue.clear();
        }
        Decode decode = this.decode;
        if (decode != null) {
            decode.InitDecoder(this.setting);
        }
    }

    public boolean ResumeDecode() {
        RecordThread recordThread = this.recordThread;
        if (recordThread != null) {
            return recordThread.ResumeRecord();
        }
        return false;
    }

    public void Stop() {
        RecordThread recordThread = this.recordThread;
        if (recordThread != null) {
            recordThread.Stop();
        }
        this.bExit = true;
        interrupt();
    }

    public boolean SuspendDecode() {
        RecordThread recordThread = this.recordThread;
        if (recordThread == null || !recordThread.SuspendRecord()) {
            return false;
        }
        Reset();
        return true;
    }

    public DecodeThread(CSetting cSetting) {
        this.decode = null;
        this.setting = cSetting;
        this.decode = cSetting.getDecode();
    }

    private void init() {
        Reset();
    }

    public void cacheDebugRecordData(short[] sArr) {
        if ((Logger.shareInstance().getCurrentDebugLevel() & 6) != 0) {
            this.debugQueue.offer(sArr);
        } else {
            this.debugQueue.clear();
        }
    }

    public void finalize() throws Throwable {
        super.finalize();
    }

    public void writeDebugRecordFile(Queue<short[]> queue, String str) throws IOException {
        if ((Logger.shareInstance().getCurrentDebugLevel() & 6) == 0) {
            this.debugQueue.clear();
            return;
        }
        String str2 = "DecodeThread_RecordFile_" + str + "_" + System.currentTimeMillis() + ".pcm";
        while (queue.size() > 0) {
            LogFile.writeLog(str2, StringUtil.shortArrayToByteArray(queue.poll()));
        }
    }
}
