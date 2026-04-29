package com.chaoxing.mobile.resource.home;

import android.content.Context;
import android.graphics.Color;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.common.C10885g;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.group.GroupAuth;
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.main.p235ui.MineSearchFragment;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.chaoxing.mobile.note.widget.NoteItem;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.home.NewHomeSearchFragment;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class HomeSearchAdapter extends BaseAdapter {

    /* renamed from: K */
    public static final int f77723K = -65425;

    /* renamed from: A */
    public List<C10885g> f77724A;

    /* renamed from: B */
    public InterfaceC21165d0 f77725B;

    /* renamed from: C */
    public InterfaceC21189z f77726C;

    /* renamed from: D */
    public InterfaceC21186w f77727D;

    /* renamed from: E */
    public InterfaceC21187x f77728E;

    /* renamed from: F */
    public InterfaceC21159a0 f77729F;

    /* renamed from: G */
    public C24207u f77730G;

    /* renamed from: H */
    public InterfaceC21161b0 f77731H;

    /* renamed from: I */
    public InterfaceC21183t f77732I;

    /* renamed from: J */
    public String f77733J;

    /* renamed from: a */
    public Context f77734a;

    /* renamed from: b */
    public LayoutInflater f77735b;

    /* renamed from: c */
    public List<Resource> f77736c;

    /* renamed from: d */
    public List<Resource> f77737d;

    /* renamed from: e */
    public List<Group> f77738e;

    /* renamed from: f */
    public List<Note> f77739f;

    /* renamed from: g */
    public List<NoteBook> f77740g;

    /* renamed from: h */
    public List<ContactPersonInfo> f77741h;

    /* renamed from: i */
    public List<Resource> f77742i;

    /* renamed from: j */
    public List<Resource> f77743j;

    /* renamed from: k */
    public List<Group> f77744k;

    /* renamed from: l */
    public List<Note> f77745l;

    /* renamed from: m */
    public List<NoteBook> f77746m;

    /* renamed from: n */
    public List<ContactPersonInfo> f77747n;

    /* renamed from: o */
    public List<Group> f77748o;

    /* renamed from: p */
    public List<C10885g> f77749p;

    /* renamed from: q */
    public List<C10885g> f77750q;

    /* renamed from: r */
    public List<C10885g> f77751r;

    /* renamed from: s */
    public List<C10885g> f77752s;

    /* renamed from: t */
    public List<C10885g> f77753t;

    /* renamed from: u */
    public List<C10885g> f77754u;

    /* renamed from: v */
    public List<C10885g> f77755v;

    /* renamed from: w */
    public List<C10885g> f77756w;

    /* renamed from: x */
    public List<C10885g> f77757x;

    /* renamed from: y */
    public List<C10885g> f77758y;

    /* renamed from: z */
    public List<C10885g> f77759z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        COMMON_SEPARATOR,
        MORE_SEPARATOR,
        RESOURCE,
        NOTE,
        NOTEBOOK,
        GROUP,
        CONTACT,
        GROUP_MARKET,
        GROUP_FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$a */
    public class ViewOnClickListenerC21158a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77760a;

        public ViewOnClickListenerC21158a(final Group val$parent) {
            this.f77760a = val$parent;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83654C1(this.f77760a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$a0 */
    public interface InterfaceC21159a0 {
        /* renamed from: c */
        void mo83644c(ContactPersonInfo personInfo, boolean isFriend);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$b */
    public class ViewOnClickListenerC21160b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77762a;

        public ViewOnClickListenerC21160b(final Group val$item) {
            this.f77762a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83660b(this.f77762a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$b0 */
    public interface InterfaceC21161b0 {
        /* renamed from: a0 */
        void mo83645a0(Group group);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$c */
    public class ViewOnClickListenerC21162c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77764a;

        public ViewOnClickListenerC21162c(final Group val$item) {
            this.f77764a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83659a(this.f77764a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$d */
    public class ViewOnClickListenerC21164d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77771a;

        public ViewOnClickListenerC21164d(final Group val$item) {
            this.f77771a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83656J0(this.f77771a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$d0 */
    public interface InterfaceC21165d0 {
        /* renamed from: a */
        void mo83646a(C10885g listSeparation);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$e */
    public class ViewOnClickListenerC21166e implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77773a;

        public ViewOnClickListenerC21166e(final Group val$item) {
            this.f77773a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83661u1(this.f77773a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$f */
    public class ViewOnClickListenerC21168f implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77792a;

        public ViewOnClickListenerC21168f(final Resource val$folder) {
            this.f77792a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83648b0(this.f77792a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$g */
    public class ViewOnClickListenerC21170g implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77806a;

        public ViewOnClickListenerC21170g(final Resource val$folder) {
            this.f77806a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83648b0(this.f77806a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$h */
    public class ViewOnClickListenerC21171h implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77808a;

        public ViewOnClickListenerC21171h(final Resource val$folder) {
            this.f77808a = val$folder;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83648b0(this.f77808a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$i */
    public class ViewOnClickListenerC21172i implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C10885g f77810a;

        public ViewOnClickListenerC21172i(final C10885g val$item) {
            this.f77810a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77725B.mo83646a(this.f77810a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$j */
    public class ViewOnClickListenerC21173j implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77812a;

        public ViewOnClickListenerC21173j(final Group val$item) {
            this.f77812a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            HomeSearchAdapter.this.f77731H.mo83645a0(this.f77812a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$k */
    public class ViewOnClickListenerC21174k implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77814a;

        public ViewOnClickListenerC21174k(final Group val$item) {
            this.f77814a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            HomeSearchAdapter.this.f77726C.mo83655D0(this.f77814a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$l */
    public class ViewOnClickListenerC21175l implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77816a;

        public ViewOnClickListenerC21175l(final Group val$item) {
            this.f77816a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            HomeSearchAdapter.this.f77726C.mo83657T1(this.f77816a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$m */
    public class ViewOnClickListenerC21176m implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77818a;

        public ViewOnClickListenerC21176m(final Group val$item) {
            this.f77818a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83656J0(this.f77818a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$n */
    public class ViewOnClickListenerC21177n implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77820a;

        public ViewOnClickListenerC21177n(final Group val$item) {
            this.f77820a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83658W1(this.f77820a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$o */
    public class ViewOnClickListenerC21178o implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Group f77822a;

        public ViewOnClickListenerC21178o(final Group val$item) {
            this.f77822a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77726C.mo83658W1(this.f77822a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$p */
    public class ViewOnClickListenerC21179p implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77824a;

        public ViewOnClickListenerC21179p(final Resource val$resource) {
            this.f77824a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83651m(this.f77824a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$q */
    public class ViewOnClickListenerC21180q implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77826a;

        public ViewOnClickListenerC21180q(final Resource val$resource) {
            this.f77826a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83650l(this.f77826a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$r */
    public class ViewOnClickListenerC21181r implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77828a;

        public ViewOnClickListenerC21181r(final Resource val$resource) {
            this.f77828a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83651m(this.f77828a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$s */
    public class ViewOnClickListenerC21182s implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f77830a;

        public ViewOnClickListenerC21182s(final Resource val$resource) {
            this.f77830a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            HomeSearchAdapter.this.f77727D.mo83649k(this.f77830a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$t */
    public interface InterfaceC21183t {
        /* renamed from: a */
        int mo83647a();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$w */
    public interface InterfaceC21186w {
        /* renamed from: b0 */
        void mo83648b0(Resource folder);

        /* renamed from: k */
        void mo83649k(Resource resource);

        /* renamed from: l */
        void mo83650l(Resource resource);

        /* renamed from: m */
        void mo83651m(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$x */
    public interface InterfaceC21187x {
        /* renamed from: a */
        Resource mo83652a(Resource src);

        /* renamed from: b */
        void mo83653b(Resource folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$z */
    public interface InterfaceC21189z {
        /* renamed from: C1 */
        void mo83654C1(Group item);

        /* renamed from: D0 */
        void mo83655D0(Group item);

        /* renamed from: J0 */
        void mo83656J0(Group group);

        /* renamed from: T1 */
        void mo83657T1(Group item);

        /* renamed from: W1 */
        void mo83658W1(Group item);

        /* renamed from: a */
        void mo83659a(Group item);

        /* renamed from: b */
        void mo83660b(Group group);

        /* renamed from: u1 */
        void mo83661u1(Group group);
    }

    public HomeSearchAdapter(Context context, List<Resource> allResources, List<Resource> resourceList, List<C10885g> bookRoomSeparator, List<C10885g> moreResource, List<C10885g> courseSeparator, List<Resource> allCourses, List<Resource> courseList, List<C10885g> moreCourse, List<C10885g> groupSeparator, List<Group> allGroups, List<Group> groupList, List<C10885g> moreGroup, List<C10885g> noteSeparator, List<Note> allNotes, List<Note> noteList, List<NoteBook> allNoteBooks, List<NoteBook> noteBookList, List<C10885g> moreNote, List<C10885g> contactSeparator, List<ContactPersonInfo> allContacts, List<ContactPersonInfo> contactList, List<C10885g> moreContact, List<C10885g> groupMarketSeparator, List<Group> onlineGroup, List<C10885g> moreGroupMarketSeparator) {
        this.f77734a = context;
        this.f77735b = LayoutInflater.from(context);
        this.f77736c = resourceList;
        this.f77737d = courseList;
        this.f77738e = groupList;
        this.f77740g = noteBookList;
        this.f77739f = noteList;
        this.f77741h = contactList;
        this.f77748o = onlineGroup;
        this.f77742i = allResources;
        this.f77743j = allCourses;
        this.f77744k = allGroups;
        this.f77745l = allNotes;
        this.f77746m = allNoteBooks;
        this.f77747n = allContacts;
        this.f77749p = bookRoomSeparator;
        this.f77750q = moreResource;
        this.f77751r = courseSeparator;
        this.f77752s = moreCourse;
        this.f77753t = groupSeparator;
        this.f77754u = moreGroup;
        this.f77755v = noteSeparator;
        this.f77756w = moreNote;
        this.f77757x = contactSeparator;
        this.f77758y = moreContact;
        this.f77759z = groupMarketSeparator;
        this.f77724A = moreGroupMarketSeparator;
        this.f77730G = C24207u.m98746M(this.f77734a);
    }

    /* renamed from: C */
    public final void m83611C(C21169f0 holder) {
        holder.f77802i.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f77802i.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f77800g.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f77800g.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: f */
    public final void m83623f(GroupAvatar gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            gaIcon.m57357g(ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), defaultIcon);
        }
        gaIcon.mo38551e(0);
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f77749p.size() ? this.f77749p.get(position) : position < this.f77749p.size() + this.f77736c.size() ? this.f77736c.get(position - this.f77749p.size()) : position < (this.f77749p.size() + this.f77736c.size()) + this.f77750q.size() ? this.f77750q.get(position - (this.f77749p.size() + this.f77736c.size())) : position < ((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size() ? this.f77751r.get(position - ((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size())) : position < (((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size() ? this.f77743j.get(position - (((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size())) : position < ((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size() ? this.f77752s.get(position - ((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size())) : position < (((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size() ? this.f77753t.get(position - (((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size())) : position < ((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size() ? this.f77744k.get(position - ((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size())) : position < (((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size() ? this.f77754u.get(position - (((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size())) : position < ((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size() ? this.f77755v.get(position - ((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size())) : position < (((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size() ? this.f77740g.get(position - (((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size())) : position < ((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size() ? this.f77739f.get(position - ((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size())) : position < (((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size() ? this.f77756w.get(position - (((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size())) : position < ((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size() ? this.f77757x.get(position - ((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size())) : position < (((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size() ? this.f77741h.get(position - (((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size())) : position < ((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size() ? this.f77758y.get(position - ((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size())) : position < (((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size()) + this.f77759z.size() ? this.f77759z.get(position - (((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size())) : position < ((((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size()) + this.f77759z.size()) + this.f77748o.size() ? this.f77748o.get(position - ((((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size()) + this.f77759z.size())) : this.f77724A.get(position - (((((((((((((((((this.f77749p.size() + this.f77736c.size()) + this.f77750q.size()) + this.f77751r.size()) + this.f77743j.size()) + this.f77752s.size()) + this.f77753t.size()) + this.f77744k.size()) + this.f77754u.size()) + this.f77755v.size()) + this.f77740g.size()) + this.f77739f.size()) + this.f77756w.size()) + this.f77757x.size()) + this.f77741h.size()) + this.f77758y.size()) + this.f77759z.size()) + this.f77748o.size()));
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: p */
    public final void m83633p(C21188y holder) {
        holder.f77847l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f77847l.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f77839d.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f77839d.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: u */
    public final void m83638u(C21167e0 holder) {
        holder.f77788n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f77788n.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f77776b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f77776b.setLayoutParams(marginLayoutParams);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$c0 */
    public static class C21163c0 {

        /* renamed from: a */
        public RoundedImageView f77766a;

        /* renamed from: b */
        public TextView f77767b;

        /* renamed from: c */
        public TextView f77768c;

        /* renamed from: d */
        public TextView f77769d;

        /* renamed from: e */
        public View f77770e;

        public C21163c0(View convertView) {
            this.f77766a = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f77767b = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f77768c = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f77769d = (TextView) convertView.findViewById(C8207R.id.tv_join);
            this.f77770e = convertView.findViewById(C8207R.id.divider);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$e0 */
    public static class C21167e0 {

        /* renamed from: a */
        public View f77775a;

        /* renamed from: b */
        public LinearLayout f77776b;

        /* renamed from: c */
        public CheckBox f77777c;

        /* renamed from: d */
        public RelativeLayout f77778d;

        /* renamed from: e */
        public RoundedImageView f77779e;

        /* renamed from: f */
        public TextView f77780f;

        /* renamed from: g */
        public TextView f77781g;

        /* renamed from: h */
        public TextView f77782h;

        /* renamed from: i */
        public TextView f77783i;

        /* renamed from: j */
        public TextView f77784j;

        /* renamed from: k */
        public ImageView f77785k;

        /* renamed from: l */
        public View f77786l;

        /* renamed from: m */
        public TextView f77787m;

        /* renamed from: n */
        public LinearLayout f77788n;

        /* renamed from: o */
        public TextView f77789o;

        /* renamed from: p */
        public TextView f77790p;

        /* renamed from: q */
        public TextView f77791q;

        public C21167e0(View convertView) {
            this.f77775a = convertView;
            this.f77776b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f77777c = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f77778d = (RelativeLayout) convertView.findViewById(C8207R.id.rl_avatar);
            this.f77779e = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f77780f = (TextView) convertView.findViewById(C8207R.id.tv_message_tip);
            this.f77781g = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f77782h = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f77783i = (TextView) convertView.findViewById(C8207R.id.tv_topic_count);
            this.f77784j = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f77785k = (ImageView) convertView.findViewById(C8207R.id.iv_tag2);
            this.f77786l = convertView.findViewById(C8207R.id.divider);
            this.f77787m = (TextView) convertView.findViewById(C8207R.id.tv_self);
            this.f77788n = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f77789o = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f77790p = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f77791q = (TextView) convertView.findViewById(C8207R.id.tv_option3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$f0 */
    public static class C21169f0 {

        /* renamed from: a */
        public View f77794a;

        /* renamed from: b */
        public TextView f77795b;

        /* renamed from: c */
        public TextView f77796c;

        /* renamed from: d */
        public TextView f77797d;

        /* renamed from: e */
        public GroupAvatar f77798e;

        /* renamed from: f */
        public ImageView f77799f;

        /* renamed from: g */
        public LinearLayout f77800g;

        /* renamed from: h */
        public View f77801h;

        /* renamed from: i */
        public LinearLayout f77802i;

        /* renamed from: j */
        public TextView f77803j;

        /* renamed from: k */
        public TextView f77804k;

        /* renamed from: l */
        public TextView f77805l;

        public C21169f0(View convertView) {
            this.f77794a = convertView;
            this.f77800g = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f77795b = (TextView) convertView.findViewById(C8207R.id.tv_title);
            this.f77796c = (TextView) convertView.findViewById(C8207R.id.tv_author);
            this.f77797d = (TextView) convertView.findViewById(C8207R.id.tv_resource_position);
            this.f77798e = (GroupAvatar) convertView.findViewById(C8207R.id.ga_icon);
            this.f77799f = (ImageView) convertView.findViewById(C8207R.id.iv_folder);
            this.f77801h = convertView.findViewById(C8207R.id.divider);
            this.f77802i = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f77803j = (TextView) convertView.findViewById(C8207R.id.tv_option1);
            this.f77804k = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f77805l = (TextView) convertView.findViewById(C8207R.id.tv_option3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$u */
    public static class C21184u {

        /* renamed from: a */
        public TextView f77832a;

        public C21184u(View contentView) {
            this.f77832a = (TextView) contentView.findViewById(C8207R.id.tv_separator);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$v */
    public static class C21185v {

        /* renamed from: a */
        public TextView f77833a;

        /* renamed from: b */
        public View f77834b;

        /* renamed from: c */
        public TextView f77835c;

        public C21185v(View contentView) {
            this.f77833a = (TextView) contentView.findViewById(C8207R.id.tv_separator);
            this.f77834b = contentView.findViewById(C8207R.id.divide_view);
            this.f77835c = (TextView) contentView.findViewById(C8207R.id.tv_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.home.HomeSearchAdapter$y */
    public static class C21188y {

        /* renamed from: a */
        public TextView f77836a;

        /* renamed from: b */
        public TextView f77837b;

        /* renamed from: c */
        public View f77838c;

        /* renamed from: d */
        public LinearLayout f77839d;

        /* renamed from: e */
        public CheckBox f77840e;

        /* renamed from: f */
        public RelativeLayout f77841f;

        /* renamed from: g */
        public CircleImageView f77842g;

        /* renamed from: h */
        public TextView f77843h;

        /* renamed from: i */
        public TextView f77844i;

        /* renamed from: j */
        public TextView f77845j;

        /* renamed from: k */
        public ImageView f77846k;

        /* renamed from: l */
        public LinearLayout f77847l;

        /* renamed from: m */
        public TextView f77848m;

        /* renamed from: n */
        public TextView f77849n;

        /* renamed from: o */
        public TextView f77850o;

        /* renamed from: p */
        public TextView f77851p;

        /* renamed from: q */
        public TextView f77852q;

        public C21188y(View convertView) {
            this.f77838c = convertView;
            this.f77839d = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f77840e = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f77841f = (RelativeLayout) convertView.findViewById(C8207R.id.rl_icon);
            this.f77842g = (CircleImageView) convertView.findViewById(C8207R.id.iv_icon);
            this.f77843h = (TextView) convertView.findViewById(C8207R.id.tv_message_tip);
            this.f77844i = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f77851p = (TextView) convertView.findViewById(C8207R.id.tv_top_tag);
            this.f77845j = (TextView) convertView.findViewById(C8207R.id.tv_group_count);
            this.f77846k = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f77837b = (TextView) convertView.findViewById(C8207R.id.tvMoveEnterFolder);
            this.f77847l = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f77848m = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f77849n = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f77849n = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f77850o = (TextView) convertView.findViewById(C8207R.id.tv_option3);
            this.f77852q = (TextView) convertView.findViewById(C8207R.id.tvMove);
            this.f77836a = (TextView) convertView.findViewById(C8207R.id.tv_message);
        }
    }

    /* renamed from: A */
    public void m83609A(InterfaceC21165d0 operationListener) {
        this.f77725B = operationListener;
    }

    /* renamed from: D */
    public final void m83612D(C21169f0 holder, Resource resource, Region region) {
        m83623f(holder.f77798e, region.getAppLogo(), C25727R.drawable.ic_chaoxing_default);
        holder.f77795b.setText(region.getName());
        holder.f77795b.setVisibility(0);
        holder.f77796c.setText(region.getCreatorName());
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: E */
    public final void m83613E(C21169f0 holder, Resource resource, ResNote resNote) {
        m83623f(holder.f77798e, null, C25727R.drawable.ic_resource_note);
        holder.f77795b.setText(resNote.getTitle());
        holder.f77795b.setVisibility(0);
        holder.f77796c.setTag(resNote.getCreaterName());
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: F */
    public final void m83614F(C21169f0 holder, Resource resource, ResTopic resTopic) {
        m83623f(holder.f77798e, null, C25727R.drawable.ic_resource_topic);
        holder.f77795b.setText(resTopic.getTitle());
        holder.f77795b.setVisibility(0);
        holder.f77796c.setText(resTopic.getCreaterName());
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: G */
    public final void m83615G(C21169f0 holder, Resource resource, ResVideo video) {
        m83623f(holder.f77798e, video.getImgUrl(), C25727R.drawable.ic_chaoxing_default);
        holder.f77795b.setText(video.getTitle());
        holder.f77795b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f77795b.setVisibility(0);
        holder.f77796c.setText(video.getCreator());
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: H */
    public final void m83616H(C21169f0 holder, Resource resource, ResWeb resWeb) {
        m83623f(holder.f77798e, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        holder.f77795b.setText(resWeb.getResTitle());
        holder.f77795b.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String author = sourceConfig != null ? sourceConfig.getAuthor() : "";
        if (C26117w.m106865q(author)) {
            return;
        }
        holder.f77796c.setText(author);
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: I */
    public final void m83617I(C21169f0 holder, Resource resource, RssChannelInfo rss) {
        holder.f77795b.setVisibility(8);
        holder.f77795b.setVisibility(8);
        int i11 = C25727R.drawable.ic_chaoxing_default;
        if (C26117w.m106852d(resource.getCataid(), "100000005")) {
            holder.f77795b.setText(rss.getChannel());
        } else if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f77795b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f77795b.setVisibility(0);
            holder.f77796c.setText(rss.getVideoOwner());
            holder.f77796c.setVisibility(0);
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            holder.f77795b.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m83623f(holder.f77798e, logoUrl, i11);
    }

    /* renamed from: J */
    public final void m83618J(C21169f0 holder, Resource resource) {
        holder.f77796c.setVisibility(8);
        holder.f77795b.setVisibility(8);
        holder.f77797d.setVisibility(8);
        holder.f77801h.setVisibility(0);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof FolderInfo) {
            m83634q(holder, resource, (FolderInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof AppInfo) {
            m83626i(holder, resource, (AppInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof RssChannelInfo) {
            m83617I(holder, resource, (RssChannelInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResVideo) {
            m83615G(holder, resource, (ResVideo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResWeb) {
            m83616H(holder, resource, (ResWeb) objM82675A);
            return;
        }
        if (objM82675A instanceof Region) {
            m83612D(holder, resource, (Region) objM82675A);
            return;
        }
        if (objM82675A instanceof YunPan) {
            m83620L(holder, resource, (YunPan) objM82675A);
        } else if (objM82675A instanceof ResTopic) {
            m83614F(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m83613E(holder, resource, (ResNote) objM82675A);
        }
    }

    /* renamed from: K */
    public final void m83619K(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: L */
    public final void m83620L(C21169f0 holder, Resource resource, YunPan yunPan) {
        m83623f(holder.f77798e, yunPan.getThumbnail(), C8207R.drawable.cloud_file_defualt_pic);
        holder.f77795b.setText(yunPan.getName());
        holder.f77795b.setVisibility(0);
        holder.f77796c.setText(yunPan.getAuthor());
        holder.f77796c.setVisibility(0);
    }

    /* renamed from: M */
    public final void m83621M(C21188y holder, final Group item) {
        holder.f77848m.setText(this.f77734a.getString(C8207R.string.grouplist_Edit));
        holder.f77848m.setBackgroundResource(C8207R.color.color_commen_edit);
        holder.f77848m.setOnClickListener(new ViewOnClickListenerC21174k(item));
        holder.f77849n.setText(this.f77734a.getString(C8207R.string.grouplist_Delete));
        holder.f77849n.setBackgroundResource(C8207R.color.color_commen_del);
        holder.f77849n.setOnClickListener(new ViewOnClickListenerC21175l(item));
        holder.f77852q.setText(this.f77734a.getString(C8207R.string.bookCollections_Move));
        holder.f77852q.setBackgroundResource(C8207R.color.color_commen_move);
        holder.f77852q.setOnClickListener(new ViewOnClickListenerC21176m(item));
        if (item.getIsFolder() == 1 && item.getTop() == 0) {
            holder.f77850o.setText(this.f77734a.getString(C8207R.string.grouplist_Top));
            holder.f77850o.setBackgroundResource(C8207R.color.color_commen_stick);
            holder.f77850o.setOnClickListener(new ViewOnClickListenerC21177n(item));
            holder.f77850o.setVisibility(0);
        } else {
            holder.f77850o.setText(this.f77734a.getString(C8207R.string.grouplist_Unpin));
            holder.f77850o.setBackgroundResource(C8207R.color.color_commen_stick);
            holder.f77850o.setOnClickListener(new ViewOnClickListenerC21178o(item));
            holder.f77850o.setVisibility(0);
        }
        m83619K(holder.f77838c, true);
        m83633p(holder);
    }

    /* renamed from: e */
    public final void m83622e(TextView tv2, String name) {
        if (tv2 == null) {
            return;
        }
        if (C26117w.m106867s(this.f77733J)) {
            tv2.setText(name);
            return;
        }
        int iIndexOf = name.indexOf(this.f77733J);
        if (iIndexOf == -1) {
            tv2.setText(name);
            return;
        }
        SpannableString spannableString = new SpannableString(name);
        spannableString.setSpan(new ForegroundColorSpan(Color.parseColor("#FF0099FF")), iIndexOf, this.f77733J.length() + iIndexOf, 33);
        tv2.setText(spannableString);
    }

    /* renamed from: g */
    public InterfaceC21183t m83624g() {
        return this.f77732I;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f77749p.size() + this.f77736c.size() + this.f77750q.size() + this.f77751r.size() + this.f77743j.size() + this.f77752s.size() + this.f77753t.size() + this.f77744k.size() + this.f77754u.size() + this.f77755v.size() + this.f77740g.size() + this.f77739f.size() + this.f77756w.size() + this.f77757x.size() + this.f77741h.size() + this.f77758y.size() + this.f77759z.size() + this.f77748o.size() + this.f77724A.size();
    }

    /* renamed from: h */
    public void m83625h(InterfaceC21183t adapterCallbacks) {
        this.f77732I = adapterCallbacks;
    }

    /* renamed from: j */
    public final void m83627j(C21169f0 holder, Clazz clazz, final Resource resource) {
        holder.f77795b.setVisibility(8);
        holder.f77796c.setVisibility(8);
        holder.f77797d.setVisibility(8);
        m83623f(holder.f77798e, clazz.course.imageurl, C25727R.drawable.ic_chaoxing_default);
        m83622e(holder.f77795b, clazz.course.name);
        holder.f77795b.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f77796c.setText(str);
            holder.f77796c.setVisibility(0);
        }
        Resource parent = resource.getParent();
        if (parent != null) {
            holder.f77797d.setVisibility(0);
            holder.f77797d.setText(C21081a0.m83141a(parent).getFolderName());
            if (parent.getCfid() == -2) {
                holder.f77797d.setTextColor(this.f77734a.getResources().getColor(C8207R.color.gray_999999));
                holder.f77797d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                holder.f77797d.setOnClickListener(null);
            } else {
                holder.f77797d.setTextColor(this.f77734a.getResources().getColor(C8207R.color.blue_0099ff));
                holder.f77797d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                holder.f77797d.setOnClickListener(new ViewOnClickListenerC21171h(parent));
            }
        } else {
            holder.f77797d.setVisibility(8);
        }
        if (this.f77743j.isEmpty()) {
            return;
        }
        if (C26117w.m106852d(this.f77743j.get(r9.size() - 1).getKey(), resource.getKey())) {
            holder.f77801h.setVisibility(8);
        } else {
            holder.f77801h.setVisibility(0);
        }
    }

    /* renamed from: k */
    public final void m83628k(C21185v holder, C10885g item, int position) {
        holder.f77833a.setVisibility(8);
        holder.f77834b.setVisibility(8);
        holder.f77833a.setText(item.m41491b());
        holder.f77835c.setVisibility(8);
        if (item.m41490a() == NewHomeSearchFragment.SeparatorId.BOOK_ROOM.ordinal()) {
            holder.f77835c.setText("(" + this.f77742i.size() + ")");
        } else if (item.m41490a() == NewHomeSearchFragment.SeparatorId.COURSE.ordinal()) {
            holder.f77835c.setText("(" + this.f77743j.size() + ")");
        } else if (item.m41490a() == NewHomeSearchFragment.SeparatorId.GROUP.ordinal()) {
            holder.f77835c.setText("(" + this.f77744k.size() + ")");
        } else if (item.m41490a() == NewHomeSearchFragment.SeparatorId.NOTE.ordinal()) {
            holder.f77835c.setText("(" + (this.f77746m.size() + this.f77745l.size()) + ")");
        } else if (item.m41490a() != NewHomeSearchFragment.SeparatorId.GROUP_MARKET.ordinal()) {
            holder.f77835c.setText("(" + this.f77747n.size() + ")");
        } else if (this.f77732I != null) {
            holder.f77835c.setText("(" + this.f77732I.mo83647a() + ")");
        } else {
            holder.f77835c.setText("");
        }
        holder.f77835c.setVisibility(0);
        if (position == 0) {
            holder.f77834b.setVisibility(8);
        } else {
            holder.f77834b.setVisibility(0);
        }
        holder.f77833a.setVisibility(0);
    }

    /* renamed from: l */
    public final void m83629l(PersonItemView itemView, final ContactPersonInfo personInfo) {
        itemView.f93309h.setVisibility(8);
        itemView.setSelect(false);
        itemView.m100292d(false);
        itemView.f93324w.setVisibility(8);
        itemView.m100295g(personInfo, -1);
        itemView.m100297i(false, false);
    }

    /* renamed from: m */
    public final void m83630m(C21169f0 holder, Course course, Resource resource) {
        holder.f77795b.setVisibility(8);
        holder.f77796c.setVisibility(8);
        holder.f77797d.setVisibility(8);
        m83623f(holder.f77798e, course.imageurl, C25727R.drawable.ic_chaoxing_default);
        m83622e(holder.f77795b, course.name);
        holder.f77795b.setVisibility(0);
        holder.f77796c.setText(course.teacherfactor);
        holder.f77796c.setVisibility(0);
        Resource parent = resource.getParent();
        if (parent != null) {
            holder.f77797d.setVisibility(0);
            holder.f77797d.setText(C21081a0.m83141a(parent).getFolderName());
            if (parent.getCfid() == -2) {
                holder.f77797d.setTextColor(this.f77734a.getResources().getColor(C8207R.color.gray_999999));
                holder.f77797d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                holder.f77797d.setOnClickListener(null);
            } else {
                holder.f77797d.setTextColor(this.f77734a.getResources().getColor(C8207R.color.blue_0099ff));
                holder.f77797d.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
                holder.f77797d.setOnClickListener(new ViewOnClickListenerC21168f(parent));
            }
        } else {
            holder.f77797d.setVisibility(8);
        }
        holder.f77797d.setOnClickListener(new ViewOnClickListenerC21170g(parent));
        if (this.f77743j.isEmpty()) {
            return;
        }
        if (C26117w.m106852d(this.f77743j.get(r9.size() - 1).getKey(), resource.getKey())) {
            holder.f77801h.setVisibility(8);
        } else {
            holder.f77801h.setVisibility(0);
        }
    }

    /* renamed from: n */
    public void m83631n(InterfaceC21186w courseOperationListener) {
        this.f77727D = courseOperationListener;
    }

    /* renamed from: o */
    public void m83632o(InterfaceC21187x folderCallback) {
        this.f77728E = folderCallback;
    }

    /* renamed from: r */
    public final void m83635r(C21167e0 holder, final Group item) {
        holder.f77777c.setOnCheckedChangeListener(null);
        holder.f77777c.setVisibility(8);
        if (GroupManager.m53092I(this.f77734a).m53119N(item.getId()) > 0) {
            holder.f77780f.setVisibility(8);
        } else {
            holder.f77780f.setVisibility(8);
        }
        if (item.getTop() == 0) {
            holder.f77784j.setVisibility(8);
        } else {
            holder.f77784j.setText(this.f77734a.getString(C8207R.string.grouplist_Top));
            holder.f77784j.setVisibility(0);
        }
        holder.f77785k.setVisibility(8);
        m83622e(holder.f77781g, item.getName());
        if (item.getIsFolder() == 1) {
            C26119y.m106942q(this.f77734a, "", holder.f77779e, C8207R.drawable.ic_group_folder_blue);
            holder.f77782h.setVisibility(8);
        } else {
            C26119y.m106942q(this.f77734a, ImageUrlBuilder.m98169l(item.getLogo_img().getLitimg()).m98180k(120).m98171b(), holder.f77779e, C25727R.drawable.ic_group_head_item);
            if (item.isShowMemberCount()) {
                holder.f77782h.setText(this.f77734a.getString(C8207R.string.grouplist_Sharedwith) + " " + item.getS_memCount2() + " " + this.f77734a.getString(C8207R.string.grouplist_people));
                holder.f77782h.setVisibility(0);
            } else {
                holder.f77782h.setVisibility(8);
            }
        }
        item.getTopic_Count();
        holder.f77783i.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        Group parent = item.getParent();
        if (parent != null) {
            holder.f77783i.setText(parent.getName());
            if (C26117w.m106852d("0", parent.getId())) {
                holder.f77783i.setOnClickListener(null);
                holder.f77783i.setTextColor(this.f77734a.getResources().getColor(C8207R.color.gray_999999));
            } else {
                holder.f77783i.setTextColor(this.f77734a.getResources().getColor(C8207R.color.blue_0099ff));
                holder.f77783i.setOnClickListener(new ViewOnClickListenerC21158a(parent));
            }
        } else {
            holder.f77783i.setText("");
        }
        if (item.getIsCreater() == 1) {
            holder.f77787m.setVisibility(0);
        } else {
            holder.f77787m.setVisibility(8);
        }
        if (!this.f77744k.isEmpty()) {
            List<Group> list = this.f77744k;
            if (C26117w.m106852d(list.get(list.size() - 1).getId(), item.getId())) {
                holder.f77786l.setVisibility(8);
            } else {
                holder.f77786l.setVisibility(0);
            }
        }
        holder.f77789o.setVisibility(0);
        holder.f77790p.setVisibility(0);
        holder.f77791q.setVisibility(0);
        holder.f77789o.setText(this.f77734a.getString(C8207R.string.grouplist_Move));
        holder.f77789o.setBackgroundResource(C8207R.color.color_commen_move);
        GroupAuth groupAuth = item.getGroupAuth();
        if (groupAuth == null) {
            groupAuth = new GroupAuth();
            item.setGroupAuth(groupAuth);
        }
        if (item.getIsFolder() == 0 && groupAuth.getQuit() == 1) {
            holder.f77790p.setText(this.f77734a.getString(C8207R.string.grouplist_Quit));
            holder.f77790p.setBackgroundResource(C8207R.color.color_commen_del);
        } else if (item.getIsFolder() == 1) {
            holder.f77790p.setText(this.f77734a.getString(C8207R.string.grouplist_Delete));
            holder.f77790p.setBackgroundResource(C8207R.color.color_commen_del);
            holder.f77790p.setVisibility(0);
        } else {
            holder.f77790p.setVisibility(8);
        }
        if (item.getTop() == 0) {
            holder.f77791q.setText(this.f77734a.getString(C8207R.string.grouplist_Top));
            holder.f77791q.setBackgroundResource(C8207R.color.color_commen_stick);
            holder.f77791q.setOnClickListener(new ViewOnClickListenerC21160b(item));
            holder.f77791q.setVisibility(0);
        } else {
            holder.f77791q.setText(this.f77734a.getString(C8207R.string.grouplist_Unpin));
            holder.f77791q.setBackgroundResource(C8207R.color.color_commen_stick);
            holder.f77791q.setOnClickListener(new ViewOnClickListenerC21162c(item));
            holder.f77791q.setVisibility(0);
        }
        holder.f77789o.setOnClickListener(new ViewOnClickListenerC21164d(item));
        holder.f77790p.setOnClickListener(new ViewOnClickListenerC21166e(item));
        m83619K(holder.f77775a, true);
        m83638u(holder);
    }

    /* renamed from: s */
    public final void m83636s(C21188y holder, Group item) {
        holder.f77837b.setVisibility(8);
        holder.f77840e.setVisibility(8);
        holder.f77843h.setVisibility(8);
        holder.f77846k.setVisibility(8);
        holder.f77836a.setVisibility(8);
        holder.f77845j.setVisibility(0);
        if (item.getList().size() == 0) {
            holder.f77845j.setText("");
        } else {
            holder.f77845j.setText(item.getList().size() + "");
        }
        if (item.getTop() == 1) {
            holder.f77851p.setText(this.f77734a.getString(C8207R.string.grouplist_Top));
            holder.f77851p.setVisibility(0);
        } else {
            holder.f77851p.setVisibility(8);
        }
        m83622e(holder.f77844i, item.getName());
        holder.f77842g.setImageResource(C8207R.drawable.ic_group_folder_blue);
        m83621M(holder, item);
    }

    /* renamed from: t */
    public void m83637t(InterfaceC21189z groupOperationListener) {
        this.f77726C = groupOperationListener;
    }

    /* renamed from: v */
    public void m83639v(String mKeyWorld) {
        this.f77733J = mKeyWorld;
    }

    /* renamed from: w */
    public final void m83640w(C21184u holder, final C10885g item) {
        holder.f77832a.setVisibility(8);
        holder.f77832a.setText(item.m41491b());
        holder.f77832a.setVisibility(0);
        holder.f77832a.setOnClickListener(new ViewOnClickListenerC21172i(item));
    }

    /* renamed from: x */
    public void m83641x(InterfaceC21159a0 onAddFriendListener) {
        this.f77729F = onAddFriendListener;
    }

    /* renamed from: y */
    public void m83642y(InterfaceC21161b0 onAddGroupListener) {
        this.f77731H = onAddGroupListener;
    }

    /* renamed from: B */
    public final void m83610B(C21169f0 holder, final Resource resource) {
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            holder.f77804k.setText(C25727R.string.delete);
            holder.f77804k.setBackgroundColor(this.f77734a.getResources().getColor(C8207R.color.color_commen_del));
            holder.f77804k.setOnClickListener(new ViewOnClickListenerC21179p(resource));
            holder.f77804k.setVisibility(0);
            holder.f77803j.setText(C8207R.string.common_edit);
            holder.f77803j.setBackgroundColor(this.f77734a.getResources().getColor(C8207R.color.color_commen_edit));
            holder.f77803j.setOnClickListener(new ViewOnClickListenerC21180q(resource));
            m83619K(holder.f77794a, true);
            m83611C(holder);
            return;
        }
        holder.f77804k.setText(C25727R.string.delete);
        holder.f77804k.setBackgroundColor(this.f77734a.getResources().getColor(C8207R.color.color_commen_del));
        holder.f77804k.setOnClickListener(new ViewOnClickListenerC21181r(resource));
        holder.f77804k.setVisibility(0);
        holder.f77803j.setText(C8207R.string.common_move);
        holder.f77803j.setBackgroundColor(this.f77734a.getResources().getColor(C8207R.color.color_commen_move));
        holder.f77803j.setOnClickListener(new ViewOnClickListenerC21182s(resource));
        m83619K(holder.f77794a, true);
        m83611C(holder);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof C10885g) {
            C10885g c10885g = (C10885g) item;
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.BOOK_ROOM.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_RESOURCE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.COURSE.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_COURSE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.NOTE.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_NOTE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.GROUP.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_GROUP.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.CONTACT.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == NewHomeSearchFragment.SeparatorId.GROUP_MARKET.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            return ItemType.MORE_SEPARATOR.ordinal();
        }
        if (item instanceof Resource) {
            return ItemType.RESOURCE.ordinal();
        }
        if (item instanceof Group) {
            Group group = (Group) item;
            if (group.getIsFolder() == -65425) {
                return ItemType.GROUP_MARKET.ordinal();
            }
            if (group.getIsFolder() == 1) {
                return ItemType.GROUP_FOLDER.ordinal();
            }
            return ItemType.GROUP.ordinal();
        }
        if (item instanceof Note) {
            return ItemType.NOTE.ordinal();
        }
        if (item instanceof NoteBook) {
            return ItemType.NOTEBOOK.ordinal();
        }
        return ItemType.CONTACT.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        C21184u c21184u;
        C21167e0 c21167e0;
        C21188y c21188y;
        C21163c0 c21163c0;
        C21169f0 c21169f0;
        C21185v c21185v;
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.COMMON_SEPARATOR.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.common_search_separator, (ViewGroup) null);
                c21185v = new C21185v(convertView);
                convertView.setTag(c21185v);
            } else {
                c21185v = (C21185v) convertView.getTag();
            }
            m83628k(c21185v, (C10885g) getItem(position), position);
            return convertView;
        }
        if (itemViewType == ItemType.RESOURCE.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.item_search_resource, (ViewGroup) null);
                c21169f0 = new C21169f0(convertView);
                convertView.setTag(c21169f0);
            } else {
                c21169f0 = (C21169f0) convertView.getTag();
            }
            Resource resource = (Resource) getItem(position);
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof Clazz) {
                m83627j(c21169f0, (Clazz) objM82675A, resource);
            } else if (objM82675A instanceof Course) {
                m83630m(c21169f0, (Course) objM82675A, resource);
            } else {
                m83618J(c21169f0, resource);
            }
            m83610B(c21169f0, resource);
            return convertView;
        }
        if (itemViewType == ItemType.GROUP_MARKET.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.item_recommend_group, (ViewGroup) null);
                c21163c0 = new C21163c0(convertView);
                convertView.setTag(c21163c0);
            } else {
                c21163c0 = (C21163c0) convertView.getTag();
            }
            m83643z(c21163c0, (Group) getItem(position));
            return convertView;
        }
        if (itemViewType == ItemType.GROUP_FOLDER.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.item_group_folder, (ViewGroup) null);
                c21188y = new C21188y(convertView);
                convertView.setTag(c21188y);
            } else {
                c21188y = (C21188y) convertView.getTag();
            }
            m83636s(c21188y, (Group) getItem(position));
            return convertView;
        }
        if (itemViewType == ItemType.GROUP.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.item_group, (ViewGroup) null);
                c21167e0 = new C21167e0(convertView);
                convertView.setTag(c21167e0);
            } else {
                c21167e0 = (C21167e0) convertView.getTag();
            }
            m83635r(c21167e0, (Group) getItem(position));
            return convertView;
        }
        if (itemViewType == ItemType.NOTEBOOK.ordinal()) {
            if (convertView == null) {
                convertView = new NoteBookItem(parent.getContext());
            }
            NoteBookItem noteBookItem = (NoteBookItem) convertView;
            noteBookItem.setNoteBook((NoteBook) getItem(position));
            noteBookItem.m74300j(true);
            return convertView;
        }
        if (itemViewType == ItemType.NOTE.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.item_note, (ViewGroup) null);
            }
            NoteItem noteItem = (NoteItem) convertView;
            noteItem.setChoiceModel(false);
            noteItem.m74405g((Note) getItem(position), true);
            noteItem.f68819u.setVisibility(8);
            return convertView;
        }
        if (itemViewType == ItemType.CONTACT.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C24133R.layout.item_person, (ViewGroup) null);
            }
            m83629l((PersonItemView) convertView, (ContactPersonInfo) getItem(position));
            return convertView;
        }
        if (itemViewType == ItemType.MORE_SEPARATOR.ordinal()) {
            if (convertView == null) {
                convertView = this.f77735b.inflate(C8207R.layout.common_search_more, (ViewGroup) null);
                c21184u = new C21184u(convertView);
                convertView.setTag(c21184u);
            } else if (convertView.getTag() != null && (convertView.getTag() instanceof C21184u)) {
                c21184u = (C21184u) convertView.getTag();
            } else {
                convertView = this.f77735b.inflate(C8207R.layout.common_search_more, (ViewGroup) null);
                c21184u = new C21184u(convertView);
                convertView.setTag(c21184u);
            }
            m83640w(c21184u, (C10885g) getItem(position));
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: i */
    public final void m83626i(C21169f0 holder, Resource resource, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        holder.f77795b.setText(appInfo.getName());
        m83622e(holder.f77795b, appInfo.getName());
        holder.f77795b.setVisibility(0);
        String logoUrl = appInfo.getLogoUrl();
        int i11 = C25727R.drawable.ic_chaoxing_default;
        String unit = null;
        if (!C26117w.m106852d(cataId, "0") && !C26117w.m106852d(cataId, "100000009") && !C26117w.m106852d(cataId, "100000003")) {
            if (C26117w.m106852d(cataId, "100000001")) {
                unit = appInfo.getAuthor();
            } else if (C26117w.m106852d(cataId, "100000006")) {
                unit = appInfo.getUnit();
            }
        } else if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77734a.getString(C8207R.string.site_id_res_book_mark))) {
            i11 = C8207R.drawable.ic_resource_bookmark;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77734a.getString(C8207R.string.site_id_res_course))) {
            i11 = C8207R.drawable.ic_resource_course;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77734a.getString(C8207R.string.site_id_res_cloud))) {
            i11 = C8207R.drawable.ic_resource_cloud;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77734a.getString(C8207R.string.site_id_res_down))) {
            i11 = C8207R.drawable.img_downloadcenter;
        }
        holder.f77796c.setText(unit);
        holder.f77796c.setVisibility(0);
        m83623f(holder.f77798e, logoUrl, i11);
    }

    /* renamed from: q */
    public final void m83634q(C21169f0 holder, Resource resource, final FolderInfo folder) {
        m83623f(holder.f77798e, folder.getLogopath(), C25727R.drawable.ic_chaoxing_default);
        if (C26117w.m106852d(resource.getCataid(), "100000017")) {
            m83623f(holder.f77798e, "", C8207R.drawable.ic_group_folder_blue);
            m83622e(holder.f77795b, folder.getFolderName());
            holder.f77795b.setVisibility(0);
            if (resource.getSubResource() != null) {
                holder.f77797d.setText(resource.getSubResource().size() + "");
                holder.f77797d.setTextColor(this.f77734a.getResources().getColor(C8207R.color.gray_999999));
                holder.f77797d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_right_arrow, 0);
                holder.f77797d.setVisibility(0);
            } else {
                holder.f77797d.setVisibility(8);
            }
            holder.f77796c.setVisibility(8);
        }
    }

    /* renamed from: z */
    public final void m83643z(C21163c0 holder, final Group item) {
        String litimg;
        if (item.getLogo_img() != null) {
            litimg = item.getLogo_img().getLitimg();
        } else {
            litimg = null;
        }
        C26119y.m106942q(this.f77734a, ImageUrlBuilder.m98169l(litimg).m98180k(120).m98171b(), holder.f77766a, C25727R.drawable.ic_group_head_item);
        m83622e(holder.f77767b, item.getName());
        String createRealName = item.getCreateRealName();
        String str = "";
        if (createRealName == null) {
            createRealName = "";
        }
        if (item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + "人, " + item.getS_topicCount2() + "话题";
        } else if (!item.isShowTopicCount() && item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_memCount2() + "人";
        } else if (item.isShowTopicCount() && !item.isShowMemberCount()) {
            str = createRealName + ", " + item.getS_topicCount2() + "话题";
        }
        holder.f77768c.setText(str);
        if (!this.f77748o.isEmpty() && this.f77748o.size() == 5) {
            if (C26117w.m106852d(this.f77748o.get(4).getId(), item.getId())) {
                holder.f77770e.setVisibility(8);
            } else {
                holder.f77770e.setVisibility(0);
            }
        }
        if (item.getStatus_join() == 0) {
            holder.f77769d.setBackgroundResource(C8207R.drawable.btn_join);
            holder.f77769d.setOnClickListener(new ViewOnClickListenerC21173j(item));
        } else {
            holder.f77769d.setBackgroundResource(C8207R.drawable.btn_joined);
            holder.f77769d.setOnClickListener(null);
        }
    }
}
