package com.xiaomi.push;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.xiaomi.channel.commonutils.logger.AbstractC31818b;
import com.xiaomi.push.C31873ae;
import com.xiaomi.push.C31918bw;
import com.xiaomi.push.service.C32154ah;
import com.xiaomi.push.service.C32172az;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.xiaomi.push.bn */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public class C31909bn {

    /* renamed from: a */
    private static volatile C31909bn f122060a;

    /* renamed from: a */
    private Context f122061a;

    /* renamed from: a */
    private InterfaceC31919bx f122063a;

    /* renamed from: a */
    private InterfaceC31920by f122064a;

    /* renamed from: e */
    private String f122071e;

    /* renamed from: f */
    private String f122072f;

    /* renamed from: a */
    private final String f122065a = "push_stat_sp";

    /* renamed from: b */
    private final String f122067b = "upload_time";

    /* renamed from: c */
    private final String f122069c = "delete_time";

    /* renamed from: d */
    private final String f122070d = "check_time";

    /* renamed from: a */
    private C31873ae.a f122062a = new C31873ae.a() { // from class: com.xiaomi.push.bn.1
        @Override // com.xiaomi.push.C31873ae.a
        /* renamed from: a */
        public String mo128271a() {
            return "10052";
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC31818b.m128239c("exec== mUploadJob");
            if (C31909bn.this.f122064a != null) {
                C31909bn.this.f122064a.m128856a(C31909bn.this.f122061a);
                C31909bn.this.m128818b("upload_time");
            }
        }
    };

    /* renamed from: b */
    private C31873ae.a f122066b = new C31873ae.a() { // from class: com.xiaomi.push.bn.2
        @Override // com.xiaomi.push.C31873ae.a
        /* renamed from: a */
        public String mo128271a() {
            return "10054";
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC31818b.m128239c("exec== DbSizeControlJob");
            C31918bw.m128838a(C31909bn.this.f122061a).m128843a(new RunnableC31911bp(C31909bn.this.m128819c(), new WeakReference(C31909bn.this.f122061a)));
            C31909bn.this.m128818b("check_time");
        }
    };

    /* renamed from: c */
    private C31873ae.a f122068c = new C31873ae.a() { // from class: com.xiaomi.push.bn.3
        @Override // com.xiaomi.push.C31873ae.a
        /* renamed from: a */
        public String mo128271a() {
            return "10053";
        }

        @Override // java.lang.Runnable
        public void run() {
            if (C31909bn.this.f122064a != null) {
                C31909bn.this.f122064a.m128857b(C31909bn.this.f122061a);
                C31909bn.this.m128818b("delete_time");
            }
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m128818b(String str) {
        SharedPreferences.Editor editorEdit = this.f122061a.getSharedPreferences("push_stat_sp", 0).edit();
        editorEdit.putLong(str, System.currentTimeMillis());
        C32103p.m130592a(editorEdit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public String m128819c() {
        return this.f122061a.getDatabasePath(C31910bo.f122078a).getAbsolutePath();
    }

    private C31909bn(Context context) {
        this.f122061a = context;
    }

    /* renamed from: a */
    public static C31909bn m128813a(Context context) {
        if (f122060a == null) {
            synchronized (C31909bn.class) {
                try {
                    if (f122060a == null) {
                        f122060a = new C31909bn(context);
                    }
                } finally {
                }
            }
        }
        return f122060a;
    }

    /* renamed from: b */
    public String m128825b() {
        return this.f122072f;
    }

    /* renamed from: a */
    private boolean m128817a() {
        return C32154ah.m130805a(this.f122061a).m130817a(EnumC32041gk.StatDataSwitch.m129895a(), true);
    }

    /* renamed from: a */
    public void m128821a(C31918bw.a aVar) {
        C31918bw.m128838a(this.f122061a).m128842a(aVar);
    }

    /* renamed from: a */
    public void m128824a(String str, String str2, Boolean bool) {
        if (this.f122063a != null) {
            if (bool.booleanValue()) {
                this.f122063a.m128854a(this.f122061a, str2, str);
            } else {
                this.f122063a.m128855b(this.f122061a, str2, str);
            }
        }
    }

    /* renamed from: a */
    public String m128820a() {
        return this.f122071e;
    }

    /* renamed from: a */
    public void m128823a(String str) {
        if (m128817a() && !TextUtils.isEmpty(str)) {
            m128822a(C31921bz.m128858a(this.f122061a, str));
        }
    }

    /* renamed from: a */
    public void m128822a(C32040gj c32040gj) {
        if (m128817a() && C32172az.m130926a(c32040gj.m129885e())) {
            m128821a(C31915bt.m128834a(this.f122061a, m128819c(), c32040gj));
        }
    }
}
