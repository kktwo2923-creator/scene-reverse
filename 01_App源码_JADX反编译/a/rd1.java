package a;

import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final /* synthetic */ class rd1 extends ks0 implements wr0 {
    public static final rd1 k = new rd1();

    @Override // a.wr0
    public final Object i(Object obj) {
        i11 i11Var = (i11) obj;
        xk1.A(i11Var, "p0");
        Matcher matcher = i11Var.f233a;
        int end = matcher.end() + (matcher.end() == matcher.start() ? 1 : 0);
        CharSequence charSequence = i11Var.b;
        if (end > charSequence.length()) {
            return null;
        }
        Matcher matcher2 = matcher.pattern().matcher(charSequence);
        xk1.z(matcher2, "matcher.pattern().matcher(input)");
        if (matcher2.find(end)) {
            return new i11(matcher2, charSequence);
        }
        return null;
    }
}
