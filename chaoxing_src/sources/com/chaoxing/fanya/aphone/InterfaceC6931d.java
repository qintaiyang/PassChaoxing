package com.chaoxing.fanya.aphone;

import androidx.lifecycle.LiveData;
import com.chaoxing.fanya.common.model.TeacherListData;
import com.chaoxing.mobile.resource.C21091c;
import com.fanzhou.loader.Data2;
import de.C32518b;
import t80.InterfaceC40242f;
import t80.InterfaceC40256t;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public interface InterfaceC6931d {
    @InterfaceC40242f("teachingClassPhoneManage/phone/getclassperson")
    /* renamed from: a */
    LiveData<C32518b<Data2>> m25617a(@InterfaceC40256t("classId") String classId, @InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("innerGroupId") String groupId, @InterfaceC40256t("page") int page, @InterfaceC40256t("pageSize") int pageSize, @InterfaceC40256t(C21091c.f77346c) int order);

    @InterfaceC40242f("teachingClassPhoneManage/phone/getallteacher_stu")
    /* renamed from: b */
    LiveData<C32518b<TeacherListData>> m25618b(@InterfaceC40256t("courseId") String courseId, @InterfaceC40256t("clazzId") String classId);
}
