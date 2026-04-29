package com.chaoxing.mobile.resource;

import android.content.Context;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.util.C26117w;
import java.util.ArrayDeque;
import ml.C37773j;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.h */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21129h {

    /* renamed from: a */
    public Context f77634a;

    public C21129h(Context context) {
        this.f77634a = context.getApplicationContext();
    }

    /* renamed from: a */
    public void m83506a(C21591w mResourceMsgHelper, FolderInfo editfolder) {
        int shareType = editfolder.getShareType();
        Folder folderM85355l = mResourceMsgHelper.m85355l(editfolder.getCfid());
        if (folderM85355l != null) {
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.add(folderM85355l);
            while (arrayDeque.size() != 0) {
                Folder folder = (Folder) arrayDeque.poll();
                m83507b(folder, shareType);
                if (folder.getSubList() != null && !folder.getSubList().isEmpty()) {
                    for (Folder folder2 : folder.getSubList()) {
                        if (folder2 != null) {
                            arrayDeque.add(folder2);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final void m83507b(Folder folder, int shareType) {
        String content = folder.getResource().getContent();
        String str = "\"shareType\":" + folder.getFolderInfo().getShareType();
        StringBuilder sb2 = new StringBuilder(content);
        sb2.replace(content.indexOf(str), content.indexOf(str) + str.length(), "\"shareType\":" + shareType);
        folder.getResource().setContent(sb2.toString());
        C37773j.m155402w(this.f77634a).m155425z(folder.getResource());
    }

    /* renamed from: c */
    public void m83508c(Account curUser, C21591w mResourceMsgHelper, long folderId, Resource moveRes) {
        if (C26117w.m106852d(moveRes.getCataid(), "100000017")) {
            FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(C37773j.m155402w(this.f77634a).m155420t(curUser.getUid(), "100000017", folderId + ""));
            FolderInfo folderInfoM82692k2 = ResourceClassBridge.m82692k(moveRes);
            int shareType = folderInfoM82692k.getShareType();
            if (shareType == folderInfoM82692k2.getShareType()) {
                return;
            }
            folderInfoM82692k2.setShareType(shareType);
            m83506a(mResourceMsgHelper, folderInfoM82692k2);
        }
    }
}
