package p688jk;

import android.content.Context;
import android.graphics.Paint;
import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.android.log.C6335d;
import com.chaoxing.android.util.C6514d;
import com.chaoxing.android.util.C6515e;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.C8207R;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.NoticePersonnelInfo;
import com.chaoxing.mobile.notify.bean.SelReceiverInfo;
import com.chaoxing.mobile.util.C22775j0;
import com.chaoxing.study.account.AccountManager;
import com.chaoxing.study.contacts.C24169d;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.fanzhou.C25727R;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import com.xiaomi.mipush.sdk.Constants;
import ie.C33960f;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import p1063wv.C41243d;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: jk.e */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class C35159e {

    /* renamed from: a */
    public static int f132776a = 0;

    /* renamed from: b */
    public static final String f132777b = "NoticeParamUtils";

    /* renamed from: c */
    public static int f132778c;

    /* renamed from: d */
    public static int f132779d;

    /* renamed from: e */
    public static Paint f132780e;

    /* renamed from: f */
    public static int f132781f;

    /* renamed from: g */
    public static int f132782g;

    /* renamed from: h */
    public static int f132783h;

    /* renamed from: i */
    public static String f132784i;

    /* renamed from: j */
    public static boolean f132785j;

    /* renamed from: a */
    public static String m139528a(SelPersonInfo selPersonInfo) {
        ArrayList arrayList = new ArrayList();
        Iterator<AttChatGroup> it = selPersonInfo.list_chat_group.iterator();
        while (it.hasNext()) {
            AttChatGroup next = it.next();
            HashMap map = new HashMap();
            map.put("name", next.getGroupName());
            map.put("chatId", next.getGroupId());
            map.put("type", "6");
            arrayList.add(map);
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: b */
    public static String m139529b(SelPersonInfo selPersonInfo) {
        ArrayList arrayList = new ArrayList();
        Iterator<ContactsDepartmentInfo> it = selPersonInfo.list_dept.iterator();
        while (it.hasNext()) {
            ContactsDepartmentInfo next = it.next();
            if (next.getNoticeReceiveType() == 0) {
                HashMap map = new HashMap();
                map.put("deptId", next.getId());
                map.put("deptName", next.getName());
                arrayList.add(map);
            }
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: c */
    public static String m139530c(SelPersonInfo selPersonInfo) {
        ArrayList arrayList = new ArrayList();
        if (selPersonInfo.list_clazz != null) {
            for (int i11 = 0; i11 < selPersonInfo.list_clazz.size(); i11++) {
                HashMap map = new HashMap();
                map.put("classId", selPersonInfo.list_clazz.get(i11).f23564id);
                map.put("studentIds", new ArrayList());
                arrayList.add(map);
            }
        }
        if (selPersonInfo.list_person != null) {
            ArrayList<String> arrayList2 = new ArrayList();
            for (int i12 = 0; i12 < selPersonInfo.list_person.size(); i12++) {
                String classId = selPersonInfo.list_person.get(i12).getClassId();
                if (!arrayList2.contains(classId) && classId != null) {
                    arrayList2.add(classId);
                }
            }
            for (String str : arrayList2) {
                HashMap map2 = new HashMap();
                map2.put("classId", str);
                StringBuilder sb2 = new StringBuilder();
                for (int i13 = 0; i13 < selPersonInfo.list_person.size(); i13++) {
                    if (TextUtils.equals(selPersonInfo.list_person.get(i13).getClassId(), str)) {
                        sb2.append(selPersonInfo.list_person.get(i13).getPuid());
                        sb2.append(",");
                    }
                }
                String string = sb2.toString();
                if (string.length() >= 1) {
                    string = string.substring(0, string.length() - 1);
                }
                map2.put("studentIds", string.split(","));
                arrayList.add(map2);
            }
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: d */
    public static String m139531d(SelPersonInfo selPersonInfo) {
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = selPersonInfo.getPersonList(10).iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            HashMap map = new HashMap();
            map.put("id", next.getUid());
            map.put("name", next.getName());
            arrayList.add(map);
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: e */
    public static String m139532e(SelPersonInfo selPersonInfo) {
        ArrayList arrayList = new ArrayList();
        Iterator<ContactPersonInfo> it = selPersonInfo.getList_person_all().iterator();
        while (it.hasNext()) {
            ContactPersonInfo next = it.next();
            HashMap map = new HashMap();
            if (next.getEmail() == null || next.getEmail().length() == 0) {
                map.put("email", "");
            } else {
                map.put("email", next.getEmail());
            }
            if (next.getPhone() == null || next.getPhone().length() == 0) {
                map.put("phone", "");
            } else {
                map.put("phone", next.getPhone());
            }
            if (next.getFid() == null || next.getFid().length() == 0) {
                map.put("fid", "");
            } else {
                map.put("fid", next.getFid());
            }
            map.put("name", next.getName());
            map.put("puid", next.getPuid());
            arrayList.add(map);
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011f A[EDGE_INSN: B:33:0x011f->B:27:0x011f BREAK  A[LOOP:0: B:3:0x000d->B:34:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[LOOP:0: B:3:0x000d->B:34:?, LOOP_END, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String m139533f(SelPersonInfo selPersonInfo) {
        NoticePersonnelInfo noticePersonnelInfo;
        ArrayList arrayList = new ArrayList();
        Iterator<SelReceiverInfo> it = selPersonInfo.getSelDataInfo().iterator();
        while (it.hasNext()) {
            Parcelable obj = it.next().getObj();
            if (obj instanceof ContactsDepartmentInfo) {
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) obj;
                boolean z11 = contactsDepartmentInfo.getOpen() == 2 && C24169d.m98313e0(contactsDepartmentInfo.getFid());
                C6335d.m22919d().m23008u().mo22909i(f132777b, "togen_zhinengbumen----" + z11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f132776a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getDeptConfigJson());
                if (f132776a == 1 || contactsDepartmentInfo.getNoticeReceiveType() == 1 || z11) {
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(16);
                    noticePersonnelInfo.setId(contactsDepartmentInfo.getFid());
                    noticePersonnelInfo.setName(contactsDepartmentInfo.getName());
                    noticePersonnelInfo.setExt(contactsDepartmentInfo.getId());
                } else {
                    noticePersonnelInfo = null;
                }
                if (noticePersonnelInfo != null) {
                    arrayList.add(noticePersonnelInfo);
                }
                if (arrayList.size() < 20) {
                    break;
                }
            } else {
                if (obj instanceof CommonReceiver) {
                    CommonReceiver commonReceiver = (CommonReceiver) obj;
                    C6335d.m22919d().m23008u().mo22909i(f132777b, "togen_zhinengbumen----type=" + commonReceiver.getType() + "-name=" + commonReceiver.getName() + "-ext=" + commonReceiver.getExt());
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(commonReceiver.getType());
                    noticePersonnelInfo.setName(commonReceiver.getName());
                    noticePersonnelInfo.setId(commonReceiver.getId());
                    noticePersonnelInfo.setExt(commonReceiver.getExt());
                }
                if (noticePersonnelInfo != null) {
                }
                if (arrayList.size() < 20) {
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: g */
    public static String m139534g(SelPersonInfo selPersonInfo) {
        HashMap map;
        ArrayList arrayList = new ArrayList();
        Iterator<SelReceiverInfo> it = selPersonInfo.getSelDataInfo().iterator();
        while (it.hasNext()) {
            Parcelable obj = it.next().getObj();
            C6335d.m22919d().m23008u().mo22909i(f132777b, "tocc----" + obj.toString());
            if (obj instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                map = new HashMap();
                map.put("name", contactPersonInfo.getName());
                map.put("puid", contactPersonInfo.getPuid());
                map.put("type", "1");
            } else if (obj instanceof Group) {
                Group group = (Group) obj;
                map = new HashMap();
                map.put("name", group.getName());
                map.put("circleId", group.getId());
                map.put("type", "2");
            } else if (obj instanceof ContactsDepartmentInfo) {
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) obj;
                map = new HashMap();
                boolean z11 = contactsDepartmentInfo.getOpen() == 2 && C24169d.m98313e0(contactsDepartmentInfo.getFid());
                C6335d.m22919d().m23008u().mo22909i(f132777b, "cs_zhinengbumen----" + z11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f132776a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getDeptConfigJson());
                if (f132776a == 1 || contactsDepartmentInfo.getNoticeReceiveType() == 1 || z11) {
                    map.put("type", com.tencent.connect.common.Constants.VIA_REPORT_TYPE_START_WAP);
                    map.put("id", contactsDepartmentInfo.getFid());
                    map.put("name", contactsDepartmentInfo.getName());
                    map.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, contactsDepartmentInfo.getId());
                } else {
                    map.put("name", contactsDepartmentInfo.getName());
                    map.put("deptId", contactsDepartmentInfo.getId());
                    map.put("type", "3");
                }
            } else if (obj instanceof Clazz) {
                Clazz clazz = (Clazz) obj;
                map = new HashMap();
                map.put("name", clazz.name);
                map.put("clazzId", clazz.f23564id);
                map.put("type", "4");
            } else if (obj instanceof AttChatGroup) {
                AttChatGroup attChatGroup = (AttChatGroup) obj;
                map = new HashMap();
                map.put("name", attChatGroup.getGroupName());
                map.put("chatId", attChatGroup.getGroupId());
                map.put("type", "6");
            } else if (obj instanceof CommonReceiver) {
                CommonReceiver commonReceiver = (CommonReceiver) obj;
                C6335d.m22919d().m23008u().mo22909i(f132777b, "cs_zhinengbumen----type=" + commonReceiver.getType() + "-name=" + commonReceiver.getName() + "-ext=" + commonReceiver.getExt());
                HashMap map2 = new HashMap();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(commonReceiver.getType());
                sb2.append("");
                map2.put("type", sb2.toString());
                map2.put("id", commonReceiver.getId());
                map2.put("name", commonReceiver.getName());
                map2.put(SocializeProtocolConstants.PROTOCOL_KEY_EXTEND, commonReceiver.getExt());
                map = map2;
            } else {
                map = null;
            }
            arrayList.add(map);
        }
        return arrayList.isEmpty() ? "" : C41243d.m166798a().m107913D(arrayList);
    }

    /* renamed from: h */
    public static ArrayList<NoticePersonnelInfo> m139535h(SelPersonInfo selPersonInfo) {
        NoticePersonnelInfo noticePersonnelInfo;
        ArrayList<NoticePersonnelInfo> arrayList = new ArrayList<>();
        Iterator<SelReceiverInfo> it = selPersonInfo.getSelDataInfo().iterator();
        while (it.hasNext()) {
            Parcelable obj = it.next().getObj();
            C6335d.m22919d().m23008u().mo22909i(f132777b, "getUploadReceiver----" + obj.toString());
            if (obj instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(1);
                noticePersonnelInfo.setName(contactPersonInfo.getName());
                noticePersonnelInfo.setPuid(contactPersonInfo.getPuid());
            } else if (obj instanceof Group) {
                Group group = (Group) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(2);
                noticePersonnelInfo.setName(group.getName());
                noticePersonnelInfo.setCircleId(group.getId());
            } else if (obj instanceof ContactsDepartmentInfo) {
                ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                boolean z11 = contactsDepartmentInfo.getOpen() == 2 && C24169d.m98313e0(contactsDepartmentInfo.getFid());
                C6335d.m22919d().m23008u().mo22909i(f132777b, "zhinengbumen----" + z11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f132776a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getDeptConfigJson());
                if (f132776a == 1 || contactsDepartmentInfo.getNoticeReceiveType() == 1 || z11) {
                    noticePersonnelInfo.setType(16);
                    noticePersonnelInfo.setId(contactsDepartmentInfo.getFid());
                    noticePersonnelInfo.setName(contactsDepartmentInfo.getName());
                    noticePersonnelInfo.setExt(contactsDepartmentInfo.getId());
                } else {
                    noticePersonnelInfo.setType(3);
                    noticePersonnelInfo.setName(contactsDepartmentInfo.getName());
                    noticePersonnelInfo.setDeptId(contactsDepartmentInfo.getId());
                }
            } else if (obj instanceof Clazz) {
                Clazz clazz = (Clazz) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(4);
                noticePersonnelInfo.setName(clazz.name);
                noticePersonnelInfo.setClazzId(clazz.f23564id);
            } else if (obj instanceof AttChatGroup) {
                AttChatGroup attChatGroup = (AttChatGroup) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(6);
                noticePersonnelInfo.setName(attChatGroup.getGroupName());
                noticePersonnelInfo.setChatId(attChatGroup.getGroupId());
            } else if (obj instanceof CommonReceiver) {
                CommonReceiver commonReceiver = (CommonReceiver) obj;
                C6335d.m22919d().m23008u().mo22909i(f132777b, "zhinengbumen----type=" + commonReceiver.getType() + "-name=" + commonReceiver.getName() + "-ext=" + commonReceiver.getExt());
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(commonReceiver.getType());
                noticePersonnelInfo.setName(commonReceiver.getName());
                noticePersonnelInfo.setId(commonReceiver.getId());
                noticePersonnelInfo.setExt(commonReceiver.getExt());
            } else {
                noticePersonnelInfo = null;
            }
            if (noticePersonnelInfo != null) {
                arrayList.add(noticePersonnelInfo);
            }
            if (arrayList.size() >= 20) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: i */
    public static ArrayList<NoticePersonnelInfo> m139536i(SelPersonInfo selPersonInfo) {
        NoticePersonnelInfo noticePersonnelInfo;
        ArrayList<NoticePersonnelInfo> arrayList = new ArrayList<>();
        Iterator<SelReceiverInfo> it = selPersonInfo.getSelDataInfo().iterator();
        while (it.hasNext()) {
            SelReceiverInfo next = it.next();
            JSONArray jSONArray = new JSONArray();
            Parcelable obj = next.getObj();
            C6335d.m22919d().m23008u().mo22909i(f132777b, "getUploadReceiver----" + obj.toString());
            if (obj instanceof ContactPersonInfo) {
                ContactPersonInfo contactPersonInfo = (ContactPersonInfo) obj;
                noticePersonnelInfo = new NoticePersonnelInfo();
                noticePersonnelInfo.setType(1);
                noticePersonnelInfo.setName(contactPersonInfo.getName());
                noticePersonnelInfo.setPuid(contactPersonInfo.getPuid());
                jSONArray.put(contactPersonInfo.getPic());
                if (contactPersonInfo.getOpen() == 2) {
                    noticePersonnelInfo.setFunDept("1");
                }
                noticePersonnelInfo.setRecentReceiverPic(C40262a.m163454g(jSONArray.toString()));
            } else {
                boolean z11 = false;
                if (obj instanceof Group) {
                    Group group = (Group) obj;
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(2);
                    noticePersonnelInfo.setName(group.getName());
                    noticePersonnelInfo.setCircleId(group.getId());
                    if (group.getLogo_img() != null) {
                        jSONArray.put(group.getLogo_img().getLitimg());
                    } else if (!C33960f.m137131g(group.getPhotoList())) {
                        Iterator<String> it2 = group.getPhotoList().iterator();
                        while (it2.hasNext()) {
                            jSONArray.put(it2.next());
                        }
                    }
                    noticePersonnelInfo.setRecentReceiverPic(C40262a.m163454g(jSONArray.toString()));
                } else if (obj instanceof ContactsDepartmentInfo) {
                    ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) obj;
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    if (contactsDepartmentInfo.getOpen() == 2 && C24169d.m98313e0(contactsDepartmentInfo.getFid())) {
                        z11 = true;
                    }
                    C6335d.m22919d().m23008u().mo22909i(f132777b, "zhinengbumen----" + z11 + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f132776a + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getId() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + contactsDepartmentInfo.getDeptConfigJson());
                    if (f132776a == 1 || contactsDepartmentInfo.getNoticeReceiveType() == 1 || z11) {
                        noticePersonnelInfo.setType(16);
                        noticePersonnelInfo.setId(contactsDepartmentInfo.getFid());
                        noticePersonnelInfo.setName(contactsDepartmentInfo.getName());
                        noticePersonnelInfo.setExt(contactsDepartmentInfo.getId());
                    } else {
                        noticePersonnelInfo.setType(3);
                        noticePersonnelInfo.setName(contactsDepartmentInfo.getName());
                        noticePersonnelInfo.setDeptId(contactsDepartmentInfo.getId());
                    }
                    if (contactsDepartmentInfo.getOpen() == 2) {
                        noticePersonnelInfo.setFunDept("1");
                    }
                } else if (obj instanceof Clazz) {
                    Clazz clazz = (Clazz) obj;
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(4);
                    noticePersonnelInfo.setName(clazz.name);
                    noticePersonnelInfo.setClazzId(clazz.f23564id);
                } else if (obj instanceof AttChatGroup) {
                    AttChatGroup attChatGroup = (AttChatGroup) obj;
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(6);
                    noticePersonnelInfo.setName(attChatGroup.getGroupName());
                    noticePersonnelInfo.setChatId(attChatGroup.getGroupId());
                    if (!C33960f.m137131g(attChatGroup.getListPic())) {
                        Iterator<String> it3 = attChatGroup.getListPic().iterator();
                        while (it3.hasNext()) {
                            jSONArray.put(it3.next());
                        }
                        noticePersonnelInfo.setRecentReceiverPic(C40262a.m163454g(jSONArray.toString()));
                    }
                } else if (obj instanceof CommonReceiver) {
                    CommonReceiver commonReceiver = (CommonReceiver) obj;
                    C6335d.m22919d().m23008u().mo22909i(f132777b, "zhinengbumen----type=" + commonReceiver.getType() + "-name=" + commonReceiver.getName() + "-ext=" + commonReceiver.getExt());
                    noticePersonnelInfo = new NoticePersonnelInfo();
                    noticePersonnelInfo.setType(commonReceiver.getType());
                    noticePersonnelInfo.setName(commonReceiver.getName());
                    noticePersonnelInfo.setId(commonReceiver.getId());
                    noticePersonnelInfo.setExt(commonReceiver.getExt());
                } else {
                    noticePersonnelInfo = null;
                }
            }
            if (noticePersonnelInfo != null) {
                arrayList.add(noticePersonnelInfo);
            }
            if (arrayList.size() >= 20) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: l */
    public static void m139539l(Context mContext) {
        if (f132785j) {
            return;
        }
        f132784i = mContext.getString(C8207R.string.pcenter_message_Tosomeone_d);
        f132783h = C22775j0.m91364c(mContext, "notice_session_mode" + AccountManager.m97946E().m97969F().getUid(), 0);
        f132782g = mContext.getResources().getColor(C25727R.color.color_999999);
        f132781f = mContext.getResources().getColor(C25727R.color.blue_0099ff);
        Paint paint = new Paint();
        f132780e = paint;
        paint.setTextSize(C6514d.m23595d(mContext, 14.0f));
        f132778c = (int) (C6515e.m23597b(C6515e.m23600e(mContext)).getWidth() - C6514d.m23592a(mContext, 80.0f));
        f132779d = (int) (C6515e.m23597b(C6515e.m23600e(mContext)).getWidth() - C6514d.m23592a(mContext, 110.0f));
        f132785j = true;
    }

    /* renamed from: m */
    public static void m139540m(int receiver_type) {
        f132776a = receiver_type;
    }

    /* renamed from: j */
    public static String m139537j(SelPersonInfo selPersonInfo) {
        return C41243d.m166798a().m107913D(m139535h(selPersonInfo));
    }

    /* renamed from: k */
    public static String m139538k(SelPersonInfo selPersonInfo) {
        return C41243d.m166798a().m107913D(m139536i(selPersonInfo));
    }
}
