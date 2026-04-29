package gr;

import android.database.ContentObserver;
import android.os.Handler;
import android.provider.Settings;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.chaoxing.core.util.C6774c;
import com.chaoxing.library.app.C8104e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: gr.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C33387g {

    /* renamed from: a */
    public MediatorLiveData<Boolean> f127980a = new MediatorLiveData<>();

    /* renamed from: b */
    public ContentObserver f127981b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: gr.g$a */
    public class a extends ContentObserver {
        public a(Handler handler) {
            super(handler);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean selfChange) {
            C33387g.this.f127980a.postValue(Boolean.TRUE);
        }
    }

    /* renamed from: b */
    public void m135294b() {
        try {
            if (this.f127981b != null) {
                C8104e.m30969l().m30979m().getContentResolver().unregisterContentObserver(this.f127981b);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: c */
    public LiveData<Boolean> m135295c() {
        return this.f127980a;
    }

    /* renamed from: d */
    public void m135296d() {
        if (this.f127981b == null) {
            this.f127981b = new a(new Handler());
        }
        try {
            C8104e.m30969l().m30979m().getContentResolver().registerContentObserver(Settings.System.getUriFor(C6774c.f20997b), true, this.f127981b);
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }
}
