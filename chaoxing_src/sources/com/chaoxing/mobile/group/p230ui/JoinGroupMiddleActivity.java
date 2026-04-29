package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.aphone.C6932e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttGroupInfo;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import ie.C33960f;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class JoinGroupMiddleActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: s */
    public static final int f53120s = 65329;

    /* renamed from: t */
    public static final int f53121t = 65330;

    /* renamed from: a */
    public TextView f53122a;

    /* renamed from: b */
    public Button f53123b;

    /* renamed from: c */
    public RoundedImageView f53124c;

    /* renamed from: d */
    public TextView f53125d;

    /* renamed from: e */
    public TextView f53126e;

    /* renamed from: f */
    public TextView f53127f;

    /* renamed from: g */
    public Button f53128g;

    /* renamed from: h */
    public View f53129h;

    /* renamed from: i */
    public View f53130i;

    /* renamed from: j */
    public TextView f53131j;

    /* renamed from: k */
    public Activity f53132k;

    /* renamed from: l */
    public LoaderManager f53133l;

    /* renamed from: m */
    public AttGroupInfo f53134m;

    /* renamed from: n */
    public Group f53135n;

    /* renamed from: o */
    public String f53136o;

    /* renamed from: p */
    public String f53137p;

    /* renamed from: q */
    public int f53138q;

    /* renamed from: r */
    public DataLoader.OnCompleteListener f53139r = new C15217a();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$a */
    public class C15217a implements DataLoader.OnCompleteListener {
        public C15217a() {
        }

        @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
        public void onCompleteInBackground(Context applicationContext, int loaderId, Result result) {
            switch (loaderId) {
                case 65329:
                    DataParser.parseObject(JoinGroupMiddleActivity.this.f53132k, result, Group.class);
                    break;
                case 65330:
                    DataParser.parseResultStatus(JoinGroupMiddleActivity.this.f53132k, result);
                    break;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$b */
    public class C15218b implements Observer<Course> {

        /* renamed from: a */
        public final /* synthetic */ boolean f53141a;

        public C15218b(final boolean val$isClose) {
            this.f53141a = val$isClose;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Course course) {
            if (course != null) {
                JoinGroupMiddleActivity joinGroupMiddleActivity = JoinGroupMiddleActivity.this;
                JoinGroupMiddleActivity.this.startActivity(C14125v.m54290e(joinGroupMiddleActivity, null, course.bbsid, null, course, joinGroupMiddleActivity.f53138q, JoinGroupMiddleActivity.this.m58768i5(course), course.clazzList));
                if (this.f53141a) {
                    JoinGroupMiddleActivity.this.finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$c */
    public class C15219c implements Observer<Clazz> {

        /* renamed from: a */
        public final /* synthetic */ boolean f53143a;

        public C15219c(final boolean val$isClose) {
            this.f53143a = val$isClose;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable Clazz clazz) {
            if (clazz != null) {
                Course course = clazz.course;
                if (course.clazzList.isEmpty()) {
                    Clazz clazz2 = new Clazz();
                    clazz2.name = clazz.name;
                    clazz2.f23564id = clazz.f23564id;
                    clazz2.chatid = clazz.chatid;
                    clazz2.bbsid = clazz.bbsid;
                    course.clazzList.add(clazz);
                }
                JoinGroupMiddleActivity joinGroupMiddleActivity = JoinGroupMiddleActivity.this;
                Intent intentM54290e = C14125v.m54290e(joinGroupMiddleActivity, null, clazz.bbsid, null, course, joinGroupMiddleActivity.f53138q, 0, course.clazzList);
                ChatCourseInfo chatCourseInfoM33903s0 = C8768q1.m33733O0(JoinGroupMiddleActivity.this).m33903s0(clazz, false);
                if (chatCourseInfoM33903s0 != null) {
                    intentM54290e.putExtra(C10883e.f36845b, C10883e.f36854f0);
                    intentM54290e.putExtra("clazzData", chatCourseInfoM33903s0);
                }
                JoinGroupMiddleActivity.this.startActivity(intentM54290e);
                if (this.f53143a) {
                    JoinGroupMiddleActivity.this.finish();
                }
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$d */
    public class C15220d implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            JoinGroupMiddleActivity.this.m58767h5();
        }

        public C15220d() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(JoinGroupMiddleActivity.this.f53132k, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$e */
    public class RunnableC15221e implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC15221e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JoinGroupMiddleActivity.this.finish();
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.JoinGroupMiddleActivity$f */
    public class C15222f implements LoaderManager.LoaderCallbacks<Result> {
        public C15222f() {
        }

        public /* synthetic */ C15222f(JoinGroupMiddleActivity joinGroupMiddleActivity, C15217a c15217a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            JoinGroupMiddleActivity.this.f53133l.destroyLoader(loader.getId());
            JoinGroupMiddleActivity.this.f53129h.setVisibility(8);
            switch (loader.getId()) {
                case 65329:
                    JoinGroupMiddleActivity.this.m58773t5(data);
                    break;
                case 65330:
                    JoinGroupMiddleActivity.this.m58766g5(data);
                    break;
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(JoinGroupMiddleActivity.this.f53132k, args);
            dataLoader.setOnCompleteListener(JoinGroupMiddleActivity.this.f53139r);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f53122a = textView;
        textView.setText(C8207R.string.addGroup_title_middle);
        this.f53123b = (Button) findViewById(C8207R.id.btnLeft);
        this.f53124c = (RoundedImageView) findViewById(C8207R.id.ivLogo);
        this.f53125d = (TextView) findViewById(C8207R.id.tvName);
        this.f53126e = (TextView) findViewById(C8207R.id.tvCreater);
        this.f53127f = (TextView) findViewById(C8207R.id.tvIntroduction);
        this.f53128g = (Button) findViewById(C8207R.id.btnAdd);
        this.f53129h = findViewById(C8207R.id.pbWait);
        View viewFindViewById = findViewById(C8207R.id.llContent);
        this.f53130i = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f53131j = (TextView) findViewById(C8207R.id.tvLook);
        this.f53128g.setOnClickListener(this);
        this.f53123b.setOnClickListener(this);
    }

    /* renamed from: s5 */
    private void m58764s5() {
        this.f53133l.destroyLoader(65329);
        String strM86630C4 = C21883s.m86630C4(this.f53134m.getGroupId(), this.f53134m.getBbsId(), AccountManager.m97946E().m97969F().getPuid(), 256);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86630C4);
        this.f53129h.setVisibility(0);
        this.f53129h.setBackgroundColor(-1);
        this.f53133l.initLoader(65329, bundle, new C15222f(this, null));
    }

    /* renamed from: x5 */
    private void m58765x5(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C15220d());
        joinGroupWithDialogHelperM52169t9.show(getSupportFragmentManager(), "tag");
    }

    /* renamed from: g5 */
    public final void m58766g5(Result result) {
        this.f53128g.setEnabled(true);
        if (result.getStatus() == 1) {
            this.f53135n.setJoinState(1);
            m58769j5(this.f53135n, true);
        } else {
            C6518a.m23606k(this.f53132k, result.getMessage()).m23623s();
        }
    }

    /* renamed from: h5 */
    public final void m58767h5() {
        new Handler().postDelayed(new RunnableC15221e(), 3000L);
    }

    /* renamed from: i5 */
    public final int m58768i5(Course course) {
        for (int size = course.clazzList.size() - 1; size >= 0; size--) {
            if (Objects.equals(this.f53137p, course.clazzList.get(size).getId())) {
                return size;
            }
        }
        return 0;
    }

    /* renamed from: j5 */
    public final void m58769j5(Group group, boolean isClose) {
        if (C33960f.m137137m(this.f53136o) || C33960f.m137137m(this.f53137p)) {
            m58776w5(isClose);
            return;
        }
        C14125v.m54295j(this.f53132k, group);
        if (isClose) {
            this.f53132k.finish();
        }
    }

    /* renamed from: n5 */
    public final void m58771n5() {
        if (this.f53135n.getIsCheck() == 1) {
            m58765x5(this.f53135n);
            return;
        }
        this.f53133l.destroyLoader(65330);
        Group group = this.f53135n;
        String strM86896U9 = C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), this.f53135n.getId(), (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f53135n.getBbsid());
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", strM86896U9);
        this.f53129h.setVisibility(0);
        this.f53129h.setBackgroundColor(0);
        this.f53128g.setEnabled(false);
        this.f53133l.initLoader(65330, bundle, new C15222f(this, null));
    }

    /* renamed from: u5 */
    public final void m58774u5(boolean isClose) {
        C6932e.m25624f(this, this.f53137p, this, new C15219c(isClose));
    }

    /* renamed from: v5 */
    public final void m58775v5(boolean isClose) {
        C6932e.m25629k(this, this.f53136o, this, new C15218b(isClose));
    }

    /* renamed from: w5 */
    public final void m58776w5(boolean isClose) {
        if (this.f53138q == 4) {
            m58774u5(isClose);
        } else {
            m58775v5(isClose);
        }
    }

    /* renamed from: y5 */
    public final void m58777y5(boolean addState) {
        if (addState) {
            this.f53128g.setText(getString(C8207R.string.re_apply));
        } else {
            this.f53128g.setText(getString(C8207R.string.joinGroup_middle));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m58770l5(Group group) {
        if (group.getLogo_img() != null) {
            m58772q5(group.getLogo_img().getLitimg());
        }
        this.f53125d.setText(group.getName());
        this.f53126e.setText(group.getCreateRealName());
        if (C26117w.m106865q(group.getIntroduce())) {
            this.f53127f.setVisibility(8);
        } else {
            this.f53127f.setText(group.getIntroduce());
        }
        this.f53130i.setVisibility(0);
        if (group.getIsShow() == 1 && group.getIsCheck() == 0) {
            this.f53131j.setVisibility(0);
            findViewById(C8207R.id.rlInfo).setOnClickListener(this);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f53123b) {
            this.f53132k.finish();
        } else if (v11 == this.f53128g) {
            m58771n5();
        } else if (v11.getId() == C8207R.id.rlInfo) {
            m58769j5(this.f53135n, true);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.layout_middle_joingroup);
        this.f53132k = this;
        this.f53133l = getSupportLoaderManager();
        Bundle extras = getIntent().getExtras();
        this.f53134m = (AttGroupInfo) extras.getParcelable("attGroupInfo");
        this.f53136o = extras.getString("courseId");
        this.f53137p = extras.getString("classId");
        this.f53138q = extras.getInt("role", 4);
        if (this.f53134m == null) {
            finish();
            NBSAppInstrumentation.activityCreateEndIns();
        } else {
            initView();
            m58764s5();
            NBSAppInstrumentation.activityCreateEndIns();
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f53132k = null;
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

    /* renamed from: q5 */
    public final void m58772q5(String avatarUrl) {
        C26119y.m106942q(this.f53124c.getContext(), ImageUrlBuilder.m98169l(avatarUrl).m98180k(120).m98171b(), this.f53124c, C25727R.drawable.ic_group_head_item);
    }

    /* renamed from: t5 */
    public final void m58773t5(Result result) {
        String message;
        if (result.getStatus() == 1) {
            Group group = (Group) result.getData();
            this.f53135n = group;
            int check = group.getCheck();
            if (check != 0 && check != -1) {
                m58777y5(false);
            } else {
                m58777y5(true);
            }
            if (group.getStatus_join() == 0) {
                m58770l5(group);
                return;
            } else {
                if (group.getStatus_join() == 1) {
                    m58769j5(group, true);
                    return;
                }
                return;
            }
        }
        if (!TextUtils.isEmpty(result.getMessage())) {
            message = result.getMessage();
        } else {
            message = "";
        }
        C6518a.m23606k(this.f53132k, message).m23623s();
        this.f53132k.finish();
    }
}
