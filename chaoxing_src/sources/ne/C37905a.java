package ne;

import android.content.Context;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttCloudDiskFile;
import com.chaoxing.mobile.attachment.model.AttVoice;
import com.chaoxing.mobile.attachment.model.UserForwordInfo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.chaoxing.mobile.group.ImageSrc;
import com.chaoxing.mobile.group.UserProfile;
import com.fanzhou.C25727R;
import com.fanzhou.util.C26117w;
import ie.C33960f;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: ne.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C37905a {
    /* renamed from: a */
    public static UserForwordInfo m155907a(UserProfile user) {
        UserForwordInfo userForwordInfo = new UserForwordInfo();
        userForwordInfo.setUid(user.getUid());
        userForwordInfo.setDept(user.getDept());
        userForwordInfo.setEmail(user.getEmail());
        userForwordInfo.setExpireTime(user.getExpireTime());
        userForwordInfo.setFid(user.getFid());
        userForwordInfo.setHiddenDept(user.getHiddenDept());
        userForwordInfo.setHiddenEmail(user.getHiddenEmail());
        userForwordInfo.setHiddenName(user.getHiddenName());
        userForwordInfo.setHiddenPhone(user.getHiddenPhone());
        userForwordInfo.setHiddenSchoolName(user.getHiddenSchoolName());
        userForwordInfo.setInviteCode(user.getInviteCode());
        userForwordInfo.setIsShield(user.getIsShield());
        userForwordInfo.setMyFriendCount(user.getMyFriendCount());
        userForwordInfo.setMyReplyCount(user.getMyReplyCount());
        userForwordInfo.setMySpecialCount(user.getMySpecialCount());
        userForwordInfo.setMySpecialsSubCount(user.getMySpecialsSubCount());
        userForwordInfo.setMyStarCount(user.getMyStarCount());
        userForwordInfo.setName(user.getName());
        userForwordInfo.setNick(user.getNick());
        userForwordInfo.setOpenedNoteCount(user.getOpenedNoteCount());
        userForwordInfo.setPhone(user.getPhone());
        userForwordInfo.setPic(user.getPic());
        userForwordInfo.setPuid(user.getPuid());
        userForwordInfo.setReplyCount(user.getReplyCount());
        userForwordInfo.setRights(user.getRights());
        userForwordInfo.setSchoolname(user.getSchoolname());
        userForwordInfo.setSex(user.getSex());
        userForwordInfo.setUid(user.getUid());
        userForwordInfo.setTopicCount(user.getTopicCount());
        userForwordInfo.setShowQrcode(user.getShowQrcode());
        return userForwordInfo;
    }

    /* renamed from: c */
    public static ImageSrc m155909c(Context context, Attachment attachment) {
        ImageSrc imageSrc = new ImageSrc();
        if (attachment.getAtt_notice() != null) {
            imageSrc.setUrl(attachment.getAtt_notice().getLogo());
            return imageSrc;
        }
        if (attachment.getAtt_topic() != null) {
            imageSrc.setResouceId(C25727R.drawable.ic_resource_topic_40dp);
            return imageSrc;
        }
        if (attachment.getAtt_subject() != null) {
            if (attachment.getAtt_subject().getCategory() == 0) {
                imageSrc.setUrl(attachment.getAtt_subject().getSubjectLogo());
                return imageSrc;
            }
            if (attachment.getAtt_subject().getCategory() == 1) {
                imageSrc.setUrl(attachment.getAtt_subject().getChapterLogo());
                return imageSrc;
            }
        } else {
            if (attachment.getAtt_note() != null) {
                imageSrc.setResouceId(C25727R.drawable.ic_resource_note_40dp);
                return imageSrc;
            }
            if (attachment.getAtt_chat_course() != null) {
                imageSrc.setUrl(attachment.getAtt_chat_course().getLogo());
                return imageSrc;
            }
            if (attachment.getAtt_notebook() != null) {
                if (attachment.getAtt_notebook().getOpenedState() == 0) {
                    imageSrc.setResouceId(C25727R.drawable.ic_folder_private);
                    return imageSrc;
                }
                imageSrc.setResouceId(C25727R.drawable.ic_cloud_share_folder);
                return imageSrc;
            }
            if (attachment.getAtt_course() != null) {
                imageSrc.setUrl(attachment.getAtt_course().getKnowledgeLogo());
                return imageSrc;
            }
            if (attachment.getAtt_class_qrcode_info() != null) {
                imageSrc.setUrl(attachment.getAtt_class_qrcode_info().getCourseLogo());
                return imageSrc;
            }
            if (attachment.getAtt_micro_course() != null) {
                imageSrc.setUrl(attachment.getAtt_micro_course().getCover());
                return imageSrc;
            }
            if (attachment.getAtt_clouddisk() != null) {
                String thumbnail = attachment.getAtt_clouddisk().getThumbnail();
                if (C10355f0.m39465X(attachment.getAtt_clouddisk())) {
                    thumbnail = C26117w.m106865q(thumbnail) ? "" : C10355f0.m39434A(thumbnail, 100, 100, 50);
                }
                if (C26117w.m106867s(thumbnail)) {
                    imageSrc.setResouceId(C10355f0.m39440D(context, attachment.getAtt_clouddisk()));
                    return imageSrc;
                }
                imageSrc.setUrl(thumbnail);
                return imageSrc;
            }
            if (attachment.getAtt_cloudFolder() != null) {
                imageSrc.setResouceId(C25727R.drawable.ic_folder_private);
                return imageSrc;
            }
            if (attachment.getAtt_resource() == null) {
                if (attachment.getAttachmentType() == 37) {
                    imageSrc.setResouceId(C25727R.drawable.ic_folder_private);
                    return imageSrc;
                }
                if (attachment.getAtt_shareTeacherScreen() != null) {
                    imageSrc.setUrl(attachment.getAtt_shareTeacherScreen().getLogo());
                    return imageSrc;
                }
                imageSrc.setResouceId(C25727R.drawable.ic_resource_default);
                return imageSrc;
            }
            if (attachment.getAttachmentType() == 11) {
                try {
                    int iOptInt = new JSONObject(attachment.getAtt_resource().getContent()).optInt("shareType", 2);
                    if (iOptInt == 0) {
                        imageSrc.setResouceId(C25727R.drawable.ic_folder_private);
                        return imageSrc;
                    }
                    if (iOptInt == 2) {
                        imageSrc.setResouceId(C25727R.drawable.ic_folder_private_36dp);
                        return imageSrc;
                    }
                    if (iOptInt == 3) {
                        imageSrc.setResouceId(C25727R.drawable.ic_folder_private);
                        return imageSrc;
                    }
                } catch (JSONException e11) {
                    e11.printStackTrace();
                }
            }
        }
        return imageSrc;
    }

    /* renamed from: b */
    public static Attachment m155908b(Attachment attachmentCloudDiskFile) {
        Attachment attachment = null;
        if (!C10355f0.m39454M(attachmentCloudDiskFile)) {
            return null;
        }
        try {
            AttCloudDiskFile att_clouddisk = attachmentCloudDiskFile.getAtt_clouddisk();
            Attachment attachment2 = new Attachment();
            try {
                attachment2.setAttachmentType(26);
                AttVoice attVoice = new AttVoice();
                attVoice.setCreateTime(System.currentTimeMillis());
                try {
                    attVoice.setFileLength(Long.parseLong(att_clouddisk.getSize()));
                } catch (Exception unused) {
                }
                attVoice.setObjectId2(att_clouddisk.getObjectId());
                if (C33960f.m137127c(att_clouddisk.getObjectId())) {
                    attVoice.setObjectId2(att_clouddisk.getFileId());
                }
                attVoice.setObjectId(att_clouddisk.getCrc());
                attVoice.setFileTitle(att_clouddisk.getName());
                attVoice.setVoiceLength(att_clouddisk.getDuration());
                attVoice.setTitleEdited(1);
                attVoice.setFid(att_clouddisk.getFid());
                attVoice.setIsMirror(att_clouddisk.getIsMirror());
                attVoice.setMirrorConfig(att_clouddisk.getMirrorConfig());
                attachment2.setAtt_voice(attVoice);
                attachment2.setCid(attachmentCloudDiskFile.getCid());
                return attachment2;
            } catch (Exception e11) {
                e = e11;
                attachment = attachment2;
                e.printStackTrace();
                return attachment;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }
}
