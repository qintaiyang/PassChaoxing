package com.chaoxing.mobile.study.account.cache;

import ae.C0133a;
import android.app.Application;
import android.content.Context;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import ax.C2815a;
import com.chaoxing.library.app.C8104e;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import p540e9.SharedPreferencesC32779b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.account.cache.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22096d {

    /* renamed from: a */
    public static final String f81541a = "cx_login_cache_encrypt";

    /* renamed from: b */
    public static final String f81542b = "login_cache";

    /* renamed from: c */
    public static volatile C22096d f81543c;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.d$a */
    public class a extends C2815a<List<LoginCache>> {
        public a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.cache.d$b */
    public class b extends C2815a<List<LoginCache>> {
        public b() {
        }
    }

    /* renamed from: f */
    public static C22096d m88031f() {
        if (f81543c == null) {
            synchronized (C22096d.class) {
                try {
                    if (f81543c == null) {
                        f81543c = new C22096d();
                    }
                } finally {
                }
            }
        }
        return f81543c;
    }

    /* renamed from: d */
    public final String m88032d(Context context) {
        List<LoginCache> list;
        String string = SharedPreferencesC32779b.m133260k(context, f81541a).getString(f81542b, "");
        if (!C33960f.m137137m(string) || (list = (List) C0133a.m638c(string, new b().m2969g())) == null || list.isEmpty()) {
            return "";
        }
        for (LoginCache loginCache : list) {
            loginCache.setEncryptPwd(C22097e.m88038a(loginCache.getEncryptPwd()));
        }
        String strM642g = C0133a.m642g(list);
        SharedPreferencesC32779b.m133260k(context, f81541a).m133264h().edit().putString(f81542b, strM642g).apply();
        SharedPreferencesC32779b.m133260k(context, f81541a).edit().clear().apply();
        return strM642g;
    }

    /* renamed from: g */
    public final List<LoginCache> m88034g() {
        List list;
        ArrayList arrayList = new ArrayList();
        try {
            Application applicationM30979m = C8104e.m30969l().m30979m();
            String string = SharedPreferencesC32779b.m133260k(applicationM30979m, f81541a).m133264h().getString(f81542b, "");
            if (C33960f.m137127c(string)) {
                string = m88032d(applicationM30979m);
            }
            if (C33960f.m137137m(string) && (list = (List) C0133a.m638c(string, new a().m2969g())) != null && !list.isEmpty()) {
                arrayList.addAll(list);
            }
            return arrayList;
        } catch (Exception e11) {
            e11.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: h */
    public LiveData<List<LoginCache>> m88035h() {
        final MutableLiveData mutableLiveData = new MutableLiveData();
        new Thread(new Runnable() { // from class: com.chaoxing.mobile.study.account.cache.a
            @Override // java.lang.Runnable
            public final void run() {
                C22096d.m88028a(this.f81532a, mutableLiveData);
            }
        }).start();
        return mutableLiveData;
    }

    /* renamed from: i */
    public void m88036i(Context context) {
        SharedPreferencesC32779b.m133260k(context, f81541a).m133264h().edit().remove(f81542b).apply();
    }

    /* renamed from: a */
    public static /* synthetic */ void m88028a(C22096d c22096d, MutableLiveData mutableLiveData) {
        c22096d.getClass();
        synchronized (C22096d.class) {
            mutableLiveData.postValue(c22096d.m88034g());
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m88029b(C22096d c22096d, String str, Context context) {
        c22096d.getClass();
        synchronized (C22096d.class) {
            try {
                try {
                    List<LoginCache> listM88034g = c22096d.m88034g();
                    ListIterator<LoginCache> listIterator = listM88034g.listIterator();
                    while (listIterator.hasNext()) {
                        if (str.equals(listIterator.next().getMobile())) {
                            listIterator.remove();
                        }
                    }
                    SharedPreferencesC32779b.m133260k(context, f81541a).m133264h().edit().putString(f81542b, C0133a.m642g(listM88034g)).apply();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: c */
    public static /* synthetic */ void m88030c(C22096d c22096d, String str, String str2, Context context) {
        c22096d.getClass();
        synchronized (C22096d.class) {
            try {
                try {
                    List<LoginCache> listM88034g = c22096d.m88034g();
                    ListIterator<LoginCache> listIterator = listM88034g.listIterator();
                    while (listIterator.hasNext()) {
                        if (str.equals(listIterator.next().getMobile())) {
                            listIterator.remove();
                        }
                    }
                    LoginCache loginCache = new LoginCache();
                    loginCache.setMobile(str);
                    loginCache.setEncryptPwd(str2);
                    loginCache.setCreateTime(System.currentTimeMillis());
                    listM88034g.add(0, loginCache);
                    if (listM88034g.size() > 10) {
                        listM88034g = listM88034g.subList(0, 10);
                    }
                    SharedPreferencesC32779b.m133260k(context, f81541a).m133264h().edit().putString(f81542b, C0133a.m642g(listM88034g)).apply();
                } catch (Exception e11) {
                    e11.printStackTrace();
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: e */
    public void m88033e(final String mobile) {
        if (C33960f.m137137m(mobile)) {
            final Application applicationM30979m = C8104e.m30969l().m30979m();
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.study.account.cache.c
                @Override // java.lang.Runnable
                public final void run() {
                    C22096d.m88029b(this.f81538a, mobile, applicationM30979m);
                }
            }).start();
        }
    }

    /* renamed from: j */
    public void m88037j(final String mobile, final String pwd) {
        if (C33960f.m137137m(mobile) && C33960f.m137137m(pwd)) {
            final Application applicationM30979m = C8104e.m30969l().m30979m();
            new Thread(new Runnable() { // from class: com.chaoxing.mobile.study.account.cache.b
                @Override // java.lang.Runnable
                public final void run() {
                    C22096d.m88030c(this.f81534a, mobile, pwd, applicationM30979m);
                }
            }).start();
        }
    }
}
