package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.mobile.group.TopicFolder;
import com.chaoxing.mobile.resource.Resource;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.t */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14123t {

    /* renamed from: d */
    public static C14123t f48465d = new C14123t();

    /* renamed from: e */
    public static final int f48466e = 0;

    /* renamed from: f */
    public static final int f48467f = 1;

    /* renamed from: g */
    public static final int f48468g = 2;

    /* renamed from: h */
    public static final int f48469h = 0;

    /* renamed from: i */
    public static final int f48470i = 1;

    /* renamed from: a */
    public a f48471a;

    /* renamed from: b */
    public b f48472b;

    /* renamed from: c */
    public List<Group> f48473c = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.t$a */
    public interface a {
        /* renamed from: a */
        void mo34962a(List<Group> selectedGroup);

        /* renamed from: b */
        void mo34963b(List<Group> selectedGroup, List<Topic> selectedTopic, List<TopicFolder> selectedFolder, List<Group> otherGroup);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.branch.t$b */
    public interface b {
        /* renamed from: a */
        void mo51417a(Group group, TopicFolder topicFolder);
    }

    /* renamed from: f */
    public static void m54264f(Context context) {
        m54265g(context, null, Integer.MAX_VALUE);
    }

    /* renamed from: i */
    public static void m54267i(Context context) {
        m54268j(context, null);
    }

    /* renamed from: l */
    public void m54274l() {
        this.f48471a = null;
    }

    /* renamed from: b */
    public static synchronized C14123t m54263b() {
        try {
            if (f48465d == null) {
                synchronized (C14123t.class) {
                    try {
                        if (f48465d == null) {
                            f48465d = new C14123t();
                        }
                    } finally {
                    }
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f48465d;
    }

    /* renamed from: g */
    public static void m54265g(Context context, String title, int maxCount) {
        Intent intent = new Intent(context, (Class<?>) GroupSelectorActivity.class);
        if (title != null) {
            intent.putExtra("title", title);
        }
        Bundle bundle = new Bundle();
        if (maxCount == 1) {
            bundle.putInt(GroupSelectorFragment.f47336P, 1);
        } else {
            bundle.putInt(GroupSelectorFragment.f47336P, 0);
            bundle.putInt("maxSelectCount", maxCount);
        }
        bundle.putBoolean("group_choiceModel", true);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: h */
    public static void m54266h(Context context, String title, int selectMode) {
        Intent intent = new Intent(context, (Class<?>) GroupSelectorActivity.class);
        Bundle bundle = new Bundle();
        if (title != null) {
            bundle.putString("title", title);
        }
        bundle.putInt(GroupSelectorFragment.f47336P, selectMode);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: j */
    public static void m54268j(Context context, String title) {
        Intent intent = new Intent(context, (Class<?>) GroupSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt(GroupSelectorFragment.f47336P, 1);
        if (title != null) {
            bundle.putString("title", title);
        }
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: k */
    public static void m54269k(Activity context, int requestCode, int from, Resource resource) {
        Intent intent = new Intent(context, (Class<?>) GroupSelectorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putInt("from", from);
        bundle.putInt(GroupSelectorFragment.f47336P, 1);
        bundle.putParcelable("resource", resource);
        intent.putExtras(bundle);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: a */
    public void m54270a() {
        this.f48473c.clear();
    }

    /* renamed from: c */
    public List<Group> m54271c() {
        return this.f48473c;
    }

    /* renamed from: d */
    public a m54272d() {
        return this.f48471a;
    }

    /* renamed from: e */
    public b m54273e() {
        return this.f48472b;
    }

    /* renamed from: m */
    public void m54275m(List<Group> selectedList) {
        this.f48473c.clear();
        this.f48473c.addAll(selectedList);
    }

    /* renamed from: n */
    public void m54276n(a selectorCallback) {
        this.f48471a = selectorCallback;
    }

    /* renamed from: o */
    public void m54277o(b selectorCallback) {
        this.f48472b = selectorCallback;
    }
}
