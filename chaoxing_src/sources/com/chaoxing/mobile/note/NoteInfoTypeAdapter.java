package com.chaoxing.mobile.note;

import android.text.TextUtils;
import com.chaoxing.mobile.editor.bean.EditorData;
import com.chaoxing.mobile.group.dao.C14138b0;
import com.chaoxing.mobile.json.ListJsonDeserializer;
import com.google.gson.AbstractC26866i;
import com.google.gson.C26941k;
import com.google.gson.InterfaceC26864g;
import com.google.gson.InterfaceC26865h;
import com.google.gson.JsonParseException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes6.dex */
public class NoteInfoTypeAdapter implements InterfaceC26865h<NoteInfo> {
    @Override // com.google.gson.InterfaceC26865h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public NoteInfo mo52048a(AbstractC26866i json, Type typeOfT, InterfaceC26864g context) throws JsonParseException {
        if (json == null) {
            return null;
        }
        NoteInfo noteInfo = (NoteInfo) C40262a.m163451d().m107989o(List.class, new ListJsonDeserializer()).m107979e().m107929l(json, NoteInfo.class);
        C26941k c26941kM108032o = json.m108032o();
        AbstractC26866i abstractC26866iM108264K = c26941kM108032o.m108264K("rtf_content");
        String strMo108027w = abstractC26866iM108264K != null ? abstractC26866iM108264K.mo108027w() : null;
        if (noteInfo.getIsRtf() == 1 || !TextUtils.isEmpty(strMo108027w)) {
            EditorData editorData = new EditorData();
            editorData.setId(noteInfo.getCid());
            editorData.setAttachmentList(noteInfo.getAttachment());
            noteInfo.setEditorData(editorData);
            editorData.setTitle(noteInfo.getTitle());
            editorData.setContent(strMo108027w);
            AbstractC26866i abstractC26866iM108264K2 = c26941kM108032o.m108264K(C14138b0.f48538t);
            if (abstractC26866iM108264K2 != null) {
                editorData.setDescribe(abstractC26866iM108264K2.mo108027w());
            }
            AbstractC26866i abstractC26866iM108264K3 = c26941kM108032o.m108264K("logo");
            if (abstractC26866iM108264K3 != null) {
                String strMo108027w2 = abstractC26866iM108264K3.mo108027w();
                if (!TextUtils.isEmpty(strMo108027w2)) {
                    ArrayList<String> arrayList = new ArrayList<>();
                    arrayList.add(strMo108027w2);
                    editorData.setImgList(arrayList);
                }
            }
        }
        return noteInfo;
    }
}
