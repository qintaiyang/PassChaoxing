package com.chaoxing.mobile.study.home.record.adapter.viewholder;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.ComponentCallbacks2C5403c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.app.AppInfo;
import com.chaoxing.mobile.attachment.model.Region;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.clouddisk.bean.CloudDiskFile1;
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
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import ie.C33960f;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordAddViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public Context f83600a;

    /* renamed from: b */
    public ImageView f83601b;

    /* renamed from: c */
    public TextView f83602c;

    /* renamed from: d */
    public ImageView f83603d;

    /* renamed from: m */
    private void m90560m(ImageView ivIcon, int iconID) {
        ivIcon.setVisibility(0);
        ComponentCallbacks2C5403c.m17354E(this.f83600a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: l */
    public void m90567l(ImageView ivIcon, String url, int defaultIcon) {
        ivIcon.setVisibility(0);
        ivIcon.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f83600a, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivIcon, defaultIcon);
    }

    /* renamed from: k */
    private String m90559k(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: B */
    public final void m90562B(Resource resource, ResVideo video) {
        m90567l(this.f83601b, video.getImgUrl(), C25727R.drawable.ic_resource_default);
        this.f83602c.setText(video.getTitle());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: C */
    public final void m90563C(Resource resource, ResWeb resWeb) {
        m90567l(this.f83601b, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        this.f83602c.setText(resWeb.getResTitle());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: D */
    public final void m90564D(Resource resource, RssChannelInfo rss) {
        int i11 = C25727R.drawable.ic_resource_default;
        this.f83602c.setText(rss.getChannel());
        this.f83602c.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            this.f83602c.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m90567l(this.f83601b, logoUrl, i11);
    }

    /* renamed from: o */
    public final void m90569o(Resource resource, Clazz clazz) {
        String str = clazz.course.imageurl;
        if (C26117w.m106852d(resource.getCataid(), "100000032")) {
            m90567l(this.f83601b, str, C25727R.drawable.ic_resource_default);
            this.f83602c.setText(clazz.course.name);
            this.f83602c.setVisibility(0);
        } else {
            m90567l(this.f83601b, str, C25727R.drawable.ic_resource_default);
            this.f83602c.setText(clazz.course.name);
            this.f83602c.setVisibility(0);
        }
    }

    /* renamed from: p */
    public final void m90570p(Resource resource, Course course) {
        m90567l(this.f83601b, course.imageurl, C25727R.drawable.ic_resource_default);
        this.f83602c.setText(course.name);
        this.f83602c.setVisibility(0);
    }

    /* renamed from: q */
    public final void m90571q(Resource resource, ExcellentCourse course) {
        m90567l(this.f83601b, course.getImageurl(), C25727R.drawable.ic_resource_default);
        this.f83602c.setText(course.getName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: t */
    public final void m90574t(Resource resource, ResMicroCourse microCourse) {
        m90567l(this.f83601b, microCourse.getCover(), C25727R.drawable.ic_resource_default);
        this.f83602c.setText(microCourse.getTitle());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: v */
    public final void m90576v(Resource resource, ResNotice resNotice) {
        m90567l(this.f83601b, resNotice.getLogo(), C25727R.drawable.ic_resource_default);
        String title = resNotice.getTitle();
        if (C33960f.m137127c(title)) {
            if (resNotice.getSourceType() == 0) {
                title = "未命名的通知";
            } else if (resNotice.getSourceType() == 1000) {
                title = "未命名的站内信涵";
            }
        }
        this.f83602c.setText(title);
        this.f83602c.setVisibility(0);
    }

    /* renamed from: w */
    public final void m90577w(Resource resource, Region region) {
        m90567l(this.f83601b, region.getAppLogo(), C25727R.drawable.ic_resource_default);
        this.f83602c.setText(region.getName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: y */
    public final void m90579y(Resource resource, ResLive resLive) {
        m90560m(this.f83601b, C8207R.drawable.ic_resource_live);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        this.f83602c.setText(title);
        this.f83602c.setVisibility(0);
        resLive.getSubTitle();
    }

    public RecordAddViewHolder(View itemView) {
        super(itemView);
        this.f83600a = itemView.getContext();
        this.f83601b = (ImageView) itemView.findViewById(C8207R.id.iv_record_icon);
        this.f83603d = (ImageView) itemView.findViewById(C8207R.id.iv_record_option);
        this.f83602c = (TextView) itemView.findViewById(C8207R.id.tv_record_title);
    }

    /* renamed from: A */
    public final void m90561A(Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            m90567l(this.f83601b, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
        } else {
            m90567l(this.f83601b, null, C25727R.drawable.ic_resource_topic);
        }
        this.f83602c.setText(resTopic.getTitle());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: E */
    public final void m90565E(Resource resource, YunPan yunPan, ResourceLog resourceLog) {
        ContactPersonInfo contactPersonInfo;
        if (!C26117w.m106865q(yunPan.getThumbnail())) {
            m90567l(this.f83601b, yunPan.getThumbnail(), C8207R.drawable.ic_default_file);
        } else {
            if (!yunPan.isfile()) {
                if (yunPan.getShareInfo() != null) {
                    m90560m(this.f83601b, C25727R.drawable.ic_cloud_share_folder);
                    if (C33960f.m137137m(yunPan.getShareInfo().getOwner())) {
                        CloudDiskFile1.FOLDER_TYPE folder_type = CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER;
                        if (Objects.equals(folder_type.name(), yunPan.getRestype()) && Objects.equals(AccountManager.m97946E().m97969F().getPuid(), yunPan.getShareInfo().getOwner())) {
                            if (yunPan.getShareInfo().getRw() != null) {
                                C26117w.m106867s(yunPan.getShareInfo().getRw().getInviteCode());
                            }
                        } else if (Objects.equals(folder_type.name(), yunPan.getRestype()) && (resourceLog.getParams() instanceof ContactPersonInfo) && (contactPersonInfo = (ContactPersonInfo) resourceLog.getParams()) != null) {
                            C33960f.m137137m(contactPersonInfo.getName());
                        }
                    }
                } else {
                    m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
                }
            } else {
                m90567l(this.f83601b, yunPan.getThumbnail(), C8207R.drawable.ic_default_file);
            }
            if (!yunPan.isfile()) {
                if (Objects.equals(CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER.name(), yunPan.getRestype())) {
                    if (yunPan.getShareInfo() != null && C33960f.m137137m(yunPan.getShareInfo().getOwner())) {
                        if (Objects.equals(yunPan.getShareInfo().getOwner(), AccountManager.m97946E().m97969F().getPuid())) {
                            m90560m(this.f83601b, C25727R.drawable.ic_cloud_share_folder);
                        } else {
                            m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
                        }
                    }
                } else {
                    m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
                }
            } else {
                m90560m(this.f83601b, C10355f0.m39444F(this.f83600a, yunPan));
            }
        }
        this.f83602c.setText(yunPan.getName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: j */
    public void m90566j(ResourceLog resourceLog) {
        Resource resource = resourceLog.getResource();
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            m90572r(resource, (FolderInfo) contents);
            return;
        }
        if (contents instanceof AppInfo) {
            m90568n(resource, (AppInfo) contents);
            return;
        }
        if (contents instanceof RssChannelInfo) {
            m90564D(resource, (RssChannelInfo) contents);
            return;
        }
        if (contents instanceof Clazz) {
            m90569o(resource, (Clazz) contents);
            return;
        }
        if (contents instanceof Course) {
            m90570p(resource, (Course) contents);
            return;
        }
        if (contents instanceof ResVideo) {
            m90562B(resource, (ResVideo) contents);
            return;
        }
        if (contents instanceof ResWeb) {
            m90563C(resource, (ResWeb) contents);
            return;
        }
        if (contents instanceof Region) {
            m90577w(resource, (Region) contents);
            return;
        }
        if (contents instanceof YunPan) {
            m90565E(resource, (YunPan) contents, resourceLog);
            return;
        }
        if (contents instanceof ResTopic) {
            m90561A(resource, (ResTopic) contents);
            return;
        }
        if (contents instanceof ResNote) {
            m90580z(resource, (ResNote) contents);
            return;
        }
        if (contents instanceof Group) {
            m90573s(resource, (Group) contents);
            return;
        }
        if (contents instanceof NoteBook) {
            m90575u(resource, (NoteBook) contents);
            return;
        }
        if (contents instanceof ResMicroCourse) {
            m90574t(resource, (ResMicroCourse) contents);
            return;
        }
        if (contents instanceof ResNotice) {
            m90576v(resource, (ResNotice) contents);
            return;
        }
        if (contents instanceof ExcellentCourse) {
            m90571q(resource, (ExcellentCourse) contents);
            return;
        }
        if (contents instanceof ResLive) {
            m90579y(resource, (ResLive) contents);
        } else {
            if (contents instanceof ResCourseTask) {
                m90578x(resource, (ResCourseTask) contents);
                return;
            }
            m90560m(this.f83601b, C25727R.drawable.ic_resource_default);
            this.f83602c.setText(C8207R.string.string_home_not_support);
            this.f83602c.setVisibility(0);
        }
    }

    /* renamed from: n */
    public final void m90568n(Resource resource, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        this.f83602c.setText(appInfo.getName());
        this.f83602c.setVisibility(0);
        String logoUrl = appInfo.getLogoUrl();
        int i11 = C25727R.drawable.ic_resource_default;
        if (C26117w.m106852d(cataId, "0") || C26117w.m106852d(cataId, "100000009") || C26117w.m106852d(cataId, "100000003")) {
            if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
                i11 = C8207R.drawable.home_icon_bookshelf;
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f83600a.getString(C8207R.string.site_id_res_book_mark))) {
                i11 = C8207R.drawable.ic_resource_bookmark;
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f83600a.getString(C8207R.string.site_id_res_course))) {
                i11 = C8207R.drawable.ic_resource_course;
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f83600a.getString(C8207R.string.site_id_res_cloud))) {
                i11 = C8207R.drawable.ic_resource_cloud;
            } else if (C26117w.m106852d(appInfo.getAppId(), this.f83600a.getString(C8207R.string.site_id_res_down))) {
                i11 = C8207R.drawable.img_downloadcenter;
            }
        }
        m90567l(this.f83601b, logoUrl, i11);
    }

    /* renamed from: r */
    public final void m90572r(Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            m90567l(this.f83601b, folder.getLogopath(), C25727R.drawable.ic_resource_default);
            this.f83602c.setText(folder.getFolderName());
            this.f83602c.setVisibility(0);
            return;
        }
        if (folder.getShareType() == 0) {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
        } else if (folder.getShareType() != 2 && folder.getShareType() == 3) {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
        } else {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private_36dp);
        }
        this.f83602c.setText(folder.getFolderName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: s */
    public final void m90573s(Resource resource, Group group) {
        if (group.getIsFolder() == 1) {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
        } else if (group.getLogo_img() != null) {
            m90567l(this.f83601b, ImageUrlBuilder.m98169l(group.getLogo_img().getLitimg()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getPhotoList() != null && !group.getPhotoList().isEmpty()) {
            m90567l(this.f83601b, ImageUrlBuilder.m98169l(group.getPhotoList().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else {
            m90560m(this.f83601b, C25727R.drawable.ic_group_head_item);
        }
        this.f83602c.setText(group.getName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: u */
    public final void m90575u(Resource resource, NoteBook notebook) {
        if (notebook.getOpenedState() == 0) {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private_36dp);
        } else {
            m90560m(this.f83601b, C25727R.drawable.ic_folder_private);
        }
        this.f83602c.setText(notebook.getName());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: x */
    public final void m90578x(Resource resource, ResCourseTask resCourseTask) {
        int activeType = resCourseTask.getActiveType();
        if (activeType == 2) {
            m90560m(this.f83601b, C8207R.drawable.course_task_sign_in_normal);
        } else if (activeType == 41) {
            m90560m(this.f83601b, C8207R.drawable.ic_source_ppt);
        } else {
            m90560m(this.f83601b, C25727R.drawable.ic_resource_default);
        }
        this.f83602c.setText(resCourseTask.getTitle());
        this.f83602c.setVisibility(0);
    }

    /* renamed from: z */
    public final void m90580z(Resource resource, ResNote resNote) {
        if (resNote.getImgs() != null && !resNote.getImgs().isEmpty()) {
            m90567l(this.f83601b, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
        } else {
            m90567l(this.f83601b, null, C25727R.drawable.ic_resource_note);
        }
        this.f83602c.setText(resNote.getTitle());
        this.f83602c.setVisibility(0);
    }
}
