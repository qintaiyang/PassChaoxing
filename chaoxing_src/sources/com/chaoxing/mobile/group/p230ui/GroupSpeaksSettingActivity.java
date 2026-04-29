package com.chaoxing.mobile.group.p230ui;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.activity.C0264s;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.view.WheelView;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.TopicNeedAttachment;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.fanzhou.C25727R;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import p584ft.C33147g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class GroupSpeaksSettingActivity extends BaseActivity implements View.OnClickListener {

    /* renamed from: F */
    public static final String f52850F = "params";

    /* renamed from: A */
    public CheckBox f52851A;

    /* renamed from: B */
    public CheckBox f52852B;

    /* renamed from: C */
    public CheckBox f52853C;

    /* renamed from: D */
    public LinearLayout f52854D;

    /* renamed from: E */
    public CToolbar.InterfaceC8173c f52855E = new C15151b();

    /* renamed from: a */
    public CToolbar f52856a;

    /* renamed from: b */
    public View f52857b;

    /* renamed from: c */
    public Group f52858c;

    /* renamed from: d */
    public TopicDetailViewModel f52859d;

    /* renamed from: e */
    public RelativeLayout f52860e;

    /* renamed from: f */
    public RelativeLayout f52861f;

    /* renamed from: g */
    public RelativeLayout f52862g;

    /* renamed from: h */
    public RelativeLayout f52863h;

    /* renamed from: i */
    public RelativeLayout f52864i;

    /* renamed from: j */
    public RelativeLayout f52865j;

    /* renamed from: k */
    public RelativeLayout f52866k;

    /* renamed from: l */
    public RelativeLayout f52867l;

    /* renamed from: m */
    public RelativeLayout f52868m;

    /* renamed from: n */
    public RelativeLayout f52869n;

    /* renamed from: o */
    public CheckBox f52870o;

    /* renamed from: p */
    public EditText f52871p;

    /* renamed from: q */
    public CheckBox f52872q;

    /* renamed from: r */
    public EditText f52873r;

    /* renamed from: s */
    public CheckBox f52874s;

    /* renamed from: t */
    public EditText f52875t;

    /* renamed from: u */
    public CheckBox f52876u;

    /* renamed from: v */
    public EditText f52877v;

    /* renamed from: w */
    public CheckBox f52878w;

    /* renamed from: x */
    public EditText f52879x;

    /* renamed from: y */
    public CheckBox f52880y;

    /* renamed from: z */
    public CheckBox f52881z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class Params implements Parcelable {
        public static final Parcelable.Creator<Params> CREATOR = new C15149a();
        public int from;
        public Group group;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.group.ui.GroupSpeaksSettingActivity$Params$a */
        public class C15149a implements Parcelable.Creator<Params> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Params createFromParcel(Parcel source) {
                return new Params(source);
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
            this.group = (Group) in2.readParcelable(Group.class.getClassLoader());
            this.from = in2.readInt();
        }

        public void readFromParcel(Parcel source) {
            this.group = (Group) source.readParcelable(Group.class.getClassLoader());
            this.from = source.readInt();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel dest, int flags) {
            dest.writeParcelable(this.group, flags);
            dest.writeInt(this.from);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupSpeaksSettingActivity$a */
    public class C15150a implements CompoundButton.OnCheckedChangeListener {
        public C15150a() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                GroupSpeaksSettingActivity.this.f52854D.setVisibility(0);
            } else {
                GroupSpeaksSettingActivity.this.f52854D.setVisibility(8);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupSpeaksSettingActivity$b */
    public class C15151b implements CToolbar.InterfaceC8173c {
        public C15151b() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View actionView) throws NumberFormatException {
            if (actionView == GroupSpeaksSettingActivity.this.f52856a.getLeftAction()) {
                GroupSpeaksSettingActivity.this.onBackPressed();
            } else {
                if (actionView != GroupSpeaksSettingActivity.this.f52856a.getRightAction() || C33147g.m134601b(500L) || GroupSpeaksSettingActivity.this.f52858c == null) {
                    return;
                }
                GroupSpeaksSettingActivity.this.m58591f5();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.GroupSpeaksSettingActivity$c */
    public class C15152c implements Observer<TData<String>> {
        public C15152c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> stringTData) {
            GroupSpeaksSettingActivity.this.f52857b.setVisibility(8);
            if (stringTData == null || stringTData.getResult() != 1) {
                if (stringTData == null || TextUtils.isEmpty(stringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(GroupSpeaksSettingActivity.this, stringTData.getErrorMsg()).m23623s();
                return;
            }
            if (!TextUtils.isEmpty(stringTData.getMsg())) {
                C6518a.m23606k(GroupSpeaksSettingActivity.this, stringTData.getMsg()).m23623s();
            }
            Intent intent = new Intent();
            intent.putExtra(CreateTopicActivityNew.f51311b1, GroupSpeaksSettingActivity.this.f52858c);
            GroupSpeaksSettingActivity.this.setResult(-1, intent);
            GroupSpeaksSettingActivity.this.finish();
        }
    }

    /* renamed from: b5 */
    public static void m58588b5(Activity context, Bundle data, int requestCode) {
        Intent intent = new Intent(context, (Class<?>) GroupSpeaksSettingActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: c5 */
    private void m58589c5() {
        m58595h5(this.f52870o.isChecked(), this.f52871p);
        m58595h5(this.f52872q.isChecked(), this.f52873r);
        m58595h5(this.f52874s.isChecked(), this.f52875t);
        m58595h5(this.f52876u.isChecked(), this.f52877v);
        m58595h5(this.f52878w.isChecked(), this.f52879x);
    }

    /* renamed from: e5 */
    private void m58590e5(boolean isUpload) {
        if (isUpload) {
            this.f52856a.getRightAction().setEnabled(true);
            this.f52856a.getRightAction().setTextColor(getResources().getColor(C8207R.color.chaoxing_blue));
        } else {
            this.f52856a.getRightAction().setEnabled(false);
            this.f52856a.getRightAction().setTextColor(getResources().getColor(C25727R.color.color_999999));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f5 */
    public void m58591f5() throws NumberFormatException {
        boolean z11;
        HashMap map = new HashMap();
        map.put("bbsid", this.f52858c.getBbsid());
        String string = this.f52871p.getText().toString();
        String string2 = this.f52873r.getText().toString();
        String string3 = this.f52875t.getText().toString();
        String string4 = this.f52877v.getText().toString();
        String string5 = this.f52879x.getText().toString();
        if (!this.f52870o.isChecked()) {
            map.put("leastTopicWord", "0");
            this.f52858c.setLeastTopicWord(0);
            z11 = true;
        } else if (TextUtils.isEmpty(string)) {
            map.put("leastTopicWord", "0");
            this.f52858c.setLeastTopicWord(0);
            z11 = false;
        } else {
            int i11 = Integer.parseInt(string);
            z11 = i11 > 0;
            map.put("leastTopicWord", "" + i11);
            this.f52858c.setLeastTopicWord(i11);
        }
        if (!this.f52872q.isChecked()) {
            map.put("addTopicNumber", "0");
            this.f52858c.setAddTopicNumber(0);
        } else if (TextUtils.isEmpty(string2)) {
            map.put("addTopicNumber", "0");
            this.f52858c.setAddTopicNumber(0);
            z11 = false;
        } else {
            int i12 = Integer.parseInt(string2);
            z11 = i12 > 0;
            map.put("addTopicNumber", "" + i12);
            this.f52858c.setAddTopicNumber(i12);
        }
        if (!this.f52874s.isChecked()) {
            map.put("replyInvitationWord", "0");
            this.f52858c.setReplyInvitationWord(0);
        } else if (TextUtils.isEmpty(string3)) {
            map.put("replyInvitationWord", "0");
            this.f52858c.setReplyInvitationWord(0);
            z11 = false;
        } else {
            int i13 = Integer.parseInt(string3);
            z11 = i13 > 0;
            map.put("replyInvitationWord", "" + i13);
            this.f52858c.setReplyInvitationWord(i13);
        }
        if (!this.f52876u.isChecked()) {
            map.put("replyTopicNumber", "0");
            this.f52858c.setReplyTopicNumber(0);
        } else if (TextUtils.isEmpty(string4)) {
            map.put("replyTopicNumber", "0");
            this.f52858c.setReplyTopicNumber(0);
            z11 = false;
        } else {
            int i14 = Integer.parseInt(string4);
            z11 = i14 > 0;
            map.put("replyTopicNumber", "" + i14);
            this.f52858c.setReplyTopicNumber(i14);
        }
        if (!this.f52878w.isChecked()) {
            map.put("addTopicNumberOfDay", "0");
            this.f52858c.setReplyTopicNumber(0);
        } else if (TextUtils.isEmpty(string5)) {
            map.put("addTopicNumberOfDay", "0");
            this.f52858c.setAddTopicNumberOfDay(0);
            z11 = false;
        } else {
            int i15 = Integer.parseInt(string5);
            boolean z12 = i15 > 0;
            map.put("addTopicNumberOfDay", "" + i15);
            this.f52858c.setAddTopicNumberOfDay(i15);
            z11 = z12;
        }
        if (this.f52880y.isChecked()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("pic", this.f52881z.isChecked());
                jSONObject.put("video", this.f52851A.isChecked());
                jSONObject.put("audio", this.f52852B.isChecked());
                jSONObject.put("file", this.f52853C.isChecked());
                map.put("topicNeedAttachment", jSONObject.toString());
            } catch (JSONException e11) {
                throw new RuntimeException(e11);
            }
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("pic", false);
                jSONObject2.put("video", false);
                jSONObject2.put("audio", false);
                jSONObject2.put("file", false);
                map.put("topicNeedAttachment", jSONObject2.toString());
            } catch (JSONException e12) {
                throw new RuntimeException(e12);
            }
        }
        if (!this.f52870o.isChecked() && !this.f52872q.isChecked() && !this.f52874s.isChecked() && !this.f52876u.isChecked() && !this.f52880y.isChecked() && !this.f52878w.isChecked()) {
            m58593j5(map);
            C6335d.m22919d().mo22907e(getClass().getSimpleName(), "paramMap:" + map.toString());
            return;
        }
        if (!z11) {
            C6518a.m23606k(this, "设置项数值不能为0").m23623s();
            return;
        }
        m58593j5(map);
        C6335d.m22919d().mo22907e(getClass().getSimpleName(), "paramMap:" + map.toString());
    }

    /* renamed from: i5 */
    public static void m58592i5(Intent intent, Params params) {
        intent.putExtra("params", params);
    }

    private void init() {
        this.f52856a.getTitleView().setText("发言设置");
        this.f52856a.getRightAction().setVisibility(0);
        this.f52856a.setOnActionClickListener(this.f52855E);
        this.f52856a.getRightAction().setText(getResources().getString(C8207R.string.ok_button));
        m58590e5(true);
        this.f52871p.setInputType(2);
        this.f52873r.setInputType(2);
        this.f52875t.setInputType(2);
        this.f52877v.setInputType(2);
        m58589c5();
        this.f52870o.setClickable(false);
        this.f52860e.setOnClickListener(this);
        this.f52872q.setClickable(false);
        this.f52861f.setOnClickListener(this);
        this.f52874s.setClickable(false);
        this.f52862g.setOnClickListener(this);
        this.f52876u.setClickable(false);
        this.f52863h.setOnClickListener(this);
        this.f52878w.setClickable(false);
        this.f52869n.setOnClickListener(this);
        this.f52880y.setClickable(false);
        this.f52864i.setOnClickListener(this);
        this.f52881z.setClickable(false);
        this.f52865j.setOnClickListener(this);
        this.f52851A.setClickable(false);
        this.f52866k.setOnClickListener(this);
        this.f52852B.setClickable(false);
        this.f52867l.setOnClickListener(this);
        this.f52853C.setClickable(false);
        this.f52868m.setOnClickListener(this);
        this.f52854D.setVisibility(8);
        this.f52880y.setOnCheckedChangeListener(new C15150a());
    }

    private void initData() {
        Group group = this.f52858c;
        if (group != null) {
            if (group.getLeastTopicWord() > 0) {
                this.f52870o.setChecked(true);
                this.f52871p.setText(this.f52858c.getLeastTopicWord() + "");
            }
            if (this.f52858c.getAddTopicNumber() > 0) {
                this.f52872q.setChecked(true);
                this.f52873r.setText(this.f52858c.getAddTopicNumber() + "");
            }
            if (this.f52858c.getReplyInvitationWord() > 0) {
                this.f52874s.setChecked(true);
                this.f52875t.setText(this.f52858c.getReplyInvitationWord() + "");
            }
            if (this.f52858c.getReplyTopicNumber() > 0) {
                this.f52876u.setChecked(true);
                this.f52877v.setText(this.f52858c.getReplyTopicNumber() + "");
            }
            if (this.f52858c.getAddTopicNumberOfDay() > 0) {
                this.f52878w.setChecked(true);
                this.f52879x.setText(this.f52858c.getAddTopicNumberOfDay() + "");
            }
            TopicNeedAttachment topicNeedAttachment = this.f52858c.getTopicNeedAttachment();
            if (topicNeedAttachment != null && (topicNeedAttachment.getFile() || topicNeedAttachment.getAudio() || topicNeedAttachment.getPic() || topicNeedAttachment.getVideo())) {
                this.f52880y.setChecked(true);
                this.f52881z.setChecked(topicNeedAttachment.getPic());
                this.f52851A.setChecked(topicNeedAttachment.getVideo());
                this.f52852B.setChecked(topicNeedAttachment.getAudio());
                this.f52853C.setChecked(topicNeedAttachment.getFile());
                this.f52854D.setVisibility(0);
            }
            m58589c5();
        }
    }

    private void initView() {
        this.f52856a = (CToolbar) findViewById(C8207R.id.title_bar);
        this.f52857b = findViewById(C8207R.id.pbWait);
        this.f52860e = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set1);
        this.f52861f = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set2);
        this.f52862g = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set3);
        this.f52863h = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set4);
        this.f52864i = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set5);
        this.f52870o = (CheckBox) findViewById(C8207R.id.cb_selector1);
        this.f52871p = (EditText) findViewById(C8207R.id.et_topic_number);
        this.f52872q = (CheckBox) findViewById(C8207R.id.cb_selector2);
        this.f52873r = (EditText) findViewById(C8207R.id.et_topic_number2);
        this.f52874s = (CheckBox) findViewById(C8207R.id.cb_selector3);
        this.f52875t = (EditText) findViewById(C8207R.id.et_topic_number3);
        this.f52876u = (CheckBox) findViewById(C8207R.id.cb_selector4);
        this.f52877v = (EditText) findViewById(C8207R.id.et_topic_number4);
        this.f52878w = (CheckBox) findViewById(C8207R.id.cb_selector10);
        this.f52879x = (EditText) findViewById(C8207R.id.et_topic_number10);
        this.f52869n = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set10);
        this.f52880y = (CheckBox) findViewById(C8207R.id.cb_selector5);
        this.f52854D = (LinearLayout) findViewById(C8207R.id.rl_speakers_set5_subview);
        this.f52881z = (CheckBox) findViewById(C8207R.id.cb_selector6);
        this.f52865j = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set6);
        this.f52851A = (CheckBox) findViewById(C8207R.id.cb_selector7);
        this.f52866k = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set7);
        this.f52852B = (CheckBox) findViewById(C8207R.id.cb_selector8);
        this.f52867l = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set8);
        this.f52853C = (CheckBox) findViewById(C8207R.id.cb_selector9);
        this.f52868m = (RelativeLayout) findViewById(C8207R.id.rl_speakers_set9);
    }

    /* renamed from: j5 */
    private void m58593j5(Map<String, Object> paramMap) {
        this.f52857b.setVisibility(0);
        this.f52859d.m61644O(paramMap, this.f52858c.getBbsid()).observe(this, new C15152c());
    }

    /* renamed from: h5 */
    public final void m58595h5(boolean isClickable, EditText editText) {
        if (!isClickable) {
            editText.setEnabled(false);
            editText.setBackground(getResources().getDrawable(C8207R.drawable.group_speaks_set_off_bg));
            editText.setTextColor(Color.parseColor(WheelView.f45512z));
        } else {
            editText.setEnabled(true);
            editText.setBackground(getResources().getDrawable(C8207R.drawable.group_speaks_set_on_bg));
            editText.setTextColor(Color.parseColor("#333333"));
            m58594g5(editText);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: g5 */
    public void m58594g5(EditText editText) {
        Editable text = editText.getText();
        if (C0264s.m968a(text)) {
            Selection.setSelection(text, text.length());
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        int i11 = C8207R.id.rl_speakers_set1;
        if (id2 != i11 && id2 != C8207R.id.rl_speakers_set2 && id2 != C8207R.id.rl_speakers_set3 && id2 != C8207R.id.rl_speakers_set4 && id2 != C8207R.id.rl_speakers_set10) {
            if (id2 == C8207R.id.rl_speakers_set5) {
                this.f52880y.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set6) {
                this.f52881z.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set7) {
                this.f52851A.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set8) {
                this.f52852B.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set9) {
                this.f52853C.setChecked(!r3.isChecked());
            }
        } else {
            if (id2 == i11) {
                this.f52870o.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set2) {
                this.f52872q.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set3) {
                this.f52874s.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set4) {
                this.f52876u.setChecked(!r3.isChecked());
            } else if (id2 == C8207R.id.rl_speakers_set10) {
                this.f52878w.setChecked(!r3.isChecked());
            }
            m58589c5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_speaks_setting);
        initView();
        this.f52859d = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f52858c = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
        }
        init();
        initData();
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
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
