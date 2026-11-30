package a;

import com.omarea.krscript.model.ShellHandlerBase;
import java.io.File;
import java.util.Comparator;
import java.util.Locale;

/* loaded from: classes.dex */
public final class uj implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f620a;
    public final /* synthetic */ Comparator b;

    public /* synthetic */ uj(vz vzVar, int i) {
        this.f620a = i;
        this.b = vzVar;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i = this.f620a;
        Comparator comparator = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                int compare = comparator.compare(obj, obj2);
                if (compare != 0) {
                    return compare;
                }
                File file = (File) obj;
                xk1.x(file);
                String name = file.getName();
                xk1.z(name, "it!!.name");
                Locale locale = Locale.getDefault();
                xk1.z(locale, "getDefault()");
                String lowerCase = name.toLowerCase(locale);
                xk1.z(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                File file2 = (File) obj2;
                xk1.x(file2);
                String name2 = file2.getName();
                xk1.z(name2, "it!!.name");
                Locale locale2 = Locale.getDefault();
                xk1.z(locale2, "getDefault()");
                String lowerCase2 = name2.toLowerCase(locale2);
                xk1.z(lowerCase2, "this as java.lang.String).toLowerCase(locale)");
                return xk1.I(lowerCase, lowerCase2);
            case 1:
                int compare2 = comparator.compare(obj, obj2);
                return compare2 != 0 ? compare2 : am1.b2(((ff1) obj).b, ((ff1) obj2).b);
            default:
                int compare3 = comparator.compare(obj, obj2);
                if (compare3 != 0) {
                    return compare3;
                }
                ff1 ff1Var = (ff1) obj2;
                ff1 ff1Var2 = (ff1) obj;
                int b2 = am1.b2(am1.B2(ff1Var2.b, '.', ""), am1.B2(ff1Var.b, '.', ""));
                return b2 != 0 ? b2 : am1.b2(ff1Var2.b, ff1Var.b);
        }
    }
}
