package com.chaoxing.study.contacts.p267ui;

import am.InterfaceC0162b;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bf.C2964q;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.p230ui.CreateTopicActivityNew;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.MultipleUnitsInfo;
import com.chaoxing.study.contacts.PersonGroup;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.bean.AllowConfig;
import com.chaoxing.study.contacts.manager.C24182a;
import com.chaoxing.study.contacts.manager.C24184c;
import com.chaoxing.study.contacts.p267ui.C24473g0;
import com.chaoxing.study.contacts.statistic.C24204b;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.SelSearchPersonView;
import com.fanzhou.C25727R;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.p294to.TDataList;
import com.fanzhou.p294to.TDataListNew;
import com.fanzhou.p294to.TList;
import com.fanzhou.p294to.TMsgList2;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.InterfaceC26057a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import com.taobao.accs.common.Constants;
import hk.C33665n;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TreeSet;
import org.json.JSONArray;
import org.json.JSONObject;
import p584ft.C33147g;
import p790ns.C38006a;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class ChooseAllContactPersonnelFragment extends ContactPersonFragment implements C24473g0.b {

    /* renamed from: P3 */
    public static final String f91724P3 = "ChooseAllContactPersonnelFragment";

    /* renamed from: Q3 */
    public static int f91725Q3 = 11;

    /* renamed from: R3 */
    public static final int f91726R3 = 23;

    /* renamed from: S3 */
    public static final int f91727S3 = 255;

    /* renamed from: T3 */
    public static final int f91728T3 = 254;

    /* renamed from: U3 */
    public static final int f91729U3 = 7;

    /* renamed from: V3 */
    public static boolean f91730V3 = false;

    /* renamed from: W3 */
    public static final int f91731W3 = 22;

    /* renamed from: A3 */
    public int f91732A3;

    /* renamed from: B3 */
    public int f91733B3;

    /* renamed from: C3 */
    public ArrayList<ConversationInfo> f91734C3;

    /* renamed from: D3 */
    public int f91735D3;

    /* renamed from: G3 */
    public View f91738G3;

    /* renamed from: H3 */
    public int f91739H3;

    /* renamed from: I3 */
    public int f91740I3;

    /* renamed from: J3 */
    public LoaderManager f91741J3;

    /* renamed from: K3 */
    public String f91742K3;

    /* renamed from: L3 */
    public C24207u f91743L3;

    /* renamed from: M3 */
    public PersonGroup f91744M3;

    /* renamed from: p3 */
    public View f91747p3;

    /* renamed from: q3 */
    public SelSearchPersonView f91748q3;

    /* renamed from: r3 */
    public int f91749r3;

    /* renamed from: s3 */
    public Group f91750s3;

    /* renamed from: t3 */
    public String f91751t3;

    /* renamed from: u3 */
    public String f91752u3;

    /* renamed from: v3 */
    public int f91753v3;

    /* renamed from: w3 */
    public boolean f91754w3;

    /* renamed from: x3 */
    public C24473g0 f91755x3;

    /* renamed from: z3 */
    public int f91757z3;

    /* renamed from: y3 */
    public List<MultipleUnitsInfo> f91756y3 = new ArrayList();

    /* renamed from: E3 */
    public ArrayList<MultipleUnitsInfo> f91736E3 = new ArrayList<>();

    /* renamed from: F3 */
    public boolean f91737F3 = false;

    /* renamed from: N3 */
    public boolean f91745N3 = false;

    /* renamed from: O3 */
    public boolean f91746O3 = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$a */
    public class C24274a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ String f91758a;

        /* renamed from: b */
        public final /* synthetic */ String f91759b;

        /* renamed from: c */
        public final /* synthetic */ DeptItemView f91760c;

        public C24274a(final String val$fid, final String val$serviceId, final DeptItemView val$deptItemView) {
            this.f91758a = val$fid;
            this.f91759b = val$serviceId;
            this.f91760c = val$deptItemView;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            ChooseAllContactPersonnelFragment.this.m99217Qd(this.f91758a, this.f91759b, isChecked);
            this.f91760c.m100243a(!isChecked);
            ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment = ChooseAllContactPersonnelFragment.this;
            Button button = chooseAllContactPersonnelFragment.f91840N;
            if (button != null) {
                chooseAllContactPersonnelFragment.mo99004tb(chooseAllContactPersonnelFragment.f91916p, 0, button);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$b */
    public class RunnableC24275b implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC24275b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ChooseAllContactPersonnelFragment.this.mo98919od(true);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$c */
    public class C24276c implements Comparator<ContactPersonInfo> {
        public C24276c() {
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
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$d */
    public class C24277d extends C26058b {
        public C24277d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(8);
            if (((Integer) obj).intValue() != 1) {
                ChooseAllContactPersonnelFragment.this.f91840N.setClickable(true);
            } else {
                ChooseAllContactPersonnelFragment.this.f91875b0.setResult(-1);
                ChooseAllContactPersonnelFragment.this.f91875b0.finish();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$e */
    public class C24278e implements InterfaceC26057a {
        public C24278e() {
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(8);
            if (obj == null) {
                return;
            }
            TDataList tDataList = (TDataList) obj;
            if (tDataList.getResult() == 1) {
                ChooseAllContactPersonnelFragment.this.f91875b0.setResult(-1);
                ChooseAllContactPersonnelFragment.this.f91875b0.finish();
            } else {
                String errorMsg = tDataList.getErrorMsg();
                if (C26117w.m106865q(errorMsg)) {
                    errorMsg = "抱歉，添加个人失败~~(>_<)~~，请稍后再试";
                }
                C6518a.m23606k(ChooseAllContactPersonnelFragment.this.f91875b0, errorMsg).m23623s();
            }
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(0);
        }

        @Override // com.fanzhou.task.InterfaceC26057a
        public void onUpdateProgress(Object obj) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$f */
    public class C24279f implements Observer<TDataListNew<MultipleUnitsInfo>> {
        public C24279f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TDataListNew<MultipleUnitsInfo> multipleUnitsInfoTMsgList) {
            if (multipleUnitsInfoTMsgList == null || multipleUnitsInfoTMsgList.getResult() != 1) {
                return;
            }
            ChooseAllContactPersonnelFragment.this.f91735D3 = 1;
            ChooseAllContactPersonnelFragment.this.f91756y3 = multipleUnitsInfoTMsgList.getData();
            ChooseAllContactPersonnelFragment.this.m99198Md();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$g */
    public class C24280g implements Observer<TMsgList2<TList<ContactsDepartmentInfo>>> {
        public C24280g() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsgList2<TList<ContactsDepartmentInfo>> msgList2) {
            if (msgList2 == null || msgList2.getData() == null || msgList2.getResult() != 1) {
                return;
            }
            int type = msgList2.getData().getType();
            String serviceId = msgList2.getData().getServiceId();
            C6335d.m22919d().m23008u().mo22909i(ChooseAllContactPersonnelFragment.f91724P3, "getChooseUnitList type = " + type);
            if (type == 2) {
                ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment = ChooseAllContactPersonnelFragment.this;
                chooseAllContactPersonnelFragment.f91839M1 = serviceId;
                chooseAllContactPersonnelFragment.m99376Lb();
                return;
            }
            if (msgList2.getData().getList() != null && !msgList2.getData().getList().isEmpty()) {
                for (int i11 = 0; i11 < msgList2.getData().getList().size(); i11++) {
                    ContactsDepartmentInfo contactsDepartmentInfo = msgList2.getData().getList().get(i11);
                    if (contactsDepartmentInfo != null) {
                        MultipleUnitsInfo multipleUnitsInfo = new MultipleUnitsInfo();
                        multipleUnitsInfo.setFid(contactsDepartmentInfo.getFid());
                        multipleUnitsInfo.setName(contactsDepartmentInfo.getName());
                        multipleUnitsInfo.setServiceId(contactsDepartmentInfo.getServiceId());
                        ChooseAllContactPersonnelFragment.this.f91756y3.add(multipleUnitsInfo);
                    }
                }
            }
            ChooseAllContactPersonnelFragment.this.f91735D3 = 0;
            ChooseAllContactPersonnelFragment.this.m99198Md();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$h */
    public final class C24281h implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public HashMap<String, String> f91767a;

        public C24281h(HashMap<String, String> fieldsMap) {
            this.f91767a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result data) {
            ChooseAllContactPersonnelFragment.this.f91741J3.destroyLoader(23);
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(8);
            try {
                JSONObject jSONObject = new JSONObject(data.getRawData());
                if (jSONObject.optInt("result") != 1) {
                    String strOptString = jSONObject.optString("errorMsg");
                    if (C26117w.m106865q(strOptString)) {
                        return;
                    }
                    C6518a.m23606k(ChooseAllContactPersonnelFragment.this.f91875b0, strOptString).m23623s();
                    return;
                }
                String strOptString2 = jSONObject.optString("msg");
                if (!C26117w.m106865q(strOptString2)) {
                    C6518a.m23606k(ChooseAllContactPersonnelFragment.this.f91875b0, strOptString2).m23623s();
                }
                if (!ChooseAllContactPersonnelFragment.this.f91754w3) {
                    ChooseAllContactPersonnelFragment.this.f91875b0.setResult(-1);
                }
                ChooseAllContactPersonnelFragment.this.f91875b0.finish();
            } catch (Exception e11) {
                e11.printStackTrace();
                FragmentActivity fragmentActivity = ChooseAllContactPersonnelFragment.this.f91875b0;
                C6518a.m23606k(fragmentActivity, C26119y.m106895L(fragmentActivity, e11)).m23623s();
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            if (id2 != 23) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f91767a);
            return new DataLoader(ChooseAllContactPersonnelFragment.this.f91875b0, args);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.ChooseAllContactPersonnelFragment$i */
    public class C24282i implements LoaderManager.LoaderCallbacks<TData<String>> {
        public C24282i() {
        }

        public /* synthetic */ C24282i(ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment, C24274a c24274a) {
            this();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            ChooseAllContactPersonnelFragment.this.f91741J3.destroyLoader(22);
            ChooseAllContactPersonnelFragment.this.f91889g.setVisibility(8);
            if (data.getResult() == 1) {
                C24169d c24169d = ChooseAllContactPersonnelFragment.this.f91855U;
                if (c24169d != null) {
                    c24169d.m98365h0(null);
                }
                BuildPersonActivity.f91652H = true;
                BuildPersonActivity.f91653I = true;
                ChooseAllContactPersonnelFragment.this.f91875b0.finish();
                return;
            }
            String msg = data.getMsg();
            if (C26117w.m106865q(msg)) {
                msg = data.getErrorMsg();
            }
            if (C26117w.m106865q(msg)) {
                msg = "抱歉，添加联系人失败~~(>_<)~~，请稍后再试";
            }
            C6518a.m23606k(ChooseAllContactPersonnelFragment.this.f91875b0, msg).m23623s();
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 == 22) {
                return new DepDataLoader(ChooseAllContactPersonnelFragment.this.f91875b0, args, String.class);
            }
            return null;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    /* renamed from: Bd */
    private void m99190Bd() {
        this.f91847Q.setVisibility(0);
    }

    /* renamed from: Cd */
    private void m99191Cd() {
        ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
        if (personList == null || personList.isEmpty() || TextUtils.isEmpty(this.f91752u3)) {
            return;
        }
        ContactPersonInfo contactPersonInfo = personList.get(0);
        if (contactPersonInfo.getCata() == 1 || contactPersonInfo.getCata() == 16) {
            this.f91754w3 = false;
        }
    }

    /* renamed from: Dd */
    private void m99192Dd(DeptItemView deptItemView, String fid, String serviceId) {
        ArrayList<ContactPersonInfo> arrayList;
        ArrayList<CommonReceiver> arrayList2;
        if (C33147g.m134601b(500L)) {
            return;
        }
        if (this.f91870Z0 == 1 && (arrayList2 = this.f91843O1) != null && !arrayList2.isEmpty()) {
            Iterator<CommonReceiver> it = this.f91843O1.iterator();
            while (it.hasNext()) {
                CommonReceiver next = it.next();
                String id2 = next.getId();
                String ext = next.getExt();
                if (TextUtils.equals(id2, fid) && TextUtils.equals(ext, serviceId)) {
                    return;
                }
            }
        }
        if (this.f91735D3 == 1) {
            Bundle arguments = getArguments();
            Bundle bundle = arguments == null ? new Bundle() : new Bundle(arguments);
            bundle.putString("topTitle", deptItemView.f93166b.getText().toString());
            bundle.putString("fid_mu", fid);
            bundle.putString(Constants.KEY_SERVICE_ID, serviceId);
            if (this.f91887f1 == f91725Q3) {
                C38006a.m156581c(ContactPersonFragment.f91794h3);
                C24182a.m98419c(this.f91919q);
            }
            C8107h.m31050e(this, ChooseAllContactPersonnelFragment.class, bundle, 1);
            return;
        }
        Bundle arguments2 = getArguments();
        Bundle bundle2 = arguments2 == null ? new Bundle() : new Bundle(arguments2);
        bundle2.putBoolean("showDeptList", true);
        bundle2.putBoolean("showSearchHeader", true);
        bundle2.remove("dept");
        bundle2.remove(C10883e.f36847c);
        bundle2.remove("newTeamDept");
        bundle2.putString("topTitle", deptItemView.f93166b.getText().toString());
        bundle2.putString("fid_mu", fid);
        bundle2.putString(Constants.KEY_SERVICE_ID, serviceId);
        bundle2.putParcelableArrayList("selectedItems", this.f91913o);
        if (this.f91907m && (arrayList = ContactPersonFragment.f91794h3) != null && arrayList.size() > 0) {
            C38006a.m156581c(ContactPersonFragment.f91794h3);
        }
        if (this.f91867Y0 == 5) {
            bundle2.putParcelableArrayList("selectedDeptItems", this.f91919q);
            bundle2.putBoolean("choiceModel", true);
        } else if (this.f91887f1 != f91725Q3) {
            bundle2.putParcelableArrayList("selectedDeptItems", this.f91916p);
        } else if (this.f91874a2) {
            bundle2.putParcelableArrayList("selectedDeptItems", this.f91916p);
            C24182a.m98419c(this.f91919q);
        } else {
            bundle2.putParcelableArrayList("selectedDeptItems", this.f91919q);
        }
        C8107h.m31050e(this, ContactPersonFragment.class, bundle2, 1);
    }

    /* renamed from: Hd */
    private JSONObject m99194Hd(ContactPersonInfo person) {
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

    /* renamed from: Id */
    private void m99195Id() {
        C38006a.m156582d(this.f91885e2.getPersonList(11), 10000);
        AddCourseStudentDialogActivity.m98875e5(this.f91875b0, this.f91751t3, this.f91752u3, this.f91754w3, this.f91753v3, 254);
    }

    /* renamed from: Jd */
    private void m99196Jd(ArrayList<ContactPersonInfo> personList) {
        if (personList == null || personList.isEmpty() || this.f91750s3 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        C38006a.m156582d(personList, 10000);
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable(CreateTopicActivityNew.f51311b1, this.f91750s3);
        bundle2.putBundle("args", bundle);
        C40307a.m163717k().mo63314c(getActivity(), this, bundle2, 255);
    }

    /* renamed from: Ld */
    private LinearLayout m99197Ld(LayoutInflater inflater) {
        LinearLayout linearLayout = new LinearLayout(this.f91875b0);
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        linearLayout.addView(this.f91748q3, layoutParams);
        List<MultipleUnitsInfo> list = this.f91756y3;
        if (list != null && list.size() > 0) {
            for (int i11 = 0; i11 < this.f91756y3.size(); i11++) {
                DeptItemView deptItemViewM99214Kd = m99214Kd(inflater, this.f91756y3.get(i11).getName(), this.f91756y3.get(i11).getFid(), this.f91756y3.get(i11).getServiceId());
                ArrayList<CommonReceiver> arrayList = this.f91843O1;
                if (arrayList != null && !arrayList.isEmpty()) {
                    Iterator<CommonReceiver> it = this.f91843O1.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            CommonReceiver next = it.next();
                            String id2 = next.getId();
                            String ext = next.getExt();
                            if (TextUtils.equals(id2, this.f91756y3.get(i11).getFid()) && TextUtils.equals(ext, this.f91756y3.get(i11).getServiceId())) {
                                deptItemViewM99214Kd.f93177m.setButtonDrawable(C25727R.drawable.group_member_mr_checked);
                                deptItemViewM99214Kd.f93177m.setClickable(false);
                                this.f91736E3.add(this.f91756y3.get(i11));
                                this.f91739H3++;
                                break;
                            }
                        }
                    }
                }
                linearLayout.addView(deptItemViewM99214Kd, layoutParams);
            }
        }
        return linearLayout;
    }

    /* renamed from: Od */
    public static ChooseAllContactPersonnelFragment m99199Od(Bundle args) {
        ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment = new ChooseAllContactPersonnelFragment();
        args.putInt("from_customized", ChooseContactsPersonnelActivity.f91771b);
        chooseAllContactPersonnelFragment.setArguments(args);
        return chooseAllContactPersonnelFragment;
    }

    /* renamed from: Rd */
    private ArrayList<ContactPersonInfo> m99200Rd(List<ContactPersonInfo> users) {
        TreeSet treeSet = new TreeSet(new C24276c());
        treeSet.addAll(users);
        return new ArrayList<>(treeSet);
    }

    /* renamed from: Td */
    private void m99201Td(String content) {
        ArrayList<ContactPersonInfo> personList = this.f91885e2.getPersonList(11);
        if (personList == null || personList.isEmpty() || TextUtils.isEmpty(this.f91752u3)) {
            return;
        }
        this.f91741J3.destroyLoader(23);
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<ContactPersonInfo> it = personList.iterator();
            while (it.hasNext()) {
                JSONObject jSONObjectM99194Hd = m99194Hd(it.next());
                if (jSONObjectM99194Hd != null) {
                    jSONArray.put(jSONObjectM99194Hd);
                }
            }
            ContactPersonInfo contactPersonInfo = personList.get(0);
            if (contactPersonInfo.getCata() == 1 || contactPersonInfo.getCata() == 16) {
                this.f91754w3 = false;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            String string = jSONObject.toString();
            HashMap map = new HashMap();
            map.put("classId", this.f91751t3);
            map.put("courseId", this.f91752u3);
            map.put("memberType", this.f91753v3 + "");
            map.put("needVerification", this.f91754w3 + "");
            if (this.f91754w3) {
                map.put(RemoteMessageConst.MessageBody.MSG_CONTENT, content);
            }
            map.put("memberInfo", string);
            String strM87060g = this.f91754w3 ? C21883s.m87060g() : C21883s.m87045f();
            Bundle bundle = new Bundle();
            bundle.putString("apiUrl", strM87060g);
            this.f91889g.setVisibility(0);
            this.f91741J3.initLoader(23, bundle, new C24281h(map));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: Xd */
    private void m99202Xd() {
        if (this.f91885e2.getPersonList(11).isEmpty() || this.f91867Y0 == 5 || this.f91870Z0 != 1) {
            this.f91748q3.f93338a.setVisibility(8);
        } else {
            this.f91748q3.f93338a.setVisibility(8);
        }
        this.f91755x3.notifyDataSetChanged();
        m99190Bd();
    }

    /* renamed from: Yd */
    private void m99203Yd(Context context, Button btnSubmit, int selCount) {
        if (btnSubmit != null) {
            if (this.f91870Z0 != 1) {
                m99215Nd();
                if (selCount == 0) {
                    btnSubmit.setTextColor(Color.parseColor("#999999"));
                    btnSubmit.setText(context.getString(C25727R.string.comment_finish));
                    btnSubmit.setClickable(false);
                    return;
                } else {
                    btnSubmit.setTextColor(Color.parseColor("#0099ff"));
                    btnSubmit.setText(context.getString(C25727R.string.comment_finish));
                    btnSubmit.setClickable(true);
                    return;
                }
            }
            int size = (selCount + this.f91736E3.size()) - this.f91739H3;
            if (size == 0) {
                btnSubmit.setTextColor(Color.parseColor("#999999"));
                btnSubmit.setText(context.getString(C25727R.string.comment_ok));
                btnSubmit.setClickable(false);
                return;
            }
            btnSubmit.setTextColor(Color.parseColor("#0099ff"));
            btnSubmit.setText(context.getString(C25727R.string.comment_ok) + "(" + size + ")");
            btnSubmit.setClickable(true);
        }
    }

    /* renamed from: Fd */
    public final void m99212Fd() {
        this.f91935v1.m100179c(this.f91875b0).observe(getViewLifecycleOwner(), new C24279f());
    }

    /* renamed from: Gd */
    public final void m99213Gd(String unitFid) {
        boolean zM98454C;
        int i11 = this.f91881d1;
        if (i11 == 1 || i11 == 2 || this.f91940x == 2) {
            zM98454C = C24184c.m98451m(this.f91875b0).m98454C(this.f91864X0, this.f91940x == 2 ? 3 : this.f91881d1);
            C6335d.m22919d().m23008u().mo22909i(f91724P3, "getChooseUnitList isNotShowAllDept = " + zM98454C);
        } else {
            zM98454C = false;
        }
        (zM98454C ? this.f91819F1.m100192d(unitFid, "", "", "", 100, this.f91839M1, "unit") : this.f91819F1.m100192d(unitFid, "", "", "", 100, this.f91839M1, "")).observe(getViewLifecycleOwner(), new C24280g());
    }

    /* renamed from: Kd */
    public final DeptItemView m99214Kd(LayoutInflater inflater, String text, final String fid, final String serviceId) {
        DeptItemView deptItemView = (DeptItemView) inflater.inflate(C24133R.layout.item_contacts_dept_team, (ViewGroup) null);
        deptItemView.m100247e(false, false, false, false);
        deptItemView.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChooseAllContactPersonnelFragment.m99204sd(this.f92926a, fid, serviceId, view);
            }
        });
        ContactsDepartmentInfo contactsDepartmentInfo = new ContactsDepartmentInfo();
        contactsDepartmentInfo.setUsercount(-1);
        contactsDepartmentInfo.setName(text);
        deptItemView.setDepartmentInfo(contactsDepartmentInfo);
        deptItemView.f93179o.setText("");
        deptItemView.f93179o.setVisibility(0);
        if (this.f91737F3) {
            deptItemView.setSelect(true);
            deptItemView.f93177m.setClickable(true);
            deptItemView.f93177m.setOnCheckedChangeListener(new C24274a(fid, serviceId, deptItemView));
        }
        return deptItemView;
    }

    /* renamed from: Nd */
    public final boolean m99215Nd() {
        return (TextUtils.isEmpty(this.f91864X0) || TextUtils.isEmpty(this.f91839M1)) ? false : true;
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
        m99202Xd();
        mo99003pd();
    }

    /* renamed from: Pd */
    public final void m99216Pd() {
        this.f91836L.setBackground(null);
        this.f91836L.setVisibility(0);
        this.f91838M.setVisibility(8);
        this.f91853T.setText(mo98915Vb(C24133R.string.no_team_and_notPerson));
    }

    /* renamed from: Qd */
    public final void m99217Qd(String fid, String serviceId, boolean isChecked) {
        List<MultipleUnitsInfo> list = this.f91756y3;
        if (list == null || list.isEmpty()) {
            return;
        }
        for (int i11 = 0; i11 < this.f91756y3.size(); i11++) {
            String fid2 = this.f91756y3.get(i11).getFid();
            String serviceId2 = this.f91756y3.get(i11).getServiceId();
            if (TextUtils.equals(fid, fid2) && TextUtils.equals(serviceId2, serviceId)) {
                if (isChecked) {
                    this.f91736E3.add(this.f91756y3.get(i11));
                    return;
                } else {
                    this.f91736E3.remove(this.f91756y3.get(i11));
                    return;
                }
            }
        }
    }

    /* renamed from: Sd */
    public final void m99218Sd() {
        Intent intent = new Intent();
        ArrayList<MultipleUnitsInfo> arrayList = this.f91736E3;
        if (arrayList != null && !arrayList.isEmpty()) {
            SelPersonInfo.ArrayListObj<CommonReceiver> arrayListObj = this.f91885e2.list_common;
            if (arrayListObj != null) {
                arrayListObj.clear();
            }
            Iterator<MultipleUnitsInfo> it = this.f91736E3.iterator();
            while (it.hasNext()) {
                MultipleUnitsInfo next = it.next();
                CommonReceiver commonReceiver = new CommonReceiver();
                commonReceiver.setId(next.getFid());
                commonReceiver.setName(next.getName());
                if (TextUtils.isEmpty(next.getFid()) || !TextUtils.isEmpty(next.getServiceId())) {
                    commonReceiver.setType(15);
                } else {
                    AllowConfig allowConfigM98474t = C24184c.m98451m(getContext()).m98474t(next.getFid(), this.f91881d1);
                    if (allowConfigM98474t != null) {
                        if (allowConfigM98474t.getContacts() == 1 && allowConfigM98474t.getStructure() == 1) {
                            commonReceiver.setType(18);
                        } else if (allowConfigM98474t.getContacts() == 1) {
                            commonReceiver.setType(17);
                        } else if (allowConfigM98474t.getStructure() == 1) {
                            commonReceiver.setType(14);
                        }
                    }
                }
                commonReceiver.setExt(next.getServiceId());
                this.f91885e2.list_common.add((SelPersonInfo.ArrayListObj<CommonReceiver>) commonReceiver);
            }
        }
        ArrayList<ContactPersonInfo> arrayListM156580b = C38006a.m156580b(true);
        if (arrayListM156580b != null && arrayListM156580b.size() > 0) {
            this.f91885e2.setPersonList(arrayListM156580b, 0);
        }
        ArrayList<ContactsDepartmentInfo> arrayList2 = this.f91916p;
        if (arrayList2 != null && arrayList2.size() > 0) {
            this.f91885e2.setDepartmentInfoList(this.f91916p, false);
        }
        if (this.f91740I3 == 1) {
            intent.putExtra(C33665n.f128625A, this.f91885e2);
        } else {
            intent.putExtra(C33665n.f128666z, this.f91885e2);
        }
        f91730V3 = true;
        this.f91875b0.setResult(-1, intent);
        this.f91875b0.finish();
    }

    /* renamed from: Ud */
    public void m99219Ud(List<ContactPersonInfo> list_person) {
        if (this.f91745N3) {
            C38006a.m156581c((ArrayList) list_person);
            this.f91875b0.setResult(-1);
            this.f91875b0.finish();
        } else {
            this.f91743L3.m98841x(this.f91744M3.getName(), this.f91744M3.getId() + "", list_person, new C24278e());
        }
    }

    /* renamed from: Vd */
    public void m99220Vd(List<ContactPersonInfo> list_person) {
        this.f91741J3.destroyLoader(22);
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
        if (this.f91742K3 == null) {
            this.f91742K3 = "";
        }
        bundle.putString("url", C21883s.m86595A(this.f91742K3));
        bundle.putSerializable("fieldsMap", map);
        this.f91741J3.initLoader(22, bundle, new C24282i(this, null));
    }

    /* renamed from: Wd */
    public final void m99221Wd() {
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList();
        ArrayList<ContactPersonInfo> arrayList2 = this.f91913o;
        if (arrayList2 != null && arrayList2.size() > 0) {
            for (int i11 = 0; i11 < this.f91913o.size(); i11++) {
                if (!TextUtils.isEmpty(this.f91913o.get(i11).getPuid()) || !TextUtils.isEmpty(this.f91913o.get(i11).getUid())) {
                    arrayList.add(this.f91913o.get(i11));
                }
            }
        }
        C38006a.m156581c(arrayList);
        ArrayList<ContactsDepartmentInfo> arrayList3 = this.f91916p;
        if (arrayList3 != null && arrayList3.size() > 0 && this.f91885e2.list_dept.size() <= 0) {
            this.f91885e2.list_dept.addAll(this.f91916p);
        }
        intent.putParcelableArrayListExtra("selectedDeptItems", this.f91885e2.list_dept);
        SelPersonInfo.ArrayListObj<AttChatGroup> arrayListObj = this.f91885e2.list_chat_group;
        if (arrayListObj != null && !arrayListObj.isEmpty()) {
            intent.putParcelableArrayListExtra("selectedChatGroupItems", this.f91885e2.list_chat_group);
        }
        f91730V3 = true;
        this.f91875b0.setResult(-1, intent);
        this.f91875b0.finish();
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

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: od */
    public void mo98919od(boolean init) {
        this.f91889g.setVisibility(0);
        super.mo98919od(init);
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        SelPersonInfo.ArrayListObj<ContactsDepartmentInfo> arrayListObj;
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
                if (this.f91870Z0 != 1 && (arrayListObj = this.f91885e2.list_dept) != null && arrayListObj.size() > 0) {
                    ArrayList arrayList = new ArrayList();
                    for (int i11 = 0; i11 < this.f91885e2.list_dept.size(); i11++) {
                        ContactPersonInfo contactPersonInfo = new ContactPersonInfo();
                        contactPersonInfo.setPic("");
                        contactPersonInfo.setName(this.f91885e2.list_dept.get(i11).getName());
                        contactPersonInfo.setDeptID(this.f91885e2.list_dept.get(i11).getId());
                        arrayList.add(contactPersonInfo);
                    }
                    if (arrayList.size() > 0) {
                        this.f91885e2.addPersonList(arrayList, 11);
                    }
                }
            }
            if (this.f91867Y0 == 5) {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra2);
                this.f91875b0.setResult(-1, intent);
                this.f91875b0.finish();
                return;
            }
            if (this.f91940x == 2) {
                Intent intent2 = new Intent();
                intent2.putParcelableArrayListExtra("selectedItems", parcelableArrayListExtra);
                this.f91875b0.setResult(-1, intent2);
                this.f91875b0.finish();
                return;
            }
            if (this.f91870Z0 != 1) {
                if (!f91730V3 && this.f91818F != C10883e.f36871o) {
                    m99202Xd();
                    if (this.f91887f1 == f91725Q3) {
                        m99221Wd();
                        return;
                    }
                    return;
                }
                Intent intent3 = new Intent();
                C38006a.m156581c(parcelableArrayListExtra);
                intent3.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra2);
                this.f91875b0.setResult(-1, intent3);
                this.f91875b0.finish();
                return;
            }
            Parcelable parcelableExtra = data.getParcelableExtra(C33665n.f128666z);
            if (parcelableExtra == null) {
                parcelableExtra = data.getParcelableExtra(C33665n.f128625A);
            }
            if (parcelableExtra instanceof SelPersonInfo) {
                this.f91885e2 = (SelPersonInfo) parcelableExtra;
            }
            SelPersonInfo selPersonInfo = this.f91885e2;
            if (selPersonInfo != null && !selPersonInfo.list_common.isEmpty()) {
                for (int i12 = 0; i12 < this.f91885e2.list_common.size(); i12++) {
                    CommonReceiver commonReceiver = this.f91885e2.list_common.get(i12);
                    if (commonReceiver.getType() == 15) {
                        MultipleUnitsInfo multipleUnitsInfo = new MultipleUnitsInfo();
                        multipleUnitsInfo.setFid(commonReceiver.getId());
                        multipleUnitsInfo.setName(commonReceiver.getName());
                        multipleUnitsInfo.setServiceId(commonReceiver.getExt());
                        this.f91736E3.add(multipleUnitsInfo);
                    }
                }
            }
            m99218Sd();
            return;
        }
        if (requestCode != 2 || resultCode != -1 || data == null) {
            if (requestCode == 7 && resultCode == -1 && data != null) {
                ArrayList parcelableArrayListExtra3 = data.getParcelableArrayListExtra("selectedItems");
                ArrayList parcelableArrayListExtra4 = data.getParcelableArrayListExtra("selectedPersonItems");
                if (parcelableArrayListExtra4 != null && parcelableArrayListExtra4.size() > 0) {
                    this.f91885e2.list_person.clear();
                    this.f91885e2.addPersonList(parcelableArrayListExtra4, 11);
                }
                if (parcelableArrayListExtra3 != null && parcelableArrayListExtra3.size() > 0) {
                    ArrayList<ConversationInfo> arrayList2 = this.f91734C3;
                    if (arrayList2 != null) {
                        arrayList2.addAll(parcelableArrayListExtra3);
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.clear();
                    Iterator it = parcelableArrayListExtra3.iterator();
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
                m99202Xd();
                return;
            }
            return;
        }
        ArrayList<ContactPersonInfo> parcelableArrayListExtra5 = data.getParcelableArrayListExtra("selectedItems");
        if (parcelableArrayListExtra5 == null) {
            parcelableArrayListExtra5 = C38006a.m156580b(true);
        }
        ArrayList<? extends Parcelable> parcelableArrayListExtra6 = data.getParcelableArrayListExtra("selectedDeptItems");
        if (parcelableArrayListExtra5 != null && parcelableArrayListExtra5.size() > 0) {
            this.f91885e2.list_person.clear();
            this.f91885e2.addPersonList(parcelableArrayListExtra5, 11);
        }
        if (parcelableArrayListExtra6 != null && parcelableArrayListExtra6.size() > 0 && this.f91887f1 != f91725Q3) {
            this.f91885e2.list_dept.clear();
            this.f91885e2.list_dept.addAll(parcelableArrayListExtra6);
        }
        C6335d.m22919d().m23008u().mo22909i(f91724P3, "onActivityResult..REQUEST_DEPT---fromNote=" + this.f91867Y0 + ",fromNotice=" + this.f91870Z0);
        if (this.f91867Y0 == 5) {
            Intent intent4 = new Intent();
            intent4.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra6);
            this.f91875b0.setResult(-1, intent4);
            this.f91875b0.finish();
            return;
        }
        if (this.f91870Z0 != 1) {
            if (f91730V3 || this.f91818F == C10883e.f36871o) {
                Intent intent5 = new Intent();
                C38006a.m156581c(parcelableArrayListExtra5);
                intent5.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra6);
                this.f91875b0.setResult(-1, intent5);
                this.f91875b0.finish();
                return;
            }
            m99202Xd();
            if (this.f91887f1 == f91725Q3) {
                Intent intent6 = new Intent();
                C38006a.m156581c(parcelableArrayListExtra5);
                intent6.putParcelableArrayListExtra("selectedDeptItems", parcelableArrayListExtra6);
                this.f91875b0.setResult(-1, intent6);
                this.f91875b0.finish();
                return;
            }
            return;
        }
        Parcelable parcelableExtra2 = data.getParcelableExtra(C33665n.f128666z);
        if (parcelableExtra2 == null) {
            parcelableExtra2 = data.getParcelableExtra(C33665n.f128625A);
        }
        if (parcelableExtra2 instanceof SelPersonInfo) {
            this.f91885e2 = (SelPersonInfo) parcelableExtra2;
        }
        SelPersonInfo selPersonInfo2 = this.f91885e2;
        if (selPersonInfo2 != null && !selPersonInfo2.list_common.isEmpty()) {
            for (int i13 = 0; i13 < this.f91885e2.list_common.size(); i13++) {
                CommonReceiver commonReceiver2 = this.f91885e2.list_common.get(i13);
                if (commonReceiver2.getType() == 15) {
                    MultipleUnitsInfo multipleUnitsInfo2 = new MultipleUnitsInfo();
                    multipleUnitsInfo2.setFid(commonReceiver2.getId());
                    multipleUnitsInfo2.setName(commonReceiver2.getName());
                    multipleUnitsInfo2.setServiceId(commonReceiver2.getExt());
                    this.f91736E3.add(multipleUnitsInfo2);
                }
            }
        }
        m99218Sd();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: pd */
    public void mo99003pd() {
        Button button;
        ArrayList<ContactPersonInfo> arrayList = this.f91913o;
        if (arrayList == null) {
            return;
        }
        int size = this.f91870Z0 != 1 ? arrayList.size() + this.f91885e2.list_dept.size() : 0;
        if (this.f91907m) {
            Button button2 = this.f91840N;
            if (button2 != null) {
                mo99004tb(this.f91916p, size, button2);
            }
            if (this.f91916p == null || ContactPersonFragment.f91795i3 != 0) {
                return;
            }
            m99202Xd();
            return;
        }
        if (this.f91887f1 != f91725Q3 || (button = this.f91847Q) == null) {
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
            m99203Yd(this.f91875b0, btnRight, num);
        }
    }

    /* renamed from: Ed */
    private void m99193Ed() {
        String string;
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("imGroupId");
        } else {
            string = null;
        }
        C40307a.m163710d().mo63247h(getContext(), this.f91885e2, string, this.f91746O3, null, new C24277d());
        C38006a.m156583e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Md */
    public void m99198Md() {
        LinearLayout linearLayoutM99197Ld = m99197Ld(LayoutInflater.from(getContext()));
        this.f91747p3 = linearLayoutM99197Ld;
        if (linearLayoutM99197Ld != null) {
            this.f91883e.addHeaderView(linearLayoutM99197Ld);
        }
        this.f91857V.m100128X(false);
        this.f91847Q.setVisibility(8);
        if (this.f91907m) {
            this.f91847Q.setVisibility(8);
        }
        List<MultipleUnitsInfo> list = this.f91756y3;
        if (list == null || list.size() <= 0) {
            m99216Pd();
        }
        if (this.f91870Z0 == 1) {
            if (TextUtils.isEmpty(this.f91864X0) || !TextUtils.isEmpty(this.f91839M1)) {
                this.f91883e.addHeaderView(this.f91738G3);
            }
            this.f91866Y = null;
            new Handler().postDelayed(new RunnableC24275b(), 200L);
        }
        this.f91883e.m107056o();
    }

    /* renamed from: sd */
    public static /* synthetic */ void m99204sd(ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment, String str, String str2, View view) {
        chooseAllContactPersonnelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        chooseAllContactPersonnelFragment.m99192Dd((DeptItemView) view, str, str2);
        NBSActionInstrumentation.onClickEventExit();
    }

    /* renamed from: td */
    public static /* synthetic */ void m99205td(ChooseAllContactPersonnelFragment chooseAllContactPersonnelFragment, View view) {
        chooseAllContactPersonnelFragment.getClass();
        NBSActionInstrumentation.onClickEventEnter(view);
        if (chooseAllContactPersonnelFragment.f91940x == 2) {
            chooseAllContactPersonnelFragment.f91840N.setClickable(false);
            chooseAllContactPersonnelFragment.m99193Ed();
        } else if (chooseAllContactPersonnelFragment.f91887f1 == f91725Q3) {
            chooseAllContactPersonnelFragment.m99221Wd();
        } else if (chooseAllContactPersonnelFragment.f91749r3 == 1) {
            chooseAllContactPersonnelFragment.m99196Jd(chooseAllContactPersonnelFragment.f91885e2.getPersonList(11));
        } else if (chooseAllContactPersonnelFragment.f91902k1 == 1) {
            if (chooseAllContactPersonnelFragment.f91754w3) {
                chooseAllContactPersonnelFragment.m99195Id();
            } else {
                chooseAllContactPersonnelFragment.m99201Td("");
            }
        } else {
            int i11 = chooseAllContactPersonnelFragment.f91867Y0;
            if (i11 == 5) {
                Intent intent = new Intent();
                intent.putParcelableArrayListExtra("selectedDeptItems", chooseAllContactPersonnelFragment.f91916p);
                chooseAllContactPersonnelFragment.f91875b0.setResult(-1, intent);
                chooseAllContactPersonnelFragment.f91875b0.finish();
            } else if (chooseAllContactPersonnelFragment.f91803A1) {
                ArrayList<String> arrayList = new ArrayList<>();
                ArrayList<ContactPersonInfo> personList = chooseAllContactPersonnelFragment.f91885e2.getPersonList(11);
                if (personList != null && personList.size() > 0) {
                    for (int i12 = 0; i12 < personList.size(); i12++) {
                        if (!TextUtils.isEmpty(personList.get(i12).getUid())) {
                            arrayList.add(personList.get(i12).getUid());
                        }
                    }
                }
                Intent intent2 = new Intent();
                intent2.putStringArrayListExtra(C2964q.f3067f, arrayList);
                chooseAllContactPersonnelFragment.f91875b0.setResult(-1, intent2);
                chooseAllContactPersonnelFragment.f91875b0.finish();
            } else if (i11 == 6) {
                C38006a.m156581c(chooseAllContactPersonnelFragment.f91885e2.getPersonList(11));
                chooseAllContactPersonnelFragment.f91875b0.setResult(-1, new Intent());
                chooseAllContactPersonnelFragment.f91875b0.finish();
            } else if (chooseAllContactPersonnelFragment.f91870Z0 == 1) {
                chooseAllContactPersonnelFragment.m99218Sd();
            } else {
                ArrayList<ContactPersonInfo> personList2 = chooseAllContactPersonnelFragment.f91885e2.getPersonList(11);
                if (personList2 != null && personList2.size() > 0) {
                    if (chooseAllContactPersonnelFragment.f91744M3 != null) {
                        chooseAllContactPersonnelFragment.m99219Ud(personList2);
                    } else {
                        chooseAllContactPersonnelFragment.m99220Vd(personList2);
                    }
                }
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Hb */
    public void mo98947Hb(int pFromType) {
        SelSearchPersonView selSearchPersonView;
        ViewGroup viewGroup;
        super.mo98947Hb(pFromType);
        if (!isAdded()) {
            C6335d.m22919d().m23008u().mo22907e(f91724P3, "drawHeadView eee= isAdded");
        } else if ((this.f91870Z0 != 1 || this.f91873a1 != 1) && (selSearchPersonView = this.f91748q3) != null && (viewGroup = (ViewGroup) selSearchPersonView.getParent()) != null) {
            viewGroup.removeView(this.f91748q3);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Pc */
    public void mo98914Pc(List<ContactPersonInfo> list) {
        super.mo98914Pc(list);
        if (this.f91863X == 0) {
            View view = this.f91747p3;
            if (view != null && view.getVisibility() == 8) {
                this.f91747p3.setVisibility(0);
                this.f91883e.addHeaderView(this.f91747p3);
                return;
            }
            return;
        }
        View view2 = this.f91747p3;
        if (view2 != null && view2.getVisibility() == 0) {
            this.f91747p3.setVisibility(8);
            this.f91883e.removeHeaderView(this.f91747p3);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: Vb */
    public String mo98915Vb(int id2) {
        if (isAdded()) {
            return this.f91875b0.getString(id2);
        }
        return "";
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: cc */
    public void mo99222cc() {
        C6335d.m22919d().m23008u().mo22935D("ChooseAllContactPersonnelFragment-->initFieldAndLoadData..");
        if (m99215Nd()) {
            f91730V3 = true;
            m99376Lb();
            return;
        }
        f91730V3 = false;
        if (!TextUtils.isEmpty(this.f91864X0) && TextUtils.isEmpty(this.f91839M1)) {
            m99213Gd(this.f91864X0);
        } else {
            m99212Fd();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: cd */
    public void mo98953cd(List<ContactsDepartmentInfo> list_depts) {
        super.mo98953cd(list_depts);
        if (list_depts != null && list_depts.size() > 0) {
            this.f91738G3.setVisibility(0);
        } else {
            m99216Pd();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: ic */
    public void mo98917ic() {
        super.mo98917ic();
        Bundle arguments = getArguments();
        if (arguments != null) {
            arguments.getString("pageTitle", "");
        }
        if (this.f91907m) {
            if (!TextUtils.isEmpty(this.f91839M1) && !TextUtils.isEmpty(this.f91861W0)) {
                this.f91844P.setText("" + this.f91861W0);
                return;
            }
            if (!TextUtils.isEmpty(this.f91861W0)) {
                this.f91844P.setText(this.f91861W0 + "");
                return;
            }
            this.f91844P.setText(mo98915Vb(C24133R.string.myfriend_addmember));
            return;
        }
        if (!TextUtils.isEmpty(this.f91861W0)) {
            this.f91844P.setText(this.f91861W0);
        } else {
            this.f91844P.setText(mo98915Vb(C24133R.string.myfriend_addmember));
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment
    /* renamed from: mb */
    public void mo98918mb() {
        super.mo98918mb();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        C6335d.m22919d().m23008u().mo22909i(f91724P3, "onActivityCreated ...");
        super.onActivityCreated(savedInstanceState);
        View viewInflate = LayoutInflater.from(this.f91875b0).inflate(C24133R.layout.item_deptfooter_2view, (ViewGroup) null);
        this.f91738G3 = viewInflate;
        viewInflate.setVisibility(8);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f91757z3 = arguments.getInt("showChatGroup", 0);
            this.f91732A3 = arguments.getInt("chooseChatGroup", 0);
            this.f91733B3 = arguments.getInt("choosePerson", 1);
            ArrayList<ConversationInfo> parcelableArrayList = arguments.getParcelableArrayList("selectedChatItems");
            this.f91734C3 = parcelableArrayList;
            if (parcelableArrayList == null) {
                this.f91734C3 = new ArrayList<>();
            }
            this.f91744M3 = (PersonGroup) arguments.getParcelable("personGroup");
            this.f91745N3 = arguments.getBoolean("addPerson", false);
            this.f91742K3 = arguments.getString("pid", "");
            int i11 = arguments.getInt("fromAddGroupMember");
            this.f91749r3 = i11;
            if (i11 == 1) {
                this.f91750s3 = (Group) arguments.getParcelable("group");
            }
            if (this.f91902k1 == 1) {
                this.f91751t3 = arguments.getString("classId");
                this.f91752u3 = arguments.getString("courseId");
                this.f91753v3 = arguments.getInt("memberType");
                this.f91754w3 = arguments.getBoolean("needVerification");
            }
            this.f91746O3 = arguments.getBoolean("classChat", false);
            Parcelable parcelable = arguments.getParcelable(C33665n.f128666z);
            if (parcelable != null) {
                this.f91885e2 = (SelPersonInfo) parcelable;
            }
            this.f91737F3 = arguments.getBoolean("isChooseOrganization", false);
            this.f91740I3 = arguments.getInt("fromNoticeRouting", 0);
        }
        C24473g0 c24473g0 = new C24473g0(this.f91875b0, this.f91885e2);
        this.f91755x3 = c24473g0;
        c24473g0.m100085e(this);
        this.f91748q3.f93338a.setAdapter((ListAdapter) this.f91755x3);
        ArrayList<ContactPersonInfo> arrayList = this.f91913o;
        if (arrayList != null && arrayList.size() > 0) {
            this.f91748q3.f93338a.setVisibility(0);
            this.f91885e2.addPersonList(this.f91913o, 11);
            m99202Xd();
        } else {
            this.f91748q3.f93338a.setVisibility(8);
        }
        SelPersonInfo selPersonInfo = this.f91885e2;
        if (selPersonInfo != null) {
            this.f91913o = selPersonInfo.list_person;
        }
        Button button = this.f91840N;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: com.chaoxing.study.contacts.ui.h
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ChooseAllContactPersonnelFragment.m99205td(this.f92912a, view);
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
                C38006a.m156581c(ContactPersonFragment.f91794h3);
                arguments2.putInt("from_customized", this.f91837L1);
                arguments2.putString("unitFid", this.f91864X0);
                if (this.f91901k != null) {
                    m99389Vc();
                }
                arguments2.putString(Constants.KEY_SERVICE_ID, this.f91839M1);
                arguments2.putInt("fromNoticeReceiver", this.f91879c1);
                intent2.putExtras(arguments2);
                startActivityForResult(intent2, 1);
                C24204b.m98721i();
            }
        } else if (v11.getId() != C24133R.id.btnRight) {
            super.onClick(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.chaoxing.study.contacts.p267ui.ContactPersonFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f91748q3 = new SelSearchPersonView(this.f91875b0);
        this.f91743L3 = C24207u.m98746M(this.f91875b0);
        this.f91741J3 = this.f91875b0.getSupportLoaderManager();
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
