package com.omarea.model;

/* loaded from: classes.dex */
public class ProcessInfo {
    public String cGroup;
    public float cpu;
    public String cpuSet;
    public String cpusAllowed;
    public String ctxtSwitches;
    public long mem;
    public String name;
    public String oomAdj;
    public String oomScore;
    public String oomScoreAdj;
    public int pid;
    public int ppid;
    public long res;
    public long rss;
    public long shr;
    public long swap;
    public String user;
    public String state = "";
    public String command = "";
    public String cmdline = "";
    public String friendlyName = "";

    public float getCpu() {
        return this.cpu;
    }

    public String getState() {
        String str = this.state;
        str.getClass();
        switch (str) {
            case "D":
                return "D (device I/O)";
            case "I":
                return "I (idle)";
            case "K":
                return "K (wakekill)";
            case "P":
                return "P (parked)";
            case "R":
                return "R (running)";
            case "S":
                return "S (sleeping)";
            case "T":
                return "T (stopped)";
            case "W":
                return "W (waking)";
            case "X":
                return "X (dead)";
            case "Z":
                return "Z (zombie)";
            case "t":
                return "t (trace stop)";
            case "x":
                return "x (dead)";
            default:
                return "Unknown";
        }
    }
}
