package com.chaoxing.mobile.login.p231ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.study.home.invitecode.InviteCodeManager;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.account.C24062c0;
import com.chaoxing.study.account.InterfaceC24057a;
import com.chaoxing.study.account.model.Account;
import com.chaoxing.study.account.model.AccountInfoMerge;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import tg.C40304w;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ValidInvitationCodeFragment extends DefaultFragment implements View.OnClickListener {

    /* renamed from: g */
    public EditText f59967g;

    /* renamed from: h */
    public EditText f59968h;

    /* renamed from: i */
    public Button f59969i;

    /* renamed from: j */
    public Button f59970j;

    /* renamed from: k */
    public TextView f59971k;

    /* renamed from: l */
    public TextView f59972l;

    /* renamed from: m */
    public ImageView f59973m;

    /* renamed from: n */
    public View f59974n;

    /* renamed from: o */
    public TextView f59975o;

    /* renamed from: p */
    public int f59976p;

    /* renamed from: q */
    public Account f59977q;

    /* renamed from: r */
    public String f59978r;

    /* renamed from: s */
    public String f59979s = "";

    /* renamed from: t */
    public InterfaceC24057a f59980t = new C16860b();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.ValidInvitationCodeFragment$a */
    public class C16859a implements TextView.OnEditorActionListener {
        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (actionId != 6) {
                return false;
            }
            ValidInvitationCodeFragment.this.m65268A9();
            ValidInvitationCodeFragment.this.m65270w9(v11);
            return true;
        }

        public C16859a() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.login.ui.ValidInvitationCodeFragment$b */
    public class C16860b extends C24062c0 {
        public C16860b() {
        }

        @Override // com.chaoxing.study.account.C24062c0, com.chaoxing.study.account.InterfaceC24057a
        /* renamed from: a */
        public void mo25592a() {
            ValidInvitationCodeFragment.this.getActivity().setResult(-1);
            ValidInvitationCodeFragment.this.getActivity().finish();
        }
    }

    private void initView(View rootView) {
        this.f59971k = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f59967g = (EditText) rootView.findViewById(C8207R.id.etAccount);
        this.f59968h = (EditText) rootView.findViewById(C8207R.id.etPassword);
        this.f59969i = (Button) rootView.findViewById(C8207R.id.btnVerify);
        this.f59973m = (ImageView) rootView.findViewById(C8207R.id.btnDone);
        this.f59974n = rootView.findViewById(C8207R.id.pbValidWait);
        this.f59970j = (Button) rootView.findViewById(C8207R.id.btnBack);
        this.f59972l = (TextView) rootView.findViewById(C8207R.id.tvInviteCodeUnit);
        this.f59975o = (TextView) rootView.findViewById(C8207R.id.tvLoginSuccess);
        this.f59973m.setVisibility(8);
        this.f59970j.setVisibility(0);
        this.f59971k.setText(C8207R.string.valid_inviteCode_title);
        this.f59967g.setImeOptions(5);
        this.f59968h.setImeOptions(6);
        this.f59968h.setOnEditorActionListener(new C16859a());
        this.f59969i.setOnClickListener(this);
        this.f59970j.setOnClickListener(this);
    }

    /* renamed from: x9 */
    private void m65266x9() {
        Account account = this.f59977q;
        if (account == null) {
            return;
        }
        this.f59972l.setText(account.getSchoolname());
    }

    /* renamed from: A9 */
    public void m65268A9() {
        String strTrim = this.f59967g.getText().toString().trim();
        String string = this.f59968h.getText().toString();
        if (C26117w.m106867s(strTrim)) {
            C6518a.m23606k(getActivity(), String.format(getString(C8207R.string.account_cannot_empty), this.f59967g.getHint())).m23623s();
            return;
        }
        if (C26117w.m106867s(string)) {
            C6518a.m23605j(getActivity(), C8207R.string.password_cannot_empty).m23623s();
            return;
        }
        Account account = new Account();
        account.setFid(this.f59977q.getFid());
        account.setName(strTrim);
        account.setLoginId(this.f59976p);
        AccountManager.m97946E().m97980K0(m65269v9(this.f59977q, account, this.f59976p), 3);
    }

    /* renamed from: y9 */
    private void m65267y9() {
        AccountInfoMerge accountInfoMergeM97975I = AccountManager.m97946E().m97975I(this.f59976p);
        if (accountInfoMergeM97975I != null) {
            if (!C26117w.m106865q(accountInfoMergeM97975I.getTipUname())) {
                this.f59967g.setHint(accountInfoMergeM97975I.getTipUname());
            }
            if (!C26117w.m106865q(accountInfoMergeM97975I.getTipPwd())) {
                this.f59968h.setHint(accountInfoMergeM97975I.getTipPwd());
            }
            if (!C26117w.m106865q(this.f59979s) && this.f59979s.equals(InvitationCodeFragment.f59880r)) {
                this.f59975o.setText(String.format(getString(C8207R.string.valid_inviteCode_input_tip), accountInfoMergeM97975I.getTipUname()).substring(4));
                return;
            } else {
                this.f59975o.setText(String.format(getString(C8207R.string.valid_inviteCode_input_tip), accountInfoMergeM97975I.getTipUname()));
                return;
            }
        }
        this.f59967g.setHint(C8207R.string.account_hint);
        this.f59968h.setHint(C8207R.string.passwd_lend);
        if (!C26117w.m106865q(this.f59979s) && this.f59979s.equals(InvitationCodeFragment.f59880r)) {
            this.f59975o.setText(String.format(getString(C8207R.string.valid_inviteCode_input_tip), getString(C8207R.string.account_hint)).substring(4));
        } else {
            this.f59975o.setText(String.format(getString(C8207R.string.valid_inviteCode_input_tip), getString(C8207R.string.account_hint)));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f59970j) {
            m65271z9();
        } else if (v11 == this.f59969i) {
            m65268A9();
            m65270w9(v11);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            this.f59976p = getArguments().getInt(C40304w.f146840t);
            this.f59977q = (Account) getArguments().getParcelable("unitInfo");
            this.f59978r = getArguments().getString(InviteCodeManager.f81663c);
            this.f59979s = getArguments().getString("fromWhere");
        }
        AccountManager.m97946E().m98021l(this, this.f59980t);
        if (this.f59977q == null) {
            getActivity().finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.verify_invitation_layout, (ViewGroup) null);
        initView(viewInflate);
        m65267y9();
        m65266x9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        AccountManager.m97946E().m97972G0(this.f59980t);
        super.onDestroyView();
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

    /* renamed from: v9 */
    public final String m65269v9(Account unit, Account user, int accountType) throws UnsupportedEncodingException {
        String strEncode;
        AccountInfoMerge accountInfoMergeM97975I = AccountManager.m97946E().m97975I(accountType);
        if (accountInfoMergeM97975I == null) {
            return "";
        }
        String boundUrl = accountInfoMergeM97975I.getBoundUrl();
        if (!C26117w.m106867s(boundUrl)) {
            try {
                strEncode = URLEncoder.encode(AccountManager.m97946E().m97989P(), "UTF-8");
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
                strEncode = "";
            }
            return boundUrl.replace("${uname}", strEncode).replace("${pwd}", "").replace("${ppfid}", unit.getFid()).replace("${dxfid}", unit.getDxfid()) + "&invitecode=" + this.f59978r + "&encrypted=0";
        }
        return boundUrl;
    }

    /* renamed from: w9 */
    public void m65270w9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    /* renamed from: z9 */
    public void m65271z9() {
        getActivity().setResult(0);
        getActivity().finish();
    }
}
