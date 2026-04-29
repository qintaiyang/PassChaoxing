package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.LoadMoreFooter;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.bean.EmMessage;
import com.chaoxing.mobile.chat.bean.MessageSearchResult;
import com.chaoxing.mobile.chat.bean.MsgRecordDetail;
import com.chaoxing.mobile.chat.p217ui.MsgRecordSearchResultAdapter;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.InterfaceC10884f;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.InterfaceC24198n;
import com.chaoxing.study.contacts.manager.C24197p;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26119y;
import com.hyphenate.chat.EMTextMessageBody;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p693js.C35189c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MsgRecordSearchResultActivity extends BaseActivity implements InterfaceC10884f, MsgRecordSearchResultAdapter.InterfaceC9738a {

    /* renamed from: j */
    public static Executor f32510j = C10881c.m41487g();

    /* renamed from: a */
    public SwipeRecyclerView f32511a;

    /* renamed from: b */
    public LoadMoreFooter f32512b;

    /* renamed from: c */
    public View f32513c;

    /* renamed from: d */
    public String f32514d;

    /* renamed from: e */
    public MessageSearchResult f32515e;

    /* renamed from: f */
    public MsgRecordSearchResultAdapter f32516f;

    /* renamed from: g */
    public List<MsgRecordDetail> f32517g;

    /* renamed from: h */
    public List<String> f32518h;

    /* renamed from: i */
    public Handler f32519i = new Handler();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultActivity$a */
    public class C9733a implements CToolbar.InterfaceC8173c {
        public C9733a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == cToolbar.getLeftAction()) {
                MsgRecordSearchResultActivity.this.finish();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultActivity$b */
    public class C9734b extends RecyclerView.OnScrollListener {
        public C9734b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int dx2, int dy2) {
            super.onScrolled(recyclerView, dx2, dy2);
            MsgRecordSearchResultActivity.this.m37437j5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultActivity$c */
    public class RunnableC9735c implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9735c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            MsgRecordSearchResultActivity.this.m37439g5();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultActivity$d */
    public class RunnableC9736d implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9736d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (C26119y.m106919e0(MsgRecordSearchResultActivity.this)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            if (!C33960f.m137131g(MsgRecordSearchResultActivity.this.f32518h)) {
                MsgRecordSearchResultActivity msgRecordSearchResultActivity = MsgRecordSearchResultActivity.this;
                msgRecordSearchResultActivity.m37436i5(msgRecordSearchResultActivity.f32518h);
            }
            MsgRecordSearchResultActivity msgRecordSearchResultActivity2 = MsgRecordSearchResultActivity.this;
            msgRecordSearchResultActivity2.f32516f = new MsgRecordSearchResultAdapter(msgRecordSearchResultActivity2, msgRecordSearchResultActivity2.f32517g);
            MsgRecordSearchResultActivity.this.f32516f.m37445q(MsgRecordSearchResultActivity.this);
            MsgRecordSearchResultActivity.this.f32511a.setAdapter(MsgRecordSearchResultActivity.this.f32516f);
            MsgRecordSearchResultActivity.this.f32511a.m131417o(false, false);
            MsgRecordSearchResultActivity.this.f32513c.setVisibility(8);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.MsgRecordSearchResultActivity$e */
    public class C9737e extends C26058b {
        public C9737e() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (obj == null || C26119y.m106919e0(MsgRecordSearchResultActivity.this)) {
                return;
            }
            MsgRecordSearchResultActivity.this.m37441n5();
        }
    }

    /* renamed from: h5 */
    private void m37435h5() {
        f32510j.execute(new RunnableC9735c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i5 */
    public void m37436i5(List<String> listUid) {
        if (listUid == null || listUid.isEmpty()) {
            return;
        }
        C24197p.m98584k(this).m98591p(InterfaceC24198n.f91158m, listUid, new C9737e());
    }

    private void initView() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.cToolBar);
        cToolbar.setOnActionClickListener(new C9733a());
        this.f32513c = findViewById(C8207R.id.viewLoading);
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.recyclerView);
        this.f32511a = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        LoadMoreFooter loadMoreFooter = new LoadMoreFooter(this);
        this.f32512b = loadMoreFooter;
        loadMoreFooter.m31681c();
        this.f32511a.m131409b(this.f32512b);
        this.f32511a.setLoadMoreView(this.f32512b);
        this.f32511a.addOnScrollListener(new C9734b());
        cToolbar.setTitle(getString(C8207R.string.message_title_related_to, this.f32515e.getTitle()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public void m37437j5() {
        if (this.f32512b.m31680b()) {
            return;
        }
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) this.f32511a.getLayoutManager();
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        if (this.f32511a.getAdapter().getItemCount() - 1 <= iFindLastVisibleItemPosition - linearLayoutManager.findFirstVisibleItemPosition() || iFindLastVisibleItemPosition == -1) {
            this.f32512b.m31681c();
        } else {
            this.f32512b.m31683e();
        }
    }

    @Override // com.chaoxing.mobile.common.InterfaceC10884f
    /* renamed from: D5 */
    public String mo31697D5() {
        String str = this.f32514d;
        return str == null ? "" : str;
    }

    /* renamed from: g5 */
    public final void m37439g5() {
        if (this.f32515e == null) {
            return;
        }
        this.f32517g = new ArrayList();
        this.f32518h = new ArrayList();
        for (EmMessage emMessage : this.f32515e.getListMsg()) {
            if (emMessage.getEMMessage() != null) {
                MsgRecordDetail msgRecordDetail = new MsgRecordDetail();
                msgRecordDetail.setId(emMessage.getMsgId());
                msgRecordDetail.setContent(((EMTextMessageBody) emMessage.getEMMessage().getBody()).getMessage());
                msgRecordDetail.setLastMsgTime(emMessage.getMsgTime());
                String from = emMessage.getFrom();
                msgRecordDetail.setFrom(from);
                ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this).m139874Q(from);
                if (contactPersonInfoM139874Q == null) {
                    this.f32518h.add(from);
                    msgRecordDetail.setName("");
                    msgRecordDetail.setPic("");
                } else {
                    msgRecordDetail.setName(contactPersonInfoM139874Q.getShowName());
                    msgRecordDetail.setPic(contactPersonInfoM139874Q.getPic());
                }
                this.f32517g.add(msgRecordDetail);
            }
        }
        Collections.sort(this.f32517g);
        this.f32519i.post(new RunnableC9736d());
    }

    /* renamed from: l5 */
    public final void m37440l5(MsgRecordDetail msgRecordDetail) {
        Intent intent;
        int conversationType = this.f32515e.getConversationType();
        ChatCourseInfo chatCourseInfo = this.f32515e.getChatCourseInfo();
        if (chatCourseInfo != null) {
            intent = new Intent(this, (Class<?>) CourseChatForSearchActivity.class);
            intent.putExtra("chatCourseInfo", chatCourseInfo);
        } else {
            intent = new Intent(this, (Class<?>) ChattingForSearchActivity.class);
        }
        if (conversationType == 1 || conversationType == 2) {
            intent.putExtra("imGroupName", this.f32515e.getId());
        } else {
            intent.putExtra("imUsername", this.f32515e.getId());
        }
        intent.putExtra("firstMsgTime", msgRecordDetail.getLastMsgTime());
        intent.putExtra("kw", this.f32514d);
        intent.putExtra(C10883e.f36843a, C10883e.f36829M);
        startActivity(intent);
    }

    /* renamed from: n5 */
    public void m37441n5() {
        for (MsgRecordDetail msgRecordDetail : this.f32517g) {
            Iterator<String> it = this.f32518h.iterator();
            while (true) {
                if (it.hasNext()) {
                    String next = it.next();
                    if (TextUtils.equals(msgRecordDetail.getFrom(), next)) {
                        ContactPersonInfo contactPersonInfoM139874Q = C35189c.m139842N(this).m139874Q(next);
                        if (contactPersonInfoM139874Q != null) {
                            msgRecordDetail.setName(contactPersonInfoM139874Q.getShowName());
                            msgRecordDetail.setPic(contactPersonInfoM139874Q.getPic());
                        }
                    }
                }
            }
        }
        this.f32516f.notifyDataSetChanged();
    }

    @Override // com.chaoxing.mobile.chat.p217ui.MsgRecordSearchResultAdapter.InterfaceC9738a
    /* renamed from: a4 */
    public void mo37438a4(MsgRecordDetail msgRecordDetail) {
        m37440l5(msgRecordDetail);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_msg_record_search_result);
        this.f32514d = getIntent().getStringExtra("kw");
        this.f32515e = (MessageSearchResult) getIntent().getParcelableExtra("messageSearchResult");
        initView();
        m37435h5();
        NBSAppInstrumentation.activityCreateEndIns();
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
