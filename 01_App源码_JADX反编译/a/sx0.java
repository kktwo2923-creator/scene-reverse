package a;

import android.content.Context;
import com.omarea.vtools.activities.ActivitySwap;

/* loaded from: classes.dex */
public final class sx0 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f563a;

    public sx0(ActivitySwap activitySwap) {
        this.f563a = activitySwap;
    }

    public static final String a(sx0 sx0Var, int i) {
        String string = sx0Var.f563a.getString(i);
        xk1.z(string, "ctx.getString(id)");
        return string;
    }
}
