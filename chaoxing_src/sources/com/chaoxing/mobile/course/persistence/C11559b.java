package com.chaoxing.mobile.course.persistence;

import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCache;
import com.chaoxing.mobile.course.persistence.p224db.ClazzCacheDatabase;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import io.reactivex.AbstractC34882z;
import io.reactivex.InterfaceC34334b0;
import io.reactivex.InterfaceC34336c0;
import io.reactivex.schedulers.C34864b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o40.C38092b;
import p40.InterfaceC38910f;
import r40.InterfaceC39432g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.course.persistence.b */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C11559b {

    /* renamed from: b */
    public static volatile C11559b f39537b;

    /* renamed from: a */
    public ClazzCacheDatabase f39538a;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$a */
    public class a implements Observer<ClazzCache> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39539a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f39540b;

        public a(final MediatorLiveData val$localList, final LiveData val$liveData) {
            this.f39539a = val$localList;
            this.f39540b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@InterfaceC38910f ClazzCache entities) {
            if (entities == null) {
                this.f39539a.removeSource(this.f39540b);
                this.f39539a.postValue(null);
            } else {
                Clazz clazzM44303g = C11559b.this.m44303g(entities);
                this.f39539a.removeSource(this.f39540b);
                this.f39539a.postValue(clazzM44303g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$b */
    public class b implements Observer<ClazzCache> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39542a;

        /* renamed from: b */
        public final /* synthetic */ LiveData f39543b;

        public b(final MediatorLiveData val$localList, final LiveData val$liveData) {
            this.f39542a = val$localList;
            this.f39543b = val$liveData;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@InterfaceC38910f ClazzCache entities) {
            if (entities == null) {
                this.f39542a.removeSource(this.f39543b);
                this.f39542a.postValue(null);
            } else {
                Clazz clazzM44303g = C11559b.this.m44303g(entities);
                this.f39542a.removeSource(this.f39543b);
                this.f39542a.postValue(clazzM44303g);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$c */
    public class c implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39545a;

        public c(final MediatorLiveData val$insertLiveData) {
            this.f39545a = val$insertLiveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
            this.f39545a.postValue(b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$d */
    public class d implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Clazz f39547a;

        public d(final Clazz val$clazz) {
            this.f39547a = val$clazz;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            ClazzCache clazzCacheM44302f = C11559b.this.m44302f(this.f39547a);
            if (clazzCacheM44302f != null && !C26117w.m106867s(clazzCacheM44302f.getCourseId()) && !C26117w.m106867s(clazzCacheM44302f.getClassId())) {
                C11559b.this.f39538a.mo44399h().mo44422h(clazzCacheM44302f);
            }
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$e */
    public class e implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39549a;

        public e(final MediatorLiveData val$insertLiveData) {
            this.f39549a = val$insertLiveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
            this.f39549a.postValue(b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$f */
    public class f implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Course f39551a;

        /* renamed from: b */
        public final /* synthetic */ Clazz f39552b;

        public f(final Course val$course, final Clazz val$clazz) {
            this.f39551a = val$course;
            this.f39552b = val$clazz;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            Course course = this.f39551a;
            course.role = 4;
            ClazzCache clazzCacheM44304h = C11559b.this.m44304h(this.f39552b, course);
            if (clazzCacheM44304h != null && !C26117w.m106867s(clazzCacheM44304h.getCourseId()) && !C26117w.m106867s(clazzCacheM44304h.getClassId())) {
                C11559b.this.f39538a.mo44399h().mo44422h(clazzCacheM44304h);
            }
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$g */
    public class g implements InterfaceC39432g<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ MediatorLiveData f39554a;

        public g(final MediatorLiveData val$insertLiveData) {
            this.f39554a = val$insertLiveData;
        }

        @Override // r40.InterfaceC39432g
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void accept(Boolean b11) throws Exception {
            this.f39554a.postValue(b11);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.persistence.b$h */
    public class h implements InterfaceC34336c0<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ Course f39556a;

        public h(final Course val$course) {
            this.f39556a = val$course;
        }

        @Override // io.reactivex.InterfaceC34336c0
        /* renamed from: a */
        public void mo2138a(InterfaceC34334b0<Boolean> emitter) throws Exception {
            try {
                C11559b.this.f39538a.mo44399h().mo44415a(C11559b.this.m44305i(this.f39556a));
            } catch (Exception e11) {
                e11.printStackTrace();
            }
            emitter.onNext(Boolean.TRUE);
            emitter.onComplete();
        }
    }

    /* renamed from: l */
    public static C11559b m44301l(Context context) {
        if (f39537b == null) {
            synchronized (C11559b.class) {
                try {
                    if (f39537b == null) {
                        f39537b = new C11559b(context);
                    }
                } finally {
                }
            }
        }
        return f39537b;
    }

    /* renamed from: f */
    public final ClazzCache m44302f(Clazz clazz) {
        ClazzCache clazzCache = new ClazzCache();
        clazzCache.setPuid(AccountManager.m97946E().m97969F().getPuid());
        clazzCache.setUpdateTime(System.currentTimeMillis());
        if (clazz != null) {
            clazzCache.setClassId(clazz.f23564id);
            clazzCache.setClazzName(clazz.name);
            clazzCache.setChatid(clazz.chatid);
            clazzCache.setBbsid(clazz.bbsid);
            if (!C26117w.m106867s(clazz.cpi)) {
                clazzCache.setPersonid(clazz.cpi);
            }
            clazzCache.setBbsid(clazz.bbsid);
        }
        Course course = clazz.course;
        if (course != null) {
            clazzCache.setCourseId(course.f23564id);
            clazzCache.setCourseName(clazz.course.name);
            clazzCache.setImgUrl(clazz.course.imageurl);
            clazzCache.setIsMirror(clazz.course.isMirror);
            clazzCache.setTeacherfactor(clazz.course.teacherfactor);
            clazzCache.setFid(clazz.course.fid);
            if (!C26117w.m106867s(clazz.course.personid)) {
                clazzCache.setPersonid(clazz.course.personid);
            }
            clazzCache.setRole(clazz.course.role);
        }
        return clazzCache;
    }

    /* renamed from: g */
    public final Clazz m44303g(ClazzCache clazzCache) {
        if (clazzCache == null) {
            return null;
        }
        Clazz clazz = new Clazz();
        clazz.f23564id = clazzCache.getClassId();
        clazz.name = clazzCache.getClazzName();
        clazz.cpi = clazzCache.getPersonid();
        clazz.bbsid = clazzCache.getBbsid();
        clazz.chatid = clazzCache.getChatid();
        Course course = new Course();
        course.f23564id = clazzCache.getCourseId();
        course.name = clazzCache.getCourseName();
        course.imageurl = clazzCache.getImgUrl();
        course.isMirror = clazzCache.getIsMirror();
        course.fid = clazzCache.getFid();
        course.bbsid = clazzCache.getBbsid();
        course.personid = clazzCache.getPersonid();
        course.teacherfactor = clazzCache.getTeacherfactor();
        course.role = clazzCache.getRole();
        clazz.course = course;
        return clazz;
    }

    /* renamed from: h */
    public final ClazzCache m44304h(Clazz clazz, Course course) {
        ClazzCache clazzCache = new ClazzCache();
        clazzCache.setPuid(AccountManager.m97946E().m97969F().getPuid());
        clazzCache.setUpdateTime(System.currentTimeMillis());
        if (clazz != null) {
            clazzCache.setClassId(clazz.f23564id);
            clazzCache.setClazzName(clazz.name);
            clazzCache.setChatid(clazz.chatid);
            clazzCache.setBbsid(clazz.bbsid);
            if (!C26117w.m106867s(clazz.cpi)) {
                clazzCache.setPersonid(clazz.cpi);
            }
            clazzCache.setBbsid(clazz.bbsid);
        }
        if (course != null) {
            clazzCache.setCourseId(course.f23564id);
            clazzCache.setCourseName(course.name);
            clazzCache.setImgUrl(course.imageurl);
            clazzCache.setIsMirror(course.isMirror);
            clazzCache.setTeacherfactor(course.teacherfactor);
            clazzCache.setFid(course.fid);
            if (!C26117w.m106867s(course.personid)) {
                clazzCache.setPersonid(course.personid);
            }
            clazzCache.setRole(course.role);
        }
        return clazzCache;
    }

    /* renamed from: i */
    public final List<ClazzCache> m44305i(Course course) {
        ArrayList<Clazz> arrayList;
        ArrayList arrayList2 = new ArrayList();
        if (course != null && (arrayList = course.clazzList) != null && !arrayList.isEmpty()) {
            Iterator<Clazz> it = course.clazzList.iterator();
            while (it.hasNext()) {
                Clazz next = it.next();
                ClazzCache clazzCache = new ClazzCache();
                clazzCache.setPuid(AccountManager.m97946E().m97969F().getPuid());
                clazzCache.setUpdateTime(System.currentTimeMillis());
                if (next != null) {
                    clazzCache.setClassId(next.f23564id);
                    clazzCache.setClazzName(next.name);
                    clazzCache.setChatid(next.chatid);
                    clazzCache.setBbsid(next.bbsid);
                    if (!C26117w.m106867s(next.cpi)) {
                        clazzCache.setPersonid(next.cpi);
                    }
                }
                clazzCache.setCourseId(course.f23564id);
                clazzCache.setCourseName(course.name);
                clazzCache.setImgUrl(course.imageurl);
                clazzCache.setIsMirror(course.isMirror);
                clazzCache.setTeacherfactor(course.teacherfactor);
                clazzCache.setFid(course.fid);
                clazzCache.setBbsid(course.bbsid);
                if (!C26117w.m106867s(course.personid)) {
                    clazzCache.setPersonid(course.personid);
                }
                clazzCache.setRole(course.role);
                arrayList2.add(clazzCache);
            }
        }
        return arrayList2;
    }

    /* renamed from: j */
    public LiveData<Clazz> m44306j(String clazzId) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<ClazzCache> liveDataMo44421g = this.f39538a.mo44399h().mo44421g(AccountManager.m97946E().m97969F().getPuid(), clazzId);
        mediatorLiveData.addSource(liveDataMo44421g, new a(mediatorLiveData, liveDataMo44421g));
        return mediatorLiveData;
    }

    /* renamed from: k */
    public LiveData<Clazz> m44307k(String uid, String bbsid) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        LiveData<ClazzCache> liveDataMo44417c = this.f39538a.mo44399h().mo44417c(uid, bbsid);
        mediatorLiveData.addSource(liveDataMo44417c, new b(mediatorLiveData, liveDataMo44417c));
        return mediatorLiveData;
    }

    /* renamed from: m */
    public LiveData<Boolean> m44308m(Clazz clazz) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new d(clazz)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new c(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: n */
    public LiveData<Boolean> m44309n(Clazz clazz, Course course) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new f(course, clazz)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new e(mediatorLiveData));
        return mediatorLiveData;
    }

    /* renamed from: o */
    public LiveData<Boolean> m44310o(Course course) {
        MediatorLiveData mediatorLiveData = new MediatorLiveData();
        AbstractC34882z.create(new h(course)).subscribeOn(C34864b.m138669d()).observeOn(C38092b.m156823c()).subscribe(new g(mediatorLiveData));
        return mediatorLiveData;
    }

    public C11559b(Context context) {
        this.f39538a = ClazzCacheDatabase.m44398i(context);
    }
}
