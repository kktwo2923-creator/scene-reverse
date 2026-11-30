package a;

import android.content.Context;
import com.omarea.ui.procs.ProcessGroupView;

/* loaded from: classes.dex */
public final class r91 extends om1 implements as0 {
    public int g;
    public final /* synthetic */ ProcessGroupView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r91(ProcessGroupView processGroupView, kz kzVar) {
        super(2, kzVar);
        this.h = processGroupView;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        return new r91(this.h, kzVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003d, code lost:
    
        if (r6 == r0) goto L14;
     */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        Object obj2;
        m00 m00Var = m00.c;
        int i = this.g;
        ur1 ur1Var = ur1.f627a;
        if (i == 0) {
            xk1.B1(obj);
            this.g = 1;
            int i2 = ProcessGroupView.t;
            ProcessGroupView processGroupView = this.h;
            Context context = processGroupView.getContext();
            xk1.z(context, "context");
            if (q30.E1(context)) {
                j40 j40Var = za0.f763a;
                obj2 = q30.L1(a11.f10a, new w91(processGroupView, null), this);
            }
            obj2 = ur1Var;
            if (obj2 == m00Var) {
                return m00Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            xk1.B1(obj);
        }
        return ur1Var;
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((r91) a((l00) obj, (kz) obj2)).e(ur1.f627a);
    }
}
