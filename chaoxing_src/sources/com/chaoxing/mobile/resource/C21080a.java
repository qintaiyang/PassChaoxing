package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.Window;
import android.view.WindowManager;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.widget.GroupFolder;
import com.chaoxing.mobile.resource.p246ui.DialogC21578r;
import com.chaoxing.study.account.AccountManager;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21080a {

    /* renamed from: h */
    public static final int f77333h = 0;

    /* renamed from: i */
    public static final int f77334i = 1;

    /* renamed from: a */
    public DialogC21578r.h f77335a;

    /* renamed from: b */
    public DialogC21578r.j f77336b;

    /* renamed from: c */
    public Context f77337c;

    /* renamed from: d */
    public int f77338d;

    /* renamed from: e */
    public List<Resource> f77339e;

    /* renamed from: f */
    public List<GroupFolder> f77340f;

    /* renamed from: g */
    public int f77341g;

    public C21080a(Context context) {
        this.f77341g = 0;
        this.f77337c = context;
        this.f77338d = C8207R.string.sub_addSub;
    }

    /* renamed from: f */
    public void m83134f(long sourceFolderId) {
        m83137i(sourceFolderId, false);
    }

    /* renamed from: g */
    public void m83135g(long sourceFolderId, long selectedFolderId, boolean isFromGroup, boolean editMode) {
        m83136h(sourceFolderId, selectedFolderId, isFromGroup, editMode, null);
    }

    /* renamed from: i */
    public void m83137i(long sourceFolderId, boolean isFromGroup) {
        m83138j(sourceFolderId, isFromGroup, false);
    }

    /* renamed from: a */
    public void m83129a(List<Resource> folderList) {
        this.f77339e = folderList;
    }

    /* renamed from: b */
    public void m83130b(List<GroupFolder> groupFolders) {
        this.f77340f = groupFolders;
    }

    /* renamed from: c */
    public void m83131c(DialogC21578r.j onCreatedFolderListener) {
        this.f77336b = onCreatedFolderListener;
    }

    /* renamed from: d */
    public void m83132d(DialogC21578r.h onDialogPositiveListener) {
        this.f77335a = onDialogPositiveListener;
    }

    /* renamed from: e */
    public void m83133e(int titleId) {
        this.f77338d = titleId;
    }

    /* renamed from: j */
    public void m83138j(long sourceFolderId, boolean isFromGroup, boolean editMode) {
        m83135g(sourceFolderId, -1L, isFromGroup, editMode);
    }

    /* renamed from: k */
    public void m83139k() {
        m83137i(0L, true);
    }

    /* renamed from: l */
    public void m83140l() {
        m83137i(-1L, false);
    }

    /* renamed from: h */
    public void m83136h(long sourceFolderId, long selectedFolderId, boolean isFromGroup, boolean editMode, List<Resource> moveResource) {
        if (AccountManager.m97946E().m98012c0()) {
            AccountManager.m97946E().m97988O0();
            return;
        }
        DialogC21578r dialogC21578r = new DialogC21578r(this.f77337c, isFromGroup, editMode, moveResource, this.f77341g);
        Window window = dialogC21578r.getWindow();
        window.getDecorView().setPadding(0, 0, 0, 0);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        dialogC21578r.setCanceledOnTouchOutside(false);
        dialogC21578r.m85110T(sourceFolderId);
        dialogC21578r.m85109S(selectedFolderId);
        if (isFromGroup) {
            List<GroupFolder> list = this.f77340f;
            if (list != null) {
                dialogC21578r.m85113W(list);
            }
        } else {
            dialogC21578r.m85112V(this.f77339e);
        }
        dialogC21578r.m85105O(this.f77335a).m85108R(this.f77336b).m85106P(this.f77338d).show();
    }

    public C21080a(Context context, int from) {
        this.f77337c = context;
        this.f77338d = C8207R.string.sub_addSub;
        this.f77341g = from;
    }
}
