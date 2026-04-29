package com.chaoxing.mobile.group;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.model.Account;
import com.fanzhou.common.AlbumItem;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import p1063wv.C41243d;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14167f {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.f$a */
    public class a implements InterfaceC40499d {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC26057a f48672a;

        public a(final InterfaceC26057a val$listener) {
            this.f48672a = val$listener;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object pO) {
            InterfaceC26057a interfaceC26057a = this.f48672a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(pO);
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
            InterfaceC26057a interfaceC26057a = this.f48672a;
            if (interfaceC26057a != null) {
                interfaceC26057a.onPostExecute(null);
            }
        }
    }

    /* renamed from: b */
    public void m54594b(Context context, Group group, Account userInfo, List<Attachment> attachments, InterfaceC26057a listener) {
        m54593a(context, group, userInfo, null, null, null, attachments, null, 1, listener);
    }

    /* renamed from: d */
    public final TopicUploadParam m54595d(Context context, Group groupInfo, Account loginUser, String title, String content, TopicFolder folder, List<Attachment> attachments, List<AlbumItem> selectedBmp, int remind) {
        String bbsid;
        String id2;
        if (groupInfo != null) {
            id2 = groupInfo.getId();
            bbsid = groupInfo.getBbsid();
            if (C26115u.m106829l(id2) && C26117w.m106865q(bbsid)) {
                C6518a.m23606k(context, "未选择小组").m23623s();
                return null;
            }
        } else {
            bbsid = "";
            id2 = bbsid;
        }
        if (loginUser == null) {
            AccountManager.m97946E().m97988O0();
            return null;
        }
        String uid = loginUser.getUid();
        TopicUploadParam topicUploadParam = new TopicUploadParam();
        topicUploadParam.setCircleId(id2);
        topicUploadParam.setGroupBBSId(bbsid);
        topicUploadParam.setUid(uid);
        topicUploadParam.setTitle(title);
        topicUploadParam.setContent(content);
        if (selectedBmp == null) {
            selectedBmp = new ArrayList<>();
        }
        int size = selectedBmp.size();
        ArrayList arrayList = new ArrayList();
        String str = "";
        for (int i11 = 0; i11 < size; i11++) {
            AlbumItem albumItem = selectedBmp.get(i11);
            if (albumItem.isFromServer()) {
                str = str + albumItem.getMediaUrl() + ";";
            } else {
                arrayList.add(selectedBmp.get(i11));
            }
        }
        topicUploadParam.setFiles(arrayList);
        topicUploadParam.setUuid(UUID.randomUUID().toString());
        if (folder != null) {
            topicUploadParam.setFolderId(folder.getId() + "");
        }
        if (attachments != null) {
            topicUploadParam.setAttachment(C41243d.m166798a().m107913D(attachments));
        }
        topicUploadParam.setRemind(remind);
        return topicUploadParam;
    }

    /* renamed from: c */
    public static C14167f m54592c() {
        return new C14167f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public void m54593a(Context context, Group groupInfo, Account loginUser, String title, String content, TopicFolder folder, List<Attachment> attachments, List<AlbumItem> selectedBmp, int remind, InterfaceC26057a listener) {
        C14182k0 c14182k0 = new C14182k0(context);
        TopicUploadParam topicUploadParamM54595d = m54595d(context, groupInfo, loginUser, title, content, folder, attachments, selectedBmp, remind);
        if (topicUploadParamM54595d == null) {
            return;
        }
        c14182k0.m54778e((LifecycleOwner) context, topicUploadParamM54595d, new a(listener));
    }
}
