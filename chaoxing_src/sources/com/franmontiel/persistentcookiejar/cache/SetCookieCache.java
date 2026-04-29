package com.franmontiel.persistentcookiejar.cache;

import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import okhttp3.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SetCookieCache implements CookieCache {

    /* renamed from: a */
    public Set<IdentifiableCookie> f100748a = new HashSet();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public class SetCookieCacheIterator implements Iterator<Cookie> {

        /* renamed from: a */
        public Iterator<IdentifiableCookie> f100749a;

        public SetCookieCacheIterator() {
            this.f100749a = SetCookieCache.this.f100748a.iterator();
        }

        @Override // java.util.Iterator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Cookie next() {
            return this.f100749a.next().m107285b();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.f100749a.hasNext();
        }

        @Override // java.util.Iterator
        public void remove() {
            this.f100749a.remove();
        }
    }

    @Override // com.franmontiel.persistentcookiejar.cache.CookieCache
    public void clear() {
        this.f100748a.clear();
    }

    @Override // java.lang.Iterable
    public Iterator<Cookie> iterator() {
        return new SetCookieCacheIterator();
    }

    @Override // com.franmontiel.persistentcookiejar.cache.CookieCache
    public void addAll(Collection<Cookie> collection) {
        for (IdentifiableCookie identifiableCookie : IdentifiableCookie.m107284a(collection)) {
            this.f100748a.remove(identifiableCookie);
            this.f100748a.add(identifiableCookie);
        }
    }
}
