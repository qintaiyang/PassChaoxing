package com.chaoxing.fanya.common.model;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Article extends BaseGearBean {
    private static final long serialVersionUID = -3228134857056673832L;
    public String content;
    public long createtime;
    public long lastmodifytime;
    public String title;

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String appendUrlParms() {
        return null;
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
    }
}
