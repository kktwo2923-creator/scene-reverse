// sub_347670 at 0x347670, from daemon_fixed.bin. Approximate pseudo-C from the built-in decompiler.
int64_t sub_347670(int64_t x0, int64_t x1)
{
    stack_30 = x30;
    stack_8 = x29;
    stack_38 = x0;
    stack_40 = w1;
    sub_368470(2, x0, x1);
    x0 = x28;
    if (x0 == 0) {
label_3476c0:
        x3 += 0x61c;
        w3 = *(uint64_t*)0x6e561c;
        __asm("cset x3, ne");
    } else {
        x3 = *(void*)(x0 + 0x30);
        x3 = *(void*)(x3 + 0x10c);
        if (w3 <= 0) {
            if (x0 == 0) {
                goto label_3476c0;
            } else {
                x3 = xzr;
            }
        } else {
            x3 = 1;
        }
    }
    if (((w3 >> 0) & 1) != 0) {
        x3 += 0x860;
        x0 = *(uint64_t*)0x6e5860;
        xzr = x0 + 1;
        if (xzr != 0) {
            sub_368470(x0, stack_38, stack_40);
        }
    }
    x29 = stack_8;
    x30 = stack_0;
    return x0;
}

