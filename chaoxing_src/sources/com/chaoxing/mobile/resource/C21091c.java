package com.chaoxing.mobile.resource;

import android.content.Context;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21091c {

    /* renamed from: a */
    public static final String f77344a = "-1000";

    /* renamed from: b */
    public static final String f77345b = "course_group";

    /* renamed from: c */
    public static final String f77346c = "order";

    /* renamed from: a */
    public static int m83162a(Context context) {
        return context.getSharedPreferences(f77345b, 0).getInt(AccountManager.m97946E().m97969F().getUid() + "_" + f77346c, -1);
    }

    /* renamed from: c */
    public static Group m83164c() {
        Group group = new Group();
        group.setId("-1000");
        group.setName("我的课程");
        group.setIsFolder(1);
        group.setList(new ArrayList());
        group.setTop(1);
        return group;
    }

    /* renamed from: b */
    public static boolean m83163b(Group group) {
        return C26117w.m106852d(group.getId(), "-1000");
    }

    /* renamed from: d */
    public static void m83165d(Context context, int index) {
        if (AccountManager.m97946E().m98012c0()) {
            return;
        }
        context.getSharedPreferences(f77345b, 0).edit().putInt(AccountManager.m97946E().m97969F().getUid() + "_" + f77346c, index).commit();
    }
}
