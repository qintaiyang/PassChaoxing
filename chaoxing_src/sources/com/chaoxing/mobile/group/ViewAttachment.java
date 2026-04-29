package com.chaoxing.mobile.group;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.Attachment;
import com.chaoxing.mobile.attachment.model.AttChatCourse;
import com.chaoxing.mobile.attachment.model.AttMission;
import com.chaoxing.mobile.chat.widget.ViewAttachmentChatCourse;
import com.chaoxing.mobile.chat.widget.ViewAttachmentChatGroup;
import com.chaoxing.mobile.chat.widget.ViewAttachmentLinker;
import com.chaoxing.mobile.chat.widget.ViewAttachmentLive;
import com.chaoxing.mobile.chat.widget.ViewAttachmentMapLocation;
import com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacket;
import com.chaoxing.mobile.chat.widget.ViewAttachmentRedPacketForChat;
import com.chaoxing.mobile.clouddisk.ViewAttachmentCloudFile;
import com.chaoxing.mobile.common.C10883e;
import com.chaoxing.mobile.fanya.ViewAttachmentCourse;
import com.chaoxing.mobile.group.widget.ViewAttachmentMission;
import com.chaoxing.mobile.main.branch.ViewAttachmentUserInfo;
import com.chaoxing.mobile.note.widget.ViewAttachmentNote;
import com.chaoxing.mobile.note.widget.ViewAttachmentNoteBook;
import com.chaoxing.mobile.note.widget.ViewAttachmentRemind;
import com.chaoxing.mobile.note.widget.ViewAttachmentVideo;
import com.chaoxing.mobile.note.widget.ViewAttachmentVoice;
import com.chaoxing.mobile.note.widget.ViewAttachmentWebPage;
import com.chaoxing.mobile.notify.widget.ViewAttachmentNotice;
import com.chaoxing.mobile.opencourse.ViewAttachmentCourseInfo;
import com.chaoxing.mobile.resource.ViewAttachmentStudyRoom;
import com.chaoxing.mobile.settings.ViewAttachmentAppDownload;
import p899qv.C39327a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ViewAttachment extends LinearLayout {

    /* renamed from: a */
    public ViewAttachment f46799a;

    /* renamed from: b */
    public InterfaceC13654a f46800b;

    /* renamed from: c */
    public View f46801c;

    /* renamed from: d */
    public Drawable f46802d;

    /* renamed from: e */
    public boolean f46803e;

    /* renamed from: f */
    public int f46804f;

    /* renamed from: g */
    public Attachment f46805g;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.ViewAttachment$a */
    public interface InterfaceC13654a {
        /* renamed from: a */
        void mo52512a();
    }

    public ViewAttachment(Context context) {
        super(context);
        this.f46803e = true;
        m52509b();
    }

    /* renamed from: b */
    private void m52509b() {
        setOrientation(1);
    }

    /* renamed from: a */
    public boolean mo38909a(boolean show) {
        return false;
    }

    /* renamed from: c */
    public void mo38883c(final Attachment attachment, boolean clickable) {
        m52510d(attachment, clickable, 0);
    }

    /* renamed from: e */
    public void m52511e(boolean show) {
        this.f46803e = show;
        ViewAttachment viewAttachment = this.f46799a;
        if (viewAttachment == null || viewAttachment.mo38909a(show)) {
            return;
        }
        if (show) {
            this.f46799a.f46801c.setBackgroundDrawable(this.f46802d);
        } else {
            this.f46799a.f46801c.setBackgroundColor(0);
        }
    }

    public View getContainer() {
        Attachment attachment = this.f46805g;
        if (attachment == null || this.f46799a == null) {
            return null;
        }
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            return ((ViewAttachmentTopic) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 2) {
            return ((ViewAttachmentNote) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 3 || attachmentType == 4 || attachmentType == 5 || attachmentType == 6) {
            return ((ViewAttachmentSubject) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 15) {
            AttChatCourse att_chat_course = this.f46805g.getAtt_chat_course();
            return (att_chat_course == null || att_chat_course.getType() != 4) ? ((ViewAttachmentChatCourse) this.f46799a).getRlcontainer() : ((ViewAttachmentLive) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 8) {
            return ((ViewAttachmentNotice) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 10 || attachmentType == 11) {
            return ((ViewAttachmentNoteBook) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 16) {
            return ((ViewAttachmentRegion) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 17) {
            return ((ViewAttachmentCourse) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 18) {
            return ((ViewAttachmentCloudFile) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 7) {
            return ((ViewAttachmentGroup) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 19) {
            return null;
        }
        if (attachmentType == 20) {
            return ((ViewAttachmentUserInfo) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 21) {
            return ((ViewAttachmentCourseInfo) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 23) {
            return ((ViewAttachmentChatGroup) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 22) {
            return ((ViewAttachmentStudyRoom) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 24) {
            return ((ViewAttachmentAppDownload) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 25) {
            return ((ViewAttachmentWebPage) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 26) {
            return ((ViewAttachmentVoice) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 27) {
            return ((ViewAttachmentRemind) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 29 || attachmentType == 28) {
            return ((ViewAttachmentVideo) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 30) {
            AttMission att_mission = this.f46805g.getAtt_mission();
            return (att_mission == null || att_mission.getAtype() != 17) ? (att_mission == null || att_mission.getAtype() != 37) ? ((ViewAttachmentMission) this.f46799a).getRlcontainer() : ((ViewAttachmentChatGroup) this.f46799a).getRlcontainer() : ((ViewAttachmentLive) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 31) {
            return ((ViewAttachmentLinker) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 33) {
            return ((ViewAttachmentMapLocation) this.f46799a).getRlcontainer();
        }
        if (attachmentType == 34) {
            return ((ViewAttachmentExam) this.f46799a).getRlcontainer();
        }
        return null;
    }

    public ViewAttachment getDataView() {
        return this.f46799a;
    }

    public ViewAttachment getViewAttachment() {
        return this.f46799a;
    }

    public void setDataView(ViewAttachment childView) {
        if (childView == null) {
            return;
        }
        removeAllViews();
        ViewGroup viewGroup = (ViewGroup) childView.getParent();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        this.f46799a = childView;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        this.f46799a.setFrom(this.f46804f);
        this.f46802d = this.f46799a.f46801c.getBackground();
        m52511e(this.f46803e);
        addView(this.f46799a, layoutParams);
    }

    public void setFrom(int from) {
        this.f46804f = from;
        ViewAttachment viewAttachment = this.f46799a;
        if (viewAttachment != null) {
            viewAttachment.setFrom(from);
        }
    }

    public void setOnContentLongClickListener(InterfaceC13654a onContentLongClickListener) {
        this.f46800b = onContentLongClickListener;
        ViewAttachment viewAttachment = this.f46799a;
        if (viewAttachment != null) {
            viewAttachment.setOnContentLongClickListener(onContentLongClickListener);
        }
    }

    /* renamed from: d */
    public void m52510d(final Attachment attachment, boolean clickable, int style) {
        LinearLayout.LayoutParams layoutParams;
        removeAllViews();
        this.f46805g = attachment;
        if (attachment == null) {
            return;
        }
        String str = null;
        this.f46799a = null;
        ViewGroup.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -2);
        int attachmentType = attachment.getAttachmentType();
        if (attachmentType == 1) {
            this.f46799a = new ViewAttachmentTopic(getContext());
        } else if (attachmentType == 2) {
            this.f46799a = new ViewAttachmentNote(getContext());
        } else if (attachmentType != 3 && attachmentType != 4 && attachmentType != 5 && attachmentType != 6) {
            if (attachmentType == 15) {
                AttChatCourse att_chat_course = attachment.getAtt_chat_course();
                if (att_chat_course != null && att_chat_course.getType() == 4) {
                    this.f46799a = new ViewAttachmentLive(getContext());
                } else {
                    this.f46799a = new ViewAttachmentChatCourse(getContext());
                }
            } else if (attachmentType == 8) {
                this.f46799a = new ViewAttachmentNotice(getContext());
            } else if (attachmentType != 10 && attachmentType != 11) {
                if (attachmentType == 16) {
                    this.f46799a = new ViewAttachmentRegion(getContext());
                } else if (attachmentType == 17) {
                    this.f46799a = new ViewAttachmentCourse(getContext());
                } else if (attachmentType == 18) {
                    this.f46799a = new ViewAttachmentCloudFile(getContext());
                } else if (attachmentType == 7) {
                    this.f46799a = new ViewAttachmentGroup(getContext());
                } else if (attachmentType == 19) {
                    if (C39327a.f143035m) {
                        if (this.f46804f == C10883e.f36879s) {
                            this.f46799a = new ViewAttachmentRedPacketForChat(getContext(), style);
                        } else {
                            this.f46799a = new ViewAttachmentRedPacket(getContext(), style);
                        }
                    } else {
                        str = "您的设备不支持该类型";
                    }
                } else if (attachmentType == 20) {
                    this.f46799a = new ViewAttachmentUserInfo(getContext());
                } else if (attachmentType == 21) {
                    this.f46799a = new ViewAttachmentCourseInfo(getContext());
                } else if (attachmentType == 23) {
                    this.f46799a = new ViewAttachmentChatGroup(getContext());
                } else if (attachmentType == 22) {
                    this.f46799a = new ViewAttachmentStudyRoom(getContext());
                } else if (attachmentType == 24) {
                    this.f46799a = new ViewAttachmentAppDownload(getContext());
                } else if (attachmentType == 25) {
                    this.f46799a = new ViewAttachmentWebPage(getContext());
                } else if (attachmentType == 26) {
                    this.f46799a = new ViewAttachmentVoice(getContext());
                } else if (attachmentType == 27) {
                    this.f46799a = new ViewAttachmentRemind(getContext());
                } else if (attachmentType != 29 && attachmentType != 28) {
                    if (attachmentType == 30) {
                        AttMission att_mission = attachment.getAtt_mission();
                        if (att_mission != null && att_mission.getAtype() == 17) {
                            this.f46799a = new ViewAttachmentLive(getContext());
                        } else if (att_mission != null && att_mission.getAtype() == 37) {
                            this.f46799a = new ViewAttachmentChatGroup(getContext());
                        } else {
                            this.f46799a = new ViewAttachmentMission(getContext());
                        }
                    } else if (attachmentType == 31) {
                        this.f46799a = new ViewAttachmentLinker(getContext());
                    } else if (attachmentType == 33) {
                        this.f46799a = new ViewAttachmentMapLocation(getContext());
                    } else if (attachmentType == 34) {
                        this.f46799a = new ViewAttachmentExam(getContext());
                    }
                } else {
                    this.f46799a = new ViewAttachmentVideo(getContext());
                }
            } else {
                this.f46799a = new ViewAttachmentNoteBook(getContext());
            }
        } else {
            this.f46799a = new ViewAttachmentSubject(getContext());
        }
        ViewAttachment viewAttachment = this.f46799a;
        if (viewAttachment != null) {
            viewAttachment.setFrom(this.f46804f);
            this.f46802d = this.f46799a.f46801c.getBackground();
            m52511e(this.f46803e);
            addView(this.f46799a, layoutParams2);
            this.f46799a.mo38883c(attachment, clickable);
            this.f46799a.setOnContentLongClickListener(this.f46800b);
            return;
        }
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setBackgroundResource(C8207R.drawable.bg_circle_border_f4f5f6);
        linearLayout.setGravity(16);
        linearLayout.setOrientation(0);
        ImageView imageView = new ImageView(getContext());
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams((int) C6514d.m23592a(getContext(), 50.0f), (int) C6514d.m23592a(getContext(), 50.0f));
        layoutParams3.setMargins((int) C6514d.m23592a(getContext(), 12.0f), (int) C6514d.m23592a(getContext(), 12.0f), 0, (int) C6514d.m23592a(getContext(), 12.0f));
        imageView.setImageResource(C8207R.drawable.icon_att_app_tag);
        linearLayout.addView(imageView, layoutParams3);
        TextView textView = new TextView(getContext());
        if (TextUtils.isEmpty(str)) {
            str = "您的设备不支持该类型，\n请升级客户端";
        }
        textView.setText(str);
        if (this.f46804f == C10883e.f36879s) {
            imageView.setVisibility(8);
            linearLayout.setBackgroundColor(-1);
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins((int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 6.0f), (int) C6514d.m23592a(getContext(), 6.0f));
        } else {
            layoutParams = new LinearLayout.LayoutParams(-1, -2);
            layoutParams.setMargins((int) C6514d.m23592a(getContext(), 12.0f), (int) C6514d.m23592a(getContext(), 12.0f), (int) C6514d.m23592a(getContext(), 12.0f), (int) C6514d.m23592a(getContext(), 12.0f));
        }
        linearLayout.addView(textView, layoutParams);
        addView(linearLayout, layoutParams);
    }

    public ViewAttachment(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.f46803e = true;
        m52509b();
    }
}
