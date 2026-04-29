package org.scilab.forge.jlatexmath;

import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashMap;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes2.dex */
public class MacroInfo {
    public static HashMap<String, MacroInfo> Commands = new HashMap<>(300);
    public static HashMap<String, Object> Packages = new HashMap<>();
    public boolean hasOptions;
    public Method macro;
    public int nbArgs;
    public Object pack;
    public int posOpts;

    public MacroInfo(Object obj, Method method, int i11) {
        this.hasOptions = false;
        this.pack = obj;
        this.macro = method;
        this.nbArgs = i11;
    }

    public Object invoke(TeXParser teXParser, String[] strArr) throws ParseException {
        try {
            return this.macro.invoke(this.pack, teXParser, strArr);
        } catch (IllegalAccessException e11) {
            throw new ParseException("Problem with command " + strArr[0] + " at position " + teXParser.getLine() + Constants.COLON_SEPARATOR + teXParser.getCol() + "\n", e11);
        } catch (IllegalArgumentException e12) {
            throw new ParseException("Problem with command " + strArr[0] + " at position " + teXParser.getLine() + Constants.COLON_SEPARATOR + teXParser.getCol() + "\n", e12);
        } catch (InvocationTargetException e13) {
            throw new ParseException("Problem with command " + strArr[0] + " at position " + teXParser.getLine() + Constants.COLON_SEPARATOR + teXParser.getCol() + "\n" + e13.getCause().getMessage());
        }
    }

    public MacroInfo(Object obj, Method method, int i11, int i12) {
        this(obj, method, i11);
        this.hasOptions = true;
        this.posOpts = i12;
    }

    public MacroInfo(int i11, int i12) {
        this((Object) null, (Method) null, i11);
        this.hasOptions = true;
        this.posOpts = i12;
    }

    public MacroInfo(int i11) {
        this((Object) null, (Method) null, i11);
    }

    public MacroInfo(String str, String str2, float f11) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.hasOptions = false;
        int i11 = (int) f11;
        Class<?>[] clsArr = {TeXParser.class, String[].class};
        try {
            Object objNewInstance = Packages.get(str);
            if (objNewInstance == null) {
                objNewInstance = Class.forName(str).getConstructor(null).newInstance(null);
                Packages.put(str, objNewInstance);
            }
            this.pack = objNewInstance;
            this.macro = objNewInstance.getClass().getDeclaredMethod(str2, clsArr);
            this.nbArgs = i11;
        } catch (Exception e11) {
            System.err.println("Cannot load package " + str + Constants.COLON_SEPARATOR);
            System.err.println(e11.toString());
        }
    }

    public MacroInfo(String str, String str2, float f11, float f12) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        this.hasOptions = false;
        int i11 = (int) f11;
        Class<?>[] clsArr = {TeXParser.class, String[].class};
        try {
            Object objNewInstance = Packages.get(str);
            if (objNewInstance == null) {
                objNewInstance = Class.forName(str).getConstructor(null).newInstance(null);
                Packages.put(str, objNewInstance);
            }
            this.pack = objNewInstance;
            this.macro = objNewInstance.getClass().getDeclaredMethod(str2, clsArr);
            this.nbArgs = i11;
            this.hasOptions = true;
            this.posOpts = (int) f12;
        } catch (Exception e11) {
            System.err.println("Cannot load package " + str + Constants.COLON_SEPARATOR);
            System.err.println(e11.toString());
        }
    }
}
