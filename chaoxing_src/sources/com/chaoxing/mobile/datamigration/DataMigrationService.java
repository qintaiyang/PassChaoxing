package com.chaoxing.mobile.datamigration;

import android.app.Service;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import androidx.annotation.Nullable;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Semaphore;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import ug.AbstractC40513g;
import ug.AbstractC40514h;
import ug.C40507a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DataMigrationService extends Service {

    /* renamed from: b */
    public static MediatorLiveData<Integer> f41395b = new MediatorLiveData<>();

    /* renamed from: c */
    public static final Semaphore f41396c = new Semaphore(1);

    /* renamed from: a */
    public BinderC12034b f41397a = new BinderC12034b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.datamigration.DataMigrationService$a */
    public class C12033a implements InterfaceC40498c<Void> {
        public C12033a() {
        }

        /* renamed from: a */
        public Void m46390a() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                DataMigrationService.f41396c.acquire();
                C40507a.m164898a(DataMigrationService.this.getApplicationContext());
                ArrayList<AbstractC40514h> arrayList = new ArrayList();
                arrayList.addAll(C40507a.f147860a);
                Iterator it = arrayList.iterator();
                int size = 0;
                while (it.hasNext()) {
                    size += ((AbstractC40514h) it.next()).m164906c().size();
                }
                int size2 = 0;
                for (AbstractC40514h abstractC40514h : arrayList) {
                    List<AbstractC40513g> listM164906c = abstractC40514h.m164906c();
                    for (int i11 = 0; i11 < listM164906c.size(); i11++) {
                        try {
                            size2++;
                            AbstractC40513g abstractC40513g = listM164906c.get(i11);
                            if (!abstractC40514h.m164908e(DataMigrationService.this.getApplicationContext(), abstractC40513g.f147867a)) {
                                abstractC40513g.mo46393c(abstractC40514h);
                            }
                            DataMigrationService.f41395b.postValue(Integer.valueOf(DataMigrationService.this.m46388e(size2, size)));
                        } catch (Throwable th2) {
                            th2.printStackTrace();
                            size2 = ((size2 - i11) - 1) + listM164906c.size();
                            DataMigrationService.f41395b.postValue(Integer.valueOf(DataMigrationService.this.m46388e(size2, size)));
                        }
                    }
                }
            } catch (InterruptedException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() throws InterruptedException {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM46390a = m46390a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM46390a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.datamigration.DataMigrationService$b */
    public class BinderC12034b extends Binder {
        public BinderC12034b() {
        }

        /* renamed from: b */
        public void m46392b() {
            DataMigrationService.this.m46389f();
        }

        /* renamed from: a */
        public LiveData<Integer> m46391a() {
            return DataMigrationService.f41395b;
        }
    }

    /* renamed from: e */
    public final int m46388e(int count, int totalCount) {
        return (int) Math.ceil((count / totalCount) * 100.0f);
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        return this.f41397a;
    }

    /* renamed from: f */
    public final void m46389f() {
        C40496a.m164887c().mo31222a(new C12033a()).execute();
    }
}
