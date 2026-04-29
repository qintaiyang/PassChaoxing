package com.chaoxing.mobile.group;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.resource.Resource;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.p */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14198p {

    /* renamed from: c */
    public static C14198p f48993c;

    /* renamed from: a */
    public a f48994a;

    /* renamed from: b */
    public List<Resource> f48995b = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.p$a */
    public interface a {
        /* renamed from: a */
        void m54851a(List<Resource> ress);
    }

    /* renamed from: h */
    public void m54848h() {
        this.f48994a = null;
    }

    /* renamed from: e */
    public static C14198p m54841e() {
        if (f48993c == null) {
            synchronized (C14198p.class) {
                try {
                    if (f48993c == null) {
                        f48993c = new C14198p();
                    }
                } finally {
                }
            }
        }
        return f48993c;
    }

    /* renamed from: f */
    public static void m54842f(Activity activity, Group group, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) GroupResourceSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: g */
    public static void m54843g(Activity activity, Group group, Resource resource, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) GroupResourceSelectActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        bundle.putParcelable("resource", resource);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: a */
    public void m54844a(Resource res) {
        this.f48995b.clear();
        this.f48995b.add(res);
    }

    /* renamed from: b */
    public void m54845b(List<Resource> ress) {
        this.f48995b.clear();
        this.f48995b.addAll(ress);
    }

    /* renamed from: c */
    public void m54846c() {
        this.f48995b.clear();
    }

    /* renamed from: d */
    public List<Resource> m54847d() {
        return this.f48995b;
    }

    /* renamed from: i */
    public void m54849i(a callBack) {
        this.f48994a = callBack;
    }

    /* renamed from: j */
    public void m54850j(List<Resource> selectedResource) {
        a aVar = this.f48994a;
        if (aVar != null) {
            aVar.m54851a(selectedResource);
        }
        this.f48994a = null;
    }
}
