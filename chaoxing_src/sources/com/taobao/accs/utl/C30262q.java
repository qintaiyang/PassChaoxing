package com.taobao.accs.utl;

import android.content.SharedPreferences;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.taobao.accs.utl.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30262q {
    public static final int MAX_FAIL_TIMES = 3;

    /* renamed from: a */
    public static void m122551a() {
        try {
            int iM122553c = m122553c();
            if (iM122553c > 0) {
                SharedPreferences.Editor editorEdit = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0).edit();
                editorEdit.clear();
                editorEdit.apply();
                ALog.m122468i("LoadSoFailUtil", "loadSoSuccess", "fail times", Integer.valueOf(iM122553c));
            }
        } catch (Throwable th2) {
            ALog.m122466e("LoadSoFailUtil", "loadSoSuccess", th2, new Object[0]);
        }
    }

    /* renamed from: b */
    public static void m122552b() {
        try {
            SharedPreferences sharedPreferences = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0);
            int i11 = sharedPreferences.getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0) + 1;
            if (i11 > 0) {
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putInt(Constants.SP_KEY_LOAD_SO_TIMES, i11);
                editorEdit.apply();
            }
            ALog.m122467e("LoadSoFailUtil", "loadSoFail", Constants.KEY_TIMES, Integer.valueOf(i11));
        } catch (Throwable th2) {
            ALog.m122466e("LoadSoFailUtil", "loadSoFail", th2, new Object[0]);
        }
    }

    /* renamed from: c */
    public static int m122553c() {
        int i11;
        try {
            i11 = GlobalClientInfo.getContext().getSharedPreferences(Constants.SP_LOAD_SO_FILE_NAME, 0).getInt(Constants.SP_KEY_LOAD_SO_TIMES, 0);
            try {
                ALog.m122468i("LoadSoFailUtil", "getSoFailTimes", Constants.KEY_TIMES, Integer.valueOf(i11));
                return i11;
            } catch (Throwable th2) {
                th = th2;
                ALog.m122466e("LoadSoFailUtil", "getSoFailTimes", th, new Object[0]);
                return i11;
            }
        } catch (Throwable th3) {
            th = th3;
            i11 = 0;
        }
    }
}
