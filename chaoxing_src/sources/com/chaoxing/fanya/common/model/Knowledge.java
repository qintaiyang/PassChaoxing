package com.chaoxing.fanya.common.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class Knowledge extends BaseGearBean implements Comparable<Knowledge> {
    private static final long serialVersionUID = 4040005071813716923L;
    public long begintime;
    public List<Card> cardList;
    public long createtime;
    public String description;
    public long endtime;
    public int finishcount;
    public int indexorder;
    private boolean isExpanded;
    public int isreview;
    public int jobcount;
    public int jobfinishcount;
    public String label;
    public long lastmodifytime;
    public int layer;
    public int listPosition;
    public String name;
    public int newchapterrule;
    public transient Knowledge parentKnowledge;
    public String parentnodeid;
    public String status;
    public int unfinishcount;
    public ArrayList<Knowledge> childList = new ArrayList<>();
    private KnowledgeShowStatus showStatus = KnowledgeShowStatus.LOCK;
    public ArrayList<Attachment> attachmentList = new ArrayList<>();
    public int clickcount = 0;
    public int openlock = 0;
    public int optype = -1;

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public String appendUrlParms() {
        return ",card.fields(" + new C7428a(Card.class).m27552a() + ").contentcard(all)";
    }

    @Override // java.lang.Comparable
    public int compareTo(Knowledge o11) {
        int i11 = this.indexorder;
        int i12 = o11.indexorder;
        if (i11 == i12) {
            return 0;
        }
        return i11 > i12 ? 1 : -1;
    }

    public KnowledgeShowStatus getShowStatus() {
        return this.showStatus;
    }

    public boolean isExpanded() {
        return this.isExpanded;
    }

    @Override // com.chaoxing.fanya.common.model.BaseGearBean
    public void parseJsonData() {
        C7428a c7428a = new C7428a(Card.class);
        C7428a c7428a2 = new C7428a(Attachment.class);
        JSONObject jsonData = getJsonData();
        if (jsonData != null) {
            this.cardList = c7428a.m27558g(jsonData, "card");
            this.attachmentList = c7428a2.m27558g(jsonData, "attachment");
        }
    }

    public void setExpanded(boolean expanded) {
        this.isExpanded = expanded;
    }

    public void setShowStatus(KnowledgeShowStatus showStatus) {
        this.showStatus = showStatus;
    }

    public void sortCards() {
        List<Card> list = this.cardList;
        if (list == null || list.size() < 2) {
            return;
        }
        Collections.sort(this.cardList);
    }
}
