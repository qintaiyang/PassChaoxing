package com.iflytek.speech;

import android.text.TextUtils;
import com.iflytek.cloud.msc.util.log.DebugLog;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public final class SpeechComponent {
    private ArrayList<String> mEngines = new ArrayList<>();
    private String mPackageName;

    public ArrayList<String> getEngines() {
        return this.mEngines;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public SpeechComponent(String str) {
        this.mPackageName = "";
        if (str != null) {
            this.mPackageName = str;
        }
    }

    public void addEngine(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mEngines.add(str);
        }
    }

    public boolean isEngineAvaible(String str) {
        if (TextUtils.isEmpty(str) || this.mEngines.size() == 0) {
            return false;
        }
        Iterator<String> it = this.mEngines.iterator();
        while (it.hasNext()) {
            try {
            } catch (Exception e11) {
                DebugLog.LogE(e11);
            }
            if (it.next().contains(str)) {
                return true;
            }
        }
        return false;
    }
}
