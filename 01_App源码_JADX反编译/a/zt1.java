package a;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes.dex */
public final class zt1 extends re1 implements as0 {
    public ViewGroup e;
    public View f;
    public int g;
    public int h;
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ ViewGroup k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zt1(ViewGroup viewGroup, kz kzVar) {
        super(kzVar);
        this.k = viewGroup;
    }

    @Override // a.nr
    public final kz a(Object obj, kz kzVar) {
        zt1 zt1Var = new zt1(this.k, kzVar);
        zt1Var.j = obj;
        return zt1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0049  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x0096 -> B:6:0x0098). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x00a0 -> B:7:0x00a5). Please report as a decompilation issue!!! */
    @Override // a.nr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(Object obj) {
        tj1 tj1Var;
        ViewGroup viewGroup;
        int childCount;
        int i;
        zt1 zt1Var;
        m00 m00Var;
        zt1 zt1Var2;
        m00 m00Var2;
        tj1 tj1Var2;
        ViewGroup viewGroup2;
        View view;
        int i2;
        int i3;
        m00 m00Var3 = m00.c;
        int i4 = this.i;
        if (i4 == 0) {
            xk1.B1(obj);
            tj1Var = (tj1) this.j;
            viewGroup = this.k;
            childCount = viewGroup.getChildCount();
            i = 0;
            zt1Var = this;
            m00Var = m00Var3;
            if (i >= childCount) {
            }
        } else if (i4 == 1) {
            i3 = this.h;
            i2 = this.g;
            view = this.f;
            viewGroup2 = this.e;
            tj1Var2 = (tj1) this.j;
            xk1.B1(obj);
            zt1Var2 = this;
            m00Var2 = m00Var3;
            if (view instanceof ViewGroup) {
            }
        } else {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i3 = this.h;
            i2 = this.g;
            ViewGroup viewGroup3 = this.e;
            tj1 tj1Var3 = (tj1) this.j;
            xk1.B1(obj);
            zt1Var2 = this;
            m00Var2 = m00Var3;
            m00Var = m00Var2;
            tj1 tj1Var4 = tj1Var3;
            zt1Var = zt1Var2;
            tj1Var = tj1Var4;
            ViewGroup viewGroup4 = viewGroup3;
            int i5 = i3;
            viewGroup = viewGroup4;
            int i6 = i5;
            i = i2 + 1;
            childCount = i6;
            if (i >= childCount) {
                View childAt = viewGroup.getChildAt(i);
                xk1.z(childAt, "getChildAt(index)");
                zt1Var.j = tj1Var;
                zt1Var.e = viewGroup;
                zt1Var.f = childAt;
                zt1Var.g = i;
                zt1Var.h = childCount;
                zt1Var.i = 1;
                tj1Var.b(childAt, zt1Var);
                if (m00Var3 == m00Var) {
                    return m00Var;
                }
                m00 m00Var4 = m00Var;
                tj1Var2 = tj1Var;
                zt1Var2 = zt1Var;
                viewGroup2 = viewGroup;
                i3 = childCount;
                i2 = i;
                view = childAt;
                m00Var2 = m00Var4;
                if (view instanceof ViewGroup) {
                    i5 = i3;
                    viewGroup = viewGroup2;
                    zt1Var = zt1Var2;
                    tj1Var = tj1Var2;
                    m00Var = m00Var2;
                    int i62 = i5;
                    i = i2 + 1;
                    childCount = i62;
                    if (i >= childCount) {
                    }
                } else {
                    ViewGroup viewGroup5 = (ViewGroup) view;
                    xk1.A(viewGroup5, "<this>");
                    yt1 yt1Var = new yt1(3, new zt1(viewGroup5, null));
                    zt1Var2.j = tj1Var2;
                    zt1Var2.e = viewGroup2;
                    zt1Var2.f = null;
                    zt1Var2.g = i2;
                    zt1Var2.h = i3;
                    zt1Var2.i = 2;
                    if (tj1Var2.c(yt1Var, zt1Var2) == m00Var2) {
                        return m00Var2;
                    }
                    viewGroup3 = viewGroup2;
                    tj1Var3 = tj1Var2;
                    m00Var = m00Var2;
                    tj1 tj1Var42 = tj1Var3;
                    zt1Var = zt1Var2;
                    tj1Var = tj1Var42;
                    ViewGroup viewGroup42 = viewGroup3;
                    int i52 = i3;
                    viewGroup = viewGroup42;
                    int i622 = i52;
                    i = i2 + 1;
                    childCount = i622;
                    if (i >= childCount) {
                        return ur1.f627a;
                    }
                }
            }
        }
    }

    @Override // a.as0
    public final Object g(Object obj, Object obj2) {
        return ((zt1) a((tj1) obj, (kz) obj2)).e(ur1.f627a);
    }
}
