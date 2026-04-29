package com.chaoxing.mobile.note.util;

import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import de.C32518b;
import de.C32535s;
import fk.InterfaceC33096b;
import p047bk.C2986a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.note.util.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C18590h {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.h$a */
    public class a implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67391a;

        public a(final Observer val$observer) {
            this.f67391a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            Observer observer = this.f67391a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.h$b */
    public class b implements Observer<C32518b<String>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67392a;

        public b(final Observer val$observer) {
            this.f67392a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<String> apiResponse) {
            Observer observer = this.f67392a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.h$c */
    public class c implements Observer<C32518b<TData<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67393a;

        public c(final Observer val$observer) {
            this.f67393a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<NoteBook>> apiResponse) {
            Observer observer = this.f67393a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.h$d */
    public class d implements Observer<C32518b<TData<String>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67394a;

        public d(final Observer val$observer) {
            this.f67394a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> apiResponse) {
            Observer observer = this.f67394a;
            if (observer != null) {
                observer.onChanged(apiResponse);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.note.util.h$e */
    public class e implements Observer<C32518b<TDataList<NoteBook>>> {

        /* renamed from: a */
        public final /* synthetic */ Observer f67395a;

        public e(final Observer val$observer) {
            this.f67395a = val$observer;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TDataList<NoteBook>> tDataListApiResponse) {
            Observer observer;
            if (!tDataListApiResponse.m132375f() && (observer = this.f67395a) != null) {
                observer.onChanged(tDataListApiResponse.f125855c);
            }
        }
    }

    /* renamed from: e */
    public static void m73080e(String cid, String name, String pcid, int openedState, int top2, double sort, boolean delete, String friendsGroupIds, String circleGroupIds, int version, String introduce, String usersGroupId, String deptIds, String tag, Observer<C32518b<String>> observer) {
        ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134472c(AccountManager.m97946E().m97969F().getPuid(), cid, name, pcid, openedState, top2, sort, delete, friendsGroupIds, circleGroupIds, version, introduce, usersGroupId, deptIds, tag).observeForever(new b(observer));
    }

    /* renamed from: a */
    public static void m73076a(LifecycleOwner owner, String bookId, String noteBookName, String noteBookIntro, int openState, String tag, Observer<C32518b<TData<String>>> observer) {
        ((InterfaceC33096b) C32535s.m132434f(InterfaceC33096b.f127316a).m160426g(InterfaceC33096b.class)).m134471b(AccountManager.m97946E().m97969F().getPuid(), bookId, noteBookName, noteBookIntro, openState, tag).observe(owner, new d(observer));
    }

    /* renamed from: b */
    public static void m73077b(LifecycleOwner owner, Observer<TDataList<NoteBook>> observer) {
        ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134473d(AccountManager.m97946E().m97969F().getPuid()).observe(owner, new e(observer));
    }

    /* renamed from: c */
    public static void m73078c(LifecycleOwner owner, int noteBookType, String tag, Observer<C32518b<TData<NoteBook>>> observer) {
        ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134470a(AccountManager.m97946E().m97969F().getPuid(), noteBookType, tag).observe(owner, new c(observer));
    }

    /* renamed from: d */
    public static void m73079d(long lastUpdateTime, int page, int pageSize, Observer<C32518b<String>> observer) {
        ((InterfaceC33096b) C32535s.m132434f(C2986a.f3177c).m160426g(InterfaceC33096b.class)).m134475f(AccountManager.m97946E().m97969F().getPuid(), lastUpdateTime, page, pageSize).observeForever(new a(observer));
    }
}
