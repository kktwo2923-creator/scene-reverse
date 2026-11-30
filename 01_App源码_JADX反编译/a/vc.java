package a;

import com.omarea.krscript.model.ShellHandlerBase;
import com.omarea.model.MagiskModuleUnofficial;

/* loaded from: classes.dex */
public final class vc implements vl0 {
    public final /* synthetic */ int c;
    public final /* synthetic */ MagiskModuleUnofficial d;

    public /* synthetic */ vc(MagiskModuleUnofficial magiskModuleUnofficial, int i) {
        this.c = i;
        this.d = magiskModuleUnofficial;
    }

    public final String a() {
        int i = this.c;
        MagiskModuleUnofficial magiskModuleUnofficial = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                return magiskModuleUnofficial.getId();
            case 1:
                String name = magiskModuleUnofficial.getName();
                return name == null ? "" : name;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                String author = magiskModuleUnofficial.getAuthor();
                return author == null ? "" : author;
            case 3:
                String versionName = magiskModuleUnofficial.getVersionName();
                return versionName == null ? "" : versionName;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                String versionCode = magiskModuleUnofficial.getVersionCode();
                return versionCode == null ? "" : versionCode;
            case 5:
                String downloadUrl = magiskModuleUnofficial.getDownloadUrl();
                return downloadUrl == null ? "" : downloadUrl;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                String description = magiskModuleUnofficial.getDescription();
                return description == null ? "" : description;
            default:
                String detailContent = magiskModuleUnofficial.getDetailContent();
                return detailContent == null ? "" : detailContent;
        }
    }

    public final void b(String str) {
        int i = this.c;
        MagiskModuleUnofficial magiskModuleUnofficial = this.d;
        switch (i) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                xk1.A(str, "value");
                magiskModuleUnofficial.setId(am1.D2(str).toString());
                break;
            case 1:
                xk1.A(str, "value");
                magiskModuleUnofficial.setName(am1.D2(str).toString());
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                xk1.A(str, "value");
                magiskModuleUnofficial.setAuthor(am1.D2(str).toString());
                break;
            case 3:
                xk1.A(str, "value");
                magiskModuleUnofficial.setVersionName(am1.D2(str).toString());
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                xk1.A(str, "value");
                magiskModuleUnofficial.setVersionCode(am1.D2(str).toString());
                break;
            case 5:
                xk1.A(str, "value");
                magiskModuleUnofficial.setDownloadUrl(am1.D2(str).toString());
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                xk1.A(str, "value");
                magiskModuleUnofficial.setDescription(str);
                break;
            default:
                xk1.A(str, "value");
                magiskModuleUnofficial.setDetailContent(str);
                break;
        }
    }

    @Override // a.vl0
    public final /* bridge */ /* synthetic */ Object getValue() {
        switch (this.c) {
        }
        return a();
    }

    @Override // a.vl0
    public final /* bridge */ /* synthetic */ void setValue(Object obj) {
        switch (this.c) {
            case ShellHandlerBase.EVENT_START /* 0 */:
                b((String) obj);
                break;
            case 1:
                b((String) obj);
                break;
            case ShellHandlerBase.EVENT_REDE /* 2 */:
                b((String) obj);
                break;
            case 3:
                b((String) obj);
                break;
            case ShellHandlerBase.EVENT_READ_ERROR /* 4 */:
                b((String) obj);
                break;
            case 5:
                b((String) obj);
                break;
            case ShellHandlerBase.EVENT_WRITE /* 6 */:
                b((String) obj);
                break;
            default:
                b((String) obj);
                break;
        }
    }
}
