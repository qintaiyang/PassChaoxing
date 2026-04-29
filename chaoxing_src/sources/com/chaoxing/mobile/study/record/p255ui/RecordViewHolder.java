package com.chaoxing.mobile.study.record.p255ui;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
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
import com.chaoxing.mobile.study.home.invitecode.InviteCode;
import com.chaoxing.mobile.util.C22785o0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.common.image.ImageUrlBuilder;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import com.fanzhou.util.C26119y;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class RecordViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: a */
    public Context f83764a;

    /* renamed from: b */
    public RoundedImageView f83765b;

    /* renamed from: c */
    public TextView f83766c;

    /* renamed from: d */
    public ImageView f83767d;

    /* renamed from: e */
    public TextView f83768e;

    /* renamed from: f */
    public TextView f83769f;

    /* renamed from: g */
    public ImageView f83770g;

    /* renamed from: h */
    public ImageView f83771h;

    /* renamed from: i */
    public TextView f83772i;

    /* renamed from: j */
    public ImageView f83773j;

    /* renamed from: k */
    public ImageView f83774k;

    /* renamed from: l */
    public ImageView f83775l;

    /* renamed from: m */
    public CheckBox f83776m;

    /* renamed from: n */
    private void m90828n(ImageView ivIcon, int iconID) {
        ivIcon.setVisibility(0);
        ComponentCallbacks2C5403c.m17354E(this.f83764a).mo17512p(Integer.valueOf(iconID)).m17547m1(ivIcon);
    }

    /* renamed from: m */
    public void m90839m(ImageView ivIcon, String url, int defaultIcon) {
        ivIcon.setVisibility(0);
        ivIcon.setImageResource(defaultIcon);
        if (C26117w.m106865q(url)) {
            return;
        }
        C26119y.m106942q(this.f83764a, ImageUrlBuilder.m98169l(url).m98180k(120).m98171b(), ivIcon, defaultIcon);
    }

    /* renamed from: B */
    private void m90815B(Resource resource, ResNotice resNotice) {
        m90839m(this.f83765b, resNotice.getLogo(), C25727R.drawable.ic_resource_default);
        String title = resNotice.getTitle();
        if (C33960f.m137127c(title)) {
            if (resNotice.getSourceType() == 0) {
                title = "未命名的通知";
            } else if (resNotice.getSourceType() == 1000) {
                title = "未命名的站内信涵";
            }
        }
        this.f83769f.setText(title);
        this.f83769f.setVisibility(0);
        this.f83772i.setText(resNotice.getCreaterName());
        this.f83772i.setVisibility(0);
    }

    /* renamed from: C */
    private void m90816C(Resource resource, Region region) {
        m90839m(this.f83765b, region.getAppLogo(), C25727R.drawable.ic_resource_default);
        this.f83769f.setText(region.getName());
        this.f83769f.setVisibility(0);
        if (C26117w.m106852d(region.getCreatorId(), AccountManager.m97946E().m97969F().getPuid())) {
            this.f83766c.setVisibility(0);
        }
    }

    /* renamed from: E */
    private void m90818E(Resource resource, ResLive resLive) {
        m90828n(this.f83765b, C8207R.drawable.ic_resource_live);
        String title = resLive.getTitle();
        if (C26117w.m106867s(title)) {
            title = "直播";
        }
        this.f83769f.setText(title);
        this.f83769f.setVisibility(0);
        String subTitle = resLive.getSubTitle();
        if (C26117w.m106867s(subTitle)) {
            this.f83772i.setVisibility(8);
        } else {
            this.f83772i.setText(subTitle);
            this.f83772i.setVisibility(0);
        }
    }

    /* renamed from: H */
    private void m90821H(Resource resource, ResVideo video) {
        m90839m(this.f83765b, video.getImgUrl(), C25727R.drawable.ic_resource_default);
        this.f83769f.setText(video.getTitle());
        this.f83769f.setVisibility(0);
        this.f83767d.setVisibility(0);
        if (C26117w.m106865q(video.getCreator())) {
            this.f83772i.setVisibility(8);
            return;
        }
        this.f83772i.setVisibility(0);
        this.f83772i.setText("讲师：" + video.getCreator());
    }

    /* renamed from: I */
    private void m90822I(Resource resource, ResWeb resWeb) {
        String resContent;
        m90839m(this.f83765b, resWeb.getResLogo(), C8207R.drawable.ic_resource_webview);
        this.f83769f.setText(resWeb.getResTitle());
        this.f83769f.setVisibility(0);
        SourceConfig sourceConfig = resWeb.getSourceConfig();
        if (sourceConfig != null) {
            resContent = sourceConfig.getSourceDetail();
            if (resContent == null) {
                String str = "";
                if (C26117w.m106852d(resWeb.getSourceConfig().getCataid(), "100000001")) {
                    if (C26117w.m106865q(sourceConfig.getAuthor())) {
                        resContent = "";
                    } else {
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
                        str = "" + sourceConfig.getAuthor() + C3734b.f7400h;
                    }
                    if (!C26117w.m106865q(sourceConfig.getMagname())) {
                        str = str + sourceConfig.getMagname() + ",";
                    }
                    if (!C26117w.m106865q(sourceConfig.getYear())) {
                        str = str + sourceConfig.getYear();
                    }
                    if (C26117w.m106865q(sourceConfig.getIssue())) {
                        resContent = str;
                    } else {
                        resContent = str + "(" + sourceConfig.getIssue() + ")";
                    }
                    if (!C26117w.m106865q(sourceConfig.getPage())) {
                        if (!C26117w.m106865q(resContent)) {
                            resContent = resContent + Constants.COLON_SEPARATOR;
                        }
                        resContent = resContent + sourceConfig.getPage() + C3734b.f7400h;
                    }
                } else {
                    resContent = "";
                }
            }
        } else {
            resContent = null;
        }
        if (C33960f.m137127c(resContent)) {
            resContent = resWeb.getResContent();
        }
        if (C26117w.m106865q(resContent)) {
            this.f83772i.setVisibility(8);
        } else {
            this.f83772i.setVisibility(0);
            this.f83772i.setText(resContent);
        }
    }

    /* renamed from: J */
    private void m90823J(Resource resource, RssChannelInfo rss) {
        int i11 = C25727R.drawable.ic_resource_default;
        this.f83769f.setText(rss.getChannel());
        this.f83769f.setVisibility(0);
        if (C26117w.m106852d(resource.getCataid(), "100000011")) {
            this.f83769f.setVisibility(0);
            this.f83767d.setVisibility(0);
            if (C26117w.m106865q(rss.getVideoOwner())) {
                this.f83772i.setVisibility(8);
            } else {
                this.f83772i.setVisibility(0);
                this.f83772i.setText("讲师：" + rss.getVideoOwner());
            }
        } else if (C26117w.m106852d(resource.getCataid(), "100000012")) {
            i11 = C8207R.drawable.iv_audio_nomal;
            this.f83769f.setCompoundDrawablesWithIntrinsicBounds(0, 0, C8207R.drawable.ic_play_tag, 0);
        }
        String logoUrl = rss.getLogoUrl();
        if (C26117w.m106865q(logoUrl)) {
            logoUrl = rss.getImgUrl();
        }
        m90839m(this.f83765b, logoUrl, i11);
    }

    /* renamed from: K */
    private void m90824K(Object params) {
        String str;
        int iIntValue = params instanceof Integer ? ((Integer) params).intValue() : 0;
        TextView textView = this.f83768e;
        if (iIntValue > 99) {
            str = "99+";
        } else {
            str = iIntValue + "";
        }
        textView.setText(str);
        this.f83768e.setVisibility(iIntValue <= 0 ? 8 : 0);
    }

    /* renamed from: L */
    private void m90825L(Resource resource, YunPan yunPan, ResourceLog resourceLog) {
        int iM39444F = C10355f0.m39444F(this.f83764a, yunPan);
        String thumbnail = yunPan.getThumbnail();
        String strM39434A = "";
        if ((C10355f0.m39467Z(yunPan) || C10355f0.m39515x0(yunPan)) && !C26117w.m106865q(thumbnail)) {
            strM39434A = C10355f0.m39434A(thumbnail, 100, 100, 50);
        }
        if (yunPan.isfile()) {
            m90839m(this.f83765b, strM39434A, iM39444F);
        } else if (yunPan.getShareInfo() != null) {
            m90828n(this.f83765b, C25727R.drawable.ic_cloud_share_folder);
            if (C33960f.m137137m(yunPan.getShareInfo().getOwner())) {
                CloudDiskFile1.FOLDER_TYPE folder_type = CloudDiskFile1.FOLDER_TYPE.RES_TYPE_YUNPAN_SHARED_RWFOLDER;
                if (Objects.equals(folder_type.name(), yunPan.getRestype()) && Objects.equals(AccountManager.m97946E().m97969F().getPuid(), yunPan.getShareInfo().getOwner())) {
                    if (yunPan.getShareInfo().getRw() != null && !C26117w.m106867s(yunPan.getShareInfo().getRw().getInviteCode())) {
                        this.f83772i.setText(this.f83764a.getResources().getString(C8207R.string.invite_code) + yunPan.getShareInfo().getRw().getInviteCode());
                        this.f83772i.setVisibility(0);
                    }
                } else if (Objects.equals(folder_type.name(), yunPan.getRestype()) && (resourceLog.getParams() instanceof ContactPersonInfo)) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) resourceLog.getParams();
                    if (contactPersonInfo == null || !C33960f.m137137m(contactPersonInfo.getName())) {
                        this.f83772i.setVisibility(8);
                    } else {
                        this.f83772i.setText(this.f83764a.getResources().getString(C8207R.string.cloud_folder_share_tip1) + contactPersonInfo.getName() + this.f83764a.getResources().getString(C8207R.string.cloud_folder_share_tip2));
                        this.f83772i.setVisibility(0);
                    }
                }
            }
        } else {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private);
        }
        this.f83769f.setText(yunPan.getName());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: k */
    private String m90826k(String key) {
        int iIndexOf = key.indexOf("_");
        return iIndexOf != -1 ? key.substring(iIndexOf + 1) : key;
    }

    /* renamed from: l */
    private void m90827l() {
        this.f83776m = (CheckBox) this.itemView.findViewById(C8207R.id.cb_select);
        this.f83775l = (ImageView) this.itemView.findViewById(C8207R.id.iv_option_left);
        this.f83765b = (RoundedImageView) this.itemView.findViewById(C8207R.id.iv_icon);
        this.f83766c = (TextView) this.itemView.findViewById(C8207R.id.tv_create_tag);
        this.f83767d = (ImageView) this.itemView.findViewById(C8207R.id.iv_video_tag);
        this.f83768e = (TextView) this.itemView.findViewById(C8207R.id.tv_unread_count);
        this.f83769f = (TextView) this.itemView.findViewById(C8207R.id.tv_title);
        this.f83770g = (ImageView) this.itemView.findViewById(C8207R.id.iv_tag);
        this.f83771h = (ImageView) this.itemView.findViewById(C8207R.id.iv_tag2);
        this.f83772i = (TextView) this.itemView.findViewById(C8207R.id.tv_content);
        this.f83773j = (ImageView) this.itemView.findViewById(C8207R.id.iv_option);
        this.f83774k = (ImageView) this.itemView.findViewById(C8207R.id.iv_option2);
    }

    /* renamed from: t */
    private void m90831t(Resource resource, Clazz clazz) {
        String str = clazz.course.imageurl;
        if (C26117w.m106852d(resource.getCataid(), "100000032")) {
            m90839m(this.f83765b, str, C25727R.drawable.ic_resource_default);
            this.f83769f.setText(clazz.course.name);
            this.f83769f.setVisibility(0);
            this.f83770g.setImageResource(C8207R.drawable.ic_record_teach);
            this.f83770g.setVisibility(0);
            return;
        }
        m90839m(this.f83765b, str, C25727R.drawable.ic_resource_default);
        this.f83769f.setText(clazz.course.name);
        this.f83769f.setVisibility(0);
        this.f83770g.setImageResource(C8207R.drawable.ic_record_course);
        this.f83770g.setVisibility(0);
    }

    /* renamed from: u */
    private void m90832u(Resource resource, Course course) {
        m90839m(this.f83765b, course.imageurl, C25727R.drawable.ic_resource_default);
        this.f83769f.setText(course.name);
        this.f83769f.setVisibility(0);
        this.f83770g.setImageResource(C8207R.drawable.ic_record_teach);
        this.f83770g.setVisibility(0);
    }

    /* renamed from: v */
    private void m90833v(Resource resource, ExcellentCourse course) {
        m90839m(this.f83765b, course.getImageurl(), C25727R.drawable.ic_resource_default);
        this.f83769f.setText(course.getName());
        this.f83769f.setVisibility(0);
        this.f83772i.setText(course.getTeacherfactor());
        this.f83772i.setVisibility(0);
    }

    /* renamed from: y */
    private void m90836y(InviteCode inviteCode) {
        this.f83769f.setVisibility(0);
        this.f83769f.setText(inviteCode.getDisplayname());
        this.f83772i.setVisibility(8);
        m90828n(this.f83765b, C8207R.drawable.ic_res_invite_code);
    }

    /* renamed from: z */
    private void m90837z(Resource resource, ResMicroCourse microCourse) {
        m90839m(this.f83765b, microCourse.getCover(), C25727R.drawable.ic_resource_default);
        this.f83769f.setText(microCourse.getTitle());
        this.f83769f.setVisibility(0);
        try {
            if (microCourse.getInsertTime() > 0) {
                this.f83772i.setText(C22785o0.m91435b(microCourse.getInsertTime()));
                this.f83772i.setVisibility(0);
            } else {
                this.f83772i.setVisibility(8);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        this.f83772i.setVisibility(0);
    }

    /* renamed from: o */
    public void mo90739o() {
        this.itemView.setTranslationZ(0.0f);
    }

    /* renamed from: p */
    public void mo90740p() {
        this.itemView.setTranslationZ(10.0f);
    }

    /* renamed from: q */
    public void m90840q() {
        this.f83776m.setVisibility(8);
        this.f83775l.setVisibility(8);
        this.f83765b.setVisibility(8);
        this.f83766c.setVisibility(8);
        this.f83767d.setVisibility(8);
        this.f83768e.setVisibility(8);
        this.f83769f.setVisibility(8);
        this.f83769f.setTextColor(Color.parseColor("#333333"));
        this.f83769f.setCompoundDrawablesWithIntrinsicBounds(0, 0, 0, 0);
        this.f83772i.setVisibility(8);
        this.f83770g.setVisibility(8);
        this.f83771h.setVisibility(8);
        this.f83773j.setVisibility(8);
        this.f83773j.setOnClickListener(null);
        this.f83773j.setClickable(false);
        this.f83774k.setVisibility(8);
        this.f83776m.setOnCheckedChangeListener(null);
    }

    public RecordViewHolder(View itemView) {
        super(itemView);
        this.f83764a = itemView.getContext();
        m90827l();
    }

    /* renamed from: A */
    private void m90814A(Resource resource, NoteBook notebook) {
        if (notebook.getCategory() == 5) {
            m90839m(this.f83765b, notebook.getLogo(), C8207R.drawable.icon_note_heji_default_logo);
            this.f83769f.setText(notebook.getName());
            this.f83769f.setVisibility(0);
            this.f83772i.setText(notebook.getAuthorName());
            this.f83772i.setVisibility(0);
            return;
        }
        if (notebook.getOpenedState() == 0) {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private_36dp);
        } else {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private);
        }
        this.f83769f.setText(notebook.getName());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: D */
    private void m90817D(Resource resource, ResCourseTask resCourseTask) {
        int activeType = resCourseTask.getActiveType();
        if (activeType == 2) {
            m90828n(this.f83765b, C8207R.drawable.course_task_sign_in_normal);
        } else if (activeType == 41) {
            m90828n(this.f83765b, C8207R.drawable.ic_source_ppt);
        } else {
            m90828n(this.f83765b, C25727R.drawable.ic_resource_default);
        }
        this.f83769f.setText(resCourseTask.getTitle());
        this.f83769f.setVisibility(0);
        this.f83772i.setVisibility(8);
    }

    /* renamed from: F */
    private void m90819F(Resource resource, ResNote resNote) {
        if (resNote.getImgs() != null && !resNote.getImgs().isEmpty()) {
            m90839m(this.f83765b, ImageUrlBuilder.m98169l(resNote.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_note);
        } else {
            m90839m(this.f83765b, null, C25727R.drawable.ic_resource_note);
        }
        this.f83769f.setText(resNote.getTitle());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: G */
    private void m90820G(Resource resource, ResTopic resTopic) {
        if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
            m90839m(this.f83765b, ImageUrlBuilder.m98169l(resTopic.getImgs().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_resource_topic);
        } else {
            m90839m(this.f83765b, null, C25727R.drawable.ic_resource_topic);
        }
        this.f83769f.setText(resTopic.getTitle());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: r */
    private void m90829r(ResourceLog resourceLog, AppInfo appInfo) {
        String cataId = appInfo.getCataId();
        this.f83769f.setText(appInfo.getName());
        this.f83769f.setVisibility(0);
        String logoUrl = appInfo.getLogoUrl();
        int i11 = C25727R.drawable.ic_resource_default;
        String unit = null;
        if (!C26117w.m106852d(cataId, "0") && !C26117w.m106852d(cataId, "100000009") && !C26117w.m106852d(cataId, "100000003")) {
            if (C26117w.m106852d(cataId, "100000001")) {
                unit = appInfo.getAuthor();
            } else if (C26117w.m106852d(cataId, "100000006")) {
                unit = appInfo.getUnit();
            }
        } else if (C26117w.m106852d(appInfo.getAppId(), "tushu")) {
            i11 = C8207R.drawable.home_icon_bookshelf;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83764a.getString(C8207R.string.site_id_res_book_mark))) {
            i11 = C8207R.drawable.ic_resource_bookmark;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83764a.getString(C8207R.string.site_id_res_course))) {
            i11 = C8207R.drawable.ic_resource_course;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83764a.getString(C8207R.string.site_id_res_cloud))) {
            i11 = C8207R.drawable.ic_resource_cloud;
        } else if (C26117w.m106852d(appInfo.getAppId(), this.f83764a.getString(C8207R.string.site_id_res_down))) {
            i11 = C8207R.drawable.img_downloadcenter;
        }
        m90839m(this.f83765b, logoUrl, i11);
        if (!C26117w.m106865q(unit)) {
            this.f83772i.setText(unit);
            this.f83772i.setVisibility(0);
        }
        if (C26117w.m106852d(cataId, "100000009")) {
            Object params = resourceLog.getParams();
            if (C26117w.m106852d(appInfo.getAppId(), "res_shoujianxiang")) {
                m90824K(params);
            }
        }
    }

    /* renamed from: s */
    private void m90830s(Resource resource, BookWeb bookWeb) {
        String coverUrl = bookWeb.getCoverUrl();
        if (!C33960f.m137127c(coverUrl)) {
            m90839m(this.f83765b, coverUrl, C8207R.drawable.ic_default_file);
        } else {
            m90828n(this.f83765b, C8207R.drawable.ic_epub_file);
        }
        this.f83769f.setText(bookWeb.getBookName());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: w */
    private void m90834w(Resource resource, FolderInfo folder) {
        if (C26117w.m106852d(resource.getCataid(), "100000014")) {
            m90839m(this.f83765b, folder.getLogopath(), C25727R.drawable.ic_resource_default);
            this.f83769f.setText(folder.getFolderName());
            this.f83769f.setVisibility(0);
            return;
        }
        if (folder.getShareType() == 0) {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private);
        } else if (folder.getShareType() != 2 && folder.getShareType() == 3) {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private);
        } else {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private_36dp);
        }
        this.f83769f.setText(folder.getFolderName());
        this.f83769f.setVisibility(0);
    }

    /* renamed from: x */
    private void m90835x(Resource resource, Group group) {
        if (group.getIsFolder() == 1) {
            m90828n(this.f83765b, C25727R.drawable.ic_folder_private);
        } else if (group.getLogo_img() != null) {
            m90839m(this.f83765b, ImageUrlBuilder.m98169l(group.getLogo_img().getLitimg()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getPhotoList() != null && !group.getPhotoList().isEmpty()) {
            m90839m(this.f83765b, ImageUrlBuilder.m98169l(group.getPhotoList().get(0)).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else if (group.getLogo() != null) {
            m90839m(this.f83765b, ImageUrlBuilder.m98169l(group.getLogo()).m98180k(120).m98171b(), C25727R.drawable.ic_group_head_item);
        } else {
            m90828n(this.f83765b, C25727R.drawable.ic_group_head_item);
        }
        this.f83769f.setText(group.getName());
        this.f83769f.setVisibility(0);
        this.f83770g.setImageResource(C8207R.drawable.ic_record_group);
        this.f83770g.setVisibility(0);
    }

    /* renamed from: j */
    public void m90838j(ResourceLog resourceLog, int position) {
        Resource resource = resourceLog.getResource();
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            m90834w(resource, (FolderInfo) contents);
            return;
        }
        if (contents instanceof AppInfo) {
            m90829r(resourceLog, (AppInfo) contents);
            return;
        }
        if (contents instanceof RssChannelInfo) {
            m90823J(resource, (RssChannelInfo) contents);
            return;
        }
        if (contents instanceof Clazz) {
            m90831t(resource, (Clazz) contents);
            return;
        }
        if (contents instanceof Course) {
            m90832u(resource, (Course) contents);
            return;
        }
        if (contents instanceof ResVideo) {
            m90821H(resource, (ResVideo) contents);
            return;
        }
        if (contents instanceof ResWeb) {
            m90822I(resource, (ResWeb) contents);
            return;
        }
        if (contents instanceof Region) {
            m90816C(resource, (Region) contents);
            return;
        }
        if (contents instanceof YunPan) {
            m90825L(resource, (YunPan) contents, resourceLog);
            return;
        }
        if (contents instanceof ResTopic) {
            m90820G(resource, (ResTopic) contents);
            return;
        }
        if (contents instanceof ResNote) {
            m90819F(resource, (ResNote) contents);
            return;
        }
        if (contents instanceof Group) {
            m90835x(resource, (Group) contents);
            return;
        }
        if (contents instanceof NoteBook) {
            m90814A(resource, (NoteBook) contents);
            return;
        }
        if (contents instanceof ResMicroCourse) {
            m90837z(resource, (ResMicroCourse) contents);
            return;
        }
        if (contents instanceof ResNotice) {
            m90815B(resource, (ResNotice) contents);
            return;
        }
        if (contents instanceof ExcellentCourse) {
            m90833v(resource, (ExcellentCourse) contents);
            return;
        }
        if (contents instanceof ResLive) {
            m90818E(resource, (ResLive) contents);
            return;
        }
        if (contents instanceof ResCourseTask) {
            m90817D(resource, (ResCourseTask) contents);
            return;
        }
        if (contents instanceof InviteCode) {
            m90836y((InviteCode) contents);
        } else {
            if (contents instanceof BookWeb) {
                m90830s(resource, (BookWeb) contents);
                return;
            }
            m90828n(this.f83765b, C25727R.drawable.ic_resource_default);
            this.f83769f.setText(C8207R.string.string_home_not_support);
            this.f83769f.setVisibility(0);
        }
    }
}
