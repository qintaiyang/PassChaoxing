package se;

import android.content.Context;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.manager.C8784t2;
import com.chaoxing.mobile.live.InterfaceC16603a3;
import com.chaoxing.mobile.live.LiveParams;
import com.chaoxing.mobile.live.LiveStatus;
import java.util.HashSet;
import java.util.Iterator;
import pe.InterfaceC38981b;
import pe.InterfaceC38982c;
import pe.InterfaceC38983d;
import pe.InterfaceC38985f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: se.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C40047a implements InterfaceC38981b {

    /* renamed from: c */
    public static volatile C40047a f145971c;

    /* renamed from: b */
    public HashSet<d> f145973b = new HashSet<>();

    /* renamed from: a */
    public Context f145972a = C8104e.m30969l().m30979m();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.a$b */
    public static class b implements InterfaceC38982c {

        /* renamed from: a */
        public LiveParams f145974a;

        public b(LiveParams liveParams) {
            this.f145974a = liveParams;
        }

        @Override // pe.InterfaceC38982c
        /* renamed from: a */
        public String mo158963a() {
            LiveParams liveParams = this.f145974a;
            if (liveParams != null) {
                return liveParams.getUserName();
            }
            return null;
        }

        @Override // pe.InterfaceC38982c
        /* renamed from: b */
        public Object mo158964b() {
            return this.f145974a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.a$c */
    public static class c implements InterfaceC38983d {

        /* renamed from: a */
        public LiveStatus f145975a;

        public c(LiveStatus liveStatus) {
            this.f145975a = liveStatus;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: a */
        public int mo158965a() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getReviewCount();
            }
            return 0;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: b */
        public int mo158966b() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getForward();
            }
            return 0;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: c */
        public int mo158967c() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getIsDelete();
            }
            return 0;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: d */
        public int mo158968d() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getIfreview();
            }
            return 0;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: e */
        public Object mo158969e() {
            return this.f145975a;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: f */
        public int mo158970f() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getReward();
            }
            return 1;
        }

        @Override // pe.InterfaceC38983d
        /* renamed from: g */
        public int mo158971g() {
            LiveStatus liveStatus = this.f145975a;
            if (liveStatus != null) {
                return liveStatus.getLivestatus();
            }
            return -1;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: se.a$d */
    public static class d implements InterfaceC16603a3 {

        /* renamed from: a */
        public InterfaceC38985f f145976a;

        /* renamed from: a */
        public InterfaceC38985f m162778a() {
            return this.f145976a;
        }

        @Override // com.chaoxing.mobile.live.InterfaceC16603a3
        /* renamed from: f */
        public void mo29278f(LiveStatus liveStatus) {
            InterfaceC38985f interfaceC38985f = this.f145976a;
            if (interfaceC38985f != null) {
                if (liveStatus != null) {
                    interfaceC38985f.mo31959a(new c(liveStatus));
                } else {
                    interfaceC38985f.mo31959a(null);
                }
            }
        }

        public d(InterfaceC38985f listener) {
            this.f145976a = listener;
        }
    }

    /* renamed from: a */
    public static C40047a m162777a() {
        if (f145971c == null) {
            synchronized (C40047a.class) {
                try {
                    if (f145971c == null) {
                        f145971c = new C40047a();
                    }
                } finally {
                }
            }
        }
        return f145971c;
    }

    @Override // pe.InterfaceC38981b
    /* renamed from: e */
    public InterfaceC38983d mo156054e() {
        LiveStatus liveStatus = new LiveStatus();
        liveStatus.setLivestatus(-1);
        return new c(liveStatus);
    }

    @Override // pe.InterfaceC38981b
    /* renamed from: g */
    public void mo156055g(InterfaceC38985f listener) {
        Iterator<d> it = this.f145973b.iterator();
        while (it.hasNext()) {
            d next = it.next();
            if (next.m162778a() == listener) {
                it.remove();
                C8784t2.m34122d(this.f145972a).m34135o(next);
            }
        }
    }

    @Override // pe.InterfaceC38981b
    /* renamed from: i */
    public void mo156056i(AttChatCourse attChatCourse, InterfaceC38985f listener) {
        LiveParams liveParams;
        if (attChatCourse == null || (liveParams = (LiveParams) attChatCourse.getLiveParams(LiveParams.class)) == null) {
            return;
        }
        d dVar = new d(listener);
        this.f145973b.add(dVar);
        C8784t2.m34122d(this.f145972a).m34130j(liveParams, dVar);
    }

    @Override // pe.InterfaceC38981b
    /* renamed from: j */
    public InterfaceC38982c mo156057j(AttChatCourse attChatCourse) {
        LiveParams liveParams = (LiveParams) attChatCourse.getLiveParams(LiveParams.class);
        if (liveParams != null) {
            return new b(liveParams);
        }
        return null;
    }

    @Override // pe.InterfaceC38981b
    /* renamed from: p */
    public InterfaceC38983d mo156059p(AttChatCourse attChatCourse) {
        LiveStatus liveStatus = (LiveStatus) attChatCourse.getLiveStatus(LiveStatus.class);
        if (liveStatus != null) {
            return new c(liveStatus);
        }
        return null;
    }
}
