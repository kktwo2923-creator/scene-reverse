package a;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public abstract class up0 {

    /* renamed from: a, reason: collision with root package name */
    public static final zp0 f624a = new zp0();
    public static final bq0 b;

    static {
        bq0 bq0Var;
        try {
            bq0Var = (bq0) eq0.class.getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            bq0Var = null;
        }
        b = bq0Var;
    }

    public static void a(tm0 tm0Var, tm0 tm0Var2, boolean z) {
        if (z) {
            tm0Var2.getClass();
        } else {
            tm0Var.getClass();
        }
    }

    public static void b(ArrayList arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((View) arrayList.get(size)).setVisibility(i);
        }
    }
}
