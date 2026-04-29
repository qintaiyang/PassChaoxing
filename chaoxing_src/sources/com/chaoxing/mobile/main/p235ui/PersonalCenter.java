package com.chaoxing.mobile.main.p235ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.SimpleAdapter;
import android.widget.TextView;
import com.chaoxing.android.res.C6447R;
import com.chaoxing.core.DefaultActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.PersonalCenterInfo;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class PersonalCenter extends DefaultActivity implements AdapterView.OnItemClickListener, View.OnClickListener {

    /* renamed from: a */
    public ListView f60977a;

    /* renamed from: b */
    public TextView f60978b;

    /* renamed from: c */
    public ImageView f60979c;

    /* renamed from: d */
    public List<PersonalCenterInfo> f60980d;

    /* renamed from: e */
    public SimpleAdapter f60981e;

    /* renamed from: f */
    public List<Map<String, Object>> f60982f;

    /* renamed from: Q4 */
    public final void m66231Q4(List<PersonalCenterInfo> dataList2) {
        for (int i11 = 0; i11 < dataList2.size(); i11++) {
            HashMap map = new HashMap();
            PersonalCenterInfo personalCenterInfo = dataList2.get(i11);
            map.put("name", personalCenterInfo.getShowName());
            map.put("url", personalCenterInfo.getOpaclendurl());
            this.f60982f.add(map);
        }
    }

    private void initView() {
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f60978b = textView;
        textView.setText("借阅信息");
        ImageView imageView = (ImageView) findViewById(C8207R.id.btnDone);
        this.f60979c = imageView;
        imageView.setOnClickListener(this);
        this.f60977a = (ListView) findViewById(C8207R.id.lvContent);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // com.chaoxing.core.DefaultFragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
        overridePendingTransition(C6447R.anim.cx_empty, C8207R.anim.slide_out_bottom);
        super.onBackPressed();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f60979c)) {
            onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.personal_center);
        this.f60982f = new ArrayList();
        initView();
        this.f60980d = getIntent().getParcelableArrayListExtra("pcInfo");
        SimpleAdapter simpleAdapter = new SimpleAdapter(this, this.f60982f, C25727R.layout.list_item_only_text, new String[]{"name"}, new int[]{C8207R.id.tvName});
        this.f60981e = simpleAdapter;
        this.f60977a.setAdapter((ListAdapter) simpleAdapter);
        this.f60977a.setOnItemClickListener(this);
        m66231Q4(this.f60980d);
        NBSAppInstrumentation.activityCreateEndIns();
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        Map<String, Object> map = this.f60982f.get(arg2);
        Intent intent = new Intent(this, (Class<?>) BorrowingInformationWebViewer.class);
        intent.putExtra("url", (String) map.get("url"));
        intent.putExtra("title", (String) map.get("name"));
        startActivity(intent);
        overridePendingTransition(C8207R.anim.slide_in_bottom, C6447R.anim.cx_empty);
        NBSActionInstrumentation.onItemClickExit();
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

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        NBSAppInstrumentation.activityResumeBeginIns(this);
        super.onResume();
        NBSAppInstrumentation.activityResumeEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        NBSAppInstrumentation.activityStartBeginIns(this);
        super.onStart();
        NBSAppInstrumentation.activityStartEndIns();
    }

    @Override // com.chaoxing.core.DefaultActivity, com.chaoxing.core.DefaultFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() {
        NBSAppInstrumentation.activityStop(this);
        super.onStop();
    }
}
