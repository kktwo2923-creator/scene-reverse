package a;

import java.util.regex.Matcher;

/* loaded from: classes.dex */
public final class i11 {

    /* renamed from: a, reason: collision with root package name */
    public final Matcher f233a;
    public final CharSequence b;
    public final h11 c;

    public i11(Matcher matcher, CharSequence charSequence) {
        xk1.A(charSequence, "input");
        this.f233a = matcher;
        this.b = charSequence;
        this.c = new h11(this);
    }

    public final String a() {
        String group = this.f233a.group();
        xk1.z(group, "matchResult.group()");
        return group;
    }
}
