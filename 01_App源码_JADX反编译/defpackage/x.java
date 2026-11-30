package defpackage;

import android.util.Log;
import com.omarea.krscript.model.ShellHandlerBase;
import java.io.Serializable;

/* loaded from: res/8L.dex */
public final class x implements y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f817a;

    private final void c() {
    }

    private final void d(int i, Serializable serializable) {
    }

    @Override // defpackage.y
    public void a() {
        switch (this.f817a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
                break;
        }
    }

    @Override // defpackage.y
    public void b(int i, Serializable serializable) {
        String str;
        switch (this.f817a) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                break;
            default:
                switch (i) {
                    case 1:
                        str = "RESULT_INSTALL_SUCCESS";
                        break;
                    case ShellHandlerBase.EVENT_REDE /* 2 */:
                        str = "RESULT_ALREADY_INSTALLED";
                        break;
                    case 3:
                        str = "RESULT_UNSUPPORTED_ART_VERSION";
                        break;
                    case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                        str = "RESULT_NOT_WRITABLE";
                        break;
                    case 5:
                        str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                        break;
                    case ShellHandlerBase.EVENT_WRITE /* 6 */:
                        str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                        break;
                    case 7:
                        str = "RESULT_IO_EXCEPTION";
                        break;
                    case 8:
                        str = "RESULT_PARSE_EXCEPTION";
                        break;
                    case 9:
                    default:
                        str = "";
                        break;
                    case 10:
                        str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                        break;
                    case 11:
                        str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                        break;
                }
                if (i != 6 && i != 7 && i != 8) {
                    Log.d("ProfileInstaller", str);
                    break;
                } else {
                    Log.e("ProfileInstaller", str, (Throwable) serializable);
                    break;
                }
                break;
        }
    }
}
