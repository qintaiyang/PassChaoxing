package com.chaoxing.mobile.group;

import android.app.Dialog;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.study.account.AccountManager;
import com.fanzhou.loader.DepDataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.networkbench.agent.impl.fragmentadapt.FragmentTrackHelper;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class JoinGroupWithDialogHelper extends DialogFragment {

    /* renamed from: l */
    public static final String f46536l = "group";

    /* renamed from: m */
    public static final String f46537m = "folderid";

    /* renamed from: n */
    public static final int f46538n = 240;

    /* renamed from: d */
    public EditText f46539d;

    /* renamed from: e */
    public RelativeLayout f46540e;

    /* renamed from: f */
    public ProgressBar f46541f;

    /* renamed from: g */
    public Button f46542g;

    /* renamed from: h */
    public LoaderManager f46543h;

    /* renamed from: i */
    public Group f46544i;

    /* renamed from: j */
    public String f46545j;

    /* renamed from: k */
    public InterfaceC13542d f46546k;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.JoinGroupWithDialogHelper$a */
    public class ViewOnClickListenerC13539a implements View.OnClickListener {
        public ViewOnClickListenerC13539a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JoinGroupWithDialogHelper joinGroupWithDialogHelper = JoinGroupWithDialogHelper.this;
            joinGroupWithDialogHelper.m52166q9(joinGroupWithDialogHelper.f46539d);
            JoinGroupWithDialogHelper.this.dismissAllowingStateLoss();
            if (JoinGroupWithDialogHelper.this.f46546k != null) {
                JoinGroupWithDialogHelper.this.f46546k.mo52173c();
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.JoinGroupWithDialogHelper$b */
    public class ViewOnClickListenerC13540b implements View.OnClickListener {
        public ViewOnClickListenerC13540b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JoinGroupWithDialogHelper joinGroupWithDialogHelper = JoinGroupWithDialogHelper.this;
            joinGroupWithDialogHelper.m52170u9(joinGroupWithDialogHelper.f46539d.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.group.JoinGroupWithDialogHelper$c */
    public class ViewOnClickListenerC13541c implements View.OnClickListener {
        public ViewOnClickListenerC13541c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            JoinGroupWithDialogHelper joinGroupWithDialogHelper = JoinGroupWithDialogHelper.this;
            joinGroupWithDialogHelper.m52170u9(joinGroupWithDialogHelper.f46539d.getText().toString().trim());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.JoinGroupWithDialogHelper$d */
    public interface InterfaceC13542d {
        /* renamed from: a */
        void mo52172a(TData<String> data);

        /* renamed from: c */
        void mo52173c();

        /* renamed from: d */
        void mo52174d(Group group, String msg);

        /* renamed from: e */
        void mo52175e(String failedMessage);

        void onRequestStart();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.JoinGroupWithDialogHelper$e */
    public class C13543e implements LoaderManager.LoaderCallbacks<TData<String>> {

        /* renamed from: a */
        public HashMap<String, String> f46550a;

        public C13543e(HashMap<String, String> fieldsMap) {
            this.f46550a = fieldsMap;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<TData<String>> loader, TData<String> data) {
            JoinGroupWithDialogHelper.this.f46543h.destroyLoader(240);
            JoinGroupWithDialogHelper.this.f46541f.setVisibility(4);
            JoinGroupWithDialogHelper.this.f46540e.setEnabled(true);
            JoinGroupWithDialogHelper.this.f46542g.setEnabled(true);
            JoinGroupWithDialogHelper.this.f46542g.setTextColor(Color.parseColor("#FF0099FF"));
            if (data.getResult() == 1) {
                C6518a.m23605j(JoinGroupWithDialogHelper.this.getContext(), C8207R.string.send_success).m23623s();
                JoinGroupWithDialogHelper joinGroupWithDialogHelper = JoinGroupWithDialogHelper.this;
                joinGroupWithDialogHelper.m52166q9(joinGroupWithDialogHelper.f46539d);
                JoinGroupWithDialogHelper.this.dismissAllowingStateLoss();
                if (JoinGroupWithDialogHelper.this.f46546k != null) {
                    JoinGroupWithDialogHelper.this.f46546k.mo52174d(JoinGroupWithDialogHelper.this.f46544i, data.getMsg());
                }
            } else if (JoinGroupWithDialogHelper.this.f46546k != null) {
                JoinGroupWithDialogHelper.this.f46546k.mo52175e(data.getErrorMsg());
            }
            if (JoinGroupWithDialogHelper.this.f46546k != null) {
                JoinGroupWithDialogHelper.this.f46546k.mo52172a(data);
            }
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<TData<String>> onCreateLoader(int id2, Bundle args) {
            if (id2 != 240) {
                return null;
            }
            args.putSerializable("fieldsMap", this.f46550a);
            return new DepDataLoader(JoinGroupWithDialogHelper.this.getActivity(), args, String.class);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<TData<String>> loader) {
        }
    }

    private void initView(View view) {
        this.f46539d = (EditText) view.findViewById(C8207R.id.etContent);
        ((Button) view.findViewById(C8207R.id.btnNegative)).setOnClickListener(new ViewOnClickListenerC13539a());
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C8207R.id.rlPositive);
        this.f46540e = relativeLayout;
        relativeLayout.setOnClickListener(new ViewOnClickListenerC13540b());
        this.f46541f = (ProgressBar) view.findViewById(C8207R.id.pbLoading);
        Button button = (Button) view.findViewById(C8207R.id.btnPositive);
        this.f46542g = button;
        button.setOnClickListener(new ViewOnClickListenerC13541c());
    }

    /* renamed from: t9 */
    public static JoinGroupWithDialogHelper m52169t9(Bundle bundle) {
        JoinGroupWithDialogHelper joinGroupWithDialogHelper = new JoinGroupWithDialogHelper();
        joinGroupWithDialogHelper.setArguments(bundle);
        return joinGroupWithDialogHelper;
    }

    /* renamed from: u9 */
    public void m52170u9(String content) {
        this.f46543h.destroyLoader(240);
        this.f46541f.setVisibility(0);
        this.f46540e.setEnabled(false);
        this.f46542g.setEnabled(false);
        this.f46542g.setTextColor(Color.parseColor("#FF666666"));
        InterfaceC13542d interfaceC13542d = this.f46546k;
        if (interfaceC13542d != null) {
            interfaceC13542d.onRequestStart();
        }
        Bundle bundle = new Bundle();
        Group group = this.f46544i;
        String strM86772Lb = C21883s.m86772Lb(AccountManager.m97946E().m97969F().getUid(), this.f46544i.getId(), 1, this.f46545j, (group == null || TextUtils.isEmpty(group.getBbsid())) ? "" : this.f46544i.getBbsid());
        HashMap map = new HashMap();
        try {
            if (!C26117w.m106865q(content)) {
                map.put("joinDesc", content);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        bundle.putString("url", strM86772Lb);
        this.f46543h.initLoader(240, bundle, new C13543e(map));
    }

    /* renamed from: v9 */
    public void m52171v9(InterfaceC13542d requestListener) {
        this.f46546k = requestListener;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: q9 */
    public void m52166q9(View view) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* renamed from: r9 */
    private void m52167r9() {
        this.f46543h = getLoaderManager();
    }

    /* renamed from: s9 */
    private boolean m52168s9() {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return false;
        }
        this.f46544i = (Group) arguments.getParcelable("group");
        this.f46545j = arguments.getString(f46537m, "0");
        if (this.f46544i == null) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        dialogOnCreateDialog.getWindow().requestFeature(1);
        Window window = dialogOnCreateDialog.getWindow();
        window.setBackgroundDrawable(new ColorDrawable(0));
        window.setLayout(-1, -1);
        return dialogOnCreateDialog;
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = LayoutInflater.from(getContext()).inflate(C8207R.layout.pw_join_group_request, (ViewGroup) null);
        if (!m52168s9()) {
            dismissAllowingStateLoss();
        }
        initView(viewInflate);
        m52167r9();
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onHiddenChanged(boolean z11) {
        super.onHiddenChanged(z11);
        FragmentTrackHelper.trackOnHiddenChanged(this, z11);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onPause() {
        super.onPause();
        FragmentTrackHelper.trackFragmentPause(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        Window window = getDialog().getWindow();
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.width = -1;
        attributes.height = -1;
        window.setAttributes(attributes);
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    @Override // androidx.fragment.app.Fragment
    @NBSInstrumented
    public void setUserVisibleHint(boolean z11) {
        super.setUserVisibleHint(z11);
        FragmentTrackHelper.trackFragmentSetUserVisibleHint(this, z11);
    }
}
