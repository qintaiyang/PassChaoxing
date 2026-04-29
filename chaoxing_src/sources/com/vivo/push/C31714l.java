package com.vivo.push;

import android.content.Intent;
import com.vivo.push.p481b.C31628i;
import com.vivo.push.p481b.C31629j;
import com.vivo.push.p481b.C31630k;
import com.vivo.push.p481b.C31631l;
import com.vivo.push.p481b.C31632m;
import com.vivo.push.p481b.C31633n;
import com.vivo.push.p481b.C31634o;
import com.vivo.push.p481b.C31635p;
import com.vivo.push.p481b.C31636q;
import com.vivo.push.p481b.C31637r;
import com.vivo.push.p481b.C31639t;
import com.vivo.push.p481b.C31640u;
import com.vivo.push.p486f.AbstractC31673aa;
import com.vivo.push.p486f.C31680ah;
import com.vivo.push.util.C31802u;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.vivo.push.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes9.dex */
public final class C31714l implements IPushClientFactory {

    /* renamed from: a */
    private C31680ah f121478a = new C31680ah();

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractC31808v createReceiverCommand(Intent intent) {
        AbstractC31808v c31640u;
        AbstractC31808v c31639t;
        int intExtra = intent.getIntExtra("command", -1);
        if (intExtra < 0) {
            intExtra = intent.getIntExtra("method", -1);
        }
        if (intExtra == 20) {
            c31640u = new C31640u();
        } else if (intExtra != 2016) {
            switch (intExtra) {
                case 1:
                case 2:
                    c31639t = new C31639t(intExtra);
                    c31640u = c31639t;
                    break;
                case 3:
                    c31640u = new C31634o();
                    break;
                case 4:
                    c31640u = new C31636q();
                    break;
                case 5:
                    c31640u = new C31635p();
                    break;
                case 6:
                    c31640u = new C31637r();
                    break;
                case 7:
                    c31640u = new C31633n();
                    break;
                case 8:
                    c31640u = new C31632m();
                    break;
                case 9:
                    c31640u = new C31630k();
                    break;
                case 10:
                case 11:
                    c31639t = new C31628i(intExtra);
                    c31640u = c31639t;
                    break;
                case 12:
                    c31640u = new C31629j();
                    break;
                default:
                    c31640u = null;
                    break;
            }
        } else {
            c31640u = new C31631l();
        }
        if (c31640u != null) {
            C31653d c31653dM127752a = C31653d.m127752a(intent);
            if (c31653dM127752a == null) {
                C31802u.m128143b("PushCommand", "bundleWapper is null");
                return c31640u;
            }
            c31640u.m128169b(c31653dM127752a);
        }
        return c31640u;
    }

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractC31673aa createReceiveTask(AbstractC31808v abstractC31808v) {
        return C31680ah.m127804b(abstractC31808v);
    }

    @Override // com.vivo.push.IPushClientFactory
    public final AbstractRunnableC31762s createTask(AbstractC31808v abstractC31808v) {
        return C31680ah.m127803a(abstractC31808v);
    }
}
