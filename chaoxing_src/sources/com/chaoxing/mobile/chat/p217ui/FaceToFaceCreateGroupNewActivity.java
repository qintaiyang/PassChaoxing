package com.chaoxing.mobile.chat.p217ui;

import af.C0139f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ImInviteCodeInfo;
import com.chaoxing.mobile.chat.manager.C8709e2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.TitleBarView;
import com.chaoxing.mobile.forward.C13449m;
import com.chaoxing.mobile.forward.SourceData;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.C25727R;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMMucSharedFile;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p693js.C35189c;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class FaceToFaceCreateGroupNewActivity extends BaseActivity {

    /* renamed from: n */
    public static Executor f32224n = C10881c.m41487g();

    /* renamed from: a */
    public TitleBarView f32225a;

    /* renamed from: b */
    public SwipeRecyclerView f32226b;

    /* renamed from: c */
    public TextView f32227c;

    /* renamed from: d */
    public View f32228d;

    /* renamed from: e */
    public TextView f32229e;

    /* renamed from: f */
    public ImageView f32230f;

    /* renamed from: g */
    public FaceToFacePersonAdapter f32231g;

    /* renamed from: h */
    public C0139f f32232h;

    /* renamed from: i */
    public List<ContactPersonInfo> f32233i = new ArrayList();

    /* renamed from: j */
    public List<String> f32234j = new ArrayList();

    /* renamed from: k */
    public C35189c f32235k;

    /* renamed from: l */
    public ImInviteCodeInfo f32236l;

    /* renamed from: m */
    public C9660g f32237m;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$a */
    public class ViewOnClickListenerC9654a implements View.OnClickListener {
        public ViewOnClickListenerC9654a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FaceToFaceCreateGroupNewActivity faceToFaceCreateGroupNewActivity = FaceToFaceCreateGroupNewActivity.this;
            faceToFaceCreateGroupNewActivity.m37183j5(faceToFaceCreateGroupNewActivity.f32232h.m693e());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$b */
    public class ViewOnClickListenerC9655b implements View.OnClickListener {
        public ViewOnClickListenerC9655b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            FaceToFaceCreateGroupNewActivity.this.m37187l5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$c */
    public class C9656c extends C26058b {
        public C9656c() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || obj == 0) {
                FaceToFaceCreateGroupNewActivity.this.finish();
            } else {
                FaceToFaceCreateGroupNewActivity.this.m37188n5((ImInviteCodeInfo) obj);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$d */
    public class C9657d implements InterfaceC40499d<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32241a;

        public C9657d(final List val$list_uid_not_exist) {
            this.f32241a = val$list_uid_not_exist;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(ArrayList<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupNewActivity.this)) {
                return;
            }
            FaceToFaceCreateGroupNewActivity.this.f32233i.clear();
            if (contactPersonInfos != null) {
                FaceToFaceCreateGroupNewActivity.this.f32233i.addAll(contactPersonInfos);
            }
            if (!this.f32241a.isEmpty()) {
                FaceToFaceCreateGroupNewActivity.this.m37184q5(this.f32241a);
            }
            FaceToFaceCreateGroupNewActivity.this.f32231g.notifyDataSetChanged();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$e */
    public class C9658e implements InterfaceC40498c<ArrayList<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ List f32243a;

        public C9658e(final List val$list_uid_not_exist) {
            this.f32243a = val$list_uid_not_exist;
        }

        /* renamed from: a */
        public ArrayList<ContactPersonInfo> m37190a() {
            ContactPersonInfo contactPersonInfoM139874Q;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayList = new ArrayList<>();
            int i11 = 0;
            for (String str : FaceToFaceCreateGroupNewActivity.this.f32234j) {
                try {
                    contactPersonInfoM139874Q = FaceToFaceCreateGroupNewActivity.this.f32235k.m139874Q(str);
                } catch (Throwable th2) {
                    th2.printStackTrace();
                    contactPersonInfoM139874Q = null;
                }
                if (contactPersonInfoM139874Q != null) {
                    arrayList.add(contactPersonInfoM139874Q);
                } else {
                    arrayList.add(FaceToFaceCreateGroupNewActivity.this.m37182i5(str));
                    this.f32243a.add(str);
                }
                i11++;
                if (i11 == 10) {
                    break;
                }
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ ArrayList<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList<ContactPersonInfo> arrayListM37190a = m37190a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayListM37190a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$f */
    public class C9659f extends C26058b {
        public C9659f() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(FaceToFaceCreateGroupNewActivity.this) || obj == null) {
                return;
            }
            FaceToFaceCreateGroupNewActivity.this.m37186t5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.FaceToFaceCreateGroupNewActivity$g */
    public class C9660g extends AbstractC9987x2 {
        public C9660g() {
        }

        public /* synthetic */ C9660g(FaceToFaceCreateGroupNewActivity faceToFaceCreateGroupNewActivity, ViewOnClickListenerC9654a viewOnClickListenerC9654a) {
            this();
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMemberExited(final String groupId, final String member) {
            if (C26117w.m106852d(groupId, FaceToFaceCreateGroupNewActivity.this.f32232h.m693e())) {
                FaceToFaceCreateGroupNewActivity.this.f32234j.remove(member);
                FaceToFaceCreateGroupNewActivity.this.m37186t5();
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMemberJoined(final String groupId, final String member) {
            if (C26117w.m106852d(groupId, FaceToFaceCreateGroupNewActivity.this.f32232h.m693e())) {
                FaceToFaceCreateGroupNewActivity.this.f32234j.add(member);
                FaceToFaceCreateGroupNewActivity.this.m37186t5();
            }
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAdminAdded(String groupId, String administrator) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAdminRemoved(String groupId, String administrator) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAllMemberMuteStateChanged(String s11, boolean b11) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAnnouncementChanged(String groupId, String announcement) {
        }

        @Override // com.hyphenate.EMGroupChangeListener
        public void onGroupDestroyed(String s11, String s12) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMuteListRemoved(String groupId, final List<String> mutes) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onSharedFileAdded(String groupId, EMMucSharedFile sharedFile) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onSharedFileDeleted(String groupId, String fileId) {
        }

        @Override // com.hyphenate.EMGroupChangeListener
        public void onUserRemoved(String s11, String s12) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onWhiteListAdded(String s11, List<String> list) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onWhiteListRemoved(String s11, List<String> list) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onAutoAcceptInvitationFromGroup(String groupId, String inviter, String inviteMessage) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationAccepted(String groupId, String inviter, String reason) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationDeclined(String groupId, String invitee, String reason) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onMuteListAdded(String groupId, final List<String> mutes, final long muteExpire) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onOwnerChanged(String groupId, String newOwner, String oldOwner) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinAccepted(String groupId, String groupName, String accepter) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onInvitationReceived(String groupId, String groupName, String inviter, String reason) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinDeclined(String groupId, String groupName, String decliner, String reason) {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.AbstractC9987x2, com.hyphenate.EMGroupChangeListener
        public void onRequestToJoinReceived(String groupId, String groupName, String applyer, String reason) {
        }
    }

    private void initView() {
        this.f32225a = (TitleBarView) findViewById(C8207R.id.viewTitleBar);
        this.f32226b = (SwipeRecyclerView) findViewById(C8207R.id.rv_main);
        this.f32227c = (TextView) findViewById(C8207R.id.tvJoinGroup);
        this.f32228d = findViewById(C8207R.id.vLoadding);
        this.f32229e = (TextView) findViewById(C8207R.id.tvInvitationCode);
        this.f32230f = (ImageView) findViewById(C8207R.id.ivInvitationCode);
    }

    /* renamed from: s5 */
    public static void m37185s5(Activity activity, int requestCode) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) FaceToFaceCreateGroupNewActivity.class), requestCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: t5 */
    public void m37186t5() {
        ArrayList arrayList = new ArrayList();
        C40496a.m164887c().m31224b(new C9658e(arrayList), f32224n).mo31205b(new C9657d(arrayList));
    }

    /* renamed from: n5 */
    public final void m37188n5(ImInviteCodeInfo imInviteCodeInfo) {
        this.f32236l = imInviteCodeInfo;
        EMGroup group = EMClient.getInstance().groupManager().getGroup(imInviteCodeInfo.getChatgroupId());
        if (group == null) {
            C6518a.m23606k(this, "创建群聊失败").m23623s();
            finish();
            return;
        }
        this.f32232h = new C0139f(group);
        String code2Url = imInviteCodeInfo.getCode2Url();
        int iM23592a = (int) C6514d.m23592a(this, 120.0f);
        if (!TextUtils.isEmpty(code2Url)) {
            code2Url = ImageUrlBuilder.m98169l(code2Url).m98180k(iM23592a).m98177h(ImageUrlBuilder.ResizeMode.C).m98171b();
        }
        this.f32229e.setText(imInviteCodeInfo.getInviteCode());
        C26119y.m106940p(this, code2Url, this.f32230f);
        this.f32228d.setVisibility(8);
        this.f32225a.f36801f.setVisibility(0);
        this.f32234j.add(this.f32232h.m698j());
        m37186t5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public ContactPersonInfo m37182i5(String uid) {
        if (TextUtils.isEmpty(uid)) {
            return null;
        }
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        contactPersonInfo.setUid(uid);
        return contactPersonInfo;
    }

    private void initData() {
        getIntent().putExtra(C10883e.f36843a, C10883e.f36838V);
        new C8709e2(this, new SelPersonInfo(), new C9656c()).m33073K(null, true, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m37183j5(String chatId) {
        if (C26117w.m106867s(chatId)) {
            return;
        }
        EMMessage eMMessageM38346a = C10041z.m38346a();
        eMMessageM38346a.setFrom(AccountManager.m97946E().m97969F().getUid());
        eMMessageM38346a.setTo(chatId);
        C8717g0.m33237I0(eMMessageM38346a);
        Intent intent = new Intent(this, (Class<?>) ChattingActivity.class);
        intent.putExtra("imGroupName", chatId);
        startActivity(intent);
        setResult(-1, new Intent());
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m37184q5(List<String> uids) {
        C24197p.m98584k(this).m98591p(InterfaceC24198n.f91154i, uids, new C9659f());
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m37187l5() {
        C8768q1 c8768q1M33733O0 = C8768q1.m33733O0(this);
        AttChatGroup attChatGroup = new AttChatGroup();
        attChatGroup.setGroupId(this.f32232h.m693e());
        attChatGroup.setGroupName(c8768q1M33733O0.m33799E0(this.f32232h));
        attChatGroup.setInviteCode(this.f32236l.getInviteCode());
        attChatGroup.setListPic((ArrayList) c8768q1M33733O0.m33813I0(this.f32232h, new ArrayList()));
        SourceData sourceData = new SourceData();
        sourceData.setSourceType(23);
        sourceData.setAttChatGroup(attChatGroup);
        C13449m.m51823M(this, sourceData);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_face_to_face_create_group_new);
        initView();
        this.f32235k = C35189c.m139842N(this);
        this.f32225a.f36796a.setVisibility(0);
        this.f32225a.f36798c.setText(getString(C8207R.string.face_to_face_create_group));
        this.f32225a.f36801f.setCompoundDrawablesWithIntrinsicBounds(C25727R.drawable.group_shared, 0, 0, 0);
        initData();
        this.f32226b.setLayoutManager(new GridLayoutManager(this, 5));
        FaceToFacePersonAdapter faceToFacePersonAdapter = new FaceToFacePersonAdapter(this, this.f32233i);
        this.f32231g = faceToFacePersonAdapter;
        this.f32226b.setAdapter(faceToFacePersonAdapter);
        this.f32227c.setOnClickListener(new ViewOnClickListenerC9654a());
        this.f32225a.f36801f.setOnClickListener(new ViewOnClickListenerC9655b());
        this.f32237m = new C9660g(this, null);
        EMClient.getInstance().groupManager().addGroupChangeListener(this.f32237m);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        EMClient.getInstance().groupManager().removeGroupChangeListener(this.f32237m);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
