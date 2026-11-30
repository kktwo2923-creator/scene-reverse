package a;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes.dex */
public final class sd1 implements Serializable {
    public final Pattern c;

    public sd1() {
        wk1.g(1, "option");
        int b = dl1.b(1);
        Pattern compile = Pattern.compile("@(string|dimen)[:/][_a-z][_0-9a-z]+", (b & 2) != 0 ? b | 64 : b);
        xk1.z(compile, "compile(pattern, ensureUnicodeCase(option.value))");
        this.c = compile;
    }

    public sd1(String str) {
        Pattern compile = Pattern.compile(str);
        xk1.z(compile, "compile(pattern)");
        this.c = compile;
    }

    public static ct0 b(sd1 sd1Var, CharSequence charSequence) {
        xk1.A(charSequence, "input");
        if (charSequence.length() >= 0) {
            qd1 qd1Var = new qd1(sd1Var, charSequence, 0);
            rd1 rd1Var = rd1.k;
            return new ct0(qd1Var);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: 0, input length: " + charSequence.length());
    }

    public final i11 a(int i, CharSequence charSequence) {
        xk1.A(charSequence, "input");
        Matcher matcher = this.c.matcher(charSequence);
        xk1.z(matcher, "nativePattern.matcher(input)");
        if (matcher.find(i)) {
            return new i11(matcher, charSequence);
        }
        return null;
    }

    public final boolean c(CharSequence charSequence) {
        xk1.A(charSequence, "input");
        return this.c.matcher(charSequence).matches();
    }

    public final List d(CharSequence charSequence) {
        xk1.A(charSequence, "input");
        int i = 0;
        am1.u2(0);
        Matcher matcher = this.c.matcher(charSequence);
        if (!matcher.find()) {
            return xk1.D0(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        do {
            arrayList.add(charSequence.subSequence(i, matcher.start()).toString());
            i = matcher.end();
        } while (matcher.find());
        arrayList.add(charSequence.subSequence(i, charSequence.length()).toString());
        return arrayList;
    }

    public final String toString() {
        String pattern = this.c.toString();
        xk1.z(pattern, "nativePattern.toString()");
        return pattern;
    }
}
