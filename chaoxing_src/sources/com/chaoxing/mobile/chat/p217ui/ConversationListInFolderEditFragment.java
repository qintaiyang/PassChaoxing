package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Intent;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import java.util.ArrayList;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p514df.C32561l0;
import p514df.C32567o0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationListInFolderEditFragment extends ConversationListEditFragment {

    /* renamed from: C */
    public ConversationFolder f31353C;

    /* renamed from: D */
    public ConversationFolderManager.FolderCache f31354D;

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListEditFragment
    /* renamed from: F9 */
    public void mo35989F9() {
        Intent intent = new Intent(this.f31140p, (Class<?>) MoveConversationFolderActivity.class);
        intent.putParcelableArrayListExtra("listConversation", this.f31133i);
        intent.putExtra("curFolderId", this.f31353C.getId());
        startActivityForResult(intent, 9);
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void updateMessageInFolder(C32567o0 event) {
        ConversationFolderManager.FolderCache folderCacheM132470c = event.m132470c(this.f31353C.getId());
        this.f31354D = folderCacheM132470c;
        if (folderCacheM132470c == null) {
            this.f31132h.clear();
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(folderCacheM132470c.conversionInfoList);
        this.f31134j.m33915y2(arrayList);
        this.f31132h.clear();
        this.f31132h.addAll(arrayList);
        this.f31131g.notifyDataSetChanged();
        this.f31146v = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            if (((ConversationInfo) arrayList.get(i11)).getTop() >= 0) {
                this.f31146v++;
            }
        }
        if (this.f31146v != 0) {
            this.f31147w.m77525c();
        } else {
            m35996Q9(true);
            this.f31147w.m77523a();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListEditFragment
    /* renamed from: N9 */
    public void mo35993N9() {
        EventBus.getDefault().post(new C32561l0());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListEditFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f31353C = (ConversationFolder) getArguments().getParcelable("folder");
    }
}
