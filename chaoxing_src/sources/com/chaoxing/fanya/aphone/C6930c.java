package com.chaoxing.fanya.aphone;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.chaoxing.fanya.aphone.p212ui.course.CourseArgs;
import com.chaoxing.fanya.aphone.p212ui.course.FolderChildListActivity;
import com.chaoxing.mobile.resource.Resource;
import com.fanzhou.util.C26117w;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.fanya.aphone.c */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6930c {

    /* renamed from: a */
    public static List<Resource> f21829a = new ArrayList();

    /* renamed from: b */
    public static a f21830b;

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.fanya.aphone.c$a */
    public interface a {
        /* renamed from: a */
        void mo25616a(List<Resource> chooseList);
    }

    /* renamed from: a */
    public static void m25606a(Resource resource) {
        f21829a.add(resource);
    }

    /* renamed from: b */
    public static void m25607b(Context context, String rootId, String courseId, String courseName, boolean teacher, String title, int justShow, int selectMode, boolean showQuoteButton, int isMirror, a chooserCallback) {
        Intent intent = new Intent(context, (Class<?>) FolderChildListActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(title);
        courseArgs.setCourseId(courseId);
        courseArgs.setCourseName(courseName);
        courseArgs.setShowToolBar(true);
        courseArgs.setShowSearchBar(true);
        courseArgs.setRootId(rootId);
        courseArgs.setShowQuoteButton(showQuoteButton);
        courseArgs.setIsMirror(isMirror);
        courseArgs.setBusiness(isMirror == 1);
        courseArgs.setTeacher(teacher);
        courseArgs.setJustShow(justShow);
        courseArgs.setSelectMode(selectMode);
        courseArgs.setTeacher(teacher);
        intent.putExtra("courseArgs", courseArgs);
        f21830b = chooserCallback;
        m25609d();
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivity(intent);
    }

    /* renamed from: c */
    public static void m25608c(Activity context, String rootId, String courseId, String courseName, boolean teacher, String title, int justShow, int selectMode, boolean showQuoteButton, int requestCode, int isMirror, a chooserCallback) {
        Intent intent = new Intent(context, (Class<?>) FolderChildListActivity.class);
        CourseArgs courseArgs = new CourseArgs();
        courseArgs.setTitle(title);
        courseArgs.setCourseId(courseId);
        courseArgs.setCourseName(courseName);
        courseArgs.setRootId(rootId);
        courseArgs.setShowQuoteButton(showQuoteButton);
        courseArgs.setIsMirror(isMirror);
        courseArgs.setBusiness(isMirror == 1);
        courseArgs.setTeacher(teacher);
        courseArgs.setJustShow(justShow);
        courseArgs.setShowToolBar(true);
        courseArgs.setShowSearchBar(true);
        courseArgs.setSelectMode(selectMode);
        courseArgs.setTeacher(teacher);
        intent.putExtra("courseArgs", courseArgs);
        f21830b = chooserCallback;
        m25609d();
        if (!Activity.class.isInstance(context)) {
            intent.addFlags(268435456);
        }
        context.startActivityForResult(intent, requestCode);
    }

    /* renamed from: d */
    public static void m25609d() {
        List<Resource> list = f21829a;
        if (list != null) {
            list.clear();
        }
    }

    /* renamed from: e */
    public static void m25610e() {
        if (f21830b != null) {
            f21830b = null;
        }
    }

    /* renamed from: f */
    public static List<Resource> m25611f() {
        return f21829a;
    }

    /* renamed from: g */
    public static void m25612g(Resource item) {
        Iterator<Resource> it = f21829a.iterator();
        while (it.hasNext()) {
            if (C26117w.m106852d(item.getKey(), it.next().getKey())) {
                it.remove();
                return;
            }
        }
    }

    /* renamed from: h */
    public static void m25613h(List<Resource> chooseList) {
        a aVar = f21830b;
        if (aVar != null) {
            aVar.mo25616a(chooseList);
        }
        f21830b = null;
    }

    /* renamed from: i */
    public static void m25614i(List<Resource> list) {
        f21829a = list;
    }

    /* renamed from: j */
    public static void m25615j(boolean isChecked, Resource resource) {
        if (isChecked) {
            f21829a.add(resource);
        } else {
            m25612g(resource);
        }
    }
}
