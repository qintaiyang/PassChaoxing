package com.chaoxing.mobile.group.branch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.chaoxing.mobile.group.Group;
import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.branch.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14122s {
    /* renamed from: a */
    public static void m54259a(Activity activity, GroupId folderId, int top2, int requestCode) {
        m54260b(activity, folderId, top2, requestCode, -1, null);
    }

    /* renamed from: b */
    public static void m54260b(Activity activity, GroupId folderId, int top2, int requestCode, int longClickPosition, Group longClickGroup) {
        Intent intent = new Intent(activity, (Class<?>) GroupListEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("option", "edit");
        bundle.putInt(GroupListEditorActivity.f47148G, top2 != 1 ? 0 : 1);
        bundle.putParcelable("editFolderId", folderId);
        bundle.putInt("longClickPosition", longClickPosition);
        bundle.putParcelable("longClickGroup", longClickGroup);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: c */
    public static void m54261c(Activity activity, ArrayList<GroupId> movedIdList, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) GroupListEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("option", "move");
        bundle.putParcelableArrayList("movedIdList", movedIdList);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: d */
    public static void m54262d(Activity activity, ArrayList<GroupId> movedIdList, Group group, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) GroupListEditorActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("option", "move");
        bundle.putParcelableArrayList("movedIdList", movedIdList);
        bundle.putParcelable("currentFolder", group);
        intent.putExtras(bundle);
        activity.startActivityForResult(intent, requestCode);
    }
}
