package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.ui.procs.ProcessGroupView;
import com.omarea.vtools.activities.ActivityProcess;

/* loaded from: classes.dex */
public final class af extends tx0 implements as0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ ActivityProcess e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ af(ActivityProcess activityProcess, int i) {
        super(2);
        this.d = i;
        this.e = activityProcess;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void a(int i, mj1 mj1Var) {
        int i2 = this.d;
        ActivityProcess activityProcess = this.e;
        int i3 = 1;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(mj1Var, "item");
                String str = mj1Var.c;
                if (str != null) {
                    switch (str.hashCode()) {
                        case 98728:
                            if (str.equals("cpu")) {
                                i3 = 4;
                                break;
                            }
                            break;
                        case 110987:
                            if (str.equals("pid")) {
                                i3 = 16;
                                break;
                            }
                            break;
                        case 112800:
                            if (str.equals("res")) {
                                i3 = 8;
                                break;
                            }
                            break;
                        case 115792:
                            if (str.equals("uid")) {
                                i3 = 20;
                                break;
                            }
                            break;
                    }
                }
                activityProcess.p = i3;
                if (!activityProcess.n) {
                    activityProcess.x().l0(0);
                    qk qkVar = activityProcess.m;
                    if (qkVar != null) {
                        qkVar.i = i3;
                        qkVar.s();
                        break;
                    }
                } else {
                    ProcessGroupView v = activityProcess.v();
                    if (v.k != i3) {
                        v.k = i3;
                        v.g();
                    }
                    activityProcess.v().d.i0(0);
                    break;
                }
                break;
            default:
                xk1.A(mj1Var, "item");
                String str2 = mj1Var.c;
                if (xk1.g(str2, "android")) {
                    i3 = 32;
                } else if (xk1.g(str2, "other")) {
                    i3 = 4;
                }
                activityProcess.q = i3;
                if (!activityProcess.n) {
                    activityProcess.x().l0(0);
                    qk qkVar2 = activityProcess.m;
                    if (qkVar2 != null) {
                        qkVar2.j = i3;
                        qkVar2.s();
                        break;
                    }
                } else {
                    ProcessGroupView v2 = activityProcess.v();
                    if (v2.l != i3) {
                        v2.l = i3;
                        v2.g();
                    }
                    activityProcess.v().d.i0(0);
                    break;
                }
                break;
        }
    }

    @Override // a.as0
    public final /* bridge */ /* synthetic */ Object g(Object obj, Object obj2) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
            default:
                a(((Number) obj2).intValue(), (mj1) obj);
                break;
        }
        return ur1Var;
    }
}
