package com.chaoxing.mobile.resource.home;

import am.C0163c;
import am.InterfaceC0162b;
import am.InterfaceC0165e;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.loader.app.LoaderManager;
import androidx.loader.content.Loader;
import bm.C2994b;
import com.chaoxing.android.app.BaseFragment;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.core.widget.CustomerDialog;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.libhtmleditor.p215ui.NewCommonHtmlEditorFragment;
import com.chaoxing.mobile.C21883s;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.common.C10885g;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.JoinGroupWithDialogHelper;
import com.chaoxing.mobile.group.branch.C14104d0;
import com.chaoxing.mobile.group.branch.C14122s;
import com.chaoxing.mobile.group.branch.C14125v;
import com.chaoxing.mobile.group.branch.GroupFolderEditorActivity;
import com.chaoxing.mobile.group.branch.GroupId;
import com.chaoxing.mobile.group.branch.GroupListAdapter;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.branch.GroupSearchActivity;
import com.chaoxing.mobile.main.C16888b;
import com.chaoxing.mobile.main.C16965c;
import com.chaoxing.mobile.main.C16966d;
import com.chaoxing.mobile.main.InterfaceC16967e;
import com.chaoxing.mobile.main.p235ui.MySubDataSearchActivity;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.manager.C17373o;
import com.chaoxing.mobile.note.p238ui.NoteListResultFragment;
import com.chaoxing.mobile.note.p238ui.NoteSearchActivity;
import com.chaoxing.mobile.note.p238ui.ShowNoteActivity;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.C21097f;
import com.chaoxing.mobile.resource.C21234p;
import com.chaoxing.mobile.resource.CourseFolderCreatorActivity;
import com.chaoxing.mobile.resource.CourseListEditorActivity;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.MyCourseSearchActivity;
import com.chaoxing.mobile.resource.ResCourseFragment;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.home.HomeSearchAdapter;
import com.chaoxing.mobile.webapp.C23366y;
import com.chaoxing.mobile.webapp.p260ui.WebViewerUtil;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.p267ui.ContactPersonSearchActivity;
import com.chaoxing.study.contacts.p267ui.ValidateFriendActivity;
import com.chaoxing.study.mine.C24702w;
import com.fanzhou.loader.DataParser;
import com.fanzhou.loader.Result;
import com.fanzhou.loader.support.DataLoader;
import com.fanzhou.p294to.TData;
import com.fanzhou.util.C26117w;
import com.fanzhou.widget.SwipeListView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSFragmentSession;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInspect;
import com.networkbench.agent.impl.instrumentation.NBSRunnableInstrumentation;
import dk.C32622t;
import ie.C33960f;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import ml.C37768e;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import p1063wv.C41243d;
import p740le.C37442g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NewHomeSearchFragment extends BaseFragment implements InterfaceC0165e, View.OnClickListener, DataLoader.OnCompleteListener {

    /* renamed from: C1 */
    public static final int f77862C1 = 30864;

    /* renamed from: D1 */
    public static final int f77863D1 = 30865;

    /* renamed from: E1 */
    public static final int f77864E1 = 30866;

    /* renamed from: F1 */
    public static final int f77865F1 = 30867;

    /* renamed from: G1 */
    public static final int f77866G1 = 31120;

    /* renamed from: H1 */
    public static final int f77867H1 = 31121;

    /* renamed from: I1 */
    public static final int f77868I1 = 32912;

    /* renamed from: J1 */
    public static final int f77869J1 = 32913;

    /* renamed from: K1 */
    public static final int f77870K1 = 32914;

    /* renamed from: L1 */
    public static final int f77871L1 = 32915;

    /* renamed from: M1 */
    public static final int f77872M1 = 32916;

    /* renamed from: N1 */
    public static final int f77873N1 = 5;

    /* renamed from: A1 */
    public boolean f77875A1;

    /* renamed from: B1 */
    public boolean f77877B1;

    /* renamed from: G */
    public C37768e f77883G;

    /* renamed from: H */
    public HomeSearchAdapter f77884H;

    /* renamed from: I */
    public C16965c f77885I;

    /* renamed from: J */
    public C16966d f77886J;

    /* renamed from: K */
    public C14104d0 f77887K;

    /* renamed from: L */
    public C16888b f77888L;

    /* renamed from: M */
    public C21222c f77889M;

    /* renamed from: N */
    public C17373o f77890N;

    /* renamed from: O */
    public LoaderManager f77891O;

    /* renamed from: e */
    public SwipeListView f77916e;

    /* renamed from: f */
    public TextView f77918f;

    /* renamed from: g */
    public View f77920g;

    /* renamed from: h */
    public Activity f77922h;

    /* renamed from: i */
    public HomeSearchFooter f77924i;

    /* renamed from: j */
    public View f77926j;

    /* renamed from: k */
    public View f77928k;

    /* renamed from: k1 */
    public Resource f77929k1;

    /* renamed from: l */
    public int f77930l;

    /* renamed from: u1 */
    public boolean f77949u1;

    /* renamed from: v1 */
    public boolean f77951v1;

    /* renamed from: w1 */
    public boolean f77953w1;

    /* renamed from: x1 */
    public boolean f77955x1;

    /* renamed from: y1 */
    public boolean f77957y1;

    /* renamed from: z1 */
    public boolean f77959z1;

    /* renamed from: m */
    public List<Resource> f77932m = new ArrayList();

    /* renamed from: n */
    public List<Resource> f77934n = new ArrayList();

    /* renamed from: o */
    public List<Resource> f77936o = new ArrayList();

    /* renamed from: p */
    public List<Resource> f77938p = new ArrayList();

    /* renamed from: q */
    public List<Resource> f77940q = new ArrayList();

    /* renamed from: r */
    public List<Resource> f77942r = new ArrayList();

    /* renamed from: s */
    public List<Group> f77944s = new ArrayList();

    /* renamed from: t */
    public List<Group> f77946t = new ArrayList();

    /* renamed from: u */
    public List<Group> f77948u = new ArrayList();

    /* renamed from: v */
    public List<Group> f77950v = new ArrayList();

    /* renamed from: w */
    public List<Group> f77952w = new ArrayList();

    /* renamed from: x */
    public List<NoteBook> f77954x = new ArrayList();

    /* renamed from: y */
    public List<NoteBook> f77956y = new ArrayList();

    /* renamed from: z */
    public List<Note> f77958z = new ArrayList();

    /* renamed from: A */
    public List<Note> f77874A = new ArrayList();

    /* renamed from: B */
    public List<ContactPersonInfo> f77876B = new ArrayList();

    /* renamed from: C */
    public List<ContactPersonInfo> f77878C = new ArrayList();

    /* renamed from: D */
    public String f77880D = "";

    /* renamed from: E */
    public Handler f77881E = new Handler();

    /* renamed from: F */
    public C21234p f77882F = new C21234p();

    /* renamed from: P */
    public Resource f77892P = null;

    /* renamed from: Q */
    public boolean f77894Q = false;

    /* renamed from: R */
    public boolean f77895R = false;

    /* renamed from: S */
    public boolean f77896S = false;

    /* renamed from: T */
    public C10885g f77897T = new C10885g(SeparatorId.BOOK_ROOM.ordinal(), "书房");

    /* renamed from: U */
    public C10885g f77898U = new C10885g(SeparatorId.MORE_RESOURCE.ordinal(), "查看更多资料");

    /* renamed from: V */
    public C10885g f77899V = new C10885g(SeparatorId.COURSE.ordinal(), "我的课程");

    /* renamed from: W */
    public C10885g f77901W = new C10885g(SeparatorId.NOTE.ordinal(), "笔记");

    /* renamed from: X */
    public C10885g f77903X = new C10885g(SeparatorId.MORE_NOTE.ordinal(), "查看更多笔记");

    /* renamed from: Y */
    public C10885g f77905Y = new C10885g(SeparatorId.GROUP.ordinal(), "我的小组");

    /* renamed from: Z */
    public C10885g f77907Z = new C10885g(SeparatorId.MORE_GROUP.ordinal(), "点击查看更多");

    /* renamed from: a0 */
    public C10885g f77909a0 = new C10885g(SeparatorId.CONTACT.ordinal(), "通讯录");

    /* renamed from: b0 */
    public C10885g f77911b0 = new C10885g(SeparatorId.MORE_CONTACT.ordinal(), "查看更多联系人");

    /* renamed from: c0 */
    public C10885g f77913c0 = new C10885g(SeparatorId.GROUP_MARKET.ordinal(), "小组广场");

    /* renamed from: C0 */
    public C10885g f77879C0 = new C10885g(SeparatorId.MORE_GROUP_MARKET.ordinal(), "点击查看更多");

    /* renamed from: P0 */
    public List<C10885g> f77893P0 = new ArrayList();

    /* renamed from: V0 */
    public List<C10885g> f77900V0 = new ArrayList();

    /* renamed from: W0 */
    public List<C10885g> f77902W0 = new ArrayList();

    /* renamed from: X0 */
    public List<C10885g> f77904X0 = new ArrayList();

    /* renamed from: Y0 */
    public List<C10885g> f77906Y0 = new ArrayList();

    /* renamed from: Z0 */
    public List<C10885g> f77908Z0 = new ArrayList();

    /* renamed from: a1 */
    public List<C10885g> f77910a1 = new ArrayList();

    /* renamed from: b1 */
    public List<C10885g> f77912b1 = new ArrayList();

    /* renamed from: c1 */
    public List<C10885g> f77914c1 = new ArrayList();

    /* renamed from: d1 */
    public List<C10885g> f77915d1 = new ArrayList();

    /* renamed from: e1 */
    public List<C10885g> f77917e1 = new ArrayList();

    /* renamed from: f1 */
    public List<C10885g> f77919f1 = new ArrayList();

    /* renamed from: g1 */
    public HomeSearchAdapter.InterfaceC21161b0 f77921g1 = new C21217x();

    /* renamed from: h1 */
    public HomeSearchAdapter.InterfaceC21183t f77923h1 = new C21218y();

    /* renamed from: i1 */
    public C21097f.d0 f77925i1 = new C21191a0();

    /* renamed from: j1 */
    public HomeSearchAdapter.InterfaceC21186w f77927j1 = new C21193b0();

    /* renamed from: l1 */
    public C21097f.c0 f77931l1 = new C21190a();

    /* renamed from: m1 */
    public HomeSearchAdapter.InterfaceC21189z f77933m1 = new C21192b();

    /* renamed from: n1 */
    public HomeSearchAdapter.InterfaceC21165d0 f77935n1 = new C21202i();

    /* renamed from: o1 */
    public AdapterView.OnItemClickListener f77937o1 = new C21203j();

    /* renamed from: p1 */
    public InterfaceC16967e f77939p1 = new C21206m();

    /* renamed from: q1 */
    public InterfaceC16967e f77941q1 = new C21207n();

    /* renamed from: r1 */
    public InterfaceC16967e f77943r1 = new C21208o();

    /* renamed from: s1 */
    public InterfaceC16967e f77945s1 = new C21209p();

    /* renamed from: t1 */
    public InterfaceC16967e f77947t1 = new C21210q();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum SeparatorId {
        BOOK_ROOM,
        MORE_RESOURCE,
        NOTE,
        MORE_NOTE,
        GROUP,
        MORE_GROUP,
        COURSE,
        MORE_COURSE,
        CONTACT,
        MORE_CONTACT,
        GROUP_MARKET,
        MORE_GROUP_MARKET
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$a */
    public class C21190a implements C21097f.c0 {
        public C21190a() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: a */
        public List<Resource> mo45385a() {
            ArrayList arrayList = new ArrayList();
            arrayList.add(NewHomeSearchFragment.this.f77929k1);
            return arrayList;
        }

        @Override // com.chaoxing.mobile.resource.C21097f.c0
        /* renamed from: b */
        public Resource mo45386b() {
            if (NewHomeSearchFragment.this.f77885I.m65696j() != null) {
                NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
                newHomeSearchFragment.f77892P = newHomeSearchFragment.f77885I.m65696j();
            }
            return C21097f.m83251B(NewHomeSearchFragment.this.f77892P);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$a0 */
    public class C21191a0 implements C21097f.d0 {
        public C21191a0() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: a */
        public void mo45387a(Resource folder, List<Resource> movedList) {
            NewHomeSearchFragment.this.f77938p.clear();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: c */
        public void mo45389c() {
            NewHomeSearchFragment.this.f77938p.clear();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: d */
        public void mo45390d(Resource folder, Resource item) {
            Resource next;
            NewHomeSearchFragment.this.f77916e.m107220N();
            NewHomeSearchFragment.this.f77926j.setVisibility(8);
            WebViewerUtil.m93623c().m93628g();
            C21097f.m83251B(NewHomeSearchFragment.this.f77892P);
            Resource resourceM83263A = C21097f.m83252H().m83263A(item.getCataid(), item.getKey());
            if (resourceM83263A == null) {
                return;
            }
            Iterator<Resource> it = resourceM83263A.getParent().getSubResource().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (C26117w.m106852d(item.getCataid(), next.getCataid()) && C26117w.m106852d(item.getKey(), next.getKey())) {
                    it.remove();
                    break;
                }
            }
            if (next == null) {
                return;
            }
            next.setCfid(C21081a0.m83141a(folder).getCfid());
            Resource resourceM83263A2 = C21097f.m83252H().m83263A(folder.getCataid(), folder.getKey());
            if (resourceM83263A2 != null) {
                next.setParent(resourceM83263A2);
                Iterator it2 = NewHomeSearchFragment.this.f77942r.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Resource resource = (Resource) it2.next();
                    if (C26117w.m106852d(next.getCataid(), resource.getCataid()) && C26117w.m106852d(next.getKey(), resource.getKey())) {
                        resource.setParent(resourceM83263A2);
                        break;
                    }
                }
                NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
                List<Resource> subResource = resourceM83263A2.getSubResource();
                if (subResource.isEmpty()) {
                    resourceM83263A2.getSubResource().add(0, next);
                    return;
                }
                for (int i11 = 0; i11 < subResource.size(); i11++) {
                    if (!C26117w.m106852d(subResource.get(i11).getCataid(), "100000017")) {
                        resourceM83263A2.getSubResource().add(i11, next);
                        return;
                    }
                }
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: e */
        public void mo45391e(List<Resource> deleteList) {
            NewHomeSearchFragment.this.f77938p.clear();
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: b */
        public void mo45388b(Resource item) {
            WebViewerUtil.m93623c().m93628g();
            NewHomeSearchFragment.this.f77916e.m107220N();
            Iterator<Resource> it = ((Resource) NewHomeSearchFragment.this.f77942r.get(0)).getParent().getSubResource().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(item.getCataid(), next.getCataid()) && C26117w.m106852d(item.getKey(), next.getKey())) {
                    it.remove();
                    break;
                }
            }
            Iterator it2 = NewHomeSearchFragment.this.f77942r.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Resource resource = (Resource) it2.next();
                if (C26117w.m106852d(item.getCataid(), resource.getCataid()) && C26117w.m106852d(item.getKey(), resource.getKey())) {
                    it2.remove();
                    break;
                }
            }
            NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
            NewHomeSearchFragment.this.m83719Xa();
            NewHomeSearchFragment.this.f77926j.setVisibility(8);
        }

        @Override // com.chaoxing.mobile.resource.C21097f.d0
        /* renamed from: f */
        public void mo45392f(Resource folder, List<Resource> movedList) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$b */
    public class C21192b implements HomeSearchAdapter.InterfaceC21189z {
        public C21192b() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: C1 */
        public void mo83654C1(Group item) {
            C14125v.m54298m(NewHomeSearchFragment.this.getActivity(), item);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: D0 */
        public void mo83655D0(Group item) {
            NewHomeSearchFragment.this.f77916e.m107220N();
            Intent intent = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) GroupFolderEditorActivity.class);
            Bundle bundle = new Bundle();
            bundle.putString("option", "edit");
            bundle.putParcelable("folder", item);
            intent.putExtra("args", bundle);
            NewHomeSearchFragment.this.getActivity().startActivityForResult(intent, NewHomeSearchFragment.f77866G1);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: J0 */
        public void mo83656J0(Group group) {
            NewHomeSearchFragment.this.f77916e.m107220N();
            NewHomeSearchFragment.this.m83696La(group);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: T1 */
        public void mo83657T1(Group folder) {
            NewHomeSearchFragment.this.m83733fb(folder);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: W1 */
        public void mo83658W1(Group group) {
            NewHomeSearchFragment.this.m83739ib(group);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: a */
        public void mo83659a(Group group) {
            NewHomeSearchFragment.this.m83775za(group);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: b */
        public void mo83660b(Group group) {
            NewHomeSearchFragment.this.m83742jb(group);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21189z
        /* renamed from: u1 */
        public void mo83661u1(Group group) {
            NewHomeSearchFragment.this.m83737hb(group);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$b0 */
    public class C21193b0 implements HomeSearchAdapter.InterfaceC21186w {

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$b0$a */
        public class a implements DialogInterface.OnClickListener {
            public a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                NewHomeSearchFragment.this.f77916e.m107220N();
                dialog.dismiss();
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$b0$b */
        public class b implements DialogInterface.OnClickListener {

            /* renamed from: a */
            public final /* synthetic */ boolean f77965a;

            /* renamed from: b */
            public final /* synthetic */ Resource f77966b;

            public b(final boolean val$finalDeletable, final Resource val$resource) {
                this.f77965a = val$finalDeletable;
                this.f77966b = val$resource;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialog, int which) {
                NewHomeSearchFragment.this.f77916e.m107220N();
                dialog.dismiss();
                if (this.f77965a) {
                    NewHomeSearchFragment.this.m83700Na(this.f77966b);
                }
            }
        }

        public C21193b0() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21186w
        /* renamed from: b0 */
        public void mo83648b0(Resource folder) {
            NewHomeSearchFragment.this.m83706Qa(folder);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21186w
        /* renamed from: k */
        public void mo83649k(Resource resource) {
            NewHomeSearchFragment.this.m83694Ka(resource);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21186w
        /* renamed from: m */
        public void mo83651m(final Resource resource) {
            String string;
            if (!NewHomeSearchFragment.this.m83675Aa(resource)) {
                NewHomeSearchFragment.this.f77916e.m107220N();
                return;
            }
            boolean z11 = true;
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                string = NewHomeSearchFragment.this.getString(C8207R.string.comment_delete_folder_message);
            } else {
                Object contents = resource.getContents();
                if (contents instanceof Course) {
                    string = "结课后学生将无法学习课程，确认结课？";
                } else if (!(contents instanceof Clazz)) {
                    string = "真的要删除课程吗(>﹏<)";
                } else if (((Clazz) contents).isretire == 0) {
                    string = "教师不允许退课";
                    z11 = false;
                } else {
                    string = "确认要退课吗？";
                }
            }
            CustomerDialog customerDialog = new CustomerDialog(NewHomeSearchFragment.this.getActivity());
            customerDialog.m24879v("提示");
            customerDialog.m24858C(string);
            customerDialog.m24864I(NewHomeSearchFragment.this.getString(C8207R.string.comment_cancle), new a());
            customerDialog.m24869N(NewHomeSearchFragment.this.getString(C8207R.string.comment_ok), new b(z11, resource));
            customerDialog.show();
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21186w
        /* renamed from: l */
        public void mo83650l(Resource resource) {
            if (C26117w.m106852d(resource.getCataid(), "100000017")) {
                NewHomeSearchFragment.this.m83702Oa(resource);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$c */
    public class DialogInterfaceOnClickListenerC21194c implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21194c() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            NewHomeSearchFragment.this.f77916e.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$c0 */
    public class C21195c0 implements C21097f.j0 {
        public C21195c0() {
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: a */
        public void mo45382a(Resource item, Result result) throws InterruptedException {
            if (NewHomeSearchFragment.this.isAdded()) {
                NewHomeSearchFragment.this.f77928k.setVisibility(8);
                if (result.getStatus() != 1) {
                    C6518a.m23606k(NewHomeSearchFragment.this.getActivity(), result.getMessage()).m23623s();
                    return;
                }
                C37768e.m155323q(NewHomeSearchFragment.this.getActivity()).m155327j(AccountManager.m97946E().m97969F().getUid(), item.getCataid(), item.getKey(), item.getPersonId());
                C21097f.m83252H().m83302y(item);
                if (NewHomeSearchFragment.this.f77940q.contains(item)) {
                    NewHomeSearchFragment.this.f77940q.remove(item);
                }
                NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
            }
        }

        @Override // com.chaoxing.mobile.resource.C21097f.j0
        /* renamed from: b */
        public void mo45383b(Resource item) {
            NewHomeSearchFragment.this.f77928k.setVisibility(0);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$d */
    public class DialogInterfaceOnClickListenerC21196d implements DialogInterface.OnClickListener {
        public DialogInterfaceOnClickListenerC21196d() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            dialog.dismiss();
            NewHomeSearchFragment.this.f77916e.m107220N();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$d0 */
    public class C21197d0 implements LoaderManager.LoaderCallbacks<Result> {

        /* renamed from: a */
        public Group f77971a;

        public C21197d0(Group group) {
            this.f77971a = group;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onLoadFinished(Loader<Result> loader, Result result) {
            NewHomeSearchFragment.this.f77926j.setVisibility(8);
            NewHomeSearchFragment.this.f77928k.setVisibility(8);
            NewHomeSearchFragment.this.getLoaderManager().destroyLoader(loader.getId());
            NewHomeSearchFragment.this.m83776Ha(loader.getId(), result, this.f77971a);
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public Loader<Result> onCreateLoader(int id2, Bundle args) {
            DataLoader dataLoader = new DataLoader(NewHomeSearchFragment.this.f77922h, args);
            dataLoader.setOnCompleteListener(NewHomeSearchFragment.this);
            return dataLoader;
        }

        @Override // androidx.loader.app.LoaderManager.LoaderCallbacks
        public void onLoaderReset(Loader<Result> loader) {
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$e */
    public class DialogInterfaceOnClickListenerC21198e implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77973a;

        public DialogInterfaceOnClickListenerC21198e(final Group val$folder) {
            this.f77973a = val$folder;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewHomeSearchFragment.this.f77916e.m107220N();
            NewHomeSearchFragment.this.m83677Ba(this.f77973a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$f */
    public class DialogInterfaceOnClickListenerC21199f implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ CustomerDialog f77975a;

        public DialogInterfaceOnClickListenerC21199f(final CustomerDialog val$cd) {
            this.f77975a = val$cd;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            this.f77975a.dismiss();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$g */
    public class DialogInterfaceOnClickListenerC21200g implements DialogInterface.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77977a;

        public DialogInterfaceOnClickListenerC21200g(final Group val$group) {
            this.f77977a = val$group;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialog, int which) {
            NewHomeSearchFragment.this.m83717Wa(this.f77977a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$h */
    public class C21201h implements GroupManager.InterfaceC13817p {
        public C21201h() {
        }

        @Override // com.chaoxing.mobile.group.branch.GroupManager.InterfaceC13817p
        /* renamed from: a */
        public boolean mo53089a(Group dull, Group edge) {
            if (dull == null) {
                return false;
            }
            dull.setName(edge.getName());
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$i */
    public class C21202i implements HomeSearchAdapter.InterfaceC21165d0 {
        public C21202i() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21165d0
        /* renamed from: a */
        public void mo83646a(C10885g listSeparation) {
            if (listSeparation.m41490a() == SeparatorId.MORE_RESOURCE.ordinal()) {
                Intent intent = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) MySubDataSearchActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("key", NewHomeSearchFragment.this.f77880D);
                bundle.putInt("showToolBar", 1);
                bundle.putInt("showSearchView", 1);
                intent.putExtra("args", bundle);
                NewHomeSearchFragment.this.getActivity().startActivity(intent);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_COURSE.ordinal()) {
                Intent intent2 = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) MyCourseSearchActivity.class);
                Bundle bundle2 = new Bundle();
                bundle2.putString("key", NewHomeSearchFragment.this.f77880D);
                bundle2.putInt("showToolBar", 1);
                bundle2.putInt("showSearchView", 1);
                intent2.putExtra("args", bundle2);
                NewHomeSearchFragment.this.getActivity().startActivity(intent2);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_GROUP.ordinal()) {
                Intent intent3 = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) GroupSearchActivity.class);
                Bundle bundle3 = new Bundle();
                bundle3.putString("keyword", NewHomeSearchFragment.this.f77880D);
                bundle3.putInt("showToolBar", 1);
                bundle3.putInt("showSearchView", 1);
                bundle3.putInt("showFooterTrigger", 1);
                intent3.putExtras(bundle3);
                NewHomeSearchFragment.this.getActivity().startActivity(intent3);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_NOTE.ordinal()) {
                Intent intent4 = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) NoteSearchActivity.class);
                Bundle bundle4 = new Bundle();
                bundle4.putString("key", NewHomeSearchFragment.this.f77880D);
                bundle4.putInt(C10883e.f36843a, C10883e.f36828L);
                bundle4.putInt("showToolBar", 1);
                bundle4.putInt("showSearchView", 1);
                intent4.putExtra("args", bundle4);
                intent4.putExtras(bundle4);
                NewHomeSearchFragment.this.getActivity().startActivity(intent4);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_CONTACT.ordinal()) {
                Intent intent5 = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) ContactPersonSearchActivity.class);
                Bundle bundle5 = new Bundle();
                bundle5.putString("key", NewHomeSearchFragment.this.f77880D);
                bundle5.putInt("showToolBar", 1);
                bundle5.putInt("showSearchView", 1);
                intent5.putExtra("args", bundle5);
                intent5.putExtras(bundle5);
                NewHomeSearchFragment.this.getActivity().startActivity(intent5);
                return;
            }
            if (listSeparation.m41490a() == SeparatorId.MORE_GROUP_MARKET.ordinal()) {
                Intent intent6 = new Intent(NewHomeSearchFragment.this.getActivity(), (Class<?>) GroupOnLineSearchActivity.class);
                Bundle bundle6 = new Bundle();
                bundle6.putString("keyword", NewHomeSearchFragment.this.f77880D);
                bundle6.putInt("showToolBar", 1);
                bundle6.putInt("showSearchView", 1);
                intent6.putExtras(bundle6);
                NewHomeSearchFragment.this.getActivity().startActivity(intent6);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$j */
    public class C21203j implements AdapterView.OnItemClickListener {
        public C21203j() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, View view, int position, long id2) {
            NBSActionInstrumentation.onItemClickEnter(view, position);
            if (C33960f.m137134j(1000L)) {
                NBSActionInstrumentation.onItemClickExit();
                return;
            }
            Object itemAtPosition = parent.getItemAtPosition(position);
            if (itemAtPosition instanceof Resource) {
                NewHomeSearchFragment.this.m83714Ua((Resource) itemAtPosition);
            } else if (itemAtPosition instanceof Group) {
                Group group = (Group) itemAtPosition;
                if (group.getStatus_join() == 1 || group.getIsCheck() != 1) {
                    NewHomeSearchFragment.this.m83708Ra(group);
                } else {
                    NewHomeSearchFragment.this.m83735gb(group);
                    NBSActionInstrumentation.onItemClickExit();
                    return;
                }
            } else if (itemAtPosition instanceof NoteBook) {
                NewHomeSearchFragment.this.m83712Ta((NoteBook) itemAtPosition);
            } else if (itemAtPosition instanceof Note) {
                NewHomeSearchFragment.this.m83710Sa((Note) itemAtPosition);
            } else if (itemAtPosition instanceof ContactPersonInfo) {
                NewHomeSearchFragment.this.m83704Pa((ContactPersonInfo) itemAtPosition);
            }
            NewHomeSearchFragment.this.m83773ya(2);
            NBSActionInstrumentation.onItemClickExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$k */
    public class ViewOnClickListenerC21204k implements View.OnClickListener {
        public ViewOnClickListenerC21204k() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewHomeSearchFragment.this.m83778Ya();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$l */
    public class RunnableC21205l implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ int val$type;

        public RunnableC21205l(final int val$type) {
            this.val$type = val$type;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            C2994b c2994bM4529l = C2994b.m4529l(NewHomeSearchFragment.this.f77922h.getApplicationContext());
            C0163c c0163cM4533j = c2994bM4529l.m4533j(this.val$type, NewHomeSearchFragment.this.f77880D);
            if (c0163cM4533j != null) {
                c0163cM4533j.m920f(c0163cM4533j.m915a() + 1);
                c0163cM4533j.m923i(System.currentTimeMillis());
                c2994bM4529l.m4538p(c0163cM4533j);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            C0163c c0163c = new C0163c();
            c0163c.m920f(1);
            c0163c.m923i(System.currentTimeMillis());
            c0163c.m921g(NewHomeSearchFragment.this.f77880D);
            c0163c.m924j(this.val$type);
            c2994bM4529l.m4536n(c0163c);
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$m */
    public class C21206m implements InterfaceC16967e<Resource> {
        public C21206m() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Resource> data) {
            NewHomeSearchFragment.this.f77932m.clear();
            NewHomeSearchFragment.this.f77932m.addAll(data);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$n */
    public class C21207n implements InterfaceC16967e<Resource> {
        public C21207n() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Resource> data) {
            NewHomeSearchFragment.this.f77938p.clear();
            NewHomeSearchFragment.this.f77938p.addAll(data);
            NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
            newHomeSearchFragment.m83724ab(newHomeSearchFragment.f77880D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$o */
    public class C21208o implements InterfaceC16967e<ContactPersonInfo> {
        public C21208o() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<ContactPersonInfo> data) {
            NewHomeSearchFragment.this.f77878C.clear();
            NewHomeSearchFragment.this.f77878C.addAll(data);
            NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
            newHomeSearchFragment.f77959z1 = true;
            newHomeSearchFragment.f77957y1 = false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$p */
    public class C21209p implements InterfaceC16967e<Group> {
        public C21209p() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Group> data) {
            NewHomeSearchFragment.this.f77944s.clear();
            NewHomeSearchFragment.this.f77944s.addAll(data);
            NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
            newHomeSearchFragment.m83726bb(newHomeSearchFragment.f77880D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$q */
    public class C21210q implements InterfaceC16967e<Group> {
        public C21210q() {
        }

        @Override // com.chaoxing.mobile.main.InterfaceC16967e
        /* renamed from: a */
        public void mo65716a(List<Group> data) {
            NewHomeSearchFragment.this.f77950v.clear();
            NewHomeSearchFragment.this.f77950v.addAll(data);
            NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
            newHomeSearchFragment.f77877B1 = true;
            newHomeSearchFragment.f77875A1 = false;
            newHomeSearchFragment.m83779cb(newHomeSearchFragment.f77880D);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$r */
    public class RunnableC21211r implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$r$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewHomeSearchFragment.this.f77942r.clear();
                NewHomeSearchFragment.this.f77940q.clear();
                NewHomeSearchFragment.this.f77940q.addAll(this.val$resultList);
                List list = this.val$resultList;
                if (list != null && list.size() < 5) {
                    NewHomeSearchFragment.this.f77942r.addAll(this.val$resultList);
                } else {
                    NewHomeSearchFragment.this.f77942r.addAll(this.val$resultList.subList(0, 5));
                }
                NewHomeSearchFragment.this.f77902W0.clear();
                NewHomeSearchFragment.this.f77904X0.clear();
                if (!NewHomeSearchFragment.this.f77942r.isEmpty()) {
                    NewHomeSearchFragment.this.f77902W0.add(NewHomeSearchFragment.this.f77899V);
                }
                NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
                NewHomeSearchFragment.this.f77896S = true;
                NewHomeSearchFragment.this.m83719Xa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21211r(final String val$key) {
            this.val$key = val$key;
        }

        /* JADX WARN: Removed duplicated region for block: B:26:0x0088  */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void run() {
            String folderName;
            String str;
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Resource resource : NewHomeSearchFragment.this.f77938p) {
                if (!C26117w.m106852d(this.val$key, NewHomeSearchFragment.this.f77880D)) {
                    NewHomeSearchFragment.this.f77951v1 = false;
                    NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
                    newHomeSearchFragment.m83724ab(newHomeSearchFragment.f77880D);
                    NBSRunnableInstrumentation.sufRunMethod(this);
                    return;
                }
                Object objM82675A = ResourceClassBridge.m82675A(resource);
                boolean z11 = objM82675A instanceof Course;
                if (z11) {
                    folderName = ((Course) objM82675A).name;
                } else if (objM82675A instanceof Clazz) {
                    folderName = ((Clazz) objM82675A).course.name;
                } else if (!(objM82675A instanceof FolderInfo)) {
                    folderName = "";
                } else {
                    folderName = ((FolderInfo) objM82675A).getFolderName();
                }
                if (!resource.getCataid().equals("100000002")) {
                    str = "";
                } else if (z11) {
                    str = ((Course) objM82675A).teacherfactor;
                } else if (objM82675A instanceof Clazz) {
                    str = ((Clazz) objM82675A).course.teacherfactor;
                }
                StringBuilder sb2 = new StringBuilder("");
                if (!C26117w.m106865q(folderName)) {
                    sb2.append(folderName);
                }
                if (!C26117w.m106865q(str)) {
                    sb2.append(" " + str);
                }
                if (sb2.toString().toUpperCase().contains(this.val$key.toUpperCase())) {
                    arrayList.add(resource);
                }
            }
            NewHomeSearchFragment.this.f77951v1 = false;
            if (!C26117w.m106852d(this.val$key, NewHomeSearchFragment.this.f77880D)) {
                NewHomeSearchFragment.this.f77951v1 = false;
                NewHomeSearchFragment newHomeSearchFragment2 = NewHomeSearchFragment.this;
                newHomeSearchFragment2.m83724ab(newHomeSearchFragment2.f77880D);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NewHomeSearchFragment.this.f77881E.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$s */
    public class RunnableC21212s implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$s$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultList;

            public a(final List val$resultList) {
                this.val$resultList = val$resultList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewHomeSearchFragment.this.f77926j.setVisibility(8);
                NewHomeSearchFragment.this.f77948u.clear();
                NewHomeSearchFragment.this.f77946t.clear();
                NewHomeSearchFragment.this.f77946t.addAll(this.val$resultList);
                List list = this.val$resultList;
                if (list != null && list.size() < 5) {
                    NewHomeSearchFragment.this.f77948u.addAll(this.val$resultList);
                } else {
                    NewHomeSearchFragment.this.f77948u.addAll(this.val$resultList.subList(0, 5));
                }
                NewHomeSearchFragment.this.f77910a1.clear();
                NewHomeSearchFragment.this.f77912b1.clear();
                if (!NewHomeSearchFragment.this.f77948u.isEmpty()) {
                    NewHomeSearchFragment.this.f77910a1.add(NewHomeSearchFragment.this.f77905Y);
                }
                NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
                NewHomeSearchFragment.this.f77895R = true;
                NewHomeSearchFragment.this.m83719Xa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21212s(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            ArrayList arrayList = new ArrayList();
            for (Group group : NewHomeSearchFragment.this.f77944s) {
                if (group.getName().toUpperCase().contains(this.val$key.toUpperCase())) {
                    if (!C26117w.m106852d(this.val$key, NewHomeSearchFragment.this.f77880D)) {
                        NewHomeSearchFragment.this.f77953w1 = false;
                        NewHomeSearchFragment newHomeSearchFragment = NewHomeSearchFragment.this;
                        newHomeSearchFragment.m83726bb(newHomeSearchFragment.f77880D);
                        NBSRunnableInstrumentation.sufRunMethod(this);
                        return;
                    }
                    arrayList.add(group);
                }
            }
            NewHomeSearchFragment.this.f77953w1 = false;
            if (!C26117w.m106852d(this.val$key, NewHomeSearchFragment.this.f77880D)) {
                NewHomeSearchFragment.this.f77953w1 = false;
                NewHomeSearchFragment newHomeSearchFragment2 = NewHomeSearchFragment.this;
                newHomeSearchFragment2.m83726bb(newHomeSearchFragment2.f77880D);
                NBSRunnableInstrumentation.sufRunMethod(this);
                return;
            }
            NewHomeSearchFragment.this.f77881E.post(new a(arrayList));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$t */
    public class RunnableC21213t implements Runnable {
        public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
        final /* synthetic */ String val$key;

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        @NBSInstrumented
        /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$t$a */
        public class a implements Runnable {
            public transient NBSRunnableInspect nbsHandler = new NBSRunnableInspect();
            final /* synthetic */ List val$resultNoteBookList;
            final /* synthetic */ List val$resultNoteList;

            public a(final List val$resultNoteBookList, final List val$resultNoteList) {
                this.val$resultNoteBookList = val$resultNoteBookList;
                this.val$resultNoteList = val$resultNoteList;
            }

            @Override // java.lang.Runnable
            public void run() {
                NBSRunnableInstrumentation.preRunMethod(this);
                NewHomeSearchFragment.this.f77954x.clear();
                NewHomeSearchFragment.this.f77958z.clear();
                NewHomeSearchFragment.this.f77908Z0.clear();
                NewHomeSearchFragment.this.f77906Y0.clear();
                NewHomeSearchFragment.this.f77956y.clear();
                NewHomeSearchFragment.this.f77874A.clear();
                NewHomeSearchFragment.this.f77956y.addAll(this.val$resultNoteBookList);
                NewHomeSearchFragment.this.f77874A.addAll(this.val$resultNoteList);
                if (NewHomeSearchFragment.this.f77874A.size() + NewHomeSearchFragment.this.f77956y.size() > 0) {
                    NewHomeSearchFragment.this.f77908Z0.add(NewHomeSearchFragment.this.f77901W);
                }
                if (NewHomeSearchFragment.this.f77874A.size() + NewHomeSearchFragment.this.f77956y.size() > 5) {
                    NewHomeSearchFragment.this.f77906Y0.add(NewHomeSearchFragment.this.f77903X);
                }
                if (NewHomeSearchFragment.this.f77956y.size() > 5) {
                    NewHomeSearchFragment.this.f77954x.addAll(NewHomeSearchFragment.this.f77956y.subList(0, 5));
                } else {
                    NewHomeSearchFragment.this.f77954x.addAll(NewHomeSearchFragment.this.f77956y);
                    if (!NewHomeSearchFragment.this.f77874A.isEmpty() && NewHomeSearchFragment.this.f77874A.size() > 5 - NewHomeSearchFragment.this.f77956y.size()) {
                        NewHomeSearchFragment.this.f77958z.addAll(NewHomeSearchFragment.this.f77874A.subList(0, 5 - NewHomeSearchFragment.this.f77956y.size()));
                    } else {
                        NewHomeSearchFragment.this.f77958z.addAll(NewHomeSearchFragment.this.f77874A);
                    }
                }
                NewHomeSearchFragment.this.f77955x1 = false;
                NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
                NewHomeSearchFragment.this.m83719Xa();
                NBSRunnableInstrumentation.sufRunMethod(this);
            }
        }

        public RunnableC21213t(final String val$key) {
            this.val$key = val$key;
        }

        @Override // java.lang.Runnable
        public void run() {
            NBSRunnableInstrumentation.preRunMethod(this);
            NewHomeSearchFragment.this.f77881E.post(new a(NewHomeSearchFragment.this.f77890N.m67588t(this.val$key), NewHomeSearchFragment.this.f77890N.m67585q(this.val$key)));
            NBSRunnableInstrumentation.sufRunMethod(this);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$u */
    public class ViewOnClickListenerC21214u implements View.OnClickListener {
        public ViewOnClickListenerC21214u() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) throws UnsupportedEncodingException {
            NBSActionInstrumentation.onClickEventEnter(v11);
            NewHomeSearchFragment.this.m83778Ya();
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$v */
    public class C21215v implements HomeSearchAdapter.InterfaceC21187x {
        public C21215v() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21187x
        /* renamed from: a */
        public Resource mo83652a(Resource src) {
            if (src == null) {
                return null;
            }
            return NewHomeSearchFragment.this.m83679Ca(src);
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21187x
        /* renamed from: b */
        public void mo83653b(Resource folder) {
            if (folder != null) {
                NewHomeSearchFragment.this.m83714Ua(folder);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$w */
    public class C21216w implements HomeSearchAdapter.InterfaceC21159a0 {
        public C21216w() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21159a0
        /* renamed from: c */
        public void mo83644c(ContactPersonInfo personInfo, boolean add) {
            ValidateFriendActivity.m100022q5(NewHomeSearchFragment.this.f77922h, 32912, personInfo.getUid(), !add);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$x */
    public class C21217x implements HomeSearchAdapter.InterfaceC21161b0 {
        public C21217x() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21161b0
        /* renamed from: a0 */
        public void mo83645a0(Group group) {
            NewHomeSearchFragment.this.m83771y(group);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$y */
    public class C21218y implements HomeSearchAdapter.InterfaceC21183t {
        public C21218y() {
        }

        @Override // com.chaoxing.mobile.resource.home.HomeSearchAdapter.InterfaceC21183t
        /* renamed from: a */
        public int mo83647a() {
            return NewHomeSearchFragment.this.f77930l;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.NewHomeSearchFragment$z */
    public class C21219z implements JoinGroupWithDialogHelper.InterfaceC13542d {
        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: d */
        public void mo52174d(Group group, String msg) {
            group.setCheck(0);
            NewHomeSearchFragment.this.f77884H.notifyDataSetChanged();
            if (C26117w.m106865q(msg)) {
                msg = "您的申请已发送成功";
            }
            C6518a.m23606k(NewHomeSearchFragment.this.f77922h, msg).m23623s();
        }

        public C21219z() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: e */
        public void mo52175e(String failedMessage) {
            if (C26117w.m106865q(failedMessage)) {
                failedMessage = "请求发送失败";
            }
            C6518a.m23606k(NewHomeSearchFragment.this.f77922h, failedMessage).m23623s();
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: a */
        public void mo52172a(TData<String> data) {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        /* renamed from: c */
        public void mo52173c() {
        }

        @Override // com.chaoxing.mobile.group.JoinGroupWithDialogHelper.InterfaceC13542d
        public void onRequestStart() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ca */
    public Resource m83679Ca(Resource src) {
        List<Resource> list;
        FolderInfo folderInfoM82692k;
        if (src != null && src.getCfid() > 0 && (list = this.f77932m) != null && !list.isEmpty()) {
            for (Resource resource : this.f77932m) {
                if (resource != null && C26117w.m106852d("100000017", resource.getCataid()) && (folderInfoM82692k = ResourceClassBridge.m82692k(resource)) != null && src.getCfid() == folderInfoM82692k.getCfid()) {
                    return resource;
                }
            }
        }
        return null;
    }

    @Override // am.InterfaceC0165e
    public boolean onBackPressed() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ka */
    public void m83694Ka(Resource resource) {
        this.f77929k1 = resource;
        C21097f.m83252H().m83282V(this.f77931l1);
        Intent intent = new Intent(getActivity(), (Class<?>) CourseListEditorActivity.class);
        intent.putExtra("operation", 1);
        intent.putExtra("moveMethod", 1);
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: La */
    public void m83696La(Group group) {
        GroupId groupId = new GroupId();
        groupId.setId(group.getId());
        groupId.setBbsId(group.getBbsid());
        groupId.setIsFolder(group.getIsFolder());
        groupId.setFolderId(group.getFolderId());
        ArrayList arrayList = new ArrayList();
        arrayList.add(groupId);
        C14122s.m54261c(getActivity(), arrayList, f77869J1);
    }

    /* renamed from: Ma */
    public static NewHomeSearchFragment m83698Ma(Bundle args) {
        NewHomeSearchFragment newHomeSearchFragment = new NewHomeSearchFragment();
        newHomeSearchFragment.setArguments(args);
        return newHomeSearchFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Oa */
    public void m83702Oa(Resource folder) {
        Intent intent = new Intent(getActivity(), (Class<?>) CourseFolderCreatorActivity.class);
        intent.putExtra("folderKey", folder.getKey());
        intent.putExtra("folderId", C21081a0.m83141a(folder).getCfid());
        intent.putExtra("folderName", C21081a0.m83141a(folder).getFolderName());
        intent.putExtra("operation", 1);
        startActivityForResult(intent, f77867H1);
        this.f77916e.m107220N();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Xa */
    public void m83719Xa() {
        if (!this.f77936o.isEmpty() || !this.f77942r.isEmpty() || !this.f77958z.isEmpty() || !this.f77954x.isEmpty() || !this.f77876B.isEmpty() || !this.f77948u.isEmpty() || !this.f77952w.isEmpty()) {
            this.f77920g.setVisibility(8);
            this.f77924i.m83663b();
        } else {
            if (!this.f77895R) {
                this.f77920g.setVisibility(8);
                return;
            }
            this.f77920g.setVisibility(0);
            this.f77918f.setOnClickListener(new ViewOnClickListenerC21214u());
            this.f77924i.m83662a();
        }
    }

    /* renamed from: Za */
    private void m83722Za(final String kw2) {
        if (this.f77957y1) {
            return;
        }
        this.f77957y1 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        if (!this.f77959z1) {
            this.f77888L.m65411m(kw2);
            return;
        }
        this.f77876B.clear();
        this.f77914c1.clear();
        this.f77915d1.clear();
        List<ContactPersonInfo> list = this.f77878C;
        if (list == null || list.size() >= 5) {
            this.f77876B.addAll(this.f77878C.subList(0, 5));
        } else {
            this.f77876B.addAll(this.f77878C);
        }
        if (!this.f77876B.isEmpty()) {
            this.f77914c1.add(this.f77909a0);
        }
        if (this.f77878C.size() > 5) {
            this.f77915d1.add(this.f77911b0);
        }
        this.f77957y1 = false;
        this.f77959z1 = false;
        this.f77884H.notifyDataSetChanged();
        m83719Xa();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public void m83724ab(String kw2) {
        if (this.f77951v1) {
            return;
        }
        this.f77951v1 = true;
        if (C26117w.m106865q(kw2)) {
            this.f77951v1 = false;
        } else if (!this.f77938p.isEmpty()) {
            new Thread(new RunnableC21211r(kw2)).start();
        } else {
            this.f77951v1 = false;
            this.f77885I.m65695i();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bb */
    public void m83726bb(String kw2) {
        if (this.f77953w1) {
            return;
        }
        this.f77953w1 = true;
        if (C26117w.m106865q(kw2)) {
            this.f77953w1 = false;
        } else if (!this.f77944s.isEmpty()) {
            new Thread(new RunnableC21212s(kw2)).start();
        } else {
            this.f77953w1 = false;
            this.f77887K.m54190c();
        }
    }

    /* renamed from: db */
    private void m83729db(final String kw2) {
        if (this.f77955x1) {
            return;
        }
        this.f77955x1 = true;
        if (C26117w.m106865q(kw2)) {
            return;
        }
        new Thread(new RunnableC21213t(kw2)).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: fb */
    public void m83733fb(final Group folder) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(folder);
        boolean z11 = false;
        while (arrayDeque.size() != 0) {
            Iterator<Group> it = ((Group) arrayDeque.poll()).getList().iterator();
            while (true) {
                if (it.hasNext()) {
                    Group next = it.next();
                    if (next.getIsFolder() != 1) {
                        z11 = true;
                        break;
                    }
                    arrayDeque.add(next);
                }
            }
        }
        if (z11) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24858C(getResources().getString(C8207R.string.grouplist_root_move_text));
            customerDialog.m24864I(getResources().getString(C8207R.string.grouplist_root_move_text_finish), new DialogInterfaceOnClickListenerC21194c());
            customerDialog.show();
            return;
        }
        CustomerDialog customerDialog2 = new CustomerDialog(getActivity());
        customerDialog2.m24858C(getString(C8207R.string.comment_delete_folder_message));
        customerDialog2.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21196d());
        customerDialog2.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21198e(folder));
        customerDialog2.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: gb */
    public void m83735gb(Group group) {
        Bundle bundle = new Bundle();
        bundle.putParcelable("group", group);
        JoinGroupWithDialogHelper joinGroupWithDialogHelperM52169t9 = JoinGroupWithDialogHelper.m52169t9(bundle);
        joinGroupWithDialogHelperM52169t9.m52171v9(new C21219z());
        joinGroupWithDialogHelperM52169t9.show(getFragmentManager(), "tag");
    }

    private void initView(View view) {
        this.f77926j = view.findViewById(C8207R.id.loading);
        View viewFindViewById = view.findViewById(C8207R.id.loadingView);
        this.f77928k = viewFindViewById;
        viewFindViewById.setVisibility(8);
        View viewFindViewById2 = view.findViewById(C8207R.id.empty_view);
        this.f77920g = viewFindViewById2;
        viewFindViewById2.setVisibility(8);
        TextView textView = (TextView) this.f77920g.findViewById(C8207R.id.tv_empty_search_tip);
        this.f77918f = textView;
        textView.setVisibility(8);
        SwipeListView swipeListView = (SwipeListView) view.findViewById(C8207R.id.lv_mine);
        this.f77916e = swipeListView;
        swipeListView.m107073x(false);
        this.f77916e.m107217F(SwipeListView.f100641V0);
        HomeSearchFooter homeSearchFooter = new HomeSearchFooter(this.f77922h);
        this.f77924i = homeSearchFooter;
        homeSearchFooter.setOnClickListener(new ViewOnClickListenerC21204k());
        HomeSearchAdapter homeSearchAdapter = new HomeSearchAdapter(this.f77922h, this.f77934n, this.f77936o, this.f77893P0, this.f77900V0, this.f77902W0, this.f77940q, this.f77942r, this.f77904X0, this.f77910a1, this.f77946t, this.f77948u, this.f77912b1, this.f77908Z0, this.f77874A, this.f77958z, this.f77956y, this.f77954x, this.f77906Y0, this.f77914c1, this.f77878C, this.f77876B, this.f77915d1, this.f77917e1, this.f77952w, this.f77919f1);
        this.f77884H = homeSearchAdapter;
        homeSearchAdapter.m83632o(new C21215v());
        this.f77916e.setAdapter((BaseAdapter) this.f77884H);
        this.f77916e.setOnItemClickListener(this.f77937o1);
        this.f77884H.m83609A(this.f77935n1);
        this.f77884H.m83641x(new C21216w());
        this.f77884H.m83637t(this.f77933m1);
        this.f77884H.m83631n(this.f77927j1);
        this.f77884H.m83642y(this.f77921g1);
        this.f77884H.m83625h(this.f77923h1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ya */
    public void m83773ya(final int type) {
        if (C26117w.m106867s(this.f77880D)) {
            return;
        }
        new Thread(new RunnableC21205l(type)).start();
    }

    /* renamed from: Ha */
    public final void m83776Ha(int id2, Result result, Group group) {
        if (id2 == 30864) {
            m83685Fa(result, group);
            return;
        }
        if (id2 == 30866) {
            m83683Ea(result, group);
            return;
        }
        if (id2 == 30867) {
            m83690Ia(result, group);
            return;
        }
        switch (id2) {
            case f77870K1 /* 32914 */:
                m83687Ga(result, group);
                break;
            case f77871L1 /* 32915 */:
                m83692Ja(result, group);
                break;
            case f77872M1 /* 32916 */:
                m83681Da(result, group);
                break;
        }
    }

    /* renamed from: Ya */
    public final void m83778Ya() throws UnsupportedEncodingException {
        try {
            C23366y.m93668b(this.f77922h, C21883s.m86928X(URLEncoder.encode(this.f77880D, "UTF-8")));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: cb */
    public final void m83779cb(String kw2) {
        if (this.f77875A1) {
            return;
        }
        this.f77875A1 = true;
        if (C26117w.m106865q(kw2)) {
            this.f77875A1 = false;
            return;
        }
        if (!this.f77877B1) {
            this.f77926j.setVisibility(0);
            this.f77889M.m83790i(kw2);
            return;
        }
        this.f77926j.setVisibility(8);
        this.f77952w.clear();
        this.f77917e1.clear();
        this.f77919f1.clear();
        List<Group> list = this.f77950v;
        if (list == null || list.size() >= 5) {
            this.f77952w.addAll(this.f77950v.subList(0, 5));
        } else {
            this.f77952w.addAll(this.f77950v);
        }
        if (!this.f77952w.isEmpty()) {
            this.f77917e1.add(this.f77913c0);
        }
        if (this.f77950v.size() > 5) {
            this.f77919f1.add(this.f77879C0);
        }
        this.f77875A1 = false;
        this.f77877B1 = false;
        this.f77930l = this.f77889M.m83789h();
        this.f77884H.notifyDataSetChanged();
        this.f77894Q = true;
        m83719Xa();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        this.f77885I.m65699m();
        this.f77886J.m65710k();
        EventBus.getDefault().unregister(this);
        C21097f.m83252H().m83279S(this.f77925i1);
        super.onDestroy();
    }

    @Subscribe
    public void toNoteBook(C32622t event) {
        if (this.f77922h == event.m132611a() && event.m132612b() == null) {
            C37442g.m153804b(getContext(), new Intent(this.f77922h, (Class<?>) NoteListResultFragment.class));
            EventBus.getDefault().cancelEventDelivery(event);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aa */
    public boolean m83675Aa(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017") && resource.getSubResource() != null && !resource.getSubResource().isEmpty()) {
            CustomerDialog customerDialog = new CustomerDialog(getActivity());
            customerDialog.m24879v("提示");
            customerDialog.m24858C("文件夹中存在课程不允许删除");
            customerDialog.m24867L(C8207R.string.f26861ok, null);
            customerDialog.show();
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ba */
    public void m83677Ba(final Group folder) {
        getLoaderManager().destroyLoader(f77864E1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87032e1(folder.getId()));
        getLoaderManager().initLoader(f77864E1, bundle, new C21197d0(folder));
        this.f77928k.setVisibility(0);
    }

    /* renamed from: Da */
    private void m83681Da(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f77916e.m107220N();
            GroupManager.m53092I(this.f77922h).m53128Y(this.f77922h, GroupManager.LoadMode.REFRESH);
            group.setTop(0);
            this.f77884H.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f77922h, result.getMessage()).m23623s();
    }

    /* renamed from: Ea */
    private void m83683Ea(Result result, Group folder) {
        if (result.getStatus() == 1) {
            this.f77916e.m107220N();
            GroupManager.m53092I(getActivity()).m53155t(getActivity(), folder);
            this.f77948u.remove(folder);
            this.f77946t.remove(folder);
            this.f77884H.notifyDataSetChanged();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: Fa */
    private void m83685Fa(Result result, Group group) {
        if (result.getStatus() == 1) {
            GroupManager.m53092I(this.f77922h).m53128Y(this.f77922h, GroupManager.LoadMode.REFRESH);
            Iterator<Group> it = this.f77952w.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (C26117w.m106852d(it.next().getId(), group.getId())) {
                    group.setIsFolder(HomeSearchAdapter.f77723K);
                    group.setStatus_join(1);
                    if (group.getGroupAuth() == null) {
                        group.setGroupAuth(new GroupAuth());
                    }
                    group.getGroupAuth().setQuit(1);
                }
            }
            this.f77884H.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f77922h, result.getMessage()).m23623s();
    }

    /* renamed from: Ga */
    private void m83687Ga(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f77916e.m107220N();
            GroupManager.m53092I(this.f77922h).m53128Y(this.f77922h, GroupManager.LoadMode.REFRESH);
            group.setIsFolder(GroupListAdapter.f47012z);
            group.setStatus_join(0);
            group.setTop(0);
            if (group.getGroupAuth().getDismiss() == 1) {
                Iterator<Group> it = this.f77946t.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Group next = it.next();
                    if (C26117w.m106852d(next.getId(), group.getId())) {
                        this.f77946t.remove(next);
                        break;
                    }
                }
            }
            Iterator<Group> it2 = this.f77948u.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Group next2 = it2.next();
                if (C26117w.m106852d(next2.getId(), group.getId())) {
                    this.f77948u.remove(next2);
                    break;
                }
            }
            this.f77884H.notifyDataSetChanged();
            return;
        }
        C6518a.m23606k(this.f77922h, result.getMessage()).m23623s();
    }

    /* renamed from: Ia */
    private void m83690Ia(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f77916e.m107220N();
            GroupManager.m53092I(getActivity()).m53128Y(getActivity(), GroupManager.LoadMode.REFRESH);
            this.f77884H.notifyDataSetChanged();
        }
        C6518a.m23606k(getActivity(), result.getMessage()).m23623s();
    }

    /* renamed from: Ja */
    private void m83692Ja(Result result, Group group) {
        if (result.getStatus() == 1) {
            this.f77916e.m107220N();
            GroupManager.m53092I(this.f77922h).m53128Y(this.f77922h, GroupManager.LoadMode.REFRESH);
            group.setTop(1);
            this.f77884H.notifyDataSetChanged();
        }
        C6518a.m23606k(this.f77922h, result.getMessage()).m23623s();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Na */
    public void m83700Na(Resource item) {
        C21097f.m83252H().m83301x(getActivity(), this, item, new C21195c0());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Pa */
    public void m83704Pa(ContactPersonInfo personInfo) {
        startActivity(C24702w.m101054a(getContext(), personInfo.getUid()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Qa */
    public void m83706Qa(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("resource", resource);
            bundle.putInt("mode", 26928);
            Intent intent = new Intent(this.f77922h, (Class<?>) ResCourseFragment.class);
            intent.putExtras(bundle);
            C37442g.m153804b(getContext(), intent);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ra */
    public void m83708Ra(Group group) {
        if (group.getIsFolder() == 1) {
            C14125v.m54298m(getActivity(), group);
        } else {
            C14125v.m54295j(getActivity(), group);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Sa */
    public void m83710Sa(Note note) {
        if (note.getEditStatus() != 0) {
            UUID.randomUUID().toString();
            C17373o.m67576n(this.f77922h).m67579j(note.getCid(), null);
        }
        Intent intent = new Intent(this.f77922h, (Class<?>) ShowNoteActivity.class);
        intent.putExtra("noteId", note.getCid());
        intent.putExtra(NewCommonHtmlEditorFragment.f25548R1, note.isCooperateNote());
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ta */
    public void m83712Ta(NoteBook noteBook) {
        Bundle bundle;
        Bundle arguments = getArguments();
        if (arguments == null) {
            bundle = new Bundle();
        } else {
            bundle = new Bundle(arguments);
        }
        bundle.putParcelable("noteBook", noteBook);
        bundle.remove("kw");
        Intent intent = new Intent(getActivity(), NoteListResultFragment.m70737Sa(bundle).getClass());
        intent.putExtras(bundle);
        C37442g.m153804b(getContext(), intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ua */
    public void m83714Ua(Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("resource", resource);
            bundle.putInt("mode", 26928);
            Intent intent = new Intent(this.f77922h, (Class<?>) ResCourseFragment.class);
            intent.putExtras(bundle);
            C37442g.m153804b(getContext(), intent);
            return;
        }
        this.f77882F.m83857i(getContext(), this, resource);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Wa */
    public void m83717Wa(Group group) {
        String strM86953Ya;
        getLoaderManager().destroyLoader(f77870K1);
        Bundle bundle = new Bundle();
        if (group.getGroupAuth().getDismiss() == 1) {
            strM86953Ya = C21883s.m86967Za(AccountManager.m97946E().m97969F().getPuid(), group.getId());
        } else {
            strM86953Ya = C21883s.m86953Ya(AccountManager.m97946E().m97969F().getUid(), group.getId(), group.getBbsid());
        }
        bundle.putString("apiUrl", strM86953Ya);
        getLoaderManager().initLoader(f77870K1, bundle, new C21197d0(group));
        this.f77928k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: hb */
    public void m83737hb(final Group group) {
        group.getGroupAuth().getDismiss();
        CustomerDialog customerDialog = new CustomerDialog(this.f77922h);
        customerDialog.m24883z(C8207R.string.topiclist_quite);
        customerDialog.m24864I(getString(C8207R.string.comment_cancle), new DialogInterfaceOnClickListenerC21199f(customerDialog));
        customerDialog.m24869N(getString(C8207R.string.comment_ok), new DialogInterfaceOnClickListenerC21200g(group));
        customerDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ib */
    public void m83739ib(Group group) {
        int i11;
        if (group.getTop() == 0) {
            i11 = 1;
        } else {
            i11 = 0;
        }
        getLoaderManager().destroyLoader(f77865F1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87298vc(AccountManager.m97946E().m97969F().getUid(), group.getId(), i11));
        getLoaderManager().initLoader(f77865F1, bundle, new C21197d0(group));
        this.f77928k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: jb */
    public void m83742jb(Group group) {
        getLoaderManager().destroyLoader(f77871L1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m87283uc(group.getId(), group.getBbsid()));
        getLoaderManager().initLoader(f77871L1, bundle, new C21197d0(group));
        this.f77926j.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: y */
    public void m83771y(Group group) {
        String bbsid;
        if (group.getIsCheck() == 1) {
            m83735gb(group);
            return;
        }
        getLoaderManager().destroyLoader(f77862C1);
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(group.getBbsid())) {
            bbsid = group.getBbsid();
        } else {
            bbsid = "";
        }
        bundle.putString("apiUrl", C21883s.m86896U9(AccountManager.m97946E().m97969F().getPuid(), group.getId(), bbsid));
        getLoaderManager().initLoader(f77862C1, bundle, new C21197d0(group));
        this.f77928k.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: za */
    public void m83775za(Group group) {
        getLoaderManager().destroyLoader(f77872M1);
        Bundle bundle = new Bundle();
        bundle.putString("apiUrl", C21883s.m86900V(group.getId(), group.getBbsid()));
        getLoaderManager().initLoader(f77872M1, bundle, new C21197d0(group));
        this.f77928k.setVisibility(0);
    }

    @Override // am.InterfaceC0165e
    /* renamed from: N8 */
    public void mo925N8(String keyword) {
        if (!C26117w.m106865q(keyword)) {
            List<Group> list = this.f77952w;
            if (list != null) {
                list.clear();
            }
            List<Group> list2 = this.f77948u;
            if (list2 != null) {
                list2.clear();
            }
            List<Resource> list3 = this.f77942r;
            if (list3 != null) {
                list3.clear();
            }
            this.f77884H.notifyDataSetChanged();
            this.f77880D = keyword.trim();
            if (!isAdded()) {
                return;
            }
            this.f77896S = false;
            this.f77895R = false;
            this.f77894Q = false;
            HomeSearchAdapter homeSearchAdapter = this.f77884H;
            if (homeSearchAdapter != null) {
                homeSearchAdapter.m83639v(keyword);
            }
            m83731eb(keyword);
            m83726bb(keyword);
        }
    }

    /* renamed from: Va */
    public final void m83777Va(Context context, int id2, Result result) {
        DataParser.parseResultStatus(context, result);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) throws InterruptedException {
        if (requestCode == 32912) {
            if (resultCode == -1) {
                this.f77884H.notifyDataSetChanged();
            }
        } else if (requestCode == 32913) {
            if (resultCode == -1) {
                Bundle bundleExtra = data.getBundleExtra("result");
                ArrayList parcelableArrayList = bundleExtra.getParcelableArrayList("newFolderList");
                if (bundleExtra.getBoolean("moved") || !parcelableArrayList.isEmpty()) {
                    GroupManager.m53092I(this.f77922h).m53128Y(this.f77922h, GroupManager.LoadMode.REFRESH);
                }
            }
        } else if (requestCode == 31120) {
            if (resultCode == -1 && data != null) {
                Bundle bundleExtra2 = data.getBundleExtra("result");
                bundleExtra2.getString("option");
                GroupManager.m53092I(getActivity()).m53153r0(getActivity(), (Group) bundleExtra2.getParcelable("folder"), new C21201h());
            }
            this.f77884H.notifyDataSetChanged();
        } else if (requestCode == 31121 && resultCode == -1 && data != null) {
            WebViewerUtil.m93623c().m93628g();
            String stringExtra = data.getStringExtra("folderKey");
            String stringExtra2 = data.getStringExtra("folderName");
            Iterator<Resource> it = this.f77938p.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Resource next = it.next();
                if (C26117w.m106852d(next.getCataid(), "100000017") && C26117w.m106852d(next.getKey(), stringExtra)) {
                    FolderInfo folderInfo = (FolderInfo) next.getContents();
                    folderInfo.setFolderName(stringExtra2);
                    next.setContent(C41243d.m166798a().m107913D(folderInfo));
                    this.f77883G.m155339w(next);
                    break;
                }
            }
            this.f77884H.notifyDataSetChanged();
        }
        super.onActivityResult(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Activity activity) {
        super.onAttach(activity);
        this.f77922h = activity;
        this.f77891O = getLoaderManager();
        this.f77885I = new C16965c(getActivity(), this, this.f77941q1);
        this.f77886J = new C16966d(this.f77939p1, getActivity());
        this.f77887K = new C14104d0(this.f77945s1, getActivity());
        this.f77888L = new C16888b(getActivity(), this.f77943r1, this.f77891O);
        this.f77890N = C17373o.m67576n(activity);
        this.f77889M = new C21222c(getActivity(), this.f77891O, this.f77947t1);
        EventBus.getDefault().register(this);
        C21097f.m83252H().m83288k(this.f77925i1);
        this.f77883G = C37768e.m155323q(getActivity());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v11) {
        NBSActionInstrumentation.onClickEventEnter(v11);
        if (v11.getId() == C8207R.id.btnLeft) {
            getActivity().onBackPressed();
        }
        NBSActionInstrumentation.onClickEventExit();
    }

    @Override // com.fanzhou.loader.support.DataLoader.OnCompleteListener
    public void onCompleteInBackground(Context context, int loaderId, Result result) {
        if (!C26117w.m106865q(result.getRawData())) {
            if (loaderId != 30864 && loaderId != 30866 && loaderId != 30867) {
                switch (loaderId) {
                }
            }
            m83777Va(context, loaderId, result);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        NBSFragmentSession.fragmentOnCreateViewBegin(this, container);
        View viewInflate = inflater.inflate(C8207R.layout.fragment_home_search, container, false);
        initView(viewInflate);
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

    /* renamed from: eb */
    private void m83731eb(String kw2) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: V0 */
    public void mo926V0(InterfaceC0162b listener) {
    }

    @Override // am.InterfaceC0165e
    /* renamed from: t0 */
    public void mo927t0() {
    }
}
