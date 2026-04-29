package com.chaoxing.mobile.chat.manager;

import com.chaoxing.mobile.common.C10881c;
import com.hyphenate.chat.EMMessage;
import java.util.LinkedList;
import java.util.concurrent.Executor;
import p740le.AbstractC37441f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.b3 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8693b3 extends AbstractC37441f<String, a> {

    /* renamed from: e */
    public static C8693b3 f28489e;

    /* renamed from: d */
    public Executor f28490d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.b3$a */
    public class a {

        /* renamed from: a */
        public LinkedList<EMMessage> f28491a = new LinkedList<>();

        /* renamed from: b */
        public long f28492b = 0;

        public a() {
        }

        /* renamed from: b */
        public void m32971b() {
            this.f28491a.clear();
        }

        /* renamed from: c */
        public LinkedList<EMMessage> m32972c() {
            return this.f28491a;
        }

        /* renamed from: a */
        public void m32970a(EMMessage emMessage) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j11 = this.f28492b;
            if (jCurrentTimeMillis - j11 > 10000 && j11 > 0) {
                this.f28491a.clear();
            }
            if (this.f28491a.size() > 10) {
                this.f28491a.remove(0);
            }
            this.f28491a.add(emMessage);
            this.f28492b = System.currentTimeMillis();
        }
    }

    /* renamed from: h */
    public static C8693b3 m32968h() {
        if (f28489e == null) {
            f28489e = new C8693b3(200, 180);
        }
        return f28489e;
    }

    public C8693b3(int maxCacheSize, int keepCacheSize) {
        super(maxCacheSize, keepCacheSize);
        this.f28490d = C10881c.m41487g();
    }

    /* renamed from: g */
    public void m32969g(EMMessage emMessage) {
        String strConversationId = emMessage.conversationId();
        a aVarM153793e = m153793e(strConversationId);
        if (aVarM153793e == null) {
            aVarM153793e = new a();
            mo38185a(strConversationId, aVarM153793e);
        }
        aVarM153793e.m32970a(emMessage);
    }
}
