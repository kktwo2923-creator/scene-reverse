package a;

import android.view.ViewGroup;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.BufferedReader;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class yt1 implements sj1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f750a;
    public final Object b;

    public /* synthetic */ yt1(int i, Object obj) {
        this.f750a = i;
        this.b = obj;
    }

    public yt1(BufferedReader bufferedReader) {
        this.f750a = 2;
        this.b = bufferedReader;
    }

    @Override // a.sj1
    public final Iterator iterator() {
        int i = this.f750a;
        Object obj = this.b;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ViewGroup viewGroup = (ViewGroup) obj;
                xk1.A(viewGroup, "<this>");
                return new au1(0, viewGroup);
            case 1:
                return ((Iterable) obj).iterator();
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                return new zy0(this);
            case 3:
                as0 as0Var = (as0) obj;
                xk1.A(as0Var, "block");
                tj1 tj1Var = new tj1();
                tj1Var.f = xk1.P(tj1Var, tj1Var, as0Var);
                return tj1Var;
            default:
                return (Iterator) obj;
        }
    }
}
