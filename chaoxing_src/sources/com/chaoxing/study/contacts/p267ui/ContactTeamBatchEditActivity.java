package com.chaoxing.study.contacts.p267ui;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.BaseActivity;
import com.chaoxing.library.data.DataHolder;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.bean.SortTeamInfo;
import com.chaoxing.study.contacts.bean.SortTeamsData;
import com.chaoxing.study.contacts.p267ui.ContactTeamBatchEditActivity;
import com.fanzhou.p294to.TData;
import com.mobeta.android.dslv.DragSortListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSAppInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSGestureInstrument;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import de.C32518b;
import de.C32535s;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import ls.InterfaceC37553a;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1119yd.C41628a;
import p693js.C35187a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ContactTeamBatchEditActivity extends BaseActivity implements View.OnClickListener, DragSortListView.InterfaceC29071j {

    /* renamed from: g */
    public static final String f92041g = "ContactTeamBatchEditActivity";

    /* renamed from: h */
    public static final Comparator<ContactsDepartmentInfo> f92042h = new C24344d();

    /* renamed from: a */
    public DragSortListView f92043a;

    /* renamed from: b */
    public C24491r f92044b;

    /* renamed from: c */
    public Button f92045c;

    /* renamed from: d */
    public Button f92046d;

    /* renamed from: e */
    public final ArrayList<ContactsDepartmentInfo> f92047e = new ArrayList<>();

    /* renamed from: f */
    public final ArrayList<SortTeamInfo> f92048f = new ArrayList<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactTeamBatchEditActivity$a */
    public class C24341a implements InterfaceC40499d<String> {
        public C24341a() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(String sortStr) {
            ContactTeamBatchEditActivity.this.m99477h5(sortStr);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable tr2) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ContactTeamBatchEditActivity$b */
    public class C24342b implements InterfaceC40498c<String> {
        public C24342b() {
        }

        /* renamed from: a */
        public String m99479a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            JSONArray jSONArray = new JSONArray();
            try {
                if (!C33960f.m137131g(ContactTeamBatchEditActivity.this.f92047e)) {
                    for (int i11 = 0; i11 < ContactTeamBatchEditActivity.this.f92047e.size(); i11++) {
                        String id2 = ((ContactsDepartmentInfo) ContactTeamBatchEditActivity.this.f92047e.get(i11)).getId();
                        double sort = ((ContactsDepartmentInfo) ContactTeamBatchEditActivity.this.f92047e.get(i11)).getSort();
                        for (int i12 = 0; i12 < ContactTeamBatchEditActivity.this.f92048f.size(); i12++) {
                            if (TextUtils.equals(id2, ((SortTeamInfo) ContactTeamBatchEditActivity.this.f92048f.get(i12)).getId()) && sort != ((SortTeamInfo) ContactTeamBatchEditActivity.this.f92048f.get(i12)).getSort()) {
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("deptId", id2);
                                jSONObject.put("sort", String.valueOf(sort));
                                jSONArray.put(jSONObject);
                            }
                        }
                    }
                }
                String string = jSONArray.toString();
                NBSRunnableInstrumentation.sufRunMethod(this);
                return string;
            } catch (JSONException e11) {
                RuntimeException runtimeException = new RuntimeException(e11);
                NBSRunnableInstrumentation.sufRunMethod(this);
                throw runtimeException;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ String doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            String strM99479a = m99479a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return strM99479a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactTeamBatchEditActivity$c */
    public class C24343c implements Observer<C32518b<TData<String>>> {
        /* renamed from: a */
        public static /* synthetic */ Object m99480a(C24343c c24343c) {
            for (int i11 = 0; i11 < ContactTeamBatchEditActivity.this.f92047e.size(); i11++) {
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) ContactTeamBatchEditActivity.this.f92047e.get(i11);
                String id2 = contactsDepartmentInfo.getId();
                double sort = contactsDepartmentInfo.getSort();
                for (int i12 = 0; i12 < ContactTeamBatchEditActivity.this.f92048f.size(); i12++) {
                    if (TextUtils.equals(id2, ((SortTeamInfo) ContactTeamBatchEditActivity.this.f92048f.get(i12)).getId()) && sort != ((SortTeamInfo) ContactTeamBatchEditActivity.this.f92048f.get(i12)).getSort()) {
                        C35187a.m139803v(ContactTeamBatchEditActivity.this.getApplicationContext()).m139808G(contactsDepartmentInfo);
                    }
                }
            }
            return null;
        }

        public C24343c() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<TData<String>> tDataApiResponse) {
            String str = "排序失败";
            if (tDataApiResponse.m132376g()) {
                TData<String> tData = tDataApiResponse.f125855c;
                if (tData == null) {
                    C6335d.m22919d().m23008u().mo22911w(ContactTeamBatchEditActivity.f92041g, "updateSort data == null");
                    ContactTeamBatchEditActivity.this.finish();
                    return;
                }
                if (tData.getResult() == 1) {
                    String msg = tData.getMsg();
                    if (!TextUtils.isEmpty(msg)) {
                        C6518a.m23606k(ContactTeamBatchEditActivity.this.getApplicationContext(), msg).m23623s();
                    }
                    C40496a.m164886b().mo31222a(new InterfaceC40498c() { // from class: com.chaoxing.study.contacts.ui.q
                        @Override // p985ud.InterfaceC40498c
                        public final Object doInBackground() {
                            return ContactTeamBatchEditActivity.C24343c.m99480a(this.f92953a);
                        }
                    }).execute();
                    SortTeamsData sortTeamsData = new SortTeamsData();
                    sortTeamsData.addAll(ContactTeamBatchEditActivity.this.f92047e);
                    DataHolder dataHolderM31238j = DataHolder.m31235r(ContactTeamBatchEditActivity.this, SortTeamsData.class).m31239k(sortTeamsData).m31238j(true);
                    Intent intent = new Intent();
                    intent.putExtra(ContactPersonFragment.f91791e3, dataHolderM31238j.m31237g());
                    ContactTeamBatchEditActivity.this.setResult(-1, intent);
                    ContactTeamBatchEditActivity.this.finish();
                    return;
                }
                String errorMsg = tData.getErrorMsg();
                if (!TextUtils.isEmpty(errorMsg)) {
                    str = errorMsg;
                }
                C6518a.m23606k(ContactTeamBatchEditActivity.this.getApplicationContext(), str).m23623s();
                ContactTeamBatchEditActivity.this.finish();
                return;
            }
            if (tDataApiResponse.m132373d()) {
                C6335d.m22919d().m23008u().mo22909i(ContactTeamBatchEditActivity.f92041g, "updateSort isError e:" + C41628a.m168537a(tDataApiResponse.f125856d));
                String message = tDataApiResponse.f125856d.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    str = message;
                }
                C6518a.m23606k(ContactTeamBatchEditActivity.this.getApplicationContext(), str).m23623s();
                ContactTeamBatchEditActivity.this.finish();
            }
        }
    }

    /* renamed from: b5 */
    public final boolean m99472b5(double data1, double data2) {
        return Math.abs(data2 - data1) < Math.pow(10.0d, -12.0d);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ContactTeamBatchEditActivity$d */
    public class C24344d implements Comparator<ContactsDepartmentInfo> {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactsDepartmentInfo lhs, ContactsDepartmentInfo rhs) {
            double sort = lhs.getSort();
            double sort2 = rhs.getSort();
            if (sort != sort2) {
                if (sort == 0.0d) {
                    return -1;
                }
                if (sort2 != 0.0d && sort < sort2) {
                    return -1;
                }
                return 1;
            }
            return 0;
        }
    }

    private void initView() {
        DragSortListView dragSortListView = (DragSortListView) findViewById(C24133R.id.listView);
        this.f92043a = dragSortListView;
        dragSortListView.setDragEnabled(true);
        this.f92043a.setDropListener(this);
        Button button = (Button) findViewById(C24133R.id.btnLeft);
        this.f92045c = button;
        button.setVisibility(0);
        this.f92045c.setOnClickListener(this);
        ((TextView) findViewById(C24133R.id.tvTitle)).setText(getString(C24133R.string.contact_team_sort));
        Button button2 = (Button) findViewById(C24133R.id.btnRight);
        this.f92046d = button2;
        button2.setTextColor(getResources().getColor(C24133R.color.gray_color));
        this.f92046d.setClickable(false);
        this.f92046d.setFocusable(false);
        this.f92046d.setOnClickListener(this);
        this.f92046d.setVisibility(8);
        this.f92046d.setText(getString(C24133R.string.ok_button));
    }

    @Override // com.mobeta.android.dslv.DragSortListView.InterfaceC29071j
    /* renamed from: U */
    public void mo27104U(int from, int to2) {
        if (from == to2) {
            return;
        }
        this.f92046d.setVisibility(0);
        this.f92046d.setTextColor(Color.parseColor("#0099ff"));
        this.f92046d.setClickable(true);
        this.f92046d.setFocusable(true);
        m99473c5(from, to2);
        this.f92044b.notifyDataSetChanged();
    }

    /* renamed from: a5 */
    public final boolean m99471a5() {
        double d11 = 1.0d;
        int i11 = 0;
        while (i11 < this.f92047e.size()) {
            double sort = this.f92047e.get(i11).getSort();
            if (sort == 0.0d || m99472b5(d11, sort)) {
                return true;
            }
            i11++;
            d11 = sort;
        }
        return false;
    }

    /* renamed from: f5 */
    public final void m99475f5() {
        Collections.sort(this.f92047e, f92042h);
    }

    /* renamed from: h5 */
    public final void m99477h5(String sortStr) {
        ((InterfaceC37553a) C32535s.m132434f("https://contactsyd.chaoxing.com/").m160426g(InterfaceC37553a.class)).m154410p(AccountManager.m97946E().m97969F().getPuid(), sortStr).observeForever(new C24343c());
    }

    /* renamed from: c5 */
    public final void m99473c5(int from, int to2) {
        C6335d.m22919d().m23008u().mo22909i(f92041g, " recordMoveTeams from= " + from + ", to= " + to2);
        if (from >= 0 && from < this.f92047e.size() && to2 >= 0 && to2 < this.f92047e.size()) {
            ContactsDepartmentInfo contactsDepartmentInfo = this.f92047e.get(from);
            ContactsDepartmentInfo contactsDepartmentInfo2 = this.f92047e.get(to2);
            ContactsDepartmentInfo contactsDepartmentInfo3 = null;
            if (from < to2) {
                if (to2 < this.f92047e.size() - 1) {
                    contactsDepartmentInfo3 = this.f92047e.get(to2 + 1);
                }
                if (contactsDepartmentInfo3 == null) {
                    contactsDepartmentInfo.setSort(contactsDepartmentInfo2.getSort() + 1.0d);
                } else {
                    contactsDepartmentInfo.setSort((contactsDepartmentInfo2.getSort() + contactsDepartmentInfo3.getSort()) / 2.0d);
                }
            } else {
                if (to2 > 0) {
                    contactsDepartmentInfo3 = this.f92047e.get(to2 - 1);
                }
                if (contactsDepartmentInfo3 == null) {
                    contactsDepartmentInfo.setSort(contactsDepartmentInfo2.getSort() / 2.0d);
                } else {
                    contactsDepartmentInfo.setSort((contactsDepartmentInfo2.getSort() + contactsDepartmentInfo3.getSort()) / 2.0d);
                }
            }
            m99475f5();
            if (m99471a5()) {
                m99474e5();
            }
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        NBSGestureInstrument.dispatchTouchEvent(motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    /* renamed from: e5 */
    public final void m99474e5() {
        C6335d.m22919d().m23008u().mo22909i(f92041g, " resort... ");
        int i11 = 0;
        while (i11 < this.f92047e.size()) {
            ContactsDepartmentInfo contactsDepartmentInfo = this.f92047e.get(i11);
            i11++;
            contactsDepartmentInfo.setSort(i11);
        }
    }

    /* renamed from: g5 */
    public final void m99476g5() {
        C40496a.m164886b().mo31222a(new C24342b()).mo31205b(new C24341a());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        NBSActionInstrumentation.onClickEventEnter(view);
        if (view == this.f92045c) {
            onBackPressed();
        } else if (view == this.f92046d) {
            m99476g5();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.library.app.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        DataHolder dataHolderM31229e;
        SortTeamsData sortTeamsData;
        NBSAppInstrumentation.activityCreateBeginIns(this);
        super.onCreate(savedInstanceState);
        setContentView(C24133R.layout.activity_contact_team_batch_edit);
        initView();
        Intent intent = getIntent();
        if (intent != null) {
            ArrayList arrayList = new ArrayList();
            String stringExtra = intent.getStringExtra(ContactPersonFragment.f91790d3);
            if (!TextUtils.isEmpty(stringExtra) && (dataHolderM31229e = DataHolder.m31229e(stringExtra, SortTeamsData.class)) != null && (sortTeamsData = (SortTeamsData) dataHolderM31229e.m31236f()) != null) {
                arrayList.addAll(sortTeamsData);
            }
            if (!C33960f.m137131g(arrayList)) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) it.next();
                    if (contactsDepartmentInfo != null && !TextUtils.equals(contactsDepartmentInfo.getFid(), "-1000")) {
                        this.f92047e.add(contactsDepartmentInfo);
                        SortTeamInfo sortTeamInfo = new SortTeamInfo();
                        sortTeamInfo.setId(contactsDepartmentInfo.getId());
                        sortTeamInfo.setSort(contactsDepartmentInfo.getSort());
                        this.f92048f.add(sortTeamInfo);
                    }
                }
                if (m99471a5()) {
                    m99474e5();
                }
            }
        }
        C24491r c24491r = new C24491r(getApplicationContext(), this.f92047e);
        this.f92044b = c24491r;
        this.f92043a.setAdapter((ListAdapter) c24491r);
        this.f92044b.notifyDataSetChanged();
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
