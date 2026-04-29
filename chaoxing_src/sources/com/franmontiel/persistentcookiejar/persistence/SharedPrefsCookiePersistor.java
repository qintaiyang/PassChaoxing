package com.franmontiel.persistentcookiejar.persistence;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import anet.channel.util.HttpConstant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import okhttp3.Cookie;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@SuppressLint({"CommitPrefEdits"})
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes8.dex */
public class SharedPrefsCookiePersistor implements CookiePersistor {

    /* renamed from: a */
    public final SharedPreferences f100751a;

    public SharedPrefsCookiePersistor(Context context) {
        this(context.getSharedPreferences("CookiePersistence", 0));
    }

    public SharedPrefsCookiePersistor(SharedPreferences sharedPreferences) {
        this.f100751a = sharedPreferences;
    }

    /* renamed from: c */
    public static String m107290c(Cookie cookie) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(cookie.secure() ? "https" : "http");
        sb2.append(HttpConstant.SCHEME_SPLIT);
        sb2.append(cookie.domain());
        sb2.append(cookie.path());
        sb2.append("|");
        sb2.append(cookie.name());
        return sb2.toString();
    }

    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    /* renamed from: a */
    public void mo107288a(Collection<Cookie> collection) {
        SharedPreferences.Editor editorEdit = this.f100751a.edit();
        for (Cookie cookie : collection) {
            editorEdit.putString(m107290c(cookie), new SerializableCookie().encode(cookie));
        }
        editorEdit.commit();
    }

    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    /* renamed from: b */
    public List<Cookie> mo107289b() throws Throwable {
        ArrayList arrayList = new ArrayList(this.f100751a.getAll().size());
        Iterator<Map.Entry<String, ?>> it = this.f100751a.getAll().entrySet().iterator();
        while (it.hasNext()) {
            Cookie cookieDecode = new SerializableCookie().decode((String) it.next().getValue());
            if (cookieDecode != null) {
                arrayList.add(cookieDecode);
            }
        }
        return arrayList;
    }

    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void clear() {
        this.f100751a.edit().clear().commit();
    }

    @Override // com.franmontiel.persistentcookiejar.persistence.CookiePersistor
    public void removeAll(Collection<Cookie> collection) {
        SharedPreferences.Editor editorEdit = this.f100751a.edit();
        Iterator<Cookie> it = collection.iterator();
        while (it.hasNext()) {
            editorEdit.remove(m107290c(it.next()));
        }
        editorEdit.commit();
    }
}
