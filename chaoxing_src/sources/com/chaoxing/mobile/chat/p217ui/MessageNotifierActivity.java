package com.chaoxing.mobile.chat.p217ui;

import af.C0139f;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8698c2;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.fanzhou.util.C26117w;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMMessage;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class MessageNotifierActivity extends Activity {

    /* renamed from: a */
    public static final String f32496a = "MessageNotifierActivity";

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dd  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.hyphenate.chat.EMMessage$ChatType] */
    @Override // android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onCreate(@Nullable Bundle bundle) {
        EMMessage message;
        ?? chatType;
        Exception e11;
        Intent intent;
        C0139f c0139fM33295m0;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(bundle);
        if (!C8717g0.m33281h1()) {
            C6335d.m22919d().m23008u().mo22907e(f32496a, "onCreate error !isLoggedIn");
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        Intent intent2 = null;
        try {
            message = EMClient.getInstance().chatManager().getMessage(getIntent().getStringExtra("emMessageId"));
        } catch (Exception e12) {
            e12.printStackTrace();
            C8717g0.m33312u0(this);
            message = null;
        }
        if (message == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
            return;
        }
        try {
            chatType = message.getChatType();
        } catch (Exception e13) {
            chatType = 0;
            e11 = e13;
        }
        try {
        } catch (Exception e14) {
            e11 = e14;
            e11.printStackTrace();
            intent = chatType;
            intent2 = intent;
            if (intent2 != null) {
            }
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
        if (chatType == EMMessage.ChatType.GroupChat) {
            String to2 = message.getTo();
            if (!C26117w.m106867s(to2) && (c0139fM33295m0 = C8717g0.m33295m0(to2)) != null) {
                if (!C8768q1.m33765o1(c0139fM33295m0) && !C8768q1.m33755k1(c0139fM33295m0)) {
                    Intent intent3 = new Intent(this, (Class<?>) ChattingActivity.class);
                    intent3.putExtra("imGroupName", message.getTo());
                    intent = intent3;
                } else {
                    ChatCourseInfo chatCourseInfoM32999h = C8698c2.m32992l(getApplicationContext()).m32999h(c0139fM33295m0.m693e());
                    if (chatCourseInfoM32999h == null) {
                        chatCourseInfoM32999h = C8768q1.m33733O0(getApplicationContext()).m33913y0(c0139fM33295m0);
                    }
                    Intent intent4 = new Intent(this, (Class<?>) CourseChatActivity.class);
                    if (chatCourseInfoM32999h != null) {
                        intent4.putExtra("chatCourseInfo", chatCourseInfoM32999h);
                    }
                    intent4.putExtra("imGroupName", message.getTo());
                    intent4.putExtra(C10883e.f36843a, C10883e.f36873p);
                    intent = intent4;
                }
            }
            if (intent2 != null) {
                startActivity(intent2);
            }
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        }
        Intent intent5 = new Intent(this, (Class<?>) ChattingActivity.class);
        intent5.putExtra("imUsername", message.getUserName());
        intent = intent5;
        intent2 = intent;
        if (intent2 != null) {
        }
        finish();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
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

    @Override // android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
