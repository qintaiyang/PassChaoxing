package com.chaoxing.mobile.notify;

import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.core.C6759c;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.study.contacts.C24207u;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import ie.C33960f;
import java.util.ArrayList;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.notify.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C19065e {

    /* renamed from: a */
    public static final String f69661a = "NoticeAliasNameManager";

    /* renamed from: b */
    public static C19065e f69662b;

    /* renamed from: a */
    public static C19065e m74966a() {
        if (f69662b == null) {
            synchronized (C19064d.class) {
                try {
                    if (f69662b == null) {
                        f69662b = new C19065e();
                    }
                } finally {
                }
            }
        }
        return f69662b;
    }

    /* renamed from: b */
    public String m74967b(ContactPersonInfo person) {
        return person != null ? !TextUtils.isEmpty(person.getPuid()) ? m74968c(person.getPuid()) : !TextUtils.isEmpty(person.getUid()) ? m74969d(person.getUid()) : person.getShowName() : "";
    }

    /* renamed from: e */
    public List<ContactPersonInfo> m74970e(String alias) {
        return TextUtils.isEmpty(alias) ? new ArrayList() : C24207u.m98746M(C6759c.m24570a()).m98788K(alias);
    }

    /* renamed from: f */
    public String m74971f(String selPersonInfoStr) {
        SelPersonInfo selPersonInfo;
        SelDataInfo selDataInfo;
        try {
            selPersonInfo = (SelPersonInfo) C40262a.m163448a(selPersonInfoStr, SelPersonInfo.class);
        } catch (Exception e11) {
            C6335d.m22919d().m23008u().mo22955z(f69661a, e11);
            selPersonInfo = null;
        }
        StringBuilder sb2 = new StringBuilder();
        if (selPersonInfo != null && (selDataInfo = selPersonInfo.getSelDataInfo()) != null) {
            for (int i11 = 0; i11 < selDataInfo.size(); i11++) {
                Parcelable obj = selDataInfo.get(i11).getObj();
                if (obj instanceof ContactPersonInfo) {
                    ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                    String strM74968c = m74968c(contactPersonInfo.getPuid());
                    if (TextUtils.isEmpty(strM74968c)) {
                        sb2.append(contactPersonInfo.getName());
                        sb2.append("、");
                    } else {
                        sb2.append(strM74968c);
                        sb2.append("、");
                    }
                } else if (obj instanceof Group) {
                    sb2.append(((Group) obj).getName());
                    sb2.append("、");
                } else if (obj instanceof ContactsDepartmentInfo) {
                    sb2.append(((ContactsDepartmentInfo) obj).getName());
                    sb2.append("、");
                } else if (obj instanceof Clazz) {
                    sb2.append(((Clazz) obj).name);
                    sb2.append("、");
                } else if (obj instanceof AttChatGroup) {
                    sb2.append(((AttChatGroup) obj).getGroupName());
                    sb2.append("、");
                }
            }
            if (sb2.length() > 0) {
                sb2.deleteCharAt(sb2.length() - 1);
            }
        }
        return sb2.toString();
    }

    /* renamed from: h */
    public String m74973h(NoticeInfo noticeInfo) {
        StringBuilder sb2 = new StringBuilder();
        if (noticeInfo != null) {
            if (!C33960f.m137131g(noticeInfo.getReceiverArray())) {
                for (int i11 = 0; i11 < noticeInfo.getReceiverArray().size(); i11++) {
                    NoticePersonnelInfo noticePersonnelInfo = noticeInfo.getReceiverArray().get(i11);
                    if (noticePersonnelInfo != null) {
                        String strM74968c = m74968c(noticePersonnelInfo.getPuid());
                        if (TextUtils.isEmpty(strM74968c)) {
                            String name = noticePersonnelInfo.getName();
                            if (name != null) {
                                sb2.append(name);
                                sb2.append("、");
                            }
                        } else {
                            sb2.append(strM74968c);
                            sb2.append("、");
                        }
                    }
                }
            }
        }
        if (sb2.length() > 0) {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        return sb2.toString();
    }

    /* renamed from: c */
    public String m74968c(String puid) {
        ContactPersonInfo contactPersonInfoM98784I;
        if (!TextUtils.isEmpty(puid) && (contactPersonInfoM98784I = C24207u.m98746M(C6759c.m24570a()).m98784I(puid)) != null && !TextUtils.isEmpty(contactPersonInfoM98784I.getAlias())) {
            return contactPersonInfoM98784I.getAlias();
        }
        return "";
    }

    /* renamed from: d */
    public String m74969d(String uid) {
        ContactPersonInfo contactPersonInfoM98786J;
        if (!TextUtils.isEmpty(uid) && (contactPersonInfoM98786J = C24207u.m98746M(C6759c.m24570a()).m98786J(uid)) != null && !TextUtils.isEmpty(contactPersonInfoM98786J.getAlias())) {
            return contactPersonInfoM98786J.getAlias();
        }
        return "";
    }

    /* renamed from: g */
    public String m74972g(String puid) {
        ContactPersonInfo contactPersonInfoM98784I;
        if (!TextUtils.isEmpty(puid) && (contactPersonInfoM98784I = C24207u.m98746M(C6759c.m24570a()).m98784I(puid)) != null) {
            return contactPersonInfoM98784I.getShowName();
        }
        return "";
    }
}
