package a;

import android.app.Activity;
import android.content.Context;
import java.util.List;

/* loaded from: classes.dex */
public final class ld1 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f344a;
    public final int b;
    public final List c;

    public ld1(Activity activity) {
        xk1.A(activity, "ctx");
        this.f344a = activity;
        pd1 pd1Var = new pd1();
        this.b = pd1Var.d();
        this.c = pd1Var.c();
    }

    public static final String a(ld1 ld1Var, int i) {
        String string = ld1Var.f344a.getString(i);
        xk1.z(string, "ctx.getString(id)");
        return string;
    }
}
