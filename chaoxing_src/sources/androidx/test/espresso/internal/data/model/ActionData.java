package androidx.test.espresso.internal.data.model;

import androidx.test.espresso.ViewAction;
import kotlin.jvm.internal.C35645f0;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes.dex */
public final class ActionData {
    private final String constraints;
    private final String desc;
    public ScreenData dest;
    private final Integer index;
    private final String name;
    public ScreenData source;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionData(int i11, ViewAction viewAction) {
        this(Integer.valueOf(i11), viewAction.getClass().getSimpleName(), viewAction.getDescription(), viewAction.getConstraints().toString());
        C35645f0.m144276p(viewAction, "viewAction");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ActionData)) {
            return false;
        }
        ActionData actionData = (ActionData) obj;
        return C35645f0.m144267g(this.index, actionData.index) && C35645f0.m144267g(this.name, actionData.name) && C35645f0.m144267g(this.desc, actionData.desc) && C35645f0.m144267g(this.constraints, actionData.constraints);
    }

    public static /* synthetic */ ActionData copy$default(ActionData actionData, Integer num, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = actionData.index;
        }
        if ((i11 & 2) != 0) {
            str = actionData.name;
        }
        if ((i11 & 4) != 0) {
            str2 = actionData.desc;
        }
        if ((i11 & 8) != 0) {
            str3 = actionData.constraints;
        }
        return actionData.copy(num, str, str2, str3);
    }

    public final Integer component1() {
        return this.index;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.desc;
    }

    public final String component4() {
        return this.constraints;
    }

    public final ActionData copy(Integer num, String str, String str2, String str3) {
        return new ActionData(num, str, str2, str3);
    }

    public final String getConstraints() {
        return this.constraints;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final ScreenData getDest() {
        ScreenData screenData = this.dest;
        if (screenData != null) {
            return screenData;
        }
        C35645f0.m144260S("dest");
        return null;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final String getName() {
        return this.name;
    }

    public final ScreenData getSource() {
        ScreenData screenData = this.source;
        if (screenData != null) {
            return screenData;
        }
        C35645f0.m144260S("source");
        return null;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.desc;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.constraints;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setDest(ScreenData screenData) {
        C35645f0.m144276p(screenData, "<set-?>");
        this.dest = screenData;
    }

    public final void setSource(ScreenData screenData) {
        C35645f0.m144276p(screenData, "<set-?>");
        this.source = screenData;
    }

    public String toString() {
        return "ActionData(index=" + this.index + ", name=" + this.name + ", desc=" + this.desc + ", constraints=" + this.constraints + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ActionData(ScreenData source, ScreenData dest) {
        this(null, null, null, null);
        C35645f0.m144276p(source, "source");
        C35645f0.m144276p(dest, "dest");
        setSource(source);
        setDest(dest);
    }

    public ActionData(Integer num, String str, String str2, String str3) {
        this.index = num;
        this.name = str;
        this.desc = str2;
        this.constraints = str3;
    }
}
