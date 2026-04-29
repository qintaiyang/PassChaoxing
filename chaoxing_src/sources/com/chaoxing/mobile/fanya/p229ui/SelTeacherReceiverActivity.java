package com.chaoxing.mobile.fanya.p229ui;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import ax.C2815a;
import com.chaoxing.android.cxhttp.ResponseData;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.fanya.CourseNoticeCCPerson;
import com.chaoxing.mobile.fanya.p229ui.C13234y1;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.yanzhenjie.recyclerview.SwipeRecyclerView;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import m30.InterfaceC37621c;
import ma.C37703b;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;
import p1063wv.C41243d;
import p678j9.C35095f;
import p678j9.C35109t;
import p678j9.InterfaceC35110u;
import p983ub.C40492a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class SelTeacherReceiverActivity extends BaseActivity {

    /* renamed from: a */
    public Button f44515a;

    /* renamed from: b */
    public Button f44516b;

    /* renamed from: c */
    public Button f44517c;

    /* renamed from: d */
    public TextView f44518d;

    /* renamed from: e */
    public View f44519e;

    /* renamed from: f */
    public SwipeRecyclerView f44520f;

    /* renamed from: g */
    public C13234y1 f44521g;

    /* renamed from: h */
    public String f44522h;

    /* renamed from: i */
    public List<ContactPersonInfo> f44523i = new ArrayList();

    /* renamed from: j */
    public List<ContactPersonInfo> f44524j = new ArrayList();

    /* renamed from: k */
    public InterfaceC37621c f44525k = new C12966a();

    /* renamed from: l */
    public C13234y1.c f44526l = new C12967b();

    /* renamed from: m */
    public View.OnClickListener f44527m = new ViewOnClickListenerC12968c();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$a */
    public class C12966a implements InterfaceC37621c {
        public C12966a() {
        }

        @Override // m30.InterfaceC37621c
        /* renamed from: a */
        public void mo20919a(View itemView, int position) {
            CheckBox checkBox = (CheckBox) itemView.findViewById(C8207R.id.cb_selected);
            if (checkBox != null) {
                checkBox.setChecked(!checkBox.isChecked());
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$b */
    public class C12967b implements C13234y1.c {
        public C12967b() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13234y1.c
        /* renamed from: a */
        public boolean mo50099a(ContactPersonInfo item) {
            return SelTeacherReceiverActivity.this.m50096h5(item);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13234y1.c
        /* renamed from: b */
        public void mo50100b(boolean isChecked, ContactPersonInfo item) {
            if (isChecked) {
                SelTeacherReceiverActivity.this.f44523i.add(item);
                if (!SelTeacherReceiverActivity.this.f44520f.isComputingLayout()) {
                    SelTeacherReceiverActivity.this.f44521g.notifyDataSetChanged();
                }
            } else {
                SelTeacherReceiverActivity.this.m50094n5(item);
            }
            SelTeacherReceiverActivity.this.m50095q5();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$c */
    public class ViewOnClickListenerC12968c implements View.OnClickListener {
        public ViewOnClickListenerC12968c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            int id2 = v11.getId();
            if (id2 == C8207R.id.btnLeft) {
                SelTeacherReceiverActivity.this.onBackPressed();
            } else if (id2 == C8207R.id.btnRight) {
                SelTeacherReceiverActivity.this.m50097i5();
            } else if (id2 == C8207R.id.btnLeft2) {
                if (SelTeacherReceiverActivity.this.m50093j5()) {
                    SelTeacherReceiverActivity.this.f44523i.clear();
                    SelTeacherReceiverActivity.this.f44521g.notifyDataSetChanged();
                } else {
                    SelTeacherReceiverActivity.this.f44523i.clear();
                    SelTeacherReceiverActivity.this.f44523i.addAll(SelTeacherReceiverActivity.this.f44524j);
                    SelTeacherReceiverActivity.this.f44521g.notifyDataSetChanged();
                }
                SelTeacherReceiverActivity.this.m50095q5();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$d */
    public class C12969d implements Observer<C35109t<ResponseData<List<ContactPersonInfo>>>> {
        public C12969d() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(C35109t<ResponseData<List<ContactPersonInfo>>> response) {
            SelTeacherReceiverActivity.this.f44519e.setVisibility(8);
            if (!response.isSuccessful()) {
                SelTeacherReceiverActivity selTeacherReceiverActivity = SelTeacherReceiverActivity.this;
                C6518a.m23606k(selTeacherReceiverActivity, C37703b.m154883g(selTeacherReceiverActivity, response.m139289q())).m23623s();
                return;
            }
            ResponseData<List<ContactPersonInfo>> responseDataM139286g = response.m139286g();
            if (responseDataM139286g.status != 1) {
                C6518a.m23606k(SelTeacherReceiverActivity.this, responseDataM139286g.message).m23623s();
                return;
            }
            List<ContactPersonInfo> list = responseDataM139286g.data;
            SelTeacherReceiverActivity.this.f44524j.clear();
            SelTeacherReceiverActivity.this.f44524j.addAll(list);
            SelTeacherReceiverActivity.this.f44521g.notifyDataSetChanged();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$e */
    public class C12970e implements InterfaceC35110u<ResponseData<List<ContactPersonInfo>>> {

        /* renamed from: a */
        public final /* synthetic */ Context f44532a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.fanya.ui.SelTeacherReceiverActivity$e$a */
        public class a extends C2815a<List<CourseNoticeCCPerson>> {
            public a() {
            }
        }

        @Override // p678j9.InterfaceC35110u
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public ResponseData<List<ContactPersonInfo>> mo48250a(@NonNull ResponseBody rawBody) throws IOException {
            try {
                JSONObject jSONObject = new JSONObject(rawBody.string());
                int iOptInt = jSONObject.optInt("result");
                if (iOptInt != 1) {
                    return new ResponseData<>(iOptInt, null, jSONObject.optString("errorMessage"));
                }
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                if (jSONArrayOptJSONArray != null) {
                    for (CourseNoticeCCPerson courseNoticeCCPerson : (List) C41243d.m166798a().m107936s(jSONArrayOptJSONArray.toString(), new a().m2969g())) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setName(courseNoticeCCPerson.getName());
                        contactPersonInfo.setPuid(courseNoticeCCPerson.getUid());
                        contactPersonInfo.setPic(courseNoticeCCPerson.getImg());
                        contactPersonInfo.setSchoolname(courseNoticeCCPerson.getLoginName());
                        arrayList.add(contactPersonInfo);
                    }
                }
                return new ResponseData<>(1, arrayList, null);
            } catch (Exception e11) {
                e11.printStackTrace();
                return new ResponseData<>(0, null, C37703b.m154883g(this.f44532a, e11));
            }
        }

        public C12970e(final Context val$appContext) {
            this.f44532a = val$appContext;
        }
    }

    private void initView() {
        this.f44519e = findViewById(C8207R.id.loading_view);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f44515a = button;
        button.setOnClickListener(this.f44527m);
        Button button2 = (Button) findViewById(C8207R.id.btnLeft2);
        this.f44516b = button2;
        button2.setOnClickListener(this.f44527m);
        Button button3 = (Button) findViewById(C8207R.id.btnRight);
        this.f44517c = button3;
        button3.setOnClickListener(this.f44527m);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f44518d = textView;
        textView.setText("教师团队");
        SwipeRecyclerView swipeRecyclerView = (SwipeRecyclerView) findViewById(C8207R.id.rv_teacher);
        this.f44520f = swipeRecyclerView;
        swipeRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.f44521g = new C13234y1(this.f44524j, this);
        this.f44520f.setOnItemClickListener(this.f44525k);
        this.f44520f.setAdapter(this.f44521g);
        this.f44521g.m50887q(this.f44526l);
        m50095q5();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: j5 */
    public boolean m50093j5() {
        return this.f44523i.size() == this.f44524j.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: n5 */
    public void m50094n5(ContactPersonInfo item) {
        Iterator<ContactPersonInfo> it = this.f44523i.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getPuid(), it.next().getPuid())) {
                it.remove();
                return;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q5 */
    public void m50095q5() {
        this.f44516b.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        this.f44517c.setVisibility(0);
        if (this.f44524j.isEmpty()) {
            this.f44516b.setVisibility(8);
        } else {
            this.f44516b.setVisibility(0);
        }
        if (this.f44523i.isEmpty()) {
            this.f44517c.setText(getResources().getString(C8207R.string.btn_ok));
            this.f44517c.setTextColor(getResources().getColor(C8207R.color.gray_999999));
        } else {
            this.f44517c.setText(getResources().getString(C8207R.string.btn_ok) + "(" + this.f44523i.size() + ")");
            this.f44517c.setTextColor(getResources().getColor(C8207R.color.blue_0099ff));
        }
        if (m50093j5()) {
            this.f44516b.setText(getResources().getString(C25727R.string.public_cancel_select_all));
        } else {
            this.f44516b.setText(getResources().getString(C8207R.string.select_all));
        }
    }

    /* renamed from: h5 */
    public final boolean m50096h5(ContactPersonInfo item) {
        List<ContactPersonInfo> list = this.f44523i;
        if (list == null) {
            return false;
        }
        Iterator<ContactPersonInfo> it = list.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getPuid(), it.next().getPuid())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i5 */
    public final void m50097i5() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", (ArrayList) this.f44523i);
        setResult(-1, intent);
        finish();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: l5 */
    public final void m50098l5() {
        Context applicationContext = getApplicationContext();
        this.f44519e.setVisibility(0);
        C35095f.m139230l(C40492a.m164770g0(this.f44522h)).m139277n().m139171a().m139159d(new C12970e(applicationContext)).observe(this, new C12969d());
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_sel_receiver_teacher);
        this.f44522h = getIntent().getStringExtra("courseId");
        ArrayList parcelableArrayListExtra = getIntent().getParcelableArrayListExtra("selectedItems");
        if (parcelableArrayListExtra != null) {
            this.f44523i.addAll(parcelableArrayListExtra);
        }
        initView();
        m50098l5();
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
