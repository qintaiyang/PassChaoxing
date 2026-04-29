package com.franmontiel.persistentcookiejar;

import com.franmontiel.persistentcookiejar.cache.CookieCache;
import com.franmontiel.persistentcookiejar.persistence.CookiePersistor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;
import okhttp3.HttpUrl;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class PersistentCookieJar implements ClearableCookieJar {

    /* renamed from: a */
    public CookieCache f100745a;

    /* renamed from: b */
    public CookiePersistor f100746b;

    @Override // com.franmontiel.persistentcookiejar.ClearableCookieJar
    /* renamed from: a */
    public synchronized void mo107281a() {
        this.f100745a.clear();
        this.f100745a.addAll(this.f100746b.mo107289b());
    }

    @Override // com.franmontiel.persistentcookiejar.ClearableCookieJar
    public synchronized void clear() {
        this.f100745a.clear();
        this.f100746b.clear();
    }

    @Override // okhttp3.CookieJar
    public synchronized List<Cookie> loadForRequest(HttpUrl httpUrl) {
        ArrayList arrayList;
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList = new ArrayList();
            Iterator<Cookie> it = this.f100745a.iterator();
            while (it.hasNext()) {
                Cookie next = it.next();
                if (m107283c(next)) {
                    arrayList2.add(next);
                    it.remove();
                } else if (next.matches(httpUrl)) {
                    arrayList.add(next);
                }
            }
            this.f100746b.removeAll(arrayList2);
        } catch (Throwable th2) {
            throw th2;
        }
        return arrayList;
    }

    @Override // okhttp3.CookieJar
    public synchronized void saveFromResponse(HttpUrl httpUrl, List<Cookie> list) {
        this.f100745a.addAll(list);
        this.f100746b.mo107288a(m107282b(list));
    }

    /* renamed from: b */
    public static List<Cookie> m107282b(List<Cookie> list) {
        ArrayList arrayList = new ArrayList();
        for (Cookie cookie : list) {
            if (cookie.persistent()) {
                arrayList.add(cookie);
            }
        }
        return arrayList;
    }

    public PersistentCookieJar(CookieCache cookieCache, CookiePersistor cookiePersistor) {
        this.f100745a = cookieCache;
        this.f100746b = cookiePersistor;
        cookieCache.addAll(cookiePersistor.mo107289b());
    }

    /* renamed from: c */
    public static boolean m107283c(Cookie cookie) {
        if (cookie.expiresAt() < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }
}
