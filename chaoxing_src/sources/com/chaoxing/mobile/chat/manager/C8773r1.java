package com.chaoxing.mobile.chat.manager;

import android.content.Context;
import android.text.TextUtils;
import ax.C2815a;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.util.C22775j0;
import java.util.ArrayList;
import java.util.List;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.chat.manager.r1 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C8773r1 extends C10880b {

    /* renamed from: c */
    public static final String f29239c = "CONVERSATION_RED_POINT";

    /* renamed from: d */
    public static volatile C8773r1 f29240d;

    /* renamed from: b */
    public List<String> f29241b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.manager.r1$a */
    public class a extends C2815a<ArrayList<String>> {
        public a() {
        }
    }

    /* renamed from: c */
    public static C8773r1 m33936c(Context mContext) {
        if (f29240d == null) {
            synchronized (C8773r1.class) {
                try {
                    if (f29240d == null) {
                        f29240d = new C8773r1(mContext.getApplicationContext());
                    }
                } finally {
                }
            }
        }
        return f29240d;
    }

    /* renamed from: a */
    public void m33937a(String conversationId) {
        if (this.f29241b.contains(conversationId)) {
            return;
        }
        this.f29241b.add(conversationId);
        m33940e();
    }

    /* renamed from: b */
    public void m33938b(String conversationId) {
        if (this.f29241b.remove(conversationId)) {
            m33940e();
        }
    }

    /* renamed from: d */
    public boolean m33939d(String conversationId) {
        if (this.f29241b == null || TextUtils.isEmpty(conversationId)) {
            return false;
        }
        return this.f29241b.contains(conversationId);
    }

    public C8773r1(Context mContext) {
        super(mContext);
        String strM91367f = C22775j0.m91367f(mContext, f29239c, "");
        if (!TextUtils.isEmpty(strM91367f)) {
            this.f29241b = (List) C41243d.m166798a().m107936s(strM91367f, new a().m2969g());
        }
        if (this.f29241b == null) {
            this.f29241b = new ArrayList();
        }
    }

    /* renamed from: e */
    public void m33940e() {
        C22775j0.m91371j(this.f36805a, f29239c, C41243d.m166798a().m107913D(this.f29241b));
    }
}
