package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.chat.C8559a;
import com.chaoxing.mobile.chat.InterfaceC8612c;
import com.chaoxing.mobile.chat.bean.AnswerInfoBean;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageForwardInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.manager.C8799w2;
import com.chaoxing.mobile.chat.manager.ChatRecordManager;
import com.chaoxing.mobile.chat.util.C10041z;
import com.chaoxing.mobile.chat.widget.ChatRecordItemView;
import com.chaoxing.mobile.chat.widget.ChatRecordListView;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24199o;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import p951t.C40111a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SelectMessageToAddMemberActivity extends BaseActivity implements View.OnClickListener, CToolbar.InterfaceC8173c {

    /* renamed from: m */
    public static final String f32846m = "SelectMessageToAddMemberActivity";

    /* renamed from: n */
    public static final long f32847n = 60000;

    /* renamed from: a */
    public CToolbar f32848a;

    /* renamed from: b */
    public ChatRecordListView f32849b;

    /* renamed from: c */
    public C9927n f32850c;

    /* renamed from: e */
    public TextView f32852e;

    /* renamed from: f */
    public TextView f32853f;

    /* renamed from: g */
    public TextView f32854g;

    /* renamed from: h */
    public String f32855h;

    /* renamed from: i */
    public ArrayList<String> f32856i;

    /* renamed from: j */
    public ChatRecordManager f32857j;

    /* renamed from: k */
    public C8799w2.g f32858k;

    /* renamed from: d */
    public final List<C8559a> f32851d = new ArrayList();

    /* renamed from: l */
    public InterfaceC8612c f32859l = new C9833c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectMessageToAddMemberActivity$a */
    public class C9831a implements Comparator<EmMessage> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(EmMessage lhs, EmMessage rhs) {
            try {
                long msgTime = lhs.getMsgTime();
                long msgTime2 = rhs.getMsgTime();
                if (msgTime == msgTime2) {
                    return 0;
                }
                return msgTime < msgTime2 ? -1 : 1;
            } catch (Exception e11) {
                C6335d.m22919d().m23008u().mo22908e(SelectMessageToAddMemberActivity.f32846m, "sortMessage e", e11);
                return 0;
            }
        }

        public C9831a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectMessageToAddMemberActivity$b */
    public class C9832b implements C8799w2.g {
        public C9832b() {
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
        /* renamed from: H1 */
        public void mo34254H1(int count) {
            SelectMessageToAddMemberActivity.this.m37872c5(count);
        }

        @Override // com.chaoxing.mobile.chat.manager.C8799w2.g
        /* renamed from: h6 */
        public void mo34255h6(int maxCount) {
            C6518a.m23606k(SelectMessageToAddMemberActivity.this, "最大选择" + C8799w2.f29470e + "条").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.SelectMessageToAddMemberActivity$c */
    public class C9833c implements InterfaceC8612c {
        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: A7 */
        public boolean mo32469A7() {
            return false;
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: I6 */
        public boolean mo32473I6(EMMessage message, boolean original) {
            return false;
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: Q5 */
        public boolean mo32476Q5() {
            return false;
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: T2 */
        public Activity mo32479T2() {
            return null;
        }

        public C9833c() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: G2 */
        public HashMap<String, String> mo32472G2(EMMessage emMessage, String url) {
            return new HashMap<>();
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: e3 */
        public String mo32486e3() {
            return "";
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: o5 */
        public ChatRecordManager mo32492o5() {
            return SelectMessageToAddMemberActivity.this.f32857j;
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: t4 */
        public String mo32494t4(EMMessage emMessage) {
            return "";
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: r4 */
        public EMConversation mo32493r4() {
            return EMClient.getInstance().chatManager().getConversation(SelectMessageToAddMemberActivity.this.f32855h, EMConversation.EMConversationType.GroupChat);
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: B5 */
        public void mo32470B5(String msgId) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: P4 */
        public void mo32475P4(ContactPersonInfo personInfo) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c, com.chaoxing.mobile.chat.p217ui.ChatFooterFragment.InterfaceC8843n
        /* renamed from: R1 */
        public void mo32477R1(String msgId) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: Y4 */
        public void mo32480Y4(Object data) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: Y7 */
        public void mo32481Y7(EMMessage emMessage) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: c3 */
        public void mo32485c3(String msgId) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: j8 */
        public void mo32488j8(String userId) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: n8 */
        public void mo32490n8(String uid) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: o3 */
        public void mo32491o3(List<C8559a> tempListMessage) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: z1 */
        public void mo32498z1(boolean isEmpty) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: M5 */
        public void mo32474M5() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: R4 */
        public void mo32478R4() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: g4 */
        public void mo32487g4() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: n4 */
        public void mo32489n4() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        public void notifyDataSetChanged() {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: a8 */
        public void mo32483a8(String uid, InterfaceC24199o loadPersonListener) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: t7 */
        public void mo32495t7(EMMessage emMessage, AnswerInfoBean.AnswerItemBean bean) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: D2 */
        public void mo32471D2(View anchor, EMMessage emMessage, Attachment attachment) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: Z2 */
        public void mo32482Z2(int type, String messageDragonId, String dragonPreviewUrl) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: b4 */
        public void mo32484b4(Uri uri, EMMessage emMessage, boolean isOriginal) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: u8 */
        public void mo32496u8(EMMessage curMessage, boolean edit, boolean isReplay) {
        }

        @Override // com.chaoxing.mobile.chat.InterfaceC8612c
        /* renamed from: x4 */
        public void mo32497x4(View anchor, EMMessage emMessage, String text) {
        }
    }

    /* renamed from: W4 */
    private void m37866W4() {
        C6784m.m24774j(this.f32853f, this);
        C6784m.m24774j(this.f32852e, this);
        C6784m.m24774j(this.f32854g, this);
        this.f32848a.setOnActionClickListener(this);
        this.f32848a.getLeftAction().setContentDescription("返回按钮");
        this.f32858k = C8799w2.m34224r().m34244v();
        C8799w2.m34224r().m34225A(new C9832b());
    }

    /* renamed from: f5 */
    private void m37867f5() {
        String groupName;
        EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f32855h);
        if (eMGroupM33298n0 == null) {
            this.f32848a.setTitle("未命名");
            return;
        }
        int iM33289k0 = C8717g0.m33289k0(eMGroupM33298n0);
        if (TextUtils.isEmpty(eMGroupM33298n0.getGroupName())) {
            groupName = "群聊(" + iM33289k0 + ")";
        } else {
            groupName = eMGroupM33298n0.getGroupName();
        }
        this.f32848a.setTitle(groupName);
    }

    private void initView() {
        this.f32848a = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f32849b = (ChatRecordListView) findViewById(C8207R.id.lv_chat_his);
        this.f32852e = (TextView) findViewById(C8207R.id.tv_select_all);
        this.f32853f = (TextView) findViewById(C8207R.id.tv_cancel_select);
        this.f32854g = (TextView) findViewById(C8207R.id.tv_finish);
    }

    /* renamed from: U4 */
    public final List<C8559a> m37868U4(List<EMMessage> emMessageList1) {
        if (emMessageList1 == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z11 = false;
        for (int i11 = 0; i11 < emMessageList1.size(); i11++) {
            EMMessage eMMessage = emMessageList1.get(i11);
            arrayList2.add(new EmMessage(eMMessage));
            ArrayList<String> arrayList3 = this.f32856i;
            if (arrayList3 != null && arrayList3.contains(eMMessage.getMsgId())) {
                C8799w2.m34224r().m34226c(EMClient.getInstance().chatManager().getConversation(eMMessage.conversationId(), EMConversation.EMConversationType.GroupChat), eMMessage, ChatRecordManager.m32617s0(eMMessage));
            }
        }
        m37873e5(arrayList2);
        Calendar calendar = Calendar.getInstance();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        long timeInMillis = calendar.getTimeInMillis();
        Iterator it = arrayList2.iterator();
        long j11 = 0;
        long msgTime = 0;
        boolean z12 = false;
        while (it.hasNext()) {
            EmMessage emMessage = (EmMessage) it.next();
            if (!C10041z.m38348c(emMessage.getEMMessage())) {
                C8559a c8559a = new C8559a();
                c8559a.f28056a = emMessage.getEMMessage();
                if (!z12 && emMessage.getMsgTime() > timeInMillis) {
                    c8559a.f28058c = true;
                    c8559a.f28059d = true;
                    z12 = true;
                } else if (msgTime == j11 || msgTime > emMessage.getMsgTime() || emMessage.getMsgTime() - msgTime > 60000) {
                    c8559a.f28058c = true;
                } else {
                    c8559a.f28058c = z11;
                }
                c8559a.f28062g = emMessage.getMsgTime();
                String msgId = emMessage.getMsgId();
                c8559a.f28057b = ChatRecordManager.m32614r0(emMessage);
                int size = arrayList.size() - 1;
                int i12 = 0;
                while (size >= 0) {
                    int i13 = i12 + 1;
                    if (i13 > 5) {
                        break;
                    }
                    if (TextUtils.equals(((C8559a) arrayList.get(size)).f28056a.getMsgId(), msgId)) {
                        break;
                    }
                    size--;
                    i12 = i13;
                }
                if (emMessage.getType() != EMMessage.Type.FILE || emMessage.direct() == EMMessage.Direct.RECEIVE) {
                    arrayList.add(c8559a);
                    msgTime = emMessage.getMsgTime();
                }
                z11 = false;
                j11 = 0;
            }
        }
        return arrayList;
    }

    /* renamed from: a5 */
    public final void m37870a5() {
        ArrayList<String> arrayList = this.f32856i;
        if (arrayList != null) {
            arrayList.clear();
        } else {
            this.f32856i = new ArrayList<>();
        }
        List<MessageForwardInfo> listM34242t = C8799w2.m34224r().m34242t();
        if (listM34242t != null) {
            Iterator<MessageForwardInfo> it = listM34242t.iterator();
            while (it.hasNext()) {
                this.f32856i.add(it.next().getMsgId());
            }
        }
        Intent intent = new Intent();
        intent.putStringArrayListExtra("selectedMessage", this.f32856i);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: c5 */
    public final void m37872c5(int count) {
        this.f32853f.setTextColor(count > 0 ? -16737793 : -5054209);
        if (count <= 0) {
            this.f32852e.setText("选择以下消息");
            return;
        }
        this.f32852e.setText("选择以下消息(已选" + count + "条)");
    }

    /* renamed from: e5 */
    public final void m37873e5(List<EmMessage> emMessageList) {
        C9831a c9831a = new C9831a();
        System.setProperty("java.util.Arrays.useLegacyMergeSort", C40111a.f146200j);
        Collections.sort(emMessageList, c9831a);
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            this.f32855h = intent.getStringExtra("groupId");
            this.f32856i = intent.getStringArrayListExtra("selectedMessage");
        }
        ChatRecordManager chatRecordManager = new ChatRecordManager(this, this.f32851d);
        this.f32857j = chatRecordManager;
        chatRecordManager.m32646K1(true);
        this.f32857j.m32632B1(this.f32859l);
        C9927n c9927n = new C9927n(this, this.f32851d);
        this.f32850c = c9927n;
        c9927n.m38012c(this.f32859l);
        this.f32850c.m38013d(true);
        this.f32849b.setAdapter((BaseAdapter) this.f32850c);
        m37867f5();
        List<EMMessage> listM33728H1 = C8768q1.m33728H1(this.f32855h);
        int size = 0;
        if (listM33728H1 != null && listM33728H1.size() > 50) {
            listM33728H1 = listM33728H1.subList(0, 50);
        }
        C8799w2.m34224r().m34228e();
        C8799w2.f29470e = 50;
        List<C8559a> listM37868U4 = m37868U4(listM33728H1);
        if (listM37868U4 != null) {
            this.f32851d.addAll(listM37868U4);
        }
        ArrayList<String> arrayList = this.f32856i;
        if (arrayList != null) {
            size = arrayList.size();
        }
        m37872c5(size);
    }

    /* renamed from: X4 */
    public final void m37869X4() {
        C8799w2.m34224r().m34228e();
        this.f32850c.notifyDataSetChanged();
        ArrayList<String> arrayList = this.f32856i;
        if (arrayList != null) {
            arrayList.clear();
        }
        m37872c5(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071  */
    /* renamed from: b5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m37871b5() {
        ImageView imageView;
        C8799w2.m34224r().m34228e();
        ArrayList<String> arrayList = this.f32856i;
        if (arrayList != null) {
            arrayList.clear();
        }
        if (this.f32851d.size() == 0) {
            return;
        }
        int firstVisiblePosition = this.f32849b.getFirstVisiblePosition();
        int footerViewsCount = this.f32849b.getFooterViewsCount();
        int lastVisiblePosition = this.f32849b.getLastVisiblePosition();
        int count = this.f32849b.getCount() - footerViewsCount;
        int[] iArr = new int[2];
        this.f32849b.getLocationInWindow(iArr);
        int[] iArr2 = new int[2];
        int i11 = 0;
        for (int i12 = firstVisiblePosition; i12 <= count - 1; i12++) {
            C8559a c8559a = this.f32851d.get(i12);
            View childAt = this.f32849b.getChildAt(i11);
            if (childAt != null) {
                if (childAt.getTop() < 0) {
                    if ((childAt instanceof ChatRecordItemView) && (imageView = ((ChatRecordItemView) childAt).f33677o) != null) {
                        imageView.getLocationInWindow(iArr2);
                        if (iArr2[1] >= iArr[1]) {
                            if (c8559a != null && c8559a.f28056a != null) {
                                C8799w2.m34224r().m34226c(EMClient.getInstance().chatManager().getConversation(c8559a.f28056a.conversationId(), EMConversation.EMConversationType.GroupChat), c8559a.f28056a, c8559a.f28057b);
                            }
                        }
                    }
                }
            } else if (i12 < lastVisiblePosition) {
                C6335d.m22919d().m23008u().mo22909i(f32846m, "childAt j = " + i11 + "  i = " + i12);
            }
            i11++;
        }
        this.f32850c.notifyDataSetChanged();
        C6335d.m22919d().mo22909i(f32846m, "onClickSelectAll = " + count + " = " + firstVisiblePosition + " = " + lastVisiblePosition);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View view) {
        if (view == toolbar.getLeftAction()) {
            onBackPressed();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (CommonUtils.isFastClick(500L)) {
            NBSActionInstrumentation.onClickEventExit();
            return;
        }
        int id2 = v11.getId();
        if (id2 == C8207R.id.tv_cancel_select) {
            m37869X4();
        } else if (id2 == C8207R.id.tv_select_all) {
            m37871b5();
        } else if (id2 == C8207R.id.tv_finish) {
            m37870a5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_select_message_to_add_member_layout);
        initView();
        m37866W4();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        C8799w2.f29470e = 20;
        C8799w2.m34224r().m34228e();
        C8799w2.m34224r().m34225A(this.f32858k);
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
