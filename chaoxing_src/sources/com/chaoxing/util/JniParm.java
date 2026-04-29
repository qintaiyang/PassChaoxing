package com.chaoxing.util;

import com.fort.andjni.JniLib;
import java.lang.reflect.Field;
import java.util.HashMap;
import p501d1.InterfaceC32369r;
import p584ft.C33143c;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
public class JniParm {
    public String className;
    public Class<?> parmClass;
    public HashMap<String, JniParm> parms;

    public JniParm(Class<?> parm) {
        JniLib.m107279cV(JniParm.class, this, parm, 160);
    }

    public JniParm getSubParm(String parmName) {
        if (parmName == null) {
            return null;
        }
        JniParm jniParm = this;
        for (String str : parmName.split("\\.")) {
            jniParm = jniParm.parms.get(str);
            if (jniParm == null) {
                return null;
            }
        }
        return jniParm;
    }

    public String getSubParmType(String parmName) {
        Object objM107277cL = JniLib.m107277cL(JniParm.class, this, parmName, Integer.valueOf(InterfaceC32369r.f125157M0));
        if (objM107277cL == null) {
            return null;
        }
        return (String) objM107277cL;
    }

    public void init() throws SecurityException {
        this.className = this.parmClass.getName().replaceAll("\\.", "/");
        if (String.class.equals(this.parmClass) || this.parmClass.getName().contains("$")) {
            return;
        }
        for (Field field : this.parmClass.getFields()) {
            Class<?> type = field.getType();
            if (type.isArray()) {
                type = type.getComponentType();
            }
            if (!C33143c.m134567a(type)) {
                this.parms.put(field.getName(), new JniParm(type));
            }
        }
    }
}
