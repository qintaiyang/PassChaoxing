package com.chaoxing.mobile.resource;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.downloadcenter.download.C12046d;
import com.chaoxing.mobile.downloadcenter.download.C12049g;
import com.chaoxing.mobile.downloadcenter.download.DownloadTask;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.main.C16970h;
import com.chaoxing.mobile.note.NoteBook;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.fanzhou.widget.CircleImageView;
import com.fanzhou.widget.ViewSwipeListItem;
import com.networkbench.agent.impl.instrumentation.NBSActionInstrumentation;
import com.networkbench.agent.impl.instrumentation.NBSInstrumented;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.resource.d0 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C21094d0 extends ArrayAdapter<ResourceLog> {

    /* renamed from: a */
    public C12049g f77372a;

    /* renamed from: b */
    public Context f77373b;

    /* renamed from: c */
    public LayoutInflater f77374c;

    /* renamed from: d */
    public c f77375d;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.d0$a */
    public class a implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ResourceLog f77376a;

        public a(final ResourceLog val$resourceLog) {
            this.f77376a = val$resourceLog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View v11) {
            NBSActionInstrumentation.onClickEventEnter(v11);
            C21094d0.this.f77375d.mo83116b(this.f77376a);
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    @NBSInstrumented
    /* renamed from: com.chaoxing.mobile.resource.d0$b */
    public class b implements View.OnClickListener {

        /* renamed from: a */
        public final /* synthetic */ ResourceLog f77378a;

        public b(final ResourceLog val$resourceLog) {
            this.f77378a = val$resourceLog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            NBSActionInstrumentation.onClickEventEnter(view);
            if (C21094d0.this.f77375d != null) {
                C21094d0.this.f77375d.mo83115a(this.f77378a);
            }
            NBSActionInstrumentation.onClickEventExit();
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d0$c */
    public interface c {
        /* renamed from: a */
        void mo83115a(ResourceLog recent);

        /* renamed from: b */
        void mo83116b(ResourceLog log);
    }

    /* renamed from: c */
    public final void m83229c(ImageView ivLogo, String url, int defaultIcon) {
        ivLogo.setVisibility(0);
        ivLogo.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f77373b, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivLogo, defaultIcon);
    }

    /* renamed from: m */
    public final void m83239m(d holder) {
        holder.f77393n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f77393n.getMeasuredWidth();
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f77381b.getLayoutParams();
        marginLayoutParams.rightMargin = -measuredWidth;
        holder.f77381b.setLayoutParams(marginLayoutParams);
    }

    /* renamed from: n */
    public final void m83240n(d holder) {
        holder.f77384e.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredWidth = holder.f77384e.getMeasuredWidth();
        holder.f77383d.setPadding(0, 0, measuredWidth, 0);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) holder.f77384e.getLayoutParams();
        marginLayoutParams.leftMargin = -measuredWidth;
        holder.f77384e.setLayoutParams(marginLayoutParams);
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.resource.d0$d */
    public static class d {

        /* renamed from: a */
        public View f77380a;

        /* renamed from: b */
        public View f77381b;

        /* renamed from: c */
        public CircleImageView f77382c;

        /* renamed from: d */
        public TextView f77383d;

        /* renamed from: e */
        public LinearLayout f77384e;

        /* renamed from: f */
        public TextView f77385f;

        /* renamed from: g */
        public TextView f77386g;

        /* renamed from: h */
        public TextView f77387h;

        /* renamed from: i */
        public TextView f77388i;

        /* renamed from: j */
        public TextView f77389j;

        /* renamed from: k */
        public TextView f77390k;

        /* renamed from: l */
        public TextView f77391l;

        /* renamed from: m */
        public ImageView f77392m;

        /* renamed from: n */
        public View f77393n;

        /* renamed from: o */
        public TextView f77394o;

        /* renamed from: p */
        public TextView f77395p;

        public d(View contentView) {
            this.f77380a = contentView;
            this.f77381b = contentView.findViewById(C8207R.id.itemContainer);
            this.f77382c = (CircleImageView) contentView.findViewById(C8207R.id.ivLogo);
            this.f77383d = (TextView) contentView.findViewById(C8207R.id.tv_title);
            this.f77384e = (LinearLayout) contentView.findViewById(C8207R.id.tags);
            this.f77385f = (TextView) contentView.findViewById(C8207R.id.tv_tag);
            this.f77386g = (TextView) contentView.findViewById(C8207R.id.tv_tag0);
            this.f77387h = (TextView) contentView.findViewById(C8207R.id.tvCreateTag);
            this.f77388i = (TextView) contentView.findViewById(C8207R.id.tv_tag2);
            this.f77389j = (TextView) contentView.findViewById(C8207R.id.tv_tag3);
            this.f77390k = (TextView) contentView.findViewById(C8207R.id.tv_tag4);
            this.f77391l = (TextView) contentView.findViewById(C8207R.id.tvContent);
            this.f77392m = (ImageView) contentView.findViewById(C8207R.id.iv_option);
            this.f77393n = contentView.findViewById(C8207R.id.options);
            this.f77394o = (TextView) contentView.findViewById(C8207R.id.tv_option);
            this.f77395p = (TextView) contentView.findViewById(C8207R.id.tv_option2);
        }
    }

    public C21094d0(Context context, List<ResourceLog> recordList) {
        super(context, C8207R.layout.item_resource_recent, recordList);
        this.f77373b = context;
        this.f77374c = LayoutInflater.from(context);
        this.f77372a = C12049g.m46431n(this.f77373b);
    }

    /* renamed from: b */
    public final String m83228b(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: e */
    public final void m83231e(d holder, Resource resource, Clazz clazz) {
        m83229c(holder.f77382c, clazz.course.imageurl, C25727R.drawable.ic_resource_default);
        holder.f77383d.setText(clazz.course.name);
        holder.f77383d.setVisibility(0);
        holder.f77389j.setText(this.f77373b.getString(C8207R.string.bookCollections_course));
        holder.f77389j.setVisibility(0);
        C26117w.m106865q(clazz.course.teacherfactor);
    }

    /* renamed from: f */
    public final void m83232f(d holder, Resource resource, Course course) {
        m83229c(holder.f77382c, course.imageurl, C25727R.drawable.ic_resource_default);
        holder.f77383d.setText(course.name);
        holder.f77383d.setVisibility(0);
        C26117w.m106865q(course.teacherfactor);
        holder.f77385f.setVisibility(0);
        holder.f77389j.setText(this.f77373b.getString(C8207R.string.bookCollections_course));
        holder.f77389j.setVisibility(8);
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @NonNull
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        d dVar;
        if (convertView == null) {
            convertView = this.f77374c.inflate(C8207R.layout.item_resource_recent, (ViewGroup) null);
            dVar = new d(convertView);
            convertView.setTag(dVar);
        } else {
            dVar = (d) convertView.getTag();
        }
        m83237k(dVar, (ResourceLog) getItem(position));
        return convertView;
    }

    /* renamed from: j */
    public void m83236j(c onItemOptionClickedListener) {
        this.f77375d = onItemOptionClickedListener;
    }

    /* renamed from: k */
    public final void m83237k(d holder, final ResourceLog resourceLog) {
        holder.f77381b.setBackgroundResource(C16970h.m65785g(this.f77373b, C8207R.color.background));
        holder.f77383d.setTextColor(C16970h.m65782d(this.f77373b, C8207R.color.CommentTextColor));
        holder.f77388i.setTextColor(C16970h.m65782d(this.f77373b, C8207R.color.CommentTextColor2));
        holder.f77390k.setVisibility(8);
        holder.f77383d.setVisibility(8);
        holder.f77385f.setVisibility(8);
        holder.f77387h.setVisibility(8);
        holder.f77389j.setVisibility(8);
        holder.f77391l.setVisibility(8);
        holder.f77386g.setVisibility(8);
        holder.f77382c.setVisibility(8);
        if (resourceLog.getTopSign() > 0) {
            holder.f77388i.setVisibility(8);
            holder.f77392m.setImageResource(C8207R.drawable.ic_recent_no_top_sign);
            holder.f77390k.setVisibility(8);
            holder.f77390k.setText(this.f77373b.getString(C8207R.string.bookCollections_comment));
        } else {
            holder.f77388i.setVisibility(8);
            holder.f77392m.setImageResource(C8207R.drawable.ic_recent_top_sign);
            holder.f77390k.setVisibility(8);
        }
        holder.f77392m.setOnClickListener(new a(resourceLog));
        Resource resource = resourceLog.getResource();
        m83238l(holder, resourceLog);
        Object contents = resource.getContents();
        if (C26117w.m106852d(resourceLog.getCataid(), "100000002")) {
            holder.f77385f.setText(this.f77373b.getString(C8207R.string.bookCollections_teach));
        } else {
            holder.f77385f.setText(C8207R.string.bookCollections_Own);
        }
        if (contents instanceof FolderInfo) {
            m83233g(holder, resource, (FolderInfo) contents);
        } else if (contents instanceof AppInfo) {
            m83230d(holder, resource, (AppInfo) contents);
        } else if (contents instanceof RssChannelInfo) {
            m83246t(holder, resource, (RssChannelInfo) contents);
        } else if (contents instanceof Clazz) {
            m83231e(holder, resource, (Clazz) contents);
        } else if (contents instanceof Course) {
            m83232f(holder, resource, (Course) contents);
        } else if (contents instanceof ResVideo) {
            m83244r(holder, resource, (ResVideo) contents);
        } else if (contents instanceof ResWeb) {
            m83245s(holder, resource, (ResWeb) contents);
        } else if (contents instanceof Region) {
            m83241o(holder, resource, (Region) contents);
        } else if (contents instanceof YunPan) {
            m83247u(holder, resource, (YunPan) contents);
        } else if (contents instanceof ResTopic) {
            m83243q(holder, resource, (ResTopic) contents);
        } else if (contents instanceof ResNote) {
            m83242p(holder, resource, (ResNote) contents);
        } else if (contents instanceof Group) {
            m83234h(holder, resource, (Group) contents);
        } else if (contents instanceof NoteBook) {
            m83235i(holder, resource, (NoteBook) contents);
        }
        m83240n(holder);
    }

    /* renamed from: l */
    public final void m83238l(d holder, final ResourceLog resourceLog) {
        holder.f77394o.setVisibility(8);
        holder.f77395p.setText(C8207R.string.record_del);
        holder.f77395p.setBackgroundResource(C8207R.color.color_commen_del);
        holder.f77395p.setOnClickListener(new b(resourceLog));
        holder.f77395p.setVisibility(0);
        View view = holder.f77380a;
        if (view instanceof ViewSwipeListItem) {
            ((ViewSwipeListItem) view).setSlideable(true);
        }
        m83239m(holder);
    }

    /* renamed from: o */
    public final void m83241o(d holder, Resource resource, Region region) {
        m83229c(holder.f77382c, region.getAppLogo(), C25727R.drawable.ic_resource_default);
        holder.f77383d.setText(region.getName());
        holder.f77383d.setVisibility(0);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            holder.f77387h.setVisibility(0);
        }
    }

    /* renamed from: r */
    public final void m83244r(d holder, Resource resource, ResVideo video) {
        m83229c(holder.f77382c, video.getImgUrl(), C25727R.drawable.ic_resource_default);
        holder.f77383d.setText(video.getTitle());
        holder.f77383d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        holder.f77383d.setVisibility(0);
    }

    /* renamed from: s */
    public final void m83245s(d holder, Resource resource, ResWeb resWeb) {
        m83229c(holder.f77382c, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        holder.f77383d.setText(resWeb.getResTitle());
        holder.f77383d.setVisibility(0);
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
        C26117w.m106865q(str);
    }

    /* renamed from: t */
    public final void m83246t(d holder, Resource resource, RssChannelInfo rss) {
        int i11 = C25727R.drawable.ic_resource_default;
        if (C26117w.m106852d(resource.getCataid(), "100000005")) {
            holder.f77383d.setText(rss.getChannel());
        } else if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            holder.f77383d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
            holder.f77383d.setVisibility(0);
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            holder.f77383d.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m83229c(holder.f77382c, logoUrl, i11);
    }

    /* renamed from: d */
    public final void m83230d(d holder, Resource resource, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        holder.f77383d.setText(appInfo.getName());
        holder.f77383d.setVisibility(0);
        String logoUrl = appInfo.getLogoUrl();
        int i11 = C25727R.drawable.ic_resource_default;
        String unit = null;
        if (!C26117w.m106852d(cataId, "0") && !C26117w.m106852d(cataId, "100000009") && !C26117w.m106852d(cataId, "100000003")) {
            if (C26117w.m106852d(cataId, "100000001")) {
                String key = resource.getKey();
                if (key != null) {
                    String strM83228b = m83228b(key);
                    File file = new File(C12046d.m46428c(getContext()).getDirectory(), strM83228b + ".zip");
                    File file2 = new File(C12046d.m46429d(getContext()).getDirectory(), strM83228b);
                    DownloadTask downloadTaskM46450u = this.f77372a.m46450u(strM83228b);
                    if ((file.exists() && downloadTaskM46450u != null) || (file2.exists() && downloadTaskM46450u != null)) {
                        holder.f77386g.setVisibility(0);
                    }
                }
                unit = appInfo.getAuthor();
                if (C26117w.m106852d(ResourceClassBridge.m82686e(resource.getContent()), AccountManager.m97946E().m97969F().getPuid())) {
                    holder.f77387h.setVisibility(0);
                }
            } else if (C26117w.m106852d(cataId, "100000006")) {
                unit = appInfo.getUnit();
            }
        } else if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77373b.getString(C8207R.string.site_id_res_book_mark))) {
            i11 = C8207R.drawable.ic_resource_bookmark;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77373b.getString(C8207R.string.site_id_res_course))) {
            i11 = C8207R.drawable.ic_resource_course;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77373b.getString(C8207R.string.site_id_res_cloud))) {
            i11 = C8207R.drawable.ic_resource_cloud;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f77373b.getString(C8207R.string.site_id_res_down))) {
            i11 = C8207R.drawable.img_downloadcenter;
        }
        m83229c(holder.f77382c, logoUrl, i11);
        if (!C26117w.m106865q(unit)) {
            holder.f77391l.setText(unit);
            holder.f77391l.setVisibility(0);
        }
    }

    /* renamed from: g */
    public final void m83233g(d holder, Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            m83229c(holder.f77382c, folder.getLogopath(), C25727R.drawable.ic_resource_default);
            holder.f77383d.setText(folder.getFolderName());
            holder.f77383d.setVisibility(0);
            return;
        }
        if (folder.getShareType() == 0) {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private);
        } else if (folder.getShareType() != 2 && folder.getShareType() == 3) {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private);
        } else {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private_36dp);
        }
        holder.f77383d.setText(folder.getFolderName());
        holder.f77383d.setVisibility(0);
    }

    /* renamed from: h */
    public final void m83234h(d holder, Resource resource, Group group) {
        if (group.getIsFolder() == 1) {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private);
        } else if (group.getLogo_img() != null) {
            m83229c(holder.f77382c, ImageUrlBuilder.m98169l(group.getLogo_img().getLitimg()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getPhotoList() != null && !group.getPhotoList().isEmpty()) {
            m83229c(holder.f77382c, ImageUrlBuilder.m98169l(group.getPhotoList().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        }
        holder.f77382c.setVisibility(0);
        holder.f77383d.setText(group.getName());
        holder.f77383d.setVisibility(0);
        holder.f77389j.setText(this.f77373b.getString(C8207R.string.bookCollections_tag_group));
        holder.f77389j.setVisibility(0);
    }

    /* renamed from: i */
    public final void m83235i(d holder, Resource resource, NoteBook notebook) {
        if (notebook.getOpenedState() == 0) {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private_36dp);
        } else {
            holder.f77382c.setImageResource(C25727R.drawable.ic_folder_private);
        }
        holder.f77382c.setVisibility(0);
        holder.f77383d.setText(notebook.getName());
        holder.f77383d.setVisibility(0);
        holder.f77389j.setText(this.f77373b.getString(C8207R.string.bookCollections_note));
        holder.f77389j.setVisibility(0);
    }

    /* renamed from: p */
    public final void m83242p(d holder, Resource resource, ResNote resNote) {
        if (resNote.getImgs() != null && !resNote.getImgs().isEmpty()) {
            m83229c(holder.f77382c, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
        } else {
            m83229c(holder.f77382c, null, C25727R.drawable.ic_resource_note);
        }
        holder.f77383d.setText(resNote.getTitle());
        holder.f77383d.setVisibility(0);
    }

    /* renamed from: q */
    public final void m83243q(d holder, Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            m83229c(holder.f77382c, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
        } else {
            m83229c(holder.f77382c, null, C25727R.drawable.ic_resource_topic);
        }
        holder.f77383d.setText(resTopic.getTitle());
        holder.f77383d.setVisibility(0);
    }

    /* renamed from: u */
    public final void m83247u(d holder, Resource resource, YunPan yunPan) {
        if (!C26117w.m106865q(yunPan.getThumbnail())) {
            m83229c(holder.f77382c, yunPan.getThumbnail(), C8207R.drawable.ic_default_file);
        } else {
            holder.f77382c.setImageResource(C10355f0.m39444F(this.f77373b, yunPan));
        }
        holder.f77383d.setText(yunPan.getName());
        holder.f77383d.setVisibility(0);
    }
}
