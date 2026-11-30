// sub_36b8d0 at 0x36b8d0, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_36b8d0()
{
    w0 = stack_8;
    if (x0 != 0) {
        __asm("isb");
        if (x0 > 0x12 /* unsigned */) {
            x0 -= 0x12;
            __asm("mrs x1, s3_3_c14_c0_0");
            x0 += ((uint64_t)x0 >> 4);
            x0 *= x1;
            __asm("lsr x0, x0, #0x1e");
            if (x0 != 0) {
                __asm("mrs x2, cntvct_el0");
                while (true) {
                    __asm("isb");
                    __asm("mrs x1, cntvct_el0");
                    x1 -= x2;
                    if (x1 >= x0 /* unsigned */) break;
                }
            }
        }
    }
    return x0;
}

