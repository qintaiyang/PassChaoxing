package com.ksy.statlibrary.log;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ksy.statlibrary.interval.IntervalClient;
import com.ksy.statlibrary.interval.IntervalResultListener;
import com.ksy.statlibrary.p325db.DBManager;
import com.ksy.statlibrary.p325db.RecordResult;
import com.ksy.statlibrary.util.AuthUtils;
import com.ksy.statlibrary.util.Constants;
import com.ksy.statlibrary.util.ContextUtil;
import com.ksy.statlibrary.util.GzipUtil;
import com.ksy.statlibrary.util.NetworkUtil;
import com.ksy.statlibrary.util.PreferenceUtil;
import com.networkbench.agent.impl.instrumentation.NBSInstrumentationHttpClient;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import l70.AbstractC37394d;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.ByteArrayEntity;
import org.apache.http.impl.client.DefaultHttpClient;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogClient {
    private static final int CONNECTION_TIMEOUT = 30000;
    private static final int LOG_CLIENT_STARTED = 1;
    private static final int LOG_CLIENT_UNINIT = 0;
    private static final int SO_TIMEOUT = 20000;
    private static final String TAG = "LogClient";
    private static Context mContext;
    private static LogClient mInstance;
    private static Object mLockObject = new Object();
    private String mExpire;
    private boolean mIsNeedloop;
    private int mSendCount;
    private Timer mTimer;
    private int LOG_ONCE_LIMIT = 100;
    private long TIMER_INTERVAL = 60000;
    private boolean mEnableLog = false;
    private ExecutorService mExec = Executors.newSingleThreadExecutor();
    private ExecutorService mExecTemp = Executors.newSingleThreadExecutor();
    private String LOG_SERVER_MONITOR_URL_FOR_TEST = null;
    private HashMap<String, LogParams> mReportParams = new HashMap<>();
    private AtomicInteger mState = new AtomicInteger(0);

    private LogClient(Context context) {
        this.mExpire = null;
        mContext = context;
        PreferenceUtil.init(context);
        this.mExpire = String.valueOf((System.currentTimeMillis() + 86400000) / 1000);
    }

    public static LogClient getInstance() {
        if (mInstance == null) {
            synchronized (mLockObject) {
                try {
                    if (mInstance == null) {
                        mInstance = new LogClient();
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    public void put(String str, String str2) throws Exception {
        put(str, str2, false);
    }

    public static byte[] StringToBt(String str) {
        return StringToByte(str, "UTF-8");
    }

    private static byte[] StringToByte(String str, String str2) {
        if (str != null) {
            try {
                if (!str.trim().equals("")) {
                    return str.getBytes(str2);
                }
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                return null;
            }
        }
        return new byte[0];
    }

    private String convertStreamToString(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
        StringBuilder sb2 = new StringBuilder();
        while (true) {
            try {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        sb2.append(line + AbstractC37394d.f137973M);
                    }
                } catch (IOException e11) {
                    e11.printStackTrace();
                }
                try {
                    break;
                } catch (IOException e12) {
                }
            } finally {
                try {
                    inputStream.close();
                } catch (IOException e122) {
                    e122.printStackTrace();
                }
            }
        }
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRecord(int i11, String str) {
        StringBuffer stringBuffer;
        int i12 = this.LOG_ONCE_LIMIT;
        boolean z11 = i11 >= i12;
        this.mIsNeedloop = z11;
        if (!z11) {
            i12 = i11;
        }
        this.mSendCount = i12;
        RecordResult recordResult = new RecordResult();
        DBManager.getInstance(mContext).getRecords(this.mSendCount, recordResult, str);
        if (!setHeaderJson(recordResult, recordResult.getUniqname()) || (stringBuffer = recordResult.idBuffer) == null || TextUtils.isEmpty(stringBuffer.toString())) {
            return;
        }
        sendRecordJson(recordResult, this.mSendCount, i11, this.mIsNeedloop, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendRecordJson(RecordResult recordResult, int i11, int i12, boolean z11, boolean z12) {
        if (recordResult == null) {
            return;
        }
        String recordValue = recordResult.getRecordValue();
        if (recordValue == null || TextUtils.isEmpty(recordResult.getUniqname())) {
            if (this.mEnableLog) {
                Log.e(Constants.LOG_TAG, "sendRecordJson() invalid data,drop record ");
                return;
            }
            return;
        }
        if (this.mEnableLog) {
            Log.d(Constants.LOG_TAG, "before jsonString =" + recordValue);
        }
        try {
            byte[] byteArray = GzipUtil.compress(recordValue).toByteArray();
            ByteArrayEntity byteArrayEntity = new ByteArrayEntity(byteArray);
            DefaultHttpClient defaultHttpClientInitDefaultHttpClient = NBSInstrumentationHttpClient.initDefaultHttpClient();
            defaultHttpClientInitDefaultHttpClient.getParams().setParameter("http.connection.timeout", 30000);
            defaultHttpClientInitDefaultHttpClient.getParams().setParameter("http.socket.timeout", 20000);
            LogParams logParams = getLogParams(recordResult.getUniqname());
            if (logParams != null) {
                HttpPost httpPost = new HttpPost((!TextUtils.isEmpty(this.LOG_SERVER_MONITOR_URL_FOR_TEST) ? this.LOG_SERVER_MONITOR_URL_FOR_TEST : Constants.LOG_SERVER_MONITOR_URL) + AuthUtils.getAuthUrlSuffix(logParams.accesskey, logParams.secretkey, this.mExpire, byteArray, recordResult.getUniqname()));
                httpPost.addHeader("accept-encoding", "deflate");
                httpPost.addHeader("content-encoding", "gzip");
                try {
                    httpPost.setEntity(byteArrayEntity);
                    try {
                        HttpResponse httpResponseExecute = NBSInstrumentationHttpClient.execute(defaultHttpClientInitDefaultHttpClient, httpPost);
                        Log.d(Constants.LOG_TAG, "result = " + convertStreamToString(httpResponseExecute.getEntity().getContent()));
                        if (httpResponseExecute.getStatusLine().getStatusCode() != 200) {
                            if (this.mEnableLog) {
                                Log.e(Constants.LOG_TAG, "response.getStatusLine().getStatusCode()=" + httpResponseExecute.getStatusLine().getStatusCode());
                                return;
                            }
                            return;
                        }
                        if (z12) {
                            if (this.mEnableLog) {
                                Log.d(Constants.LOG_TAG, "send once successfully ,thread will be destroy~");
                                return;
                            }
                            return;
                        }
                        DBManager.getInstance(mContext).deleteLogs(recordResult.idBuffer.toString());
                        recordResult.release();
                        if (!z11) {
                            sendRecord(i12, recordResult.getUniqname());
                            return;
                        }
                        int i13 = i12 - i11;
                        if (i13 > 0) {
                            sendRecord(i13, recordResult.getUniqname());
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                } catch (Exception e12) {
                    e12.printStackTrace();
                }
            }
        } catch (Exception e13) {
            e13.printStackTrace();
            if (this.mEnableLog) {
                Log.e(Constants.LOG_TAG, "gzip is failed, send log exception e" + e13);
            }
        }
    }

    public static void unInstance() {
        LogClient logClient = mInstance;
        if (logClient != null) {
            logClient.release();
            mInstance = null;
        }
    }

    public void addReportParam(LogParams logParams) {
        this.mReportParams.put(logParams.uniquename, logParams);
    }

    public String getBuildVersion() {
        return Constants.BUILD_VERSION;
    }

    public int getBuildVersionNumber() {
        return 200;
    }

    public int getLocalIntervalTime() {
        Context context = mContext;
        if (context == null) {
            return 9999;
        }
        PreferenceUtil.init(context);
        return PreferenceUtil.getIntervalTime();
    }

    public int getState() {
        return this.mState.get();
    }

    public boolean isEnableLog() {
        return this.mEnableLog;
    }

    public void put(final String str, final String str2, boolean z11) throws Exception {
        if (mContext == null) {
            return;
        }
        if (!jsonCheck(str, str2)) {
            throw new Exception("put() new log format is not correct, sdk will ignore it");
        }
        if (z11) {
            this.mExec.submit(new Runnable() { // from class: com.ksy.statlibrary.log.LogClient.2
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    RecordResult recordResult = new RecordResult();
                    recordResult.putJson(str);
                    recordResult.setUniqname(str2);
                    if (LogClient.this.setHeaderJson(recordResult, str2)) {
                        LogClient.this.sendRecordJson(recordResult, 0, 0, false, true);
                        if (LogClient.this.mEnableLog) {
                            Log.e(Constants.LOG_TAG, "put" + recordResult.getRecordValue() + " uniqname=" + str2);
                        }
                    }
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        } else {
            this.mExecTemp.submit(new Runnable() { // from class: com.ksy.statlibrary.log.LogClient.3
                public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

                @Override // java.lang.Runnable
                public void run() {
                    NBSRunnableInstrumentation.preRunMethod(this);
                    DBManager.getInstance(LogClient.mContext).insertLog(str, str2);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                }
            });
        }
    }

    public void release() {
        Timer timer;
        if (this.mState.get() == 1 && (timer = this.mTimer) != null) {
            timer.cancel();
            this.mState.set(0);
        }
        DBManager.unInstance();
        IntervalClient.unInstance();
    }

    public void sendIntervalRequest(IntervalResultListener intervalResultListener, String str) {
        if (intervalResultListener == null) {
            Log.e(Constants.LOG_TAG, "Get log interval result listener is null");
            return;
        }
        if (!NetworkUtil.isNetworkAvailable(mContext)) {
            Log.e(Constants.LOG_TAG, "Get log interval dismissed, please check your network");
            return;
        }
        PreferenceUtil.init(mContext);
        if (!PreferenceUtil.isAfterTwoWeek(System.currentTimeMillis())) {
            intervalResultListener.onGetIntervalSuccess(-1000, PreferenceUtil.getIntervalTime());
            return;
        }
        LogParams logParams = getLogParams(str);
        if (logParams == null) {
            intervalResultListener.onGetIntervalSuccess(-100, PreferenceUtil.getIntervalTime());
        } else {
            IntervalClient.getInstance(mContext).sendIntervalRequest(AuthUtils.getAuthUrlIntervalSuffix(logParams.accesskey, logParams.secretkey, this.mExpire, str), intervalResultListener);
        }
    }

    public void setEnableLog(boolean z11) {
        this.mEnableLog = z11;
    }

    public LogClient setLOG_ONCE_LIMIT(int i11) {
        this.LOG_ONCE_LIMIT = i11;
        return this;
    }

    public LogClient setTIMER_INTERVAL(long j11) {
        this.TIMER_INTERVAL = j11;
        return this;
    }

    public void setTestServerMonitorURL(String str) {
        this.LOG_SERVER_MONITOR_URL_FOR_TEST = str;
    }

    public void start() {
        if (this.mState.get() == 1) {
            return;
        }
        this.mState.set(1);
        Timer timer = new Timer();
        this.mTimer = timer;
        TimerTask timerTask = new TimerTask() { // from class: com.ksy.statlibrary.log.LogClient.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                if (LogClient.mContext != null) {
                    for (String str : new CopyOnWriteArrayList(LogClient.this.mReportParams.keySet())) {
                        int iQueryCount = DBManager.getInstance(LogClient.mContext).queryCount(str);
                        if (LogClient.this.mEnableLog) {
                            Log.d(Constants.LOG_TAG, str + " send schedule,log count = " + iQueryCount);
                        }
                        if (NetworkUtil.isNetworkAvailable(LogClient.mContext)) {
                            if (NetworkUtil.getNetWorkType(LogClient.mContext) == 1) {
                                if (iQueryCount > 0) {
                                    LogClient.this.sendRecord(iQueryCount, str);
                                } else if (LogClient.this.mEnableLog) {
                                    Log.d(Constants.LOG_TAG, "no record");
                                }
                            } else if (LogClient.this.mEnableLog) {
                                Log.e(Constants.LOG_TAG, "network valiable,type not wifi");
                            }
                        } else {
                            if (LogClient.this.mEnableLog) {
                                Log.e(Constants.LOG_TAG, "network unvaliable");
                            }
                            LogClient.this.stop();
                        }
                    }
                }
            }
        };
        long j11 = this.TIMER_INTERVAL;
        timer.schedule(timerTask, j11, j11);
    }

    public void stop() {
        if (this.mState.get() == 0) {
            return;
        }
        Timer timer = this.mTimer;
        if (timer != null) {
            timer.cancel();
        }
        this.mState.set(0);
    }

    private LogParams getLogParams(String str) {
        if (TextUtils.isEmpty(str)) {
            Log.w(TAG, "your uniquename is null");
            return null;
        }
        for (String str2 : new CopyOnWriteArrayList(this.mReportParams.keySet())) {
            if (!TextUtils.isEmpty(str2) && str2.equals(str)) {
                return this.mReportParams.get(str2);
            }
        }
        Log.w(TAG, "do not have your uniquename:" + str);
        return null;
    }

    private boolean jsonCheck(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            new JSONObject(str);
            return true;
        } catch (JSONException e11) {
            if (this.mEnableLog) {
                Log.e(Constants.LOG_TAG, "jsonCheck  e ==" + e11);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean setHeaderJson(RecordResult recordResult, String str) {
        JSONObject jSONObject;
        LogParams logParams = getLogParams(str);
        if (str != null && logParams != null && (jSONObject = logParams.header) != null) {
            recordResult.putHeader(jSONObject);
            return true;
        }
        if (this.mEnableLog) {
            Log.e(Constants.LOG_TAG, "setHeaderJson().. uniqname==null drop..");
            return false;
        }
        return false;
    }

    public static LogClient getInstance(Context context) {
        if (mInstance == null) {
            synchronized (mLockObject) {
                try {
                    if (mInstance == null) {
                        mInstance = new LogClient(context);
                    }
                } finally {
                }
            }
        }
        return mInstance;
    }

    private LogClient() {
        this.mExpire = null;
        Context context = ContextUtil.getContext();
        mContext = context;
        PreferenceUtil.init(context);
        this.mExpire = String.valueOf((System.currentTimeMillis() + 86400000) / 1000);
    }
}
