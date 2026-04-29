package com.chaoxing.aicore.request.agent.ppt;

import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.aicore.request.agent.bean.AgentResponse;
import com.chaoxing.aicore.request.agent.bean.PPTOptionData;
import com.chaoxing.aicore.request.agent.bean.PPTTemplateData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p735l6.C37335c;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class PPTTemplateManager {

    /* renamed from: f */
    public static final PPTTemplateManager f17267f = new PPTTemplateManager();

    /* renamed from: b */
    public PPTOptionData f17269b;

    /* renamed from: a */
    public int f17268a = -1;

    /* renamed from: c */
    public final Map<String, Integer> f17270c = new HashMap();

    /* renamed from: d */
    public final Map<String, PPTTemplateData> f17271d = new HashMap();

    /* renamed from: e */
    public final HashMap<LifecycleOwner, InterfaceC5897c> f17272e = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager$a */
    public class C5895a implements InterfaceC39534f<AgentResponse<PPTOptionData>> {
        public C5895a() {
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AgentResponse<PPTOptionData>> call, Throwable throwable) {
            PPTTemplateManager.this.f17268a = 2;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<AgentResponse<PPTOptionData>> call, C39533e0<AgentResponse<PPTOptionData>> response) {
            PPTTemplateManager.this.f17268a = 2;
            if (response.m160417g() && response.m160413a() != null && response.m160413a().getCode() == 1) {
                PPTTemplateManager.this.f17268a = 1;
                PPTTemplateManager.this.f17269b = response.m160413a().getData();
                PPTTemplateManager pPTTemplateManager = PPTTemplateManager.this;
                pPTTemplateManager.m19889o(pPTTemplateManager.f17269b);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager$b */
    public class C5896b implements InterfaceC39534f<AgentResponse<PPTTemplateData>> {

        /* renamed from: a */
        public final /* synthetic */ String f17275a;

        public C5896b(final String val$sceneId) {
            this.f17275a = val$sceneId;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<AgentResponse<PPTTemplateData>> call, Throwable throwable) {
            PPTTemplateManager.this.f17270c.put(this.f17275a, 2);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void mo849b(InterfaceC39530d<AgentResponse<PPTTemplateData>> call, C39533e0<AgentResponse<PPTTemplateData>> response) {
            int i11;
            if (response.m160417g() && response.m160413a() != null) {
                i11 = 1;
                if (response.m160413a().getCode() == 1) {
                    PPTTemplateData data = response.m160413a().getData();
                    if (data != null) {
                        PPTTemplateManager.this.f17271d.put(this.f17275a, data);
                        PPTTemplateManager.this.m19890p(this.f17275a, data);
                    }
                }
            } else {
                i11 = 2;
            }
            PPTTemplateManager.this.f17270c.put(this.f17275a, Integer.valueOf(i11));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager$c */
    public interface InterfaceC5897c {
        /* renamed from: a */
        void mo19892a(String sceneId, PPTTemplateData data);

        /* renamed from: b */
        void mo19893b(PPTOptionData data);
    }

    /* renamed from: j */
    public static PPTTemplateManager m19883j() {
        return f17267f;
    }

    /* renamed from: i */
    public void m19884i(LifecycleOwner owner, InterfaceC5897c callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.aicore.request.agent.ppt.PPTTemplateManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner2) {
                owner2.getLifecycle().removeObserver(this);
                PPTTemplateManager.this.f17272e.remove(owner2);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
                C1715c.m2025c(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
                C1715c.m2026d(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
                C1715c.m2027e(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
                C1715c.m2028f(this, lifecycleOwner);
            }
        });
        this.f17272e.put(owner, callback);
    }

    /* renamed from: k */
    public PPTOptionData m19885k() {
        return this.f17269b;
    }

    /* renamed from: l */
    public PPTTemplateData m19886l(String sceneId) {
        return this.f17271d.get(sceneId);
    }

    /* renamed from: m */
    public void m19887m() {
        int i11 = this.f17268a;
        if (i11 == 0 || i11 == 1) {
            return;
        }
        this.f17268a = 0;
        C37335c.m153603f().mo160392i(new C5895a());
    }

    /* renamed from: n */
    public void m19888n(String sceneId) {
        Integer num = this.f17270c.get(sceneId);
        int iIntValue = num == null ? -1 : num.intValue();
        if (iIntValue == 0) {
            return;
        }
        if (iIntValue == 1) {
            m19890p(sceneId, this.f17271d.get(sceneId));
        } else {
            this.f17270c.put(sceneId, 0);
            C37335c.m153602e(sceneId, null, null).mo160392i(new C5896b(sceneId));
        }
    }

    /* renamed from: o */
    public final void m19889o(PPTOptionData data) {
        Iterator<LifecycleOwner> it = this.f17272e.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC5897c interfaceC5897c = this.f17272e.get(it.next());
            if (interfaceC5897c != null) {
                interfaceC5897c.mo19893b(data);
            }
        }
    }

    /* renamed from: p */
    public final void m19890p(String sceneId, PPTTemplateData data) {
        Iterator<LifecycleOwner> it = this.f17272e.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC5897c interfaceC5897c = this.f17272e.get(it.next());
            if (interfaceC5897c != null) {
                interfaceC5897c.mo19892a(sceneId, data);
            }
        }
    }

    /* renamed from: q */
    public void m19891q(LifecycleOwner owner) {
        this.f17272e.remove(owner);
    }
}
