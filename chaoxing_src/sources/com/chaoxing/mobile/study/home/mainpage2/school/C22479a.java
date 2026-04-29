package com.chaoxing.mobile.study.home.mainpage2.school;

import androidx.lifecycle.Observer;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.study.home.mainpage2.school.C22479a;
import com.chaoxing.study.account.AccountManager;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import p821on.C38267j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22479a {

    /* renamed from: b */
    public static final C22479a f82942b = new C22479a();

    /* renamed from: a */
    public final List<a> f82943a = new CopyOnWriteArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage2.school.a$a */
    public interface a {
        /* renamed from: C7 */
        void mo89712C7();
    }

    /* renamed from: h */
    public static C22479a m89746h() {
        return f82942b;
    }

    /* renamed from: d */
    public void m89747d(a callback) {
        if (this.f82943a.contains(callback)) {
            return;
        }
        this.f82943a.add(callback);
    }

    /* renamed from: i */
    public final void m89751i() {
        if (this.f82943a.isEmpty()) {
            return;
        }
        Iterator<a> it = this.f82943a.iterator();
        while (it.hasNext()) {
            it.next().mo89712C7();
        }
    }

    /* renamed from: j */
    public void m89752j(a callback) {
        this.f82943a.remove(callback);
    }

    /* renamed from: a */
    public static /* synthetic */ void m89743a(C22479a c22479a, Boolean bool) {
        c22479a.getClass();
        if (bool.booleanValue()) {
            c22479a.m89751i();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m89744b(C22479a c22479a, Boolean bool) {
        c22479a.getClass();
        if (bool.booleanValue()) {
            c22479a.m89751i();
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m89745c(C22479a c22479a, Boolean bool) {
        c22479a.getClass();
        if (bool.booleanValue()) {
            c22479a.m89751i();
        }
    }

    /* renamed from: e */
    public void m89748e(Resource resource) {
        C38267j.m157998q(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid(), resource).observeForever(new Observer() { // from class: nn.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22479a.m89745c(this.f140349a, (Boolean) obj);
            }
        });
    }

    /* renamed from: f */
    public void m89749f() {
        C38267j.m157992k(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid()).observeForever(new Observer() { // from class: nn.b
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22479a.m89743a(this.f140350a, (Boolean) obj);
            }
        });
    }

    /* renamed from: g */
    public void m89750g(List<Resource> resourceList) {
        C38267j.m157994m(C8104e.m30969l().m30979m(), AccountManager.m97946E().m97969F().getPuid(), resourceList).observeForever(new Observer() { // from class: nn.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C22479a.m89744b(this.f140351a, (Boolean) obj);
            }
        });
    }
}
