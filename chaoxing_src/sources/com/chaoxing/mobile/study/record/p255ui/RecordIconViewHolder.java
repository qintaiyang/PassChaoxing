package com.chaoxing.mobile.study.record.p255ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.utils.C3734b;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.document.BookWeb;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.bean.SourceConfig;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.group.Group;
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
import com.chaoxing.mobile.resource.YunPan;
import com.chaoxing.mobile.resource.p246ui.ResCourseTask;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordIconViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public Context f83757a;

    /* renamed from: b */
    public RoundedImageView f83758b;

    /* renamed from: c */
    public TextView f83759c;

    /* renamed from: d */
    public ImageView f83760d;

    /* renamed from: e */
    public TextView f83761e;

    /* renamed from: f */
    public TextView f83762f;

    /* renamed from: g */
    public View f83763g;

    /* renamed from: m */
    private void m90797m(ImageView ivIcon, int iconID) {
        ivIcon.setVisibility(0);
        ComponentCallbacks2C5403c.m17354E(this.f83757a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: l */
    public void m90807l(ImageView ivIcon, String url, int defaultIcon) {
        ivIcon.setVisibility(0);
        ivIcon.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f83757a, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivIcon, defaultIcon);
    }

    /* renamed from: A */
    private void m90786A(Resource resource, ResNotice resNotice) {
        m90807l(this.f83758b, resNotice.getLogo(), C25727R.drawable.ic_resource_default);
        String title = resNotice.getTitle();
        if (C33960f.m137127c(title)) {
            if (resNotice.getSourceType() == 0) {
                title = "未命名的通知";
            } else if (resNotice.getSourceType() == 1000) {
                title = "未命名的站内信涵";
            }
        }
        this.f83762f.setText(title);
        this.f83762f.setVisibility(0);
    }

    /* renamed from: B */
    private void m90787B(Resource resource, Region region) {
        m90807l(this.f83758b, region.getAppLogo(), C25727R.drawable.ic_resource_default);
        this.f83762f.setText(region.getName());
        this.f83762f.setVisibility(0);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f83759c.setVisibility(0);
        }
    }

    /* renamed from: D */
    private void m90789D(Resource resource, ResLive resLive) {
        m90797m(this.f83758b, C8207R.drawable.ic_resource_live);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        this.f83762f.setText(title);
        this.f83762f.setVisibility(0);
    }

    /* renamed from: G */
    private void m90792G(Resource resource, ResVideo video) {
        m90807l(this.f83758b, video.getImgUrl(), C25727R.drawable.ic_resource_default);
        this.f83762f.setText(video.getTitle());
        this.f83762f.setVisibility(0);
        this.f83760d.setVisibility(0);
    }

    /* renamed from: H */
    private void m90793H(Resource resource, ResWeb resWeb) {
        String sourceDetail;
        m90807l(this.f83758b, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        this.f83762f.setText(resWeb.getResTitle());
        this.f83762f.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        if (sourceConfig != null) {
            sourceDetail = sourceConfig.getSourceDetail();
            if (sourceDetail == null) {
                String str = "";
                if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                    if (C26117w.m106865q(sourceConfig.getAuthor())) {
                        sourceDetail = "";
                    } else {
                        sourceDetail = "" + sourceConfig.getAuthor();
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        if (!C26117w.m106865q(sourceDetail)) {
                            sourceDetail = sourceDetail + C3734b.f7400h;
                        }
                        sourceDetail = sourceDetail + sourceConfig.getMagname();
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
                    if (C26117w.m106865q(sourceConfig.getIssue())) {
                        sourceDetail = str;
                    } else {
                        sourceDetail = str + "(" + sourceConfig.getIssue() + ")";
                    }
                    if (!C26117w.m106865q(sourceConfig.getPage())) {
                        if (!C26117w.m106865q(sourceDetail)) {
                            sourceDetail = sourceDetail + Constants.COLON_SEPARATOR;
                        }
                        sourceDetail = sourceDetail + sourceConfig.getPage() + C3734b.f7400h;
                    }
                } else {
                    sourceDetail = "";
                }
            }
        } else {
            sourceDetail = null;
        }
        if (C33960f.m137127c(sourceDetail)) {
            resWeb.getResContent();
        }
    }

    /* renamed from: I */
    private void m90794I(Resource resource, RssChannelInfo rss) {
        int i11 = C25727R.drawable.ic_resource_default;
        this.f83762f.setText(rss.getChannel());
        this.f83762f.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            this.f83762f.setVisibility(0);
            this.f83760d.setVisibility(0);
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            this.f83762f.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m90807l(this.f83758b, logoUrl, i11);
    }

    /* renamed from: K */
    private void m90795K(Resource resource, YunPan yunPan, ResourceLog resourceLog) {
        int iM39444F = C10355f0.m39444F(this.f83757a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        if (yunPan.isfile()) {
            m90807l(this.f83758b, strM39434A, iM39444F);
        } else if (yunPan.getShareInfo() != null) {
            m90797m(this.f83758b, C25727R.drawable.ic_cloud_share_folder);
        } else {
            m90797m(this.f83758b, C25727R.drawable.ic_folder_private);
        }
        this.f83762f.setText(yunPan.getName());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: k */
    private String m90796k(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: s */
    private void m90798s(Resource resource, Clazz clazz) {
        String str = clazz.course.imageurl;
        if (C26117w.m106852d(resource.getCataid(), "100000032")) {
            m90807l(this.f83758b, str, C25727R.drawable.ic_resource_default);
            this.f83762f.setText(clazz.course.name);
            this.f83762f.setVisibility(0);
        } else {
            m90807l(this.f83758b, str, C25727R.drawable.ic_resource_default);
            this.f83762f.setText(clazz.course.name);
            this.f83762f.setVisibility(0);
        }
    }

    /* renamed from: t */
    private void m90799t(Resource resource, Course course) {
        m90807l(this.f83758b, course.imageurl, C25727R.drawable.ic_resource_default);
        this.f83762f.setText(course.name);
        this.f83762f.setVisibility(0);
    }

    /* renamed from: u */
    private void m90800u(Resource resource, ExcellentCourse course) {
        m90807l(this.f83758b, course.getImageurl(), C25727R.drawable.ic_resource_default);
        this.f83762f.setText(course.getName());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: y */
    private void m90803y(Resource resource, ResMicroCourse microCourse) {
        m90807l(this.f83758b, microCourse.getCover(), C25727R.drawable.ic_resource_default);
        this.f83762f.setText(microCourse.getTitle());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: J */
    public final void m90805J(Object params) {
        String str;
        int iIntValue = params instanceof Integer ? ((Integer) params).intValue() : 0;
        TextView textView = this.f83761e;
        if (iIntValue > 99) {
            str = "99+";
        } else {
            str = iIntValue + "";
        }
        textView.setText(str);
        this.f83761e.setVisibility(iIntValue <= 0 ? 8 : 0);
    }

    /* renamed from: n */
    public void m90808n() {
        this.itemView.setTranslationZ(0.0f);
    }

    /* renamed from: o */
    public void m90809o() {
        this.itemView.setTranslationZ(10.0f);
    }

    /* renamed from: p */
    public void m90810p() {
        this.f83758b.setVisibility(8);
        this.f83759c.setVisibility(8);
        this.f83760d.setVisibility(8);
        this.f83761e.setVisibility(8);
        this.f83762f.setVisibility(8);
        this.f83762f.setTextColor(Color.parseColor("#333333"));
        this.f83762f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
    }

    /* renamed from: x */
    public final void m90813x(InviteCode inviteCode) {
        this.f83762f.setVisibility(0);
        this.f83762f.setText(inviteCode.getDisplayname());
        m90797m(this.f83758b, C8207R.drawable.ic_res_invite_code);
    }

    public RecordIconViewHolder(@NonNull View itemView) {
        super(itemView);
        this.f83757a = itemView.getContext();
        this.f83758b = (RoundedImageView) itemView.findViewById(C8207R.id.iv_icon);
        this.f83759c = (TextView) itemView.findViewById(C8207R.id.tv_create_tag);
        this.f83760d = (ImageView) itemView.findViewById(C8207R.id.iv_video_tag);
        this.f83761e = (TextView) itemView.findViewById(C8207R.id.tv_unread_count);
        this.f83762f = (TextView) itemView.findViewById(C8207R.id.tv_title);
        this.f83763g = itemView.findViewById(C8207R.id.view_divider_top);
    }

    /* renamed from: C */
    private void m90788C(Resource resource, ResCourseTask resCourseTask) {
        int activeType = resCourseTask.getActiveType();
        if (activeType == 2) {
            m90797m(this.f83758b, C8207R.drawable.course_task_sign_in_normal);
        } else if (activeType == 41) {
            m90797m(this.f83758b, C8207R.drawable.ic_source_ppt);
        } else {
            m90797m(this.f83758b, C25727R.drawable.ic_resource_default);
        }
        this.f83762f.setText(resCourseTask.getTitle());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: E */
    private void m90790E(Resource resource, ResNote resNote) {
        if (resNote.getImgs() != null && !resNote.getImgs().isEmpty()) {
            m90807l(this.f83758b, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
        } else {
            m90807l(this.f83758b, null, C25727R.drawable.ic_resource_note);
        }
        this.f83762f.setText(resNote.getTitle());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: F */
    private void m90791F(Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            m90807l(this.f83758b, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
        } else {
            m90807l(this.f83758b, null, C25727R.drawable.ic_resource_topic);
        }
        this.f83762f.setText(resTopic.getTitle());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: v */
    private void m90801v(Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            m90807l(this.f83758b, folder.getLogopath(), C25727R.drawable.ic_resource_default);
            this.f83762f.setText(folder.getFolderName());
            this.f83762f.setVisibility(0);
            return;
        }
        if (folder.getShareType() == 0) {
            m90797m(this.f83758b, C25727R.drawable.ic_folder_private);
        } else if (folder.getShareType() != 2 && folder.getShareType() == 3) {
            m90797m(this.f83758b, C25727R.drawable.ic_folder_private);
        } else {
            m90797m(this.f83758b, C25727R.drawable.ic_folder_private_36dp);
        }
        this.f83762f.setText(folder.getFolderName());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: w */
    private void m90802w(Resource resource, Group group) {
        if (group.getIsFolder() == 1) {
            m90797m(this.f83758b, C25727R.drawable.ic_folder_private);
        } else if (group.getLogo_img() != null) {
            m90807l(this.f83758b, ImageUrlBuilder.m98169l(group.getLogo_img().getLitimg()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getPhotoList() != null && !group.getPhotoList().isEmpty()) {
            m90807l(this.f83758b, ImageUrlBuilder.m98169l(group.getPhotoList().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getLogo() != null) {
            m90807l(this.f83758b, ImageUrlBuilder.m98169l(group.getLogo()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else {
            m90797m(this.f83758b, C25727R.drawable.ic_group_head_item);
        }
        this.f83762f.setText(group.getName());
        this.f83762f.setVisibility(0);
    }

    /* renamed from: z */
    private void m90804z(Resource resource, NoteBook notebook) {
        if (notebook.getCategory() == 5) {
            m90807l(this.f83758b, notebook.getLogo(), C8207R.drawable.icon_note_heji_default_logo);
            this.f83762f.setText(notebook.getName());
            this.f83762f.setVisibility(0);
        } else {
            if (notebook.getOpenedState() == 0) {
                m90797m(this.f83758b, C25727R.drawable.ic_folder_private_36dp);
            } else {
                m90797m(this.f83758b, C25727R.drawable.ic_folder_private);
            }
            this.f83762f.setText(notebook.getName());
            this.f83762f.setVisibility(0);
        }
    }

    /* renamed from: j */
    public void m90806j(ResourceLog resourceLog, int position) {
        Resource resource = resourceLog.getResource();
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            m90801v(resource, (FolderInfo) contents);
            return;
        }
        if (contents instanceof AppInfo) {
            m90811q(resourceLog, (AppInfo) contents);
            return;
        }
        if (contents instanceof RssChannelInfo) {
            m90794I(resource, (RssChannelInfo) contents);
            return;
        }
        if (contents instanceof Clazz) {
            m90798s(resource, (Clazz) contents);
            return;
        }
        if (contents instanceof Course) {
            m90799t(resource, (Course) contents);
            return;
        }
        if (contents instanceof ResVideo) {
            m90792G(resource, (ResVideo) contents);
            return;
        }
        if (contents instanceof ResWeb) {
            m90793H(resource, (ResWeb) contents);
            return;
        }
        if (contents instanceof Region) {
            m90787B(resource, (Region) contents);
            return;
        }
        if (contents instanceof YunPan) {
            m90795K(resource, (YunPan) contents, resourceLog);
            return;
        }
        if (contents instanceof ResTopic) {
            m90791F(resource, (ResTopic) contents);
            return;
        }
        if (contents instanceof ResNote) {
            m90790E(resource, (ResNote) contents);
            return;
        }
        if (contents instanceof Group) {
            m90802w(resource, (Group) contents);
            return;
        }
        if (contents instanceof NoteBook) {
            m90804z(resource, (NoteBook) contents);
            return;
        }
        if (contents instanceof ResMicroCourse) {
            m90803y(resource, (ResMicroCourse) contents);
            return;
        }
        if (contents instanceof ResNotice) {
            m90786A(resource, (ResNotice) contents);
            return;
        }
        if (contents instanceof ExcellentCourse) {
            m90800u(resource, (ExcellentCourse) contents);
            return;
        }
        if (contents instanceof ResLive) {
            m90789D(resource, (ResLive) contents);
            return;
        }
        if (contents instanceof ResCourseTask) {
            m90788C(resource, (ResCourseTask) contents);
            return;
        }
        if (contents instanceof InviteCode) {
            m90813x((InviteCode) contents);
        } else {
            if (contents instanceof BookWeb) {
                m90812r(resource, (BookWeb) contents);
                return;
            }
            m90797m(this.f83758b, C25727R.drawable.ic_resource_default);
            this.f83762f.setText(C8207R.string.string_home_not_support);
            this.f83762f.setVisibility(0);
        }
    }

    /* renamed from: q */
    public final void m90811q(ResourceLog resourceLog, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        this.f83762f.setText(appInfo.getName());
        this.f83762f.setVisibility(0);
        String logoUrl = appInfo.getLogoUrl();
        int i11 = C25727R.drawable.ic_resource_default;
        if (!C26117w.m106852d(cataId, "0") && !C26117w.m106852d(cataId, "100000009") && !C26117w.m106852d(cataId, "100000003")) {
            if (C26117w.m106852d(cataId, "100000001")) {
                appInfo.getAuthor();
            } else if (C26117w.m106852d(cataId, "100000006")) {
                appInfo.getUnit();
            }
        } else if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83757a.getString(C8207R.string.site_id_res_book_mark))) {
            i11 = C8207R.drawable.ic_resource_bookmark;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83757a.getString(C8207R.string.site_id_res_course))) {
            i11 = C8207R.drawable.ic_resource_course;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83757a.getString(C8207R.string.site_id_res_cloud))) {
            i11 = C8207R.drawable.ic_resource_cloud;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83757a.getString(C8207R.string.site_id_res_down))) {
            i11 = C8207R.drawable.img_downloadcenter;
        }
        m90807l(this.f83758b, logoUrl, i11);
        if (C26117w.m106852d(cataId, "100000009")) {
            Object params = resourceLog.getParams();
            if (C26117w.m106852d(appInfo.getAppId(), "res_shoujianxiang")) {
                m90805J(params);
            }
        }
    }

    /* renamed from: r */
    public final void m90812r(Resource resource, BookWeb bookWeb) {
        String coverUrl = bookWeb.getCoverUrl();
        if (!C33960f.m137127c(coverUrl)) {
            m90807l(this.f83758b, coverUrl, C8207R.drawable.ic_default_file);
        } else {
            m90797m(this.f83758b, C8207R.drawable.ic_epub_file);
        }
        this.f83762f.setText(bookWeb.getBookName());
        this.f83762f.setVisibility(0);
    }
}
