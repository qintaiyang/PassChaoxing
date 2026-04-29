package com.chaoxing.aivoiceui;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5807m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.p209ui.C5993c;
import p006a5.C0091a;
import p006a5.C0092b;
import p006a5.C0094d;
import p1074x5.C41309b;
import p1147z6.C41879b;
import p777n5.C37876b;
import p978u5.C40446e;
import p978u5.C40461t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5949b {
    /* renamed from: a */
    public static void m20255a(Context context) {
        if (!AiAccountManager.m18917c().m18920e() && !C41879b.m169325b().mo91643o() && ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0 && !C5993c.m20589c().m20591d()) {
            C0094d.m406i().m413h();
        }
    }

    /* renamed from: b */
    public static void m20256b() {
        boolean zM20591d;
        long j11;
        if (!C0094d.m405e().m19009k().m19057a()) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) C0092b.m378f().m386h();
            if (appCompatActivity != null && !appCompatActivity.isFinishing()) {
                C5993c.m20589c().m20595h(appCompatActivity);
                zM20591d = C5993c.m20589c().m20591d();
            } else {
                return;
            }
        } else {
            zM20591d = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C40446e c40446eM19398r = C5807m.m19398r(C0092b.m378f().m385g().getString(C5947R.string.cxai_star_star));
        c40446eM19398r.m164396D0().setAskType("WAKE");
        c40446eM19398r.m164454U(jCurrentTimeMillis);
        c40446eM19398r.m164492q0(jCurrentTimeMillis);
        MessageCenter messageCenterM19324q = MessageCenter.m19324q();
        if (zM20591d) {
            j11 = 0;
        } else {
            j11 = 400;
        }
        messageCenterM19324q.m19328C(c40446eM19398r, new MessageSetting(j11));
        C40461t c40461tM19394n = C5807m.m19394n(C37876b.m155859d());
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c40461tM19394n.m164457X(messageExtra);
        c40461tM19394n.m164485m0(false);
        long j12 = jCurrentTimeMillis + 100;
        c40461tM19394n.m164454U(j12);
        c40461tM19394n.m164492q0(j12);
        MessageCenter.m19324q().m19339w(c40461tM19394n, new MessageSetting(400L));
        TencentFlowingTTS.m20164j().m20172l(c40461tM19394n.m164503y(), TencentTimbre.valueOf(C41309b.m167128c()), c40461tM19394n.mo164403q());
        C0091a.m367p(C0092b.m378f().m385g());
    }
}
