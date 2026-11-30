package a;

import android.view.View;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class eu1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f138a;
    public Object b;
    public Object c;

    public eu1(int i) {
        this.f138a = i;
        if (i != 1) {
            this.b = new sk1();
            this.c = new r01();
        }
    }

    public eu1(dc1 dc1Var) {
        this.f138a = 2;
        this.b = dc1Var;
        rs1 rs1Var = new rs1();
        rs1Var.f520a = 0;
        this.c = rs1Var;
    }

    public final void a(vc1 vc1Var) {
        du1 du1Var = (du1) ((sk1) this.b).getOrDefault(vc1Var, null);
        if (du1Var == null) {
            du1Var = du1.a();
            ((sk1) this.b).put(vc1Var, du1Var);
        }
        du1Var.f118a |= 1;
    }

    public final void b(vc1 vc1Var, ac1 ac1Var) {
        du1 du1Var = (du1) ((sk1) this.b).getOrDefault(vc1Var, null);
        if (du1Var == null) {
            du1Var = du1.a();
            ((sk1) this.b).put(vc1Var, du1Var);
        }
        du1Var.c = ac1Var;
        du1Var.f118a |= 8;
    }

    public final void c(vc1 vc1Var, ac1 ac1Var) {
        du1 du1Var = (du1) ((sk1) this.b).getOrDefault(vc1Var, null);
        if (du1Var == null) {
            du1Var = du1.a();
            ((sk1) this.b).put(vc1Var, du1Var);
        }
        du1Var.b = ac1Var;
        du1Var.f118a |= 4;
    }

    public final void d() {
        switch (this.f138a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                ((sk1) this.b).clear();
                ((r01) this.c).a();
                break;
            default:
                int[] iArr = (int[]) this.b;
                if (iArr != null) {
                    Arrays.fill(iArr, -1);
                }
                this.c = null;
                break;
        }
    }

    public final void e(int i) {
        Object obj = this.b;
        if (((int[]) obj) == null) {
            int[] iArr = new int[Math.max(i, 10) + 1];
            this.b = iArr;
            Arrays.fill(iArr, -1);
        } else if (i >= ((int[]) obj).length) {
            int[] iArr2 = (int[]) obj;
            int length = ((int[]) obj).length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.b = iArr3;
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
            Object obj2 = this.b;
            Arrays.fill((int[]) obj2, iArr2.length, ((int[]) obj2).length, -1);
        }
    }

    public final View f(int i, int i2, int i3, int i4) {
        int paddingLeft;
        int i5;
        int paddingRight;
        View F;
        dc1 dc1Var = (dc1) ((ss1) this.b);
        int i6 = dc1Var.f103a;
        androidx.recyclerview.widget.a aVar = dc1Var.b;
        switch (i6) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                paddingLeft = aVar.getPaddingLeft();
                break;
            default:
                paddingLeft = aVar.getPaddingTop();
                break;
        }
        dc1 dc1Var2 = (dc1) ((ss1) this.b);
        int i7 = dc1Var2.f103a;
        androidx.recyclerview.widget.a aVar2 = dc1Var2.b;
        switch (i7) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i5 = aVar2.p;
                paddingRight = aVar2.getPaddingRight();
                break;
            default:
                i5 = aVar2.q;
                paddingRight = aVar2.getPaddingBottom();
                break;
        }
        int i8 = i5 - paddingRight;
        int i9 = i2 > i ? 1 : -1;
        View view = null;
        while (i != i2) {
            dc1 dc1Var3 = (dc1) ((ss1) this.b);
            int i10 = dc1Var3.f103a;
            androidx.recyclerview.widget.a aVar3 = dc1Var3.b;
            switch (i10) {
                case ShellHandlerBase.EVENT_START /* 0 */:
                    F = aVar3.F(i);
                    break;
                default:
                    F = aVar3.F(i);
                    break;
            }
            int b = ((dc1) ((ss1) this.b)).b(F);
            int a2 = ((dc1) ((ss1) this.b)).a(F);
            Object obj = this.c;
            rs1 rs1Var = (rs1) obj;
            rs1Var.b = paddingLeft;
            rs1Var.c = i8;
            rs1Var.d = b;
            rs1Var.e = a2;
            if (i3 != 0) {
                ((rs1) obj).f520a = i3;
                if (((rs1) obj).a()) {
                    return F;
                }
            }
            if (i4 != 0) {
                Object obj2 = this.c;
                ((rs1) obj2).f520a = i4;
                if (((rs1) obj2).a()) {
                    view = F;
                }
            }
            i += i9;
        }
        return view;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int g(int i) {
        int i2;
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return -1;
        }
        Object obj = this.c;
        if (((List) obj) != null) {
            List list = (List) obj;
            ol1 ol1Var = null;
            if (list != null) {
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    ol1 ol1Var2 = (ol1) ((List) this.c).get(size);
                    if (ol1Var2.c == i) {
                        ol1Var = ol1Var2;
                        break;
                    }
                    size--;
                }
            }
            if (ol1Var != null) {
                ((List) this.c).remove(ol1Var);
            }
            int size2 = ((List) this.c).size();
            int i3 = 0;
            while (true) {
                if (i3 >= size2) {
                    i3 = -1;
                    break;
                }
                if (((ol1) ((List) this.c).get(i3)).c >= i) {
                    break;
                }
                i3++;
            }
            if (i3 != -1) {
                ol1 ol1Var3 = (ol1) ((List) this.c).get(i3);
                ((List) this.c).remove(i3);
                i2 = ol1Var3.c;
                if (i2 != -1) {
                    int[] iArr2 = (int[]) this.b;
                    Arrays.fill(iArr2, i, iArr2.length, -1);
                    return ((int[]) this.b).length;
                }
                int min = Math.min(i2 + 1, ((int[]) this.b).length);
                Arrays.fill((int[]) this.b, i, min, -1);
                return min;
            }
        }
        i2 = -1;
        if (i2 != -1) {
        }
    }

    public final boolean h(View view) {
        int paddingLeft;
        int i;
        int paddingRight;
        rs1 rs1Var = (rs1) this.c;
        dc1 dc1Var = (dc1) ((ss1) this.b);
        int i2 = dc1Var.f103a;
        androidx.recyclerview.widget.a aVar = dc1Var.b;
        switch (i2) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                paddingLeft = aVar.getPaddingLeft();
                break;
            default:
                paddingLeft = aVar.getPaddingTop();
                break;
        }
        dc1 dc1Var2 = (dc1) ((ss1) this.b);
        int i3 = dc1Var2.f103a;
        androidx.recyclerview.widget.a aVar2 = dc1Var2.b;
        switch (i3) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                i = aVar2.p;
                paddingRight = aVar2.getPaddingRight();
                break;
            default:
                i = aVar2.q;
                paddingRight = aVar2.getPaddingBottom();
                break;
        }
        int i4 = i - paddingRight;
        int b = ((dc1) ((ss1) this.b)).b(view);
        int a2 = ((dc1) ((ss1) this.b)).a(view);
        rs1Var.b = paddingLeft;
        rs1Var.c = i4;
        rs1Var.d = b;
        rs1Var.e = a2;
        Object obj = this.c;
        ((rs1) obj).f520a = 24579;
        return ((rs1) obj).a();
    }

    public final void i(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
        Arrays.fill((int[]) this.b, i, i3, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            ol1 ol1Var = (ol1) ((List) this.c).get(size);
            int i4 = ol1Var.c;
            if (i4 >= i) {
                ol1Var.c = i4 + i2;
            }
        }
    }

    public final void j(int i, int i2) {
        int[] iArr = (int[]) this.b;
        if (iArr == null || i >= iArr.length) {
            return;
        }
        int i3 = i + i2;
        e(i3);
        int[] iArr2 = (int[]) this.b;
        System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
        int[] iArr3 = (int[]) this.b;
        Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
        List list = (List) this.c;
        if (list == null) {
            return;
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            ol1 ol1Var = (ol1) ((List) this.c).get(size);
            int i4 = ol1Var.c;
            if (i4 >= i) {
                if (i4 < i3) {
                    ((List) this.c).remove(size);
                } else {
                    ol1Var.c = i4 - i2;
                }
            }
        }
    }

    public final ac1 k(vc1 vc1Var, int i) {
        du1 du1Var;
        ac1 ac1Var;
        int e = ((sk1) this.b).e(vc1Var);
        if (e >= 0 && (du1Var = (du1) ((sk1) this.b).j(e)) != null) {
            int i2 = du1Var.f118a;
            if ((i2 & i) != 0) {
                int i3 = i2 & (~i);
                du1Var.f118a = i3;
                if (i == 4) {
                    ac1Var = du1Var.b;
                } else {
                    if (i != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    ac1Var = du1Var.c;
                }
                if ((i3 & 12) == 0) {
                    ((sk1) this.b).i(e);
                    du1Var.f118a = 0;
                    du1Var.b = null;
                    du1Var.c = null;
                    du1.d.b(du1Var);
                }
                return ac1Var;
            }
        }
        return null;
    }

    public final void l(vc1 vc1Var) {
        du1 du1Var = (du1) ((sk1) this.b).getOrDefault(vc1Var, null);
        if (du1Var == null) {
            return;
        }
        du1Var.f118a &= -2;
    }

    public final void m(vc1 vc1Var) {
        int f = ((r01) this.c).f() - 1;
        while (true) {
            if (f < 0) {
                break;
            }
            if (vc1Var == ((r01) this.c).g(f)) {
                r01 r01Var = (r01) this.c;
                Object[] objArr = r01Var.e;
                Object obj = objArr[f];
                Object obj2 = r01.g;
                if (obj != obj2) {
                    objArr[f] = obj2;
                    r01Var.c = true;
                }
            } else {
                f--;
            }
        }
        du1 du1Var = (du1) ((sk1) this.b).remove(vc1Var);
        if (du1Var != null) {
            du1Var.f118a = 0;
            du1Var.b = null;
            du1Var.c = null;
            du1.d.b(du1Var);
        }
    }
}
