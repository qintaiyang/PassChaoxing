package com.hyphenate.cloud;

import android.text.format.Time;
import com.alibaba.android.arouter.utils.C3734b;
import java.util.Map;
import java.util.Properties;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public abstract class CloudFileManager {
    protected static final String TAG = "CloudFileManager";
    public static CloudFileManager instance;
    protected Properties sessionContext;

    public abstract void downloadFile(String str, String str2, String str3, Map<String, String> map, CloudOperationCallback cloudOperationCallback);

    public abstract void uploadFileInBackground(String str, String str2, String str3, String str4, Map<String, String> map, CloudOperationCallback cloudOperationCallback);

    public String getRemoteFileName(String str, String str2) {
        Time time = new Time();
        time.setToNow();
        String strSubstring = str2.substring(str2.lastIndexOf(C3734b.f7400h), str2.length());
        return (str + time.toString().substring(0, 15)) + strSubstring;
    }
}
