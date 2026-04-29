package com.chaoxing.mobile.forward;

import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttSubject;
import com.chaoxing.mobile.attachment.model.AttVideo;
import com.chaoxing.mobile.clouddisk.C10355f0;
import com.fanzhou.util.C26117w;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.forward.j */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C13446j {

    /* renamed from: a */
    public static C13446j f46214a = new C13446j();

    /* renamed from: a */
    public boolean m51789a(ForwardParams params) {
        if (params == null) {
            return false;
        }
        if (params.getForwardMode() == 2) {
            if (params.getSourceData() != null && params.getSourceData().getPictureInfoList() != null && !params.getSourceData().getPictureInfoList().isEmpty() && params.getSourceData().getPictureInfoList().get(0) != null) {
                ForwardPictureInfo forwardPictureInfo = params.getSourceData().getPictureInfoList().get(0);
                if (forwardPictureInfo.getNeedForward() == 1 && !C26117w.m106867s(forwardPictureInfo.getLocalPath())) {
                    return true;
                }
            }
            return false;
        }
        if (params.getAttachmentList() != null && !params.getAttachmentList().isEmpty()) {
            Attachment attachment = params.getAttachmentList().get(0);
            int attachmentType = attachment.getAttachmentType();
            if (attachmentType == 1) {
                return m51801m(attachment);
            }
            if (attachmentType == 2) {
                return m51798j(attachment);
            }
            if (attachmentType != 3 && attachmentType != 4 && attachmentType != 5 && attachmentType != 6) {
                if (attachmentType == 15) {
                    return m51793e(attachment);
                }
                if (attachmentType == 18) {
                    return m51792d(attachment);
                }
                if (attachmentType == 29) {
                    return m51802n(attachment);
                }
                if (attachmentType == 23) {
                    return m51790b(attachment);
                }
                if (attachmentType == 7) {
                    return m51796h(attachment);
                }
                if (attachmentType == 25) {
                    return m51803o(attachment);
                }
                if (attachmentType == 17) {
                    return m51794f(attachment);
                }
                if (attachmentType == 41) {
                    return m51797i(attachment);
                }
                if (attachmentType == 44) {
                    return m51791c(attachment);
                }
                if (attachmentType == 8) {
                    return m51799k(attachment);
                }
                return false;
            }
            if (attachment.getAtt_subject() != null && attachment.getAtt_subject().getSettings() != null) {
                return m51800l(attachment);
            }
        }
        return false;
    }

    /* renamed from: d */
    public final boolean m51792d(Attachment attachment) {
        if (attachment == null || attachment.getAtt_clouddisk() == null) {
            return false;
        }
        if (C10355f0.m39511v0(attachment.getAtt_clouddisk()) && C39327a.f143009O) {
            return false;
        }
        return !C10355f0.m39465X(attachment.getAtt_clouddisk());
    }

    /* renamed from: n */
    public final boolean m51802n(Attachment attachment) {
        AttVideo att_video;
        return (attachment == null || attachment.getAtt_video() == null || C39327a.f143009O || (att_video = attachment.getAtt_video()) == null || C26117w.m106867s(att_video.getObjectId2())) ? false : true;
    }

    /* renamed from: p */
    public static C13446j m51788p() {
        return f46214a;
    }

    /* renamed from: b */
    public final boolean m51790b(Attachment attachment) {
        return (attachment == null || attachment.getAtt_chat_group() == null) ? false : true;
    }

    /* renamed from: e */
    public final boolean m51793e(Attachment attachment) {
        if (attachment == null || attachment.getAtt_chat_course() == null || attachment.getAtt_chat_course().getType() != 4) {
            return false;
        }
        return !C26117w.m106867s(C13449m.m51840b0(attachment));
    }

    /* renamed from: h */
    public final boolean m51796h(Attachment attachment) {
        if (attachment == null || attachment.getAtt_group() == null || C39327a.f143039q) {
            return false;
        }
        return !C26117w.m106867s(attachment.getAtt_group().getShareUrl());
    }

    /* renamed from: o */
    public final boolean m51803o(Attachment attachment) {
        if (attachment == null || attachment.getAtt_web() == null) {
            return false;
        }
        return !C26117w.m106867s(attachment.getAtt_web().getUrl());
    }

    /* renamed from: c */
    public final boolean m51791c(Attachment attachment) {
        if (attachment.getAtt_class_qrcode_info() != null) {
            return !C26117w.m106867s(r1.getUrl());
        }
        return false;
    }

    /* renamed from: f */
    public final boolean m51794f(Attachment attachment) {
        if (attachment.getAtt_course() == null) {
            return false;
        }
        return !C26117w.m106867s(r1.getKnowledgeUrl());
    }

    /* renamed from: g */
    public final boolean m51795g(Attachment attachment) {
        return !C26117w.m106867s(C13449m.m51836Z(attachment));
    }

    /* renamed from: i */
    public final boolean m51797i(Attachment attachment) {
        if (attachment.getAtt_micro_course() == null) {
            return false;
        }
        return !C26117w.m106867s(r1.getUrl());
    }

    /* renamed from: j */
    public final boolean m51798j(Attachment attachment) {
        if (attachment.getAtt_note() == null) {
            return false;
        }
        return !C26117w.m106867s(r1.getShareUrl());
    }

    /* renamed from: k */
    public final boolean m51799k(Attachment attachment) {
        if (attachment.getAtt_notice() != null) {
            return !C26117w.m106867s(r1.getShareUrl());
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m51800l(Attachment attachment) {
        String chapterLink;
        AttSubject att_subject = attachment.getAtt_subject();
        if (att_subject == null) {
            return false;
        }
        if (attachment.getAttachmentType() == 6) {
            if (att_subject.getCategory() == 0) {
                chapterLink = att_subject.getSubjectLink();
            } else if (att_subject.getCategory() == 1) {
                chapterLink = att_subject.getChapterLink();
            } else {
                chapterLink = null;
            }
        } else if (att_subject.getCategory() == 0) {
            chapterLink = att_subject.getSubjectLink();
        } else if (att_subject.getCategory() == 1) {
            chapterLink = att_subject.getChapterLink();
        }
        return !C26117w.m106867s(chapterLink);
    }

    /* renamed from: m */
    public final boolean m51801m(Attachment attachment) {
        if (attachment.getAtt_topic() != null && !C39327a.f143039q) {
            return !C26117w.m106867s(r2.getShareUrl());
        }
        return false;
    }
}
