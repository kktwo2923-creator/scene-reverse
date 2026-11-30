package a;

import android.app.Activity;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.omarea.krscript.model.ShellHandlerBase;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class ox implements Runnable {
    public final /* synthetic */ int c;
    public final int d;
    public final Object e;
    public final Object f;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ox(int i, ArrayList arrayList) {
        this(arrayList, i, null);
        this.c = 4;
    }

    public /* synthetic */ ox(px pxVar, int i, Object obj, int i2) {
        this.c = i2;
        this.e = pxVar;
        this.d = i;
        this.f = obj;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ox(vc0 vc0Var, int i) {
        this(Arrays.asList(r0), i, null);
        this.c = 4;
        vc0[] vc0VarArr = new vc0[1];
        if (vc0Var == null) {
            throw new NullPointerException("initCallback cannot be null");
        }
        vc0VarArr[0] = vc0Var;
    }

    public /* synthetic */ ox(Object obj, Object obj2, int i, int i2) {
        this.c = i2;
        this.e = obj;
        this.f = obj2;
        this.d = i;
    }

    public ox(List list, int i, Throwable th) {
        this.c = 4;
        if (list == null) {
            throw new NullPointerException("initCallbacks cannot be null");
        }
        this.f = new ArrayList(list);
        this.d = i;
        this.e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        nf nfVar;
        int i = this.c;
        int i2 = 0;
        Object obj = this.e;
        int i3 = this.d;
        Object obj2 = this.f;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                px pxVar = (px) obj;
                Object obj3 = ((of) obj2).c;
                String str = (String) pxVar.b.get(Integer.valueOf(i3));
                if (str != null) {
                    uf ufVar = (uf) pxVar.f.get(str);
                    if (ufVar != null && (nfVar = ufVar.f615a) != null) {
                        if (pxVar.e.remove(str)) {
                            ((go0) nfVar).b(obj3);
                            break;
                        }
                    } else {
                        pxVar.h.remove(str);
                        pxVar.g.put(str, obj3);
                        break;
                    }
                }
                break;
            case 1:
                ((px) obj).a(i3, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj2));
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                String[] strArr = (String[]) obj2;
                int[] iArr = new int[strArr.length];
                Activity activity = (Activity) obj;
                PackageManager packageManager = activity.getPackageManager();
                String packageName = activity.getPackageName();
                int length = strArr.length;
                while (i2 < length) {
                    iArr[i2] = packageManager.checkPermission(strArr[i2], packageName);
                    i2++;
                }
                ((j6) activity).onRequestPermissionsResult(i3, strArr, iArr);
                break;
            case 3:
                xk1 xk1Var = (xk1) ((ux0) obj2).d;
                if (xk1Var != null) {
                    xk1Var.O0(i3);
                    break;
                }
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                List list = (List) obj2;
                int size = list.size();
                if (i3 == 1) {
                    while (i2 < size) {
                        ((vc0) list.get(i2)).a();
                        i2++;
                    }
                    break;
                } else {
                    while (i2 < size) {
                        ((vc0) list.get(i2)).getClass();
                        i2++;
                    }
                    break;
                }
            case 5:
                aw0 aw0Var = (aw0) obj;
                RecyclerView recyclerView = aw0Var.q;
                if (recyclerView != null && recyclerView.isAttachedToWindow()) {
                    xv0 xv0Var = (xv0) obj2;
                    if (!xv0Var.k) {
                        vc1 vc1Var = xv0Var.e;
                        if (vc1Var.c() != -1) {
                            bc1 itemAnimator = aw0Var.q.getItemAnimator();
                            if (itemAnimator == null || !itemAnimator.f()) {
                                ArrayList arrayList = aw0Var.p;
                                int size2 = arrayList.size();
                                while (i2 < size2) {
                                    if (((xv0) arrayList.get(i2)).l) {
                                        i2++;
                                    }
                                }
                                uk1 uk1Var = (uk1) aw0Var.m;
                                uk1Var.getClass();
                                xk1.A(vc1Var, "viewHolder");
                                uk1Var.d.a(vc1Var.d());
                                break;
                            }
                            aw0Var.q.post(this);
                            break;
                        }
                    }
                }
                break;
            default:
                ((BottomSheetBehavior) obj).D((View) obj2, i3, false);
                break;
        }
    }
}
