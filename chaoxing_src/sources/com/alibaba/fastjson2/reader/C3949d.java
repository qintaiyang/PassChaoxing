package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C4271s0;
import com.alibaba.fastjson2.util.C4279x;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Parameter;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import p501d1.C32358g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3949d<T> implements Function<Map<Long, Object>, T> {

    /* renamed from: a */
    public final Constructor f8036a;

    /* renamed from: b */
    public final Parameter[] f8037b;

    /* renamed from: c */
    public final String[] f8038c;

    /* renamed from: d */
    public final boolean f8039d;

    /* renamed from: e */
    public final long[] f8040e;

    /* renamed from: f */
    public final List<Constructor> f8041f;

    /* renamed from: g */
    public Map<Set<Long>, Constructor> f8042g;

    /* renamed from: h */
    public Map<Set<Long>, String[]> f8043h;

    /* renamed from: i */
    public Map<Set<Long>, long[]> f8044i;

    /* renamed from: j */
    public Map<Set<Long>, Type[]> f8045j;

    public C3949d(Constructor constructor, String... strArr) {
        this(null, constructor, null, strArr);
    }

    public C3949d(Constructor constructor, Constructor constructor2, String... strArr) {
        this(null, constructor, constructor2, strArr);
    }

    @Override // java.util.function.Function
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(Map<Long, Object> map) {
        Object[] objArr;
        Set<Long> setKeySet;
        Constructor constructor;
        long[] jArr = this.f8040e;
        int length = jArr.length;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i12 >= length) {
                break;
            }
            if (map.containsKey(Long.valueOf(jArr[i12]))) {
                i12++;
            } else if (this.f8042g != null && (constructor = this.f8042g.get((setKeySet = map.keySet()))) != null) {
                long[] jArr2 = this.f8044i.get(setKeySet);
                Type[] typeArr = this.f8045j.get(setKeySet);
                Object[] objArr2 = new Object[jArr2.length];
                while (i11 < jArr2.length) {
                    Object objM11192h = map.get(Long.valueOf(jArr2[i11]));
                    Type type = typeArr[i11];
                    if (objM11192h == null) {
                        objM11192h = C4271s0.m11192h(type);
                    }
                    objArr2[i11] = objM11192h;
                    i11++;
                }
                try {
                    return (T) constructor.newInstance(objArr2);
                } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e11) {
                    throw new JSONException("invoke constructor error, " + constructor, e11);
                }
            }
        }
        if (this.f8039d) {
            objArr = new Object[this.f8037b.length + 2];
            int i13 = 0;
            while (i11 < this.f8037b.length) {
                Object obj = map.get(Long.valueOf(this.f8040e[i11]));
                if (obj != null) {
                    objArr[i11] = obj;
                } else {
                    i13 |= 1 << i11;
                    Class type2 = this.f8037b[i11].getType();
                    if (type2.isPrimitive()) {
                        objArr[i11] = C4271s0.m11192h(type2);
                    }
                }
                i11++;
            }
            objArr[i11] = Integer.valueOf(i13);
        } else {
            int length2 = this.f8037b.length;
            Object[] objArr3 = new Object[length2];
            while (i11 < length2) {
                Class type3 = this.f8037b[i11].getType();
                Object objM11192h2 = map.get(Long.valueOf(this.f8040e[i11]));
                if (objM11192h2 == null) {
                    objM11192h2 = C4271s0.m11192h(type3);
                }
                objArr3[i11] = objM11192h2;
                i11++;
            }
            objArr = objArr3;
        }
        try {
            return (T) this.f8036a.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e12) {
            throw new JSONException("invoke constructor error, " + this.f8036a, e12);
        }
    }

    public C3949d(List<Constructor> list, Constructor constructor, String... strArr) {
        this(list, constructor, null, strArr);
    }

    public C3949d(List<Constructor> list, Constructor constructor, Constructor constructor2, String... strArr) throws SecurityException, IOException {
        String name;
        boolean z11 = constructor2 != null;
        this.f8039d = z11;
        this.f8036a = z11 ? constructor2 : constructor;
        Parameter[] parameters = constructor.getParameters();
        this.f8037b = parameters;
        this.f8038c = strArr;
        this.f8040e = new long[parameters.length];
        int i11 = 0;
        while (true) {
            Parameter[] parameterArr = this.f8037b;
            if (i11 >= parameterArr.length) {
                break;
            }
            if (i11 >= strArr.length) {
                name = parameterArr[i11].getName();
            } else {
                name = strArr[i11];
            }
            this.f8040e[i11] = C4279x.m11246a(name);
            i11++;
        }
        this.f8041f = list;
        if (list != null) {
            this.f8042g = new HashMap(list.size());
            this.f8043h = new HashMap(list.size());
            this.f8045j = new HashMap(list.size());
            this.f8044i = new HashMap(list.size());
            for (Constructor constructor3 : list) {
                constructor3.setAccessible(true);
                String[] strArrM131840b = C32358g.m131840b(constructor3);
                long[] jArr = new long[strArrM131840b.length];
                Type[] genericParameterTypes = constructor3.getGenericParameterTypes();
                HashSet hashSet = new HashSet(strArrM131840b.length);
                for (int i12 = 0; i12 < strArrM131840b.length; i12++) {
                    long jM11246a = C4279x.m11246a(strArrM131840b[i12]);
                    jArr[i12] = jM11246a;
                    hashSet.add(Long.valueOf(jM11246a));
                }
                this.f8042g.put(hashSet, constructor3);
                this.f8043h.put(hashSet, strArrM131840b);
                this.f8044i.put(hashSet, jArr);
                this.f8045j.put(hashSet, genericParameterTypes);
            }
        }
    }
}
