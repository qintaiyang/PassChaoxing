package com.chaoxing.mobile.note.manager;

import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.common.C10880b;
import com.chaoxing.mobile.group.DynamicDataInfo;
import com.chaoxing.mobile.group.DynamicRecommend;
import com.chaoxing.mobile.group.TDynamicRecommendData;
import com.chaoxing.mobile.note.DataDynamicListLoader;
import com.chaoxing.mobile.note.bean.TDataDynamicList;
import com.chaoxing.mobile.note.dao.C17331c;
import com.chaoxing.mobile.note.p238ui.ShareDynamicListFragmentNew;
import com.fanzhou.p294to.TDynamicList;
import com.google.gson.JsonSyntaxException;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import p1063wv.C41243d;
import p961t9.C40262a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.manager.g */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C17365g extends C10880b {

    /* renamed from: c */
    public static C17365g f62201c;

    /* renamed from: b */
    public C17331c f62202b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.g$a */
    public class a implements InterfaceC40499d<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC40499d f62203a;

        public a(final InterfaceC40499d val$jobCallback) {
            this.f62203a = val$jobCallback;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataDynamicList<DynamicDataInfo> dynamicList) {
            InterfaceC40499d interfaceC40499d = this.f62203a;
            if (interfaceC40499d != null) {
                interfaceC40499d.onComplete(dynamicList);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.g$b */
    public class b implements InterfaceC40498c<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f62205a;

        /* renamed from: b */
        public final /* synthetic */ String f62206b;

        /* renamed from: c */
        public final /* synthetic */ String f62207c;

        /* renamed from: d */
        public final /* synthetic */ int f62208d;

        public b(final int val$dynamicType, final String val$groupId, final String val$puids, final int val$page) {
            this.f62205a = val$dynamicType;
            this.f62206b = val$groupId;
            this.f62207c = val$puids;
            this.f62208d = val$page;
        }

        /* renamed from: a */
        public TDataDynamicList<DynamicDataInfo> m67509a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM67142k = C17365g.this.f62202b.m67142k(this.f62205a, this.f62206b, this.f62207c, this.f62208d);
            TDynamicRecommendData<DynamicRecommend> tDynamicRecommendData = null;
            if (!TextUtils.isEmpty(strM67142k)) {
                TDataDynamicList<DynamicDataInfo> tDataDynamicList = (TDataDynamicList) C41243d.m166798a().m107936s(strM67142k, DataDynamicListLoader.type(TDataDynamicList.class, DynamicDataInfo.class));
                if (tDataDynamicList.getData() == null) {
                    tDataDynamicList.setData(new TDynamicList<>());
                }
                if (tDataDynamicList.getData().getList() == null) {
                    tDataDynamicList.getData().setList(new ArrayList());
                }
                if (this.f62205a == 1 && this.f62208d == 1 && !tDataDynamicList.getData().getList().isEmpty()) {
                    String strM67142k2 = C17365g.this.f62202b.m67142k(ShareDynamicListFragmentNew.f65358d2, ShareDynamicListFragmentNew.f65357c2, this.f62207c, this.f62208d);
                    if (!TextUtils.isEmpty(strM67142k2)) {
                        try {
                            tDynamicRecommendData = (TDynamicRecommendData) C40262a.m163449b(strM67142k2, C17365g.m67504f(TDynamicRecommendData.class, DynamicRecommend.class));
                        } catch (JsonSyntaxException e11) {
                            e11.printStackTrace();
                            C17365g.this.f62202b.m67141j(ShareDynamicListFragmentNew.f65358d2, ShareDynamicListFragmentNew.f65357c2, this.f62207c, this.f62208d);
                        }
                        if (tDynamicRecommendData != null) {
                            tDataDynamicList.settDynamicRecommendData(tDynamicRecommendData);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataDynamicList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataDynamicList<DynamicDataInfo> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataDynamicList<DynamicDataInfo> tDataDynamicListM67509a = m67509a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataDynamicListM67509a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.g$c */
    public class c implements InterfaceC40499d<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ MutableLiveData f62210a;

        public c(final MutableLiveData val$liveData) {
            this.f62210a = val$liveData;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(TDataDynamicList<DynamicDataInfo> dynamicList) {
            if (dynamicList == null) {
                dynamicList = new TDataDynamicList<>();
            }
            this.f62210a.postValue(dynamicList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.note.manager.g$d */
    public class d implements InterfaceC40498c<TDataDynamicList<DynamicDataInfo>> {

        /* renamed from: a */
        public final /* synthetic */ int f62212a;

        /* renamed from: b */
        public final /* synthetic */ String f62213b;

        /* renamed from: c */
        public final /* synthetic */ String f62214c;

        /* renamed from: d */
        public final /* synthetic */ int f62215d;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.manager.g$d$a */
        public class a extends C2815a<TDataDynamicList<DynamicDataInfo>> {
            public a() {
            }
        }

        public d(final int val$dynamicType, final String val$groupId, final String val$puids, final int val$page) {
            this.f62212a = val$dynamicType;
            this.f62213b = val$groupId;
            this.f62214c = val$puids;
            this.f62215d = val$page;
        }

        /* renamed from: a */
        public TDataDynamicList<DynamicDataInfo> m67511a() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            long jCurrentTimeMillis = System.currentTimeMillis();
            C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----getCache-----start");
            String strM67142k = C17365g.this.f62202b.m67142k(this.f62212a, this.f62213b, this.f62214c, this.f62215d);
            C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----getCache-----time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
            TDynamicRecommendData<DynamicRecommend> tDynamicRecommendData = null;
            if (!TextUtils.isEmpty(strM67142k)) {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----parseCache-----start");
                TDataDynamicList<DynamicDataInfo> tDataDynamicList = (TDataDynamicList) C41243d.m166798a().m107936s(strM67142k, new a().m2969g());
                C6335d.m22919d().mo22905d("DynamicNoteViewModel", "-----parseCache-----time=" + (System.currentTimeMillis() - jCurrentTimeMillis2));
                if (tDataDynamicList.getData() == null) {
                    tDataDynamicList.setData(new TDynamicList<>());
                }
                if (tDataDynamicList.getData().getList() == null) {
                    tDataDynamicList.getData().setList(new ArrayList());
                }
                if (this.f62212a == 1 && this.f62215d == 1 && !tDataDynamicList.getData().getList().isEmpty()) {
                    String strM67142k2 = C17365g.this.f62202b.m67142k(ShareDynamicListFragmentNew.f65358d2, ShareDynamicListFragmentNew.f65357c2, this.f62214c, this.f62215d);
                    if (!TextUtils.isEmpty(strM67142k2)) {
                        try {
                            tDynamicRecommendData = (TDynamicRecommendData) C40262a.m163449b(strM67142k2, C17365g.m67504f(TDynamicRecommendData.class, DynamicRecommend.class));
                        } catch (JsonSyntaxException e11) {
                            e11.printStackTrace();
                            C17365g.this.f62202b.m67141j(ShareDynamicListFragmentNew.f65358d2, ShareDynamicListFragmentNew.f65357c2, this.f62214c, this.f62215d);
                        }
                        if (tDynamicRecommendData != null) {
                            tDataDynamicList.settDynamicRecommendData(tDynamicRecommendData);
                        }
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return tDataDynamicList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ TDataDynamicList<DynamicDataInfo> doInBackground() throws SQLiteException {
            NBSRunnableInstrumentation.preRunMethod(this);
            TDataDynamicList<DynamicDataInfo> tDataDynamicListM67511a = m67511a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return tDataDynamicListM67511a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.manager.g$e */
    public class e implements ParameterizedType {

        /* renamed from: a */
        public final /* synthetic */ Type[] f62218a;

        /* renamed from: b */
        public final /* synthetic */ Class f62219b;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return null;
        }

        public e(final Type[] val$args, final Class val$raw) {
            this.f62218a = val$args;
            this.f62219b = val$raw;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            return this.f62218a;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.f62219b;
        }
    }

    /* renamed from: b */
    public static synchronized C17365g m67503b(Context context) {
        try {
            if (f62201c == null) {
                f62201c = new C17365g(context.getApplicationContext());
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f62201c;
    }

    /* renamed from: f */
    public static ParameterizedType m67504f(final Class raw, final Type... args) {
        return new e(args, raw);
    }

    /* renamed from: c */
    public LiveData<TDataDynamicList<DynamicDataInfo>> m67505c(int dynamicType, String groupId, String puids, int page) {
        MutableLiveData mutableLiveData = new MutableLiveData();
        C40496a.m164886b().mo31222a(new d(dynamicType, groupId, puids, page)).mo31205b(new c(mutableLiveData));
        return mutableLiveData;
    }

    /* renamed from: e */
    public void m67507e(int type, String groupId, int page, String puids, String cacheContent) throws InterruptedException {
        this.f62202b.m67144n(type, groupId, page, puids, cacheContent);
    }

    public C17365g(Context mContext) {
        super(mContext);
        this.f62202b = C17331c.m67137l(mContext);
    }

    /* renamed from: d */
    public void m67506d(LifecycleOwner owner, int dynamicType, String groupId, String puids, int page, InterfaceC40499d<TDataDynamicList<DynamicDataInfo>> jobCallback) {
        C40496a.m164887c().mo31222a(new b(dynamicType, groupId, puids, page)).mo31204a(owner, new a(jobCallback));
    }
}
