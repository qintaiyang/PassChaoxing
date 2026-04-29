package com.chaoxing.mobile.group.p230ui;

import android.content.Context;
import android.content.Intent;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.ResourceListEditorActivity;
import com.chaoxing.mobile.resource.Resource;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.ui.s2 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C15927s2 {

    /* renamed from: c */
    public static C15927s2 f56596c = new C15927s2();

    /* renamed from: a */
    public a f56597a;

    /* renamed from: b */
    public b f56598b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.s2$a */
    public interface a {
        /* renamed from: a */
        void mo58453a(Resource parentFolder, Resource newResource);

        /* renamed from: b */
        Resource mo58454b();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.s2$b */
    public interface b {
        /* renamed from: a */
        void mo52410a(Resource parentFolder, Resource newResource);

        /* renamed from: b */
        List<Resource> mo52411b();

        /* renamed from: c */
        Resource mo52412c();
    }

    /* renamed from: f */
    public static C15927s2 m61494f() {
        return f56596c;
    }

    /* renamed from: a */
    public void m61495a(Resource parentFolder, Resource resource) {
        b bVar = this.f56598b;
        if (bVar != null) {
            bVar.mo52410a(parentFolder, resource);
        }
    }

    /* renamed from: b */
    public Intent m61496b(Context context, Group group) {
        Intent intent = new Intent(context, (Class<?>) ResourceListEditorActivity.class);
        intent.putExtra("group", group);
        intent.putExtra("operation", "edit");
        return intent;
    }

    /* renamed from: c */
    public Resource m61497c() {
        a aVar = this.f56597a;
        if (aVar != null) {
            return aVar.mo58454b();
        }
        return null;
    }

    /* renamed from: d */
    public List<Resource> m61498d() {
        b bVar = this.f56598b;
        if (bVar != null) {
            return bVar.mo52411b();
        }
        return null;
    }

    /* renamed from: e */
    public Resource m61499e() {
        b bVar = this.f56598b;
        if (bVar != null) {
            return bVar.mo52412c();
        }
        return null;
    }

    /* renamed from: g */
    public Intent m61500g(Context context, Group group) {
        Intent intent = new Intent(context, (Class<?>) ResourceListEditorActivity.class);
        intent.putExtra("group", group);
        intent.putExtra("operation", "move");
        return intent;
    }

    /* renamed from: h */
    public void m61501h(a editCallbacks) {
        this.f56597a = editCallbacks;
    }

    /* renamed from: i */
    public void m61502i(b moveCallbacks) {
        this.f56598b = moveCallbacks;
    }
}
