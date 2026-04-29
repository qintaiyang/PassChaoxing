package p968ts;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import androidx.core.content.ContextCompat;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.app.C8115p;
import com.chaoxing.study.screencast.ClassCastScreenManager;
import com.chaoxing.study.screencast.websocket.ScreenCastService;
import io.reactivex.AbstractC34821j;
import io.reactivex.processors.PublishProcessor;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ts.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C40349c {

    /* renamed from: d */
    public static final String f147020d = "c";

    /* renamed from: e */
    public static volatile C40349c f147021e;

    /* renamed from: b */
    public boolean f147023b;

    /* renamed from: a */
    public PublishProcessor<Object> f147022a = PublishProcessor.m138626m();

    /* renamed from: c */
    public C8115p f147024c = new a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: ts.c$a */
    public class a extends C8115p {
        public a() {
        }

        @Override // com.chaoxing.library.app.C8115p, com.chaoxing.library.app.InterfaceC8103d
        /* renamed from: a */
        public void mo4564a(Activity activity) {
            if (ClassCastScreenManager.m101093h().m101129m() == 1 && !C40349c.this.f147023b) {
                C40349c.this.m163843i(C8104e.m30969l().m30979m());
            }
        }
    }

    /* renamed from: b */
    public static C40349c m163836b() {
        if (f147021e == null) {
            synchronized (C40349c.class) {
                try {
                    if (f147021e == null) {
                        f147021e = new C40349c();
                    }
                } finally {
                }
            }
        }
        return f147021e;
    }

    /* renamed from: c */
    public boolean m163837c() {
        return this.f147023b;
    }

    /* renamed from: e */
    public AbstractC34821j<Object> m163839e() {
        return this.f147022a.onBackpressureBuffer().share();
    }

    /* renamed from: f */
    public void m163840f(Object obj) {
        if (obj != null) {
            if (this.f147022a.mo138596i() && this.f147023b) {
                this.f147022a.onNext(obj);
            } else {
                m163843i(C8104e.m30969l().m30979m());
            }
        }
    }

    /* renamed from: g */
    public void m163841g(int i11) {
        if (i11 <= 0 || (this.f147022a.mo138596i() && this.f147023b)) {
            this.f147022a.onNext(Integer.valueOf(i11));
        } else {
            m163843i(C8104e.m30969l().m30979m());
        }
    }

    /* renamed from: h */
    public void m163842h(boolean z11) {
        this.f147023b = z11;
    }

    /* renamed from: i */
    public void m163843i(Context context) {
        ContextCompat.startForegroundService(context, new Intent(context.getApplicationContext(), (Class<?>) ScreenCastService.class));
        C8104e.m30969l().m30971d(this.f147024c);
    }

    /* renamed from: d */
    public final boolean m163838d() {
        Iterator<ActivityManager.RunningServiceInfo> it = ((ActivityManager) C8104e.m30969l().m30979m().getSystemService("activity")).getRunningServices(1000).iterator();
        while (it.hasNext()) {
            if (ScreenCastService.class.getName().equals(it.next().service.getClassName())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: j */
    public void m163844j(Context context) {
        C8104e.m30969l().m30988v(this.f147024c);
        if (m163838d()) {
            context.getApplicationContext().stopService(new Intent(context.getApplicationContext(), (Class<?>) ScreenCastService.class));
        }
    }
}
