package p495cp;

import android.os.Parcelable;
import android.text.TextUtils;
import com.chaoxing.aicore.data.AiIntentData;
import com.chaoxing.library.app.C8104e;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.C19074n;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.widget.C24545q;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import p958t6.AbstractC40203g;
import p958t6.InterfaceC40209m;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: cp.a */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C32287a extends AbstractC40203g<List<AiIntentData>> {

    /* renamed from: e */
    public int f124569e;

    /* renamed from: k */
    public final AiIntentData m131614k(Parcelable listDatum) {
        AiIntentData aiIntentData = new AiIntentData();
        if (listDatum instanceof ContactPersonInfo) {
            ContactPersonInfo contactPersonInfo = (ContactPersonInfo) listDatum;
            aiIntentData.setTitle(contactPersonInfo.getName());
            aiIntentData.setLogoUrl(contactPersonInfo.getPic());
            aiIntentData.setDataType(AiIntentData.DataType.CONTACTPERSONINFO.ordinal());
            aiIntentData.setExtraData(C40262a.m163454g(contactPersonInfo));
            return aiIntentData;
        }
        if (listDatum instanceof CommonReceiver) {
            CommonReceiver commonReceiver = (CommonReceiver) listDatum;
            aiIntentData.setTitle(commonReceiver.getName());
            aiIntentData.setLogoUrl("icon_search_result_unit");
            aiIntentData.setDataType(AiIntentData.DataType.MULTIPLEUNITSINFO.ordinal());
            aiIntentData.setExtraData(C40262a.m163454g(commonReceiver));
            return aiIntentData;
        }
        if (listDatum instanceof ContactsDepartmentInfo) {
            ContactsDepartmentInfo contactsDepartmentInfo = (ContactsDepartmentInfo) listDatum;
            aiIntentData.setTitle(contactsDepartmentInfo.getName());
            aiIntentData.setLogoUrl(contactsDepartmentInfo.getOpen() == 2 ? "icon_functional_department" : contactsDepartmentInfo.getOpen() == 1 ? "icon_search_result_team" : "icon_search_result_dept");
            aiIntentData.setDataType(AiIntentData.DataType.CONTACTSDEPARTMENTINFO.ordinal());
            aiIntentData.setExtraData(C40262a.m163454g(contactsDepartmentInfo));
            return aiIntentData;
        }
        if (listDatum instanceof Group) {
            Group group = (Group) listDatum;
            aiIntentData.setTitle(group.getName());
            aiIntentData.setLogoUrl("icon_search_result_group");
            aiIntentData.setDataType(AiIntentData.DataType.GROUP.ordinal());
            aiIntentData.setExtraData(C40262a.m163454g(group));
        }
        return aiIntentData;
    }

    /* renamed from: l */
    public final boolean m131615l(String pinyin, ContactPersonInfo contactPersonInfo) {
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        ArrayList<C24545q.a> arrayListM100378c = C24545q.m100376d().m100378c(TextUtils.isEmpty(contactPersonInfo.getName()) ? contactPersonInfo.getNick() : contactPersonInfo.getName());
        for (C24545q.a aVar : arrayListM100378c) {
            if (arrayListM100378c.indexOf(aVar) == 0) {
                sb2.append(aVar.f93455c);
                sb3.append(aVar.f93455c);
            } else {
                sb3.append(aVar.f93455c.charAt(0));
                sb2.append(aVar.f93455c);
            }
        }
        return (Objects.equals(pinyin.toLowerCase(), sb2.toString().toLowerCase()) || Objects.equals(pinyin.toLowerCase(), sb3.toString().toLowerCase())) ? false : true;
    }

    @Override // p958t6.AbstractC40203g
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public List<AiIntentData> mo131611g(Object params) throws Throwable {
        List<String> list = (List) params;
        ArrayList arrayList = new ArrayList();
        for (String str : list) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<C24545q.a> it = C24545q.m100376d().m100378c(str).iterator();
            while (it.hasNext()) {
                sb2.append(it.next().f93455c);
            }
            m131612i(sb2.toString(), arrayList, C19074n.m75116a(C8104e.m30969l().m30979m()).m75121f(str, this.f124569e));
        }
        if (arrayList.isEmpty()) {
            for (String str2 : list) {
                StringBuilder sb3 = new StringBuilder();
                StringBuilder sb4 = new StringBuilder();
                ArrayList<C24545q.a> arrayListM100378c = C24545q.m100376d().m100378c(str2);
                for (C24545q.a aVar : arrayListM100378c) {
                    sb3.append(aVar.f93455c);
                    if (arrayListM100378c.indexOf(aVar) == 0) {
                        sb4.append(aVar.f93455c);
                    } else {
                        sb4.append(aVar.f93455c.charAt(0));
                    }
                }
                List<Parcelable> listM75121f = C19074n.m75116a(C8104e.m30969l().m30979m()).m75121f(sb3.toString(), this.f124569e);
                if (listM75121f != null) {
                    m131612i(sb4.toString(), arrayList, listM75121f);
                }
            }
        }
        return arrayList;
    }

    public C32287a(InterfaceC40209m taskGroup, int from) {
        super(taskGroup);
        this.f124569e = from;
    }

    /* renamed from: i */
    public final void m131612i(String fullPinyin, List<AiIntentData> list, List<Parcelable> listData) {
        if (!TextUtils.isEmpty(fullPinyin)) {
            Iterator<Parcelable> it = listData.iterator();
            while (it.hasNext()) {
                Parcelable next = it.next();
                if ((next instanceof ContactPersonInfo) && m131615l(fullPinyin, (ContactPersonInfo) next)) {
                    it.remove();
                }
            }
        }
        for (Parcelable parcelable : listData) {
            if (!m131613j(list, parcelable)) {
                list.add(m131614k(parcelable));
            }
        }
    }

    /* renamed from: j */
    public final boolean m131613j(List<AiIntentData> list, Parcelable listDatum) {
        for (AiIntentData aiIntentData : list) {
            if ((listDatum instanceof ContactPersonInfo) && aiIntentData.getDataType() == AiIntentData.DataType.CONTACTPERSONINFO.ordinal()) {
                if (((ContactPersonInfo) C40262a.m163448a(aiIntentData.getExtraData(), ContactPersonInfo.class)).getPuid().equals(((ContactPersonInfo) listDatum).getPuid())) {
                    return true;
                }
            } else if ((listDatum instanceof CommonReceiver) && aiIntentData.getDataType() == AiIntentData.DataType.MULTIPLEUNITSINFO.ordinal()) {
                if (((CommonReceiver) C40262a.m163448a(aiIntentData.getExtraData(), CommonReceiver.class)).getId().equals(((CommonReceiver) listDatum).getId())) {
                    return true;
                }
            } else if ((listDatum instanceof ContactsDepartmentInfo) && aiIntentData.getDataType() == AiIntentData.DataType.CONTACTSDEPARTMENTINFO.ordinal()) {
                if (((ContactsDepartmentInfo) C40262a.m163448a(aiIntentData.getExtraData(), ContactsDepartmentInfo.class)).getFid().equals(((ContactsDepartmentInfo) listDatum).getFid())) {
                    return true;
                }
            } else if ((listDatum instanceof Group) && aiIntentData.getDataType() == AiIntentData.DataType.GROUP.ordinal() && ((Group) C40262a.m163448a(aiIntentData.getExtraData(), Group.class)).getBbsid().equals(((Group) listDatum).getBbsid())) {
                return true;
            }
        }
        return false;
    }
}
