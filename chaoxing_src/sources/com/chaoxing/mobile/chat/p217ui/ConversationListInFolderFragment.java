package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.PopupWindow;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.chat.bean.ConversationFolder;
import com.chaoxing.mobile.chat.manager.ConversationFolderManager;
import com.chaoxing.mobile.chat.widget.C10242t0;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.notify.p239ui.CreateNoticeEditorActivity;
import com.chaoxing.study.account.InterfaceC24110v;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import p514df.C32561l0;
import p514df.C32567o0;
import p514df.C32577t0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ConversationListInFolderFragment extends ConversationListFragment {

    /* renamed from: G1 */
    public ConversationFolder f31355G1;

    /* renamed from: H1 */
    public ConversationFolderManager.FolderCache f31356H1;

    /* renamed from: I1 */
    public boolean f31357I1;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListInFolderFragment$a */
    public class RunnableC9348a implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9348a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ConversationListInFolderFragment.this.f31224e.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListInFolderFragment$b */
    public class C9349b implements InterfaceC24110v {
        public C9349b() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (ConversationFolderManager.f28309k.equals(ConversationListInFolderFragment.this.f31355G1.getId())) {
                ConversationListInFolderFragment conversationListInFolderFragment = ConversationListInFolderFragment.this;
                conversationListInFolderFragment.m36145ua(conversationListInFolderFragment.f31356H1);
            } else {
                ConversationListInFolderFragment conversationListInFolderFragment2 = ConversationListInFolderFragment.this;
                conversationListInFolderFragment2.m36143ta(conversationListInFolderFragment2.f31356H1);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ConversationListInFolderFragment$c */
    public class C9350c implements C10242t0.d {
        public C9350c() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: a */
        public void mo36177a() {
            ConversationListInFolderFragment.this.m36152ya();
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: d */
        public void mo36180d() {
            Intent intent = new Intent(ConversationListInFolderFragment.this.f31213Y, (Class<?>) CreateConversationFolderActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36883u);
            intent.putExtra("pid", ConversationListInFolderFragment.this.f31355G1.getId());
            ConversationListInFolderFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: e */
        public void mo36181e() {
            Intent intent = new Intent(ConversationListInFolderFragment.this.f31213Y, (Class<?>) CreateNoticeEditorActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36883u);
            ConversationListInFolderFragment.this.startActivity(intent);
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: f */
        public void mo36182f() {
            if (ConversationFolderManager.f28309k.equals(ConversationListInFolderFragment.this.f31355G1.getId())) {
                ConversationListInFolderFragment conversationListInFolderFragment = ConversationListInFolderFragment.this;
                conversationListInFolderFragment.m36145ua(conversationListInFolderFragment.f31356H1);
            } else {
                ConversationListInFolderFragment conversationListInFolderFragment2 = ConversationListInFolderFragment.this;
                conversationListInFolderFragment2.m36143ta(conversationListInFolderFragment2.f31356H1);
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: b */
        public void mo36178b() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10242t0.d
        /* renamed from: c */
        public void mo36179c() {
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: La */
    public boolean mo36087La() {
        return true;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        ConversationInfo conversationInfo;
        if (requestCode != 4) {
            super.onActivityResult(requestCode, resultCode, data);
        } else {
            if (resultCode != -1 || data == null || (conversationInfo = (ConversationInfo) data.getParcelableExtra("conversationInfo")) == null) {
                return;
            }
            this.f31193I.m32759T(conversationInfo);
            EventBus.getDefault().post(new C32561l0());
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: Hb */
    public void mo36080Hb(View v11) {
        C10242t0 c10242t0 = new C10242t0();
        c10242t0.m39078e(new C9350c());
        PopupWindow popupWindowM39077d = c10242t0.m39077d(this.f31213Y, !ConversationFolderManager.f28309k.equals(this.f31355G1.getId()) && this.f31355G1.getLevel() < 5);
        popupWindowM39077d.showAtLocation(v11, 53, (int) C6514d.m23592a(this.f31213Y, 8.0f), (int) C6514d.m23592a(this.f31213Y, 64.0f));
        C6778g.m24682d().m24684b(popupWindowM39077d);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: Ia */
    public void mo36081Ia() {
        this.f31193I = ConversationFolderManager.m32731F(this.f31213Y);
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: Oa */
    public void mo36093Oa(String keyword) {
        if (this.f31193I == null) {
            this.f31193I = ConversationFolderManager.m32731F(this.f31213Y);
        }
        m36097Qa(false);
        m36095Pa();
        mo36105Ub();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: Za */
    public boolean mo36113Za(ConversationInfo conversationInfo) {
        Bundle bundle = new Bundle();
        bundle.putInt(C10883e.f36843a, C10883e.f36883u);
        bundle.putParcelable("folder", this.f31355G1);
        if (conversationInfo != null) {
            bundle.putParcelable("selected_conversation_info", conversationInfo);
        }
        C8107h.m31046a(getContext(), ConversationListInFolderEditFragment.class, bundle);
        return true;
    }

    /* renamed from: ac */
    public void m36176ac() {
        ArrayList<ConversationInfo> arrayList;
        ConversationFolderManager.FolderCache folderCache = this.f31356H1;
        if (folderCache != null && (arrayList = folderCache.conversionInfoList) != null && !arrayList.isEmpty()) {
            ConversationFolderManager.FolderCache folderCache2 = this.f31356H1;
            if (folderCache2.unReadCount > 0 || folderCache2.redPointStatus != 0) {
                this.f31357I1 = true;
                return;
            }
        }
        this.f31357I1 = false;
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: sa */
    public void mo36141sa() {
        if (this.f31357I1) {
            m36070Bb("确认清除此文件夹下的所有未读红点？", new C9349b());
        } else {
            C6518a.m23606k(this.f31213Y, getString(C8207R.string.message_tip_no_unread)).m23623s();
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, com.chaoxing.mobile.chat.p217ui.ConversationAdapter.InterfaceC9209c
    /* renamed from: E7 */
    public void mo35767E7(ConversationInfo conversationInfo) {
        if (conversationInfo.getType() == 21) {
            ConversationFolderManager.FolderCache folderCache = (ConversationFolderManager.FolderCache) conversationInfo.getTagObj();
            if (folderCache != null) {
                Intent intent = new Intent(this.f31213Y, (Class<?>) CreateConversationFolderActivity.class);
                intent.putExtra("conversationFolder", folderCache.folder);
                startActivity(intent);
            }
            this.f31224e.m107233N();
        } else {
            Intent intent2 = new Intent(this.f31213Y, (Class<?>) MoveConversationFolderActivity.class);
            intent2.putExtra("conversationInfo", conversationInfo);
            intent2.putExtra("curFolderId", this.f31355G1.getId());
            startActivity(intent2);
        }
        this.f31224e.m107233N();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: Ub */
    public void mo36105Ub() {
        EventBus.getDefault().post(new C32561l0());
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f31246s.setVisibility(0);
        this.f31226f.setText(this.f31355G1.getName());
        this.f31228g.setVisibility(0);
        this.f31232i.setVisibility(0);
        this.f31232i.setBackgroundColor(0);
        this.f31232i.setCompoundDrawablesWithIntrinsicBounds(C16970h.m65785g(this.f31213Y, C8207R.drawable.icon_clear_unread), 0, 0, 0);
        this.f31236k.setVisibility(8);
        this.f31238l.setText(C8207R.string.no_cotent);
        m36176ac();
        this.f31240m.setVisibility(8);
        this.f31230h.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f31355G1 = (ConversationFolder) getArguments().getParcelable("folder");
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public void updateMessageInFolder(C32567o0 event) {
        C6335d.m22919d().m23008u().mo22935D("updateMessageInFolder...");
        if (this.f31355G1 != null) {
            this.f31243p.setVisibility(8);
            ConversationFolderManager.FolderCache folderCacheM132470c = event.m132470c(this.f31355G1.getId());
            this.f31356H1 = folderCacheM132470c;
            if (folderCacheM132470c != null) {
                List<ConversationInfo> listSynchronizedList = Collections.synchronizedList(new ArrayList());
                this.f31186C = listSynchronizedList;
                listSynchronizedList.addAll(folderCacheM132470c.conversionInfoList);
                this.f31191G.m33915y2(this.f31186C);
                this.f31185B.clear();
                this.f31185B.addAll(this.f31186C);
            } else {
                this.f31185B.clear();
            }
            this.f31241n.notifyDataSetChanged();
            if (this.f31185B.isEmpty()) {
                this.f31234j.setVisibility(0);
                this.f31224e.m107074y();
            } else {
                this.f31234j.setVisibility(8);
                this.f31224e.setHasMoreData(false);
                this.f31199O.postDelayed(new RunnableC9348a(), 10L);
            }
            m36176ac();
            if (this.f31209W == null) {
                this.f31224e.m107125i();
            }
        }
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: ea */
    public void mo36118ea(View itemContact) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: ga */
    public void mo36121ga(ConversationInfo conversationInfo) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    public void updateConversation(C32561l0 updateConversationEvent) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    public void updateUnReadMsgCount(final C32577t0 event) {
    }

    @Override // com.chaoxing.mobile.chat.p217ui.ConversationListFragment
    /* renamed from: qa */
    public void mo36138qa() {
    }
}
