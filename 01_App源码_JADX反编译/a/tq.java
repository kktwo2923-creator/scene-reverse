package a;

import android.os.Handler;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

/* loaded from: classes.dex */
public final /* synthetic */ class tq implements Runnable {
    public final /* synthetic */ int c;
    public final /* synthetic */ sn d;

    public /* synthetic */ tq(sn snVar, int i) {
        this.c = i;
        this.d = snVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.c;
        sn snVar = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(snVar, "this$0");
                try {
                    Process process = (Process) snVar.e;
                    xk1.x(process);
                    InputStream inputStream = process.getInputStream();
                    xk1.z(inputStream, "process!!.inputStream");
                    Reader inputStreamReader = new InputStreamReader(inputStream, gv.f197a);
                    BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        xk1.z(readLine, "reader.readLine()");
                        String obj = am1.D2(readLine).toString();
                        if (obj.length() > 0) {
                            Object obj2 = snVar.d;
                            ((Handler) obj2).sendMessage(((Handler) obj2).obtainMessage(1, obj));
                        }
                    }
                } catch (Exception e) {
                    System.out.print((Object) e.getMessage());
                    return;
                }
            case 1:
                xk1.A(snVar, "this$0");
                try {
                    Process process2 = (Process) snVar.e;
                    xk1.x(process2);
                    InputStream errorStream = process2.getErrorStream();
                    xk1.z(errorStream, "process!!.errorStream");
                    Reader inputStreamReader2 = new InputStreamReader(errorStream, gv.f197a);
                    BufferedReader bufferedReader2 = inputStreamReader2 instanceof BufferedReader ? (BufferedReader) inputStreamReader2 : new BufferedReader(inputStreamReader2, 8192);
                    while (true) {
                        String readLine2 = bufferedReader2.readLine();
                        xk1.z(readLine2, "reader.readLine()");
                        String obj3 = am1.D2(readLine2).toString();
                        if (obj3.length() > 0) {
                            Object obj4 = snVar.d;
                            ((Handler) obj4).sendMessage(((Handler) obj4).obtainMessage(5, obj3));
                        }
                    }
                } catch (Exception e2) {
                    System.out.print((Object) e2.getMessage());
                    return;
                }
            default:
                xk1.A(snVar, "this$0");
                Process process3 = (Process) snVar.e;
                xk1.x(process3);
                if (process3.waitFor() == 0) {
                    Handler handler = (Handler) snVar.d;
                    handler.sendMessage(handler.obtainMessage(10, Boolean.TRUE));
                } else {
                    Handler handler2 = (Handler) snVar.d;
                    handler2.sendMessage(handler2.obtainMessage(10, Boolean.FALSE));
                }
                try {
                    Object obj5 = snVar.e;
                    if (((Process) obj5) != null) {
                        Process process4 = (Process) obj5;
                        xk1.x(process4);
                        process4.getOutputStream().close();
                        Process process5 = (Process) snVar.e;
                        xk1.x(process5);
                        process5.destroy();
                        break;
                    }
                } catch (Exception unused) {
                    return;
                }
                break;
        }
    }
}
