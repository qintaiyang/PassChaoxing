package com.chaoxing.mobile.study.home.search;

import am.C0163c;
import am.C0164d;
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
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.widget.WordWrapView;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SearchHistoryFragment2 extends BaseFragment implements View.OnClickListener {

    /* renamed from: e */
    public View f83650e;

    /* renamed from: f */
    public View f83651f;

    /* renamed from: g */
    public View f83652g;

    /* renamed from: h */
    public View f83653h;

    /* renamed from: i */
    public WordWrapView f83654i;

    /* renamed from: j */
    public ImageView f83655j;

    /* renamed from: k */
    public TextView f83656k;

    /* renamed from: l */
    public TextView f83657l;

    /* renamed from: m */
    public TextView f83658m;

    /* renamed from: n */
    public TextView f83659n;

    /* renamed from: o */
    public C2994b f83660o;

    /* renamed from: p */
    public final List<C0163c> f83661p = new ArrayList();

    /* renamed from: q */
    public int f83662q;

    /* renamed from: r */
    public InterfaceC22638c f83663r;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchHistoryFragment2$a */
    public class ViewOnClickListenerC22636a implements View.OnClickListener {
        public ViewOnClickListenerC22636a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            SearchHistoryFragment2.this.m90670d(((TextView) v11).getText().toString());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchHistoryFragment2$b */
    public class DialogInterfaceOnClickListenerC22637b implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC22637b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SearchHistoryFragment2.this.m90662k9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.search.SearchHistoryFragment2$c */
    public interface InterfaceC22638c {
        /* renamed from: d */
        void m90673d(String kw2);
    }

    /* renamed from: s9 */
    public void m90672s9() {
        m90669M7(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: k9 */
    public void m90662k9() {
        this.f83654i.removeAllViews();
        this.f83661p.clear();
        this.f83660o.m4530g(this.f83662q);
        m90667p9();
    }

    /* renamed from: m9 */
    private void m90664m9(List<C0163c> searchHistoryList) {
        List<C0163c> listM4534k = this.f83660o.m4534k(this.f83662q);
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

    /* renamed from: p9 */
    private void m90667p9() {
        if (this.f83661p.isEmpty()) {
            this.f83652g.setVisibility(8);
            this.f83651f.setVisibility(8);
            this.f83653h.setVisibility(8);
        } else {
            this.f83652g.setVisibility(0);
            this.f83651f.setVisibility(0);
            this.f83653h.setVisibility(0);
        }
    }

    /* renamed from: r9 */
    private void m90668r9() {
        if (this.f83661p.isEmpty()) {
            return;
        }
        CustomerDialog customerDialog = new CustomerDialog(getContext());
        customerDialog.m24858C(getString(C8207R.string.comment_delete_all));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), null);
        customerDialog.m24869N(getString(C25727R.string.common_delete), new DialogInterfaceOnClickListenerC22637b());
        customerDialog.show();
    }

    /* renamed from: M7 */
    public void m90669M7(String keyword) {
        this.f83661p.clear();
        this.f83654i.removeAllViews();
        if (!TextUtils.isEmpty(keyword)) {
            C0163c c0163cM4533j = this.f83660o.m4533j(this.f83662q, keyword);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                this.f83660o.m4538p(c0163cM4533j);
            } else {
                C0163c c0163c = new C0163c();
                c0163c.m920f(1);
                c0163c.m923i(System.currentTimeMillis());
                c0163c.m921g(keyword);
                c0163c.m924j(this.f83662q);
                this.f83660o.m4536n(c0163c);
            }
        }
        m90664m9(this.f83661p);
        if (isAdded()) {
            for (int i11 = 0; i11 < this.f83661p.size(); i11++) {
                View viewM90663l9 = m90663l9(this.f83661p.get(i11).m916b());
                if (viewM90663l9 != null) {
                    this.f83654i.addView(viewM90663l9);
                }
            }
        }
        m90667p9();
    }

    /* renamed from: d */
    public void m90670d(String keyWord) {
        InterfaceC22638c interfaceC22638c = this.f83663r;
        if (interfaceC22638c != null) {
            interfaceC22638c.m90673d(keyWord);
        }
    }

    @Override // com.chaoxing.android.app.BaseFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        this.f83650e = view.findViewById(C8207R.id.vRoot);
        this.f83652g = view.findViewById(C8207R.id.ll_history_toolbar);
        this.f83651f = view.findViewById(C8207R.id.view_divider_history);
        this.f83653h = view.findViewById(C8207R.id.ll_history_container);
        this.f83654i = (WordWrapView) view.findViewById(C8207R.id.view_wordwrap);
        this.f83655j = (ImageView) view.findViewById(C8207R.id.iv_delete);
        this.f83656k = (TextView) view.findViewById(C8207R.id.tv_search_app);
        this.f83657l = (TextView) view.findViewById(C8207R.id.tv_search_course);
        this.f83658m = (TextView) view.findViewById(C8207R.id.tv_search_group_chat);
        this.f83659n = (TextView) view.findViewById(C8207R.id.tv_search_note);
        this.f83655j.setOnClickListener(this);
        this.f83656k.setOnClickListener(this);
        this.f83657l.setOnClickListener(this);
        this.f83658m.setOnClickListener(this);
        this.f83659n.setOnClickListener(this);
        m90666o9();
    }

    /* renamed from: q9 */
    public void m90671q9(InterfaceC22638c ondoSearchListener) {
        this.f83663r = ondoSearchListener;
    }

    /* renamed from: l9 */
    private View m90663l9(String keyword) {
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
        textView.setTextColor(getResources().getColor(C8207R.color.normal_gray));
        textView.setTextSize(14.0f);
        textView.setGravity(17);
        textView.setBackgroundResource(C25727R.drawable.group_search_input_bg);
        textView.setText(keyword);
        textView.setOnClickListener(new ViewOnClickListenerC22636a());
        return textView;
    }

    /* renamed from: n9 */
    private void m90665n9(View v11) {
        ((InputMethodManager) getActivity().getSystemService("input_method")).hideSoftInputFromWindow(v11.getWindowToken(), 0);
    }

    /* renamed from: o9 */
    private void m90666o9() {
        m90672s9();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f83655j) {
            m90668r9();
        } else if (v11 == this.f83656k || v11 == this.f83657l || v11 == this.f83658m || v11 == this.f83659n) {
            m90670d(((TextView) v11).getText().toString());
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f83662q = arguments.getInt(C0164d.f693a);
        }
        this.f83660o = C2994b.m4529l(getActivity());
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_main_search_history, container, false);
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
}
