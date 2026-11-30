package a;

import android.os.Process;
import android.view.WindowManager;
import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.vtools.activities.ActivityActionPage;
import com.omarea.vtools.activities.ActivityCommandList;
import com.omarea.vtools.activities.ActivityCustomCommand;
import com.omarea.vtools.activities.ActivityOtherSettings;
import com.omarea.vtools.activities.ActivityPerfBench;
import com.omarea.vtools.activities.ActivitySwap;

/* loaded from: classes.dex */
public final /* synthetic */ class nt implements Runnable {
    public final /* synthetic */ int c;

    public /* synthetic */ nt(int i) {
        this.c = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                Process.killProcess(Process.myPid());
                break;
            case 1:
                zl zlVar = zl.c;
                zl.f(true);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                boolean z = zl.d;
                zl zlVar2 = zl.c;
                if (!z) {
                    zl.e();
                    break;
                } else {
                    zl.f(true);
                    break;
                }
            case 3:
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                break;
            case 5:
                ex0[] ex0VarArr = ActivityActionPage.o;
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                ex0[] ex0VarArr2 = ActivityCommandList.f;
                break;
            case 7:
                ex0[] ex0VarArr3 = ActivityCommandList.f;
                break;
            case 8:
                break;
            case 9:
                ex0[] ex0VarArr4 = ActivityCustomCommand.j;
                break;
            case 10:
                ex0[] ex0VarArr5 = ActivityCustomCommand.j;
                break;
            case 11:
            case 12:
                break;
            case 13:
                ex0[] ex0VarArr6 = ActivityOtherSettings.t;
                zl zlVar3 = zl.c;
                zl.f(true);
                break;
            case 14:
                ex0[] ex0VarArr7 = ActivityPerfBench.z;
                break;
            case 15:
                ex0[] ex0VarArr8 = ActivityPerfBench.z;
                break;
            case 16:
                break;
            case 17:
                ex0[] ex0VarArr9 = ActivitySwap.X;
                break;
            case 18:
                ex0[] ex0VarArr10 = ActivitySwap.X;
                break;
            case 19:
            case 20:
            case 21:
            case 22:
                break;
            default:
                WindowManager windowManager = uj0.e;
                break;
        }
    }
}
