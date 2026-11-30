// sub_5c6678 at 0x5c6678, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c6678()
{
    stack_10[0] = x20; stack_10[1] = x19;
    w20 = *(uint64_t*)0x6e2f90;
    if (w20 == 0) {
        x0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w20, w8, wzr, gt");
        *(void*)(x19 + 0xf90) = w20;
label_5c66bc:
        w19 = wzr;
        while (true) {
            sub_5c5ae8(w19);
            w19 += 1;
            if (w20 == w19) break;
        }
    } else {
        if (w20 >= 1) {
            goto label_5c66bc;
        } else {
        }
    }
    x20 = stack_10[0]; x19 = stack_10[1];
    return x0;
}

