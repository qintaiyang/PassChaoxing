package com.chaoxing.fanya.common.model;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class DiscussReply extends BaseGearBean {
    private static final long serialVersionUID = -2474316784844668444L;
    public String chaoxingid;
    public String content;
    public long createtime;
    public String creatorid;
    public String creatorname;
    public int essence;
    public ArrayList<SecondDiscussReply> list_secondresults;
    public int role;
    public String secondresults;

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        this.list_secondresults = new C7428a(SecondDiscussReply.class).m27559h(getJsonData().optJSONArray("secondresults"));
    }
}
