package com.alibaba.fastjson2.reader;

import com.alibaba.fastjson2.JSONException;
import com.alibaba.fastjson2.util.C3745s0;
import com.alibaba.fastjson2.util.C3753x;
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
import p179d1.C5676g;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* renamed from: com.alibaba.fastjson2.reader.d */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes3.dex */
public class C3423d<T> implements Function<Map<Long, Object>, T> {

    /* renamed from: a */
    public final Constructor f6309a;

    /* renamed from: b */
    public final Parameter[] f6310b;

    /* renamed from: c */
    public final String[] f6311c;

    /* renamed from: d */
    public final boolean f6312d;

    /* renamed from: e */
    public final long[] f6313e;

    /* renamed from: f */
    public final List<Constructor> f6314f;

    /* renamed from: g */
    public Map<Set<Long>, Constructor> f6315g;

    /* renamed from: h */
    public Map<Set<Long>, String[]> f6316h;

    /* renamed from: i */
    public Map<Set<Long>, long[]> f6317i;

    /* renamed from: j */
    public Map<Set<Long>, Type[]> f6318j;

    public C3423d(Constructor constructor, String... strArr) {
        this(null, constructor, null, strArr);
    }

    public C3423d(Constructor constructor, Constructor constructor2, String... strArr) {
        this(null, constructor, constructor2, strArr);
    }

    @Override // java.util.function.Function
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public T apply(Map<Long, Object> map) {
        Object[] objArr;
        Set<Long> setKeySet;
        Constructor constructor;
        long[] jArr = this.f6313e;
        int length = jArr.length;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            if (map.containsKey(Long.valueOf(jArr[i10]))) {
                i10++;
            } else if (this.f6315g != null && (constructor = this.f6315g.get((setKeySet = map.keySet()))) != null) {
                long[] jArr2 = this.f6317i.get(setKeySet);
                Type[] typeArr = this.f6318j.get(setKeySet);
                Object[] objArr2 = new Object[jArr2.length];
                while (i9 < jArr2.length) {
                    Object objM7910h = map.get(Long.valueOf(jArr2[i9]));
                    Type type = typeArr[i9];
                    if (objM7910h == null) {
                        objM7910h = C3745s0.m7910h(type);
                    }
                    objArr2[i9] = objM7910h;
                    i9++;
                }
                try {
                    return (T) constructor.newInstance(objArr2);
                } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e10) {
                    throw new JSONException("invoke constructor error, " + constructor, e10);
                }
            }
        }
        if (this.f6312d) {
            objArr = new Object[this.f6310b.length + 2];
            int i11 = 0;
            while (i9 < this.f6310b.length) {
                Object obj = map.get(Long.valueOf(this.f6313e[i9]));
                if (obj != null) {
                    objArr[i9] = obj;
                } else {
                    i11 |= 1 << i9;
                    Class type2 = this.f6310b[i9].getType();
                    if (type2.isPrimitive()) {
                        objArr[i9] = C3745s0.m7910h(type2);
                    }
                }
                i9++;
            }
            objArr[i9] = Integer.valueOf(i11);
        } else {
            int length2 = this.f6310b.length;
            Object[] objArr3 = new Object[length2];
            while (i9 < length2) {
                Class type3 = this.f6310b[i9].getType();
                Object objM7910h2 = map.get(Long.valueOf(this.f6313e[i9]));
                if (objM7910h2 == null) {
                    objM7910h2 = C3745s0.m7910h(type3);
                }
                objArr3[i9] = objM7910h2;
                i9++;
            }
            objArr = objArr3;
        }
        try {
            return (T) this.f6309a.newInstance(objArr);
        } catch (IllegalAccessException | IllegalArgumentException | InstantiationException | InvocationTargetException e11) {
            throw new JSONException("invoke constructor error, " + this.f6309a, e11);
        }
    }

    public C3423d(List<Constructor> list, Constructor constructor, String... strArr) {
        this(list, constructor, null, strArr);
    }

    public C3423d(List<Constructor> list, Constructor constructor, Constructor constructor2, String... strArr) throws SecurityException, IOException {
        String name;
        boolean z9 = constructor2 != null;
        this.f6312d = z9;
        this.f6309a = z9 ? constructor2 : constructor;
        Parameter[] parameters = constructor.getParameters();
        this.f6310b = parameters;
        this.f6311c = strArr;
        this.f6313e = new long[parameters.length];
        int i9 = 0;
        while (true) {
            Parameter[] parameterArr = this.f6310b;
            if (i9 >= parameterArr.length) {
                break;
            }
            if (i9 >= strArr.length) {
                name = parameterArr[i9].getName();
            } else {
                name = strArr[i9];
            }
            this.f6313e[i9] = C3753x.m7964a(name);
            i9++;
        }
        this.f6314f = list;
        if (list != null) {
            this.f6315g = new HashMap(list.size());
            this.f6316h = new HashMap(list.size());
            this.f6318j = new HashMap(list.size());
            this.f6317i = new HashMap(list.size());
            for (Constructor constructor3 : list) {
                constructor3.setAccessible(true);
                String[] strArrM19085b = C5676g.m19085b(constructor3);
                long[] jArr = new long[strArrM19085b.length];
                Type[] genericParameterTypes = constructor3.getGenericParameterTypes();
                HashSet hashSet = new HashSet(strArrM19085b.length);
                for (int i10 = 0; i10 < strArrM19085b.length; i10++) {
                    long jM7964a = C3753x.m7964a(strArrM19085b[i10]);
                    jArr[i10] = jM7964a;
                    hashSet.add(Long.valueOf(jM7964a));
                }
                this.f6315g.put(hashSet, constructor3);
                this.f6316h.put(hashSet, strArrM19085b);
                this.f6317i.put(hashSet, jArr);
                this.f6318j.put(hashSet, genericParameterTypes);
            }
        }
    }
}
