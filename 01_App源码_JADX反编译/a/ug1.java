package a;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;

/* loaded from: classes.dex */
public final class ug1 extends ContextWrapper {

    /* renamed from: a, reason: collision with root package name */
    public final ym1 f617a;

    public ug1(Context context) {
        super(context);
        this.f617a = new ym1(new wf1(1, this));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Object a2 = this.f617a.a();
        xk1.z(a2, "<get-r>(...)");
        return (Resources) a2;
    }
}
