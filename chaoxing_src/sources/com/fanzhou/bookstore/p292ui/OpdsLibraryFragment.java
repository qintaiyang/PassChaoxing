package com.fanzhou.bookstore.p292ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.DefaultFragment;
import com.chaoxing.core.widget.CustomerDialog;
import com.fanzhou.C25727R;
import com.fanzhou.bookstore.document.OpdsLibraryInfo;
import com.fanzhou.bookstore.p292ui.C25800d;
import com.fanzhou.task.C26058b;
import com.fanzhou.util.C26104j;
import com.fanzhou.util.C26113s;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p1000uv.C40575c;
import p1000uv.C40578f;
import sv.C40099c;
import tv.C40359b;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class OpdsLibraryFragment extends DefaultFragment implements View.OnClickListener, C25800d.c, AdapterView.OnItemClickListener {

    /* renamed from: g */
    public Button f98589g;

    /* renamed from: h */
    public Button f98590h;

    /* renamed from: i */
    public ListView f98591i;

    /* renamed from: j */
    public C25800d f98592j;

    /* renamed from: k */
    public C40099c f98593k;

    /* renamed from: l */
    public List<OpdsLibraryInfo> f98594l;

    /* renamed from: m */
    public InterfaceC25769i f98595m;

    /* renamed from: n */
    public C40359b f98596n;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$a */
    public class DialogInterfaceOnClickListenerC25761a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ EditText f98597a;

        /* renamed from: b */
        public final /* synthetic */ EditText f98598b;

        /* renamed from: c */
        public final /* synthetic */ CustomerDialog f98599c;

        public DialogInterfaceOnClickListenerC25761a(final EditText val$edit1, final EditText val$edit2, final CustomerDialog val$dialog) {
            this.f98597a = val$edit1;
            this.f98598b = val$edit2;
            this.f98599c = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            OpdsLibraryFragment.this.m105268z9(this.f98597a, this.f98598b, this.f98599c);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$b */
    public class DialogInterfaceOnClickListenerC25762b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f98601a;

        public DialogInterfaceOnClickListenerC25762b(final CustomerDialog val$dialog) {
            this.f98601a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            this.f98601a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$c */
    public class C25763c extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f98603a;

        /* renamed from: b */
        public final /* synthetic */ Dialog f98604b;

        public C25763c(final String val$name, final Dialog val$dialog) {
            this.f98603a = val$name;
            this.f98604b = val$dialog;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            OpdsLibraryInfo opdsLibraryInfo = (OpdsLibraryInfo) obj;
            if (OpdsLibraryFragment.this.f98595m != null) {
                OpdsLibraryFragment.this.f98595m.mo105180s2(false, null);
            }
            if (opdsLibraryInfo != null) {
                OpdsLibraryFragment.this.m105258H9(this.f98603a, opdsLibraryInfo);
            } else {
                C6518a.m23605j(OpdsLibraryFragment.this.getActivity(), C25727R.string.add_opds_site_faild).m23623s();
                this.f98604b.show();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (OpdsLibraryFragment.this.f98595m != null) {
                OpdsLibraryFragment.this.f98595m.mo105180s2(true, OpdsLibraryFragment.this.getString(C25727R.string.config_data_please_wait));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$d */
    public class DialogInterfaceOnClickListenerC25764d implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ OpdsLibraryInfo f98606a;

        /* renamed from: b */
        public final /* synthetic */ EditText f98607b;

        /* renamed from: c */
        public final /* synthetic */ EditText f98608c;

        /* renamed from: d */
        public final /* synthetic */ CustomerDialog f98609d;

        public DialogInterfaceOnClickListenerC25764d(final OpdsLibraryInfo val$opdsLibraryInfo, final EditText val$etTitle, final EditText val$etLink, final CustomerDialog val$dialog) {
            this.f98606a = val$opdsLibraryInfo;
            this.f98607b = val$etTitle;
            this.f98608c = val$etLink;
            this.f98609d = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            OpdsLibraryFragment.this.m105252A9(this.f98606a, this.f98607b, this.f98608c, this.f98609d);
            this.f98609d.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$e */
    public class DialogInterfaceOnClickListenerC25765e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f98611a;

        public DialogInterfaceOnClickListenerC25765e(final CustomerDialog val$dialog) {
            this.f98611a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            this.f98611a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$f */
    public class C25766f extends C26058b {

        /* renamed from: a */
        public final /* synthetic */ String f98613a;

        /* renamed from: b */
        public final /* synthetic */ String f98614b;

        /* renamed from: c */
        public final /* synthetic */ OpdsLibraryInfo f98615c;

        /* renamed from: d */
        public final /* synthetic */ Dialog f98616d;

        public C25766f(final String val$name, final String val$link, final OpdsLibraryInfo val$opdsLibraryInfo, final Dialog val$dialog) {
            this.f98613a = val$name;
            this.f98614b = val$link;
            this.f98615c = val$opdsLibraryInfo;
            this.f98616d = val$dialog;
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            OpdsLibraryInfo opdsLibraryInfo = (OpdsLibraryInfo) obj;
            if (OpdsLibraryFragment.this.f98595m != null) {
                OpdsLibraryFragment.this.f98595m.mo105180s2(false, null);
            }
            if (opdsLibraryInfo != null) {
                OpdsLibraryFragment.this.m105253B9(this.f98613a, this.f98614b, this.f98615c);
            } else {
                C6518a.m23605j(OpdsLibraryFragment.this.getActivity(), C25727R.string.add_opds_site_faild).m23623s();
                this.f98616d.show();
            }
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            if (OpdsLibraryFragment.this.f98595m != null) {
                OpdsLibraryFragment.this.f98595m.mo105180s2(true, OpdsLibraryFragment.this.getString(C25727R.string.config_data_please_wait));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$g */
    public class DialogInterfaceOnClickListenerC25767g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f98618a;

        /* renamed from: b */
        public final /* synthetic */ Dialog f98619b;

        public DialogInterfaceOnClickListenerC25767g(final CustomerDialog val$dialog, final Dialog val$predialog) {
            this.f98618a = val$dialog;
            this.f98619b = val$predialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            this.f98618a.dismiss();
            Dialog dialog = this.f98619b;
            if (dialog != null) {
                dialog.show();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$h */
    public class DialogInterfaceOnClickListenerC25768h implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f98621a;

        public DialogInterfaceOnClickListenerC25768h(final CustomerDialog val$dialog) {
            this.f98621a = val$dialog;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface arg0, int arg1) {
            this.f98621a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.fanzhou.bookstore.ui.OpdsLibraryFragment$i */
    public interface InterfaceC25769i {
        /* renamed from: s2 */
        void mo105180s2(boolean show, String msg);
    }

    /* renamed from: J9 */
    public static OpdsLibraryFragment m105248J9() {
        OpdsLibraryFragment opdsLibraryFragment = new OpdsLibraryFragment();
        Bundle arguments = opdsLibraryFragment.getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        opdsLibraryFragment.setArguments(arguments);
        return opdsLibraryFragment;
    }

    /* renamed from: B9 */
    public OpdsLibraryInfo m105253B9(String name, String link, OpdsLibraryInfo oldLibraryInfo) {
        OpdsLibraryInfo opdsLibraryInfo = new OpdsLibraryInfo();
        opdsLibraryInfo.setSummary(oldLibraryInfo.getSummary());
        opdsLibraryInfo.setOrder(oldLibraryInfo.getOrder());
        opdsLibraryInfo.setTitle(name);
        opdsLibraryInfo.setMainUrl(link);
        opdsLibraryInfo.setUuid(C26104j.m106657c(link));
        if (link.equals(oldLibraryInfo.getMainUrl())) {
            if (!oldLibraryInfo.getTitle().equals(name)) {
                this.f98593k.m163022k(opdsLibraryInfo);
                m105254C9();
                return opdsLibraryInfo;
            }
        } else if (this.f98593k.m163013b(oldLibraryInfo.getUuid())) {
            this.f98593k.m163019h(opdsLibraryInfo);
            m105254C9();
        }
        return opdsLibraryInfo;
    }

    /* renamed from: C9 */
    public final void m105254C9() {
        List<OpdsLibraryInfo> list;
        if (this.f98592j == null || (list = this.f98594l) == null) {
            return;
        }
        list.clear();
        this.f98594l.addAll(this.f98593k.m163017f());
        this.f98594l.add(null);
        this.f98592j.notifyDataSetChanged();
    }

    /* renamed from: F9 */
    public final List<OpdsLibraryInfo> m105256F9() {
        this.f98593k = new C40099c(getActivity());
        C40578f.m165115c(getActivity(), this.f98593k);
        C40578f.m165113a(this.f98593k);
        return this.f98593k.m163017f();
    }

    @Override // com.fanzhou.bookstore.p292ui.C25800d.c
    /* renamed from: K8 */
    public void mo105260K8(OpdsLibraryInfo libraryInfo) {
        this.f98593k.m163013b(libraryInfo.getUuid());
        this.f98594l.remove(libraryInfo);
        this.f98592j.notifyDataSetChanged();
        m105263M9(this.f98591i);
        m105261K9();
    }

    /* renamed from: K9 */
    public final boolean m105261K9() {
        if (m105257G9(this.f98594l)) {
            this.f98589g.setVisibility(0);
            return true;
        }
        this.f98589g.setText(C25727R.string.edit);
        this.f98589g.setVisibility(8);
        C25800d c25800d = this.f98592j;
        if (c25800d != null) {
            c25800d.m105348f(false);
            this.f98592j.notifyDataSetChanged();
        }
        return false;
    }

    /* renamed from: L9 */
    public final void m105262L9(boolean inEite) {
        if (inEite) {
            this.f98589g.setText(C25727R.string.edit);
            this.f98592j.m105348f(false);
            this.f98592j.notifyDataSetChanged();
            m105261K9();
            return;
        }
        if (m105261K9()) {
            this.f98589g.setText(C25727R.string.done);
            this.f98592j.m105348f(true);
            this.f98592j.notifyDataSetChanged();
        }
    }

    /* renamed from: P9 */
    public final void m105266P9(final Dialog predialog) {
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24883z(C25727R.string.opds_name_cannot_empty);
        customerDialog.m24867L(C25727R.string.yes, new DialogInterfaceOnClickListenerC25767g(customerDialog, predialog));
        customerDialog.m24862G(C25727R.string.f98431no, new DialogInterfaceOnClickListenerC25768h(customerDialog));
        customerDialog.show();
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: i9 */
    public boolean mo24544i9() {
        return this.f98592j.m105346d();
    }

    @Override // com.chaoxing.core.DefaultFragment
    /* renamed from: n9 */
    public void mo24536n9() {
        if (this.f98592j.m105346d()) {
            m105262L9(true);
        } else {
            super.mo24536n9();
        }
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        C40359b c40359b = this.f98596n;
        if (c40359b != null && !c40359b.m106461l()) {
            this.f98596n.m106455d(true);
        }
        C40099c c40099c = this.f98593k;
        if (c40099c != null) {
            c40099c.m163012a();
        }
        super.onDestroy();
    }

    /* renamed from: E9 */
    private View m105247E9() {
        View viewInflate = LayoutInflater.from(getActivity()).inflate(C25727R.layout.dialog_default_alert, (ViewGroup) null);
        viewInflate.setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        return viewInflate;
    }

    /* renamed from: A9 */
    public final void m105252A9(final OpdsLibraryInfo opdsLibraryInfo, final EditText etTitle, final EditText etLink, final Dialog dialog) {
        Dialog dialog2;
        String string = etTitle.getText().toString();
        String string2 = etLink.getText().toString();
        if (string != null && !string.equals("") && C26113s.m106797a(string2)) {
            if (string2.equals(opdsLibraryInfo.getMainUrl())) {
                m105253B9(string, string2, opdsLibraryInfo);
                dialog2 = dialog;
            } else {
                C40359b c40359b = this.f98596n;
                if (c40359b != null && !c40359b.m106461l()) {
                    this.f98596n.m106455d(true);
                }
                C40359b c40359b2 = new C40359b(getActivity());
                this.f98596n = c40359b2;
                dialog2 = dialog;
                c40359b2.mo890t(new C25766f(string, string2, opdsLibraryInfo, dialog2));
                this.f98596n.m163970x(new C40575c());
                this.f98596n.m106456f(string2);
            }
            dialog2.dismiss();
            return;
        }
        if (string != null && !string.equals("")) {
            if (string2 != null && !string2.equals("")) {
                if (!C26113s.m106797a(string2)) {
                    C6518a.m23605j(getActivity(), C25727R.string.opds_url_not_exist).m23623s();
                    return;
                }
                return;
            }
            C6518a.m23605j(getActivity(), C25727R.string.opds_url_cannot_empty).m23623s();
            return;
        }
        m105266P9(dialog);
    }

    /* renamed from: D9 */
    public void m105255D9(OpdsLibraryInfo libraryInfo) {
        m105265O9(libraryInfo);
    }

    /* renamed from: G9 */
    public final boolean m105257G9(List<OpdsLibraryInfo> libraryInfos) {
        Iterator<OpdsLibraryInfo> it = libraryInfos.iterator();
        while (it.hasNext()) {
            if (C40578f.m165114b(it.next()) <= 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: H9 */
    public void m105258H9(String name, OpdsLibraryInfo libraryInfo) {
        libraryInfo.setTitle(name);
        libraryInfo.setSummary("");
        if (this.f98593k.m163015d(libraryInfo.getUuid())) {
            C6518a.m23605j(getActivity(), C25727R.string.opds_has_already_exist).m23623s();
        } else if (this.f98593k.m163019h(libraryInfo)) {
            this.f98594l.add(libraryInfo);
            this.f98592j.notifyDataSetChanged();
            m105263M9(this.f98591i);
            m105261K9();
        }
    }

    /* renamed from: I9 */
    public void m105259I9() {
        this.f98594l = m105256F9();
        m105261K9();
        C25800d c25800d = new C25800d(getActivity(), this.f98594l);
        this.f98592j = c25800d;
        this.f98591i.setAdapter((ListAdapter) c25800d);
        m105263M9(this.f98591i);
        this.f98592j.m105350h(this);
        this.f98591i.setOnItemClickListener(this);
    }

    /* renamed from: M9 */
    public void m105263M9(ListView listView) {
        ListAdapter adapter = listView.getAdapter();
        if (adapter == null) {
            return;
        }
        int iM23592a = 0;
        for (int i11 = 0; i11 < adapter.getCount(); i11++) {
            iM23592a = (int) (iM23592a + C6514d.m23592a(getActivity(), 44.0f));
        }
        ViewGroup.LayoutParams layoutParams = listView.getLayoutParams();
        layoutParams.height = iM23592a + (listView.getDividerHeight() * (adapter.getCount() - 1));
        listView.setLayoutParams(layoutParams);
    }

    /* renamed from: N9 */
    public void m105264N9() {
        View viewM105247E9 = m105247E9();
        ((TextView) viewM105247E9.findViewById(C25727R.id.tvTitle)).setText(C25727R.string.add_opdslib);
        viewM105247E9.findViewById(C25727R.id.opds_add_tip).setVisibility(0);
        EditText editText = (EditText) viewM105247E9.findViewById(C25727R.id.myedit1);
        EditText editText2 = (EditText) viewM105247E9.findViewById(C25727R.id.myedit2);
        editText.setHint(getString(C25727R.string.input_opdslib_name));
        editText2.setHint(getString(C25727R.string.input_opdslib_url));
        editText2.setInputType(145);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24867L(C25727R.string.yes, new DialogInterfaceOnClickListenerC25761a(editText, editText2, customerDialog));
        customerDialog.m24862G(C25727R.string.f98431no, new DialogInterfaceOnClickListenerC25762b(customerDialog));
        customerDialog.m24870i(viewM105247E9);
        customerDialog.show();
    }

    /* renamed from: O9 */
    public void m105265O9(final OpdsLibraryInfo opdsLibraryInfo) {
        View viewM105247E9 = m105247E9();
        ((TextView) viewM105247E9.findViewById(C25727R.id.tvTitle)).setText(C25727R.string.edite_opdslib);
        EditText editText = (EditText) viewM105247E9.findViewById(C25727R.id.myedit1);
        EditText editText2 = (EditText) viewM105247E9.findViewById(C25727R.id.myedit2);
        editText.setHint((CharSequence) null);
        editText2.setHint((CharSequence) null);
        editText.setText(opdsLibraryInfo.getTitle());
        editText2.setText(opdsLibraryInfo.getMainUrl());
        editText2.setInputType(145);
        CustomerDialog customerDialog = new CustomerDialog(getActivity());
        customerDialog.m24867L(C25727R.string.yes, new DialogInterfaceOnClickListenerC25764d(opdsLibraryInfo, editText, editText2, customerDialog));
        customerDialog.m24862G(C25727R.string.f98431no, new DialogInterfaceOnClickListenerC25765e(customerDialog));
        customerDialog.m24870i(viewM105247E9);
        customerDialog.show();
    }

    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f98594l = new ArrayList();
        m105259I9();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.chaoxing.core.DefaultFragment, androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f98595m = (InterfaceC25769i) activity;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        NBSActionInstrumentation.onClickEventEnter(arg0);
        int id2 = arg0.getId();
        if (id2 == C25727R.id.btnEdite) {
            if (this.f98592j.m105346d()) {
                m105262L9(true);
            } else {
                m105262L9(false);
            }
        } else if (id2 == C25727R.id.btnAdd) {
            m105267y9();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C25727R.layout.fragment_opdslib, (ViewGroup) null);
        this.f98591i = (ListView) viewInflate.findViewById(C25727R.id.opdsLisbrary);
        Button button = (Button) viewInflate.findViewById(C25727R.id.btnEdite);
        this.f98589g = button;
        button.setOnClickListener(this);
        Button button2 = (Button) viewInflate.findViewById(C25727R.id.btnAdd);
        this.f98590h = button2;
        button2.setOnClickListener(this);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> arg0, View arg1, int arg2, long arg3) {
        Intent intent;
        NBSActionInstrumentation.onItemClickEnter(arg1, arg2);
        OpdsLibraryInfo opdsLibraryInfo = this.f98594l.get(arg2);
        if (!C33960f.m137136l(getActivity())) {
            C6518a.m23605j(getActivity(), C25727R.string.message_no_network).m23623s();
            NBSActionInstrumentation.onItemClickExit();
            return;
        }
        if (opdsLibraryInfo != null) {
            if (!this.f98592j.m105346d()) {
                int iM165114b = C40578f.m165114b(opdsLibraryInfo);
                if (iM165114b > 0) {
                    intent = new Intent(getActivity(), (Class<?>) BookStoreCategoryActivity.class);
                    intent.putExtra("lib", opdsLibraryInfo);
                    intent.putExtra("bookType", iM165114b);
                } else {
                    intent = new Intent(getActivity(), (Class<?>) OpdsSiteActivity.class);
                    intent.putExtra("library", opdsLibraryInfo);
                }
                startActivity(intent);
            } else {
                if (C40578f.m165114b(opdsLibraryInfo) > 0) {
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
                m105255D9(opdsLibraryInfo);
            }
        }
        NBSActionInstrumentation.onItemClickExit();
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

    /* renamed from: y9 */
    public void m105267y9() {
        m105264N9();
    }

    /* renamed from: z9 */
    public final void m105268z9(final EditText edit1, final EditText edit2, final Dialog dialog) {
        String string = edit1.getText().toString();
        String string2 = edit2.getText().toString();
        if (string != null && !string.equals("") && C26113s.m106797a(string2)) {
            C40359b c40359b = this.f98596n;
            if (c40359b != null && !c40359b.m106461l()) {
                this.f98596n.m106455d(true);
            }
            C40359b c40359b2 = new C40359b(getActivity());
            this.f98596n = c40359b2;
            c40359b2.mo890t(new C25763c(string, dialog));
            this.f98596n.m163970x(new C40575c());
            this.f98596n.m106456f(string2);
            dialog.dismiss();
            return;
        }
        if (string != null && !string.equals("")) {
            if (string2 != null && !string2.equals("")) {
                if (!C26113s.m106797a(string2)) {
                    C6518a.m23605j(getActivity(), C25727R.string.opds_url_not_exist).m23623s();
                    return;
                }
                return;
            }
            C6518a.m23605j(getActivity(), C25727R.string.opds_url_cannot_empty).m23623s();
            return;
        }
        m105266P9(dialog);
    }
}
