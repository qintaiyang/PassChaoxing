package com.chaoxing.aivoiceui;

import a5.d;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import com.chaoxing.aicore.account.AiAccountManager;
import com.chaoxing.aicore.persistent.message.C5281m;
import com.chaoxing.aicore.persistent.message.MessageCenter;
import com.chaoxing.aicore.persistent.message.MessageSetting;
import com.chaoxing.aicore.persistent.message.model.MessageExtra;
import com.chaoxing.aicore.tencent.tts.TencentFlowingTTS;
import com.chaoxing.aicore.tencent.tts.TencentTimbre;
import com.chaoxing.aivoiceui.p176ui.C5467c;
import p287n5.C6291b;
import p363u5.C7376e;
import p363u5.C7391t;
import p393x5.C7756b;
import p414z6.C7910b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.aivoiceui.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C5423b {
    /* renamed from: a */
    public static void m16996a(Context context) {
        if (!AiAccountManager.m15657c().m15660e() && !C7910b.m26178b().mo26165o() && ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0 && !C5467c.m17330c().m17332d()) {
            d.i().h();
        }
    }

    /* renamed from: b */
    public static void m16997b() {
        boolean zM17332d;
        long j9;
        if (!d.e().m15749k().m15797a()) {
            AppCompatActivity appCompatActivity = (AppCompatActivity) a5.b.f().h();
            if (appCompatActivity != null && !appCompatActivity.isFinishing()) {
                C5467c.m17330c().m17336h(appCompatActivity);
                zM17332d = C5467c.m17330c().m17332d();
            } else {
                return;
            }
        } else {
            zM17332d = false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        C7376e c7376eM16138r = C5281m.m16138r(a5.b.f().g().getString(C5421R.string.cxai_star_star));
        c7376eM16138r.m24618D0().setAskType("WAKE");
        c7376eM16138r.m24676U(jCurrentTimeMillis);
        c7376eM16138r.m24714q0(jCurrentTimeMillis);
        MessageCenter messageCenterM16064q = MessageCenter.m16064q();
        if (zM17332d) {
            j9 = 0;
        } else {
            j9 = 400;
        }
        messageCenterM16064q.m16068C(c7376eM16138r, new MessageSetting(j9));
        C7391t c7391tM16134n = C5281m.m16134n(C6291b.m20997d());
        MessageExtra messageExtra = new MessageExtra();
        messageExtra.setDislike(0);
        c7391tM16134n.m24679X(messageExtra);
        c7391tM16134n.m24707m0(false);
        long j10 = jCurrentTimeMillis + 100;
        c7391tM16134n.m24676U(j10);
        c7391tM16134n.m24714q0(j10);
        MessageCenter.m16064q().m16079w(c7391tM16134n, new MessageSetting(400L));
        TencentFlowingTTS.m16905j().m16913l(c7391tM16134n.m24725y(), TencentTimbre.valueOf(C7756b.m25385c()), c7391tM16134n.mo24625q());
        a5.a.p(a5.b.f().g());
    }
}
