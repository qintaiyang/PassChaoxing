package com.franmontiel.persistentcookiejar.persistence;

import java.util.Collection;
import java.util.List;
import okhttp3.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public interface CookiePersistor {
    /* renamed from: a */
    void mo107288a(Collection<Cookie> collection);

    /* renamed from: b */
    List<Cookie> mo107289b();

    void clear();

    void removeAll(Collection<Cookie> collection);
}
