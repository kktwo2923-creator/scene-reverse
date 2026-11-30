// sub_5c65c0 at 0x5c65c0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_5c65c0(int64_t x0)
{
    stack_10[0] = x24; stack_10[1] = x23;
    stack_20[0] = x22; stack_20[1] = x21;
    stack_30[0] = x20; stack_30[1] = x19;
    x19 = *(void*)(x0);
    w8 = *(uint64_t*)0x6e3f90;
    if (w8 == 0) {
        x0 = sub_5cb230(0x60);
        w8 = 16;
        __asm("csel w8, w0, w8, lt");
        __asm("csinc w8, w8, wzr, gt");
        *(void*)(x20 + 0xf90) = w8;
label_5c6610:
        x20 = xzr;
        w24 = w8;
        x21 += 0xe90;
        x22 += 0xd90;
        x23 += 0x990;
        while (true) {
            sub_5c6098(w20, x19, x23, x22, x21);
            x20 += 1;
            x21 += 16;
            x22 += 16;
            x23 += 0x40;
            x19 += 0x40;
            if (x24 == x20) break;
        }
    } else {
        if (w8 >= 1) {
            goto label_5c6610;
        } else {
        }
    }
    x20 = stack_30[0]; x19 = stack_30[1];
    x22 = stack_20[0]; x21 = stack_20[1];
    x24 = stack_10[0]; x23 = stack_10[1];
    return x0;
}

