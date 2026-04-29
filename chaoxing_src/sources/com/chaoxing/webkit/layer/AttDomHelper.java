package com.chaoxing.webkit.layer;

import android.app.Application;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.widget.AbsoluteLayout;
import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.Transformations;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.webkit.layer.AttDomHelper;
import com.chaoxing.webkit.layer.WebContentObserver;
import com.chaoxing.webkit.layer.bean.AttDOMRect;
import com.chaoxing.webkit.layer.bean.AttDom;
import com.chaoxing.webkit.layer.bean.AttDomSize;
import com.chaoxing.webkit.layer.view.AttDomView;
import com.chaoxing.webkit.layer.view.AttVideoDomView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1063wv.C41243d;
import p525du.C32655a;
import p585fu.C33166b;
import p995up.C40551a;
import q50.InterfaceC39210l;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AttDomHelper implements LifecycleOwner {

    /* renamed from: h */
    public static final int f95508h = 15;

    /* renamed from: a */
    public Context f95509a;

    /* renamed from: b */
    public WebView f95510b;

    /* renamed from: c */
    public boolean f95511c;

    /* renamed from: d */
    public C25075p f95512d;

    /* renamed from: e */
    public C32655a f95513e;

    /* renamed from: f */
    public WebContentObserver f95514f;

    /* renamed from: g */
    public LifecycleRegistry f95515g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.AttDomHelper$a */
    public class C25046a implements InterfaceC39210l<List<AttDomView>, LiveData<List<AttDomView>>> {
        public C25046a() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveData<List<AttDomView>> invoke(final List<AttDomView> attDomViewList) {
            return Transformations.switchMap(AttDomHelper.this.m102707s(attDomViewList), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.i
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AttDomHelper.C25046a.m102712a(this.f95544a, attDomViewList, (Boolean) obj);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ LiveData m102712a(C25046a c25046a, List list, Boolean bool) {
            c25046a.getClass();
            if (bool.booleanValue()) {
                return AttDomHelper.this.m102708t(list);
            }
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(list);
            return mediatorLiveData;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.webkit.layer.AttDomHelper$b */
    public class C25047b implements InterfaceC39210l<List<AttDomView>, LiveData<List<AttDomView>>> {
        public C25047b() {
        }

        @Override // q50.InterfaceC39210l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public LiveData<List<AttDomView>> invoke(final List<AttDomView> attDomViewList) {
            return Transformations.switchMap(AttDomHelper.this.m102707s(attDomViewList), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.j
                @Override // q50.InterfaceC39210l
                public final Object invoke(Object obj) {
                    return AttDomHelper.C25047b.m102714a(this.f95546a, attDomViewList, (Boolean) obj);
                }
            });
        }

        /* renamed from: a */
        public static /* synthetic */ LiveData m102714a(C25047b c25047b, List list, Boolean bool) {
            c25047b.getClass();
            if (bool.booleanValue()) {
                return AttDomHelper.this.m102708t(list);
            }
            MediatorLiveData mediatorLiveData = new MediatorLiveData();
            mediatorLiveData.postValue(list);
            return mediatorLiveData;
        }
    }

    /* renamed from: c */
    public static /* synthetic */ List m102691c(C33166b c33166b) {
        if (c33166b == null || c33166b.m134761a() == null) {
            return new ArrayList();
        }
        boolean z11 = c33166b.m134762b() > 15;
        List<AttDomView> listM134761a = c33166b.m134761a();
        Iterator<AttDomView> it = listM134761a.iterator();
        while (it.hasNext()) {
            it.next().setup(z11);
        }
        return listM134761a;
    }

    /* renamed from: e */
    public static /* synthetic */ List m102693e(C33166b c33166b) {
        if (c33166b == null || c33166b.m134761a() == null) {
            return new ArrayList();
        }
        boolean z11 = c33166b.m134762b() > 15;
        List<AttDomView> listM134761a = c33166b.m134761a();
        Iterator<AttDomView> it = listM134761a.iterator();
        while (it.hasNext()) {
            it.next().setup(z11);
        }
        return listM134761a;
    }

    /* renamed from: g */
    public static /* synthetic */ void m102695g(AttDomHelper attDomHelper, List list) {
        if (attDomHelper.f95510b == null || list == null || list.isEmpty()) {
            return;
        }
        ArrayList<AttDomView> arrayList = new ArrayList();
        for (int i11 = 0; i11 < attDomHelper.f95510b.getChildCount(); i11++) {
            View childAt = attDomHelper.f95510b.getChildAt(i11);
            if (childAt instanceof AttDomView) {
                arrayList.add((AttDomView) childAt);
            }
        }
        for (AttDomView attDomView : arrayList) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    AttDom attDom = (AttDom) it.next();
                    if (attDomView.getAttId().equals(attDom.getAttId())) {
                        AttDOMRect domBounds = attDom.getDomBounds();
                        if (attDomView.m102827h(domBounds)) {
                            attDomView.setAttachmentBounds(domBounds);
                            attDomHelper.f95510b.updateViewLayout(attDomView, new AbsoluteLayout.LayoutParams(domBounds.getWidth(), domBounds.getHeight(), (int) domBounds.getX(), (int) domBounds.getY()));
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.lifecycle.LifecycleOwner
    @NonNull
    public Lifecycle getLifecycle() {
        return this.f95515g;
    }

    /* renamed from: j */
    public final LiveData<C33166b> m102698j(List<AttDom> domList) {
        AttDomView attDomViewM102824f;
        MutableLiveData mutableLiveData = new MutableLiveData();
        if (domList == null || domList.isEmpty()) {
            mutableLiveData.postValue(new C33166b());
            return mutableLiveData;
        }
        C33166b c33166b = new C33166b();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        for (AttDom attDom : domList) {
            try {
                attDomViewM102824f = AttDomView.m102823e(this.f95509a, attDom);
            } catch (Exception unused) {
                attDomViewM102824f = AttDomView.m102824f(this.f95509a, attDom);
            }
            arrayList.add(attDomViewM102824f);
            if (attDomViewM102824f.m102828i()) {
                i11++;
            }
        }
        c33166b.m134763c(arrayList);
        c33166b.m134764d(i11);
        mutableLiveData.postValue(c33166b);
        return mutableLiveData;
    }

    /* renamed from: k */
    public void m102699k(final String content, final ValueCallback<String> valueCallback) {
        if (this.f95510b == null) {
            this.f95511c = false;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(content);
                return;
            }
            return;
        }
        if (!C40551a.m164958a(C8104e.m30969l().m30979m())) {
            C25070k.m102738c().m102741d(this.f95510b).observe(this, new Observer() { // from class: com.chaoxing.webkit.layer.h
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    AttDomHelper.m102694f(this.f95541a, content, valueCallback, (Boolean) obj);
                }
            });
            return;
        }
        this.f95511c = false;
        if (valueCallback != null) {
            valueCallback.onReceiveValue(content);
        }
    }

    /* renamed from: n */
    public void m102702n() {
        this.f95515g.markState(Lifecycle.State.DESTROYED);
        this.f95512d.m102760f();
    }

    /* renamed from: q */
    public C25075p m102705q() {
        return this.f95512d;
    }

    /* renamed from: r */
    public boolean m102706r() {
        return this.f95511c;
    }

    /* renamed from: u */
    public void m102709u() {
        WebContentObserver webContentObserver = this.f95514f;
        if (webContentObserver != null) {
            webContentObserver.m102725j();
        }
    }

    /* renamed from: v */
    public void m102710v() {
        WebContentObserver webContentObserver = this.f95514f;
        if (webContentObserver != null) {
            webContentObserver.m102726k();
        }
    }

    /* renamed from: w */
    public void m102711w() {
        WebView webView = this.f95510b;
        if (webView == null || webView.getChildCount() <= 0) {
            return;
        }
        C25070k.m102738c().m102742e(this.f95510b).observe(this, new Observer() { // from class: com.chaoxing.webkit.layer.f
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                AttDomHelper.m102695g(this.f95540a, (List) obj);
            }
        });
    }

    public AttDomHelper(Context context, WebView webView) {
        LifecycleRegistry lifecycleRegistry = new LifecycleRegistry(this);
        this.f95515g = lifecycleRegistry;
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        this.f95509a = context;
        this.f95510b = webView;
        this.f95512d = new C25075p();
        this.f95513e = new C32655a();
        WebContentObserver webContentObserver = new WebContentObserver(this, webView);
        this.f95514f = webContentObserver;
        webContentObserver.m102724i(new WebContentObserver.InterfaceC25054a() { // from class: com.chaoxing.webkit.layer.c
            @Override // com.chaoxing.webkit.layer.WebContentObserver.InterfaceC25054a
            /* renamed from: a */
            public final void mo102727a() {
                this.f95535a.m102711w();
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ List m102689a(List list, List list2) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AttDomView attDomView = (AttDomView) it.next();
            Iterator it2 = list2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    AttDom attDom = (AttDom) it2.next();
                    if (attDomView.getAttId().equals(attDom.getAttId())) {
                        attDomView.setAttachmentBounds(attDom.getDomBounds());
                        break;
                    }
                }
            }
        }
        return list;
    }

    /* renamed from: f */
    public static /* synthetic */ void m102694f(AttDomHelper attDomHelper, String str, ValueCallback valueCallback, Boolean bool) {
        boolean z11;
        attDomHelper.getClass();
        if (Boolean.TRUE == bool) {
            z11 = true;
        } else {
            z11 = false;
        }
        attDomHelper.f95511c = z11;
        if (z11) {
            str = attDomHelper.f95513e.mo132782b(str);
        }
        if (valueCallback != null) {
            valueCallback.onReceiveValue(str);
        }
    }

    /* renamed from: l */
    public final LiveData<List<AttDomView>> m102700l() {
        return Transformations.switchMap(C25070k.m102738c().m102743f(this.f95510b), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.e
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Transformations.map(this.f95539a.m102698j((List) obj), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.d
                    @Override // q50.InterfaceC39210l
                    public final Object invoke(Object obj2) {
                        return AttDomHelper.m102691c((C33166b) obj2);
                    }
                });
            }
        });
    }

    /* renamed from: m */
    public final LiveData<List<AttDomView>> m102701m(String json) {
        LiveData<List<AttDom>> liveDataM102740b;
        if (TextUtils.isEmpty(json)) {
            liveDataM102740b = C25070k.m102738c().m102743f(this.f95510b);
        } else {
            liveDataM102740b = C25070k.m102738c().m102740b(json);
        }
        return Transformations.switchMap(liveDataM102740b, new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.a
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return Transformations.map(this.f95530a.m102698j((List) obj), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.g
                    @Override // q50.InterfaceC39210l
                    public final Object invoke(Object obj2) {
                        return AttDomHelper.m102693e((C33166b) obj2);
                    }
                });
            }
        });
    }

    /* renamed from: o */
    public LiveData<List<AttDomView>> m102703o() {
        return Transformations.switchMap(m102700l(), new C25046a());
    }

    /* renamed from: p */
    public LiveData<List<AttDomView>> m102704p(String json) {
        return Transformations.switchMap(m102701m(json), new C25047b());
    }

    /* renamed from: s */
    public final LiveData<Boolean> m102707s(List<AttDomView> attDomViewList) {
        Application applicationM30979m = C8104e.m30969l().m30979m();
        ArrayList arrayList = new ArrayList();
        for (AttDomView attDomView : attDomViewList) {
            if (attDomView.getAttachmentView() instanceof AttVideoDomView) {
                AttVideoDomView attVideoDomView = (AttVideoDomView) attDomView.getAttachmentView();
                if (attVideoDomView.m102836i() && attVideoDomView.getVideoWidth() > 0) {
                    arrayList.add(AttDomSize.create(attDomView.getAttId(), (int) C6514d.m23593b(applicationM30979m, (int) Math.ceil(attVideoDomView.getVideoWidth() * 1.5d))));
                }
            } else {
                attDomView.m102829j();
                arrayList.add(AttDomSize.create(attDomView.getAttId(), (int) C6514d.m23593b(applicationM30979m, attDomView.getMeasuredHeight())));
            }
        }
        if (arrayList.isEmpty()) {
            MutableLiveData mutableLiveData = new MutableLiveData();
            mutableLiveData.postValue(Boolean.FALSE);
            return mutableLiveData;
        }
        return C25070k.m102738c().m102739a(this.f95510b, C41243d.m166798a().m107913D(arrayList));
    }

    /* renamed from: t */
    public final LiveData<List<AttDomView>> m102708t(final List<AttDomView> attDomViewList) {
        return Transformations.map(C25070k.m102738c().m102742e(this.f95510b), new InterfaceC39210l() { // from class: com.chaoxing.webkit.layer.b
            @Override // q50.InterfaceC39210l
            public final Object invoke(Object obj) {
                return AttDomHelper.m102689a(attDomViewList, (List) obj);
            }
        });
    }
}
