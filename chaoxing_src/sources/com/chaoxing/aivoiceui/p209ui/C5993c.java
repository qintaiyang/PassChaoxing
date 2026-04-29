package com.chaoxing.aivoiceui.p209ui;

import androidx.fragment.app.FragmentActivity;
import com.chaoxing.aicore.coze.C5704f;
import com.chaoxing.aicore.coze.CozeCourse;
import com.chaoxing.aicore.coze.bean.MultiPlatformAgent;
import com.chaoxing.aicore.persistent.guide.AiGuideManager;
import com.chaoxing.aicore.persistent.message.AiPlatform;
import com.chaoxing.aicore.platform.robot.C5856e;
import com.chaoxing.aicore.request.agent.ppt.C5900c;
import com.chaoxing.aicore.request.agent.ppt.C5901d;
import com.chaoxing.aivoiceui.p209ui.chat.prologue.AiPrologue;
import org.greenrobot.eventbus.EventBus;
import p006a5.C0091a;
import p006a5.C0092b;
import p007a6.C0100a;
import p042b6.C2884d;
import p043b7.C2896g;
import p043b7.InterfaceC2895f;
import p061c7.C3146c;
import p1074x5.C41308a;
import p1147z6.C41879b;
import p675j6.C35078a;
import p851p5.C38914c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.ui.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5993c {

    /* renamed from: c */
    public static volatile C5993c f17733c;

    /* renamed from: a */
    public AiBottomDialogFragment f17734a;

    /* renamed from: b */
    public final InterfaceC2895f f17735b = new C2896g();

    /* renamed from: c */
    public static C5993c m20589c() {
        if (f17733c == null) {
            synchronized (C5993c.class) {
                try {
                    if (f17733c == null) {
                        f17733c = new C5993c();
                    }
                } finally {
                }
            }
        }
        return f17733c;
    }

    /* renamed from: b */
    public void m20590b() {
        AiBottomDialogFragment aiBottomDialogFragment = this.f17734a;
        if (aiBottomDialogFragment == null || !aiBottomDialogFragment.m20565w9()) {
            return;
        }
        this.f17734a.dismiss();
    }

    /* renamed from: d */
    public boolean m20591d() {
        AiBottomDialogFragment aiBottomDialogFragment = this.f17734a;
        return aiBottomDialogFragment != null && aiBottomDialogFragment.m20565w9();
    }

    /* renamed from: f */
    public final void m20593f() {
        if (this.f17734a != null) {
            m20590b();
            this.f17734a = null;
        }
    }

    /* renamed from: g */
    public void m20594g(FragmentActivity fragmentActivity, CozeCourse cozeCourse) {
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setShowCozeMenu(true);
        aiChatParams.setCozeCourse(cozeCourse);
        aiChatParams.setPlatform(AiPlatform.coze);
        m20597j(fragmentActivity, aiChatParams);
    }

    /* renamed from: h */
    public void m20595h(FragmentActivity fragmentActivity) {
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setPlatform(AiPlatform.star);
        m20597j(fragmentActivity, aiChatParams);
    }

    /* renamed from: j */
    public void m20597j(FragmentActivity fragmentActivity, AiChatParams aiChatParams) {
        AiBottomDialogFragment aiBottomDialogFragment = this.f17734a;
        if (aiBottomDialogFragment == null || aiBottomDialogFragment.getContext() != fragmentActivity) {
            if (this.f17734a != null) {
                m20593f();
            }
            this.f17734a = AiBottomDialogFragment.m20558x9(aiChatParams);
        }
        if (this.f17734a.m20565w9()) {
            return;
        }
        this.f17734a.show(fragmentActivity.getSupportFragmentManager(), "AiBottomDialogFragment");
        EventBus.getDefault().post(new C3146c(true));
        C0091a.m366o(fragmentActivity.getApplicationContext());
        C41879b.m169325b().mo91649u(fragmentActivity);
    }

    /* renamed from: a */
    public static InterfaceC2895f m20588a() {
        return m20589c().f17735b;
    }

    /* renamed from: e */
    public void m20592e() {
        AiPrologue.m21390a();
        C41308a.m167122a();
        C5704f.m19112g().m19120m();
        C5856e.m19619e().m19627k();
        C2884d.m3983g().m3993n();
        C5900c.m19911r();
        C5901d.m19918g().m19926m();
        C38914c.m158860h().m158864e(C0092b.m378f().m385g());
        C35078a.m139134n().m139137l();
        AiGuideManager.m19291q();
        m20593f();
        f17733c = null;
    }

    /* renamed from: i */
    public void m20596i(FragmentActivity fragmentActivity, MultiPlatformAgent multiPlatformAgent) {
        boolean z11;
        C5991a.m20578b(multiPlatformAgent.getAgentId(), multiPlatformAgent);
        C0100a requestConfig = multiPlatformAgent.getRequestConfig();
        int i11 = 1;
        if (requestConfig != null && !requestConfig.m444e() && requestConfig.m445f()) {
            z11 = true;
        } else {
            z11 = false;
        }
        AiChatParams aiChatParams = new AiChatParams();
        aiChatParams.setAgentId(multiPlatformAgent.getAgentId());
        if (!z11) {
            i11 = 2;
        }
        aiChatParams.setPrologueMode(i11);
        aiChatParams.setPlatform(multiPlatformAgent.getPlatform());
        m20597j(fragmentActivity, aiChatParams);
    }
}
