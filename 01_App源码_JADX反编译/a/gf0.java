package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class gf0 extends sq1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f182a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ gf0(Object obj, int i, Object obj2) {
        this.f182a = i;
        this.c = obj;
        this.b = obj2;
    }

    @Override // a.qq1
    public final void d(rq1 rq1Var) {
        int i = this.f182a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                lv1 lv1Var = gv1.f198a;
                lv1Var.c0((View) obj, 1.0f);
                lv1Var.getClass();
                rq1Var.v(this);
                break;
            case 1:
                ((ArrayList) ((nq) obj).getOrDefault(((tq1) this.c).d, null)).remove(rq1Var);
                rq1Var.v(this);
                break;
            default:
                ((rq1) obj).y();
                rq1Var.v(this);
                break;
        }
    }
}
