package cn.fly.commons.p078c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.provider.C1286c;
import cn.fly.commons.C3387n;
import cn.fly.commons.p078c.AbstractC3335h;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C3479DH;

/* renamed from: cn.fly.commons.c.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C3338k extends AbstractC3335h {
    /* renamed from: a */
    private String m6628a(String str, String str2) {
        Bundle bundleM6630b = m6630b(str, str2);
        if (m6629a(bundleM6630b)) {
            return bundleM6630b.getString(C3387n.m6897a("002]bgba"));
        }
        if (bundleM6630b != null) {
            return bundleM6630b.getString(C3387n.m6897a("007Kbd9dNdgdgLbUch^d"));
        }
        return null;
    }

    @Override // cn.fly.commons.p078c.AbstractC3335h
    /* renamed from: b */
    public AbstractC3335h.b mo6597b() {
        AbstractC3335h.b bVar = new AbstractC3335h.b();
        bVar.f4925a = m6628a(C3387n.m6897a("007MchCdgDefdbccdj"), (String) null);
        return bVar;
    }

    public C3338k(Context context) {
        super(context);
    }

    /* renamed from: b */
    private Bundle m6630b(String str, String str2) {
        try {
            Uri uri = Uri.parse(C3387n.m6897a("036aCbi,cgdcgijjac@bj(cXbeddbg]bEbjbgbaAdcg+bg+g-caQj8bgba)dcg7bg=g8ca"));
            int oSVersionIntForFly = C3479DH.SyncMtd.getOSVersionIntForFly();
            if (oSVersionIntForFly < 17) {
                if (oSVersionIntForFly >= 11) {
                    return this.f4917a.getContentResolver().call(uri, str, str2, (Bundle) null);
                }
                return null;
            }
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f4917a.getContentResolver().acquireUnstableContentProviderClient(uri);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, str2, null);
            if (oSVersionIntForFly >= 24) {
                C1286c.m1759a(contentProviderClientAcquireUnstableContentProviderClient);
                return bundleCall;
            }
            contentProviderClientAcquireUnstableContentProviderClient.release();
            return bundleCall;
        } catch (Throwable th2) {
            FlyLog.getInstance().m7920d(th2);
            return null;
        }
    }

    /* renamed from: a */
    private boolean m6629a(Bundle bundle) {
        return bundle != null && bundle.getInt(C3387n.m6897a("004aJbiba6d"), -1) == 0;
    }
}
