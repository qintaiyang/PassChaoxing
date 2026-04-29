package com.umeng.analytics.filter;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.C30836f;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.utils.FileLockCallback;
import com.umeng.commonsdk.utils.FileLockUtil;
import com.umeng.commonsdk.utils.UMUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class EventList extends C30728c implements FileLockCallback {
    private static final int DELETE_LIST_DATA = 2;
    private static final int LOAD_LIST_DATA = 1;
    private static final int SAVE_LIST_DATA = 0;
    private Context mAppContext;
    protected String mEventList;
    protected String mEventListKey;
    protected String mEventListName;
    protected String mEventListVersionKey;
    private FileLockUtil mFileLock = new FileLockUtil();

    public boolean enabled() {
        synchronized (this) {
            try {
                return this.mEventList != null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean matchHit(String str) {
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str) {
        return false;
    }

    private void deleteDataFile(File file) {
        if (this.mAppContext != null) {
            synchronized (this.mFileLock) {
                try {
                    if (file.exists()) {
                        file.delete();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    private void saveEventListToFile(Context context, File file) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(this.mEventList.getBytes());
            fileOutputStream.close();
        } catch (Throwable th2) {
            UMCrashManager.reportCrash(context, th2);
        }
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(String str, Object obj) {
        return false;
    }

    @Override // com.umeng.analytics.filter.C30728c, com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback
    public void onImprintValueChanged(String str, String str2) {
        if (C30836f.f118368at.equals(str) && str2 == null) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> disable black list for ekv.");
            this.mFileLock.doFileOperateion(new File(this.mAppContext.getFilesDir(), this.mEventListName), this, 2);
        }
        if (C30836f.f118369au.equals(str) && str2 == null) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> disable white list for ekv.");
            this.mFileLock.doFileOperateion(new File(this.mAppContext.getFilesDir(), this.mEventListName), this, 2);
        }
    }

    public void register(Context context) {
        if (this.mAppContext == null) {
            this.mAppContext = context.getApplicationContext();
        }
        File file = new File(this.mAppContext.getFilesDir(), this.mEventListName);
        if (!TextUtils.isEmpty(UMEnvelopeBuild.imprintProperty(this.mAppContext, this.mEventListVersionKey, ""))) {
            if (file.exists()) {
                this.mFileLock.doFileOperateion(file, this, 1);
            } else {
                setMD5ClearFlag(true);
            }
        }
        if (UMUtils.isMainProgress(this.mAppContext)) {
            ImprintHandler.getImprintService(this.mAppContext).registPreProcessCallback(this.mEventListKey, this);
            ImprintHandler.getImprintService(this.mAppContext).registImprintCallback(this.mEventListVersionKey, this);
        }
    }

    public String toString() {
        if (TextUtils.isEmpty(this.mEventListName) || TextUtils.isEmpty(this.mEventListKey)) {
            return "Uninitialized EventList.";
        }
        StringBuilder sb2 = new StringBuilder("[");
        sb2.append("EventListName:" + this.mEventListName + ",");
        sb2.append("listKey:" + this.mEventListKey + ",");
        if (TextUtils.isEmpty(this.mEventList)) {
            sb2.append("listKeyValue:empty,");
        } else {
            sb2.append("listKeyValue:" + this.mEventList + "]");
        }
        if (TextUtils.isEmpty(this.mEventListVersionKey)) {
            sb2.append("listKeyVer:empty]");
        } else {
            sb2.append("listKeyVer:" + this.mEventListVersionKey + "]");
        }
        return sb2.toString();
    }

    public EventList(String str, String str2) {
        this.mEventListName = str;
        this.mEventListKey = str;
        this.mEventListVersionKey = str2;
    }

    private boolean loadEventListFromFile(Context context, File file) {
        Throwable th2;
        BufferedReader bufferedReader;
        if (file.exists() && TextUtils.isEmpty(this.mEventList)) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    StringBuilder sb2 = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb2.append(line);
                    }
                    String string = sb2.toString();
                    if (!TextUtils.isEmpty(string)) {
                        String md5 = HelperUtils.getMD5(string);
                        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, this.mEventListVersionKey, "");
                        this.mEventList = string;
                        eventListChange();
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> loadEventListFromFile: mEventList = " + this.mEventList);
                        if (UMUtils.isMainProgress(context)) {
                            if (md5.equalsIgnoreCase(strImprintProperty)) {
                                this.mEventList = string;
                                setMD5ClearFlag(false);
                                try {
                                    bufferedReader.close();
                                    return true;
                                } catch (Throwable th3) {
                                    UMCrashManager.reportCrash(context, th3);
                                    return true;
                                }
                            }
                            setMD5ClearFlag(true);
                            try {
                                bufferedReader.close();
                                return false;
                            } catch (Throwable th4) {
                                UMCrashManager.reportCrash(context, th4);
                                return false;
                            }
                        }
                        if (md5.equalsIgnoreCase(strImprintProperty)) {
                            this.mEventList = string;
                            eventListChange();
                            bufferedReader.close();
                            return true;
                        }
                        bufferedReader.close();
                        return false;
                    }
                } catch (Throwable th5) {
                    th2 = th5;
                    try {
                        UMCrashManager.reportCrash(context, th2);
                        return false;
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Throwable th6) {
                                UMCrashManager.reportCrash(context, th6);
                            }
                        }
                    }
                }
            } catch (Throwable th7) {
                th2 = th7;
                bufferedReader = null;
            }
        }
        return false;
    }

    @Override // com.umeng.commonsdk.utils.FileLockCallback
    public boolean onFileLock(File file, int i11) {
        if (i11 == 0) {
            synchronized (this) {
                saveEventListToFile(this.mAppContext, file);
            }
        } else if (i11 == 1) {
            synchronized (this) {
                try {
                    if (loadEventListFromFile(this.mAppContext, file)) {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> find event list data file, load it.");
                    } else {
                        UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> can't find event list file.");
                    }
                } finally {
                }
            }
        } else if (i11 == 2) {
            synchronized (this) {
                this.mEventList = null;
                deleteDataFile(file);
            }
        }
        return true;
    }

    @Override // com.umeng.analytics.filter.C30728c, com.umeng.commonsdk.statistics.internal.UMImprintPreProcessCallback
    public boolean onPreProcessImprintKey(String str, String str2) throws IOException {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> onPreProcessImprintKey: key = " + str + "; len of value=" + str2.length());
            StringBuilder sb2 = new StringBuilder();
            sb2.append("--->>> onPreProcessImprintKey: value = ");
            sb2.append(str2);
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, sb2.toString());
            this.mEventList = str2;
            eventListChange();
            File file = new File(this.mAppContext.getFilesDir(), this.mEventListName);
            if (!file.exists()) {
                try {
                    try {
                        file.createNewFile();
                    } catch (IOException e11) {
                        UMCrashManager.reportCrash(this.mAppContext, e11);
                    }
                } catch (IOException unused) {
                    file.createNewFile();
                }
            }
            this.mFileLock.doFileOperateion(file, this, 0);
            setMD5ClearFlag(false);
            return true;
        }
        return true;
    }

    public void eventListChange() {
    }

    public void setMD5ClearFlag(boolean z11) {
    }
}
