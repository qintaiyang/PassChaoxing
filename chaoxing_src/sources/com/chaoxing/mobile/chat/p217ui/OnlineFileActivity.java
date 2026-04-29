package com.chaoxing.mobile.chat.p217ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.bean.AttOnlineFileBean;
import com.chaoxing.mobile.chat.C8560b;
import com.chaoxing.mobile.chat.manager.C8751n;
import com.chaoxing.mobile.util.C22784o;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.hyphenate.EMCallBack;
import com.hyphenate.chat.EMChatManager;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMCmdMessageBody;
import com.hyphenate.chat.EMConversation;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class OnlineFileActivity extends BaseActivity implements View.OnClickListener, CToolbar.InterfaceC8173c {

    /* renamed from: g */
    public static final String f32759g = "OnlineFileActivity";

    /* renamed from: a */
    public CToolbar f32760a;

    /* renamed from: b */
    public ImageView f32761b;

    /* renamed from: c */
    public TextView f32762c;

    /* renamed from: d */
    public TextView f32763d;

    /* renamed from: e */
    public TextView f32764e;

    /* renamed from: f */
    public AttOnlineFileBean f32765f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.OnlineFileActivity$a */
    public class C9807a implements EMCallBack {
        public C9807a() {
        }

        @Override // com.hyphenate.EMCallBack
        public void onError(int code, String error) {
            C6335d.m22919d().m23008u().mo22909i(OnlineFileActivity.f32759g, code + " = toOfflineCMDMessage..error." + error);
            OnlineFileActivity.this.m37796a5(error);
        }

        @Override // com.hyphenate.EMCallBack
        public void onSuccess() {
            C6335d.m22919d().m23008u().mo22909i(OnlineFileActivity.f32759g, "toOfflineCMDMessage..onSuccess.");
            OnlineFileActivity.this.finish();
        }

        @Override // com.hyphenate.EMCallBack
        public void onProgress(int progress, String status) {
        }
    }

    /* renamed from: W4 */
    private void m37794W4() {
        this.f32760a.setOnActionClickListener(this);
        this.f32760a.getLeftAction().setContentDescription("返回按钮");
        this.f32764e.setOnClickListener(this);
    }

    private void initView() {
        this.f32760a = (CToolbar) findViewById(C8207R.id.toolBar);
        this.f32761b = (ImageView) findViewById(C8207R.id.iv_icon);
        this.f32762c = (TextView) findViewById(C8207R.id.tv_title);
        this.f32763d = (TextView) findViewById(C8207R.id.tv_size);
        this.f32764e = (TextView) findViewById(C8207R.id.tv_to_yunpan);
    }

    /* renamed from: X4 */
    public final void m37795X4() {
        AttOnlineFileBean attOnlineFileBean = this.f32765f;
        if (attOnlineFileBean == null || TextUtils.isEmpty(attOnlineFileBean.getConversationId())) {
            C6335d.m22919d().m23008u().mo22909i(f32759g, "toOfflineCMDMessage..null.");
            return;
        }
        EMChatManager eMChatManagerChatManager = EMClient.getInstance().chatManager();
        if (!TextUtils.isEmpty(this.f32765f.getMessageId())) {
            C8751n.m33614L(this).m33659P(eMChatManagerChatManager.getMessage(this.f32765f.getMessageId()), this.f32765f, "你");
        }
        EMConversation conversation = eMChatManagerChatManager.getConversation(this.f32765f.getConversationId());
        EMMessage eMMessageCreateSendMessage = EMMessage.createSendMessage(EMMessage.Type.CMD);
        eMMessageCreateSendMessage.addBody(new EMCmdMessageBody(C8560b.f28080Q));
        eMMessageCreateSendMessage.setTo(this.f32765f.getConversationId());
        eMMessageCreateSendMessage.setAttribute("action", C8560b.f28081R);
        eMMessageCreateSendMessage.setAttribute("fileId", this.f32765f.getId());
        eMMessageCreateSendMessage.setAttribute(RemoteMessageConst.MSGID, this.f32765f.getMessageId());
        if (conversation == null || !conversation.isGroup()) {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.Chat);
        } else {
            eMMessageCreateSendMessage.setChatType(EMMessage.ChatType.GroupChat);
        }
        eMMessageCreateSendMessage.setMessageStatusCallback(new C9807a());
        EMClient.getInstance().chatManager().sendMessage(eMMessageCreateSendMessage);
    }

    /* renamed from: a5 */
    public final void m37796a5(final String msg) {
        runOnUiThread(new Runnable() { // from class: com.chaoxing.mobile.chat.ui.z3
            @Override // java.lang.Runnable
            public final void run() {
                OnlineFileActivity.m37792T4(this.f33421a, msg);
            }
        });
    }

    /* renamed from: T4 */
    public static /* synthetic */ void m37792T4(OnlineFileActivity onlineFileActivity, String str) {
        onlineFileActivity.getClass();
        C6518a.m23606k(onlineFileActivity, str).m23623s();
    }

    private void initData() {
        Intent intent = getIntent();
        if (intent != null) {
            AttOnlineFileBean attOnlineFileBean = (AttOnlineFileBean) intent.getParcelableExtra("onlineFileInfo");
            this.f32765f = attOnlineFileBean;
            if (attOnlineFileBean != null) {
                String name = attOnlineFileBean.getName();
                long size = this.f32765f.getSize();
                int icon = this.f32765f.getIcon();
                if (!TextUtils.isEmpty(name)) {
                    this.f32762c.setText(name);
                }
                if (size > 0) {
                    this.f32763d.setText(C22784o.m91412l(size));
                }
                if (icon > 0) {
                    this.f32761b.setImageResource(icon);
                }
            }
        }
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
        if (v11.getId() == C8207R.id.tv_to_yunpan) {
            m37795X4();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_online_file);
        initView();
        m37794W4();
        initData();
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
