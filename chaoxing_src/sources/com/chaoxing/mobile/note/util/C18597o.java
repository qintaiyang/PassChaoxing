package com.chaoxing.mobile.note.util;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import ax.C2815a;
import com.chaoxing.mobile.note.NoteInfo;
import com.chaoxing.mobile.note.bean.RecycleBean;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.util.C26119y;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33095a;
import ge.AbstractC33340c;
import java.io.IOException;
import okhttp3.ResponseBody;
import p047bk.C2986a;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.o */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18597o {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.o$a */
    public class a implements Observer<C32518b<TDataList<RecycleBean>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67472a;

        public a(final Observer val$observer) {
            this.f67472a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<RecycleBean>> apiResponse) {
            Observer observer = this.f67472a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.o$b */
    public class b implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67473a;

        public b(final Observer val$observer) {
            this.f67473a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67473a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.o$c */
    public class c implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67474a;

        public c(final Observer val$observer) {
            this.f67474a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67474a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.o$d */
    public class d implements Observer<C32518b<TData<NoteInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67475a;

        public d(final Observer val$observer) {
            this.f67475a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteInfo>> apiResponse) {
            Observer observer = this.f67475a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.o$e */
    public class e extends AbstractC33340c<TData<NoteInfo>> {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.note.util.o$e$a */
        public class a extends C2815a<TData<NoteInfo>> {
            public a() {
            }
        }

        @Override // ge.AbstractC33340c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public TData<NoteInfo> mo879a(ResponseBody responseBody) throws IOException {
            return (TData) C40262a.m163449b(responseBody.string(), new a().m2969g());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static void m73184a(Context context, String str, boolean z11, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132432d(C2986a.f3177c, true).m160426g(InterfaceC33095a.class)).m134435d(AccountManager.m97946E().m97969F().getPuid(), str, z11 ? 1 : 0).observe((LifecycleOwner) context, new b(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static void m73185b(Context context, int contentImgMaxW, String noteId, Observer<C32518b<TData<NoteInfo>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132430b().m135176k(new e()).m135168c(C2986a.f3177c).m160426g(InterfaceC33095a.class)).m134413K(AccountManager.m97946E().m97969F().getPuid(), contentImgMaxW, noteId).observe((LifecycleOwner) context, new d(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static void m73186c(Context context, String offsetValue, int pageSize, int conSize, int mMaxW, String kw2, Observer<C32518b<TDataList<RecycleBean>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132432d(C2986a.f3177c, true).m160426g(InterfaceC33095a.class)).m134462s(AccountManager.m97946E().m97969F().getPuid(), offsetValue, pageSize, conSize, mMaxW, kw2).observe((LifecycleOwner) context, new a(observer));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    public static void m73187d(Context context, String cids, Observer<C32518b<TData<String>>> observer) {
        if (C26119y.m106919e0(context)) {
            return;
        }
        ((InterfaceC33095a) C32535s.m132432d(C2986a.f3177c, true).m160426g(InterfaceC33095a.class)).m134466w(AccountManager.m97946E().m97969F().getPuid(), cids).observe((LifecycleOwner) context, new c(observer));
    }
}
