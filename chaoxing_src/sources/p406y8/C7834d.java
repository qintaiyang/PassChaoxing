package p406y8;

import android.os.Handler;
import android.util.Size;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p031c7.C2682c;
import p393x5.C7756b;
import p406y8.C7831a;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C7834d {

    /* renamed from: a */
    public C7831a f24301a;

    /* renamed from: b */
    public final Fragment f24302b;

    /* renamed from: c */
    public final Handler f24303c = new Handler();

    /* renamed from: d */
    public boolean f24304d;

    /* renamed from: b */
    public static /* synthetic */ void m25855b(C7834d c7834d) {
        if (c7834d.m25860g(c7834d.f24302b)) {
            c7834d.m25863j(c7834d.f24302b);
        }
    }

    /* renamed from: c */
    public void m25856c() {
        this.f24303c.removeCallbacksAndMessages(null);
        EventBus.getDefault().unregister(this);
        C7831a c7831a = this.f24301a;
        if (c7831a != null) {
            c7831a.m25848k();
            this.f24301a = null;
        }
    }

    /* renamed from: d */
    public int[] m25857d() {
        C7831a c7831a = this.f24301a;
        if (c7831a != null) {
            return c7831a.m25842e();
        }
        return null;
    }

    /* renamed from: e */
    public Size m25858e() {
        C7831a c7831a = this.f24301a;
        if (c7831a != null) {
            return c7831a.m25843f();
        }
        return null;
    }

    /* renamed from: f */
    public void m25859f() {
        this.f24303c.removeCallbacksAndMessages(null);
        C7831a c7831a = this.f24301a;
        if (c7831a != null) {
            c7831a.m25845h();
        }
    }

    /* renamed from: g */
    public final boolean m25860g(Fragment fragment) {
        return fragment != null && fragment.isAdded() && fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    /* renamed from: h */
    public boolean m25861h() {
        C7831a c7831a = this.f24301a;
        return c7831a != null && c7831a.m25847j();
    }

    /* renamed from: j */
    public final void m25863j(Fragment fragment) {
        final FragmentActivity activity;
        if (fragment == null || (activity = fragment.getActivity()) == null || activity.isFinishing()) {
            return;
        }
        if (this.f24301a == null) {
            C7831a c7831a = new C7831a(activity);
            this.f24301a = c7831a;
            c7831a.m25851n();
            this.f24301a.m25849l(new C7831a.c() { // from class: y8.b
                @Override // p406y8.C7831a.c
                public final void onClick() {
                    C5467c.m17330c().m17336h(activity);
                }
            });
        }
        C7831a c7831a2 = this.f24301a;
        if (c7831a2 != null) {
            c7831a2.m25852o();
        }
    }

    /* renamed from: k */
    public void m25864k(boolean z9) {
        if (this.f24304d) {
            C7831a c7831a = this.f24301a;
            if ((c7831a != null && c7831a.m25847j()) || C5467c.m17330c().m17332d() || C7910b.m26178b().mo26165o()) {
                return;
            }
            if ((this.f24302b == null || C7910b.m26178b().mo26158h(this.f24302b.getActivity())) && m25860g(this.f24302b)) {
                this.f24303c.removeCallbacksAndMessages(null);
                if (z9) {
                    m25863j(this.f24302b);
                } else {
                    this.f24303c.postDelayed(new Runnable() { // from class: y8.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C7834d.m25855b(this.f24300a);
                        }
                    }, 500L);
                }
            }
        }
    }

    /* renamed from: l */
    public void m25865l(int i9) {
        C7831a c7831a = this.f24301a;
        if (c7831a != null) {
            c7831a.m25853p(i9);
        }
    }

    @Subscribe
    public void onReceiveAiSettingEvent(AiSettingEvent aiSettingEvent) {
        AiSettingEvent.Type type = aiSettingEvent.f15743a;
        if (type != AiSettingEvent.Type.profile) {
            if (type == AiSettingEvent.Type.ai_float) {
                this.f24304d = aiSettingEvent.f15744b;
            }
        } else {
            C7831a c7831a = this.f24301a;
            if (c7831a != null) {
                c7831a.m25850m(aiSettingEvent.f15746d);
            }
        }
    }

    @Subscribe
    public void onReceiveAiVisibleEvent(C2682c c2682c) {
        if (c2682c.f2239a) {
            m25859f();
        } else {
            m25864k(true);
        }
    }

    public C7834d(Fragment fragment) {
        this.f24302b = fragment;
        EventBus.getDefault().register(this);
        m25862i();
    }

    /* renamed from: i */
    public void m25862i() {
        boolean z9;
        if (!AiAccountManager.m15657c().m15660e() && C7756b.m25387e()) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.f24304d = z9;
    }
}
