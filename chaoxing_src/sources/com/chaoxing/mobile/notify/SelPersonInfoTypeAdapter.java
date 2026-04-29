package com.chaoxing.mobile.notify;

import android.os.Parcelable;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.mobile.attachment.model.AttChatGroup;
import com.chaoxing.mobile.group.Group;
import com.chaoxing.mobile.notify.bean.SelReceiverInfo;
import com.chaoxing.study.contacts.CommonReceiver;
import com.chaoxing.study.contacts.ContactPersonInfo;
import com.chaoxing.study.contacts.ContactsDepartmentInfo;
import com.chaoxing.study.contacts.SelDataInfo;
import com.chaoxing.study.contacts.SelPersonInfo;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26941k;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26864g;
import com.google.gson.InterfaceC26865h;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class SelPersonInfoTypeAdapter implements InterfaceC26865h<SelPersonInfo> {
    @Override // com.google.gson.InterfaceC26865h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public SelPersonInfo mo52048a(AbstractC26866i json, Type typeOfT, InterfaceC26864g context) throws JsonParseException {
        if (json == null) {
            return null;
        }
        SelPersonInfo selPersonInfo = new SelPersonInfo();
        C26941k c26941kM108032o = json.m108032o();
        m74804c(c26941kM108032o, "list_person", selPersonInfo.list_person, ContactPersonInfo.class);
        m74804c(c26941kM108032o, "list_chat_group", selPersonInfo.list_chat_group, AttChatGroup.class);
        m74804c(c26941kM108032o, "list_clazz", selPersonInfo.list_clazz, Clazz.class);
        m74804c(c26941kM108032o, "list_group", selPersonInfo.list_group, Group.class);
        m74804c(c26941kM108032o, "list_dept", selPersonInfo.list_dept, ContactsDepartmentInfo.class);
        m74804c(c26941kM108032o, "list_common", selPersonInfo.list_common, CommonReceiver.class);
        SelDataInfo selDataInfo = selPersonInfo.getSelDataInfo();
        selDataInfo.clear();
        C26863f c26863fM108265L = c26941kM108032o.m108265L("selDataInfo");
        if (c26863fM108265L != null && c26863fM108265L.size() > 0) {
            for (int i11 = 0; i11 < c26863fM108265L.size(); i11++) {
                selDataInfo.addItem(m74805d(c26863fM108265L.m108010L(i11).m108032o()));
            }
        }
        return selPersonInfo;
    }

    /* renamed from: c */
    public final void m74804c(C26941k jsonObject, String key, SelPersonInfo.ArrayListObj arrayListObj, Class<? extends Parcelable> clazz) {
        C26863f c26863fM108265L;
        Parcelable parcelable;
        if (arrayListObj == null || (c26863fM108265L = jsonObject.m108265L(key)) == null || c26863fM108265L.size() == 0) {
            return;
        }
        for (int i11 = 0; i11 < c26863fM108265L.size(); i11++) {
            AbstractC26866i abstractC26866iM108010L = c26863fM108265L.m108010L(i11);
            if (abstractC26866iM108010L != null && (parcelable = (Parcelable) C40262a.m163450c().m107929l(abstractC26866iM108010L, clazz)) != null) {
                arrayListObj.add((SelPersonInfo.ArrayListObj) parcelable);
            }
        }
    }

    /* renamed from: d */
    public final SelReceiverInfo m74805d(C26941k object) {
        SelReceiverInfo selReceiverInfo = new SelReceiverInfo();
        AbstractC26866i abstractC26866iM108264K = object.m108264K("type");
        int iMo108023l = abstractC26866iM108264K != null ? abstractC26866iM108264K.mo108023l() : 0;
        selReceiverInfo.setType(iMo108023l);
        AbstractC26866i abstractC26866iM108264K2 = object.m108264K(MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        if (abstractC26866iM108264K2 != null) {
            Parcelable parcelable = iMo108023l == 1 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, ContactPersonInfo.class) : iMo108023l == 3 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, ContactsDepartmentInfo.class) : iMo108023l == 2 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, Group.class) : iMo108023l == 4 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, AttChatGroup.class) : iMo108023l == 5 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, Clazz.class) : iMo108023l == 6 ? (Parcelable) new Gson().m107929l(abstractC26866iM108264K2, CommonReceiver.class) : null;
            if (parcelable != null) {
                selReceiverInfo.setObj(parcelable);
            }
        }
        return selReceiverInfo;
    }
}
