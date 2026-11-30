// sub_5c7750 at 0x5c7750, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7750(int64_t x0)
{
    stack_20[0] = x20; stack_20[1] = x19;
    w19 = w0;
    x0 = sub_5cb3f0();
    wzr = w0 + 1;
    if (wzr == 0) {
        x20 = stack_20[0]; x19 = stack_20[1];
        return sub_5cb3c0("sched_getscheduler failed"); /* tail call */
    } else {
        w20 = w0;
        x0 = sub_5cb400(w19, sp + 8);
        wzr = w0 + 1;
        if (wzr == 0) {
            sub_5cb3c0("sched_getparam failed");
        } else {
            if (w20 > 5 /* unsigned */) {
                x2 = "UNKNOWN";
            } else {
                x8 += 0x5e0;
                x9 = *(void*)(x8 + ((int64_t)(int32_t)w20 << 2));
                x2 = x8 + x9;
            }
            sub_5cb240("Thread %d: policy=%s, priority=%d\n", w19, x2, stack_8);
        }
        x20 = stack_20[0]; x19 = stack_20[1];
        return x0;
    }
}

