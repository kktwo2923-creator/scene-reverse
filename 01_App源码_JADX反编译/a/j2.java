package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class j2 extends km0 {
    public final /* synthetic */ int l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ View n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j2(View view, View view2, Object obj, int i) {
        super(view2);
        this.l = i;
        this.n = view;
        this.m = obj;
    }

    @Override // a.km0
    public final ok1 b() {
        switch (this.l) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                g2 g2Var = ((k2) this.n).f.u;
                if (g2Var == null) {
                    return null;
                }
                return g2Var.a();
            default:
                return (ko) this.m;
        }
    }

    @Override // a.km0
    public final boolean c() {
        int i = this.l;
        View view = this.n;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((k2) view).f.l();
                break;
            default:
                no noVar = (no) view;
                if (!noVar.getInternalPopup().b()) {
                    noVar.h.e(fo.b(noVar), fo.a(noVar));
                    break;
                }
                break;
        }
        return true;
    }

    @Override // a.km0
    public final boolean d() {
        switch (this.l) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                l2 l2Var = ((k2) this.n).f;
                if (l2Var.w == null) {
                    l2Var.f();
                    break;
                }
                break;
            default:
                super.d();
                break;
        }
        return true;
    }
}
