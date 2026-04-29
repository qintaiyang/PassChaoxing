package com.chaoxing.mobile.group.viewmodel;

import ai.C0152e;
import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicBody;
import com.chaoxing.mobile.group.branch.TopicParseList;
import com.chaoxing.mobile.group.branch.TopicRecycleList;
import com.fanzhou.p294to.TData;
import de.C32518b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicRecycleViewModel extends AndroidViewModel {

    /* renamed from: a */
    public final C0152e f56834a;

    /* renamed from: a */
    public LiveData<TData<String>> m61690a(String bbsid) {
        return this.f56834a.m851a(bbsid);
    }

    /* renamed from: b */
    public LiveData<TData<String>> m61691b(String bbsid) {
        return this.f56834a.m852b(bbsid);
    }

    /* renamed from: c */
    public LiveData<TData<String>> m61692c(String bbsid) {
        return this.f56834a.m853c(bbsid);
    }

    /* renamed from: d */
    public LiveData<TData<String>> m61693d(String bbsid, String resourceIds) {
        return this.f56834a.m854d(bbsid, resourceIds);
    }

    /* renamed from: e */
    public LiveData<TData<String>> m61694e(String bbsid, String resourceIds) {
        return this.f56834a.m855e(bbsid, resourceIds);
    }

    /* renamed from: f */
    public LiveData<TData<String>> m61695f(String bbsid, String resourceIds) {
        return this.f56834a.m856f(bbsid, resourceIds);
    }

    /* renamed from: g */
    public LiveData<TData<String>> m61696g(String bbsid, String resourceIds) {
        return this.f56834a.m857g(bbsid, resourceIds);
    }

    /* renamed from: h */
    public LiveData<C32518b<TData<TopicRecycleList>>> m61697h(String bbsid, String lastValue) {
        return this.f56834a.m858h(bbsid, lastValue);
    }

    /* renamed from: i */
    public LiveData<TData<TopicParseList<Topic>>> m61698i(String bbsid, String lastValue) {
        return this.f56834a.m859j(bbsid, lastValue);
    }

    /* renamed from: j */
    public LiveData<TData<TopicParseList<Topic>>> m61699j(String bbsid, String lastValue) {
        return this.f56834a.m860k(bbsid, lastValue);
    }

    /* renamed from: k */
    public LiveData<TData<TopicBody>> m61700k(String resourceId, String bbsid) {
        return this.f56834a.m861l(resourceId, bbsid);
    }

    /* renamed from: l */
    public LiveData<C32518b<TData<TopicRecycleList>>> m61701l(String bbsid, String lastValue) {
        return this.f56834a.m862m(bbsid, lastValue);
    }

    /* renamed from: m */
    public LiveData<C32518b<TData<TopicRecycleList>>> m61702m(String bbsid, String lastValue) {
        return this.f56834a.m863n(bbsid, lastValue);
    }

    /* renamed from: n */
    public LiveData<TData<TopicParseList<Topic>>> m61703n(String bbsid, String lastValue) {
        return this.f56834a.m864o(bbsid, lastValue);
    }

    /* renamed from: o */
    public LiveData<TData<String>> m61704o(String bbsid, String resourceId) {
        return this.f56834a.m865p(bbsid, resourceId);
    }

    /* renamed from: p */
    public LiveData<TData<String>> m61705p(String bbsid, String resourceId) {
        return this.f56834a.m866q(bbsid, resourceId);
    }

    /* renamed from: q */
    public LiveData<TData<String>> m61706q(String bbsid, String resourceId) {
        return this.f56834a.m867r(bbsid, resourceId);
    }

    public TopicRecycleViewModel(@NonNull Application application) {
        super(application);
        this.f56834a = C0152e.m850i();
    }
}
