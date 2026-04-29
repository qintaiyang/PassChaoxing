package com.chaoxing.study.contacts.p267ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ExpandableListView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.editor.EditorForHtmlFragment;
import com.chaoxing.mobile.forward.ForwardPictureInfo;
import com.chaoxing.mobile.resource.flower.FriendFlowerData;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24179l;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.manager.C24185d;
import com.chaoxing.study.contacts.p267ui.C24493t;
import com.chaoxing.study.contacts.viewmodel.ContactAllViewModel;
import com.chaoxing.study.contacts.widget.ContactsPersonList;
import com.chaoxing.study.contacts.widget.DeptItemView;
import com.chaoxing.study.contacts.widget.LetterBar;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.p294to.TMsg;
import com.fanzhou.p294to.TMsgList;
import com.fanzhou.task.C26058b;
import com.fanzhou.task.C26060d;
import com.fanzhou.util.C26119y;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import p985ud.InterfaceC40499d;
import tj.C40307a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class SystemContactsFragment extends BaseSearchFragment implements View.OnClickListener, C24493t.p {

    /* renamed from: K */
    public static final String f92701K = "addGroupMember";

    /* renamed from: L */
    public static final int f92702L = 1;

    /* renamed from: M */
    public static final int f92703M = 3;

    /* renamed from: N */
    public static final int f92704N = 5;

    /* renamed from: O */
    public static final int f92705O = 65281;

    /* renamed from: P */
    public static int f92706P = 2046;

    /* renamed from: Q */
    public static final int f92707Q = 65280;

    /* renamed from: R */
    public static final int f92708R = 65282;

    /* renamed from: S */
    public static Executor f92709S = C10881c.m41487g();

    /* renamed from: A */
    public Button f92710A;

    /* renamed from: B */
    public Button f92711B;

    /* renamed from: D */
    public C24183b f92713D;

    /* renamed from: E */
    public C24487n0 f92714E;

    /* renamed from: F */
    public FragmentActivity f92715F;

    /* renamed from: G */
    public ContactAllViewModel f92716G;

    /* renamed from: H */
    public LiveData<TMsg<String>> f92717H;

    /* renamed from: I */
    public ArrayList<ForwardPictureInfo> f92718I;

    /* renamed from: h */
    public ContactsPersonList f92720h;

    /* renamed from: i */
    public View f92721i;

    /* renamed from: j */
    public TextView f92722j;

    /* renamed from: k */
    public TextView f92723k;

    /* renamed from: l */
    public View f92724l;

    /* renamed from: m */
    public View f92725m;

    /* renamed from: n */
    public ImageView f92726n;

    /* renamed from: o */
    public TextView f92727o;

    /* renamed from: p */
    public RelativeLayout f92728p;

    /* renamed from: q */
    public RelativeLayout f92729q;

    /* renamed from: r */
    public LinearLayout f92730r;

    /* renamed from: s */
    public ArrayList<ContactPersonInfo> f92731s;

    /* renamed from: u */
    public C24185d f92733u;

    /* renamed from: w */
    public String f92735w;

    /* renamed from: x */
    public int f92736x;

    /* renamed from: y */
    public int f92737y;

    /* renamed from: z */
    public boolean f92738z;

    /* renamed from: t */
    public C25836a f92732t = C25836a.m105597h();

    /* renamed from: v */
    public boolean f92734v = false;

    /* renamed from: C */
    public boolean f92712C = true;

    /* renamed from: J */
    public boolean f92719J = false;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$a */
    public class C24444a implements ContactsPersonList.InterfaceC24517f {
        public C24444a() {
        }

        @Override // com.chaoxing.study.contacts.widget.ContactsPersonList.InterfaceC24517f
        public void onUpdate(List<ContactPersonInfo> selectedList) {
            SystemContactsFragment.this.m99987F9();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$b */
    public class C24445b implements ExpandableListView.OnChildClickListener {
        public C24445b() {
        }

        @Override // android.widget.ExpandableListView.OnChildClickListener
        public boolean onChildClick(ExpandableListView parent, View v11, int groupPosition, int childPosition, long id2) {
            if ((SystemContactsFragment.this.f92720h.getExpandableListAdapter().getChild(groupPosition, childPosition) instanceof ContactsDepartmentInfo) || !(v11 instanceof PersonItemView)) {
                return true;
            }
            PersonItemView personItemView = (PersonItemView) v11;
            if (SystemContactsFragment.this.f92712C) {
                personItemView.m100290b();
                return true;
            }
            ContactPersonInfo personInfo = personItemView.getPersonInfo();
            SystemContactsFragment.this.f92731s = new ArrayList();
            SystemContactsFragment.this.f92731s.add(personInfo);
            if (SystemContactsFragment.this.f92737y == C10883e.f36861j) {
                SystemContactsFragment.this.m99986C9(personItemView.getPersonInfo());
                return true;
            }
            if (personInfo.getType() == 4) {
                return true;
            }
            C40307a.m163727u().mo63343a(SystemContactsFragment.this.getContext(), personInfo.getUid(), null);
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$c */
    public class C24446c implements AdapterView.OnItemLongClickListener {
        public C24446c() {
        }

        @Override // android.widget.AdapterView.OnItemLongClickListener
        public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id2) {
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) itemAtPosition;
                if (contactPersonInfo.getStatus() == 2 && !TextUtils.isEmpty(contactPersonInfo.getPhone())) {
                    SystemContactsFragment.this.mo99097V7(contactPersonInfo);
                    return true;
                }
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$d */
    public class C24447d extends C26058b {
        public C24447d() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            if (C26119y.m106919e0(SystemContactsFragment.this.f92715F)) {
                return;
            }
            if (obj instanceof List) {
                ArrayList arrayList = new ArrayList();
                if (arrayList.size() > 0) {
                    arrayList.clear();
                }
                SystemContactsFragment.this.m100002B9((List) obj);
            }
            SystemContactsFragment.this.f92725m.setVisibility(8);
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPreExecute() {
            SystemContactsFragment.this.f92725m.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$e */
    public class DialogInterfaceOnClickListenerC24448e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f92743a;

        public DialogInterfaceOnClickListenerC24448e(final ContactPersonInfo val$personInfo) {
            this.f92743a = val$personInfo;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            SystemContactsFragment.this.m100003D9(this.f92743a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$f */
    public class C24449f implements Observer<TMsg<String>> {
        public C24449f() {
        }

        @Override // androidx.lifecycle.Observer
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onChanged(@Nullable TMsg<String> pStringTMsg) {
            String errorMsg;
            SystemContactsFragment.this.f92725m.setVisibility(8);
            if (pStringTMsg != null) {
                if (pStringTMsg.getResult() == 1) {
                    errorMsg = pStringTMsg.getMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "发送邀请成功";
                    }
                } else {
                    errorMsg = pStringTMsg.getErrorMsg();
                    if (TextUtils.isEmpty(errorMsg)) {
                        errorMsg = "发送邀请失败";
                    }
                }
                C6518a.m23606k(SystemContactsFragment.this.f92715F, errorMsg).m23623s();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$g */
    public class C24450g implements InterfaceC40499d {

        /* renamed from: a */
        public final /* synthetic */ List f92746a;

        public C24450g(final List val$contactlist) {
            this.f92746a = val$contactlist;
        }

        @Override // p985ud.InterfaceC40499d
        public void onComplete(Object obj) {
            TMsgList tMsgList = (TMsgList) obj;
            List<ContactPersonInfo> msg = tMsgList.getMsg();
            ArrayList arrayList = new ArrayList();
            if (tMsgList.getResult() == 1 && msg != null) {
                for (ContactPersonInfo contactPersonInfo : msg) {
                    int i11 = 0;
                    while (true) {
                        if (i11 < this.f92746a.size()) {
                            ContactPersonInfo contactPersonInfo2 = (ContactPersonInfo) this.f92746a.get(i11);
                            if (!TextUtils.isEmpty(contactPersonInfo2.getPhone()) && TextUtils.equals(contactPersonInfo2.getPhone(), contactPersonInfo.getPhone())) {
                                contactPersonInfo.setShowDesc(contactPersonInfo2.getName());
                                this.f92746a.remove(i11);
                                this.f92746a.add(i11, contactPersonInfo);
                                arrayList.add(contactPersonInfo);
                                break;
                            }
                            i11++;
                        }
                    }
                }
            }
            SystemContactsFragment.this.f92720h.setListPerson(this.f92746a);
            SystemContactsFragment.this.m99985A9(arrayList);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable pThrowable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.study.contacts.ui.SystemContactsFragment$h */
    public class C24451h extends C26058b {
        public C24451h() {
        }

        @Override // com.fanzhou.task.C26058b, com.fanzhou.task.InterfaceC26057a
        public void onPostExecute(Object obj) {
            SystemContactsFragment.this.f92714E.notifyDataSetChanged();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: A9 */
    public void m99985A9(List<ContactPersonInfo> lists) {
        if (lists == null || lists.isEmpty()) {
            return;
        }
        new ArrayList();
        new C24179l(this.f92715F).m98402e(lists);
        this.f92713D.m98435n(lists, new C24451h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F9 */
    public void m99987F9() {
        ArrayList<ContactPersonInfo> arrayList;
        if (!this.f92712C || (arrayList = this.f92731s) == null) {
            return;
        }
        int size = arrayList.size();
        if (size <= 0) {
            this.f92711B.setText(getString(C25727R.string.comment_done));
            this.f92711B.setTextColor(-6710887);
            this.f92711B.setClickable(false);
            return;
        }
        this.f92711B.setText(getString(C25727R.string.comment_done) + "(" + size + ")");
        this.f92711B.setTextColor(-16737793);
        this.f92711B.setClickable(true);
    }

    /* renamed from: y9 */
    private void m100000y9(View view) {
        this.f92721i = view.findViewById(C25727R.id.titleBar);
        this.f92722j = (TextView) view.findViewById(C24133R.id.tvTitle);
        this.f92723k = (TextView) view.findViewById(C24133R.id.tv_iscontacts_have);
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C24133R.id.rl_relativelayout);
        this.f92729q = relativeLayout;
        relativeLayout.setVisibility(0);
        this.f92722j.setText(getString(C24133R.string.pcenter_message_SendWeChat_PhoneContacts));
        Button button = (Button) view.findViewById(C25727R.id.btnBack);
        this.f92710A = button;
        button.setVisibility(0);
        this.f92710A.setOnClickListener(this);
        Button button2 = (Button) view.findViewById(C24133R.id.btnRight);
        this.f92711B = button2;
        if (this.f92712C) {
            button2.setVisibility(0);
        }
        this.f92711B.setOnClickListener(this);
        view.findViewById(C25727R.id.btnDone).setVisibility(8);
        this.f92724l.setOnClickListener(this);
        this.f92720h = (ContactsPersonList) view.findViewById(C24133R.id.listView);
        if (this.f92734v) {
            this.f92721i.setVisibility(8);
            this.f92724l.setVisibility(8);
        } else {
            this.f92721i.setVisibility(0);
            this.f92724l.setVisibility(0);
            this.f92720h.addHeaderView(this.f92724l);
        }
        C24487n0 c24487n0 = new C24487n0(getActivity());
        this.f92714E = c24487n0;
        c24487n0.m100124S(this.f92712C);
        this.f92714E.m100127W(this.f92731s);
        this.f92714E.m100155z(this.f92736x);
        this.f92714E.m100151v(this);
        this.f92714E.m100154y(this.f92713D);
        this.f92720h.setAdapter((C24493t) this.f92714E);
        this.f92720h.setOnSelectedItemUpdateListener(new C24444a());
        this.f92725m = view.findViewById(C24133R.id.pbWait);
        ImageView imageView = (ImageView) view.findViewById(C24133R.id.ivLoad);
        this.f92726n = imageView;
        imageView.setOnClickListener(this);
        this.f92730r = (LinearLayout) view.findViewById(C24133R.id.llSelected);
        this.f92720h.setLetterBar((LetterBar) view.findViewById(C24133R.id.vg_letter_bar));
        this.f92720h.setOnChildClickListener(new C24445b());
        this.f92720h.setOnItemLongClickListener(new C24446c());
    }

    /* renamed from: z9 */
    private void m100001z9() {
        this.f92733u.m98487e(this.f92735w, new C24447d());
    }

    /* renamed from: B9 */
    public final void m100002B9(final List<ContactPersonInfo> contactlist) {
        if (!this.f92734v && contactlist.isEmpty()) {
            m100004E9("请检查是否开启手机通讯录访问权限?");
            this.f92719J = true;
        }
        String strM87145l9 = C21883s.m87145l9(1);
        HashMap map = new HashMap();
        if (contactlist == null || contactlist.isEmpty()) {
            if (!this.f92719J) {
                C6518a.m23606k(this.f92715F, "抱歉，没找到相应的结果").m23623s();
            }
            this.f92720h.setVisibility(8);
            return;
        }
        this.f92720h.setVisibility(0);
        JSONArray jSONArray = new JSONArray();
        for (ContactPersonInfo contactPersonInfo : contactlist) {
            contactPersonInfo.setStatus(2);
            try {
                if (!TextUtils.isEmpty(contactPersonInfo.getPhone())) {
                    jSONArray.put(Long.parseLong(contactPersonInfo.getPhone()));
                }
            } catch (NumberFormatException e11) {
                e11.printStackTrace();
            }
        }
        if (jSONArray.length() == 0) {
            return;
        }
        map.put("phones", jSONArray.toString());
        new C26060d(this.f92715F, strM87145l9, map, ContactPersonInfo.class, null).m106471f(new C24450g(contactlist));
    }

    /* renamed from: D9 */
    public void m100003D9(final ContactPersonInfo personInfo) {
        this.f92720h.m107203C();
        LiveData<TMsg<String>> liveDataM100205q = this.f92716G.m100205q(personInfo.getUid(), personInfo.getPhone(), personInfo.getEmail());
        this.f92717H = liveDataM100205q;
        liveDataM100205q.observe(getViewLifecycleOwner(), new C24449f());
    }

    /* renamed from: E9 */
    public final void m100004E9(String str) {
        this.f92729q.setVisibility(8);
        this.f92723k.setVisibility(0);
        this.f92724l.setVisibility(8);
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: V7 */
    public void mo99097V7(final ContactPersonInfo personInfo) {
        new CustomerDialog(this.f92715F).m24858C(personInfo.getShowName() + "还没有使用超星客户端\n快邀请你的小伙伴吧").m24864I(EditorForHtmlFragment.f41743O1, null).m24869N("发送", new DialogInterfaceOnClickListenerC24448e(personInfo)).show();
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: c */
    public void mo99107c(ContactPersonInfo personInfo, boolean add) {
        Intent intent = new Intent(getActivity(), (Class<?>) ValidateFriendActivity.class);
        String phone = personInfo.getPhone();
        if (TextUtils.isEmpty(phone)) {
            phone = personInfo.getEmail();
        }
        intent.putExtra("account", phone);
        intent.putExtra("name", personInfo.getName());
        intent.putExtra("removeFriend", !add);
        intent.putExtra("friendid", personInfo.getUid());
        intent.putExtra("friendPid", personInfo.getPuid());
        startActivityForResult(intent, 3);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    public boolean onBackPressed() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", this.f92731s);
        getActivity().setResult(11, intent);
        getActivity().finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f92713D.m98438q();
        super.onDestroy();
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
        Intent intent = new Intent();
        intent.putParcelableArrayListExtra("selectedItems", this.f92731s);
        getActivity().setResult(-1, intent);
        getActivity().finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: C9 */
    public void m99986C9(final ContactPersonInfo personInfo) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        C40307a.m163716j().mo63303o(getActivity(), this, personInfo, arguments, 5);
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        super.mo925N8(keyword);
        this.f92735w = keyword;
        m100001z9();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(@Nullable Bundle savedInstanceState) {
        super.onActivityCreated(savedInstanceState);
        m100001z9();
        getActivity();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1) {
            if (resultCode == 11 && data != null) {
                ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("selectedItems");
                if (parcelableArrayListExtra != null) {
                    this.f92731s.clear();
                    this.f92731s.addAll(parcelableArrayListExtra);
                    parcelableArrayListExtra.clear();
                }
                this.f92720h.getExpandableListAdapter().notifyDataSetChanged();
                m99987F9();
                return;
            }
            if (resultCode == -1) {
                getActivity().setResult(-1, data);
                getActivity().finish();
                return;
            }
            return;
        }
        if (requestCode == 3) {
            this.f92720h.getExpandableListAdapter().notifyDataSetChanged();
            return;
        }
        if (requestCode == 5) {
            if (resultCode == -1) {
                int i11 = this.f92736x;
                if (i11 == C10883e.f36857h || i11 == C10883e.f36861j) {
                    Intent intent = new Intent();
                    intent.putParcelableArrayListExtra("selectedItems", this.f92731s);
                    getActivity().setResult(-1, intent);
                    getActivity().finish();
                    return;
                }
                return;
            }
            return;
        }
        if (requestCode == 65281 && resultCode == -1) {
            C40307a.m163716j().mo63289a(requestCode, resultCode, data);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f92715F = getActivity();
        this.f92733u = new C24185d(activity);
        this.f92713D = new C24183b(activity);
        this.f92716G = (ContactAllViewModel) new ViewModelProvider(this).get(ContactAllViewModel.class);
        Bundle arguments = getArguments();
        if (arguments != null) {
            String string = arguments.getString("from");
            this.f92736x = arguments.getInt(C10883e.f36843a);
            this.f92737y = arguments.getInt(C10883e.f36845b);
            this.f92731s = arguments.getParcelableArrayList("selectedItems");
            this.f92738z = "addGroupMember".equals(string);
            this.f92712C = arguments.getBoolean("choiceModel", true);
            if (this.f92736x == C10883e.f36859i) {
                this.f92712C = false;
            }
            this.f92734v = arguments.getBoolean("isFromSearch");
            if (this.f27010f == null) {
                this.f92734v = false;
            } else {
                this.f92734v = true;
            }
            this.f92735w = arguments.getString("keywords");
        }
        if (this.f92731s == null) {
            this.f92731s = new ArrayList<>();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.equals(this.f92724l)) {
            Intent intent = new Intent(getActivity(), (Class<?>) SystemContactsSearchActivity.class);
            Bundle arguments = getArguments();
            if (arguments == null) {
                arguments = new Bundle();
            }
            arguments.putBoolean("choiceModel", this.f92712C);
            arguments.putParcelableArrayList("selectedItems", this.f92731s);
            arguments.putInt("selCount", this.f92731s.size());
            intent.putExtras(arguments);
            startActivityForResult(intent, 1);
        } else if (v11.equals(this.f92710A)) {
            getActivity().onBackPressed();
        } else if (v11.equals(this.f92711B)) {
            if (this.f92736x == C10883e.f36857h) {
                if (this.f92731s.isEmpty()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                Intent intent2 = new Intent();
                intent2.putParcelableArrayListExtra("selectedItems", this.f92731s);
                getActivity().setResult(-1, intent2);
                getActivity().finish();
            } else {
                if (this.f92731s.isEmpty()) {
                    NBSActionInstrumentation.onClickEventExit();
                    return;
                }
                Intent intent3 = new Intent();
                intent3.putParcelableArrayListExtra("selectedItems", this.f92731s);
                getActivity().setResult(-1, intent3);
                getActivity().finish();
            }
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        this.f92724l = inflater.inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        View viewInflate = inflater.inflate(C24133R.layout.system_contacts, (ViewGroup) null);
        m100000y9(viewInflate);
        NBSFragmentSession.fragmentOnCreateViewEnd(this);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        NBSFragmentSession.fragmentResumeBegin(this);
        super.onResume();
        m99987F9();
        C24487n0 c24487n0 = this.f92714E;
        if (c24487n0 != null) {
            c24487n0.notifyDataSetChanged();
        }
        NBSFragmentSession.fragmentResumeEnd(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        NBSFragmentSession.fragmentStartBegin(this);
        super.onStart();
        NBSFragmentSession.fragmentStartEnd(this);
    }

    /* renamed from: x9 */
    public final void m100005x9(ContactPersonInfo personInfo, List<FriendFlowerData> flowerDatas) throws ConcurrentModificationException {
        for (FriendFlowerData friendFlowerData : flowerDatas) {
            if (!TextUtils.isEmpty(friendFlowerData.getPuid()) && !TextUtils.isEmpty(personInfo.getPuid()) && TextUtils.equals(friendFlowerData.getPuid(), personInfo.getPuid())) {
                personInfo.setUserFlowerData(friendFlowerData.getCount());
                return;
            }
        }
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: C3 */
    public void mo99083C3(ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: E5 */
    public void mo99086E5(List<ContactsDepartmentInfo> departmentInfoLists) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: H4 */
    public void mo99089H4(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: N7 */
    public void mo99092N7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: X7 */
    public void mo99100X7(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: Y5 */
    public void mo99102Y5(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: b6 */
    public void mo99106b6(DeptItemView deptItemView) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: e4 */
    public void mo99110e4(ContactPersonInfo personInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: l3 */
    public void mo99112l3(ContactsDepartmentInfo departmentInfo) {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: a1 */
    public void mo99105a1() {
    }

    @Override // com.chaoxing.study.contacts.p267ui.C24493t.p
    /* renamed from: n3 */
    public void mo99113n3(ContactPersonInfo personInfo, boolean add) {
    }
}
