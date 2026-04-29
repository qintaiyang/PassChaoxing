package com.chaoxing.mobile.group.p230ui;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.library.widget.ActionView;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.RemindListBean;
import com.chaoxing.mobile.group.viewmodel.TopicDetailViewModel;
import com.chaoxing.mobile.group.widget.C16010h;
import com.chaoxing.mobile.mobileoa.schedule.DialogC17261m;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.p294to.TData;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.prolificinteractive.materialcalendarview.CalendarDay;
import com.umeng.analytics.AnalyticsConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import p790ns.C38006a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class CreateNewEmergencyActivity extends BaseActivity implements View.OnClickListener, DialogC17261m.a {

    /* renamed from: x */
    public static final int f50967x = 65316;

    /* renamed from: a */
    public CToolbar f50968a;

    /* renamed from: b */
    public ActionView f50969b;

    /* renamed from: c */
    public AppCompatTextView f50970c;

    /* renamed from: d */
    public ActionView f50971d;

    /* renamed from: e */
    public View f50972e;

    /* renamed from: f */
    public View f50973f;

    /* renamed from: g */
    public AppCompatTextView f50974g;

    /* renamed from: h */
    public View f50975h;

    /* renamed from: i */
    public AppCompatTextView f50976i;

    /* renamed from: j */
    public View f50977j;

    /* renamed from: k */
    public AppCompatTextView f50978k;

    /* renamed from: l */
    public View f50979l;

    /* renamed from: m */
    public AppCompatTextView f50980m;

    /* renamed from: n */
    public CalendarDay f50981n;

    /* renamed from: o */
    public int f50982o;

    /* renamed from: p */
    public Group f50983p;

    /* renamed from: q */
    public RemindListBean f50984q;

    /* renamed from: r */
    public TopicDetailViewModel f50985r;

    /* renamed from: s */
    public ArrayList<ContactPersonInfo> f50986s = new ArrayList<>();

    /* renamed from: t */
    public String f50987t = "请选择";

    /* renamed from: u */
    public String[] f50988u = null;

    /* renamed from: v */
    public CToolbar.InterfaceC8173c f50989v = new C14714a();

    /* renamed from: w */
    public HashMap<Integer, String> f50990w = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewEmergencyActivity$a */
    public class C14714a implements CToolbar.InterfaceC8173c {
        public C14714a() {
        }

        @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
        public void onActionClick(CToolbar toolbar, View view) {
            if (view == CreateNewEmergencyActivity.this.f50969b) {
                CreateNewEmergencyActivity.this.finish();
                return;
            }
            if (view == CreateNewEmergencyActivity.this.f50971d) {
                String strTrim = CreateNewEmergencyActivity.this.f50976i.getText().toString().trim();
                String strTrim2 = CreateNewEmergencyActivity.this.f50978k.getText().toString().trim();
                String strTrim3 = CreateNewEmergencyActivity.this.f50980m.getText().toString().trim();
                StringBuffer stringBuffer = new StringBuffer();
                if (CreateNewEmergencyActivity.this.f50986s != null && !CreateNewEmergencyActivity.this.f50986s.isEmpty()) {
                    for (int i11 = 0; i11 < CreateNewEmergencyActivity.this.f50986s.size(); i11++) {
                        stringBuffer.append(((ContactPersonInfo) CreateNewEmergencyActivity.this.f50986s.get(i11)).getPuid() + ",");
                    }
                }
                if (!TextUtils.isEmpty(stringBuffer.toString().trim()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals(",")) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                CreateNewEmergencyActivity.this.m56731h5(stringBuffer.toString().trim(), strTrim, strTrim2, strTrim3);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewEmergencyActivity$b */
    public class C14715b implements Observer<TData<String>> {
        public C14715b() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TData<String> pStringTData) {
            CreateNewEmergencyActivity.this.f50972e.setVisibility(8);
            if (pStringTData.getResult() == 1) {
                C6518a.m23606k(CreateNewEmergencyActivity.this, pStringTData.getMsg()).m23623s();
                CreateNewEmergencyActivity.this.setResult(-1);
                CreateNewEmergencyActivity.this.finish();
            } else {
                if (TextUtils.isEmpty(pStringTData.getErrorMsg())) {
                    return;
                }
                C6518a.m23606k(CreateNewEmergencyActivity.this, pStringTData.getErrorMsg()).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ui.CreateNewEmergencyActivity$c */
    public class C14716c implements C16010h.g {
        public C14716c() {
        }

        @Override // com.chaoxing.mobile.group.widget.C16010h.g
        /* renamed from: a */
        public void mo56736a(HashMap<Integer, String> hashMap) {
            StringBuffer stringBuffer = new StringBuffer();
            if (hashMap != null && hashMap.size() > 0) {
                CreateNewEmergencyActivity.this.f50990w = hashMap;
                Iterator<Map.Entry<Integer, String>> it = hashMap.entrySet().iterator();
                while (it.hasNext()) {
                    stringBuffer.append(it.next().getValue() + "、");
                }
            }
            if (!TextUtils.isEmpty(stringBuffer.toString()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals("、")) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            if (TextUtils.isEmpty(stringBuffer.toString())) {
                CreateNewEmergencyActivity.this.f50980m.setText("请选择");
            } else {
                CreateNewEmergencyActivity.this.f50980m.setText(stringBuffer.toString() + "");
            }
            CreateNewEmergencyActivity.this.m56733l5();
        }
    }

    private void initData() {
        if (this.f50984q != null) {
            this.f50988u = getResources().getStringArray(C8207R.array.remind_value);
            String[] namesList = this.f50984q.getNamesList();
            int i11 = 0;
            if (namesList != null && namesList.length > 0) {
                StringBuffer stringBuffer = new StringBuffer();
                for (String str : namesList) {
                    stringBuffer.append(str + "、");
                }
                if (!TextUtils.isEmpty(stringBuffer.toString()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals("、")) {
                    stringBuffer.deleteCharAt(stringBuffer.length() - 1);
                }
                this.f50974g.setText(stringBuffer.toString().trim());
            }
            String puids = this.f50984q.getPuids();
            if (!TextUtils.isEmpty(puids)) {
                if (puids.contains(",")) {
                    for (String str2 : puids.split(",")) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setPuid(str2);
                        this.f50986s.add(contactPersonInfo);
                    }
                } else {
                    ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
                    contactPersonInfo2.setPuid(puids);
                    this.f50986s.add(contactPersonInfo2);
                }
            }
            this.f50976i.setText("" + this.f50984q.getStartTime());
            this.f50978k.setText("" + this.f50984q.getEndTime());
            String weeks = this.f50984q.getWeeks();
            this.f50980m.setText("" + weeks);
            if (!TextUtils.isEmpty(weeks)) {
                if (weeks.contains("、")) {
                    String[] strArrSplit = weeks.split("、");
                    if (this.f50988u != null) {
                        int i12 = 0;
                        while (true) {
                            String[] strArr = this.f50988u;
                            if (i12 >= strArr.length) {
                                break;
                            }
                            String str3 = strArr[i12];
                            for (int i13 = 0; i13 < strArrSplit.length; i13++) {
                                if (TextUtils.equals(str3, strArrSplit[i13])) {
                                    this.f50990w.put(Integer.valueOf(i12), strArrSplit[i13]);
                                }
                            }
                            i12++;
                        }
                    }
                } else if (this.f50988u != null) {
                    while (true) {
                        String[] strArr2 = this.f50988u;
                        if (i11 >= strArr2.length) {
                            break;
                        }
                        if (TextUtils.equals(strArr2[i11], weeks)) {
                            this.f50990w.put(Integer.valueOf(i11), weeks);
                        }
                        i11++;
                    }
                }
            }
        }
        m56733l5();
    }

    @SuppressLint({"WrongViewCast"})
    private void initView() {
        View viewFindViewById = findViewById(C8207R.id.pbWait);
        this.f50972e = viewFindViewById;
        viewFindViewById.setVisibility(8);
        this.f50973f = findViewById(C8207R.id.rl_select_mange);
        this.f50974g = (AppCompatTextView) findViewById(C8207R.id.tv_select_mange);
        this.f50973f.setOnClickListener(this);
        this.f50975h = findViewById(C8207R.id.rl_startWeekDateTime);
        this.f50976i = (AppCompatTextView) findViewById(C8207R.id.tv_startWeekDateTime);
        this.f50975h.setOnClickListener(this);
        this.f50977j = findViewById(C8207R.id.rl_endWeekDateTime);
        this.f50978k = (AppCompatTextView) findViewById(C8207R.id.tv_endWeekDateTime);
        this.f50977j.setOnClickListener(this);
        this.f50979l = findViewById(C8207R.id.rl_repeating);
        this.f50980m = (AppCompatTextView) findViewById(C8207R.id.tv_repeating);
        this.f50979l.setOnClickListener(this);
    }

    /* renamed from: j5 */
    private void m56728j5() {
        CToolbar cToolbar = (CToolbar) findViewById(C8207R.id.toolbar);
        this.f50968a = cToolbar;
        this.f50969b = cToolbar.getLeftAction();
        this.f50970c = this.f50968a.getTitleView();
        this.f50971d = this.f50968a.getRightAction();
        this.f50968a.setOnActionClickListener(this.f50989v);
        this.f50968a.setVisibility(0);
        this.f50970c.setText(getString(C8207R.string.add_audit_reminder));
        this.f50971d.setText(getString(C8207R.string.commen_done));
        this.f50971d.setVisibility(0);
        this.f50987t = getString(C8207R.string.course_restart_choose);
    }

    /* renamed from: n5 */
    public static void m56729n5(Context context, Bundle data) {
        Intent intent = new Intent(context, (Class<?>) CreateNewEmergencyActivity.class);
        intent.putExtras(data);
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    @Override // com.chaoxing.mobile.mobileoa.schedule.DialogC17261m.a
    /* renamed from: B1 */
    public void mo56730B1(int hour, int minute) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(hour < 10 ? "0" : "");
        sb2.append("%s:");
        sb2.append(minute < 10 ? "0" : "");
        sb2.append("%s");
        String str = String.format(sb2.toString(), Integer.valueOf(hour), Integer.valueOf(minute));
        if (this.f50982o == 0) {
            this.f50976i.setText(str);
        } else {
            this.f50978k.setText(str);
        }
        m56733l5();
    }

    /* renamed from: h5 */
    public final void m56731h5(String managerPuids, String startTime, String endTime, String weeks) {
        LiveData<TData<String>> liveDataM61655a;
        if (this.f50983p == null) {
            return;
        }
        this.f50972e.setVisibility(0);
        HashMap map = new HashMap();
        map.put("bbsid", this.f50983p.getBbsid());
        map.put(AnalyticsConfig.RTD_START_TIME, startTime);
        map.put("endTime", endTime);
        map.put("managerPuids", managerPuids);
        map.put("weeks", weeks);
        RemindListBean remindListBean = this.f50984q;
        if (remindListBean != null) {
            map.put("uuid", remindListBean.getUuid());
            liveDataM61655a = this.f50985r.m61648S(map, this.f50983p.getBbsid());
        } else {
            liveDataM61655a = this.f50985r.m61655a(map, this.f50983p.getBbsid());
        }
        liveDataM61655a.observe(this, new C14715b());
    }

    /* renamed from: i5 */
    public final long m56732i5(String time) {
        try {
            return new SimpleDateFormat("mm:ss").parse(time).getTime();
        } catch (ParseException e11) {
            e11.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: l5 */
    public final void m56733l5() {
        String strTrim = this.f50974g.getText().toString().trim();
        String strTrim2 = this.f50976i.getText().toString().trim();
        String strTrim3 = this.f50978k.getText().toString().trim();
        String strTrim4 = this.f50980m.getText().toString().trim();
        if (TextUtils.isEmpty(strTrim) || TextUtils.equals(strTrim2, this.f50987t) || TextUtils.equals(strTrim3, this.f50987t) || TextUtils.equals(strTrim4, this.f50987t) || TextUtils.equals(strTrim2, strTrim3) || !(TextUtils.equals(strTrim2, this.f50987t) || TextUtils.equals(strTrim3, this.f50987t) || m56732i5(strTrim2) <= m56732i5(strTrim3))) {
            this.f50971d.setTextColor(-5000269);
            this.f50971d.setClickable(false);
        } else {
            this.f50971d.setTextColor(-16737793);
            this.f50971d.setClickable(true);
        }
    }

    /* renamed from: q5 */
    public final void m56734q5() throws Resources.NotFoundException {
        C16010h c16010h = new C16010h();
        c16010h.m61976h(this.f50990w);
        c16010h.m61977i(new C14716c());
        c16010h.m61974f(this);
        c16010h.m61980l(this, this.f50968a);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65316 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
            ArrayList<ContactPersonInfo> arrayList = this.f50986s;
            if (arrayList != null && !arrayList.isEmpty()) {
                this.f50986s.clear();
            }
            StringBuffer stringBuffer = new StringBuffer();
            if (arrayListM156580b != null && !arrayListM156580b.isEmpty()) {
                Iterator<ContactPersonInfo> it = arrayListM156580b.iterator();
                while (it.hasNext()) {
                    ContactPersonInfo next = it.next();
                    this.f50986s.add(next);
                    stringBuffer.append(next.getName() + "、");
                }
            }
            if (!TextUtils.isEmpty(stringBuffer.toString()) && stringBuffer.substring(stringBuffer.length() - 1, stringBuffer.length()).equals("、")) {
                stringBuffer.deleteCharAt(stringBuffer.length() - 1);
            }
            this.f50974g.setText(stringBuffer.toString() + "");
            m56733l5();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) throws Resources.NotFoundException {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C8207R.id.rl_select_mange) {
            Bundle bundle = new Bundle();
            bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f50983p);
            bundle.putBoolean("choiceModel", true);
            bundle.putBoolean("showSelectAll", true);
            bundle.putParcelableArrayList("selectedPersonItems", this.f50986s);
            C8107h.m31048c(this, GroupMangeDetailFragment.class, bundle, 65316);
        } else if (id2 == C8207R.id.rl_startWeekDateTime) {
            this.f50982o = 0;
            DialogC17261m dialogC17261m = new DialogC17261m(this, C8207R.style.schedule_calendar_happen_time_dialog_style, 1);
            dialogC17261m.m66871c(this);
            String strTrim = this.f50976i.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim) && !TextUtils.equals(strTrim, this.f50987t)) {
                String[] strArrSplit = this.f50976i.getText().toString().trim().split(Constants.COLON_SEPARATOR);
                dialogC17261m.m66872d(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]));
            }
            dialogC17261m.show();
        } else if (id2 == C8207R.id.rl_endWeekDateTime) {
            this.f50982o = 1;
            DialogC17261m dialogC17261m2 = new DialogC17261m(this, C8207R.style.schedule_calendar_happen_time_dialog_style, 2);
            dialogC17261m2.m66871c(this);
            String strTrim2 = this.f50978k.getText().toString().trim();
            if (!TextUtils.isEmpty(strTrim2) && !TextUtils.equals(strTrim2, this.f50987t)) {
                String[] strArrSplit2 = this.f50978k.getText().toString().trim().split(Constants.COLON_SEPARATOR);
                dialogC17261m2.m66872d(Integer.parseInt(strArrSplit2[0]), Integer.parseInt(strArrSplit2[1]));
            }
            dialogC17261m2.show();
        } else if (id2 == C8207R.id.rl_repeating) {
            m56734q5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_create_newemergency);
        this.f50985r = (TopicDetailViewModel) new ViewModelProvider(this).get(TopicDetailViewModel.class);
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            this.f50983p = (Group) extras.getParcelable(CreateTopicActivityNew.f51311b1);
            this.f50984q = (RemindListBean) extras.getParcelable("remindListBean");
        }
        initView();
        m56728j5();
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
