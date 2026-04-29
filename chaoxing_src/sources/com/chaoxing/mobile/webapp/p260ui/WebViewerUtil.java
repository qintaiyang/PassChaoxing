package com.chaoxing.mobile.webapp.p260ui;

import android.annotation.SuppressLint;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class WebViewerUtil {

    /* renamed from: b */
    public static WebViewerUtil f86121b = new WebViewerUtil();

    /* renamed from: a */
    public Set<Fragment> f86122a = new HashSet();

    /* renamed from: g */
    public void m93628g() {
        m93629h(0);
    }

    /* renamed from: c */
    public static WebViewerUtil m93623c() {
        return f86121b;
    }

    @SuppressLint({"RestrictedApi"})
    /* renamed from: b */
    public void m93624b(final Fragment fragment) {
        this.f86122a.add(fragment);
        fragment.getLifecycle().addObserver(new GenericLifecycleObserver() { // from class: com.chaoxing.mobile.webapp.ui.WebViewerUtil.1
            @Override // androidx.lifecycle.LifecycleEventObserver
            public void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    WebViewerUtil.this.f86122a.remove(fragment);
                }
            }
        });
    }

    /* renamed from: d */
    public final String m93625d() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", 1);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return jSONObject.toString();
    }

    /* renamed from: e */
    public void m93626e() {
        Iterator<Fragment> it = this.f86122a.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (next == null || !next.isAdded() || next.isDetached() || !WebAppViewerFragment.class.isInstance(next)) {
                it.remove();
            } else {
                ((WebAppViewerFragment) next).m93513La();
            }
        }
    }

    /* renamed from: f */
    public void m93627f(Fragment fragment) {
        this.f86122a.remove(fragment);
    }

    /* renamed from: h */
    public void m93629h(int mode) {
        Iterator<Fragment> it = this.f86122a.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (next == null || !next.isAdded() || next.isDetached() || !WebAppViewerFragment.class.isInstance(next)) {
                it.remove();
            } else {
                ((WebAppViewerFragment) next).m93536Wa(true, mode);
            }
        }
    }

    /* renamed from: i */
    public void m93630i(int type) {
        Iterator<Fragment> it = this.f86122a.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (next == null || !next.isAdded() || next.isDetached() || !WebAppViewerFragment.class.isInstance(next)) {
                it.remove();
            } else {
                ((WebAppViewerFragment) next).m93544ab(true, type);
            }
        }
    }

    /* renamed from: j */
    public void m93631j() {
        Iterator<Fragment> it = this.f86122a.iterator();
        while (it.hasNext()) {
            Fragment next = it.next();
            if (next == null || !next.isAdded() || next.isDetached() || !WebAppViewerFragment.class.isInstance(next)) {
                it.remove();
            } else {
                ((WebAppViewerFragment) next).m93507Ha("CLIENT_SYNC_RECENT_USE", m93625d());
            }
        }
    }
}
