package com.chaoxing.aivoiceui.p176ui;

import a5.a;
import a5.b;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.aicore.coze.C5178f;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.robot.C5330e;
import com.chaoxing.aicore.request.agent.ppt.C5374c;
import com.chaoxing.aicore.request.agent.ppt.C5375d;
import com.chaoxing.aivoiceui.p176ui.chat.prologue.AiPrologue;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import org.greenrobot.eventbus.EventBus;
import p019b6.C2607d;
import p020b7.C2614g;
import p020b7.InterfaceC2613f;
import p031c7.C2682c;
import p248j6.C6084a;
import p312p5.C6615c;
import p393x5.C7755a;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5467c {

    /* renamed from: c */
    public static volatile C5467c f16006c;

    /* renamed from: a */
    public AiBottomDialogFragment f16007a;

    /* renamed from: b */
    public final InterfaceC2613f f16008b = new C2614g();

    /* renamed from: c */
    public static C5467c m17330c() {
        if (f16006c == null) {
            synchronized (C5467c.class) {
                try {
                    if (f16006c == null) {
                        f16006c = new C5467c();
                    }
                } finally {
                }
            }
        }
        return f16006c;
    }

    /* renamed from: b */
    public void m17331b() {
        AiBottomDialogFragment aiBottomDialogFragment = this.f16007a;
        if (aiBottomDialogFragment == null || !aiBottomDialogFragment.m17306w9()) {
            return;
        }
        this.f16007a.dismiss();
    }

    /* renamed from: d */
    public boolean m17332d() {
        AiBottomDialogFragment aiBottomDialogFragment = this.f16007a;
        return aiBottomDialogFragment != null && aiBottomDialogFragment.m17306w9();
    }

    /* renamed from: f */
    public final void m17334f() {
        if (this.f16007a != null) {
            m17331b();
            this.f16007a = null;
        }
    }

    /* renamed from: g */
    public void m17335g(FragmentActivity fragmentActivity, CozeCourse cozeCourse) {
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setShowCozeMenu(true);
        aiChatParams.setCozeCourse(cozeCourse);
        aiChatParams.setPlatform(AiPlatform.coze);
        m17338j(fragmentActivity, aiChatParams);
    }

    /* renamed from: h */
    public void m17336h(FragmentActivity fragmentActivity) {
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setPlatform(AiPlatform.star);
        m17338j(fragmentActivity, aiChatParams);
    }

    /* renamed from: j */
    public void m17338j(FragmentActivity fragmentActivity, AiChatParams aiChatParams) {
        BottomSheetDialogFragment bottomSheetDialogFragment = this.f16007a;
        if (bottomSheetDialogFragment == null || bottomSheetDialogFragment.getContext() != fragmentActivity) {
            if (this.f16007a != null) {
                m17334f();
            }
            this.f16007a = AiBottomDialogFragment.m17299x9(aiChatParams);
        }
        if (this.f16007a.m17306w9()) {
            return;
        }
        this.f16007a.show(fragmentActivity.getSupportFragmentManager(), "AiBottomDialogFragment");
        EventBus.getDefault().post(new C2682c(true));
        a.o(fragmentActivity.getApplicationContext());
        C7910b.m26178b().mo26171u(fragmentActivity);
    }

    /* renamed from: a */
    public static InterfaceC2613f m17329a() {
        return m17330c().f16008b;
    }

    /* renamed from: e */
    public void m17333e() {
        AiPrologue.m18140a();
        C7755a.m25379a();
        C5178f.m15852g().m15860m();
        C5330e.m16359e().m16367k();
        C2607d.m1954g().m1964n();
        C5374c.m16652r();
        C5375d.m16659g().m16667m();
        C6615c.m21753h().m21757e(b.f().g());
        C6084a.m20430n().m20433l();
        AiGuideManager.m16031q();
        m17334f();
        f16006c = null;
    }

    /* renamed from: i */
    public void m17337i(FragmentActivity fragmentActivity, MultiPlatformAgent multiPlatformAgent) {
        boolean z9;
        C5465a.m17319b(multiPlatformAgent.getAgentId(), multiPlatformAgent);
        a6.a requestConfig = multiPlatformAgent.getRequestConfig();
        int i9 = 1;
        if (requestConfig != null && !requestConfig.e() && requestConfig.f()) {
            z9 = true;
        } else {
            z9 = false;
        }
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setAgentId(multiPlatformAgent.getAgentId());
        if (!z9) {
            i9 = 2;
        }
        aiChatParams.setPrologueMode(i9);
        aiChatParams.setPlatform(multiPlatformAgent.getPlatform());
        m17338j(fragmentActivity, aiChatParams);
    }
}
