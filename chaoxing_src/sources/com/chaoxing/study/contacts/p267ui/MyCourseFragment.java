package com.chaoxing.study.contacts.p267ui;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.library.app.C8107h;
import com.chaoxing.mobile.chat.ConversationInfo;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.DefaultListFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.study.contacts.C24133R;
import com.fanzhou.C25727R;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import is.C34957c;
import is.InterfaceC34955a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class MyCourseFragment extends DefaultListFragment {

    /* renamed from: v */
    public static final int f92312v = 1;

    /* renamed from: w */
    public static final int f92313w = 5;

    /* renamed from: q */
    public int f92316q;

    /* renamed from: r */
    public C24496w f92317r;

    /* renamed from: s */
    public boolean f92318s;

    /* renamed from: u */
    public String f92320u;

    /* renamed from: o */
    public List<Clazz> f92314o = new ArrayList();

    /* renamed from: p */
    public List<Clazz> f92315p = new ArrayList();

    /* renamed from: t */
    public InterfaceC34955a f92319t = new C24386d();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$a */
    public class ViewOnClickListenerC24383a implements View.OnClickListener {
        public ViewOnClickListenerC24383a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MyCourseFragment.this.f36739h.setVisibility(8);
            MyCourseFragment.this.f92318s = false;
            C34957c.m138837f().m138843g(MyCourseFragment.this.getContext());
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$b */
    public class C24384b implements AdapterView.OnItemClickListener {
        public C24384b() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            MyCourseFragment.this.m99686H9((Clazz) parent.getItemAtPosition(position));
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$c */
    public class ViewOnClickListenerC24385c implements View.OnClickListener {
        public ViewOnClickListenerC24385c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            Intent intent = new Intent(MyCourseFragment.this.f36745n, (Class<?>) MyCourseFSearchActivity.class);
            Bundle arguments = MyCourseFragment.this.getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            intent.putExtras(arguments);
            MyCourseFragment.this.startActivityForResult(intent, 1);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$d */
    public class C24386d implements InterfaceC34955a {
        public C24386d() {
        }

        @Override // is.InterfaceC34955a
        /* renamed from: a */
        public void mo99688a(List<Resource> courseList) {
            Course course;
            ArrayList<Clazz> arrayList;
            ArrayList arrayList2 = new ArrayList();
            Iterator<Resource> it = courseList.iterator();
            while (it.hasNext()) {
                Object contents = it.next().getContents();
                if (contents instanceof Clazz) {
                    Clazz clazz = (Clazz) contents;
                    clazz.comeFrom = 1;
                    MyCourseFragment.this.m99684E9(arrayList2, clazz);
                } else if ((contents instanceof Course) && (arrayList = (course = (Course) contents).clazzList) != null && !arrayList.isEmpty()) {
                    Iterator<Clazz> it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        Clazz next = it2.next();
                        next.course = course;
                        next.state = 1;
                        next.comeFrom = 0;
                        MyCourseFragment.this.m99684E9(arrayList2, next);
                    }
                }
            }
            MyCourseFragment.this.f92314o.clear();
            MyCourseFragment.this.f92314o.addAll(arrayList2);
            if (MyCourseFragment.this.f92318s) {
                return;
            }
            MyCourseFragment.this.f92315p.clear();
            MyCourseFragment.this.f92315p.addAll(arrayList2);
            MyCourseFragment.this.m99685G9();
            MyCourseFragment.this.f36738g.setVisibility(8);
            if (MyCourseFragment.this.f36737f.m107122f()) {
                MyCourseFragment.this.f36737f.m107125i();
            }
            MyCourseFragment.this.f36737f.m107074y();
            if (MyCourseFragment.this.f92315p.isEmpty()) {
                MyCourseFragment.this.f36740i.setVisibility(0);
            } else {
                MyCourseFragment.this.f36740i.setVisibility(8);
            }
            MyCourseFragment.this.f92317r.notifyDataSetChanged();
        }

        @Override // is.InterfaceC34955a
        public void onStart() {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$e */
    public class DialogInterfaceOnClickListenerC24387e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f92325a;

        public DialogInterfaceOnClickListenerC24387e(final CustomerDialog val$cd) {
            this.f92325a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f92325a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.MyCourseFragment$f */
    public class DialogInterfaceOnClickListenerC24388f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f92327a;

        /* renamed from: b */
        public final /* synthetic */ ConversationInfo f92328b;

        public DialogInterfaceOnClickListenerC24388f(final CustomerDialog val$cd, final ConversationInfo val$conversationInfo) {
            this.f92327a = val$cd;
            this.f92328b = val$conversationInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f92327a.dismiss();
            MyCourseFragment.this.m99669F9(this.f92328b);
        }
    }

    /* renamed from: I9 */
    private void m99670I9(final ConversationInfo conversationInfo) {
        CustomerDialog customerDialog = new CustomerDialog(this.f36745n);
        String title = conversationInfo.getTitle();
        if (conversationInfo.getType() == 2) {
            title = title + "(群聊)";
        }
        customerDialog.m24858C("确定转发至\n\n" + title);
        customerDialog.m24864I(getString(C25727R.string.comment_cancle), new DialogInterfaceOnClickListenerC24387e(customerDialog));
        customerDialog.m24869N(getString(C25727R.string.comment_ok), new DialogInterfaceOnClickListenerC24388f(customerDialog, conversationInfo));
        customerDialog.show();
    }

    /* renamed from: G9 */
    public final void m99685G9() {
        for (Clazz clazz : this.f92315p) {
            Iterator<Clazz> it = C34957c.m138837f().m138840c(getContext()).iterator();
            while (true) {
                if (it.hasNext()) {
                    Clazz next = it.next();
                    if (TextUtils.equals(clazz.f23564id, next.f23564id)) {
                        clazz.chatid = next.chatid;
                        break;
                    }
                }
            }
        }
    }

    /* renamed from: J9 */
    public void m99687J9(String keyword) {
        this.f92320u = keyword;
        this.f92318s = true;
        ArrayList arrayList = new ArrayList();
        if (C33960f.m137137m(keyword)) {
            String upperCase = keyword.trim().toUpperCase();
            if (C33960f.m137137m(upperCase)) {
                ArrayList<Clazz> arrayList2 = new ArrayList();
                arrayList2.addAll(this.f92314o);
                for (Clazz clazz : arrayList2) {
                    String str = clazz.name;
                    if (str != null && str.toUpperCase().contains(upperCase)) {
                        arrayList.add(clazz);
                    }
                }
            }
        }
        this.f92315p.clear();
        this.f92315p.addAll(arrayList);
        this.f36738g.setVisibility(8);
        if (this.f36737f.m107122f()) {
            this.f36737f.m107125i();
        }
        this.f36737f.m107074y();
        if (this.f92315p.isEmpty()) {
            this.f36740i.setVisibility(0);
        } else {
            this.f36740i.setVisibility(8);
        }
        this.f92317r.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m99669F9(final ConversationInfo conversationInfo) {
        C40307a.m163716j().mo63292d(this.f36745n, conversationInfo);
    }

    /* renamed from: E9 */
    public final void m99684E9(List<Clazz> listClazz, Clazz clazz) {
        Iterator<Clazz> it = listClazz.iterator();
        while (it.hasNext()) {
            if (it.next().f23564id.equals(clazz.f23564id)) {
                return;
            }
        }
        listClazz.add(clazz);
    }

    /* renamed from: H9 */
    public final void m99686H9(Clazz clazz) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            arguments = new Bundle();
        }
        arguments.putParcelable("clazz", clazz);
        C8107h.m31050e(this, MyCoursePersonFragment.class, arguments, 5);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        m99687J9(keyword);
    }

    @Override // com.chaoxing.mobile.common.DefaultListFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        this.f36736e.f36798c.setText(C24133R.string.pcenter_message_courses_metaken);
        this.f36737f.m107125i();
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.f92316q = arguments.getInt(C10883e.f36843a, 0);
        }
        this.f92315p = new ArrayList();
        C24496w c24496w = new C24496w(this.f92315p);
        this.f92317r = c24496w;
        this.f36737f.setAdapter((BaseAdapter) c24496w);
        this.f36739h.setOnClickListener(new ViewOnClickListenerC24383a());
        this.f36737f.setOnItemClickListener(new C24384b());
        if (this.f36742k == null) {
            m41443j9();
            this.f36741j.setOnClickListener(new ViewOnClickListenerC24385c());
            this.f92318s = false;
        }
        C34957c.m138837f().m138841d(getContext(), this.f92319t);
        C34957c.m138837f().m138843g(getContext());
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == -1) {
                this.f36745n.setResult(resultCode, data);
                this.f36745n.finish();
                return;
            }
            return;
        }
        if (requestCode == 5 && resultCode == -1) {
            this.f36745n.setResult(resultCode, data);
            this.f36745n.finish();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        C34957c.m138837f().m138844h();
    }
}
