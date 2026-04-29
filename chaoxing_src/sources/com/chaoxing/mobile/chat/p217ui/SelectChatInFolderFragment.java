package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import p509d9.InterfaceC32467c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelectChatInFolderFragment extends SelectChatFragment implements InterfaceC32467c {

    /* renamed from: Q */
    public ConversationFolderManager.FolderCache f32845Q;

    @Override // com.chaoxing.mobile.chat.p217ui.SelectChatFragment
    /* renamed from: U9 */
    public boolean mo37849U9() {
        return true;
    }

    @Override // p509d9.InterfaceC32467c
    public boolean hasPrevious() {
        return true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.SelectChatFragment
    /* renamed from: ha */
    public void mo37858ha() {
        this.f32809l.clear();
        this.f32809l.addAll(this.f32845Q.conversionInfoList);
        this.f32814q.m33915y2(this.f32809l);
        m37861ka();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        FragmentActivity fragmentActivity = this.f32803H;
        fragmentActivity.setResult(0, fragmentActivity.getIntent());
        return false;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.SelectChatFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32845Q = (ConversationFolderManager.FolderCache) getArguments().getParcelable("folderCache");
    }
}
