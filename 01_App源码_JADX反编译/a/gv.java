package a;

import java.nio.charset.Charset;

/* loaded from: classes.dex */
public abstract class gv {

    /* renamed from: a, reason: collision with root package name */
    public static final Charset f197a;

    static {
        Charset forName = Charset.forName("UTF-8");
        xk1.z(forName, "forName(\"UTF-8\")");
        f197a = forName;
        xk1.z(Charset.forName("UTF-16"), "forName(\"UTF-16\")");
        xk1.z(Charset.forName("UTF-16BE"), "forName(\"UTF-16BE\")");
        xk1.z(Charset.forName("UTF-16LE"), "forName(\"UTF-16LE\")");
        xk1.z(Charset.forName("US-ASCII"), "forName(\"US-ASCII\")");
        xk1.z(Charset.forName("ISO-8859-1"), "forName(\"ISO-8859-1\")");
    }
}
