package com.chaoxing.aicore.persistent.guide;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.lifecycle.C1715c;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.aicommon.async2.AiCallData;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.guide.AiChannelData;
import com.chaoxing.aicore.platform.star.repository.C5865d;
import com.chaoxing.android.log.C6335d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p850p4.C38902a;
import p850p4.InterfaceC38904c;
import p956t4.C40175r;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class AiGuideManager {

    /* renamed from: g */
    public static final String f17004g = "AiGuideManager";

    /* renamed from: h */
    public static volatile AiGuideManager f17005h;

    /* renamed from: a */
    public final String f17006a;

    /* renamed from: b */
    public State f17007b = State.idle;

    /* renamed from: c */
    public final HashMap<String, AiChannelData> f17008c = new HashMap<>();

    /* renamed from: d */
    public final List<AiGuideCategory> f17009d = new ArrayList();

    /* renamed from: e */
    public final HashMap<String, State> f17010e = new HashMap<>();

    /* renamed from: f */
    public final HashMap<LifecycleOwner, InterfaceC5775a> f17011f = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum State {
        idle,
        loading,
        success,
        failed
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.AiGuideManager$a */
    public interface InterfaceC5775a {
        /* renamed from: a */
        void mo19302a();

        /* renamed from: b */
        void mo19303b(String categoryId);
    }

    /* renamed from: q */
    public static void m19291q() {
        f17005h = null;
    }

    /* renamed from: f */
    public void m19292f(LifecycleOwner owner, InterfaceC5775a callback) {
        if (owner == null || owner.getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        owner.getLifecycle().addObserver(new DefaultLifecycleObserver() { // from class: com.chaoxing.aicore.persistent.guide.AiGuideManager.1
            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
                C1715c.m2023a(this, lifecycleOwner);
            }

            @Override // androidx.lifecycle.DefaultLifecycleObserver
            public void onDestroy(@NonNull LifecycleOwner owner2) {
                owner2.getLifecycle().removeObserver(this);
                AiGuideManager.this.f17011f.remove(owner2);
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
        this.f17011f.put(owner, callback);
    }

    /* renamed from: h */
    public List<AiGuideCategory> m19293h() {
        return new ArrayList(this.f17009d);
    }

    /* renamed from: i */
    public AiChannelData m19294i(String channelId) {
        return this.f17008c.get(channelId);
    }

    /* renamed from: k */
    public final void m19296k() {
        this.f17009d.clear();
        final String uid = AiAccountManager.m18917c().m18919d().getUid();
        C38902a.m158854c(new InterfaceC38904c() { // from class: com.chaoxing.aicore.persistent.guide.b
            @Override // p850p4.InterfaceC38904c
            public final Object doInBackground() {
                return C5782e.m19307b(uid);
            }
        }).execute().observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.guide.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiGuideManager.m19286b(this.f17017a, (AiCallData) obj);
            }
        });
    }

    /* renamed from: l */
    public final void m19297l() {
        State state = this.f17007b;
        State state2 = State.loading;
        if (state == state2 || state == State.success) {
            return;
        }
        this.f17007b = state2;
        final String uid = AiAccountManager.m18917c().m18919d().getUid();
        C5865d.m19648d().observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.guide.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiGuideManager.m19287c(this.f17014a, uid, (C40175r) obj);
            }
        });
    }

    /* renamed from: o */
    public final void m19300o(String channelId) {
        Iterator<LifecycleOwner> it = this.f17011f.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC5775a interfaceC5775a = this.f17011f.get(it.next());
            if (interfaceC5775a != null) {
                interfaceC5775a.mo19303b(channelId);
            }
        }
    }

    /* renamed from: p */
    public final void m19301p(List<AiGuideCategory> channelList) {
        this.f17009d.clear();
        if (channelList != null) {
            this.f17009d.addAll(channelList);
        }
        Iterator<LifecycleOwner> it = this.f17011f.keySet().iterator();
        while (it.hasNext()) {
            InterfaceC5775a interfaceC5775a = this.f17011f.get(it.next());
            if (interfaceC5775a != null) {
                interfaceC5775a.mo19302a();
            }
        }
    }

    public AiGuideManager(String uid) {
        this.f17006a = uid;
    }

    /* renamed from: b */
    public static /* synthetic */ void m19286b(AiGuideManager aiGuideManager, AiCallData aiCallData) {
        aiGuideManager.getClass();
        aiGuideManager.m19301p((List) aiCallData.getData());
    }

    /* renamed from: c */
    public static /* synthetic */ void m19287c(AiGuideManager aiGuideManager, String str, C40175r c40175r) {
        List<AiGuideCategory> guideCategories;
        aiGuideManager.getClass();
        aiGuideManager.f17007b = State.failed;
        try {
            if (c40175r.m163307e() && c40175r.m163305a() != null) {
                aiGuideManager.f17007b = State.success;
                AiChannelData data = ((AiGuideResponse) c40175r.m163305a()).getData();
                if (data != null && data.getType() == AiChannelData.Type.guide_category) {
                    guideCategories = data.getGuideCategories();
                    C5782e.m19309d(str, guideCategories);
                } else {
                    guideCategories = null;
                }
                aiGuideManager.m19301p(guideCategories);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m19288d(AiGuideManager aiGuideManager, String str, C40175r c40175r) {
        aiGuideManager.getClass();
        C6335d.m22919d().m23008u().mo22905d(f17004g, "response:" + str + "::" + c40175r.toString());
        State state = State.failed;
        if (c40175r.m163307e() && c40175r.m163305a() != null) {
            AiGuideResponse aiGuideResponse = (AiGuideResponse) c40175r.m163305a();
            if (aiGuideResponse.getCode() == 1) {
                state = State.success;
            }
            AiChannelData data = aiGuideResponse.getData();
            if (data != null) {
                aiGuideManager.f17008c.put(str, data);
                aiGuideManager.m19300o(str);
            }
        }
        aiGuideManager.f17010e.put(str, state);
    }

    /* renamed from: g */
    public static AiGuideManager m19290g() {
        String uid = AiAccountManager.m18917c().m18919d().getUid();
        if (f17005h == null || !TextUtils.equals(f17005h.f17006a, uid)) {
            synchronized (AiGuideManager.class) {
                try {
                    if (f17005h == null || !TextUtils.equals(f17005h.f17006a, uid)) {
                        f17005h = new AiGuideManager(uid);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
        return f17005h;
    }

    /* renamed from: j */
    public List<AiGuideQuestion> m19295j(String categoryId) {
        List<AiGuideQuestion> guideQuestions;
        AiChannelData aiChannelData;
        if (!TextUtils.isEmpty(categoryId) && (aiChannelData = this.f17008c.get(categoryId)) != null && aiChannelData.getType() == AiChannelData.Type.guide_question) {
            guideQuestions = aiChannelData.getGuideQuestions();
        } else {
            guideQuestions = null;
        }
        if (guideQuestions != null) {
            return new ArrayList(guideQuestions);
        }
        return new ArrayList();
    }

    /* renamed from: m */
    public void m19298m(final String channelId) {
        State state;
        State state2;
        if (TextUtils.isEmpty(channelId) || (state = this.f17010e.get(channelId)) == (state2 = State.loading)) {
            return;
        }
        if (state == State.success) {
            m19300o(channelId);
            return;
        }
        C6335d.m22919d().m23008u().mo22905d(f17004g, "channelId:" + channelId + "::state:" + state);
        this.f17010e.put(channelId, state2);
        C5865d.m19647c(channelId).observeForever(new Observer() { // from class: com.chaoxing.aicore.persistent.guide.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AiGuideManager.m19288d(this.f17018a, channelId, (C40175r) obj);
            }
        });
    }

    /* renamed from: n */
    public void m19299n() {
        m19296k();
        m19297l();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.aicore.persistent.guide.AiGuideManager$b */
    public static class C5776b implements InterfaceC5775a {
        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: a */
        public void mo19302a() {
        }

        @Override // com.chaoxing.aicore.persistent.guide.AiGuideManager.InterfaceC5775a
        /* renamed from: b */
        public void mo19303b(String categoryId) {
        }
    }
}
