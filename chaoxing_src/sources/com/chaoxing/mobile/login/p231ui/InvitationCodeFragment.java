package com.chaoxing.mobile.login.p231ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.library.helper.C8162a;
import com.chaoxing.library.widget.CToolbar;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.login.ValidInvitationCodeResult;
import com.chaoxing.mobile.login.ValidateCodeParams;
import com.chaoxing.mobile.login.model.InviteHistory;
import com.chaoxing.mobile.login.p231ui.FlowView;
import com.chaoxing.mobile.login.p231ui.InvitationCodeFragment;
import com.chaoxing.mobile.login.persistence.C16780e;
import com.chaoxing.mobile.login.util.C16861a;
import com.chaoxing.mobile.main.C16968f;
import com.chaoxing.mobile.main.p235ui.C17118f;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResult;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeResultData;
import com.chaoxing.mobile.webapp.WebViewerParams;
import com.chaoxing.mobile.webapp.p260ui.WebAppCommonViewer;
import com.chaoxing.mobile.webapp.p260ui.WebAppViewerActivity;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.InterfaceC24070g0;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.contacts.C24169d;
import com.coremedia.iso.boxes.TrackReferenceTypeBox;
import com.fanzhou.util.C26115u;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.umeng.analytics.MobclickAgent;
import de.C32518b;
import ie.C33960f;
import ie.C33969o;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class InvitationCodeFragment extends BaseFragment implements View.OnClickListener, CToolbar.InterfaceC8173c, C8162a.d {

    /* renamed from: r */
    public static final String f59880r = "home_update";

    /* renamed from: e */
    public CToolbar f59881e;

    /* renamed from: f */
    public EditText f59882f;

    /* renamed from: g */
    public ImageView f59883g;

    /* renamed from: h */
    public Button f59884h;

    /* renamed from: i */
    public View f59885i;

    /* renamed from: j */
    public View f59886j;

    /* renamed from: k */
    public ImageView f59887k;

    /* renamed from: l */
    public FlowView f59888l;

    /* renamed from: o */
    public int f59891o;

    /* renamed from: m */
    public String f59889m = "";

    /* renamed from: n */
    public int f59890n = -1;

    /* renamed from: p */
    public final TextWatcher f59892p = new C16837a();

    /* renamed from: q */
    public final InputFilter f59893q = new C16838b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.InvitationCodeFragment$a */
    public class C16837a implements TextWatcher {
        public C16837a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable s11) {
            if (s11.length() > 0) {
                InvitationCodeFragment.this.f59883g.setVisibility(0);
            } else {
                InvitationCodeFragment.this.f59883g.setVisibility(8);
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
    /* renamed from: com.chaoxing.mobile.login.ui.InvitationCodeFragment$b */
    public class C16838b implements InputFilter {

        /* renamed from: a */
        public final Pattern f59895a = Pattern.compile("[🀀-🏿]|[🐀-\u1f7ff]|[🤀-\u1fbff]|[☀-⟿]", 66);

        public C16838b() {
        }

        @Override // android.text.InputFilter
        public CharSequence filter(CharSequence source, int start, int end, Spanned dest, int dstart, int dend) {
            if (!this.f59895a.matcher(source).find()) {
                return null;
            }
            C6518a.m23605j(C8104e.m30969l().m30979m(), C8207R.string.string_home_invite_record_not_support_emoji).m23623s();
            return "";
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.InvitationCodeFragment$c */
    public class C16839c implements Observer<C32518b<InviteCodeResult>> {

        /* renamed from: a */
        public final /* synthetic */ String f59897a;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.login.ui.InvitationCodeFragment$c$a */
        public class a implements InterfaceC24070g0 {

            /* renamed from: a */
            public final /* synthetic */ InviteCode f59899a;

            public a(final InviteCode val$selectedCode) {
                this.f59899a = val$selectedCode;
            }

            @Override // com.chaoxing.study.account.InterfaceC24070g0
            /* renamed from: a */
            public boolean mo65079a(Account account) {
                account.setInvitecode(this.f59899a.getDwcode());
                return true;
            }
        }

        public C16839c(final String val$invitatonCode) {
            this.f59897a = val$invitatonCode;
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable C32518b<InviteCodeResult> response) {
            if (response.m132375f()) {
                ((TextView) InvitationCodeFragment.this.f59885i.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.validating);
                InvitationCodeFragment.this.f59885i.setVisibility(0);
                return;
            }
            if (response.m132376g()) {
                InvitationCodeFragment.this.f59885i.setVisibility(8);
                InviteCodeResult inviteCodeResult = response.f125855c;
                InviteCodeResult inviteCodeResult2 = inviteCodeResult;
                int result = inviteCodeResult.getResult();
                if (result == 0) {
                    int errorCode = inviteCodeResult2.getErrorCode();
                    if (errorCode == -2) {
                        Account account = new Account();
                        account.setUid(inviteCodeResult2.getData().getNewfid() + "");
                        account.setDxfid(inviteCodeResult2.getData().getNewdxfid());
                        account.setSchoolname(inviteCodeResult2.getData().getNewfname());
                        InviteCodeManager.m88225n().m88229i(InvitationCodeFragment.this.getActivity(), account, inviteCodeResult2.getData().getLoginid(), this.f59897a);
                        InvitationCodeFragment.this.getActivity().finish();
                        return;
                    }
                    if (errorCode == -3) {
                        C6518a.m23606k(InvitationCodeFragment.this.getContext(), inviteCodeResult2.getErrorMsg()).m23623s();
                        InvitationCodeFragment.this.getActivity().finish();
                        AccountManager.m97946E().m98044x0();
                        return;
                    } else if (errorCode == -4) {
                        C6518a.m23606k(InvitationCodeFragment.this.getContext(), inviteCodeResult2.getErrorMsg()).m23623s();
                        InvitationCodeFragment.this.getActivity().finish();
                        return;
                    } else {
                        String errorMsg = inviteCodeResult2.getErrorMsg();
                        if (errorMsg == null) {
                            errorMsg = "邀请码验证失败";
                        }
                        C6518a.m23606k(InvitationCodeFragment.this.getContext(), errorMsg).m23623s();
                        return;
                    }
                }
                if (result == 1) {
                    InviteCode homeConfig = inviteCodeResult2.getData().getHomeConfig();
                    if (homeConfig != null) {
                        AccountManager.m97946E().m98006X0(new a(homeConfig));
                        C6518a.m23606k(InvitationCodeFragment.this.getContext(), response.f125855c.getMsg()).m23623s();
                    }
                    InvitationCodeFragment.this.getActivity().finish();
                    return;
                }
                if (result == 2) {
                    InviteCode homeConfig2 = inviteCodeResult2.getData().getHomeConfig();
                    if (homeConfig2 != null) {
                        if (homeConfig2.getIsActive() == 1) {
                            InviteCodeManager.m88225n().m88226A(InvitationCodeFragment.this.getContext(), homeConfig2);
                        }
                        C6518a.m23606k(InvitationCodeFragment.this.getContext(), inviteCodeResult2.getMsg()).m23623s();
                    }
                    Intent intent = new Intent();
                    intent.putExtra("refreshTabHost", true);
                    intent.putExtra(InviteCodeManager.f81663c, homeConfig2);
                    InvitationCodeFragment.this.getActivity().setResult(-1, intent);
                    InvitationCodeFragment.this.getActivity().finish();
                    return;
                }
                if (result == 3) {
                    AccountManager.m97946E().m97988O0();
                    return;
                }
                if (result == 4) {
                    InviteCodeManager.m88225n().m88237r(InvitationCodeFragment.this.getActivity(), inviteCodeResult2.getData());
                    InvitationCodeFragment.this.getActivity().finish();
                    return;
                } else if (result == 5) {
                    InvitationCodeFragment.this.m65205C9(response.f125855c.getSysid(), this.f59897a);
                    InvitationCodeFragment.this.m65211u9(inviteCodeResult2.getData());
                    return;
                } else {
                    if (result == 6 && inviteCodeResult2.getData().getBizType() == 1) {
                        InvitationCodeFragment.this.m65213y9(inviteCodeResult2.getData().getParams());
                        return;
                    }
                    return;
                }
            }
            if (response.m132373d()) {
                InvitationCodeFragment.this.f59885i.setVisibility(8);
                C6518a.m23606k(InvitationCodeFragment.this.getContext(), C33969o.m137222a(InvitationCodeFragment.this.getContext(), response.f125856d)).m23623s();
            }
        }
    }

    /* renamed from: A9 */
    private void m65191A9() {
        this.f59881e.getBottomLine().setVisibility(8);
        if (C26117w.m106865q(this.f59889m) || !this.f59889m.equals(f59880r)) {
            this.f59881e.getLeftAction().setVisibility(8);
        } else {
            this.f59881e.getLeftAction().setVisibility(0);
        }
        this.f59882f.requestFocus();
        this.f59882f.addTextChangedListener(this.f59892p);
        this.f59882f.setFilters(new InputFilter[]{this.f59893q});
        this.f59885i.setVisibility(8);
        C8162a.m31304d(getActivity(), this);
        m65207E9();
        m65210t9();
    }

    /* renamed from: k9 */
    public static /* synthetic */ void m65193k9(InvitationCodeFragment invitationCodeFragment, List list) {
        if (list != null) {
            invitationCodeFragment.getClass();
            if (!list.isEmpty()) {
                invitationCodeFragment.m65208F9(list);
                invitationCodeFragment.f59886j.setVisibility(0);
                return;
            }
        }
        invitationCodeFragment.f59886j.setVisibility(8);
    }

    /* renamed from: m9 */
    public static /* synthetic */ void m65195m9(InvitationCodeFragment invitationCodeFragment, Boolean bool) {
        if (bool == Boolean.TRUE) {
            invitationCodeFragment.m65210t9();
        } else {
            invitationCodeFragment.getClass();
        }
    }

    /* renamed from: s9 */
    private void m65201s9(final ValidInvitationCodeResult validResult) {
        if (validResult != null) {
            String des = validResult.getDes();
            if (C26117w.m106867s(des)) {
                des = "请完善信息";
            }
            String field = validResult.getField();
            Intent intent = new Intent(getActivity(), (Class<?>) CompleteValueActivity.class);
            intent.putExtra("title", des);
            intent.putExtra(TrackReferenceTypeBox.TYPE1, field);
            intent.putExtra(InviteCodeManager.f81663c, validResult.getInvitecode());
            intent.putExtra(C40304w.f146840t, this.f59890n);
            getActivity().startActivityForResult(intent, C17118f.f61101m);
        }
    }

    /* renamed from: C9 */
    public final void m65205C9(String sysid, String code) {
        if ("PcxMeet".equals(sysid) && C33960f.m137137m(code)) {
            C16780e.m65034l(code.trim());
        }
    }

    /* renamed from: F9 */
    public final void m65208F9(List<InviteHistory> inviteList) {
        ArrayList arrayList = new ArrayList();
        for (InviteHistory inviteHistory : inviteList) {
            if (!C26117w.m106867s(inviteHistory.getCode())) {
                arrayList.add(inviteHistory.getCode());
            }
        }
        this.f59888l.setData(arrayList);
    }

    /* renamed from: G9 */
    public final void m65209G9() {
        String string = this.f59882f.getText().toString();
        if (C26115u.m106829l(string)) {
            C6518a.m23605j(getActivity(), C8207R.string.inviteCode_cannot_empty).m23623s();
        } else {
            m65206D9(string);
            InviteCodeManager.m88225n().m88244y(this, string, this.f59890n, 0, this.f59891o, new C16839c(string));
        }
    }

    @Override // com.chaoxing.library.helper.C8162a.d
    /* renamed from: Y0 */
    public boolean mo31060Y0(Activity activity, boolean isVisible, int heightDiff) {
        if (isVisible) {
            return false;
        }
        this.f59882f.clearFocus();
        return false;
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f59881e = (CToolbar) view.findViewById(C8207R.id.toolbar);
        this.f59882f = (EditText) view.findViewById(C8207R.id.etInvitationCode);
        this.f59883g = (ImageView) view.findViewById(C8207R.id.iv_clear_code);
        this.f59884h = (Button) view.findViewById(C8207R.id.btnValidInviteCode);
        this.f59885i = view.findViewById(C8207R.id.pbWait);
        this.f59886j = view.findViewById(C8207R.id.rl_recent);
        this.f59887k = (ImageView) view.findViewById(C8207R.id.iv_delete_recent);
        this.f59888l = (FlowView) view.findViewById(C8207R.id.view_flow);
        this.f59881e.setOnActionClickListener(this);
        this.f59883g.setOnClickListener(this);
        this.f59884h.setOnClickListener(this);
        this.f59887k.setOnClickListener(this);
        this.f59888l.setCallback(new FlowView.InterfaceC16833a() { // from class: mj.b
            @Override // com.chaoxing.mobile.login.p231ui.FlowView.InterfaceC16833a
            /* renamed from: a */
            public final void mo65188a(String str) {
                this.f139318a.m65204B9(str);
            }
        });
    }

    /* renamed from: u9 */
    public final void m65211u9(InviteCodeResultData validResult) {
        if (validResult != null) {
            int toolbarType = validResult.getToolbarType();
            new Intent();
            Intent intent = toolbarType == 2 ? new Intent(getContext(), (Class<?>) WebAppCommonViewer.class) : new Intent(getContext(), (Class<?>) WebAppViewerActivity.class);
            WebViewerParams webViewerParams = new WebViewerParams();
            webViewerParams.setUseClientTool(toolbarType);
            webViewerParams.setUrl(validResult.getUrl());
            webViewerParams.setShowCloseBtnOnForwardPage(1);
            intent.putExtra("webViewerParams", webViewerParams);
            getActivity().startActivity(intent);
            if (validResult.getAbandonFlag() == 1) {
                getActivity().finish();
            }
        }
    }

    /* renamed from: x9 */
    public final void m65212x9(Account unit, int accountType, String inviteCode) {
        Intent intent = new Intent(getActivity(), (Class<?>) ValidInvitationCodeActivity.class);
        intent.putExtra(C40304w.f146840t, accountType);
        intent.putExtra("unitInfo", unit);
        intent.putExtra(InviteCodeManager.f81663c, inviteCode);
        if (!C26117w.m106865q(this.f59889m)) {
            intent.putExtra("fromWhere", this.f59889m);
        }
        getActivity().startActivityForResult(intent, 886);
    }

    /* renamed from: l9 */
    public static /* synthetic */ void m65194l9(InvitationCodeFragment invitationCodeFragment, String str) {
        invitationCodeFragment.getClass();
        if (C33960f.m137137m(str)) {
            invitationCodeFragment.f59882f.setText(str);
            EditText editText = invitationCodeFragment.f59882f;
            editText.setSelection(editText.length());
            return;
        }
        invitationCodeFragment.f59882f.setText("");
    }

    /* renamed from: v9 */
    private void m65202v9() {
        AccountManager.m97946E().m97988O0();
    }

    /* renamed from: w9 */
    private void m65203w9(int resultCode, Intent intent) {
        if (isAdded()) {
            getActivity().setResult(resultCode, intent);
            getActivity().finish();
        }
    }

    /* renamed from: B9 */
    public final void m65204B9(String code) {
        if (C33960f.m137137m(code)) {
            this.f59882f.setText(code);
            this.f59882f.setSelection(code.length());
            onClick(this.f59884h);
        }
    }

    /* renamed from: D9 */
    public final void m65206D9(String inviteCode) {
        C16780e.m65027e(inviteCode).observe(getViewLifecycleOwner(), new Observer() { // from class: mj.c
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InvitationCodeFragment.m65195m9(this.f139319a, (Boolean) obj);
            }
        });
    }

    /* renamed from: E9 */
    public final void m65207E9() {
        C16780e.m65031i().observe(getViewLifecycleOwner(), new Observer() { // from class: mj.e
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InvitationCodeFragment.m65194l9(this.f139321a, (String) obj);
            }
        });
    }

    @Override // com.chaoxing.library.widget.CToolbar.InterfaceC8173c
    public void onActionClick(CToolbar toolbar, View actionView) {
        if (toolbar.getLeftAction() == actionView) {
            m65203w9(0, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m65191A9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 886 && resultCode == -1) {
            m65203w9(-1, data);
            return;
        }
        if (requestCode == 884 && resultCode == -1) {
            C16861a.m65272a(getActivity());
            C24169d.m98307S(getContext()).m98365h0(null);
            Intent intent = new Intent();
            intent.putExtra("isSwitchAccount", true);
            m65203w9(-1, intent);
            return;
        }
        if (requestCode == 885 && resultCode == -1) {
            m65203w9(-1, data);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59884h) {
            MobclickAgent.onEvent(getActivity(), InviteCodeManager.f81663c);
            m65209G9();
            m65214z9(v11);
        } else if (v11 == this.f59883g) {
            this.f59882f.setText("");
        } else if (v11 == this.f59887k) {
            C16780e.m65028f();
            this.f59886j.setVisibility(8);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.f59889m = getArguments().getString("fromWhere");
            this.f59890n = getArguments().getInt(C40304w.f146840t);
            this.f59891o = getArguments().getInt("mustBindHome");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.invitation_layout, container, false);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: t9 */
    public final void m65210t9() {
        C16780e.m65026d().observe(getViewLifecycleOwner(), new Observer() { // from class: mj.d
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                InvitationCodeFragment.m65193k9(this.f139320a, (List) obj);
            }
        });
    }

    /* renamed from: y9 */
    public final void m65213y9(ValidateCodeParams params) {
        String str;
        String str2 = null;
        if (params.getPuid() != 0) {
            str = params.getPuid() + "";
        } else {
            str = null;
        }
        if (params.getUid() != 0) {
            str2 = params.getUid() + "";
        }
        C16968f.m65722w(requireContext(), str2, str, "input");
    }

    /* renamed from: z9 */
    public void m65214z9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }
}
