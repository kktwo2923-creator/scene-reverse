package a;

import com.omarea.krscript.model.ShellHandlerBase;

/* loaded from: classes.dex */
public final class ii0 extends tx0 implements lr0 {
    public final /* synthetic */ int d;
    public final /* synthetic */ li0 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ii0(li0 li0Var, int i) {
        super(0);
        this.d = i;
        this.e = li0Var;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // a.lr0
    public final Object b() {
        String str;
        int i = this.d;
        li0 li0Var = this.e;
        boolean z = true;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                li0Var.r.getClass();
                if (rt.h(0) < 2700000) {
                    lx0 lx0Var = lx0.f363a;
                    String[] split = lx0.d("/proc/cpuinfo").split("\n");
                    int length = split.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length) {
                            String str2 = split[i2];
                            if (str2.startsWith("CPU part")) {
                                String trim = str2.split(":")[1].trim();
                                trim.getClass();
                                char c = 65535;
                                switch (trim.hashCode()) {
                                    case 47959285:
                                        if (trim.equals("0x805")) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 48001569:
                                        if (trim.equals("0xd05")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                    case 48001694:
                                        if (trim.equals("0xd46")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                    case 48001812:
                                        if (trim.equals("0xd80")) {
                                            c = 3;
                                            break;
                                        }
                                        break;
                                    case 48001813:
                                        if (trim.equals("0xd81")) {
                                            c = 4;
                                            break;
                                        }
                                        break;
                                    case 48001819:
                                        if (trim.equals("0xd87")) {
                                            c = 5;
                                            break;
                                        }
                                        break;
                                }
                                str = "a55";
                                if (c != 0 && c != 1) {
                                    if (c == 2) {
                                        str = "a510";
                                    } else if (c == 3) {
                                        str = "a520";
                                    } else if (c == 4) {
                                        str = "a720";
                                    } else if (c == 5) {
                                        str = "a725";
                                    }
                                }
                            }
                            i2++;
                        } else {
                            str = "a53";
                        }
                    }
                    if (!str.startsWith("a7") && !str.startsWith("x")) {
                        z = false;
                    }
                }
                return Boolean.valueOf(z);
            default:
                return Integer.valueOf(!((Boolean) li0Var.u.a()).booleanValue() ? 1 : 0);
        }
    }
}
