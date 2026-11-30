package a;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* loaded from: classes.dex */
public abstract class mt1 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static zy b(View view, zy zyVar) {
        ContentInfo j = zyVar.f784a.j();
        Objects.requireNonNull(j);
        ContentInfo f = uy.f(j);
        ContentInfo performReceiveContent = view.performReceiveContent(f);
        if (performReceiveContent == null) {
            return null;
        }
        return performReceiveContent == f ? zyVar : new zy(new ux0(performReceiveContent));
    }

    public static void c(View view, String[] strArr, i61 i61Var) {
        if (i61Var == null) {
            view.setOnReceiveContentListener(strArr, null);
        } else {
            view.setOnReceiveContentListener(strArr, new nt1(i61Var));
        }
    }
}
