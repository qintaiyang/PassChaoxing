package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.C13269b;
import com.chaoxing.mobile.fanya.viewmodel.CourseDiscussSettingViewModel;
import com.kyleduo.switchbutton.SwitchButton;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import org.joda.time.DateTimeConstants;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TopicDiscussionSettingActivity extends BaseActivity {

    /* renamed from: p */
    public static final String f45067p = "params";

    /* renamed from: a */
    public CToolbar f45068a;

    /* renamed from: b */
    public TextView f45069b;

    /* renamed from: c */
    public SwitchButton f45070c;

    /* renamed from: d */
    public SwitchButton f45071d;

    /* renamed from: e */
    public SwitchButton f45072e;

    /* renamed from: f */
    public SwitchButton f45073f;

    /* renamed from: g */
    public View f45074g;

    /* renamed from: h */
    public View f45075h;

    /* renamed from: i */
    public View f45076i;

    /* renamed from: j */
    public View f45077j;

    /* renamed from: k */
    public EditText f45078k;

    /* renamed from: l */
    public EditText f45079l;

    /* renamed from: m */
    public EditText f45080m;

    /* renamed from: n */
    public CourseDiscussSettingViewModel f45081n;

    /* renamed from: o */
    public CToolbar.InterfaceC8173c f45082o = new C13157h();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C13149a();
        private int allowViewReply;
        private int enableReplyTimes;
        private int enableReplyWords;
        private int noAllowReply;
        private long promptBeforeTime;
        private long time;
        private int urgePrompt;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$Params$a */
        public class C13149a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel in2) {
                return new Params(in2);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Params[] newArray(int size) {
                return new Params[size];
            }
        }

        public Params() {
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public Params(Parcel in2) {
            this.time = in2.readLong();
            this.noAllowReply = in2.readInt();
            this.enableReplyWords = in2.readInt();
            this.enableReplyTimes = in2.readInt();
            this.urgePrompt = in2.readInt();
            this.promptBeforeTime = in2.readLong();
            this.allowViewReply = in2.readInt();
        }

        public int getAllowViewReply() {
            return this.allowViewReply;
        }

        public int getEnableReplyTimes() {
            return this.enableReplyTimes;
        }

        public int getEnableReplyWords() {
            return this.enableReplyWords;
        }

        public int getNoAllowReply() {
            return this.noAllowReply;
        }

        public long getPromptBeforeTime() {
            return this.promptBeforeTime;
        }

        public long getTime() {
            return this.time;
        }

        public int getUrgePrompt() {
            return this.urgePrompt;
        }

        public Params setAllowViewReply(int allowViewReply) {
            this.allowViewReply = allowViewReply;
            return this;
        }

        public Params setEnableReplyTimes(int enableReplyTimes) {
            this.enableReplyTimes = enableReplyTimes;
            return this;
        }

        public Params setEnableReplyWords(int enableReplyWords) {
            this.enableReplyWords = enableReplyWords;
            return this;
        }

        public Params setNoAllowReply(int noAllowReply) {
            this.noAllowReply = noAllowReply;
            return this;
        }

        public Params setPromptBeforeTime(long promptBeforeTime) {
            this.promptBeforeTime = promptBeforeTime;
            return this;
        }

        public Params setTime(long time) {
            this.time = time;
            return this;
        }

        public Params setUrgePrompt(int urgePrompt) {
            this.urgePrompt = urgePrompt;
            return this;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeLong(this.time);
            dest.writeInt(this.noAllowReply);
            dest.writeInt(this.enableReplyWords);
            dest.writeInt(this.enableReplyTimes);
            dest.writeInt(this.urgePrompt);
            dest.writeLong(this.promptBeforeTime);
            dest.writeInt(this.allowViewReply);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$a */
    public class C13150a implements CompoundButton.OnCheckedChangeListener {
        public C13150a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            TopicDiscussionSettingActivity.this.m50727j5(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$b */
    public class C13151b implements CompoundButton.OnCheckedChangeListener {
        public C13151b() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            TopicDiscussionSettingActivity.this.m50728l5(isChecked);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$c */
    public class C13152c implements CompoundButton.OnCheckedChangeListener {
        public C13152c() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                TopicDiscussionSettingActivity.this.f45074g.setVisibility(0);
                TopicDiscussionSettingActivity.this.f45077j.setVisibility(0);
                TopicDiscussionSettingActivity.this.f45076i.setVisibility(0);
                TopicDiscussionSettingActivity.this.f45078k.requestFocus();
                C8162a.m31305e(TopicDiscussionSettingActivity.this.f45078k);
                return;
            }
            TopicDiscussionSettingActivity.this.f45074g.setVisibility(8);
            TopicDiscussionSettingActivity.this.f45077j.setVisibility(8);
            TopicDiscussionSettingActivity.this.f45076i.setVisibility(8);
            TopicDiscussionSettingActivity.this.f45078k.clearFocus();
            C8162a.m31301a(TopicDiscussionSettingActivity.this.f45078k);
            TopicDiscussionSettingActivity.this.f45081n.m51097a().setEnableReplyTimes(-1);
            TopicDiscussionSettingActivity.this.f45081n.m51097a().setEnableReplyWords(-1);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$d */
    public class C13153d implements CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (!isChecked) {
                TopicDiscussionSettingActivity.this.f45081n.m51097a().setUrgePrompt(0);
                TopicDiscussionSettingActivity.this.f45081n.m51097a().setPromptBeforeTime(0L);
                TopicDiscussionSettingActivity.this.f45075h.setVisibility(8);
                TopicDiscussionSettingActivity.this.f45080m.clearFocus();
                C8162a.m31301a(TopicDiscussionSettingActivity.this.f45080m);
                return;
            }
            TopicDiscussionSettingActivity.this.f45081n.m51097a().setUrgePrompt(1);
            TopicDiscussionSettingActivity.this.f45075h.setVisibility(0);
            TopicDiscussionSettingActivity.this.f45080m.setText("10");
            TopicDiscussionSettingActivity.this.f45080m.setSelection(TopicDiscussionSettingActivity.this.f45080m.getText().length());
            TopicDiscussionSettingActivity.this.f45081n.m51097a().setPromptBeforeTime(10L);
            TopicDiscussionSettingActivity.this.f45080m.requestFocus();
            C8162a.m31305e(TopicDiscussionSettingActivity.this.f45080m);
        }

        public C13153d() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$e */
    public class C13154e implements TextWatcher {
        public C13154e() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                return;
            }
            try {
                TopicDiscussionSettingActivity.this.f45081n.m51097a().setEnableReplyTimes(Integer.parseInt(s11.toString()));
                if (TopicDiscussionSettingActivity.this.f45081n.m51097a().getEnableReplyTimes() > Integer.MAX_VALUE) {
                    C6518a.m23606k(TopicDiscussionSettingActivity.this, "暂不支持").m23623s();
                    TopicDiscussionSettingActivity.this.f45079l.setText("");
                }
            } catch (Exception e11) {
                C6518a.m23606k(TopicDiscussionSettingActivity.this, "暂不支持").m23623s();
                TopicDiscussionSettingActivity.this.f45079l.setText("");
                e11.printStackTrace();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$f */
    public class C13155f implements TextWatcher {
        public C13155f() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                return;
            }
            try {
                TopicDiscussionSettingActivity.this.f45081n.m51097a().setEnableReplyWords(Integer.valueOf(s11.toString()).intValue());
                if (TopicDiscussionSettingActivity.this.f45081n.m51097a().getEnableReplyTimes() > Integer.MAX_VALUE) {
                    TopicDiscussionSettingActivity.this.f45078k.setText("");
                    C6518a.m23606k(TopicDiscussionSettingActivity.this, "暂不支持").m23623s();
                }
            } catch (Exception e11) {
                TopicDiscussionSettingActivity.this.f45078k.setText("");
                C6518a.m23606k(TopicDiscussionSettingActivity.this, "暂不支持").m23623s();
                e11.printStackTrace();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$g */
    public class C13156g implements TextWatcher {
        public C13156g() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11 == null || s11.length() <= 0) {
                return;
            }
            try {
                TopicDiscussionSettingActivity.this.f45081n.m51097a().setPromptBeforeTime(Integer.valueOf(s11.toString()).intValue());
                if (TopicDiscussionSettingActivity.this.f45081n.m51097a().getEnableReplyTimes() > Integer.MAX_VALUE) {
                    C6518a.m23606k(TopicDiscussionSettingActivity.this, "暂不支持").m23623s();
                    TopicDiscussionSettingActivity.this.f45080m.setText("");
                } else if (TopicDiscussionSettingActivity.this.f45081n.m51097a().getPromptBeforeTime() <= 0) {
                    TopicDiscussionSettingActivity.this.f45080m.setText("1");
                    C6518a.m23606k(TopicDiscussionSettingActivity.this, "时长不能小于1分钟").m23623s();
                }
            } catch (Exception e11) {
                TopicDiscussionSettingActivity.this.f45080m.setText("0");
                C6518a.m23606k(TopicDiscussionSettingActivity.this, "请输入整数分钟值").m23623s();
                e11.printStackTrace();
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence s11, int start, int count, int after) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence s11, int start, int before, int count) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$h */
    public class C13157h implements CToolbar.InterfaceC8173c {
        public C13157h() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar cToolbar, View view) {
            if (view == TopicDiscussionSettingActivity.this.f45068a.getLeftAction()) {
                TopicDiscussionSettingActivity.this.onBackPressed();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$i */
    public class C13158i implements C13269b.g {
        public C13158i() {
        }

        @Override // com.chaoxing.mobile.fanya.view.C13269b.g
        /* renamed from: a */
        public void mo50733a(int day, int hour, int mins) {
            long j11;
            if (day == 0) {
                j11 = -1;
            } else {
                j11 = (mins * 1000 * 60) + ((day - 1) * 86400 * 1000) + (hour * 60000 * 60);
            }
            TopicDiscussionSettingActivity.this.f45081n.m51097a().setTime(j11);
            TopicDiscussionSettingActivity.this.m50729t5();
        }

        @Override // com.chaoxing.mobile.fanya.view.C13269b.g
        public void onDismiss() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.TopicDiscussionSettingActivity$j */
    public class ViewOnClickListenerC13159j implements View.OnClickListener {
        public ViewOnClickListenerC13159j() {
        }

        public /* synthetic */ ViewOnClickListenerC13159j(TopicDiscussionSettingActivity topicDiscussionSettingActivity, C13150a c13150a) {
            this();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (v11.getId() == C8207R.id.tvSetTimeSign) {
                TopicDiscussionSettingActivity.this.m50730u5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* renamed from: n5 */
    private void m50724n5() {
        this.f45068a.setOnActionClickListener(this.f45082o);
        this.f45069b.setOnClickListener(new ViewOnClickListenerC13159j(this, null));
    }

    /* renamed from: q5 */
    private void m50725q5() {
        this.f45068a = (CToolbar) findViewById(C8207R.id.titleBar);
        this.f45069b = (TextView) findViewById(C8207R.id.tvSetTimeSign);
        this.f45070c = (SwitchButton) findViewById(C8207R.id.reply_switch_button);
        this.f45071d = (SwitchButton) findViewById(C8207R.id.reply_setting_switch);
        this.f45072e = (SwitchButton) findViewById(C8207R.id.student_view_reply_switch_button);
        this.f45073f = (SwitchButton) findViewById(C8207R.id.urge_setting_switch);
        View viewFindViewById = findViewById(C8207R.id.setting_view);
        this.f45074g = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = findViewById(C8207R.id.urge_setting_view);
        this.f45075h = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        this.f45078k = (EditText) findViewById(C8207R.id.et_txt_limit);
        this.f45079l = (EditText) findViewById(C8207R.id.et_limit_reply);
        this.f45076i = findViewById(C8207R.id.view_text_limit);
        this.f45077j = findViewById(C8207R.id.view_times_limit);
        this.f45080m = (EditText) findViewById(C8207R.id.et_limit_urge);
    }

    /* renamed from: s5 */
    public static void m50726s5(Activity activity, Params params, int requestCode) {
        Intent intent = new Intent(activity, (Class<?>) TopicDiscussionSettingActivity.class);
        if (params != null) {
            intent.putExtra("params", params);
        }
        activity.startActivityForResult(intent, requestCode);
    }

    /* renamed from: j5 */
    public final void m50727j5(boolean isChecked) {
        if (isChecked) {
            this.f45081n.m51097a().setNoAllowReply(1);
        } else {
            this.f45081n.m51097a().setNoAllowReply(0);
        }
    }

    /* renamed from: l5 */
    public final void m50728l5(boolean isChecked) {
        if (isChecked) {
            this.f45081n.m51097a().setAllowViewReply(1);
        } else {
            this.f45081n.m51097a().setAllowViewReply(0);
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        Intent intent = new Intent();
        intent.putExtra("params", this.f45081n.m51097a());
        setResult(-1, intent);
        finish();
    }

    /* renamed from: t5 */
    public void m50729t5() {
        String str;
        if (this.f45081n.m51097a().getTime() <= 0) {
            this.f45069b.setText(C8207R.string.stop_by_self);
            return;
        }
        long time = this.f45081n.m51097a().getTime();
        long j11 = DateTimeConstants.MILLIS_PER_DAY;
        long j12 = time >= j11 ? time / j11 : 0L;
        long j13 = time % j11;
        long j14 = DateTimeConstants.MILLIS_PER_HOUR;
        long j15 = j13 >= j14 ? j13 / j14 : 0L;
        long j16 = j13 % j14;
        long j17 = 60000;
        long j18 = j16 >= j17 ? j16 / j17 : 0L;
        if (j12 > 0) {
            str = j12 + getString(C8207R.string.persioninfo_userflower_day);
        } else {
            str = "";
        }
        if (j15 > 0) {
            str = str + j15 + getString(C8207R.string.persioninfo_userflower_hour);
        }
        if (j18 > 0) {
            str = str + j18 + getString(C8207R.string.persioninfo_userflower_min);
        }
        this.f45069b.setText(str);
    }

    /* renamed from: u5 */
    public final void m50730u5() {
        C13269b c13269b = new C13269b(this);
        c13269b.m51026n(new C13158i());
        c13269b.m51027o(this.f45081n.m51097a().getTime());
        c13269b.m51029q();
    }

    private void init() {
        m50729t5();
        this.f45068a.getTitleView().setText(C8207R.string.setting);
        if (this.f45081n.m51097a().getNoAllowReply() == 1) {
            this.f45070c.setChecked(true);
        }
        if (this.f45081n.m51097a().getAllowViewReply() == 1) {
            this.f45072e.setChecked(true);
        }
        if (this.f45081n.m51097a().getEnableReplyWords() <= 0 && this.f45081n.m51097a().getEnableReplyTimes() <= 0) {
            this.f45074g.setVisibility(8);
        } else {
            this.f45071d.setChecked(true);
            this.f45074g.setVisibility(0);
            this.f45078k.requestFocus();
        }
        if (this.f45081n.m51097a().getEnableReplyTimes() > 0) {
            this.f45077j.setVisibility(0);
            this.f45079l.setText(this.f45081n.m51097a().getEnableReplyTimes() + "");
            EditText editText = this.f45079l;
            editText.setSelection(editText.getText().length());
        } else {
            this.f45077j.setVisibility(8);
        }
        if (this.f45081n.m51097a().getEnableReplyWords() > 0) {
            this.f45078k.setText(this.f45081n.m51097a().getEnableReplyWords() + "");
            EditText editText2 = this.f45078k;
            editText2.setSelection(editText2.getText().length());
            this.f45076i.setVisibility(0);
        } else {
            this.f45076i.setVisibility(8);
        }
        if (this.f45081n.m51097a().getUrgePrompt() == 1) {
            this.f45073f.setChecked(true);
            this.f45075h.setVisibility(0);
            this.f45080m.setText(this.f45081n.m51097a().getPromptBeforeTime() + "");
            EditText editText3 = this.f45080m;
            editText3.setSelection(editText3.getText().length());
        } else {
            this.f45073f.setChecked(false);
            this.f45075h.setVisibility(8);
        }
        this.f45070c.setOnCheckedChangeListener(new C13150a());
        this.f45072e.setOnCheckedChangeListener(new C13151b());
        this.f45071d.setOnCheckedChangeListener(new C13152c());
        this.f45073f.setOnCheckedChangeListener(new C13153d());
        this.f45079l.addTextChangedListener(new C13154e());
        this.f45078k.addTextChangedListener(new C13155f());
        this.f45080m.addTextChangedListener(new C13156g());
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
        setContentView(C8207R.layout.activity_topic_discussion_setting);
        Params params = (Params) getIntent().getParcelableExtra("params");
        CourseDiscussSettingViewModel courseDiscussSettingViewModel = (CourseDiscussSettingViewModel) new ViewModelProvider(this).get(CourseDiscussSettingViewModel.class);
        this.f45081n = courseDiscussSettingViewModel;
        courseDiscussSettingViewModel.m51098b(params);
        m50725q5();
        m50724n5();
        init();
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
