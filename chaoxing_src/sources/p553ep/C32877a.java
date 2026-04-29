package p553ep;

import android.text.TextUtils;
import com.chaoxing.document.BookWeb;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.chaoxing.fanya.common.model.ExcellentCourse;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.app.AppInfo;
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
import com.chaoxing.mobile.rss.RssChannelInfo;
import com.chaoxing.mobile.study.home.invitecode.InviteCode;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ep.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32877a {
    /* renamed from: a */
    public static String m133675a(Resource resource) {
        if (resource == null) {
            return "";
        }
        Object contents = resource.getContents();
        return TextUtils.equals(resource.getCataid(), "100000001") ? ((AppInfo) contents).getAuthor() : TextUtils.equals(resource.getCataid(), "100000011") ? ((RssChannelInfo) contents).getVideoOwner() : TextUtils.equals(resource.getCataid(), "100000016") ? ((ResVideo) contents).getCreator() : TextUtils.equals(resource.getCataid(), "100000018") ? ((Region) contents).getCreatorName() : TextUtils.equals(resource.getCataid(), "100000020") ? ((ResTopic) contents).getCreaterName() : TextUtils.equals(resource.getCataid(), "100000021") ? ((ResNote) contents).getCreaterName() : TextUtils.equals(resource.getCataid(), "100000028") ? ((ResNotice) contents).getCreaterName() : TextUtils.equals(resource.getCataid(), "100000019") ? ((YunPan) contents).getAuthor() : TextUtils.equals(resource.getCataid(), "100000002") ? contents instanceof Course ? ((Course) contents).teacherfactor : contents instanceof Clazz ? ((Clazz) contents).course.teacherfactor : "" : "";
    }

    /* renamed from: c */
    public static String m133677c(Resource resource) {
        if (resource != null) {
            Object contents = resource.getContents();
            if (contents instanceof FolderInfo) {
                return ((FolderInfo) contents).getFolderName();
            }
            if (contents instanceof AppInfo) {
                return ((AppInfo) contents).getName();
            }
            if (contents instanceof RssChannelInfo) {
                return ((RssChannelInfo) contents).getChannel();
            }
            if (contents instanceof Clazz) {
                Course course = ((Clazz) contents).course;
                return course != null ? course.name : "";
            }
            if (contents instanceof Course) {
                return ((Course) contents).name;
            }
            if (contents instanceof ResVideo) {
                return ((ResVideo) contents).getTitle();
            }
            if (contents instanceof ResWeb) {
                return ((ResWeb) contents).getResTitle();
            }
            if (contents instanceof Region) {
                return ((Region) contents).getName();
            }
            if (contents instanceof YunPan) {
                return ((YunPan) contents).getName();
            }
            if (contents instanceof ResTopic) {
                return ((ResTopic) contents).getTitle();
            }
            if (contents instanceof ResNote) {
                return ((ResNote) contents).getTitle();
            }
            if (contents instanceof Group) {
                return ((Group) contents).getName();
            }
            if (contents instanceof NoteBook) {
                return ((NoteBook) contents).getName();
            }
            if (contents instanceof ResMicroCourse) {
                return ((ResMicroCourse) contents).getTitle();
            }
            if (contents instanceof ResNotice) {
                ResNotice resNotice = (ResNotice) contents;
                String title = resNotice.getTitle();
                if (TextUtils.isEmpty(title)) {
                    if (resNotice.getSourceType() == 0) {
                        return "未命名的通知";
                    }
                    if (resNotice.getSourceType() == 1000) {
                        return "未命名的站内信涵";
                    }
                }
                return title;
            }
            if (contents instanceof ExcellentCourse) {
                return ((ExcellentCourse) contents).getName();
            }
            if (contents instanceof ResLive) {
                String title2 = ((ResLive) contents).getTitle();
                return TextUtils.isEmpty(title2) ? "直播" : title2;
            }
            if (contents instanceof ResCourseTask) {
                return ((ResCourseTask) contents).getTitle();
            }
            if (contents instanceof InviteCode) {
                return ((InviteCode) contents).getDisplayname();
            }
            if (contents instanceof BookWeb) {
                return ((BookWeb) contents).getBookName();
            }
        }
        return "";
    }

    /* renamed from: b */
    public static String m133676b(Resource resource) {
        Object contents = resource.getContents();
        if (contents instanceof FolderInfo) {
            return "https://p.cldisk.com/star3/origin/1a8d4d3e4b82d079f1a61a0bdc2d8d15.png";
        }
        if (contents instanceof AppInfo) {
            return ((AppInfo) contents).getLogoUrl();
        }
        if (contents instanceof RssChannelInfo) {
            RssChannelInfo rssChannelInfo = (RssChannelInfo) contents;
            String logoUrl = rssChannelInfo.getLogoUrl();
            if (TextUtils.isEmpty(logoUrl)) {
                return rssChannelInfo.getImgUrl();
            }
            return logoUrl;
        }
        if (contents instanceof Clazz) {
            Course course = ((Clazz) contents).course;
            if (course != null) {
                return course.imageurl;
            }
        } else {
            if (contents instanceof Course) {
                return ((Course) contents).imageurl;
            }
            if (contents instanceof ResVideo) {
                return ((ResVideo) contents).getImgUrl();
            }
            if (contents instanceof ResWeb) {
                return ((ResWeb) contents).getResLogo();
            }
            if (contents instanceof Region) {
                return ((Region) contents).getAppLogo();
            }
            if (contents instanceof YunPan) {
                YunPan yunPan = (YunPan) contents;
                if (!yunPan.isfile()) {
                    return "https://p.cldisk.com/star3/origin/1a8d4d3e4b82d079f1a61a0bdc2d8d15.png";
                }
                String thumbnail = yunPan.getThumbnail();
                if (TextUtils.isEmpty(thumbnail)) {
                    return C10355f0.m39453L(C8104e.m30969l().m30979m(), yunPan);
                }
                return thumbnail;
            }
            if (contents instanceof ResTopic) {
                ResTopic resTopic = (ResTopic) contents;
                if (resTopic.getImgs() != null && !resTopic.getImgs().isEmpty()) {
                    return resTopic.getImgs().get(0);
                }
                return "https://p.cldisk.com/star3/origin/a172766ab4416e5884fcb881479fd243.png";
            }
            if (contents instanceof ResNote) {
                ResNote resNote = (ResNote) contents;
                if (resNote.getImgs() != null && !resNote.getImgs().isEmpty()) {
                    return resNote.getImgs().get(0);
                }
                return "https://p.cldisk.com/star3/origin/6e96eab3f0889b6d7b5d71dceafa9fd0.png";
            }
            if (contents instanceof Group) {
                Group group = (Group) contents;
                if (group.getIsFolder() == 1) {
                    return "https://p.cldisk.com/star3/origin/1a8d4d3e4b82d079f1a61a0bdc2d8d15.png";
                }
                if (group.getLogo_img() != null) {
                    return group.getLogo_img().getLitimg();
                }
                if (group.getPhotoList() != null && !group.getPhotoList().isEmpty()) {
                    return group.getPhotoList().get(0);
                }
                if (group.getLogo() != null) {
                    return group.getLogo();
                }
                return "https://p.cldisk.com/star3/origin/ee7598856cd90f9f0080b6573df97c51.png";
            }
            if (contents instanceof NoteBook) {
                NoteBook noteBook = (NoteBook) contents;
                if (noteBook.getCategory() != 5) {
                    return "https://p.cldisk.com/star3/origin/1a8d4d3e4b82d079f1a61a0bdc2d8d15.png";
                }
                return noteBook.getLogo();
            }
            if (contents instanceof ResMicroCourse) {
                return ((ResMicroCourse) contents).getCover();
            }
            if (contents instanceof ResNotice) {
                return ((ResNotice) contents).getLogo();
            }
            if (contents instanceof ExcellentCourse) {
                return ((ExcellentCourse) contents).getImageurl();
            }
            if (contents instanceof ResLive) {
                return ((ResLive) contents).getLogo();
            }
            if (contents instanceof ResCourseTask) {
                int activeType = ((ResCourseTask) contents).getActiveType();
                if (activeType == 2) {
                    return "https://p.cldisk.com/star3/origin/9df35c917b802da8c33c56a84dfef0e8.png";
                }
                if (activeType != 41) {
                    return "https://p.cldisk.com/star3/origin/fbd7a81cfdd9e439e73bed0d5f1e862f.png";
                }
                return "https://p.cldisk.com/star3/origin/2e8b80771ecfe92ee701b858e5bbd5fc.png";
            }
            if (contents instanceof InviteCode) {
                return "https://p.cldisk.com/star3/origin/8026e760a4edce85bfe88767ab8d3609.png";
            }
            if (contents instanceof BookWeb) {
                String coverUrl = ((BookWeb) contents).getCoverUrl();
                if (!TextUtils.isEmpty(coverUrl)) {
                    return coverUrl;
                }
                return "https://p.cldisk.com/star3/origin/0e382a293c0125572526af98b90a5e2b.png";
            }
        }
        return "https://p.cldisk.com/star3/origin/fbd7a81cfdd9e439e73bed0d5f1e862f.png";
    }
}
