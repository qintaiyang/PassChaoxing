package cn.fly.commons.p045c;

import android.content.ContentProviderClient;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import androidx.core.provider.C1091c;
import cn.fly.commons.C2871n;
import cn.fly.commons.p045c.AbstractC2819h;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.C2963DH;

/* renamed from: cn.fly.commons.c.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public class C2822k extends AbstractC2819h {
    /* renamed from: a */
    private String m3337a(String str, String str2) {
        Bundle bundleM3339b = m3339b(str, str2);
        if (m3338a(bundleM3339b)) {
            return bundleM3339b.getString(C2871n.m3606a("002]bgba"));
        }
        if (bundleM3339b != null) {
            return bundleM3339b.getString(C2871n.m3606a("007Kbd9dNdgdgLbUch^d"));
        }
        return null;
    }

    @Override // cn.fly.commons.p045c.AbstractC2819h
    /* renamed from: b */
    public AbstractC2819h.b mo3306b() {
        AbstractC2819h.b bVar = new AbstractC2819h.b();
        bVar.f3218a = m3337a(C2871n.m3606a("007MchCdgDefdbccdj"), (String) null);
        return bVar;
    }

    public C2822k(Context context) {
        super(context);
    }

    /* renamed from: b */
    private Bundle m3339b(String str, String str2) {
        try {
            Uri uri = Uri.parse(C2871n.m3606a("036aCbi,cgdcgijjac@bj(cXbeddbg]bEbjbgbaAdcg+bg+g-caQj8bgba)dcg7bg=g8ca"));
            int oSVersionIntForFly = C2963DH.SyncMtd.getOSVersionIntForFly();
            if (oSVersionIntForFly < 17) {
                if (oSVersionIntForFly >= 11) {
                    return this.f3210a.getContentResolver().call(uri, str, str2, (Bundle) null);
                }
                return null;
            }
            ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = this.f3210a.getContentResolver().acquireUnstableContentProviderClient(uri);
            Bundle bundleCall = contentProviderClientAcquireUnstableContentProviderClient.call(str, str2, null);
            if (oSVersionIntForFly >= 24) {
                C1091c.m823a(contentProviderClientAcquireUnstableContentProviderClient);
                return bundleCall;
            }
            contentProviderClientAcquireUnstableContentProviderClient.release();
            return bundleCall;
        } catch (Throwable th) {
            FlyLog.getInstance().m4629d(th);
            return null;
        }
    }

    /* renamed from: a */
    private boolean m3338a(Bundle bundle) {
        return bundle != null && bundle.getInt(C2871n.m3606a("004aJbiba6d"), -1) == 0;
    }
}
