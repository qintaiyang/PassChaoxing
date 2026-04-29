package com.chaoxing.mobile.fanya.p229ui;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.fanya.persistence.C12315i;
import com.fanzhou.loader.Result;
import de.C32518b;
import p1119yd.C41628a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateClassHelper implements LifecycleOwner {

    /* renamed from: a */
    public LifecycleRegistry f43852a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassHelper$a */
    public class C12801a implements Observer<C32518b<Result>> {

        /* renamed from: a */
        public final /* synthetic */ String f43853a;

        /* renamed from: b */
        public final /* synthetic */ String f43854b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC12802b f43855c;

        public C12801a(final String val$courseId, final String val$chatid, final InterfaceC12802b val$callback) {
            this.f43853a = val$courseId;
            this.f43854b = val$chatid;
            this.f43855c = val$callback;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> response) {
            if (response.m132376g()) {
                Result result = response.f125855c;
                if (result != null) {
                    if (result.getStatus() == 1 && (response.f125855c.getData() instanceof Clazz)) {
                        CreateClassHelper.this.m49529c(this.f43853a, this.f43854b, (Clazz) response.f125855c.getData(), this.f43855c);
                        return;
                    }
                    InterfaceC12802b interfaceC12802b = this.f43855c;
                    if (interfaceC12802b != null) {
                        interfaceC12802b.mo49533a(response.f125855c);
                        return;
                    }
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                Result result2 = new Result();
                result2.setMessage(C41628a.m168537a(response.f125856d));
                InterfaceC12802b interfaceC12802b2 = this.f43855c;
                if (interfaceC12802b2 != null) {
                    interfaceC12802b2.mo49533a(result2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.CreateClassHelper$b */
    public interface InterfaceC12802b {
        /* renamed from: a */
        void mo49533a(Result result);
    }

    /* renamed from: e */
    public void m49531e() {
        this.f43852a.markState(Lifecycle.State.DESTROYED);
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f43852a;
    }

    public CreateClassHelper() {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f43852a = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
    }

    /* renamed from: a */
    public static /* synthetic */ void m49527a(InterfaceC12802b interfaceC12802b, Clazz clazz, C32518b c32518b) {
        if (!c32518b.m132375f() && interfaceC12802b != null) {
            Result result = new Result();
            result.setStatus(1);
            result.setData(clazz);
            interfaceC12802b.mo49533a(result);
        }
    }

    /* renamed from: c */
    public final void m49529c(String courseId, String chatid, final Clazz clazz, final InterfaceC12802b callback) {
        C12315i.m47565A().m47591P(courseId, chatid, clazz.getId()).observe(this, new Observer() { // from class: com.chaoxing.mobile.fanya.ui.u0
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                CreateClassHelper.m49527a(callback, clazz, (C32518b) obj);
            }
        });
    }

    /* renamed from: d */
    public void m49530d(String courseId, String chatid, String className, InterfaceC12802b callback) {
        C12315i.m47565A().m47596p(courseId, chatid, className).observe(this, new C12801a(courseId, chatid, callback));
    }
}
