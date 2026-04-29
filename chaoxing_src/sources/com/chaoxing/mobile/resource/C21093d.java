package com.chaoxing.mobile.resource;

import android.content.Context;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import de.C32535s;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import ml.C37768e;
import org.json.JSONObject;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;
import retrofit2.C39533e0;
import retrofit2.InterfaceC39530d;
import retrofit2.InterfaceC39534f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21093d {

    /* renamed from: e */
    public static C21093d f77354e;

    /* renamed from: f */
    public static String f77355f;

    /* renamed from: g */
    public static List<CourseRedCount> f77356g = new ArrayList();

    /* renamed from: a */
    public int f77357a = 0;

    /* renamed from: b */
    public Set<e> f77358b = new HashSet();

    /* renamed from: c */
    public Set<f> f77359c = new HashSet();

    /* renamed from: d */
    public d f77360d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$a */
    public class a implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Result f77361a;

        /* renamed from: b */
        public final /* synthetic */ Context f77362b;

        /* renamed from: c */
        public final /* synthetic */ Resource f77363c;

        /* renamed from: d */
        public final /* synthetic */ g f77364d;

        public a(final Result val$result, final Context val$context, final Resource val$course, final g val$callback) {
            this.f77361a = val$result;
            this.f77362b = val$context;
            this.f77363c = val$course;
            this.f77364d = val$callback;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                this.f77361a.setRawData(response.m160413a());
                DataParser.parseResultStatus(this.f77362b, this.f77361a);
                if (this.f77361a.getStatus() == 1) {
                    if (this.f77363c.getTopsign() == 0) {
                        this.f77363c.setTopsign(1);
                    } else {
                        this.f77363c.setTopsign(0);
                    }
                    C37768e.m155323q(this.f77362b).m155340x(this.f77363c);
                }
                g gVar = this.f77364d;
                if (gVar != null) {
                    gVar.mo45381a(this.f77363c, this.f77361a);
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$b */
    public class b implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Context f77366a;

        /* renamed from: b */
        public final /* synthetic */ Result f77367b;

        /* renamed from: c */
        public final /* synthetic */ Account f77368c;

        public b(final Context val$context, final Result val$result, final Account val$user) {
            this.f77366a = val$context;
            this.f77367b = val$result;
            this.f77368c = val$user;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g() && !C26117w.m106865q(response.m160413a())) {
                DataParser.parseList3(this.f77366a, this.f77367b, CourseRedCount.class);
                if (this.f77367b.getStatus() == 1 && C26117w.m106852d(C21093d.f77355f, this.f77368c.getUid())) {
                    C21093d.f77356g.clear();
                    C21093d.f77356g.addAll((List) this.f77367b.getData());
                    C21093d.this.m83217n(this.f77366a);
                    for (f fVar : C21093d.this.f77359c) {
                        if (fVar != null) {
                            fVar.mo45394a();
                        }
                    }
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$c */
    public class c implements InterfaceC39534f<String> {

        /* renamed from: a */
        public final /* synthetic */ Result f77370a;

        public c(final Result val$result) {
            this.f77370a = val$result;
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: b */
        public void mo849b(InterfaceC39530d<String> call, C39533e0<String> response) {
            if (response.m160417g()) {
                String strM160413a = response.m160413a();
                this.f77370a.setRawData(strM160413a);
                if (!C26117w.m106865q(strM160413a)) {
                    try {
                        JSONObject jSONObject = new JSONObject(this.f77370a.getRawData());
                        if (jSONObject.optInt("status") == 1) {
                            C21093d.this.f77357a = jSONObject.optJSONObject("data").optInt("allCount");
                            for (f fVar : C21093d.this.f77359c) {
                                if (fVar != null) {
                                    fVar.mo45394a();
                                }
                            }
                        }
                    } catch (Exception e11) {
                        e11.printStackTrace();
                    }
                }
            }
        }

        @Override // retrofit2.InterfaceC39534f
        /* renamed from: a */
        public void mo848a(InterfaceC39530d<String> call, Throwable t11) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$d */
    public interface d {
        void onRefresh();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$e */
    public interface e {
        /* renamed from: a */
        void m83226a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$f */
    public interface f {
        /* renamed from: a */
        void mo45394a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d$g */
    public interface g {
        /* renamed from: a */
        void mo45381a(Resource course, Result result);

        void onStart();
    }

    /* renamed from: q */
    public void m83220q() {
        this.f77357a = 0;
    }

    /* renamed from: h */
    public static C21093d m83207h() {
        if (f77354e == null) {
            synchronized (C21093d.class) {
                try {
                    if (f77354e == null) {
                        f77354e = new C21093d();
                    }
                } finally {
                }
            }
        }
        return f77354e;
    }

    /* renamed from: u */
    public static void m83208u(Resource root) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(root);
        while (arrayDeque.size() != 0) {
            Resource resource = (Resource) arrayDeque.poll();
            if (resource.getSubResource() == null) {
                resource.setSubResource(new ArrayList());
            }
            m83209w(resource.getSubResource());
            for (Resource resource2 : resource.getSubResource()) {
                if (C26117w.m106852d(resource2.getCataid(), "100000017")) {
                    arrayDeque.add(resource2);
                }
            }
        }
    }

    /* renamed from: w */
    public static void m83209w(List<Resource> courseList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = courseList.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (next.getTopsign() == 1) {
                arrayList.add(next);
                it.remove();
            }
        }
        Iterator<Resource> it2 = courseList.iterator();
        while (it2.hasNext()) {
            Resource next2 = it2.next();
            if (C26117w.m106852d(next2.getCataid(), "100000017")) {
                arrayList.add(next2);
                it2.remove();
            }
        }
        arrayList.addAll(courseList);
        ArrayList arrayList2 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Resource resource = (Resource) it3.next();
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                arrayList2.add(resource);
                it3.remove();
            }
        }
        arrayList.addAll(arrayList2);
        arrayList2.clear();
        courseList.clear();
        courseList.addAll(arrayList);
        arrayList.clear();
    }

    /* renamed from: j */
    public List<CourseRedCount> m83213j() {
        return f77356g;
    }

    /* renamed from: l */
    public void m83215l(Context context) {
        if (context == null || AccountManager.m97946E().m98012c0()) {
            return;
        }
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154183t0(C21883s.m87121k0(AccountManager.m97946E().m97969F().getPuid())).mo160392i(new c(new Result()));
    }

    /* renamed from: m */
    public void m83216m() {
        for (e eVar : this.f77358b) {
            if (eVar != null) {
                eVar.m83226a();
            }
        }
    }

    /* renamed from: o */
    public void m83218o(e listener) {
        this.f77358b.remove(listener);
    }

    /* renamed from: p */
    public void m83219p(f listener) {
        this.f77359c.remove(listener);
    }

    /* renamed from: r */
    public void m83221r(d onRefreshHomePageRedCount) {
        this.f77360d = onRefreshHomePageRedCount;
    }

    /* renamed from: s */
    public void m83222s(e listener) {
        this.f77358b.add(listener);
    }

    /* renamed from: t */
    public void m83223t(f listener) {
        this.f77359c.add(listener);
    }

    @Deprecated
    /* renamed from: v */
    public void m83224v(List<Resource> courseList) {
        ArrayList arrayList = new ArrayList();
        Iterator<Resource> it = courseList.iterator();
        while (it.hasNext()) {
            Resource next = it.next();
            if (next.getTopsign() == 1) {
                arrayList.add(next);
                it.remove();
            }
        }
        Iterator<Resource> it2 = courseList.iterator();
        while (it2.hasNext()) {
            Resource next2 = it2.next();
            if (C26117w.m106852d(next2.getCataid(), "100000017")) {
                arrayList.add(next2);
                it2.remove();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(f77356g);
        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
            CourseRedCount courseRedCount = (CourseRedCount) arrayList2.get(i11);
            if (courseRedCount != null && courseRedCount.getCount() > 0) {
                Iterator<Resource> it3 = courseList.iterator();
                while (it3.hasNext()) {
                    Resource next3 = it3.next();
                    if (C26117w.m106852d(next3.getCataid(), "100000002")) {
                        Object contents = next3.getContents();
                        if ((contents instanceof Clazz) && C26117w.m106852d(((Clazz) contents).f23564id, courseRedCount.getClassId())) {
                            arrayList.add(next3);
                            it3.remove();
                        }
                    }
                }
            }
        }
        arrayList.addAll(courseList);
        courseList.clear();
        courseList.addAll(arrayList);
        arrayList.clear();
    }

    public C21093d() {
        f77355f = null;
        f77356g.clear();
    }

    /* renamed from: f */
    public final int m83210f(Resource item) {
        if (C26117w.m106852d(item.getCataid(), "100000017")) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(item);
            int iM83211g = 0;
            while (arrayDeque.size() != 0) {
                List<Resource> subResource = ((Resource) arrayDeque.poll()).getSubResource();
                if (subResource != null) {
                    for (Resource resource : subResource) {
                        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                            arrayDeque.add(resource);
                        } else {
                            iM83211g += m83211g(resource);
                        }
                    }
                }
            }
            return iM83211g;
        }
        return m83211g(item);
    }

    /* renamed from: g */
    public final int m83211g(Resource item) {
        Object contents = item.getContents();
        for (CourseRedCount courseRedCount : f77356g) {
            if (contents instanceof Course) {
                return 0;
            }
            if ((contents instanceof Clazz) && C26117w.m106852d(((Clazz) contents).f23564id, courseRedCount.getClassId())) {
                return courseRedCount.getCount();
            }
        }
        return 0;
    }

    /* renamed from: i */
    public int m83212i(Resource item) {
        return m83210f(item);
    }

    /* renamed from: k */
    public void m83214k(Context context) {
        Account accountM97969F = AccountManager.m97946E().m97969F();
        if (!C26117w.m106852d(accountM97969F.getUid(), f77355f)) {
            f77356g.clear();
        }
        f77355f = accountM97969F.getUid();
        if (AccountManager.m97946E().m98012c0()) {
            f77356g.clear();
            this.f77357a = 0;
        } else {
            ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154191w(C21883s.m87106j0(accountM97969F.getPuid())).mo160392i(new b(context, new Result(), accountM97969F));
        }
    }

    /* renamed from: n */
    public final void m83217n(Context context) {
        int iM83211g = 0;
        if (!AccountManager.m97946E().m98012c0()) {
            List<Resource> listM155331n = C37768e.m155323q(context).m155331n(AccountManager.m97946E().m97969F().getUid());
            if (listM155331n.isEmpty()) {
                Iterator<CourseRedCount> it = f77356g.iterator();
                while (it.hasNext()) {
                    iM83211g += it.next().getCount();
                }
            } else {
                for (Resource resource : listM155331n) {
                    if (C26117w.m106852d(resource.getCataid(), "100000002")) {
                        iM83211g += m83211g(resource);
                    }
                }
            }
        }
        this.f77357a = iM83211g;
    }

    /* renamed from: x */
    public void m83225x(Context context, final Resource course, final g callback) {
        String str;
        String str2;
        int i11;
        Object contents = course.getContents();
        String str3 = null;
        if (contents instanceof Course) {
            Course course2 = (Course) contents;
            String str4 = course2.f23564id;
            str = course2.cpi;
            str3 = str4;
            str2 = null;
        } else if (contents instanceof Clazz) {
            Clazz clazz = (Clazz) contents;
            str3 = clazz.course.f23564id;
            str2 = clazz.f23564id;
            str = clazz.cpi;
        } else {
            str = null;
            str2 = null;
        }
        if (C26117w.m106865q(str3) && C26117w.m106865q(str2)) {
            return;
        }
        if (C26117w.m106865q(str3)) {
            str3 = "";
        }
        if (C26117w.m106865q(str2)) {
            str2 = "";
        }
        if (course.getTopsign() == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        String strM87268tc = C21883s.m87268tc(str3, str2, i11, str);
        if (callback != null) {
            callback.onStart();
        }
        ((InterfaceC37478d) C32535s.m132431c(C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154104Q0(strM87268tc).mo160392i(new a(new Result(), context, course, callback));
    }
}
