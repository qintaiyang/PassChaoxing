package com.chaoxing.mobile.study.home.mainpage.p253ui;

import androidx.recyclerview.widget.DiffUtil;
import com.chaoxing.mobile.resource.p246ui.ResourceLog;
import com.chaoxing.mobile.study.home.mainpage.RecommendType;
import com.chaoxing.mobile.study.home.mainpage.bean.RecommendData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Objects;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.f */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class C22304f {

    /* renamed from: f */
    public static final String f82171f = "id_divider_recent_use";

    /* renamed from: g */
    public static final String f82172g = "id_divider_recommend";

    /* renamed from: h */
    public static final String f82173h = "id_divider_common_use";

    /* renamed from: c */
    public int f82176c = 1;

    /* renamed from: a */
    public List<ResourceLog> f82174a = new ArrayList();

    /* renamed from: d */
    public List<Object> f82177d = new ArrayList();

    /* renamed from: b */
    public List<ResourceLog> f82175b = new ArrayList();

    /* renamed from: e */
    public List<Integer> f82178e = new ArrayList();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.study.home.mainpage.ui.f$a */
    public class a extends DiffUtil.Callback {

        /* renamed from: a */
        public final /* synthetic */ List f82179a;

        public a(final List val$newRecordsList) {
            this.f82179a = val$newRecordsList;
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
            ResourceLog resourceLog = (ResourceLog) C22304f.this.f82174a.get(oldItemPosition);
            ResourceLog resourceLog2 = (ResourceLog) this.f82179a.get(newItemPosition);
            return Objects.equals(resourceLog.getCataid(), resourceLog2.getCataid()) && Objects.equals(resourceLog.getKey(), resourceLog2.getKey()) && resourceLog.getTopSign() == resourceLog2.getTopSign();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
            ResourceLog resourceLog = (ResourceLog) C22304f.this.f82174a.get(oldItemPosition);
            ResourceLog resourceLog2 = (ResourceLog) this.f82179a.get(newItemPosition);
            return Objects.equals(resourceLog.getCataid(), resourceLog2.getCataid()) && Objects.equals(resourceLog.getKey(), resourceLog2.getKey());
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getNewListSize() {
            return this.f82179a.size();
        }

        @Override // androidx.recyclerview.widget.DiffUtil.Callback
        public int getOldListSize() {
            return C22304f.this.f82174a.size();
        }
    }

    /* renamed from: h */
    public int m88783h() {
        this.f82176c = 0;
        int size = this.f82174a.size();
        if (size <= 1) {
            return 0;
        }
        ResourceLog resourceLogRemove = this.f82174a.remove(0);
        this.f82174a.clear();
        this.f82174a.add(resourceLogRemove);
        return size - 1;
    }

    /* renamed from: j */
    public boolean m88785j(RecommendData data) {
        if (data == null) {
            return false;
        }
        Iterator<Integer> it = this.f82178e.iterator();
        while (it.hasNext()) {
            if (it.next().intValue() == data.getId()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public int m88792q() {
        this.f82176c = 1;
        if (this.f82175b.isEmpty()) {
            return 0;
        }
        this.f82174a.addAll(this.f82175b);
        return this.f82175b.size();
    }

    /* renamed from: b */
    public void m88777b() {
        List<ResourceLog> list = this.f82174a;
        if (list != null) {
            list.clear();
        }
        List<Object> list2 = this.f82177d;
        if (list2 != null) {
            list2.clear();
        }
        List<Integer> list3 = this.f82178e;
        if (list3 != null) {
            list3.clear();
        }
        List<ResourceLog> list4 = this.f82175b;
        if (list4 != null) {
            list4.clear();
        }
    }

    /* renamed from: c */
    public Object m88778c(int position) {
        if (position < this.f82174a.size()) {
            return this.f82174a.get(position);
        }
        int size = position - this.f82174a.size();
        if (size < this.f82177d.size()) {
            return this.f82177d.get(size);
        }
        return null;
    }

    /* renamed from: d */
    public int m88779d() {
        return this.f82174a.size() + this.f82177d.size();
    }

    /* renamed from: f */
    public int m88781f() {
        return this.f82174a.size();
    }

    /* renamed from: g */
    public int m88782g() {
        return this.f82176c;
    }

    /* renamed from: i */
    public boolean m88784i(String cataid) {
        return f82171f.equals(cataid) || f82172g.equals(cataid);
    }

    /* renamed from: k */
    public boolean m88786k() {
        List<Object> list = this.f82177d;
        return list == null || list.isEmpty();
    }

    /* renamed from: l */
    public void m88787l(RecommendData data) {
        if (data == null) {
            return;
        }
        this.f82178e.add(Integer.valueOf(data.getId()));
    }

    /* renamed from: m */
    public void m88788m(RecommendData data) {
        if (data == null || !this.f82177d.contains(data)) {
            return;
        }
        this.f82177d.remove(data);
    }

    /* renamed from: n */
    public final void m88789n(List<RecommendData> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        try {
            ListIterator<RecommendData> listIterator = list.listIterator();
            while (listIterator.hasNext()) {
                RecommendData next = listIterator.next();
                if (RecommendType.InterfaceC22186d.f81771b.equals(next.getDataType())) {
                    for (Object obj : this.f82177d) {
                        if (obj instanceof RecommendData) {
                            RecommendData recommendData = (RecommendData) obj;
                            if (RecommendType.InterfaceC22186d.f81771b.equals(recommendData.getDataType()) && next.getId() == recommendData.getId()) {
                                listIterator.remove();
                            }
                        }
                    }
                }
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: o */
    public void m88790o(List<RecommendData> list, boolean isLoadMore, boolean needFilterRepeat) {
        if (!isLoadMore) {
            this.f82177d.clear();
        } else if (needFilterRepeat) {
            m88789n(list);
        }
        this.f82177d.addAll(list);
    }

    /* renamed from: p */
    public DiffUtil.DiffResult m88791p(List<ResourceLog> records) {
        this.f82175b = records;
        ArrayList arrayList = new ArrayList();
        if (records != null && !records.isEmpty()) {
            ResourceLog resourceLog = new ResourceLog();
            resourceLog.setCataid(f82171f);
            arrayList.add(resourceLog);
            if (this.f82176c == 1) {
                arrayList.addAll(records);
            }
        }
        DiffUtil.DiffResult diffResultCalculateDiff = DiffUtil.calculateDiff(new a(arrayList));
        this.f82174a = arrayList;
        return diffResultCalculateDiff;
    }

    /* renamed from: e */
    public int m88780e(int position) {
        Object objM88778c = m88778c(position);
        if (objM88778c instanceof ResourceLog) {
            if (m88784i(((ResourceLog) objM88778c).getCataid())) {
                return RecommendType.AdapterType.ITEM_TYPE_DIVIDER.ordinal();
            }
            return RecommendType.AdapterType.ITEM_TYPE_RECORD.ordinal();
        }
        if (objM88778c instanceof RecommendData) {
            RecommendData recommendData = (RecommendData) objM88778c;
            if (recommendData.getDataType().equals(RecommendType.InterfaceC22186d.f81771b)) {
                if (recommendData.getResourceType().equals("VIDEO")) {
                    return RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_VIDEO.ordinal();
                }
                if (recommendData.getResourceType().equals(RecommendType.InterfaceC22189g.f81783b)) {
                    return RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_LIVE.ordinal();
                }
                if (recommendData.getResourceType().equals("WEB_COMPAT")) {
                    return RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_WEB.ordinal();
                }
                if (!recommendData.getResourceType().equals(RecommendType.InterfaceC22189g.f81786e) && !recommendData.getResourceType().equals("AUDIO")) {
                    return RecommendType.AdapterType.ITEM_TYPE_RECOMMEND.ordinal();
                }
                return RecommendType.AdapterType.ITEM_TYPE_RECOMMEND_BOOK.ordinal();
            }
            if (recommendData.getDataType().equals(RecommendType.InterfaceC22186d.f81770a)) {
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81759a)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_BANNER.ordinal();
                }
                if (recommendData.getColumnType().equals("VIDEO")) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_VIDEO.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81761c)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_BOOK.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81762d)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_JOURNAL.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81763e)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_CLASSIC.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81764f)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_AUDIO.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81765g)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_SUBJECT.ordinal();
                }
                if (recommendData.getColumnType().equals(RecommendType.InterfaceC22184b.f81766h)) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_GROUP.ordinal();
                }
                if (recommendData.getColumnType().equals("WEB_COMPAT")) {
                    return RecommendType.AdapterType.ITEM_TYPE_COLUMN_WEB.ordinal();
                }
            }
        }
        return RecommendType.AdapterType.ITEM_TYPE_COLUMN_OTHER.ordinal();
    }
}
