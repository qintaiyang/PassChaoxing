package com.franmontiel.persistentcookiejar.cache;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import okhttp3.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
class IdentifiableCookie {

    /* renamed from: a */
    public Cookie f100747a;

    /* renamed from: a */
    public static List<IdentifiableCookie> m107284a(Collection<Cookie> collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator<Cookie> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(new IdentifiableCookie(it.next()));
        }
        return arrayList;
    }

    /* renamed from: b */
    public Cookie m107285b() {
        return this.f100747a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IdentifiableCookie)) {
            return false;
        }
        IdentifiableCookie identifiableCookie = (IdentifiableCookie) obj;
        return identifiableCookie.f100747a.name().equals(this.f100747a.name()) && identifiableCookie.f100747a.domain().equals(this.f100747a.domain()) && identifiableCookie.f100747a.path().equals(this.f100747a.path()) && identifiableCookie.f100747a.secure() == this.f100747a.secure() && identifiableCookie.f100747a.hostOnly() == this.f100747a.hostOnly();
    }

    public int hashCode() {
        return ((((((((527 + this.f100747a.name().hashCode()) * 31) + this.f100747a.domain().hashCode()) * 31) + this.f100747a.path().hashCode()) * 31) + (!this.f100747a.secure() ? 1 : 0)) * 31) + (!this.f100747a.hostOnly() ? 1 : 0);
    }

    public IdentifiableCookie(Cookie cookie) {
        this.f100747a = cookie;
    }
}
