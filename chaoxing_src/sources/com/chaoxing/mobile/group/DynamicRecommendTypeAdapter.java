package com.chaoxing.mobile.group;

import com.chaoxing.mobile.forward.C13436b;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26941k;
import com.google.gson.C26943m;
import com.google.gson.Gson;
import com.google.gson.InterfaceC26864g;
import com.google.gson.InterfaceC26865h;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class DynamicRecommendTypeAdapter implements InterfaceC26865h<DynamicRecommend> {
    @Override // com.google.gson.InterfaceC26865h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public DynamicRecommend mo52048a(AbstractC26866i json, Type typeOfT, InterfaceC26864g context) throws JsonParseException {
        DynamicPersonInfo dynamicPersonInfo;
        if (json == null) {
            return null;
        }
        DynamicRecommend dynamicRecommend = new DynamicRecommend();
        C26941k c26941kM108032o = json.m108032o();
        AbstractC26866i abstractC26866iM108264K = c26941kM108032o.m108264K("type");
        int iMo108023l = abstractC26866iM108264K != null ? abstractC26866iM108264K.mo108023l() : 0;
        AbstractC26866i abstractC26866iM108264K2 = c26941kM108032o.m108264K("puid");
        int iMo108023l2 = abstractC26866iM108264K2 != null ? abstractC26866iM108264K2.mo108023l() : 0;
        AbstractC26866i abstractC26866iM108264K3 = c26941kM108032o.m108264K(C13436b.f46171h);
        String strMo108027w = abstractC26866iM108264K3 != null ? abstractC26866iM108264K3.mo108027w() : "";
        AbstractC26866i abstractC26866iM108264K4 = c26941kM108032o.m108264K("title");
        String strMo108027w2 = abstractC26866iM108264K4 != null ? abstractC26866iM108264K4.mo108027w() : "";
        AbstractC26866i abstractC26866iM108264K5 = c26941kM108032o.m108264K("content");
        String strMo108027w3 = abstractC26866iM108264K5 != null ? abstractC26866iM108264K5.mo108027w() : "";
        AbstractC26866i abstractC26866iM108264K6 = c26941kM108032o.m108264K(C13436b.f46169f);
        String strMo108027w4 = abstractC26866iM108264K6 != null ? abstractC26866iM108264K6.mo108027w() : "";
        dynamicRecommend.setType(iMo108023l);
        dynamicRecommend.setContent(strMo108027w3);
        dynamicRecommend.setPuid(iMo108023l2);
        dynamicRecommend.setUname(strMo108027w);
        dynamicRecommend.setTitle(strMo108027w2);
        dynamicRecommend.setRelationId(strMo108027w4);
        C26943m c26943mM108267N = c26941kM108032o.m108267N("attachment");
        if (c26943mM108267N != null) {
            if (iMo108023l == 1) {
                DynamicTopic dynamicTopic = (DynamicTopic) new Gson().m107935r(c26943mM108267N.mo108027w(), DynamicTopic.class);
                if (dynamicTopic != null) {
                    dynamicRecommend.setDynamicTopic(dynamicTopic);
                    return dynamicRecommend;
                }
            } else if (iMo108023l == 4) {
                DynamicNote dynamicNote = (DynamicNote) new Gson().m107935r(c26943mM108267N.mo108027w(), DynamicNote.class);
                if (dynamicNote != null) {
                    dynamicRecommend.setDynamicNote(dynamicNote);
                    return dynamicRecommend;
                }
            } else if (iMo108023l == 5) {
                DynamicGroup dynamicGroup = (DynamicGroup) new Gson().m107935r(c26943mM108267N.mo108027w(), DynamicGroup.class);
                if (dynamicGroup != null) {
                    dynamicRecommend.setDynamicGroup(dynamicGroup);
                    return dynamicRecommend;
                }
            } else if (iMo108023l == 100000001 || iMo108023l == 100000006) {
                DynamicSubject dynamicSubject = (DynamicSubject) new Gson().m107935r(c26943mM108267N.mo108027w(), DynamicSubject.class);
                if (dynamicSubject != null) {
                    dynamicRecommend.setDynamicSubject(dynamicSubject);
                }
            } else if (iMo108023l == 200000001 && (dynamicPersonInfo = (DynamicPersonInfo) new Gson().m107935r(c26943mM108267N.mo108027w(), DynamicPersonInfo.class)) != null) {
                dynamicRecommend.setDynamicPersonInfo(dynamicPersonInfo);
                return dynamicRecommend;
            }
        }
        return dynamicRecommend;
    }
}
