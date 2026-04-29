package com.chaoxing.mobile.course.p225ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.C10849w;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResMicroCourse;
import com.chaoxing.mobile.resource.ResNote;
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
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
@NBSInstrumented
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class TeacherResourcesEditAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    public Context f40551a;

    /* renamed from: b */
    public List<Resource> f40552b;

    /* renamed from: c */
    public InterfaceC11822c f40553c;

    /* renamed from: d */
    public boolean f40554d;

    /* renamed from: e */
    public boolean f40555e = true;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        RESOURCE,
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourcesEditAdapter$a */
    public class C11820a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f40556a;

        public C11820a(final Resource val$resource) {
            this.f40556a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (TeacherResourcesEditAdapter.this.f40553c != null) {
                TeacherResourcesEditAdapter.this.f40553c.mo45626b(isChecked, this.f40556a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourcesEditAdapter$b */
    public class ViewOnTouchListenerC11821b implements View.OnTouchListener {

        /* renamed from: a */
        public final /* synthetic */ C11823d f40558a;

        public ViewOnTouchListenerC11821b(final C11823d val$holder) {
            this.f40558a = val$holder;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View v11, MotionEvent event) {
            if (event.getAction() == 0 && TeacherResourcesEditAdapter.this.f40553c != null) {
                TeacherResourcesEditAdapter.this.f40553c.mo45627c(this.f40558a);
                return true;
            }
            return true;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourcesEditAdapter$c */
    public interface InterfaceC11822c {
        /* renamed from: a */
        boolean mo45625a(Resource resource);

        /* renamed from: b */
        void mo45626b(boolean selected, Resource resource);

        /* renamed from: c */
        void mo45627c(C11823d holder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.course.ui.TeacherResourcesEditAdapter$d */
    public static class C11823d extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public TextView f40560a;

        /* renamed from: b */
        public RelativeLayout f40561b;

        /* renamed from: c */
        public RelativeLayout f40562c;

        /* renamed from: d */
        public CheckBox f40563d;

        /* renamed from: e */
        public RoundedImageView f40564e;

        /* renamed from: f */
        public ImageView f40565f;

        /* renamed from: g */
        public TextView f40566g;

        /* renamed from: h */
        public TextView f40567h;

        /* renamed from: i */
        public ImageView f40568i;

        public C11823d(View convertView) {
            super(convertView);
            this.f40561b = (RelativeLayout) convertView.findViewById(C8207R.id.clickLayout);
            this.f40560a = (TextView) convertView.findViewById(C8207R.id.myCreateTv);
            this.f40563d = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            this.f40564e = (RoundedImageView) convertView.findViewById(C8207R.id.typeIv);
            this.f40565f = (ImageView) convertView.findViewById(C8207R.id.folderIv);
            this.f40566g = (TextView) convertView.findViewById(C8207R.id.nameTv);
            this.f40567h = (TextView) convertView.findViewById(C8207R.id.descTv);
            this.f40568i = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            this.f40562c = (RelativeLayout) convertView.findViewById(C8207R.id.notFolderLayout);
        }
    }

    /* renamed from: o */
    private boolean m45629o(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    /* renamed from: A */
    public final void m45630A(C11823d holder, Resource resource, ResWeb resWeb) {
        holder.f40566g.setText(resWeb.getResTitle());
        holder.f40566g.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String str = "";
        if (sourceConfig != null) {
            if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    str = "" + sourceConfig.getAuthor();
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    if (!C26117w.m106865q(str)) {
                        str = str + C3734b.f7400h;
                    }
                    str = str + sourceConfig.getMagname();
                }
            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    str = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    str = str + sourceConfig.getMagname() + ",";
                }
                if (!C26117w.m106865q(sourceConfig.getYear())) {
                    str = str + sourceConfig.getYear();
                }
                if (!C26117w.m106865q(sourceConfig.getIssue())) {
                    str = str + "(" + sourceConfig.getIssue() + ")";
                }
                if (!C26117w.m106865q(sourceConfig.getPage())) {
                    if (!C26117w.m106865q(str)) {
                        str = str + Constants.COLON_SEPARATOR;
                    }
                    str = str + sourceConfig.getPage() + C3734b.f7400h;
                }
            }
        }
        if (!C26117w.m106865q(str)) {
            holder.f40567h.setText(str);
            holder.f40567h.setVisibility(0);
        }
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f40564e, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: B */
    public final void m45631B(C11823d holder, final Resource resource) throws NumberFormatException {
        holder.f40563d.setOnCheckedChangeListener(null);
        holder.f40566g.setVisibility(8);
        holder.f40567h.setVisibility(8);
        InterfaceC11822c interfaceC11822c = this.f40553c;
        holder.f40563d.setChecked(interfaceC11822c != null ? interfaceC11822c.mo45625a(resource) : false);
        holder.f40563d.setEnabled(true);
        holder.f40563d.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f40563d.setOnCheckedChangeListener(new C11820a(resource));
        holder.f40568i.setVisibility(8);
        if (this.f40555e) {
            holder.f40568i.setVisibility(0);
            holder.f40568i.setOnTouchListener(new ViewOnTouchListenerC11821b(holder));
        }
        holder.f40564e.setVisibility(0);
        holder.f40565f.setVisibility(8);
        holder.f40560a.setVisibility(8);
        holder.f40562c.setVisibility(0);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof AppInfo) {
            m45637q(holder, resource, (AppInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof RssChannelInfo) {
            m45638r(holder, resource, (RssChannelInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof Clazz) {
            m45639s(holder, resource, (Clazz) objM82675A);
            return;
        }
        if (objM82675A instanceof Course) {
            m45640t(holder, resource, (Course) objM82675A);
            return;
        }
        if (objM82675A instanceof FolderInfo) {
            m45633D(holder, resource, (FolderInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResVideo) {
            m45646z(holder, resource, (ResVideo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResWeb) {
            m45630A(holder, resource, (ResWeb) objM82675A);
            return;
        }
        if (objM82675A instanceof Region) {
            m45642v(holder, resource, (Region) objM82675A);
            return;
        }
        if (objM82675A instanceof YunPan) {
            m45635F(holder, resource, (YunPan) objM82675A);
            return;
        }
        if (objM82675A instanceof ResTopic) {
            m45645y(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m45644x(holder, resource, (ResNote) objM82675A);
        } else if (objM82675A instanceof ResMicroCourse) {
            m45643w(holder, (ResMicroCourse) objM82675A);
        }
    }

    /* renamed from: C */
    public void m45632C(boolean sortable) {
        this.f40555e = sortable;
    }

    /* renamed from: D */
    public final void m45633D(C11823d holder, Resource resource, FolderInfo folder) {
        holder.f40562c.setVisibility(8);
        holder.f40565f.setVisibility(0);
        holder.f40566g.setText(folder.getFolderName());
        holder.f40566g.setVisibility(0);
        if (!this.f40554d) {
            holder.f40565f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
        } else if (!C26117w.m106867s(folder.getIsOpen()) && folder.getIsOpen().equals("-2")) {
            holder.f40567h.setVisibility(0);
            holder.f40565f.setImageResource(C8207R.drawable.ic_folder_private_30dp);
            holder.f40567h.setText(this.f40551a.getResources().getString(C8207R.string.bookCollections_Private));
        } else if (C26117w.m106867s(folder.getIsOpen()) || !folder.getIsOpen().equals("-1")) {
            holder.f40565f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
            holder.f40567h.setVisibility(0);
            holder.f40567h.setText(this.f40551a.getResources().getString(C8207R.string.topic_permissions));
        } else {
            holder.f40565f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
            holder.f40567h.setVisibility(0);
            holder.f40567h.setText(this.f40551a.getResources().getString(C8207R.string.share_to_teacher));
        }
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f40565f, C25727R.drawable.ic_chaoxing_default);
        }
    }

    /* renamed from: E */
    public void m45634E(boolean isTeacher) {
        this.f40554d = isTeacher;
    }

    /* renamed from: F */
    public final void m45635F(C11823d holder, Resource resource, YunPan yunPan) throws NumberFormatException {
        holder.f40566g.setText(resource.getDataName());
        holder.f40566g.setVisibility(0);
        if (!C26117w.m106867s(yunPan.getSize())) {
            holder.f40567h.setVisibility(0);
            if (m45629o(yunPan.getSize())) {
                double d11 = Double.parseDouble(yunPan.getSize());
                if (d11 != 0.0d) {
                    holder.f40567h.setText(C10849w.m41364a(d11));
                }
            } else {
                holder.f40567h.setText(yunPan.getSize());
            }
        }
        int iM39444F = C10355f0.m39444F(this.f40551a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f40551a, strM39434A, holder.f40564e, iM39444F);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f40552b.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int position) {
        return ItemType.RESOURCE.ordinal();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new C11823d(LayoutInflater.from(this.f40551a).inflate(C8207R.layout.item_teacher_batchedit_type_resource, (ViewGroup) null));
    }

    /* renamed from: s */
    public final void m45639s(C11823d holder, Resource resource, Clazz clazz) {
        holder.f40566g.setText(clazz.course.name);
        holder.f40566g.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f40567h.setText(str);
            holder.f40567h.setVisibility(0);
        }
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f40564e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: t */
    public final void m45640t(C11823d holder, Resource resource, Course course) {
        holder.f40566g.setText(course.name);
        holder.f40566g.setVisibility(0);
        holder.f40567h.setText(course.teacherfactor);
        holder.f40567h.setVisibility(0);
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f40564e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: u */
    public void m45641u(InterfaceC11822c onItemSelectedListener) {
        this.f40553c = onItemSelectedListener;
    }

    /* renamed from: v */
    public final void m45642v(C11823d holder, Resource resource, Region region) {
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f40564e, C25727R.drawable.ic_chaoxing_default);
        holder.f40566g.setVisibility(0);
        holder.f40566g.setText(region.getName());
    }

    /* renamed from: w */
    public final void m45643w(C11823d holder, ResMicroCourse microCourse) {
        holder.f40566g.setText(microCourse.getTitle());
        holder.f40567h.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f40567h.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                holder.f40567h.setVisibility(0);
            } else {
                holder.f40567h.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Context context = this.f40551a;
        String cover = microCourse.getCover();
        RoundedImageView roundedImageView = holder.f40564e;
        int i11 = C25727R.drawable.ic_resource_default;
        C26119y.m106944r(context, cover, roundedImageView, i11, i11);
    }

    /* renamed from: z */
    public final void m45646z(C11823d holder, Resource resource, ResVideo video) {
        holder.f40566g.setText(video.getTitle());
        holder.f40566g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f40566g.setVisibility(0);
        holder.f40567h.setText(video.getCreator());
        holder.f40567h.setVisibility(0);
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f40564e, C25727R.drawable.ic_chaoxing_default);
    }

    public TeacherResourcesEditAdapter(Context context, List<Resource> resourceList) {
        this.f40551a = context;
        this.f40552b = resourceList;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) throws NumberFormatException {
        NBSActionInstrumentation.setRowTagForList(holder, position);
        Resource resource = this.f40552b.get(position);
        if (holder instanceof C11823d) {
            m45631B((C11823d) holder, resource);
        }
    }

    /* renamed from: p */
    public void m45636p(View parent, int position) {
        if (getItemViewType(position) == ItemType.FOLDER.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        } else if (getItemViewType(position) == ItemType.RESOURCE.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        }
    }

    /* renamed from: q */
    public final void m45637q(C11823d holder, final Resource resource, AppInfo app) {
        if (!C26117w.m106867s(app.getName())) {
            holder.f40566g.setText(app.getName());
            holder.f40566g.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f40567h.setText(author);
                holder.f40567h.setVisibility(0);
            }
        } else if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f40567h.setText(unit);
                holder.f40567h.setVisibility(0);
            }
        }
        if (app.getOtherConfigs() != null && AccountManager.m97946E().m97969F().getPuid().equalsIgnoreCase(app.getOtherConfigs().m31654a())) {
            holder.f40560a.setVisibility(0);
            holder.f40564e.setVisibility(0);
            holder.f40562c.setVisibility(0);
        }
        int i11 = C8207R.drawable.resource_logo_default;
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(app.getCataId(), "100000001") || C26117w.m106852d(app.getCataId(), "100000006")) {
            i11 = C25727R.drawable.ic_chaoxing_default;
        }
        C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f40564e, i11);
    }

    /* renamed from: r */
    public final void m45638r(C11823d holder, Resource resource, RssChannelInfo channel) {
        holder.f40566g.setText(channel.getChannel());
        holder.f40566g.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f40566g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f40567h.setText(channel.getVideoOwner());
            holder.f40567h.setVisibility(0);
            C26119y.m106942q(this.f40551a, strM98171b, holder.f40564e, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f40566g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f40567h.setText("共" + channel.getEpisode() + "集");
            holder.f40567h.setVisibility(0);
            C26119y.m106942q(this.f40551a, strM98171b, holder.f40564e, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f40551a, strM98171b, holder.f40564e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: x */
    public final void m45644x(C11823d holder, Resource resource, ResNote resNote) {
        if (!C22766f.m91330a(resNote.getImgs())) {
            C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), holder.f40564e, C8207R.drawable.ic_resource_note_40dp);
        } else {
            holder.f40564e.setImageResource(C8207R.drawable.ic_resource_note_40dp);
        }
        holder.f40566g.setText(resNote.getTitle());
        holder.f40566g.setVisibility(0);
        if (!C26117w.m106867s(resNote.getCreaterName())) {
            holder.f40567h.setVisibility(0);
            holder.f40567h.setText(resNote.getCreaterName());
        } else {
            holder.f40567h.setVisibility(8);
        }
    }

    /* renamed from: y */
    public final void m45645y(C11823d holder, Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            C26119y.m106942q(this.f40551a, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), holder.f40564e, C25727R.drawable.ic_resource_topic_40dp);
        } else {
            holder.f40564e.setImageResource(C25727R.drawable.ic_resource_topic_40dp);
        }
        holder.f40566g.setText(resTopic.getTitle());
        holder.f40566g.setVisibility(0);
    }
}
