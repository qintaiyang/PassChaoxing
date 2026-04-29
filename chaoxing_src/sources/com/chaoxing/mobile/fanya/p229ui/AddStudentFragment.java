package com.chaoxing.mobile.fanya.p229ui;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.util.C6778g;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.fanya.p229ui.C13162a1;
import com.chaoxing.mobile.forward.C13436b;
import com.chaoxing.mobile.study.course.AbstractC22114a;
import com.chaoxing.mobile.study.course.InterfaceC22118e;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.contacts.ChooseMember;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.AddMemberFragment;
import com.fanzhou.C25727R;
import com.fanzhou.loader.Result;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import de.C32518b;
import de.C32535s;
import ge.C33346i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;
import p746lm.InterfaceC37478d;
import p963tb.C40267b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class AddStudentFragment extends AddMemberFragment {

    /* renamed from: S */
    public static final int f42365S = 65522;

    /* renamed from: L */
    public String f42366L;

    /* renamed from: M */
    public String f42367M;

    /* renamed from: N */
    public int f42368N;

    /* renamed from: O */
    public boolean f42369O;

    /* renamed from: P */
    public List<ChooseMember> f42370P;

    /* renamed from: Q */
    public C13162a1 f42371Q;

    /* renamed from: R */
    public InterfaceC12321e f42372R;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddStudentFragment$a */
    public class C12317a implements Observer<C32518b<Result>> {
        public C12317a() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<Result> apiResponse) {
            if (apiResponse.m132375f()) {
                AddStudentFragment.this.m98904M9();
                return;
            }
            if (apiResponse.m132376g()) {
                AddStudentFragment.this.m98900H9();
                if (AddStudentFragment.this.f42371Q != null) {
                    AddStudentFragment.this.f42371Q.onComplete();
                }
                Result result = apiResponse.f125855c;
                if (!C26117w.m106865q(result.getRawData())) {
                    AddStudentFragment.this.m47644ha(result);
                    return;
                }
                String message = result.getMessage();
                C6518a.m23606k(AddStudentFragment.this.f91368e, message).m23623s();
                AddStudentFragment.this.m47641ea(message);
                return;
            }
            apiResponse.m132373d();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddStudentFragment$b */
    public class C12318b extends AbstractC22114a<Result> {
        public C12318b(Context context, LifecycleOwner owner, InterfaceC22118e callback) {
            super(context, owner, callback);
        }

        @Override // com.chaoxing.mobile.study.course.AbstractC22114a
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public Result mo25639c(String json) throws IOException {
            Result result = new Result();
            result.setRawData(json);
            return result;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddStudentFragment$c */
    public class DialogInterfaceOnClickListenerC12319c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC12319c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            if (!AddStudentFragment.this.f42369O) {
                AddStudentFragment addStudentFragment = AddStudentFragment.this;
                addStudentFragment.m47638Z9(addStudentFragment.f42370P);
            } else if (AddStudentFragment.this.f42371Q != null) {
                AddStudentFragment.this.f42371Q.m50741h();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddStudentFragment$d */
    public class C12320d implements C13162a1.e {
        public C12320d() {
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13162a1.e
        /* renamed from: d */
        public void mo47649d(String content) {
            AddStudentFragment addStudentFragment = AddStudentFragment.this;
            addStudentFragment.m47642fa(content, addStudentFragment.f42370P);
        }

        @Override // com.chaoxing.mobile.fanya.p229ui.C13162a1.e
        /* renamed from: c */
        public void mo47648c() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.fanya.ui.AddStudentFragment$e */
    public interface InterfaceC12321e {
        void onComplete();
    }

    /* renamed from: aa */
    private JSONObject m47634aa(ContactPersonInfo person) {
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

    /* renamed from: ba */
    public static AddStudentFragment m47635ba(Bundle args) {
        AddStudentFragment addStudentFragment = new AddStudentFragment();
        addStudentFragment.setArguments(args);
        return addStudentFragment;
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment
    /* renamed from: N9 */
    public void mo47636N9(List<ChooseMember> memberList) {
        this.f42370P = memberList;
        if (this.f42369O) {
            m47639ca();
        } else {
            m47638Z9(memberList);
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment
    /* renamed from: P9 */
    public void mo47637P9(EditText etContact) {
        etContact.setHint("输入邮箱/手机号/学号");
    }

    /* renamed from: Z9 */
    public void m47638Z9(List<ChooseMember> memberList) {
        m47642fa("", memberList);
    }

    /* renamed from: ca */
    public final void m47639ca() {
        C13162a1 c13162a1 = new C13162a1(this);
        this.f42371Q = c13162a1;
        c13162a1.m50744k(this.f91384u, new C12320d());
    }

    /* renamed from: da */
    public void m47640da(InterfaceC12321e onSubmitListener) {
        this.f42372R = onSubmitListener;
    }

    /* renamed from: ea */
    public void m47641ea(String msg) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.setTitle(C25727R.string.prompt);
        customerDialog.m24858C(msg).m24869N("重试", new DialogInterfaceOnClickListenerC12319c()).m24864I(EditorForHtmlFragment.f41743O1, null);
        customerDialog.show();
        C6778g.m24682d().m24683a(customerDialog);
    }

    /* renamed from: fa */
    public void m47642fa(String content, List<ChooseMember> memberList) {
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb2 = new StringBuilder();
            for (ChooseMember chooseMember : memberList) {
                if (chooseMember.getMemberType() == ChooseMember.MEMBER_TYPE.PERSONAL.ordinal()) {
                    JSONObject jSONObjectM47634aa = m47634aa(chooseMember.getPersonal());
                    if (jSONObjectM47634aa != null) {
                        jSONArray.put(jSONObjectM47634aa);
                    }
                } else if (chooseMember.getMemberType() == ChooseMember.MEMBER_TYPE.GROUP.ordinal()) {
                    arrayList.add(chooseMember);
                }
            }
            if (this.f42369O) {
                int i11 = 0;
                while (i11 < arrayList.size()) {
                    ChooseMember chooseMember2 = (ChooseMember) arrayList.get(i11);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(chooseMember2.getGroup().getId());
                    sb3.append(i11 < arrayList.size() + (-1) ? "," : "");
                    sb2.append(sb3.toString());
                    i11++;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("memberInfo", jSONArray);
            Object string = jSONObject.toString();
            HashMap<String, Object> map = new HashMap<>();
            map.put("classId", this.f42366L);
            map.put("courseId", this.f42367M);
            map.put("memberType", Integer.valueOf(this.f42368N));
            map.put("needVerification", Boolean.valueOf(this.f42369O));
            if (this.f42369O) {
                map.put(RemoteMessageConst.MessageBody.MSG_CONTENT, content);
            }
            map.put("memberInfo", string);
            if (!C26117w.m106865q(sb2.toString())) {
                map.put("groupIds", sb2);
            }
            m47643ga(content, memberList, map, this.f42369O ? C21883s.m87060g() : C21883s.m87045f());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: ga */
    public final void m47643ga(final String content, final List<ChooseMember> memberList, HashMap<String, Object> map, String apiUrl) {
        ((InterfaceC37478d) new C33346i().m135176k(new C12318b(getContext(), this, new InterfaceC22118e() { // from class: com.chaoxing.mobile.fanya.ui.a
            @Override // com.chaoxing.mobile.study.course.InterfaceC22118e
            /* renamed from: a */
            public final void mo25642a() {
                this.f45093a.m47642fa(content, memberList);
            }
        })).m135169d(C32535s.a.f125886a, C40267b.f146614d).m160426g(InterfaceC37478d.class)).m154083J0(apiUrl, map).observe(this, new C12317a());
    }

    /* renamed from: ha */
    public final void m47644ha(Result data) {
        try {
            InterfaceC12321e interfaceC12321e = this.f42372R;
            if (interfaceC12321e != null) {
                interfaceC12321e.onComplete();
            }
            JSONObject jSONObject = new JSONObject(data.getRawData());
            if (jSONObject.optInt("result") != 1) {
                String strOptString = jSONObject.optString("errorMsg");
                if (C26117w.m106865q(strOptString)) {
                    return;
                }
                C6518a.m23606k(this.f91368e, strOptString).m23623s();
                return;
            }
            String strOptString2 = jSONObject.optString("msg");
            if (!C26117w.m106865q(strOptString2)) {
                C6518a.m23606k(this.f91368e, strOptString2).m23623s();
            }
            C13162a1 c13162a1 = this.f42371Q;
            if (c13162a1 != null) {
                c13162a1.m50738e();
            }
            this.f91368e.setResult(-1);
            this.f91368e.finish();
        } catch (Exception e11) {
            e11.printStackTrace();
            Activity activity = this.f91368e;
            C6518a.m23606k(activity, C26119y.m106895L(activity, e11)).m23623s();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment
    /* renamed from: y9 */
    public void mo47645y9(String name, String contact) {
        m98901I9(this.f91382s);
        WebViewerParams webViewerParams = new WebViewerParams();
        webViewerParams.setUrl(C21883s.m87085h9(this.f42366L, this.f42367M, contact));
        webViewerParams.setUseClientTool(1);
        Intent intent = new Intent(this.f91368e, (Class<?>) WebAppViewerActivity.class);
        intent.putExtra("webViewerParams", webViewerParams);
        getActivity().startActivityForResult(intent, 65522);
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        Bundle bundleExtra;
        ContactPersonInfo contactPersonInfo;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 65522 && resultCode == -1 && data != null && (bundleExtra = data.getBundleExtra("data")) != null && (contactPersonInfo = (ContactPersonInfo) bundleExtra.getParcelable("personal")) != null) {
            m98906w9(contactPersonInfo);
            m98898F9();
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment, androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        Bundle arguments = getArguments();
        this.f42366L = arguments.getString("classId");
        this.f42367M = arguments.getString("courseId");
        this.f42369O = arguments.getBoolean("needVerification");
        this.f42368N = arguments.getInt("memberType");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewOnCreateView;
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment, androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // com.chaoxing.study.contacts.p267ui.AddMemberFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }
}
