package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.service.UMGlobalContext;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.C30965d;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.umeng.analytics.pro.aa */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C30731aa {

    /* renamed from: c */
    private static volatile C30731aa f117712c;

    /* renamed from: a */
    private InterfaceC30855y f117713a = new C30856z();

    /* renamed from: b */
    private String f117714b;

    /* renamed from: d */
    private List<a> f117715d;

    /* renamed from: e */
    private String f117716e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.umeng.analytics.pro.aa$a */
    public interface a {
        /* renamed from: a */
        void mo125106a(String str, long j11, long j12, long j13);

        /* renamed from: a */
        void mo125107a(String str, String str2, long j11, long j12, long j13);
    }

    /* renamed from: a */
    public static C30731aa m125089a() {
        if (f117712c == null) {
            synchronized (C30731aa.class) {
                try {
                    if (f117712c == null) {
                        f117712c = new C30731aa();
                    }
                } finally {
                }
            }
        }
        return f117712c;
    }

    /* renamed from: b */
    public long m125100b() {
        return this.f117713a.mo125825a();
    }

    /* renamed from: g */
    private boolean m125092g(Context context) {
        return !TextUtils.isEmpty(this.f117714b) && C30841k.m125646a(context).m125658a(this.f117714b) > 0;
    }

    /* renamed from: h */
    private long m125093h(Context context) {
        return m125088a(context, C30853w.f118684f);
    }

    /* renamed from: i */
    private long m125094i(Context context) {
        return m125088a(context, C30853w.f118679a);
    }

    /* renamed from: b */
    public synchronized String m125101b(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        this.f117714b = m125104d(appContext);
        if (m125105e(appContext)) {
            try {
                this.f117714b = m125091f(appContext);
            } catch (Exception unused) {
            }
        }
        return this.f117714b;
    }

    /* renamed from: d */
    public String m125104d(Context context) {
        if (TextUtils.isEmpty(this.f117714b)) {
            try {
                this.f117714b = PreferenceWrapper.getDefault(context).getString("session_id", null);
            } catch (Exception unused) {
            }
        }
        return this.f117714b;
    }

    /* renamed from: e */
    public boolean m125105e(Context context) {
        if (TextUtils.isEmpty(this.f117714b)) {
            this.f117714b = m125104d(context);
        }
        return TextUtils.isEmpty(this.f117714b) || m125095j(context) || m125092g(context);
    }

    private C30731aa() {
    }

    /* renamed from: f */
    private String m125091f(Context context) {
        try {
            SharedPreferences.Editor editorEdit = PreferenceWrapper.getDefault(context).edit();
            editorEdit.putString(C30853w.f118682d, m125104d(context));
            editorEdit.commit();
        } catch (Exception unused) {
        }
        long jM125093h = m125093h(context);
        long jM125094i = m125094i(context);
        String str = this.f117714b;
        long jM125802a = C30853w.m125802a(context);
        long j11 = jM125802a * 5000;
        UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count 值完成，count次数：" + jM125802a);
        if (FieldManager.allow(C30965d.f119405E)) {
            if (UMWorkDispatch.eventHasExist()) {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，终止checker timer.");
                UMWorkDispatch.removeEvent();
            } else {
                UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>*** 读取 foreground count druation值完成，无未处理check timer事件。");
            }
        } else {
            UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>>*** foreground count druation云控参数关闭。");
        }
        m125090a(jM125094i, jM125093h, j11, str, false);
        this.f117714b = this.f117713a.mo125826a(context);
        m125090a(jM125094i, jM125093h, j11, str, true);
        this.f117713a.mo125828a(context, this.f117714b);
        return this.f117714b;
    }

    /* renamed from: j */
    private boolean m125095j(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(appContext);
            long j11 = sharedPreferences.getLong(C30853w.f118683e, 0L);
            long j12 = sharedPreferences.getLong(C30853w.f118684f, 0L);
            if (FieldManager.allow(C30965d.f119405E) && j11 > 0 && j12 == 0) {
                long jM125802a = C30853w.m125802a(appContext);
                if (jM125802a > 0) {
                    UMRTLog.m125952e(UMRTLog.RTLOG_TAG, "--->>> last session end time stamp = 0, reconstruct it by foreground count value.");
                    j12 = j11 + (jM125802a * 5000);
                }
            }
            UMRTLog.m125953i(UMRTLog.RTLOG_TAG, "--->>> interval of last session is: " + (j12 - j11));
            return this.f117713a.mo125829a(j11, j12);
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: c */
    public String m125103c(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        try {
            this.f117714b = m125091f(appContext);
        } catch (Exception unused) {
        }
        return this.f117714b;
    }

    /* renamed from: a */
    public void m125098a(long j11) {
        this.f117713a.mo125827a(j11);
    }

    /* renamed from: a */
    public String m125096a(Context context) {
        Context appContext = UMGlobalContext.getAppContext(context);
        if (appContext == null) {
            return "";
        }
        String string = "";
        try {
            synchronized (C30731aa.class) {
                string = PreferenceWrapper.getDefault(appContext).getString(C30853w.f118682d, "");
            }
            return string;
        } catch (Exception unused) {
            return string;
        }
    }

    /* renamed from: b */
    public void m125102b(a aVar) {
        List<a> list;
        if (aVar == null || (list = this.f117715d) == null || list.size() == 0) {
            return;
        }
        this.f117715d.remove(aVar);
    }

    /* renamed from: a */
    public String m125097a(Context context, long j11) {
        if (TextUtils.isEmpty(this.f117716e)) {
            String str = "SUB" + j11;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(String.format("%0" + (32 - str.length()) + "d", 0));
            this.f117716e = sb2.toString();
        }
        return this.f117716e;
    }

    /* renamed from: a */
    private long m125088a(Context context, String str) {
        long j11;
        try {
            j11 = PreferenceWrapper.getDefault(context).getLong(str, 0L);
        } catch (Exception unused) {
            j11 = 0;
        }
        return j11 <= 0 ? System.currentTimeMillis() : j11;
    }

    /* renamed from: a */
    private void m125090a(long j11, long j12, long j13, String str, boolean z11) {
        List<a> list = this.f117715d;
        if (list != null) {
            for (a aVar : list) {
                if (z11) {
                    try {
                        aVar.mo125107a(str, this.f117714b, j11, j12, j13);
                    } catch (Exception unused) {
                    }
                } else {
                    aVar.mo125106a(this.f117714b, j11, j12, j13);
                }
            }
        }
    }

    /* renamed from: a */
    public void m125099a(a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.f117715d == null) {
            this.f117715d = new ArrayList();
        }
        if (this.f117715d.contains(aVar)) {
            return;
        }
        this.f117715d.add(aVar);
    }
}
