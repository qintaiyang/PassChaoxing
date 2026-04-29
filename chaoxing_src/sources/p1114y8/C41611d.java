package p1114y8;

import android.os.Handler;
import android.util.Size;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aivoiceui.event.AiSettingEvent;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p061c7.C3146c;
import p1074x5.C41309b;
import p1114y8.C41608a;
import p1147z6.C41879b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: y8.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C41611d {

    /* renamed from: a */
    public C41608a f151057a;

    /* renamed from: b */
    public final Fragment f151058b;

    /* renamed from: c */
    public final Handler f151059c = new Handler();

    /* renamed from: d */
    public boolean f151060d;

    /* renamed from: b */
    public static /* synthetic */ void m168490b(C41611d c41611d) {
        if (c41611d.m168495g(c41611d.f151058b)) {
            c41611d.m168498j(c41611d.f151058b);
        }
    }

    /* renamed from: c */
    public void m168491c() {
        this.f151059c.removeCallbacksAndMessages(null);
        EventBus.getDefault().unregister(this);
        C41608a c41608a = this.f151057a;
        if (c41608a != null) {
            c41608a.m168483k();
            this.f151057a = null;
        }
    }

    /* renamed from: d */
    public int[] m168492d() {
        C41608a c41608a = this.f151057a;
        if (c41608a != null) {
            return c41608a.m168477e();
        }
        return null;
    }

    /* renamed from: e */
    public Size m168493e() {
        C41608a c41608a = this.f151057a;
        if (c41608a != null) {
            return c41608a.m168478f();
        }
        return null;
    }

    /* renamed from: f */
    public void m168494f() {
        this.f151059c.removeCallbacksAndMessages(null);
        C41608a c41608a = this.f151057a;
        if (c41608a != null) {
            c41608a.m168480h();
        }
    }

    /* renamed from: g */
    public final boolean m168495g(Fragment fragment) {
        return fragment != null && fragment.isAdded() && fragment.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED);
    }

    /* renamed from: h */
    public boolean m168496h() {
        C41608a c41608a = this.f151057a;
        return c41608a != null && c41608a.m168482j();
    }

    /* renamed from: j */
    public final void m168498j(Fragment fragment) {
        final FragmentActivity activity;
        if (fragment == null || (activity = fragment.getActivity()) == null || activity.isFinishing()) {
            return;
        }
        if (this.f151057a == null) {
            C41608a c41608a = new C41608a(activity);
            this.f151057a = c41608a;
            c41608a.m168486n();
            this.f151057a.m168484l(new C41608a.c() { // from class: y8.b
                @Override // p1114y8.C41608a.c
                public final void onClick() {
                    C5993c.m20589c().m20595h(activity);
                }
            });
        }
        C41608a c41608a2 = this.f151057a;
        if (c41608a2 != null) {
            c41608a2.m168487o();
        }
    }

    /* renamed from: k */
    public void m168499k(boolean z11) {
        if (this.f151060d) {
            C41608a c41608a = this.f151057a;
            if ((c41608a != null && c41608a.m168482j()) || C5993c.m20589c().m20591d() || C41879b.m169325b().mo91643o()) {
                return;
            }
            if ((this.f151058b == null || C41879b.m169325b().mo91636h(this.f151058b.getActivity())) && m168495g(this.f151058b)) {
                this.f151059c.removeCallbacksAndMessages(null);
                if (z11) {
                    m168498j(this.f151058b);
                } else {
                    this.f151059c.postDelayed(new Runnable() { // from class: y8.c
                        @Override // java.lang.Runnable
                        public final void run() {
                            C41611d.m168490b(this.f151056a);
                        }
                    }, 500L);
                }
            }
        }
    }

    /* renamed from: l */
    public void m168500l(int i11) {
        C41608a c41608a = this.f151057a;
        if (c41608a != null) {
            c41608a.m168488p(i11);
        }
    }

    @Subscribe
    public void onReceiveAiSettingEvent(AiSettingEvent aiSettingEvent) {
        AiSettingEvent.Type type = aiSettingEvent.f17470a;
        if (type != AiSettingEvent.Type.profile) {
            if (type == AiSettingEvent.Type.ai_float) {
                this.f151060d = aiSettingEvent.f17471b;
            }
        } else {
            C41608a c41608a = this.f151057a;
            if (c41608a != null) {
                c41608a.m168485m(aiSettingEvent.f17473d);
            }
        }
    }

    @Subscribe
    public void onReceiveAiVisibleEvent(C3146c c3146c) {
        if (c3146c.f3778a) {
            m168494f();
        } else {
            m168499k(true);
        }
    }

    public C41611d(Fragment fragment) {
        this.f151058b = fragment;
        EventBus.getDefault().register(this);
        m168497i();
    }

    /* renamed from: i */
    public void m168497i() {
        boolean z11;
        if (!AiAccountManager.m18917c().m18920e() && C41309b.m167130e()) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f151060d = z11;
    }
}
