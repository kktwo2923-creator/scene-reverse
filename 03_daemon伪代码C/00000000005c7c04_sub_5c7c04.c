// sub_5c7c04 at 0x5c7c04, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c7c04()
{
    stack_10[0] = x20; stack_10[1] = x19;
    w20 = *(uint64_t*)0x6e44e8;
    if (w20 == 0) {
        x0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w20, w8, wzr, gt");
        *(void*)(x19 + 0x4e8) = w20;
label_5c7c48:
        w19 = wzr;
        while (true) {
            sub_5c7c6c(w19);
            w19 += 1;
            if (w20 == w19) break;
        }
    } else {
        if (w20 >= 1) {
            goto label_5c7c48;
        } else {
        }
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

