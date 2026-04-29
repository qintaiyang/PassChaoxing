package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.Topic;
import com.chaoxing.pickerview.TimePickerView;
import com.chaoxing.pickerview.view.C23499c;
import com.fanzhou.util.C26117w;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CourseDiscussTopicReplySettingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: a */
    public Topic f50782a;

    /* renamed from: b */
    public Group f50783b;

    /* renamed from: c */
    public Button f50784c;

    /* renamed from: d */
    public Button f50785d;

    /* renamed from: e */
    public TextView f50786e;

    /* renamed from: f */
    public EditText f50787f;

    /* renamed from: g */
    public EditText f50788g;

    /* renamed from: h */
    public EditText f50789h;

    /* renamed from: i */
    public SwitchButton f50790i;

    /* renamed from: j */
    public SwitchButton f50791j;

    /* renamed from: k */
    public SwitchButton f50792k;

    /* renamed from: l */
    public SwitchButton f50793l;

    /* renamed from: m */
    public CheckBox f50794m;

    /* renamed from: n */
    public RelativeLayout f50795n;

    /* renamed from: o */
    public RelativeLayout f50796o;

    /* renamed from: p */
    public TextView f50797p;

    /* renamed from: s */
    public long f50800s;

    /* renamed from: t */
    public int f50801t;

    /* renamed from: u */
    public int f50802u;

    /* renamed from: v */
    public int f50803v;

    /* renamed from: w */
    public int f50804w;

    /* renamed from: x */
    public int f50805x;

    /* renamed from: y */
    public int f50806y;

    /* renamed from: z */
    public int f50807z;

    /* renamed from: q */
    public SimpleDateFormat f50798q = new SimpleDateFormat("yyyy-MM-dd HH:mm");

    /* renamed from: r */
    public TimePickerView f50799r = null;

    /* renamed from: A */
    public boolean f50781A = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$a */
    public class C14656a implements CompoundButton.OnCheckedChangeListener {
        public C14656a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CourseDiscussTopicReplySettingActivity.this.f50796o.setVisibility(0);
                CourseDiscussTopicReplySettingActivity.this.f50800s = 1L;
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50796o.setVisibility(8);
                CourseDiscussTopicReplySettingActivity.this.f50800s = -1L;
            }
            CourseDiscussTopicReplySettingActivity.this.f50797p.setText("");
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$b */
    public class C14657b implements C23499c.e {
        public C14657b() {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: a */
        public void mo56616a(int month) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: b */
        public void mo56617b(int year) {
        }

        @Override // com.chaoxing.pickerview.view.C23499c.e
        /* renamed from: c */
        public void mo56618c(int day) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$c */
    public class C14658c implements TimePickerView.InterfaceC23491b {
        public C14658c() {
        }

        @Override // com.chaoxing.pickerview.TimePickerView.InterfaceC23491b
        /* renamed from: M */
        public void mo56619M(Date date, View v11) {
            if (date.getTime() < System.currentTimeMillis()) {
                CourseDiscussTopicReplySettingActivity courseDiscussTopicReplySettingActivity = CourseDiscussTopicReplySettingActivity.this;
                C6518a.m23606k(courseDiscussTopicReplySettingActivity, courseDiscussTopicReplySettingActivity.getString(C8207R.string.pcenter_groupsetting_browseModeEndTime)).m23623s();
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50797p.setText(CourseDiscussTopicReplySettingActivity.this.f50798q.format(date));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$d */
    public class C14659d implements TextView.OnEditorActionListener {
        public C14659d() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (C33147g.m134600a()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$e */
    public class C14660e implements CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CourseDiscussTopicReplySettingActivity.this.f50806y = 1;
                CourseDiscussTopicReplySettingActivity.this.f50795n.setVisibility(0);
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50806y = 0;
                CourseDiscussTopicReplySettingActivity.this.f50795n.setVisibility(8);
            }
        }

        public C14660e() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$f */
    public class C14661f implements TextView.OnEditorActionListener {
        public C14661f() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (C33147g.m134600a()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$g */
    public class C14662g implements CompoundButton.OnCheckedChangeListener {
        public C14662g() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                CourseDiscussTopicReplySettingActivity.this.f50807z = 1;
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50807z = 0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$h */
    public class C14663h implements TextView.OnEditorActionListener {
        public C14663h() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (C33147g.m134600a()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$i */
    public class C14664i implements CompoundButton.OnCheckedChangeListener {
        public C14664i() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            System.currentTimeMillis();
            if (isChecked) {
                CourseDiscussTopicReplySettingActivity.this.f50805x = 1;
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50805x = 0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$j */
    public class C14665j implements TextView.OnEditorActionListener {
        public C14665j() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (C33147g.m134600a()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$k */
    public class C14666k implements CompoundButton.OnCheckedChangeListener {
        public C14666k() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            System.currentTimeMillis();
            if (isChecked) {
                CourseDiscussTopicReplySettingActivity.this.f50804w = 1;
            } else {
                CourseDiscussTopicReplySettingActivity.this.f50804w = 0;
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CourseDiscussTopicReplySettingActivity$l */
    public class C14667l implements TextView.OnEditorActionListener {
        public C14667l() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (C33147g.m134600a()) {
                return true;
            }
            return false;
        }
    }

    /* renamed from: g5 */
    public static void m56607g5(Activity activity) {
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        View viewPeekDecorView = activity.getWindow().peekDecorView();
        if (viewPeekDecorView != null) {
            inputMethodManager.hideSoftInputFromWindow(viewPeekDecorView.getWindowToken(), 0);
        }
    }

    private void initView() {
        this.f50784c = (Button) findViewById(C8207R.id.btnLeft);
        Button button = (Button) findViewById(C8207R.id.btnRight);
        this.f50785d = button;
        button.setText("完成");
        this.f50785d.setTextColor(getResources().getColor(C8207R.color.user_change_btn));
        this.f50785d.setVisibility(0);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f50786e = textView;
        textView.setText("设置");
        this.f50784c.setOnClickListener(this);
        this.f50785d.setOnClickListener(this);
        this.f50787f = (EditText) findViewById(C8207R.id.et_num);
        this.f50788g = (EditText) findViewById(C8207R.id.et_time);
        this.f50789h = (EditText) findViewById(C8207R.id.et_num_max);
        this.f50790i = (SwitchButton) findViewById(C8207R.id.cbValidateSwitch);
        this.f50791j = (SwitchButton) findViewById(C8207R.id.cbCheckTopic);
        this.f50792k = (SwitchButton) findViewById(C8207R.id.cbAllowViewreply);
        this.f50793l = (SwitchButton) findViewById(C8207R.id.cbAllowAnonymousReply);
        this.f50794m = (CheckBox) findViewById(C8207R.id.cbTakeIntoAccount);
        this.f50795n = (RelativeLayout) findViewById(C8207R.id.llTakeIntoAccount);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(C8207R.id.rlCheckTopic_browseModeTime);
        this.f50796o = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.f50797p = (TextView) findViewById(C8207R.id.tv_text_browseMode_time);
        if (this.f50781A) {
            return;
        }
        this.f50793l.setEnabled(false);
        this.f50794m.setEnabled(false);
        Topic topic = this.f50782a;
        if (topic == null || topic.getUuid() == null || !this.f50782a.getUuid().endsWith("_topicDiscuss")) {
            return;
        }
        findViewById(C8207R.id.rlValidate).setVisibility(8);
        findViewById(C8207R.id.rlCheckTopic).setVisibility(8);
        this.f50796o.setVisibility(8);
    }

    /* renamed from: h5 */
    public final void m56609h5() {
        if (this.f50806y == 1) {
            this.f50793l.setChecked(true);
            this.f50795n.setVisibility(0);
        } else {
            this.f50793l.setChecked(false);
            this.f50795n.setVisibility(8);
        }
        this.f50793l.setOnEditorActionListener(new C14659d());
        this.f50793l.setOnCheckedChangeListener(new C14660e());
    }

    /* renamed from: i5 */
    public final void m56610i5() {
        if (this.f50805x == 1) {
            this.f50792k.setChecked(true);
        } else {
            this.f50792k.setChecked(false);
        }
        this.f50792k.setOnEditorActionListener(new C14663h());
        this.f50792k.setOnCheckedChangeListener(new C14664i());
    }

    /* renamed from: j5 */
    public final void m56611j5() {
        this.f50791j.setOnCheckedChangeListener(null);
        Topic topic = this.f50782a;
        if (topic != null) {
            if (topic.getQuoteInfo() != null && this.f50782a.getQuoteInfo().getDeadline() > 0) {
                this.f50791j.setChecked(true);
                if (this.f50791j.isChecked()) {
                    this.f50796o.setVisibility(0);
                } else {
                    this.f50796o.setVisibility(8);
                }
                if (this.f50782a.getQuoteInfo().getDeadline() != 1) {
                    this.f50797p.setText(this.f50798q.format(Long.valueOf(this.f50782a.getQuoteInfo().getDeadline())));
                }
            }
        } else if (this.f50800s > 0) {
            this.f50791j.setChecked(true);
            if (this.f50791j.isChecked()) {
                this.f50796o.setVisibility(0);
            } else {
                this.f50796o.setVisibility(8);
            }
            long j11 = this.f50800s;
            if (j11 != 1) {
                this.f50797p.setText(this.f50798q.format(Long.valueOf(j11)));
            }
        }
        this.f50791j.setOnEditorActionListener(new C14667l());
        this.f50791j.setOnCheckedChangeListener(new C14656a());
        Topic topic2 = this.f50782a;
        if (topic2 == null || topic2.getUuid() == null || !this.f50782a.getUuid().endsWith("_topicDiscuss")) {
            return;
        }
        this.f50796o.setVisibility(8);
    }

    /* renamed from: l5 */
    public final void m56612l5() {
        if (this.f50807z == 1) {
            this.f50794m.setChecked(true);
        } else {
            this.f50794m.setChecked(false);
        }
        this.f50794m.setOnEditorActionListener(new C14661f());
        this.f50794m.setOnCheckedChangeListener(new C14662g());
    }

    /* renamed from: n5 */
    public final void m56613n5() {
        this.f50790i.setOnCheckedChangeListener(null);
        Topic topic = this.f50782a;
        if (topic != null) {
            if (topic.getQuoteInfo() == null || this.f50782a.getQuoteInfo().getSendNoticeToStu() != 1) {
                this.f50804w = 0;
            } else {
                this.f50790i.setChecked(true);
                this.f50804w = 1;
            }
        } else if (this.f50804w == 1) {
            this.f50790i.setChecked(true);
        } else {
            this.f50790i.setChecked(false);
        }
        this.f50790i.setOnEditorActionListener(new C14665j());
        this.f50790i.setOnCheckedChangeListener(new C14666k());
    }

    /* renamed from: q5 */
    public final void m56614q5() {
        Topic topic = this.f50782a;
        if (topic == null) {
            if (this.f50801t > 0) {
                this.f50787f.setText(this.f50801t + "");
            }
            if (this.f50802u > 0) {
                this.f50789h.setText(this.f50802u + "");
            }
            if (this.f50803v > 0) {
                this.f50788g.setText(this.f50803v + "");
                return;
            }
            return;
        }
        if (topic.getQuoteInfo() == null || this.f50782a.getQuoteInfo().getReplySetting() == null) {
            return;
        }
        if (this.f50782a.getQuoteInfo().getReplySetting().getWordsLimit() > 0) {
            this.f50787f.setText(this.f50782a.getQuoteInfo().getReplySetting().getWordsLimit() + "");
        }
        if (this.f50782a.getQuoteInfo().getReplySetting().getWordsMax() > 0) {
            this.f50789h.setText(this.f50782a.getQuoteInfo().getReplySetting().getWordsMax() + "");
        }
        if (this.f50782a.getQuoteInfo().getReplySetting().getTimesLimit() > 0) {
            this.f50788g.setText(this.f50782a.getQuoteInfo().getReplySetting().getTimesLimit() + "");
        }
    }

    /* renamed from: s5 */
    private void m56608s5() {
        m56614q5();
        m56613n5();
        m56611j5();
        m56610i5();
        m56609h5();
        m56612l5();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f50784c) {
            finish();
        } else if (v11 == this.f50785d) {
            String string = this.f50797p.getText().toString();
            if (!C26117w.m106867s(string)) {
                try {
                    this.f50800s = this.f50798q.parse(string).getTime();
                } catch (ParseException e11) {
                    e11.printStackTrace();
                }
            }
            String string2 = this.f50787f.getText().toString();
            if (!C26117w.m106867s(string2)) {
                this.f50801t = Integer.parseInt(string2);
            }
            String string3 = this.f50789h.getText().toString();
            if (!C26117w.m106867s(string3)) {
                this.f50802u = Integer.parseInt(string3);
            }
            String string4 = this.f50788g.getText().toString();
            if (!C26117w.m106867s(string4)) {
                this.f50803v = Integer.parseInt(string4);
            }
            if (this.f50790i.isChecked()) {
                this.f50804w = 1;
            } else {
                this.f50804w = 0;
            }
            if (this.f50792k.isChecked()) {
                this.f50805x = 1;
            } else {
                this.f50805x = 0;
            }
            if (this.f50793l.isChecked()) {
                this.f50806y = 1;
            } else {
                this.f50806y = 0;
            }
            if (this.f50794m.isChecked()) {
                this.f50807z = 1;
            } else {
                this.f50807z = 0;
            }
            Intent intent = new Intent();
            intent.putExtra("deadline", this.f50800s);
            intent.putExtra("replyWordsLimit", this.f50801t);
            intent.putExtra("replyWordsLimitMax", this.f50802u);
            intent.putExtra("replyTimesLimit", this.f50803v);
            intent.putExtra("sendNoticeToStu", this.f50804w);
            intent.putExtra("allowStuViewReply", this.f50805x);
            intent.putExtra("replyCanAnonymous", this.f50806y);
            intent.putExtra("recordAnonymousScore", this.f50807z);
            setResult(-1, intent);
            finish();
        } else if (v11 == this.f50796o) {
            m56615t5(new Date(0L));
            m56607g5(this);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.course_discuss_topic_reply_setting);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f50782a = (Topic) extras.getParcelable("mTopic");
            this.f50783b = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f50800s = extras.getLong("deadline", 0L);
            this.f50801t = extras.getInt("replyWordsLimit", 0);
            this.f50802u = extras.getInt("replyWordsLimitMax", 0);
            this.f50803v = extras.getInt("replyTimesLimit", 0);
            this.f50804w = extras.getInt("sendNoticeToStu", 0);
            this.f50805x = extras.getInt("allowStuViewReply", 1);
            this.f50806y = extras.getInt("replyCanAnonymous", 0);
            this.f50807z = extras.getInt("recordAnonymousScore", 0);
            this.f50781A = extras.getBoolean("isCreateTopic", false);
        }
        initView();
        m56608s5();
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

    /* renamed from: t5 */
    public final void m56615t5(Date date) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(new Date());
        TimePickerView timePickerViewM94380M = new TimePickerView.C23490a(this, new C14658c()).m94382O(true).m94397d0(calendar2, null).m94389V(calendar).m94383P(false).m94384Q(false).m94381N(17).m94407n0(getString(C8207R.string.course_restart_end_time)).m94405l0(getResources().getColor(C8207R.color.color_333333)).m94408o0(TimePickerView.Type.YEAR_MONTH_DAY_HOUR_MIN).m94386S(getResources().getColor(C8207R.color.chaoxing_blue)).m94400g0(getResources().getColor(C8207R.color.chaoxing_blue)).m94395b0(new C14657b()).m94380M();
        this.f50799r = timePickerViewM94380M;
        timePickerViewM94380M.m94443t();
    }
}
