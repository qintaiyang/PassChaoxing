package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.android.widget.C6518a;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.note.NoteBook;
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
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.image.loader.C25836a;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class ResourceSelectorAdapter extends BaseAdapter {

    /* renamed from: i */
    public static int f79039i = 0;

    /* renamed from: j */
    public static final int f79040j = 1;

    /* renamed from: k */
    public static final int f79041k = 2;

    /* renamed from: l */
    public static final int f79042l = 0;

    /* renamed from: m */
    public static final int f79043m = 1;

    /* renamed from: n */
    public static final int f79044n = 2;

    /* renamed from: a */
    public boolean f79045a;

    /* renamed from: b */
    public boolean f79046b;

    /* renamed from: c */
    public Context f79047c;

    /* renamed from: d */
    public List<Resource> f79048d;

    /* renamed from: e */
    public LayoutInflater f79049e;

    /* renamed from: f */
    public C25836a f79050f = C25836a.m105597h();

    /* renamed from: g */
    public InterfaceC21510f f79051g;

    /* renamed from: h */
    public InterfaceC21509e f79052h;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public enum ITEM_TYPES {
        RESOURCE,
        FOLDER
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$a */
    public class C21505a implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79053a;

        /* renamed from: b */
        public final /* synthetic */ C21508d f79054b;

        public C21505a(final Resource val$resource, final C21508d val$holder) {
            this.f79053a = val$resource;
            this.f79054b = val$holder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (!checked) {
                ResourceSelectorAdapter.this.f79051g.mo84844b(checked, this.f79053a);
                return;
            }
            int iMo84846d = ResourceSelectorAdapter.this.f79051g.mo84846d(1);
            if (iMo84846d == 0) {
                ResourceSelectorAdapter.this.f79051g.mo84844b(checked, this.f79053a);
                return;
            }
            if (iMo84846d == 1) {
                C6518a.m23606k(ResourceSelectorAdapter.this.f79047c, "最多只能选" + ResourceSelectorAdapter.this.f79051g.getMaxCount() + "个资源哦！").m23623s();
                ResourceSelectorAdapter.this.m84828p(this.f79054b, this.f79053a);
                return;
            }
            if (iMo84846d != 2) {
                ResourceSelectorAdapter.this.f79051g.mo84844b(checked, this.f79053a);
                return;
            }
            C6518a.m23606k(ResourceSelectorAdapter.this.f79047c, "最多只能选" + ResourceSelectorAdapter.this.f79051g.mo84845c() + "个文件夹哦！").m23623s();
            ResourceSelectorAdapter.this.m84828p(this.f79054b, this.f79053a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$b */
    public class C21506b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79056a;

        /* renamed from: b */
        public final /* synthetic */ C21511g f79057b;

        public C21506b(final Resource val$resource, final C21511g val$holder) {
            this.f79056a = val$resource;
            this.f79057b = val$holder;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean checked) {
            if (!checked) {
                ResourceSelectorAdapter.this.f79051g.mo84844b(checked, this.f79056a);
                return;
            }
            if (ResourceSelectorAdapter.this.f79051g.mo84846d(2) == 0) {
                ResourceSelectorAdapter.this.f79051g.mo84844b(checked, this.f79056a);
                return;
            }
            C6518a.m23606k(ResourceSelectorAdapter.this.f79047c, "最多只能选" + ResourceSelectorAdapter.this.f79051g.getMaxCount() + "个资源哦！").m23623s();
            ResourceSelectorAdapter.this.m84813B(this.f79057b, this.f79056a);
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$c */
    public class ViewOnClickListenerC21507c implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79059a;

        public ViewOnClickListenerC21507c(final Resource val$resource) {
            this.f79059a = val$resource;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (CommonUtils.isFastClick(300L)) {
                NBSActionInstrumentation.onClickEventExit();
                return;
            }
            if (ResourceSelectorAdapter.this.f79052h != null) {
                ResourceSelectorAdapter.this.f79052h.mo84840f(this.f79059a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$d */
    public static class C21508d {

        /* renamed from: a */
        public CheckBox f79061a;

        /* renamed from: b */
        public ImageView f79062b;

        /* renamed from: c */
        public TextView f79063c;

        /* renamed from: d */
        public TextView f79064d;

        /* renamed from: e */
        public TextView f79065e;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$e */
    public interface InterfaceC21509e {
        /* renamed from: c7 */
        boolean mo84839c7();

        /* renamed from: f */
        void mo84840f(Resource resource);

        /* renamed from: p */
        void mo84841p(Resource resource);

        /* renamed from: v7 */
        boolean mo84842v7();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$f */
    public interface InterfaceC21510f {
        /* renamed from: a */
        boolean mo84843a(Resource resource);

        /* renamed from: b */
        void mo84844b(boolean selected, Resource resource);

        /* renamed from: c */
        int mo84845c();

        /* renamed from: d */
        int mo84846d(int type);

        int getMaxCount();
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.ResourceSelectorAdapter$g */
    public static class C21511g {

        /* renamed from: a */
        public CheckBox f79066a;

        /* renamed from: b */
        public CircleImageView f79067b;

        /* renamed from: c */
        public TextView f79068c;

        /* renamed from: d */
        public TextView f79069d;

        /* renamed from: e */
        public TextView f79070e;

        /* renamed from: f */
        public ImageButton f79071f;

        /* renamed from: g */
        public TextView f79072g;

        /* renamed from: h */
        public TextView f79073h;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* renamed from: h */
    public final View m84820h(int position, View convertView, ViewGroup parent) {
        C21511g c21511g;
        if (convertView == null) {
            convertView = this.f79049e.inflate(C8207R.layout.item_resource_selector, parent, false);
            c21511g = new C21511g();
            c21511g.f79066a = (CheckBox) convertView.findViewById(C8207R.id.cbSelector);
            c21511g.f79067b = (CircleImageView) convertView.findViewById(C8207R.id.ivIcon);
            c21511g.f79068c = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            c21511g.f79069d = (TextView) convertView.findViewById(C8207R.id.tvTagSelf);
            c21511g.f79070e = (TextView) convertView.findViewById(C8207R.id.tvContent);
            c21511g.f79071f = (ImageButton) convertView.findViewById(C8207R.id.btn_subscribe);
            c21511g.f79072g = (TextView) convertView.findViewById(C8207R.id.tv_top);
            c21511g.f79073h = (TextView) convertView.findViewById(C8207R.id.tv_right);
            convertView.setTag(c21511g);
        } else {
            c21511g = (C21511g) convertView.getTag();
        }
        Resource item = getItem(position);
        if (C26117w.m106852d(item.getCataid(), "100000002")) {
            c21511g.f79069d.setText("教");
        } else {
            c21511g.f79069d.setText(C8207R.string.bookCollections_Own);
        }
        m84813B(c21511g, item);
        if (!this.f79046b) {
            c21511g.f79071f.setVisibility(8);
        }
        if (this.f79045a && item.getTopsign() == 1) {
            c21511g.f79072g.setVisibility(0);
            return convertView;
        }
        c21511g.f79072g.setVisibility(8);
        return convertView;
    }

    /* renamed from: A */
    public final void m84812A(C21511g holder, Resource resource, ResWeb resWeb) {
        holder.f79068c.setText(resWeb.getResTitle());
        holder.f79068c.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        String resContent = "";
        if (sourceConfig != null) {
            String sourceDetail = sourceConfig.getSourceDetail();
            if (sourceDetail != null) {
                resContent = sourceDetail;
            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    resContent = "" + sourceConfig.getAuthor();
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    if (!C26117w.m106865q(resContent)) {
                        resContent = resContent + C3734b.f7400h;
                    }
                    resContent = resContent + sourceConfig.getMagname();
                }
            } else if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000006")) {
                if (!C26117w.m106865q(sourceConfig.getAuthor())) {
                    resContent = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                }
                if (!C26117w.m106865q(sourceConfig.getMagname())) {
                    resContent = resContent + sourceConfig.getMagname() + ",";
                }
                if (!C26117w.m106865q(sourceConfig.getYear())) {
                    resContent = resContent + sourceConfig.getYear();
                }
                if (!C26117w.m106865q(sourceConfig.getIssue())) {
                    resContent = resContent + "(" + sourceConfig.getIssue() + ")";
                }
                if (!C26117w.m106865q(sourceConfig.getPage())) {
                    if (!C26117w.m106865q(resContent)) {
                        resContent = resContent + Constants.COLON_SEPARATOR;
                    }
                    resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                }
            }
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (!C26117w.m106865q(resContent)) {
            holder.f79070e.setText(resContent);
            holder.f79070e.setVisibility(0);
        }
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(resWeb.getResLogo()).m98180k(120).m98171b(), holder.f79067b, C8207R.drawable.ic_resource_web_link);
    }

    /* renamed from: B */
    public final void m84813B(final C21511g holder, final Resource resource) {
        holder.f79068c.setVisibility(8);
        holder.f79070e.setVisibility(8);
        holder.f79069d.setVisibility(8);
        holder.f79066a.setOnCheckedChangeListener(null);
        holder.f79073h.setVisibility(8);
        if (this.f79045a) {
            holder.f79066a.setChecked(this.f79051g.mo84843a(resource));
            holder.f79066a.setOnCheckedChangeListener(new C21506b(resource, holder));
            holder.f79066a.setVisibility(0);
        } else {
            holder.f79066a.setVisibility(8);
        }
        holder.f79071f.setVisibility(8);
        Object objM82675A = ResourceClassBridge.m82675A(resource);
        if (objM82675A instanceof AppInfo) {
            m84823k(holder, resource, (AppInfo) objM82675A);
        } else if (objM82675A instanceof RssChannelInfo) {
            m84824l(holder, resource, (RssChannelInfo) objM82675A);
        } else if (objM82675A instanceof Clazz) {
            m84825m(holder, resource, (Clazz) objM82675A);
        } else if (objM82675A instanceof Course) {
            m84826n(holder, resource, (Course) objM82675A);
        } else if (objM82675A instanceof FolderInfo) {
            m84815D(holder, resource, (FolderInfo) objM82675A);
        } else if (objM82675A instanceof ResVideo) {
            m84838z(holder, resource, (ResVideo) objM82675A);
        } else if (objM82675A instanceof ResWeb) {
            m84812A(holder, resource, (ResWeb) objM82675A);
        } else if (objM82675A instanceof Region) {
            m84834v(holder, resource, (Region) objM82675A);
        } else if (objM82675A instanceof YunPan) {
            m84817F(holder, resource, (YunPan) objM82675A);
        } else if (objM82675A instanceof ResTopic) {
            m84837y(holder, resource, (ResTopic) objM82675A);
        } else if (objM82675A instanceof ResNote) {
            m84836x(holder, resource, (ResNote) objM82675A);
        } else if (objM82675A instanceof NoteBook) {
            m84830r(holder, resource, (NoteBook) objM82675A);
        } else if (objM82675A instanceof ResMicroCourse) {
            m84829q(holder, resource, (ResMicroCourse) objM82675A);
        } else if (objM82675A instanceof ResNotice) {
            m84831s(holder, resource, (ResNotice) objM82675A);
        } else if (objM82675A instanceof ExcellentCourse) {
            m84827o(holder, resource, (ExcellentCourse) objM82675A);
        } else if (objM82675A instanceof ResLive) {
            m84835w(holder, resource, (ResLive) objM82675A);
        } else {
            holder.f79067b.setImageResource(C25727R.drawable.ic_resource_default);
            holder.f79068c.setText("该版本暂不支持查看");
            holder.f79068c.setVisibility(0);
        }
        if (this.f79046b) {
            holder.f79071f.setBackgroundResource(C8207R.drawable.channel_btn_add);
            holder.f79071f.setOnClickListener(new ViewOnClickListenerC21507c(resource));
            holder.f79071f.setVisibility(0);
        }
    }

    /* renamed from: C */
    public void m84814C(boolean selectable) {
        this.f79045a = selectable;
    }

    /* renamed from: D */
    public final void m84815D(C21511g holder, Resource resource, FolderInfo folder) {
        holder.f79068c.setText(folder.getFolderName());
        holder.f79068c.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(folder.getLogopath()).m98180k(120).m98171b(), holder.f79067b, C25727R.drawable.ic_chaoxing_default);
        }
    }

    /* renamed from: E */
    public void m84816E(boolean subscribe) {
        this.f79046b = subscribe;
    }

    /* renamed from: f */
    public final View m84818f(int position, View convertView, ViewGroup parent) {
        C21508d c21508d;
        if (convertView == null) {
            convertView = this.f79049e.inflate(C8207R.layout.item_resource_folder, parent, false);
            c21508d = new C21508d();
            c21508d.f79061a = (CheckBox) convertView.findViewById(C8207R.id.cbSelector);
            c21508d.f79062b = (ImageView) convertView.findViewById(C8207R.id.ivIcon);
            c21508d.f79063c = (TextView) convertView.findViewById(C8207R.id.tvName);
            c21508d.f79064d = (TextView) convertView.findViewById(C8207R.id.tv_content);
            c21508d.f79065e = (TextView) convertView.findViewById(C8207R.id.tv_top);
            convertView.setTag(c21508d);
        } else {
            c21508d = (C21508d) convertView.getTag();
        }
        m84828p(c21508d, getItem(position));
        return convertView;
    }

    @Override // android.widget.Adapter
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f79048d.get(position);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f79048d.size();
    }

    /* renamed from: i */
    public boolean m84821i() {
        return this.f79045a;
    }

    /* renamed from: j */
    public void m84822j(View parent, int position) {
        if (C21508d.class.isInstance(parent.getTag())) {
            ((C21508d) parent.getTag()).f79061a.setChecked(!r2.isChecked());
        } else if (C21511g.class.isInstance(parent.getTag())) {
            ((C21511g) parent.getTag()).f79066a.setChecked(!r2.isChecked());
        }
    }

    /* renamed from: m */
    public final void m84825m(C21511g holder, Resource resource, Clazz clazz) {
        holder.f79068c.setText(clazz.course.name);
        holder.f79068c.setVisibility(0);
        String str = clazz.course.teacherfactor;
        if (!C26117w.m106867s(str)) {
            holder.f79070e.setText(str);
            holder.f79070e.setVisibility(0);
        }
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(clazz.course.imageurl).m98180k(120).m98171b(), holder.f79067b, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: n */
    public final void m84826n(C21511g holder, Resource resource, Course course) {
        holder.f79068c.setText(course.name);
        holder.f79068c.setVisibility(0);
        holder.f79070e.setText(course.teacherfactor);
        holder.f79070e.setVisibility(0);
        if (C26117w.m106852d(course.createrid, AccountManager.m97946E().m97969F().getPuid())) {
            holder.f79069d.setVisibility(0);
        }
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(course.imageurl).m98180k(120).m98171b(), holder.f79067b, C25727R.drawable.ic_chaoxing_default);
    }

    /* renamed from: o */
    public final void m84827o(C21511g holder, Resource resource, ExcellentCourse course) {
        C26119y.m106942q(this.f79047c, course.getImageurl(), holder.f79067b, C25727R.drawable.ic_resource_default);
        holder.f79068c.setText(course.getName());
        holder.f79068c.setVisibility(0);
        holder.f79070e.setText(course.getTeacherfactor());
        holder.f79070e.setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0069  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m84828p(final C21508d holder, final Resource resource) {
        String string;
        holder.f79061a.setVisibility(0);
        holder.f79061a.setEnabled(true);
        holder.f79062b.setVisibility(0);
        holder.f79063c.setTextColor(-13421773);
        holder.f79064d.setVisibility(0);
        FolderInfo folderInfoM82692k = ResourceClassBridge.m82692k(resource);
        int i11 = C25727R.drawable.ic_folder_private;
        if (!this.f79045a || folderInfoM82692k.getCfid() == -65281) {
            string = null;
        } else if (folderInfoM82692k.getShareType() == 0) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f79047c.getString(C8207R.string.note_SharewithPublic);
        } else if (folderInfoM82692k.getShareType() == 2) {
            i11 = C25727R.drawable.ic_folder_private;
            string = this.f79047c.getString(C8207R.string.bookCollections_Private);
        } else if (folderInfoM82692k.getShareType() == 3) {
            i11 = C25727R.drawable.ic_cloud_share_folder;
            string = this.f79047c.getString(C8207R.string.note_SharewithFriends);
        }
        holder.f79062b.setImageResource(i11);
        holder.f79064d.setText(string);
        if (string == null) {
            holder.f79064d.setVisibility(8);
        }
        holder.f79063c.setText(folderInfoM82692k.getFolderName());
        holder.f79061a.setOnCheckedChangeListener(null);
        if (this.f79045a) {
            if (this.f79052h.mo84839c7()) {
                holder.f79061a.setEnabled(true);
                holder.f79061a.setChecked(this.f79051g.mo84843a(resource));
                holder.f79061a.setOnCheckedChangeListener(new C21505a(resource, holder));
                holder.f79061a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
            } else {
                holder.f79061a.setEnabled(false);
                holder.f79061a.setButtonDrawable(C8207R.drawable.checkbox_unnable);
                holder.f79061a.setVisibility(8);
            }
            if (this.f79051g.getMaxCount() == 1) {
                holder.f79061a.setVisibility(8);
            }
        } else {
            holder.f79061a.setEnabled(false);
            holder.f79061a.setVisibility(8);
        }
        if (this.f79045a && resource.getTopsign() == 1) {
            holder.f79065e.setVisibility(0);
        } else {
            holder.f79065e.setVisibility(8);
        }
        if (folderInfoM82692k.getCfid() == -65281) {
            holder.f79061a.setVisibility(8);
            holder.f79061a.setEnabled(false);
            holder.f79062b.setVisibility(8);
            holder.f79063c.setTextColor(-16737793);
        }
    }

    /* renamed from: q */
    public final void m84829q(C21511g holder, Resource resource, ResMicroCourse microCourse) {
        C26119y.m106942q(this.f79047c, microCourse.getCover(), holder.f79067b, C25727R.drawable.ic_resource_default);
        holder.f79068c.setText(microCourse.getTitle());
        holder.f79068c.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                holder.f79070e.setVisibility(0);
                holder.f79070e.setText(C22785o0.m91435b(microCourse.getInsertTime()));
            } else {
                holder.f79070e.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        holder.f79070e.setVisibility(0);
    }

    /* renamed from: r */
    public final void m84830r(C21511g holder, Resource resource, NoteBook notebook) {
        holder.f79067b.setImageResource(C8207R.drawable.ic_resource_note_folder);
        holder.f79068c.setText(notebook.getName());
        holder.f79068c.setVisibility(0);
        if (notebook.getOpenedState() == 1 || notebook.getOpenedState() == 2) {
            holder.f79070e.setText("部分共享");
        } else if (notebook.getOpenedState() == 3) {
            holder.f79070e.setText("公开");
        } else {
            holder.f79070e.setText("私有");
        }
        holder.f79070e.setVisibility(0);
    }

    /* renamed from: s */
    public final void m84831s(C21511g holder, Resource resource, ResNotice resNotice) {
        C26119y.m106942q(this.f79047c, resNotice.getLogo(), holder.f79067b, C25727R.drawable.ic_resource_default);
        holder.f79068c.setText(resNotice.getTitle());
        holder.f79068c.setVisibility(0);
        holder.f79070e.setText(resNotice.getCreaterName());
        holder.f79070e.setVisibility(0);
    }

    /* renamed from: t */
    public void m84832t(InterfaceC21509e onItemOptionListener) {
        this.f79052h = onItemOptionListener;
    }

    /* renamed from: u */
    public void m84833u(InterfaceC21510f onItemSelectedListener) {
        this.f79051g = onItemSelectedListener;
    }

    /* renamed from: v */
    public final void m84834v(C21511g holder, Resource resource, Region region) {
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(region.getAppLogo()).m98180k(120).m98171b(), holder.f79067b, C25727R.drawable.ic_chaoxing_default);
        holder.f79068c.setVisibility(0);
        holder.f79068c.setText(region.getName());
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f79069d.setVisibility(0);
        }
    }

    /* renamed from: w */
    public final void m84835w(C21511g holder, Resource resource, ResLive resLive) {
        holder.f79067b.setImageResource(C8207R.drawable.ic_resource_live);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        holder.f79068c.setText(title);
        holder.f79068c.setVisibility(0);
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            holder.f79070e.setVisibility(8);
        } else {
            holder.f79070e.setText(subTitle);
            holder.f79070e.setVisibility(0);
        }
    }

    /* renamed from: x */
    public final void m84836x(C21511g holder, Resource resource, ResNote resNote) {
        holder.f79067b.setImageResource(C8207R.drawable.ic_resource_note_40dp);
        holder.f79068c.setText(resNote.getTitle());
        holder.f79068c.setVisibility(0);
        holder.f79070e.setVisibility(0);
        holder.f79070e.setText(resNote.getCreaterName());
    }

    /* renamed from: y */
    public final void m84837y(C21511g holder, Resource resource, ResTopic resTopic) {
        holder.f79067b.setImageResource(C25727R.drawable.ic_resource_topic_40dp);
        holder.f79068c.setText(resTopic.getTitle());
        holder.f79068c.setVisibility(0);
    }

    /* renamed from: z */
    public final void m84838z(C21511g holder, Resource resource, ResVideo video) {
        holder.f79068c.setText(video.getTitle());
        holder.f79068c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f79068c.setVisibility(0);
        holder.f79070e.setText(video.getCreator());
        holder.f79070e.setVisibility(0);
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(video.getImgUrl()).m98180k(120).m98171b(), holder.f79067b, C25727R.drawable.ic_chaoxing_default);
    }

    public ResourceSelectorAdapter(Context context, List<Resource> resourceList) {
        this.f79047c = context;
        this.f79048d = resourceList;
        this.f79049e = LayoutInflater.from(context);
        f79039i = context.getResources().getDimensionPixelSize(C8207R.dimen.resource_image_size_width);
    }

    /* renamed from: F */
    public final void m84817F(C21511g holder, Resource resource, YunPan yunPan) {
        if (!C26117w.m106865q(yunPan.getThumbnail())) {
            C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(yunPan.getThumbnail()).m98180k(120).m98171b(), holder.f79067b, C8207R.drawable.ic_default_file);
        } else {
            holder.f79067b.setImageResource(C10355f0.m39444F(this.f79047c, yunPan));
        }
        holder.f79068c.setText(yunPan.getName());
        holder.f79068c.setVisibility(0);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        if (C26117w.m106852d(getItem(position).getCataid(), "100000017")) {
            return ITEM_TYPES.FOLDER.ordinal();
        }
        return ITEM_TYPES.RESOURCE.ordinal();
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        if (getItemViewType(position) == ITEM_TYPES.FOLDER.ordinal()) {
            return m84818f(position, convertView, parent);
        }
        return m84820h(position, convertView, parent);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return ITEM_TYPES.values().length;
    }

    /* renamed from: k */
    public final void m84823k(C21511g holder, final Resource resource, AppInfo app) {
        if (!C26117w.m106867s(app.getName())) {
            holder.f79068c.setText(app.getName());
            holder.f79068c.setVisibility(0);
        }
        if (C26117w.m106852d(app.getCataId(), "100000001")) {
            String author = app.getAuthor();
            if (!C26117w.m106867s(author)) {
                holder.f79070e.setText(author);
                holder.f79070e.setVisibility(0);
            }
            if (C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                holder.f79069d.setVisibility(0);
            }
            if (m84821i()) {
                holder.f79073h.setVisibility(0);
            } else {
                holder.f79073h.setVisibility(8);
            }
        } else if (C26117w.m106852d(app.getCataId(), "100000006")) {
            String unit = app.getUnit();
            if (!C26117w.m106867s(unit)) {
                holder.f79070e.setText(unit);
                holder.f79070e.setVisibility(0);
            }
        }
        int i11 = C8207R.drawable.resource_logo_default;
        if (C26117w.m106852d(app.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(app.getCataId(), "100000001") || C26117w.m106852d(app.getCataId(), "100000006")) {
            i11 = C25727R.drawable.ic_chaoxing_default;
        }
        C26119y.m106942q(this.f79047c, ImageUrlBuilder.m98169l(app.getLogoUrl()).m98180k(120).m98171b(), holder.f79067b, i11);
    }

    /* renamed from: l */
    public final void m84824l(C21511g holder, Resource resource, RssChannelInfo channel) {
        holder.f79068c.setText(channel.getChannel());
        holder.f79068c.setVisibility(0);
        String logoUrl = channel.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = channel.getImgUrl();
        }
        String strM98171b = ImageUrlBuilder.m98169l(logoUrl).m98180k(120).m98171b();
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f79068c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f79070e.setText(channel.getVideoOwner());
            holder.f79070e.setVisibility(0);
            C26119y.m106942q(this.f79047c, strM98171b, holder.f79067b, C25727R.drawable.ic_chaoxing_default);
            return;
        }
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            holder.f79068c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f79070e.setText("共" + channel.getEpisode() + "集");
            holder.f79070e.setVisibility(0);
            C26119y.m106942q(this.f79047c, strM98171b, holder.f79067b, C8207R.drawable.iv_audio_nomal);
            return;
        }
        C26119y.m106942q(this.f79047c, strM98171b, holder.f79067b, C25727R.drawable.ic_chaoxing_default);
    }
}
