package com.chaoxing.mobile.chat.p217ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.TextView;
import androidx.loader.app.LoaderManager;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.BaseSearchFragment;
import com.chaoxing.mobile.chat.ChatCourseInfo;
import com.chaoxing.mobile.chat.manager.C8717g0;
import com.chaoxing.mobile.chat.manager.C8768q1;
import com.chaoxing.mobile.chat.p217ui.C9885f3;
import com.chaoxing.mobile.common.C10881c;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.resource.flower.UserFlower;
import com.chaoxing.mobile.search.widget.SearchBar;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.chaoxing.study.contacts.manager.C24183b;
import com.chaoxing.study.contacts.p267ui.SelPersonActivity;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.SwipeListView;
import com.hyphenate.chat.EMClient;
import com.hyphenate.chat.EMGroup;
import com.hyphenate.exceptions.HyphenateException;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import p693js.C35189c;
import p784nh.C37957e;
import p985ud.C40496a;
import p985ud.InterfaceC40498c;
import p985ud.InterfaceC40499d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class ImGroupMemberFragment extends BaseSearchFragment implements View.OnClickListener {

    /* renamed from: D */
    public static final int f32343D = 45052;

    /* renamed from: E */
    public static final int f32344E = 43777;

    /* renamed from: F */
    public static final int f32345F = 43778;

    /* renamed from: G */
    public static final int f32346G = 65287;

    /* renamed from: H */
    public static Executor f32347H = C10881c.m41487g();

    /* renamed from: A */
    public C37957e f32348A;

    /* renamed from: B */
    public ChatCourseInfo f32349B;

    /* renamed from: C */
    public C24183b f32350C;

    /* renamed from: h */
    public TextView f32351h;

    /* renamed from: i */
    public Button f32352i;

    /* renamed from: j */
    public SwipeListView f32353j;

    /* renamed from: k */
    public C9885f3 f32354k;

    /* renamed from: l */
    public View f32355l;

    /* renamed from: m */
    public TextView f32356m;

    /* renamed from: n */
    public View f32357n;

    /* renamed from: o */
    public Button f32358o;

    /* renamed from: p */
    public LoaderManager f32359p;

    /* renamed from: q */
    public Activity f32360q;

    /* renamed from: t */
    public ContactPersonInfo f32363t;

    /* renamed from: u */
    public String f32364u;

    /* renamed from: v */
    public EMGroup f32365v;

    /* renamed from: w */
    public C35189c f32366w;

    /* renamed from: y */
    public int f32368y;

    /* renamed from: z */
    public int f32369z;

    /* renamed from: r */
    public ArrayList<ContactPersonInfo> f32361r = new ArrayList<>();

    /* renamed from: s */
    public ArrayList<ContactPersonInfo> f32362s = new ArrayList<>();

    /* renamed from: x */
    public List<UserFlower> f32367x = null;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$a */
    public class DialogInterfaceOnClickListenerC9693a implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32370a;

        public DialogInterfaceOnClickListenerC9693a(final CustomerDialog val$cd) {
            this.f32370a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32370a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$b */
    public class DialogInterfaceOnClickListenerC9694b implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32372a;

        public DialogInterfaceOnClickListenerC9694b(final ContactPersonInfo val$member) {
            this.f32372a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ImGroupMemberFragment.this.m37313H9(this.f32372a, true);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$c */
    public class C9695c implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32374a;

        public C9695c(final ContactPersonInfo val$member) {
            this.f32374a = val$member;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean aBoolean) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            if (!aBoolean.booleanValue()) {
                C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
                return;
            }
            if (ImGroupMemberFragment.this.f32362s != null && !ImGroupMemberFragment.this.f32362s.isEmpty()) {
                Iterator it = ImGroupMemberFragment.this.f32362s.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (this.f32374a.getUid().equals(contactPersonInfo.getUid())) {
                        ImGroupMemberFragment.this.f32362s.remove(contactPersonInfo);
                        break;
                    }
                }
            }
            ImGroupMemberFragment.this.m37326U9(false);
            ImGroupMemberFragment.this.f32360q.setResult(-1);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$d */
    public class C9696d implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32376a;

        public C9696d(final ContactPersonInfo val$member) {
            this.f32376a = val$member;
        }

        /* renamed from: a */
        public Boolean m37344a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f32376a.getMute() == 1) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f32376a.getUid());
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ImGroupMemberFragment.this.f32364u, arrayList);
                }
                EMClient.getInstance().groupManager().removeUserFromGroup(ImGroupMemberFragment.this.f32364u, this.f32376a.getUid());
                ImGroupMemberFragment imGroupMemberFragment = ImGroupMemberFragment.this;
                imGroupMemberFragment.f32365v = C8717g0.m33300o0(imGroupMemberFragment.f32364u);
                C8717g0.m33259Y(ImGroupMemberFragment.this.f32365v);
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37344a = m37344a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37344a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$e */
    public class C9697e implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32378a;

        /* renamed from: b */
        public final /* synthetic */ boolean f32379b;

        public C9697e(final ContactPersonInfo val$member, final boolean val$add) {
            this.f32378a = val$member;
            this.f32379b = val$add;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            if (!bool.booleanValue()) {
                C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
                return;
            }
            if (ImGroupMemberFragment.this.f32362s != null && !ImGroupMemberFragment.this.f32362s.isEmpty()) {
                Iterator it = ImGroupMemberFragment.this.f32362s.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (this.f32378a.getUid().equals(contactPersonInfo.getUid())) {
                        contactPersonInfo.setMute(this.f32379b ? 1 : 0);
                        break;
                    }
                }
            }
            ImGroupMemberFragment.this.m37326U9(false);
            ImGroupMemberFragment.this.f32360q.setResult(-1);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$f */
    public class C9698f implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32381a;

        /* renamed from: b */
        public final /* synthetic */ boolean f32382b;

        public C9698f(final ContactPersonInfo val$member, final boolean val$add) {
            this.f32381a = val$member;
            this.f32382b = val$add;
        }

        /* renamed from: a */
        public Boolean m37346a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(this.f32381a.getUid());
                if (this.f32382b) {
                    EMClient.getInstance().groupManager().muteGroupMembers(ImGroupMemberFragment.this.f32364u, arrayList, 31104000000L);
                } else {
                    EMClient.getInstance().groupManager().unMuteGroupMembers(ImGroupMemberFragment.this.f32364u, arrayList);
                }
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37346a = m37346a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37346a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$g */
    public class C9699g implements InterfaceC40499d<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32384a;

        /* renamed from: b */
        public final /* synthetic */ boolean f32385b;

        public C9699g(final ContactPersonInfo val$member, final boolean val$add) {
            this.f32384a = val$member;
            this.f32385b = val$add;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Boolean bool) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            if (!bool.booleanValue()) {
                C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
                return;
            }
            if (ImGroupMemberFragment.this.f32362s != null && !ImGroupMemberFragment.this.f32362s.isEmpty()) {
                Iterator it = ImGroupMemberFragment.this.f32362s.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) it.next();
                    if (this.f32384a.getUid().equals(contactPersonInfo.getUid())) {
                        contactPersonInfo.setManager(this.f32385b ? 1 : 0);
                        contactPersonInfo.setMute(0);
                        break;
                    }
                }
            }
            ImGroupMemberFragment.this.m37326U9(false);
            ImGroupMemberFragment.this.f32360q.setResult(-1);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            C6518a.m23606k(ImGroupMemberFragment.this.f32360q, "操作失败！").m23623s();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$h */
    public class C9700h implements InterfaceC40498c<Boolean> {

        /* renamed from: a */
        public final /* synthetic */ boolean f32387a;

        /* renamed from: b */
        public final /* synthetic */ ContactPersonInfo f32388b;

        public C9700h(final boolean val$add, final ContactPersonInfo val$member) {
            this.f32387a = val$add;
            this.f32388b = val$member;
        }

        /* renamed from: a */
        public Boolean m37348a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                if (this.f32387a) {
                    EMClient.getInstance().groupManager().addGroupAdmin(ImGroupMemberFragment.this.f32364u, this.f32388b.getUid());
                    if (this.f32388b.getMute() == 1) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f32388b.getUid());
                        EMClient.getInstance().groupManager().unMuteGroupMembers(ImGroupMemberFragment.this.f32364u, arrayList);
                    }
                } else {
                    EMClient.getInstance().groupManager().removeGroupAdmin(ImGroupMemberFragment.this.f32364u, this.f32388b.getUid());
                }
                ImGroupMemberFragment imGroupMemberFragment = ImGroupMemberFragment.this;
                imGroupMemberFragment.f32365v = C8717g0.m33300o0(imGroupMemberFragment.f32364u);
                C8717g0.m33259Y(ImGroupMemberFragment.this.f32365v);
                Boolean bool = Boolean.TRUE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool;
            } catch (HyphenateException e11) {
                e11.printStackTrace();
                Boolean bool2 = Boolean.FALSE;
                NBSRunnableInstrumentation.sufRunMethod(this);
                return bool2;
            }
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Boolean doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Boolean boolM37348a = m37348a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return boolM37348a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$i */
    public class RunnableC9701i implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();

        public RunnableC9701i() {
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ImGroupMemberFragment.this.f32353j.m107075z(true, null);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$j */
    public class C9702j implements Comparator<ContactPersonInfo> {
        public C9702j() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(ContactPersonInfo lhs, ContactPersonInfo rhs) {
            if (lhs.getMemberType() == 4) {
                return -1;
            }
            if (rhs.getMemberType() == 4) {
                return 1;
            }
            if (lhs.getManager() == 5) {
                return -1;
            }
            if (rhs.getManager() == 3) {
                return 1;
            }
            if (lhs.getMemberType() != rhs.getMemberType()) {
                return rhs.getMemberType() - lhs.getMemberType();
            }
            return 0;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$k */
    public class C9703k implements C37957e.c {
        public C9703k() {
        }

        @Override // p784nh.C37957e.c
        /* renamed from: a */
        public void mo34995a() {
            if (ImGroupMemberFragment.this.f32354k != null) {
                ImGroupMemberFragment.this.f32354k.notifyDataSetChanged();
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$l */
    public class C9704l implements InterfaceC40499d<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f32392a;

        public C9704l(final String val$kw) {
            this.f32392a = val$kw;
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(List<ContactPersonInfo> contactPersonInfos) {
            if (C26119y.m106919e0(ImGroupMemberFragment.this.getContext()) || contactPersonInfos == null || !C26117w.m106852d(this.f32392a, ImGroupMemberFragment.this.f27011g)) {
                return;
            }
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
            ImGroupMemberFragment.this.f32362s.clear();
            ImGroupMemberFragment.this.f32362s.addAll(contactPersonInfos);
            ImGroupMemberFragment.this.m37326U9(false);
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
            ImGroupMemberFragment.this.f32355l.setVisibility(8);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$m */
    public class C9705m implements InterfaceC40498c<List<ContactPersonInfo>> {

        /* renamed from: a */
        public final /* synthetic */ String f32394a;

        public C9705m(final String val$kw) {
            this.f32394a = val$kw;
        }

        /* renamed from: a */
        public List<ContactPersonInfo> m37351a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            if (!C26117w.m106852d(this.f32394a, ImGroupMemberFragment.this.f27011g)) {
                NBSRunnableInstrumentation.sufRunMethod(this);
                return null;
            }
            ArrayList arrayList = new ArrayList();
            List<ContactPersonInfo> listM139849C = C35189c.m139842N(ImGroupMemberFragment.this.getContext()).m139849C(this.f32394a);
            if (listM139849C != null && !listM139849C.isEmpty()) {
                List<String> members = ImGroupMemberFragment.this.f32365v.getMembers();
                members.addAll(ImGroupMemberFragment.this.f32365v.getAdminList());
                members.add(ImGroupMemberFragment.this.f32365v.getOwner());
                String owner = ImGroupMemberFragment.this.f32365v.getOwner();
                for (ContactPersonInfo contactPersonInfo : listM139849C) {
                    String uid = contactPersonInfo.getUid();
                    int iIndexOf = members.indexOf(uid);
                    if (iIndexOf > -1) {
                        if (C8717g0.m33269d1(ImGroupMemberFragment.this.f32365v, uid)) {
                            contactPersonInfo.setMute(1);
                        } else {
                            contactPersonInfo.setMute(0);
                        }
                        if (uid.equals(owner)) {
                            contactPersonInfo.setManager(5);
                        } else if (C8717g0.m33261Z0(ImGroupMemberFragment.this.f32365v, uid)) {
                            contactPersonInfo.setManager(1);
                        } else {
                            contactPersonInfo.setManager(0);
                        }
                        arrayList.add(contactPersonInfo);
                        members.remove(iIndexOf);
                    }
                }
                NBSRunnableInstrumentation.sufRunMethod(this);
                return arrayList;
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return arrayList;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ List<ContactPersonInfo> doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            List<ContactPersonInfo> listM37351a = m37351a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return listM37351a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$n */
    public class C9706n implements AdapterView.OnItemClickListener {
        public C9706n() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) parent.getItemAtPosition(position);
            if (contactPersonInfo == null) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            if (contactPersonInfo.getMemberType() == 0) {
                ImGroupMemberFragment.this.m31678w8();
                if (ImGroupMemberFragment.this.f32368y == C10883e.f36835S) {
                    ImGroupMemberFragment.this.m37323R9(contactPersonInfo);
                } else {
                    ImGroupMemberFragment.this.m37342j8(contactPersonInfo.getUid());
                }
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$o */
    public class C9707o implements C9885f3.i {
        public C9707o() {
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: a */
        public void mo34783a(ContactPersonInfo delMember) {
            ImGroupMemberFragment.this.f32353j.m107220N();
            if (delMember == null) {
                return;
            }
            ImGroupMemberFragment.this.m37322Q9(delMember);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: b */
        public void mo34784b(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32363t = member;
            ImGroupMemberFragment.this.m37314I9(member.getUid(), true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: c */
        public void mo34785c(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32363t = member;
            ImGroupMemberFragment.this.m37314I9(member.getUid(), false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: d */
        public void mo34786d(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32353j.m107220N();
            if (member == null) {
                return;
            }
            ImGroupMemberFragment.this.m37318M9(member, true);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: e */
        public void mo34787e(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32353j.m107220N();
            if (member == null) {
                return;
            }
            ImGroupMemberFragment.this.m37313H9(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: f */
        public void mo34788f(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32353j.m107220N();
            if (member == null) {
                return;
            }
            ImGroupMemberFragment.this.m37318M9(member, false);
        }

        @Override // com.chaoxing.mobile.chat.p217ui.C9885f3.i
        /* renamed from: g */
        public void mo34789g(ContactPersonInfo member) {
            ImGroupMemberFragment.this.f32353j.m107220N();
            if (member == null) {
                return;
            }
            ImGroupMemberFragment.this.m37321P9(member);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$p */
    public class DialogInterfaceOnClickListenerC9708p implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC9708p() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$q */
    public class DialogInterfaceOnClickListenerC9709q implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32399a;

        public DialogInterfaceOnClickListenerC9709q(final ContactPersonInfo val$member) {
            this.f32399a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ImGroupMemberFragment.this.m37325T9(this.f32399a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$r */
    public class C9710r implements InterfaceC40499d<Void> {
        public C9710r() {
        }

        @Override // p985ud.InterfaceC40499d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onComplete(Void aVoid) {
            if (C26119y.m106919e0(ImGroupMemberFragment.this.getContext())) {
                return;
            }
            ImGroupMemberFragment.this.f32360q.setResult(-1);
            ImGroupMemberFragment.this.f32360q.finish();
        }

        @Override // p985ud.InterfaceC40499d
        public void onError(Throwable throwable) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$s */
    public class C9711s implements InterfaceC40498c<Void> {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32402a;

        public C9711s(final ContactPersonInfo val$member) {
            this.f32402a = val$member;
        }

        /* renamed from: a */
        public Void m37353a() {
            NBSRunnableInstrumentation.preRunMethod(this);
            try {
                EMClient.getInstance().groupManager().changeOwner(ImGroupMemberFragment.this.f32364u, this.f32402a.getUid());
                C8717g0.m33300o0(ImGroupMemberFragment.this.f32364u);
            } catch (HyphenateException e11) {
                e11.printStackTrace();
            }
            NBSRunnableInstrumentation.sufRunMethod(this);
            return null;
        }

        @Override // p985ud.InterfaceC40498c
        public /* bridge */ /* synthetic */ Void doInBackground() {
            NBSRunnableInstrumentation.preRunMethod(this);
            Void voidM37353a = m37353a();
            NBSRunnableInstrumentation.sufRunMethod(this);
            return voidM37353a;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$t */
    public class DialogInterfaceOnClickListenerC9712t implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f32404a;

        public DialogInterfaceOnClickListenerC9712t(final CustomerDialog val$cd) {
            this.f32404a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f32404a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.chat.ui.ImGroupMemberFragment$u */
    public class DialogInterfaceOnClickListenerC9713u implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ContactPersonInfo f32406a;

        public DialogInterfaceOnClickListenerC9713u(final ContactPersonInfo val$member) {
            this.f32406a = val$member;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            ImGroupMemberFragment.this.m37315J9(this.f32406a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: H9 */
    public void m37313H9(final ContactPersonInfo member, boolean add) {
        this.f32355l.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9700h(add, member)).mo31205b(new C9699g(member, add));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I9 */
    public void m37314I9(String uid, boolean add) {
        ValidateFriendActivity.m100022q5(this.f32360q, 65287, uid, !add);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J9 */
    public void m37315J9(ContactPersonInfo member) {
        ((TextView) this.f32355l.findViewById(C8207R.id.tvLoading)).setText(C8207R.string.group_member_del);
        this.f32355l.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9696d(member)).mo31205b(new C9695c(member));
    }

    /* renamed from: K9 */
    public static ImGroupMemberFragment m37316K9(Bundle args) {
        ImGroupMemberFragment imGroupMemberFragment = new ImGroupMemberFragment();
        imGroupMemberFragment.setArguments(args);
        return imGroupMemberFragment;
    }

    /* renamed from: L9 */
    private void m37317L9() {
        Intent intent = new Intent(this.f32360q, (Class<?>) SearchImGroupMemberActivity.class);
        intent.putExtras(getArguments());
        startActivityForResult(intent, 43777);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M9 */
    public void m37318M9(ContactPersonInfo member, boolean add) {
        this.f32355l.setVisibility(0);
        C40496a.m164887c().mo31222a(new C9698f(member, add)).mo31205b(new C9697e(member, add));
    }

    /* renamed from: N9 */
    private void m37319N9() {
        EMGroup eMGroupM33298n0 = C8717g0.m33298n0(this.f32364u);
        this.f32365v = eMGroupM33298n0;
        if (eMGroupM33298n0 == null) {
            C6518a.m23606k(this.f32360q, "获取群聊详情失败!").m23623s();
            this.f32360q.finish();
            return;
        }
        if (this.f32368y == C10883e.f36835S) {
            this.f32351h.setText(C8207R.string.message_chatinfo_select_new);
        } else {
            this.f32351h.setText("群聊成员");
        }
        this.f32352i.setVisibility(0);
        GroupAuth groupAuth = new GroupAuth();
        String uid = AccountManager.m97946E().m97969F().getUid();
        if (this.f32368y != C10883e.f36873p && this.f32369z != C10883e.f36854f0 && (this.f32365v.getOwner().equals(uid) || C8717g0.m33261Z0(this.f32365v, uid))) {
            groupAuth.setShowSignbanSet(1);
            groupAuth.setDelMem(1);
            if (this.f32365v.getOwner().equals(uid) && !C8768q1.m33757l1(this.f32365v)) {
                groupAuth.setAddManager(1);
            }
        }
        if (this.f32368y != C10883e.f36873p) {
            this.f32354k = new C9885f3(this.f32360q, this.f32361r, groupAuth, this.f32367x);
            this.f32358o.setVisibility(0);
        } else {
            C9885f3 c9885f3 = new C9885f3(this.f32360q, this.f32361r, groupAuth, this.f32348A, this.f32349B);
            this.f32354k = c9885f3;
            c9885f3.m37984o(this.f32367x);
        }
        this.f32354k.m37979j(this.f32350C);
        this.f32353j.setOnItemClickListener(new C9706n());
        this.f32354k.m37981l(new C9707o());
        this.f32353j.setAdapter((BaseAdapter) this.f32354k);
        if (this.f32365v != null) {
            ArrayList arrayList = new ArrayList(this.f32365v.getAdminList());
            arrayList.addAll(this.f32365v.getMembers());
            if (arrayList.isEmpty()) {
                return;
            }
            arrayList.add(0, this.f32365v.getOwner());
            m37326U9(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P9 */
    public void m37321P9(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f32360q);
        customerDialog.m24858C(getString(C8207R.string.message_chat_group_add_admin, member.getShowName()));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9693a(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC9694b(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q9 */
    public void m37322Q9(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f32360q);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(getString(C8207R.string.message_chat_delete_member_tag1) + name + getString(C8207R.string.message_chat_delete_member_tag2));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9712t(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC9713u(member));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R9 */
    public void m37323R9(final ContactPersonInfo member) {
        CustomerDialog customerDialog = new CustomerDialog(this.f32360q);
        String name = member.getName();
        if (C26117w.m106865q(name)) {
            name = member.getNick();
        }
        customerDialog.m24858C(getString(C8207R.string.message_chatinfo_select_new_tag1) + name + getString(C8207R.string.message_chatinfo_select_new_tag2));
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC9708p());
        customerDialog.m24869N(getString(C8207R.string.comment_done), new DialogInterfaceOnClickListenerC9709q(member));
        customerDialog.show();
    }

    /* renamed from: S9 */
    private void m37324S9(ArrayList<ContactPersonInfo> list_member) {
        if (list_member == null) {
            return;
        }
        Collections.sort(list_member, new C9702j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: U9 */
    public void m37326U9(boolean reLoadMemberFromWeb) {
        this.f32361r.clear();
        if (C26117w.m106867s(this.f27011g)) {
            this.f32353j.m107074y();
            this.f32354k.notifyDataSetChanged();
            return;
        }
        if (this.f32365v != null) {
            this.f32361r.addAll(this.f32362s);
            List<UserFlower> list = this.f32367x;
            if (list == null || list.isEmpty()) {
                m37320O9(this.f32361r);
            }
        }
        m37324S9(this.f32361r);
        this.f32354k.notifyDataSetChanged();
        if (this.f32361r.isEmpty()) {
            this.f32353j.m107074y();
            this.f32356m.setVisibility(0);
        } else {
            this.f32356m.setVisibility(8);
            this.f32353j.post(new RunnableC9701i());
        }
    }

    private void initView(View rootView) {
        this.f32357n = rootView.findViewById(C8207R.id.viewTitleBar);
        this.f32351h = (TextView) rootView.findViewById(C8207R.id.tvTitle);
        this.f32352i = (Button) rootView.findViewById(C8207R.id.btnLeft);
        Button button = (Button) rootView.findViewById(C8207R.id.btnRight);
        this.f32358o = button;
        button.setCompoundDrawablesWithIntrinsicBounds(getResources().getDrawable(C25727R.drawable.icon_group_add), (Drawable) null, (Drawable) null, (Drawable) null);
        this.f32358o.setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) rootView.findViewById(C8207R.id.lvGroupMember);
        this.f32353j = swipeListView;
        swipeListView.setFooterDividersEnabled(false);
        this.f32353j.m107217F(SwipeListView.f100641V0);
        this.f32353j.m107074y();
        SearchBar searchBar = (SearchBar) LayoutInflater.from(this.f32360q).inflate(C25727R.layout.search_bar_normal, (ViewGroup) null);
        searchBar.setSearchText(C8207R.string.chaoxing_finding);
        this.f32355l = rootView.findViewById(C8207R.id.viewLoading);
        TextView textView = (TextView) rootView.findViewById(C8207R.id.noDataTip);
        this.f32356m = textView;
        textView.setText(C25727R.string.common_no_search_result);
        if (this.f27009e) {
            this.f32357n.setVisibility(8);
        } else {
            this.f32353j.addHeaderView(searchBar);
        }
        this.f32358o.setOnClickListener(this);
        this.f32352i.setOnClickListener(this);
        searchBar.setOnClickListener(this);
        this.f32348A.m156379h(new C9703k());
    }

    @Override // com.chaoxing.mobile.app.BaseSearchFragment, am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(final String kw2) {
        super.mo925N8(this.f27011g);
        this.f27011g = kw2;
        if (this.f32362s.isEmpty()) {
            this.f32355l.setVisibility(0);
        }
        C40496a.m164887c().m31224b(new C9705m(kw2), f32347H).mo31205b(new C9704l(kw2));
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f32350C.m98438q();
        super.onDestroy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: T9 */
    public void m37325T9(final ContactPersonInfo member) {
        C40496a.m164887c().m31224b(new C9711s(member), f32347H).mo31205b(new C9710r());
    }

    /* renamed from: j8 */
    public void m37342j8(String uId) {
        Intent intentM101055b = C24702w.m101055b(getContext(), null, uId);
        ChatCourseInfo chatCourseInfo = (ChatCourseInfo) getArguments().getParcelable("clazzData");
        if (chatCourseInfo != null) {
            intentM101055b.putExtra(C10883e.f36845b, C10883e.f36854f0);
            intentM101055b.putExtra("clazzData", chatCourseInfo);
        }
        this.f32360q.startActivity(intentM101055b);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode != 43777) {
            if (requestCode == 43778) {
                this.f32365v = C8717g0.m33298n0(this.f32364u);
                this.f32360q.setResult(-1);
                m37326U9(true);
            } else if (requestCode == 65287 && resultCode == -1 && this.f32363t != null) {
                m37326U9(false);
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f32360q = activity;
        this.f32350C = new C24183b(this.f32360q);
        this.f32359p = getLoaderManager();
        this.f32366w = C35189c.m139842N(activity);
        this.f32348A = new C37957e(this.f32360q, this.f32359p);
        this.f32367x = new ArrayList();
        Bundle arguments = getArguments();
        if (arguments == null) {
            getActivity().finish();
            return;
        }
        this.f32364u = arguments.getString("imGroupId");
        this.f32368y = arguments.getInt(C10883e.f36843a);
        this.f32369z = arguments.getInt(C10883e.f36845b);
        this.f32349B = (ChatCourseInfo) arguments.getParcelable("courseInfo");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11 == this.f32352i) {
            onBackPressed();
            this.f32360q.finish();
        } else if (v11.getId() == C8207R.id.searchBar) {
            m37317L9();
        } else if (v11 == this.f32358o) {
            Intent intent = new Intent(this.f32360q, (Class<?>) SelPersonActivity.class);
            intent.putExtra(C10883e.f36843a, C10883e.f36857h);
            intent.putExtra("imGroupId", this.f32364u);
            intent.putExtra("selectedItems", new SelPersonInfo());
            startActivityForResult(intent, 43778);
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_im_group_member, container, false);
        initView(viewInflate);
        m37319N9();
        m37326U9(true);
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

    /* renamed from: O9 */
    private void m37320O9(final List<ContactPersonInfo> personInfos) {
    }
}
