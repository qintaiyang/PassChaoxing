package com.landicorp.liu.comm.api;

import android.content.Context;
import android.os.Environment;
import android.os.Process;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class LogcatHelper {
    private static final String LOG_FILE_DIR = "LandiSdkBluetoothLog";
    private static final String TAG = "LogcatHelper";
    private static LogcatHelper instance;
    private static String pathLogcat;
    private LogDumper mLogDumper = null;
    private int mPId;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class LogDumper extends Thread {
        String cmds;
        private Process logcatProc;
        private String mPID;
        private BufferedReader mReader = null;
        private boolean mRunning = true;
        private FileOutputStream out;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws IOException {
            FileOutputStream fileOutputStream;
            String line;
            try {
                try {
                    this.logcatProc = Runtime.getRuntime().exec(this.cmds);
                    this.mReader = new BufferedReader(new InputStreamReader(this.logcatProc.getInputStream()), 1024);
                    while (this.mRunning && (line = this.mReader.readLine()) != null && this.mRunning) {
                        if (line.length() != 0 && this.out != null && line.contains(this.mPID)) {
                            this.out.write((String.valueOf(DateUtil.getDateEN()) + "  " + line + "\n").getBytes());
                        }
                    }
                    Process process = this.logcatProc;
                    if (process != null) {
                        process.destroy();
                        this.logcatProc = null;
                    }
                    BufferedReader bufferedReader = this.mReader;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            this.mReader = null;
                        } catch (IOException e11) {
                            e11.printStackTrace();
                        }
                    }
                    fileOutputStream = this.out;
                    if (fileOutputStream == null) {
                        return;
                    }
                } catch (Throwable th2) {
                    Process process2 = this.logcatProc;
                    if (process2 != null) {
                        process2.destroy();
                        this.logcatProc = null;
                    }
                    BufferedReader bufferedReader2 = this.mReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                            this.mReader = null;
                        } catch (IOException e12) {
                            e12.printStackTrace();
                        }
                    }
                    FileOutputStream fileOutputStream2 = this.out;
                    if (fileOutputStream2 == null) {
                        throw th2;
                    }
                    try {
                        fileOutputStream2.close();
                    } catch (IOException e13) {
                        e13.printStackTrace();
                    }
                    this.out = null;
                    throw th2;
                }
            } catch (IOException e14) {
                e14.printStackTrace();
                Process process3 = this.logcatProc;
                if (process3 != null) {
                    process3.destroy();
                    this.logcatProc = null;
                }
                BufferedReader bufferedReader3 = this.mReader;
                if (bufferedReader3 != null) {
                    try {
                        bufferedReader3.close();
                        this.mReader = null;
                    } catch (IOException e15) {
                        e15.printStackTrace();
                    }
                }
                fileOutputStream = this.out;
                if (fileOutputStream == null) {
                    return;
                }
            }
            try {
                fileOutputStream.close();
            } catch (IOException e16) {
                e16.printStackTrace();
            }
            this.out = null;
        }

        public void stopLogs() {
            this.mRunning = false;
        }

        public LogDumper(String str, String str2) {
            this.cmds = null;
            this.out = null;
            this.mPID = str;
            try {
                this.out = new FileOutputStream(new File(str2, "logcat-" + DateUtil.getFileName() + ".log"));
            } catch (FileNotFoundException e11) {
                e11.printStackTrace();
            }
            this.cmds = "logcat *:* | grep \"(" + this.mPID + ")\"";
        }
    }

    public static LogcatHelper getInstance(Context context) {
        if (instance == null) {
            Log.d(TAG, "INSTANCE == null");
            instance = new LogcatHelper(context);
        }
        Log.d(TAG, "INSTANCE != null");
        return instance;
    }

    public void init(Context context) {
        Log.d(TAG, "init");
        if (Environment.getExternalStorageState().equals("mounted")) {
            Log.d(TAG, "has ExternalStorage");
            pathLogcat = String.valueOf(Environment.getExternalStorageDirectory().getAbsolutePath()) + File.separator + LOG_FILE_DIR;
        } else {
            Log.d(TAG, "not ExternalStorage");
            pathLogcat = String.valueOf(context.getFilesDir().getAbsolutePath()) + File.separator + LOG_FILE_DIR;
        }
        File file = new File(pathLogcat);
        if (file.exists()) {
            return;
        }
        Log.d(TAG, "creat file");
        file.mkdirs();
    }

    public void start() {
        if (this.mLogDumper == null) {
            Log.d(TAG, "mLogDumper == null");
            this.mLogDumper = new LogDumper(String.valueOf(this.mPId), pathLogcat);
        }
        this.mLogDumper.start();
    }

    public void stop() {
        LogDumper logDumper = this.mLogDumper;
        if (logDumper != null) {
            logDumper.stopLogs();
            this.mLogDumper = null;
        }
    }

    private LogcatHelper(Context context) {
        init(context);
        this.mPId = Process.myPid();
    }
}
