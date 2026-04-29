package org.apache.commons.httpclient;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.httpclient.util.ParameterParser;
import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes10.dex */
public class HeaderElement extends NameValuePair {
    private static final Log LOG;
    static /* synthetic */ Class class$org$apache$commons$httpclient$HeaderElement;
    private NameValuePair[] parameters;

    public HeaderElement() {
        this((String) null, (String) null, (NameValuePair[]) null);
    }

    public static final HeaderElement[] parseElements(char[] cArr) {
        HeaderElement headerElement;
        LOG.trace("enter HeaderElement.parseElements(char[])");
        int i11 = 0;
        if (cArr == null) {
            return new HeaderElement[0];
        }
        ArrayList arrayList = new ArrayList();
        int length = cArr.length;
        boolean z11 = false;
        int i12 = 0;
        while (i11 < length) {
            char c11 = cArr[i11];
            if (c11 == '\"') {
                z11 = !z11;
            }
            if (z11 || c11 != ',') {
                headerElement = i11 == length + (-1) ? new HeaderElement(cArr, i12, length) : null;
            } else {
                headerElement = new HeaderElement(cArr, i12, i11);
                i12 = i11 + 1;
            }
            if (headerElement != null && headerElement.getName() != null) {
                arrayList.add(headerElement);
            }
            i11++;
        }
        return (HeaderElement[]) arrayList.toArray(new HeaderElement[arrayList.size()]);
    }

    static {
        Class clsClass$ = class$org$apache$commons$httpclient$HeaderElement;
        if (clsClass$ == null) {
            clsClass$ = class$("org.apache.commons.httpclient.HeaderElement");
            class$org$apache$commons$httpclient$HeaderElement = clsClass$;
        }
        LOG = LogFactory.getLog(clsClass$);
    }

    public HeaderElement(String str, String str2) {
        this(str, str2, (NameValuePair[]) null);
    }

    public static final HeaderElement[] parse(String str) throws HttpException {
        LOG.trace("enter HeaderElement.parse(String)");
        return str == null ? new HeaderElement[0] : parseElements(str.toCharArray());
    }

    public NameValuePair getParameterByName(String str) {
        LOG.trace("enter HeaderElement.getParameterByName(String)");
        if (str == null) {
            throw new IllegalArgumentException("Name may not be null");
        }
        NameValuePair[] parameters = getParameters();
        if (parameters == null) {
            return null;
        }
        for (NameValuePair nameValuePair : parameters) {
            if (nameValuePair.getName().equalsIgnoreCase(str)) {
                return nameValuePair;
            }
        }
        return null;
    }

    public NameValuePair[] getParameters() {
        return this.parameters;
    }

    public HeaderElement(String str, String str2, NameValuePair[] nameValuePairArr) {
        super(str, str2);
        this.parameters = nameValuePairArr;
    }

    public static /* synthetic */ Class class$(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException e11) {
            throw new NoClassDefFoundError(e11.getMessage());
        }
    }

    public HeaderElement(char[] cArr, int i11, int i12) {
        this();
        if (cArr == null) {
            return;
        }
        List list = new ParameterParser().parse(cArr, i11, i12, ';');
        if (list.size() > 0) {
            NameValuePair nameValuePair = (NameValuePair) list.remove(0);
            setName(nameValuePair.getName());
            setValue(nameValuePair.getValue());
            if (list.size() > 0) {
                this.parameters = (NameValuePair[]) list.toArray(new NameValuePair[list.size()]);
            }
        }
    }

    public static final HeaderElement[] parseElements(String str) {
        LOG.trace("enter HeaderElement.parseElements(String)");
        if (str == null) {
            return new HeaderElement[0];
        }
        return parseElements(str.toCharArray());
    }

    public HeaderElement(char[] cArr) {
        this(cArr, 0, cArr.length);
    }
}
