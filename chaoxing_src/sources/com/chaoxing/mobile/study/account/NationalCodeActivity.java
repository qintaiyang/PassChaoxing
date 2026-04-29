package com.chaoxing.mobile.study.account;

import ae.C0133a;
import android.app.Activity;
import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import ax.C2815a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.personalInfo.HeaderAndFooterViewRecyclerAdapter;
import com.chaoxing.mobile.study.account.NationalCodeAdapter;
import com.chaoxing.mobile.widget.StiffSearchBar;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class NationalCodeActivity extends BaseActivity {

    /* renamed from: o */
    public static final int f81436o = 39169;

    /* renamed from: p */
    public static char[] f81437p = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

    /* renamed from: q */
    public static List<NationalCode> f81438q;

    /* renamed from: a */
    public TextView f81439a;

    /* renamed from: b */
    public Button f81440b;

    /* renamed from: c */
    public RecyclerView f81441c;

    /* renamed from: d */
    public StiffSearchBar f81442d;

    /* renamed from: e */
    public HeaderAndFooterViewRecyclerAdapter f81443e;

    /* renamed from: h */
    public LinearLayout f81446h;

    /* renamed from: i */
    public boolean f81447i;

    /* renamed from: l */
    public String f81450l;

    /* renamed from: f */
    public ArrayList<NationalCode> f81444f = new ArrayList<>();

    /* renamed from: g */
    public ArrayList<NationalCode> f81445g = new ArrayList<>();

    /* renamed from: j */
    public NationalCodeAdapter.InterfaceC22068d f81448j = new C22062c();

    /* renamed from: k */
    public View.OnTouchListener f81449k = new ViewOnTouchListenerC22063d();

    /* renamed from: m */
    public int[] f81451m = new int[2];

    /* renamed from: n */
    public RectF f81452n = new RectF();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeActivity$a */
    public class ViewOnClickListenerC22060a implements View.OnClickListener {
        public ViewOnClickListenerC22060a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NationalCodeActivity.this.finish();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeActivity$b */
    public class ViewOnClickListenerC22061b implements View.OnClickListener {
        public ViewOnClickListenerC22061b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NationalCodeActivity.this.m87956h5();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeActivity$c */
    public class C22062c implements NationalCodeAdapter.InterfaceC22068d {
        public C22062c() {
        }

        @Override // com.chaoxing.mobile.study.account.NationalCodeAdapter.InterfaceC22068d
        /* renamed from: a */
        public void mo87966a(NationalCode code) {
            NationalCodeActivity.this.m87964l5(code);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeActivity$d */
    public class ViewOnTouchListenerC22063d implements View.OnTouchListener {
        public ViewOnTouchListenerC22063d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            int action = event.getAction();
            if (action == 0 || action == 2) {
                NationalCodeActivity.this.m87958a5(event.getRawX(), event.getRawY());
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.account.NationalCodeActivity$e */
    public class C22064e extends C2815a<List<NationalCode>> {
        public C22064e() {
        }
    }

    /* renamed from: n5 */
    public final void m87965n5(String indicator) {
        int i11 = 0;
        while (true) {
            if (i11 >= this.f81445g.size()) {
                i11 = -1;
                break;
            }
            NationalCode nationalCode = this.f81445g.get(i11);
            if (nationalCode.getCode() == null && Objects.equals(nationalCode.getIndicator(), indicator)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 >= 0) {
            ((LinearLayoutManager) this.f81441c.getLayoutManager()).scrollToPositionWithOffset(i11, 0);
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f81438q = arrayList;
        arrayList.add(new NationalCode("86", "China", "中国", "ZG"));
        f81438q.add(new NationalCode("852", "Hong Kong", "中国香港", "ZGXG"));
        f81438q.add(new NationalCode("853", "Macau", "中国澳门", "ZGHM"));
        f81438q.add(new NationalCode("886", "Taiwan", "中国台湾", "ZGTW"));
        f81438q.add(new NationalCode("1", "United States", "美国", "MG"));
        f81438q.add(new NationalCode("1", "Canada", "加拿大", "JND"));
        f81438q.add(new NationalCode("65", "Singapore", "新加坡", "XJP"));
        f81438q.add(new NationalCode("60", "Malaysia", "马来西亚", "MLXY"));
        f81438q.add(new NationalCode("44", "United Kingdom", "英国", "YG"));
        f81438q.add(new NationalCode("49", "Germany", "德国", "DG"));
        f81438q.add(new NationalCode("81", "Japan", "日本", "RB"));
    }

    /* renamed from: f5 */
    public static void m87954f5(Activity activity, int requstCode) {
        activity.startActivityForResult(new Intent(activity, (Class<?>) NationalCodeActivity.class), requstCode);
    }

    /* renamed from: g5 */
    public static void m87955g5(Fragment fragment, int requstCode) {
        fragment.startActivityForResult(new Intent(fragment.getContext(), (Class<?>) NationalCodeActivity.class), requstCode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: h5 */
    public void m87956h5() {
        Intent intent = new Intent(this, (Class<?>) NationalCodeSearchActivity.class);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("nationalCodes", this.f81444f);
        intent.putExtras(bundle);
        startActivityForResult(intent, 39169);
    }

    /* renamed from: X4 */
    public final void m87957X4() {
        StiffSearchBar stiffSearchBar = new StiffSearchBar(this);
        this.f81442d = stiffSearchBar;
        stiffSearchBar.setOnClickListener(new ViewOnClickListenerC22061b());
        this.f81443e.m65057o(this.f81442d);
    }

    /* renamed from: a5 */
    public final void m87958a5(float rawX, float rawY) {
        int childCount = this.f81446h.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = this.f81446h.getChildAt(i11);
            childAt.getLocationOnScreen(this.f81451m);
            this.f81452n.set(this.f81451m[0], r5[1], r6 + childAt.getWidth(), this.f81451m[1] + childAt.getHeight());
            if (this.f81452n.contains(rawX, rawY)) {
                String string = ((TextView) childAt).getText().toString();
                if (string.equals(this.f81450l)) {
                    return;
                }
                this.f81450l = string;
                m87965n5(string);
                return;
            }
        }
    }

    /* renamed from: c5 */
    public final void m87960c5() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.f81444f);
        for (int i11 = 0; i11 < f81437p.length; i11++) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                NationalCode nationalCode = (NationalCode) it.next();
                if (this.f81447i) {
                    if (nationalCode.getInitials().charAt(0) == f81437p[i11]) {
                        arrayList2.add(nationalCode);
                        it.remove();
                    }
                } else if (nationalCode.getEn().charAt(0) == f81437p[i11]) {
                    arrayList2.add(nationalCode);
                    it.remove();
                }
            }
            if (this.f81447i) {
                Collections.sort(arrayList2, new C22083c());
            } else {
                Collections.sort(arrayList2, new C22082b());
            }
            linkedHashMap.put(Character.valueOf(f81437p[i11]), arrayList2);
            if (arrayList.isEmpty()) {
                break;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (!((List) entry.getValue()).isEmpty()) {
                NationalCode nationalCode2 = new NationalCode();
                nationalCode2.setIndicator(entry.getKey() + "");
                arrayList3.add(nationalCode2);
                arrayList3.addAll((Collection) entry.getValue());
                arrayList4.addAll((Collection) entry.getValue());
            }
        }
        this.f81445g.clear();
        this.f81444f.clear();
        this.f81445g.addAll(f81438q);
        this.f81445g.addAll(arrayList3);
        this.f81444f.addAll(arrayList4);
        this.f81443e.notifyDataSetChanged();
    }

    /* renamed from: e5 */
    public final TextView m87961e5(String indicator) {
        TextView textView = new TextView(this);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        textView.setPadding(m87959b5(8), m87959b5(1), m87959b5(2), m87959b5(1));
        textView.setTextSize(12.0f);
        textView.setTextColor(-16737793);
        textView.setText(indicator);
        return textView;
    }

    /* renamed from: l5 */
    public final void m87964l5(NationalCode code) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("nationalCode", code);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        setResult(-1, intent);
        finish();
    }

    /* renamed from: b5 */
    public final int m87959b5(int dp2) {
        return (int) Math.ceil(getResources().getDisplayMetrics().density * dp2);
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: i5 */
    public final List<NationalCode> m87962i5() throws IOException {
        String strM87963j5 = m87963j5();
        if (C26117w.m106865q(strM87963j5)) {
            return null;
        }
        return (List) C0133a.m638c(strM87963j5, new C22064e().m2969g());
    }

    /* renamed from: j5 */
    public final String m87963j5() throws IOException {
        try {
            InputStream inputStreamOpen = getResources().getAssets().open("nationalcode.json");
            InputStreamReader inputStreamReader = new InputStreamReader(inputStreamOpen, "UTF-8");
            BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
            StringBuilder sb2 = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb2.append(line);
                } else {
                    bufferedReader.close();
                    inputStreamReader.close();
                    inputStreamOpen.close();
                    return sb2.toString();
                }
            }
        } catch (IOException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle extras;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 39169 && resultCode == -1 && data != null && (extras = data.getExtras()) != null) {
            m87964l5((NationalCode) extras.getParcelable("nationalCode"));
        }
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle savedInstanceState) throws IOException {
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C8207R.layout.activity_national_code);
        TextView textView = (TextView) findViewById(C8207R.id.tvTitle);
        this.f81439a = textView;
        textView.setText(C8207R.string.choose_nationalcode);
        Button button = (Button) findViewById(C8207R.id.btnLeft);
        this.f81440b = button;
        button.setOnClickListener(new ViewOnClickListenerC22060a());
        RecyclerView recyclerView = (RecyclerView) findViewById(C8207R.id.rv_code_list);
        this.f81441c = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        boolean zM88041a = C22098d.m88041a(getApplicationContext());
        this.f81447i = zM88041a;
        NationalCodeAdapter nationalCodeAdapter = new NationalCodeAdapter(this.f81445g, zM88041a);
        nationalCodeAdapter.m87969p(this.f81448j);
        this.f81443e = new HeaderAndFooterViewRecyclerAdapter(nationalCodeAdapter);
        m87957X4();
        this.f81441c.setAdapter(this.f81443e);
        LinearLayout linearLayout = (LinearLayout) findViewById(C8207R.id.alphabet_indicator_layout);
        this.f81446h = linearLayout;
        linearLayout.setOnTouchListener(this.f81449k);
        for (int i11 = 0; i11 < f81437p.length; i11++) {
            this.f81446h.addView(m87961e5(f81437p[i11] + ""));
        }
        List<NationalCode> listM87962i5 = m87962i5();
        if (listM87962i5 != null && !listM87962i5.isEmpty()) {
            this.f81444f.addAll(listM87962i5);
            m87960c5();
            listM87962i5.clear();
        }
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
