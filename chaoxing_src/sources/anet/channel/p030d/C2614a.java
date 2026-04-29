package anet.channel.p030d;

import anet.channel.util.ALog;
import com.taobao.tlog.adapter.AdapterForTLog;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: anet.channel.d.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2614a implements ALog.ILog {
    @Override // anet.channel.util.ALog.ILog
    /* renamed from: e */
    public void mo2396e(String str, String str2) {
        AdapterForTLog.loge(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: w */
    public void mo2399w(String str, String str2) {
        AdapterForTLog.logw(str, str2);
    }

    /* renamed from: a */
    private int m2394a(char c11) {
        if (c11 == 'D') {
            return 1;
        }
        if (c11 == 'E') {
            return 4;
        }
        if (c11 == 'I') {
            return 2;
        }
        if (c11 != 'V') {
            return c11 != 'W' ? 5 : 3;
        }
        return 0;
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: e */
    public void mo2397e(String str, String str2, Throwable th2) {
        AdapterForTLog.loge(str, str2, th2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: w */
    public void mo2400w(String str, String str2, Throwable th2) {
        AdapterForTLog.logw(str, str2, th2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: d */
    public void mo2395d(String str, String str2) {
        AdapterForTLog.logd(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: i */
    public void mo2398i(String str, String str2) {
        AdapterForTLog.logi(str, str2);
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isPrintLog(int i11) {
        if (i11 < m2394a(AdapterForTLog.getLogLevel().charAt(0))) {
            return false;
        }
        return true;
    }

    @Override // anet.channel.util.ALog.ILog
    public boolean isValid() {
        return AdapterForTLog.isValid();
    }

    @Override // anet.channel.util.ALog.ILog
    public void setLogLevel(int i11) {
    }
}
