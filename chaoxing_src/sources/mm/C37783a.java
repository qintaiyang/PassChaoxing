package mm;

import android.app.Activity;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import androidx.core.app.AlarmManagerCompat;
import androidx.core.app.NotificationCompat;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.InterfaceC8103d;
import com.chaoxing.mobile.study.app.AntiAddictionStateReceive;
import p887qj.C39292a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: mm.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C37783a {

    /* renamed from: c */
    public static final int f139479c = 41129;

    /* renamed from: a */
    public long f139480a;

    /* renamed from: b */
    public InterfaceC8103d f139481b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mm.a$a */
    public class a implements InterfaceC8103d {
        public a() {
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            try {
                C37783a.this.m155431e(activity);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: b */
        public void mo4565b(Activity activity) {
            try {
                C37783a.this.m155433g(activity);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }

        @Override // com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: c */
        public void mo4566c(Activity activity) {
            try {
                C37783a.this.m155431e(activity);
            } catch (Throwable th2) {
                th2.printStackTrace();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: mm.a$b */
    public static class b {

        /* renamed from: a */
        public static final C37783a f139483a = new C37783a(null);
    }

    public /* synthetic */ C37783a(a aVar) {
        this();
    }

    public C37783a() {
        this.f139480a = SystemClock.elapsedRealtime();
        this.f139481b = new a();
    }

    /* renamed from: c */
    public final PendingIntent m155429c(Context context) {
        return PendingIntent.getBroadcast(context.getApplicationContext(), f139479c, new Intent(context, (Class<?>) AntiAddictionStateReceive.class), 268435456);
    }

    /* renamed from: d */
    public long m155430d() {
        if (this.f139480a <= 0) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.f139480a;
    }

    /* renamed from: g */
    public void m155433g(Context context) {
        this.f139480a = 0L;
        ((AlarmManager) context.getApplicationContext().getSystemService(NotificationCompat.CATEGORY_ALARM)).cancel(m155429c(context));
    }

    /* renamed from: b */
    public static C37783a m155428b() {
        return b.f139483a;
    }

    /* renamed from: e */
    public final void m155431e(Context context) {
        m155433g(context);
        if (C39292a.m159901a().m159902b(context)) {
            long jM159903c = C39292a.m159901a().m159903c(context);
            if (jM159903c <= 0) {
                return;
            }
            this.f139480a = SystemClock.elapsedRealtime();
            AlarmManagerCompat.setExactAndAllowWhileIdle((AlarmManager) context.getApplicationContext().getSystemService(NotificationCompat.CATEGORY_ALARM), 2, SystemClock.elapsedRealtime() + jM159903c, m155429c(context));
        }
    }

    /* renamed from: f */
    public void m155432f() {
        C8104e.m30969l().m30971d(this.f139481b);
    }
}
