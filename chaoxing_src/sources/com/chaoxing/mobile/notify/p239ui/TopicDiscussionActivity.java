package com.chaoxing.mobile.notify.p239ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.C14130c;
import com.chaoxing.mobile.notify.NoticeInfo;
import com.fanzhou.p294to.TMsg;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import okhttp3.MultipartBody;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class TopicDiscussionActivity extends CreateNoticeActivity2 {

    /* renamed from: n2 */
    public static String f71881n2 = "";

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.notify.ui.TopicDiscussionActivity$a */
    public class C19588a implements Observer<C32518b<TMsg<NoticeInfo>>> {
        public C19588a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TMsg<NoticeInfo>> response) {
            NoticeInfo msg;
            if (response.m132376g()) {
                TMsg<NoticeInfo> tMsg = response.f125855c;
                if (tMsg != null) {
                    if (tMsg.getResult() == 1 && (msg = tMsg.getMsg()) != null) {
                        List<Attachment> listM54313i = C14130c.m54313i(TopicDiscussionActivity.this, msg);
                        if (listM54313i != null) {
                            Iterator<Attachment> it = listM54313i.iterator();
                            while (it.hasNext()) {
                                it.next().getAtt_notice().setTag("topicDiscuss");
                            }
                        }
                        Intent intent = new Intent();
                        intent.putParcelableArrayListExtra("attachmentList", new ArrayList<>(listM54313i));
                        TopicDiscussionActivity.this.setResult(-1, intent);
                    }
                    C6518a.m23606k(TopicDiscussionActivity.this, "发布成功").m23623s();
                    TopicDiscussionActivity.this.finish();
                    return;
                }
                return;
            }
            if (response.m132373d()) {
                C6518a.m23606k(TopicDiscussionActivity.this, "发布成功").m23623s();
                TopicDiscussionActivity.this.finish();
            }
        }
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2
    /* renamed from: Y8 */
    public void mo75368Y8(int id2, String sid, String noticeUUID) {
        this.f69930l.setVisibility(8);
        this.f69870B1.m77479n(1, id2 + "", sid, noticeUUID, null, "1").observe(this, new C19588a());
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, com.chaoxing.mobile.app.BaseActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        f71881n2 = getResources().getString(C8207R.string.topiclist_createTopic);
        super.onCreate(savedInstanceState);
        this.f69918f.setText(f71881n2);
        this.f69899W.setVisibility(8);
        if (this.f69888N == C10883e.f36830N) {
            this.f69937o1.setVisibility(8);
            this.f69956y.setVisibility(8);
            this.f69920g.requestFocus();
            this.f69920g.setSelection(0);
        }
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i11, KeyEvent keyEvent) {
        NBSActionInstrumentation.onKeyDownAction(i11);
        return super.onKeyDown(i11, keyEvent);
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, android.app.Activity
    public void onRestart() {
        NBSAppInstrumentation.activityRestartBeginIns(this);
        super.onRestart();
        NBSAppInstrumentation.activityRestartEndIns();
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, com.chaoxing.mobile.app.BaseActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }

    @Override // com.chaoxing.mobile.notify.p239ui.CreateNoticeActivity2
    /* renamed from: r9 */
    public MultipartBody.Builder mo75401r9() {
        MultipartBody.Builder builderMo75401r9 = super.mo75401r9();
        builderMo75401r9.addFormDataPart("msg_show", "0");
        builderMo75401r9.addFormDataPart("push", "0");
        builderMo75401r9.addFormDataPart("tag", "topicDiscuss");
        return builderMo75401r9;
    }
}
