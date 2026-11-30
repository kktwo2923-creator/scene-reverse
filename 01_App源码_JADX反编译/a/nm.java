package a;

import android.os.Bundle;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;

/* loaded from: classes.dex */
public final class nm implements bg1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f415a = 1;
    public final Object b;

    public nm(cg1 cg1Var) {
        xk1.A(cg1Var, "registry");
        this.b = new LinkedHashSet();
        cg1Var.c("androidx.savedstate.Restarter", this);
    }

    public nm(pm pmVar) {
        this.b = pmVar;
    }

    @Override // a.bg1
    public final Bundle a() {
        int i = this.f415a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Bundle bundle = new Bundle();
                ((pm) obj).getDelegate().getClass();
                return bundle;
            default:
                Bundle bundle2 = new Bundle();
                bundle2.putStringArrayList("classes_to_restore", new ArrayList<>((Set) obj));
                return bundle2;
        }
    }
}
