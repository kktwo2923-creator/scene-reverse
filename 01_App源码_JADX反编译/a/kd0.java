package a;

import android.text.Editable;
import android.text.Selection;
import android.text.TextPaint;
import android.view.KeyEvent;
import com.omarea.model.CpuClusterStatus;
import com.omarea.model.CpuStatus;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public final class kd0 {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f310a;
    public final Object b;
    public final Object c;
    public final Object d;
    public final Serializable e;

    public kd0(hm1 hm1Var, fc0 fc0Var, y30 y30Var) {
        this.b = fc0Var;
        this.c = hm1Var;
        this.d = y30Var;
        this.f310a = false;
        this.e = null;
    }

    public kd0(boolean z) {
        this.f310a = z;
        new rt();
        this.b = rt.d();
        this.c = new rt();
        this.d = new ym1(new pt(this, 1));
        this.e = new ym1(new pt(this, 0));
    }

    public static hw0 a(Object... objArr) {
        hw0 hw0Var = new hw0();
        for (Object obj : objArr) {
            hw0Var.e(obj.toString());
        }
        return hw0Var;
    }

    public static boolean c(Editable editable, KeyEvent keyEvent, boolean z) {
        qr1[] qr1VarArr;
        if (!KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState())) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        if (selectionStart != -1 && selectionEnd != -1 && selectionStart == selectionEnd && (qr1VarArr = (qr1[]) editable.getSpans(selectionStart, selectionEnd, qr1.class)) != null && qr1VarArr.length > 0) {
            for (qr1 qr1Var : qr1VarArr) {
                int spanStart = editable.getSpanStart(qr1Var);
                int spanEnd = editable.getSpanEnd(qr1Var);
                if ((z && spanStart == selectionStart) || ((!z && spanEnd == selectionStart) || (selectionStart > spanStart && selectionStart < spanEnd))) {
                    editable.delete(spanStart, spanEnd);
                    return true;
                }
            }
        }
        return false;
    }

    public static hw0 d() {
        hw0 hw0Var = new hw0();
        jw0 jw0Var = new jw0();
        jw0Var.o("All", "friendly");
        hw0 hw0Var2 = new hw0();
        hw0Var2.e("*");
        jw0Var.o(hw0Var2, "packages");
        hw0Var.e(jw0Var);
        return hw0Var;
    }

    public static hw0 f(String str) {
        hw0 hw0Var = new hw0();
        hw0 hw0Var2 = new hw0();
        hw0Var2.e("@shell");
        hw0Var2.e("sh /data/powercfg.sh '" + str + "' > /dev/null 2>&1");
        hw0Var.e(hw0Var2);
        return hw0Var;
    }

    public final hw0 b(CpuStatus cpuStatus) {
        hw0 hw0Var = new hw0();
        if (cpuStatus != null) {
            if (((Boolean) ((ym1) ((xx0) this.d)).a()).booleanValue()) {
                hw0Var.e(a("@mtk_reset"));
            }
            if (((Boolean) ((ym1) ((xx0) this.e)).a()).booleanValue()) {
                hw0Var.e(a("@msm_reset"));
            }
            String str = cpuStatus.cpusetBg;
            xk1.z(str, "cpuStatus.cpusetBg");
            String str2 = cpuStatus.cpusetSysBg;
            xk1.z(str2, "cpuStatus.cpusetSysBg");
            String str3 = cpuStatus.cpusetFg;
            xk1.z(str3, "cpuStatus.cpusetFg");
            String str4 = cpuStatus.cpusetTop;
            xk1.z(str4, "cpuStatus.cpusetTop");
            hw0Var.e(a("@cpuset", str, str2, str3, str4));
            String str5 = cpuStatus.gpuMinFreq;
            xk1.z(str5, "cpuStatus.gpuMinFreq");
            String str6 = cpuStatus.gpuMaxFreq;
            xk1.z(str6, "cpuStatus.gpuMaxFreq");
            hw0Var.e(a("@gpu_freq", str5, str6));
            hw0 hw0Var2 = new hw0();
            hw0Var2.e("@cpu_online");
            Iterator<Boolean> it = cpuStatus.coreOnline.iterator();
            while (it.hasNext()) {
                Boolean next = it.next();
                xk1.z(next, "online");
                if (next.booleanValue()) {
                    hw0Var2.e("1");
                } else {
                    hw0Var2.e("0");
                }
            }
            hw0Var.e(hw0Var2);
            ArrayList<CpuClusterStatus> arrayList = cpuStatus.clusters;
            xk1.z(arrayList, "cpuStatus.clusters");
            int i = 0;
            for (Object obj : arrayList) {
                int i2 = i + 1;
                if (i < 0) {
                    xk1.A1();
                    throw null;
                }
                CpuClusterStatus cpuClusterStatus = (CpuClusterStatus) obj;
                Object obj2 = ((ArrayList) this.b).get(i);
                xk1.z(obj2, "clusters[index]");
                String str7 = "cpu" + sq.d2((Object[]) obj2);
                String str8 = cpuClusterStatus.governor;
                xk1.z(str8, "governor");
                hw0Var.e(a("/sys/devices/system/cpu/" + str7 + "/cpufreq/scaling_governor", str8));
                String str9 = cpuClusterStatus.min_freq;
                xk1.z(str9, "cluster.min_freq");
                String str10 = cpuClusterStatus.max_freq;
                xk1.z(str10, "cluster.max_freq");
                hw0Var.e(a("@cpu_freq", str7, str9, str10));
                HashMap<String, String> hashMap = cpuClusterStatus.governor_params;
                xk1.z(hashMap, "cluster.governor_params");
                for (Map.Entry<String, String> entry : hashMap.entrySet()) {
                    String key = entry.getKey();
                    xk1.z(key, "param.key");
                    String value = entry.getValue();
                    xk1.z(value, "param.value");
                    hw0Var.e(a(key, value));
                }
                i = i2;
            }
        }
        return hw0Var;
    }

    public final boolean e(CharSequence charSequence, int i, int i2, id0 id0Var) {
        if (id0Var.c == 0) {
            uc0 uc0Var = (uc0) this.d;
            s31 c = id0Var.c();
            int a2 = c.a(8);
            if (a2 != 0) {
                c.b.getShort(a2 + c.f416a);
            }
            y30 y30Var = (y30) uc0Var;
            y30Var.getClass();
            ThreadLocal threadLocal = y30.b;
            if (threadLocal.get() == null) {
                threadLocal.set(new StringBuilder());
            }
            StringBuilder sb = (StringBuilder) threadLocal.get();
            sb.setLength(0);
            while (i < i2) {
                sb.append(charSequence.charAt(i));
                i++;
            }
            TextPaint textPaint = y30Var.f735a;
            String sb2 = sb.toString();
            int i3 = x61.f702a;
            id0Var.c = w61.a(textPaint, sb2) ? 2 : 1;
        }
        return id0Var.c == 2;
    }
}
