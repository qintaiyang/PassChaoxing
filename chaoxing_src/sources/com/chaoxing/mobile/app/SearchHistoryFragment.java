package com.chaoxing.mobile.app;

import am.C0163c;
import am.C0164d;
import android.app.Activity;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.util.C6784m;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.widget.WordWrapView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class SearchHistoryFragment extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public View f27037e;

    /* renamed from: f */
    public WordWrapView f27038f;

    /* renamed from: g */
    public ImageView f27039g;

    /* renamed from: h */
    public TextView f27040h;

    /* renamed from: i */
    public C2994b f27041i;

    /* renamed from: k */
    public InterfaceC8270d f27043k;

    /* renamed from: l */
    public int f27044l;

    /* renamed from: n */
    public TextView f27046n;

    /* renamed from: o */
    public TextView f27047o;

    /* renamed from: p */
    public TextView f27048p;

    /* renamed from: q */
    public TextView f27049q;

    /* renamed from: r */
    public InterfaceC8269c f27050r;

    /* renamed from: j */
    public List<C0163c> f27042j = new ArrayList();

    /* renamed from: m */
    public boolean f27045m = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.app.SearchHistoryFragment$a */
    public class ViewOnClickListenerC8267a implements View.OnClickListener {
        public ViewOnClickListenerC8267a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SearchHistoryFragment.this.m31712d(((TextView) v11).getText().toString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.SearchHistoryFragment$b */
    public class DialogInterfaceOnClickListenerC8268b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC8268b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SearchHistoryFragment.this.m31713k9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.SearchHistoryFragment$c */
    public interface InterfaceC8269c {
        /* renamed from: d1 */
        void mo31698d1(int range);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.app.SearchHistoryFragment$d */
    public interface InterfaceC8270d {
        /* renamed from: d */
        void mo31670d(String kw2);
    }

    /* renamed from: v9 */
    public final void m31723v9() {
        m31711M7(null);
    }

    /* renamed from: x9 */
    public void m31724x9() {
        m31711M7(null);
    }

    /* renamed from: w9 */
    private void m31710w9() {
        if (this.f27042j.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C25727R.string.comment_delete_all));
        customerDialog.m24864I(getString(C25727R.string.comment_cancle), null);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC8268b());
        customerDialog.show();
    }

    /* renamed from: M7 */
    public void m31711M7(String keyword) {
        this.f27042j.clear();
        this.f27038f.removeAllViews();
        if (!TextUtils.isEmpty(keyword)) {
            C0163c c0163cM4533j = this.f27041i.m4533j(this.f27044l, keyword);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                this.f27041i.m4538p(c0163cM4533j);
            } else {
                C0163c c0163c = new C0163c();
                c0163c.m920f(1);
                c0163c.m923i(System.currentTimeMillis());
                c0163c.m921g(keyword);
                c0163c.m924j(this.f27044l);
                this.f27041i.m4536n(c0163c);
            }
        }
        m31716n9(this.f27042j);
        if (isAdded()) {
            for (int i11 = 0; i11 < this.f27042j.size(); i11++) {
                View viewM31714l9 = m31714l9(this.f27042j.get(i11).m916b());
                if (viewM31714l9 != null) {
                    this.f27038f.addView(viewM31714l9);
                }
            }
        }
        m31718q9();
    }

    /* renamed from: d */
    public void m31712d(String keyWord) {
        InterfaceC8270d interfaceC8270d = this.f27043k;
        if (interfaceC8270d != null) {
            interfaceC8270d.mo31670d(keyWord);
        }
    }

    /* renamed from: k9 */
    public final void m31713k9() {
        this.f27038f.removeAllViews();
        this.f27042j.clear();
        this.f27041i.m4530g(this.f27044l);
        m31718q9();
    }

    /* renamed from: n9 */
    public final void m31716n9(List<C0163c> searchHistoryList) {
        List<C0163c> listM4534k = this.f27041i.m4534k(this.f27044l);
        if (listM4534k != null) {
            if (searchHistoryList.size() > 10) {
                List<C0163c> listSubList = listM4534k.subList(0, 10);
                searchHistoryList.addAll(listSubList);
                listSubList.clear();
            } else {
                searchHistoryList.addAll(listM4534k);
            }
            listM4534k.clear();
        }
    }

    /* renamed from: q9 */
    public final void m31718q9() {
        if (this.f27040h != null) {
            List<C0163c> list = this.f27042j;
            if (list != null && !list.isEmpty()) {
                View view = this.f27037e;
                if (view != null) {
                    view.setVisibility(0);
                    return;
                } else {
                    this.f27040h.setVisibility(8);
                    return;
                }
            }
            View view2 = this.f27037e;
            if (view2 != null) {
                view2.setVisibility(8);
            } else {
                this.f27040h.setText(getString(C25727R.string.public_search_no_search_history));
                this.f27040h.setVisibility(0);
            }
        }
    }

    /* renamed from: s9 */
    public void m31720s9(InterfaceC8269c onRangeSelect) {
        this.f27050r = onRangeSelect;
    }

    /* renamed from: t9 */
    public void m31721t9(InterfaceC8270d ondoSearchListener) {
        this.f27043k = ondoSearchListener;
    }

    /* renamed from: u9 */
    public void m31722u9(boolean showDeleteDialog) {
        this.f27045m = showDeleteDialog;
    }

    /* renamed from: o9 */
    private void m31709o9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    /* renamed from: l9 */
    public final View m31714l9(String keyword) {
        FragmentActivity activity;
        if (isAdded()) {
            try {
                activity = getActivity();
            } catch (Exception e11) {
                e11.printStackTrace();
            }
        } else {
            activity = null;
        }
        if (activity == null) {
            return null;
        }
        TextView textView = new TextView(getActivity());
        textView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        textView.setMaxLines(1);
        textView.setMaxWidth((int) C6514d.m23592a(getContext(), 200.0f));
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(getResources().getColor(C25727R.color.normal_gray));
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setBackgroundResource(C25727R.drawable.group_search_input_bg);
        textView.setText(keyword);
        textView.setOnClickListener(new ViewOnClickListenerC8267a());
        return textView;
    }

    /* renamed from: m9 */
    public int m31715m9() {
        if (m31717p9()) {
            return C25727R.layout.search_conversation;
        }
        return C25727R.layout.search_group;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m31723v9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f27044l = arguments.getInt(C0164d.f693a);
        }
        this.f27041i = C2994b.m4529l(getActivity());
        if (activity instanceof InterfaceC8270d) {
            this.f27043k = (InterfaceC8270d) activity;
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        int id2 = v11.getId();
        if (id2 == C25727R.id.iv_delete) {
            m31710w9();
        } else if (id2 == C25727R.id.search_user) {
            m31719r9(61);
        } else if (id2 == C25727R.id.search_group_chat) {
            m31719r9(62);
        } else if (id2 == C25727R.id.search_chat_history) {
            m31719r9(63);
        } else if (id2 == C25727R.id.search_inbox) {
            m31719r9(64);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(m31715m9(), (ViewGroup) null);
        this.f27037e = viewInflate.findViewById(C25727R.id.vRoot);
        this.f27038f = (WordWrapView) viewInflate.findViewById(C25727R.id.view_wordwrap);
        this.f27040h = (TextView) viewInflate.findViewById(C25727R.id.tv_nosearch);
        ImageView imageView = (ImageView) viewInflate.findViewById(C25727R.id.iv_delete);
        this.f27039g = imageView;
        imageView.setOnClickListener(this);
        if (m31717p9()) {
            this.f27046n = (TextView) viewInflate.findViewById(C25727R.id.search_user);
            this.f27047o = (TextView) viewInflate.findViewById(C25727R.id.search_group_chat);
            this.f27048p = (TextView) viewInflate.findViewById(C25727R.id.search_chat_history);
            this.f27049q = (TextView) viewInflate.findViewById(C25727R.id.search_inbox);
            C6784m.m24774j(this.f27046n, this);
            C6784m.m24774j(this.f27047o, this);
            C6784m.m24774j(this.f27048p, this);
            C6784m.m24774j(this.f27049q, this);
        }
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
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

    /* renamed from: p9 */
    public final boolean m31717p9() {
        C6335d.m22919d().mo22935D("searchType = " + this.f27044l);
        if (this.f27044l == 60) {
            return true;
        }
        return false;
    }

    /* renamed from: r9 */
    public final void m31719r9(int range) {
        C6335d.m22919d().mo22935D("onClickSearchRange.. range = " + range);
        InterfaceC8269c interfaceC8269c = this.f27050r;
        if (interfaceC8269c != null) {
            interfaceC8269c.mo31698d1(range);
        }
    }
}
