package a;

import android.content.Context;
import android.content.res.Resources;
import java.util.Locale;

/* loaded from: classes.dex */
public class ge1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f181a;
    public final sd1 b;

    public ge1(Context context) {
        xk1.A(context, "context");
        this.f181a = context;
        this.b = new sd1();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0022 -> B:8:0x0023). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String a(String str, boolean z) {
        String str2;
        String str3;
        i11 a2;
        h11 h11Var;
        g11 g11Var;
        h11 h11Var2;
        g11 g11Var2;
        String str4 = str;
        xk1.A(str4, "originRow");
        sd1 sd1Var = this.b;
        i11 a3 = sd1Var.a(0, str4);
        if (a3 != null && (h11Var2 = a3.c) != null && (g11Var2 = (g11) ww.x2(h11Var2)) != null) {
            str2 = g11Var2.f171a;
            while (str2 != null) {
                Character ch = !am1.d2(str2, ":") ? am1.d2(str2, "/") ? '/' : null : ':';
                if (ch != null) {
                    Context context = this.f181a;
                    Resources resources = context.getResources();
                    String substring = str2.substring(1, am1.i2(str2, ch.charValue(), false, 6));
                    xk1.z(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                    Locale locale = Locale.ENGLISH;
                    String l = dl1.l(locale, "ENGLISH", substring, locale, "this as java.lang.String).toLowerCase(locale)");
                    String substring2 = str2.substring(am1.i2(str2, ch.charValue(), false, 6) + 1);
                    xk1.z(substring2, "this as java.lang.String).substring(startIndex)");
                    try {
                    } catch (Exception unused) {
                        if (am1.d2(str2, "[(") && am1.d2(str2, ")]")) {
                            str3 = str2.substring(am1.j2(str2, "[(", 0, false, 6) + 2, am1.j2(str2, ")]", 0, false, 6));
                            xk1.z(str3, "this as java.lang.String…ing(startIndex, endIndex)");
                        }
                    }
                    int identifier = resources.getIdentifier(substring2, l, context.getPackageName());
                    if (xk1.g(l, "string")) {
                        str3 = resources.getString(identifier);
                        xk1.z(str3, "resources.getString(id)");
                    } else if (xk1.g(l, "dimen")) {
                        str3 = String.valueOf(resources.getDimension(identifier));
                    }
                    if (z && str3.length() > 0) {
                        str3 = am1.t2(str3, "&", "&amp;");
                    }
                    str4 = am1.t2(str4, str2, str3);
                    a2 = sd1Var.a(0, str4);
                    if (a2 != null && (h11Var = a2.c) != null && (g11Var = (g11) ww.x2(h11Var)) != null) {
                        str2 = g11Var.f171a;
                    }
                }
                str3 = "";
                if (z) {
                    str3 = am1.t2(str3, "&", "&amp;");
                }
                str4 = am1.t2(str4, str2, str3);
                a2 = sd1Var.a(0, str4);
                if (a2 != null) {
                    str2 = g11Var.f171a;
                }
            }
            return str4;
        }
        str2 = null;
        while (str2 != null) {
        }
        return str4;
    }
}
