package ug;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import androidx.annotation.NonNull;
import com.chaoxing.mobile.datamigration.DataMigrationActivity;
import com.chaoxing.mobile.datamigration.courseplayer.C12036b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Semaphore;
import p1049wg.C41202a;
import p1085xg.C41404a;
import p1121yg.C41633b;
import vg.C40734a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ug.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C40507a {

    /* renamed from: a */
    public static final ArrayList<AbstractC40514h> f147860a;

    /* renamed from: b */
    public static final Semaphore f147861b;

    /* renamed from: c */
    public static boolean m164900c(Context context) throws PackageManager.NameNotFoundException {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
            return packageInfo.firstInstallTime == packageInfo.lastUpdateTime;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return false;
        }
    }

    static {
        ArrayList<AbstractC40514h> arrayList = new ArrayList<>();
        f147860a = arrayList;
        arrayList.add(new C40734a());
        arrayList.add(new C41404a());
        arrayList.add(new C41202a());
        arrayList.add(new C41633b());
        arrayList.add(new C12036b());
        f147861b = new Semaphore(1);
    }

    /* renamed from: a */
    public static void m164898a(@NonNull Context context) throws InterruptedException {
        try {
            f147861b.acquire();
            synchronized (C40507a.class) {
                try {
                    Iterator<AbstractC40514h> it = f147860a.iterator();
                    while (it.hasNext()) {
                        it.next().mo46394b(context);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } catch (InterruptedException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: d */
    public static void m164901d(Activity activity) {
        activity.startActivity(new Intent(activity, (Class<?>) DataMigrationActivity.class));
    }

    /* renamed from: b */
    public static boolean m164899b(@NonNull Context context) throws PackageManager.NameNotFoundException {
        boolean zM164900c = m164900c(context);
        Iterator<AbstractC40514h> it = f147860a.iterator();
        while (it.hasNext()) {
            AbstractC40514h next = it.next();
            if (!next.m164907d(context)) {
                if (zM164900c) {
                    next.m164909f(context, next.f147871b);
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: e */
    public static void m164902e(Activity activity) {
        if (m164899b(activity)) {
            m164901d(activity);
        }
    }
}
