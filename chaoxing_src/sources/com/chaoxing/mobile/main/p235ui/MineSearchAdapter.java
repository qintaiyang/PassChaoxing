package com.chaoxing.mobile.main.p235ui;

import android.content.Context;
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
import com.chaoxing.mobile.group.branch.GroupManager;
import com.chaoxing.mobile.group.p230ui.GroupAvatar;
import com.chaoxing.mobile.main.p235ui.MineSearchFragment;
import com.chaoxing.mobile.note.Note;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.note.widget.NoteBookItem;
import com.chaoxing.mobile.note.widget.NoteItem;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.C24133R;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.widget.PersonItemView;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.ViewSwipeListItem;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class MineSearchAdapter extends BaseAdapter {

    /* renamed from: A */
    public InterfaceC17071h f60829A;

    /* renamed from: B */
    public C24207u f60830B;

    /* renamed from: a */
    public Context f60831a;

    /* renamed from: b */
    public LayoutInflater f60832b;

    /* renamed from: c */
    public List<Resource> f60833c;

    /* renamed from: d */
    public List<Resource> f60834d;

    /* renamed from: e */
    public List<Group> f60835e;

    /* renamed from: f */
    public List<Note> f60836f;

    /* renamed from: g */
    public List<NoteBook> f60837g;

    /* renamed from: h */
    public List<ContactPersonInfo> f60838h;

    /* renamed from: i */
    public List<Resource> f60839i;

    /* renamed from: j */
    public List<Resource> f60840j;

    /* renamed from: k */
    public List<Group> f60841k;

    /* renamed from: l */
    public List<Note> f60842l;

    /* renamed from: m */
    public List<NoteBook> f60843m;

    /* renamed from: n */
    public List<ContactPersonInfo> f60844n;

    /* renamed from: o */
    public List<C10885g> f60845o;

    /* renamed from: p */
    public List<C10885g> f60846p;

    /* renamed from: q */
    public List<C10885g> f60847q;

    /* renamed from: r */
    public List<C10885g> f60848r;

    /* renamed from: s */
    public List<C10885g> f60849s;

    /* renamed from: t */
    public List<C10885g> f60850t;

    /* renamed from: u */
    public List<C10885g> f60851u;

    /* renamed from: v */
    public List<C10885g> f60852v;

    /* renamed from: w */
    public List<C10885g> f60853w;

    /* renamed from: x */
    public List<C10885g> f60854x;

    /* renamed from: y */
    public InterfaceC17072i f60855y;

    /* renamed from: z */
    public InterfaceC17070g f60856z;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        COMMON_SEPARATOR,
        MORE_SEPARATOR,
        RESOURCE,
        NOTE,
        NOTEBOOK,
        GROUP,
        CONTACT
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$a */
    public class ViewOnClickListenerC17064a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f60857a;

        public ViewOnClickListenerC17064a(final Resource val$folderResource) {
            this.f60857a = val$folderResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MineSearchAdapter.this.f60856z.mo66152b(this.f60857a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$b */
    public class ViewOnClickListenerC17065b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f60859a;

        public ViewOnClickListenerC17065b(final Resource val$folderResource) {
            this.f60859a = val$folderResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MineSearchAdapter.this.f60856z.mo66152b(this.f60859a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$c */
    public class ViewOnClickListenerC17066c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f60861a;

        public ViewOnClickListenerC17066c(final Resource val$folderResource) {
            this.f60861a = val$folderResource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MineSearchAdapter.this.f60856z.mo66152b(this.f60861a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$d */
    public class ViewOnClickListenerC17067d implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ C10885g f60863a;

        public ViewOnClickListenerC17067d(final C10885g val$item) {
            this.f60863a = val$item;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            MineSearchAdapter.this.f60855y.mo66154a(this.f60863a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$g */
    public interface InterfaceC17070g {
        /* renamed from: a */
        Resource mo66151a(Resource src);

        /* renamed from: b */
        void mo66152b(Resource folder);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$h */
    public interface InterfaceC17071h {
        /* renamed from: c */
        void mo66153c(ContactPersonInfo personInfo, boolean isFriend);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$i */
    public interface InterfaceC17072i {
        /* renamed from: a */
        void mo66154a(C10885g listSeparation);
    }

    public MineSearchAdapter(Context context, List<Resource> allResources, List<Resource> resourceList, List<C10885g> bookRoomSeparator, List<C10885g> moreResource, List<C10885g> courseSeparator, List<Resource> allCourses, List<Resource> courseList, List<C10885g> moreCourse, List<C10885g> groupSeparator, List<Group> allGroups, List<Group> groupList, List<C10885g> moreGroup, List<C10885g> noteSeparator, List<Note> allNotes, List<Note> noteList, List<NoteBook> allNoteBooks, List<NoteBook> noteBookList, List<C10885g> moreNote, List<C10885g> contactSeparator, List<ContactPersonInfo> allContacts, List<ContactPersonInfo> contactList, List<C10885g> moreContact) {
        this.f60831a = context;
        this.f60832b = LayoutInflater.from(context);
        this.f60833c = resourceList;
        this.f60834d = courseList;
        this.f60835e = groupList;
        this.f60837g = noteBookList;
        this.f60836f = noteList;
        this.f60838h = contactList;
        this.f60839i = allResources;
        this.f60840j = allCourses;
        this.f60841k = allGroups;
        this.f60842l = allNotes;
        this.f60843m = allNoteBooks;
        this.f60844n = allContacts;
        this.f60845o = bookRoomSeparator;
        this.f60846p = moreResource;
        this.f60847q = courseSeparator;
        this.f60848r = moreCourse;
        this.f60849s = groupSeparator;
        this.f60850t = moreGroup;
        this.f60851u = noteSeparator;
        this.f60852v = moreNote;
        this.f60853w = contactSeparator;
        this.f60854x = moreContact;
        this.f60830B = C24207u.m98746M(this.f60831a);
    }

    /* renamed from: c */
    public final void m66129c(GroupAvatar gaIcon, String iconUrl, int defaultIcon) {
        gaIcon.setVisibility(0);
        gaIcon.mo38551e(3);
        if (C26117w.m106865q(iconUrl)) {
            gaIcon.setImageResource(defaultIcon);
        } else {
            gaIcon.m57357g(ImageUrlBuilder.m98169l(iconUrl).m98180k(120).m98171b(), defaultIcon);
        }
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return position < this.f60845o.size() ? this.f60845o.get(position) : position < this.f60845o.size() + this.f60833c.size() ? this.f60833c.get(position - this.f60845o.size()) : position < (this.f60845o.size() + this.f60833c.size()) + this.f60846p.size() ? this.f60846p.get(position - (this.f60845o.size() + this.f60833c.size())) : position < ((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size() ? this.f60847q.get(position - ((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size())) : position < (((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size() ? this.f60834d.get(position - (((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size())) : position < ((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size() ? this.f60848r.get(position - ((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size())) : position < (((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size() ? this.f60849s.get(position - (((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size())) : position < ((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size() ? this.f60835e.get(position - ((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size())) : position < (((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size() ? this.f60850t.get(position - (((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size())) : position < ((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size() ? this.f60851u.get(position - ((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size())) : position < (((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size() ? this.f60837g.get(position - (((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size())) : position < ((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size() ? this.f60836f.get(position - ((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size())) : position < (((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size() ? this.f60852v.get(position - (((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size())) : position < ((((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size()) + this.f60853w.size() ? this.f60853w.get(position - ((((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size())) : position < (((((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size()) + this.f60853w.size()) + this.f60838h.size() ? this.f60838h.get(position - (((((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size()) + this.f60853w.size())) : this.f60854x.get(position - ((((((((((((((this.f60845o.size() + this.f60833c.size()) + this.f60846p.size()) + this.f60847q.size()) + this.f60834d.size()) + this.f60848r.size()) + this.f60849s.size()) + this.f60835e.size()) + this.f60850t.size()) + this.f60851u.size()) + this.f60837g.size()) + this.f60836f.size()) + this.f60852v.size()) + this.f60853w.size()) + this.f60838h.size()));
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: l */
    public final void m66138l(C17073j holder) {
        holder.f60880l.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f60880l.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f60870b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f60870b.setLayoutParams(marginLayoutParams);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$e */
    public static class C17068e {

        /* renamed from: a */
        public TextView f60865a;

        public C17068e(View contentView) {
            this.f60865a = (TextView) contentView.findViewById(C8207R.id.tv_separator);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$f */
    public static class C17069f {

        /* renamed from: a */
        public TextView f60866a;

        /* renamed from: b */
        public View f60867b;

        /* renamed from: c */
        public TextView f60868c;

        public C17069f(View contentView) {
            this.f60866a = (TextView) contentView.findViewById(C8207R.id.tv_separator);
            this.f60867b = contentView.findViewById(C8207R.id.divide_view);
            this.f60868c = (TextView) contentView.findViewById(C8207R.id.tv_count);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$j */
    public static class C17073j {

        /* renamed from: a */
        public View f60869a;

        /* renamed from: b */
        public LinearLayout f60870b;

        /* renamed from: c */
        public CheckBox f60871c;

        /* renamed from: d */
        public RelativeLayout f60872d;

        /* renamed from: e */
        public RoundedImageView f60873e;

        /* renamed from: f */
        public TextView f60874f;

        /* renamed from: g */
        public TextView f60875g;

        /* renamed from: h */
        public TextView f60876h;

        /* renamed from: i */
        public TextView f60877i;

        /* renamed from: j */
        public TextView f60878j;

        /* renamed from: k */
        public ImageView f60879k;

        /* renamed from: l */
        public LinearLayout f60880l;

        /* renamed from: m */
        public TextView f60881m;

        /* renamed from: n */
        public TextView f60882n;

        /* renamed from: o */
        public TextView f60883o;

        public C17073j(View convertView) {
            this.f60869a = convertView;
            this.f60870b = (LinearLayout) convertView.findViewById(C8207R.id.itemContainer);
            this.f60871c = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f60872d = (RelativeLayout) convertView.findViewById(C8207R.id.rl_avatar);
            this.f60873e = (RoundedImageView) convertView.findViewById(C8207R.id.ga_avatar);
            this.f60874f = (TextView) convertView.findViewById(C8207R.id.tv_message_tip);
            this.f60875g = (TextView) convertView.findViewById(C8207R.id.tv_name);
            this.f60876h = (TextView) convertView.findViewById(C8207R.id.tv_content);
            this.f60877i = (TextView) convertView.findViewById(C8207R.id.tv_topic_count);
            this.f60878j = (TextView) convertView.findViewById(C8207R.id.tv_tag);
            this.f60879k = (ImageView) convertView.findViewById(C8207R.id.iv_tag2);
            this.f60880l = (LinearLayout) convertView.findViewById(C8207R.id.ll_options);
            this.f60881m = (TextView) convertView.findViewById(C8207R.id.tv_option);
            this.f60882n = (TextView) convertView.findViewById(C8207R.id.tv_option2);
            this.f60883o = (TextView) convertView.findViewById(C8207R.id.tv_option3);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.main.ui.MineSearchAdapter$k */
    public static class C17074k {

        /* renamed from: a */
        public TextView f60884a;

        /* renamed from: b */
        public TextView f60885b;

        /* renamed from: c */
        public TextView f60886c;

        /* renamed from: d */
        public GroupAvatar f60887d;

        /* renamed from: e */
        public ImageView f60888e;

        public C17074k(View contentView) {
            this.f60884a = (TextView) contentView.findViewById(C8207R.id.tv_title);
            this.f60885b = (TextView) contentView.findViewById(C8207R.id.tv_author);
            this.f60886c = (TextView) contentView.findViewById(C8207R.id.tv_resource_position);
            this.f60887d = (GroupAvatar) contentView.findViewById(C8207R.id.ga_icon);
            this.f60888e = (ImageView) contentView.findViewById(C8207R.id.iv_folder);
        }
    }

    /* renamed from: e */
    public final void m66131e(C17074k holder, Clazz clazz, Resource resource) {
        Resource resourceMo66151a;
        FolderInfo folderInfoM82692k;
        holder.f60884a.setVisibility(8);
        holder.f60885b.setVisibility(8);
        holder.f60886c.setVisibility(8);
        m66129c(holder.f60887d, clazz.course.imageurl, C25727R.drawable.ic_chaoxing_default);
        holder.f60884a.setText(clazz.course.name);
        holder.f60884a.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f60885b.setText(str);
            holder.f60885b.setVisibility(0);
        }
        InterfaceC17070g interfaceC17070g = this.f60856z;
        if (interfaceC17070g == null || (resourceMo66151a = interfaceC17070g.mo66151a(resource)) == null || (folderInfoM82692k = ResourceClassBridge.m82692k(resourceMo66151a)) == null || C26117w.m106867s(folderInfoM82692k.getFolderName())) {
            return;
        }
        holder.f60886c.setText(folderInfoM82692k.getFolderName());
        holder.f60886c.setVisibility(0);
        holder.f60886c.setOnClickListener(new ViewOnClickListenerC17065b(resourceMo66151a));
    }

    /* renamed from: f */
    public final void m66132f(C17069f holder, C10885g item, int position) {
        holder.f60866a.setVisibility(8);
        holder.f60867b.setVisibility(8);
        holder.f60866a.setText(item.m41491b());
        holder.f60868c.setVisibility(8);
        if (item.m41490a() == MineSearchFragment.SeparatorId.BOOK_ROOM.ordinal()) {
            holder.f60868c.setText("(" + this.f60839i.size() + ")");
        } else if (item.m41490a() == MineSearchFragment.SeparatorId.COURSE.ordinal()) {
            holder.f60868c.setText("(" + this.f60840j.size() + ")");
        } else if (item.m41490a() == MineSearchFragment.SeparatorId.GROUP.ordinal()) {
            holder.f60868c.setText("(" + this.f60841k.size() + ")");
        } else if (item.m41490a() == MineSearchFragment.SeparatorId.NOTE.ordinal()) {
            holder.f60868c.setText("(" + (this.f60843m.size() + this.f60842l.size()) + ")");
        } else {
            holder.f60868c.setText("(" + this.f60844n.size() + ")");
        }
        holder.f60868c.setVisibility(0);
        if (position == 0) {
            holder.f60867b.setVisibility(8);
        } else {
            holder.f60867b.setVisibility(0);
        }
        holder.f60866a.setVisibility(0);
    }

    /* renamed from: g */
    public final void m66133g(PersonItemView itemView, final ContactPersonInfo personInfo) {
        itemView.f93309h.setVisibility(8);
        itemView.setSelect(false);
        itemView.m100292d(false);
        itemView.f93324w.setVisibility(8);
        itemView.m100295g(personInfo, -1);
        itemView.m100297i(false, false);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f60845o.size() + this.f60833c.size() + this.f60846p.size() + this.f60847q.size() + this.f60834d.size() + this.f60848r.size() + this.f60849s.size() + this.f60835e.size() + this.f60850t.size() + this.f60851u.size() + this.f60837g.size() + this.f60836f.size() + this.f60852v.size() + this.f60853w.size() + this.f60838h.size() + this.f60854x.size();
    }

    /* renamed from: h */
    public final void m66134h(C17074k holder, Course course, Resource resource) {
        Resource resourceMo66151a;
        FolderInfo folderInfoM82692k;
        holder.f60884a.setVisibility(8);
        holder.f60885b.setVisibility(8);
        holder.f60886c.setVisibility(8);
        m66129c(holder.f60887d, course.imageurl, C25727R.drawable.ic_chaoxing_default);
        holder.f60884a.setText(course.name);
        holder.f60884a.setVisibility(0);
        holder.f60885b.setText(course.teacherfactor);
        holder.f60885b.setVisibility(0);
        InterfaceC17070g interfaceC17070g = this.f60856z;
        if (interfaceC17070g == null || (resourceMo66151a = interfaceC17070g.mo66151a(resource)) == null || (folderInfoM82692k = ResourceClassBridge.m82692k(resourceMo66151a)) == null || C26117w.m106867s(folderInfoM82692k.getFolderName())) {
            return;
        }
        holder.f60886c.setText(folderInfoM82692k.getFolderName());
        holder.f60886c.setVisibility(0);
        holder.f60886c.setOnClickListener(new ViewOnClickListenerC17064a(resourceMo66151a));
    }

    /* renamed from: i */
    public void m66135i(InterfaceC17070g folderCallback) {
        this.f60856z = folderCallback;
    }

    /* renamed from: k */
    public final void m66137k(C17073j holder, Group item) {
        holder.f60876h.setVisibility(0);
        holder.f60871c.setOnCheckedChangeListener(null);
        holder.f60871c.setVisibility(8);
        C26119y.m106942q(this.f60831a, ImageUrlBuilder.m98169l(item.getLogo_img().getLitimg()).m98180k(120).m98171b(), holder.f60873e, C25727R.drawable.ic_group_head_item);
        if (GroupManager.m53092I(this.f60831a).m53119N(item.getId()) > 0) {
            holder.f60874f.setVisibility(0);
        } else {
            holder.f60874f.setVisibility(8);
        }
        if (item.getTop() == 0) {
            holder.f60878j.setVisibility(8);
        } else {
            holder.f60878j.setText(this.f60831a.getString(C8207R.string.grouplist_Top));
            holder.f60878j.setVisibility(0);
        }
        holder.f60879k.setVisibility(8);
        holder.f60875g.setText(item.getName());
        if (item.isShowMemberCount()) {
            holder.f60876h.setText(this.f60831a.getString(C8207R.string.grouplist_Sharedwith) + " " + item.getS_memCount2() + " " + this.f60831a.getString(C8207R.string.grouplist_people));
        }
        if (item.isShowTopicCount()) {
            holder.f60877i.setText(item.getS_topicCount2() + "");
        } else {
            holder.f60877i.setText("");
        }
        holder.f60881m.setVisibility(8);
        holder.f60882n.setVisibility(8);
        holder.f60883o.setVisibility(8);
        m66149w(holder.f60869a, false);
        m66138l(holder);
    }

    /* renamed from: m */
    public final void m66139m(C17068e holder, final C10885g item) {
        holder.f60865a.setVisibility(8);
        holder.f60865a.setText(item.m41491b());
        holder.f60865a.setVisibility(0);
        holder.f60865a.setOnClickListener(new ViewOnClickListenerC17067d(item));
    }

    /* renamed from: n */
    public void m66140n(InterfaceC17071h onAddFriendListener) {
        this.f60829A = onAddFriendListener;
    }

    /* renamed from: o */
    public void m66141o(InterfaceC17072i operationListener) {
        this.f60855y = operationListener;
    }

    /* renamed from: p */
    public final void m66142p(C17074k holder, Resource resource, Region region) {
        m66129c(holder.f60887d, region.getAppLogo(), C25727R.drawable.ic_chaoxing_default);
        holder.f60884a.setText(region.getName());
        holder.f60884a.setVisibility(0);
        holder.f60885b.setText(region.getCreatorName());
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: q */
    public final void m66143q(C17074k holder, Resource resource, ResNote resNote) {
        m66129c(holder.f60887d, null, C25727R.drawable.ic_resource_note);
        holder.f60884a.setText(resNote.getTitle());
        holder.f60884a.setVisibility(0);
        holder.f60885b.setTag(resNote.getCreaterName());
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: r */
    public final void m66144r(C17074k holder, Resource resource, ResTopic resTopic) {
        m66129c(holder.f60887d, null, C25727R.drawable.ic_resource_topic);
        holder.f60884a.setText(resTopic.getTitle());
        holder.f60884a.setVisibility(0);
        holder.f60885b.setText(resTopic.getCreaterName());
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: s */
    public final void m66145s(C17074k holder, Resource resource, ResVideo video) {
        m66129c(holder.f60887d, video.getImgUrl(), C25727R.drawable.ic_chaoxing_default);
        holder.f60884a.setText(video.getTitle());
        holder.f60884a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f60884a.setVisibility(0);
        holder.f60885b.setText(video.getCreator());
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: t */
    public final void m66146t(C17074k holder, Resource resource, ResWeb resWeb) {
        m66129c(holder.f60887d, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        holder.f60884a.setText(resWeb.getResTitle());
        holder.f60884a.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String author = sourceConfig != null ? sourceConfig.getAuthor() : "";
        if (C26117w.m106865q(author)) {
            return;
        }
        holder.f60885b.setText(author);
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: u */
    public final void m66147u(C17074k holder, Resource resource, RssChannelInfo rss) {
        holder.f60884a.setVisibility(8);
        holder.f60884a.setVisibility(8);
        int i11 = C25727R.drawable.ic_chaoxing_default;
        if (C26117w.m106852d(resource.getCataid(), "100000005")) {
            holder.f60884a.setText(rss.getChannel());
        } else if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f60884a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f60884a.setVisibility(0);
            holder.f60885b.setText(rss.getVideoOwner());
            holder.f60885b.setVisibility(0);
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            holder.f60884a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m66129c(holder.f60887d, logoUrl, i11);
    }

    /* renamed from: v */
    public final void m66148v(C17074k holder, Resource resource) {
        Resource resourceMo66151a;
        FolderInfo folderInfoM82692k;
        holder.f60885b.setVisibility(8);
        holder.f60884a.setVisibility(8);
        holder.f60886c.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof FolderInfo) {
            m66136j(holder, resource, (FolderInfo) objM82675A);
        } else if (objM82675A instanceof AppInfo) {
            m66130d(holder, resource, (AppInfo) objM82675A);
        } else if (objM82675A instanceof RssChannelInfo) {
            m66147u(holder, resource, (RssChannelInfo) objM82675A);
        } else if (objM82675A instanceof ResVideo) {
            m66145s(holder, resource, (ResVideo) objM82675A);
        } else if (objM82675A instanceof ResWeb) {
            m66146t(holder, resource, (ResWeb) objM82675A);
        } else if (objM82675A instanceof Region) {
            m66142p(holder, resource, (Region) objM82675A);
        } else if (objM82675A instanceof YunPan) {
            m66150x(holder, resource, (YunPan) objM82675A);
        } else if (objM82675A instanceof ResTopic) {
            m66144r(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m66143q(holder, resource, (ResNote) objM82675A);
        }
        InterfaceC17070g interfaceC17070g = this.f60856z;
        if (interfaceC17070g == null || (resourceMo66151a = interfaceC17070g.mo66151a(resource)) == null || (folderInfoM82692k = ResourceClassBridge.m82692k(resourceMo66151a)) == null || C26117w.m106867s(folderInfoM82692k.getFolderName())) {
            return;
        }
        holder.f60886c.setText(folderInfoM82692k.getFolderName());
        holder.f60886c.setVisibility(0);
        holder.f60886c.setOnClickListener(new ViewOnClickListenerC17066c(resourceMo66151a));
    }

    /* renamed from: w */
    public final void m66149w(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: x */
    public final void m66150x(C17074k holder, Resource resource, YunPan yunPan) {
        m66129c(holder.f60887d, yunPan.getThumbnail(), C8207R.drawable.cloud_file_defualt_pic);
        holder.f60884a.setText(yunPan.getName());
        holder.f60884a.setVisibility(0);
        holder.f60885b.setText(yunPan.getAuthor());
        holder.f60885b.setVisibility(0);
    }

    /* renamed from: d */
    public final void m66130d(C17074k holder, Resource resource, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        holder.f60884a.setText(appInfo.getName());
        holder.f60884a.setVisibility(0);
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
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f60831a.getString(C8207R.string.site_id_res_book_mark))) {
            i11 = C8207R.drawable.ic_resource_bookmark;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f60831a.getString(C8207R.string.site_id_res_course))) {
            i11 = C8207R.drawable.ic_resource_course;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f60831a.getString(C8207R.string.site_id_res_cloud))) {
            i11 = C8207R.drawable.ic_resource_cloud;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f60831a.getString(C8207R.string.site_id_res_down))) {
            i11 = C8207R.drawable.img_downloadcenter;
        }
        holder.f60885b.setText(unit);
        holder.f60885b.setVisibility(0);
        m66129c(holder.f60887d, logoUrl, i11);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        Object item = getItem(position);
        if (item instanceof C10885g) {
            C10885g c10885g = (C10885g) item;
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.BOOK_ROOM.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_RESOURCE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.COURSE.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_COURSE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.NOTE.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_NOTE.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.GROUP.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.MORE_GROUP.ordinal()) {
                return ItemType.MORE_SEPARATOR.ordinal();
            }
            if (c10885g.m41490a() == MineSearchFragment.SeparatorId.CONTACT.ordinal()) {
                return ItemType.COMMON_SEPARATOR.ordinal();
            }
            return ItemType.MORE_SEPARATOR.ordinal();
        }
        if (item instanceof Resource) {
            return ItemType.RESOURCE.ordinal();
        }
        if (item instanceof Group) {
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
        C17068e c17068e;
        C17073j c17073j;
        C17074k c17074k;
        C17069f c17069f;
        int itemViewType = getItemViewType(position);
        if (itemViewType == ItemType.COMMON_SEPARATOR.ordinal()) {
            if (convertView == null) {
                convertView = this.f60832b.inflate(C8207R.layout.common_search_separator, (ViewGroup) null);
                c17069f = new C17069f(convertView);
                convertView.setTag(c17069f);
            } else {
                c17069f = (C17069f) convertView.getTag();
            }
            m66132f(c17069f, (C10885g) getItem(position), position);
            return convertView;
        }
        if (itemViewType == ItemType.RESOURCE.ordinal()) {
            if (convertView == null) {
                convertView = this.f60832b.inflate(C8207R.layout.item_search_resource, (ViewGroup) null);
                c17074k = new C17074k(convertView);
                convertView.setTag(c17074k);
            } else {
                c17074k = (C17074k) convertView.getTag();
            }
            Resource resource = (Resource) getItem(position);
            Object objM82675A = ResourceClassBridge.m82675A(resource);
            if (objM82675A instanceof Clazz) {
                m66131e(c17074k, (Clazz) objM82675A, resource);
                return convertView;
            }
            if (objM82675A instanceof Course) {
                m66134h(c17074k, (Course) objM82675A, resource);
                return convertView;
            }
            m66148v(c17074k, resource);
            return convertView;
        }
        if (itemViewType == ItemType.GROUP.ordinal()) {
            if (convertView == null) {
                convertView = this.f60832b.inflate(C8207R.layout.item_group, (ViewGroup) null);
                c17073j = new C17073j(convertView);
                convertView.setTag(c17073j);
            } else {
                c17073j = (C17073j) convertView.getTag();
            }
            m66137k(c17073j, (Group) getItem(position));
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
                convertView = this.f60832b.inflate(C8207R.layout.item_note, (ViewGroup) null);
            }
            NoteItem noteItem = (NoteItem) convertView;
            noteItem.setChoiceModel(false);
            noteItem.m74405g((Note) getItem(position), true);
            noteItem.f68819u.setVisibility(8);
            return convertView;
        }
        if (itemViewType == ItemType.CONTACT.ordinal()) {
            if (convertView == null) {
                convertView = this.f60832b.inflate(C24133R.layout.item_person, (ViewGroup) null);
            }
            m66133g((PersonItemView) convertView, (ContactPersonInfo) getItem(position));
            return convertView;
        }
        if (itemViewType == ItemType.MORE_SEPARATOR.ordinal()) {
            if (convertView == null) {
                convertView = this.f60832b.inflate(C8207R.layout.common_search_more, (ViewGroup) null);
                c17068e = new C17068e(convertView);
                convertView.setTag(c17068e);
            } else {
                c17068e = (C17068e) convertView.getTag();
            }
            m66139m(c17068e, (C10885g) getItem(position));
        }
        return convertView;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: j */
    public final void m66136j(C17074k holder, Resource resource, FolderInfo folder) {
        m66129c(holder.f60887d, folder.getLogopath(), C25727R.drawable.ic_chaoxing_default);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            holder.f60884a.setText(folder.getFolderName());
            holder.f60884a.setVisibility(0);
            return;
        }
        if (folder.getShareType() == 0) {
            holder.f60887d.setImageResource(C25727R.drawable.ic_folder_private);
        } else if (folder.getShareType() == 2) {
            holder.f60887d.setImageResource(C25727R.drawable.ic_folder_private_36dp);
        }
        holder.f60884a.setText(folder.getFolderName());
        holder.f60884a.setVisibility(0);
        holder.f60885b.setVisibility(8);
    }
}
