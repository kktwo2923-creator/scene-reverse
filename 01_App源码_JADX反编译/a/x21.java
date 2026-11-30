package a;

import android.view.ActionProvider;
import android.view.MenuItem;
import android.view.View;

/* loaded from: classes.dex */
public abstract class x21 {

    /* renamed from: a, reason: collision with root package name */
    public final ActionProvider f698a;
    public final /* synthetic */ c31 b;

    public x21(c31 c31Var, ActionProvider actionProvider) {
        this.b = c31Var;
        this.f698a = actionProvider;
    }

    public abstract /* bridge */ /* synthetic */ boolean a();

    public abstract View b(MenuItem menuItem);

    public abstract /* bridge */ /* synthetic */ boolean c();

    public abstract void d(ux0 ux0Var);
}
