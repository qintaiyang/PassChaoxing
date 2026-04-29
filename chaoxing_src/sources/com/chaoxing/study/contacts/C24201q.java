package com.chaoxing.study.contacts;

import android.text.TextUtils;
import com.chaoxing.study.account.AccountManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.study.contacts.q */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C24201q {

    /* renamed from: b */
    public static C24201q f91175b = null;

    /* renamed from: c */
    public static final int f91176c = 10000;

    /* renamed from: d */
    public static int f91177d = 10000;

    /* renamed from: e */
    public static final int f91178e = 2000;

    /* renamed from: a */
    public Map<String, b> f91179a = new HashMap();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.q$a */
    public class a implements Comparator<b> {
        public a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(b lhs, b rhs) {
            if (lhs.m98640c() == rhs.m98640c()) {
                return 0;
            }
            return Long.compare(lhs.m98640c(), rhs.m98640c());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.q$b */
    public class b {

        /* renamed from: a */
        public c f91181a;

        /* renamed from: b */
        public String f91182b;

        /* renamed from: c */
        public long f91183c;

        /* renamed from: d */
        public int f91184d;

        public b() {
        }

        public /* synthetic */ b(C24201q c24201q, a aVar) {
            this();
        }

        /* renamed from: a */
        public c m98638a() {
            return this.f91181a;
        }

        /* renamed from: b */
        public int m98639b() {
            return this.f91184d;
        }

        /* renamed from: c */
        public long m98640c() {
            return this.f91183c;
        }

        /* renamed from: d */
        public String m98641d() {
            return this.f91182b;
        }

        /* renamed from: e */
        public void m98642e(c cachePerson) {
            this.f91181a = cachePerson;
        }

        /* renamed from: f */
        public void m98643f(int cacheStatus) {
            this.f91184d = cacheStatus;
        }

        /* renamed from: g */
        public void m98644g(long cacheTime) {
            this.f91183c = cacheTime;
        }

        /* renamed from: h */
        public void m98645h(String uid) {
            this.f91182b = uid;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.q$c */
    public class c {

        /* renamed from: a */
        public String f91186a;

        /* renamed from: b */
        public String f91187b;

        /* renamed from: c */
        public String f91188c;

        /* renamed from: d */
        public String f91189d;

        /* renamed from: e */
        public String f91190e;

        /* renamed from: f */
        public String f91191f;

        /* renamed from: g */
        public String f91192g;

        /* renamed from: h */
        public int f91193h;

        /* renamed from: i */
        public String f91194i;

        /* renamed from: j */
        public String f91195j;

        /* renamed from: k */
        public String f91196k;

        /* renamed from: l */
        public String f91197l;

        /* renamed from: m */
        public ContactPersonInfo f91198m = new ContactPersonInfo();

        public c(ContactPersonInfo personInfo) {
            this.f91193h = -1;
            this.f91186a = personInfo.getUid();
            this.f91187b = personInfo.getPuid();
            this.f91188c = personInfo.getName();
            this.f91189d = personInfo.getNick();
            this.f91190e = personInfo.getPhone();
            this.f91191f = personInfo.getEmail();
            this.f91192g = personInfo.getPic();
            this.f91193h = personInfo.getSex();
            this.f91194i = personInfo.getSchoolname();
            this.f91195j = personInfo.getFid();
            this.f91196k = personInfo.getRole();
            this.f91197l = personInfo.getFullpinyin();
        }

        /* renamed from: a */
        public String m98646a() {
            return this.f91191f;
        }

        /* renamed from: b */
        public String m98647b() {
            return this.f91197l;
        }

        /* renamed from: c */
        public String m98648c() {
            return this.f91188c;
        }

        /* renamed from: d */
        public String m98649d() {
            return this.f91189d;
        }

        /* renamed from: e */
        public String m98650e() {
            return this.f91190e;
        }

        /* renamed from: f */
        public String m98651f() {
            return this.f91192g;
        }

        /* renamed from: g */
        public String m98652g() {
            return this.f91187b;
        }

        /* renamed from: h */
        public String m98653h() {
            return this.f91196k;
        }

        /* renamed from: i */
        public String m98654i() {
            return this.f91194i;
        }

        /* renamed from: j */
        public int m98655j() {
            return this.f91193h;
        }

        /* renamed from: k */
        public String m98656k() {
            return this.f91186a;
        }

        /* renamed from: l */
        public void m98657l(String email) {
            this.f91191f = email;
        }

        /* renamed from: m */
        public void m98658m(String fullpinyin) {
            this.f91197l = fullpinyin;
        }

        /* renamed from: n */
        public void m98659n(String name) {
            this.f91188c = name;
        }

        /* renamed from: o */
        public void m98660o(String nick) {
            this.f91189d = nick;
        }

        /* renamed from: p */
        public void m98661p(String phone) {
            this.f91190e = phone;
        }

        /* renamed from: q */
        public void m98662q(String pic) {
            this.f91192g = pic;
        }

        /* renamed from: r */
        public void m98663r(String puid) {
            this.f91187b = puid;
        }

        /* renamed from: s */
        public void m98664s(String role) {
            this.f91196k = role;
        }

        /* renamed from: t */
        public void m98665t(String schoolname) {
            this.f91194i = schoolname;
        }

        /* renamed from: u */
        public void m98666u(int sex) {
            this.f91193h = sex;
        }

        /* renamed from: v */
        public void m98667v(String uid) {
            this.f91186a = uid;
        }

        /* renamed from: w */
        public ContactPersonInfo m98668w() {
            this.f91198m.setUid(this.f91186a);
            this.f91198m.setName(this.f91188c);
            this.f91198m.setNick(this.f91189d);
            this.f91198m.setPuid(this.f91187b);
            this.f91198m.setPhone(this.f91190e);
            this.f91198m.setEmail(this.f91191f);
            this.f91198m.setPic(this.f91192g);
            this.f91198m.setSchoolname(this.f91194i);
            this.f91198m.setSex(this.f91193h);
            this.f91198m.setFid(this.f91195j);
            this.f91198m.setRole(this.f91196k);
            this.f91198m.setFullpinyin(this.f91197l);
            return this.f91198m;
        }
    }

    /* renamed from: e */
    public synchronized ContactPersonInfo m98629e(String uid) {
        try {
            if (TextUtils.isEmpty(uid)) {
                return null;
            }
            String uid2 = AccountManager.m97946E().m97969F().getUid();
            if (!TextUtils.isEmpty(uid2)) {
                if (uid.contains(uid2 + "/")) {
                    uid = uid2;
                }
            }
            b bVar = this.f91179a.get(uid);
            if (bVar == null || bVar.m98638a() == null) {
                return null;
            }
            synchronized (this.f91179a) {
                bVar.m98644g(System.currentTimeMillis());
            }
            return bVar.m98638a().m98668w();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public static C24201q m98625c() {
        if (f91175b == null) {
            f91175b = new C24201q();
        }
        return f91175b;
    }

    /* renamed from: a */
    public final void m98626a() {
        if (this.f91179a.size() > f91177d) {
            synchronized (this.f91179a) {
                try {
                    ArrayList arrayList = new ArrayList(this.f91179a.values());
                    System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
                    Collections.sort(arrayList, new a());
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z11 = false;
                    for (int i11 = 0; i11 < 2000; i11++) {
                        b bVar = (b) arrayList.get(i11);
                        if (z11 || jCurrentTimeMillis - bVar.m98640c() <= 60000) {
                            z11 = true;
                        } else {
                            this.f91179a.remove(bVar.m98641d());
                        }
                    }
                    if (z11) {
                        f91177d += 2000;
                    } else {
                        int i12 = f91177d;
                        if (i12 > 10000) {
                            f91177d = i12 - 2000;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: b */
    public void m98627b() {
        synchronized (this.f91179a) {
            this.f91179a.clear();
        }
    }

    /* renamed from: d */
    public long m98628d() {
        if (this.f91179a.isEmpty()) {
            return 0L;
        }
        ArrayList arrayList = new ArrayList(this.f91179a.values());
        long jM98640c = ((b) arrayList.get(0)).m98640c();
        for (int i11 = 1; i11 < arrayList.size(); i11++) {
            b bVar = (b) arrayList.get(i11);
            if (jM98640c > bVar.m98640c()) {
                jM98640c = bVar.m98640c();
            }
        }
        return jM98640c;
    }

    /* renamed from: i */
    public void m98633i(ContactPersonInfo personInfo) {
        if (personInfo == null) {
            return;
        }
        synchronized (this.f91179a) {
            try {
                b bVar = this.f91179a.get(personInfo.getUid());
                a aVar = null;
                if (bVar == null) {
                    bVar = new b(this, aVar);
                    bVar.m98645h(personInfo.getUid());
                }
                personInfo.setUserFlowerData(null);
                personInfo.setShowDesc(null);
                bVar.m98642e(new c(personInfo));
                bVar.m98644g(System.currentTimeMillis());
                bVar.m98643f(0);
                this.f91179a.put(personInfo.getUid(), bVar);
                m98626a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: k */
    public boolean m98635k(String uid) {
        b bVar = this.f91179a.get(uid);
        if (bVar != null && bVar.m98639b() == 1) {
            if (System.currentTimeMillis() - bVar.m98640c() <= 3000) {
                return true;
            }
            bVar.m98643f(0);
        }
        return false;
    }

    /* renamed from: l */
    public void m98636l(String uid) {
        b bVar = this.f91179a.get(uid);
        if (bVar == null) {
            return;
        }
        synchronized (this.f91179a) {
            try {
                if (bVar.m98638a() == null) {
                    this.f91179a.remove(bVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: f */
    public ContactPersonInfo m98630f(String name) {
        ArrayList arrayList;
        if (TextUtils.isEmpty(name)) {
            return null;
        }
        synchronized (this.f91179a) {
            arrayList = new ArrayList(this.f91179a.values());
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVarM98638a = ((b) it.next()).m98638a();
            if (cVarM98638a != null && name.equals(cVarM98638a.m98648c())) {
                return cVarM98638a.m98668w();
            }
        }
        return null;
    }

    /* renamed from: g */
    public ContactPersonInfo m98631g(String puid) {
        ArrayList<b> arrayList;
        if (TextUtils.isEmpty(puid)) {
            return null;
        }
        synchronized (this.f91179a) {
            arrayList = new ArrayList(this.f91179a.values());
        }
        for (b bVar : arrayList) {
            c cVarM98638a = bVar.m98638a();
            if (cVarM98638a != null && puid.equals(cVarM98638a.m98652g())) {
                synchronized (this.f91179a) {
                    bVar.m98644g(System.currentTimeMillis());
                }
                return cVarM98638a.m98668w();
            }
        }
        return null;
    }

    /* renamed from: h */
    public List<ContactPersonInfo> m98632h(String name) {
        ArrayList arrayList;
        if (TextUtils.isEmpty(name)) {
            return new ArrayList();
        }
        synchronized (this.f91179a) {
            arrayList = new ArrayList(this.f91179a.values());
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            c cVarM98638a = ((b) it.next()).m98638a();
            if (cVarM98638a != null && TextUtils.equals(name, cVarM98638a.m98648c())) {
                arrayList2.add(cVarM98638a.m98668w());
            }
        }
        return arrayList2;
    }

    /* renamed from: j */
    public void m98634j(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return;
        }
        synchronized (this.f91179a) {
            try {
                if (this.f91179a.get(uid) != null) {
                    return;
                }
                b bVar = new b(this, null);
                bVar.m98645h(uid);
                bVar.m98644g(System.currentTimeMillis());
                bVar.m98643f(1);
                this.f91179a.put(uid, bVar);
                m98626a();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
