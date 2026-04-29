package cn.fly.commons.p030c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.provider.C1090c;
import cn.fly.commons.C2788n;
import cn.fly.commons.p030c.AbstractC2736h;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;

/* renamed from: cn.fly.commons.c.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2739k extends AbstractC2736h {
    /* renamed from: a */
    private String m3058a(String str, String str2) {
        Bundle bundleM3060b = m3060b(str, str2);
        if (m3059a(bundleM3060b)) {
            return bundleM3060b.getString(C2788n.m3334a("002]bgba"));
        }
        if (bundleM3060b != null) {
            return bundleM3060b.getString(C2788n.m3334a("007Kbd9dNdgdgLbUch^d"));
        }
        return null;
    }

    @Override // cn.fly.commons.p030c.AbstractC2736h
    /* renamed from: b */
    public AbstractC2736h.b mo3027b() {
        AbstractC2736h.b bVar = new AbstractC2736h.b();
        bVar.f2976a = m3058a(C2788n.m3334a("007MchCdgDefdbccdj"), (String) null);
        return bVar;
    }

    public C2739k(Context context) {
        super(context);
    }

    /* renamed from: b */
    private Bundle m3060b(String str, String str2) {
        try {
            Uri uri = Uri.parse(C2788n.m3334a("036aCbi,cgdcgijjac@bj(cXbeddbg]bEbjbgbaAdcg+bg+g-caQj8bgba)dcg7bg=g8ca"));
            int oSVersionIntForFly = DH.SyncMtd.getOSVersionIntForFly();
            if (oSVersionIntForFly < 17) {
                if (oSVersionIntForFly >= 11) {
                    return this.f2968a.getContentResolver().call(uri, str, str2, (Bundle) null);
                }
                return null;
            }
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f2968a.getContentResolver().acquireUnstableContentProviderClient(uri);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, str2, null);
            if (oSVersionIntForFly >= 24) {
                C1090c.m823a(contentProviderClientAcquireUnstableContentProviderClient);
                return bundleCall;
            }
            contentProviderClientAcquireUnstableContentProviderClient.release();
            return bundleCall;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    /* renamed from: a */
    private boolean m3059a(Bundle bundle) {
        return bundle != null && bundle.getInt(C2788n.m3334a("004aJbiba6d"), -1) == 0;
    }
}
