package com.vivo.push.p486f;

import android.content.Context;
import android.content.pm.PackageManager;
import com.vivo.push.AbstractC31808v;
import com.vivo.push.AbstractRunnableC31762s;
import com.vivo.push.C31715m;
import com.vivo.push.cache.ClientConfigManagerImpl;
import com.vivo.push.model.C31717b;
import com.vivo.push.p480a.C31616a;
import com.vivo.push.p481b.C31622c;
import com.vivo.push.p481b.C31624e;
import com.vivo.push.p481b.C31642w;
import com.vivo.push.restructure.C31723a;
import com.vivo.push.util.C31776aa;
import com.vivo.push.util.C31784c;
import com.vivo.push.util.C31802u;
import com.vivo.push.util.C31806y;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.f.ai */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
final class C31681ai extends AbstractRunnableC31762s {
    @Override // com.vivo.push.AbstractRunnableC31762s
    /* renamed from: a */
    public final void mo127793a(AbstractC31808v abstractC31808v) throws PackageManager.NameNotFoundException {
        Context context = this.f121596a;
        if (context == null) {
            C31802u.m128151d("SendCommandTask", "SendCommandTask " + abstractC31808v + " ; mContext is Null");
            return;
        }
        if (abstractC31808v == null) {
            C31802u.m128151d("SendCommandTask", "SendCommandTask pushCommand is Null");
            return;
        }
        C31717b c31717bM128021a = C31776aa.m128021a(context, C31723a.m127910a().m127916f());
        int iM128167b = abstractC31808v.m128167b();
        if (iM128167b == 2009) {
            C31802u.m128141a(ClientConfigManagerImpl.getInstance(this.f121596a).isDebug());
            if (C31802u.m128147b()) {
                C31715m.m127857a();
                C31723a.m127910a().m127915e().mo127963e();
                C31784c c31784c = new C31784c();
                c31784c.m128081a(this.f121596a, "com.vivo.push_preferences.hybridapptoken_v1");
                c31784c.m128080a();
                C31784c c31784c2 = new C31784c();
                c31784c2.m128081a(this.f121596a, "com.vivo.push_preferences.appconfig_v1");
                c31784c2.m128080a();
                if (!C31715m.m127857a().m127888f()) {
                    ClientConfigManagerImpl.getInstance(this.f121596a).clearPush();
                }
            }
        } else if (iM128167b != 2011) {
            switch (iM128167b) {
                case 2002:
                case 2003:
                case 2004:
                case 2005:
                    if (c31717bM128021a == null || c31717bM128021a.m127908c()) {
                        C31715m.m127857a().m127875a(((C31622c) abstractC31808v).m127684f(), 1005);
                        break;
                    } else {
                        C31622c c31622c = (C31622c) abstractC31808v;
                        int iM128158a = C31806y.m128158a(c31622c);
                        if (iM128158a != 0) {
                            C31715m.m127857a().m127875a(c31622c.m127684f(), iM128158a);
                            return;
                        }
                    }
                    break;
            }
        } else {
            C31802u.m128141a(ClientConfigManagerImpl.getInstance(this.f121596a).isDebug(((C31642w) abstractC31808v).m127726d()));
        }
        if (c31717bM128021a == null) {
            C31802u.m128151d("SendCommandTask", "SendCommandTask " + abstractC31808v + " ; pushPkgInfo is Null");
            return;
        }
        String strM127901a = c31717bM128021a.m127901a();
        if (c31717bM128021a.m127908c()) {
            try {
                C31715m.m127857a().m127875a(((C31622c) abstractC31808v).m127684f(), 1004);
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            abstractC31808v = new C31624e();
            C31802u.m128151d("SendCommandTask", "SendCommandTask " + abstractC31808v + " ; pkgName is InBlackList ");
        }
        C31616a.m127669a(this.f121596a, strM127901a, abstractC31808v);
    }

    public C31681ai(AbstractC31808v abstractC31808v) {
        super(abstractC31808v);
    }
}
