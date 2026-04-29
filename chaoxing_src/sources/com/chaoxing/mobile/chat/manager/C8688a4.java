package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.a4 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8688a4 {

    /* renamed from: b */
    public static final String f28441b = "VoicePlayProgressManager";

    /* renamed from: c */
    public static C8688a4 f28442c;

    /* renamed from: a */
    public ConcurrentHashMap<String, a> f28443a = new ConcurrentHashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.a4$a */
    public static class a {

        /* renamed from: a */
        public String f28444a;

        /* renamed from: b */
        public int f28445b;

        /* renamed from: c */
        public int f28446c;

        /* renamed from: d */
        public long f28447d = System.currentTimeMillis();

        public a(String msgId, int progress, int duration) {
            this.f28444a = msgId;
            this.f28445b = progress;
            this.f28446c = duration;
        }
    }

    /* renamed from: c */
    public static synchronized C8688a4 m32908c(Context context) {
        try {
            if (f28442c == null) {
                f28442c = new C8688a4(context);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f28442c;
    }

    /* renamed from: a */
    public void m32909a() {
        this.f28443a.clear();
        C6335d.m22919d().m23008u().mo22905d(f28441b, "清除所有播放进度");
    }

    public C8688a4(Context context) {
    }

    /* renamed from: b */
    public void m32910b(String msgId) {
        if (TextUtils.isEmpty(msgId)) {
            return;
        }
        this.f28443a.remove(msgId);
        C6335d.m22919d().m23008u().mo22905d(f28441b, "清除播放进度: msgId=" + msgId);
    }

    /* renamed from: d */
    public int m32911d(String msgId) {
        a aVar;
        if (TextUtils.isEmpty(msgId) || (aVar = this.f28443a.get(msgId)) == null) {
            return 0;
        }
        if (aVar.f28445b >= aVar.f28446c - 100) {
            m32910b(msgId);
            return 0;
        }
        C6335d.m22919d().m23008u().mo22905d(f28441b, "获取播放进度: msgId=" + msgId + ", progress=" + aVar.f28445b);
        return aVar.f28445b;
    }

    /* renamed from: e */
    public boolean m32912e(String msgId) {
        a aVar;
        int i11;
        if (TextUtils.isEmpty(msgId) || (aVar = this.f28443a.get(msgId)) == null || (i11 = aVar.f28445b) <= 0 || i11 >= aVar.f28446c - 100) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public void m32913f(String msgId, int progress, int duration) {
        if (TextUtils.isEmpty(msgId)) {
            return;
        }
        this.f28443a.put(msgId, new a(msgId, progress, duration));
        C6335d.m22919d().m23008u().mo22905d(f28441b, "保存播放进度: msgId=" + msgId + ", progress=" + progress + ", duration=" + duration);
    }
}
