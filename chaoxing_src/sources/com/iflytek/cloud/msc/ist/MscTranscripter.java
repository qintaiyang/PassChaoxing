package com.iflytek.cloud.msc.ist;

import android.content.Context;
import android.os.Bundle;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.iflytek.cloud.ErrorCode;
import com.iflytek.cloud.SpeechConstant;
import com.iflytek.cloud.SpeechError;
import com.iflytek.cloud.SpeechEvent;
import com.iflytek.cloud.TranscripterListener;
import com.iflytek.cloud.TranscripterResult;
import com.iflytek.cloud.msc.ist.AudioAccessor;
import com.iflytek.cloud.msc.module.z235z;
import com.iflytek.cloud.msc.module.z895z;
import com.iflytek.cloud.msc.module.z986z;
import com.iflytek.cloud.msc.util.log.DebugLog;
import com.iflytek.cloud.record.PcmRecorder;
import j90.C35111a;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import m90.C37700a;
import z102z.C41831d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class MscTranscripter extends z895z implements PcmRecorder.PcmRecordListener {
    protected static final int MSG_CUSTOM_MIN = 32789;
    private static final int MSG_WAIT_RESULT = 32790;
    private static final int NET_PERF_MSG_DELAY = 500;
    private static final int STATUS_HASRESULT = 0;
    private static final int STATUS_LASTRESULT = 5;
    private static final int STATUS_NORESULT = 2;
    private static final int WAIT_RESULT_PERIOD = 500;
    public static int mDownflow;
    public static int mUpflow;
    private final String KEY_TOTAL_AUDIO;
    private final int SESSION_RETRY_PERIOD;
    private AudioAccessor mAccesser;
    protected int mAudioSource;
    private byte[] mBuffer;
    private SpeechError mError;
    private String mFilePath;
    protected boolean mFirstDataArrival;
    protected boolean mFirstDataWrite;
    protected boolean mFirstRecordAudio;
    private boolean mIsFirstSession;
    private boolean mIsProcRecordDataOn;
    private boolean mIsRecording;
    private boolean mIsRestarting;
    private int mLastMscOffset;
    private int mLastServerOffset;
    protected volatile TranscripterListener mListener;
    private int mMaxSessionTry;
    protected z986z mPerflog;
    protected PcmRecorder mRecorder;
    private int mResultSecondLeft;
    protected ArrayList<String> mResults;
    protected IstSession mSession;
    private String mSessionID;
    private int mSessionRetryCount;
    private int mSyncID;
    private boolean mUseBluetooth;
    protected boolean mUstopRecord;

    private synchronized void restartSession() throws SpeechError {
        try {
            if (this.mIsRestarting) {
                return;
            }
            assertSessionTimes();
            updateUploadBytes();
            updateSessionID();
            updateSyncID();
            this.mSession.sessionEnd("restart");
            this.mLastMscOffset = this.mLastServerOffset;
            this.mSession.mClientID = null;
            if (this.mSessionID != null) {
                getParam().m154849n("sid", this.mSessionID);
                getParam().m154843f(SpeechConstant.IST_AUDIO_UPLOADED, Integer.toString(this.mLastServerOffset), true);
                getParam().m154843f(SpeechConstant.IST_SYNC_ID, Integer.toString(this.mSyncID), true);
            }
            sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
            this.mIsRestarting = true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void startTranscripting(TranscripterListener transcripterListener) {
        this.mListener = transcripterListener;
        DebugLog.LogD("startTranscripting called");
        start();
    }

    public synchronized boolean stopTranscripting(boolean z11) {
        DebugLog.LogD("stopTranscript, current status is :" + getStatus() + " usercancel : " + z11);
        this.mPerflog.m113298a("app_stop");
        releaseRecord();
        this.mUstopRecord = z11;
        sendMsg(3);
        return true;
    }

    private void closeAudioFile() throws IOException {
        AudioAccessor audioAccessor = this.mAccesser;
        if (audioAccessor != null) {
            audioAccessor.close();
            this.mAccesser = null;
        }
    }

    private int getAudioData() throws SpeechError, IOException {
        AudioAccessor audioAccessor = this.mAccesser;
        if (audioAccessor != null) {
            return audioAccessor.getAudio(this.mBuffer);
        }
        return 0;
    }

    private long getDataLength() {
        if (this.mAccesser == null) {
            DebugLog.LogE("getDataLength file accesser is null.");
            return -1L;
        }
        DebugLog.LogD("getDataLength len=" + this.mAccesser.getDataLength());
        return this.mAccesser.getDataLength();
    }

    private int getMaxSessionTry() {
        return this.mMaxSessionTry;
    }

    private boolean hasMoreData() {
        DebugLog.LogE("hasMoreData >>> isRecording ? " + isRecording() + " && datalength == " + getDataLength());
        return isRecording() || getDataLength() > ((long) this.mLastMscOffset);
    }

    private boolean isRecordMode() {
        int i11 = this.mAudioSource;
        return (-1 == i11 || -2 == i11) ? false : true;
    }

    private boolean isRecording() {
        DebugLog.LogE("isRecording:" + this.mIsRecording);
        return this.mIsRecording;
    }

    private boolean isSessionOn() {
        return this.mSession.mClientID != null;
    }

    private void proc_Msg_Record_Stoped() throws InterruptedException, SpeechError, IOException {
        DebugLog.LogD("recording stop");
        releaseRecord();
        this.mPerflog.m113298a("app_lau");
        if (this.mListener != null) {
            this.mListener.onEndOfSpeech();
        }
    }

    private void releaseRecord() {
        PcmRecorder pcmRecorder = this.mRecorder;
        if (pcmRecorder != null) {
            pcmRecorder.stopRecord(getParam().m154847j("record_force_stop", false));
            this.mRecorder = null;
            this.mPerflog.m113298a("rec_close");
            try {
                AudioAccessor audioAccessor = this.mAccesser;
                if (audioAccessor != null) {
                    audioAccessor.flush();
                }
                this.mSessionRetryCount = 0;
                if (this.mUseBluetooth) {
                    stopBluetooth();
                }
            } catch (Exception e11) {
                exit(new SpeechError(e11));
                return;
            }
        }
        this.mIsRecording = false;
    }

    private void stopWriteAutio() throws SpeechError {
        this.mSession.pushEndFlag();
        sendMsg(obtainMessage(32790, null));
    }

    private void updateSessionID() {
        if (this.mSessionID == null) {
            String sessionID = getSessionID();
            this.mSessionID = sessionID;
            if (sessionID == null || this.mListener == null) {
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putString("session_id", this.mSessionID);
            this.mListener.onEvent(20001, 0, 0, bundle);
        }
    }

    private void updateSyncID() {
        int intValue = this.mSession.getIntValue(SpeechConstant.IST_SYNC_ID, this.mSyncID);
        DebugLog.LogS("updateSyncID", "syncid=" + intValue);
        if (intValue != this.mSyncID) {
            this.mSyncID = intValue;
            if (this.mListener != null) {
                this.mListener.onEvent(10009, intValue, 0, null);
            }
        }
    }

    private void updateUploadBytes() {
        int intValue = this.mSession.getIntValue(SpeechConstant.IST_AUDIO_UPLOADED, this.mLastServerOffset);
        DebugLog.LogS("updateUploadBytes", "uploadLen=" + intValue);
        if (intValue != this.mLastServerOffset) {
            this.mLastServerOffset = intValue;
            if (this.mListener != null) {
                int dataLength = -1 == getAudioSource() ? (int) getDataLength() : -1;
                boolean z11 = !isRecording() && getDataLength() == ((long) this.mLastServerOffset);
                Bundle bundle = new Bundle();
                bundle.putBoolean(SpeechEvent.KEY_EVENT_IST_UPLOAD_COMPLETE, z11);
                this.mListener.onEvent(10006, intValue, dataLength, bundle);
            }
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void cancel(boolean z11) {
        if (z11 && isRunning() && this.mListener != null) {
            this.mListener.onError(new SpeechError(ErrorCode.ERROR_INTERRUPT));
        }
        releaseRecord();
        if (getStatus() == z895z.z235z.recording) {
            this.mUstopRecord = true;
        }
        super.cancel(z11);
    }

    public String getAudioPath() {
        AudioAccessor audioAccessor = this.mAccesser;
        if (audioAccessor != null) {
            return audioAccessor.getFilePath();
        }
        return null;
    }

    public int getAudioSource() {
        return this.mAudioSource;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getClientID() {
        return this.mSession.getClientID();
    }

    public z986z getPerfLog() {
        return this.mPerflog;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public String getSessionID() {
        if (TextUtils.isEmpty(this.mSessionID)) {
            this.mSessionID = this.mSession.getSessionID();
        }
        return this.mSessionID;
    }

    public int getSyncID() {
        return this.mSyncID;
    }

    public TranscripterResult getTranscriptResult() throws SpeechError {
        try {
            if (this.mSession.getResultData() != null) {
                return new TranscripterResult(new String(this.mSession.getResultData(), "utf-8"));
            }
            return null;
        } catch (UnsupportedEncodingException e11) {
            DebugLog.LogE(e11);
            throw new SpeechError(20004);
        }
    }

    public int getUploadBytes() {
        return this.mLastServerOffset;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onEnd(SpeechError speechError) {
        DebugLog.LogD("onSessionEnd");
        releaseRecord();
        mUpflow = this.mSession.getIntValue(z895z.TAG_UPFLOW);
        mDownflow = this.mSession.getIntValue(z895z.TAG_DOWNFLOW);
        getSessionID();
        updateUploadBytes();
        updateSessionID();
        updateSyncID();
        if (this.mListener != null) {
            Bundle bundle = new Bundle();
            bundle.putString("sid", this.mSessionID);
            bundle.putInt(SpeechConstant.IST_SYNC_ID, this.mSyncID);
            bundle.putInt(SpeechConstant.IST_AUDIO_UPLOADED, this.mLastServerOffset);
            bundle.putInt("total", (int) getDataLength());
            bundle.putString(SpeechConstant.IST_AUDIO_PATH, getAudioPath());
            bundle.putSerializable("error", speechError);
            this.mListener.onEvent(10011, 0, 0, bundle);
        }
        try {
            closeAudioFile();
        } catch (Exception e11) {
            if (speechError == null) {
                speechError = new SpeechError(e11);
            }
        }
        if (this.mResults.size() <= 0 && speechError == null && getParam().m154847j(SpeechConstant.ASR_NOMATCH_ERROR, true)) {
            speechError = new SpeechError(ErrorCode.MSP_ERROR_NO_DATA);
        }
        if (speechError != null) {
            this.mPerflog.m113299a("app_ret", speechError.getErrorCode(), false);
        } else {
            this.mPerflog.m113299a("app_ret", 0L, false);
        }
        this.mPerflog.m113300a("rec_ustop", this.mUstopRecord ? "1" : "0", false);
        this.mSession.setParam("sessinfo", this.mPerflog.m113297a());
        C35111a.m139290a("SessionEndBegin", null);
        if (this.mUserCancel) {
            this.mSession.sessionEnd("user abort");
        } else if (speechError != null) {
            this.mSession.sessionEnd("error" + speechError.getErrorCode());
        } else {
            this.mSession.sessionEnd("success");
        }
        C35111a.m139290a("SessionEndEnd", null);
        super.onEnd(speechError);
        if (this.mListener != null) {
            if (this.mUserCancel) {
                DebugLog.LogD("TranscripterListener#onCancel");
                return;
            }
            DebugLog.LogD("TranscripterListener#onEnd");
            if (speechError != null) {
                this.mListener.onError(speechError);
            }
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordBuffer(byte[] bArr, int i11, int i12) {
        if (bArr == null || i12 <= 0 || bArr.length < i12 || i12 <= 0 || !isRunning()) {
            return;
        }
        if (!this.mFirstRecordAudio) {
            this.mFirstRecordAudio = true;
            this.mPerflog.m113298a("rec_start");
        }
        try {
            if (this.mAccesser == null) {
                int i13 = this.mAudioSource;
                if (-1 == i13) {
                    this.mAccesser = AudioAccessor.createBufferAccessor();
                } else if (-2 == i13) {
                    this.mAccesser = AudioAccessor.createReadOnlyAccessor(this.mFilePath);
                    getParam().m154843f("sample_rate", this.mAccesser.getAudioInfo(AudioAccessor.AudioKeys.RATE), false);
                }
            }
            this.mAccesser.putAudio(bArr, i12);
            updateCatchLeft();
            if (this.mIsProcRecordDataOn) {
                return;
            }
            this.mIsProcRecordDataOn = true;
            sendMsg(obtainMessage(2, null));
        } catch (Exception e11) {
            DebugLog.LogE(e11);
            exit(new SpeechError(e11));
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordStarted(boolean z11) {
        this.mPerflog.m113298a("rec_ready");
        this.mIsRecording = z11;
    }

    public void proc_Msg_Result(Message message) throws InterruptedException, SpeechError, UnsupportedEncodingException {
        int i11 = message.arg1;
        byte[] bArr = (byte[]) message.obj;
        if (i11 == 0) {
            if (!this.mFirstDataArrival) {
                this.mFirstDataArrival = true;
                this.mPerflog.m113298a("app_frs");
            }
            notifyResult(false, bArr);
            return;
        }
        if (i11 != 5) {
            return;
        }
        if (!this.mFirstDataArrival) {
            this.mFirstDataArrival = true;
            this.mPerflog.m113298a("app_frs");
        }
        this.mPerflog.m113298a("app_lrs");
        notifyResult(true, bArr);
    }

    public void proc_Msg_Start() throws Exception {
        DebugLog.LogD("start connecting");
        if ("cloud".equals(getParam().m154840c(SpeechConstant.ENGINE_TYPE)) && (-1 == getAudioSource() || -2 == getAudioSource())) {
            C41831d.m169171b(this.mContext);
        }
        int iM154838a = getParam().m154838a("record_read_rate", 40);
        int i11 = this.mAudioSource;
        if (-1 == i11) {
            this.mAccesser = AudioAccessor.createBufferAccessor();
        } else if (-2 == i11) {
            this.mAccesser = AudioAccessor.createReadOnlyAccessor(this.mFilePath);
            getParam().m154843f("sample_rate", this.mAccesser.getAudioInfo(AudioAccessor.AudioKeys.RATE), false);
        } else {
            this.mAccesser = AudioAccessor.createWriteReadAccessor(this.mFilePath, this.mSampleRate);
            if (this.mListener != null) {
                Bundle bundle = new Bundle();
                bundle.putString(SpeechConstant.IST_AUDIO_PATH, this.mAccesser.getFilePath());
                this.mListener.onEvent(10004, 0, 0, bundle);
            }
        }
        this.mBuffer = new byte[this.mAccesser.getBufferLength()];
        if (this.mAudioSource >= 0 && isRunning()) {
            DebugLog.LogD("start  record");
            boolean zM154847j = getParam().m154847j(SpeechConstant.BLUETOOTH, this.mUseBluetooth);
            this.mUseBluetooth = zM154847j;
            if (zM154847j) {
                startBluetooth();
            }
            this.mRecorder = new PcmRecorder(getSampleRate(), iM154838a, this.mAudioSource, getPcmDataCheckDuration());
            this.mPerflog.m113298a("rec_open");
            this.mRecorder.startRecording(this);
            if (this.mListener != null) {
                this.mListener.onBeginOfSpeech();
            }
        }
        this.mPerflog.m113298a("app_ssb");
        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
        this.mIsRecording = true;
    }

    public z235z.z895z requestResult() throws SpeechError, UnsupportedEncodingException {
        z235z.z895z status = this.mSession.getStatus();
        byte[] bytes = (z235z.z895z.noResult == status || this.mSession.getResultData() == null || this.mSession.getResultData().length <= 0) ? null : new String(this.mSession.getResultData(), "gb2312").getBytes("utf-8");
        DebugLog.LogD("result:" + bytes);
        Message messageObtainMessage = obtainMessage(4, status.ordinal(), 0, bytes);
        if (hasMessages(4)) {
            sendMsg(messageObtainMessage, z895z.EnumC42215z895z.normal, false, 0);
            return status;
        }
        sendMsg(messageObtainMessage, z895z.EnumC42215z895z.max, false, 0);
        return status;
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void start() {
        this.mPerflog.m113301a(getParam());
        super.start();
    }

    public void uploadData(byte[] bArr, int i11, boolean z11) throws SpeechError {
        if (!this.mFirstDataWrite) {
            this.mFirstDataWrite = true;
            this.mPerflog.m113298a("app_fau");
        }
        this.mSession.pushAudioData(bArr, i11);
        if (z11) {
            int audioVolume = this.mSession.getAudioVolume();
            DebugLog.LogI("QISRAudioWrite volume:" + audioVolume);
            callbackVolume(bArr, audioVolume);
        }
    }

    public MscTranscripter(Context context, C37700a c37700a, HandlerThread handlerThread) {
        super(context, handlerThread);
        this.mListener = null;
        this.mFirstRecordAudio = false;
        this.mFirstDataWrite = false;
        this.mFirstDataArrival = false;
        this.mUstopRecord = false;
        this.mAudioSource = 1;
        this.mSession = new IstSession();
        this.mRecorder = null;
        this.mResults = null;
        this.mBuffer = null;
        this.mLastMscOffset = 0;
        this.mLastServerOffset = 0;
        this.mResultSecondLeft = -1;
        this.mSessionID = null;
        this.mSyncID = 0;
        this.mFilePath = null;
        this.mAccesser = null;
        this.KEY_TOTAL_AUDIO = "total";
        this.mMaxSessionTry = 1;
        this.SESSION_RETRY_PERIOD = 500;
        this.mIsProcRecordDataOn = false;
        this.mIsRecording = false;
        this.mError = null;
        this.mIsFirstSession = true;
        this.mIsRestarting = false;
        this.mUseBluetooth = false;
        this.mPerflog = new z986z();
        this.mSessionRetryCount = 0;
        this.mResults = new ArrayList<>();
        this.mUstopRecord = false;
        setParams(c37700a);
    }

    private void assertSessionTimes() throws SpeechError {
        if ((!isRecordMode() || (isRecordMode() && !isRecording())) && getMaxSessionTry() != -1 && getMaxSessionTry() <= this.mSessionRetryCount) {
            DebugLog.LogE("proc_Msg_Session_Begin max session try:" + getMaxSessionTry());
            throw new SpeechError(this.mError);
        }
    }

    private void notifyResult(boolean z11, byte[] bArr) throws SpeechError, UnsupportedEncodingException {
        String str;
        this.mStatusBegin = SystemClock.elapsedRealtime();
        if (bArr != null && bArr.length > 0) {
            str = new String(bArr, "utf-8");
        } else if (this.mResults.size() <= 0) {
            str = null;
        } else {
            str = "";
        }
        getSessionID();
        this.mResults.add(str);
        if (this.mListener != null && isRunning()) {
            TranscripterResult transcripterResult = new TranscripterResult(str);
            C35111a.m139290a("GetNotifyResult", null);
            this.mListener.onResult(transcripterResult, z11);
        }
        DebugLog.LogD("msc result time:" + System.currentTimeMillis());
        if (z11) {
            exit(null);
        }
    }

    private void updateCatchLeft() {
        if (!isRecordMode() && this.mListener != null && this.mAccesser != null) {
            this.mListener.onEvent(10007, this.mAccesser.getCacheLeft(), 0, null);
        }
    }

    public void callbackVolume(byte[] bArr, int i11) {
        if (isRunning()) {
            this.mListener.onVolumeChanged(i11, bArr);
        }
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onError(SpeechError speechError) {
        exit(speechError);
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onMsgProcess(Message message) throws Exception {
        super.onMsgProcess(message);
        if (message.what == 0 || isRunning()) {
            int i11 = message.what;
            if (i11 != 7) {
                if (i11 != 22) {
                    if (i11 != 32790) {
                        if (i11 != 0) {
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    if (i11 != 3) {
                                        if (i11 != 4) {
                                            return;
                                        }
                                        proc_Msg_Result(message);
                                        return;
                                    }
                                    proc_Msg_Record_Stoped();
                                    return;
                                }
                                proc_Msg_Record_Data(message);
                                return;
                            }
                            proc_Msg_Session_Begin();
                            return;
                        }
                        proc_Msg_Start();
                        return;
                    }
                    proc_Msg_Wait_Result();
                    return;
                }
                requestResult();
                return;
            }
            proc_Msg_Netperf();
        }
    }

    @Override // com.iflytek.cloud.msc.module.z895z
    public void onParseParam() {
        this.mAudioSource = getParam().m154838a(SpeechConstant.AUDIO_SOURCE, 1);
        this.mMaxSessionTry = getParam().m154838a(SpeechConstant.IST_SESSION_TRY, this.mMaxSessionTry);
        int iM154838a = getParam().m154838a(SpeechConstant.IST_AUDIO_UPLOADED, 0);
        this.mLastServerOffset = iM154838a;
        this.mLastMscOffset = iM154838a;
        this.mSessionID = getParam().m154841d("sid", null);
        this.mFilePath = new String(getParam().m154841d(SpeechConstant.IST_AUDIO_PATH, x986x.z235z.f150242b));
        this.mSyncID = getParam().m154838a(SpeechConstant.IST_SYNC_ID, 0);
        super.onParseParam();
    }

    public void proc_Msg_Netperf() {
        if (isRunning()) {
            int intValue = this.mSession.getIntValue(z895z.TAG_NETPERF);
            if (this.mListener != null) {
                this.mListener.onEvent(10001, intValue, 0, null);
            }
            sendMsg(7, z895z.EnumC42215z895z.normal, false, 500);
        }
    }

    public void proc_Msg_Record_Data(Message message) throws Exception {
        try {
            int audioData = getAudioData();
            try {
                try {
                    if (isSessionOn()) {
                        byte[] bArr = this.mBuffer;
                        if (bArr != null && audioData > 0) {
                            uploadData(bArr, audioData, false);
                            this.mLastMscOffset += audioData;
                            DebugLog.LogD("LastMscOffset: " + this.mLastMscOffset);
                        }
                        updateUploadBytes();
                        updateSessionID();
                        updateSyncID();
                        updateCatchLeft();
                        sendMsg(obtainMessage(22, null), z895z.EnumC42215z895z.normal, false, 100);
                    }
                } catch (SpeechError e11) {
                    this.mError = e11;
                    if (10114 == e11.getErrorCode()) {
                        restartSession();
                        if (!hasMoreData()) {
                            if (!isSessionOn()) {
                                return;
                            }
                        }
                    } else {
                        throw e11;
                    }
                }
                if (!hasMoreData()) {
                    if (!isSessionOn()) {
                        return;
                    }
                    stopWriteAutio();
                    return;
                }
                sendMsg(obtainMessage(2, null));
            } catch (Throwable th2) {
                if (!hasMoreData()) {
                    if (isSessionOn()) {
                        stopWriteAutio();
                    }
                } else {
                    sendMsg(obtainMessage(2, null));
                }
                throw th2;
            }
        } catch (IOException e12) {
            DebugLog.LogE(e12);
            throw new SpeechError(10105, "Read file Error" + e12.getLocalizedMessage());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0044, code lost:
    
        if (isRecordMode() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        if (isRecordMode() != false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x007f, code lost:
    
        sendMsg(1, com.iflytek.cloud.msc.module.z895z.EnumC42215z895z.normal, false, 500);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0085, code lost:
    
        sendMsg(1, com.iflytek.cloud.msc.module.z895z.EnumC42215z895z.max, false, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:?, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void proc_Msg_Session_Begin() throws Exception {
        int errorCode;
        int iSessionBegin;
        if (!isSessionOn()) {
            assertSessionTimes();
            try {
                try {
                    C35111a.m139290a("SDKSessionBegin", null);
                    iSessionBegin = this.mSession.sessionBegin(this.mContext, null, this);
                    this.mSessionRetryCount++;
                } catch (SpeechError e11) {
                    e11.printStackTrace();
                    errorCode = e11.getErrorCode();
                    try {
                        this.mError = e11;
                        this.mSessionRetryCount++;
                        if (errorCode == 0 && this.mSession.mClientID != null) {
                            this.mIsRestarting = false;
                            if (this.mIsFirstSession) {
                                this.mIsFirstSession = false;
                                if (this.mListener == null) {
                                    return;
                                }
                            } else {
                                return;
                            }
                        } else if (!isRunning()) {
                            return;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        this.mSessionRetryCount++;
                        if (errorCode != 0) {
                            if (isRunning()) {
                            }
                        }
                        throw th;
                    }
                }
                if (iSessionBegin == 0 && this.mSession.mClientID != null) {
                    this.mIsRestarting = false;
                    if (this.mIsFirstSession) {
                        this.mIsFirstSession = false;
                        if (this.mListener == null) {
                            return;
                        }
                        this.mListener.onEvent(10010, 0, 0, null);
                        return;
                    }
                    return;
                }
                if (!isRunning()) {
                }
            } catch (Throwable th3) {
                th = th3;
                errorCode = 0;
                this.mSessionRetryCount++;
                if (errorCode != 0 && this.mSession.mClientID != null) {
                    this.mIsRestarting = false;
                    if (this.mIsFirstSession) {
                        this.mIsFirstSession = false;
                        if (this.mListener != null) {
                            this.mListener.onEvent(10010, 0, 0, null);
                        }
                    }
                } else if (isRunning()) {
                    if (isRecordMode()) {
                        sendMsg(1, z895z.EnumC42215z895z.normal, false, 500);
                    } else {
                        sendMsg(1, z895z.EnumC42215z895z.max, false, 0);
                    }
                }
                throw th;
            }
        }
    }

    public void proc_Msg_Wait_Result() throws Exception {
        updateUploadBytes();
        updateSessionID();
        updateSyncID();
        int intValue = this.mSession.getIntValue(x986x.z235z.f150241a, -1);
        DebugLog.LogD("onWaiting msc waitTime=" + intValue);
        if (intValue >= 0 && intValue != this.mResultSecondLeft) {
            this.mStatusBegin = System.currentTimeMillis();
            this.mResultSecondLeft = intValue;
            if (this.mListener != null) {
                this.mListener.onEvent(10008, intValue / 1000, 0, null);
            }
        }
        z235z.z895z z895zVarRequestResult = z235z.z895z.noResult;
        try {
            z895zVarRequestResult = requestResult();
        } catch (SpeechError e11) {
            if (10114 == e11.getErrorCode()) {
                restartSession();
            } else {
                throw e11;
            }
        }
        int i11 = this.mResultSecondLeft;
        if (i11 >= 0 || z235z.z895z.noResult != z895zVarRequestResult) {
            z895z.timeOutCheck(this.mStatusBegin, i11 + this.mNetTimeOut);
        }
        sendMsg(32790, z895z.EnumC42215z895z.max, false, 500);
    }

    @Override // com.iflytek.cloud.record.PcmRecorder.PcmRecordListener
    public void onRecordReleased() {
    }
}
