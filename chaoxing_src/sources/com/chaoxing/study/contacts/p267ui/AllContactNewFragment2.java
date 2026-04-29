package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0162b;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bf.C2964q;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.common.C10882d;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.study.account.InterfaceC24110v;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.bean.C24154a;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.p267ui.C24473g0;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.contacts.widget.DeptItemHomeView;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.SelSearchPersonView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import is.C34957c;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p584ft.C33147g;
import p693js.C35188b;
import p790ns.C38006a;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class AllContactNewFragment2 extends ContactPersonFragment implements C24473g0.b {

    /* renamed from: V3 */
    public static final String f91441V3 = "AllContactNewFragment2";

    /* renamed from: W3 */
    public static int f91442W3 = 11;

    /* renamed from: X3 */
    public static final int f91443X3 = 23;

    /* renamed from: Y3 */
    public static final int f91444Y3 = 255;

    /* renamed from: Z3 */
    public static final int f91445Z3 = 254;

    /* renamed from: a4 */
    public static final int f91446a4 = 7;

    /* renamed from: b4 */
    public static final int f91447b4 = 22;

    /* renamed from: A3 */
    public List<MultipleUnitsInfo> f91448A3;

    /* renamed from: B3 */
    public View f91449B3;

    /* renamed from: C3 */
    public View f91450C3;

    /* renamed from: D3 */
    public DeptItemHomeView f91451D3;

    /* renamed from: E3 */
    public int f91452E3;

    /* renamed from: F3 */
    public int f91453F3;

    /* renamed from: G3 */
    public int f91454G3;

    /* renamed from: H3 */
    public ArrayList<ConversationInfo> f91455H3;

    /* renamed from: I3 */
    public TextView f91456I3;

    /* renamed from: J3 */
    public TextView f91457J3;

    /* renamed from: K3 */
    public List<String> f91458K3;

    /* renamed from: N3 */
    public CheckBox f91461N3;

    /* renamed from: O3 */
    public View f91462O3;

    /* renamed from: P3 */
    public LoaderManager f91463P3;

    /* renamed from: Q3 */
    public String f91464Q3;

    /* renamed from: R3 */
    public C24207u f91465R3;

    /* renamed from: S3 */
    public PersonGroup f91466S3;

    /* renamed from: p3 */
    public ViewGroup f91469p3;

    /* renamed from: q3 */
    public View f91470q3;

    /* renamed from: r3 */
    public View f91471r3;

    /* renamed from: s3 */
    public SelSearchPersonView f91472s3;

    /* renamed from: t3 */
    public int f91473t3;

    /* renamed from: u3 */
    public Group f91474u3;

    /* renamed from: v3 */
    public String f91475v3;

    /* renamed from: w3 */
    public String f91476w3;

    /* renamed from: x3 */
    public int f91477x3;

    /* renamed from: y3 */
    public boolean f91478y3;

    /* renamed from: z3 */
    public C24473g0 f91479z3;

    /* renamed from: L3 */
    public boolean f91459L3 = true;

    /* renamed from: M3 */
    public final int f91460M3 = 12001;

    /* renamed from: T3 */
    public boolean f91467T3 = false;

    /* renamed from: U3 */
    public boolean f91468U3 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$a */
    public class C24224a implements InterfaceC40499d<List<MultipleUnitsInfo>> {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC24110v f91480a;

        public C24224a(final InterfaceC24110v val$operable) {
            this.f91480a = val$operable;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<MultipleUnitsInfo> multipleUnitsInfos) {
            AllContactNewFragment2.this.f91448A3 = multipleUnitsInfos;
            AllContactNewFragment2.this.f91469p3.removeAllViews();
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
            AllContactNewFragment2.this.f91469p3.addView(AllContactNewFragment2.this.f91472s3, layoutParams);
            AllContactNewFragment2 allContactNewFragment2 = AllContactNewFragment2.this;
            allContactNewFragment2.f91449B3 = LayoutInflater.from(allContactNewFragment2.f91875b0).inflate(C24133R.layout.item_dept_group, (ViewGroup) null);
            TextView textView = (TextView) AllContactNewFragment2.this.f91449B3.findViewById(C24133R.id.tv_label);
            textView.setText(AllContactNewFragment2.this.mo98915Vb(C24133R.string.pcenter_notes_group_addmember_organization));
            textView.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.icon_receiver_structure14, 0, 0, 0);
            textView.setCompoundDrawablePadding((int) C6514d.m23592a(AllContactNewFragment2.this.f91875b0, 5.0f));
            if (AllContactNewFragment2.this.f91448A3 != null && AllContactNewFragment2.this.f91448A3.size() > 0) {
                AllContactNewFragment2.this.f91469p3.addView(AllContactNewFragment2.this.f91449B3);
            }
            if (AllContactNewFragment2.this.f91448A3 != null && AllContactNewFragment2.this.f91448A3.size() > 0) {
                for (int i11 = 0; i11 < AllContactNewFragment2.this.f91448A3.size(); i11++) {
                    AllContactNewFragment2 allContactNewFragment22 = AllContactNewFragment2.this;
                    AllContactNewFragment2.this.f91469p3.addView(allContactNewFragment22.m98987Ud(((MultipleUnitsInfo) allContactNewFragment22.f91448A3.get(i11)).getName(), ((MultipleUnitsInfo) AllContactNewFragment2.this.f91448A3.get(i11)).getFid(), ((MultipleUnitsInfo) AllContactNewFragment2.this.f91448A3.get(i11)).getType()), layoutParams);
                }
            }
            InterfaceC24110v interfaceC24110v = this.f91480a;
            if (interfaceC24110v != null) {
                interfaceC24110v.mo30046a();
            }
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$b */
    public class C24225b implements InterfaceC40498c<List<MultipleUnitsInfo>> {
        public C24225b() {
        }

        /* renamed from: a */
        public List<MultipleUnitsInfo> m99006a() {
            List<MultipleUnitsInfo> listM139835j;
            NBSRunnableInstrumentation.preRunMethod(this);
            boolean zM99410nc = AllContactNewFragment2.this.m99410nc();
            C6335d.m22919d().m23008u().mo22909i(AllContactNewFragment2.f91441V3, "initViewGroup isFromChatAddMember= " + zM99410nc);
            if (zM99410nc) {
                listM139835j = C24184c.m98451m(AllContactNewFragment2.this.f91875b0).m98464h();
            } else {
                listM139835j = C35188b.m139832k(AllContactNewFragment2.this.getContext()).m139835j();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM139835j;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<MultipleUnitsInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<MultipleUnitsInfo> listM99006a = m99006a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM99006a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$c */
    public class ViewOnClickListenerC24226c implements View.OnClickListener {
        public ViewOnClickListenerC24226c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            AllContactNewFragment2.this.m98980Md((DeptItemHomeView) v11);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$d */
    public class C24227d implements InterfaceC24110v {
        public C24227d() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            AllContactNewFragment2 allContactNewFragment2 = AllContactNewFragment2.this;
            allContactNewFragment2.f91883e.addHeaderView(allContactNewFragment2.f91469p3);
            AllContactNewFragment2.this.m98978Jd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$e */
    public class C24228e extends C26058b {
        public C24228e() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AllContactNewFragment2.this.f91889g.setVisibility(8);
            AllContactNewFragment2.this.mo98947Hb(1);
            AllContactNewFragment2.this.mo98919od(true);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            super.onPreExecute();
            AllContactNewFragment2.this.f91889g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$f */
    public class C24229f implements InterfaceC24110v {
        public C24229f() {
        }

        @Override // com.chaoxing.study.account.InterfaceC24110v
        /* renamed from: a */
        public void mo30046a() {
            if (AllContactNewFragment2.this.f91469p3 != null && AllContactNewFragment2.this.f91448A3 != null && AllContactNewFragment2.this.f91448A3.size() > 0) {
                AllContactNewFragment2 allContactNewFragment2 = AllContactNewFragment2.this;
                allContactNewFragment2.f91883e.removeHeaderView(allContactNewFragment2.f91469p3);
                AllContactNewFragment2 allContactNewFragment22 = AllContactNewFragment2.this;
                allContactNewFragment22.f91883e.addHeaderView(allContactNewFragment22.f91469p3);
            }
            AllContactNewFragment2.this.m98978Jd();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$g */
    public class C24230g implements Comparator<ContactPersonInfo> {
        public C24230g() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo o12, ContactPersonInfo o22) {
            if (o12 == null || TextUtils.isEmpty(o12.getPuid()) || o22 == null || TextUtils.isEmpty(o22.getPuid())) {
                return 0;
            }
            return o12.getPuid().compareTo(o22.getPuid());
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$h */
    public class C24231h extends C26058b {
        public C24231h() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AllContactNewFragment2.this.f91889g.setVisibility(8);
            if (((Integer) obj).intValue() == 1) {
                AllContactNewFragment2.this.f91875b0.setResult(-1);
                AllContactNewFragment2.this.f91875b0.finish();
                return;
            }
            AllContactNewFragment2.this.f91840N.setClickable(true);
            if (!AllContactNewFragment2.this.m98991Yd() || AllContactNewFragment2.this.f91457J3 == null) {
                return;
            }
            AllContactNewFragment2.this.f91457J3.setClickable(true);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AllContactNewFragment2.this.f91889g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$i */
    public class C24232i implements InterfaceC26057a {
        public C24232i() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            AllContactNewFragment2.this.f91889g.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                AllContactNewFragment2.this.f91875b0.setResult(-1);
                AllContactNewFragment2.this.f91875b0.finish();
            } else {
                String errorMsg = tDataList.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，添加个人失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(AllContactNewFragment2.this.f91875b0, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            AllContactNewFragment2.this.f91889g.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$j */
    public final class C24233j implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f91490a;

        public C24233j(HashMap<String, String> fieldsMap) {
            this.f91490a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            AllContactNewFragment2.this.f91463P3.destroyLoader(23);
            AllContactNewFragment2.this.f91889g.setVisibility(8);
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    if (C26117w.m106865q(strOptString)) {
                        return;
                    }
                    C6518a.m23606k(AllContactNewFragment2.this.f91875b0, strOptString).m23623s();
                    return;
                }
                String strOptString2 = jSONObject.optString("msg");
                if (!C26117w.m106865q(strOptString2)) {
                    C6518a.m23606k(AllContactNewFragment2.this.f91875b0, strOptString2).m23623s();
                }
                if (!AllContactNewFragment2.this.f91478y3) {
                    AllContactNewFragment2.this.f91875b0.setResult(-1);
                }
                AllContactNewFragment2.this.f91875b0.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                FragmentActivity fragmentActivity = AllContactNewFragment2.this.f91875b0;
                C6518a.m23606k(fragmentActivity, C26119y.m106895L(fragmentActivity, e11)).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 23) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f91490a);
            return new DataLoader(AllContactNewFragment2.this.f91875b0, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.AllContactNewFragment2$k */
    public class C24234k implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C24234k() {
        }

        public /* synthetic */ C24234k(AllContactNewFragment2 allContactNewFragment2, C24224a c24224a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            AllContactNewFragment2.this.f91463P3.destroyLoader(22);
            AllContactNewFragment2.this.f91889g.setVisibility(8);
            if (data.getResult() == 1) {
                C24169d c24169d = AllContactNewFragment2.this.f91855U;
                if (c24169d != null) {
                    c24169d.m98365h0(null);
                }
                BuildPersonActivity.f91652H = true;
                BuildPersonActivity.f91653I = true;
                AllContactNewFragment2.this.f91875b0.finish();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = data.getErrorMsg();
            }
            if (C26117w.m106865q(msg)) {
                msg = "抱歉，添加联系人失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(AllContactNewFragment2.this.f91875b0, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 22) {
                return new DepDataLoader(AllContactNewFragment2.this.f91875b0, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: Kd */
    private void m98965Kd() {
        this.f91847Q.setVisibility(0);
    }

    /* renamed from: Qd */
    private JSONObject m98967Qd(ContactPersonInfo person) {
        if (person == null || C26117w.m106865q(person.getPuid())) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", person.getPuid());
            jSONObject.put(C13436b.f46171h, person.getUname());
            jSONObject.put("name", person.getName());
            jSONObject.put("email", person.getEmail());
            jSONObject.put("phone", person.getPhone());
            return jSONObject;
        } catch (Exception e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: ae */
    public static AllContactNewFragment2 m98968ae(Bundle args) {
        AllContactNewFragment2 allContactNewFragment2 = new AllContactNewFragment2();
        allContactNewFragment2.setArguments(args);
        return allContactNewFragment2;
    }

    /* renamed from: je */
    private void m98969je() {
        if (this.f91885e2.getPersonList(11).isEmpty() || this.f91867Y0 == 5) {
            this.f91472s3.f93338a.setVisibility(8);
        } else {
            this.f91472s3.f93338a.setVisibility(0);
        }
        this.f91479z3.notifyDataSetChanged();
        m98965Kd();
    }

    /* renamed from: vd */
    public static /* synthetic */ void m98973vd(AllContactNewFragment2 allContactNewFragment2, List list, CompoundButton compoundButton, boolean z11) {
        if (!z11) {
            List<String> list2 = allContactNewFragment2.f91458K3;
            if (list2 != null) {
                list2.clear();
            }
        } else if (allContactNewFragment2.f91459L3) {
            allContactNewFragment2.f91458K3 = list;
        }
        allContactNewFragment2.m98996de();
    }

    /* renamed from: Jd */
    public final void m98978Jd() {
        View view = this.f91471r3;
        if (view == null || !this.f91846P1) {
            return;
        }
        this.f91883e.removeHeaderView(view);
        this.f91883e.addHeaderView(this.f91471r3);
    }

    /* renamed from: Ld */
    public final void m98979Ld() {
        ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
        if (personList == null || personList.isEmpty() || TextUtils.isEmpty(this.f91476w3)) {
            return;
        }
        ContactPersonInfo contactPersonInfo = personList.get(0);
        if (contactPersonInfo.getCata() == 1 || contactPersonInfo.getCata() == 16) {
            this.f91478y3 = false;
        }
    }

    /* renamed from: Md */
    public final void m98980Md(DeptItemHomeView deptItemView) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        if (deptItemView == this.f91451D3) {
            arguments.remove(C10883e.f36847c);
            if (this.f91453F3 == 0) {
                arguments.putBoolean("choiceModel", false);
            } else {
                arguments.putBoolean("choiceModel", true);
            }
            arguments.putBoolean("onlyChoicePerson", false);
            ArrayList<ConversationInfo> arrayList = this.f91455H3;
            if (arrayList != null && !arrayList.isEmpty()) {
                arguments.putParcelableArrayList("selectedItems", this.f91455H3);
            }
            arguments.putParcelableArrayList("selectedPersonItems", this.f91885e2.getPersonList(11));
            arguments.putString("title", mo98915Vb(C24133R.string.pcenter_notes_group_addmember_MyGrouChatme));
            arguments.putInt(C10883e.f36843a, C10883e.f36822F);
            C40307a.m163710d().mo63243d(this.f91875b0, this, arguments, 7);
        }
    }

    /* renamed from: Nd */
    public final void m98981Nd(DeptItemView deptItemView, String fid, String type) {
        if (C33147g.m134601b(500L)) {
            return;
        }
        if (!fid.equals("-1")) {
            if (!m99410nc()) {
                m98992Zd(deptItemView, fid);
                return;
            }
            C6335d.m22919d().m23008u().mo22909i(f91441V3, "clickHeaderItem isFromChatAddMember ...");
            AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(fid, 3);
            if (allowConfigM98474t != null) {
                m98982Od(allowConfigM98474t.getContacts(), allowConfigM98474t.getStructure(), deptItemView, fid, type);
                return;
            } else {
                m98992Zd(deptItemView, fid);
                return;
            }
        }
        Bundle arguments = getArguments();
        Bundle bundle = arguments == null ? new Bundle() : new Bundle(arguments);
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
        if (this.f91867Y0 == 5) {
            bundle.putBoolean("choiceModel", true);
        }
        C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
    }

    /* renamed from: Od */
    public final void m98982Od(int configContact, int configStructure, DeptItemView deptItemView, String fid, String type) {
        if (TextUtils.equals(fid, C10882d.f36811a)) {
            m98992Zd(deptItemView, fid);
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91441V3, "clickHeaderItem configContact-" + configContact + ",configStructure-" + configStructure);
        if (TextUtils.equals(type, "1") && configContact == 1) {
            m98992Zd(deptItemView, fid);
            return;
        }
        if (TextUtils.equals(type, "2") && configStructure == 1) {
            m98994be(deptItemView, fid);
            return;
        }
        if (TextUtils.equals(type, "3")) {
            if (configContact == 1 && configStructure == 1) {
                m98997ee(deptItemView, fid);
            } else if (configContact == 1) {
                m98992Zd(deptItemView, fid);
            } else if (configStructure == 1) {
                m98994be(deptItemView, fid);
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24473g0.b
    /* renamed from: P */
    public void mo98983P(Object item) {
        if (item == null) {
            return;
        }
        if (item instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) item;
            SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj = this.f91885e2.list_dept;
            if (arrayListObj != null && arrayListObj.size() > 0) {
                int i11 = 0;
                while (true) {
                    if (i11 >= this.f91885e2.list_dept.size()) {
                        break;
                    }
                    ContactsDepartmentInfo contactsDepartmentInfo = this.f91885e2.list_dept.get(i11);
                    if (contactsDepartmentInfo == null || TextUtils.isEmpty(contactsDepartmentInfo.getId()) || TextUtils.isEmpty(contactPersonInfo.getDeptID())) {
                        if (TextUtils.equals(contactPersonInfo.getName(), contactsDepartmentInfo.getName())) {
                            this.f91916p.remove(contactsDepartmentInfo);
                            break;
                        }
                        i11++;
                    } else {
                        if (TextUtils.equals(contactPersonInfo.getDeptID(), this.f91885e2.list_dept.get(i11).getId())) {
                            this.f91885e2.list_dept.remove(contactsDepartmentInfo);
                            break;
                        }
                        i11++;
                    }
                }
            }
            for (String str : this.f91857V.m100135d().keySet()) {
                if (TextUtils.equals(str, contactPersonInfo.getName())) {
                    this.f91857V.m100135d().get(str).m100243a(true);
                    this.f91857V.notifyDataSetChanged();
                }
            }
        }
        this.f91885e2.removeItem(item);
        m98969je();
        mo99003pd();
    }

    /* renamed from: Rd */
    public final void m98984Rd() {
        C38006a.m156582d(this.f91885e2.getPersonList(11), 10000);
        AddCourseStudentDialogActivity.m98875e5(this.f91875b0, this.f91475v3, this.f91476w3, this.f91478y3, this.f91477x3, 254);
    }

    /* renamed from: Sd */
    public final void m98985Sd(ArrayList<ContactPersonInfo> personList) {
        if (this.f91862W1 == 1) {
            ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
            arrayList.addAll(this.f91916p);
            if ((personList == null || personList.isEmpty()) && arrayList.isEmpty()) {
                C6335d.m22919d().m23008u().mo22911w(f91441V3, "gotoGroupInviteActivity exits 1nodata---return---");
                return;
            }
            C38006a.m156581c(this.f91885e2.getPersonList(11));
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedDept", arrayList);
            this.f91875b0.setResult(-1, intent);
            this.f91875b0.finish();
            return;
        }
        if (this.f91474u3 == null) {
            C6335d.m22919d().m23008u().mo22909i(f91441V3, "gotoGroupInviteActivity mGroup empty,return");
            return;
        }
        ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
        arrayList2.addAll(this.f91916p);
        arrayList2.addAll(this.f91885e2.list_dept);
        if ((personList == null || personList.isEmpty()) && arrayList2.isEmpty()) {
            C6335d.m22919d().m23008u().mo22911w(f91441V3, "gotoGroupInviteActivity exits empty data---return---");
            return;
        }
        C38006a.m156582d(personList, 10000);
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("selectedDept", arrayList2);
        bundle.putParcelable(CreateTopicActivityNew.f51311b1, this.f91474u3);
        C40307a.m163717k().mo63314c(getActivity(), this, bundle, 255);
    }

    /* renamed from: Td */
    public final DeptItemHomeView m98986Td(LayoutInflater inflater, String text) {
        DeptItemHomeView deptItemHomeView = (DeptItemHomeView) inflater.inflate(C24133R.layout.item_contacts_new_allmode, (ViewGroup) null);
        deptItemHomeView.m100240e(false, false, false);
        deptItemHomeView.setOnClickListener(new ViewOnClickListenerC24226c());
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemHomeView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemHomeView;
    }

    /* renamed from: Vd */
    public final LinearLayout m98988Vd() {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        return linearLayout;
    }

    /* renamed from: Wd */
    public final LinearLayout m98989Wd(LayoutInflater inflater, boolean isAdd) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        this.f91451D3 = m98986Td(inflater, mo98915Vb(C24133R.string.pcenter_notes_group_addmember_MyGrouChatme));
        linearLayout.addView(LayoutInflater.from(this.f91875b0).inflate(C24133R.layout.item_dept_chat_group, (ViewGroup) null), new LinearLayout.LayoutParams(-1, -2));
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.setMargins(0, 0, 0, (int) C6514d.m23592a(this.f91875b0, 20.0f));
        linearLayout.addView(this.f91451D3, layoutParams);
        return linearLayout;
    }

    /* renamed from: Yd */
    public boolean m98991Yd() {
        return this.f91910n && this.f91940x == 2 && this.f91907m && !TextUtils.isEmpty(this.f91943y);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: bd */
    public void mo98916bd(boolean isShow) {
        this.f91836L.setVisibility(8);
        if (isShow) {
            int i11 = this.f91818F;
            if (i11 == C10883e.f36871o || i11 == C10883e.f36867m || i11 == C10883e.f36869n) {
                this.f91847Q.setVisibility(8);
                return;
            }
            if (!this.f91907m) {
                this.f91847Q.setVisibility(0);
                this.f91847Q.setCompoundDrawablesWithIntrinsicBounds(0, 0, C25727R.drawable.icon_group_add, 0);
            } else {
                if (!this.f91937w) {
                    this.f91847Q.setVisibility(0);
                    return;
                }
                ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
                if (personList == null || personList.size() <= 0) {
                    this.f91847Q.setVisibility(8);
                } else {
                    this.f91847Q.setVisibility(0);
                }
            }
        }
    }

    /* renamed from: be */
    public final void m98994be(DeptItemView deptItemView, String str) {
        Bundle bundle = new Bundle();
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.putInt(C10883e.f36847c, C10883e.f36889x);
        bundle.putInt("newTeamDept", 2);
        bundle.putString("from", "addGroupMember");
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        C38006a.m156581c(this.f91885e2.getPersonList(0));
        bundle.putBoolean("onlyChoicePerson", true);
        bundle.putInt("functionalDept", 0);
        bundle.putInt("fromType", 0);
        bundle.putInt("mFrom", this.f91818F);
        bundle.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        bundle.putInt("isShowSelAll", C24154a.f90772n ? 1 : 0);
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", str);
        bundle.putString(Constants.KEY_SERVICE_ID, this.f91839M1);
        bundle.putInt("chatSign", this.f91940x);
        bundle.putString("imGroupId", this.f91943y);
        bundle.putBoolean("classChat", this.f91468U3);
        C8107h.m31050e(this, ChooseAllContactPersonnelFragment.class, bundle, 1);
    }

    /* renamed from: ce */
    public final ArrayList<ContactPersonInfo> m98995ce(List<ContactPersonInfo> users) {
        TreeSet treeSet = new TreeSet(new C24230g());
        treeSet.addAll(users);
        return new ArrayList<>(treeSet);
    }

    /* renamed from: de */
    public final void m98996de() {
        if (this.f91458K3 == null) {
            this.f91456I3.setText("已选0条");
            return;
        }
        C6335d.m22919d().m23008u().mo22909i(f91441V3, "setSelectChatMessageText = " + this.f91458K3.size());
        this.f91456I3.setText("已选" + this.f91458K3.size() + "条");
    }

    /* renamed from: fe */
    public final void m98998fe(String content) {
        ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
        if (personList == null || personList.isEmpty() || TextUtils.isEmpty(this.f91476w3)) {
            return;
        }
        this.f91463P3.destroyLoader(23);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<ContactPersonInfo> it = personList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM98967Qd = m98967Qd(it.next());
                if (jSONObjectM98967Qd != null) {
                    jSONArray.put(jSONObjectM98967Qd);
                }
            }
            ContactPersonInfo contactPersonInfo = personList.get(0);
            if (contactPersonInfo.getCata() == 1 || contactPersonInfo.getCata() == 16) {
                this.f91478y3 = false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            String string = jSONObject.toString();
            HashMap map = new HashMap();
            map.put("classId", this.f91475v3);
            map.put("courseId", this.f91476w3);
            map.put("memberType", this.f91477x3 + "");
            map.put("needVerification", this.f91478y3 + "");
            if (this.f91478y3) {
                map.put(RemoteMessageConst.MessageBody.MSG_CONTENT, content);
            }
            map.put("memberInfo", string);
            String strM87060g = this.f91478y3 ? C21883s.m87060g() : C21883s.m87045f();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87060g);
            this.f91889g.setVisibility(0);
            this.f91463P3.initLoader(23, bundle, new C24233j(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ge */
    public void m98999ge(List<ContactPersonInfo> list_person) {
        if (this.f91467T3) {
            C38006a.m156581c((ArrayList) list_person);
            this.f91875b0.setResult(-1);
            this.f91875b0.finish();
        } else {
            this.f91465R3.m98841x(this.f91466S3.getName(), this.f91466S3.getId() + "", list_person, new C24232i());
        }
    }

    /* renamed from: he */
    public void m99000he(List<ContactPersonInfo> list_person) {
        this.f91463P3.destroyLoader(22);
        this.f91889g.setVisibility(0);
        Bundle bundle = new Bundle();
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        for (ContactPersonInfo contactPersonInfo : list_person) {
            if (contactPersonInfo.getType() != 4) {
                sb2.append(contactPersonInfo.getUid());
                sb2.append(",");
            }
            sb3.append(contactPersonInfo.getPuid());
            sb3.append(",");
        }
        String strSubstring = sb2.length() > 0 ? sb2.toString().substring(0, sb2.length() - 1) : "";
        String strSubstring2 = sb3.length() > 0 ? sb3.toString().substring(0, sb3.length() - 1) : "";
        map.put("uids", strSubstring);
        map.put("puids", strSubstring2);
        if (this.f91464Q3 == null) {
            this.f91464Q3 = "";
        }
        bundle.putString("url", C21883s.m86595A(this.f91464Q3));
        bundle.putSerializable("fieldsMap", map);
        this.f91463P3.initLoader(22, bundle, new C24234k(this, null));
    }

    /* renamed from: ie */
    public final void m99001ie(int selCount) {
        TextView textView = this.f91457J3;
        if (textView != null) {
            if (selCount == 0) {
                textView.setBackgroundResource(C24133R.drawable.btn_blue_b2e0ff);
                this.f91457J3.setText("立即邀请");
            } else {
                textView.setBackgroundResource(C25727R.drawable.btn_blue_normal_xml);
                this.f91457J3.setText("立即邀请(" + selCount + ")");
            }
            this.f91457J3.setClickable(selCount > 0);
        }
        View view = this.f91462O3;
        if (view != null) {
            view.setVisibility(selCount <= 0 ? 8 : 0);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: od */
    public void mo98919od(boolean init) {
        this.f91889g.setVisibility(0);
        super.mo98919od(init);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (this.f91818F == C10883e.f36871o) {
            this.f91875b0.setResult(-1, data);
            this.f91875b0.finish();
            return;
        }
        if (requestCode == 255 || requestCode == 254) {
            if (resultCode == -1) {
                this.f91875b0.setResult(-1);
                this.f91875b0.finish();
                return;
            }
            return;
        }
        if (requestCode == 1 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra == null) {
                parcelableArrayListExtra = C38006a.m156580b(true);
            }
            ArrayList<? extends Parcelable> parcelableArrayListExtra2 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra != null && parcelableArrayListExtra.size() > 0) {
                this.f91885e2.list_person.clear();
                this.f91885e2.addPersonList(parcelableArrayListExtra, 11);
            }
            if (parcelableArrayListExtra2 != null && parcelableArrayListExtra2.size() > 0) {
                this.f91885e2.list_dept.clear();
                this.f91885e2.list_dept.addAll(parcelableArrayListExtra2);
                SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj = this.f91885e2.list_dept;
                if (arrayListObj != null && arrayListObj.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < this.f91885e2.list_dept.size(); i11++) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setPic("");
                        contactPersonInfo.setDeptID(this.f91885e2.list_dept.get(i11).getId());
                        contactPersonInfo.setName(this.f91885e2.list_dept.get(i11).getName());
                        arrayList.add(contactPersonInfo);
                    }
                    if (arrayList.size() > 0) {
                        this.f91885e2.addPersonList(arrayList, 11);
                    }
                }
            }
            if (this.f91867Y0 != 5) {
                m98969je();
                return;
            }
            Intent intent = new Intent();
            intent.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra2);
            this.f91875b0.setResult(-1, intent);
            this.f91875b0.finish();
            return;
        }
        if (requestCode == 2 && resultCode == -1 && data != null) {
            ArrayList<ContactPersonInfo> parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
            if (parcelableArrayListExtra3 == null) {
                parcelableArrayListExtra3 = C38006a.m156580b(true);
            }
            ArrayList<? extends Parcelable> parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedDeptItems");
            if (parcelableArrayListExtra3 != null && parcelableArrayListExtra3.size() > 0) {
                this.f91885e2.list_person.clear();
                this.f91885e2.addPersonList(parcelableArrayListExtra3, 11);
                if (parcelableArrayListExtra4 != null && parcelableArrayListExtra4.size() > 0 && this.f91887f1 != f91442W3) {
                    this.f91885e2.list_dept.clear();
                    this.f91885e2.list_dept.addAll(parcelableArrayListExtra4);
                }
            }
            if (this.f91867Y0 != 5) {
                m98969je();
                return;
            }
            Intent intent2 = new Intent();
            intent2.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra4);
            this.f91875b0.setResult(-1, intent2);
            this.f91875b0.finish();
            return;
        }
        if (requestCode != 7 || resultCode != -1 || data == null) {
            if (requestCode == 12001 && resultCode == -1 && data != null) {
                ArrayList<String> stringArrayListExtra = data.getStringArrayListExtra("selectedMessage");
                this.f91458K3 = stringArrayListExtra;
                this.f91459L3 = false;
                if (stringArrayListExtra != null) {
                    this.f91461N3.setChecked(!stringArrayListExtra.isEmpty());
                } else {
                    this.f91461N3.setChecked(false);
                }
                m98996de();
                return;
            }
            return;
        }
        ArrayList parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
        ArrayList parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedPersonItems");
        if (parcelableArrayListExtra6 != null && parcelableArrayListExtra6.size() > 0) {
            this.f91885e2.list_person.clear();
            this.f91885e2.addPersonList(parcelableArrayListExtra6, 11);
        }
        if (parcelableArrayListExtra5 != null && parcelableArrayListExtra5.size() > 0) {
            ArrayList<ConversationInfo> arrayList2 = this.f91455H3;
            if (arrayList2 != null) {
                arrayList2.addAll(parcelableArrayListExtra5);
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.clear();
            Iterator it = parcelableArrayListExtra5.iterator();
            while (it.hasNext()) {
                ConversationInfo conversationInfo = (ConversationInfo) it.next();
                AttChatGroup attChatGroup = new AttChatGroup();
                if (conversationInfo.getId() != null && conversationInfo.getId().length() != 0) {
                    attChatGroup.setGroupId(conversationInfo.getId());
                }
                if (conversationInfo.getTitle() != null && conversationInfo.getTitle().length() != 0) {
                    attChatGroup.setGroupName(conversationInfo.getTitle());
                }
                if (conversationInfo.getListPic() != null && !conversationInfo.getListPic().isEmpty()) {
                    attChatGroup.setListPic(new ArrayList<>(conversationInfo.getListPic()));
                }
                this.f91885e2.list_chat_group.add((SelPersonInfo.ArrayListObj<AttChatGroup>) attChatGroup);
                ContactPersonInfo contactPersonInfo2 = new ContactPersonInfo();
                contactPersonInfo2.setPic("");
                contactPersonInfo2.setName(attChatGroup.getGroupName());
                arrayList3.add(contactPersonInfo2);
            }
            this.f91885e2.addPersonList(arrayList3, 11);
        }
        m98969je();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: pd */
    public void mo99003pd() {
        Button button;
        ArrayList<ContactPersonInfo> arrayList = this.f91913o;
        if (arrayList == null) {
            return;
        }
        int size = arrayList.size() + this.f91885e2.list_dept.size();
        if (this.f91907m) {
            Button button2 = this.f91840N;
            if (button2 != null) {
                mo99004tb(this.f91916p, size, button2);
            }
            if (this.f91916p == null || ContactPersonFragment.f91795i3 != 0) {
                return;
            }
            m98969je();
            return;
        }
        if (this.f91887f1 != f91442W3 || (button = this.f91847Q) == null) {
            return;
        }
        button.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        Button button3 = this.f91847Q;
        this.f91840N = button3;
        mo99004tb(this.f91916p, size, button3);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: tb */
    public void mo99004tb(ArrayList<ContactsDepartmentInfo> selectedDeptItems, int num, Button btnRight) {
        int i11;
        if (this.f91907m && !this.f91937w && (i11 = this.f91818F) != C10883e.f36863k && i11 != C10883e.f36869n && (selectedDeptItems.size() > 0 || num > 0)) {
            num += selectedDeptItems.size();
        }
        InterfaceC0162b interfaceC0162b = this.f91878c0;
        if (interfaceC0162b != null) {
            interfaceC0162b.mo913k4(num);
        } else {
            m99002ke(this.f91875b0, btnRight, num);
        }
    }

    /* renamed from: Pd */
    private void m98966Pd() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("imGroupId");
        } else {
            string = null;
        }
        C40307a.m163710d().mo63247h(getContext(), this.f91885e2, string, this.f91468U3, this.f91458K3, new C24231h());
        C38006a.m156583e();
    }

    /* renamed from: sd */
    public static /* synthetic */ void m98970sd(AllContactNewFragment2 allContactNewFragment2, View view) {
        allContactNewFragment2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        allContactNewFragment2.m98966Pd();
        allContactNewFragment2.f91457J3.setClickable(false);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: td */
    public static /* synthetic */ void m98971td(AllContactNewFragment2 allContactNewFragment2, String str, String str2, View view) {
        allContactNewFragment2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        allContactNewFragment2.m98981Nd((DeptItemView) view, str, str2);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: ud */
    public static /* synthetic */ void m98972ud(AllContactNewFragment2 allContactNewFragment2, View view) {
        allContactNewFragment2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        C34957c.m138837f().m138838a(allContactNewFragment2, allContactNewFragment2.f91943y, allContactNewFragment2.f91458K3, 12001);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: wd */
    public static /* synthetic */ void m98974wd(AllContactNewFragment2 allContactNewFragment2, View view) {
        allContactNewFragment2.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        int i11 = 0;
        if (allContactNewFragment2.f91940x == 2) {
            allContactNewFragment2.f91840N.setClickable(false);
            allContactNewFragment2.m98966Pd();
        } else if (allContactNewFragment2.f91887f1 == f91442W3) {
            Intent intent = new Intent();
            ArrayList arrayList = new ArrayList();
            ArrayList<ContactPersonInfo> arrayList2 = allContactNewFragment2.f91913o;
            if (arrayList2 != null && arrayList2.size() > 0) {
                while (i11 < allContactNewFragment2.f91913o.size()) {
                    if (!TextUtils.isEmpty(allContactNewFragment2.f91913o.get(i11).getPuid()) || !TextUtils.isEmpty(allContactNewFragment2.f91913o.get(i11).getUid())) {
                        arrayList.add(allContactNewFragment2.f91913o.get(i11));
                    }
                    i11++;
                }
            }
            C38006a.m156581c(arrayList);
            ArrayList<ContactsDepartmentInfo> arrayList3 = allContactNewFragment2.f91916p;
            if (arrayList3 != null && arrayList3.size() > 0) {
                allContactNewFragment2.f91885e2.list_dept.addAll(allContactNewFragment2.f91916p);
            }
            intent.putParcelableArrayListExtra("selectedDeptItems", allContactNewFragment2.f91885e2.list_dept);
            SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj = allContactNewFragment2.f91885e2.list_chat_group;
            if (arrayListObj != null && !arrayListObj.isEmpty()) {
                intent.putParcelableArrayListExtra("selectedChatGroupItems", allContactNewFragment2.f91885e2.list_chat_group);
            }
            allContactNewFragment2.f91875b0.setResult(-1, intent);
            allContactNewFragment2.f91875b0.finish();
        } else if (allContactNewFragment2.f91473t3 == 1) {
            allContactNewFragment2.m98985Sd(allContactNewFragment2.f91885e2.getPersonList(11));
        } else if (allContactNewFragment2.f91902k1 == 1) {
            if (allContactNewFragment2.f91478y3) {
                allContactNewFragment2.m98984Rd();
            } else {
                allContactNewFragment2.m98998fe("");
            }
        } else {
            int i12 = allContactNewFragment2.f91867Y0;
            if (i12 == 5) {
                Intent intent2 = new Intent();
                intent2.putParcelableArrayListExtra("selectedDeptItems", allContactNewFragment2.f91916p);
                allContactNewFragment2.f91875b0.setResult(-1, intent2);
                allContactNewFragment2.f91875b0.finish();
            } else if (allContactNewFragment2.f91803A1) {
                ArrayList<String> arrayList4 = new ArrayList<>();
                ArrayList<ContactPersonInfo> personList = allContactNewFragment2.f91885e2.getPersonList(11);
                if (personList != null && personList.size() > 0) {
                    while (i11 < personList.size()) {
                        if (!TextUtils.isEmpty(personList.get(i11).getUid())) {
                            arrayList4.add(personList.get(i11).getUid());
                        }
                        i11++;
                    }
                }
                Intent intent3 = new Intent();
                intent3.putStringArrayListExtra(C2964q.f3067f, arrayList4);
                allContactNewFragment2.f91875b0.setResult(-1, intent3);
                allContactNewFragment2.f91875b0.finish();
            } else if (i12 == 6) {
                C38006a.m156581c(allContactNewFragment2.f91885e2.getPersonList(11));
                allContactNewFragment2.f91875b0.setResult(-1, new Intent());
                allContactNewFragment2.f91875b0.finish();
            } else if (allContactNewFragment2.f91870Z0 == 1) {
                ArrayList<ContactPersonInfo> personList2 = allContactNewFragment2.f91885e2.getPersonList(11);
                if (personList2 != null && personList2.size() > 0) {
                    C38006a.m156581c(personList2);
                    allContactNewFragment2.f91875b0.setResult(-1, new Intent());
                    allContactNewFragment2.f91875b0.finish();
                }
            } else {
                ArrayList<ContactPersonInfo> personList3 = allContactNewFragment2.f91885e2.getPersonList(11);
                if (personList3 != null && personList3.size() > 0) {
                    if (allContactNewFragment2.f91466S3 != null) {
                        allContactNewFragment2.m98999ge(personList3);
                    } else {
                        allContactNewFragment2.m99000he(personList3);
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Hb */
    public void mo98947Hb(int pFromType) {
        super.mo98947Hb(pFromType);
        if (!isAdded()) {
            C6335d.m22919d().m23008u().mo22907e(f91441V3, "drawHeadView eee= isAdded");
        } else {
            if (this.f91870Z0 == 1 && this.f91873a1 == 1) {
                return;
            }
            m98990Xd(new C24229f());
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        super.mo98914Pc(list);
        if (this.f91863X == 0) {
            if (this.f91469p3.getVisibility() == 8) {
                this.f91469p3.setVisibility(0);
                this.f91883e.addHeaderView(this.f91469p3);
                return;
            }
            return;
        }
        if (this.f91469p3.getVisibility() == 0) {
            this.f91469p3.setVisibility(8);
            this.f91883e.removeHeaderView(this.f91469p3);
        }
    }

    /* renamed from: Ud */
    public final DeptItemView m98987Ud(String text, final String fid, final String type) {
        DeptItemView deptItemView = (DeptItemView) LayoutInflater.from(getContext()).inflate(C24133R.layout.item_contacts_dept_team, (ViewGroup) null);
        deptItemView.m100247e(false, false, false, false);
        deptItemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.f
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllContactNewFragment2.m98971td(this.f92878a, fid, type, view);
            }
        });
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemView.setDepartmentInfo(contactsDepartmentInfo);
        return deptItemView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Vb */
    public String mo98915Vb(int id2) {
        if (isAdded()) {
            return this.f91875b0.getString(id2);
        }
        return "";
    }

    /* renamed from: Xd */
    public final void m98990Xd(InterfaceC24110v operable) {
        C40496a.m164886b().mo31222a(new C24225b()).mo31204a(this, new C24224a(operable));
    }

    /* renamed from: Zd */
    public final void m98992Zd(DeptItemView deptItemView, String fid) {
        Bundle bundle;
        ArrayList<ContactPersonInfo> arrayList;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.putBoolean("showDeptList", true);
        bundle.putBoolean("showSearchHeader", true);
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", fid);
        bundle.putParcelableArrayList("selectedItems", this.f91913o);
        if (this.f91907m && (arrayList = ContactPersonFragment.f91794h3) != null && arrayList.size() > 0) {
            C38006a.m156581c(ContactPersonFragment.f91794h3);
        }
        if (this.f91867Y0 == 5) {
            bundle.putParcelableArrayList("selectedDeptItems", this.f91919q);
            bundle.putBoolean("choiceModel", true);
        } else {
            bundle.putParcelableArrayList("selectedDeptItems", this.f91885e2.list_dept);
        }
        C8107h.m31050e(this, ContactPersonFragment.class, bundle, 1);
        C24204b.m98719h();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: bc */
    public void mo98993bc(View view) {
        if (m98991Yd() && view != null) {
            this.f91462O3 = view.findViewById(C24133R.id.footer_chat);
            Button button = this.f91840N;
            if (button != null) {
                button.setVisibility(8);
            }
            this.f91456I3 = (TextView) this.f91462O3.findViewById(C24133R.id.tv_message_count);
            this.f91457J3 = (TextView) this.f91462O3.findViewById(C24133R.id.tv_finish_group_chat);
            this.f91461N3 = (CheckBox) this.f91462O3.findViewById(C24133R.id.cb_select);
            this.f91457J3.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    AllContactNewFragment2.m98970sd(this.f92801a, view2);
                }
            });
            final List<String> listM138842e = C34957c.m138837f().m138842e(this.f91943y);
            if (listM138842e != null) {
                if (listM138842e.isEmpty()) {
                    this.f91456I3.setText("最近五天无聊天记录");
                    this.f91456I3.setTextColor(getResources().getColor(C24133R.color.color_b2e0ff));
                    this.f91462O3.findViewById(C24133R.id.iv_message_count).setVisibility(8);
                    this.f91461N3.setClickable(false);
                    this.f91461N3.setEnabled(false);
                } else {
                    this.f91456I3.setText("最近" + listM138842e.size() + "条");
                    this.f91462O3.findViewById(C24133R.id.ll_message_selected).setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.c
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            AllContactNewFragment2.m98972ud(this.f92804a, view2);
                        }
                    });
                }
            }
            this.f91461N3.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.chaoxing.study.contacts.ui.d
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z11) {
                    AllContactNewFragment2.m98973vd(this.f92831a, listM138842e, compoundButton, z11);
                }
            });
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: cd */
    public void mo98953cd(List<ContactsDepartmentInfo> list_depts) {
        super.mo98953cd(list_depts);
        if (list_depts != null && list_depts.size() > 0) {
            this.f91471r3.setVisibility(0);
            return;
        }
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91471r3.setVisibility(8);
        this.f91853T.setText(mo98915Vb(C24133R.string.no_team_and_notPerson));
    }

    /* renamed from: ee */
    public final void m98997ee(DeptItemView deptItemView, String fid) {
        Bundle bundle;
        C6335d.m22919d().m23008u().mo22909i(f91441V3, "configContactAndStruct && configStructure...");
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.remove("dept");
        bundle.remove(C10883e.f36847c);
        bundle.remove("newTeamDept");
        bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle.putString("fid_mu", fid);
        bundle.putParcelable(C33665n.f128666z, this.f91885e2);
        C8107h.m31050e(this, PickPersonFragment.class, bundle, 1);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: ic */
    public void mo98917ic() {
        String string;
        super.mo98917ic();
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("pageTitle", "");
        } else {
            string = null;
        }
        if (!TextUtils.isEmpty(string)) {
            this.f91844P.setText(string);
        } else if (this.f91907m) {
            this.f91844P.setText(mo98915Vb(C24133R.string.myfriend_addmember));
        } else {
            this.f91844P.setText(mo98915Vb(C25727R.string.pcenter_message_Contacts));
        }
    }

    /* renamed from: ke */
    public final void m99002ke(Context context, Button btnSubmit, int selCount) {
        if (m98991Yd()) {
            m99001ie(selCount);
            if (btnSubmit != null) {
                btnSubmit.setVisibility(8);
                return;
            }
            return;
        }
        if (btnSubmit != null) {
            if (selCount == 0) {
                btnSubmit.setTextColor(Color.parseColor("#999999"));
                btnSubmit.setText(context.getString(C25727R.string.comment_ok));
                btnSubmit.setClickable(false);
            } else {
                btnSubmit.setTextColor(Color.parseColor("#0099ff"));
                btnSubmit.setText(context.getString(C25727R.string.comment_ok));
                btnSubmit.setClickable(true);
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: mb */
    public void mo98918mb() {
        super.mo98918mb();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        C6335d.m22919d().m23008u().mo22909i(f91441V3, "onActivityCreated ...");
        super.onActivityCreated(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91452E3 = arguments.getInt("showChatGroup", 0);
            this.f91453F3 = arguments.getInt("chooseChatGroup", 0);
            this.f91454G3 = arguments.getInt("choosePerson", 1);
            ArrayList<ConversationInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedChatItems");
            this.f91455H3 = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.f91455H3 = new ArrayList<>();
            }
        }
        this.f91466S3 = (PersonGroup) arguments.getParcelable("personGroup");
        this.f91465R3 = C24207u.m98746M(this.f91875b0);
        this.f91467T3 = arguments.getBoolean("addPerson", false);
        this.f91464Q3 = arguments.getString("pid", "");
        int i11 = arguments.getInt("fromAddGroupMember");
        this.f91473t3 = i11;
        if (i11 == 1) {
            this.f91474u3 = (Group) arguments.getParcelable("group");
        }
        if (this.f91902k1 == 1) {
            this.f91475v3 = arguments.getString("classId");
            this.f91476w3 = arguments.getString("courseId");
            this.f91477x3 = arguments.getInt("memberType");
            this.f91478y3 = arguments.getBoolean("needVerification");
        }
        this.f91468U3 = arguments.getBoolean("classChat", false);
        C24473g0 c24473g0 = new C24473g0(this.f91875b0, this.f91885e2);
        this.f91479z3 = c24473g0;
        c24473g0.m100085e(this);
        this.f91472s3.f93338a.setAdapter((ListAdapter) this.f91479z3);
        ArrayList<ContactPersonInfo> arrayList = this.f91913o;
        if (arrayList != null && arrayList.size() > 0) {
            this.f91472s3.f93338a.setVisibility(0);
            this.f91885e2.addPersonList(this.f91913o, 11);
            m98969je();
        } else {
            this.f91472s3.f93338a.setVisibility(8);
        }
        this.f91913o = this.f91885e2.list_person;
        int i12 = C10883e.f36861j;
        m98990Xd(new C24227d());
        this.f91857V.m100128X(false);
        this.f91847Q.setVisibility(8);
        this.f91855U.m98365h0(new C24228e());
        this.f91470q3.setOnClickListener(this);
        if (this.f91907m) {
            this.f91847Q.setVisibility(8);
        } else {
            this.f91883e.addFooterView(this.f91470q3);
        }
        if (this.f91452E3 == 1) {
            this.f91883e.addFooterView(this.f91450C3);
        }
        this.f91883e.m107056o();
        if (this.f91907m) {
            this.f91840N.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    AllContactNewFragment2.m98974wd(this.f92855a, view);
                }
            });
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onAttach(Context activity) {
        super.onAttach(activity);
        this.f91875b0 = getActivity();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f91946z) {
            if (this.f91867Y0 == 5) {
                Intent intent = new Intent(this.f91875b0, (Class<?>) ContactPersonSearchActivity.class);
                Bundle arguments = getArguments();
                Bundle bundle = new Bundle();
                if (arguments != null) {
                    bundle.putAll(arguments);
                }
                bundle.remove("dept");
                if (this.f91907m) {
                    bundle.putParcelableArrayList("selectedItems", this.f91913o);
                    bundle.putParcelableArrayList("selectedDeptItems", this.f91916p);
                    bundle.putInt("selCount", this.f91913o.size() + this.f91916p.size());
                    intent.putExtras(bundle);
                    startActivityForResult(intent, 1);
                } else {
                    intent.putExtras(bundle);
                    startActivityForResult(intent, 1);
                }
            } else {
                Intent intent2 = new Intent(getActivity(), (Class<?>) AllPersonSearchActivity.class);
                Bundle arguments2 = getArguments();
                if (arguments2 == null) {
                    arguments2 = new Bundle();
                }
                arguments2.putBoolean("showContacts", true);
                arguments2.putParcelableArrayList("selectedItems", this.f91913o);
                arguments2.putInt("AddGroupNewMember2Activity", this.f91887f1);
                arguments2.putBoolean("searchUserWithCnt", false);
                C38006a.m156581c(ContactPersonFragment.f91794h3);
                intent2.putExtras(arguments2);
                startActivityForResult(intent2, 1);
                C24204b.m98721i();
            }
        } else if (v11 == this.f91470q3 || v11.getId() == C24133R.id.btnRight) {
            m99415qb();
        } else {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91472s3 = new SelSearchPersonView(this.f91875b0);
        this.f91469p3 = m98988Vd();
        View viewInflate = inflater.inflate(C24133R.layout.item_deptfooter_view, (ViewGroup) null);
        this.f91470q3 = viewInflate;
        viewInflate.setVisibility(8);
        View viewInflate2 = inflater.inflate(C24133R.layout.item_deptfooter_2view, (ViewGroup) null);
        this.f91471r3 = viewInflate2;
        TextView textView = (TextView) viewInflate2.findViewById(C24133R.id.tv_label);
        textView.setCompoundDrawablesWithIntrinsicBounds(C24133R.drawable.icon_receiver_structure14, 0, 0, 0);
        textView.setCompoundDrawablePadding((int) C6514d.m23592a(this.f91875b0, 5.0f));
        this.f91471r3.setVisibility(8);
        this.f91450C3 = m98989Wd(inflater, false);
        this.f91463P3 = this.f91875b0.getSupportLoaderManager();
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: pc */
    public void mo98920pc(int type) {
        super.mo98920pc(type);
    }
}
