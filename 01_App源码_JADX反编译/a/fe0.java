package a;

import android.app.Activity;
import android.content.Context;

/* loaded from: classes.dex */
public final class fe0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f151a;

    public fe0(Activity activity) {
        xk1.A(activity, "ctx");
        this.f151a = activity;
    }

    public static final String a(fe0 fe0Var, int i) {
        String string = fe0Var.f151a.getString(i);
        xk1.z(string, "ctx.getString(id)");
        return string;
    }
}
