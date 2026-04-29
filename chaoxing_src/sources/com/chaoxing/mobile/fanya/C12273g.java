package com.chaoxing.mobile.fanya;

import android.content.Context;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCount;
import com.chaoxing.mobile.course.persistence.p224db.TaskRedCountDatabase;
import com.chaoxing.study.account.AccountManager;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import o40.C38092b;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12273g {

    /* renamed from: a */
    public TaskRedCountDatabase f42192a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.g$a */
    public class a implements InterfaceC39432g<Boolean> {
        public a() {
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.g$b */
    public class b implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ TaskRedCount f42194a;

        public b(final TaskRedCount val$taskRedCount) {
            this.f42194a = val$taskRedCount;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            C12273g.this.f42192a.mo44409i().mo44426a(this.f42194a);
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* renamed from: c */
    public void m47379c(String activeId, String puid) {
        TaskRedCount taskRedCount = new TaskRedCount();
        taskRedCount.setAid(activeId);
        taskRedCount.setPuid(AccountManager.m97946E().m97969F().getPuid());
        taskRedCount.setRead(1);
        AbstractC34882z.create(new b(taskRedCount)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new a());
    }

    public C12273g(Context context) {
        this.f42192a = TaskRedCountDatabase.m44408h(context.getApplicationContext());
    }

    /* renamed from: b */
    public void m47378b(String puid, int noticeId) {
    }
}
