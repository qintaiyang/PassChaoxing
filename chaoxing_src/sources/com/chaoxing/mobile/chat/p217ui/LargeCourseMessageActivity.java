package com.chaoxing.mobile.chat.p217ui;

import android.os.Bundle;
import android.os.Handler;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ax.C2815a;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.util.C6783l;
import com.chaoxing.fanya.aphone.C6929b;
import com.chaoxing.fanya.aphone.C6934g;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8704d2;
import com.chaoxing.mobile.chat.widget.C10206d0;
import com.chaoxing.mobile.chat.widget.ChatRecordListView;
import com.chaoxing.mobile.fanya.C12274h;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMMessage;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;
import p514df.C32580v;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class LargeCourseMessageActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public TextView f32444a;

    /* renamed from: b */
    public Button f32445b;

    /* renamed from: c */
    public Button f32446c;

    /* renamed from: d */
    public ChatRecordListView f32447d;

    /* renamed from: e */
    public ChatCourseInfo f32448e;

    /* renamed from: f */
    public ContactPersonInfo f32449f;

    /* renamed from: g */
    public C8704d2 f32450g;

    /* renamed from: j */
    public List<EMMessage> f32453j;

    /* renamed from: k */
    public C9921l3 f32454k;

    /* renamed from: h */
    public boolean f32451h = true;

    /* renamed from: i */
    public boolean f32452i = false;

    /* renamed from: l */
    public Handler f32455l = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.LargeCourseMessageActivity$a */
    public class C9722a implements ChatRecordListView.InterfaceC10091a {
        public C9722a() {
        }

        @Override // com.chaoxing.mobile.chat.widget.ChatRecordListView.InterfaceC10091a
        public void onRefresh() {
            LargeCourseMessageActivity.this.m37391f5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.LargeCourseMessageActivity$b */
    public class RunnableC9723b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ ChatFooterFragment val$chatFooterFragment;

        public RunnableC9723b(final ChatFooterFragment val$chatFooterFragment) {
            this.val$chatFooterFragment = val$chatFooterFragment;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            this.val$chatFooterFragment.m34525W9(false);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.LargeCourseMessageActivity$c */
    public class C9724c extends C26058b {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.chat.ui.LargeCourseMessageActivity$c$a */
        public class a extends C2815a<ArrayList<Attachment>> {
            public a() {
            }
        }

        public C9724c() {
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void onPostExecute(Object obj) {
            JSONException e11;
            List list;
            LargeCourseMessageActivity.this.f32447d.m38501j();
            String str = (String) obj;
            if (C26117w.m106867s(str)) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                list = (List) C41243d.m166798a().m107936s(jSONObject.optJSONArray("data").toString(), new a().m2969g());
                try {
                    LargeCourseMessageActivity.this.f32451h = jSONObject.optBoolean(C6929b.f21818d, false);
                } catch (JSONException e12) {
                    e11 = e12;
                    e11.printStackTrace();
                    if (list != null) {
                    }
                }
            } catch (JSONException e13) {
                e11 = e13;
                list = null;
            }
            if (list != null) {
                LargeCourseMessageActivity.this.f32452i = false;
                return;
            }
            boolean zIsEmpty = LargeCourseMessageActivity.this.f32453j.isEmpty();
            LargeCourseMessageActivity.this.m37394h5(list);
            LargeCourseMessageActivity.this.f32454k.m38003d();
            if (zIsEmpty) {
                LargeCourseMessageActivity.this.f32447d.setSelection(list.size() - 1);
            }
            LargeCourseMessageActivity.this.f32452i = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.LargeCourseMessageActivity$d */
    public class C9725d implements C10206d0.c {

        /* renamed from: a */
        public final /* synthetic */ C6934g f32459a;

        public C9725d(final C6934g val$moocManager) {
            this.f32459a = val$moocManager;
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: a */
        public void mo36721a() {
            if (LargeCourseMessageActivity.this.f32448e.isTeacher()) {
                C12274h.m47382b(LargeCourseMessageActivity.this, C41243d.m166798a().m107913D(LargeCourseMessageActivity.this.f32448e));
            } else {
                C12274h.m47381a(LargeCourseMessageActivity.this, C41243d.m166798a().m107913D(LargeCourseMessageActivity.this.f32448e));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: c */
        public void mo36723c() {
            if (LargeCourseMessageActivity.this.f32448e.isTeacher()) {
                this.f32459a.m25674q(LargeCourseMessageActivity.this, "已发放", 2, String.format(C40492a.m164682L2(), LargeCourseMessageActivity.this.f32448e.getCourseid()));
            } else {
                this.f32459a.m25674q(LargeCourseMessageActivity.this, "作业", 2, String.format(C40492a.m164767f2(), LargeCourseMessageActivity.this.f32448e.getCourseid(), LargeCourseMessageActivity.this.f32448e.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: d */
        public void mo36724d() {
            this.f32459a.m25674q(LargeCourseMessageActivity.this, LargeCourseMessageActivity.this.getString(C8207R.string.fanya_course_info), 2, C40492a.m164756d1(LargeCourseMessageActivity.this.f32448e.getCourseid(), LargeCourseMessageActivity.this.f32448e.getClassid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: h */
        public void mo36728h() {
            if (LargeCourseMessageActivity.this.f32448e == null) {
                return;
            }
            Course course = new Course();
            course.f23564id = LargeCourseMessageActivity.this.f32448e.getCourseid();
            course.teacherfactor = LargeCourseMessageActivity.this.f32448e.getTeacherfactor();
            course.name = LargeCourseMessageActivity.this.f32448e.getCoursename();
            course.imageurl = LargeCourseMessageActivity.this.f32448e.getImageUrl();
            course.classscore = LargeCourseMessageActivity.this.f32448e.getClassscore();
            Clazz clazz = new Clazz();
            clazz.f23564id = LargeCourseMessageActivity.this.f32448e.getClassid();
            clazz.bbsid = LargeCourseMessageActivity.this.f32448e.getBbsid();
            clazz.chatid = LargeCourseMessageActivity.this.f32448e.getChatid();
            ArrayList arrayList = new ArrayList();
            arrayList.add(clazz);
            LargeCourseMessageActivity largeCourseMessageActivity = LargeCourseMessageActivity.this;
            LargeCourseMessageActivity.this.startActivity(C14125v.m54290e(largeCourseMessageActivity, null, largeCourseMessageActivity.f32448e.getBbsid(), null, course, 0, 0, arrayList));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: i */
        public void mo36729i() {
            if (LargeCourseMessageActivity.this.f32448e.isTeacher()) {
                this.f32459a.m25674q(LargeCourseMessageActivity.this, "已发放", 2, String.format(C40492a.m164674J2(), LargeCourseMessageActivity.this.f32448e.getCourseid()));
            } else {
                this.f32459a.m25674q(LargeCourseMessageActivity.this, LargeCourseMessageActivity.this.getString(C8207R.string.course_exam), 2, String.format(C40492a.m164762e2(), LargeCourseMessageActivity.this.f32448e.getCourseid(), LargeCourseMessageActivity.this.f32448e.getClassid()));
            }
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: j */
        public void mo36730j() {
            C6934g c6934g = this.f32459a;
            LargeCourseMessageActivity largeCourseMessageActivity = LargeCourseMessageActivity.this;
            c6934g.m25671n(largeCourseMessageActivity, largeCourseMessageActivity.f32448e.getBbsid());
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: b */
        public void mo36722b() {
            this.f32459a.m25674q(LargeCourseMessageActivity.this, "答疑", 2, String.format(C40492a.m164757d2(), LargeCourseMessageActivity.this.f32448e.getCourseid()));
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: e */
        public void mo36725e() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: f */
        public void mo36726f() {
        }

        @Override // com.chaoxing.mobile.chat.widget.C10206d0.c
        /* renamed from: g */
        public void mo36727g() {
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        CourseChatActivity.f31743U2 = null;
        super.onDestroy();
    }

    /* renamed from: c5 */
    private EMMessage m37390c5(String from, Attachment attachment) {
        EMMessage eMMessageCreateReceiveMessage = EMMessage.createReceiveMessage(EMMessage.Type.TXT);
        EMTextMessageBody eMTextMessageBody = new EMTextMessageBody("欢迎使用");
        try {
            eMMessageCreateReceiveMessage.setAttribute("attachment", new JSONObject(C41243d.m166798a().m107913D(attachment)));
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        eMMessageCreateReceiveMessage.addBody(eMTextMessageBody);
        eMMessageCreateReceiveMessage.setFrom(from);
        eMMessageCreateReceiveMessage.setTo("101");
        eMMessageCreateReceiveMessage.setChatType(EMMessage.ChatType.GroupChat);
        AttChatCourse att_chat_course = attachment.getAtt_chat_course();
        if (att_chat_course != null) {
            eMMessageCreateReceiveMessage.setMsgTime(att_chat_course.getMsgTime());
        } else {
            eMMessageCreateReceiveMessage.setMsgTime(System.currentTimeMillis());
        }
        return eMMessageCreateReceiveMessage;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m37391f5() {
        if (!this.f32451h || this.f32452i) {
            this.f32447d.m38501j();
        } else {
            this.f32452i = true;
            this.f32450g.m33032b(this.f32448e.getClassid(), this.f32453j.size(), new C9724c());
        }
    }

    /* renamed from: g5 */
    private void m37392g5(View v11) {
        C10206d0 c10206d0 = new C10206d0();
        c10206d0.m38962d(new C9725d(C6934g.m25647g()));
        PopupWindow popupWindowM38961c = c10206d0.m38961c(this, 3);
        popupWindowM38961c.showAtLocation(v11, 53, (int) C6514d.m23592a(this, 8.0f), (int) C6514d.m23592a(this, 64.0f));
        C6778g.m24682d().m24684b(popupWindowM38961c);
    }

    private void initView() {
        this.f32444a = (TextView) C6783l.m24760j(this, C8207R.id.tvTitle);
        this.f32445b = (Button) C6783l.m24760j(this, C8207R.id.btnLeft);
        this.f32446c = (Button) C6783l.m24760j(this, C8207R.id.btnRight);
        this.f32447d = (ChatRecordListView) C6783l.m24760j(this, C8207R.id.lv_chat_his);
        this.f32445b.setVisibility(0);
        this.f32446c.setVisibility(0);
        this.f32446c.setBackgroundResource(C8207R.drawable.home_menu_left);
        this.f32445b.setOnClickListener(this);
        this.f32446c.setOnClickListener(this);
        ((TextView) findViewById(C8207R.id.tvSilent)).setText(C8207R.string.message_has_silent);
    }

    /* renamed from: e5 */
    public void m37393e5() {
        if (this.f32448e.isTeacher() || C26117w.m106865q(this.f32448e.getChatid())) {
            return;
        }
        ((RelativeLayout) findViewById(C8207R.id.rlMoocFlower)).setVisibility(0);
    }

    /* renamed from: h5 */
    public final void m37394h5(List<Attachment> list) {
        if (list == null) {
            return;
        }
        Iterator<Attachment> it = list.iterator();
        while (it.hasNext()) {
            this.f32453j.add(m37390c5("course_user_id", it.next()));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f32445b) {
            onBackPressed();
        } else if (v11 == this.f32446c) {
            m37392g5(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_chatting);
        initView();
        this.f32453j = new ArrayList();
        this.f32450g = new C8704d2(this);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getIntent().getParcelableExtra("chatCourseInfo");
        CourseChatActivity.f31743U2 = chatCourseInfo;
        this.f32448e = chatCourseInfo;
        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
        this.f32449f = contactPersonInfo;
        contactPersonInfo.setUid("course_user_id");
        this.f32449f.setPic(this.f32448e.getImageUrl());
        this.f32449f.setName(this.f32448e.getCoursename());
        C9921l3 c9921l3 = new C9921l3(this.f32453j);
        this.f32454k = c9921l3;
        c9921l3.m38000a(this.f32449f);
        this.f32447d.m38492a();
        this.f32447d.setAdapter((BaseAdapter) this.f32454k);
        this.f32444a.setText(this.f32448e.getCoursename());
        this.f32447d.setOnRefreshListener(new C9722a());
        ChatFooterFragment chatFooterFragment = new ChatFooterFragment();
        getSupportFragmentManager().beginTransaction().replace(C8207R.id.fl_footer, chatFooterFragment).commitAllowingStateLoss();
        this.f32455l.postDelayed(new RunnableC9723b(chatFooterFragment), 300L);
        findViewById(C8207R.id.vMask).setVisibility(0);
        findViewById(C8207R.id.tv_no_message_tip).setVisibility(8);
        this.f32447d.m38503l();
        m37391f5();
        m37393e5();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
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

    @Subscribe
    public void openLive(C32580v event) {
        if (event.m132485d() == 4) {
            C6518a.m23606k(this, "直播已结束").m23623s();
        }
    }
}
