package com.umeng.message.proguard;

import android.util.Log;
import anet.channel.util.ALog;
import com.taobao.accs.utl.ALog;
import io.noties.markwon.html.jsoup.parser.C34293a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.message.proguard.x9 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31295x9 implements ALog.ILog, ALog.ILog {

    /* renamed from: d */
    public static final C31295x9 f120368d = new C31295x9();

    /* renamed from: a */
    public boolean f120369a = false;

    /* renamed from: b */
    public final boolean f120370b = "1".equals(AbstractC31268v4.m126850a("debug.umeng.push"));

    /* renamed from: c */
    public final C31294x8 f120371c = new C31294x8();

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: e */
    public final void mo2396e(String str, String str2) {
        if (this.f120370b || this.f120369a) {
            m126892a(6, str, str2);
        }
        if (this.f120371c.m126891b()) {
            this.f120371c.m126890a(6, str, str2);
        }
    }

    @Override // anet.channel.util.ALog.ILog
    public final boolean isPrintLog(int i11) {
        return true;
    }

    @Override // anet.channel.util.ALog.ILog
    public final boolean isValid() {
        return true;
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: w */
    public final void mo2399w(String str, String str2) {
        if (this.f120370b || this.f120369a) {
            m126892a(5, str, str2);
        }
        if (this.f120371c.m126891b()) {
            this.f120371c.m126890a(5, str, str2);
        }
    }

    /* renamed from: a */
    public static void m126892a(int i11, String str, String str2) {
        if (str2 == null) {
            return;
        }
        while (str2.length() > 3072) {
            String strSubstring = str2.substring(0, C34293a.f129747l);
            switch (i11) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    Log.println(i11, str, strSubstring);
                    break;
            }
            str2 = str2.substring(C34293a.f129747l);
        }
        if (str2.length() > 0) {
            switch (i11) {
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                    Log.println(i11, str, str2);
                    break;
            }
        }
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: d */
    public final void mo2395d(String str, String str2) {
        if (this.f120369a) {
            m126892a(3, str, str2);
        }
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: i */
    public final void mo2398i(String str, String str2) {
        if (this.f120370b || this.f120369a) {
            m126892a(4, str, str2);
        }
        if (this.f120371c.m126891b()) {
            this.f120371c.m126890a(4, str, str2);
        }
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: e */
    public final void mo2397e(String str, String str2, Throwable th2) {
        if (this.f120370b || this.f120369a) {
            m126892a(6, str, str2 + "\n" + Log.getStackTraceString(th2));
        }
        if (this.f120371c.m126891b()) {
            this.f120371c.m126890a(6, str, str2 + "\n" + Log.getStackTraceString(th2));
        }
    }

    @Override // anet.channel.util.ALog.ILog
    /* renamed from: w */
    public final void mo2400w(String str, String str2, Throwable th2) {
        if (this.f120370b || this.f120369a) {
            m126892a(5, str, str2 + "\n" + Log.getStackTraceString(th2));
        }
        if (this.f120371c.m126891b()) {
            this.f120371c.m126890a(5, str, str2 + "\n" + Log.getStackTraceString(th2));
        }
    }

    @Override // anet.channel.util.ALog.ILog
    public final void setLogLevel(int i11) {
    }
}
