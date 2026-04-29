package com.landicorp.robert.comm.adapter;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.alibaba.android.arouter.utils.C3734b;
import com.ksyun.media.streamer.kit.StreamerConstants;
import com.landicorp.robert.comm.adapter.CommAdapter;
import com.landicorp.robert.comm.control.CCommController;
import com.landicorp.robert.comm.control.CCommControllerEx;
import com.landicorp.robert.comm.control.Logger;
import com.landicorp.robert.comm.setting.AudioCommParam;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.p457uc.crashsdk.export.LogType;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.TreeMap;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class AudioCommAdapter extends CommAdapter<AudioCommParam> implements CCommController.ICommControllerListener {
    private static final String LOG_FILENAME = "W-AudioCommAdapter.txt";
    protected static final short TEST_BAUDRATE_STANDARD = 3675;
    protected static final short TEST_EXCHANGE_SIZE_MAX = 512;
    private static final int WAIT_TIMEOUT_LAUNCH = 6000;
    private static final int WAIT_TIMEOUT_MIN = 3000;
    protected Context mContext;
    protected CCommController mController;
    protected CommAdapter.ICommAdapterListener<AudioCommParam> mCommAdapterListener = null;
    protected CommAdaptThread mCommAdaptThread = null;
    protected CommAdaptListenHandler mCommAdaptListenHandler = null;
    protected HandlerThread mCommAdaptListenHandlerThread = null;
    protected Object mTestTaskLock = new Object();
    protected int mLastError = 0;
    protected AudioCommParam mCommParam = new AudioCommParam();
    protected TreeMap<Double, TestParam> mTestParamMap = new TreeMap<>();
    protected List<byte[]> mTestExchangeDataList = new ArrayList();
    protected byte[] mTestExchangeData = new byte[512];
    protected byte[] mTestExchangeDataHalf = new byte[256];
    protected byte[] mTestExchangeDataQuarter = new byte[128];
    protected List<Integer> mSampleFrequencyList = new ArrayList();
    protected List<Integer> mRecvBaudRateList = new ArrayList();
    protected List<Integer> mVoltageList = new ArrayList();
    protected List<Integer> mWaveList = new ArrayList();
    protected List<Integer> mAudioSourceList = new ArrayList();
    protected List<Float> mSendVolumeList = new ArrayList();
    protected int mCurrentTestProgress = 0;
    protected int mTotalTestProgress = 0;
    protected int mOneTestProgress = 0;
    protected boolean mInterrupted = false;
    private boolean mWaitFlag = false;
    private Object mWaitLock = new Object();
    private boolean mParamFlag = false;
    private boolean mDataFlag = false;
    private boolean mIsLaunchFlag = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    public class CommAdaptListenHandler extends Handler {
        public static final int HANDLER_WHAT_COMPLETE = 2;
        public static final int HANDLER_WHAT_INFO = 1;
        public static final int HANDLER_WHAT_PROGRESS = 0;
        public static final int HANDLER_WHAT_RELEASE = 3;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public void SendMessageForComplete(int i11, AudioCommParam audioCommParam) {
            obtainMessage(2, i11, 0, audioCommParam).sendToTarget();
        }

        public void SendMessageForProgress(int i11, int i12) {
            obtainMessage(0, i11, i12).sendToTarget();
        }

        public void SendMessageForRelease() {
            obtainMessage(3).sendToTarget();
        }

        public CommAdaptListenHandler(Looper looper) {
            super(looper);
        }

        public void SendMessageForInfo(String str, AudioCommParam audioCommParam) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(str);
            arrayList.add(audioCommParam);
            obtainMessage(1, arrayList).sendToTarget();
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            NBSRunnableInstrumentation.preRunMethod(this);
            super.handleMessage(message);
            synchronized (AudioCommAdapter.this) {
                try {
                    AudioCommAdapter audioCommAdapter = AudioCommAdapter.this;
                    CommAdapter.ICommAdapterListener<AudioCommParam> iCommAdapterListener = audioCommAdapter.mCommAdapterListener;
                    if (iCommAdapterListener != null) {
                        int i11 = message.what;
                        if (i11 != 0) {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    if (i11 == 3) {
                                        audioCommAdapter.release();
                                    }
                                } else {
                                    try {
                                        iCommAdapterListener.onComplete(message.arg1, (AudioCommParam) message.obj);
                                    } catch (Exception e11) {
                                        Logger.shareInstance().writeLog(AudioCommAdapter.LOG_FILENAME, "CommAdaptListenHandler : HANDLER_WHAT_COMPLETE Exception = " + e11.getMessage());
                                    }
                                }
                            } else {
                                try {
                                    List list = (List) message.obj;
                                    if (list != null) {
                                        AudioCommAdapter.this.mCommAdapterListener.onInformation((String) list.get(0), (AudioCommParam) list.get(1));
                                    }
                                } catch (Exception e12) {
                                    Logger.shareInstance().writeLog(AudioCommAdapter.LOG_FILENAME, "CommAdaptListenHandler : HANDLER_WHAT_INFO Exception = " + e12.getMessage());
                                }
                            }
                        } else {
                            double d11 = message.arg1 / message.arg2;
                            if (d11 > 1.0d) {
                                Logger.shareInstance().writeLog(AudioCommAdapter.LOG_FILENAME, "CommAdaptListenHandler : HANDLER_WHAT_PROGRESS rate error = " + d11);
                                d11 = 1.0d;
                            }
                            AudioCommAdapter.this.mCommAdapterListener.onProgress(d11);
                        }
                    }
                } catch (Throwable th2) {
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    throw th2;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class CommAdaptThread extends Thread {
        public CommAdaptThread() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            synchronized (AudioCommAdapter.this.mTestTaskLock) {
                try {
                    Date date = new Date();
                    int iOverallTestTask = AudioCommAdapter.this.overallTestTask();
                    long time = new Date().getTime() - date.getTime();
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Elapse time : ");
                    sb2.append((((time / 1000) / 60) / 60) % 60);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append(((time / 1000) / 60) % 60);
                    sb2.append(Constants.COLON_SEPARATOR);
                    sb2.append((time / 1000) % 60);
                    sb2.append(C3734b.f7400h);
                    sb2.append(time % 1000);
                    if (iOverallTestTask != -3) {
                        if (iOverallTestTask != -2) {
                            if (iOverallTestTask != -1) {
                                if (iOverallTestTask != 0) {
                                    Logger.shareInstance().writeLog(AudioCommAdapter.LOG_FILENAME, "CommAdaptThread : overallTestTask return unknow code : " + iOverallTestTask);
                                } else {
                                    TreeMap<Double, TestParam> treeMap = AudioCommAdapter.this.mTestParamMap;
                                    TestParam testParam = treeMap.get(treeMap.lastKey());
                                    AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForInfo(sb2.toString(), testParam.mAudioCommParam);
                                    AudioCommAdapter audioCommAdapter = AudioCommAdapter.this;
                                    CommAdaptListenHandler commAdaptListenHandler = audioCommAdapter.mCommAdaptListenHandler;
                                    int i11 = audioCommAdapter.mTotalTestProgress;
                                    commAdaptListenHandler.SendMessageForProgress(i11, i11);
                                    AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForComplete(0, testParam.mAudioCommParam);
                                }
                            } else {
                                AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForInfo(sb2.toString(), new AudioCommParam());
                                AudioCommAdapter audioCommAdapter2 = AudioCommAdapter.this;
                                CommAdaptListenHandler commAdaptListenHandler2 = audioCommAdapter2.mCommAdaptListenHandler;
                                int i12 = audioCommAdapter2.mTotalTestProgress;
                                commAdaptListenHandler2.SendMessageForProgress(i12, i12);
                                AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForComplete(-1, new AudioCommParam());
                            }
                        } else {
                            AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForInfo(sb2.toString(), new AudioCommParam());
                            AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForComplete(-2, new AudioCommParam());
                        }
                    } else {
                        AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForInfo(sb2.toString(), new AudioCommParam());
                        AudioCommAdapter audioCommAdapter3 = AudioCommAdapter.this;
                        CommAdaptListenHandler commAdaptListenHandler3 = audioCommAdapter3.mCommAdaptListenHandler;
                        int i13 = audioCommAdapter3.mTotalTestProgress;
                        commAdaptListenHandler3.SendMessageForProgress(i13, i13);
                        AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForComplete(-3, new AudioCommParam());
                    }
                    AudioCommAdapter.this.mCommAdaptListenHandler.SendMessageForRelease();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class TestParam implements Cloneable {
        public static final int TEST_FAILURE_CONTINUOUS_COUNT = 3;
        public static final double TEST_SUCCESS_RATE = 0.8999999761581421d;
        public static final int TEST_TOTAL_MAX_COUNT = 20;
        public static final int TEST_TOTAL_MIN_COUNT = 10;
        public AudioCommParam mAudioCommParam;
        public int mTestSuccessCount;
        public double mTestSuccessRate;
        public int mTestTotalCount;

        private TestParam() {
            this.mTestSuccessCount = 0;
            this.mTestTotalCount = 0;
            this.mTestSuccessRate = 0.0d;
            this.mAudioCommParam = new AudioCommParam();
        }

        public void reset() {
            this.mTestSuccessCount = 0;
            this.mTestTotalCount = 0;
            this.mTestSuccessRate = 0.0d;
        }

        /* renamed from: clone, reason: merged with bridge method [inline-methods] */
        public TestParam m170496clone() {
            try {
                TestParam testParam = (TestParam) super.clone();
                AudioCommParam audioCommParam = this.mAudioCommParam;
                if (audioCommParam != null) {
                    testParam.mAudioCommParam = audioCommParam.m170498clone();
                    return testParam;
                }
                testParam.mAudioCommParam = null;
                return testParam;
            } catch (CloneNotSupportedException e11) {
                e11.printStackTrace();
                Logger.shareInstance().writeLog(AudioCommAdapter.LOG_FILENAME, "TestParam clone throw CloneNotSupportedException : " + e11.getMessage());
                return null;
            }
        }

        public String toString() {
            String str = String.valueOf(super.toString()) + " { successCount = " + this.mTestSuccessCount + " totalCount = " + this.mTestTotalCount + " successRate = " + this.mTestSuccessRate;
            if (this.mAudioCommParam != null) {
                str = String.valueOf(str) + this.mAudioCommParam.toString();
            }
            return String.valueOf(str) + " } ";
        }

        public /* synthetic */ TestParam(AudioCommAdapter audioCommAdapter, TestParam testParam) {
            this();
        }
    }

    private void resetTryParam() {
        this.mParamFlag = false;
        this.mDataFlag = false;
        this.mLastError = 0;
    }

    public synchronized void initialize() {
        this.mInterrupted = false;
        this.mTestParamMap.clear();
        this.mCurrentTestProgress = 0;
        HandlerThread handlerThread = new HandlerThread("Robert.AudioCommAdapter.CommAdaptListenHandlerThread");
        this.mCommAdaptListenHandlerThread = handlerThread;
        handlerThread.setDaemon(true);
        this.mCommAdaptListenHandlerThread.start();
        this.mCommAdaptListenHandler = new CommAdaptListenHandler(this.mCommAdaptListenHandlerThread.getLooper());
        CommAdaptThread commAdaptThread = new CommAdaptThread();
        this.mCommAdaptThread = commAdaptThread;
        commAdaptThread.setDaemon(true);
        this.mCommAdaptThread.start();
    }

    public int overallTestTask() {
        this.mIsLaunchFlag = true;
        Iterator<Float> it = this.mSendVolumeList.iterator();
        int iTryOpen = -1;
        while (it.hasNext()) {
            float fFloatValue = it.next().floatValue();
            Iterator<Integer> it2 = this.mAudioSourceList.iterator();
            while (it2.hasNext()) {
                int iIntValue = it2.next().intValue();
                Iterator<Integer> it3 = this.mRecvBaudRateList.iterator();
                while (it3.hasNext()) {
                    int iIntValue2 = it3.next().intValue();
                    Iterator<Integer> it4 = this.mVoltageList.iterator();
                    while (it4.hasNext()) {
                        int iIntValue3 = it4.next().intValue();
                        this.mCommParam.XCP_setSendVolume(fFloatValue);
                        this.mCommParam.XCP_setAudioSource(iIntValue);
                        this.mCommParam.XCP_setRecvBaud((short) iIntValue2);
                        this.mCommParam.XCP_setVoltage((short) iIntValue3);
                        this.mCommParam.XCP_setFrameLength(TEST_EXCHANGE_SIZE_MAX);
                        iTryOpen = tryOpen(this.mCommParam);
                        this.mCommAdaptListenHandler.SendMessageForProgress(this.mCurrentTestProgress + 1, this.mTotalTestProgress);
                        if (iTryOpen == 0) {
                            iTryOpen = tryOpenDevice(this.mCommParam);
                            this.mCommAdaptListenHandler.SendMessageForProgress(this.mCurrentTestProgress + 2, this.mTotalTestProgress);
                            if (iTryOpen == 0) {
                                this.mIsLaunchFlag = false;
                                int iTryExchangeDataOverallTest = tryExchangeDataOverallTest(this.mCommParam);
                                if (iTryExchangeDataOverallTest == 0) {
                                    return 0;
                                }
                                iTryOpen = iTryExchangeDataOverallTest;
                            }
                        }
                        int i11 = this.mCurrentTestProgress + this.mOneTestProgress;
                        this.mCurrentTestProgress = i11;
                        this.mCommAdaptListenHandler.SendMessageForProgress(i11, this.mTotalTestProgress);
                        if (-2 == iTryOpen || -3 == iTryOpen) {
                            return iTryOpen;
                        }
                    }
                }
            }
        }
        return iTryOpen;
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter
    public synchronized boolean registerAdapterListener(CommAdapter.ICommAdapterListener<AudioCommParam> iCommAdapterListener) {
        CommAdaptThread commAdaptThread = this.mCommAdaptThread;
        if (commAdaptThread != null && commAdaptThread.isAlive()) {
            return false;
        }
        this.mCommAdapterListener = iCommAdapterListener;
        return true;
    }

    public synchronized void release() {
        try {
            this.mInterrupted = true;
            signalfor();
            HandlerThread handlerThread = this.mCommAdaptListenHandlerThread;
            if (handlerThread != null) {
                handlerThread.getLooper().quit();
                this.mCommAdaptListenHandlerThread = null;
            }
            if (this.mCommAdaptThread != null) {
                if (Thread.currentThread().getId() != this.mCommAdaptThread.getId() && this.mCommAdaptThread.isAlive()) {
                    try {
                        this.mCommAdaptThread.join(20000L);
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                }
                this.mCommAdaptThread = null;
            }
            TreeMap<Double, TestParam> treeMap = this.mTestParamMap;
            if (treeMap != null) {
                treeMap.clear();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter
    public synchronized boolean startAdapt() {
        if (this.mCommAdapterListener == null) {
            return false;
        }
        CommAdaptThread commAdaptThread = this.mCommAdaptThread;
        if (commAdaptThread != null && commAdaptThread.isAlive()) {
            return false;
        }
        if (this.mController == null || this.mContext == null) {
            return false;
        }
        initialize();
        return true;
    }

    @Override // com.landicorp.robert.comm.adapter.CommAdapter
    public synchronized void stopAdapt() {
        release();
    }

    public void buildTransferData(byte[] bArr) {
        if (bArr == null) {
            return;
        }
        new Random(System.currentTimeMillis()).nextBytes(bArr);
        if (bArr.length < 6) {
            return;
        }
        bArr[3] = -1;
        bArr[2] = -1;
        bArr[1] = -1;
        bArr[0] = -1;
        short length = (short) (bArr.length - 6);
        bArr[4] = (byte) ((length >> 8) & 255);
        bArr[5] = (byte) (length & 255);
    }

    public int calcElapseTime(int i11, int i12) {
        return ((((i12 + 10) * 11) + 46) * 1000) / i11;
    }

    public void initTestEnvironment() {
        buildTransferData(this.mTestExchangeData);
        buildTransferData(this.mTestExchangeDataHalf);
        buildTransferData(this.mTestExchangeDataQuarter);
        this.mTestExchangeDataList.clear();
        this.mTestExchangeDataList.add(this.mTestExchangeData);
        this.mTestExchangeDataList.add(this.mTestExchangeDataHalf);
        this.mTestExchangeDataList.add(this.mTestExchangeDataQuarter);
        this.mSampleFrequencyList.add(Integer.valueOf(StreamerConstants.DEFAULT_AUDIO_SAMPLE_RATE));
        this.mSampleFrequencyList.add(48000);
        this.mSampleFrequencyList.add(22050);
        this.mSampleFrequencyList.add(96000);
        this.mSampleFrequencyList.add(Integer.valueOf(C33144d.f127404d));
        this.mSampleFrequencyList.add(Integer.valueOf(LogType.UNEXP_KNOWN_REASON));
        this.mSampleFrequencyList.add(47250);
        this.mSampleFrequencyList.add(50400);
        this.mRecvBaudRateList.add(3675);
        this.mRecvBaudRateList.add(1837);
        this.mRecvBaudRateList.add(918);
        this.mVoltageList.add(1000);
        this.mVoltageList.add(3300);
        this.mVoltageList.add(250);
        this.mVoltageList.add(60);
        this.mVoltageList.add(15);
        this.mAudioSourceList.add(1);
        this.mAudioSourceList.add(6);
        this.mSendVolumeList.add(Float.valueOf(1.0f));
        this.mSendVolumeList.add(Float.valueOf(0.2f));
        this.mCurrentTestProgress = 0;
        this.mOneTestProgress = this.mTestExchangeDataList.size() * 22;
        this.mTotalTestProgress = (this.mRecvBaudRateList.size() * this.mVoltageList.size() * this.mAudioSourceList.size() * this.mSendVolumeList.size() * this.mOneTestProgress) + 1;
    }

    public void signalfor() {
        synchronized (this.mWaitLock) {
            this.mWaitFlag = false;
            this.mWaitLock.notify();
        }
    }

    public int tryExchangeData(byte[] bArr, int i11) {
        synchronized (this.mWaitLock) {
            try {
                if (!this.mController.isOpened()) {
                    return -7;
                }
                if (this.mInterrupted) {
                    return -3000;
                }
                resetTryParam();
                int iSendData = this.mController.SendData(bArr);
                if (iSendData != 0) {
                    return iSendData;
                }
                if (!waitfor(i11)) {
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeData waitfor timeout..." + i11);
                    return -3000;
                }
                if (this.mDataFlag) {
                    return 0;
                }
                int i12 = this.mLastError;
                if (i12 != 0) {
                    return i12;
                }
                return -3000;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public int tryExchangeDataOverallTest(AudioCommParam audioCommParam) {
        TestParam testParam = new TestParam(this, null);
        int iTryExchangeDataTest = 0;
        for (byte[] bArr : this.mTestExchangeDataList) {
            audioCommParam.XCP_setFrameLength((short) bArr.length);
            testParam.mAudioCommParam = audioCommParam.m170498clone();
            this.mCommAdaptListenHandler.SendMessageForInfo("Try test exchange data.", audioCommParam.m170498clone());
            iTryExchangeDataTest = tryExchangeDataTest(bArr, testParam);
            this.mCommAdaptListenHandler.SendMessageForProgress(this.mCurrentTestProgress + 20, this.mTotalTestProgress);
            if (iTryExchangeDataTest == -2) {
                this.mCommAdaptListenHandler.SendMessageForInfo("Test exchange data interrupted," + testParam.toString(), testParam.mAudioCommParam.m170498clone());
                return iTryExchangeDataTest;
            }
            if (iTryExchangeDataTest == -1) {
                this.mCommAdaptListenHandler.SendMessageForInfo("Test exchange data fail," + testParam.toString(), testParam.mAudioCommParam.m170498clone());
            } else {
                if (iTryExchangeDataTest == 0) {
                    this.mCommAdaptListenHandler.SendMessageForInfo("Test exchange data success," + testParam.toString(), testParam.mAudioCommParam.m170498clone());
                    return iTryExchangeDataTest;
                }
                Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataOverallTest : tryExchangeDataTest return value error : " + iTryExchangeDataTest);
            }
        }
        return iTryExchangeDataTest;
    }

    /* JADX WARN: Code restructure failed: missing block: B:44:0x0189, code lost:
    
        return -2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int tryExchangeDataTest(byte[] bArr, TestParam testParam) {
        testParam.reset();
        int iCalcExchangeTime = calcExchangeTime(testParam.mAudioCommParam, bArr.length);
        Logger.shareInstance().writeLog(LOG_FILENAME, "Calc ExchangeData Wait Timeout = " + iCalcExchangeTime);
        int i11 = 0;
        while (true) {
            int iTryExchangeData = tryExchangeData(bArr, iCalcExchangeTime);
            int i12 = i11 + 1;
            this.mCommAdaptListenHandler.SendMessageForProgress(this.mCurrentTestProgress + i12, this.mTotalTestProgress);
            if (!this.mInterrupted && iTryExchangeData != -10 && iTryExchangeData != -9) {
                if (iTryExchangeData == 0) {
                    testParam.mTestSuccessCount++;
                }
                int i13 = testParam.mTestTotalCount + 1;
                testParam.mTestTotalCount = i13;
                int i14 = testParam.mTestSuccessCount;
                double d11 = i14 / i13;
                testParam.mTestSuccessRate = d11;
                double d12 = ((20 - i13) + i14) / 20.0d;
                double d13 = i14 / 20.0d;
                if (i14 == 0 && i13 >= 3) {
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : test continue failure");
                    return -1;
                }
                if (i13 >= 10) {
                    if (d13 >= 0.8999999761581421d) {
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : test success early and new param = " + testParam.toString());
                        this.mTestParamMap.put(Double.valueOf(testParam.mTestSuccessRate), testParam.m170496clone());
                        return 0;
                    }
                    if (d12 < 0.8999999761581421d) {
                        TestParam testParam2 = this.mTestParamMap.get(Double.valueOf(d11));
                        if (testParam2 == null) {
                            this.mTestParamMap.put(Double.valueOf(testParam.mTestSuccessRate), testParam.m170496clone());
                            Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : fail but first rate param  = " + testParam.toString());
                        } else if (testParam2.mTestTotalCount < testParam.mTestTotalCount) {
                            this.mTestParamMap.put(Double.valueOf(testParam.mTestSuccessRate), testParam.m170496clone());
                            Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : fail but higher rate param = " + testParam.toString());
                        }
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : test fail and new param = " + testParam.toString());
                        return -1;
                    }
                }
                if (i13 >= 20) {
                    this.mTestParamMap.put(Double.valueOf(d11), testParam.m170496clone());
                    if (testParam.mTestSuccessRate >= 0.8999999761581421d) {
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : test max count for success and new param = " + testParam.toString());
                        return 0;
                    }
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryExchangeDataTest : test mac count for failure and new param = " + testParam.toString());
                    return -1;
                }
                i11 = i12;
            }
        }
    }

    public int tryOpen(AudioCommParam audioCommParam) {
        for (Integer num : this.mSampleFrequencyList) {
            if (this.mInterrupted) {
                return -2;
            }
            if (num.intValue() / audioCommParam.XCP_getSendBaud() >= 4) {
                audioCommParam.XCP_setPlaySampleFrequency(num.intValue());
                audioCommParam.XCP_setRecordSampleFrequency(num.intValue());
                this.mCommAdaptListenHandler.SendMessageForInfo("Try open controller.", audioCommParam.m170498clone());
                if (this.mController.Open(audioCommParam, this.mContext, this) == 0) {
                    this.mCommAdaptListenHandler.SendMessageForInfo("Open controller success.", audioCommParam.m170498clone());
                    Logger.shareInstance().writeLog(LOG_FILENAME, "try open success." + num);
                    this.mSampleFrequencyList.clear();
                    this.mSampleFrequencyList.add(num);
                    return 0;
                }
            }
        }
        this.mCommAdaptListenHandler.SendMessageForInfo("Open controller failure.", audioCommParam.m170498clone());
        return -3;
    }

    public boolean waitfor(long j11) {
        synchronized (this.mWaitLock) {
            try {
                this.mWaitFlag = true;
                long jCurrentTimeMillis = System.currentTimeMillis();
                do {
                    try {
                        this.mWaitLock.wait(j11);
                        if (System.currentTimeMillis() - jCurrentTimeMillis >= j11) {
                            this.mWaitFlag = false;
                            return false;
                        }
                    } catch (InterruptedException e11) {
                        e11.printStackTrace();
                    }
                } while (this.mWaitFlag);
                return true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public AudioCommAdapter(CCommController cCommController, Context context) {
        this.mController = null;
        this.mContext = null;
        this.mController = cCommController;
        this.mContext = context;
        if (context != null) {
            if (cCommController == null) {
                this.mController = new CCommControllerEx();
            }
            initTestEnvironment();
        } else {
            throw new IllegalArgumentException("AudioCommAdapter : constructor arguments are invalid ; context = " + context);
        }
    }

    public int calcExchangeTime(AudioCommParam audioCommParam, int i11) {
        short sXCP_getRecvBaud = audioCommParam.XCP_getRecvBaud();
        short sXCP_getSendBaud = audioCommParam.XCP_getSendBaud();
        return calcElapseTime(sXCP_getSendBaud, i11) + calcElapseTime(sXCP_getSendBaud, 8) + calcElapseTime(sXCP_getRecvBaud, i11) + calcElapseTime(sXCP_getRecvBaud, 8) + 3000;
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onCancel(byte[] bArr) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onCancel");
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onData(byte[] bArr) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onData");
        synchronized (this.mWaitLock) {
            try {
                if (this.mWaitFlag) {
                    this.mDataFlag = true;
                    signalfor();
                    Logger.shareInstance().writeLog(LOG_FILENAME, "onData len = " + bArr.length);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onDevicePlugged() {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onDevicePlugged");
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onDeviceUnplugged() {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onDeviceUnplugged");
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onError(int i11, String str) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onError");
        synchronized (this.mWaitLock) {
            this.mLastError = i11;
            signalfor();
            Logger.shareInstance().writeLog(LOG_FILENAME, "onError - code = " + i11 + " " + str);
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onMessage(byte[] bArr) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onMessage");
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onParameter(byte[] bArr) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onParameter");
        synchronized (this.mWaitLock) {
            try {
                if (this.mWaitFlag) {
                    this.mParamFlag = true;
                    signalfor();
                    Logger.shareInstance().writeLog(LOG_FILENAME, "onParameter len = " + bArr.length);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onSend(byte b11) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onSend type = " + ((int) b11));
    }

    @Override // com.landicorp.robert.comm.control.CCommController.ICommControllerListener
    public void onShutdown(byte[] bArr) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "onShutdown");
    }

    public int tryOpenDevice(AudioCommParam audioCommParam) {
        Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice");
        int iCalcExchangeTime = calcExchangeTime(audioCommParam, 64);
        if (this.mIsLaunchFlag) {
            iCalcExchangeTime += 6000;
        }
        Logger.shareInstance().writeLog(LOG_FILENAME, "Calc OpenDevice Wait Timeout = " + iCalcExchangeTime);
        synchronized (this.mWaitLock) {
            try {
                this.mCommAdaptListenHandler.SendMessageForInfo("Try open device.", audioCommParam);
                if (this.mController.isOpened()) {
                    if (this.mInterrupted) {
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice but Interrupted.");
                        return -2;
                    }
                    resetTryParam();
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice SendParameter.");
                    int iSendParameter = this.mController.SendParameter();
                    if (iSendParameter != 0) {
                        if (iSendParameter == -10) {
                            Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice SendParameter fail, because of NODEVICEDETECTED.");
                            return -2;
                        }
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice SendParameter fail...");
                        return -1;
                    }
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice wait result.");
                    if (!waitfor(iCalcExchangeTime)) {
                        Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice waitfor timeout...");
                    }
                    Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice wait result = " + this.mParamFlag);
                    if (this.mParamFlag) {
                        this.mCommAdaptListenHandler.SendMessageForInfo("Open device success.", audioCommParam.m170498clone());
                        return 0;
                    }
                    this.mCommAdaptListenHandler.SendMessageForInfo("Open device failure.", audioCommParam.m170498clone());
                    return -1;
                }
                Logger.shareInstance().writeLog(LOG_FILENAME, "tryOpenDevice is not opened...");
                return -1;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
