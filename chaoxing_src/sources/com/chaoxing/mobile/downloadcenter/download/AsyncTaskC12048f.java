package com.chaoxing.mobile.downloadcenter.download;

import android.content.Context;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.chaoxing.android.log.AbstractC6346o;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.net.MalformedURLException;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.TimeUnit;
import okhttp3.Response;
import org.apache.http.HttpHeaders;
import org.apache.http.protocol.HTTP;
import p678j9.C35093d;
import p678j9.C35095f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* renamed from: com.chaoxing.mobile.downloadcenter.download.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AsyncTaskC12048f extends AsyncTask<Void, String, Void> {
    private static final int BUFFER_SIZE = 4096;
    private static final String TAG = "DownloadOperator";
    private static final int UPDATE_DB_PER_SIZE = 10240;
    private C12049g mDlTaskMng;
    private DownloadTask mDownloadTask;
    private final b mHandler;
    public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
    private volatile boolean mPause = false;
    private volatile boolean mStop = false;
    private long lastTimeStamp = 0;
    private int speed = 0;
    private long lastTotalRxBytes = 0;
    private long currentTotalSize = 0;
    private boolean isFirst = true;
    TimerTask task = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.downloadcenter.download.f$a */
    public class a extends TimerTask {
        public a() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            AsyncTaskC12048f.this.showNetSpeed();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.downloadcenter.download.f$b */
    public class b extends Handler {
        public static final int MSG_TASK_ERROR = 3;
        public static final int MSG_TASK_FINISH = 2;
        public static final int MSG_TASK_PAUSE = 1;
        public static final int MSG_TASK_START = 0;
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public b() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            NBSRunnableInstrumentation.preRunMethod(this);
            int i11 = msg.what;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 != 2) {
                        if (i11 == 3) {
                            String str = (String) msg.obj;
                            Iterator<InterfaceC12047e> it = AsyncTaskC12048f.this.mDlTaskMng.m46444o(AsyncTaskC12048f.this.mDownloadTask).iterator();
                            while (it.hasNext()) {
                                it.next().mo738f(str);
                            }
                        }
                    } else {
                        Bundle data = msg.getData();
                        String string = data.getString("id", "-1");
                        String string2 = data.getString("filePath");
                        Iterator<InterfaceC12047e> it2 = AsyncTaskC12048f.this.mDlTaskMng.m46444o(AsyncTaskC12048f.this.mDownloadTask).iterator();
                        while (it2.hasNext()) {
                            it2.next().mo737e(string2, string);
                        }
                        AsyncTaskC12048f.this.mDlTaskMng.m46444o(AsyncTaskC12048f.this.mDownloadTask).clear();
                        AsyncTaskC12048f.this.mDlTaskMng.m46452w(AsyncTaskC12048f.this.mDownloadTask);
                    }
                } else {
                    String str2 = (String) msg.obj;
                    Iterator<InterfaceC12047e> it3 = AsyncTaskC12048f.this.mDlTaskMng.m46444o(AsyncTaskC12048f.this.mDownloadTask).iterator();
                    while (it3.hasNext()) {
                        it3.next().mo734b(str2);
                    }
                }
            } else {
                String str3 = (String) msg.obj;
                Iterator<InterfaceC12047e> it4 = AsyncTaskC12048f.this.mDlTaskMng.m46444o(AsyncTaskC12048f.this.mDownloadTask).iterator();
                while (it4.hasNext()) {
                    it4.next().mo733a(str3);
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    @Override // android.os.AsyncTask
    public /* bridge */ /* synthetic */ Void doInBackground(Void[] params) throws Throwable {
        NBSRunnableInstrumentation.preRunMethod(this);
        Void voidDoInBackground2 = doInBackground2(params);
        NBSRunnableInstrumentation.sufRunMethod(this);
        return voidDoInBackground2;
    }

    public AsyncTaskC12048f(C12049g dlTaskMng, DownloadTask downloadTask) {
        this.mDownloadTask = downloadTask;
        this.mDlTaskMng = dlTaskMng;
        C6335d.m22919d().mo22905d(TAG, "file path : " + this.mDownloadTask.getFilePath());
        C6335d.m22919d().mo22905d(TAG, "file name : " + this.mDownloadTask.getFileName());
        C6335d.m22919d().mo22905d(TAG, "download url : " + this.mDownloadTask.getUrl());
        this.mHandler = new b();
    }

    public static int check(Context context) {
        String strM46459d = C12050h.m46459d(context, "DOWNLOAD_KEY");
        String packageName = context.getPackageName();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(packageName);
        sb2.reverse();
        sb2.append(packageName);
        if (strM46459d.equals(getKey(md5(sb2.toString())))) {
            return 2;
        }
        if (strM46459d.equals("testkey")) {
            C6518a.m23606k(context, "The download manger you use is a trial version,please buy a license").m23617m(1).m23623s();
            return 1;
        }
        C6518a.m23606k(context, "The download manger key you use is invalid,please buy a license").m23617m(1).m23623s();
        return -1;
    }

    private void createFile() throws IOException {
        long jContentLength;
        try {
            Response responseExecute = C35095f.m139230l(this.mDownloadTask.getUrl()).m139266c(HttpHeaders.REFERER, this.mDownloadTask.getUrl()).m139277n().execute();
            try {
                if (!responseExecute.isSuccessful() || responseExecute.body() == null) {
                    jContentLength = -1;
                } else {
                    jContentLength = responseExecute.body().contentLength();
                    C6335d.m22919d().mo22909i(TAG, "total size[" + jContentLength + "]");
                    this.mDownloadTask.setTotalSize(jContentLength);
                }
                responseExecute.close();
                File file = new File(this.mDownloadTask.getFilePath());
                if (!file.exists()) {
                    file.mkdirs();
                }
                File file2 = new File(this.mDownloadTask.getFilePath() + File.separator + this.mDownloadTask.getFileName());
                if (!file2.exists()) {
                    file2.createNewFile();
                    this.mDownloadTask.setFinishedSize(0L);
                }
                RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
                C6335d.m22919d().mo22905d(TAG, "fileSize:" + jContentLength);
                if (jContentLength > 0) {
                    randomAccessFile.setLength(jContentLength);
                }
                randomAccessFile.close();
            } catch (Throwable th2) {
                if (responseExecute != null) {
                    try {
                        responseExecute.close();
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                    }
                }
                throw th2;
            }
        } catch (FileNotFoundException e11) {
            C6335d.m22919d().mo22908e(TAG, "createFile FileNotFoundException:", e11);
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = this.mDownloadTask.getId();
            this.mHandler.sendMessage(messageObtain);
        } catch (MalformedURLException e12) {
            C6335d.m22919d().mo22908e(TAG, "createFile MalformedURLException:", e12);
        } catch (IOException e13) {
            C6335d.m22919d().mo22908e(TAG, "createFile IOException:", e13);
            Message messageObtain2 = Message.obtain();
            messageObtain2.what = 3;
            messageObtain2.obj = this.mDownloadTask.getId();
            this.mHandler.sendMessage(messageObtain2);
        } catch (Exception unused) {
            Message messageObtain3 = Message.obtain();
            messageObtain3.what = 3;
            messageObtain3.obj = this.mDownloadTask.getId();
            this.mHandler.sendMessage(messageObtain3);
        }
    }

    public static String getKey(String aKey) {
        char[] cArr = {'1', 'W', 'Y', 'Z', 'V', '2', 'J', 'N', 'X', 'R', 'H', '3', 'O', 'I', 'G', '5', 'C', '4', 'P', '6', 'A', 'L', '7', 'U', 'F', '8', 'S', 'E', 'D', '9', 'T', 'B', '0', 'Q', 'K', 'M'};
        StringBuilder sb2 = new StringBuilder("#####-#####-#####-#####-#####");
        byte[] bytes = aKey.getBytes();
        int length = sb2.length();
        int i11 = 0;
        int i12 = 0;
        int iAbs = 0;
        while (i11 < bytes.length && i12 < length) {
            iAbs += Math.abs((int) bytes[i11]);
            while (iAbs >= 36) {
                iAbs -= 36;
            }
            while (sb2.charAt(i12) != '#' && i12 < length) {
                i12++;
            }
            sb2.setCharAt(i12, cArr[iAbs]);
            if (i11 == bytes.length - 1) {
                i11 = -1;
            }
            i11++;
            i12++;
        }
        return sb2.toString();
    }

    public static String md5(String string) {
        byte[] bArrDigest;
        try {
            bArrDigest = MessageDigest.getInstance("MD5").digest(string.getBytes("UTF-8"));
        } catch (Exception unused) {
            C6335d.m22919d().mo22907e(TAG, "NoSuchAlgorithm");
            bArrDigest = null;
        }
        StringBuilder sb2 = new StringBuilder(bArrDigest.length * 2);
        for (byte b11 : bArrDigest) {
            int i11 = b11 & 255;
            if (i11 < 16) {
                sb2.append("0");
            }
            sb2.append(Integer.toHexString(i11));
        }
        return sb2.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r21v0, types: [java.lang.Void[]] */
    /* JADX WARN: Type inference failed for: r21v10 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r21v3 */
    /* JADX WARN: Type inference failed for: r21v4 */
    /* JADX WARN: Type inference failed for: r21v5, types: [java.lang.Void] */
    /* JADX WARN: Type inference failed for: r21v6 */
    /* JADX WARN: Type inference failed for: r21v8 */
    /* JADX WARN: Type inference failed for: r21v9 */
    /* renamed from: doInBackground, reason: avoid collision after fix types in other method */
    public Void doInBackground2(Void... params) throws Throwable {
        RandomAccessFile randomAccessFile;
        Throwable th2;
        InputStream inputStreamM139172b;
        NBSRunnableInstrumentation.preRunMethod(this);
        int i11 = 1;
        InputStream inputStream = null;
        if (this.mPause) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            messageObtain.obj = this.mDownloadTask.getId();
            this.mHandler.sendMessage(messageObtain);
            this.mDownloadTask.setDownloadState(DownloadState.PAUSE);
            this.mDlTaskMng.m46455z(this.mDownloadTask);
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }
        createFile();
        this.mDownloadTask.setDownloadState(DownloadState.DOWNLOADING);
        this.mDlTaskMng.m46455z(this.mDownloadTask);
        Message messageObtain2 = Message.obtain();
        int i12 = 0;
        messageObtain2.what = 0;
        messageObtain2.obj = this.mDownloadTask.getId();
        this.mHandler.sendMessage(messageObtain2);
        long finishedSize = 0;
        try {
            try {
                C35093d.b bVarM139278o = C35095f.m139230l(this.mDownloadTask.getUrl()).m139266c(HttpHeaders.REFERER, this.mDownloadTask.getUrl()).m139266c("Range", "bytes=" + this.mDownloadTask.getFinishedSize() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + this.mDownloadTask.getTotalSize()).m139266c("Connection", HTTP.CONN_KEEP_ALIVE).m139278o();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                inputStreamM139172b = bVarM139278o.m139185B(2147483647L, timeUnit).m139189F(2147483647L, timeUnit).m139209v().m139172b();
                try {
                    randomAccessFile = new RandomAccessFile(this.mDownloadTask.getFilePath() + File.separator + this.mDownloadTask.getFileName(), "rwd");
                    try {
                        try {
                            randomAccessFile.seek(this.mDownloadTask.getFinishedSize());
                            finishedSize = this.mDownloadTask.getFinishedSize();
                            long totalSize = this.mDownloadTask.getTotalSize();
                            this.lastTotalRxBytes = finishedSize;
                            this.currentTotalSize = finishedSize;
                            this.lastTimeStamp = System.currentTimeMillis();
                            Timer timer = new Timer();
                            timer.schedule(this.task, 0L, 1000L);
                            AbstractC6346o abstractC6346oM22919d = C6335d.m22919d();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("downloadListeners size=");
                            params = 0;
                            try {
                                sb2.append(this.mDlTaskMng.m46444o(this.mDownloadTask).size());
                                abstractC6346oM22919d.mo22905d(TAG, sb2.toString());
                                C6335d.m22919d().mo22909i(TAG, "start writing data to file.");
                                byte[] bArr = new byte[4096];
                                System.currentTimeMillis();
                                while (true) {
                                    int i13 = inputStreamM139172b.read(bArr);
                                    if (i13 == -1) {
                                        this.mDownloadTask.setDownloadState(DownloadState.FINISHED);
                                        this.mDownloadTask.setFinishedSize(finishedSize);
                                        C6335d.m22919d().mo22905d(TAG, "finished " + this.mDownloadTask);
                                        this.mDlTaskMng.m46455z(this.mDownloadTask);
                                        Message messageObtain3 = Message.obtain();
                                        Bundle bundle = new Bundle();
                                        messageObtain3.what = 2;
                                        bundle.putString("filePath", this.mDownloadTask.getFilePath() + File.separator + this.mDownloadTask.getFileName());
                                        bundle.putString("id", this.mDownloadTask.getId());
                                        messageObtain3.setData(bundle);
                                        this.mHandler.sendMessage(messageObtain3);
                                        inputStreamM139172b.close();
                                        break;
                                    }
                                    if (this.mPause) {
                                        C6335d.m22919d().mo22909i(TAG, "pause download, exit download loop.");
                                        this.mDownloadTask.setDownloadState(DownloadState.PAUSE);
                                        this.mDownloadTask.setFinishedSize(finishedSize);
                                        this.mDlTaskMng.m46455z(this.mDownloadTask);
                                        Message messageObtain4 = Message.obtain();
                                        messageObtain4.what = i11;
                                        messageObtain4.obj = this.mDownloadTask.getId();
                                        this.mHandler.sendMessage(messageObtain4);
                                        timer.cancel();
                                        this.task.cancel();
                                        try {
                                            inputStreamM139172b.close();
                                            randomAccessFile.close();
                                        } catch (Exception e11) {
                                            e11.printStackTrace();
                                        }
                                        NBSRunnableInstrumentation.sufRunMethod(this);
                                        return null;
                                    }
                                    byte[] bArr2 = bArr;
                                    finishedSize += i13;
                                    try {
                                        this.currentTotalSize = finishedSize;
                                        C6335d.m22919d().mo22905d(TAG, "length=" + i13);
                                        randomAccessFile.write(bArr2, i12, i13);
                                        this.mDownloadTask.setFinishedSize(finishedSize);
                                        this.mDlTaskMng.m46455z(this.mDownloadTask);
                                        String str = finishedSize + "";
                                        String str2 = totalSize + "";
                                        StringBuilder sb3 = new StringBuilder();
                                        try {
                                            sb3.append(this.speed);
                                            sb3.append("");
                                            publishProgress(str, str2, sb3.toString(), this.mDownloadTask.getId());
                                            bArr = bArr2;
                                            finishedSize = finishedSize;
                                            i11 = 1;
                                            i12 = 0;
                                        } catch (Exception e12) {
                                            e = e12;
                                            finishedSize = finishedSize;
                                            C6335d.m22919d().mo22908e(TAG, "download exception : ", e);
                                            e.printStackTrace();
                                            this.mDownloadTask.setDownloadState(DownloadState.FAILED);
                                            this.mDownloadTask.setFinishedSize(finishedSize);
                                            Message messageObtain5 = Message.obtain();
                                            messageObtain5.what = 3;
                                            messageObtain5.obj = this.mDownloadTask.getId();
                                            this.mHandler.sendMessage(messageObtain5);
                                            this.mDlTaskMng.m46455z(this.mDownloadTask);
                                            if (inputStreamM139172b != null) {
                                                inputStreamM139172b.close();
                                            }
                                            if (randomAccessFile != null) {
                                                randomAccessFile.close();
                                            }
                                            NBSRunnableInstrumentation.sufRunMethod(this);
                                            return params;
                                        }
                                    } catch (Exception e13) {
                                        e = e13;
                                    }
                                }
                            } catch (Exception e14) {
                                e = e14;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            th2 = th;
                            inputStream = inputStreamM139172b;
                            if (inputStream != null) {
                                try {
                                    inputStream.close();
                                } catch (Exception e15) {
                                    e15.printStackTrace();
                                    NBSRunnableInstrumentation.sufRunMethod(this);
                                    throw th2;
                                }
                            }
                            if (randomAccessFile != null) {
                                randomAccessFile.close();
                            }
                            NBSRunnableInstrumentation.sufRunMethod(this);
                            throw th2;
                        }
                    } catch (Exception e16) {
                        e = e16;
                        params = 0;
                    }
                } catch (Exception e17) {
                    e = e17;
                    params = 0;
                    randomAccessFile = null;
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = null;
                }
            } catch (Exception e18) {
                e18.printStackTrace();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return params;
            }
        } catch (Exception e19) {
            e = e19;
            params = 0;
            inputStreamM139172b = null;
            randomAccessFile = null;
        } catch (Throwable th5) {
            randomAccessFile = null;
            th2 = th5;
        }
    }

    @Override // android.os.AsyncTask
    public void onProgressUpdate(String... values) throws NumberFormatException {
        super.onProgressUpdate((Object[]) values);
        long j11 = Long.parseLong(values[0]);
        long j12 = Long.parseLong(values[1]);
        long j13 = Long.parseLong(values[2]);
        String str = values[3];
        Iterator<InterfaceC12047e> it = this.mDlTaskMng.m46444o(this.mDownloadTask).iterator();
        while (it.hasNext()) {
            it.next().mo736d(j11, j12, (int) j13, str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showNetSpeed() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j11 = this.lastTimeStamp;
        if (jCurrentTimeMillis - j11 == 0) {
            return;
        }
        long j12 = this.currentTotalSize;
        this.speed = (int) ((j12 - this.lastTotalRxBytes) / (jCurrentTimeMillis - j11));
        this.lastTimeStamp = jCurrentTimeMillis;
        this.lastTotalRxBytes = j12;
    }

    public void continueDownload() {
        C6335d.m22919d().mo22909i(TAG, "continue download.");
        this.mPause = false;
        this.mStop = false;
        execute(new Void[0]);
    }

    public void pauseDownload() {
        C6335d.m22919d().mo22909i(TAG, "pause download.");
        this.mPause = true;
        this.mStop = false;
    }

    public void startDownload() {
        C6335d.m22919d().mo22909i(TAG, "start download.");
        this.mPause = false;
        this.mStop = false;
        execute(new Void[0]);
    }

    @Deprecated
    public void stopDownload() {
        C6335d.m22919d().mo22909i(TAG, "stop download.");
        this.mStop = true;
        this.mPause = false;
    }
}
