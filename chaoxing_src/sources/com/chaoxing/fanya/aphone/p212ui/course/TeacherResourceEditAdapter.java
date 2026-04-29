package com.chaoxing.fanya.aphone.p212ui.course;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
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
import com.fanzhou.widget.ViewSwipeListItem;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class TeacherResourceEditAdapter extends BaseAdapter {

    /* renamed from: a */
    public Context f23222a;

    /* renamed from: b */
    public List<Resource> f23223b;

    /* renamed from: c */
    public LayoutInflater f23224c;

    /* renamed from: d */
    public InterfaceC7314d f23225d;

    /* renamed from: e */
    public boolean f23226e;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ItemType {
        RESOURCE,
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$a */
    public class C7311a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f23227a;

        public C7311a(final Resource val$resource) {
            this.f23227a = val$resource;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            TeacherResourceEditAdapter.this.f23225d.m27150b(isChecked, this.f23227a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$b */
    public static class C7312b {

        /* renamed from: a */
        public RelativeLayout f23229a;

        /* renamed from: b */
        public CheckBox f23230b;

        /* renamed from: c */
        public ImageView f23231c;

        /* renamed from: d */
        public TextView f23232d;

        /* renamed from: e */
        public ImageView f23233e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$c */
    public interface InterfaceC7313c {
        /* renamed from: f */
        void m27144f(Resource resource);

        /* renamed from: p */
        void m27145p(Resource resource);

        /* renamed from: q */
        void m27146q(Resource resource);

        /* renamed from: r */
        boolean m27147r(Resource resource);

        /* renamed from: s */
        boolean m27148s(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$d */
    public interface InterfaceC7314d {
        /* renamed from: a */
        boolean m27149a(Resource resource);

        /* renamed from: b */
        void m27150b(boolean selected, Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$e */
    public interface InterfaceC7315e {
        /* renamed from: a */
        boolean m27151a(Resource resource);

        /* renamed from: k */
        void m27152k(Resource resource);

        /* renamed from: l */
        void m27153l(Resource resource);

        /* renamed from: m */
        void m27154m(Resource resource);

        /* renamed from: n */
        boolean m27155n(Resource resource);

        /* renamed from: o */
        boolean m27156o(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.ui.course.TeacherResourceEditAdapter$f */
    public static class C7316f {

        /* renamed from: a */
        public TextView f23234a;

        /* renamed from: b */
        public RelativeLayout f23235b;

        /* renamed from: c */
        public RelativeLayout f23236c;

        /* renamed from: d */
        public CheckBox f23237d;

        /* renamed from: e */
        public RoundedImageView f23238e;

        /* renamed from: f */
        public ImageView f23239f;

        /* renamed from: g */
        public TextView f23240g;

        /* renamed from: h */
        public TextView f23241h;

        /* renamed from: i */
        public ImageView f23242i;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f23223b.get(position);
    }

    /* renamed from: c */
    public final View m27125c(int position, View convertView) throws NumberFormatException {
        C7316f c7316f;
        if (convertView == null) {
            convertView = this.f23224c.inflate(C8207R.layout.item_teacher_batchedit_type_resource, (ViewGroup) null);
            c7316f = new C7316f();
            c7316f.f23235b = (RelativeLayout) convertView.findViewById(C8207R.id.clickLayout);
            c7316f.f23234a = (TextView) convertView.findViewById(C8207R.id.myCreateTv);
            c7316f.f23237d = (CheckBox) convertView.findViewById(C8207R.id.cb_selector);
            c7316f.f23238e = (RoundedImageView) convertView.findViewById(C8207R.id.typeIv);
            c7316f.f23239f = (ImageView) convertView.findViewById(C8207R.id.folderIv);
            c7316f.f23240g = (TextView) convertView.findViewById(C8207R.id.nameTv);
            c7316f.f23241h = (TextView) convertView.findViewById(C8207R.id.descTv);
            c7316f.f23242i = (ImageView) convertView.findViewById(C8207R.id.iv_sort);
            c7316f.f23236c = (RelativeLayout) convertView.findViewById(C8207R.id.notFolderLayout);
            convertView.setTag(c7316f);
        } else {
            c7316f = (C7316f) convertView.getTag();
        }
        m27139q(c7316f, getItem(position));
        return convertView;
    }

    /* renamed from: d */
    public final boolean m27126d(String str) {
        return Pattern.compile("[0-9]*").matcher(str).matches();
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f23223b.size();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return ItemType.RESOURCE.ordinal();
    }

    /* renamed from: h */
    public final void m27130h(C7316f holder, Resource resource, Clazz clazz) {
        holder.f23240g.setText(clazz.course.name);
        holder.f23240g.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f23241h.setText(str);
            holder.f23241h.setVisibility(0);
        }
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f23238e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: i */
    public final void m27131i(C7316f holder, Resource resource, Course course) {
        holder.f23240g.setText(course.name);
        holder.f23240g.setVisibility(0);
        holder.f23241h.setText(course.teacherfactor);
        holder.f23241h.setVisibility(0);
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f23238e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: j */
    public void m27132j(InterfaceC7314d onItemSelectedListener) {
        this.f23225d = onItemSelectedListener;
    }

    /* renamed from: k */
    public final void m27133k(C7316f holder, Resource resource, Region region) {
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f23238e, C25727R.drawable.ic_chaoxing_default);
        holder.f23240g.setVisibility(0);
        holder.f23240g.setText(region.getName());
    }

    /* renamed from: l */
    public final void m27134l(C7316f holder, ResMicroCourse microCourse) {
        holder.f23240g.setText(microCourse.getTitle());
        holder.f23241h.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f23241h.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                holder.f23241h.setVisibility(0);
            } else {
                holder.f23241h.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        Context context = this.f23222a;
        String cover = microCourse.getCover();
        RoundedImageView roundedImageView = holder.f23238e;
        int i11 = C25727R.drawable.ic_resource_default;
        C26119y.m106944r(context, cover, roundedImageView, i11, i11);
    }

    /* renamed from: o */
    public final void m27137o(C7316f holder, Resource resource, ResVideo video) {
        holder.f23240g.setText(video.getTitle());
        holder.f23240g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f23240g.setVisibility(0);
        holder.f23241h.setText(video.getCreator());
        holder.f23241h.setVisibility(0);
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f23238e, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: p */
    public final void m27138p(C7316f holder, Resource resource, ResWeb resWeb) {
        holder.f23240g.setText(resWeb.getResTitle());
        holder.f23240g.setVisibility(0);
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
            holder.f23241h.setText(str);
            holder.f23241h.setVisibility(0);
        }
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f23238e, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: q */
    public final void m27139q(C7316f holder, final Resource resource) throws NumberFormatException {
        holder.f23237d.setOnCheckedChangeListener(null);
        holder.f23240g.setVisibility(8);
        holder.f23241h.setVisibility(8);
        holder.f23237d.setChecked(this.f23225d.m27149a(resource));
        holder.f23237d.setEnabled(true);
        holder.f23237d.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        holder.f23237d.setOnCheckedChangeListener(new C7311a(resource));
        holder.f23238e.setVisibility(0);
        holder.f23239f.setVisibility(8);
        holder.f23234a.setVisibility(8);
        holder.f23236c.setVisibility(0);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof AppInfo) {
            m27128f(holder, resource, (AppInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof RssChannelInfo) {
            m27129g(holder, resource, (RssChannelInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof Clazz) {
            m27130h(holder, resource, (Clazz) objM82675A);
            return;
        }
        if (objM82675A instanceof Course) {
            m27131i(holder, resource, (Course) objM82675A);
            return;
        }
        if (objM82675A instanceof FolderInfo) {
            m27141s(holder, resource, (FolderInfo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResVideo) {
            m27137o(holder, resource, (ResVideo) objM82675A);
            return;
        }
        if (objM82675A instanceof ResWeb) {
            m27138p(holder, resource, (ResWeb) objM82675A);
            return;
        }
        if (objM82675A instanceof Region) {
            m27133k(holder, resource, (Region) objM82675A);
            return;
        }
        if (objM82675A instanceof YunPan) {
            m27143u(holder, resource, (YunPan) objM82675A);
            return;
        }
        if (objM82675A instanceof ResTopic) {
            m27136n(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m27135m(holder, resource, (ResNote) objM82675A);
        } else if (objM82675A instanceof ResMicroCourse) {
            m27134l(holder, (ResMicroCourse) objM82675A);
        }
    }

    /* renamed from: r */
    public final void m27140r(View view, boolean b11) {
        if (ViewSwipeListItem.class.isInstance(view)) {
            ((ViewSwipeListItem) view).setSlideable(b11);
        }
    }

    /* renamed from: s */
    public final void m27141s(C7316f holder, Resource resource, FolderInfo folder) {
        holder.f23236c.setVisibility(8);
        holder.f23239f.setVisibility(0);
        holder.f23240g.setText(folder.getFolderName());
        holder.f23240g.setVisibility(0);
        if (!this.f23226e) {
            holder.f23239f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
        } else if (!C26117w.m106867s(folder.getIsOpen()) && folder.getIsOpen().equals("-2")) {
            holder.f23241h.setVisibility(0);
            holder.f23239f.setImageResource(C8207R.drawable.ic_folder_private_30dp);
            holder.f23241h.setText(this.f23222a.getResources().getString(C8207R.string.bookCollections_Private));
        } else if (C26117w.m106867s(folder.getIsOpen()) || !folder.getIsOpen().equals("-1")) {
            holder.f23239f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
            holder.f23241h.setVisibility(0);
            holder.f23241h.setText(this.f23222a.getResources().getString(C8207R.string.topic_permissions));
        } else {
            holder.f23239f.setImageResource(C8207R.drawable.ic_folder_public_30dp);
            holder.f23241h.setVisibility(0);
            holder.f23241h.setText(this.f23222a.getResources().getString(C8207R.string.share_to_teacher));
        }
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f23239f, C25727R.drawable.ic_chaoxing_default);
        }
    }

    /* renamed from: t */
    public void m27142t(boolean isTeacher) {
        this.f23226e = isTeacher;
    }

    /* renamed from: u */
    public final void m27143u(C7316f holder, Resource resource, YunPan yunPan) throws NumberFormatException {
        holder.f23240g.setText(resource.getDataName());
        holder.f23240g.setVisibility(0);
        if (!C26117w.m106867s(yunPan.getSize())) {
            holder.f23241h.setVisibility(0);
            if (m27126d(yunPan.getSize())) {
                double d11 = Double.parseDouble(yunPan.getSize());
                if (d11 != 0.0d) {
                    holder.f23241h.setText(C10849w.m41364a(d11));
                }
            } else {
                holder.f23241h.setText(yunPan.getSize());
            }
        }
        int iM39444F = C10355f0.m39444F(this.f23222a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        C26119y.m106942q(this.f23222a, strM39434A, holder.f23238e, iM39444F);
    }

    public TeacherResourceEditAdapter(Context context, List<Resource> resourceList) {
        this.f23222a = context;
        this.f23223b = resourceList;
        this.f23224c = LayoutInflater.from(context);
    }

    /* renamed from: e */
    public void m27127e(View parent, int position) {
        if (getItemViewType(position) == ItemType.FOLDER.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        } else if (getItemViewType(position) == ItemType.RESOURCE.ordinal()) {
            ((CheckBox) parent.findViewById(C8207R.id.cb_selector)).setChecked(!r3.isChecked());
        }
    }

    /* renamed from: f */
    public final void m27128f(C7316f holder, final Resource resource, AppInfo app) {
        if (!C26117w.m106867s(app.getName())) {
            holder.f23240g.setText(app.getName());
            holder.f23240g.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f23241h.setText(author);
                holder.f23241h.setVisibility(0);
            }
        } else if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f23241h.setText(unit);
                holder.f23241h.setVisibility(0);
            }
        }
        if (app.getOtherConfigs() != null && AccountManager.m97946E().m97969F().getPuid().equalsIgnoreCase(app.getOtherConfigs().m31654a())) {
            holder.f23234a.setVisibility(0);
            holder.f23238e.setVisibility(0);
            holder.f23236c.setVisibility(0);
        }
        int i11 = C8207R.drawable.resource_logo_default;
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(app.getCataId(), "100000001") || C26117w.m106852d(app.getCataId(), "100000006")) {
            i11 = C25727R.drawable.ic_chaoxing_default;
        }
        C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f23238e, i11);
    }

    /* renamed from: g */
    public final void m27129g(C7316f holder, Resource resource, RssChannelInfo channel) {
        holder.f23240g.setText(channel.getChannel());
        holder.f23240g.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f23240g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f23241h.setText(channel.getVideoOwner());
            holder.f23241h.setVisibility(0);
            C26119y.m106942q(this.f23222a, strM98171b, holder.f23238e, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f23240g.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f23241h.setText("共" + channel.getEpisode() + "集");
            holder.f23241h.setVisibility(0);
            C26119y.m106942q(this.f23222a, strM98171b, holder.f23238e, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f23222a, strM98171b, holder.f23238e, C25727R.drawable.ic_chaoxing_default);
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        return m27125c(position, convertView);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ItemType.values().length;
    }

    /* renamed from: m */
    public final void m27135m(C7316f holder, Resource resource, ResNote resNote) {
        if (!C22766f.m91330a(resNote.getImgs())) {
            C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), holder.f23238e, C8207R.drawable.ic_resource_note_40dp);
        } else {
            holder.f23238e.setImageResource(C8207R.drawable.ic_resource_note_40dp);
        }
        holder.f23240g.setText(resNote.getTitle());
        holder.f23240g.setVisibility(0);
        if (!C26117w.m106867s(resNote.getCreaterName())) {
            holder.f23241h.setVisibility(0);
            holder.f23241h.setText(resNote.getCreaterName());
        } else {
            holder.f23241h.setVisibility(8);
        }
    }

    /* renamed from: n */
    public final void m27136n(C7316f holder, Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            C26119y.m106942q(this.f23222a, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), holder.f23238e, C25727R.drawable.ic_resource_topic_40dp);
        } else {
            holder.f23238e.setImageResource(C25727R.drawable.ic_resource_topic_40dp);
        }
        holder.f23240g.setText(resTopic.getTitle());
        holder.f23240g.setVisibility(0);
    }
}
