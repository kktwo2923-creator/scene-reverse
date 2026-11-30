package a;

/* loaded from: classes.dex */
public class b41 {
    private long lastUpdate;
    private String id = "";
    private String propUrl = "";
    private String zipUrl = "";
    private String notesUrl = "";

    public final String getId() {
        return this.id;
    }

    public final long getLastUpdate() {
        return this.lastUpdate;
    }

    public final String getNotesUrl() {
        return this.notesUrl;
    }

    public final String getPropUrl() {
        return this.propUrl;
    }

    public final String getZipUrl() {
        return this.zipUrl;
    }

    public final void setId(String str) {
        xk1.A(str, "<set-?>");
        this.id = str;
    }

    public final void setLastUpdate(long j) {
        this.lastUpdate = j;
    }

    public final void setNotesUrl(String str) {
        xk1.A(str, "<set-?>");
        this.notesUrl = str;
    }

    public final void setPropUrl(String str) {
        xk1.A(str, "<set-?>");
        this.propUrl = str;
    }

    public final void setZipUrl(String str) {
        xk1.A(str, "<set-?>");
        this.zipUrl = str;
    }
}
