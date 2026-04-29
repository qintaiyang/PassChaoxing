package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.resource.C21081a0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResLive;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResNotice;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.util.C22766f;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import ie.C33960f;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class CourseResourceDataAdapter extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    public Context f22451a;

    /* renamed from: b */
    public List<Resource> f22452b;

    /* renamed from: c */
    public boolean f22453c;

    /* renamed from: d */
    public boolean f22454d = false;

    /* renamed from: e */
    public InterfaceC7095f f22455e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ViewType {
        TYPE_FOLDER,
        TYPE_RESOURCE
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$a */
    public class ViewOnClickListenerC7090a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f22456a;

        public ViewOnClickListenerC7090a(final Resource val$resource) {
            this.f22456a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            if (CourseResourceDataAdapter.this.f22455e != null) {
                CourseResourceDataAdapter.this.f22455e.mo26250b(this.f22456a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$b */
    public class C7091b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f22458a;

        public C7091b(final Resource val$resource) {
            this.f22458a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseResourceDataAdapter.this.f22455e.mo26251c(isChecked, this.f22458a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$c */
    public class C7092c implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f22460a;

        public C7092c(final Resource val$resource) {
            this.f22460a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            CourseResourceDataAdapter.this.f22455e.mo26251c(isChecked, this.f22460a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$d */
    public class C7093d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f22462a;

        /* renamed from: b */
        public TextView f22463b;

        /* renamed from: c */
        public TextView f22464c;

        /* renamed from: d */
        public ImageView f22465d;

        /* renamed from: e */
        public CheckBox f22466e;

        public /* synthetic */ C7093d(CourseResourceDataAdapter courseResourceDataAdapter, View view, ViewOnClickListenerC7090a viewOnClickListenerC7090a) {
            this(view);
        }

        public C7093d(View itemView) {
            super(itemView);
            this.f22462a = (TextView) itemView.findViewById(C8207R.id.nameTv);
            this.f22465d = (ImageView) itemView.findViewById(C8207R.id.folderIv);
            this.f22463b = (TextView) itemView.findViewById(C8207R.id.descTv1);
            this.f22464c = (TextView) itemView.findViewById(C8207R.id.descTv2);
            this.f22466e = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$e */
    public class C7094e extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f22468a;

        /* renamed from: b */
        public TextView f22469b;

        /* renamed from: c */
        public RoundedImageView f22470c;

        /* renamed from: d */
        public TextView f22471d;

        /* renamed from: e */
        public TextView f22472e;

        /* renamed from: f */
        public CheckBox f22473f;

        public /* synthetic */ C7094e(CourseResourceDataAdapter courseResourceDataAdapter, View view, ViewOnClickListenerC7090a viewOnClickListenerC7090a) {
            this(view);
        }

        public C7094e(View itemView) {
            super(itemView);
            this.f22468a = (TextView) itemView.findViewById(C8207R.id.nameTv);
            this.f22469b = (TextView) itemView.findViewById(C8207R.id.descTv);
            this.f22470c = (RoundedImageView) itemView.findViewById(C8207R.id.typeIv);
            this.f22471d = (TextView) itemView.findViewById(C8207R.id.myCreateTv);
            this.f22472e = (TextView) itemView.findViewById(C8207R.id.tv_related);
            this.f22473f = (CheckBox) itemView.findViewById(C8207R.id.cb_selector);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.CourseResourceDataAdapter$f */
    public interface InterfaceC7095f {
        /* renamed from: a */
        boolean mo26249a(Resource resource);

        /* renamed from: b */
        void mo26250b(Resource resource);

        /* renamed from: c */
        void mo26251c(boolean isChecked, Resource resource);
    }

    /* renamed from: A */
    public final void m26212A(C7093d holder, Resource resource, FolderInfo folderInfo) {
        if (!this.f22454d) {
            holder.f22466e.setVisibility(8);
            return;
        }
        holder.f22466e.setVisibility(8);
        InterfaceC7095f interfaceC7095f = this.f22455e;
        if (interfaceC7095f != null) {
            boolean zMo26249a = interfaceC7095f.mo26249a(resource);
            holder.f22466e.setEnabled(true);
            holder.f22466e.setChecked(zMo26249a);
            holder.f22466e.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            holder.f22466e.setOnCheckedChangeListener(new C7091b(resource));
        }
    }

    /* renamed from: B */
    public final void m26213B(C7094e holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f22451a, resNotice.getLogo(), holder.f22470c, C25727R.drawable.ic_resource_default);
        String title = resNotice.getTitle();
        if (C33960f.m137127c(title)) {
            if (resNotice.getSourceType() == 0) {
                title = "未命名的通知";
            } else if (resNotice.getSourceType() == 1000) {
                title = "未命名的站内信涵";
            }
        }
        holder.f22468a.setText(title);
        holder.f22468a.setVisibility(0);
        holder.f22469b.setText(resNotice.getCreaterName());
        holder.f22469b.setVisibility(0);
    }

    /* renamed from: C */
    public void m26214C(InterfaceC7095f itemClickListener) {
        this.f22455e = itemClickListener;
    }

    /* renamed from: E */
    public final void m26216E(C7094e resourceHolder, Resource resource, ResLive resLive) {
        Context context = this.f22451a;
        RoundedImageView roundedImageView = resourceHolder.f22470c;
        int i11 = C8207R.drawable.ic_resource_live;
        C26119y.m106944r(context, "", roundedImageView, i11, i11);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        resourceHolder.f22468a.setText(title);
        resourceHolder.f22468a.setVisibility(0);
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            resourceHolder.f22469b.setVisibility(8);
        } else {
            resourceHolder.f22469b.setText(subTitle);
            resourceHolder.f22469b.setVisibility(0);
        }
    }

    /* renamed from: L */
    public void m26223L(boolean select) {
        this.f22454d = select;
    }

    /* renamed from: N */
    public void m26225N(boolean isTeacher) {
        this.f22453c = isTeacher;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f22452b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        String cataid = this.f22452b.get(position).getCataid();
        return (C26117w.m106867s(cataid) || !cataid.equalsIgnoreCase("100000017")) ? ViewType.TYPE_RESOURCE.ordinal() : ViewType.TYPE_FOLDER.ordinal();
    }

    /* renamed from: o */
    public String m26227o(int position) {
        return this.f22452b.get(position).getDataId();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        ViewOnClickListenerC7090a viewOnClickListenerC7090a = null;
        if (viewType == ViewType.TYPE_FOLDER.ordinal()) {
            return new C7093d(this, LayoutInflater.from(this.f22451a).inflate(C8207R.layout.item_student_course_data_type_folder, parent, false), viewOnClickListenerC7090a);
        }
        if (viewType == ViewType.TYPE_RESOURCE.ordinal()) {
            return new C7094e(this, LayoutInflater.from(this.f22451a).inflate(C8207R.layout.item_student_course_data_type_resource, parent, false), viewOnClickListenerC7090a);
        }
        return null;
    }

    /* renamed from: p */
    public String m26228p(int position) {
        return this.f22452b.get(position).getDataName();
    }

    /* renamed from: q */
    public long m26229q(int position) {
        return ((FolderInfo) ResourceClassBridge.m82675A(this.f22452b.get(position))).getCfid();
    }

    /* renamed from: r */
    public String m26230r(int position) {
        return ((FolderInfo) ResourceClassBridge.m82675A(this.f22452b.get(position))).getIsOpen();
    }

    /* renamed from: s */
    public Resource m26231s(int position) {
        List<Resource> list = this.f22452b;
        if (list == null) {
            return null;
        }
        return list.get(position);
    }

    /* renamed from: t */
    public boolean m26232t(int position) {
        return this.f22452b.get(position).getCataid().equalsIgnoreCase("100000017");
    }

    /* renamed from: u */
    public final boolean m26233u(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    public CourseResourceDataAdapter(Context context, List<Resource> resourceData) {
        this.f22451a = context;
        this.f22452b = resourceData;
    }

    /* renamed from: D */
    public final void m26215D(C7094e resourceHolder, Region region, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        resourceHolder.f22469b.setVisibility(0);
        resourceHolder.f22469b.setText(region.getName());
        C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), resourceHolder.f22470c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: F */
    public final void m26217F(C7094e resourceHolder, ResMicroCourse microCourse, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        resourceHolder.f22469b.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                resourceHolder.f22469b.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                resourceHolder.f22469b.setVisibility(0);
            } else {
                resourceHolder.f22469b.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Context context = this.f22451a;
        String cover = microCourse.getCover();
        RoundedImageView roundedImageView = resourceHolder.f22470c;
        int i11 = C25727R.drawable.ic_resource_default;
        C26119y.m106944r(context, cover, roundedImageView, i11, i11);
    }

    /* renamed from: G */
    public final void m26218G(C7094e resourceHolder, ResNote resNote, Resource resource) {
        if (!C26117w.m106867s(resNote.getTitle())) {
            resourceHolder.f22468a.setText(resNote.getTitle());
        }
        if (!C26117w.m106867s(resource.getDataName())) {
            resourceHolder.f22468a.setText(resource.getDataName());
        }
        if (!C26117w.m106867s(resNote.getCreaterName())) {
            resourceHolder.f22469b.setVisibility(0);
            resourceHolder.f22469b.setText(resNote.getCreaterName());
        } else {
            resourceHolder.f22469b.setVisibility(8);
        }
        if (!C22766f.m91330a(resNote.getImgs())) {
            C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), resourceHolder.f22470c, C8207R.drawable.ic_resource_note_40dp);
        } else {
            resourceHolder.f22470c.setImageResource(C8207R.drawable.ic_resource_note_40dp);
        }
    }

    /* renamed from: H */
    public final void m26219H(C7094e resourceHolder, ResTopic resTopic, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), resourceHolder.f22470c, C25727R.drawable.ic_resource_topic_40dp);
        } else {
            resourceHolder.f22470c.setImageResource(C25727R.drawable.ic_resource_topic_40dp);
        }
    }

    /* renamed from: I */
    public final void m26220I(C7094e resourceHolder, ResVideo resVideo, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        resourceHolder.f22469b.setVisibility(0);
        resourceHolder.f22469b.setText(resVideo.getCreator());
        ComponentCallbacks2C5403c.m17354E(this.f22451a).load(resVideo.getImgUrl()).m17547m1(resourceHolder.f22470c);
    }

    /* renamed from: J */
    public final void m26221J(C7094e resourceHolder, ResWeb resWeb, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        resourceHolder.f22469b.setVisibility(8);
        C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), resourceHolder.f22470c, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: K */
    public final void m26222K(C7094e holder, Resource resource) {
        holder.f22473f.setOnCheckedChangeListener(null);
        if (this.f22454d) {
            holder.f22473f.setVisibility(0);
            InterfaceC7095f interfaceC7095f = this.f22455e;
            if (interfaceC7095f != null) {
                boolean zMo26249a = interfaceC7095f.mo26249a(resource);
                holder.f22473f.setEnabled(true);
                holder.f22473f.setChecked(zMo26249a);
                holder.f22473f.setButtonDrawable(C25727R.drawable.checkbox_group_member);
                holder.f22473f.setOnCheckedChangeListener(new C7092c(resource));
                return;
            }
            return;
        }
        holder.f22473f.setVisibility(8);
    }

    /* renamed from: M */
    public final void m26224M(C7094e resourceHolder, FolderInfo folderInfo) {
        resourceHolder.f22468a.setText(folderInfo.getFolderName());
        ComponentCallbacks2C5403c.m17354E(this.f22451a).load(folderInfo.getLogopath()).m17547m1(resourceHolder.f22470c);
    }

    /* renamed from: O */
    public final void m26226O(C7094e resourceHolder, YunPan yunPan, Resource resource) throws NumberFormatException {
        resourceHolder.f22468a.setText(resource.getDataName());
        if (!C26117w.m106867s(yunPan.getSize())) {
            resourceHolder.f22469b.setVisibility(0);
            if (m26233u(yunPan.getSize())) {
                double d11 = Double.parseDouble(yunPan.getSize());
                if (d11 != 0.0d) {
                    resourceHolder.f22469b.setText(C10849w.m41364a(d11));
                }
            } else {
                resourceHolder.f22469b.setText(yunPan.getSize());
            }
        }
        int iM39444F = C10355f0.m39444F(this.f22451a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f22451a, strM39434A, resourceHolder.f22470c, iM39444F);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) throws NumberFormatException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        if (holder instanceof C7093d) {
            C7093d c7093d = (C7093d) holder;
            Resource resource = this.f22452b.get(position);
            FolderInfo folderInfoM83141a = C21081a0.m83141a(resource);
            c7093d.f22462a.setText(folderInfoM83141a.getFolderName());
            c7093d.f22463b.setVisibility(8);
            c7093d.f22464c.setVisibility(8);
            if (!C26117w.m106867s(folderInfoM83141a.getIsOpen()) && folderInfoM83141a.getIsOpen().equals("-2")) {
                c7093d.f22465d.setImageResource(C25727R.drawable.ic_folder_private);
            } else if (C26117w.m106867s(folderInfoM83141a.getIsOpen()) || folderInfoM83141a.getIsOpen().equals("-1")) {
                c7093d.f22465d.setImageResource(C25727R.drawable.ic_cloud_share_folder);
            } else {
                c7093d.f22465d.setImageResource(C25727R.drawable.ic_cloud_share_folder);
            }
            if (C26117w.m106867s(folderInfoM83141a.getMergeNameStr())) {
                if (folderInfoM83141a.getTeacherTeamNameStr() != null) {
                    c7093d.f22463b.setVisibility(0);
                    c7093d.f22463b.setText(this.f22451a.getResources().getString(C8207R.string.course_resource_teacher_can_see) + folderInfoM83141a.getTeacherTeamNameStr());
                }
                if (folderInfoM83141a.getClazzNameStr() != null) {
                    c7093d.f22464c.setVisibility(0);
                    c7093d.f22464c.setText(this.f22451a.getResources().getString(C8207R.string.course_resource_class_can_see) + folderInfoM83141a.getClazzNameStr());
                }
            } else {
                c7093d.f22463b.setVisibility(0);
                c7093d.f22463b.setText(folderInfoM83141a.getMergeNameStr());
            }
            m26212A(c7093d, resource, folderInfoM83141a);
            return;
        }
        if (holder instanceof C7094e) {
            C7094e c7094e = (C7094e) holder;
            m26234v(c7094e);
            Resource resource2 = this.f22452b.get(position);
            if (!C26117w.m106867s(resource2.getCataid())) {
                c7094e.f22471d.setVisibility(8);
                Object objM82675A = ResourceClassBridge.m82675A(resource2);
                if (objM82675A instanceof ResWeb) {
                    m26221J(c7094e, (ResWeb) objM82675A, resource2);
                } else if (objM82675A instanceof AppInfo) {
                    m26235w(c7094e, (AppInfo) objM82675A, resource2);
                } else if (objM82675A instanceof RssChannelInfo) {
                    m26236x(c7094e, resource2, (RssChannelInfo) objM82675A);
                } else if (objM82675A instanceof Clazz) {
                    m26237y(c7094e, (Clazz) objM82675A, resource2);
                } else if (objM82675A instanceof Course) {
                    m26238z(c7094e, (Course) objM82675A, resource2);
                } else if (objM82675A instanceof ResVideo) {
                    m26220I(c7094e, (ResVideo) objM82675A, resource2);
                } else if (objM82675A instanceof Region) {
                    m26215D(c7094e, (Region) objM82675A, resource2);
                } else if (objM82675A instanceof YunPan) {
                    m26226O(c7094e, (YunPan) objM82675A, resource2);
                } else if (objM82675A instanceof ResTopic) {
                    m26219H(c7094e, (ResTopic) objM82675A, resource2);
                } else if (objM82675A instanceof ResNote) {
                    m26218G(c7094e, (ResNote) objM82675A, resource2);
                } else if (objM82675A instanceof ResMicroCourse) {
                    m26217F(c7094e, (ResMicroCourse) objM82675A, resource2);
                } else if (objM82675A instanceof ResNotice) {
                    m26213B(c7094e, resource2, (ResNotice) objM82675A);
                } else if (objM82675A instanceof ResLive) {
                    m26216E(c7094e, resource2, (ResLive) objM82675A);
                } else {
                    Context context = this.f22451a;
                    RoundedImageView roundedImageView = c7094e.f22470c;
                    int i11 = C25727R.drawable.ic_resource_default;
                    C26119y.m106944r(context, "", roundedImageView, i11, i11);
                }
                if (C26117w.m106852d(resource2.getCataid(), "100000001")) {
                    c7094e.f22472e.setVisibility(0);
                    c7094e.f22472e.setOnClickListener(new ViewOnClickListenerC7090a(resource2));
                } else {
                    c7094e.f22472e.setVisibility(8);
                }
                m26222K(c7094e, resource2);
            }
        }
    }

    /* renamed from: v */
    public final void m26234v(C7094e holder) {
        holder.f22468a.setText("");
        holder.f22469b.setVisibility(8);
        holder.f22469b.setText("");
        holder.f22470c.setImageResource(C25727R.drawable.ic_resource_default);
    }

    /* renamed from: w */
    public final void m26235w(C7094e resourceHolder, AppInfo appInfo, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        resourceHolder.f22469b.setVisibility(0);
        resourceHolder.f22469b.setText(appInfo.getAuthor());
        if (appInfo.getOtherConfigs() != null && AccountManager.m97946E().m97969F().getPuid().equalsIgnoreCase(appInfo.getOtherConfigs().m31654a())) {
            resourceHolder.f22471d.setVisibility(0);
        } else {
            resourceHolder.f22471d.setVisibility(8);
        }
        int i11 = C8207R.drawable.resource_logo_default;
        if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(appInfo.getCataId(), "100000001") || C26117w.m106852d(appInfo.getCataId(), "100000006")) {
            i11 = C25727R.drawable.ic_chaoxing_default;
        }
        C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(appInfo.getLogoUrl()).m98180k(120).m98171b(), resourceHolder.f22470c, i11);
    }

    /* renamed from: x */
    public final void m26236x(C7094e holder, Resource resource, RssChannelInfo channel) {
        holder.f22468a.setText(resource.getDataName());
        holder.f22469b.setVisibility(0);
        holder.f22469b.setText(channel.getCataName());
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f22468a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f22469b.setText(channel.getVideoOwner());
            holder.f22469b.setVisibility(0);
            C26119y.m106942q(this.f22451a, strM98171b, holder.f22470c, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f22468a.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f22469b.setText("共" + channel.getEpisode() + "集");
            holder.f22469b.setVisibility(0);
            C26119y.m106942q(this.f22451a, strM98171b, holder.f22470c, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f22451a, strM98171b, holder.f22470c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: y */
    public final void m26237y(C7094e resourceHolder, Clazz clazz, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), resourceHolder.f22470c, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: z */
    public final void m26238z(C7094e resourceHolder, Course course, Resource resource) {
        resourceHolder.f22468a.setText(resource.getDataName());
        C26119y.m106942q(this.f22451a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), resourceHolder.f22470c, C25727R.drawable.ic_chaoxing_default);
    }
}
