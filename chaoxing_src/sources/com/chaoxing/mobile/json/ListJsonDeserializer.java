package com.chaoxing.mobile.json;

import com.google.gson.AbstractC26866i;
import com.google.gson.C26863f;
import com.google.gson.C26942l;
import com.google.gson.InterfaceC26864g;
import com.google.gson.InterfaceC26865h;
import com.google.gson.JsonParseException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import p961t9.C40262a;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes5.dex */
public class ListJsonDeserializer implements InterfaceC26865h<List<?>> {
    @Override // com.google.gson.InterfaceC26865h
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public List<?> mo52048a(AbstractC26866i json, Type typeOfT, InterfaceC26864g context) throws JsonParseException {
        Type type;
        if (json.m108029A()) {
            json = C26942l.m108273f(json.mo108027w());
        }
        List<?> arrayList = null;
        if (!json.m108034x()) {
            return null;
        }
        if (typeOfT instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) typeOfT;
            if (parameterizedType.getActualTypeArguments().length > 0) {
                type = parameterizedType.getActualTypeArguments()[0];
            } else {
                type = null;
            }
            if (type != null) {
                Type rawType = parameterizedType.getRawType();
                if (rawType instanceof Class) {
                    Class cls = (Class) rawType;
                    if (cls == List.class) {
                        arrayList = new ArrayList<>();
                    } else if (!cls.isInterface() && List.class.isAssignableFrom(cls)) {
                        try {
                            arrayList = (List) ((Class) rawType).newInstance();
                        } catch (IllegalAccessException | InstantiationException e11) {
                            throw new JsonParseException(e11);
                        }
                    }
                }
            }
        } else {
            type = null;
        }
        if (arrayList != null) {
            C26863f c26863fM108030m = json.m108030m();
            for (int i11 = 0; i11 < c26863fM108030m.size(); i11++) {
                arrayList.add(context.mo108028a(c26863fM108030m.m108010L(i11), type));
            }
            return arrayList;
        }
        return (List) C40262a.m163451d().m107979e().m107930m(json, typeOfT);
    }
}
