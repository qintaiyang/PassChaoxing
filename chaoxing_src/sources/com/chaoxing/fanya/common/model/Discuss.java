package com.chaoxing.fanya.common.model;

import java.util.ArrayList;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Discuss extends BaseGearBean {
    private static final long serialVersionUID = 3958422247339008316L;
    public int ask;
    public String chaoxingid;
    public String clazzid;
    public String content;
    public long createtime;
    public String creatorid;
    public String creatorname;
    public String creatorphoto;
    public String data;
    public boolean isdelicate;
    public boolean isnew;
    public String knowledgeid;
    public String lastmodifierid;
    public String lastmodifiername;
    public long lastmodifytime;
    public long lastreplytime;
    public ArrayList<DiscussPraisePerson> praisePersonList;
    public int praisecount;
    public int replycount;
    public int role;
    public String title;

    /* renamed from: top, reason: collision with root package name */
    public int f152664top;
    private int curUserPraise = -1;
    public ArrayList<DiscussReply> replyList = new ArrayList<>();
    public ArrayList<Knowledge> chapterList = new ArrayList<>();

    public int getCurUserPraise() {
        return this.curUserPraise;
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        try {
            this.praisePersonList = new C7428a(DiscussPraisePerson.class).m27559h(getJsonData().getJSONArray("data"));
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public void setCurUserPraise(int curUserPraise) {
        this.curUserPraise = curUserPraise;
    }
}
