package com.chaoxing.mobile.note.util;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataPageOffList;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import java.util.HashMap;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18587e {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.e$a */
    public class a implements Observer<C32518b<TDataPageOffList<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67387a;

        public a(final Observer val$observer) {
            this.f67387a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataPageOffList<NoteInfo>> apiResponse) {
            Observer observer = this.f67387a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.e$b */
    public class b implements Observer<C32518b<TData<HashMap<String, Integer>>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67388a;

        public b(final Observer val$observer) {
            this.f67388a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<HashMap<String, Integer>>> apiResponse) {
            Observer observer = this.f67388a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.e$c */
    public class c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67389a;

        public c(final Observer val$observer) {
            this.f67389a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67389a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.e$d */
    public class d implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67390a;

        public d(final Observer val$observer) {
            this.f67390a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67390a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m73065a(Context context, String puid, String resourceCid, String cooperatorPuid, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC33095a) C32535s.m132434f("https://cooperateyd.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134441g(puid, resourceCid, cooperatorPuid).observe((LifecycleOwner) context, new c(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m73066b(Context context, String resourceCid, String resourceCids, String cooperatorPuid, Observer<C32518b<TData<HashMap<String, Integer>>>> observer) {
        ((InterfaceC33095a) C32535s.m132434f("https://cooperateyd.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134430a0(cooperatorPuid, resourceCid, resourceCids).observe((LifecycleOwner) context, new b(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m73067c(Context context, String puid, String resourceCid, String cooperatorPuid, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC33095a) C32535s.m132434f("https://cooperateyd.chaoxing.com/").m160426g(InterfaceC33095a.class)).m134420R(puid, resourceCid, cooperatorPuid).observe((LifecycleOwner) context, new d(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m73068d(Context context, String updateTime, int pageSize, int mMaxW, String kw2, Observer<C32518b<TDataPageOffList<NoteInfo>>> observer) {
        ((InterfaceC33095a) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134444h0(AccountManager.m97946E().m97969F().getPuid(), updateTime, pageSize, mMaxW, kw2).observe((LifecycleOwner) context, new a(observer));
    }
}
