package com.chaoxing.mobile.resource.p246ui;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.android.arouter.utils.C3734b;
import com.android.common.utils.CommonUtils;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.resource.FolderInfo;
import com.chaoxing.mobile.resource.ResNote;
import com.chaoxing.mobile.resource.ResTopic;
import com.chaoxing.mobile.resource.ResVideo;
import com.chaoxing.mobile.resource.ResWeb;
import com.chaoxing.mobile.resource.Resource;
import com.chaoxing.mobile.resource.ResourceClassBridge;
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.ui.s */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21579s extends BaseAdapter {

    /* renamed from: a */
    public final int f79380a;

    /* renamed from: b */
    public final int f79381b;

    /* renamed from: c */
    public Context f79382c;

    /* renamed from: d */
    public List<Resource> f79383d;

    /* renamed from: e */
    public LayoutInflater f79384e;

    /* renamed from: f */
    public c f79385f;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.s$a */
    public class a implements TextView.OnEditorActionListener {
        public a() {
        }

        @Override // android.widget.TextView.OnEditorActionListener
        public boolean onEditorAction(TextView v11, int actionId, KeyEvent event) {
            if (CommonUtils.isFastClick()) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.s$b */
    public class b implements CompoundButton.OnCheckedChangeListener {

        /* renamed from: a */
        public final /* synthetic */ Resource f79387a;

        public b(final Resource val$item) {
            this.f79387a = val$item;
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                C21579s.this.f79385f.mo84371c(this.f79387a);
            } else {
                C21579s.this.f79385f.mo84370b(this.f79387a);
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.s$c */
    public interface c {
        /* renamed from: a */
        boolean mo84369a(Resource resource);

        /* renamed from: b */
        void mo84370b(Resource resource);

        /* renamed from: c */
        void mo84371c(Resource resource);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.ui.s$d */
    public class d {

        /* renamed from: a */
        public CheckBox f79389a;

        /* renamed from: b */
        public CircleImageView f79390b;

        /* renamed from: c */
        public ImageView f79391c;

        /* renamed from: d */
        public TextView f79392d;

        /* renamed from: e */
        public TextView f79393e;

        /* renamed from: f */
        public TextView f79394f;

        /* renamed from: g */
        public TextView f79395g;

        public d(View convertView) {
            this.f79389a = (CheckBox) convertView.findViewById(C8207R.id.cb_check);
            this.f79390b = (CircleImageView) convertView.findViewById(C8207R.id.ivLogo);
            this.f79391c = (ImageView) convertView.findViewById(C8207R.id.ivFolder);
            this.f79392d = (TextView) convertView.findViewById(C8207R.id.tvTitle);
            this.f79393e = (TextView) convertView.findViewById(C8207R.id.tv_top);
            this.f79394f = (TextView) convertView.findViewById(C8207R.id.tvContent);
            this.f79395g = (TextView) convertView.findViewById(C8207R.id.tv_self);
        }
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(final int position, View convertView, ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f79384e.inflate(C8207R.layout.edit_subscription_data_item, (ViewGroup) null);
            dVar = new d(convertView);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        Resource item = getItem(position);
        dVar.f79389a.setOnCheckedChangeListener(null);
        if (this.f79385f.mo84369a(item)) {
            dVar.f79389a.setChecked(true);
        } else {
            dVar.f79389a.setChecked(false);
        }
        dVar.f79389a.setOnEditorActionListener(new a());
        dVar.f79389a.setOnCheckedChangeListener(new b(item));
        if (C26117w.m106852d(item.getCataid(), "0")) {
            dVar.f79389a.setButtonDrawable(C8207R.drawable.checkbox_unnable);
        } else {
            dVar.f79389a.setButtonDrawable(C25727R.drawable.checkbox_group_member);
        }
        m85127e(dVar, position);
        if (C26117w.m106852d(item.getCataid(), "100000017")) {
            dVar.f79395g.setVisibility(8);
            return convertView;
        }
        if (C26117w.m106852d(ResourceClassBridge.m82686e(item.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
            dVar.f79395g.setVisibility(0);
            return convertView;
        }
        dVar.f79395g.setVisibility(8);
        return convertView;
    }

    @Override // android.widget.Adapter
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public Resource getItem(int position) {
        return this.f79383d.get(position);
    }

    /* renamed from: d */
    public void m85126d(c onItemSelectedListener) {
        this.f79385f = onItemSelectedListener;
    }

    /* renamed from: e */
    public final void m85127e(d vHolder, int position) {
        String string;
        int i11 = C25727R.drawable.ic_resource_default;
        Resource item = getItem(position);
        vHolder.f79390b.setVisibility(0);
        vHolder.f79391c.setVisibility(8);
        if (item.getTopsign() == 1) {
            vHolder.f79393e.setVisibility(0);
        } else {
            vHolder.f79393e.setVisibility(8);
        }
        Object objM82675A = ResourceClassBridge.m82675A(item);
        vHolder.f79394f.setVisibility(8);
        vHolder.f79392d.setMaxLines(2);
        vHolder.f79392d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        vHolder.f79390b.setVisibility(0);
        String str = "";
        if (objM82675A instanceof AppInfo) {
            AppInfo appInfo = (AppInfo) objM82675A;
            vHolder.f79392d.setText(appInfo.getName());
            if (C26117w.m106852d(appInfo.getCataId(), "0") || C26117w.m106852d(appInfo.getCataId(), "100000009") || C26117w.m106852d(appInfo.getCataId(), "100000003")) {
                i11 = C8207R.drawable.home_icon_default;
            }
            if (C26117w.m106852d(appInfo.getCataId(), "100000001")) {
                String author = appInfo.getAuthor();
                if (!C26117w.m106867s(author)) {
                    vHolder.f79394f.setText(author);
                    vHolder.f79394f.setVisibility(0);
                }
            } else if (C26117w.m106852d(appInfo.getCataId(), "100000006")) {
                String unit = appInfo.getUnit();
                if (!C26117w.m106867s(unit)) {
                    vHolder.f79394f.setText(unit);
                    vHolder.f79394f.setVisibility(0);
                }
            }
            if (!C26117w.m106852d(appInfo.getAppId(), "tushu")) {
                m85125c(vHolder.f79390b, appInfo.getLogoUrl(), i11);
                return;
            } else {
                m85125c(vHolder.f79390b, "", C8207R.drawable.home_icon_bookshelf);
                return;
            }
        }
        if (objM82675A instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) objM82675A;
            vHolder.f79392d.setText(rssChannelInfo.getChannel());
            String logoUrl = rssChannelInfo.getLogoUrl();
            if (C26117w.m106867s(logoUrl)) {
                logoUrl = rssChannelInfo.getImgUrl();
            }
            if (C26117w.m106852d(item.getCataid(), "100000011")) {
                vHolder.f79392d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79382c.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
                vHolder.f79394f.setText(rssChannelInfo.getVideoOwner());
                vHolder.f79394f.setVisibility(0);
            }
            if (C26117w.m106852d(item.getCataid(), "100000012")) {
                i11 = C8207R.drawable.iv_audio_nomal;
                vHolder.f79392d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79382c.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
                vHolder.f79394f.setText("共" + rssChannelInfo.getEpisode() + "集");
                vHolder.f79394f.setVisibility(0);
            }
            m85125c(vHolder.f79390b, logoUrl, i11);
            return;
        }
        if (objM82675A instanceof Clazz) {
            Clazz clazz = (Clazz) objM82675A;
            vHolder.f79392d.setText(clazz.course.name);
            String str2 = clazz.course.teacherfactor;
            if (!C26117w.m106867s(str2)) {
                vHolder.f79394f.setText(str2);
                vHolder.f79394f.setVisibility(0);
            }
            m85125c(vHolder.f79390b, "", C8207R.drawable.resource_course_logo);
            return;
        }
        if (objM82675A instanceof Course) {
            Course course = (Course) objM82675A;
            vHolder.f79392d.setText(course.name);
            String str3 = course.teacherfactor;
            if (!C26117w.m106867s(str3)) {
                vHolder.f79394f.setText(str3);
                vHolder.f79394f.setVisibility(0);
            }
            m85125c(vHolder.f79390b, "", C8207R.drawable.resource_course_logo);
            return;
        }
        if (objM82675A instanceof FolderInfo) {
            FolderInfo folderInfo = (FolderInfo) objM82675A;
            vHolder.f79392d.setText(folderInfo.getFolderName());
            vHolder.f79390b.setVisibility(8);
            if (folderInfo.getShareType() == 0) {
                string = this.f79382c.getString(C8207R.string.note_SharewithPublic);
                vHolder.f79391c.setImageResource(C25727R.drawable.ic_folder_private);
            } else if (folderInfo.getShareType() != 2 && folderInfo.getShareType() == 3) {
                string = this.f79382c.getString(C8207R.string.note_SharewithFriends);
                vHolder.f79391c.setImageResource(C25727R.drawable.ic_folder_private);
            } else {
                string = this.f79382c.getString(C8207R.string.bookCollections_Private);
                vHolder.f79391c.setImageResource(C25727R.drawable.ic_folder_private_36dp);
            }
            vHolder.f79394f.setText(string);
            vHolder.f79394f.setVisibility(0);
            vHolder.f79391c.setVisibility(0);
            return;
        }
        if (objM82675A instanceof ResVideo) {
            ResVideo resVideo = (ResVideo) objM82675A;
            vHolder.f79392d.setText(resVideo.getTitle());
            vHolder.f79392d.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, this.f79382c.getResources().getDrawable(C8207R.drawable.ic_play_tag), (Drawable) null);
            vHolder.f79394f.setText(resVideo.getCreator());
            vHolder.f79394f.setVisibility(0);
            m85125c(vHolder.f79390b, resVideo.getImgUrl(), i11);
            return;
        }
        if (!(objM82675A instanceof ResWeb)) {
            if (objM82675A instanceof YunPan) {
                YunPan yunPan = (YunPan) objM82675A;
                vHolder.f79392d.setText(yunPan.getName());
                m85125c(vHolder.f79390b, "", C10355f0.m39444F(this.f79382c, yunPan));
                return;
            }
            if (objM82675A instanceof Region) {
                Region region = (Region) objM82675A;
                m85125c(vHolder.f79390b, region.getAppLogo(), i11);
                vHolder.f79392d.setText(region.getName());
                return;
            }
            if (objM82675A instanceof ResTopic) {
                ResTopic resTopic = (ResTopic) objM82675A;
                if (resTopic.getImgs() == null || resTopic.getImgs().isEmpty()) {
                    m85125c(vHolder.f79390b, null, C25727R.drawable.ic_resource_topic);
                } else {
                    m85125c(vHolder.f79390b, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
                }
                vHolder.f79392d.setText(resTopic.getTitle());
                return;
            }
            if (objM82675A instanceof ResNote) {
                ResNote resNote = (ResNote) objM82675A;
                if (resNote.getImgs() == null || resNote.getImgs().isEmpty()) {
                    m85125c(vHolder.f79390b, null, C25727R.drawable.ic_resource_note);
                } else {
                    m85125c(vHolder.f79390b, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
                }
                vHolder.f79392d.setText(resNote.getTitle());
                return;
            }
            return;
        }
        ResWeb resWeb = (ResWeb) objM82675A;
        vHolder.f79392d.setText(resWeb.getResTitle());
        SourceConfig sourceConfig = resWeb.getSourceConfig();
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
            vHolder.f79394f.setText(str);
            vHolder.f79394f.setVisibility(0);
        }
        m85125c(vHolder.f79390b, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f79383d.size();
    }

    public C21579s(Context context, List<Resource> resourceList) {
        this.f79382c = context;
        this.f79383d = resourceList;
        this.f79384e = LayoutInflater.from(context);
        this.f79380a = context.getResources().getDimensionPixelSize(C8207R.dimen.resource_image_size_width);
        this.f79381b = context.getResources().getDimensionPixelSize(C8207R.dimen.resource_image_size_height);
    }

    /* renamed from: c */
    public final void m85125c(ImageView ivLogo, String url, int defaultIcon) {
        ivLogo.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f79382c, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivLogo, defaultIcon);
    }
}
