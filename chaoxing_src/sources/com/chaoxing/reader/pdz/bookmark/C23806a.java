package com.chaoxing.reader.pdz.bookmark;

import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import cr.C32293b;
import java.util.List;
import p929rq.C39596d;
import p929rq.C39599g;
import p949sq.AbstractC40082a;
import p949sq.C40084c;
import p949sq.C40086e;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.reader.pdz.bookmark.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C23806a extends AbstractC40082a {

    /* renamed from: e */
    public final C32293b f89156e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.reader.pdz.bookmark.a$a */
    public class a extends C40084c.e<List<C39596d>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f89157a;

        public a(final MutableLiveData val$liveData) {
            this.f89157a = val$liveData;
        }

        @Override // p949sq.C40084c.e
        /* renamed from: c */
        public void mo96467c(Throwable e11) {
            this.f89157a.postValue(C40086e.m162957c(e11.getMessage()));
        }

        @Override // p949sq.C40084c.e
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<C39596d> mo96465a() throws Exception {
            return C23806a.this.f89156e.m131633e(C23806a.this.f146078a.m160736r());
        }

        @Override // p949sq.C40084c.e
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public void mo96466b(List<C39596d> list) {
            this.f89157a.postValue(C40086e.m162960f(list));
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.reader.pdz.bookmark.a$b */
    public class b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ C39596d val$bookMark;

        public b(final C39596d val$bookMark) {
            this.val$bookMark = val$bookMark;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C32293b c32293b = C23806a.this.f89156e;
            C39596d c39596d = this.val$bookMark;
            c32293b.m131636h(c39596d.f143701a, c39596d.f143703c, c39596d.f143704d);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* renamed from: f */
    public boolean m96481f(C39596d mark) {
        return !TextUtils.isEmpty(mark.f143701a) && this.f89156e.m131635g(mark.f143701a, mark.f143702b, mark.f143703c, mark.f143704d) > 0;
    }

    /* renamed from: g */
    public boolean m96482g(C39596d bookMark) {
        if (TextUtils.isEmpty(bookMark.f143701a)) {
            return false;
        }
        return this.f89156e.m131629a(bookMark.f143701a, bookMark.f143703c, bookMark.f143704d);
    }

    /* renamed from: h */
    public C39596d m96483h(String ssId) {
        return this.f89156e.m131634f(ssId);
    }

    /* renamed from: i */
    public boolean m96484i(C39596d bookMark) {
        if (TextUtils.isEmpty(bookMark.f143701a)) {
            return false;
        }
        return this.f89156e.m131631c(bookMark.f143701a, bookMark.f143703c, bookMark.f143704d);
    }

    /* renamed from: j */
    public LiveData<C40086e> m96485j() {
        MutableLiveData mutableLiveData = new MutableLiveData();
        this.f146079b.m162946d(new a(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: k */
    public void m96486k(final C39596d bookMark) {
        new Thread(new b(bookMark)).start();
    }

    public C23806a(C39599g bookStorage) {
        super(bookStorage);
        this.f89156e = new C32293b();
    }
}
