package com.chaoxing.mobile.group.topic;

import android.text.TextUtils;
import com.chaoxing.mobile.group.bean.CourseGroupClassItem;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.mobile.group.topic.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class C14531c {

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.c$a */
    public static class a {

        /* renamed from: a */
        public static final String f50187a = "classId";

        /* renamed from: b */
        public static final String f50188b = "courseId";

        /* renamed from: c */
        public static final String f50189c = "classId0000001";

        /* renamed from: d */
        public static final String f50190d = ",";
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.c$b */
    public static class b {

        /* renamed from: a */
        public static final int f50191a = 0;

        /* renamed from: b */
        public static final int f50192b = 1;

        /* renamed from: c */
        public static final int f50193c = 2;

        /* renamed from: d */
        public static final int f50194d = 3;
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.mobile.group.topic.c$c */
    public static class c {

        /* renamed from: a */
        public static final int f50195a = 0;

        /* renamed from: b */
        public static final int f50196b = 1;

        /* renamed from: c */
        public static final int f50197c = 2;

        /* renamed from: d */
        public static final int f50198d = 3;
    }

    /* renamed from: a */
    public static String m56028a(ArrayList<CourseGroupClassItem> infos) {
        String str = "";
        if (infos == null) {
            return "";
        }
        Iterator<CourseGroupClassItem> it = infos.iterator();
        while (it.hasNext()) {
            str = str + "classId" + it.next().getClassId() + ",";
        }
        return str;
    }

    /* renamed from: g */
    public static String m56034g(CourseGroupClassItem info, ArrayList<CourseGroupClassItem> infos) {
        if (info == null || infos == null) {
            return "";
        }
        if (C26117w.m106852d(info.getClassId(), "-1")) {
            return "classId0000001," + m56028a(infos) + "courseId" + info.getCourseId();
        }
        return "classId0000001,classId" + info.getClassId() + ",courseId" + info.getCourseId();
    }

    /* renamed from: i */
    public static String m56036i(CourseGroupClassItem item, int type) {
        return item == null ? "" : type == 0 ? m56029b(item) : type == 2 ? m56035h(item) : type == 1 ? m56032e(item) : type == 3 ? m56029b(item) : "";
    }

    /* renamed from: b */
    public static String m56029b(CourseGroupClassItem info) {
        if (C26117w.m106852d(info.getClassId(), "-1")) {
            return "courseId" + info.getCourseId();
        }
        return "classId" + info.getClassId();
    }

    /* renamed from: c */
    public static String m56030c(CourseGroupClassItem info, ArrayList<CourseGroupClassItem> infos) {
        if (C26117w.m106852d(info.getClassId(), "-1")) {
            return m56028a(infos);
        }
        return "classId" + info.getClassId();
    }

    /* renamed from: d */
    public static String m56031d(CourseGroupClassItem info) {
        if (C26117w.m106852d(info.getClassId(), "-1")) {
            return "";
        }
        return "classId" + info.getClassId();
    }

    /* renamed from: e */
    public static String m56032e(CourseGroupClassItem info) {
        if (C26117w.m106852d(info.getClassId(), "-1")) {
            return "";
        }
        return "classId0000001,classId" + info.getClassId() + ",courseId" + info.getCourseId();
    }

    /* renamed from: f */
    public static String m56033f(CourseGroupClassItem info, String tags) {
        String courseId = "";
        if (TextUtils.isEmpty(tags)) {
            return "";
        }
        if (info != null && !TextUtils.isEmpty(info.getCourseId())) {
            courseId = info.getCourseId();
        }
        return "classId0000001," + tags + ",courseId" + courseId;
    }

    /* renamed from: h */
    public static String m56035h(CourseGroupClassItem info) {
        return m56032e(info);
    }
}
