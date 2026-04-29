package org.junit.runner;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.junit.internal.Classes;
import org.junit.runner.FilterFactory;
import org.junit.runners.model.InitializationError;
import p584ft.C33144d;

/* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
/* loaded from: e:\data\nixiang\bcaced35f6023ce2e9ab8c75e923ba45\classes7.dex */
class JUnitCommandLineParseResult {
    private final List<String> filterSpecs = new ArrayList();
    private final List<Class<?>> classes = new ArrayList();
    private final List<Throwable> parserErrors = new ArrayList();

    public String[] parseOptions(String... strArr) {
        String strSubstring;
        int i11 = 0;
        while (true) {
            if (i11 == strArr.length) {
                break;
            }
            String str = strArr[i11];
            if (str.equals(C33144d.f127409i)) {
                return copyArray(strArr, i11 + 1, strArr.length);
            }
            if (!str.startsWith(C33144d.f127409i)) {
                return copyArray(strArr, i11, strArr.length);
            }
            if (str.startsWith("--filter=") || str.equals("--filter")) {
                if (str.equals("--filter")) {
                    i11++;
                    if (i11 >= strArr.length) {
                        this.parserErrors.add(new CommandLineParserError(str + " value not specified"));
                        break;
                    }
                    strSubstring = strArr[i11];
                } else {
                    strSubstring = str.substring(str.indexOf(61) + 1);
                }
                this.filterSpecs.add(strSubstring);
            } else {
                this.parserErrors.add(new CommandLineParserError("JUnit knows nothing about the " + str + " option"));
            }
            i11++;
        }
        return new String[0];
    }

    public void parseParameters(String[] strArr) {
        for (String str : strArr) {
            try {
                this.classes.add(Classes.getClass(str));
            } catch (ClassNotFoundException e11) {
                this.parserErrors.add(new IllegalArgumentException("Could not find class [" + str + "]", e11));
            }
        }
    }

    /* compiled from: r8-map-id-5c45a4725bc07818a278d560ba587d49447d32c9992b902a74852cdc24388d66 */
    public static class CommandLineParserError extends Exception {
        private static final long serialVersionUID = 1;

        public CommandLineParserError(String str) {
            super(str);
        }
    }

    private Request applyFilterSpecs(Request request) {
        try {
            Iterator<String> it = this.filterSpecs.iterator();
            while (it.hasNext()) {
                request = request.filterWith(FilterFactories.createFilterFromFilterSpec(request, it.next()));
            }
            return request;
        } catch (FilterFactory.FilterNotCreatedException e11) {
            return errorReport(e11);
        }
    }

    private String[] copyArray(String[] strArr, int i11, int i12) {
        String[] strArr2 = new String[i12 - i11];
        for (int i13 = i11; i13 != i12; i13++) {
            strArr2[i13 - i11] = strArr[i13];
        }
        return strArr2;
    }

    private Request errorReport(Throwable th2) {
        return Request.errorReport(JUnitCommandLineParseResult.class, th2);
    }

    public static JUnitCommandLineParseResult parse(String[] strArr) {
        JUnitCommandLineParseResult jUnitCommandLineParseResult = new JUnitCommandLineParseResult();
        jUnitCommandLineParseResult.parseArgs(strArr);
        return jUnitCommandLineParseResult;
    }

    public Request createRequest(Computer computer) {
        if (!this.parserErrors.isEmpty()) {
            return errorReport(new InitializationError(this.parserErrors));
        }
        List<Class<?>> list = this.classes;
        return applyFilterSpecs(Request.classes(computer, (Class[]) list.toArray(new Class[list.size()])));
    }

    public List<Class<?>> getClasses() {
        return Collections.unmodifiableList(this.classes);
    }

    public List<String> getFilterSpecs() {
        return Collections.unmodifiableList(this.filterSpecs);
    }

    private void parseArgs(String[] strArr) {
        parseParameters(parseOptions(strArr));
    }
}
