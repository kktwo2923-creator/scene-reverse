package a;

import android.app.Activity;
import androidx.recyclerview.widget.RecyclerView;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.R;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.channels.SocketChannel;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class y20 extends tx0 implements wr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Serializable g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y20(ed1 ed1Var, String str, wr0 wr0Var, String str2, String str3, Object obj) {
        super(1);
        this.d = 0;
        this.e = ed1Var;
        this.f = str;
        this.i = wr0Var;
        this.g = str2;
        this.h = str3;
        this.j = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y20(pb1 pb1Var, RecyclerView recyclerView, zc1 zc1Var, l80 l80Var, String[] strArr, h60 h60Var, int i) {
        super(1);
        this.d = i;
        this.e = pb1Var;
        this.f = recyclerView;
        this.g = zc1Var;
        this.h = l80Var;
        this.i = strArr;
        this.j = h60Var;
    }

    public final void a(pb1 pb1Var) {
        int i = this.d;
        Object obj = this.j;
        Object obj2 = this.i;
        Object obj3 = this.h;
        Serializable serializable = this.g;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (i) {
            case 1:
                xk1.A(pb1Var, "it");
                int c = ((pb1) obj5).c();
                int i2 = c != 1 ? c != 2 ? c != 3 ? c != 4 ? 0 : 36000000 : 18000000 : 10800000 : 3600000;
                wb1 adapter = ((RecyclerView) obj4).getAdapter();
                xk1.y(adapter, "null cannot be cast to non-null type com.omarea.ui.AdapterPowerStat");
                mk mkVar = (mk) adapter;
                l60 l60Var = (l60) obj3;
                String[] strArr = (String[]) obj2;
                Runnable runnable = (Runnable) obj;
                if (!((zc1) serializable).c) {
                    mkVar.p(i2);
                    break;
                } else {
                    ArrayList p = mkVar.p(i2);
                    if (p.size() > 0) {
                        int i3 = w80.f674a;
                        Activity activity = l60Var.p0;
                        String m = l60Var.m(R.string.power_delete_confirm);
                        xk1.z(m, "getString(R.string.power_delete_confirm)");
                        nv1.j(activity, dl1.m(new Object[]{strArr[c], Integer.valueOf(p.size())}, 2, m, "format(format, *args)"), "", new ai1(p, mkVar, i2, runnable, l60Var, 2), runnable);
                        break;
                    }
                }
                break;
            default:
                xk1.A(pb1Var, "it");
                int c2 = ((pb1) obj5).c();
                int i4 = c2 != 1 ? c2 != 2 ? c2 != 3 ? 0 : 80 : 50 : 20;
                wb1 adapter2 = ((RecyclerView) obj4).getAdapter();
                xk1.y(adapter2, "null cannot be cast to non-null type com.omarea.ui.AdapterChargeStat");
                fj fjVar = (fj) adapter2;
                l60 l60Var2 = (l60) obj3;
                String[] strArr2 = (String[]) obj2;
                Runnable runnable2 = (Runnable) obj;
                if (!((zc1) serializable).c) {
                    fjVar.p(i4);
                    break;
                } else {
                    ArrayList p2 = fjVar.p(i4);
                    if (!p2.isEmpty()) {
                        int i5 = w80.f674a;
                        Activity activity2 = l60Var2.p0;
                        String m2 = l60Var2.m(R.string.power_delete_confirm);
                        xk1.z(m2, "getString(R.string.power_delete_confirm)");
                        nv1.j(activity2, dl1.m(new Object[]{strArr2[c2], Integer.valueOf(p2.size())}, 2, m2, "format(format, *args)"), "", new ai1(p2, fjVar, i4, runnable2, l60Var2, 3), runnable2);
                        break;
                    }
                }
                break;
        }
    }

    @Override // a.wr0
    public final Object i(Object obj) {
        ur1 ur1Var = ur1.f627a;
        switch (this.d) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                fu fuVar = (fu) obj;
                xk1.A(fuVar, "c");
                ((ed1) this.e).c = fuVar;
                ConcurrentHashMap concurrentHashMap = f30.q;
                String str = (String) this.f;
                concurrentHashMap.put(str, fuVar);
                wr0 wr0Var = (wr0) this.i;
                if (wr0Var != null) {
                    f30.r.put(str, wr0Var);
                }
                f30 f30Var = f30.f142a;
                byte[] j = f30.j("@Api:" + wk1.f(am1.o2(str, 20, ' '), am1.o2((String) this.g, 30, ' '), (String) this.h));
                Object obj2 = this.j;
                if (!(obj2 instanceof vr1)) {
                    xk1.y(obj2, "null cannot be cast to non-null type java.nio.channels.SocketChannel");
                    ByteBuffer put = ByteBuffer.allocate(j.length + 4).put(xk1.z0(j.length)).put(j);
                    put.flip();
                    q30.K0(q30.b(za0.b), null, new v20((SocketChannel) obj2, put, null), 3);
                    break;
                } else {
                    vr1 vr1Var = (vr1) obj2;
                    try {
                        byte[] bArr = new byte[j.length + 4];
                        System.arraycopy(xk1.z0(j.length), 0, bArr, 0, 4);
                        System.arraycopy(j, 0, bArr, 4, j.length);
                        q30.K0(q30.b(za0.b), null, new w20(vr1Var, bArr, null), 3);
                        break;
                    } catch (Exception e) {
                        e.printStackTrace();
                        break;
                    }
                }
            case 1:
                a((pb1) obj);
                break;
            default:
                a((pb1) obj);
                break;
        }
        return ur1Var;
        return ur1Var;
    }
}
