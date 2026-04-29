package com.chaoxing.core.util;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.view.View;
import android.view.ViewParent;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.alibaba.android.arouter.utils.C3734b;
import com.chaoxing.android.log.C6335d;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import uz.C40592d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.chaoxing.core.util.l */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes4.dex */
public class C6783l {

    /* renamed from: a */
    public static final String f21029a = "l";

    /* renamed from: b */
    public static HashMap<Class<?>, HashMap<String, a>> f21030b = new HashMap<>();

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    /* renamed from: com.chaoxing.core.util.l$a */
    public static abstract class a {

        /* renamed from: a */
        public Method f21031a;

        /* renamed from: b */
        public abstract Object mo24764b(Cursor cursor, String col);

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$a, reason: collision with other inner class name */
        public class C42058a extends a {
            public C42058a(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return Integer.valueOf(cursor.getInt(cursor.getColumnIndex(col)));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$b */
        public class b extends a {
            public b(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return cursor.getString(cursor.getColumnIndex(col));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$c */
        public class c extends a {
            public c(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return Float.valueOf(cursor.getFloat(cursor.getColumnIndex(col)));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$d */
        public class d extends a {
            public d(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return Short.valueOf(cursor.getShort(cursor.getColumnIndex(col)));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$e */
        public class e extends a {
            public e(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return Long.valueOf(cursor.getLong(cursor.getColumnIndex(col)));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$f */
        public class f extends a {
            public f(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return cursor.getBlob(cursor.getColumnIndex(col));
            }
        }

        /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
        /* renamed from: com.chaoxing.core.util.l$a$g */
        public class g extends a {
            public g(Method method) {
                super(method);
            }

            @Override // com.chaoxing.core.util.C6783l.a
            /* renamed from: b */
            public Object mo24764b(Cursor cursor, String col) {
                return Double.valueOf(cursor.getDouble(cursor.getColumnIndex(col)));
            }
        }

        /* renamed from: a */
        public static a m24763a(Method method, Class<?> paramType) {
            if ("int".equals(paramType.getName())) {
                return new C42058a(method);
            }
            if ("java.lang.String".equals(paramType.getName())) {
                return new b(method);
            }
            if (TypedValues.Custom.S_FLOAT.equals(paramType.getName())) {
                return new c(method);
            }
            if ("short".equals(paramType.getName())) {
                return new d(method);
            }
            if ("long".equals(paramType.getName())) {
                return new e(method);
            }
            if ("[B".equals(paramType.getName())) {
                return new f(method);
            }
            if ("double".equals(paramType.getName())) {
                return new g(method);
            }
            return null;
        }

        public a(Method method) {
            this.f21031a = method;
        }
    }

    /* renamed from: a */
    public static boolean m24752a(Context context, String filename, String key) {
        return context.getSharedPreferences(filename, 0).getBoolean(key, false);
    }

    /* renamed from: b */
    public static int m24753b(Context context, String filename, String key) {
        SharedPreferences sharedPreferences = context.getSharedPreferences(filename, 0);
        if (sharedPreferences.contains(key)) {
            return sharedPreferences.getInt(key, 0);
        }
        return 0;
    }

    /* renamed from: c */
    public static String m24754c(Context context, String filename, String key) {
        return context.getSharedPreferences(filename, 0).getString(key, "");
    }

    /* renamed from: e */
    public static <T> T m24756e(Class<T> claz, Cursor cursor, String[] cols) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        T tNewInstance;
        try {
            tNewInstance = claz.newInstance();
        } catch (Exception e11) {
            C6335d.m22919d().mo22908e(f21029a, (String) null, e11);
            tNewInstance = null;
        }
        HashMap<String, a> mapM24757g = m24757g(claz);
        for (String str : cols) {
            a aVar = mapM24757g.get(str.toLowerCase(Locale.getDefault()));
            if (aVar == null) {
                throw new IllegalAccessError("Can't find \"" + str + "\"+ setter for " + claz + C3734b.f7400h);
            }
            try {
                aVar.f21031a.invoke(tNewInstance, aVar.mo24764b(cursor, str));
            } catch (Exception e12) {
                C6335d.m22919d().mo22908e(f21029a, (String) null, e12);
            }
        }
        return tNewInstance;
    }

    /* renamed from: h */
    public static View m24758h(View v11) {
        return m24759i(v11, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    public static View m24759i(View view, int i11) {
        if (i11 < -1) {
            throw new IllegalArgumentException("deep must be >= -1 ");
        }
        if (i11 == 0) {
            return (View) view.getParent();
        }
        if (-1 == i11) {
            return view.getRootView();
        }
        int i12 = 1;
        ViewParent parent = view.getParent();
        while (true) {
            ViewParent parent2 = parent.getParent();
            if (parent2 == 0) {
                return null;
            }
            int i13 = i12 + 1;
            if (i12 == i11) {
                return (View) parent2;
            }
            i12 = i13;
            parent = parent2;
        }
    }

    /* renamed from: g */
    public static HashMap<String, a> m24757g(Class<?> claz) throws SecurityException {
        HashMap<String, a> map = f21030b.get(claz);
        if (map == null) {
            map = new HashMap<>();
            for (Method method : claz.getMethods()) {
                String name = method.getName();
                if (name.startsWith(C40592d.f148097h)) {
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    if (parameterTypes.length == 1) {
                        String lowerCase = name.substring(3).toLowerCase(Locale.getDefault());
                        a aVarM24763a = a.m24763a(method, parameterTypes[0]);
                        if (aVarM24763a != null) {
                            map.put(lowerCase, aVarM24763a);
                        }
                    }
                }
            }
            f21030b.put(claz, map);
        }
        return map;
    }

    /* renamed from: d */
    public static void m24755d(Context context, String filename, String key, Object value) {
        String lowerCase = value.getClass().getName().toLowerCase(Locale.getDefault());
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(filename, 0).edit();
        if ("int".equals(lowerCase)) {
            editorEdit.putInt(key, ((Integer) value).intValue());
        } else if (TypedValues.Custom.S_BOOLEAN.equals(lowerCase)) {
            editorEdit.putBoolean(key, ((Boolean) value).booleanValue());
        } else if ("java.lang.string".equals(lowerCase)) {
            editorEdit.putString(key, (String) value);
        } else if (TypedValues.Custom.S_FLOAT.equals(lowerCase)) {
            editorEdit.putFloat(key, ((Float) value).floatValue());
        } else if ("long".equals(lowerCase)) {
            editorEdit.putLong(key, ((Long) value).longValue());
        }
        editorEdit.commit();
    }

    /* renamed from: j */
    public static <T extends View> T m24760j(Activity activity, int i11) {
        return (T) activity.findViewById(i11);
    }

    /* renamed from: k */
    public static <T extends View> T m24761k(View view, int i11) {
        return (T) view.findViewById(i11);
    }

    /* renamed from: f */
    public int m24762f(File file) {
        if (file.exists()) {
            if (file.isFile()) {
                file.delete();
                return 1;
            }
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    m24762f(file2);
                }
                file.delete();
                return 1;
            }
            return 1;
        }
        System.out.println("file not exist:" + file);
        return 0;
    }
}
