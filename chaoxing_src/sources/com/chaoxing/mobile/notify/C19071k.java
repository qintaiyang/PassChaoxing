package com.chaoxing.mobile.notify;

import android.content.Context;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.NoticeRecentReceiverInfo;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import ie.C33960f;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p1063wv.C41243d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.k */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19071k {

    /* renamed from: b */
    public static final String f69730b = "k";

    /* renamed from: c */
    public static C19071k f69731c;

    /* renamed from: a */
    public Context f69732a;

    /* renamed from: c */
    public String m75061c(List<NoticeRecentReceiverInfo> recentReceivers) {
        if (C33960f.m137131g(recentReceivers)) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            if (recentReceivers.size() == 1) {
                jSONArray.put(m75063e(recentReceivers.get(0)));
            } else {
                Iterator<NoticeRecentReceiverInfo> it = recentReceivers.iterator();
                while (it.hasNext()) {
                    jSONArray.put(m75063e(it.next()));
                }
            }
            return jSONArray.toString();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f69730b, " getRecentReceiver ", e11);
            return "";
        }
    }

    /* renamed from: a */
    public static C19071k m75059a(Context context) {
        if (f69731c == null) {
            f69731c = new C19071k(context.getApplicationContext());
        }
        return f69731c;
    }

    /* renamed from: b */
    public String m75060b(NotifyHistory notifyHistory) {
        if (notifyHistory == null) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        try {
            if (notifyHistory.getTargetType() == 7) {
                List<NotifyHistory> listReceverGroup = notifyHistory.getListReceverGroup();
                if (!C33960f.m137131g(listReceverGroup)) {
                    Iterator<NotifyHistory> it = listReceverGroup.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(m75062d(it.next()));
                    }
                }
            } else {
                jSONArray.put(m75062d(notifyHistory));
            }
            return jSONArray.toString();
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22908e(f69730b, " getRecentReceiver ", e11);
            return "";
        }
    }

    /* renamed from: d */
    public final JSONObject m75062d(NotifyHistory history) {
        if (history == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("name", history.getName());
            int targetType = history.getTargetType();
            if (targetType == 2) {
                jSONObject.put("id", history.getId());
                Group group = history.getGroup();
                if (group == null) {
                    group = (Group) C41243d.m166798a().m107935r(history.getJson(), Group.class);
                }
                if (group != null) {
                    if (group.getLogo_img() != null) {
                        jSONArray.put(group.getLogo_img().getLitimg());
                    } else if (!C33960f.m137131g(group.getPhotoList())) {
                        Iterator<String> it = group.getPhotoList().iterator();
                        while (it.hasNext()) {
                            jSONArray.put(it.next());
                        }
                    }
                }
                targetType = 2;
            } else if (targetType == 1) {
                jSONObject.put("id", history.getId());
                ContactPersonInfo contactPersonInfo = history.getContactPersonInfo();
                if (contactPersonInfo == null) {
                    contactPersonInfo = (ContactPersonInfo) C41243d.m166798a().m107935r(history.getJson(), ContactPersonInfo.class);
                }
                if (contactPersonInfo != null) {
                    jSONArray.put(contactPersonInfo.getPic());
                }
                targetType = 1;
            } else if (targetType == 6) {
                jSONObject.put("id", history.getId());
                AttChatGroup attChatGroup = history.getAttChatGroup();
                if (attChatGroup == null) {
                    attChatGroup = (AttChatGroup) C41243d.m166798a().m107935r(history.getJson(), AttChatGroup.class);
                }
                if (attChatGroup != null && !C33960f.m137131g(attChatGroup.getListPic())) {
                    Iterator<String> it2 = attChatGroup.getListPic().iterator();
                    while (it2.hasNext()) {
                        jSONArray.put(it2.next());
                    }
                }
                targetType = 6;
            } else {
                int i11 = 3;
                if (targetType == 3) {
                    ContactsDepartmentInfo contactsDepartmentInfo = history.getContactsDepartmentInfo();
                    if (contactsDepartmentInfo == null) {
                        contactsDepartmentInfo = (ContactsDepartmentInfo) C41243d.m166798a().m107935r(history.getJson(), ContactsDepartmentInfo.class);
                    }
                    if (contactsDepartmentInfo != null) {
                        boolean z11 = contactsDepartmentInfo.getOpen() == 2 && C24169d.m98313e0(contactsDepartmentInfo.getFid());
                        if (contactsDepartmentInfo.getNoticeReceiveType() == 1 || z11) {
                            jSONObject.put("id", contactsDepartmentInfo.getFid());
                            jSONObject.put("fid", contactsDepartmentInfo.getFid());
                            jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, contactsDepartmentInfo.getId());
                            i11 = 16;
                        } else {
                            jSONObject.put("id", contactsDepartmentInfo.getId());
                        }
                        if (contactsDepartmentInfo.getOpen() == 2) {
                            jSONObject.put("funDept", 1);
                        } else {
                            jSONObject.put("funDept", 0);
                        }
                        targetType = i11;
                    } else {
                        targetType = 0;
                    }
                } else if (targetType == 14) {
                    jSONObject.put("id", ((CommonReceiver) C41243d.m166798a().m107935r(history.getJson(), CommonReceiver.class)).getId());
                    targetType = 14;
                } else if (targetType == 17) {
                    CommonReceiver commonReceiver = (CommonReceiver) C41243d.m166798a().m107935r(history.getJson(), CommonReceiver.class);
                    if (commonReceiver != null) {
                        jSONObject.put("id", commonReceiver.getId());
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(f69730b, " commonReceiver==NULL1 ");
                    }
                    targetType = 17;
                } else if (targetType == 18) {
                    CommonReceiver commonReceiver2 = (CommonReceiver) C41243d.m166798a().m107935r(history.getJson(), CommonReceiver.class);
                    if (commonReceiver2 != null) {
                        jSONObject.put("id", commonReceiver2.getId());
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(f69730b, " commonReceiver==NULL 2");
                    }
                    targetType = 18;
                } else if (targetType == 4) {
                    jSONObject.put("id", history.getId());
                    targetType = 4;
                } else {
                    CommonReceiver commonReceiver3 = (CommonReceiver) C41243d.m166798a().m107935r(history.getJson(), CommonReceiver.class);
                    if (commonReceiver3 != null) {
                        jSONObject.put("id", commonReceiver3.getId());
                        if (targetType != 19 && targetType != 20) {
                            jSONObject.put("fid", commonReceiver3.getId());
                        }
                        jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, commonReceiver3.getExt());
                    } else {
                        C6335d.m22919d().m23008u().mo22911w(f69730b, " commonReceiver==NULL3 ");
                    }
                }
            }
            jSONObject.put("type", targetType);
            jSONObject.put("pic", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f69730b, " getNoticeSelPersonInfo ", e11);
            return jSONObject;
        }
    }

    /* renamed from: e */
    public final JSONObject m75063e(NoticeRecentReceiverInfo receiverInfo) {
        if (receiverInfo == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject.put("name", receiverInfo.getName());
            int type = receiverInfo.getType();
            if (type == 2 || type == 1 || type == 6) {
                jSONObject.put("id", receiverInfo.getId());
                jSONArray.put((Object) receiverInfo.getPic());
            } else if (type == 3) {
                jSONObject.put("id", receiverInfo.getId());
                jSONObject.put("funDept", receiverInfo.getFunDept());
            } else if (type == 16) {
                jSONObject.put("id", receiverInfo.getId());
                jSONObject.put("fid", receiverInfo.getFid());
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, receiverInfo.getExt());
                jSONObject.put("funDept", receiverInfo.getFunDept());
            } else if (type == 14 || type == 17 || type == 18) {
                jSONObject.put("id", receiverInfo.getId());
            } else if (type == 15) {
                jSONObject.put("id", receiverInfo.getId());
                jSONObject.put("fid", receiverInfo.getFid());
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, receiverInfo.getExt());
            } else if (type == 4) {
                jSONObject.put("id", receiverInfo.getId());
            } else {
                jSONObject.put("id", receiverInfo.getId());
                jSONObject.put("fid", receiverInfo.getFid());
                jSONObject.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, receiverInfo.getExt());
                jSONArray.put((Object) receiverInfo.getPic());
            }
            jSONObject.put("type", type);
            jSONObject.put("pic", jSONArray);
            return jSONObject;
        } catch (JSONException e11) {
            C6335d.m22919d().m23008u().mo22908e(f69730b, " getNoticeSelPersonInfo ", e11);
            return jSONObject;
        }
    }

    public C19071k(Context mContext) {
        this.f69732a = mContext;
    }
}
