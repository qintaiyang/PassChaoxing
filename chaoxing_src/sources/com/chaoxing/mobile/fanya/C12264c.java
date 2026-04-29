package com.chaoxing.mobile.fanya;

import android.content.Context;
import com.chaoxing.fanya.common.model.Clazz;
import com.chaoxing.fanya.common.model.Course;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.fanya.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C12264c {

    /* renamed from: i */
    public static final int f42132i = 1;

    /* renamed from: j */
    public static final int f42133j = 0;

    /* renamed from: k */
    public static final int f42134k = 39169;

    /* renamed from: l */
    public static final int f42135l = 39170;

    /* renamed from: m */
    public static final int f42136m = 39171;

    /* renamed from: n */
    public static final Integer f42137n = 39172;

    /* renamed from: o */
    public static final Integer f42138o = 39173;

    /* renamed from: p */
    public static final Integer f42139p = 39174;

    /* renamed from: q */
    public static final Integer f42140q = 39175;

    /* renamed from: r */
    public static final Integer f42141r = 39176;

    /* renamed from: s */
    public static C12264c f42142s;

    /* renamed from: a */
    public List<ClassTaskItem> f42143a;

    /* renamed from: b */
    public List<ClassTaskItem> f42144b;

    /* renamed from: c */
    public int f42145c;

    /* renamed from: d */
    public int f42146d;

    /* renamed from: e */
    public Course f42147e;

    /* renamed from: f */
    public Clazz f42148f;

    /* renamed from: g */
    public Map<Integer, List<ClassTaskItem>> f42149g;

    /* renamed from: h */
    public boolean f42150h = false;

    /* renamed from: i */
    public static C12264c m47294i(Context context) {
        if (f42142s == null) {
            synchronized (C12264c.class) {
                try {
                    if (f42142s == null) {
                        f42142s = new C12264c();
                    }
                } finally {
                }
            }
        }
        return f42142s;
    }

    /* renamed from: a */
    public void m47295a(TaskGroup group) {
        List<ClassTaskItem> list = this.f42149g.get(f42137n);
        ClassTaskItem classTaskItem = new ClassTaskItem();
        classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
        classTaskItem.setTaskGroup(group);
        if (list.contains(classTaskItem)) {
            return;
        }
        list.add(classTaskItem);
    }

    /* renamed from: b */
    public void m47296b() {
        List<ClassTaskItem> list = this.f42143a;
        if (list != null) {
            list.clear();
        }
        List<ClassTaskItem> list2 = this.f42144b;
        if (list2 != null) {
            list2.clear();
        }
        this.f42147e = null;
        this.f42148f = null;
        f42142s = null;
    }

    /* renamed from: c */
    public List<TaskGroup> m47297c() {
        ArrayList arrayList = new ArrayList();
        Map<Integer, List<ClassTaskItem>> map = this.f42149g;
        if (map != null && !map.isEmpty()) {
            Iterator<ClassTaskItem> it = this.f42149g.get(f42137n).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getTaskGroup());
            }
        }
        return arrayList;
    }

    /* renamed from: d */
    public List<ClassTaskItem> m47298d() {
        if (this.f42149g.isEmpty()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        List<ClassTaskItem> list = this.f42149g.get(f42137n);
        List<ClassTaskItem> list2 = this.f42149g.get(f42138o);
        if (list.isEmpty()) {
            arrayList.addAll(list2);
            return arrayList;
        }
        for (ClassTaskItem classTaskItem : list) {
            arrayList.add(classTaskItem);
            for (ClassTaskItem classTaskItem2 : list2) {
                if (classTaskItem2.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && classTaskItem2.getClassTask().getPlanId() == classTaskItem.getTaskGroup().getId()) {
                    arrayList.add(classTaskItem2);
                }
            }
        }
        return arrayList;
    }

    /* renamed from: e */
    public List<ClassTaskItem> m47299e() {
        return this.f42143a;
    }

    /* renamed from: f */
    public Clazz m47300f() {
        return this.f42148f;
    }

    /* renamed from: g */
    public Course m47301g() {
        return this.f42147e;
    }

    /* renamed from: h */
    public int m47302h() {
        return this.f42146d;
    }

    /* renamed from: k */
    public Map<Integer, List<ClassTaskItem>> m47304k() {
        return this.f42149g;
    }

    /* renamed from: l */
    public int m47305l() {
        return this.f42145c;
    }

    /* renamed from: m */
    public List<ClassTaskItem> m47306m() {
        return this.f42144b;
    }

    /* renamed from: n */
    public void m47307n(TaskGroup firstGroup, List<TaskGroup> taskGroups) {
        Map<Integer, List<ClassTaskItem>> map = this.f42149g;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (TaskGroup taskGroup : taskGroups) {
            ClassTaskItem classTaskItem = new ClassTaskItem();
            classTaskItem.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
            classTaskItem.setTaskGroup(taskGroup);
            arrayList.add(classTaskItem);
        }
        if (firstGroup != null) {
            ClassTaskItem classTaskItem2 = new ClassTaskItem();
            classTaskItem2.setItemType(ClassTaskItem.ITEM_TYPE_TASK_GROUP);
            classTaskItem2.setTaskGroup(firstGroup);
            arrayList.add(0, classTaskItem2);
        }
        Map<Integer, List<ClassTaskItem>> map2 = this.f42149g;
        Integer num = f42137n;
        map2.remove(num);
        this.f42149g.put(num, arrayList);
    }

    /* renamed from: o */
    public void m47308o(TaskGroup group) {
        Map<Integer, List<ClassTaskItem>> map = this.f42149g;
        if (map == null || map.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        List<ClassTaskItem> list = this.f42149g.get(f42137n);
        List<ClassTaskItem> list2 = this.f42149g.get(f42138o);
        if (list2 != null) {
            Iterator<ClassTaskItem> it = list2.iterator();
            while (it.hasNext()) {
                ClassTaskItem next = it.next();
                if (next.getItemType() == ClassTaskItem.ITEM_TYPE_TASK) {
                    Iterator<ClassTaskItem> it2 = this.f42144b.iterator();
                    while (it2.hasNext()) {
                        if (Objects.equals(it2.next().getClassTask().getAid(), next.getClassTask().getAid())) {
                            it.remove();
                        }
                    }
                }
            }
            for (ClassTaskItem classTaskItem : list) {
                arrayList.add(classTaskItem);
                if (classTaskItem.getTaskGroup().getId() == group.getId()) {
                    Iterator<ClassTaskItem> it3 = this.f42144b.iterator();
                    while (it3.hasNext()) {
                        it3.next().getClassTask().setPlanId(classTaskItem.getTaskGroup().getId());
                    }
                    arrayList.addAll(this.f42144b);
                }
                for (ClassTaskItem classTaskItem2 : list2) {
                    if (classTaskItem2.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && classTaskItem2.getClassTask().getPlanId() == classTaskItem.getTaskGroup().getId()) {
                        arrayList.add(classTaskItem2);
                    }
                }
            }
            this.f42144b.clear();
            Map<Integer, List<ClassTaskItem>> map2 = this.f42149g;
            Integer num = f42138o;
            map2.remove(num);
            this.f42149g.put(num, arrayList);
        }
    }

    /* renamed from: p */
    public boolean m47309p() {
        return this.f42150h;
    }

    /* renamed from: q */
    public void m47310q(List<ClassTaskItem> mClassTasks) {
        this.f42143a = mClassTasks;
    }

    /* renamed from: r */
    public void m47311r(Clazz clazz) {
        this.f42148f = clazz;
    }

    /* renamed from: s */
    public void m47312s(Course course) {
        this.f42147e = course;
    }

    /* renamed from: t */
    public void m47313t(int editMode) {
        this.f42146d = editMode;
    }

    /* renamed from: u */
    public void m47314u(boolean needRefresh) {
        this.f42150h = needRefresh;
    }

    /* renamed from: v */
    public void m47315v(Map<Integer, List<ClassTaskItem>> taskMap) {
        this.f42149g = taskMap;
    }

    /* renamed from: w */
    public void m47316w(int type) {
        this.f42145c = type;
    }

    /* renamed from: x */
    public void m47317x(List<ClassTaskItem> mMoveList) {
        this.f42144b = mMoveList;
    }

    /* renamed from: j */
    public String m47303j(List<ClassTaskItem> list) {
        int i11;
        ClassTaskItem classTaskItem;
        if (list.isEmpty()) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            JSONObject jSONObject2 = new JSONObject();
            String str = "";
            for (int i12 = 0; i12 < list.size(); i12++) {
                ClassTaskItem classTaskItem2 = list.get(i12);
                if (classTaskItem2.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                    jSONObject2.put("plantid", classTaskItem2.getTaskGroup().getId());
                } else if (classTaskItem2.getItemType() == ClassTaskItem.ITEM_TYPE_TASK && (i11 = i12 + 1) <= list.size()) {
                    if (i11 < list.size()) {
                        classTaskItem = list.get(i11);
                    } else {
                        classTaskItem = null;
                    }
                    if (classTaskItem == null) {
                        jSONObject2.put("aid", str + list.get(i12).getClassTask().getAid());
                        jSONArray.put(jSONObject2);
                        jSONObject2 = new JSONObject();
                    } else if (classTaskItem.getItemType() == ClassTaskItem.ITEM_TYPE_TASK_GROUP) {
                        str = str + classTaskItem2.getClassTask().getAid() + "";
                        if (!C26117w.m106867s(str)) {
                            jSONObject2.put("aid", str);
                            jSONArray.put(jSONObject2);
                            jSONObject2 = new JSONObject();
                        }
                    } else {
                        str = str + classTaskItem2.getClassTask().getAid() + ",";
                    }
                    str = "";
                }
            }
            jSONObject.put("data", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject.toString();
    }
}
