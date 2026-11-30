package a;

import android.view.View;
import android.widget.TextView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.TabBarView;
import com.omarea.vtools.activities.ActivityFiles;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class m8 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityFiles e;
    public final /* synthetic */ al f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m8(ActivityFiles activityFiles, al alVar, int i) {
        super(1);
        this.d = i;
        this.e = activityFiles;
        this.f = alVar;
    }

    public final void a(ff1 ff1Var) {
        int i = this.d;
        al alVar = this.f;
        ActivityFiles activityFiles = this.e;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(ff1Var, "changedDir");
                ex0[] ex0VarArr = ActivityFiles.C;
                i8 i8Var = (i8) ww.z2(activityFiles.w, activityFiles.x);
                if ((i8Var != null ? i8Var.f238a : null) == alVar) {
                    activityFiles.w().setPath(ff1Var.c);
                }
                Iterator it = activityFiles.w.iterator();
                int i2 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i2 = -1;
                    } else if (((i8) it.next()).f238a != alVar) {
                        i2++;
                    }
                }
                if (i2 >= 0) {
                    TabBarView B = activityFiles.B();
                    String I = activityFiles.I(ff1Var.c);
                    if (i2 >= 0 && i2 < B.getTabCount()) {
                        View childAt = B.n.getChildAt(i2);
                        xk1.z(childAt, "tabsContainer.getChildAt(index)");
                        TextView e = TabBarView.e(childAt);
                        if (e != null) {
                            e.setText(I);
                            break;
                        }
                    }
                }
                break;
            default:
                xk1.A(ff1Var, "target");
                if (activityFiles.w.size() < activityFiles.B().getMaxTabs()) {
                    activityFiles.C(ff1Var.c);
                    break;
                } else {
                    alVar.v(ff1Var);
                    break;
                }
        }
    }

    @Override // a.wr0
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a((ff1) obj);
                break;
            default:
                a((ff1) obj);
                break;
        }
        return ur1Var;
    }
}
