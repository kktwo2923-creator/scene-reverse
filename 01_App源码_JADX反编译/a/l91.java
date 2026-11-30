package a;

import android.content.pm.ActivityInfo;
import android.content.pm.ComponentInfo;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.ProcessInfo;
import java.util.Comparator;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class l91 implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f341a;
    public final /* synthetic */ Object b;

    public /* synthetic */ l91(int i, Object obj) {
        this.f341a = i;
        this.b = obj;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        int i;
        int i2;
        int cpu;
        int cpu2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7 = this.f341a;
        Object obj3 = this.b;
        switch (i7) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return ((el1) obj).b - ((el1) obj2).b;
            case 1:
                MaterialButton materialButton = (MaterialButton) obj;
                MaterialButton materialButton2 = (MaterialButton) obj2;
                int compareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
                if (compareTo != 0) {
                    return compareTo;
                }
                int compareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
                if (compareTo2 != 0) {
                    return compareTo2;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup = (MaterialButtonToggleGroup) obj3;
                return Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton)).compareTo(Integer.valueOf(materialButtonToggleGroup.indexOfChild(materialButton2)));
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                ActivityInfo activityInfo = (ActivityInfo) obj;
                sh shVar = (sh) obj3;
                ActivityInfo activityInfo2 = (ActivityInfo) obj2;
                return xk1.I(Integer.valueOf(xk1.g(shVar.f, activityInfo.name) ? -1 : (activityInfo.exported && activityInfo.enabled) ? 0 : 1), Integer.valueOf(xk1.g(shVar.f, activityInfo2.name) ? -1 : (activityInfo2.exported && activityInfo2.enabled) ? 0 : 1));
            case 3:
                ComponentInfo componentInfo = (ComponentInfo) obj;
                nj njVar = (nj) obj3;
                ComponentInfo componentInfo2 = (ComponentInfo) obj2;
                return xk1.I(Integer.valueOf(xk1.g(njVar.g, componentInfo.name) ? -1 : (componentInfo.exported && componentInfo.enabled) ? 0 : 1), Integer.valueOf(xk1.g(njVar.g, componentInfo2.name) ? -1 : (componentInfo2.exported && componentInfo2.enabled) ? 0 : 1));
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                HashMap hashMap = (HashMap) obj3;
                Long l = (Long) hashMap.get((String) obj2);
                if (l == null) {
                    l = r1;
                }
                Long l2 = (Long) hashMap.get((String) obj);
                return xk1.I(l, l2 != null ? l2 : 0L);
            case 5:
                ProcessInfo processInfo = (ProcessInfo) obj;
                qk qkVar = (qk) obj3;
                int i8 = qkVar.i;
                if (i8 != 1) {
                    if (i8 == 4) {
                        cpu2 = (int) (processInfo.getCpu() * 10);
                    } else if (i8 == 8) {
                        cpu2 = (int) (processInfo.res * 100);
                    } else if (i8 == 16) {
                        cpu2 = processInfo.pid;
                    } else if (i8 != 20) {
                        i = processInfo.pid;
                    } else {
                        HashMap hashMap2 = ia1.f;
                        i = mz.W(processInfo.user);
                    }
                    i = -cpu2;
                } else {
                    i = processInfo.pid;
                }
                Integer valueOf = Integer.valueOf(i);
                ProcessInfo processInfo2 = (ProcessInfo) obj2;
                int i9 = qkVar.i;
                if (i9 != 1) {
                    if (i9 == 4) {
                        cpu = (int) (processInfo2.getCpu() * 10);
                    } else if (i9 == 8) {
                        cpu = (int) (processInfo2.res * 100);
                    } else if (i9 == 16) {
                        cpu = processInfo2.pid;
                    } else if (i9 != 20) {
                        i2 = processInfo2.pid;
                    } else {
                        HashMap hashMap3 = ia1.f;
                        i2 = mz.W(processInfo2.user);
                    }
                    i2 = -cpu;
                } else {
                    i2 = processInfo2.pid;
                }
                return xk1.I(valueOf, Integer.valueOf(i2));
            default:
                ProcessInfo processInfo3 = (ProcessInfo) obj;
                uk ukVar = (uk) obj3;
                int i10 = ukVar.f;
                if (i10 != 1) {
                    if (i10 == 4) {
                        i6 = (int) (processInfo3.cpu * 10);
                    } else if (i10 == 8) {
                        i6 = (int) (processInfo3.rss * 100);
                    } else if (i10 != 16) {
                        i3 = processInfo3.pid;
                    } else {
                        i6 = processInfo3.pid;
                    }
                    i3 = -i6;
                } else {
                    i3 = processInfo3.pid;
                }
                Integer valueOf2 = Integer.valueOf(i3);
                ProcessInfo processInfo4 = (ProcessInfo) obj2;
                int i11 = ukVar.f;
                if (i11 != 1) {
                    if (i11 == 4) {
                        i5 = (int) (processInfo4.cpu * 10);
                    } else if (i11 == 8) {
                        i5 = (int) (processInfo4.rss * 100);
                    } else if (i11 != 16) {
                        i4 = processInfo4.pid;
                    } else {
                        i5 = processInfo4.pid;
                    }
                    i4 = -i5;
                } else {
                    i4 = processInfo4.pid;
                }
                return xk1.I(valueOf2, Integer.valueOf(i4));
        }
    }
}
