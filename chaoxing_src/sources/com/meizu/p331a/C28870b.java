package com.meizu.p331a;

import android.content.Context;
import android.content.Intent;
import android.util.SparseArray;
import com.meizu.cloud.pushinternal.DebugLogger;
import com.meizu.cloud.pushsdk.constants.PushConstants;
import com.meizu.cloud.pushsdk.handler.MzPushMessage;
import com.meizu.cloud.pushsdk.notification.PushNotificationBuilder;
import com.meizu.cloud.pushsdk.platform.message.PushSwitchStatus;
import com.meizu.cloud.pushsdk.platform.message.RegisterStatus;
import com.meizu.cloud.pushsdk.platform.message.SubAliasStatus;
import com.meizu.cloud.pushsdk.platform.message.SubTagsStatus;
import com.meizu.cloud.pushsdk.platform.message.UnRegisterStatus;
import com.meizu.cloud.pushsdk.util.MinSdkChecker;
import com.meizu.p345h.AbstractC28942a;
import com.meizu.p345h.InterfaceC28944c;
import com.meizu.p347i.C28948b;
import com.meizu.p347i.C28949c;
import com.meizu.p347i.C28950d;
import com.meizu.p347i.C28951e;
import com.meizu.p347i.C28952f;
import com.meizu.p349j.C28956a;
import com.meizu.p353l.C28968a;
import com.meizu.p357n.C28984a;
import com.meizu.p357n.C28985b;
import com.meizu.p357n.C28986c;
import com.meizu.p357n.C28987d;
import com.meizu.p357n.C28988e;
import com.meizu.p357n.C28989f;
import com.meizu.p359o.C28993a;
import com.meizu.p359o.C28994b;
import com.meizu.p359o.C28995c;
import com.meizu.p359o.C28996d;
import com.meizu.p359o.C28997e;
import com.meizu.p359o.C28998f;
import com.meizu.p361p.C29000a;
import com.meizu.p361p.C29001b;
import com.meizu.p361p.C29002c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.meizu.a.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class C28870b {

    /* renamed from: e */
    private static volatile C28870b f108714e;

    /* renamed from: a */
    private final SparseArray<InterfaceC28944c> f108715a;

    /* renamed from: b */
    private Map<String, AbstractC28942a> f108716b;

    /* renamed from: c */
    private C29000a f108717c;

    /* renamed from: d */
    private C28956a f108718d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.meizu.a.b$a */
    public class a extends AbstractC28942a {
        @Override // com.meizu.p345h.AbstractC28942a
        /* renamed from: a */
        public void mo115409a(Context context, Intent intent) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115409a(context, intent);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: b */
        public void mo115420b(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115420b(context, mzPushMessage);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: c */
        public void mo115422c(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115422c(context, mzPushMessage);
                }
            }
        }

        public a() {
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115410a(Context context, MzPushMessage mzPushMessage) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115410a(context, mzPushMessage);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: b */
        public void mo115421b(Context context, String str) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115421b(context, str);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: c */
        public void mo115423c(Context context, String str) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115423c(context, str);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115411a(Context context, PushSwitchStatus pushSwitchStatus) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115411a(context, pushSwitchStatus);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115412a(Context context, RegisterStatus registerStatus) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115412a(context, registerStatus);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115413a(Context context, SubAliasStatus subAliasStatus) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115413a(context, subAliasStatus);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115414a(Context context, SubTagsStatus subTagsStatus) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115414a(context, subTagsStatus);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115415a(Context context, UnRegisterStatus unRegisterStatus) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115415a(context, unRegisterStatus);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115416a(Context context, String str) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115416a(context, str);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115417a(Context context, String str, String str2) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115417a(context, str, str2);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115418a(Context context, boolean z11) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115418a(context, z11);
                }
            }
        }

        @Override // com.meizu.p345h.InterfaceC28943b
        /* renamed from: a */
        public void mo115419a(PushNotificationBuilder pushNotificationBuilder) {
            Iterator it = C28870b.this.f108716b.entrySet().iterator();
            while (it.hasNext()) {
                AbstractC28942a abstractC28942a = (AbstractC28942a) ((Map.Entry) it.next()).getValue();
                if (abstractC28942a != null) {
                    abstractC28942a.mo115419a(pushNotificationBuilder);
                }
            }
        }
    }

    public C28870b(Context context) {
        this(context, null);
    }

    /* renamed from: a */
    public static C28870b m115401a(Context context) {
        if (f108714e == null) {
            synchronized (C28870b.class) {
                try {
                    if (f108714e == null) {
                        DebugLogger.m115485i("PushMessageProxy", "PushMessageProxy init");
                        f108714e = new C28870b(context);
                    }
                } finally {
                }
            }
        }
        return f108714e;
    }

    public C28870b(Context context, List<InterfaceC28944c> list) {
        this(context, list, null);
    }

    /* renamed from: a */
    public C28870b m115403a(InterfaceC28944c interfaceC28944c) {
        this.f108715a.put(interfaceC28944c.mo115748a(), interfaceC28944c);
        return this;
    }

    /* renamed from: b */
    public C29000a m115408b() {
        return this.f108717c;
    }

    public C28870b(Context context, List<InterfaceC28944c> list, AbstractC28942a abstractC28942a) {
        this.f108715a = new SparseArray<>();
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null.");
        }
        Context applicationContext = context.getApplicationContext();
        this.f108716b = new HashMap();
        a aVar = new a();
        if (PushConstants.PUSH_PACKAGE_NAME.equalsIgnoreCase(applicationContext.getPackageName())) {
            this.f108717c = new C29000a(applicationContext);
            if (MinSdkChecker.isSupportNotificationSort()) {
                this.f108718d = new C28956a(applicationContext);
            }
        }
        if (list != null) {
            m115405a(list);
            return;
        }
        m115403a(new C28949c(applicationContext, aVar));
        m115403a(new C28948b(applicationContext, aVar));
        m115403a(new C28951e(applicationContext, aVar));
        m115403a(new C28985b(applicationContext, aVar));
        m115403a(new C28950d(applicationContext, aVar));
        m115403a(new C28952f(applicationContext, aVar));
        m115403a(new C28987d(applicationContext, aVar));
        m115403a(new C28993a(applicationContext, aVar));
        m115403a(new C28995c(applicationContext, aVar));
        m115403a(new C28998f(applicationContext, aVar));
        m115403a(new C28996d(applicationContext, aVar));
        m115403a(new C28997e(applicationContext, aVar));
        m115403a(new C29002c(applicationContext, aVar));
        m115403a(new C28994b(applicationContext, aVar));
        m115403a(new C28988e(applicationContext, aVar));
        m115403a(new C28968a(applicationContext, aVar));
        m115403a(new C28984a(applicationContext, aVar));
        m115403a(new C28989f(applicationContext, aVar));
        m115403a(new C29001b(applicationContext, aVar));
        m115403a(new C28986c(applicationContext, aVar));
    }

    /* renamed from: a */
    public C28870b m115404a(String str, AbstractC28942a abstractC28942a) {
        this.f108716b.put(str, abstractC28942a);
        return this;
    }

    /* renamed from: a */
    public C28870b m115405a(List<InterfaceC28944c> list) {
        if (list == null) {
            throw new IllegalArgumentException("messageManagerList must not be null.");
        }
        Iterator<InterfaceC28944c> it = list.iterator();
        while (it.hasNext()) {
            m115403a(it.next());
        }
        return this;
    }

    /* renamed from: a */
    public C28956a m115406a() {
        return this.f108718d;
    }

    /* renamed from: a */
    public void m115407a(Intent intent) {
        DebugLogger.m115483e("PushMessageProxy", "process message start");
        try {
            DebugLogger.m115485i("PushMessageProxy", "receive action " + intent.getAction() + " method " + intent.getStringExtra("method"));
            for (int i11 = 0; i11 < this.f108715a.size() && !this.f108715a.valueAt(i11).mo115749a(intent); i11++) {
            }
        } catch (Exception e11) {
            DebugLogger.m115483e("PushMessageProxy", "process message error " + e11.getMessage());
        }
    }
}
